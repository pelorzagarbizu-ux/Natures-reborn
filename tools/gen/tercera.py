"""Tercera tanda: datos de los 10 animales nuevos y de los 40 peces (nombres, huevos, botín, objetos, iconos,
recetas y etiquetas). datos.py lo mezcla con lo anterior al importarse."""
from peces_base import PECES

ANIMALES = {
    'lince': ('Lince ibérico', 'Iberian Lynx', 'b88a52', '17110c', [('piel_lince', 0, 1, 1)]),
    'reno': ('Reno', 'Reindeer', '7a6550', 'e8e2d4', [('carne_reno', 1, 3, 1), ('asta_reno', 0, 1, 0)]),
    'hiena': ('Hiena manchada', 'Spotted Hyena', 'b39d78', '4a3a2a', [('piel_hiena', 0, 1, 1), ('minecraft:bone', 0, 2, 1)]),
    'pavo_real': ('Pavo real', 'Peafowl', '1a4fb0', '3a7a3a', [('pluma_pavo_real', 0, 2, 1)]),
    'buho': ('Búho real', 'Eagle-Owl', '8a5e36', 'f08a14', [('pluma_buho', 0, 2, 1)]),
    'oso_hormiguero': ('Oso hormiguero', 'Giant Anteater', '8a8070', '1c1814', [('garra_oso_hormiguero', 0, 1, 1)]),
    'oso_polar': ('Oso polar', 'Polar Bear', 'f2eee2', '141210', [('piel_oso_polar', 0, 1, 1), ('minecraft:salmon', 0, 2, 1)]),
    'jaguar': ('Jaguar', 'Jaguar', 'd8992e', '16100a', [('piel_jaguar', 0, 1, 1)]),
    'avestruz': ('Avestruz', 'Ostrich', '1a1818', 'f2efe8', [('pluma_avestruz', 0, 2, 1), ('carne_avestruz', 1, 2, 1)]),
    'manta_raya': ('Manta raya', 'Manta Ray', '1e2430', 'eef0f0', [('minecraft:prismarine_crystals', 0, 1, 0)]),
}

# Peces que se comen (dan su pescado crudo al morir o al pescarlos). Valor: (nutrición, saturación) crudo.
COMESTIBLES = {
    'atun': (3, 0.3), 'sardina': (1, 0.1), 'caballa': (2, 0.2), 'pez_espada': (3, 0.3), 'mero': (3, 0.3),
    'trucha': (2, 0.2), 'carpa': (2, 0.2), 'lucio': (2, 0.2), 'perca': (2, 0.2), 'siluro': (3, 0.3), 'pirana': (1, 0.1),
    'anchoa': (1, 0.1), 'lubina': (2, 0.2), 'dorada': (2, 0.2), 'merluza': (2, 0.2), 'rape': (3, 0.3),
    'lenguado': (2, 0.2), 'besugo': (2, 0.2), 'salmonete': (1, 0.1), 'barracuda': (2, 0.2), 'anguila': (2, 0.2),
    'esturion': (3, 0.3), 'tilapia': (2, 0.2), 'arenque': (1, 0.1), 'rodaballo': (2, 0.2), 'lampuga': (2, 0.2),
    'pez_volador': (1, 0.1), 'pez_ciego': (1, 0.1), 'gamba_ciega': (1, 0.1),
}

# Nombres en inglés de los peces
PECES_EN = {
    'atun': 'Tuna', 'sardina': 'Sardine', 'caballa': 'Mackerel', 'pez_espada': 'Swordfish', 'pez_luna': 'Ocean Sunfish',
    'pez_leon': 'Lionfish', 'pez_payaso': 'Clownfish', 'mero': 'Grouper', 'trucha': 'Trout', 'carpa': 'Carp',
    'lucio': 'Pike', 'perca': 'Perch', 'siluro': 'Wels Catfish', 'pirana': 'Piranha', 'anchoa': 'Anchovy',
    'lubina': 'Sea Bass', 'dorada': 'Gilt-head Bream', 'merluza': 'Hake', 'rape': 'Monkfish', 'lenguado': 'Sole',
    'besugo': 'Red Sea Bream', 'salmonete': 'Red Mullet', 'pez_cirujano': 'Blue Tang', 'pez_angel': 'Angelfish',
    'pez_loro': 'Parrotfish', 'barracuda': 'Barracuda', 'anguila': 'Eel', 'esturion': 'Sturgeon', 'tilapia': 'Tilapia',
    'carpin': 'Goldfish', 'koi': 'Koi', 'betta': 'Betta', 'guppy': 'Guppy', 'tetra_neon': 'Neon Tetra',
    'pez_mariposa': 'Butterflyfish', 'pez_volador': 'Flying Fish', 'arenque': 'Herring', 'rodaballo': 'Turbot',
    'pez_napoleon': 'Napoleon Wrasse', 'lampuga': 'Mahi-mahi', 'pez_ciego': 'Blind Cave Fish', 'gamba_ciega': 'Blind Cave Shrimp',
}
assert set(PECES_EN) == set(PECES), set(PECES) ^ set(PECES_EN)

# Largo real (para presas y pesca); la anchoa es pequeña aunque su modelo sea alargado.
LARGO_REAL = {i: (5 if i == 'anchoa' else PECES[i][1][2]) for i in PECES}

for _i, (_n, (_w, _h, _l), _f, _dor, _fla, _vie, _ale, _pat, _ext) in PECES.items():
    _b = [('pescado_' + _i, 1, 1, 0)] if _i in COMESTIBLES else [('minecraft:bone_meal', 0, 1, 0)]
    ANIMALES[_i] = (_n, PECES_EN[_i], _fla, _dor, _b)

OBJETOS = {
    'piel_lince': ('Piel de lince', 'Lynx Pelt', 'piel', ('b88a52', '17110c', 'f2ebdc'), None),
    'carne_reno': ('Carne de reno', 'Raw Reindeer Meat', 'carne', ('a3403c', 'efd2c2'), (4, 0.35)),
    'carne_reno_cocinada': ('Filete de reno', 'Reindeer Steak', 'carne', ('7c3e26', 'd0a070'), (8, 0.8)),
    'asta_reno': ('Asta de reno', 'Reindeer Antler', 'asta', ('d8c9a8', 'a8966e'), None),
    'piel_hiena': ('Piel de hiena', 'Hyena Pelt', 'piel', ('b39d78', '4a3a2a', 'd4c6a6'), None),
    'pluma_pavo_real': ('Pluma de pavo real', 'Peacock Feather', 'pluma', ('3a7a3a', '1a4fb0'), None),
    'pluma_buho': ('Pluma de búho', 'Owl Feather', 'pluma', ('8a5e36', 'd8aa6c'), None),
    'garra_oso_hormiguero': ('Garra de oso hormiguero', 'Anteater Claw', 'colmillo', ('3a342c', '6a5e4e'), None),
    'piel_oso_polar': ('Piel de oso polar', 'Polar Bear Pelt', 'piel', ('f2eee2', 'd8cba6', 'ffffff'), None),
    'piel_jaguar': ('Piel de jaguar', 'Jaguar Pelt', 'piel', ('d8992e', '16100a', 'f4ecdc'), None),
    'pluma_avestruz': ('Pluma de avestruz', 'Ostrich Plume', 'pluma', ('f2efe8', '1a1818'), None),
    'carne_avestruz': ('Carne de avestruz', 'Raw Ostrich Meat', 'carne', ('9a3438', 'efc8c0'), (3, 0.3)),
    'carne_avestruz_cocinada': ('Filete de avestruz', 'Ostrich Steak', 'carne', ('76382a', 'd0a070'), (7, 0.75)),
    'huevo_avestruz': ('Huevo de avestruz', 'Ostrich Egg', 'huevo', ('f0e8d4', 'd8ccb0'), None),
    'tortilla_avestruz': ('Tortilla gigante', 'Giant Omelette', 'tortilla', ('f0c84a', 'c89a2a'), (10, 0.9)),
    'pescado_asado': ('Pescado asado', 'Grilled Fish', 'pez', ('b0702e', 'e8b870', 'd8c8a8'), (5, 0.6)),
}
for _i, (_nut, _sat) in COMESTIBLES.items():
    _n, _d, _f, _dor, _fla, _vie, _ale, _pat, _ext = PECES[_i]
    OBJETOS['pescado_' + _i] = (_n, 'Raw ' + PECES_EN[_i], 'pez', (_fla, _ale, _vie), (_nut, _sat))
for _i in PECES:
    _n = PECES[_i][0]
    OBJETOS['cubo_' + _i] = ('Cubo con %s' % _n.lower(),
                             'Bucket of ' + PECES_EN[_i], 'cubo', (PECES[_i][4], PECES[_i][7], PECES[_i][3]), None)

# arreglo de nombres en español (género)
_FEM = {'sardina', 'caballa', 'perca', 'pirana', 'anchoa', 'lubina', 'dorada', 'merluza', 'carpa', 'trucha', 'anguila',
        'tilapia', 'barracuda', 'lampuga', 'gamba_ciega'}
for _i in COMESTIBLES:
    _n = PECES[_i][0]
    o = OBJETOS['pescado_' + _i]
    OBJETOS['pescado_' + _i] = (('%s cruda' if _i in _FEM else '%s crudo') % _n,) + o[1:]


# ---- iconos v3 ----
def iconos_extra(P, OBJ, _n):
    P['pez'] = _n([
        "................",
        "................",
        "................",
        "......22........",
        ".....2222.......",
        "....1111111...22",
        "...1h1111111.222",
        "..1h111111111222",
        ".1k111111111122.",
        ".11113333331122.",
        "..1333333333.222",
        "...33333333..222",
        ".....2233.....22",
        "......22........",
        "................",
        "................",
    ])
    P['cubo'] = _n([
        "................",
        "....11111111....",
        "...1h1111111s...",
        "..1h22222222s1..",
        "..1h223322222s..",
        "..1h233333222s..",
        "..1h23k33332Ss..",
        "...1h3333322s1..",
        "...1h2333222s...",
        "...1h2222222s...",
        "....1h22222s1...",
        "....1h11111s....",
        ".....1hhh1s.....",
        "......1111......",
        "................",
        "................",
    ])
    P['huevo'] = _n([
        "................",
        "................",
        "......1111......",
        ".....1h1111.....",
        "....1h111111....",
        "....1h111111....",
        "...1h11111111...",
        "...1h11111111...",
        "...1111111111...",
        "...111111111s...",
        "...11111111ss...",
        "....111111ss....",
        "....1111sss.....",
        ".....11sss......",
        "................",
        "................",
    ])
    P['tortilla'] = _n([
        "................",
        "................",
        "................",
        "................",
        "....22222222....",
        "..221111111122..",
        ".21h1111111h112.",
        ".2111h1111111s2.",
        ".21111111h111s2.",
        "..2111111111s2..",
        "...2222222222...",
        "...3333333333...",
        "....33333333....",
        "................",
        "................",
        "................",
    ])
    dec = {'rayas_v': 'rayas', 'leon': 'rayas', 'payaso': 'cebra', 'perca': 'rayas', 'manchas': 'manchas',
           'manchas_claras': 'manchas', 'puntos': 'manchas', 'puntos_azules': 'manchas', 'koi': 'manchas',
           'escamas': 'escamas', 'trucha': 'manchas', 'placas': 'placas', 'tuberculos': 'manchas', 'napoleon': 'manchas',
           'cirujano': 'placas', 'ondas': 'rayas', 'rayas_tenues': 'rayas'}
    for i, (n, d, f, dor, fla, vie, ale, pat, ext) in PECES.items():
        decor = [(dec[pat], {'payaso': 'f4f4f0', 'koi': 'e04a1a'}.get(pat, dor), 0)] if pat in dec else []
        if i in COMESTIBLES:
            OBJ['pescado_' + i] = ('pez', (fla, ale, vie), decor)
        OBJ['cubo_' + i] = ('cubo', ('b8bcc0', '3a6ad0', fla), [(t, c, 2) for t, c, _ in decor])
    OBJ['pescado_asado'] = ('pez', ('b0702e', '8a5020', 'e8b870'), [('parrilla', '5a3010', 0)])
    OBJ['huevo_avestruz'] = ('huevo', ('f0e8d4',), [('manchas', 'd8ccb0', 0)])
    OBJ['tortilla_avestruz'] = ('tortilla', ('f0c84a', 'c8a060', '8a8a90'), [])
    OBJ['piel_lince'] = ('piel', ('bc8e56',), [('manchas', '17110c', 0)])
    OBJ['carne_reno'] = ('carne', ('a3403c', 'efd2c2', 'ece6d6'), [('marmol', 'efd2c2', 0)])
    OBJ['carne_reno_cocinada'] = ('carne', ('844028', 'd0a070', 'ece6d6'), [('parrilla', '3e1c0c', 0)])
    OBJ['asta_reno'] = ('asta', ('d8c9a8', '8a7a5c'), ())
    OBJ['piel_hiena'] = ('piel', ('b8a27c',), [('manchas', '4a3a2a', 0)])
    OBJ['pluma_pavo_real'] = ('pluma', ('3a7a3a', '1a4fb0', 'c8a030'), [('plumas', '1a4fb0', 0)])
    OBJ['pluma_buho'] = ('pluma', ('8a5e36', 'd8aa6c', 'efe6d4'), [('plumas', '5a3a20', 0)])
    OBJ['garra_oso_hormiguero'] = ('colmillo', ('4a443a', '8a8070'), ())
    OBJ['piel_oso_polar'] = ('piel', ('f2eee2',), [('pelo', None, 0)])
    OBJ['piel_jaguar'] = ('piel', ('dc9e34',), [('rosetas', '16100a', 0)])
    OBJ['pluma_avestruz'] = ('pluma', ('f2efe8', 'd4cfc4', 'efe6d4'), [('plumas', 'c8c2b6', 0)])
    OBJ['carne_avestruz'] = ('carne', ('9a3438', 'efc8c0', 'ece6d6'), [('marmol', 'efc8c0', 0)])
    OBJ['carne_avestruz_cocinada'] = ('carne', ('7a3a2a', 'd0a070', 'ece6d6'), [('parrilla', '3e1c0c', 0)])


def recetas(R, coccion, receta_libre, receta_forma):
    for crudo, asado in (('carne_reno', 'carne_reno_cocinada'), ('carne_avestruz', 'carne_avestruz_cocinada')):
        R[asado] = coccion('smelting', 'animales:' + crudo, 'animales:' + asado)
        R[asado + '_ahumador'] = coccion('smoking', 'animales:' + crudo, 'animales:' + asado, tiempo=100)
        R[asado + '_hoguera'] = coccion('campfire_cooking', 'animales:' + crudo, 'animales:' + asado, tiempo=600)
    R['pescado_asado'] = coccion('smelting', '#animales:pescado_crudo', 'animales:pescado_asado')
    R['pescado_asado_ahumador'] = coccion('smoking', '#animales:pescado_crudo', 'animales:pescado_asado', tiempo=100)
    R['pescado_asado_hoguera'] = coccion('campfire_cooking', '#animales:pescado_crudo', 'animales:pescado_asado', tiempo=600)
    R['tortilla_avestruz'] = coccion('smelting', 'animales:huevo_avestruz', 'animales:tortilla_avestruz', 0.5, 300)
    R['flecha_pavo_real'] = receta_forma(['F', 'S', 'P'], {'F': 'minecraft:flint', 'S': 'minecraft:stick',
                                                           'P': 'animales:pluma_pavo_real'}, 'minecraft:arrow', 4)


def etiquetas(D, MC, escribir):
    import os
    escribir(os.path.join(D, 'tags/item/pescado_crudo.json'), {'values': ['animales:pescado_' + i for i in COMESTIBLES]})
    escribir(os.path.join(MC, 'tags/item/fishes.json'), {'replace': False, 'values': ['animales:pescado_' + i for i in COMESTIBLES]
                                                         + ['animales:pescado_asado']})
    escribir(os.path.join(MC, 'tags/entity_type/can_equip_saddle.json'), {'replace': False, 'values': ['animales:avestruz']})
    escribir(os.path.join(MC, 'tags/entity_type/axolotl_hunt_targets.json'),
             {'replace': False, 'values': ['animales:' + i for i in PECES if LARGO_REAL[i] <= 6]})
    # pesca: los peces comestibles del mod se pueden pescar (se añaden al botín de pesca vanilla)
    escribir(os.path.join(D, 'loot_table/gameplay/peces_animales.json'), {
        'type': 'minecraft:fishing',
        'pools': [{'rolls': 1, 'entries': [{'type': 'minecraft:item', 'name': 'animales:pescado_' + i, 'weight': w}
                                           for i, w in PESCA.items()]}]})


# peso de cada pez al pescar (más comunes los pequeños)
PESCA = {i: (12 if LARGO_REAL[i] <= 6 else 7 if LARGO_REAL[i] <= 10 else 3) for i in COMESTIBLES}
