package es.animales.entity;

import es.animales.entity.ai.AccionQuietaGoal;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/** Flamenco: pacífico, en bandada. Descansa sobre una pata y filtra comida metiendo la cabeza en el agua. */
public class Flamenco extends AnimalBase {
	public static final int ESP_FILTRAR = 0;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.PARROT_AMBIENT, SoundEvents.PARROT_HURT, SoundEvents.PARROT_DEATH,
		SoundEvents.PARROT_STEP, 0.65F, 0.15F);
	private int quietoTicks;

	public Flamenco(final EntityType<? extends Flamenco> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return net.minecraft.world.entity.Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 10.0).add(Attributes.MOVEMENT_SPEED, 0.22);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, ESP_FILTRAR, 60, 200, AnimalBase::isInWater, m -> {
			if (m.level() instanceof ServerLevel sl && m.tickCount % 5 == 0) {
				double a = Math.toRadians(m.getYRot());
				sl.sendParticles(ParticleTypes.BUBBLE, m.getX() - Math.sin(a) * 0.7, m.getY() + 0.1, m.getZ() + Math.cos(a) * 0.7, 3, 0.1, 0.05, 0.1, 0.02);
			}
		}));
	}

	@Override
	public void tick() {
		super.tick();
		if (this.level().isClientSide()) {
			this.quietoTicks = this.getDeltaMovement().horizontalDistanceSqr() < 0.0002 ? this.quietoTicks + 1 : 0;
		}
	}

	@Override
	protected float objetivoValor(final int i) {
		// a los 4 segundos quieto, recoge una pata (y la vuelve a bajar de vez en cuando)
		return i == 1 && this.quietoTicks > 80 && (this.quietoTicks / 400) % 3 != 2 ? 1.0F : 0.0F;
	}

	// ---- acciones propias (generadas por tools/gen/acciones.py) ----
	public static final int ASEARSE = 1, ESTIRAR = 2, SACUDIRSE = 3, CABECEAR = 4, GRAZNAR = 5;

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 26 && this.onGround() && !this.isBaby()) {
			this.empezarAccion(ASEARSE, 120);
		} else if (dado >= 26 && dado < 44 && this.onGround() && !this.isBaby()) {
			this.empezarAccion(ESTIRAR, 80);
		} else if (dado >= 44 && dado < 60 && this.onGround() && !this.isBaby()) {
			this.empezarAccion(SACUDIRSE, 40);
		} else if (dado >= 60 && dado < 78 && this.onGround() && !this.isBaby()) {
			this.empezarAccion(CABECEAR, 100);
		} else if (dado >= 78 && dado < 94 && this.onGround() && !this.isBaby()) {
			this.empezarAccion(GRAZNAR, 60);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == SACUDIRSE) {
			if (pasados % 8 == 6) {
				this.playSound(SoundEvents.PARROT_FLY, 0.3F, 1.4F);
			}
		}
		if (accion == GRAZNAR) {
			if (pasados % 12 == 6) {
				this.playSound(SoundEvents.PARROT_AMBIENT, 1F, 0.6F);
			}
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 40 ? 0 : dado < 62 ? 1 : dado < 84 ? 2 : 3; }

	@Override
	protected void customServerAiStep() {
		super.customServerAiStep();
		final ServerLevel level = (ServerLevel) this.level();
		double talla = this.variante() == 1 ? 1.05 : this.variante() == 2 ? 0.95 : this.variante() == 3 ? 0.8 : 1.0;
		net.minecraft.world.entity.ai.attributes.AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.COD) || s.is(Items.TROPICAL_FISH);
	}
}
