"""Prototipo de los andares (las mismas cuentas que Paso.java) para verlos sin abrir el juego.
Uso: python3 tools/gen/pasos.py salida.gif andar|correr|quieto id..."""
import importlib, math, os, sys
AQUI = os.path.dirname(os.path.abspath(__file__))
sys.path[:0] = [AQUI, os.path.join(AQUI, 'animales')]
from math import sin, cos, pi

# largo de pata en pixeles del juego, amplitud al andar, apoyo, rodilla, bote, balanceo, cabeceo, cola, amplitud al correr, ambladura
PASO = {
    'nutria_marina': (3, 0.55, 0.58, 0.6, 0.3, 0.06, 0.06, 0.2, 0.8, 0),
    'dragon_volador': (2.5, 0.48, 0.62, 0.5, 0.18, 0.05, 0.02, 0.06, 0.85, 0),
    'gavial': (3, 0.42, 0.67, 0.4, 0.16, 0.05, 0.02, 0.05, 0.55, 0),
    'basilisco': (4.25, 0.48, 0.62, 0.55, 0.22, 0.05, 0.02, 0.06, 0.95, 0),
    'garza_real': (10.5, 0.4, 0.65, 0.95, 0.3, 0.04, 0.09, 0.05, 0.65, 0),
    'kakapo': (3.5, 0.48, 0.6, 0.6, 0.3, 0.16, 0.07, 0.1, 0.8, 0),
    'aguila_arpia': (4.5, 0.42, 0.62, 0.6, 0.3, 0.12, 0.06, 0.08, 0.7, 0),
    'ave_paraiso': (3.5, 0.44, 0.6, 0.6, 0.35, 0.08, 0.08, 0.06, 0.7, 0),
    'urraca': (3.5, 0.46, 0.6, 0.6, 0.35, 0.07, 0.1, 0.08, 0.75, 0),
    'calao': (3.5, 0.42, 0.62, 0.6, 0.3, 0.1, 0.06, 0.06, 0.65, 0),
    'emu': (12, 0.46, 0.6, 0.95, 0.4, 0.04, 0.09, 0.06, 0.95, 0),
    'zorro_volador': (2.2, 0.4, 0.62, 0.4, 0.25, 0.16, 0.05, 0.08, 0.6, 0),
    'musarana_elefante': (5, 0.5, 0.56, 0.8, 0.35, 0.025, 0.06, 0.14, 0.95, 0),
    'liron': (2.75, 0.54, 0.57, 0.65, 0.35, 0.04, 0.05, 0.12, 0.85, 0),
    'marta': (4.5, 0.5, 0.58, 0.68, 0.32, 0.04, 0.07, 0.18, 0.9, 0),
    'tamandua': (5, 0.4, 0.66, 0.55, 0.32, 0.06, 0.05, 0.13, 0.6, 0),
    'titi_emperador': (3.5, 0.5, 0.57, 0.7, 0.35, 0.04, 0.06, 0.14, 0.9, 0),
    'mono_narigudo': (7, 0.46, 0.6, 0.7, 0.3, 0.05, 0.05, 0.16, 0.8, 0),
    'ciervo_almizclero': (7.5, 0.4, 0.6, 0.8, 0.36, 0.04, 0.09, 0.1, 0.9, 0),
    'dik_dik': (5.5, 0.42, 0.6, 0.8, 0.38, 0.04, 0.09, 0.1, 0.9, 0),
    'kudu': (13, 0.4, 0.62, 0.75, 0.38, 0.03, 0.07, 0.12, 0.8, 0),
    'quetzal': (4, 0.42, 0.6, 0.55, 0.3, 0.08, 0.05, 0.05, 0.65, 0),
    'grulla_coronada': (12.25, 0.42, 0.64, 0.95, 0.35, 0.045, 0.08, 0.06, 0.74, 0),
    'abubilla': (3.5, 0.46, 0.6, 0.6, 0.25, 0.06, 0.12, 0.08, 0.75, 0),
    'lechuza': (4, 0.4, 0.62, 0.55, 0.25, 0.13, 0.03, 0.08, 0.6, 0),
    'babirusa': (7.5, 0.42, 0.61, 0.65, 0.35, 0.04, 0.055, 0.14, 0.76, 0),
    'binturong': (6, 0.42, 0.63, 0.62, 0.28, 0.08, 0.05, 0.14, 0.7, 0),
    'saiga': (10, 0.4, 0.6, 0.75, 0.35, 0.025, 0.07, 0.1, 0.9, 0),
    'fosa': (8, 0.46, 0.61, 0.75, 0.28, 0.05, 0.045, 0.16, 0.9, 0),
    'aye_aye': (6.25, 0.46, 0.59, 0.7, 0.35, 0.06, 0.05, 0.14, 0.82, 0),
    'jerbo': (6.25, 0.46, 0.56, 0.7, 0.4, 0.03, 0.05, 0.1, 0.9, 0),
    'chinchilla': (3.75, 0.48, 0.54, 0.75, 0.5, 0.03, 0.05, 0.1, 0.98, 0),
    'quokka': (6.75, 0.44, 0.55, 0.75, 0.6, 0.03, 0.05, 0.08, 0.92, 0),
    'elefante_marino': (6.5, 0.24, 0.7, 0.3, 0.7, 0.07, 0.05, 0.03, 0.38, 0),
    'cuervo': (5, 0.42, 0.62, 0.6, 0.3, 0.11, 0.09, 0.08, 0.7, 0),
    'gaviota': (4.75, 0.42, 0.62, 0.6, 0.25, 0.12, 0.06, 0.08, 0.7, 0),
    'pajaro_carpintero': (3.25, 0.44, 0.6, 0.55, 0.4, 0.08, 0.08, 0.08, 0.7, 0),
    'correcaminos': (6.5, 0.5, 0.58, 0.85, 0.3, 0.04, 0.1, 0.08, 1.0, 0),
    'secretario': (12.5, 0.42, 0.62, 0.9, 0.35, 0.04, 0.08, 0.06, 0.85, 0),
    'picozapato': (10, 0.36, 0.66, 0.9, 0.3, 0.05, 0.08, 0.06, 0.6, 0),
    'tortuga_caiman': (5, 0.32, 0.72, 0.4, 0.25, 0.05, 0.03, 0.1, 0.42, 0),
    'dragon_barbudo': (3.25, 0.42, 0.66, 0.45, 0.18, 0.06, 0.02, 0.05, 0.62, 0),
    'lagarto_gorguera': (4.5, 0.46, 0.64, 0.5, 0.2, 0.05, 0.02, 0.06, 0.8, 0),
    'tarsio': (4.5, 0.46, 0.58, 0.7, 0.5, 0.05, 0.05, 0.12, 0.8, 0),
    'orix': (12.5, 0.38, 0.62, 0.8, 0.35, 0.025, 0.06, 0.1, 0.8, 0),
    'gineta': (5.5, 0.46, 0.6, 0.75, 0.25, 0.045, 0.045, 0.14, 0.88, 0),
    'manul': (5, 0.44, 0.61, 0.65, 0.28, 0.07, 0.045, 0.1, 0.78, 0),
    'gloton': (5.5, 0.46, 0.61, 0.62, 0.35, 0.08, 0.05, 0.12, 0.74, 0),
    'facoquero': (7.5, 0.46, 0.6, 0.7, 0.4, 0.035, 0.06, 0.12, 0.82, 0),
    'buey_almizclero': (8, 0.34, 0.67, 0.55, 0.4, 0.05, 0.05, 0.1, 0.62, 0),
    'erizo': (3.5, 0.5, 0.58, 0.6, 0.25, 0.07, 0.05, 0.05, 0.8, 0),
    'murcielago_herradura': (1.5, 0.4, 0.62, 0.4, 0.25, 0.18, 0.05, 0.08, 0.6, 0),
    'murcielago_vampiro': (1.5, 0.4, 0.62, 0.4, 0.25, 0.18, 0.05, 0.08, 0.6, 0),
    'murcielago_pescador': (1.5, 0.4, 0.62, 0.4, 0.25, 0.18, 0.05, 0.08, 0.6, 0),
    'murcielago_orejudo': (1.5, 0.4, 0.62, 0.4, 0.25, 0.18, 0.05, 0.08, 0.6, 0),
    'guacharo': (2.75, 0.42, 0.62, 0.55, 0.25, 0.12, 0.05, 0.08, 0.6, 0),
    'salangana': (1.75, 0.4, 0.62, 0.5, 0.2, 0.12, 0.04, 0.08, 0.6, 0),
    'martin_pescador': (1.75, 0.42, 0.6, 0.5, 0.25, 0.12, 0.04, 0.1, 0.6, 0),
    'colibri': (1.5, 0.4, 0.6, 0.5, 0.2, 0.08, 0.04, 0.06, 0.6, 0),
    'frailecillo': (2.75, 0.42, 0.6, 0.55, 0.3, 0.16, 0.04, 0.12, 0.6, 0),
    'buho': (2.5, 0.4, 0.62, 0.5, 0.25, 0.14, 0.03, 0.08, 0.6, 0),
    'tucan': (3, 0.46, 0.6, 0.6, 0.4, 0.08, 0.06, 0.08, 0.7, 0),
    'condor': (5.25, 0.42, 0.62, 0.6, 0.3, 0.12, 0.07, 0.08, 0.7, 0),
    'aguila': (4.5, 0.42, 0.62, 0.6, 0.3, 0.12, 0.06, 0.08, 0.7, 0),
    'pelicano': (4.25, 0.4, 0.63, 0.6, 0.3, 0.12, 0.06, 0.1, 0.6, 0),
    'ciguena': (11.25, 0.42, 0.64, 0.95, 0.35, 0.045, 0.07, 0.06, 0.72, 0),
    'cisne': (3.5, 0.38, 0.64, 0.6, 0.25, 0.12, 0.06, 0.12, 0.6, 0),
    'pinguino_macaroni': (2.25, 0.4, 0.6, 0.5, 0.3, 0.18, 0.04, 0.12, 0.6, 0),
    'pinguino': (2.75, 0.36, 0.62, 0.5, 0.25, 0.17, 0.03, 0.12, 0.5, 0),
    'pavo_real': (7, 0.44, 0.6, 0.85, 0.25, 0.05, 0.13, 0.07, 0.8, 0),
    'casuario': (11, 0.44, 0.62, 0.85, 0.4, 0.05, 0.09, 0.06, 0.9, 0),
    'kiwi': (3.75, 0.5, 0.6, 0.7, 0.25, 0.12, 0.08, 0.05, 0.85, 0),
    'avestruz': (13, 0.46, 0.6, 0.9, 0.5, 0.045, 0.07, 0.06, 0.95, 0),
    'flamenco': (12, 0.42, 0.64, 0.95, 0.35, 0.05, 0.07, 0.06, 0.72, 0),
    'morsa': (7, 0.26, 0.7, 0.35, 0.5, 0.07, 0.04, 0.03, 0.4, 0),
    'leon_marino': (6.5, 0.32, 0.66, 0.4, 0.45, 0.09, 0.06, 0.05, 0.5, 0),
    'foca': (2.5, 0.4, 0.6, 0.4, 0.2, 0.05, 0.04, 0.02, 0.5, 0),
    'musarana_cueva': (2.5, 0.55, 0.55, 0.7, 0.16, 0.05, 0.05, 0.16, 0.9, 0),
    'rana_cueva': (3.5, 0.46, 0.56, 0.6, 0.5, 0.04, 0.04, 0, 0.9, 0),
    'sapo_partero': (3.25, 0.42, 0.6, 0.6, 0.35, 0.05, 0.04, 0, 0.8, 0),
    'olm': (2.25, 0.42, 0.68, 0.45, 0.1, 0.04, 0.02, 0.05, 0.55, 0),
    'salamandra_cueva': (2.75, 0.46, 0.64, 0.5, 0.14, 0.05, 0.02, 0.06, 0.65, 0),
    'salamandra_china': (2.75, 0.4, 0.7, 0.4, 0.12, 0.05, 0.02, 0.05, 0.5, 0),
    'geco_cueva': (4, 0.46, 0.6, 0.55, 0.18, 0.04, 0.02, 0.06, 0.75, 0),
    'geco_tokay': (3.5, 0.5, 0.6, 0.5, 0.15, 0.04, 0.02, 0.06, 0.8, 0),
    'geco_leopardo': (3.75, 0.44, 0.62, 0.55, 0.18, 0.05, 0.02, 0.05, 0.7, 0),
    'chuckwalla': (3.5, 0.42, 0.66, 0.45, 0.18, 0.06, 0.02, 0.05, 0.6, 0),
    'monstruo_gila': (3.25, 0.4, 0.68, 0.45, 0.18, 0.07, 0.02, 0.05, 0.55, 0),
    'varano_roca': (4.25, 0.5, 0.6, 0.55, 0.18, 0.04, 0.02, 0.06, 0.75, 0),
    'iguana_marina': (4, 0.44, 0.64, 0.5, 0.18, 0.05, 0.02, 0.06, 0.62, 0),
    'camaleon': (5.75, 0.36, 0.7, 0.55, 0.15, 0.06, 0.02, 0, 0.5, 0),
    'cocodrilo': (3.5, 0.44, 0.66, 0.45, 0.18, 0.05, 0.02, 0.05, 0.6, 0),
    'komodo': (4.25, 0.46, 0.62, 0.5, 0.2, 0.05, 0.02, 0.06, 0.62, 0),
    'tortuga_gigante': (7, 0.26, 0.74, 0.4, 0.25, 0.05, 0.04, 0.1, 0.36, 0),
    'topo_nariz_estrellada': (3, 0.46, 0.62, 0.5, 0.18, 0.09, 0.04, 0.12, 0.7, 0),
    'rata_topo_desnuda': (2.6, 0.46, 0.62, 0.5, 0.15, 0.08, 0.04, 0.12, 0.7, 0),
    'rata_monte': (3, 0.55, 0.55, 0.7, 0.2, 0.04, 0.04, 0.18, 0.9, 0),
    'cerdo_hormiguero': (8.5, 0.38, 0.63, 0.6, 0.35, 0.04, 0.06, 0.12, 0.72, 0),
    'ornitorrinco': (3.2, 0.44, 0.66, 0.5, 0.2, 0.1, 0.04, 0.16, 0.65, 0),
    'equidna': (3.6, 0.44, 0.66, 0.5, 0.22, 0.1, 0.05, 0, 0.6, 0),
    'puercoespin': (5, 0.42, 0.66, 0.5, 0.25, 0.08, 0.05, 0.1, 0.65, 0),
    'pangolin': (5, 0.44, 0.64, 0.6, 0.25, 0.08, 0.05, 0.14, 0.68, 0),
    'oso_hormiguero': (9, 0.36, 0.66, 0.55, 0.35, 0.05, 0.05, 0.12, 0.62, 0),
    'perezoso': (8, 0.34, 0.74, 0.45, 0.2, 0.09, 0.05, 0, 0.4, 0),
    'leon': (10, .40, .64, .75, .35, .045, .05, .16, .72, 0), 'tigre': (11, .42, .64, .80, .30, .055, .045, .16, .78, 0),
    'leopardo_nieves': (8, .46, .62, .85, .28, .055, .045, .18, .85, 0), 'lobo_iberico': (8.5, .44, .56, .85, .35, .03, .05, .14, .85, 0),
    'oso_pardo': (12.5, .36, .66, .60, .45, .075, .07, 0, .62, 0), 'ciervo': (12, .38, .60, .75, .35, .02, .07, .05, .85, 0),
    'elefante': (21, .30, .70, .50, .45, .04, .05, .15, .42, 0), 'jirafa': (24, .30, .64, .70, .55, .025, .07, .2, .50, 1),
    'cebra': (13, .38, .60, .75, .40, .025, .08, .15, .80, 0), 'panda_rojo': (6, .50, .60, .70, .25, .07, .05, .2, .75, 0),
    'guepardo': (9.5, .46, .60, .85, .28, .04, .045, .16, .98, 0), 'jaguar': (10.5, .40, .65, .75, .32, .06, .05, .16, .76, 0),
    'lince': (11, .42, .62, .85, .30, .045, .045, .10, .84, 0), 'oso_polar': (10, .36, .66, .60, .45, .075, .07, 0, .62, 0),
    'lobo_artico': (8, .44, .56, .85, .35, .03, .05, .14, .85, 0), 'reno': (10, .40, .60, .75, .35, .025, .07, .05, .80, 0),
    'alce': (17, .36, .62, .85, .50, .025, .07, .05, .62, 0), 'rinoceronte': (8, .36, .68, .55, .45, .05, .06, .15, .62, 0),
    'hipopotamo': (7, .36, .68, .55, .40, .055, .05, .12, .58, 0), 'mapache': (6, .48, .60, .70, .28, .075, .05, .18, .72, 0),
    'jabali': (6.5, .44, .60, .65, .40, .04, .06, .15, .75, 0), 'bisonte': (10, .36, .66, .60, .50, .045, .07, .12, .66, 0),
    'hiena': (10, .42, .60, .80, .38, .05, .06, .12, .80, 0), 'leopardo': (9.5, .42, .64, .80, .30, .055, .045, .17, .82, 0),
    'puma': (8.5, .44, .63, .80, .30, .05, .045, .16, .84, 0), 'oso_negro': (8.5, .38, .65, .60, .45, .075, .07, 0, .64, 0),
    'capibara': (6, .40, .64, .60, .35, .045, .05, 0, .62, 0), 'castor': (4, .46, .62, .60, .30, .08, .05, .14, .62, 0),
    'nutria': (3, .55, .58, .60, .30, .06, .06, .20, .80, 0), 'koala': (8, .38, .66, .60, .40, .08, .05, 0, .60, 0),
    'tejon': (3.5, 0.48, 0.62, 0.6, 0.3, 0.09, 0.05, 0.14, 0.66, 0),
    'lobo_crin': (12, 0.4, 0.58, 0.85, 0.35, 0.03, 0.05, 0.14, 0.8, 0),
    'nu': (11, 0.38, 0.62, 0.72, 0.42, 0.03, 0.09, 0.14, 0.8, 0),
    'bufalo': (10, 0.34, 0.67, 0.58, 0.48, 0.045, 0.06, 0.12, 0.62, 0),
    'gacela': (11, 0.4, 0.58, 0.8, 0.35, 0.02, 0.06, 0.1, 0.9, 0),
    'tapir': (8, 0.38, 0.65, 0.6, 0.4, 0.05, 0.05, 0.08, 0.64, 0),
    'okapi': (12, 0.36, 0.63, 0.72, 0.42, 0.03, 0.07, 0.14, 0.66, 1),
    'mofeta': (2.5, 0.5, 0.62, 0.6, 0.28, 0.09, 0.05, 0.12, 0.64, 0),
    'suricata': (3, 0.52, 0.58, 0.65, 0.32, 0.05, 0.06, 0.14, 0.86, 0),
    'gorila': (10, 0.34, 0.64, 0.45, 0.42, 0.06, 0.05, 0, 0.56, 0),
    'orangutan': (10, 0.34, 0.65, 0.45, 0.42, 0.07, 0.05, 0, 0.55, 0),
    'chimpance': (9, 0.38, 0.62, 0.45, 0.42, 0.06, 0.05, 0, 0.66, 0),
    'gibon': (8, 0.42, 0.6, 0.45, 0.4, 0.07, 0.05, 0, 0.72, 0),
    'mandril': (10, 0.42, 0.62, 0.7, 0.32, 0.045, 0.05, 0.12, 0.76, 0),
    'lemur': (6, 0.48, 0.58, 0.72, 0.3, 0.05, 0.05, 0.16, 0.84, 0),
    'cabra_montes': (10, 0.4, 0.6, 0.72, 0.36, 0.025, 0.06, 0.1, 0.8, 0),
    'yak': (8, 0.34, 0.67, 0.55, 0.45, 0.05, 0.06, 0.12, 0.6, 0),
    'caracal': (9.5, 0.43, 0.62, 0.8, 0.28, 0.05, 0.045, 0.14, 0.86, 0),
    'serval': (12, 0.42, 0.61, 0.85, 0.28, 0.04, 0.045, 0.14, 0.9, 0),
    'fenec': (6, 0.5, 0.56, 0.8, 0.3, 0.03, 0.05, 0.16, 0.88, 0),
    'perro_salvaje': (11.5, 0.42, 0.57, 0.82, 0.34, 0.03, 0.05, 0.14, 0.9, 0),
    'coati': (6.5, 0.48, 0.6, 0.7, 0.28, 0.06, 0.05, 0.14, 0.74, 0),
    'huron': (3, 0.56, 0.58, 0.6, 0.3, 0.06, 0.06, 0.18, 0.8, 0),
    'tejon_miel': (4.5, 0.48, 0.61, 0.62, 0.3, 0.08, 0.05, 0.12, 0.68, 0),
    'demonio_tasmania': (5, 0.48, 0.6, 0.65, 0.34, 0.08, 0.06, 0.12, 0.72, 0),
    'wombat': (5.5, 0.42, 0.64, 0.58, 0.34, 0.07, 0.05, 0, 0.62, 0),
    'marmota': (4.25, 0.48, 0.61, 0.6, 0.3, 0.08, 0.05, 0.12, 0.68, 0),
    'liebre_artica': (6.5, 0.46, 0.54, 0.8, 0.55, 0.02, 0.05, 0, 0.98, 0),
    'ardilla': (3.5, 0.54, 0.55, 0.72, 0.4, 0.03, 0.05, 0.12, 0.92, 0),
    'numbat': (5, 0.5, 0.59, 0.7, 0.28, 0.05, 0.05, 0.14, 0.78, 0)}
LARGA = ('dragon_volador', 'gavial', 'basilisco', 'garza_real', 'kakapo', 'aguila_arpia', 'ave_paraiso', 'urraca', 'calao', 'emu', 'zorro_volador', 'musarana_elefante', 'liron', 'marta', 'tamandua', 'titi_emperador', 'mono_narigudo', 'quetzal', 'grulla_coronada', 'abubilla', 'lechuza', 'binturong', 'fosa', 'aye_aye', 'jerbo', 'chinchilla', 'quokka', 'elefante_marino', 'cuervo', 'gaviota', 'pajaro_carpintero', 'correcaminos', 'secretario', 'picozapato', 'tortuga_caiman', 'dragon_barbudo', 'lagarto_gorguera', 'tarsio', 'gineta', 'manul', 'gloton', 'erizo', 'murcielago_herradura', 'murcielago_vampiro', 'murcielago_pescador', 'murcielago_orejudo', 'guacharo', 'salangana', 'martin_pescador', 'colibri', 'frailecillo', 'buho', 'tucan', 'condor', 'aguila', 'pelicano', 'ciguena', 'cisne', 'pinguino_macaroni', 'pinguino', 'pavo_real', 'casuario', 'kiwi', 'avestruz', 'flamenco', 'morsa', 'leon_marino', 'foca', 'musarana_cueva', 'olm', 'salamandra_cueva', 'salamandra_china', 'geco_cueva', 'geco_tokay', 'geco_leopardo', 'chuckwalla', 'monstruo_gila', 'varano_roca', 'iguana_marina', 'camaleon', 'cocodrilo', 'komodo', 'topo_nariz_estrellada', 'rata_topo_desnuda', 'rata_monte', 'cerdo_hormiguero', 'ornitorrinco', 'puercoespin', 'pangolin', 'oso_hormiguero', 'leon', 'panda_rojo', 'guepardo', 'jaguar', 'lince', 'hipopotamo', 'mapache', 'leopardo', 'castor', 'nutria', 'tejon', 'mofeta', 'suricata', 'mandril', 'lemur', 'caracal', 'serval', 'fenec', 'coati', 'huron', 'tejon_miel', 'demonio_tasmania', 'marmota', 'liebre_artica', 'ardilla', 'numbat', 'wombat')
ORDEN = ('left_hind_leg', 'left_front_leg', 'right_hind_leg', 'right_front_leg')
ANDAR, AMBLAR, GALOPE = (0, .25, .5, .75), (0, .10, .5, .60), (0, .45, .12, .57)


def pierna(f, d):
    f %= 1.0
    if f < d:
        u = f / d
        return (-1 + 2 * u) * .75 - cos(pi * u) * .25, 0, 0
    u = (f - d) / (1 - d)
    return cos(pi * u), sin(pi * u), sin(pi * u ** .75)


def suave(x):
    x = max(0, min(1, x)); return x * x * (3 - 2 * x)


def ritmo(p):
    return .8 * p[2] * 25 / (2 * p[1] * p[0])


def postura(p, partes, fase, vel, i_=''):
    """fase en ciclos. Devuelve {pieza: [dx, dy, dz, rx, ry, rz]}."""
    L, A, d, rod, bote, bal, cab, cola, Ag, amb = p
    m = {}
    def s(n, i, v):
        m.setdefault(n, [0] * 6)[i] += v
    k = suave(vel / .28); g = suave((vel - .62) / .28); w = 1 - g
    amp = (A * w + Ag * g) * k; duty = d * w + .42 * g
    f = 2 * pi * fase
    if 'right_front_leg' not in partes:
        return postura_ave(p, partes, fase, k, g, w, amp, duty, f)
    y = (cos(2 * f + .6) * bote * w - cos(f + .3) * bote * 3 * g) * k
    pitch = (-sin(f + .3) * .30 * Ag * .55 * g + sin(2 * f) * .012 * w) * k
    s('body', 1, y); s('body', 3, pitch)
    s('body', 5, sin(f + .9) * bal * w * k); s('body', 4, cos(f + .9) * bal * .6 * w * k)
    delante = 'neck' if 'neck' in partes and partes['neck'][1] is None else 'head'
    if delante in partes and partes[delante][1] is None:
        dy, dz = (partes[delante][0][i] - partes['body'][0][i] for i in (1, 2))
        s(delante, 1, y + dy * (cos(pitch) - 1) - dz * sin(pitch)); s(delante, 2, dy * sin(pitch) + dz * (cos(pitch) - 1))
        s(delante, 0, -dy * sin(m['body'][5]) * .5)
    s(delante, 3, (sin(2 * f - .9) * cab * w + sin(f - .5) * cab * 1.6 * g) * k)
    if delante == 'neck':
        s('head', 3, -(sin(2 * f - 1.2) * cab * .8 * w + sin(f - .8) * cab * 1.2 * g) * k)
    s('head', 5, -m['body'][5] * .5)
    off = [((AMBLAR if amb else ANDAR)[i]) * w + GALOPE[i] * g for i in range(4)]
    for i, n in enumerate(ORDEN):
        a, sube, dobla = pierna(fase - off[i], duty)
        tras = 'hind' in n
        s(n, 3, a * amp + (.10 if tras else -.06) * g * k)
        s(n, 1, -sube * (.35 + .9 * g) * k + y * .35)
        dz = partes[n][0][2] - partes['body'][0][2]
        s(n, 1, -dz * sin(pitch) * .7)
        rodilla = dobla * rod * (.85 + .55 * g) * k
        s(n + '/shin', 3, rodilla)
        s(n + '/foot', 3, -(m[n][3] + rodilla) * (.9 - .75 * sube) + .25 * sube * k)      # el pie apoya plano y cuelga al avanzar
    t = sin(f - .8) * cola * (1 - .5 * g) * k
    s('tail', 4, t); s('tail', 3, (sin(2 * f - 1) * .05 * w + (.38 + sin(f - 1) * .10) * g) * k)
    for j, n in enumerate(('tail_mid', 'tail_tip')):
        lado = sin(f - 1.6 - .8 * j) * cola * 1.3 * (1 - .4 * g) * k
        s(n, 4 if i_ in LARGA else 5, lado if i_ in LARGA else -lado); s(n, 3, sin(2 * f - 2 - j) * .06 * k)
    e = sin(2 * f + .4) * .07 * k
    s('right_ear', 5, e); s('left_ear', 5, -e)
    return m


def postura_ave(p, partes, fase, k, g, w, amp, duty, f):
    """Dos patas: lo mismo que Paso.moverAve."""
    L, A, d, rod, bote, bal, cab, cola, Ag, amb = p
    m = {}
    def s(n, i, v):
        m.setdefault(n, [0] * 6)[i] += v
    y = cos(2 * f + .6) * bote * (1 + .8 * g) * k; roll = sin(f + .9) * bal * (1 - .6 * g) * k
    s('body', 1, y); s('body', 5, roll); s('body', 4, cos(f + .9) * bal * .6 * k)
    suelta = 'neck' if 'neck' in partes else 'head'
    s(suelta, 1, y); s(suelta, 0, -(partes[suelta][0][1] - partes['body'][0][1]) * sin(roll))
    c = sin(2 * f - .9) * cab * k
    if suelta == 'neck':
        s('neck', 3, c + .1 * g * k); s('head', 3, -c * .9 - .1 * g * k)
    else:
        s('head', 3, c); s('head', 5, -roll * .6)
    for i, n in enumerate(('right_hind_leg', 'left_hind_leg')):
        a, sube, dobla = pierna(fase - .5 * i, duty)
        muslo = a * amp - dobla * .25 * rod * k; r = dobla * rod * (.9 + .5 * g) * k
        s(n, 3, muslo); s(n, 1, -sube * (.35 + .7 * g) * k + y * .35); s(n + '/shin', 3, r)
        s(n + '/foot', 3, -(muslo + r) * (.9 - .6 * sube) + .45 * sube * k)
    s('tail', 4, sin(f - .8) * cola * k); s('tail', 3, sin(2 * f - 1) * .05 * k)
    al = (.04 + .05 * sin(2 * f - .4)) * (1 + 2 * g) * k
    s('right_wing', 5, al); s('left_wing', 5, -al)
    return m


def partes_de(r):
    out = {}
    def rec(p, padre):
        out[p.nombre] = (p.pivote, padre)
        for h in p.hijos:
            rec(h, p.nombre)
    for h in r.hijos:
        rec(h, None)
    return out


def mover(r, m):
    def rec(p, padre):
        v = m.get(padre + '/' + p.nombre) if p.nombre in ('shin', 'foot') else m.get(p.nombre)
        if v:
            p.pivote = tuple(a + b for a, b in zip(p.pivote, v[:3])); p.rot = tuple(a + b for a, b in zip(p.rot, v[3:]))
        for h in p.hijos:
            rec(h, padre if p.nombre == 'shin' else p.nombre)
    rec(r, '')


def cuadros(a):
    i, modo, W, N = a
    import modelo, escultor
    mod = importlib.import_module(i); mod.SEMILLA[0] = 0
    vel = {'andar': .4, 'correr': 1.0}[modo]
    out = []; tex = tam = caja = None
    for n in range(N):
        r = mod.modelo(); t = modelo.repartir(r)
        tex = tex or escultor.textura(r, t)
        mover(r, postura(PASO[i], partes_de(r), n / float(N), vel, i))
        q0 = escultor.quads(r, ('tongue',))
        import numpy as np
        if caja is None:
            pts = np.array([p for q, _ in q0 for p in q]); c = (pts.max(0) + pts.min(0)) / 2; rad = np.linalg.norm(pts - c, axis=1).max() * 1.08
            caja = c, rad
        c, rad = caja                    # camara fija: dos puntos invisibles marcan siempre el mismo encuadre
        ancla = [c + rad * np.array(v) for v in ((1, 0, 0), (-1, 0, 0), (0, 1, 0), (0, -1, 0))]
        q0 = q0 + [([c + rad * np.array(v)] * 4, (0, 0, 0, 0)) for v in ((1, 0, 0), (-1, 0, 0), (0, 1, 0), (0, -1, 0))]
        modelo._quads = lambda ra, oc=(), q0=q0: q0
        out.append(modelo.render(r, tex, math.radians(-68), math.radians(8), tam=(W, W)))
    return out


if __name__ == '__main__':
    import multiprocessing as mp
    from PIL import Image, ImageDraw
    sal, modo, ids = sys.argv[1], sys.argv[2], sys.argv[3:]
    N, W = (8, 230) if sal.endswith('.png') else (16, 300)
    with mp.Pool(2) as p:
        todo = p.map(cuadros, [(i, modo, W, N) for i in ids], chunksize=1)
    if sal.endswith('.png'):
        S = Image.new('RGB', (W * N, W * len(ids)))
        for y, fs in enumerate(todo):
            for x, im in enumerate(fs):
                S.paste(im, (x * W, y * W))
        S.save(sal)
    else:
        c = min(4, len(ids)); fr = []
        for n in range(N):
            S = Image.new('RGB', (W * c, W * ((len(ids) + c - 1) // c)))
            for k, fs in enumerate(todo):
                S.paste(fs[n], (k % c * W, k // c * W))
            fr.append(S.quantize(128))
        fr[0].save(sal, save_all=True, append_images=fr[1:], duration=50 if modo == 'andar' else 35, loop=0)
