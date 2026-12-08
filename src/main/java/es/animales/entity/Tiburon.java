package es.animales.entity;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.fish.AbstractFish;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/**
 * Tiburón blanco: agresivo, solo vive en el agua (fuera se ahoga). Patrulla el océano profundo y ataca a quien
 * nade cerca y a los peces; huele la sangre: va a por los que tienen poca vida desde más lejos.
 */
public class Tiburon extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(null, SoundEvents.DOLPHIN_HURT, SoundEvents.DOLPHIN_DEATH, null, 0.5F, 0.0F);

	public Tiburon(final EntityType<? extends Tiburon> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 45.0).add(Attributes.MOVEMENT_SPEED, 1.1)
			.add(Attributes.ATTACK_DAMAGE, 9.0).add(Attributes.FOLLOW_RANGE, 24.0);
	}

	@Override public Caracter caracter() { return Caracter.AGRESIVO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean acuatico() { return true; }
	@Override protected double velocidadAtaque() { return 1.6; }

	@Override
	protected void objetivosPropios() {
		this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, AbstractFish.class, 40, true, false, null));
	}

	@Override
	protected boolean quiereCazar(final LivingEntity objetivo, final ServerLevel level) {
		double alcance = objetivo.getHealth() < objetivo.getMaxHealth() * 0.5F ? 20 : 10;
		return objetivo.isInWater() && this.distanceTo(objetivo) < alcance;
	}

	@Override
	public void tick() {
		super.tick();
		if (!this.level().isClientSide() && this.getTarget() != null && !this.getTarget().isInWater()) {
			this.setTarget(null);   // no sale del agua a perseguir
		}
	}

	@Override
	protected float objetivoValor(final int i) {
		return i == 2 && (this.getTarget() != null || this.isAggressive()) ? 1.0F : 0.0F;   // mandíbula abierta
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.COD) || s.is(Items.SALMON);
	}
}
