package es.animales.entity;

import es.animales.entity.ai.QuietoGoal;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/**
 * Insecto palo: cuando se queda quieto es una ramita más y no lo ve nadie. Si lo pillas, se tira al suelo tieso.
 */
public class InsectoPalo extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(null, SoundEvents.AZALEA_LEAVES_HIT, SoundEvents.AZALEA_LEAVES_BREAK, null, 0.8F, 0.0F);
	public static final int MECERSE = 1, LAMERSE_PATA = 2, TANTEAR = 3, ARQUEAR_COLA = 4, SUBIR_Y_BAJAR = 5, DESCANSAR = 6;
	public static final int ESP_TIESO = 0;
	private int quieto, tieso;

	public InsectoPalo(final EntityType<? extends InsectoPalo> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 4.0).add(Attributes.MOVEMENT_SPEED, 0.1).add(Attributes.FALL_DAMAGE_MULTIPLIER, 0.0);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	/** Una rama. Nada que ver aquí. */
	public boolean camuflado() { return this.quieto > 60; }
	public boolean tieso() { return this.tieso > 0; }

	/** Los bichos con hambre pasan de largo. */
	@Override public boolean canBeSeenAsEnemy() { return !this.camuflado() && !this.tieso() && super.canBeSeenAsEnemy(); }
	@Override public boolean isImmobile() { return super.isImmobile() || this.tieso(); }

	@Override
	protected float objetivoValor(final int i) { return i == 1 && this.camuflado() ? 1.0F : 0.0F; }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(4, new QuietoGoal(this, 120, 900, () -> true));
	}

	public void hacerseElPalo() {
		this.terminarAccion();
		this.getNavigation().stop();
		this.tieso = 100;
		this.quieto = 0;
		this.animacionEspecial(ESP_TIESO);
	}

	/** Va aquí porque, tieso, la cabeza no manda. */
	@Override
	public void tick() {
		super.tick();
		if (this.level() instanceof ServerLevel) {
			if (this.tieso > 0) {
				this.tieso--;
			}
			this.quieto = this.onGround() && !this.tieso() && this.hurtTime == 0 && this.getDeltaMovement().horizontalDistanceSqr() < 0.0002 ? this.quieto + 1 : 0;
		}
	}

	@Override
	public boolean hurtServer(final ServerLevel level, final DamageSource source, final float damage) {
		boolean golpe = super.hurtServer(level, source, damage);
		if (golpe && this.isAlive() && !this.tieso() && source.getEntity() != null) {
			this.hacerseElPalo();
		}
		return golpe;
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 28) {
			this.empezarAccion(MECERSE, 130);
		} else if (dado < 44) {
			this.empezarAccion(LAMERSE_PATA, 110);
		} else if (dado < 62) {
			this.empezarAccion(TANTEAR, 110);
		} else if (dado < 74) {
			this.empezarAccion(ARQUEAR_COLA, 100);
		} else if (dado < 86) {
			this.empezarAccion(SUBIR_Y_BAJAR, 96);
		} else {
			this.empezarAccion(DESCANSAR, 150);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 46 ? 0 : dado < 74 ? 1 : dado < 94 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.0; case 2 -> 0.85; case 3 -> 1.1; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.tickCount % 10 == 0 && !this.camuflado() && !this.tieso() && this.onGround()) {
			Player p = level.getNearestPlayer(this, 2.0);
			if (p != null && p.isSprinting() && !p.isSpectator()) {
				this.hacerseElPalo();
			}
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ItemTags.LEAVES) || s.is(Items.SWEET_BERRIES);
	}
}
