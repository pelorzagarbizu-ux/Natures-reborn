package es.animales;

import es.animales.presa.PresaCastor;
import es.animales.presa.PresaComando;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerChunkEvents;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;

/** Todo lo que el mod hace reaccionando a cosas del juego (romper bloques, daño, mundo nuevo, comandos). */
public final class ModEventos {
	private ModEventos() {}

	public static void init() {
		// grillos entre la hierba y gusanos al cavar tierra o barro
		PlayerBlockBreakEvents.AFTER.register((level, player, pos, state, be) -> {
			if (!(level instanceof ServerLevel sl) || player.isCreative()) {
				return;
			}
			if ((state.is(Blocks.SHORT_GRASS) || state.is(Blocks.TALL_GRASS) || state.is(Blocks.FERN)) && sl.getRandom().nextInt(16) == 0) {
				Block.popResource(sl, pos, new ItemStack(ModItems.GRILLO));
			} else if ((state.is(Blocks.DIRT) || state.is(Blocks.GRASS_BLOCK) || state.is(Blocks.MUD) || state.is(Blocks.ROOTED_DIRT)
					|| state.is(Blocks.COARSE_DIRT)) && sl.getRandom().nextInt(player.getMainHandItem().is(ItemTags.SHOVELS) ? 12 : 30) == 0) {
				Block.popResource(sl, pos, new ItemStack(ModItems.GUSANO));
			}
		});

		ServerLivingEntityEvents.ALLOW_DAMAGE.register((e, source, cantidad) -> {
			// botas de plumas: sin daño de caída
			if (source.is(DamageTypeTags.IS_FALL) && e.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.FEET).is(ModItems.BOTAS_PLUMAS)) {
				return false;
			}
			// armadura de escamas: las flechas rebotan a veces (hasta un 48 % con las cuatro piezas)
			if (source.is(DamageTypeTags.IS_PROJECTILE)) {
				int n = ModItems.piezasPuestas(e, ModItems.CASCO_ESCAMAS, ModItems.PETO_ESCAMAS, ModItems.PANTALON_ESCAMAS, ModItems.BOTAS_ESCAMAS);
				if (n > 0 && e.getRandom().nextFloat() < 0.12F * n) {
					e.level().playSound(null, e.blockPosition(), SoundEvents.SHIELD_BLOCK.value(), SoundSource.PLAYERS, 0.8F, 1.4F);
					return false;
				}
			}
			return true;
		});

		// daga de diente de tiburón: hace sangrar
		ServerLivingEntityEvents.AFTER_DAMAGE.register((e, source, base, hecho, bloqueado) -> {
			if (!bloqueado && hecho > 0 && source.getEntity() instanceof LivingEntity a && source.getDirectEntity() == a
					&& a.getMainHandItem().is(ModItems.DAGA_TIBURON)) {
				e.addEffect(new MobEffectInstance(ModEffects.SANGRADO, 100, 0), a);
			}
		});

		// presas de castor en algunos ríos al generar el mundo
		ServerChunkEvents.CHUNK_GENERATE.register((level, chunk) -> {
			if (level.getRandom().nextInt(14) != 0) {
				return;
			}
			BlockPos c = chunk.getPos().getMiddleBlockPosition(level.getSeaLevel());
			if (!level.getBiome(c).is(BiomeTags.IS_RIVER)) {
				return;
			}
			level.getServer().execute(() -> {
				BlockPos sup = level.getHeightmapPos(Heightmap.Types.WORLD_SURFACE, c);
				PresaCastor.construir(level, sup, PresaCastor.Tamano.values()[level.getRandom().nextInt(2)], true);
			});
		});

		// pesca: los peces comestibles del mod salen también con la caña (dentro del grupo de 'pescado')
		net.fabricmc.fabric.api.loot.v3.LootTableEvents.MODIFY.register((clave, tabla, origen, registros) -> {
			if (clave.equals(net.minecraft.world.level.storage.loot.BuiltInLootTables.FISHING_FISH)) {
				tabla.modifyPools(pool -> {
					for (net.minecraft.world.item.Item pez : ModItems.PESCADOS.values()) {
						pool.add(net.minecraft.world.level.storage.loot.entries.LootItem.lootTableItem(pez).setWeight(2));
					}
				});
			}
		});
		// cebo: con un gusano o un grillo en la otra mano, la caña normal pesca más rápido
		net.fabricmc.fabric.api.event.player.UseItemCallback.EVENT.register((player, level, hand) -> {
			net.minecraft.world.item.ItemStack s = player.getItemInHand(hand);
			if (s.is(net.minecraft.world.item.Items.FISHING_ROD) && player.fishing == null && es.animales.item.Cebo.tieneCebo(player, hand)) {
				es.animales.item.Cebo.lanzar(level, player, hand, 0, 0);
				return net.minecraft.world.InteractionResult.SUCCESS;
			}
			return net.minecraft.world.InteractionResult.PASS;
		});
		CommandRegistrationCallback.EVENT.register((disp, ctx, sel) -> PresaComando.registrar(disp));
	}
}
