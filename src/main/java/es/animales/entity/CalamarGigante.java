package es.animales.entity;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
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
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/**
 * Calamar gigante: agresivo, vive en el océano profundo y caza de noche. Atrapa con los tentáculos
 * (te frena y te arrastra) y, si le hieres, suelta una nube de tinta que ciega.
 */
public class CalamarGigante extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.SQUID_AMBIENT, SoundEvents.SQUID_HURT, SoundEvents.SQUID_DEATH, null, 0.5F, 0.0F);
	private int recargaTinta;

	public CalamarGigante(final EntityType<? extends CalamarGigante> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 40.0).add(Attributes.MOVEMENT_SPEED, 1.0)
			.add(Attributes.ATTACK_DAMAGE, 5.0).add(Attributes.FOLLOW_RANGE, 20.0);
	}

	@Override public Caracter caracter() { return Caracter.AGRESIVO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean acuatico() { return true; }
	@Override protected double velocidadAtaque() { return 1.3; }

	@Override
	protected boolean quiereCazar(final LivingEntity objetivo, final ServerLevel level) {
		return objetivo.isInWater() && level.getSkyDarken() >= 4;
	}

	@Override
	protected void alGolpear(final ServerLevel level, final LivingEntity objetivo) {
		objetivo.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 60, 2), this);
		Vec3 tiron = this.position().subtract(objetivo.position()).normalize().scale(0.6);
		objetivo.push(tiron.x, tiron.y, tiron.z);
		objetivo.hurtServer(level, this.damageSources().mobAttack(this), 0.0F);
	}

	@Override
	public boolean hurtServer(final ServerLevel level, final DamageSource source, final float damage) {
		boolean r = super.hurtServer(level, source, damage);
		if (r && this.recargaTinta == 0) {
			this.recargaTinta = 200;
			this.playSound(SoundEvents.SQUID_SQUIRT, 1.5F, 0.6F);
			level.sendParticles(ParticleTypes.SQUID_INK, this.getX(), this.getY() + 0.5, this.getZ(), 120, 1.2, 1.2, 1.2, 0.05);
			for (Player p : level.getEntitiesOfClass(Player.class, new AABB(this.blockPosition()).inflate(5))) {
				p.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 80, 0), this);
			}
		}
		return r;
	}

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		if (this.recargaTinta > 0) {
			this.recargaTinta--;
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.COD) || s.is(Items.SALMON);
	}

	@Override
	protected float objetivoValor(final int i) {
		return i == 1 ? (float) Math.min(1.0, this.getDeltaMovement().length() * 6) : 0.0F;
	}
}
