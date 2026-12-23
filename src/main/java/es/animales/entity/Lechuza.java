package es.animales.entity;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.rabbit.Rabbit;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/**
 * Lechuza: caza ratas de noche sin hacer el menor ruido. De día duerme, y si te acercas mucho te bufa.
 */
public class Lechuza extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(null, SoundEvents.PARROT_HURT, SoundEvents.PARROT_DEATH, null, 0.7F, 0.0F);
	public static final int GIRAR_CABEZA = 1, ASEARSE = 2, ESTIRAR_ALAS = 3, SACUDIRSE = 4, EGAGROPILA = 5, MEDIR_DISTANCIAS = 6;
	public static final int ESP_BUFAR = 0;
	private int saciado = 600, esperaBufido;

	public Lechuza(final EntityType<? extends Lechuza> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 9.0).add(Attributes.MOVEMENT_SPEED, 0.2).add(Attributes.FLYING_SPEED, 0.6).add(Attributes.ATTACK_DAMAGE, 4.0).add(Attributes.FALL_DAMAGE_MULTIPLIER, 0.0);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean vuela() { return !this.durmiendo(); }

	@Override
	protected float objetivoValor(final int i) {
		return i == 1 && !this.onGround() && !this.isInWater() || i == 2 && this.durmiendo() && this.onGround() ? 1.0F : 0.0F;
	}

	public boolean durmiendo() { return Util.esDeDia(this.level()) && this.getTarget() == null && this.getLastHurtByMob() == null; }

	@Override public boolean isImmobile() { return super.isImmobile() || this.durmiendo() && this.onGround(); }

	@Override
	protected void objetivosPropios() {
		this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Mob.class, 20, true, false,
			(e, l) -> !this.isBaby() && this.saciado <= 0 && !Util.esDeDia(l) && (e instanceof RataMonte || e instanceof Jerbo || e instanceof RataTopoDesnuda || e instanceof Rabbit r && r.isBaby() || e instanceof net.minecraft.world.entity.monster.Silverfish)));
	}

	/** Para las pruebas: con hambre. */
	public void hambrienta() { this.saciado = 0; }

	@Override
	protected void alGolpear(final ServerLevel level, final LivingEntity objetivo) {
		if (!objetivo.isAlive()) {
			this.saciado = 2400 + this.random.nextInt(3600);
			this.heal(4.0F);
		}
	}

	/** Aquí y no en la IA, que dormida la tiene parada. */
	@Override
	public void tick() {
		super.tick();
		if (!(this.level() instanceof ServerLevel sl) || !this.isAlive() || this.isNoAi()) {
			return;
		}
		if (this.saciado > 0) {
			this.saciado--;
		}
		if (this.esperaBufido > 0) {
			this.esperaBufido--;
		} else if (this.tickCount % 10 == 0 && this.onGround() && this.getTarget() == null) {
			Player p = sl.getNearestPlayer(this, 2.6);
			if (p != null && !p.isSpectator() && !p.isShiftKeyDown()) {
				this.esperaBufido = 200;
				this.lookAt(p, 360F, 30F);
				this.yBodyRot = this.getYRot();
				this.animacionEspecial(ESP_BUFAR);
				this.playSound(SoundEvents.FOX_SPIT, 0.9F, 0.6F);
			}
		}
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		if (this.durmiendo()) {
			return;
		}
		int dado = this.random.nextInt(100);
		if (dado < 24) {
			this.empezarAccion(GIRAR_CABEZA, 130);
		} else if (dado < 42) {
			this.empezarAccion(ASEARSE, 120);
		} else if (dado < 56) {
			this.empezarAccion(ESTIRAR_ALAS, 80);
		} else if (dado < 70) {
			this.empezarAccion(SACUDIRSE, 40);
		} else if (dado < 82) {
			this.empezarAccion(EGAGROPILA, 70);
		} else {
			this.empezarAccion(MEDIR_DISTANCIAS, 90);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == EGAGROPILA && pasados == 46 && this.random.nextInt(3) == 0) {
			this.spawnAtLocation(level, new ItemStack(Items.BONE_MEAL));
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 46 ? 0 : dado < 70 ? 1 : dado < 90 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.0; case 2 -> 1.06; case 3 -> 0.96; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (!Util.esDeDia(level) && this.random.nextInt(700) == 0) {
			this.llamar("grito", 1.0F);
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.RABBIT) || s.is(Items.CHICKEN);
	}
}
