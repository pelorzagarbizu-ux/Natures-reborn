package es.animales.entity;

import es.animales.ModItems;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import es.animales.AnimalesMod;

/**
 * Pingüino emperador: pacífico. En tierra anda a pasitos balanceándose; sobre hielo o nieve se tumba y se desliza
 * sobre la tripa muy rápido. En el agua es un torpedo.
 */
public class Pinguino extends AnimalBase {
	private static final AttributeModifier DESLIZ = new AttributeModifier(AnimalesMod.id("desliz"), 1.0, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.PARROT_AMBIENT, SoundEvents.PARROT_HURT, SoundEvents.PARROT_DEATH,
		SoundEvents.PARROT_STEP, 0.5F, 0.1F);

	public Pinguino(final EntityType<? extends Pinguino> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 14.0).add(Attributes.MOVEMENT_SPEED, 0.17);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean anfibio() { return true; }

	public static boolean sueloResbaladizo(final BlockState s) {
		return s.is(BlockTags.ICE) || s.is(net.minecraft.world.level.block.Blocks.SNOW_BLOCK) || s.is(net.minecraft.world.level.block.Blocks.SNOW);
	}

	public boolean deslizando() {
		return this.onGround() && this.getDeltaMovement().horizontalDistanceSqr() > 0.002
			&& (sueloResbaladizo(this.level().getBlockState(this.blockPosition().below())) || sueloResbaladizo(this.level().getBlockState(this.blockPosition())));
	}

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		AttributeInstance v = this.getAttribute(Attributes.MOVEMENT_SPEED);
		boolean d = this.deslizando() || this.isInWater();
		if (v != null) {
			if (d && !v.hasModifier(DESLIZ.id())) {
				v.addTransientModifier(DESLIZ);
			} else if (!d && v.hasModifier(DESLIZ.id())) {
				v.removeModifier(DESLIZ.id());
			}
		}
	}

	@Override
	protected float objetivoValor(final int i) {
		return switch (i) {
			case 1 -> this.deslizando() ? 1.0F : 0.0F;
			case 2 -> this.isInWater() ? 1.0F : 0.0F;
			default -> 0.0F;
		};
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.COD) || s.is(ModItems.GUSANO);
	}
}
