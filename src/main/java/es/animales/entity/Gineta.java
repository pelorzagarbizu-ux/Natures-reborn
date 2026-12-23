package es.animales.entity;

import es.animales.entity.ai.TroncoGoal;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.rabbit.Rabbit;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;

/**
 * Gineta: trepa a los troncos, caza ratas y marca su territorio haciendo el pino. Con conejo crudo se hace tu amiga.
 */
public class Gineta extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.FOX_AMBIENT, SoundEvents.FOX_HURT, SoundEvents.FOX_DEATH, null, 1.4F, 0.08F);
	public static final int SALTO_DE_CAZA = 1, ERGUIRSE = 2, HACER_EL_PINO = 3, OLFATEAR = 4, ESTIRARSE = 5, LAMERSE = 6;

	public Gineta(final EntityType<? extends Gineta> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 12.0).add(Attributes.MOVEMENT_SPEED, 0.32).add(Attributes.ATTACK_DAMAGE, 3.0);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected double velocidadHuida() { return 1.8; }
	@Override public boolean domesticable() { return true; }
	@Override public boolean comidaDomesticar(final ItemStack s) { return s.is(Items.RABBIT); }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.5, true));
		this.goalSelector.addGoal(5, new TroncoGoal(this, 6, 400, 0));
		// ratas, musarañas y lepismas: en casa hace de gato
		this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Mob.class, 40, true, false,
			(e, l) -> !this.isBaby() && !this.isOrderedToSit() && (e instanceof RataMonte || e instanceof MusaranaCueva
				|| e instanceof net.minecraft.world.entity.monster.Silverfish || e instanceof Rabbit r && r.isBaby())));
	}

	@Override
	protected float objetivoValor(final int i) { return i == 2 && this.agarrado() ? 1.0F : 0.0F; }

	@Override
	protected void leerPropio(final ValueInput in) { this.setNoGravity(false); }

	@Override
	public boolean causeFallDamage(final double fallDistance, final float multiplier, final DamageSource source) { return false; }

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 18) {
			this.empezarAccion(SALTO_DE_CAZA, 80);
		} else if (dado < 38) {
			this.empezarAccion(ERGUIRSE, 94);
		} else if (dado < 54) {
			this.empezarAccion(HACER_EL_PINO, 66);
		} else if (dado < 72) {
			this.empezarAccion(OLFATEAR, 100);
		} else if (dado < 84) {
			this.empezarAccion(ESTIRARSE, 110);
		} else {
			this.empezarAccion(LAMERSE, 148);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 46 ? 0 : dado < 74 ? 1 : dado < 94 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.0; case 2 -> 0.95; case 3 -> 1.05; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.CHICKEN) || s.is(Items.SWEET_BERRIES);
	}
}
