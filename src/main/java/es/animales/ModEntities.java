package es.animales;

import es.animales.entity.Erizo;
import es.animales.entity.Castor;
import es.animales.entity.Leon;
import es.animales.entity.Cebra;
import es.animales.entity.Elefante;
import es.animales.entity.Rinoceronte;
import es.animales.entity.Guepardo;
import es.animales.entity.Suricata;
import es.animales.entity.Escorpion;
import es.animales.entity.Gorila;
import es.animales.entity.Perezoso;
import es.animales.entity.Tucan;
import es.animales.entity.Camaleon;
import es.animales.entity.Cocodrilo;
import es.animales.entity.Capibara;
import es.animales.entity.Ornitorrinco;
import es.animales.entity.Tiburon;
import es.animales.entity.Pulpo;
import es.animales.entity.Pinguino;
import es.animales.entity.Morsa;
import es.animales.entity.Mapache;
import es.animales.entity.PinguinoMacaroni;
import es.animales.entity.PandaRojo;
import es.animales.entity.Jabali;
import es.animales.entity.Tigre;
import es.animales.entity.Alce;
import es.animales.entity.Aguila;
import es.animales.entity.Mofeta;
import es.animales.entity.OsoPardo;
import es.animales.entity.LeopardoNieves;
import es.animales.entity.Serpiente;
import es.animales.entity.LoboArtico;
import es.animales.entity.CalamarGigante;
import es.animales.entity.Komodo;
import es.animales.entity.Ardilla;
import es.animales.entity.Foca;
import es.animales.entity.TortugaGigante;
import es.animales.entity.Bisonte;
import es.animales.entity.Hipopotamo;
import es.animales.entity.Tejon;
import es.animales.entity.Nutria;
import es.animales.entity.Flamenco;
import es.animales.entity.Koala;
import es.animales.entity.Jirafa;
import es.animales.entity.Lince;
import es.animales.entity.Reno;
import es.animales.entity.Hiena;
import es.animales.entity.PavoReal;
import es.animales.entity.Buho;
import es.animales.entity.OsoHormiguero;
import es.animales.entity.OsoPolar;
import es.animales.entity.Jaguar;
import es.animales.entity.Avestruz;
import es.animales.entity.MantaRaya;
import es.animales.entity.Orangutan;
import es.animales.entity.Chimpance;
import es.animales.entity.Lemur;
import es.animales.entity.Okapi;
import es.animales.entity.Tapir;
import es.animales.entity.Nu;
import es.animales.entity.Bufalo;
import es.animales.entity.Gacela;
import es.animales.entity.Ciervo;
import es.animales.entity.CabraMontes;
import es.animales.entity.Yak;
import es.animales.entity.LoboIberico;
import es.animales.entity.Puma;
import es.animales.entity.Caracal;
import es.animales.entity.Fenec;
import es.animales.entity.Pangolin;
import es.animales.entity.Puercoespin;
import es.animales.entity.DemonioTasmania;
import es.animales.entity.Wombat;
import es.animales.entity.Equidna;
import es.animales.entity.TejonMiel;
import es.animales.entity.Marmota;
import es.animales.entity.LiebreArtica;
import es.animales.entity.Kiwi;
import es.animales.entity.Casuario;
import es.animales.entity.Pelicano;
import es.animales.entity.Ciguena;
import es.animales.entity.Condor;
import es.animales.entity.Frailecillo;
import es.animales.entity.Colibri;
import es.animales.entity.MartinPescador;
import es.animales.entity.Cisne;
import es.animales.entity.IguanaMarina;
import es.animales.entity.Anaconda;
import es.animales.entity.Cobra;
import es.animales.entity.Orca;
import es.animales.entity.Ballena;
import es.animales.entity.Narval;
import es.animales.entity.Medusa;
import es.animales.entity.Cangrejo;
import es.animales.entity.LeonMarino;
import es.animales.entity.Manati;
import es.animales.entity.Gibon;
import es.animales.entity.Mandril;
import es.animales.entity.Numbat;
import es.animales.entity.PerroSalvaje;
import es.animales.entity.LoboCrin;
import es.animales.entity.Serval;
import es.animales.entity.Coati;
import es.animales.entity.Huron;
import es.animales.entity.CiempiesGigante;
import es.animales.entity.GrilloCueva;
import es.animales.entity.AranaCiega;
import es.animales.entity.SapoPartero;
import es.animales.entity.RanaCueva;
import es.animales.entity.Salangana;
import es.animales.entity.Guacharo;
import es.animales.entity.MurcielagoOrejudo;
import es.animales.entity.MurcielagoPescador;
import es.animales.entity.MurcielagoVampiro;
import es.animales.entity.MurcielagoHerradura;
import es.animales.entity.Cecilia;
import es.animales.entity.SalamandraChina;
import es.animales.entity.SalamandraCueva;
import es.animales.entity.Olm;
import es.animales.entity.CulebraCuevas;
import es.animales.entity.MusaranaCueva;
import es.animales.entity.RataMonte;
import es.animales.entity.CerdoHormiguero;
import es.animales.entity.Leopardo;
import es.animales.entity.OsoNegro;
import es.animales.entity.VaranoRoca;
import es.animales.entity.MonstruoGila;
import es.animales.entity.Chuckwalla;
import es.animales.entity.GecoCueva;
import es.animales.entity.GecoTokay;
import es.animales.entity.GecoLeopardo;
import es.animales.entity.RataTopoDesnuda;
import es.animales.entity.TopoNarizEstrellada;
import java.util.function.Predicate;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectionContext;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityType;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementType;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.levelgen.Heightmap;

public final class ModEntities {
	public static final EntityType<Erizo> ERIZO = animal("erizo", Erizo::new, MobCategory.CREATURE, 0.6F, 0.5F, Erizo::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<Jabali> JABALI = animal("jabali", Jabali::new, MobCategory.CREATURE, 1.0F, 1.0F, Jabali::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);

	public static final EntityType<Tigre> TIGRE = animal("tigre", Tigre::new, MobCategory.CREATURE, 1.3F, 1.25F, Tigre::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);

	public static final EntityType<Nutria> NUTRIA = animal("nutria", Nutria::new, MobCategory.CREATURE, 0.7F, 0.5F, Nutria::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<Flamenco> FLAMENCO = animal("flamenco", Flamenco::new, MobCategory.CREATURE, 0.6F, 1.6F, Flamenco::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<Koala> KOALA = animal("koala", Koala::new, MobCategory.CREATURE, 0.7F, 0.9F, Koala::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<Jirafa> JIRAFA = animal("jirafa", Jirafa::new, MobCategory.CREATURE, 1.38F, 4.05F, Jirafa::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<Ardilla> ARDILLA = animal("ardilla", Ardilla::new, MobCategory.CREATURE, 0.45F, 0.5F, Ardilla::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<Foca> FOCA = animal("foca", Foca::new, MobCategory.CREATURE, 0.9F, 0.6F, Foca::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<TortugaGigante> TORTUGA_GIGANTE = animal("tortuga_gigante", TortugaGigante::new, MobCategory.CREATURE, 1.0F, 1.0F, TortugaGigante::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<Bisonte> BISONTE = animal("bisonte", Bisonte::new, MobCategory.CREATURE, 2.18F, 2.14F, Bisonte::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<Hipopotamo> HIPOPOTAMO = animal("hipopotamo", Hipopotamo::new, MobCategory.CREATURE, 1.72F, 1.60F, Hipopotamo::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<Tejon> TEJON = animal("tejon", Tejon::new, MobCategory.CREATURE, 0.75F, 0.55F, Tejon::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<Alce> ALCE = animal("alce", Alce::new, MobCategory.CREATURE, 1.61F, 2.50F, Alce::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<Aguila> AGUILA = animal("aguila", Aguila::new, MobCategory.CREATURE, 0.8F, 0.8F, Aguila::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<Mofeta> MOFETA = animal("mofeta", Mofeta::new, MobCategory.CREATURE, 0.5F, 0.5F, Mofeta::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<OsoPardo> OSO_PARDO = animal("oso_pardo", OsoPardo::new, MobCategory.CREATURE, 1.61F, 1.72F, OsoPardo::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<LeopardoNieves> LEOPARDO_NIEVES = animal("leopardo_nieves", LeopardoNieves::new, MobCategory.CREATURE, 1.0F, 1.0F, LeopardoNieves::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<Serpiente> SERPIENTE = animal("serpiente", Serpiente::new, MobCategory.CREATURE, 0.6F, 0.3F, Serpiente::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<LoboArtico> LOBO_ARTICO = animal("lobo_artico", LoboArtico::new, MobCategory.CREATURE, 0.8F, 0.9F, LoboArtico::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<CalamarGigante> CALAMAR_GIGANTE = animal("calamar_gigante", CalamarGigante::new, MobCategory.WATER_CREATURE, 1.4F, 1.0F, CalamarGigante::createAttributes,
		SpawnPlacementTypes.IN_WATER, ModEntities::reglasProfundo);
	public static final EntityType<Komodo> KOMODO = animal("komodo", Komodo::new, MobCategory.CREATURE, 0.9F, 0.6F, Komodo::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);

	public static final EntityType<Castor> CASTOR = animal("castor", Castor::new, MobCategory.CREATURE, 0.7F, 0.65F, Castor::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<Leon> LEON = animal("leon", Leon::new, MobCategory.CREATURE, 1.43F, 1.43F, Leon::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<Cebra> CEBRA = animal("cebra", Cebra::new, MobCategory.CREATURE, 1.3F, 1.6F, Cebra::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<Elefante> ELEFANTE = animal("elefante", Elefante::new, MobCategory.CREATURE, 2.76F, 3.32F, Elefante::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<Rinoceronte> RINOCERONTE = animal("rinoceronte", Rinoceronte::new, MobCategory.CREATURE, 2.07F, 1.81F, Rinoceronte::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<Guepardo> GUEPARDO = animal("guepardo", Guepardo::new, MobCategory.CREATURE, 0.9F, 1.0F, Guepardo::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<Suricata> SURICATA = animal("suricata", Suricata::new, MobCategory.CREATURE, 0.4F, 0.6F, Suricata::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<Escorpion> ESCORPION = animal("escorpion", Escorpion::new, MobCategory.CREATURE, 0.8F, 0.45F, Escorpion::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<Gorila> GORILA = animal("gorila", Gorila::new, MobCategory.CREATURE, 1.54F, 1.90F, Gorila::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<Perezoso> PEREZOSO = animal("perezoso", Perezoso::new, MobCategory.CREATURE, 0.7F, 0.7F, Perezoso::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<Tucan> TUCAN = animal("tucan", Tucan::new, MobCategory.CREATURE, 0.5F, 0.6F, Tucan::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<Camaleon> CAMALEON = animal("camaleon", Camaleon::new, MobCategory.CREATURE, 0.4F, 0.4F, Camaleon::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<Cocodrilo> COCODRILO = animal("cocodrilo", Cocodrilo::new, MobCategory.CREATURE, 1.61F, 0.75F, Cocodrilo::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<Capibara> CAPIBARA = animal("capibara", Capibara::new, MobCategory.CREATURE, 0.9F, 0.9F, Capibara::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<Ornitorrinco> ORNITORRINCO = animal("ornitorrinco", Ornitorrinco::new, MobCategory.CREATURE, 0.6F, 0.35F, Ornitorrinco::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<Tiburon> TIBURON = animal("tiburon", Tiburon::new, MobCategory.WATER_CREATURE, 1.84F, 1.30F, Tiburon::createAttributes,
		SpawnPlacementTypes.IN_WATER, ModEntities::reglasAgua);
	public static final EntityType<Pulpo> PULPO = animal("pulpo", Pulpo::new, MobCategory.WATER_CREATURE, 0.8F, 0.8F, Pulpo::createAttributes,
		SpawnPlacementTypes.IN_WATER, ModEntities::reglasAgua);
	public static final EntityType<Pinguino> PINGUINO = animal("pinguino", Pinguino::new, MobCategory.CREATURE, 0.6F, 1.2F, Pinguino::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<Morsa> MORSA = animal("morsa", Morsa::new, MobCategory.CREATURE, 1.72F, 1.56F, Morsa::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<Mapache> MAPACHE = animal("mapache", Mapache::new, MobCategory.CREATURE, 0.6F, 0.6F, Mapache::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<PinguinoMacaroni> PINGUINO_MACARONI = animal("pinguino_macaroni", PinguinoMacaroni::new, MobCategory.CREATURE, 0.5F, 0.85F, PinguinoMacaroni::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<PandaRojo> PANDA_ROJO = animal("panda_rojo", PandaRojo::new, MobCategory.CREATURE, 0.6F, 0.6F, PandaRojo::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);

	// ---- tercera tanda ----
	public static final EntityType<Lince> LINCE = animal("lince", Lince::new, MobCategory.CREATURE, 0.64F, 0.72F, Lince::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<Reno> RENO = animal("reno", Reno::new, MobCategory.CREATURE, 1.3F, 2.0F, Reno::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<Hiena> HIENA = animal("hiena", Hiena::new, MobCategory.CREATURE, 0.9F, 1.0F, Hiena::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<PavoReal> PAVO_REAL = animal("pavo_real", PavoReal::new, MobCategory.CREATURE, 0.6F, 1.1F, PavoReal::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<Buho> BUHO = animal("buho", Buho::new, MobCategory.CREATURE, 0.5F, 0.8F, Buho::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<OsoHormiguero> OSO_HORMIGUERO = animal("oso_hormiguero", OsoHormiguero::new, MobCategory.CREATURE, 1.0F, 1.0F,
		OsoHormiguero::createAttributes, SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<OsoPolar> OSO_POLAR = animal("oso_polar", OsoPolar::new, MobCategory.CREATURE, 1.72F, 1.64F, OsoPolar::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<Jaguar> JAGUAR = animal("jaguar", Jaguar::new, MobCategory.CREATURE, 1.0F, 1.0F, Jaguar::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<Avestruz> AVESTRUZ = animal("avestruz", Avestruz::new, MobCategory.CREATURE, 1.0F, 2.4F, Avestruz::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<MantaRaya> MANTA_RAYA = animal("manta_raya", MantaRaya::new, MobCategory.WATER_CREATURE, 2.2F, 0.5F,
		MantaRaya::createAttributes, SpawnPlacementTypes.IN_WATER, ModEntities::reglasAgua);

	// ---- cuarta tanda ----
	public static final EntityType<Orangutan> ORANGUTAN = animal("orangutan", Orangutan::new, MobCategory.CREATURE, 1.0F, 1.5F, Orangutan::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<Chimpance> CHIMPANCE = animal("chimpance", Chimpance::new, MobCategory.CREATURE, 0.8F, 1.2F, Chimpance::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<Lemur> LEMUR = animal("lemur", Lemur::new, MobCategory.CREATURE, 0.5F, 0.7F, Lemur::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<Okapi> OKAPI = animal("okapi", Okapi::new, MobCategory.CREATURE, 1.0F, 1.9F, Okapi::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<Tapir> TAPIR = animal("tapir", Tapir::new, MobCategory.CREATURE, 1.1F, 1.1F, Tapir::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<Nu> NU = animal("nu", Nu::new, MobCategory.CREATURE, 1.1F, 1.6F, Nu::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<Bufalo> BUFALO = animal("bufalo", Bufalo::new, MobCategory.CREATURE, 1.84F, 1.71F, Bufalo::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<Gacela> GACELA = animal("gacela", Gacela::new, MobCategory.CREATURE, 0.7F, 1.2F, Gacela::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<Ciervo> CIERVO = animal("ciervo", Ciervo::new, MobCategory.CREATURE, 1.0F, 1.6F, Ciervo::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<CabraMontes> CABRA_MONTES = animal("cabra_montes", CabraMontes::new, MobCategory.CREATURE, 0.9F, 1.2F, CabraMontes::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<Yak> YAK = animal("yak", Yak::new, MobCategory.CREATURE, 1.72F, 1.70F, Yak::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<LoboIberico> LOBO_IBERICO = animal("lobo_iberico", LoboIberico::new, MobCategory.CREATURE, 0.8F, 0.9F, LoboIberico::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<Puma> PUMA = animal("puma", Puma::new, MobCategory.CREATURE, 0.9F, 0.9F, Puma::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<Caracal> CARACAL = animal("caracal", Caracal::new, MobCategory.CREATURE, 0.7F, 0.95F, Caracal::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<Fenec> FENEC = animal("fenec", Fenec::new, MobCategory.CREATURE, 0.4F, 0.5F, Fenec::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<Pangolin> PANGOLIN = animal("pangolin", Pangolin::new, MobCategory.CREATURE, 0.6F, 0.5F, Pangolin::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<Puercoespin> PUERCOESPIN = animal("puercoespin", Puercoespin::new, MobCategory.CREATURE, 0.7F, 0.7F, Puercoespin::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<DemonioTasmania> DEMONIO_TASMANIA = animal("demonio_tasmania", DemonioTasmania::new, MobCategory.CREATURE, 0.65F, 0.7F, DemonioTasmania::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<Wombat> WOMBAT = animal("wombat", Wombat::new, MobCategory.CREATURE, 0.85F, 0.8F, Wombat::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<Equidna> EQUIDNA = animal("equidna", Equidna::new, MobCategory.CREATURE, 0.6F, 0.4F, Equidna::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<TejonMiel> TEJON_MIEL = animal("tejon_miel", TejonMiel::new, MobCategory.CREATURE, 0.7F, 0.6F, TejonMiel::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<Marmota> MARMOTA = animal("marmota", Marmota::new, MobCategory.CREATURE, 0.6F, 0.7F, Marmota::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<LiebreArtica> LIEBRE_ARTICA = animal("liebre_artica", LiebreArtica::new, MobCategory.CREATURE, 0.5F, 0.7F, LiebreArtica::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<Kiwi> KIWI = animal("kiwi", Kiwi::new, MobCategory.CREATURE, 0.5F, 0.5F, Kiwi::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<Casuario> CASUARIO = animal("casuario", Casuario::new, MobCategory.CREATURE, 0.9F, 2.0F, Casuario::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<Pelicano> PELICANO = animal("pelicano", Pelicano::new, MobCategory.CREATURE, 0.8F, 1.2F, Pelicano::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<Ciguena> CIGUENA = animal("ciguena", Ciguena::new, MobCategory.CREATURE, 0.6F, 1.6F, Ciguena::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<Condor> CONDOR = animal("condor", Condor::new, MobCategory.CREATURE, 1.3F, 1.3F, Condor::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<Frailecillo> FRAILECILLO = animal("frailecillo", Frailecillo::new, MobCategory.CREATURE, 0.4F, 0.6F, Frailecillo::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<Colibri> COLIBRI = animal("colibri", Colibri::new, MobCategory.CREATURE, 0.3F, 0.3F, Colibri::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<MartinPescador> MARTIN_PESCADOR = animal("martin_pescador", MartinPescador::new, MobCategory.CREATURE, 0.3F, 0.4F, MartinPescador::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<Cisne> CISNE = animal("cisne", Cisne::new, MobCategory.CREATURE, 0.8F, 1.4F, Cisne::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<IguanaMarina> IGUANA_MARINA = animal("iguana_marina", IguanaMarina::new, MobCategory.CREATURE, 0.6F, 0.4F, IguanaMarina::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<Anaconda> ANACONDA = animal("anaconda", Anaconda::new, MobCategory.CREATURE, 0.9F, 0.4F, Anaconda::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<Cobra> COBRA = animal("cobra", Cobra::new, MobCategory.CREATURE, 0.6F, 0.4F, Cobra::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<Orca> ORCA = animal("orca", Orca::new, MobCategory.WATER_CREATURE, 2.30F, 1.68F, Orca::createAttributes,
		SpawnPlacementTypes.IN_WATER, ModEntities::reglasAgua);
	public static final EntityType<Ballena> BALLENA = animal("ballena", Ballena::new, MobCategory.WATER_CREATURE, 2.8F, 2.4F, Ballena::createAttributes,
		SpawnPlacementTypes.IN_WATER, ModEntities::reglasProfundo);
	public static final EntityType<Narval> NARVAL = animal("narval", Narval::new, MobCategory.WATER_CREATURE, 1.4F, 1.0F, Narval::createAttributes,
		SpawnPlacementTypes.IN_WATER, ModEntities::reglasAgua);
	public static final EntityType<Medusa> MEDUSA = animal("medusa", Medusa::new, MobCategory.WATER_CREATURE, 0.8F, 0.9F, Medusa::createAttributes,
		SpawnPlacementTypes.IN_WATER, ModEntities::reglasAgua);
	public static final EntityType<Cangrejo> CANGREJO = animal("cangrejo", Cangrejo::new, MobCategory.CREATURE, 0.7F, 0.4F, Cangrejo::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<LeonMarino> LEON_MARINO = animal("leon_marino", LeonMarino::new, MobCategory.AMBIENT, 1.2F, 0.9F, LeonMarino::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<Manati> MANATI = animal("manati", Manati::new, MobCategory.WATER_CREATURE, 1.5F, 0.9F, Manati::createAttributes,
		SpawnPlacementTypes.IN_WATER, ModEntities::reglasAgua);
	public static final EntityType<Gibon> GIBON = animal("gibon", Gibon::new, MobCategory.AMBIENT, 0.65F, 1.1F, Gibon::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<Mandril> MANDRIL = animal("mandril", Mandril::new, MobCategory.AMBIENT, 0.8F, 1.1F, Mandril::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<Numbat> NUMBAT = animal("numbat", Numbat::new, MobCategory.AMBIENT, 0.4F, 0.4F, Numbat::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<PerroSalvaje> PERRO_SALVAJE = animal("perro_salvaje", PerroSalvaje::new, MobCategory.AMBIENT, 0.7F, 1.05F, PerroSalvaje::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<LoboCrin> LOBO_CRIN = animal("lobo_crin", LoboCrin::new, MobCategory.AMBIENT, 0.7F, 1.2F, LoboCrin::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<Serval> SERVAL = animal("serval", Serval::new, MobCategory.AMBIENT, 0.7F, 1.1F, Serval::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<Coati> COATI = animal("coati", Coati::new, MobCategory.AMBIENT, 0.6F, 0.7F, Coati::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<Huron> HURON = animal("huron", Huron::new, MobCategory.AMBIENT, 0.5F, 0.4F, Huron::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<CiempiesGigante> CIEMPIES_GIGANTE = animal("ciempies_gigante", CiempiesGigante::new, MobCategory.AMBIENT, 0.6F, 0.35F, CiempiesGigante::createAttributes,
		SpawnPlacementTypes.ON_GROUND, ModEntities::reglasCueva);
	public static final EntityType<GrilloCueva> GRILLO_CUEVA = animal("grillo_cueva", GrilloCueva::new, MobCategory.AMBIENT, 0.4F, 0.35F, GrilloCueva::createAttributes,
		SpawnPlacementTypes.ON_GROUND, ModEntities::reglasCueva);
	public static final EntityType<AranaCiega> ARANA_CIEGA = animal("arana_ciega", AranaCiega::new, MobCategory.AMBIENT, 0.8F, 0.5F, AranaCiega::createAttributes,
		SpawnPlacementTypes.ON_GROUND, ModEntities::reglasCueva);
	public static final EntityType<SapoPartero> SAPO_PARTERO = animal("sapo_partero", SapoPartero::new, MobCategory.AMBIENT, 0.55F, 0.4F, SapoPartero::createAttributes,
		SpawnPlacementTypes.ON_GROUND, ModEntities::reglasCueva);
	public static final EntityType<RanaCueva> RANA_CUEVA = animal("rana_cueva", RanaCueva::new, MobCategory.AMBIENT, 0.45F, 0.35F, RanaCueva::createAttributes,
		SpawnPlacementTypes.ON_GROUND, ModEntities::reglasCueva);
	public static final EntityType<Salangana> SALANGANA = animal("salangana", Salangana::new, MobCategory.AMBIENT, 0.4F, 0.4F, Salangana::createAttributes,
		SpawnPlacementTypes.NO_RESTRICTIONS, ModEntities::reglasCueva);
	public static final EntityType<Guacharo> GUACHARO = animal("guacharo", Guacharo::new, MobCategory.AMBIENT, 0.6F, 0.7F, Guacharo::createAttributes,
		SpawnPlacementTypes.NO_RESTRICTIONS, ModEntities::reglasCueva);
	public static final EntityType<MurcielagoOrejudo> MURCIELAGO_OREJUDO = animal("murcielago_orejudo", MurcielagoOrejudo::new, MobCategory.AMBIENT, 0.5F, 0.5F, MurcielagoOrejudo::createAttributes,
		SpawnPlacementTypes.NO_RESTRICTIONS, ModEntities::reglasCueva);
	public static final EntityType<MurcielagoPescador> MURCIELAGO_PESCADOR = animal("murcielago_pescador", MurcielagoPescador::new, MobCategory.AMBIENT, 0.5F, 0.5F, MurcielagoPescador::createAttributes,
		SpawnPlacementTypes.NO_RESTRICTIONS, ModEntities::reglasCueva);
	public static final EntityType<MurcielagoVampiro> MURCIELAGO_VAMPIRO = animal("murcielago_vampiro", MurcielagoVampiro::new, MobCategory.AMBIENT, 0.5F, 0.5F, MurcielagoVampiro::createAttributes,
		SpawnPlacementTypes.NO_RESTRICTIONS, ModEntities::reglasCueva);
	public static final EntityType<MurcielagoHerradura> MURCIELAGO_HERRADURA = animal("murcielago_herradura", MurcielagoHerradura::new, MobCategory.AMBIENT, 0.5F, 0.5F, MurcielagoHerradura::createAttributes,
		SpawnPlacementTypes.NO_RESTRICTIONS, ModEntities::reglasCueva);
	public static final EntityType<Cecilia> CECILIA = animal("cecilia", Cecilia::new, MobCategory.AMBIENT, 0.4F, 0.2F, Cecilia::createAttributes,
		SpawnPlacementTypes.ON_GROUND, ModEntities::reglasCueva);
	public static final EntityType<SalamandraChina> SALAMANDRA_CHINA = animal("salamandra_china", SalamandraChina::new, MobCategory.AMBIENT, 0.9F, 0.4F, SalamandraChina::createAttributes,
		SpawnPlacementTypes.ON_GROUND, ModEntities::reglasCueva);
	public static final EntityType<SalamandraCueva> SALAMANDRA_CUEVA = animal("salamandra_cueva", SalamandraCueva::new, MobCategory.AMBIENT, 0.4F, 0.25F, SalamandraCueva::createAttributes,
		SpawnPlacementTypes.ON_GROUND, ModEntities::reglasCueva);
	public static final EntityType<Olm> OLM = animal("olm", Olm::new, MobCategory.AMBIENT, 0.4F, 0.25F, Olm::createAttributes,
		SpawnPlacementTypes.ON_GROUND, ModEntities::reglasCueva);
	public static final EntityType<CulebraCuevas> CULEBRA_CUEVAS = animal("culebra_cuevas", CulebraCuevas::new, MobCategory.AMBIENT, 0.5F, 0.3F, CulebraCuevas::createAttributes,
		SpawnPlacementTypes.ON_GROUND, ModEntities::reglasCueva);
	public static final EntityType<MusaranaCueva> MUSARANA_CUEVA = animal("musarana_cueva", MusaranaCueva::new, MobCategory.AMBIENT, 0.3F, 0.25F, MusaranaCueva::createAttributes,
		SpawnPlacementTypes.ON_GROUND, ModEntities::reglasCueva);
	public static final EntityType<RataMonte> RATA_MONTE = animal("rata_monte", RataMonte::new, MobCategory.AMBIENT, 0.4F, 0.3F, RataMonte::createAttributes,
		SpawnPlacementTypes.ON_GROUND, ModEntities::reglasCueva);
	public static final EntityType<CerdoHormiguero> CERDO_HORMIGUERO = animal("cerdo_hormiguero", CerdoHormiguero::new, MobCategory.AMBIENT, 0.8F, 0.8F, CerdoHormiguero::createAttributes,
		SpawnPlacementTypes.ON_GROUND, ModEntities::reglasCueva);
	public static final EntityType<Leopardo> LEOPARDO = animal("leopardo", Leopardo::new, MobCategory.AMBIENT, 0.95F, 0.95F, Leopardo::createAttributes,
		SpawnPlacementTypes.ON_GROUND, ModEntities::reglasCueva);
	public static final EntityType<OsoNegro> OSO_NEGRO = animal("oso_negro", OsoNegro::new, MobCategory.AMBIENT, 1.25F, 1.2F, OsoNegro::createAttributes,
		SpawnPlacementTypes.ON_GROUND, ModEntities::reglasCueva);
	public static final EntityType<VaranoRoca> VARANO_ROCA = animal("varano_roca", VaranoRoca::new, MobCategory.AMBIENT, 0.6F, 0.45F, VaranoRoca::createAttributes,
		SpawnPlacementTypes.ON_GROUND, ModEntities::reglasCueva);
	public static final EntityType<MonstruoGila> MONSTRUO_GILA = animal("monstruo_gila", MonstruoGila::new, MobCategory.AMBIENT, 0.6F, 0.3F, MonstruoGila::createAttributes,
		SpawnPlacementTypes.ON_GROUND, ModEntities::reglasCueva);
	public static final EntityType<Chuckwalla> CHUCKWALLA = animal("chuckwalla", Chuckwalla::new, MobCategory.AMBIENT, 0.6F, 0.35F, Chuckwalla::createAttributes,
		SpawnPlacementTypes.ON_GROUND, ModEntities::reglasCueva);
	public static final EntityType<GecoCueva> GECO_CUEVA = animal("geco_cueva", GecoCueva::new, MobCategory.AMBIENT, 0.4F, 0.25F, GecoCueva::createAttributes,
		SpawnPlacementTypes.ON_GROUND, ModEntities::reglasCueva);
	public static final EntityType<GecoTokay> GECO_TOKAY = animal("geco_tokay", GecoTokay::new, MobCategory.AMBIENT, 0.6F, 0.35F, GecoTokay::createAttributes,
		SpawnPlacementTypes.ON_GROUND, ModEntities::reglasCueva);
	public static final EntityType<GecoLeopardo> GECO_LEOPARDO = animal("geco_leopardo", GecoLeopardo::new, MobCategory.AMBIENT, 0.5F, 0.3F, GecoLeopardo::createAttributes,
		SpawnPlacementTypes.ON_GROUND, ModEntities::reglasCueva);
	public static final EntityType<RataTopoDesnuda> RATA_TOPO_DESNUDA = animal("rata_topo_desnuda", RataTopoDesnuda::new, MobCategory.AMBIENT, 0.4F, 0.3F, RataTopoDesnuda::createAttributes,
		SpawnPlacementTypes.ON_GROUND, ModEntities::reglasCueva);
	public static final EntityType<TopoNarizEstrellada> TOPO_NARIZ_ESTRELLADA = animal("topo_nariz_estrellada", TopoNarizEstrellada::new, MobCategory.AMBIENT, 0.5F, 0.4F, TopoNarizEstrellada::createAttributes,
		SpawnPlacementTypes.ON_GROUND, ModEntities::reglasCueva);

	public static final ResourceKey<EntityType<?>> CLAVE_FLECHA = ResourceKey.create(Registries.ENTITY_TYPE, AnimalesMod.id("flecha_aguila"));
	public static final EntityType<es.animales.entity.FlechaAguila> FLECHA_AGUILA = Registry.register(BuiltInRegistries.ENTITY_TYPE, CLAVE_FLECHA,
		EntityType.Builder.<es.animales.entity.FlechaAguila>of(es.animales.entity.FlechaAguila::new, MobCategory.MISC).noLootTable()
			.sized(0.5F, 0.5F).eyeHeight(0.13F).clientTrackingRange(4).updateInterval(20).build(CLAVE_FLECHA));

	public static final EntityType<es.animales.entity.BueyAlmizclero> BUEY_ALMIZCLERO = animal("buey_almizclero", es.animales.entity.BueyAlmizclero::new, MobCategory.CREATURE, 1.5F, 1.5F, es.animales.entity.BueyAlmizclero::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<es.animales.entity.Facoquero> FACOQUERO = animal("facoquero", es.animales.entity.Facoquero::new, MobCategory.CREATURE, 0.95F, 0.95F, es.animales.entity.Facoquero::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<es.animales.entity.Gloton> GLOTON = animal("gloton", es.animales.entity.Gloton::new, MobCategory.CREATURE, 0.7F, 0.6F, es.animales.entity.Gloton::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<es.animales.entity.Manul> MANUL = animal("manul", es.animales.entity.Manul::new, MobCategory.CREATURE, 0.6F, 0.55F, es.animales.entity.Manul::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<es.animales.entity.Gineta> GINETA = animal("gineta", es.animales.entity.Gineta::new, MobCategory.CREATURE, 0.5F, 0.5F, es.animales.entity.Gineta::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<es.animales.entity.Orix> ORIX = animal("orix", es.animales.entity.Orix::new, MobCategory.CREATURE, 0.95F, 1.5F, es.animales.entity.Orix::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<es.animales.entity.Tarsio> TARSIO = animal("tarsio", es.animales.entity.Tarsio::new, MobCategory.CREATURE, 0.35F, 0.42F, es.animales.entity.Tarsio::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<es.animales.entity.LagartoGorguera> LAGARTO_GORGUERA = animal("lagarto_gorguera", es.animales.entity.LagartoGorguera::new, MobCategory.CREATURE, 0.5F, 0.4F, es.animales.entity.LagartoGorguera::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<es.animales.entity.DragonBarbudo> DRAGON_BARBUDO = animal("dragon_barbudo", es.animales.entity.DragonBarbudo::new, MobCategory.CREATURE, 0.5F, 0.3F, es.animales.entity.DragonBarbudo::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<es.animales.entity.TortugaCaiman> TORTUGA_CAIMAN = animal("tortuga_caiman", es.animales.entity.TortugaCaiman::new, MobCategory.CREATURE, 1F, 0.6F, es.animales.entity.TortugaCaiman::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<es.animales.entity.Picozapato> PICOZAPATO = animal("picozapato", es.animales.entity.Picozapato::new, MobCategory.CREATURE, 0.8F, 1.95F, es.animales.entity.Picozapato::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<es.animales.entity.Secretario> SECRETARIO = animal("secretario", es.animales.entity.Secretario::new, MobCategory.CREATURE, 0.7F, 1.8F, es.animales.entity.Secretario::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<es.animales.entity.Correcaminos> CORRECAMINOS = animal("correcaminos", es.animales.entity.Correcaminos::new, MobCategory.CREATURE, 0.45F, 0.65F, es.animales.entity.Correcaminos::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<es.animales.entity.PajaroCarpintero> PAJARO_CARPINTERO = animal("pajaro_carpintero", es.animales.entity.PajaroCarpintero::new, MobCategory.CREATURE, 0.4F, 0.5F, es.animales.entity.PajaroCarpintero::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<es.animales.entity.Gaviota> GAVIOTA = animal("gaviota", es.animales.entity.Gaviota::new, MobCategory.CREATURE, 0.5F, 0.62F, es.animales.entity.Gaviota::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<es.animales.entity.Cuervo> CUERVO = animal("cuervo", es.animales.entity.Cuervo::new, MobCategory.CREATURE, 0.5F, 0.62F, es.animales.entity.Cuervo::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<es.animales.entity.ElefanteMarino> ELEFANTE_MARINO = animal("elefante_marino", es.animales.entity.ElefanteMarino::new, MobCategory.CREATURE, 1.95F, 1.45F, es.animales.entity.ElefanteMarino::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<es.animales.entity.Beluga> BELUGA = animal("beluga", es.animales.entity.Beluga::new, MobCategory.WATER_CREATURE, 1.4F, 1.05F, es.animales.entity.Beluga::createAttributes,
		SpawnPlacementTypes.IN_WATER, ModEntities::reglasAgua);
	public static final EntityType<es.animales.entity.TiburonMartillo> TIBURON_MARTILLO = animal("tiburon_martillo", es.animales.entity.TiburonMartillo::new, MobCategory.WATER_CREATURE, 1.3F, 0.8F, es.animales.entity.TiburonMartillo::createAttributes,
		SpawnPlacementTypes.IN_WATER, ModEntities::reglasAgua);
	public static final EntityType<es.animales.entity.CangrejoErmitano> CANGREJO_ERMITANO = animal("cangrejo_ermitano", es.animales.entity.CangrejoErmitano::new, MobCategory.CREATURE, 0.45F, 0.42F, es.animales.entity.CangrejoErmitano::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<es.animales.entity.Mariposa> MARIPOSA = animal("mariposa", es.animales.entity.Mariposa::new, MobCategory.CREATURE, 0.35F, 0.3F, es.animales.entity.Mariposa::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<es.animales.entity.Libelula> LIBELULA = animal("libelula", es.animales.entity.Libelula::new, MobCategory.CREATURE, 0.4F, 0.25F, es.animales.entity.Libelula::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<es.animales.entity.Mantis> MANTIS = animal("mantis", es.animales.entity.Mantis::new, MobCategory.CREATURE, 0.45F, 0.5F, es.animales.entity.Mantis::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<es.animales.entity.EscarabajoHercules> ESCARABAJO_HERCULES = animal("escarabajo_hercules", es.animales.entity.EscarabajoHercules::new, MobCategory.CREATURE, 0.55F, 0.35F, es.animales.entity.EscarabajoHercules::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<es.animales.entity.CaracolGigante> CARACOL_GIGANTE = animal("caracol_gigante", es.animales.entity.CaracolGigante::new, MobCategory.CREATURE, 0.6F, 0.6F, es.animales.entity.CaracolGigante::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<es.animales.entity.Quokka> QUOKKA = animal("quokka", es.animales.entity.Quokka::new, MobCategory.CREATURE, 0.5F, 0.65F, es.animales.entity.Quokka::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<es.animales.entity.Chinchilla> CHINCHILLA = animal("chinchilla", es.animales.entity.Chinchilla::new, MobCategory.CREATURE, 0.4F, 0.45F, es.animales.entity.Chinchilla::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<es.animales.entity.Jerbo> JERBO = animal("jerbo", es.animales.entity.Jerbo::new, MobCategory.CREATURE, 0.35F, 0.5F, es.animales.entity.Jerbo::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<es.animales.entity.AyeAye> AYE_AYE = animal("aye_aye", es.animales.entity.AyeAye::new, MobCategory.CREATURE, 0.5F, 0.6F, es.animales.entity.AyeAye::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<es.animales.entity.Fosa> FOSA = animal("fosa", es.animales.entity.Fosa::new, MobCategory.CREATURE, 0.7F, 0.75F, es.animales.entity.Fosa::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<es.animales.entity.Saiga> SAIGA = animal("saiga", es.animales.entity.Saiga::new, MobCategory.CREATURE, 0.8F, 1.25F, es.animales.entity.Saiga::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<es.animales.entity.Binturong> BINTURONG = animal("binturong", es.animales.entity.Binturong::new, MobCategory.CREATURE, 0.75F, 0.75F, es.animales.entity.Binturong::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<es.animales.entity.Babirusa> BABIRUSA = animal("babirusa", es.animales.entity.Babirusa::new, MobCategory.CREATURE, 0.9F, 0.95F, es.animales.entity.Babirusa::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<es.animales.entity.Lechuza> LECHUZA = animal("lechuza", es.animales.entity.Lechuza::new, MobCategory.CREATURE, 0.45F, 0.8F, es.animales.entity.Lechuza::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<es.animales.entity.Abubilla> ABUBILLA = animal("abubilla", es.animales.entity.Abubilla::new, MobCategory.CREATURE, 0.35F, 0.45F, es.animales.entity.Abubilla::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<es.animales.entity.GrullaCoronada> GRULLA_CORONADA = animal("grulla_coronada", es.animales.entity.GrullaCoronada::new, MobCategory.CREATURE, 0.6F, 1.75F, es.animales.entity.GrullaCoronada::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<es.animales.entity.Quetzal> QUETZAL = animal("quetzal", es.animales.entity.Quetzal::new, MobCategory.CREATURE, 0.4F, 0.6F, es.animales.entity.Quetzal::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<es.animales.entity.CaballitoMar> CABALLITO_MAR = animal("caballito_mar", es.animales.entity.CaballitoMar::new, MobCategory.WATER_CREATURE, 0.35F, 0.7F, es.animales.entity.CaballitoMar::createAttributes,
		SpawnPlacementTypes.IN_WATER, ModEntities::reglasAgua);
	public static final EntityType<es.animales.entity.Sepia> SEPIA = animal("sepia", es.animales.entity.Sepia::new, MobCategory.WATER_CREATURE, 0.6F, 0.4F, es.animales.entity.Sepia::createAttributes,
		SpawnPlacementTypes.IN_WATER, ModEntities::reglasAgua);
	public static final EntityType<es.animales.entity.Bogavante> BOGAVANTE = animal("bogavante", es.animales.entity.Bogavante::new, MobCategory.WATER_CREATURE, 0.7F, 0.35F, es.animales.entity.Bogavante::createAttributes,
		SpawnPlacementTypes.IN_WATER, ModEntities::reglasAgua);
	public static final EntityType<es.animales.entity.Kudu> KUDU = animal("kudu", es.animales.entity.Kudu::new, MobCategory.CREATURE, 1F, 1.75F, es.animales.entity.Kudu::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<es.animales.entity.DikDik> DIK_DIK = animal("dik_dik", es.animales.entity.DikDik::new, MobCategory.CREATURE, 0.5F, 0.65F, es.animales.entity.DikDik::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<es.animales.entity.CiervoAlmizclero> CIERVO_ALMIZCLERO = animal("ciervo_almizclero", es.animales.entity.CiervoAlmizclero::new, MobCategory.CREATURE, 0.65F, 0.9F, es.animales.entity.CiervoAlmizclero::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<es.animales.entity.MonoNarigudo> MONO_NARIGUDO = animal("mono_narigudo", es.animales.entity.MonoNarigudo::new, MobCategory.CREATURE, 0.7F, 0.9F, es.animales.entity.MonoNarigudo::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<es.animales.entity.TitiEmperador> TITI_EMPERADOR = animal("titi_emperador", es.animales.entity.TitiEmperador::new, MobCategory.CREATURE, 0.4F, 0.5F, es.animales.entity.TitiEmperador::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<es.animales.entity.Tamandua> TAMANDUA = animal("tamandua", es.animales.entity.Tamandua::new, MobCategory.CREATURE, 0.65F, 0.75F, es.animales.entity.Tamandua::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<es.animales.entity.Marta> MARTA = animal("marta", es.animales.entity.Marta::new, MobCategory.CREATURE, 0.55F, 0.6F, es.animales.entity.Marta::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<es.animales.entity.Liron> LIRON = animal("liron", es.animales.entity.Liron::new, MobCategory.CREATURE, 0.4F, 0.45F, es.animales.entity.Liron::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<es.animales.entity.MusaranaElefante> MUSARANA_ELEFANTE = animal("musarana_elefante", es.animales.entity.MusaranaElefante::new, MobCategory.CREATURE, 0.4F, 0.5F, es.animales.entity.MusaranaElefante::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<es.animales.entity.ZorroVolador> ZORRO_VOLADOR = animal("zorro_volador", es.animales.entity.ZorroVolador::new, MobCategory.CREATURE, 0.7F, 0.85F, es.animales.entity.ZorroVolador::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<es.animales.entity.Emu> EMU = animal("emu", es.animales.entity.Emu::new, MobCategory.CREATURE, 0.9F, 1.9F, es.animales.entity.Emu::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<es.animales.entity.Calao> CALAO = animal("calao", es.animales.entity.Calao::new, MobCategory.CREATURE, 0.55F, 0.85F, es.animales.entity.Calao::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<es.animales.entity.Urraca> URRACA = animal("urraca", es.animales.entity.Urraca::new, MobCategory.CREATURE, 0.45F, 0.6F, es.animales.entity.Urraca::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<es.animales.entity.AveParaiso> AVE_PARAISO = animal("ave_paraiso", es.animales.entity.AveParaiso::new, MobCategory.CREATURE, 0.45F, 0.65F, es.animales.entity.AveParaiso::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<es.animales.entity.AguilaArpia> AGUILA_ARPIA = animal("aguila_arpia", es.animales.entity.AguilaArpia::new, MobCategory.CREATURE, 0.8F, 1.15F, es.animales.entity.AguilaArpia::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<es.animales.entity.Kakapo> KAKAPO = animal("kakapo", es.animales.entity.Kakapo::new, MobCategory.CREATURE, 0.55F, 0.7F, es.animales.entity.Kakapo::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<es.animales.entity.GarzaReal> GARZA_REAL = animal("garza_real", es.animales.entity.GarzaReal::new, MobCategory.CREATURE, 0.6F, 1.6F, es.animales.entity.GarzaReal::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<es.animales.entity.Basilisco> BASILISCO = animal("basilisco", es.animales.entity.Basilisco::new, MobCategory.CREATURE, 0.5F, 0.5F, es.animales.entity.Basilisco::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<es.animales.entity.Gavial> GAVIAL = animal("gavial", es.animales.entity.Gavial::new, MobCategory.CREATURE, 1.4F, 0.6F, es.animales.entity.Gavial::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<es.animales.entity.DragonVolador> DRAGON_VOLADOR = animal("dragon_volador", es.animales.entity.DragonVolador::new, MobCategory.CREATURE, 0.35F, 0.3F, es.animales.entity.DragonVolador::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<es.animales.entity.Cachalote> CACHALOTE = animal("cachalote", es.animales.entity.Cachalote::new, MobCategory.WATER_CREATURE, 3F, 2.6F, es.animales.entity.Cachalote::createAttributes,
		SpawnPlacementTypes.IN_WATER, ModEntities::reglasProfundo);
	public static final EntityType<es.animales.entity.TiburonBallena> TIBURON_BALLENA = animal("tiburon_ballena", es.animales.entity.TiburonBallena::new, MobCategory.WATER_CREATURE, 2.6F, 1.8F, es.animales.entity.TiburonBallena::createAttributes,
		SpawnPlacementTypes.IN_WATER, ModEntities::reglasAgua);
	public static final EntityType<es.animales.entity.RapeAbisal> RAPE_ABISAL = animal("rape_abisal", es.animales.entity.RapeAbisal::new, MobCategory.WATER_CREATURE, 0.8F, 0.8F, es.animales.entity.RapeAbisal::createAttributes,
		SpawnPlacementTypes.IN_WATER, ModEntities::reglasProfundo);
	public static final EntityType<es.animales.entity.Morena> MORENA = animal("morena", es.animales.entity.Morena::new, MobCategory.WATER_CREATURE, 0.6F, 0.55F, es.animales.entity.Morena::createAttributes,
		SpawnPlacementTypes.IN_WATER, ModEntities::reglasAgua);
	public static final EntityType<es.animales.entity.GambaMantis> GAMBA_MANTIS = animal("gamba_mantis", es.animales.entity.GambaMantis::new, MobCategory.WATER_CREATURE, 0.6F, 0.4F, es.animales.entity.GambaMantis::createAttributes,
		SpawnPlacementTypes.IN_WATER, ModEntities::reglasAgua);
	public static final EntityType<es.animales.entity.NutriaMarina> NUTRIA_MARINA = animal("nutria_marina", es.animales.entity.NutriaMarina::new, MobCategory.WATER_CREATURE, 0.8F, 0.6F, es.animales.entity.NutriaMarina::createAttributes,
		SpawnPlacementTypes.IN_WATER, ModEntities::reglasAgua);
	public static final EntityType<es.animales.entity.CangrejoArana> CANGREJO_ARANA = animal("cangrejo_arana", es.animales.entity.CangrejoArana::new, MobCategory.WATER_CREATURE, 1.6F, 1.2F, es.animales.entity.CangrejoArana::createAttributes,
		SpawnPlacementTypes.IN_WATER, ModEntities::reglasProfundo);
	public static final EntityType<es.animales.entity.CangrejoHerradura> CANGREJO_HERRADURA = animal("cangrejo_herradura", es.animales.entity.CangrejoHerradura::new, MobCategory.WATER_CREATURE, 0.75F, 0.4F, es.animales.entity.CangrejoHerradura::createAttributes,
		SpawnPlacementTypes.IN_WATER, ModEntities::reglasAgua);
	public static final EntityType<es.animales.entity.PulpoDumbo> PULPO_DUMBO = animal("pulpo_dumbo", es.animales.entity.PulpoDumbo::new, MobCategory.WATER_CREATURE, 0.55F, 0.75F, es.animales.entity.PulpoDumbo::createAttributes,
		SpawnPlacementTypes.IN_WATER, ModEntities::reglasProfundo);
	public static final EntityType<es.animales.entity.EstrellaMar> ESTRELLA_MAR = animal("estrella_mar", es.animales.entity.EstrellaMar::new, MobCategory.WATER_CREATURE, 0.6F, 0.25F, es.animales.entity.EstrellaMar::createAttributes,
		SpawnPlacementTypes.IN_WATER, ModEntities::reglasAgua);
	public static final EntityType<es.animales.entity.Tarantula> TARANTULA = animal("tarantula", es.animales.entity.Tarantula::new, MobCategory.CREATURE, 0.75F, 0.45F, es.animales.entity.Tarantula::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<es.animales.entity.Luciernaga> LUCIERNAGA = animal("luciernaga", es.animales.entity.Luciernaga::new, MobCategory.CREATURE, 0.3F, 0.25F, es.animales.entity.Luciernaga::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<es.animales.entity.HormigaCortahojas> HORMIGA_CORTAHOJAS = animal("hormiga_cortahojas", es.animales.entity.HormigaCortahojas::new, MobCategory.CREATURE, 0.35F, 0.3F, es.animales.entity.HormigaCortahojas::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<es.animales.entity.EscarabajoPelotero> ESCARABAJO_PELOTERO = animal("escarabajo_pelotero", es.animales.entity.EscarabajoPelotero::new, MobCategory.CREATURE, 0.45F, 0.35F, es.animales.entity.EscarabajoPelotero::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<es.animales.entity.InsectoPalo> INSECTO_PALO = animal("insecto_palo", es.animales.entity.InsectoPalo::new, MobCategory.CREATURE, 0.55F, 0.45F, es.animales.entity.InsectoPalo::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<es.animales.entity.PolillaLuna> POLILLA_LUNA = animal("polilla_luna", es.animales.entity.PolillaLuna::new, MobCategory.CREATURE, 0.55F, 0.35F, es.animales.entity.PolillaLuna::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<es.animales.entity.Mariquita> MARIQUITA = animal("mariquita", es.animales.entity.Mariquita::new, MobCategory.CREATURE, 0.3F, 0.25F, es.animales.entity.Mariquita::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<es.animales.entity.RanaDardo> RANA_DARDO = animal("rana_dardo", es.animales.entity.RanaDardo::new, MobCategory.CREATURE, 0.4F, 0.35F, es.animales.entity.RanaDardo::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<es.animales.entity.SalamandraFuego> SALAMANDRA_FUEGO = animal("salamandra_fuego", es.animales.entity.SalamandraFuego::new, MobCategory.CREATURE, 0.55F, 0.3F, es.animales.entity.SalamandraFuego::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<es.animales.entity.Tuatara> TUATARA = animal("tuatara", es.animales.entity.Tuatara::new, MobCategory.CREATURE, 0.65F, 0.45F, es.animales.entity.Tuatara::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	private ModEntities() {}

	/** Animales de agua: en el agua y un poco por debajo de la superficie. */
	/** Los bichos de cueva aparecen bajo tierra, en la oscuridad. */
	private static <T extends Mob> boolean reglasCueva(final EntityType<T> tipo, final net.minecraft.world.level.ServerLevelAccessor nivel,
			final net.minecraft.world.entity.EntitySpawnReason razon, final net.minecraft.core.BlockPos pos, final net.minecraft.util.RandomSource rnd) {
		return pos.getY() < 56 && nivel.getMaxLocalRawBrightness(pos) < 8 && Mob.checkMobSpawnRules(tipo, nivel, razon, pos, rnd);
	}

	private static <T extends Mob> boolean reglasAgua(final EntityType<T> tipo, final net.minecraft.world.level.ServerLevelAccessor nivel,
			final net.minecraft.world.entity.EntitySpawnReason razon, final net.minecraft.core.BlockPos pos, final net.minecraft.util.RandomSource rnd) {
		return nivel.getFluidState(pos).is(net.minecraft.tags.FluidTags.WATER) && pos.getY() < nivel.getSeaLevel() - 3;
	}

	/** El calamar gigante solo aparece en agua profunda, lejos de la superficie. */
	private static <T extends Mob> boolean reglasProfundo(final EntityType<T> tipo, final net.minecraft.world.level.ServerLevelAccessor nivel,
			final net.minecraft.world.entity.EntitySpawnReason razon, final net.minecraft.core.BlockPos pos, final net.minecraft.util.RandomSource rnd) {
		return nivel.getFluidState(pos).is(net.minecraft.tags.FluidTags.WATER) && pos.getY() < nivel.getSeaLevel() - 15;
	}

	private static <T extends Mob> EntityType<T> animal(final String name, final EntityType.EntityFactory<T> factory,
			final MobCategory cat, final float ancho, final float alto, final Supplier<AttributeSupplier.Builder> atributos,
			final SpawnPlacementType colocacion, final SpawnPlacements.SpawnPredicate<T> reglas) {
		ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE, AnimalesMod.id(name));
		Heightmap.Types altura = colocacion == SpawnPlacementTypes.IN_WATER ? Heightmap.Types.OCEAN_FLOOR : Heightmap.Types.MOTION_BLOCKING_NO_LEAVES;
		return Registry.register(BuiltInRegistries.ENTITY_TYPE, key,
			FabricEntityType.Builder.createMob(factory, cat, mob -> mob.spawnPlacement(colocacion, altura, reglas).defaultAttributes(atributos))
				.sized(ancho, alto)
				.eyeHeight(alto * 0.8F)
				.clientTrackingRange(10)
				.build(key));
	}

	private static void aparece(final Predicate<BiomeSelectionContext> donde, final EntityType<?> tipo, final int peso, final int min, final int max) {
		BiomeModifications.addSpawn(donde, tipo.getCategory(), tipo, peso, min, max);
	}

	public static void init() {
		aparece(BiomeSelectors.includeByKey(Biomes.WINDSWEPT_HILLS, Biomes.WINDSWEPT_FOREST, Biomes.STONY_SHORE), TUATARA, 4, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.FOREST, Biomes.OLD_GROWTH_BIRCH_FOREST, Biomes.DARK_FOREST, Biomes.TAIGA), SALAMANDRA_FUEGO, 5, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.JUNGLE, Biomes.BAMBOO_JUNGLE, Biomes.SPARSE_JUNGLE), RANA_DARDO, 7, 2, 4);
		aparece(BiomeSelectors.includeByKey(Biomes.PLAINS, Biomes.SUNFLOWER_PLAINS, Biomes.MEADOW, Biomes.FLOWER_FOREST), MARIQUITA, 8, 2, 4);
		aparece(BiomeSelectors.includeByKey(Biomes.BIRCH_FOREST, Biomes.OLD_GROWTH_BIRCH_FOREST, Biomes.DARK_FOREST), POLILLA_LUNA, 5, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.FOREST, Biomes.BIRCH_FOREST, Biomes.JUNGLE, Biomes.DARK_FOREST), INSECTO_PALO, 4, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.SAVANNA, Biomes.SAVANNA_PLATEAU, Biomes.PLAINS), ESCARABAJO_PELOTERO, 5, 1, 3);
		aparece(BiomeSelectors.includeByKey(Biomes.JUNGLE, Biomes.SPARSE_JUNGLE, Biomes.BAMBOO_JUNGLE), HORMIGA_CORTAHOJAS, 8, 4, 7);
		aparece(BiomeSelectors.includeByKey(Biomes.SWAMP, Biomes.MANGROVE_SWAMP, Biomes.FOREST, Biomes.DARK_FOREST), LUCIERNAGA, 8, 3, 6);
		aparece(BiomeSelectors.includeByKey(Biomes.BADLANDS, Biomes.WOODED_BADLANDS, Biomes.DESERT, Biomes.SAVANNA, Biomes.JUNGLE), TARANTULA, 4, 1, 1);
		aparece(BiomeSelectors.includeByKey(Biomes.WARM_OCEAN, Biomes.LUKEWARM_OCEAN, Biomes.OCEAN), ESTRELLA_MAR, 5, 1, 3);
		aparece(BiomeSelectors.includeByKey(Biomes.DEEP_OCEAN, Biomes.DEEP_COLD_OCEAN, Biomes.DEEP_LUKEWARM_OCEAN), PULPO_DUMBO, 3, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.LUKEWARM_OCEAN, Biomes.OCEAN, Biomes.WARM_OCEAN), CANGREJO_HERRADURA, 4, 1, 3);
		aparece(BiomeSelectors.includeByKey(Biomes.DEEP_COLD_OCEAN, Biomes.DEEP_OCEAN, Biomes.DEEP_FROZEN_OCEAN), CANGREJO_ARANA, 2, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.COLD_OCEAN, Biomes.OCEAN), NUTRIA_MARINA, 4, 2, 4);
		aparece(BiomeSelectors.includeByKey(Biomes.WARM_OCEAN, Biomes.LUKEWARM_OCEAN), GAMBA_MANTIS, 4, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.WARM_OCEAN, Biomes.LUKEWARM_OCEAN), MORENA, 4, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.DEEP_OCEAN, Biomes.DEEP_COLD_OCEAN, Biomes.DEEP_LUKEWARM_OCEAN, Biomes.DEEP_FROZEN_OCEAN), RAPE_ABISAL, 3, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.WARM_OCEAN, Biomes.LUKEWARM_OCEAN, Biomes.DEEP_LUKEWARM_OCEAN), TIBURON_BALLENA, 1, 1, 1);
		aparece(BiomeSelectors.includeByKey(Biomes.DEEP_OCEAN, Biomes.DEEP_COLD_OCEAN, Biomes.DEEP_LUKEWARM_OCEAN), CACHALOTE, 1, 1, 3);
		aparece(BiomeSelectors.includeByKey(Biomes.JUNGLE, Biomes.BAMBOO_JUNGLE, Biomes.SPARSE_JUNGLE), DRAGON_VOLADOR, 6, 1, 3);
		aparece(BiomeSelectors.includeByKey(Biomes.RIVER, Biomes.SWAMP, Biomes.MANGROVE_SWAMP), GAVIAL, 4, 1, 1);
		aparece(BiomeSelectors.includeByKey(Biomes.JUNGLE, Biomes.SPARSE_JUNGLE, Biomes.MANGROVE_SWAMP), BASILISCO, 6, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.RIVER, Biomes.SWAMP, Biomes.MANGROVE_SWAMP, Biomes.BEACH), GARZA_REAL, 5, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.OLD_GROWTH_SPRUCE_TAIGA, Biomes.OLD_GROWTH_PINE_TAIGA, Biomes.DARK_FOREST), KAKAPO, 5, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.JUNGLE, Biomes.BAMBOO_JUNGLE), AGUILA_ARPIA, 3, 1, 1);
		aparece(BiomeSelectors.includeByKey(Biomes.JUNGLE, Biomes.BAMBOO_JUNGLE), AVE_PARAISO, 5, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.PLAINS, Biomes.FOREST, Biomes.BIRCH_FOREST, Biomes.MEADOW), URRACA, 6, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.JUNGLE, Biomes.BAMBOO_JUNGLE, Biomes.SPARSE_JUNGLE), CALAO, 5, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.SAVANNA, Biomes.PLAINS, Biomes.BADLANDS), EMU, 5, 2, 3);
		aparece(BiomeSelectors.includeByKey(Biomes.JUNGLE, Biomes.BAMBOO_JUNGLE, Biomes.MANGROVE_SWAMP), ZORRO_VOLADOR, 5, 2, 4);
		aparece(BiomeSelectors.includeByKey(Biomes.SAVANNA, Biomes.SPARSE_JUNGLE, Biomes.WOODED_BADLANDS), MUSARANA_ELEFANTE, 6, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.FOREST, Biomes.BIRCH_FOREST, Biomes.DARK_FOREST), LIRON, 5, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.FOREST, Biomes.TAIGA, Biomes.OLD_GROWTH_PINE_TAIGA, Biomes.OLD_GROWTH_SPRUCE_TAIGA), MARTA, 4, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.SPARSE_JUNGLE, Biomes.JUNGLE, Biomes.SAVANNA), TAMANDUA, 5, 1, 1);
		aparece(BiomeSelectors.includeByKey(Biomes.JUNGLE, Biomes.SPARSE_JUNGLE), TITI_EMPERADOR, 5, 2, 3);
		aparece(BiomeSelectors.includeByKey(Biomes.MANGROVE_SWAMP, Biomes.JUNGLE, Biomes.BAMBOO_JUNGLE), MONO_NARIGUDO, 5, 2, 4);
		aparece(BiomeSelectors.includeByKey(Biomes.TAIGA, Biomes.SNOWY_TAIGA, Biomes.GROVE), CIERVO_ALMIZCLERO, 5, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.SAVANNA, Biomes.SAVANNA_PLATEAU, Biomes.WOODED_BADLANDS), DIK_DIK, 6, 2, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.SAVANNA, Biomes.SAVANNA_PLATEAU, Biomes.WINDSWEPT_SAVANNA), KUDU, 5, 2, 4);
		aparece(BiomeSelectors.includeByKey(Biomes.COLD_OCEAN, Biomes.DEEP_COLD_OCEAN, Biomes.OCEAN), BOGAVANTE, 5, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.LUKEWARM_OCEAN, Biomes.OCEAN, Biomes.DEEP_OCEAN), SEPIA, 5, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.WARM_OCEAN, Biomes.LUKEWARM_OCEAN, Biomes.DEEP_LUKEWARM_OCEAN), CABALLITO_MAR, 6, 1, 3);
		aparece(BiomeSelectors.includeByKey(Biomes.JUNGLE, Biomes.SPARSE_JUNGLE), QUETZAL, 5, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.SAVANNA, Biomes.SAVANNA_PLATEAU, Biomes.SWAMP), GRULLA_CORONADA, 4, 2, 4);
		aparece(BiomeSelectors.includeByKey(Biomes.SAVANNA, Biomes.PLAINS, Biomes.SUNFLOWER_PLAINS), ABUBILLA, 5, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.PLAINS, Biomes.BIRCH_FOREST, Biomes.OLD_GROWTH_BIRCH_FOREST, Biomes.FOREST), LECHUZA, 4, 1, 1);
		aparece(BiomeSelectors.includeByKey(Biomes.JUNGLE, Biomes.BAMBOO_JUNGLE, Biomes.MANGROVE_SWAMP), BABIRUSA, 4, 1, 3);
		aparece(BiomeSelectors.includeByKey(Biomes.JUNGLE, Biomes.BAMBOO_JUNGLE), BINTURONG, 4, 1, 1);
		aparece(BiomeSelectors.includeByKey(Biomes.PLAINS, Biomes.SUNFLOWER_PLAINS, Biomes.SNOWY_PLAINS, Biomes.WINDSWEPT_SAVANNA), SAIGA, 5, 3, 6);
		aparece(BiomeSelectors.includeByKey(Biomes.JUNGLE, Biomes.SPARSE_JUNGLE), FOSA, 3, 1, 1);
		aparece(BiomeSelectors.includeByKey(Biomes.JUNGLE, Biomes.SPARSE_JUNGLE), AYE_AYE, 4, 1, 1);
		aparece(BiomeSelectors.includeByKey(Biomes.DESERT, Biomes.BADLANDS), JERBO, 5, 1, 3);
		aparece(BiomeSelectors.includeByKey(Biomes.WINDSWEPT_HILLS, Biomes.WINDSWEPT_GRAVELLY_HILLS, Biomes.STONY_PEAKS), CHINCHILLA, 5, 2, 3);
		aparece(BiomeSelectors.includeByKey(Biomes.SAVANNA, Biomes.WINDSWEPT_SAVANNA), QUOKKA, 6, 2, 4);
		aparece(BiomeSelectors.includeByKey(Biomes.SWAMP, Biomes.DARK_FOREST, Biomes.BAMBOO_JUNGLE), CARACOL_GIGANTE, 5, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.JUNGLE, Biomes.BAMBOO_JUNGLE, Biomes.DARK_FOREST), ESCARABAJO_HERCULES, 5, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.FOREST, Biomes.FLOWER_FOREST, Biomes.CHERRY_GROVE, Biomes.JUNGLE, Biomes.SPARSE_JUNGLE), MANTIS, 4, 1, 1);
		aparece(BiomeSelectors.includeByKey(Biomes.SWAMP, Biomes.MANGROVE_SWAMP, Biomes.RIVER), LIBELULA, 5, 1, 3);
		aparece(BiomeSelectors.includeByKey(Biomes.FLOWER_FOREST, Biomes.MEADOW, Biomes.SUNFLOWER_PLAINS, Biomes.CHERRY_GROVE), MARIPOSA, 10, 2, 4);
		aparece(BiomeSelectors.includeByKey(Biomes.BEACH, Biomes.MANGROVE_SWAMP), CANGREJO_ERMITANO, 5, 2, 4);
		aparece(BiomeSelectors.includeByKey(Biomes.WARM_OCEAN, Biomes.LUKEWARM_OCEAN, Biomes.DEEP_LUKEWARM_OCEAN), TIBURON_MARTILLO, 2, 2, 4);
		aparece(BiomeSelectors.includeByKey(Biomes.FROZEN_OCEAN, Biomes.DEEP_FROZEN_OCEAN, Biomes.COLD_OCEAN), BELUGA, 2, 2, 4);
		aparece(BiomeSelectors.includeByKey(Biomes.SNOWY_BEACH), ELEFANTE_MARINO, 4, 2, 4);
		aparece(BiomeSelectors.includeByKey(Biomes.PLAINS, Biomes.SUNFLOWER_PLAINS, Biomes.TAIGA, Biomes.DARK_FOREST), CUERVO, 5, 1, 3);
		aparece(BiomeSelectors.includeByKey(Biomes.BEACH, Biomes.STONY_SHORE, Biomes.SNOWY_BEACH), GAVIOTA, 8, 2, 4);
		aparece(BiomeSelectors.includeByKey(Biomes.FOREST, Biomes.BIRCH_FOREST, Biomes.OLD_GROWTH_BIRCH_FOREST, Biomes.TAIGA, Biomes.DARK_FOREST), PAJARO_CARPINTERO, 5, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.DESERT, Biomes.BADLANDS), CORRECAMINOS, 4, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.SAVANNA, Biomes.SAVANNA_PLATEAU), SECRETARIO, 3, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.SWAMP, Biomes.MANGROVE_SWAMP), PICOZAPATO, 3, 1, 1);
		aparece(BiomeSelectors.includeByKey(Biomes.SWAMP, Biomes.MANGROVE_SWAMP), TORTUGA_CAIMAN, 4, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.DESERT, Biomes.BADLANDS), DRAGON_BARBUDO, 4, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.SAVANNA, Biomes.SAVANNA_PLATEAU, Biomes.WINDSWEPT_SAVANNA), LAGARTO_GORGUERA, 4, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.JUNGLE, Biomes.BAMBOO_JUNGLE, Biomes.SPARSE_JUNGLE), TARSIO, 4, 1, 3);
		aparece(BiomeSelectors.includeByKey(Biomes.DESERT), ORIX, 4, 2, 5);
		aparece(BiomeSelectors.includeByKey(Biomes.FOREST, Biomes.BIRCH_FOREST, Biomes.DARK_FOREST, Biomes.WOODED_BADLANDS), GINETA, 3, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.MEADOW, Biomes.WINDSWEPT_HILLS, Biomes.WINDSWEPT_GRAVELLY_HILLS, Biomes.GROVE), MANUL, 3, 1, 1);
		aparece(BiomeSelectors.includeByKey(Biomes.TAIGA, Biomes.SNOWY_TAIGA, Biomes.OLD_GROWTH_PINE_TAIGA, Biomes.OLD_GROWTH_SPRUCE_TAIGA), GLOTON, 2, 1, 1);
		aparece(BiomeSelectors.includeByKey(Biomes.SAVANNA, Biomes.SAVANNA_PLATEAU, Biomes.WINDSWEPT_SAVANNA), FACOQUERO, 5, 2, 4);
		aparece(BiomeSelectors.includeByKey(Biomes.SNOWY_PLAINS, Biomes.SNOWY_TAIGA), BUEY_ALMIZCLERO, 3, 3, 6);
		aparece(BiomeSelectors.tag(BiomeTags.IS_FOREST).or(BiomeSelectors.includeByKey(Biomes.PLAINS, Biomes.SUNFLOWER_PLAINS, Biomes.MEADOW)), ERIZO, 8, 1, 3);
		aparece(BiomeSelectors.tag(BiomeTags.IS_FOREST).or(BiomeSelectors.tag(BiomeTags.IS_TAIGA)), JABALI, 7, 2, 4);
		aparece(BiomeSelectors.tag(BiomeTags.IS_JUNGLE), TIGRE, 2, 1, 1);
		aparece(BiomeSelectors.tag(BiomeTags.IS_RIVER), NUTRIA, 6, 1, 3);
		aparece(BiomeSelectors.includeByKey(Biomes.SWAMP, Biomes.MANGROVE_SWAMP), FLAMENCO, 8, 3, 6);
		aparece(BiomeSelectors.includeByKey(Biomes.SPARSE_JUNGLE, Biomes.SAVANNA_PLATEAU), KOALA, 5, 1, 2);
		aparece(BiomeSelectors.tag(BiomeTags.IS_SAVANNA), JIRAFA, 5, 2, 3);
		aparece(BiomeSelectors.tag(BiomeTags.IS_FOREST).or(BiomeSelectors.tag(BiomeTags.IS_TAIGA)), ARDILLA, 8, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.SNOWY_BEACH, Biomes.STONY_SHORE), FOCA, 8, 2, 4);
		aparece(BiomeSelectors.includeByKey(Biomes.BEACH), TORTUGA_GIGANTE, 3, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.PLAINS, Biomes.SNOWY_PLAINS, Biomes.MEADOW), BISONTE, 5, 3, 6);
		aparece(BiomeSelectors.includeByKey(Biomes.SWAMP, Biomes.MANGROVE_SWAMP), HIPOPOTAMO, 3, 1, 3);
		aparece(BiomeSelectors.includeByKey(Biomes.FOREST, Biomes.DARK_FOREST, Biomes.BIRCH_FOREST), TEJON, 5, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.TAIGA, Biomes.SNOWY_TAIGA, Biomes.OLD_GROWTH_SPRUCE_TAIGA), ALCE, 4, 1, 2);
		aparece(BiomeSelectors.tag(BiomeTags.IS_MOUNTAIN).or(BiomeSelectors.includeByKey(Biomes.WINDSWEPT_HILLS)), AGUILA, 4, 1, 1);
		aparece(BiomeSelectors.includeByKey(Biomes.FOREST, Biomes.PLAINS, Biomes.FLOWER_FOREST), MOFETA, 4, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.TAIGA, Biomes.OLD_GROWTH_PINE_TAIGA, Biomes.OLD_GROWTH_SPRUCE_TAIGA, Biomes.GROVE), OSO_PARDO, 3, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.SNOWY_SLOPES, Biomes.FROZEN_PEAKS, Biomes.JAGGED_PEAKS, Biomes.GROVE), LEOPARDO_NIEVES, 3, 1, 1);
		aparece(BiomeSelectors.includeByKey(Biomes.DESERT, Biomes.BADLANDS, Biomes.WOODED_BADLANDS), SERPIENTE, 6, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.SNOWY_PLAINS, Biomes.ICE_SPIKES, Biomes.SNOWY_TAIGA), LOBO_ARTICO, 4, 3, 5);
		aparece(BiomeSelectors.tag(BiomeTags.IS_DEEP_OCEAN), CALAMAR_GIGANTE, 2, 1, 1);
		aparece(BiomeSelectors.includeByKey(Biomes.SPARSE_JUNGLE, Biomes.SAVANNA_PLATEAU, Biomes.WINDSWEPT_SAVANNA), KOMODO, 2, 1, 1);

		// ---- segunda tanda ----
		aparece(BiomeSelectors.tag(BiomeTags.IS_RIVER), CASTOR, 3, 1, 2);
		aparece(BiomeSelectors.tag(BiomeTags.IS_SAVANNA), LEON, 3, 2, 4);
		aparece(BiomeSelectors.tag(BiomeTags.IS_SAVANNA), CEBRA, 7, 3, 6);
		aparece(BiomeSelectors.tag(BiomeTags.IS_SAVANNA), ELEFANTE, 2, 2, 3);
		aparece(BiomeSelectors.tag(BiomeTags.IS_SAVANNA), RINOCERONTE, 2, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.SAVANNA, Biomes.SAVANNA_PLATEAU), GUEPARDO, 2, 1, 1);
		aparece(BiomeSelectors.includeByKey(Biomes.DESERT), SURICATA, 6, 3, 5);
		aparece(BiomeSelectors.includeByKey(Biomes.DESERT, Biomes.BADLANDS, Biomes.ERODED_BADLANDS), ESCORPION, 5, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.JUNGLE, Biomes.BAMBOO_JUNGLE), GORILA, 3, 2, 3);
		aparece(BiomeSelectors.tag(BiomeTags.IS_JUNGLE), PEREZOSO, 4, 1, 1);
		aparece(BiomeSelectors.tag(BiomeTags.IS_JUNGLE), TUCAN, 6, 1, 3);
		aparece(BiomeSelectors.includeByKey(Biomes.JUNGLE, Biomes.SPARSE_JUNGLE), CAMALEON, 5, 1, 1);
		aparece(BiomeSelectors.includeByKey(Biomes.SWAMP, Biomes.MANGROVE_SWAMP), COCODRILO, 3, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.SWAMP, Biomes.MANGROVE_SWAMP).or(BiomeSelectors.tag(BiomeTags.IS_RIVER)), CAPIBARA, 4, 2, 4);
		aparece(BiomeSelectors.tag(BiomeTags.IS_RIVER), ORNITORRINCO, 3, 1, 1);
		aparece(BiomeSelectors.tag(BiomeTags.IS_DEEP_OCEAN).or(BiomeSelectors.includeByKey(Biomes.WARM_OCEAN, Biomes.LUKEWARM_OCEAN)), TIBURON, 2, 1, 1);
		aparece(BiomeSelectors.includeByKey(Biomes.WARM_OCEAN, Biomes.LUKEWARM_OCEAN, Biomes.OCEAN, Biomes.DEEP_LUKEWARM_OCEAN), PULPO, 4, 1, 1);
		aparece(BiomeSelectors.includeByKey(Biomes.SNOWY_BEACH, Biomes.ICE_SPIKES, Biomes.FROZEN_RIVER), PINGUINO, 6, 3, 6);
		aparece(BiomeSelectors.includeByKey(Biomes.SNOWY_BEACH, Biomes.STONY_SHORE), MORSA, 4, 2, 4);
		aparece(BiomeSelectors.includeByKey(Biomes.FOREST, Biomes.BIRCH_FOREST, Biomes.DARK_FOREST), MAPACHE, 5, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.STONY_SHORE, Biomes.SNOWY_BEACH), PINGUINO_MACARONI, 5, 3, 5);
		aparece(BiomeSelectors.includeByKey(Biomes.BAMBOO_JUNGLE, Biomes.CHERRY_GROVE), PANDA_ROJO, 4, 1, 2);

		// ---- tercera tanda ----
		aparece(BiomeSelectors.includeByKey(Biomes.SAVANNA, Biomes.SPARSE_JUNGLE, Biomes.FOREST, Biomes.MEADOW), LINCE, 2, 1, 1);
		aparece(BiomeSelectors.includeByKey(Biomes.SNOWY_PLAINS, Biomes.SNOWY_TAIGA, Biomes.GROVE, Biomes.TAIGA), RENO, 6, 3, 6);
		aparece(BiomeSelectors.tag(BiomeTags.IS_SAVANNA), HIENA, 3, 3, 5);
		aparece(BiomeSelectors.includeByKey(Biomes.JUNGLE, Biomes.BAMBOO_JUNGLE, Biomes.SPARSE_JUNGLE), PAVO_REAL, 4, 2, 3);
		aparece(BiomeSelectors.includeByKey(Biomes.DARK_FOREST, Biomes.OLD_GROWTH_PINE_TAIGA, Biomes.TAIGA, Biomes.WINDSWEPT_FOREST), BUHO, 3, 1, 1);
		aparece(BiomeSelectors.includeByKey(Biomes.SAVANNA, Biomes.SPARSE_JUNGLE), OSO_HORMIGUERO, 2, 1, 1);
		aparece(BiomeSelectors.includeByKey(Biomes.SNOWY_BEACH, Biomes.ICE_SPIKES, Biomes.FROZEN_OCEAN, Biomes.SNOWY_PLAINS), OSO_POLAR, 2, 1, 2);
		aparece(BiomeSelectors.tag(BiomeTags.IS_JUNGLE), JAGUAR, 2, 1, 1);
		aparece(BiomeSelectors.includeByKey(Biomes.SAVANNA, Biomes.SAVANNA_PLATEAU, Biomes.DESERT), AVESTRUZ, 4, 2, 4);
		aparece(BiomeSelectors.includeByKey(Biomes.WARM_OCEAN, Biomes.LUKEWARM_OCEAN, Biomes.DEEP_LUKEWARM_OCEAN), MANTA_RAYA, 2, 1, 1);

		// ---- cuarta tanda ----
		aparece(BiomeSelectors.includeByKey(Biomes.JUNGLE, Biomes.BAMBOO_JUNGLE), ORANGUTAN, 2, 1, 1);
		aparece(BiomeSelectors.includeByKey(Biomes.JUNGLE, Biomes.SPARSE_JUNGLE), CHIMPANCE, 3, 3, 5);
		aparece(BiomeSelectors.includeByKey(Biomes.SPARSE_JUNGLE, Biomes.JUNGLE), LEMUR, 4, 3, 5);
		aparece(BiomeSelectors.includeByKey(Biomes.JUNGLE), OKAPI, 2, 1, 1);
		aparece(BiomeSelectors.includeByKey(Biomes.JUNGLE, Biomes.MANGROVE_SWAMP), TAPIR, 3, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.SAVANNA, Biomes.SAVANNA_PLATEAU), NU, 6, 6, 10);
		aparece(BiomeSelectors.includeByKey(Biomes.SAVANNA, Biomes.SAVANNA_PLATEAU), BUFALO, 4, 3, 6);
		aparece(BiomeSelectors.includeByKey(Biomes.SAVANNA, Biomes.SAVANNA_PLATEAU), GACELA, 5, 3, 5);
		aparece(BiomeSelectors.includeByKey(Biomes.FOREST, Biomes.BIRCH_FOREST, Biomes.DARK_FOREST, Biomes.OLD_GROWTH_BIRCH_FOREST), CIERVO, 5, 2, 4);
		aparece(BiomeSelectors.includeByKey(Biomes.WINDSWEPT_HILLS, Biomes.WINDSWEPT_GRAVELLY_HILLS, Biomes.STONY_PEAKS), CABRA_MONTES, 4, 2, 4);
		aparece(BiomeSelectors.includeByKey(Biomes.SNOWY_SLOPES, Biomes.GROVE, Biomes.FROZEN_PEAKS), YAK, 3, 2, 4);
		aparece(BiomeSelectors.includeByKey(Biomes.FOREST, Biomes.WINDSWEPT_FOREST, Biomes.MEADOW), LOBO_IBERICO, 3, 2, 4);
		aparece(BiomeSelectors.includeByKey(Biomes.WINDSWEPT_FOREST, Biomes.WOODED_BADLANDS, Biomes.WINDSWEPT_HILLS), PUMA, 2, 1, 1);
		aparece(BiomeSelectors.includeByKey(Biomes.DESERT, Biomes.SAVANNA), CARACAL, 2, 1, 1);
		aparece(BiomeSelectors.includeByKey(Biomes.DESERT), FENEC, 4, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.SAVANNA, Biomes.SPARSE_JUNGLE), PANGOLIN, 2, 1, 1);
		aparece(BiomeSelectors.includeByKey(Biomes.SAVANNA, Biomes.FOREST), PUERCOESPIN, 2, 1, 1);
		aparece(BiomeSelectors.includeByKey(Biomes.WINDSWEPT_FOREST, Biomes.DARK_FOREST), DEMONIO_TASMANIA, 2, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.SAVANNA_PLATEAU, Biomes.WINDSWEPT_SAVANNA), WOMBAT, 3, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.SAVANNA_PLATEAU, Biomes.SPARSE_JUNGLE), EQUIDNA, 2, 1, 1);
		aparece(BiomeSelectors.includeByKey(Biomes.SAVANNA, Biomes.SAVANNA_PLATEAU), TEJON_MIEL, 2, 1, 1);
		aparece(BiomeSelectors.includeByKey(Biomes.MEADOW, Biomes.STONY_PEAKS, Biomes.WINDSWEPT_HILLS), MARMOTA, 5, 2, 4);
		aparece(BiomeSelectors.includeByKey(Biomes.SNOWY_PLAINS, Biomes.ICE_SPIKES, Biomes.SNOWY_TAIGA), LIEBRE_ARTICA, 5, 1, 3);
		aparece(BiomeSelectors.includeByKey(Biomes.FOREST, Biomes.OLD_GROWTH_PINE_TAIGA), KIWI, 2, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.JUNGLE), CASUARIO, 2, 1, 1);
		aparece(BiomeSelectors.includeByKey(Biomes.BEACH, Biomes.MANGROVE_SWAMP), PELICANO, 4, 2, 3);
		aparece(BiomeSelectors.includeByKey(Biomes.PLAINS, Biomes.SUNFLOWER_PLAINS, Biomes.MEADOW), CIGUENA, 4, 2, 3);
		aparece(BiomeSelectors.includeByKey(Biomes.WINDSWEPT_HILLS, Biomes.STONY_PEAKS, Biomes.JAGGED_PEAKS), CONDOR, 2, 1, 1);
		aparece(BiomeSelectors.includeByKey(Biomes.STONY_SHORE), FRAILECILLO, 6, 3, 5);
		aparece(BiomeSelectors.includeByKey(Biomes.FLOWER_FOREST, Biomes.MEADOW, Biomes.JUNGLE, Biomes.CHERRY_GROVE), COLIBRI, 5, 1, 2);
		aparece(BiomeSelectors.tag(BiomeTags.IS_RIVER), MARTIN_PESCADOR, 3, 1, 1);
		aparece(BiomeSelectors.tag(BiomeTags.IS_RIVER).or(BiomeSelectors.includeByKey(Biomes.SWAMP)), CISNE, 3, 2, 3);
		aparece(BiomeSelectors.includeByKey(Biomes.BEACH, Biomes.MANGROVE_SWAMP), IGUANA_MARINA, 3, 2, 4);
		aparece(BiomeSelectors.includeByKey(Biomes.SWAMP, Biomes.MANGROVE_SWAMP, Biomes.JUNGLE), ANACONDA, 2, 1, 1);
		aparece(BiomeSelectors.includeByKey(Biomes.JUNGLE, Biomes.SPARSE_JUNGLE, Biomes.SAVANNA), COBRA, 2, 1, 1);
		aparece(BiomeSelectors.includeByKey(Biomes.COLD_OCEAN, Biomes.DEEP_COLD_OCEAN, Biomes.FROZEN_OCEAN, Biomes.DEEP_FROZEN_OCEAN), ORCA, 2, 2, 4);
		aparece(BiomeSelectors.includeByKey(Biomes.DEEP_OCEAN, Biomes.DEEP_COLD_OCEAN, Biomes.DEEP_LUKEWARM_OCEAN), BALLENA, 1, 1, 1);
		aparece(BiomeSelectors.includeByKey(Biomes.FROZEN_OCEAN, Biomes.DEEP_FROZEN_OCEAN), NARVAL, 2, 2, 3);
		aparece(BiomeSelectors.includeByKey(Biomes.OCEAN, Biomes.LUKEWARM_OCEAN, Biomes.WARM_OCEAN, Biomes.DEEP_OCEAN), MEDUSA, 4, 2, 5);
		aparece(BiomeSelectors.includeByKey(Biomes.BEACH, Biomes.STONY_SHORE, Biomes.MANGROVE_SWAMP), CANGREJO, 6, 2, 4);
		aparece(BiomeSelectors.includeByKey(Biomes.BEACH, Biomes.STONY_SHORE, Biomes.SNOWY_BEACH), LEON_MARINO, 6, 2, 4);
		aparece(BiomeSelectors.includeByKey(Biomes.WARM_OCEAN, Biomes.LUKEWARM_OCEAN, Biomes.DEEP_LUKEWARM_OCEAN), MANATI, 2, 1, 3);
		aparece(BiomeSelectors.includeByKey(Biomes.JUNGLE, Biomes.BAMBOO_JUNGLE, Biomes.SPARSE_JUNGLE), GIBON, 4, 2, 4);
		aparece(BiomeSelectors.includeByKey(Biomes.JUNGLE, Biomes.SPARSE_JUNGLE), MANDRIL, 3, 3, 5);
		aparece(BiomeSelectors.includeByKey(Biomes.DESERT, Biomes.BADLANDS, Biomes.SAVANNA), NUMBAT, 6, 1, 3);
		aparece(BiomeSelectors.includeByKey(Biomes.SAVANNA, Biomes.SAVANNA_PLATEAU, Biomes.WINDSWEPT_SAVANNA), PERRO_SALVAJE, 5, 3, 6);
		aparece(BiomeSelectors.includeByKey(Biomes.SAVANNA, Biomes.SAVANNA_PLATEAU, Biomes.PLAINS), LOBO_CRIN, 4, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.SAVANNA, Biomes.SAVANNA_PLATEAU, Biomes.WINDSWEPT_SAVANNA), SERVAL, 5, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.JUNGLE, Biomes.SPARSE_JUNGLE, Biomes.BAMBOO_JUNGLE), COATI, 7, 2, 5);
		aparece(BiomeSelectors.includeByKey(Biomes.PLAINS, Biomes.MEADOW, Biomes.FOREST, Biomes.BIRCH_FOREST, Biomes.SUNFLOWER_PLAINS), HURON, 6, 1, 3);
		aparece(BiomeSelectors.foundInOverworld(), CIEMPIES_GIGANTE, 4, 1, 1);
		aparece(BiomeSelectors.foundInOverworld(), GRILLO_CUEVA, 8, 2, 4);
		aparece(BiomeSelectors.foundInOverworld(), ARANA_CIEGA, 6, 1, 2);
		aparece(BiomeSelectors.foundInOverworld(), SAPO_PARTERO, 6, 1, 2);
		aparece(BiomeSelectors.foundInOverworld(), RANA_CUEVA, 6, 1, 3);
		aparece(BiomeSelectors.foundInOverworld(), SALANGANA, 8, 3, 6);
		aparece(BiomeSelectors.foundInOverworld(), GUACHARO, 6, 2, 4);
		aparece(BiomeSelectors.foundInOverworld(), MURCIELAGO_OREJUDO, 6, 2, 4);
		aparece(BiomeSelectors.foundInOverworld(), MURCIELAGO_PESCADOR, 6, 2, 4);
		aparece(BiomeSelectors.foundInOverworld(), MURCIELAGO_VAMPIRO, 6, 2, 4);
		aparece(BiomeSelectors.foundInOverworld(), MURCIELAGO_HERRADURA, 6, 2, 4);
		aparece(BiomeSelectors.foundInOverworld(), CECILIA, 5, 1, 2);
		aparece(BiomeSelectors.foundInOverworld(), SALAMANDRA_CHINA, 3, 1, 2);
		aparece(BiomeSelectors.foundInOverworld(), SALAMANDRA_CUEVA, 6, 1, 2);
		aparece(BiomeSelectors.foundInOverworld(), OLM, 5, 1, 2);
		aparece(BiomeSelectors.foundInOverworld(), CULEBRA_CUEVAS, 5, 1, 2);
		aparece(BiomeSelectors.foundInOverworld(), MUSARANA_CUEVA, 7, 2, 3);
		aparece(BiomeSelectors.foundInOverworld(), RATA_MONTE, 6, 2, 3);
		aparece(BiomeSelectors.foundInOverworld(), CERDO_HORMIGUERO, 3, 1, 2);
		aparece(BiomeSelectors.foundInOverworld(), LEOPARDO, 2, 1, 2);
		aparece(BiomeSelectors.foundInOverworld(), OSO_NEGRO, 3, 1, 2);
		aparece(BiomeSelectors.foundInOverworld(), VARANO_ROCA, 4, 1, 2);
		aparece(BiomeSelectors.foundInOverworld(), MONSTRUO_GILA, 4, 1, 2);
		aparece(BiomeSelectors.foundInOverworld(), CHUCKWALLA, 5, 1, 2);
		aparece(BiomeSelectors.foundInOverworld(), GECO_CUEVA, 6, 1, 2);
		aparece(BiomeSelectors.foundInOverworld(), GECO_TOKAY, 5, 1, 2);
		aparece(BiomeSelectors.foundInOverworld(), GECO_LEOPARDO, 6, 1, 2);
		aparece(BiomeSelectors.foundInOverworld(), RATA_TOPO_DESNUDA, 6, 2, 4);
		aparece(BiomeSelectors.foundInOverworld(), TOPO_NARIZ_ESTRELLADA, 6, 1, 2);
		ModPeces.init();
	}
}
