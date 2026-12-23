package es.animales.entity;

import es.animales.ModItems;
import java.util.EnumSet;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

/**
 * Mantis: se balancea como una hoja, muda al color de lo que tiene debajo y caza de un zarpazo.
 */
public class Mantis extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(null, SoundEvents.SILVERFISH_HURT, SoundEvents.SILVERFISH_DEATH, null, 1.4F, 0.03F);
	public static final int BALANCEARSE = 1, LIMPIAR_NAVAJA = 2, ZARPAZOS = 3, LADEAR_CABEZA = 4, VENTILAR_ALAS = 5, PEINAR_ANTENA = 6;
	public static final int ESP_AMENAZA = 0;
	private int saciado = 400, emboscada, espera = 200;

	public Mantis(final EntityType<? extends Mantis> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 6.0).add(Attributes.MOVEMENT_SPEED, 0.19).add(Attributes.ATTACK_DAMAGE, 3.0).add(Attributes.FALL_DAMAGE_MULTIPLIER, 0.0);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected double velocidadAtaque() { return 1.5; }
	public boolean alAcecho() { return this.emboscada > 0; }

	/** 1: camuflada, balanceándose. 2: cae con las alas abiertas. */
	@Override
	protected float objetivoValor(final int i) {
		return i == 1 && this.emboscada > 0 && this.onGround() || i == 2 && !this.onGround() && this.getDeltaMovement().y < -0.12 && !this.isInWater() ? 1.0F : 0.0F;
	}

	private static boolean bichito(final LivingEntity e) {
		return e instanceof Mariposa || e instanceof Libelula || e instanceof GrilloCueva || e instanceof net.minecraft.world.entity.monster.Silverfish || e instanceof net.minecraft.world.entity.monster.Endermite;
	}

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(4, new EmboscadaGoal());
		this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Mob.class, 10, true, false,
			(e, l) -> !this.isBaby() && this.saciado <= 0 && bichito(e) && this.distanceTo(e) < (this.emboscada > 0 ? 3.5F : 7F)));
	}

	/** El color de lo que tiene alrededor: verde entre hierba y hojas, parda en tierra, arena o madera, rosa entre flores. La oscura no cambia. */
	public int colorDelSitio() {
		if (this.variante() == 3) {
			return 3;
		}
		BlockPos p = this.blockPosition();
		for (BlockPos f : BlockPos.betweenClosed(p.offset(-1, 0, -1), p.offset(1, 1, 1))) {
			if (this.level().getBlockState(f).is(BlockTags.FLOWERS)) {
				return 2;
			}
		}
		BlockState suelo = this.level().getBlockState(p.below());
		return suelo.is(Blocks.GRASS_BLOCK) || suelo.is(BlockTags.LEAVES) || suelo.is(Blocks.MOSS_BLOCK) ? 0
			: suelo.is(BlockTags.DIRT) || suelo.is(BlockTags.SAND) || suelo.is(BlockTags.LOGS) || suelo.is(BlockTags.PLANKS) ? 1 : this.variante();
	}

	/** Para las pruebas: que se ponga al acecho ya. */
	public void saltarEspera() { this.espera = 0; }

	@Override
	protected void alVerObjetivo(final LivingEntity objetivo) {
		if (objetivo.getBbWidth() > this.getBbWidth()) {   // a los grandes les planta cara
			this.animacionEspecial(ESP_AMENAZA);
			this.playSound(SoundEvents.AZALEA_LEAVES_STEP, 0.6F, 1.6F);
		} else if (this.onGround()) {   // salta encima
			Vec3 d = objetivo.position().subtract(this.position()).multiply(1, 0, 1);
			if (d.lengthSqr() > 1) {
				d = d.normalize().scale(0.35);
				this.setDeltaMovement(this.getDeltaMovement().add(d.x, 0.25, d.z));
			}
		}
	}

	@Override
	protected void alGolpear(final ServerLevel level, final LivingEntity objetivo) {
		if (!objetivo.isAlive()) {
			this.saciado = 2400 + this.random.nextInt(2400);
			this.heal(3.0F);
		}
	}

	private final class EmboscadaGoal extends Goal {
		private int dura;

		EmboscadaGoal() { this.setFlags(EnumSet.of(Flag.MOVE, Flag.JUMP)); }

		@Override
		public boolean canUse() {
			Mantis yo = Mantis.this;
			return yo.espera <= 0 && !yo.isBaby() && yo.onGround() && yo.getTarget() == null && !yo.isInWater();
		}

		@Override
		public void start() {
			Mantis.this.terminarAccion();
			Mantis.this.getNavigation().stop();
			Mantis.this.emboscada = 1;
			this.dura = 300 + Mantis.this.random.nextInt(500);
		}

		@Override
		public boolean canContinueToUse() { return Mantis.this.emboscada < this.dura && Mantis.this.getTarget() == null && Mantis.this.hurtTime == 0; }

		@Override
		public void tick() {
			Mantis yo = Mantis.this;
			yo.getNavigation().stop();
			yo.emboscada += 2;
			if (yo.emboscada > 100 && yo.emboscada % 40 == 1) {   // ya lleva un rato: toma el color
				int c = yo.colorDelSitio();
				if (c != yo.variante()) {
					yo.fijarVariante(c);
				}
			}
		}

		@Override
		public void stop() {
			Mantis.this.emboscada = 0;
			Mantis.this.espera = 300 + Mantis.this.random.nextInt(500);
		}
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 20) {
			this.empezarAccion(BALANCEARSE, 140);
		} else if (dado < 42) {
			this.empezarAccion(LIMPIAR_NAVAJA, 110);
		} else if (dado < 56) {
			this.empezarAccion(ZARPAZOS, 78);
		} else if (dado < 76) {
			this.empezarAccion(LADEAR_CABEZA, 92);
		} else if (dado < 86) {
			this.empezarAccion(VENTILAR_ALAS, 90);
		} else {
			this.empezarAccion(PEINAR_ANTENA, 104);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 50 ? 0 : dado < 78 ? 1 : dado < 90 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.0; case 2 -> 0.95; case 3 -> 1.12; default -> 1.0; };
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
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ModItems.GRILLO);
	}
}
