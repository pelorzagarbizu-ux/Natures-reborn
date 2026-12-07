package es.animales.entity;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/** Foca: pacífica. Torpe en tierra, ágil en el agua. Toma el sol tumbada y aplaude si le enseñas un pez. */
public class Foca extends AnimalBase {
	public static final int ESP_APLAUDIR = 0;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.FOX_SCREECH, SoundEvents.DOLPHIN_HURT, SoundEvents.DOLPHIN_DEATH,
		null, 0.6F, 0.0F);
	private int quietaTicks;

	public Foca(final EntityType<? extends Foca> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 14.0).add(Attributes.MOVEMENT_SPEED, 0.14)
			.add(Attributes.WATER_MOVEMENT_EFFICIENCY, 1.0);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean anfibio() { return true; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		if (this.tickCount % 50 == 0 && !this.isInWater()) {
			Player p = level.getNearestPlayer(this, 6.0);
			if (p != null && (this.isFood(p.getMainHandItem()) || this.isFood(p.getOffhandItem()))) {
				this.animacionEspecial(ESP_APLAUDIR);
				this.playSound(SoundEvents.FOX_SCREECH, 0.8F, 0.75F);
			}
		}
	}

	@Override
	public void tick() {
		super.tick();
		if (this.level().isClientSide()) {
			this.quietaTicks = this.getDeltaMovement().horizontalDistanceSqr() < 0.0002 && !this.isInWater() ? this.quietaTicks + 1 : 0;
		}
	}

	@Override
	protected float objetivoValor(final int i) {
		return switch (i) {
			case 1 -> this.quietaTicks > 100 ? 1.0F : 0.0F;   // tumbada al sol, de lado
			case 2 -> this.isInWater() ? 1.0F : 0.0F;
			default -> 0.0F;
		};
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.COD) || s.is(Items.SALMON);
	}
}
