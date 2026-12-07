package es.animales.client;

import es.animales.AnimalesMod;
import es.animales.ModEntities;
import es.animales.client.model.AnimalModel;
import es.animales.client.model.ErizoLayer;
import es.animales.client.model.JabaliModel;
import es.animales.client.model.capas.JabaliLayer;
import es.animales.client.model.capas.TigreLayer;
import es.animales.client.model.capas.ArdillaLayer;
import es.animales.client.model.ArdillaModel;
import es.animales.client.model.capas.FocaLayer;
import es.animales.client.model.FocaModel;
import es.animales.client.model.capas.TortugaGiganteLayer;
import es.animales.client.model.TortugaGiganteModel;
import es.animales.client.model.capas.BisonteLayer;
import es.animales.client.model.BisonteModel;
import es.animales.client.model.capas.HipopotamoLayer;
import es.animales.client.model.HipopotamoModel;
import es.animales.client.model.capas.TejonLayer;
import es.animales.client.model.TejonModel;
import es.animales.client.model.capas.NutriaLayer;
import es.animales.client.model.NutriaModel;
import es.animales.client.model.capas.FlamencoLayer;
import es.animales.client.model.FlamencoModel;
import es.animales.client.model.capas.KoalaLayer;
import es.animales.client.model.KoalaModel;
import es.animales.client.model.capas.CanguroLayer;
import es.animales.client.model.CanguroModel;
import es.animales.client.model.capas.JirafaLayer;
import es.animales.client.model.JirafaModel;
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
		animal(ModEntities.NUTRIA, "nutria", NutriaLayer::create, NutriaModel::new, 0.4F, 1.0F, false);
		animal(ModEntities.FLAMENCO, "flamenco", FlamencoLayer::create, FlamencoModel::new, 0.35F, 1.0F, false);
		animal(ModEntities.KOALA, "koala", KoalaLayer::create, KoalaModel::new, 0.45F, 1.0F, false);
		animal(ModEntities.CANGURO, "canguro", CanguroLayer::create, CanguroModel::new, 0.5F, 1.0F, false);
		animal(ModEntities.JIRAFA, "jirafa", JirafaLayer::create, JirafaModel::new, 0.8F, 1.0F, false);
		animal(ModEntities.ARDILLA, "ardilla", ArdillaLayer::create, ArdillaModel::new, 0.25F, 1.0F, false);
		animal(ModEntities.FOCA, "foca", FocaLayer::create, FocaModel::new, 0.55F, 1.0F, false);
		animal(ModEntities.TORTUGA_GIGANTE, "tortuga_gigante", TortugaGiganteLayer::create, TortugaGiganteModel::new, 0.75F, 1.0F, false);
		animal(ModEntities.BISONTE, "bisonte", BisonteLayer::create, BisonteModel::new, 0.9F, 1.0F, false);
		animal(ModEntities.HIPOPOTAMO, "hipopotamo", HipopotamoLayer::create, HipopotamoModel::new, 0.95F, 1.0F, false);
		animal(ModEntities.TEJON, "tejon", TejonLayer::create, TejonModel::new, 0.45F, 1.0F, false);
	}

	private static <T extends AnimalBase> void animal(final EntityType<T> tipo, final String id, final Supplier<LayerDefinition> capa,
			final Function<ModelPart, AnimalModel> modelo, final float sombra, final float escala, final boolean conCria) {
		ModelLayerLocation loc = new ModelLayerLocation(AnimalesMod.id(id), "main");
		ModelLayerRegistry.registerModelLayer(loc, capa::get);
		EntityRendererRegistry.register(tipo, ctx -> new AnimalRenderer<>(ctx, id, loc, modelo, sombra, escala, conCria));
	}
}
