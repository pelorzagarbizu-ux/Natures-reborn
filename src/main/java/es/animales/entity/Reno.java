package es.animales.entity;

import es.animales.entity.ai.AccionQuietaGoal;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;

/**
 * Reno: pacífico, vive en manadas en la nieve. Escarba la nieve con las pezuñas para comer el liquen de debajo.
 * Muy de vez en cuando (1 de cada 40) nace un reno de nariz roja, que además brilla un poco de noche.
 */
public class Reno extends AnimalBase {
	public static final int ESP_ESCARBAR = 0;
	public static final int VARIANTE_NARIZ_ROJA = 1;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.GOAT_AMBIENT, SoundEvents.GOAT_HURT, SoundEvents.GOAT_DEATH,
		SoundEvents.GOAT_STEP, 0.55F, 0.1F);
	private static final DustParticleOptions ROJO = new DustParticleOptions(0xFF2020, 0.8F);

	public Reno(final EntityType<? extends Reno> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 22.0).add(Attributes.MOVEMENT_SPEED, 0.26)
			.add(Attributes.STEP_HEIGHT, 1.1);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override public int variantes() { return 2; }
	@Override protected int elegirVariante() { return this.random.nextInt(40) == 0 ? VARIANTE_NARIZ_ROJA : 0; }

	public boolean narizRoja() { return this.variante() == VARIANTE_NARIZ_ROJA; }

	@Override
	protected Component getTypeName() {
		return this.narizRoja() ? Component.translatable("entity.animales.reno_nariz_roja") : super.getTypeName();
	}

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, ESP_ESCARBAR, 60, 500, m -> true, m -> {
			if (m.tickCount % 10 == 0 && m.level() instanceof ServerLevel sl) {
				Vec3 frente = m.position().add(m.getLookAngle().scale(0.8));
				boolean nieve = sl.getBlockState(m.blockPosition()).is(Blocks.SNOW) || sl.getBlockState(m.blockPosition().below()).is(Blocks.SNOW_BLOCK);
				sl.sendParticles(nieve ? ParticleTypes.SNOWFLAKE : ParticleTypes.CLOUD, frente.x, m.getY() + 0.1, frente.z, 4, 0.2, 0.05, 0.2, 0.02);
				m.playSound(SoundEvents.SNOW_BREAK, 0.6F, 1.0F);
			}
		}));
	}

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		if (this.narizRoja() && !Util.esDeDia(level) && this.tickCount % 6 == 0) {
			Vec3 nariz = this.position().add(this.getLookAngle().scale(1.1)).add(0, this.getBbHeight() * 0.72, 0);
			level.sendParticles(ROJO, nariz.x, nariz.y, nariz.z, 1, 0.03, 0.03, 0.03, 0.0);
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.WHEAT) || s.is(Items.MOSS_BLOCK);
	}
}
