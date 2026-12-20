package es.animales.entity;

import es.animales.entity.ai.AccionQuietaGoal;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import es.animales.port.ValueInput;
import es.animales.port.ValueOutput;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

/**
 * Castor: neutral y anfibio. Vive en familia en una madriguera junto a su presa. De noche trabaja: roe árboles
 * cercanos (suelta troncos y ramas) y repara los huecos de la presa; de día duerme en la madriguera.
 * Si le atacan da un coletazo en el agua y los castores cercanos se sumergen.
 */
public class Castor extends AnimalBase {
	public static final int ESP_COLETAZO = 0;
	public static final int ESP_ROER = 1;
	/** Tipos de bloque de la presa. */
	public static final BlockState[] BLOQUES = { Blocks.OAK_LOG.defaultBlockState(), Blocks.MUD.defaultBlockState(),
		Blocks.PACKED_MUD.defaultBlockState(), Blocks.OAK_LEAVES.defaultBlockState().setValue(net.minecraft.world.level.block.LeavesBlock.PERSISTENT, true),
		Blocks.SPRUCE_LOG.defaultBlockState() };
	private static final EntityDataAccessor<Boolean> DATA_DORMIDO = SynchedEntityData.defineId(Castor.class, EntityDataSerializers.BOOLEAN);
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.FOX_SNIFF, SoundEvents.FOX_HURT, SoundEvents.FOX_DEATH, null, 0.75F, 0.0F);

	private @Nullable BlockPos hogar;
	private final List<BlockPos> presa = new ArrayList<>();
	private final List<Integer> tipos = new ArrayList<>();
	private int sumergido;

	public Castor(final EntityType<? extends Castor> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return net.minecraft.world.entity.Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 14.0).add(Attributes.MOVEMENT_SPEED, 0.22)
			.add(Attributes.ATTACK_DAMAGE, 3.0);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean anfibio() { return true; }

	@Override
	protected void defineSynchedData(final SynchedEntityData.Builder b) {
		super.defineSynchedData(b);
		b.define(DATA_DORMIDO, false);
	}

	public boolean dormido() { return this.entityData.get(DATA_DORMIDO); }

	/** La presa que cuida esta familia: posiciones y tipo de bloque (índice en BLOQUES). */
	public void asignarPresa(final BlockPos hogar, final List<BlockPos> posiciones, final List<Integer> tipos) {
		this.hogar = hogar.immutable();
		this.presa.clear();
		this.presa.addAll(posiciones);
		this.tipos.clear();
		this.tipos.addAll(tipos);
	}

	public @Nullable BlockPos hogar() { return this.hogar; }

	@Override
	protected void guardarPropio(final ValueOutput out) {
		if (this.hogar != null) {
			out.store("hogar", BlockPos.CODEC, this.hogar);
		}
		out.store("presa", BlockPos.CODEC.listOf(), List.copyOf(this.presa));
		out.store("tipos", Codec.INT.listOf(), List.copyOf(this.tipos));
	}

	@Override
	protected void leerPropio(final ValueInput in) {
		this.hogar = in.read("hogar", BlockPos.CODEC).orElse(null);
		this.presa.clear();
		this.tipos.clear();
		in.read("presa", BlockPos.CODEC.listOf()).ifPresent(this.presa::addAll);
		in.read("tipos", Codec.INT.listOf()).ifPresent(this.tipos::addAll);
		while (this.tipos.size() < this.presa.size()) {
			this.tipos.add(1);
		}
	}

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(5, new RepararGoal());
		this.goalSelector.addGoal(6, new RoerGoal());
		this.goalSelector.addGoal(6, new VolverACasaGoal());
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, ESP_COLETAZO, 20, 900, m -> m.isInWater(), m -> {}));
	}

	@Override
	protected void customServerAiStep() {
		super.customServerAiStep();
		final ServerLevel level = (ServerLevel) this.level();
		double talla = this.variante() == 1 ? 1.1 : this.variante() == 3 ? 0.9 : 1.0;
		net.minecraft.world.entity.ai.attributes.AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		boolean dia = Util.esDeDia(level);
		boolean enCasa = this.hogar != null && this.blockPosition().closerThan(this.hogar, 2.5);
		boolean dormir = dia && (enCasa || this.hogar == null && this.random.nextInt(10) == 0 && !this.isInWater())
			&& this.getTarget() == null && !this.isTame();
		if (dormir != this.dormido() && (dormir ? this.random.nextInt(40) == 0 : true)) {
			this.entityData.set(DATA_DORMIDO, dormir);
		}
		if (this.sumergido > 0) {
			this.sumergido--;
			if (this.isInWater()) {
				this.setDeltaMovement(this.getDeltaMovement().add(0, -0.04, 0));
			}
		}
	}

	@Override
	public boolean isImmobile() {
		return super.isImmobile() || this.dormido();
	}

	@Override
	public boolean hurt(final DamageSource source, final float damage) {
		if (!(this.level() instanceof ServerLevel level)) {
			return super.hurt(source, damage);
		}
		this.entityData.set(DATA_DORMIDO, false);
		boolean r = super.hurt(source, damage);
		if (r && this.isAlive()) {
			// coletazo de alarma: todos los castores cercanos se sumergen
			this.animacionEspecial(ESP_COLETAZO);
			this.playSound(SoundEvents.FISHING_BOBBER_SPLASH, 1.5F, 0.6F);
			level.sendParticles(ParticleTypes.SPLASH, this.getX(), this.getY() + 0.3, this.getZ(), 30, 0.5, 0.1, 0.5, 0.2);
			for (Castor c : Util.cerca(this, Castor.class, 12)) {
				c.entityData.set(DATA_DORMIDO, false);
				c.sumergido = 120;
				if (!c.isInWater()) {
					BlockPos agua = c.buscarAgua(8);
					if (agua != null) {
						c.getNavigation().moveTo(agua.getX() + 0.5, agua.getY(), agua.getZ() + 0.5, 1.5);
					}
				}
			}
		}
		return r;
	}

	private @Nullable BlockPos buscarAgua(final int r) {
		BlockPos base = this.blockPosition();
		for (BlockPos p : BlockPos.betweenClosed(base.offset(-r, -2, -r), base.offset(r, 1, r))) {
			if (this.level().getFluidState(p).isSource()) {
				return p.immutable();
			}
		}
		return null;
	}

	@Override
	protected float objetivoValor(final int i) {
		return switch (i) {
			case 1 -> this.dormido() ? 1.0F : 0.0F;
			case 2 -> this.isInWater() ? 1.0F : 0.0F;
			default -> 0.0F;
		};
	}

	// ---- acciones propias (generadas por tools/gen/acciones.py) ----
	public static final int ERGUIRSE = 1, LIMPIARSE = 2, MASTICAR = 3, OLFATEAR = 4, RASCARSE = 5, SACUDIRSE = 6;

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 18 && this.onGround() && this.getTarget() == null && !this.isInWater() && !this.dormido()) {
			this.empezarAccion(ERGUIRSE, 110);
		} else if (dado >= 18 && dado < 36 && this.onGround() && this.getTarget() == null && !this.isInWater() && !this.dormido()) {
			this.empezarAccion(LIMPIARSE, 100);
		} else if (dado >= 36 && dado < 52 && this.onGround() && this.getTarget() == null && !this.isInWater() && !this.dormido()) {
			this.empezarAccion(MASTICAR, 100);
		} else if (dado >= 52 && dado < 74 && this.onGround() && this.getTarget() == null && !this.isInWater() && !this.dormido()) {
			this.empezarAccion(OLFATEAR, 90);
		} else if (dado >= 74 && dado < 88 && this.onGround() && this.getTarget() == null && !this.isInWater() && !this.dormido()) {
			this.empezarAccion(RASCARSE, 100);
		} else if (dado >= 88 && dado < 102 && this.onGround() && this.getTarget() == null && !this.isInWater() && !this.dormido()) {
			this.empezarAccion(SACUDIRSE, 60);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 42 ? 0 : dado < 72 ? 1 : dado < 90 ? 2 : 3; }

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.STICK) || s.is(Items.APPLE);
	}

	/** Primer bloque de la presa que falta, o null. */
	private int hueco() {
		for (int i = 0; i < this.presa.size(); i++) {
			BlockState s = this.level().getBlockState(this.presa.get(i));
			if (s.isAir() || (s.getBlock() instanceof net.minecraft.world.level.block.LiquidBlock)) {
				return i;
			}
		}
		return -1;
	}

	/** Va hasta el hueco de la presa y lo tapa con troncos, barro o ramas. */
	private class RepararGoal extends Goal {
		private int indice = -1;
		private int ticks;

		RepararGoal() { this.setFlags(EnumSet.of(Flag.MOVE)); }

		@Override
		public boolean canUse() {
			if (Castor.this.presa.isEmpty() || Castor.this.isBaby() || Castor.this.dormido() || Castor.this.random.nextInt(60) != 0
					|| !(Castor.this.level() instanceof ServerLevel sl) || !Util.griefing(sl)) {
				return false;
			}
			this.indice = Castor.this.hueco();
			return this.indice >= 0;
		}

		@Override
		public void start() {
			this.ticks = 0;
			BlockPos p = Castor.this.presa.get(this.indice);
			Castor.this.getNavigation().moveTo(p.getX() + 0.5, p.getY(), p.getZ() + 0.5, 1.1);
		}

		@Override
		public boolean canContinueToUse() {
			return this.ticks < 300 && this.indice >= 0 && Castor.this.getTarget() == null;
		}

		@Override
		public void tick() {
			this.ticks++;
			BlockPos p = Castor.this.presa.get(this.indice);
			if (Castor.this.position().distanceTo(Vec3.atCenterOf(p)) < 2.6) {
				Castor.this.getNavigation().stop();
				Castor.this.getLookControl().setLookAt(Vec3.atCenterOf(p));
				if (this.ticks % 20 == 0) {
					Castor.this.animacionEspecial(ESP_ROER);
				}
				if (this.ticks > 40 && Castor.this.level() instanceof ServerLevel sl) {
					BlockState b = BLOQUES[Math.min(BLOQUES.length - 1, Castor.this.tipos.get(this.indice))];
					sl.setBlockAndUpdate(p, b);
					sl.playSound(null, p, b.getSoundType().getPlaceSound(), net.minecraft.sounds.SoundSource.BLOCKS, 1.0F, 0.9F);
					sl.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, b), p.getX() + 0.5, p.getY() + 0.5, p.getZ() + 0.5,
						12, 0.3, 0.3, 0.3, 0.1);
					this.indice = Castor.this.hueco();
					this.ticks = 0;
				}
			} else if (Castor.this.getNavigation().isDone()) {
				Castor.this.getNavigation().moveTo(p.getX() + 0.5, p.getY(), p.getZ() + 0.5, 1.1);
			}
		}
	}

	/** Busca un árbol cerca de casa, lo roe un rato y lo tumba: suelta un tronco y ramas. */
	private class RoerGoal extends Goal {
		private @Nullable BlockPos tronco;
		private int ticks;

		RoerGoal() { this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK)); }

		@Override
		public boolean canUse() {
			if (Castor.this.isBaby() || Castor.this.dormido() || Castor.this.random.nextInt(400) != 0 || Util.esDeDia(Castor.this.level())
					&& !Castor.this.isTame()) {
				return false;
			}
			BlockPos base = Castor.this.hogar != null ? Castor.this.hogar : Castor.this.blockPosition();
			for (BlockPos p : BlockPos.betweenClosed(base.offset(-10, -2, -10), base.offset(10, 3, 10))) {
				BlockState s = Castor.this.level().getBlockState(p);
				if (s.is(BlockTags.LOGS) && Castor.this.level().getBlockState(p.below()).is(BlockTags.DIRT)) {
					this.tronco = p.immutable();
					return true;
				}
			}
			return false;
		}

		@Override
		public void start() {
			this.ticks = 0;
			Castor.this.getNavigation().moveTo(this.tronco.getX() + 0.5, this.tronco.getY(), this.tronco.getZ() + 0.5, 1.0);
		}

		@Override
		public boolean canContinueToUse() {
			return this.tronco != null && this.ticks < 400 && Castor.this.getTarget() == null
				&& Castor.this.level().getBlockState(this.tronco).is(BlockTags.LOGS);
		}

		@Override
		public void tick() {
			this.ticks++;
			Vec3 c = Vec3.atBottomCenterOf(this.tronco);
			if (Castor.this.position().subtract(c).horizontalDistance() < 1.6) {
				Castor.this.getNavigation().stop();
				Castor.this.getLookControl().setLookAt(c.x, Castor.this.getEyeY(), c.z);
				if (this.ticks % 12 == 0) {
					Castor.this.animacionEspecial(ESP_ROER);
					Castor.this.playSound(es.animales.port.S.v(SoundEvents.AXE_STRIP), 0.6F, 1.4F);
				}
				if (this.ticks % 4 == 0 && Castor.this.level() instanceof ServerLevel sl) {
					sl.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, sl.getBlockState(this.tronco)),
						c.x, c.y + 0.4, c.z, 3, 0.2, 0.2, 0.2, 0.05);
				}
				if (this.ticks > 160 && Castor.this.level() instanceof ServerLevel sl) {
					if (Util.griefing(sl)) {
						BlockState s = sl.getBlockState(this.tronco);
						sl.destroyBlock(this.tronco, false, Castor.this);
						Castor.this.spawnAtLocation(new ItemStack(s.getBlock().asItem()));
						Castor.this.spawnAtLocation(new ItemStack(Items.STICK, 2 + Castor.this.random.nextInt(3)));
					} else {
						Castor.this.spawnAtLocation(new ItemStack(Items.STICK, 1 + Castor.this.random.nextInt(2)));
					}
					this.tronco = null;
				}
			} else if (Castor.this.getNavigation().isDone()) {
				Castor.this.getNavigation().moveTo(c.x, c.y, c.z, 1.0);
			}
		}
	}

	/** Al amanecer vuelve a la madriguera. */
	private class VolverACasaGoal extends Goal {
		VolverACasaGoal() { this.setFlags(EnumSet.of(Flag.MOVE)); }

		@Override
		public boolean canUse() {
			return Castor.this.hogar != null && !Castor.this.isTame() && Util.esDeDia(Castor.this.level())
				&& !Castor.this.blockPosition().closerThan(Castor.this.hogar, 2.5) && Castor.this.random.nextInt(40) == 0;
		}

		@Override
		public void start() {
			BlockPos h = Castor.this.hogar;
			Castor.this.getNavigation().moveTo(h.getX() + 0.5, h.getY(), h.getZ() + 0.5, 1.0);
		}

		@Override
		public boolean canContinueToUse() {
			return !Castor.this.getNavigation().isDone() && Castor.this.getTarget() == null;
		}
	}
}
