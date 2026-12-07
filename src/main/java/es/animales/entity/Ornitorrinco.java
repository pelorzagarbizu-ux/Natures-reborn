package es.animales.entity;

import es.animales.ModItems;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/**
 * Ornitorrinco: neutral, anfibio y tímido. Bucea hurgando el fondo con el pico. Si lo golpeas cuerpo a cuerpo,
 * te clava el espolón venenoso de las patas traseras. Suele vivir cerca de las presas de castor.
 */
public class Ornitorrinco extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.PARROT_AMBIENT, SoundEvents.FOX_HURT, SoundEvents.FOX_DEATH, null, 0.55F, 0.0F);

	public Ornitorrinco(final EntityType<? extends Ornitorrinco> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 10.0).add(Attributes.MOVEMENT_SPEED, 0.2)
			.add(Attributes.ATTACK_DAMAGE, 2.0);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean anfibio() { return true; }

	@Override
	public boolean hurtServer(final ServerLevel level, final DamageSource source, final float damage) {
		Entity a = source.getEntity();
		if (a instanceof LivingEntity vivo && a == source.getDirectEntity() && vivo != this) {
			vivo.addEffect(new MobEffectInstance(MobEffects.POISON, 120, 1), this);   // espolón
		}
		return super.hurtServer(level, source, damage);
	}

	@Override
	protected void alGolpear(final ServerLevel level, final LivingEntity objetivo) {
		objetivo.addEffect(new MobEffectInstance(MobEffects.POISON, 80, 0), this);
	}

	@Override
	protected float objetivoValor(final int i) {
		return i == 1 && this.isInWater() ? 1.0F : 0.0F;
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ModItems.GUSANO);
	}
}
