package es.animales.entity;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/**
 * Pavo real: pacífico y domesticable con semillas. El macho despliega su cola en abanico y la hace vibrar cuando
 * hay una hembra o un jugador cerca, y suelta su grito agudo. La pava (hembra) es parda y sin abanico.
 */
public class PavoReal extends AnimalBase {
	public static final int VARIANTE_HEMBRA = 1;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.PARROT_AMBIENT, SoundEvents.PARROT_HURT, SoundEvents.PARROT_DEATH,
		SoundEvents.CHICKEN_STEP, 0.6F, 0.1F);
	private int abanico;

	public PavoReal(final EntityType<? extends PavoReal> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 10.0).add(Attributes.MOVEMENT_SPEED, 0.24);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override public int variantes() { return 2; }
	@Override public boolean domesticable() { return true; }
	@Override public boolean comidaDomesticar(final ItemStack s) { return s.is(Items.WHEAT_SEEDS) || s.is(Items.MELON_SEEDS); }

	public boolean hembra() { return this.variante() == VARIANTE_HEMBRA; }

	@Override
	protected Component getTypeName() {
		return this.hembra() ? Component.translatable("entity.animales.pava_real") : super.getTypeName();
	}

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		if (this.abanico > 0) {
			this.abanico--;
			if (this.abanico % 20 == 0) {
				this.playSound(SoundEvents.ELYTRA_FLYING, 0.25F, 2.0F);   // vibración de las plumas
			}
		} else if (!this.hembra() && !this.isBaby() && this.onGround() && this.random.nextInt(400) == 0) {
			boolean publico = !Util.cerca(this, Player.class, 8).isEmpty()
				|| Util.cerca(this, PavoReal.class, 10).stream().anyMatch(PavoReal::hembra);
			if (publico) {
				this.abanico = 160;
				this.playSound(SoundEvents.PARROT_AMBIENT, 1.5F, 0.5F);
			}
		}
	}

	@Override
	public boolean isImmobile() {
		return super.isImmobile() || this.abanico > 0;
	}

	@Override
	protected float objetivoValor(final int i) {
		return i == 1 && this.abanico > 0 ? 1.0F : 0.0F;   // abanico abierto
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.WHEAT_SEEDS) || s.is(Items.MELON_SEEDS) || s.is(Items.PUMPKIN_SEEDS);
	}
}
