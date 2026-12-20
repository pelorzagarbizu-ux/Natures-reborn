package es.animales;

import com.google.common.collect.ImmutableSet;
import es.animales.port.TratosNaturalista;
import java.util.Map;
import java.util.Set;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.entity.ai.village.poi.PoiTypes;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.village.VillagerTradesEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * El aldeano naturalista: un oficio nuevo cuyo puesto de trabajo es la pecera. Compra grillos, gusanos, plumas,
 * astas y escamas, y vende el cuaderno, el silbato, la jaula, los prismáticos, el guante y algún huevo de animal raro.
 */
public final class ModAldeanos {
	public static final DeferredRegister<PoiType> PUESTOS = DeferredRegister.create(Registries.POINT_OF_INTEREST_TYPE, AnimalesMod.MOD_ID);
	public static final DeferredRegister<VillagerProfession> OFICIOS = DeferredRegister.create(Registries.VILLAGER_PROFESSION, AnimalesMod.MOD_ID);

	public static final DeferredHolder<PoiType, PoiType> PUESTO = PUESTOS.register("naturalista",
		() -> new PoiType(Set.copyOf(ModBlocks.PECERA.getStateDefinition().getPossibleStates()), 1, 1));
	public static final DeferredHolder<VillagerProfession, VillagerProfession> NATURALISTA = OFICIOS.register("naturalista",
		() -> new VillagerProfession("naturalista", h -> h.is(PUESTO.getKey()), h -> h.is(PUESTO.getKey()),
			ImmutableSet.of(), ImmutableSet.of(), SoundEvents.VILLAGER_WORK_FISHERMAN));

	private ModAldeanos() {}

	@SuppressWarnings("unchecked")
	public static void init(final IEventBus bus) {
		bus.addListener((FMLCommonSetupEvent ev) -> ev.enqueueWork(() -> {
			// el mapa bloque → puesto de trabajo es privado: se rellena a mano
			try {
				java.lang.reflect.Field campo = PoiTypes.class.getDeclaredField("TYPE_BY_STATE");
				campo.setAccessible(true);
				Map<BlockState, Holder<PoiType>> mapa = (Map<BlockState, Holder<PoiType>>) campo.get(null);
				for (BlockState s : ModBlocks.PECERA.getStateDefinition().getPossibleStates()) {
					mapa.put(s, PUESTO);
				}
			} catch (ReflectiveOperationException e) {
				AnimalesMod.LOGGER.error("No se pudo registrar la pecera como puesto de trabajo", e);
			}
		}));
		NeoForge.EVENT_BUS.addListener((VillagerTradesEvent ev) -> {
			if (ev.getType() == NATURALISTA.get()) {
				for (int n = 1; n <= 5; n++) {
					ev.getTrades().get(n).addAll(TratosNaturalista.nivel(n));
				}
			}
		});
	}
}
