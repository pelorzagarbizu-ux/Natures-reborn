package es.animales;

import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AnimalesMod implements ModInitializer {
	public static final String MOD_ID = "animales";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static Identifier id(final String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}

	@Override
	public void onInitialize() {
		ModSonidos.init();
		ModEffects.init();
		ModBlocks.init();
		ModEntities.init();
		ModItems.init();
		ModAldeanos.init();
		ModEventos.init();
		LOGGER.info("Animales cargado");
	}
}
