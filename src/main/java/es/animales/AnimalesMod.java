package es.animales;

import es.animales.port.Registro;
import es.animales.port.Spawns;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(AnimalesMod.MOD_ID)
public class AnimalesMod {
	public static final String MOD_ID = "animales";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static final DeferredRegister<com.mojang.serialization.MapCodec<? extends net.neoforged.neoforge.common.world.BiomeModifier>> MODIFICADORES =
		DeferredRegister.create(NeoForgeRegistries.Keys.BIOME_MODIFIER_SERIALIZERS, MOD_ID);

	public static ResourceLocation id(final String path) {
		return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
	}

	public AnimalesMod(final IEventBus bus) {
		ModEffects.EFECTOS.register(bus);
		ModAldeanos.PUESTOS.register(bus);
		ModAldeanos.OFICIOS.register(bus);
		MODIFICADORES.register("spawns", () -> Spawns.CODEC);
		MODIFICADORES.register(bus);
		ModBlocks.init();
		ModEntities.init();
		ModItems.MATERIALES_ARMADURA.register(bus);
		ModItems.init();
		ModAldeanos.init(bus);
		bus.addListener(Registro::alRegistrar);
		bus.addListener((net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent e) -> Registro.ATRIBUTOS.forEach(c -> c.accept(e)));
		bus.addListener((net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent e) -> Registro.COLOCACIONES.forEach(c -> c.accept(e)));
		bus.addListener((net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent e) -> ModItems.alConstruirPestana(e));
		ModEventos.init();
		LOGGER.info("Animales cargado");
	}
}
