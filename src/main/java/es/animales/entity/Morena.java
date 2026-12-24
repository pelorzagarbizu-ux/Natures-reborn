package es.animales.entity;

import java.util.EnumSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.fish.AbstractFish;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

/**
 * Morena: busca un hueco en la roca, se mete de culo y se queda asomada. Si pasas demasiado cerca, muerde.
 */
public class Morena extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(null, SoundEvents.COD_HURT, SoundEvents.COD_DEATH, null, 0.5F, 0.0F);
	public static final int BOSTEZAR = 1, NUDO = 2, EMPINARSE = 3, FROTARSE = 4, OLFATEAR = 5;
	public static final int ESP_SUSTO = 0;
	private @Nullable BlockPos casa;
	private Direction puerta = Direction.NORTH;
	private int dentro, espera = 60, saciado = 600;

	public Morena(final EntityType<? extends Morena> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 18.0).add(Attributes.MOVEMENT_SPEED, 0.9).add(Attributes.ATTACK_DAMAGE, 5.0).add(Attributes.FOLLOW_RANGE, 12.0);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean acuatico() { return true; }
	@Override protected double velocidadAtaque() { return 1.8; }

	/** Para las pruebas: a buscar casa ya. */
	public void impaciente() { this.espera = 0; }

	public void hambrienta() { this.saciado = 0; }

	/** Metida en su agujero, con la cabeza fuera. */
	public boolean asomada() { return this.dentro > 0; }

	@Override
	protected float objetivoValor(final int i) { return i == 1 && this.asomada() ? 1.0F : 0.0F; }

	private static boolean roca(final Level level, final BlockPos p) { return level.getBlockState(p).isCollisionShapeFullBlock(level, p); }

	/** Un sitio con agua delante y dos bloques macizos detrás, donde esconder el resto del cuerpo. */
	private static @Nullable Direction agujero(final Level level, final BlockPos p) {
		if (!level.getFluidState(p).is(FluidTags.WATER) || roca(level, p)) {
			return null;
		}
		for (Direction d : Direction.Plane.HORIZONTAL) {
			BlockPos fuera = p.relative(d), fondo = p.relative(d.getOpposite());
			if (level.getFluidState(fuera).is(FluidTags.WATER) && !roca(level, fuera) && roca(level, fondo) && roca(level, fondo.relative(d.getOpposite()))) {
				return d;
			}
		}
		return null;
	}

	private void buscarCasa() {
		BlockPos yo = this.blockPosition();
		double mejor = Double.MAX_VALUE;
		this.casa = null;
		for (BlockPos p : BlockPos.betweenClosed(yo.offset(-8, -5, -8), yo.offset(8, 3, 8))) {
			double d = p.distSqr(yo) + (roca(this.level(), p.below()) ? 0 : 60);
			if (d < mejor) {
				Direction cara = agujero(this.level(), p);
				if (cara != null) {
					mejor = d;
					this.casa = p.immutable();
					this.puerta = cara;
				}
			}
		}
	}

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(4, new CasaGoal());
		this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Mob.class, 10, true, false,
			(e, l) -> !this.isBaby() && this.saciado <= 0 && e.isInWater() && e.getBbWidth() < 0.9F && this.distanceToSqr(e) < (this.asomada() ? 9 : 64)
				&& (e instanceof AbstractFish || e instanceof Pulpo || e instanceof Cangrejo)));
	}

	@Override
	protected void alGolpear(final ServerLevel level, final LivingEntity objetivo) {
		if (objetivo instanceof Player) {   // un aviso y se vuelve a lo suyo
			this.setTarget(null);
			this.setLastHurtByMob(null);
			this.saciado = Math.max(this.saciado, 100);
		} else if (!objetivo.isAlive()) {
			this.saciado = 2400 + this.random.nextInt(2400);
			this.heal(4.0F);
		}
	}

	/** Va a su agujero, se coloca con el culo contra la roca y ahí vive un buen rato. */
	private final class CasaGoal extends Goal {
		private int intentos;

		CasaGoal() { this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK)); }

		@Override
		public boolean canUse() {
			Morena yo = Morena.this;
			if (yo.espera > 0 || yo.getTarget() != null || !yo.isInWater()) {
				return false;
			}
			if (yo.casa == null || agujero(yo.level(), yo.casa) != yo.puerta || yo.casa.distSqr(yo.blockPosition()) > 400) {
				yo.buscarCasa();
			}
			yo.espera = 100;
			return yo.casa != null;
		}

		@Override public void start() { this.intentos = 0; Morena.this.terminarAccion(); }

		@Override
		public boolean canContinueToUse() {
			Morena yo = Morena.this;
			return yo.getTarget() == null && yo.casa != null && this.intentos < 400 && yo.isInWater() && (this.intentos >= 0 || yo.dentro > 0);
		}

		@Override public boolean requiresUpdateEveryTick() { return true; }

		@Override
		public void tick() {
			Morena yo = Morena.this;
			if (yo.casa == null) {
				return;   // ya acabó; el objetivo se cierra en el siguiente repaso
			}
			Vec3 sitio = Vec3.atBottomCenterOf(yo.casa).add(0, 0.15, 0);
			double d = yo.position().distanceToSqr(sitio);
			if (this.intentos >= 0) {   // de camino
				this.intentos++;
				if (d > 2.5) {
					if (this.intentos % 20 == 1) {
						yo.getNavigation().moveTo(sitio.x, sitio.y, sitio.z, 1.1);
					}
					return;
				}
				yo.getNavigation().stop();
				yo.dentro = 1200 + yo.random.nextInt(2400);
				this.intentos = -1;
			}
			Vec3 falta = sitio.subtract(yo.position());
			yo.setDeltaMovement(falta.scale(Math.min(1.0, 0.12 / Math.max(0.12, falta.length()))));
			yo.setYRot(Mth.rotLerp(0.15F, yo.getYRot(), yo.puerta.toYRot()));
			yo.yBodyRot = yo.getYRot();
			yo.setYHeadRot(yo.getYRot());
			yo.setXRot(0F);
			if (yo.accion() != 0) {
				yo.terminarAccion();
			}
			if (agujero(yo.level(), yo.casa) != yo.puerta) {   // le han roto la casa
				yo.dentro = 0;
				yo.casa = null;
				return;
			}
			if (yo.tickCount % 10 == 0) {
				Player p = yo.level().getNearestPlayer(yo, 7);
				if (p != null && !p.isCreative() && !p.isSpectator() && p.isInWater()) {
					if (yo.distanceToSqr(p) < 6 && yo.saciado <= 0) {
						yo.setTarget(p);
					} else if (p.isSprinting() && yo.random.nextInt(3) == 0) {
						yo.animacionEspecial(ESP_SUSTO);
					}
				}
			}
		}

		@Override
		public void stop() {
			Morena.this.dentro = 0;
			Morena.this.espera = Morena.this.getTarget() != null ? 40 : 400 + Morena.this.random.nextInt(600);
		}
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 24) {
			this.empezarAccion(BOSTEZAR, 66);
		} else if (dado < 42) {
			this.empezarAccion(NUDO, 120);
		} else if (dado < 60) {
			this.empezarAccion(EMPINARSE, 110);
		} else if (dado < 78) {
			this.empezarAccion(FROTARSE, 92);
		} else {
			this.empezarAccion(OLFATEAR, 96);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 46 ? 0 : dado < 72 ? 1 : dado < 94 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.4; case 2 -> 0.8; case 3 -> 0.9; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.saciado > 0) {
			this.saciado--;
		}
		if (this.espera > 0) {
			this.espera--;
		}
		if (this.dentro > 0) {
			this.dentro--;
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ItemTags.FISHES);
	}
}
