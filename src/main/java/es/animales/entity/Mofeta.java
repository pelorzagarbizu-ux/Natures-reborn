package es.animales.entity;

import net.minecraft.core.particles.ColorParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.AreaEffectCloud;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/**
 * Mofeta: no muerde. Si la asustas, primero avisa (levanta la cola y patalea) y luego
 * suelta una nube apestosa que marea y envenena. Después huye.
 */
public class Mofeta extends AnimalBase {
	public static final int ESP_AVISO = 0;
	public static final int ESP_ROCIAR = 1;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.FOX_SNIFF, SoundEvents.FOX_HURT, SoundEvents.FOX_DEATH, null, 1.3F, 0.0F);
	private int susto;
	private int recarga;

	public Mofeta(final EntityType<? extends Mofeta> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 10.0).add(Attributes.MOVEMENT_SPEED, 0.22);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }

	@Override
	public boolean hurtServer(final ServerLevel level, final DamageSource source, final float damage) {
		boolean r = super.hurtServer(level, source, damage);
		if (r && this.recarga == 0 && source.getEntity() != null) {
			this.rociar(level);
		}
		return r;
	}

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		if (this.recarga > 0) {
			this.recarga--;
			return;
		}
		Player p = level.getNearestPlayer(this, 3.0);
		if (p != null && !p.isCreative() && !p.isSpectator() && !p.isShiftKeyDown() && !this.isBaby()) {
			this.susto++;
			if (this.susto == 1) {
				this.animacionEspecial(ESP_AVISO);
				this.playSound(SoundEvents.FOX_AGGRO, 0.8F, 1.4F);
			} else if (this.susto > 50) {
				this.rociar(level);
			}
		} else if (this.susto > 0) {
			this.susto--;
		}
	}

	private void rociar(final ServerLevel level) {
		this.susto = 0;
		this.recarga = 600;
		this.animacionEspecial(ESP_ROCIAR);
		this.playSound(SoundEvents.LLAMA_SPIT, 1.0F, 0.5F);
		double a = Math.toRadians(this.getYRot());
		AreaEffectCloud nube = new AreaEffectCloud(level, this.getX() + Math.sin(a) * 1.2, this.getY(), this.getZ() - Math.cos(a) * 1.2);
		nube.setOwner(this);
		nube.setRadius(2.8F);
		nube.setRadiusPerTick(-0.01F);
		nube.setDuration(140);
		nube.setWaitTime(0);
		nube.setCustomParticle(ColorParticleOption.create(ParticleTypes.ENTITY_EFFECT, 0xFF9AB84A));
		nube.addEffect(new MobEffectInstance(MobEffects.NAUSEA, 200, 0));
		nube.addEffect(new MobEffectInstance(MobEffects.POISON, 60, 0));
		level.addFreshEntity(nube);
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.SWEET_BERRIES) || s.is(Items.EGG);
	}
}
