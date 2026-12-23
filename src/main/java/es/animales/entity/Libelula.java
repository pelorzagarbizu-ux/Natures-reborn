package es.animales.entity;

import es.animales.ModItems;
import es.animales.entity.ai.PosarseGoal;
import java.util.EnumSet;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.phys.Vec3;

/**
 * Libélula: se queda clavada en el aire y sale disparada. Patrulla el agua y caza al vuelo.
 */
public class Libelula extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(null, SoundEvents.BEE_HURT, SoundEvents.BEE_DEATH, null, 1.9F, 0.0F);
	public static final int GIRAR_CABEZA = 1, LIMPIAR_OJOS = 2, OBELISCO = 3, CALENTAR_ALAS = 4, BAJAR_ALAS = 5, DESCANSAR = 6;

	public Libelula(final EntityType<? extends Libelula> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 3.0).add(Attributes.MOVEMENT_SPEED, 0.14).add(Attributes.FLYING_SPEED, 0.7).add(Attributes.FALL_DAMAGE_MULTIPLIER, 0.0);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean vuela() { return true; }

	@Override
	protected float objetivoValor(final int i) {
		return i == 1 && !this.onGround() && !this.posado() && !this.isInWater() ? 1.0F : 0.0F;
	}

	/** Se posa en la punta de las cosas: cañas, nenúfares, hierbas altas. */
	private static boolean junco(final Level nivel, final BlockPos p) {
		BlockState b = nivel.getBlockState(p);
		return b.is(Blocks.SUGAR_CANE) || b.is(Blocks.LILY_PAD) || b.is(Blocks.TALL_GRASS) || b.is(Blocks.BAMBOO) || b.is(BlockTags.SMALL_FLOWERS);
	}

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(4, new PosarseGoal(this, 300, false, Libelula::junco));
		this.goalSelector.addGoal(6, new RafagasGoal());
	}

	@Override
	protected void leerPropio(final ValueInput in) { this.setNoGravity(false); }

	/** Quieta en el aire, un acelerón en línea recta, quieta otra vez. */
	private final class RafagasGoal extends Goal {
		private Vec3 destino = Vec3.ZERO;
		private int espera, vuelo, quedan;

		RafagasGoal() { this.setFlags(EnumSet.of(Flag.MOVE)); }

		@Override
		public boolean canUse() {
			return Libelula.this.level().isBrightOutside() && Libelula.this.random.nextInt(reducedTickDelay(20)) == 0;
		}

		@Override public boolean requiresUpdateEveryTick() { return true; }

		@Override
		public void start() {
			this.quedan = 6 + Libelula.this.random.nextInt(10);
			this.espera = 10;
			this.vuelo = 0;
			Libelula.this.getNavigation().stop();
		}

		@Override public boolean canContinueToUse() { return this.quedan > 0 && Libelula.this.hurtTime == 0; }

		/** Un punto cercano con aire; si hay agua, prefiere quedarse encima. */
		private boolean elegir() {
			Libelula yo = Libelula.this;
			Level nivel = yo.level();
			Vec3 mejor = null;
			for (int k = 0; k < 14; k++) {
				Vec3 p = yo.position().add(yo.random.nextInt(15) - 7, yo.random.nextInt(5) - 2, yo.random.nextInt(15) - 7);
				BlockPos b = BlockPos.containing(p);
				if (p.distanceToSqr(yo.position()) < 9 || !nivel.getBlockState(b).isAir()) {
					continue;
				}
				int alto = 0;
				while (alto < 6 && nivel.getBlockState(b.below(alto + 1)).isAir()) {
					alto++;
				}
				if (alto >= 5 || nivel.clip(new net.minecraft.world.level.ClipContext(yo.getEyePosition(), p, net.minecraft.world.level.ClipContext.Block.COLLIDER, net.minecraft.world.level.ClipContext.Fluid.ANY, yo)).getType() != net.minecraft.world.phys.HitResult.Type.MISS) {
					continue;
				}
				mejor = p;
				if (nivel.getFluidState(b.below(alto + 1)).is(FluidTags.WATER)) {
					break;
				}
			}
			if (mejor == null) {
				return false;
			}
			this.destino = mejor;
			return true;
		}

		@Override
		public void tick() {
			Libelula yo = Libelula.this;
			if (this.vuelo > 0) {
				Vec3 v = this.destino.subtract(yo.position());
				double l = v.length();
				if (--this.vuelo == 0 || l < 0.5 || yo.horizontalCollision) {
					this.vuelo = 0;
					this.espera = 16 + yo.random.nextInt(40);
					this.quedan--;
					yo.setDeltaMovement(yo.getDeltaMovement().scale(0.2));
					if (yo.random.nextInt(5) == 0) {   // atrapa un mosquito al frenar
						yo.level().broadcastEntityEvent(yo, EVENTO_ATAQUE);
						yo.heal(1.0F);
					}
					return;
				}
				yo.setDeltaMovement(v.scale(Math.min(0.55, 0.12 + l * 0.12) / l));
				float g = (float) (Math.atan2(v.z, v.x) * 180 / Math.PI) - 90F;
				yo.setYRot(g);
				yo.yBodyRot = g;
				yo.yHeadRot = g;
			} else {
				yo.setNoGravity(true);
				yo.setDeltaMovement(yo.getDeltaMovement().scale(0.7).add(0, Math.sin(yo.tickCount * 0.35) * 0.004, 0));
				if (--this.espera <= 0) {
					if (this.elegir()) {
						this.vuelo = 30;
						yo.llamar("voz", 0.25F);
					} else {
						this.quedan--;
						this.espera = 10;
					}
				}
			}
		}

		@Override
		public void stop() { Libelula.this.setNoGravity(false); }
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 22) {
			this.empezarAccion(GIRAR_CABEZA, 92);
		} else if (dado < 44) {
			this.empezarAccion(LIMPIAR_OJOS, 102);
		} else if (dado < 62) {
			this.empezarAccion(OBELISCO, 150);
		} else if (dado < 76) {
			this.empezarAccion(CALENTAR_ALAS, 70);
		} else if (dado < 90) {
			this.empezarAccion(BAJAR_ALAS, 90);
		} else {
			this.empezarAccion(DESCANSAR, 160);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == CALENTAR_ALAS && pasados == 8) {
			this.llamar("voz", 0.3F);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 38 ? 0 : dado < 64 ? 1 : dado < 86 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 0.95; case 2 -> 0.85; case 3 -> 1.1; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ModItems.GUSANO) || s.is(ModItems.GRILLO);
	}
}
