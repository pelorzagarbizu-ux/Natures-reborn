package es.animales.entity;

import java.util.Comparator;
import java.util.EnumSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.entity.animal.Animal;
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
 * Escarabajo pelotero: hace una bola, la empuja con las patas de atrás y la entierra. Donde la entierra, crece hierba. Eso si no se la roban.
 */
public class EscarabajoPelotero extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(null, SoundEvents.SILVERFISH_HURT, SoundEvents.SILVERFISH_DEATH, null, 1.3F, 0.03F);
	public static final int BAILAR = 1, LIMPIAR_ANTENA = 2, ABRIR_ELITROS = 3, ESCARBAR = 4, ESTIRAR_PATAS = 5, DORMIR = 6;
	public static final int ESP_AMASAR = 0;
	private static final int HECHA = 80;
	private int bola, espera = 100;

	public EscarabajoPelotero(final EntityType<? extends EscarabajoPelotero> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 6.0).add(Attributes.MOVEMENT_SPEED, 0.16).add(Attributes.ARMOR, 6.0);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	public boolean conBola() { return this.bola >= HECHA; }

	/** Para las pruebas: a por la bola ya. */
	public void impaciente() { this.espera = 0; }

	/** Dos: empujando la bola del revés. Tres: lo gorda que está. */
	@Override
	protected float objetivoValor(final int i) {
		return i == 2 ? (this.bola > 0 ? 1.0F : 0.0F) : i == 3 ? Math.min(1.0F, this.bola / (float) HECHA) : 0.0F;
	}

	private boolean enTierra() { return this.level().getBlockState(this.blockPosition().below()).is(BlockTags.DIRT) || this.level().getBlockState(this.blockPosition().below()).is(BlockTags.SAND); }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(4, new BolaGoal());
	}

	/** Bajo tierra con ella: el suelo lo agradece. */
	public void enterrar(final ServerLevel level) {
		this.bola = 0;
		this.espera = 1200 + this.random.nextInt(1200);
		BlockPos p = this.blockPosition();
		BlockState suelo = level.getBlockState(p.below());
		level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, suelo.isAir() ? Blocks.DIRT.defaultBlockState() : suelo), this.getX(), this.getY() + 0.1, this.getZ(), 20, 0.3, 0.1, 0.3, 0.05);
		level.sendParticles(ParticleTypes.HAPPY_VILLAGER, this.getX(), this.getY() + 0.4, this.getZ(), 5, 0.4, 0.2, 0.4, 0);
		this.playSound(SoundEvents.GRAVEL_BREAK, 0.6F, 0.9F);
		if (Util.griefing(level)) {
			for (int k = 0; k < 6; k++) {
				BlockPos q = p.offset(this.random.nextInt(3) - 1, 0, this.random.nextInt(3) - 1);
				BlockState brote = (this.random.nextInt(4) == 0 ? Blocks.DANDELION : Blocks.SHORT_GRASS).defaultBlockState();
				if (level.getBlockState(q).isAir() && brote.canSurvive(level, q)) {
					level.setBlockAndUpdate(q, brote);
				}
			}
		}
	}

	@Override
	public boolean hurtServer(final ServerLevel level, final DamageSource source, final float damage) {
		boolean golpe = super.hurtServer(level, source, damage);
		if (golpe && this.bola > 0) {   // la suelta y sale corriendo
			this.bola = 0;
			this.espera = 600;
		}
		return golpe;
	}

	@Override protected void guardarPropio(final ValueOutput out) { out.putInt("bola", this.bola); }
	@Override protected void leerPropio(final ValueInput in) { this.bola = in.getIntOr("bola", 0); }

	private final class BolaGoal extends Goal {
		private @Nullable Animal vaca;
		private @Nullable Vec3 destino;
		private int ticks;

		BolaGoal() { this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK, Flag.JUMP)); }

		@Override
		public boolean canUse() {
			EscarabajoPelotero yo = EscarabajoPelotero.this;
			if (yo.isBaby() || !yo.onGround() || yo.isInWater()) {
				return false;
			}
			if (yo.bola > 0) {
				return true;
			}
			if (yo.espera > 0) {
				return false;
			}
			yo.espera = 200;
			this.vaca = Util.cerca(yo, Animal.class, 12).stream().filter(a -> a.getBbWidth() >= 0.85F).min(Comparator.comparingDouble(yo::distanceToSqr)).orElse(null);
			return this.vaca != null || yo.enTierra();
		}

		@Override public void start() { this.ticks = 0; this.destino = null; EscarabajoPelotero.this.terminarAccion(); }
		@Override public boolean requiresUpdateEveryTick() { return true; }

		@Override
		public boolean canContinueToUse() {
			EscarabajoPelotero yo = EscarabajoPelotero.this;
			return this.ticks < 900 && !yo.isInWater() && yo.hurtTime == 0 && (yo.bola > 0 || this.ticks < 300 && yo.espera <= 200);
		}

		@Override
		public void tick() {
			EscarabajoPelotero yo = EscarabajoPelotero.this;
			if (!(yo.level() instanceof ServerLevel level)) {
				return;
			}
			this.ticks++;
			if (yo.bola == 0) {   // donde hay vacas hay material
				if (this.vaca != null && this.vaca.isAlive() && yo.distanceToSqr(this.vaca) > 7 && this.ticks < 280) {
					if (this.ticks % 10 == 1) {
						yo.getNavigation().moveTo(this.vaca, 1.2);
					}
					return;
				}
				if (yo.espera <= 200) {
					yo.getNavigation().stop();
					yo.bola = 1;
					this.ticks = 0;
					yo.animacionEspecial(ESP_AMASAR);
				}
				return;
			}
			if (yo.bola < HECHA) {
				yo.getNavigation().stop();
				yo.bola++;
				if (yo.bola % 10 == 0) {
					yo.playSound(SoundEvents.GRAVEL_HIT, 0.3F, 1.3F);
				}
				return;
			}
			if (this.destino == null) {
				this.destino = DefaultRandomPos.getPos(yo, 12, 3);
				if (this.destino != null && this.destino.distanceToSqr(yo.position()) < 16 && this.ticks < 200) {
					this.destino = null;
				}
			} else if (this.ticks % 10 == 0) {
				yo.getNavigation().moveTo(this.destino.x, this.destino.y, this.destino.z, 0.8);
			}
			if (this.ticks > 100 && this.destino != null && (yo.position().distanceToSqr(this.destino) < 3 || yo.getNavigation().isDone()) || this.ticks > 700) {
				yo.enterrar(level);
			}
		}
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 20) {
			this.empezarAccion(BAILAR, 100);
		} else if (dado < 40) {
			this.empezarAccion(LIMPIAR_ANTENA, 100);
		} else if (dado < 58) {
			this.empezarAccion(ABRIR_ELITROS, 90);
		} else if (dado < 76) {
			this.empezarAccion(ESCARBAR, 110);
		} else if (dado < 88) {
			this.empezarAccion(ESTIRAR_PATAS, 110);
		} else {
			this.empezarAccion(DORMIR, 170);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == ABRIR_ELITROS && pasados == 18) {
			this.playSound(SoundEvents.BEE_LOOP, 0.25F, 0.9F);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 50 ? 0 : dado < 74 ? 1 : dado < 92 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 0.9; case 2 -> 1.1; case 3 -> 1.0; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.espera > 0) {
			this.espera--;
		}
		if (this.conBola() && this.tickCount % 20 == 0 && this.random.nextInt(4) == 0) {   // los hay con mucha cara
			for (EscarabajoPelotero o : Util.cerca(this, EscarabajoPelotero.class, 1.2)) {
				if (!o.isBaby() && o.bola == 0 && o.espera <= 600) {
					o.bola = this.bola;
					this.bola = 0;
					this.espera = 700;
					o.llamar("grito", 0.7F);
					break;
				}
			}
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.WHEAT) || s.is(Items.BEETROOT);
	}
}
