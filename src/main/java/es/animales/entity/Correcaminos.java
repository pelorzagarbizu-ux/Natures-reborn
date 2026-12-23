package es.animales.entity;

import es.animales.ModItems;
import java.util.EnumSet;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

/**
 * Correcaminos: casi no vuela porque no le hace falta. Caza escorpiones y, si te ve correr, se pica y te echa una carrera.
 */
public class Correcaminos extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.PARROT_AMBIENT, SoundEvents.PARROT_HURT, SoundEvents.PARROT_DEATH, null, 0.8F, 0.05F);
	public static final int OTEAR = 1, LEVANTAR_COLA = 2, PICOTEAR = 3, TOMAR_EL_SOL = 4, ALISARSE = 5, SACUDIR_PLUMAS = 6;
	public static final int ESP_SACUDIR_PRESA = 0;
	private int saciado = 600;

	public Correcaminos(final EntityType<? extends Correcaminos> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 8.0).add(Attributes.MOVEMENT_SPEED, 0.36).add(Attributes.ATTACK_DAMAGE, 3.0).add(Attributes.STEP_HEIGHT, 1.1).add(Attributes.FALL_DAMAGE_MULTIPLIER, 0.0);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected double velocidadHuida() { return 1.9; }
	@Override protected boolean leTeme(final AnimalBase cazador) { return !(cazador instanceof Escorpion); }

	@Override
	public boolean canBeAffected(final MobEffectInstance efecto) {
		return !efecto.is(MobEffects.POISON) && super.canBeAffected(efecto);
	}

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.6, true));
		this.goalSelector.addGoal(4, new CarreraGoal());
		this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Mob.class, 20, true, false,
			(e, l) -> !this.isBaby() && (e instanceof Escorpion || this.saciado <= 0 && (e instanceof GrilloCueva || e instanceof net.minecraft.world.entity.monster.Silverfish || e instanceof AnimalBase a && a instanceof Serpiente && a.isBaby()))));
	}

	public boolean corre() { return this.getDeltaMovement().horizontalDistanceSqr() > 0.002 && this.getMoveControl().getSpeedModifier() > 1.3; }

	@Override
	protected float objetivoValor(final int i) { return i == 1 && this.corre() ? 1.0F : 0.0F; }

	@Override
	protected void alGolpear(final ServerLevel level, final LivingEntity objetivo) {
		if (!objetivo.isAlive()) {
			this.saciado = 2400 + this.random.nextInt(2400);
			this.animacionEspecial(ESP_SACUDIR_PRESA);
			this.heal(3.0F);
		}
	}

	/** Corre un rato por delante del jugador que va esprintando. */
	private final class CarreraGoal extends Goal {
		private @Nullable Player rival;
		private int ticks, espera;

		CarreraGoal() { this.setFlags(EnumSet.of(Flag.MOVE)); }

		@Override
		public boolean canUse() {
			Correcaminos yo = Correcaminos.this;
			if (yo.tickCount < this.espera || yo.isBaby() || yo.random.nextInt(reducedTickDelay(20)) != 0) {
				return false;
			}
			this.rival = yo.level().getNearestPlayer(yo, 10);
			return this.rival != null && this.rival.isSprinting() && !this.rival.isSpectator();
		}

		@Override public void start() { this.ticks = 0; Correcaminos.this.terminarAccion(); }

		@Override
		public boolean canContinueToUse() {
			return this.rival != null && this.rival.isAlive() && this.rival.isSprinting() && this.ticks < 160 && Correcaminos.this.distanceTo(this.rival) < 20;
		}

		@Override
		public void tick() {
			if (this.ticks++ % 5 == 0) {
				Vec3 d = Vec3.directionFromRotation(0, this.rival.getYRot()).scale(6);
				Correcaminos.this.getNavigation().moveTo(this.rival.getX() + d.x, this.rival.getY(), this.rival.getZ() + d.z, 1.7);
			}
		}

		@Override
		public void stop() {
			this.rival = null;
			this.espera = Correcaminos.this.tickCount + 300;
		}
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 20) {
			this.empezarAccion(OTEAR, 100);
		} else if (dado < 44) {
			this.empezarAccion(LEVANTAR_COLA, 92);
		} else if (dado < 64) {
			this.empezarAccion(PICOTEAR, 90);
		} else if (dado < 78) {
			this.empezarAccion(TOMAR_EL_SOL, 156);
		} else if (dado < 90) {
			this.empezarAccion(ALISARSE, 100);
		} else {
			this.empezarAccion(SACUDIR_PLUMAS, 60);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == LEVANTAR_COLA && pasados == 4) {
			this.llamar("bajo", 0.5F);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 46 ? 0 : dado < 72 ? 1 : dado < 94 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.0; case 2 -> 0.95; case 3 -> 1.05; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.saciado > 0) {
			this.saciado--;
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ModItems.GRILLO) || s.is(ModItems.GUSANO) || s.is(Items.SPIDER_EYE);
	}
}
