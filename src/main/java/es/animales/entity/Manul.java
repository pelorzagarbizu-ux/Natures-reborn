package es.animales.entity;

import es.animales.entity.ai.AccionQuietaGoal;
import java.util.EnumSet;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.rabbit.Rabbit;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

/**
 * Manul: el gato más gruñón del mundo. No corre bien, así que se aplasta contra el suelo y se queda como una piedra;
 * si aun así te acercas, bufa y sale pitando.
 */
public class Manul extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.OCELOT_AMBIENT, SoundEvents.OCELOT_HURT, SoundEvents.OCELOT_DEATH, null, 0.7F, 0.1F);
	public static final int SALTO_DE_CAZA = 1, ESCUCHAR = 2, HACER_LA_HOGAZA = 3, OLFATEAR = 4, DESPEREZARSE = 5, LAMERSE = 6;
	public static final int ESP_ACICALARSE = 0, ESP_BUFAR = 1;
	private boolean escondido;

	public Manul(final EntityType<? extends Manul> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 12.0).add(Attributes.MOVEMENT_SPEED, 0.27).add(Attributes.ATTACK_DAMAGE, 3.0);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected double velocidadHuida() { return 1.7; }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(1, new EsconderseGoal());
		this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.4, true));
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, ESP_ACICALARSE, 50, 700, m -> true, m -> {}));
		this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Animal.class, 200, true, false,
			(e, l) -> !this.isBaby() && !this.escondido && (e instanceof RataMonte || e instanceof Marmota m && m.isBaby() || e instanceof Rabbit r && r.isBaby())));
	}

	public boolean escondido() { return this.escondido; }

	@Override
	protected float objetivoValor(final int i) { return i == 1 && this.escondido ? 1.0F : 0.0F; }

	private boolean asusta(final LivingEntity e) {
		if (e instanceof Player p) {
			return !p.isSpectator() && !this.isFood(p.getMainHandItem()) && !this.isFood(p.getOffhandItem());
		}
		return e instanceof AnimalBase a && a.caracter() == Caracter.AGRESIVO && !a.isBaby() && !a.isTame() && a.getBbWidth() > this.getBbWidth();
	}

	private @Nullable LivingEntity susto(final double radio) {
		LivingEntity cerca = null;
		for (LivingEntity e : Util.cerca(this, LivingEntity.class, radio)) {
			if (this.asusta(e) && (cerca == null || this.distanceToSqr(e) < this.distanceToSqr(cerca))) {
				cerca = e;
			}
		}
		return cerca;
	}

	private final class EsconderseGoal extends Goal {
		private @Nullable LivingEntity de;
		private int ticks, espera;

		EsconderseGoal() { this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK, Flag.JUMP)); }

		@Override
		public boolean canUse() {
			if (Manul.this.tickCount < this.espera || Manul.this.hurtTime > 0 || !Manul.this.onGround() || Manul.this.isInWater() || Manul.this.random.nextInt(reducedTickDelay(6)) != 0) {
				return false;
			}
			this.de = Manul.this.susto(9);
			return this.de != null && Manul.this.distanceTo(this.de) > 3.2F;
		}

		@Override
		public void start() {
			this.ticks = 0;
			Manul.this.getNavigation().stop();
			Manul.this.setTarget(null);
			Manul.this.terminarAccion();
			Manul.this.escondido = true;
		}

		@Override
		public boolean canContinueToUse() {
			return this.de != null && this.de.isAlive() && Manul.this.hurtTime == 0 && this.ticks < 500 && Manul.this.distanceTo(this.de) < 13
				&& (Manul.this.distanceTo(this.de) > 3.0F || this.de.isShiftKeyDown() && Manul.this.distanceTo(this.de) > 1.6F);
		}

		@Override
		public void tick() {
			this.ticks += 2;
			Manul.this.getNavigation().stop();
			Manul.this.getLookControl().setLookAt(this.de);
			if (this.ticks % 10 == 0) {   // pegado al suelo no hay quien lo vea
				for (Mob m : Util.cerca(Manul.this, Mob.class, 16)) {
					if (m.getTarget() == Manul.this) {
						m.setTarget(null);
					}
				}
			}
		}

		@Override
		public void stop() {
			Manul.this.escondido = false;
			this.espera = Manul.this.tickCount + 160;
			if (this.de != null && this.de.isAlive() && Manul.this.distanceTo(this.de) <= 3.2F) {   // descubierto
				Manul.this.animacionEspecial(ESP_BUFAR);
				Manul.this.llamar("grito", 0.9F);
				Vec3 lejos = DefaultRandomPos.getPosAway(Manul.this, 14, 5, this.de.position());
				if (lejos != null) {
					Manul.this.getNavigation().moveTo(lejos.x, lejos.y, lejos.z, 1.7);
				}
			}
			this.de = null;
		}
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 18) {
			this.empezarAccion(SALTO_DE_CAZA, 50);
		} else if (dado < 38) {
			this.empezarAccion(ESCUCHAR, 172);
		} else if (dado < 62) {
			this.empezarAccion(HACER_LA_HOGAZA, 184);
		} else if (dado < 76) {
			this.empezarAccion(OLFATEAR, 100);
		} else if (dado < 86) {
			this.empezarAccion(DESPEREZARSE, 90);
		} else {
			this.empezarAccion(LAMERSE, 148);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 46 ? 0 : dado < 72 ? 1 : dado < 94 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.0; case 2 -> 0.96; case 3 -> 1.05; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.RABBIT) || s.is(Items.CHICKEN);
	}
}
