package es.animales.entity;

import es.animales.entity.ai.AccionQuietaGoal;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.rabbit.Rabbit;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * Lince ibérico: tímido y solitario. Caza conejos acechando agachado entre la hierba y remata con un salto.
 * Con las personas es neutral: solo se defiende. De vez en cuando se lame la zarpa.
 */
public class Lince extends AnimalBase {
	public static final int ESP_ACICALARSE = 0;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.OCELOT_AMBIENT, SoundEvents.OCELOT_HURT, SoundEvents.OCELOT_DEATH,
		null, 0.8F, 0.1F);
	private int salto;

	public Lince(final EntityType<? extends Lince> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 16.0).add(Attributes.MOVEMENT_SPEED, 0.3)
			.add(Attributes.ATTACK_DAMAGE, 4.0).add(Attributes.FOLLOW_RANGE, 24.0);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean acecha() { return true; }
	@Override protected double distanciaAtaque() { return 5.0; }

	@Override
	protected void objetivosPropios() {
		this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Rabbit.class, 40, true, false, null));
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, ESP_ACICALARSE, 50, 700, m -> true, m -> {}));
	}

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		if (this.salto > 0) {
			this.salto--;
		}
		LivingEntity t = this.getTarget();
		// salto final de la emboscada
		if (t != null && this.salto == 0 && this.onGround() && this.distanceToSqr(t) < 16 && this.distanceToSqr(t) > 3) {
			Vec3 d = t.position().subtract(this.position()).normalize();
			this.setDeltaMovement(d.x * 0.7, 0.42, d.z * 0.7);
			this.salto = 60;
			this.playSound(SoundEvents.OCELOT_HURT, 0.7F, 1.4F);
		}
	}

	@Override
	protected float objetivoValor(final int i) {
		return i == 1 && this.salto > 45 ? 1.0F : 0.0F;   // en el aire, saltando
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.RABBIT);
	}
}
