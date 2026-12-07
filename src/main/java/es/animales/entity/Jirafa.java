package es.animales.entity;

import es.animales.entity.ai.AccionQuietaGoal;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/** Jirafa: pacífica y altísima. Estira el cuello para comer hojas de las copas de los árboles. */
public class Jirafa extends AnimalBase {
	public static final int ESP_COMER = 0;
	private static final Sonidos SONIDOS = new Sonidos(null, SoundEvents.LLAMA_HURT, SoundEvents.LLAMA_DEATH,
		SoundEvents.LLAMA_STEP, 0.6F, 0.2F);

	public Jirafa(final EntityType<? extends Jirafa> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 30.0).add(Attributes.MOVEMENT_SPEED, 0.2)
			.add(Attributes.STEP_HEIGHT, 1.1);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }

	private BlockPos hojasCerca() {
		BlockPos b = this.blockPosition();
		for (BlockPos p : BlockPos.betweenClosed(b.offset(-2, 2, -2), b.offset(2, 4, 2))) {
			if (this.level().getBlockState(p).is(BlockTags.LEAVES)) {
				return p.immutable();
			}
		}
		return null;
	}

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, ESP_COMER, 70, 160, m -> ((Jirafa) m).hojasCerca() != null, m -> {
			BlockPos h = ((Jirafa) m).hojasCerca();
			if (h != null && m.level() instanceof ServerLevel sl) {
				m.getLookControl().setLookAt(h.getX() + 0.5, h.getY() + 0.5, h.getZ() + 0.5);
				if (m.tickCount % 10 == 0) {
					sl.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, sl.getBlockState(h)), h.getX() + 0.5, h.getY(), h.getZ() + 0.5, 5, 0.3, 0.1, 0.3, 0.05);
					m.playSound(SoundEvents.LLAMA_EAT, 0.5F, 0.7F);
				}
			}
		}));
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ItemTags.LEAVES) || s.is(Items.APPLE);
	}
}
