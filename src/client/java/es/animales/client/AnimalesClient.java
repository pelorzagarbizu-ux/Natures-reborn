package es.animales.client;

import es.animales.AnimalesMod;
import es.animales.ModEntities;
import es.animales.client.model.AnimalModel;
import es.animales.client.model.ErizoLayer;
import es.animales.client.model.JabaliModel;
import es.animales.client.model.capas.JabaliLayer;
import es.animales.client.model.capas.TigreLayer;
import es.animales.client.model.TigreModel;
import es.animales.client.render.AnimalRenderer;
import es.animales.client.render.ErizoRenderer;
import es.animales.entity.AnimalBase;
import java.util.function.Function;
import java.util.function.Supplier;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.world.entity.EntityType;

public class AnimalesClient implements ClientModInitializer {
	public static final ModelLayerLocation CAPA_ERIZO = new ModelLayerLocation(AnimalesMod.id("erizo"), "main");

	@Override
	public void onInitializeClient() {
		ModelLayerRegistry.registerModelLayer(CAPA_ERIZO, ErizoLayer::create);
		EntityRendererRegistry.register(ModEntities.ERIZO, ErizoRenderer::new);

		animal(ModEntities.JABALI, "jabali", JabaliLayer::create, JabaliModel::new, 0.6F, 1.0F, true);
		animal(ModEntities.TIGRE, "tigre", TigreLayer::create, TigreModel::new, 0.8F, 1.0F, false);
	}

	private static <T extends AnimalBase> void animal(final EntityType<T> tipo, final String id, final Supplier<LayerDefinition> capa,
			final Function<ModelPart, AnimalModel> modelo, final float sombra, final float escala, final boolean conCria) {
		ModelLayerLocation loc = new ModelLayerLocation(AnimalesMod.id(id), "main");
		ModelLayerRegistry.registerModelLayer(loc, capa::get);
		EntityRendererRegistry.register(tipo, ctx -> new AnimalRenderer<>(ctx, id, loc, modelo, sombra, escala, conCria));
	}
}
