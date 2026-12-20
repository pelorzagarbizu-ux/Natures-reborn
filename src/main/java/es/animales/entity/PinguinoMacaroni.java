package es.animales.entity;

import es.animales.entity.ai.AccionQuietaGoal;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/**
 * Pingüino macaroni: pacífico, ruidoso y saltarín, con su penacho amarillo. Salta de roca en roca y se pavonea
 * sacudiendo la cabeza. Se domestica con salmón crudo; domesticado nada contigo y te da Gracia del delfín, y grazna
 * para avisarte si hay peligro en el agua.
 */
public class PinguinoMacaroni extends AnimalBase {
	public static final int ESP_PAVONEO = 0;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.PARROT_AMBIENT, SoundEvents.PARROT_HURT, SoundEvents.PARROT_DEATH,
		SoundEvents.PARROT_STEP, 0.8F, 0.1F);

	public PinguinoMacaroni(final EntityType<? extends PinguinoMacaroni> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return net.minecraft.world.entity.Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 10.0).add(Attributes.MOVEMENT_SPEED, 0.2)
			.add(Attributes.JUMP_STRENGTH, 0.6);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean anfibio() { return true; }
	@Override public boolean domesticable() { return true; }
	@Override public boolean comidaDomesticar(final ItemStack s) { return s.is(Items.SALMON); }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, ESP_PAVONEO, 40, 300, m -> true,
			m -> { if (m.tickCount % 10 == 0) m.playSound(SoundEvents.PARROT_AMBIENT, 1.0F, 0.6F); }));
	}

	@Override
	protected void customServerAiStep() {
		super.customServerAiStep();
		final ServerLevel level = (ServerLevel) this.level();
		double talla = this.variante() == 1 ? 1.05 : this.variante() == 2 ? 0.85 : 1.0;
		net.minecraft.world.entity.ai.attributes.AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		// saltitos: cuando anda por roca, va brincando
		if (this.onGround() && this.getDeltaMovement().horizontalDistanceSqr() > 0.001 && this.random.nextInt(12) == 0 && !this.isInWater()) {
			this.jumpFromGround();
		}
	}

	@Override
	protected void ayudarDueno(final ServerLevel level, final LivingEntity dueno) {
		if (this.tickCount % 20 != 0 || this.distanceTo(dueno) > 12) {
			return;
		}
		if (dueno.isInWater() && this.isInWater()) {
			dueno.addEffect(new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 60, 0, true, true));
		}
		if (dueno.isInWater() && this.tickCount % 60 == 0) {
			for (LivingEntity m : level.getEntitiesOfClass(LivingEntity.class, dueno.getBoundingBox().inflate(14),
					e -> e.isInWater() && (e instanceof Enemy || e instanceof Tiburon || e instanceof Cocodrilo))) {
				m.addEffect(new MobEffectInstance(MobEffects.GLOWING, 80, 0, false, false));
				this.playSound(SoundEvents.PARROT_AMBIENT, 1.5F, 0.5F);
			}
		}
	}

	@Override
	protected float objetivoValor(final int i) {
		return i == 2 && this.isInWater() ? 1.0F : 0.0F;
	}

	// ---- acciones propias (generadas por tools/gen/acciones.py) ----
	public static final int ALISARSE = 1, SACUDIR_ALETAS = 2, MIRAR_AL_LADO = 3, RASCARSE = 4, ESTIRAR_ALETAS = 5, AGITAR_PENACHOS = 6;

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 22 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(ALISARSE, 110);
		} else if (dado >= 22 && dado < 38 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(SACUDIR_ALETAS, 70);
		} else if (dado >= 38 && dado < 58 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(MIRAR_AL_LADO, 120);
		} else if (dado >= 58 && dado < 72 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(RASCARSE, 100);
		} else if (dado >= 72 && dado < 86 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(ESTIRAR_ALETAS, 110);
		} else if (dado >= 86 && dado < 98 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(AGITAR_PENACHOS, 80);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 50 ? 0 : dado < 78 ? 1 : dado < 94 ? 2 : 3; }

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.SALMON) || s.is(Items.COD);
	}
}
