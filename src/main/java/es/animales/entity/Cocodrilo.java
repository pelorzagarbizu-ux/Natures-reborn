package es.animales.entity;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/**
 * Cocodrilo: agresivo y anfibio. Espera quieto en el agua con solo los ojos fuera y embosca a lo que se acerque a
 * la orilla; en tierra es más lento. Muerde con fuerza y al agarrar da un giro mortal.
 */
public class Cocodrilo extends AnimalBase {
	public static final int ESP_GIRO = 0;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.TURTLE_AMBIENT_LAND, SoundEvents.TURTLE_HURT, SoundEvents.TURTLE_DEATH,
		SoundEvents.TURTLE_SHAMBLE, 0.5F, 0.3F);

	public Cocodrilo(final EntityType<? extends Cocodrilo> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 40.0).add(Attributes.MOVEMENT_SPEED, 0.18)
			.add(Attributes.ATTACK_DAMAGE, 8.0).add(Attributes.ARMOR, 4.0);
	}

	@Override public Caracter caracter() { return Caracter.AGRESIVO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean anfibio() { return true; }
	@Override protected double velocidadAtaque() { return this.isInWater() ? 1.8 : 1.3; }

	@Override
	protected void objetivosPropios() {
		this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Animal.class, 60, true, false,
			(e, l) -> !(e instanceof Cocodrilo) && e.getBbWidth() < 1.2 && this.isInWater() && this.distanceTo(e) < 6));
	}

	/** Solo va a por jugadores que se acercan al agua. */
	@Override
	protected boolean quiereCazar(final LivingEntity objetivo, final ServerLevel level) {
		return this.isInWater() && this.distanceTo(objetivo) < 7 || this.distanceTo(objetivo) < 3;
	}

	@Override
	protected void alGolpear(final ServerLevel level, final LivingEntity objetivo) {
		if (this.random.nextInt(3) == 0) {
			this.animacionEspecial(ESP_GIRO);
			objetivo.hurtServer(level, this.damageSources().mobAttack(this), 3.0F);
			this.playSound(SoundEvents.PLAYER_SPLASH, 1.0F, 0.6F);
		}
	}

	@Override
	protected float objetivoValor(final int i) {
		return switch (i) {
			case 1 -> this.isInWater() && this.getDeltaMovement().horizontalDistanceSqr() < 0.001 ? 1.0F : 0.0F;   // al acecho
			case 2 -> this.getTarget() != null ? 1.0F : 0.0F;   // boca abierta
			default -> 0.0F;
		};
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.BEEF) || s.is(Items.CHICKEN);
	}
}
