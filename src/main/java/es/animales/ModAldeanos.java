package es.animales;

import com.google.common.collect.ImmutableSet;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import java.util.Map;
import java.util.Set;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.entity.ai.village.poi.PoiTypes;
import net.minecraft.world.entity.npc.villager.VillagerProfession;
import net.minecraft.world.item.trading.TradeSet;
import net.minecraft.world.level.block.state.BlockState;

/**
 * El aldeano naturalista: un oficio nuevo cuyo puesto de trabajo es la pecera. Compra grillos, gusanos, plumas,
 * astas y escamas, y vende el cuaderno, el silbato, la jaula, los prismáticos, el guante y algún huevo de animal raro.
 * Sus intercambios están en datos (data/animales/villager_trade y trade_set), como los de los aldeanos normales.
 */
public final class ModAldeanos {
	public static final ResourceKey<PoiType> PUESTO = ResourceKey.create(Registries.POINT_OF_INTEREST_TYPE, AnimalesMod.id("naturalista"));
	public static final ResourceKey<VillagerProfession> NATURALISTA = ResourceKey.create(Registries.VILLAGER_PROFESSION, AnimalesMod.id("naturalista"));

	private ModAldeanos() {}

	public static final ResourceKey<PoiType> PUESTO_ESPELEOLOGO = ResourceKey.create(Registries.POINT_OF_INTEREST_TYPE, AnimalesMod.id("espeleologo"));
	public static final ResourceKey<VillagerProfession> ESPELEOLOGO = ResourceKey.create(Registries.VILLAGER_PROFESSION, AnimalesMod.id("espeleologo"));

	private static ResourceKey<TradeSet> nivel(final String oficio, final int n) {
		return ResourceKey.create(Registries.TRADE_SET, AnimalesMod.id(oficio + "/level_" + n));
	}

	public static void init() {
		registrar("naturalista", PUESTO, NATURALISTA, ModBlocks.PECERA, SoundEvents.VILLAGER_WORK_FISHERMAN);
		registrar("espeleologo", PUESTO_ESPELEOLOGO, ESPELEOLOGO, ModBlocks.FAROL_ESPELEOLOGO, SoundEvents.VILLAGER_WORK_TOOLSMITH);
	}

	@SuppressWarnings("unchecked")
	private static void registrar(final String oficio, final ResourceKey<PoiType> puesto, final ResourceKey<VillagerProfession> clave,
			final net.minecraft.world.level.block.Block bloque, final net.minecraft.sounds.SoundEvent sonido) {
		Set<BlockState> estados = Set.copyOf(bloque.getStateDefinition().getPossibleStates());
		Registry.register(BuiltInRegistries.POINT_OF_INTEREST_TYPE, puesto, new PoiType(estados, 1, 1));
		Holder<PoiType> holder = BuiltInRegistries.POINT_OF_INTEREST_TYPE.getOrThrow(puesto);
		// el mapa bloque → puesto de trabajo es privado en esta versión (Fabric ya no trae ayuda para esto)
		try {
			java.lang.reflect.Field campo = PoiTypes.class.getDeclaredField("TYPE_BY_STATE");
			campo.setAccessible(true);
			Map<BlockState, Holder<PoiType>> mapa = (Map<BlockState, Holder<PoiType>>) campo.get(null);
			for (BlockState s : estados) {
				mapa.put(s, holder);
			}
		} catch (ReflectiveOperationException e) {
			AnimalesMod.LOGGER.error("No se pudo registrar el puesto de trabajo de " + oficio, e);
		}
		Registry.register(BuiltInRegistries.VILLAGER_PROFESSION, clave, new VillagerProfession(
			Component.translatable("entity.animales.villager." + oficio),
			h -> h.is(puesto), h -> h.is(puesto),
			ImmutableSet.of(), ImmutableSet.of(),
			sonido,
			Int2ObjectMap.ofEntries(Int2ObjectMap.entry(1, nivel(oficio, 1)), Int2ObjectMap.entry(2, nivel(oficio, 2)), Int2ObjectMap.entry(3, nivel(oficio, 3)),
				Int2ObjectMap.entry(4, nivel(oficio, 4)), Int2ObjectMap.entry(5, nivel(oficio, 5)))));
	}
}
