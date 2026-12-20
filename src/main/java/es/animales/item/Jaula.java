package es.animales.item;

import es.animales.entity.AnimalBase;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.context.UseOnContext;

/**
 * Trampa-jaula: atrapa vivo a un animal pequeño del mod (erizo, suricata, ardilla...) para llevarlo a otro sitio.
 * Haz clic en el animal para meterlo y en el suelo para soltarlo. Recuerda si era tuyo, su vida, su nombre y su aspecto.
 */
public class Jaula extends Item {
	public static final float TAMANO_MAX = 0.8F;

	public Jaula(final Properties properties) {
		super(properties);
	}

	public static boolean llena(final ItemStack s) {
		return s.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().contains("animal");
	}

	@Override
	public InteractionResult interactLivingEntity(final ItemStack stack, final Player player, final LivingEntity objetivo, final InteractionHand hand) {
		if (llena(stack) || !(objetivo instanceof net.minecraft.world.entity.TamableAnimal a) || a.getBbWidth() > TAMANO_MAX
				|| !BuiltInRegistries.ENTITY_TYPE.getKey(a.getType()).getNamespace().equals("animales")
				|| (a instanceof AnimalBase ab && ab.subidoAlDueno()) || (a.isTame() && !a.isOwnedBy(player))) {
			return InteractionResult.PASS;
		}
		if (!player.level().isClientSide()) {
			CompoundTag t = new CompoundTag();
			t.putString("animal", BuiltInRegistries.ENTITY_TYPE.getKey(a.getType()).toString());
			t.putFloat("vida", a.getHealth());
			t.putInt("variante", a instanceof AnimalBase ab ? ab.variante()
				: a instanceof es.animales.entity.Erizo erizo ? erizo.variante() : 0);
			t.putBoolean("cria", a.isBaby());
			if (a.isTame()) {
				t.putBoolean("tuyo", true);
			}
			if (a.hasCustomName()) {
				t.putString("nombre", a.getCustomName().getString());
			}
			ItemStack llena = stack.split(1);
			llena.set(DataComponents.CUSTOM_DATA, CustomData.of(t));
			llena.set(DataComponents.ITEM_NAME, Component.translatable("item.animales.jaula_con", a.getName()));
			if (!player.getInventory().add(llena) && player.level() instanceof ServerLevel sl) {
				player.spawnAtLocation(sl, llena);
			}
			a.playSound(SoundEvents.CHAIN_PLACE, 1.0F, 1.2F);
			a.discard();
		}
		return InteractionResult.SUCCESS;
	}

	@Override
	public InteractionResult useOn(final UseOnContext ctx) {
		ItemStack stack = ctx.getItemInHand();
		if (!llena(stack)) {
			return InteractionResult.PASS;
		}
		if (ctx.getLevel() instanceof ServerLevel sl) {
			CompoundTag t = stack.get(DataComponents.CUSTOM_DATA).copyTag();
			Optional<EntityType<?>> tipo = BuiltInRegistries.ENTITY_TYPE.getOptional(ResourceLocation.parse(t.getStringOr("animal", "")));
			BlockPos pos = ctx.getClickedPos().relative(ctx.getClickedFace());
			if (tipo.isPresent() && tipo.get().create(sl, EntitySpawnReason.BUCKET) instanceof net.minecraft.world.entity.TamableAnimal a) {
				a.snapTo(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5, ctx.getRotation() + 180, 0);
				if (a instanceof AnimalBase ab) {
					ab.fijarVariante(t.getIntOr("variante", 0));
				}
				if (a instanceof es.animales.entity.Erizo erizo) {
					erizo.fijarVariante(t.getIntOr("variante", 0));
				}
				if (t.getBooleanOr("cria", false)) {
					a.setAge(-24000);
				}
				if (t.getBooleanOr("tuyo", false) && ctx.getPlayer() != null) {
					a.tame(ctx.getPlayer());
				}
				t.getString("nombre").ifPresent(n -> a.setCustomName(Component.literal(n)));
				a.setHealth(t.getFloatOr("vida", a.getMaxHealth()));
				a.setPersistenceRequired();
				sl.addFreshEntity(a);
				a.playSound(SoundEvents.CHAIN_BREAK, 1.0F, 1.2F);
			}
			stack.remove(DataComponents.CUSTOM_DATA);
			stack.remove(DataComponents.ITEM_NAME);
		}
		return InteractionResult.SUCCESS;
	}
}
