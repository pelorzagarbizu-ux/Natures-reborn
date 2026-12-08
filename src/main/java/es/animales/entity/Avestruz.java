package es.animales.entity;

import es.animales.ModItems;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

/**
 * Avestruz: el ave más grande y la más rápida corriendo. Huye a toda velocidad, pero si la acorralas da patadas
 * tremendas. Se domestica con trigo; domesticada y con silla se puede montar (corre muchísimo).
 * Las hembras (pardas) ponen de vez en cuando un huevo enorme.
 */
public class Avestruz extends AnimalBase {
	public static final int VARIANTE_HEMBRA = 1;
	public static final int ESP_PICOTEAR = 0;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.CAMEL_AMBIENT, SoundEvents.CAMEL_HURT, SoundEvents.CAMEL_DEATH,
		SoundEvents.CHICKEN_STEP, 1.2F, 0.1F);
	private int huevo = 6000 + this.random.nextInt(6000);

	public Avestruz(final EntityType<? extends Avestruz> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 24.0).add(Attributes.MOVEMENT_SPEED, 0.32)
			.add(Attributes.ATTACK_DAMAGE, 5.0).add(Attributes.ATTACK_KNOCKBACK, 1.5).add(Attributes.STEP_HEIGHT, 1.1)
			.add(Attributes.JUMP_STRENGTH, 0.6);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override public int variantes() { return 2; }
	@Override public boolean domesticable() { return true; }
	@Override public boolean comidaDomesticar(final ItemStack s) { return s.is(Items.WHEAT); }
	@Override protected int dificultadDomesticar() { return 5; }

	public boolean hembra() { return this.variante() == VARIANTE_HEMBRA; }

	@Override
	protected Component getTypeName() {
		return this.hembra() ? Component.translatable("entity.animales.avestruz_hembra") : super.getTypeName();
	}

	// ---- montura ----

	@Override
	public boolean canUseSlot(final EquipmentSlot slot) {
		return slot != EquipmentSlot.SADDLE ? super.canUseSlot(slot) : this.isAlive() && !this.isBaby() && this.isTame();
	}

	@Override
	public InteractionResult mobInteract(final Player player, final InteractionHand hand) {
		ItemStack stack = player.getItemInHand(hand);
		if (this.isTame() && this.isOwnedBy(player) && !this.isBaby()) {
			if (!this.isSaddled() && this.isEquippableInSlot(stack, EquipmentSlot.SADDLE)) {
				return stack.interactLivingEntity(player, this, hand);
			}
			if (this.isSaddled() && !this.isVehicle() && !player.isSecondaryUseActive() && !this.isFood(stack) && !this.comidaDomesticar(stack)) {
				if (!this.level().isClientSide()) {
					this.setOrderedToSit(false);
					player.startRiding(this);
				}
				return InteractionResult.SUCCESS;
			}
		}
		return super.mobInteract(player, hand);
	}

	@Override
	public @Nullable LivingEntity getControllingPassenger() {
		return this.isSaddled() && this.getFirstPassenger() instanceof Player p ? p : super.getControllingPassenger();
	}

	@Override
	protected void tickRidden(final Player controller, final Vec3 riddenInput) {
		super.tickRidden(controller, riddenInput);
		this.setRot(controller.getYRot(), controller.getXRot() * 0.5F);
		this.yRotO = this.yBodyRot = this.yHeadRot = this.getYRot();
	}

	@Override
	protected Vec3 getRiddenInput(final Player controller, final Vec3 selfInput) {
		float lado = controller.xxa * 0.5F;
		float frente = controller.zza;
		return new Vec3(lado, 0.0, frente <= 0.0F ? frente * 0.25F : frente);
	}

	@Override
	protected float getRiddenSpeed(final Player controller) {
		return (float) this.getAttributeValue(Attributes.MOVEMENT_SPEED) * 1.15F;
	}

	@Override
	public boolean isImmobile() {
		return this.isVehicle() ? false : super.isImmobile();
	}

	// ---- huevos ----

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		if (this.hembra() && !this.isBaby() && --this.huevo <= 0) {
			this.huevo = 6000 + this.random.nextInt(6000);
			this.spawnAtLocation(level, new ItemStack(ModItems.HUEVO_AVESTRUZ));
			this.playSound(SoundEvents.CHICKEN_EGG, 1.0F, 0.6F);
		}
	}

	@Override
	protected float objetivoValor(final int i) {
		return switch (i) {
			case 1 -> this.getDeltaMovement().horizontalDistanceSqr() > 0.02 ? 1.0F : 0.0F;   // carrera
			case 2 -> this.isVehicle() ? 1.0F : 0.0F;                                          // montada
			default -> 0.0F;
		};
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.WHEAT) || s.is(Items.BEETROOT) || s.is(Items.SHORT_GRASS);
	}
}
