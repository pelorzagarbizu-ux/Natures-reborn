package es.animales.entity;

import es.animales.ModItems;
import es.animales.entity.ai.AccionQuietaGoal;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/** Ardilla roja: pacífica y rapidísima. Se sienta a roer bellotas y sale disparada al menor susto. */
public class Ardilla extends AnimalBase {
	public static final int ESP_ROER = 0;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.FOX_SNIFF, SoundEvents.RABBIT_HURT, SoundEvents.RABBIT_DEATH,
		null, 1.9F, 0.0F);

	public Ardilla(final EntityType<? extends Ardilla> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 6.0).add(Attributes.MOVEMENT_SPEED, 0.33);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected double velocidadHuida() { return 2.1; }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, ESP_ROER, 60, 250, m -> true, m -> {
			if (m.tickCount % 6 == 0) {
				m.playSound(SoundEvents.FOX_EAT, 0.3F, 1.9F);
			}
		}));
	}

	@Override
	public int getAmbientSoundInterval() { return 160; }

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ModItems.BELLOTA) || s.is(Items.SWEET_BERRIES);
	}
}
