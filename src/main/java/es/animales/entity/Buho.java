package es.animales.entity;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.Rabbit;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/**
 * Búho real: cazador nocturno. De día duerme quieto con los ojos cerrados; de noche ulula, gira la cabeza casi
 * del todo hacia atrás y caza conejos en vuelo silencioso. Neutral: si le molestas, ataca con las garras.
 */
public class Buho extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(null, SoundEvents.PARROT_HURT, SoundEvents.PARROT_DEATH,
		null, 0.45F, 0.05F);

	public Buho(final EntityType<? extends Buho> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return net.minecraft.world.entity.Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 10.0).add(Attributes.MOVEMENT_SPEED, 0.2)
			.add(Attributes.FLYING_SPEED, 0.55).add(Attributes.ATTACK_DAMAGE, 3.0).add(Attributes.FALL_DAMAGE_MULTIPLIER, 0.0);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	// ---- cetrería: domesticable con conejo; con el guante en la mano se posa en tu brazo y caza lo que tú atacas ----
	@Override public boolean domesticable() { return true; }
	@Override public boolean comidaDomesticar(final ItemStack s) { return s.is(Items.RABBIT); }
	@Override protected int dificultadDomesticar() { return 4; }
	@Override public boolean seSubeAlDueno() {
		return this.getOwner() instanceof net.minecraft.world.entity.player.Player p
			&& (p.getOffhandItem().is(es.animales.ModItems.GUANTE_CETRERIA) || p.getMainHandItem().is(es.animales.ModItems.GUANTE_CETRERIA));
	}
	@Override protected net.minecraft.world.phys.Vec3 posicionEnDueno() { return new net.minecraft.world.phys.Vec3(-0.42, 1.05, 0); }

	@Override protected boolean vuela() { return !this.durmiendo() && !this.subidoAlDueno(); }

	public boolean durmiendo() { return Util.esDeDia(this.level()) && this.getTarget() == null && this.getLastHurtByMob() == null && !this.isTame(); }

	@Override
	protected void objetivosPropios() {
		this.targetSelector.addGoal(1, new net.minecraft.world.entity.ai.goal.target.OwnerHurtByTargetGoal(this));
		this.targetSelector.addGoal(2, new net.minecraft.world.entity.ai.goal.target.OwnerHurtTargetGoal(this));
		this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Rabbit.class, 30, true, false,
			(t) -> !Util.esDeDia(level) && !this.isTame()));
	}

	@Override
	protected void customServerAiStep() {
		super.customServerAiStep();
		final ServerLevel level = (ServerLevel) this.level();
		double talla = this.variante() == 1 ? 1.1 : this.variante() == 2 ? 0.95 : this.variante() == 3 ? 0.85 : 1.0;
		net.minecraft.world.entity.ai.attributes.AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (!Util.esDeDia(level) && this.random.nextInt(260) == 0) {   // ulular
			this.playSound(SoundEvents.PARROT_AMBIENT, 1.4F, 0.35F);
		}
	}

	@Override
	public boolean isImmobile() {
		return super.isImmobile() || this.durmiendo() && this.onGround();
	}

	@Override
	protected float objetivoValor(final int i) {
		return switch (i) {
			case 1 -> this.onGround() ? 0.0F : 1.0F;          // volando
			case 2 -> this.durmiendo() ? 1.0F : 0.0F;          // dormido (ojos cerrados, cabeza hundida)
			default -> 0.0F;
		};
	}

	// ---- acciones propias (generadas por tools/gen/acciones.py) ----
	public static final int GIRAR_CABEZA = 1, ASEARSE = 2, ESTIRAR_ALAS = 3, SACUDIRSE = 4, EGAGROPILA = 5;

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 28 && this.onGround() && !this.durmiendo()) {
			this.empezarAccion(GIRAR_CABEZA, 130);
		} else if (dado >= 28 && dado < 52 && this.onGround() && !this.durmiendo()) {
			this.empezarAccion(ASEARSE, 120);
		} else if (dado >= 52 && dado < 70 && this.onGround() && !this.durmiendo()) {
			this.empezarAccion(ESTIRAR_ALAS, 80);
		} else if (dado >= 70 && dado < 86 && this.onGround() && !this.durmiendo()) {
			this.empezarAccion(SACUDIRSE, 40);
		} else if (dado >= 86 && dado < 100 && this.onGround() && !this.durmiendo()) {
			this.empezarAccion(EGAGROPILA, 70);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == ESTIRAR_ALAS) {
			if (pasados % 14 == 6) {
				this.playSound(SoundEvents.PARROT_FLY, 0.3F, 1.1F);
			}
		}
		if (accion == SACUDIRSE) {
			if (pasados % 8 == 6) {
				this.playSound(SoundEvents.PARROT_FLY, 0.25F, 1.5F);
			}
		}
		if (accion == EGAGROPILA) {
			if (pasados % 14 == 6) {
				this.playSound(SoundEvents.PARROT_AMBIENT, 0.3F, 0.5F);
			}
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 40 ? 0 : dado < 65 ? 2 : dado < 85 ? 1 : 3; }

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.RABBIT) || s.is(Items.CHICKEN);
	}
}
