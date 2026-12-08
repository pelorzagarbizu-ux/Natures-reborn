package es.animales.entity;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/**
 * Manta raya gigante: planea bajo el agua batiendo despacio sus enormes aletas, filtrando plancton.
 * Pacífica y curiosa. De vez en cuando toma impulso y salta fuera del agua cayendo de panza con un gran chapuzón.
 */
public class MantaRaya extends AnimalBase {
	public static final int ESP_SALTO = 0;
	private static final Sonidos SONIDOS = new Sonidos(null, SoundEvents.DOLPHIN_HURT, SoundEvents.DOLPHIN_DEATH, null, 0.6F, 0.0F);
	private int salto;

	public MantaRaya(final EntityType<? extends MantaRaya> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 30.0).add(Attributes.MOVEMENT_SPEED, 0.9);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean acuatico() { return true; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		if (this.salto > 0) {
			this.salto--;
			if (this.salto == 1 && this.isInWater()) {   // chapuzón al caer
				level.sendParticles(ParticleTypes.SPLASH, this.getX(), this.getY() + 0.5, this.getZ(), 40, 1.0, 0.2, 1.0, 0.2);
				this.playSound(SoundEvents.GENERIC_SPLASH, 1.5F, 0.6F);
			}
		} else if (this.isInWater() && this.random.nextInt(900) == 0
				&& level.getBlockState(this.blockPosition().above()).isAir() == false
				&& level.getBlockState(this.blockPosition().above(3)).isAir()) {
			this.setDeltaMovement(this.getLookAngle().x * 0.6, 1.1, this.getLookAngle().z * 0.6);
			this.salto = 40;
			this.animacionEspecial(ESP_SALTO);
		}
		if (this.tickCount % 40 == 0 && this.isInWater()) {   // filtra plancton
			level.sendParticles(ParticleTypes.BUBBLE, this.getX(), this.getY() + 0.3, this.getZ(), 3, 0.6, 0.1, 0.6, 0.02);
		}
	}

	@Override
	protected float objetivoValor(final int i) {
		return i == 1 && this.salto > 0 ? 1.0F : 0.0F;
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return false;
	}
}
