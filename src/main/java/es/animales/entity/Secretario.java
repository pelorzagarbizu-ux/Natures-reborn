package es.animales.entity;

import es.animales.ModItems;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/**
 * Secretario: un águila que prefirió ir andando. Mata serpientes a pisotones y el veneno no le hace nada.
 */
public class Secretario extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.PARROT_AMBIENT, SoundEvents.PARROT_HURT, SoundEvents.PARROT_DEATH, null, 0.5F, 0.1F);
	public static final int PICOTEAR = 1, OTEAR = 2, ALISARSE = 3, SACUDIR_PLUMAS = 4, ESTIRAR_ALAS = 5, RASCARSE = 6;
	public static final int ESP_PISOTONES = 0;
	private int saciado = 600;

	public Secretario(final EntityType<? extends Secretario> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 20.0).add(Attributes.MOVEMENT_SPEED, 0.26).add(Attributes.ATTACK_DAMAGE, 4.0).add(Attributes.ATTACK_KNOCKBACK, 0.5).add(Attributes.STEP_HEIGHT, 1.1);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected double velocidadAtaque() { return 1.4; }

	private static boolean serpiente(final LivingEntity e) {
		return e instanceof Serpiente || e instanceof Cobra || e instanceof CulebraCuevas || e instanceof Anaconda;
	}

	@Override
	public boolean canBeAffected(final MobEffectInstance efecto) {
		return !efecto.is(MobEffects.POISON) && super.canBeAffected(efecto);
	}

	@Override
	protected void objetivosPropios() {
		this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Mob.class, 20, true, false,
			(e, l) -> !this.isBaby() && (serpiente(e) || this.saciado <= 0 && (e instanceof Escorpion || e instanceof RataMonte || e instanceof net.minecraft.world.entity.monster.Silverfish))));
	}

	@Override
	protected void alVerObjetivo(final LivingEntity objetivo) {
		if (serpiente(objetivo)) {
			this.animacionEspecial(ESP_PISOTONES);
			this.llamar("grito", 0.9F);
		}
	}

	@Override
	protected void alGolpear(final ServerLevel level, final LivingEntity objetivo) {
		this.playSound(SoundEvents.PLAYER_ATTACK_KNOCKBACK, 0.5F, 0.8F);
		if (!objetivo.isAlive()) {
			this.saciado = 3000 + this.random.nextInt(3000);
			this.heal(4.0F);
		}
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 24) {
			this.empezarAccion(PICOTEAR, 110);
		} else if (dado < 48) {
			this.empezarAccion(OTEAR, 110);
		} else if (dado < 64) {
			this.empezarAccion(ALISARSE, 110);
		} else if (dado < 76) {
			this.empezarAccion(SACUDIR_PLUMAS, 70);
		} else if (dado < 88) {
			this.empezarAccion(ESTIRAR_ALAS, 100);
		} else {
			this.empezarAccion(RASCARSE, 100);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 46 ? 0 : dado < 72 ? 1 : dado < 94 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 0.96; case 2 -> 1.0; case 3 -> 1.04; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.saciado > 0) {
			this.saciado--;
		}
		// a las serpientes les pega con ganas
		AttributeInstance patada = this.getAttribute(Attributes.ATTACK_DAMAGE);
		double fuerza = this.getTarget() != null && serpiente(this.getTarget()) ? 10.0 : 4.0;
		if (patada != null && patada.getBaseValue() != fuerza) {
			patada.setBaseValue(fuerza);
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.RABBIT) || s.is(Items.CHICKEN) || s.is(ModItems.GRILLO);
	}
}
