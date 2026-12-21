package es.animales.client;

import es.animales.AnimalesMod;
import es.animales.ModPeces;
import es.animales.client.render.PezRenderer;
import es.animales.entity.Pez;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.world.entity.EntityType;

/** Registro de los 40 peces en el cliente (generado por tools/gen). */
public final class PecesClient {
	private PecesClient() {}

	public static void init() {
		pez(ModPeces.ATUN, "atun", es.animales.client.model.capas.AtunLayer::create, 0.58F, false);
		pez(ModPeces.SARDINA, "sardina", es.animales.client.model.capas.SardinaLayer::create, 0.25F, false);
		pez(ModPeces.CABALLA, "caballa", es.animales.client.model.capas.CaballaLayer::create, 0.33F, false);
		pez(ModPeces.PEZ_ESPADA, "pez_espada", es.animales.client.model.capas.PezEspadaLayer::create, 0.58F, false);
		pez(ModPeces.PEZ_LUNA, "pez_luna", es.animales.client.model.capas.PezLunaLayer::create, 0.33F, false);
		pez(ModPeces.PEZ_LEON, "pez_leon", es.animales.client.model.capas.PezLeonLayer::create, 0.25F, false);
		pez(ModPeces.PEZ_PAYASO, "pez_payaso", es.animales.client.model.capas.PezPayasoLayer::create, 0.17F, false);
		pez(ModPeces.MERO, "mero", es.animales.client.model.capas.MeroLayer::create, 0.5F, false);
		pez(ModPeces.TRUCHA, "trucha", es.animales.client.model.capas.TruchaLayer::create, 0.33F, false);
		pez(ModPeces.CARPA, "carpa", es.animales.client.model.capas.CarpaLayer::create, 0.33F, false);
		pez(ModPeces.LUCIO, "lucio", es.animales.client.model.capas.LucioLayer::create, 0.5F, false);
		pez(ModPeces.PERCA, "perca", es.animales.client.model.capas.PercaLayer::create, 0.29F, false);
		pez(ModPeces.SILURO, "siluro", es.animales.client.model.capas.SiluroLayer::create, 0.67F, false);
		pez(ModPeces.PIRANA, "pirana", es.animales.client.model.capas.PiranaLayer::create, 0.21F, false);
		pez(ModPeces.ANCHOA, "anchoa", es.animales.client.model.capas.AnchoaLayer::create, 0.21F, false);
		pez(ModPeces.LUBINA, "lubina", es.animales.client.model.capas.LubinaLayer::create, 0.38F, false);
		pez(ModPeces.DORADA, "dorada", es.animales.client.model.capas.DoradaLayer::create, 0.33F, false);
		pez(ModPeces.MERLUZA, "merluza", es.animales.client.model.capas.MerluzaLayer::create, 0.42F, false);
		pez(ModPeces.RAPE, "rape", es.animales.client.model.capas.RapeLayer::create, 0.42F, true);
		pez(ModPeces.LENGUADO, "lenguado", es.animales.client.model.capas.LenguadoLayer::create, 0.29F, true);
		pez(ModPeces.BESUGO, "besugo", es.animales.client.model.capas.BesugoLayer::create, 0.29F, false);
		pez(ModPeces.SALMONETE, "salmonete", es.animales.client.model.capas.SalmoneteLayer::create, 0.25F, false);
		pez(ModPeces.PEZ_CIRUJANO, "pez_cirujano", es.animales.client.model.capas.PezCirujanoLayer::create, 0.25F, false);
		pez(ModPeces.PEZ_ANGEL, "pez_angel", es.animales.client.model.capas.PezAngelLayer::create, 0.21F, false);
		pez(ModPeces.PEZ_LORO, "pez_loro", es.animales.client.model.capas.PezLoroLayer::create, 0.38F, false);
		pez(ModPeces.BARRACUDA, "barracuda", es.animales.client.model.capas.BarracudaLayer::create, 0.58F, false);
		pez(ModPeces.ANGUILA, "anguila", es.animales.client.model.capas.AnguilaLayer::create, 0.75F, false);
		pez(ModPeces.ESTURION, "esturion", es.animales.client.model.capas.EsturionLayer::create, 0.67F, false);
		pez(ModPeces.TILAPIA, "tilapia", es.animales.client.model.capas.TilapiaLayer::create, 0.29F, false);
		pez(ModPeces.CARPIN, "carpin", es.animales.client.model.capas.CarpinLayer::create, 0.17F, false);
		pez(ModPeces.KOI, "koi", es.animales.client.model.capas.KoiLayer::create, 0.38F, false);
		pez(ModPeces.BETTA, "betta", es.animales.client.model.capas.BettaLayer::create, 0.17F, false);
		pez(ModPeces.GUPPY, "guppy", es.animales.client.model.capas.GuppyLayer::create, 0.17F, false);
		pez(ModPeces.TETRA_NEON, "tetra_neon", es.animales.client.model.capas.TetraNeonLayer::create, 0.21F, false);
		pez(ModPeces.PEZ_MARIPOSA, "pez_mariposa", es.animales.client.model.capas.PezMariposaLayer::create, 0.21F, false);
		pez(ModPeces.PEZ_VOLADOR, "pez_volador", es.animales.client.model.capas.PezVoladorLayer::create, 0.29F, false);
		pez(ModPeces.ARENQUE, "arenque", es.animales.client.model.capas.ArenqueLayer::create, 0.29F, false);
		pez(ModPeces.RODABALLO, "rodaballo", es.animales.client.model.capas.RodaballoLayer::create, 0.29F, true);
		pez(ModPeces.PEZ_NAPOLEON, "pez_napoleon", es.animales.client.model.capas.PezNapoleonLayer::create, 0.5F, false);
		pez(ModPeces.LAMPUGA, "lampuga", es.animales.client.model.capas.LampugaLayer::create, 0.42F, false);
		pez(ModPeces.GAMBA_CIEGA, "gamba_ciega", es.animales.client.model.capas.GambaCiegaLayer::create, 0.2F, false);
		pez(ModPeces.PEZ_CIEGO, "pez_ciego", es.animales.client.model.capas.PezCiegoLayer::create, 0.25F, false);
	}

	private static void pez(final EntityType<Pez> tipo, final String id, final Supplier<LayerDefinition> capa, final float sombra, final boolean plano) {
		ModelLayerLocation loc = new ModelLayerLocation(AnimalesMod.id(id), "main");
		ModelLayerRegistry.registerModelLayer(loc, capa::get);
		EntityRendererRegistry.register(tipo, ctx -> new PezRenderer(ctx, id, loc, sombra, plano));
	}
}
