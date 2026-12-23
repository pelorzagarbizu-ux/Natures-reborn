package es.animales.entity;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * Bogavante: anda por el fondo, parte conchas con la pinza gorda y huye hacia atrás a coletazos.
 */
public class Bogavante extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(null, SoundEvents.SILVERFISH_HURT, SoundEvents.SILVERFISH_DEATH, null, 0.7F, 0.03F);
	public static final int BARRER_ANTENAS = 1, CHASCAR_PINZAS = 2, ESCARBAR = 3, VENTILAR_COLA = 4, REBANAR = 5, ENCOGERSE = 6;
	public static final int ESP_COLETAZO = 0, ESP_PARTIR = 1;
	private int saciado = 600, huida;
	private Vec3 haciaAtras = Vec3.ZERO;

	public Bogavante(final EntityType<? extends Bogavante> type, final Level level) {
		super(type, level);
		this.moveControl = new net.minecraft.world.entity.ai.control.MoveControl(this);
		this.lookControl = new net.minecraft.world.entity.ai.control.LookControl(this);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 14.0).add(Attributes.MOVEMENT_SPEED, 0.16).add(Attributes.ATTACK_DAMAGE, 4.0).add(Attributes.ARMOR, 8.0).add(Attributes.KNOCKBACK_RESISTANCE, 0.4).add(Attributes.STEP_HEIGHT, 1.1);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean acuatico() { return true; }
	@Override protected PathNavigation createNavigation(final Level level) {
		net.minecraft.world.entity.ai.navigation.GroundPathNavigation nav = new net.minecraft.world.entity.ai.navigation.GroundPathNavigation(this, level);
		nav.setCanFloat(false);
		return nav;
	}

	/** No nada: camina por el fondo y, si no hay fondo, se hunde. */
	@Override
	protected void travelInWater(final Vec3 input, final double baseGravity, final boolean isFalling, final double oldY) {
		this.moveRelative(this.onGround() ? this.getSpeed() * 0.32F : 0.01F, input);
		this.move(net.minecraft.world.entity.MoverType.SELF, this.getDeltaMovement());
		Vec3 v = this.getDeltaMovement();
		this.setDeltaMovement(v.x * 0.7, v.y * 0.85 - 0.03, v.z * 0.7);
	}

	private static boolean concha(final LivingEntity e) {
		return e instanceof CangrejoErmitano || e instanceof Cangrejo && e.getBbWidth() < 0.9F;
	}

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(6, new net.minecraft.world.entity.ai.goal.RandomStrollGoal(this, 1.0, 60));
		this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Mob.class, 30, true, false,
			(e, l) -> !this.isBaby() && this.saciado <= 0 && e.isInWater() && concha(e)));
	}

	public boolean huyendo() { return this.huida > 0; }

	/** El primer golpe lo hace salir de espaldas; luego, ya veremos. */
	@Override
	public boolean hurtServer(final ServerLevel level, final DamageSource source, final float damage) {
		boolean golpe = super.hurtServer(level, source, damage);
		if (golpe && this.isAlive() && this.huida <= 0 && this.isInWater()) {
			this.huida = 24;
			this.haciaAtras = source.getSourcePosition() != null ? this.position().subtract(source.getSourcePosition()).multiply(1, 0, 1).normalize() : Vec3.directionFromRotation(0, this.getYRot()).scale(-1);
			this.setYRot((float) (Math.atan2(-this.haciaAtras.z, -this.haciaAtras.x) * 180 / Math.PI) - 90F);
			this.yBodyRot = this.getYRot();
			this.terminarAccion();
			this.animacionEspecial(ESP_COLETAZO);
		}
		return golpe;
	}

	@Override
	protected void alGolpear(final ServerLevel level, final LivingEntity objetivo) {
		if (concha(objetivo)) {
			this.animacionEspecial(ESP_PARTIR);
			this.playSound(SoundEvents.TURTLE_EGG_CRACK, 0.8F, 0.7F);
		}
		if (!objetivo.isAlive()) {
			this.saciado = 3000 + this.random.nextInt(3000);
			this.heal(4.0F);
		}
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 24) {
			this.empezarAccion(BARRER_ANTENAS, 100);
		} else if (dado < 42) {
			this.empezarAccion(CHASCAR_PINZAS, 82);
		} else if (dado < 62) {
			this.empezarAccion(ESCARBAR, 100);
		} else if (dado < 74) {
			this.empezarAccion(VENTILAR_COLA, 108);
		} else if (dado < 88) {
			this.empezarAccion(REBANAR, 110);
		} else {
			this.empezarAccion(ENCOGERSE, 140);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == CHASCAR_PINZAS && (pasados == 16 || pasados == 34 || pasados == 56)) {
			this.playSound(SoundEvents.TRIPWIRE_CLICK_ON, 0.4F, 0.8F);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 46 ? 0 : dado < 72 ? 1 : dado < 92 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.0; case 2 -> 1.05; case 3 -> 0.9; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.saciado > 0) {
			this.saciado--;
		}
		if (this.huida > 0) {
			this.getNavigation().stop();
			if (this.huida % 8 == 4) {
				this.setDeltaMovement(this.haciaAtras.x * 0.55, 0.12, this.haciaAtras.z * 0.55);
				level.sendParticles(ParticleTypes.BUBBLE, this.getX(), this.getY() + 0.2, this.getZ(), 8, 0.2, 0.1, 0.2, 0.05);
			}
			this.huida--;
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ItemTags.FISHES);
	}
}
