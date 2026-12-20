package es.animales.entity;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.Chicken;
import net.minecraft.world.entity.animal.Rabbit;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/** Águila real: neutral con el jugador. Planea en círculos por las montañas y se lanza en picado sobre conejos y gallinas. */
public class Aguila extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.PHANTOM_AMBIENT, SoundEvents.PARROT_HURT, SoundEvents.PARROT_DEATH,
		null, 1.6F, 0.0F);

	public Aguila(final EntityType<? extends Aguila> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return net.minecraft.world.entity.Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 14.0).add(Attributes.MOVEMENT_SPEED, 0.25)
			.add(Attributes.FLYING_SPEED, 0.6).add(Attributes.ATTACK_DAMAGE, 4.0).add(Attributes.FALL_DAMAGE_MULTIPLIER, 0.0)
			.add(Attributes.FOLLOW_RANGE, 32.0);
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

	@Override protected boolean vuela() { return !this.subidoAlDueno(); }
	@Override protected double velocidadAtaque() { return 1.6; }

	@Override
	protected void objetivosPropios() {
		this.targetSelector.addGoal(1, new net.minecraft.world.entity.ai.goal.target.OwnerHurtByTargetGoal(this));
		this.targetSelector.addGoal(2, new net.minecraft.world.entity.ai.goal.target.OwnerHurtTargetGoal(this));
		this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Rabbit.class, 20, true, false, (t) -> !this.isTame()));
		this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Chicken.class, 20, true, false, (t) -> !this.isTame()));
	}

	@Override
	public int getAmbientSoundInterval() { return 300; }

	@Override
	protected float objetivoValor(final int i) {
		return switch (i) {
			case 1 -> this.onGround() ? 0.0F : 1.0F;                                     // volando
			case 2 -> this.getDeltaMovement().y < -0.08 || this.getTarget() != null ? 1.0F : 0.0F; // en picado
			default -> 0.0F;
		};
	}

	// ---- acciones propias (generadas por tools/gen/acciones.py) ----
	public static final int ASEARSE = 1, ESTIRAR_ALAS = 2, OTEAR = 3, DORMIR = 4;

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 30 && this.onGround()) {
			this.empezarAccion(ASEARSE, 120);
		} else if (dado >= 30 && dado < 52 && this.onGround()) {
			this.empezarAccion(ESTIRAR_ALAS, 80);
		} else if (dado >= 52 && dado < 78 && this.onGround()) {
			this.empezarAccion(OTEAR, 110);
		} else if (dado >= 78 && dado < 100 && this.onGround()) {
			this.empezarAccion(DORMIR, 260);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == ASEARSE) {
			if (pasados % 40 == 6) {
				this.playSound(SoundEvents.PARROT_AMBIENT, 0.25F, 1.3F);
			}
		}
		if (accion == ESTIRAR_ALAS) {
			if (pasados % 14 == 6) {
				this.playSound(SoundEvents.PARROT_FLY, 0.35F, 1.2F);
			}
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 40 ? 0 : dado < 65 ? 1 : dado < 87 ? 2 : 3; }

	@Override
	protected void customServerAiStep() {
		super.customServerAiStep();
		final ServerLevel level = (ServerLevel) this.level();
		double talla = this.variante() == 1 ? 1.05 : this.variante() == 3 ? 1.1 : 1.0;
		net.minecraft.world.entity.ai.attributes.AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.RABBIT) || s.is(Items.CHICKEN);
	}
}
