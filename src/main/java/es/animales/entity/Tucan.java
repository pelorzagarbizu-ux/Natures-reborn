package es.animales.entity;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * Tucán: pacífico y volador, con un pico enorme y colorido. Se domestica con bayas dulces; domesticado se te posa
 * en el hombro (agáchate y haz clic con la mano vacía; vuelve a agacharte para que se baje).
 */
public class Tucan extends AnimalBase {
	public static final int ESP_PICOTEAR = 0;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.PARROT_AMBIENT, SoundEvents.PARROT_HURT, SoundEvents.PARROT_DEATH,
		SoundEvents.PARROT_STEP, 0.75F, 0.1F);

	public Tucan(final EntityType<? extends Tucan> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 8.0).add(Attributes.MOVEMENT_SPEED, 0.2)
			.add(Attributes.FLYING_SPEED, 0.5).add(Attributes.FALL_DAMAGE_MULTIPLIER, 0.0);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean vuela() { return !this.subidoAlDueno(); }
	@Override public boolean domesticable() { return true; }
	@Override public boolean comidaDomesticar(final ItemStack s) { return s.is(Items.SWEET_BERRIES) || s.is(Items.GLOW_BERRIES); }
	@Override public boolean seSubeAlDueno() { return true; }
	@Override protected Vec3 posicionEnDueno() { return new Vec3(0.42, 1.38, 0); }

	@Override
	protected float objetivoValor(final int i) {
		return switch (i) {
			case 1 -> this.onGround() || this.subidoAlDueno() || this.isInSittingPose() ? 0.0F : 1.0F;   // volando
			default -> 0.0F;
		};
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.MELON_SLICE) || s.is(Items.SWEET_BERRIES) || s.is(Items.GLOW_BERRIES);
	}
}
