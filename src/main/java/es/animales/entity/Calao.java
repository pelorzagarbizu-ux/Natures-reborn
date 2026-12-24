package es.animales.entity;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/**
 * Cálao: si le das fruta, la lanza al aire y la caza al vuelo. Presumido desde el huevo.
 */
public class Calao extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.PARROT_AMBIENT, SoundEvents.PARROT_HURT, SoundEvents.PARROT_DEATH, null, 0.5F, 0.05F);
	public static final int PICOTEAR = 1, ALISARSE = 2, LANZAR_FRUTA = 3, ESTIRAR_ALA = 4, DORMIR = 5, TAMBORILEAR = 6;

	public Calao(final EntityType<? extends Calao> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 12.0).add(Attributes.MOVEMENT_SPEED, 0.2).add(Attributes.FLYING_SPEED, 0.5).add(Attributes.FALL_DAMAGE_MULTIPLIER, 0.0);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean vuela() { return true; }

	@Override
	protected float objetivoValor(final int i) {
		return i == 1 && !this.onGround() && !this.isInWater() ? 1.0F : 0.0F;
	}

	/** Con fruta en la mano: primero el numerito, luego se la come. */
	@Override
	public InteractionResult mobInteract(final Player player, final InteractionHand hand) {
		boolean fruta = this.isFood(player.getItemInHand(hand));
		InteractionResult r = super.mobInteract(player, hand);
		if (fruta && r.consumesAction() && !this.level().isClientSide() && this.onGround()) {
			this.lookAt(player, 360F, 30F);
			this.yBodyRot = this.getYRot();
			this.empezarAccion(LANZAR_FRUTA, 60);
		}
		return r;
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 20) {
			this.empezarAccion(PICOTEAR, 90);
		} else if (dado < 40) {
			this.empezarAccion(ALISARSE, 110);
		} else if (dado < 62) {
			this.empezarAccion(LANZAR_FRUTA, 60);
		} else if (dado < 74) {
			this.empezarAccion(ESTIRAR_ALA, 70);
		} else if (dado < 84) {
			this.empezarAccion(DORMIR, 188);
		} else {
			this.empezarAccion(TAMBORILEAR, 74);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == LANZAR_FRUTA && pasados == 27) {
			this.playSound(SoundEvents.GENERIC_EAT.value(), 0.5F, 1.3F);
			this.heal(1.0F);
		}
		if (accion == TAMBORILEAR && pasados > 12 && pasados < 60 && pasados % 7 == 0) {
			this.playSound(SoundEvents.WOOD_HIT, 0.3F, 1.2F);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 46 ? 0 : dado < 72 ? 1 : dado < 91 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.0; case 2 -> 0.92; case 3 -> 0.96; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.APPLE) || s.is(Items.MELON_SLICE) || s.is(Items.SWEET_BERRIES) || s.is(Items.GLOW_BERRIES);
	}
}
