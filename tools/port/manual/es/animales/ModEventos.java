package es.animales;

import es.animales.presa.PresaCastor;
import es.animales.presa.PresaComando;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.ItemAttributeModifierEvent;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.LootTableLoadEvent;
import net.neoforged.neoforge.event.entity.living.LivingEvent;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.level.BlockEvent;
import net.neoforged.neoforge.event.level.ChunkEvent;

/** Todo lo que el mod hace reaccionando a cosas del juego (romper bloques, daño, mundo nuevo, comandos). */
public final class ModEventos {
	private ModEventos() {}

	public static void init() {
		// grillos entre la hierba y gusanos al cavar tierra o barro
		NeoForge.EVENT_BUS.addListener((BlockEvent.BreakEvent ev) -> {
			if (!(ev.getLevel() instanceof ServerLevel sl) || ev.getPlayer().isCreative()) {
				return;
			}
			var state = ev.getState();
			BlockPos pos = ev.getPos();
			if ((state.is(Blocks.SHORT_GRASS) || state.is(Blocks.TALL_GRASS) || state.is(Blocks.FERN)) && sl.getRandom().nextInt(16) == 0) {
				Block.popResource(sl, pos, new ItemStack(ModItems.GRILLO));
			} else if ((state.is(Blocks.DIRT) || state.is(Blocks.GRASS_BLOCK) || state.is(Blocks.MUD) || state.is(Blocks.ROOTED_DIRT)
					|| state.is(Blocks.COARSE_DIRT)) && sl.getRandom().nextInt(ev.getPlayer().getMainHandItem().is(ItemTags.SHOVELS) ? 12 : 30) == 0) {
				Block.popResource(sl, pos, new ItemStack(ModItems.GUSANO));
			}
		});

		NeoForge.EVENT_BUS.addListener((LivingIncomingDamageEvent ev) -> {
			LivingEntity e = ev.getEntity();
			var source = ev.getSource();
			// botas de plumas: sin daño de caída
			if (source.is(DamageTypeTags.IS_FALL) && e.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.FEET).is(ModItems.BOTAS_PLUMAS)) {
				ev.setCanceled(true);
				return;
			}
			// armadura de escamas: las flechas rebotan a veces (hasta un 48 % con las cuatro piezas)
			if (source.is(DamageTypeTags.IS_PROJECTILE)) {
				int n = ModItems.piezasPuestas(e, ModItems.CASCO_ESCAMAS, ModItems.PETO_ESCAMAS, ModItems.PANTALON_ESCAMAS, ModItems.BOTAS_ESCAMAS);
				if (n > 0 && e.getRandom().nextFloat() < 0.12F * n) {
					e.level().playSound(null, e.blockPosition(), SoundEvents.SHIELD_BLOCK, SoundSource.PLAYERS, 0.8F, 1.4F);
					ev.setCanceled(true);
				}
			}
		});

		// daga de diente de tiburón: hace sangrar
		NeoForge.EVENT_BUS.addListener((LivingDamageEvent.Post ev) -> {
			var source = ev.getSource();
			if (ev.getNewDamage() > 0 && source.getEntity() instanceof LivingEntity a && source.getDirectEntity() == a
					&& a.getMainHandItem().is(ModItems.DAGA_TIBURON)) {
				ev.getEntity().addEffect(new MobEffectInstance(ModEffects.SANGRADO, 100, 0), a);
			}
		});

		// camuflaje (camaleón domesticado cerca): los monstruos solo te detectan desde muy cerca
		NeoForge.EVENT_BUS.addListener((LivingEvent.LivingVisibilityEvent ev) -> {
			if (ev.getEntity().hasEffect(ModEffects.CAMUFLAJE)) {
				ev.modifyVisibility(0.4);
			}
		});

		// presas de castor en algunos ríos al generar el mundo
		NeoForge.EVENT_BUS.addListener((ChunkEvent.Load ev) -> {
			if (!ev.isNewChunk() || !(ev.getLevel() instanceof ServerLevel level)) {
				return;
			}
			if (level.getRandom().nextInt(14) != 0) {
				return;
			}
			BlockPos c = ev.getChunk().getPos().getMiddleBlockPosition(level.getSeaLevel());
			if (!level.getBiome(c).is(BiomeTags.IS_RIVER)) {
				return;
			}
			level.getServer().execute(() -> {
				BlockPos sup = level.getHeightmapPos(Heightmap.Types.WORLD_SURFACE, c);
				PresaCastor.construir(level, sup, PresaCastor.Tamano.values()[level.getRandom().nextInt(2)], true);
			});
		});

		// pesca: los peces comestibles del mod salen también con la caña
		NeoForge.EVENT_BUS.addListener((LootTableLoadEvent ev) -> {
			if (ev.getName().equals(net.minecraft.world.level.storage.loot.BuiltInLootTables.FISHING_FISH.location())) {
				var pool = net.minecraft.world.level.storage.loot.LootPool.lootPool().setRolls(net.minecraft.world.level.storage.loot.providers.number.ConstantValue.exactly(1.0F))
					.when(net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition.randomChance(0.34F));
				for (net.minecraft.world.item.Item pez : ModItems.PESCADOS.values()) {
					pool.add(net.minecraft.world.level.storage.loot.entries.LootItem.lootTableItem(pez).setWeight(2));
				}
				ev.getTable().addPool(pool.build());
			}
		});

		// cebo: con un gusano o un grillo en la otra mano, la caña normal pesca más rápido
		NeoForge.EVENT_BUS.addListener((PlayerInteractEvent.RightClickItem ev) -> {
			var player = ev.getEntity();
			var hand = ev.getHand();
			ItemStack s = player.getItemInHand(hand);
			if (s.is(net.minecraft.world.item.Items.FISHING_ROD) && player.fishing == null && es.animales.item.Cebo.tieneCebo(player, hand)) {
				es.animales.item.Cebo.lanzar(ev.getLevel(), player, hand, 0, 0);
				ev.setCancellationResult(net.minecraft.world.InteractionResult.SUCCESS);
				ev.setCanceled(true);
			}
		});

		NeoForge.EVENT_BUS.addListener((RegisterCommandsEvent ev) -> PresaComando.registrar(ev.getDispatcher()));

		// extras de la armadura (velocidad, aire bajo el agua...)
		NeoForge.EVENT_BUS.addListener((ItemAttributeModifierEvent ev) -> {
			ModItems.Extra x = ModItems.EXTRAS.get(ev.getItemStack().getItem());
			if (x != null) {
				ev.addModifier(x.atributo(), new net.minecraft.world.entity.ai.attributes.AttributeModifier(x.id(), x.valor(), x.operacion()), x.ranura());
			}
		});
	}
}
