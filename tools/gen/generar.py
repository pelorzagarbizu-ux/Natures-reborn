"""Genera modelo, textura y vista previa de los animales: python3 tools/gen/generar.py [id ...]"""
import importlib
import os
import sys

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from modelo import generar, repartir, textura, RAIZ  # noqa: E402

ANIMALES = {
    'jabali': ('JabaliLayer', {'extra': 'cria', 'variantes': 3}),
    'tigre': ('TigreLayer', {'variantes': 4}),
    'nutria': ('NutriaLayer', {'variantes': 4}),
    'flamenco': ('FlamencoLayer', {'variantes': 4}),
    'koala': ('KoalaLayer', {'variantes': 4}),
    'jirafa': ('JirafaLayer', {'variantes': 3}),
    'ardilla': ('ArdillaLayer', {'variantes': 4}),
    'foca': ('FocaLayer', {'variantes': 4}),
    'tortuga_gigante': ('TortugaGiganteLayer', {'variantes': 4}),
    'bisonte': ('BisonteLayer', {'variantes': 4}),
    'hipopotamo': ('HipopotamoLayer', {'variantes': 3}),
    'tejon': ('TejonLayer', {'variantes': 4}),
    'alce': ('AlceLayer', {'variantes': 4}),
    'aguila': ('AguilaLayer', {'variantes': 4}),
    'mofeta': ('MofetaLayer', {'variantes': 4}),
    'oso_pardo': ('OsoPardoLayer', {'variantes': 3}),
    'leopardo_nieves': ('LeopardoNievesLayer', {'variantes': 4}),
    'serpiente': ('SerpienteLayer', {'variantes': 4}),
    'lobo_artico': ('LoboArticoLayer', {'variantes': 4}),
    'calamar_gigante': ('CalamarGiganteLayer', {'variantes': 4}),
    'komodo': ('KomodoLayer', {'variantes': 4}),
    'castor': ('CastorLayer', {'variantes': 4}),
    'leon': ('LeonLayer', {'variantes': 4}),
    'cebra': ('CebraLayer', {'variantes': 4}),
    'elefante': ('ElefanteLayer', {'variantes': 3}),
    'rinoceronte': ('RinoceronteLayer', {'variantes': 3}),
    'guepardo': ('GuepardoLayer', {'variantes': 4}),
    'suricata': ('SuricataLayer', {'variantes': 4}),
    'escorpion': ('EscorpionLayer', {'variantes': 4}),
    'gorila': ('GorilaLayer', {'variantes': 3}),
    'perezoso': ('PerezosoLayer', {'variantes': 4}),
    'tucan': ('TucanLayer', {'variantes': 4}),
    'camaleon': ('CamaleonLayer', {'variantes': 4}),
    'cocodrilo': ('CocodriloLayer', {'variantes': 4}),
    'capibara': ('CapibaraLayer', {'variantes': 4}),
    'ornitorrinco': ('OrnitorrincoLayer', {'variantes': 4}),
    'tiburon': ('TiburonLayer', {'variantes': 4}),
    'pulpo': ('PulpoLayer', {'variantes': 4}),
    'pinguino': ('PinguinoLayer', {'variantes': 4}),
    'morsa': ('MorsaLayer', {'variantes': 4}),
    'mapache': ('MapacheLayer', {'variantes': 4}),
    'pinguino_macaroni': ('PinguinoMacaroniLayer', {'variantes': 4}),
    'panda_rojo': ('PandaRojoLayer', {'variantes': 4}),
    # ---- tercera tanda ----
    'lince': ('LinceLayer', {'variantes': 4}),
    'reno': ('RenoLayer', {'variantes': 4}),   # reno_1 = nariz roja (rara, 1/40)
    'hiena': ('HienaLayer', {'variantes': 4}),
    'pavo_real': ('PavoRealLayer', {'hembra': True, 'variantes': 4}),
    'buho': ('BuhoLayer', {'variantes': 4}),
    'oso_hormiguero': ('OsoHormigueroLayer', {'variantes': 4}),
    'oso_polar': ('OsoPolarLayer', {'variantes': 3}),
    'jaguar': ('JaguarLayer', {'variantes': 4}),
    'avestruz': ('AvestruzLayer', {'hembra': True, 'variantes': 4}),
    'manta_raya': ('MantaRayaLayer', {'variantes': 4}),
    # ---- peces (40) ----
    'atun': ('AtunLayer', {}),
    'sardina': ('SardinaLayer', {}),
    'caballa': ('CaballaLayer', {}),
    'pez_espada': ('PezEspadaLayer', {}),
    'pez_luna': ('PezLunaLayer', {}),
    'pez_leon': ('PezLeonLayer', {}),
    'pez_payaso': ('PezPayasoLayer', {}),
    'mero': ('MeroLayer', {}),
    'trucha': ('TruchaLayer', {}),
    'carpa': ('CarpaLayer', {}),
    'lucio': ('LucioLayer', {}),
    'perca': ('PercaLayer', {}),
    'siluro': ('SiluroLayer', {}),
    'pirana': ('PiranaLayer', {}),
    'anchoa': ('AnchoaLayer', {}),
    'lubina': ('LubinaLayer', {}),
    'dorada': ('DoradaLayer', {}),
    'merluza': ('MerluzaLayer', {}),
    'rape': ('RapeLayer', {}),
    'lenguado': ('LenguadoLayer', {}),
    'besugo': ('BesugoLayer', {}),
    'salmonete': ('SalmoneteLayer', {}),
    'pez_cirujano': ('PezCirujanoLayer', {}),
    'pez_angel': ('PezAngelLayer', {}),
    'pez_loro': ('PezLoroLayer', {}),
    'barracuda': ('BarracudaLayer', {}),
    'anguila': ('AnguilaLayer', {}),
    'esturion': ('EsturionLayer', {}),
    'tilapia': ('TilapiaLayer', {}),
    'carpin': ('CarpinLayer', {}),
    'pez_ciego': ('PezCiegoLayer', {}),
    'gamba_ciega': ('GambaCiegaLayer', {}),
    'koi': ('KoiLayer', {}),
    'betta': ('BettaLayer', {}),
    'guppy': ('GuppyLayer', {}),
    'tetra_neon': ('TetraNeonLayer', {}),
    'pez_mariposa': ('PezMariposaLayer', {}),
    'pez_volador': ('PezVoladorLayer', {}),
    'arenque': ('ArenqueLayer', {}),
    'rodaballo': ('RodaballoLayer', {}),
    'pez_napoleon': ('PezNapoleonLayer', {}),
    'lampuga': ('LampugaLayer', {}),
    # ---- cuarta tanda ----
    'orangutan': ('OrangutanLayer', {'variantes': 4}),
    'chimpance': ('ChimpanceLayer', {'variantes': 4}),
    'lemur': ('LemurLayer', {'variantes': 4}),
    'okapi': ('OkapiLayer', {'variantes': 2}),
    'tapir': ('TapirLayer', {'variantes': 4}),
    'nu': ('NuLayer', {'variantes': 3}),
    'bufalo': ('BufaloLayer', {'variantes': 3}),
    'gacela': ('GacelaLayer', {'variantes': 3}),
    'ciervo': ('CiervoLayer', {'variantes': 4}),
    'cabra_montes': ('CabraMontesLayer', {'variantes': 3}),
    'yak': ('YakLayer', {'variantes': 4}),
    'lobo_iberico': ('LoboIbericoLayer', {'variantes': 4}),
    'puma': ('PumaLayer', {'variantes': 4}),
    'caracal': ('CaracalLayer', {'variantes': 4}),
    'fenec': ('FenecLayer', {'variantes': 4}),
    'pangolin': ('PangolinLayer', {'variantes': 4}),
    'puercoespin': ('PuercoespinLayer', {'variantes': 4}),
    'demonio_tasmania': ('DemonioTasmaniaLayer', {'variantes': 4}),
    'wombat': ('WombatLayer', {'variantes': 4}),
    'equidna': ('EquidnaLayer', {'variantes': 4}),
    'tejon_miel': ('TejonMielLayer', {'variantes': 4}),
    'marmota': ('MarmotaLayer', {'variantes': 4}),
    'liebre_artica': ('LiebreArticaLayer', {'variantes': 4}),
    'kiwi': ('KiwiLayer', {'variantes': 4}),
    'casuario': ('CasuarioLayer', {'variantes': 4}),
    'pelicano': ('PelicanoLayer', {'variantes': 4}),
    'ciguena': ('CiguenaLayer', {'variantes': 4}),
    'condor': ('CondorLayer', {'variantes': 4}),
    'frailecillo': ('FrailecilloLayer', {'variantes': 4}),
    'colibri': ('ColibriLayer', {'variantes': 4}),
    'martin_pescador': ('MartinPescadorLayer', {'variantes': 4}),
    'cisne': ('CisneLayer', {'variantes': 4}),
    'iguana_marina': ('IguanaMarinaLayer', {'variantes': 4}),
    'anaconda': ('AnacondaLayer', {'variantes': 4}),
    'cobra': ('CobraLayer', {'variantes': 4}),
    'orca': ('OrcaLayer', {'variantes': 4}),
    'ballena': ('BallenaLayer', {'variantes': 4}),
    'narval': ('NarvalLayer', {'variantes': 4}),
    'medusa': ('MedusaLayer', {'variantes': 4}),
    'cangrejo': ('CangrejoLayer', {'variantes': 4}),
    'leon_marino': ('LeonMarinoLayer', {'variantes': 4}),
    'manati': ('ManatiLayer', {'variantes': 4}),
    'gibon': ('GibonLayer', {'variantes': 4}),
    'mandril': ('MandrilLayer', {'variantes': 4}),
    'numbat': ('NumbatLayer', {'variantes': 4}),
    'perro_salvaje': ('PerroSalvajeLayer', {'variantes': 4}),
    'lobo_crin': ('LoboCrinLayer', {'variantes': 4}),
    'serval': ('ServalLayer', {'variantes': 4}),
    'coati': ('CoatiLayer', {'variantes': 4}),
    'huron': ('HuronLayer', {'variantes': 4}),
    'ciempies_gigante': ('CiempiesGiganteLayer', {'variantes': 4}),
    'grillo_cueva': ('GrilloCuevaLayer', {'variantes': 4}),
    'arana_ciega': ('AranaCiegaLayer', {'variantes': 4}),
    'sapo_partero': ('SapoParteroLayer', {'variantes': 4}),
    'rana_cueva': ('RanaCuevaLayer', {'variantes': 4}),
    'salangana': ('SalanganaLayer', {'variantes': 4}),
    'guacharo': ('GuacharoLayer', {'variantes': 4}),
    'murcielago_orejudo': ('MurcielagoOrejudoLayer', {'variantes': 4}),
    'murcielago_pescador': ('MurcielagoPescadorLayer', {'variantes': 4}),
    'murcielago_vampiro': ('MurcielagoVampiroLayer', {'variantes': 4}),
    'murcielago_herradura': ('MurcielagoHerraduraLayer', {'variantes': 4}),
    'cecilia': ('CeciliaLayer', {'variantes': 4}),
    'salamandra_china': ('SalamandraChinaLayer', {'variantes': 4}),
    'salamandra_cueva': ('SalamandraCuevaLayer', {'variantes': 4}),
    'olm': ('OlmLayer', {'variantes': 4}),
    'culebra_cuevas': ('CulebraCuevasLayer', {'variantes': 4}),
    'musarana_cueva': ('MusaranaCuevaLayer', {'variantes': 4}),
    'rata_monte': ('RataMonteLayer', {'variantes': 4}),
    'cerdo_hormiguero': ('CerdoHormigueroLayer', {'variantes': 4}),
    'leopardo': ('LeopardoLayer', {'variantes': 4}),
    'oso_negro': ('OsoNegroLayer', {'variantes': 4}),
    'varano_roca': ('VaranoRocaLayer', {'variantes': 4}),
    'monstruo_gila': ('MonstruoGilaLayer', {'variantes': 4}),
    'buey_almizclero': ('BueyAlmizcleroLayer', {'variantes': 4}),
    'facoquero': ('FacoqueroLayer', {'variantes': 4}),
    'gloton': ('GlotonLayer', {'variantes': 4}),
    'manul': ('ManulLayer', {'variantes': 4}),
    'gineta': ('GinetaLayer', {'variantes': 4}),
    'orix': ('OrixLayer', {'variantes': 4}),
    'tarsio': ('TarsioLayer', {'variantes': 4}),
    'lagarto_gorguera': ('LagartoGorgueraLayer', {'variantes': 4}),
    'dragon_barbudo': ('DragonBarbudoLayer', {'variantes': 4}),
    'tortuga_caiman': ('TortugaCaimanLayer', {'variantes': 4}),
    'picozapato': ('PicozapatoLayer', {'variantes': 4}),
    'secretario': ('SecretarioLayer', {'variantes': 4}),
    'correcaminos': ('CorrecaminosLayer', {'variantes': 4}),
    'pajaro_carpintero': ('PajaroCarpinteroLayer', {'variantes': 4}),
    'gaviota': ('GaviotaLayer', {'variantes': 4}),
    'cuervo': ('CuervoLayer', {'variantes': 4}),
    'elefante_marino': ('ElefanteMarinoLayer', {'variantes': 4}),
    'beluga': ('BelugaLayer', {'variantes': 4}),
    'tiburon_martillo': ('TiburonMartilloLayer', {'variantes': 4}),
    'cangrejo_ermitano': ('CangrejoErmitanoLayer', {'variantes': 4}),
    'mariposa': ('MariposaLayer', {'variantes': 4}),
    'libelula': ('LibelulaLayer', {'variantes': 4}),
    'mantis': ('MantisLayer', {'variantes': 4}),
    'escarabajo_hercules': ('EscarabajoHerculesLayer', {'variantes': 4}),
    'caracol_gigante': ('CaracolGiganteLayer', {'variantes': 4}),
    'quokka': ('QuokkaLayer', {'variantes': 4}),
    'chinchilla': ('ChinchillaLayer', {'variantes': 4}),
    'jerbo': ('JerboLayer', {'variantes': 4}),
    'aye_aye': ('AyeAyeLayer', {'variantes': 4}),
    'fosa': ('FosaLayer', {'variantes': 4}),
    'saiga': ('SaigaLayer', {'variantes': 4}),
    'binturong': ('BinturongLayer', {'variantes': 4}),
    'babirusa': ('BabirusaLayer', {'variantes': 4}),
    'lechuza': ('LechuzaLayer', {'variantes': 4}),
    'abubilla': ('AbubillaLayer', {'variantes': 4}),
    'grulla_coronada': ('GrullaCoronadaLayer', {'variantes': 4}),
    'quetzal': ('QuetzalLayer', {'variantes': 4}),
    'caballito_mar': ('CaballitoMarLayer', {'variantes': 4}),
    'sepia': ('SepiaLayer', {'variantes': 4}),
    'bogavante': ('BogavanteLayer', {'variantes': 4}),
    'kudu': ('KuduLayer', {'variantes': 4}),
    'dik_dik': ('DikDikLayer', {'variantes': 4}),
    'ciervo_almizclero': ('CiervoAlmizcleroLayer', {'variantes': 4}),
    'mono_narigudo': ('MonoNarigudoLayer', {'variantes': 4}),
    'titi_emperador': ('TitiEmperadorLayer', {'variantes': 4}),
    'tamandua': ('TamanduaLayer', {'variantes': 4}),
    'marta': ('MartaLayer', {'variantes': 4}),
    'liron': ('LironLayer', {'variantes': 4}),
    'musarana_elefante': ('MusaranaElefanteLayer', {'variantes': 4}),
    'zorro_volador': ('ZorroVoladorLayer', {'variantes': 4}),
    'emu': ('EmuLayer', {'variantes': 4}),
    'calao': ('CalaoLayer', {'variantes': 4}),
    'urraca': ('UrracaLayer', {'variantes': 4}),
    'ave_paraiso': ('AveParaisoLayer', {'variantes': 4}),
    'aguila_arpia': ('AguilaArpiaLayer', {'variantes': 4}),
    'kakapo': ('KakapoLayer', {'variantes': 4}),
    'garza_real': ('GarzaRealLayer', {'variantes': 4}),
    'basilisco': ('BasiliscoLayer', {'variantes': 4}),
    'gavial': ('GavialLayer', {'variantes': 4}),
    'dragon_volador': ('DragonVoladorLayer', {'variantes': 4}),
    'cachalote': ('CachaloteLayer', {'variantes': 4}),
    'tiburon_ballena': ('TiburonBallenaLayer', {'variantes': 4}),
    'rape_abisal': ('RapeAbisalLayer', {'variantes': 4}),
    'morena': ('MorenaLayer', {'variantes': 4}),
    'gamba_mantis': ('GambaMantisLayer', {'variantes': 4}),
    'nutria_marina': ('NutriaMarinaLayer', {'variantes': 4}),
    'cangrejo_arana': ('CangrejoAranaLayer', {'variantes': 4}),
    'cangrejo_herradura': ('CangrejoHerraduraLayer', {'variantes': 4}),
    'pulpo_dumbo': ('PulpoDumboLayer', {'variantes': 4}),
    'estrella_mar': ('EstrellaMarLayer', {'variantes': 4}),
    'tarantula': ('TarantulaLayer', {'variantes': 4}),
    'luciernaga': ('LuciernagaLayer', {'variantes': 4}),
    'hormiga_cortahojas': ('HormigaCortahojasLayer', {'variantes': 4}),
    'escarabajo_pelotero': ('EscarabajoPeloteroLayer', {'variantes': 4}),
    'insecto_palo': ('InsectoPaloLayer', {'variantes': 4}),
    'polilla_luna': ('PolillaLunaLayer', {'variantes': 4}),
    'mariquita': ('MariquitaLayer', {'variantes': 4}),
    'rana_dardo': ('RanaDardoLayer', {'variantes': 4}),
    'salamandra_fuego': ('SalamandraFuegoLayer', {'variantes': 4}),
    'tuatara': ('TuataraLayer', {'variantes': 4}),
    'chuckwalla': ('ChuckwallaLayer', {'variantes': 4}),
    'geco_cueva': ('GecoCuevaLayer', {'variantes': 4}),
    'geco_tokay': ('GecoTokayLayer', {'variantes': 4}),
    'geco_leopardo': ('GecoLeopardoLayer', {'variantes': 4}),
    'rata_topo_desnuda': ('RataTopoDesnudaLayer', {'variantes': 4}),
    'topo_nariz_estrellada': ('TopoNarizEstrelladaLayer', {'variantes': 4}),
    'erizo': ('ErizoLayer', {'variantes': 3}),
}


ANTIGUOS = ['jabali', 'tigre', 'nutria', 'flamenco', 'koala', 'jirafa', 'ardilla', 'foca', 'tortuga_gigante', 'bisonte', 'hipopotamo', 'tejon', 'alce', 'aguila', 'mofeta', 'oso_pardo', 'leopardo_nieves', 'serpiente', 'lobo_artico', 'calamar_gigante', 'komodo', 'castor', 'leon', 'cebra', 'elefante', 'rinoceronte', 'guepardo', 'suricata', 'escorpion', 'gorila', 'perezoso', 'tucan', 'camaleon', 'cocodrilo', 'capibara', 'ornitorrinco', 'tiburon', 'pulpo', 'pinguino', 'morsa', 'mapache', 'pinguino_macaroni', 'panda_rojo', 'lince', 'reno', 'hiena', 'pavo_real', 'buho', 'oso_hormiguero', 'oso_polar', 'jaguar', 'avestruz', 'manta_raya']


def _forma(i, mod):
    """Modelo del animal; los de la primera tanda reciben volumen (lomo, pecho, mejillas, muslos)."""
    raiz = mod.modelo()
    if getattr(mod, 'HD', False):
        raiz.hd = True
        return raiz
    if i in ANTIGUOS and getattr(mod, 'REDONDEAR', True):
        import volumen
        volumen.redondear(raiz)
    if getattr(mod, 'OJOS', None):
        raiz.ojos = mod.OJOS
    import alas_vuelo
    return alas_vuelo.poner(i, raiz)


def main():
    ids = sys.argv[1:] or list(ANIMALES)
    for i in ids:
        clase, op = ANIMALES[i]
        mod = importlib.import_module('animales.' + i)
        extra = {'%s_cria' % i: getattr(mod, op['extra'])} if 'extra' in op else None
        tam = generar(i, clase, _forma(i, mod), semilla=hash(i) % 1000, extra=extra,
                      ocultar_preview=getattr(mod, 'OCULTAR', ()))
        for k in range(1, op.get('variantes', 1)):
            mod.SEMILLA[0] = k * 13
            raiz = _forma(i, mod)
            repartir(raiz)
            textura(raiz, tam, hash(i) % 1000 + k).save(os.path.join(
                RAIZ, 'src/main/resources/assets/animales/textures/entity/%s/%s_%d.png' % (i, i, k)))
            mod.SEMILLA[0] = 0
        if hasattr(mod, 'PIEZAS_LUZ'):       # lo que brilla en la oscuridad, en texturas aparte (una por color)
            import escultor
            for k in range(4):
                mod.SEMILLA[0] = k * 13
                raiz = _forma(i, mod)
                repartir(raiz)
                escultor.textura(raiz, tam, solo=mod.PIEZAS_LUZ).save(os.path.join(RAIZ, 'src/main/resources/assets/animales/textures/entity/%s/%s_luz_%d.png' % (i, i, k)))
            mod.SEMILLA[0] = 0
        if hasattr(mod, 'restaurar'):
            mod.restaurar()
        if op.get('hembra'):
            antes = {k: getattr(mod, k) for k in mod.HEMBRA}
            for k, val in mod.HEMBRA.items():
                setattr(mod, k, val)
            raiz = _forma(i, mod)
            repartir(raiz)
            textura(raiz, tam, hash(i) % 1000 + 5).save(os.path.join(
                RAIZ, 'src/main/resources/assets/animales/textures/entity/%s/%s_1.png' % (i, i)))
            for k, val in antes.items():
                setattr(mod, k, val)
        print(i, tam)


if __name__ == '__main__':
    main()
    import movimientos, exportar_animaciones
    for i in sys.argv[1:] or list(movimientos.ANIMALES):
        if i in movimientos.ANIMALES:
            print('animaciones', i, *exportar_animaciones.exportar(i))
    import detalle_hd
    detalle_hd.main()   # al final, todas las texturas nuevas pasan a alta resolución
