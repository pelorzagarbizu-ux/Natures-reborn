package es.animales.entity;

import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/**
 * Escorpión: agresivo y venenoso. En la arena se entierra y espera; si pasas cerca sale de golpe y te pica
 * (veneno). Ataca con las pinzas y con el aguijón.
 */
public class Escorpion extends AnimalBase {
	private static final EntityDataAccessor<Boolean> DATA_ENTERRADO = SynchedEntityData.defineId(Escorpion.class, EntityDataSerializers.BOOLEAN);
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.SILVERFISH_AMBIENT, SoundEvents.SILVERFISH_HURT, SoundEvents.SILVERFISH_DEATH,
		SoundEvents.SPIDER_STEP, 0.7F, 0.15F);

	public Escorpion(final EntityType<? extends Escorpion> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 12.0).add(Attributes.MOVEMENT_SPEED, 0.27)
			.add(Attributes.ATTACK_DAMAGE, 3.0);
	}

	@Override public Caracter caracter() { return Caracter.AGRESIVO; }
	@Override public Sonidos sonidos() { return SONIDOS; }

	@Override
	protected void defineSynchedData(final SynchedEntityData.Builder b) {
		super.defineSynchedData(b);
		b.define(DATA_ENTERRADO, false);
	}

	public boolean enterrado() { return this.entityData.get(DATA_ENTERRADO); }

	@Override
	protected boolean quiereCazar(final LivingEntity objetivo, final ServerLevel level) {
		return this.distanceTo(objetivo) < (this.enterrado() ? 3.0 : 8.0);
	}

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		boolean arena = level.getBlockState(this.blockPosition().below()).is(BlockTags.SAND);
		if (this.enterrado()) {
			this.getNavigation().stop();
			if (this.getTarget() != null || !arena) {
				this.entityData.set(DATA_ENTERRADO, false);
				this.playSound(SoundEvents.SAND_BREAK, 1.0F, 0.8F);
			}
		} else if (arena && this.getTarget() == null && this.random.nextInt(200) == 0) {
			this.entityData.set(DATA_ENTERRADO, true);
			this.playSound(SoundEvents.SAND_BREAK, 0.8F, 1.0F);
		}
	}

	@Override
	public boolean isImmobile() {
		return super.isImmobile() || this.enterrado();
	}

	@Override
	public boolean hurtServer(final ServerLevel level, final DamageSource source, final float damage) {
		this.entityData.set(DATA_ENTERRADO, false);
		return super.hurtServer(level, source, damage);
	}

	@Override
	protected void alGolpear(final ServerLevel level, final LivingEntity objetivo) {
		objetivo.addEffect(new MobEffectInstance(MobEffects.POISON, 100, 0), this);
	}

	@Override
	protected float objetivoValor(final int i) {
		return switch (i) {
			case 1 -> this.enterrado() ? 1.0F : 0.0F;
			case 2 -> this.getTarget() instanceof Player || this.isAggressive() ? 1.0F : 0.0F;   // cola en alto
			default -> 0.0F;
		};
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.SPIDER_EYE);
	}
}
