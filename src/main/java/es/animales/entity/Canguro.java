package es.animales.entity;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/** Canguro: pacífico. No anda: se mueve dando grandes saltos, y aún más largos cuando huye. */
public class Canguro extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.RABBIT_AMBIENT, SoundEvents.RABBIT_HURT, SoundEvents.RABBIT_DEATH,
		SoundEvents.RABBIT_JUMP, 0.55F, 0.2F);
	private int esperaSalto;

	public Canguro(final EntityType<? extends Canguro> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 16.0).add(Attributes.MOVEMENT_SPEED, 0.28)
			.add(Attributes.SAFE_FALL_DISTANCE, 5.0);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected double velocidadHuida() { return 1.9; }

	@Override
	public void aiStep() {
		super.aiStep();
		if (this.level().isClientSide()) {
			return;
		}
		if (this.esperaSalto > 0) {
			this.esperaSalto--;
		}
		Vec3 dm = this.getDeltaMovement();
		boolean seMueve = !this.getNavigation().isDone() && dm.horizontalDistanceSqr() > 0.0006;
		if (this.onGround() && seMueve && this.esperaSalto == 0 && !this.isInWater()) {
			Vec3 dir = dm.horizontal().normalize();
			double fuerza = this.isBaby() ? 0.3 : 0.45;
			this.setDeltaMovement(dir.x * fuerza, this.isBaby() ? 0.35 : 0.48, dir.z * fuerza);
			this.esperaSalto = 6 + this.random.nextInt(4);
			this.playSound(SoundEvents.RABBIT_JUMP, 0.4F, 0.6F);
		}
	}

	@Override
	protected float objetivoValor(final int i) {
		return i == 1 && !this.onGround() && !this.isInWater() ? 1.0F : 0.0F;
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.WHEAT) || s.is(Items.SHORT_GRASS);
	}
}
