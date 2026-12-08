package es.animales.entity;

import es.animales.ModItems;
import es.animales.entity.ai.AccionQuietaGoal;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * Oso hormiguero gigante: tranquilo, olfatea el suelo y saca su lengua larguísima para comer hormigas y termitas
 * (escarba la tierra). Si le atacas se pone de pie sobre las patas traseras y da zarpazos con sus garras enormes.
 */
public class OsoHormiguero extends AnimalBase {
	public static final int ESP_LENGUA = 0;
	public static final int ESP_ERGUIRSE = 1;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.SNIFFER_IDLE, SoundEvents.SNIFFER_HURT, SoundEvents.SNIFFER_DEATH,
		SoundEvents.SNIFFER_STEP, 1.3F, 0.1F);
	private int erguido;

	public OsoHormiguero(final EntityType<? extends OsoHormiguero> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 26.0).add(Attributes.MOVEMENT_SPEED, 0.2)
			.add(Attributes.ATTACK_DAMAGE, 6.0);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, ESP_LENGUA, 60, 300, m -> true, m -> {
			if (m.tickCount % 8 == 0 && m.level() instanceof ServerLevel sl) {
				Vec3 hocico = m.position().add(m.getLookAngle().scale(1.3));
				sl.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, sl.getBlockState(m.blockPosition().below())),
					hocico.x, m.getY() + 0.05, hocico.z, 5, 0.15, 0.02, 0.15, 0.05);
				m.playSound(SoundEvents.SNIFFER_SNIFFING, 0.5F, 1.4F);
			}
		}));
	}

	@Override
	public boolean hurtServer(final ServerLevel level, final DamageSource source, final float amount) {
		boolean r = super.hurtServer(level, source, amount);
		if (r && this.erguido == 0) {
			this.erguido = 60;
			this.animacionEspecial(ESP_ERGUIRSE);
			this.playSound(SoundEvents.SNIFFER_HURT, 1.2F, 0.8F);
		}
		return r;
	}

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		if (this.erguido > 0) {
			this.erguido--;
		}
	}

	@Override
	protected float objetivoValor(final int i) {
		return i == 1 && (this.erguido > 0 || this.getTarget() != null) ? 1.0F : 0.0F;   // de pie
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ModItems.GRILLO) || s.is(ModItems.GUSANO);
	}
}
