package es.animales.entity;

import java.util.EnumSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.damagesource.DamageSource;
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
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

/**
 * Hormiga cortahojas: del árbol al hormiguero y del hormiguero al árbol, en fila y con un trozo de hoja a cuestas. Con las hojas cultivan setas.
 */
public class HormigaCortahojas extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(null, SoundEvents.SILVERFISH_HURT, SoundEvents.SILVERFISH_DEATH, null, 1.9F, 0.0F);
	public static final int TANTEAR = 1, LIMPIAR_ANTENA = 2, AFILAR_MANDIBULAS = 3, EMPINARSE = 4, AVISAR = 5, DESCANSAR = 6;
	public static final int ESP_CORTAR = 0;
	private static final int VIAJES = 12;
	private @Nullable BlockPos nido, hoja;
	private boolean cargada;
	private int viajes, espera = 40;

	public HormigaCortahojas(final EntityType<? extends HormigaCortahojas> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 4.0).add(Attributes.MOVEMENT_SPEED, 0.2).add(Attributes.ATTACK_DAMAGE, 1.0);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean defiendeEnGrupo() { return true; }

	public boolean cargada() { return this.cargada; }
	public int viajes() { return this.viajes; }
	public @Nullable BlockPos nido() { return this.nido; }

	/** Para las pruebas: a trabajar ya. */
	public void impaciente() { this.espera = 0; }

	@Override
	protected float objetivoValor(final int i) { return i == 2 && this.cargada ? 1.0F : 0.0F; }

	private static boolean sirve(final Level level, final BlockPos p) {
		BlockState b = level.getBlockState(p);
		return b.is(BlockTags.LEAVES) || b.is(BlockTags.SMALL_FLOWERS) || b.is(Blocks.SHORT_GRASS) || b.is(Blocks.FERN);
	}

	/** Todas las de un hormiguero comparten nido y planta: por eso acaban yendo en fila. */
	private void organizarse() {
		for (HormigaCortahojas o : Util.cerca(this, HormigaCortahojas.class, 16)) {
			if (o.nido != null && this.nido == null) {
				this.nido = o.nido;
			}
			if (o.hoja != null && o.nido != null && o.nido.equals(this.nido) && sirve(this.level(), o.hoja)) {
				this.hoja = o.hoja;
				return;
			}
		}
		if (this.nido == null) {
			this.nido = this.blockPosition();
		}
		double mejor = Double.MAX_VALUE;
		this.hoja = null;
		for (BlockPos p : BlockPos.betweenClosed(this.nido.offset(-10, -2, -10), this.nido.offset(10, 2, 10))) {
			double d = p.distSqr(this.nido);
			if (d >= 9 && d < mejor && sirve(this.level(), p)) {
				mejor = d;
				this.hoja = p.immutable();
			}
		}
	}

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(4, new CosechaGoal());
	}

	@Override
	public boolean hurtServer(final ServerLevel level, final DamageSource source, final float damage) {
		boolean golpe = super.hurtServer(level, source, damage);
		if (golpe) {
			this.cargada = false;
		}
		return golpe;
	}

	@Override
	protected void guardarPropio(final ValueOutput out) {
		out.storeNullable("nido", BlockPos.CODEC, this.nido);
		out.putBoolean("cargada", this.cargada);
		out.putInt("viajes", this.viajes);
	}

	@Override
	protected void leerPropio(final ValueInput in) {
		this.nido = in.read("nido", BlockPos.CODEC).orElse(null);
		this.cargada = in.getBooleanOr("cargada", false);
		this.viajes = in.getIntOr("viajes", 0);
	}

	private void entregar(final ServerLevel level) {
		this.cargada = false;
		this.viajes++;
		level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.OAK_LEAVES.defaultBlockState()), this.getX(), this.getY() + 0.2, this.getZ(), 6, 0.1, 0.05, 0.1, 0.02);
		if (this.viajes % VIAJES == 0) {   // la cosecha del huerto: una seta
			BlockState seta = Blocks.BROWN_MUSHROOM.defaultBlockState();
			if (Util.griefing(level) && level.getBlockState(this.nido).isAir() && seta.canSurvive(level, this.nido)) {
				level.setBlockAndUpdate(this.nido, seta);
			} else {
				this.spawnAtLocation(level, new ItemStack(Items.BROWN_MUSHROOM));
			}
		}
	}

	private final class CosechaGoal extends Goal {
		private int ticks, corte;

		CosechaGoal() { this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK)); }

		@Override
		public boolean canUse() {
			HormigaCortahojas yo = HormigaCortahojas.this;
			if (yo.espera > 0 || yo.isBaby() || yo.getTarget() != null || !yo.onGround() || yo.isInWater()) {
				return false;
			}
			if (yo.nido != null && yo.nido.distSqr(yo.blockPosition()) > 900) {   // se ha perdido: funda otro
				yo.nido = null;
				yo.hoja = null;
			}
			if (yo.nido == null || yo.hoja == null || !sirve(yo.level(), yo.hoja)) {
				yo.organizarse();
			}
			yo.espera = yo.hoja == null ? 300 : 10;
			return yo.hoja != null || yo.cargada;
		}

		@Override public void start() { this.ticks = this.corte = 0; HormigaCortahojas.this.terminarAccion(); }
		@Override public boolean requiresUpdateEveryTick() { return true; }

		@Override
		public boolean canContinueToUse() {
			HormigaCortahojas yo = HormigaCortahojas.this;
			return this.ticks < 500 && yo.getTarget() == null && yo.hurtTime == 0 && !yo.isInWater() && yo.nido != null && (yo.cargada || yo.hoja != null);
		}

		@Override
		public void tick() {
			HormigaCortahojas yo = HormigaCortahojas.this;
			BlockPos meta = yo.cargada ? yo.nido : yo.hoja;
			if (meta == null || !(yo.level() instanceof ServerLevel level)) {
				return;
			}
			this.ticks++;
			if (this.corte > 0) {
				yo.getNavigation().stop();
				yo.getLookControl().setLookAt(Vec3.atCenterOf(meta));
				if (--this.corte == 12) {
					yo.cargada = true;
					this.corte = 0;
					this.ticks = 0;
					yo.playSound(SoundEvents.AZALEA_LEAVES_BREAK, 0.4F, 1.6F);
				} else if (this.corte % 8 == 0) {
					yo.playSound(SoundEvents.AZALEA_LEAVES_HIT, 0.2F, 1.9F);
					level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, level.getBlockState(meta)), yo.getX(), yo.getY() + 0.3, yo.getZ(), 3, 0.1, 0.1, 0.1, 0.02);
				}
				return;
			}
			Vec3 m = Vec3.atBottomCenterOf(meta).subtract(yo.position());
			if (m.horizontalDistanceSqr() < (yo.cargada ? 1.0 : 2.4) && Math.abs(m.y) < 3) {
				if (yo.cargada) {
					yo.entregar(level);
					this.ticks = 0;
				} else if (sirve(level, meta)) {
					this.corte = 56;
					yo.animacionEspecial(ESP_CORTAR);
				} else {
					yo.hoja = null;
				}
			} else if (this.ticks % 10 == 1) {
				yo.getNavigation().moveTo(meta.getX() + 0.5, yo.cargada ? meta.getY() : Math.min(meta.getY(), yo.getY() + 1), meta.getZ() + 0.5, 1.0);
			}
		}

		@Override
		public void stop() {
			HormigaCortahojas yo = HormigaCortahojas.this;
			if (this.ticks >= 500) {   // no hay camino: se busca otra planta
				yo.hoja = null;
			}
			yo.getNavigation().stop();
			yo.espera = 60;
		}
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 24) {
			this.empezarAccion(TANTEAR, 90);
		} else if (dado < 44) {
			this.empezarAccion(LIMPIAR_ANTENA, 100);
		} else if (dado < 60) {
			this.empezarAccion(AFILAR_MANDIBULAS, 72);
		} else if (dado < 76) {
			this.empezarAccion(EMPINARSE, 96);
		} else if (dado < 90) {
			this.empezarAccion(AVISAR, 80);
		} else {
			this.empezarAccion(DESCANSAR, 150);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 52 ? 0 : dado < 76 ? 1 : dado < 94 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.1; case 2 -> 0.9; case 3 -> 1.0; default -> 1.0; };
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
		return s.is(ItemTags.LEAVES) || s.is(Items.BROWN_MUSHROOM);
	}
}
