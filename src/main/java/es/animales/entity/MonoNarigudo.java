package es.animales.entity;

import es.animales.entity.ai.TroncoGoal;
import java.util.EnumSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

/**
 * Mono narigudo: trepa a los árboles de la orilla y se tira al agua en plancha. Nada mejor que baja del árbol.
 */
public class MonoNarigudo extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.PANDA_AMBIENT, SoundEvents.PANDA_HURT, SoundEvents.PANDA_DEATH, null, 1.0F, 0.06F);
	public static final int BOCINAZO = 1, COMER_HOJAS = 2, RASCARSE_LA_PANZA = 3, ASEARSE = 4, RASCARSE = 5, SIESTA = 6;
	private @Nullable BlockPos agua;
	private boolean zambullendose;

	public MonoNarigudo(final EntityType<? extends MonoNarigudo> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 14.0).add(Attributes.MOVEMENT_SPEED, 0.25).add(Attributes.FALL_DAMAGE_MULTIPLIER, 0.0).add(Attributes.WATER_MOVEMENT_EFFICIENCY, 0.7);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	/** 1: por el aire. 2: subiendo. 3: bajando cabeza abajo. */
	@Override
	protected float objetivoValor(final int i) { return i == 1 && (this.saltando() || this.zambullendose) || i == 2 && this.agarrado() && !this.bajando() || i == 3 && this.bajando() ? 1.0F : 0.0F; }

	@Override
	protected void leerPropio(final ValueInput in) { this.setNoGravity(false); }

	/** Para las pruebas: que trepe ya. */
	public void impaciente() { this.goalSelector.addGoal(2, new TroncoGoal(this, 1, 0, () -> 1)); }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(1, new ZambullirseGoal());
		this.goalSelector.addGoal(5, new TroncoGoal(this, 6, 3, () -> 170));
	}

	public boolean zambullendose() { return this.zambullendose; }

	/** Desde la rama busca un sitio con fondo. */
	@Override
	public void enTronco(final ServerLevel level, final int ticks) {
		if (ticks % 40 == 20 && this.agua == null) {
			this.agua = this.buscarAgua();
		}
	}

	public @Nullable BlockPos buscarAgua() {
		int desde = this.random.nextInt(225);
		for (int k = 0; k < 225; k++) {   // todas las columnas de alrededor, empezando por una cualquiera
			int c = (desde + k) % 225;
			BlockPos p = this.blockPosition().offset(c % 15 - 7, 0, c / 15 - 7);
			for (int y = 0; y < 14 && this.level().getBlockState(p).isAir(); y++) {
				p = p.below();
				if (y > 0 && this.level().getFluidState(p).is(FluidTags.WATER) && this.level().getFluidState(p.below()).is(FluidTags.WATER)
						&& this.level().clip(new net.minecraft.world.level.ClipContext(this.position().add(0, 1.2, 0), Vec3.atCenterOf(p).add(0, 0.6, 0), net.minecraft.world.level.ClipContext.Block.COLLIDER, net.minecraft.world.level.ClipContext.Fluid.NONE, this)).getType() == net.minecraft.world.phys.HitResult.Type.MISS) {
					return p;
				}
			}
		}
		return null;
	}

	/** ¡Al agua! */
	private final class ZambullirseGoal extends Goal {
		private Vec3 desde = Vec3.ZERO, hasta = Vec3.ZERO;
		private int ticks, dura;

		ZambullirseGoal() { this.setFlags(EnumSet.of(Flag.MOVE, Flag.JUMP, Flag.LOOK)); }

		@Override public boolean canUse() { return MonoNarigudo.this.agua != null && MonoNarigudo.this.agarrado(); }
		@Override public boolean canContinueToUse() { return this.ticks < this.dura; }
		@Override public boolean requiresUpdateEveryTick() { return true; }

		@Override
		public void start() {
			MonoNarigudo yo = MonoNarigudo.this;
			this.desde = yo.position();
			this.hasta = new Vec3(yo.agua.getX() + 0.5, yo.agua.getY() + 0.5, yo.agua.getZ() + 0.5);
			this.dura = 14 + (int) (this.desde.distanceTo(this.hasta) * 0.8);
			this.ticks = 0;
			yo.zambullendose = true;
			yo.setNoGravity(true);
			yo.llamar("grito", 1.0F);
		}

		@Override
		public void tick() {
			MonoNarigudo yo = MonoNarigudo.this;
			double k = Math.min(1.0, ++this.ticks / (double) this.dura);
			Vec3 v = this.hasta.subtract(this.desde);
			yo.setDeltaMovement(Vec3.ZERO);
			yo.setPos(this.desde.x + v.x * k, this.desde.y + v.y * k * k + Math.sin(Math.PI * k) * 0.9, this.desde.z + v.z * k);
			yo.resetFallDistance();
			float g = (float) (Math.atan2(v.z, v.x) * 180 / Math.PI) - 90F;
			yo.setYRot(g);
			yo.yBodyRot = g;
			yo.yHeadRot = g;
		}

		@Override
		public void stop() {
			MonoNarigudo yo = MonoNarigudo.this;
			yo.zambullendose = false;
			yo.agua = null;
			yo.setNoGravity(false);
			if (yo.level() instanceof ServerLevel sl && yo.level().getFluidState(yo.blockPosition()).is(FluidTags.WATER)) {
				sl.sendParticles(ParticleTypes.SPLASH, yo.getX(), yo.getY() + 0.6, yo.getZ(), 60, 0.6, 0.1, 0.6, 0.3);
				sl.sendParticles(ParticleTypes.BUBBLE, yo.getX(), yo.getY(), yo.getZ(), 20, 0.4, 0.3, 0.4, 0.05);
				yo.playSound(SoundEvents.GENERIC_SPLASH, 0.8F, 0.9F);
				yo.setDeltaMovement(0, -0.35, 0);
			}
		}
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 24) {
			this.empezarAccion(BOCINAZO, 96);
		} else if (dado < 50) {
			this.empezarAccion(COMER_HOJAS, 132);
		} else if (dado < 68) {
			this.empezarAccion(RASCARSE_LA_PANZA, 108);
		} else if (dado < 82) {
			this.empezarAccion(ASEARSE, 68);
		} else if (dado < 92) {
			this.empezarAccion(RASCARSE, 90);
		} else {
			this.empezarAccion(SIESTA, 206);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == BOCINAZO && (pasados == 14 || pasados == 40 || pasados == 66)) {
			this.llamar("voz", 0.9F);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 48 ? 0 : dado < 72 ? 1 : dado < 90 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.0; case 2 -> 0.95; case 3 -> 1.06; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.agua != null && !this.agarrado() && !this.zambullendose) {
			this.agua = null;
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ItemTags.LEAVES) || s.is(Items.MELON_SLICE) || s.is(Items.APPLE);
	}
}
