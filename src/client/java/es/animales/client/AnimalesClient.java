package es.animales.client;

import es.animales.AnimalesMod;
import es.animales.ModEntities;
import es.animales.client.model.ErizoLayer;
import es.animales.client.render.ErizoRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.model.geom.ModelLayerLocation;

public class AnimalesClient implements ClientModInitializer {
	public static final ModelLayerLocation CAPA_ERIZO = new ModelLayerLocation(AnimalesMod.id("erizo"), "main");

	@Override
	public void onInitializeClient() {
		ModelLayerRegistry.registerModelLayer(CAPA_ERIZO, ErizoLayer::create);
		EntityRendererRegistry.register(ModEntities.ERIZO, ErizoRenderer::new);
	}
}
