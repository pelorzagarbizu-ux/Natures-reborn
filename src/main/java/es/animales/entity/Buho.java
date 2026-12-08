package es.animales.entity;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.rabbit.Rabbit;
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
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 10.0).add(Attributes.MOVEMENT_SPEED, 0.2)
			.add(Attributes.FLYING_SPEED, 0.55).add(Attributes.ATTACK_DAMAGE, 3.0).add(Attributes.FALL_DAMAGE_MULTIPLIER, 0.0);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean vuela() { return !this.durmiendo(); }

	public boolean durmiendo() { return Util.esDeDia(this.level()) && this.getTarget() == null && this.getLastHurtByMob() == null; }

	@Override
	protected void objetivosPropios() {
		this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Rabbit.class, 30, true, false,
			(t, level) -> !Util.esDeDia(level)));
	}

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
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

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.RABBIT) || s.is(Items.CHICKEN);
	}
}
