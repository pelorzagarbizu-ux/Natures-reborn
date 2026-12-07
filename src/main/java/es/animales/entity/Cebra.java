package es.animales.entity;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * Cebra: pacífica y gregaria. Cada una tiene un dibujo de rayas distinto. Si atacan a una, huye toda la manada,
 * y si el atacante se le acerca por detrás le suelta una coz.
 */
public class Cebra extends AnimalBase {
	public static final int ESP_COZ = 0;
	public static final int ESP_PASTAR = 1;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.HORSE_AMBIENT, SoundEvents.HORSE_HURT, SoundEvents.HORSE_DEATH,
		SoundEvents.HORSE_STEP, 1.25F, 0.15F);
	private int esperaCoz;

	public Cebra(final EntityType<? extends Cebra> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 22.0).add(Attributes.MOVEMENT_SPEED, 0.26);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override public int variantes() { return 3; }
	@Override protected double velocidadHuida() { return 1.9; }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(6, new es.animales.entity.ai.AccionQuietaGoal(this, ESP_PASTAR, 60, 250,
			m -> m.level().getBlockState(m.blockPosition().below()).is(net.minecraft.world.level.block.Blocks.GRASS_BLOCK), m -> {}));
	}

	@Override
	public boolean hurtServer(final ServerLevel level, final DamageSource source, final float damage) {
		boolean r = super.hurtServer(level, source, damage);
		if (r && source.getEntity() instanceof LivingEntity atacante) {
			for (Cebra c : Util.cerca(this, Cebra.class, 14)) {
				c.setLastHurtByMob(atacante);   // la manada entera sale corriendo
			}
		}
		return r;
	}

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		if (this.esperaCoz > 0) {
			this.esperaCoz--;
			return;
		}
		LivingEntity a = this.getLastHurtByMob();
		if (a != null && a.isAlive() && this.distanceTo(a) < 2.2 && !this.isBaby()) {
			Vec3 detras = this.getLookAngle().scale(-1);
			Vec3 haciaEl = a.position().subtract(this.position()).normalize();
			if (detras.dot(haciaEl) > 0.3) {
				this.animacionEspecial(ESP_COZ);
				a.hurtServer(level, this.damageSources().mobAttack(this), 5.0F);
				a.push(-detras.x * 0.9, 0.3, -detras.z * 0.9);
				this.playSound(SoundEvents.HORSE_ANGRY, 1.0F, 1.2F);
				this.esperaCoz = 40;
			}
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.WHEAT) || s.is(Items.HAY_BLOCK);
	}
}
