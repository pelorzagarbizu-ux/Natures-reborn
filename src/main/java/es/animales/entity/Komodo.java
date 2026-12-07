package es.animales.entity;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/** Dragón de Komodo: agresivo. Olfatea con la lengua, se mueve despacio pero su mordisco envenena mucho tiempo. */
public class Komodo extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.CAMEL_HUSK_AMBIENT, SoundEvents.TURTLE_HURT, SoundEvents.TURTLE_DEATH,
		SoundEvents.TURTLE_SHAMBLE, 0.6F, 0.2F);

	public Komodo(final EntityType<? extends Komodo> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 30.0).add(Attributes.MOVEMENT_SPEED, 0.2)
			.add(Attributes.ATTACK_DAMAGE, 5.0).add(Attributes.FOLLOW_RANGE, 16.0).add(Attributes.KNOCKBACK_RESISTANCE, 0.4);
	}

	@Override public Caracter caracter() { return Caracter.AGRESIVO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected double velocidadAtaque() { return 1.5; }

	@Override
	protected void alGolpear(final ServerLevel level, final LivingEntity objetivo) {
		objetivo.addEffect(new MobEffectInstance(MobEffects.POISON, 300, 1), this);
		objetivo.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 300, 0), this);
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.BEEF) || s.is(Items.ROTTEN_FLESH);
	}
}
