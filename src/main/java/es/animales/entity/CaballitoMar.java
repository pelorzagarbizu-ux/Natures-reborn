package es.animales.entity;

import java.util.EnumSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

/**
 * Caballito de mar: nada fatal, así que se agarra con la cola a lo primero que pilla y deja pasar la corriente.
 */
public class CaballitoMar extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(null, SoundEvents.TROPICAL_FISH_HURT, SoundEvents.TROPICAL_FISH_DEATH, null, 1.4F, 0.0F);
	public static final int SALUDAR = 1, BAILAR = 2, ASPIRAR = 3, ESTIRAR_COLA = 4, MIRAR = 5;
	private @Nullable BlockPos amarre;
	private int espera = 100, agarrado;

	public CaballitoMar(final EntityType<? extends CaballitoMar> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 4.0).add(Attributes.MOVEMENT_SPEED, 0.3);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean acuatico() { return true; }

	public boolean amarrado() { return this.agarrado > 0; }

	/** Para las pruebas: que se agarre sin esperar. */
	public void impaciente() { this.espera = 0; }

	private static boolean agarradero(final BlockState b) {
		return b.is(Blocks.SEAGRASS) || b.is(Blocks.TALL_SEAGRASS) || b.is(Blocks.KELP) || b.is(Blocks.KELP_PLANT) || b.is(BlockTags.CORALS) || b.is(BlockTags.CORAL_PLANTS);
	}

	@Override
	protected float objetivoValor(final int i) { return i == 1 && this.agarrado > 0 ? 1.0F : 0.0F; }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(4, new AmarrarseGoal());
	}

	private final class AmarrarseGoal extends Goal {
		private int ticks, dura;

		AmarrarseGoal() { this.setFlags(EnumSet.of(Flag.MOVE, Flag.JUMP)); }

		@Override
		public boolean canUse() {
			CaballitoMar yo = CaballitoMar.this;
			if (yo.espera > 0 || !yo.isInWater() || yo.random.nextInt(reducedTickDelay(10)) != 0) {
				return false;
			}
			for (int k = 0; k < 40; k++) {
				BlockPos p = yo.blockPosition().offset(yo.random.nextInt(11) - 5, yo.random.nextInt(7) - 4, yo.random.nextInt(11) - 5);
				if (agarradero(yo.level().getBlockState(p))) {
					yo.amarre = p;
					return true;
				}
			}
			yo.espera = 60;
			return false;
		}

		private Vec3 sitio() {
			CaballitoMar yo = CaballitoMar.this;
			return new Vec3(yo.amarre.getX() + 0.5, yo.amarre.getY() + 0.35, yo.amarre.getZ() + 0.5);
		}

		@Override
		public void start() {
			Vec3 s = this.sitio();
			this.ticks = 0;
			this.dura = 400 + CaballitoMar.this.random.nextInt(900);
			CaballitoMar.this.terminarAccion();
			CaballitoMar.this.getNavigation().moveTo(s.x, s.y, s.z, 1.2);
		}

		@Override public boolean requiresUpdateEveryTick() { return true; }

		@Override
		public boolean canContinueToUse() {
			CaballitoMar yo = CaballitoMar.this;
			return yo.amarre != null && yo.hurtTime == 0 && yo.isInWater() && agarradero(yo.level().getBlockState(yo.amarre)) && (yo.agarrado > 0 ? yo.agarrado < this.dura : this.ticks < 200);
		}

		@Override
		public void tick() {
			CaballitoMar yo = CaballitoMar.this;
			Vec3 s = this.sitio(), v = s.subtract(yo.position());
			if (yo.agarrado > 0) {
				yo.agarrado++;
				yo.getNavigation().stop();
				yo.setDeltaMovement(Vec3.ZERO);
				yo.setPos(yo.getX() + v.x * 0.2, yo.getY() + v.y * 0.2, yo.getZ() + v.z * 0.2);
				return;
			}
			this.ticks++;
			if (v.lengthSqr() < 0.25) {
				yo.agarrado = 1;
			} else if (v.lengthSqr() < 4 || yo.getNavigation().isDone()) {
				yo.setDeltaMovement(yo.getDeltaMovement().scale(0.7).add(v.normalize().scale(0.03)));
			}
		}

		@Override
		public void stop() {
			CaballitoMar.this.agarrado = 0;
			CaballitoMar.this.amarre = null;
			CaballitoMar.this.espera = 200 + CaballitoMar.this.random.nextInt(400);
		}
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 22) {
			this.empezarAccion(SALUDAR, 60);
		} else if (dado < 42) {
			this.empezarAccion(BAILAR, 120);
		} else if (dado < 66) {
			this.empezarAccion(ASPIRAR, 70);
		} else if (dado < 80) {
			this.empezarAccion(ESTIRAR_COLA, 90);
		} else {
			this.empezarAccion(MIRAR, 98);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == ASPIRAR && (pasados == 22 || pasados == 52)) {
			Vec3 d = Vec3.directionFromRotation(0, this.yBodyRot).scale(0.35);
			level.sendParticles(ParticleTypes.BUBBLE, this.getX() + d.x, this.getY() + 0.5, this.getZ() + d.z, 3, 0.05, 0.05, 0.05, 0.02);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 44 ? 0 : dado < 68 ? 1 : dado < 90 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 0.9; case 2 -> 1.1; case 3 -> 0.8; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.espera > 0) {
			this.espera--;
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.SEAGRASS) || s.is(Items.KELP);
	}
}
