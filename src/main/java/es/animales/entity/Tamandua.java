package es.animales.entity;

import es.animales.ModItems;
import es.animales.entity.ai.TroncoGoal;
import java.util.EnumSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

/**
 * Tamandúa: abre los nidos de termitas de los troncos y de la tierra seca. Si lo molestas se planta de pie con los brazos abiertos.
 */
public class Tamandua extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.SNIFFER_IDLE, SoundEvents.SNIFFER_HURT, SoundEvents.SNIFFER_DEATH, null, 1.6F, 0.05F);
	public static final int ESCARBAR = 1, SIESTA = 2, OTEAR = 3, RASCARSE = 4, OLFATEAR = 5, ESTIRARSE = 6;
	public static final int ESP_LENGUA = 0;
	private int erguido;
	private @Nullable BlockPos nido;
	private int saciado = 200, cavando;

	public Tamandua(final EntityType<? extends Tamandua> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 18.0).add(Attributes.MOVEMENT_SPEED, 0.21).add(Attributes.ATTACK_DAMAGE, 5.0).add(Attributes.FALL_DAMAGE_MULTIPLIER, 0.0);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	/** 1: de pie con los brazos abiertos. 2: trepando. */
	@Override
	protected float objetivoValor(final int i) { return i == 1 && this.plantado() ? 1.0F : i == 2 && this.agarrado() ? 1.0F : 0.0F; }

	@Override
	protected void leerPropio(final ValueInput in) { this.setNoGravity(false); }

	public boolean plantado() { return this.erguido > 0 && !this.agarrado(); }

	/** «Ni un paso más.» */
	public void plantarse(final int ticks) {
		if (this.erguido <= 0) {
			this.llamar("grito", 0.9F);
		}
		this.erguido = ticks;
		this.terminarAccion();
	}

	@Override
	public boolean hurtServer(final ServerLevel level, final DamageSource source, final float damage) {
		boolean golpe = super.hurtServer(level, source, damage);
		if (golpe && this.isAlive()) {
			this.plantarse(80);
		}
		return golpe;
	}

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(1, new PlantarseGoal());
		this.goalSelector.addGoal(4, new NidoGoal());
		this.goalSelector.addGoal(5, new TroncoGoal(this, 5, 400, 0));
	}

	public static boolean conTermitas(final BlockState b) {
		return b.is(BlockTags.LOGS) || b.is(Blocks.COARSE_DIRT) || b.is(Blocks.PACKED_MUD) || b.is(Blocks.ROOTED_DIRT);
	}

	/** Para las pruebas: con hambre. */
	public void hambriento() { this.saciado = 0; }

	public boolean comiendoTermitas() { return this.cavando > 90; }

	/** Mientras está plantado no se mueve del sitio: mira de frente a quien lo molesta. */
	private final class PlantarseGoal extends Goal {
		PlantarseGoal() { this.setFlags(EnumSet.of(Flag.MOVE, Flag.JUMP, Flag.LOOK)); }

		@Override public boolean canUse() { return Tamandua.this.erguido > 0 && !(Tamandua.this.getTarget() != null && Tamandua.this.distanceToSqr(Tamandua.this.getTarget()) < 4); }

		@Override
		public void tick() {
			Tamandua yo = Tamandua.this;
			yo.getNavigation().stop();
			LivingEntity a = yo.getTarget() != null ? yo.getTarget() : yo.level().getNearestPlayer(yo, 8);
			if (a != null) {
				yo.lookAt(a, 20F, 20F);
				yo.yBodyRot = yo.getYRot();
			}
		}
	}

	/** Araña la madera o la tierra hasta abrir el nido y mete la lengua. */
	private final class NidoGoal extends Goal {
		private int ticks;

		NidoGoal() { this.setFlags(EnumSet.of(Flag.MOVE, Flag.JUMP, Flag.LOOK)); }

		@Override
		public boolean canUse() {
			Tamandua yo = Tamandua.this;
			if (yo.saciado > 0 || yo.getTarget() != null || yo.erguido > 0 || yo.accion() != 0 || !yo.onGround() || yo.random.nextInt(reducedTickDelay(20)) != 0) {
				return false;
			}
			yo.nido = null;
			for (BlockPos p : BlockPos.betweenClosed(yo.blockPosition().offset(-7, -1, -7), yo.blockPosition().offset(7, 1, 7))) {   // el más cercano
				BlockState b = yo.level().getBlockState(p);
				if (conTermitas(b) && (b.is(BlockTags.LOGS) || yo.level().getBlockState(p.above()).isAir()) && (yo.nido == null || p.distSqr(yo.blockPosition()) < yo.nido.distSqr(yo.blockPosition()))) {
					yo.nido = p.immutable();
				}
			}
			if (yo.nido == null) {
				yo.saciado = 100;
			}
			return yo.nido != null;
		}

		@Override
		public void start() {
			this.ticks = 0;
			Tamandua.this.cavando = 0;
			Tamandua.this.getNavigation().moveTo(Tamandua.this.nido.getX() + 0.5, Tamandua.this.nido.getY(), Tamandua.this.nido.getZ() + 0.5, 1.0);
		}

		@Override public boolean requiresUpdateEveryTick() { return true; }

		@Override
		public boolean canContinueToUse() {
			Tamandua yo = Tamandua.this;
			return yo.nido != null && yo.hurtTime == 0 && yo.erguido <= 0 && yo.getTarget() == null && this.ticks < 220 && yo.cavando < 240 && conTermitas(yo.level().getBlockState(yo.nido));
		}

		@Override
		public void tick() {
			Tamandua yo = Tamandua.this;
			Vec3 n = Vec3.atCenterOf(yo.nido);
			ServerLevel sl = (ServerLevel) yo.level();
			if (yo.cavando == 0) {
				this.ticks++;
				if (yo.position().distanceToSqr(n.x, yo.getY(), n.z) < 1.9) {
					yo.getNavigation().stop();
					yo.cavando = 1;
				} else if (yo.getNavigation().isDone()) {
					yo.getMoveControl().setWantedPosition(n.x, yo.getY(), n.z, 1.0);
				}
				return;
			}
			int t = yo.cavando++;
			yo.getNavigation().stop();
			float g = (float) (Math.atan2(n.z - yo.getZ(), n.x - yo.getX()) * 180 / Math.PI) - 90F;
			yo.setYRot(g);
			yo.yBodyRot = g;
			yo.yHeadRot = g;
			BlockState b = yo.level().getBlockState(yo.nido);
			Vec3 boca = yo.position().add(Vec3.directionFromRotation(0, g).scale(0.75));
			if (t == 1 || t == 25 || t == 49) {
				sl.broadcastEntityEvent(yo, EVENTO_ATAQUE);
			}
			if (t < 85 && t % 8 == 4) {
				sl.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, b), boca.x, yo.getY() + 0.25, boca.z, 8, 0.1, 0.1, 0.1, 0.05);
				yo.playSound(b.getSoundType().getHitSound(), 0.5F, 0.9F);
			}
			if (t >= 90 && (t - 90) % 60 == 0 && t < 210) {
				yo.animacionEspecial(ESP_LENGUA);
			}
			if (t > 90 && t % 10 == 0) {   // las termitas, que salen a ver qué pasa
				sl.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.MUD.defaultBlockState()), boca.x, yo.getY() + 0.1, boca.z, 4, 0.12, 0.02, 0.12, 0.0);
				yo.playSound(SoundEvents.SNIFFER_SNIFFING, 0.35F, 1.7F);
			}
			if (t == 230) {
				yo.heal(4.0F);
				yo.saciado = 2400 + yo.random.nextInt(2400);
				if (yo.random.nextInt(3) == 0) {
					yo.spawnAtLocation(sl, new ItemStack(ModItems.GUSANO));
				}
			}
		}

		@Override
		public void stop() {
			Tamandua.this.cavando = 0;
			Tamandua.this.nido = null;
			Tamandua.this.saciado = Math.max(Tamandua.this.saciado, 200);
		}
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 18) {
			this.empezarAccion(ESCARBAR, 120);
		} else if (dado < 32) {
			this.empezarAccion(SIESTA, 206);
		} else if (dado < 52) {
			this.empezarAccion(OTEAR, 100);
		} else if (dado < 68) {
			this.empezarAccion(RASCARSE, 90);
		} else if (dado < 92) {
			this.empezarAccion(OLFATEAR, 92);
		} else {
			this.empezarAccion(ESTIRARSE, 80);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == ESCARBAR && pasados % 12 == 6) {
				BlockState suelo = level.getBlockState(this.blockPosition().below());
				if (!suelo.isAir()) {
					level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, suelo), this.getX() + this.getLookAngle().x * 0.6, this.getY() + 0.1, this.getZ() + this.getLookAngle().z * 0.6, 8, 0.2, 0.05, 0.2, 0.05);
				}
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 48 ? 0 : dado < 72 ? 1 : dado < 90 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.0; case 2 -> 0.95; case 3 -> 0.98; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.saciado > 0) {
			this.saciado--;
		}
		if (this.erguido > 0) {
			this.erguido--;
		} else if (this.tickCount % 10 == 0 && !this.isBaby() && !this.agarrado() && this.cavando == 0) {
			Player p = level.getNearestPlayer(this, 2.5);
			if (p != null && !p.isSpectator() && !p.isShiftKeyDown() && !this.isFood(p.getMainHandItem())) {
				this.plantarse(50);
			}
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ModItems.GUSANO) || s.is(ModItems.GRILLO);
	}
}
