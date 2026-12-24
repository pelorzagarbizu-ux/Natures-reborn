package es.animales.entity;

import es.animales.ModItems;
import java.util.EnumSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.Vec3;

/**
 * Basilisco: si se asusta, corre tan deprisa a dos patas que no le da tiempo a hundirse en el agua.
 */
public class Basilisco extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(null, SoundEvents.TURTLE_HURT, SoundEvents.TURTLE_DEATH, null, 1.6F, 0.04F);
	public static final int AGITAR_COLA = 1, LUCIR_VELAS = 2, OTEAR = 3, CABECEAR = 4, ESTIRARSE = 5, TUMBARSE = 6;
	private int esprint, esperaSusto, sobreAgua;
	private Vec3 rumbo = Vec3.ZERO;

	public Basilisco(final EntityType<? extends Basilisco> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 8.0).add(Attributes.MOVEMENT_SPEED, 0.27).add(Attributes.STEP_HEIGHT, 1.1);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected double velocidadHuida() { return 1.9; }

	public boolean esprintando() { return this.esprint > 0; }

	/** Cuántos pasos lleva dados encima del agua en esta carrera. */
	public int sobreAgua() { return this.sobreAgua; }

	@Override
	protected float objetivoValor(final int i) { return i == 1 && this.esprint > 0 ? 1.0F : 0.0F; }

	/** Mientras corre, el agua es suelo. */
	@Override
	public boolean canStandOnFluid(final FluidState f) { return this.esprint > 0 && f.is(FluidTags.WATER); }

	/** Sale disparado alejándose de ahí; si hay agua por ese lado, mejor. */
	public void salirDisparado(final Vec3 de) {
		this.terminarAccion();
		this.getNavigation().stop();
		this.esprint = 60 + this.random.nextInt(30);
		this.esperaSusto = 200;
		this.sobreAgua = 0;
		Vec3 lejos = this.position().subtract(de).multiply(1, 0, 1);
		lejos = lejos.lengthSqr() < 0.01 ? Vec3.directionFromRotation(0, this.random.nextFloat() * 360F) : lejos.normalize();
		this.rumbo = lejos;
		for (int g = 0; g <= 60; g += 20) {
			for (int s = -1; s <= 1; s += 2) {
				Vec3 r = lejos.yRot(s * g * Mth.DEG_TO_RAD);
				for (int k = 3; k <= 9; k += 2) {
					BlockPos p = BlockPos.containing(this.position().add(r.scale(k)));
					if (this.level().getFluidState(p).is(FluidTags.WATER) || this.level().getFluidState(p.below()).is(FluidTags.WATER)) {
						this.rumbo = r;
						return;
					}
				}
			}
		}
	}

	@Override
	public boolean hurtServer(final ServerLevel level, final DamageSource source, final float damage) {
		boolean golpe = super.hurtServer(level, source, damage);
		if (golpe && this.isAlive()) {
			this.salirDisparado(source.getSourcePosition() != null ? source.getSourcePosition() : this.position());
		}
		return golpe;
	}

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(0, new EsprintGoal());
	}

	private final class EsprintGoal extends Goal {
		EsprintGoal() { this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK)); }

		@Override public boolean canUse() { return Basilisco.this.esprint > 0; }
		@Override public boolean requiresUpdateEveryTick() { return true; }

		@Override
		public void tick() {
			Basilisco yo = Basilisco.this;
			boolean agua = yo.level().getFluidState(yo.blockPosition()).is(FluidTags.WATER) || yo.level().getFluidState(BlockPos.containing(yo.getX(), yo.getY() - 0.2, yo.getZ())).is(FluidTags.WATER);
			if (yo.horizontalCollision) {
				yo.rumbo = yo.rumbo.yRot((yo.random.nextBoolean() ? 70 : -70) * Mth.DEG_TO_RAD);
			}
			double vy = yo.isInWater() ? 0.2 : yo.getDeltaMovement().y;   // si ya estaba en el agua, primero sale
			yo.setDeltaMovement(yo.rumbo.x * 0.36, vy, yo.rumbo.z * 0.36);
			float g = (float) (Math.atan2(yo.rumbo.z, yo.rumbo.x) * 180 / Math.PI) - 90F;
			yo.setYRot(g);
			yo.yBodyRot = g;
			yo.yHeadRot = g;
			if (agua && yo.level() instanceof ServerLevel sl) {
				yo.sobreAgua++;
				if (yo.esprint < 3 && yo.sobreAgua < 140) {
					yo.esprint = 3;   // no se para en mitad del charco
				}
				if (yo.tickCount % 2 == 0) {
					sl.sendParticles(ParticleTypes.SPLASH, yo.getX(), yo.getY() + 0.1, yo.getZ(), 6, 0.12, 0.02, 0.12, 0.1);
				}
				if (yo.tickCount % 4 == 0) {
					yo.playSound(SoundEvents.PLAYER_SPLASH, 0.15F, 1.9F);
				}
			}
			yo.esprint--;
		}

		@Override public void stop() { Basilisco.this.esprint = 0; }
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 16) {
			this.empezarAccion(AGITAR_COLA, 100);
		} else if (dado < 40) {
			this.empezarAccion(LUCIR_VELAS, 100);
		} else if (dado < 60) {
			this.empezarAccion(OTEAR, 110);
		} else if (dado < 74) {
			this.empezarAccion(CABECEAR, 100);
		} else if (dado < 86) {
			this.empezarAccion(ESTIRARSE, 110);
		} else {
			this.empezarAccion(TUMBARSE, 200);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 48 ? 0 : dado < 72 ? 1 : dado < 91 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.0; case 2 -> 0.95; case 3 -> 1.05; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.esperaSusto > 0) {
			this.esperaSusto--;
		} else if (this.tickCount % 5 == 0 && this.esprint <= 0) {
			for (LivingEntity e : Util.cerca(this, LivingEntity.class, 4.5)) {
				boolean susto = e instanceof Player p ? !p.isSpectator() && !p.isShiftKeyDown() && !this.isFood(p.getMainHandItem())
					: e instanceof AnimalBase a && a.caracter() == Caracter.AGRESIVO && !a.isBaby() && !a.isTame();
				if (susto) {
					this.salirDisparado(e.position());
					break;
				}
			}
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ModItems.GRILLO) || s.is(ModItems.GUSANO) || s.is(Items.GLOW_BERRIES);
	}
}
