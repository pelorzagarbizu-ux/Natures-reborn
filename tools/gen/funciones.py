"""Funciones para cuidar animales: pecera, nasa, comedero (bloques) y silbato, collar, jaula, prismáticos,
guante de cetrería y cuaderno de naturalista (objetos). Texturas, modelos, iconos, recetas, botín y textos."""
import os
import random
from PIL import Image

OBJETOS = {
    'silbato': ('Silbato', 'Whistle', 'silbato', ('c8a050',), None),
    'collar': ('Collar con nombre', 'Name Collar', 'collar', ('b03a2e', 'e8c048'), None),
    'jaula': ('Trampa-jaula', 'Cage Trap', 'jaula', ('8a8a90', '6a4a2a'), None),
    'prismaticos': ('Prismáticos', 'Binoculars', 'prismaticos', ('3a3a3e', 'b87333', '9ad0e8'), None),
    'guante_cetreria': ('Guante de cetrería', 'Falconry Glove', 'guante', ('8a5a32', 'c8a070'), None),
    'cuaderno': ('Cuaderno de naturalista', "Naturalist's Notebook", 'cuaderno', ('3a7a3a', 'efe6d4', '8a5a32'), None),
}

TEXTOS = {
    'block.animales.pecera': ('Pecera', 'Fish Tank'),
    'block.animales.nasa': ('Nasa', 'Fish Trap'),
    'block.animales.comedero': ('Comedero', 'Feeding Trough'),
    'item.animales.jaula_con': ('Trampa-jaula con %s', 'Cage Trap with %s'),
    'animales.silbato.llamados': ('%s animales vienen hacia ti', '%s animals are coming'),
    'animales.silbato.sentados': ('%s animales se sientan', '%s animals sit down'),
    'animales.silbato.levantados': ('%s animales se levantan', '%s animals stand up'),
    'animales.cuaderno.titulo': ('Cuaderno de naturalista', "Naturalist's Notebook"),
    'animales.cuaderno.contador': ('Animales apuntados: %s de %s', 'Animals recorded: %s of %s'),
    'animales.cuaderno.ayuda': ('Usa el cuaderno cerca de animales para apuntarlos.', 'Use the notebook near animals to record them.'),
    'animales.cuaderno.nuevos': ('¡%s animales nuevos apuntados!', '%s new animals recorded!'),
}

PLANTILLAS = {
    'silbato': [
        "................",
        "................",
        "................",
        "................",
        ".........1111...",
        "........1h1111..",
        ".......1h111111.",
        "..11111h111.111.",
        ".1h11111111.111.",
        ".1111111111111s.",
        "..s1111111111s..",
        "...ss.....sss...",
        "................",
        "................",
        "................",
        "................",
    ],
    'collar': [
        "................",
        "................",
        ".....111111.....",
        "...11h....111...",
        "..1h........11..",
        "..1..........1..",
        ".1h..........s1.",
        ".1............1.",
        ".1h..........s1.",
        "..1..........1..",
        "..11........11..",
        "...111.22.111...",
        ".....1122111....",
        ".......22.......",
        "......2222......",
        ".......22.......",
    ],
    'jaula': [
        "................",
        "......2222......",
        "....22222222....",
        "...1111111111...",
        "...1.1.1.1.11...",
        "...1.1.1.1.11...",
        "...1.1.1.1.11...",
        "...1.1.1.1.11...",
        "...1.1.1.1.11...",
        "...1.1.1.1.11...",
        "...1.1.1.1.11...",
        "...1111111111...",
        "...2222222222...",
        "....2......2....",
        "................",
        "................",
    ],
    'prismaticos': [
        "................",
        "................",
        "................",
        "...111....111...",
        "..1h111..1h111..",
        "..111112211111..",
        "..111112211111..",
        "..111111111111..",
        "..111111111111..",
        "..11111..11111..",
        "..22222..22222..",
        ".2333332233333s.",
        ".233w332233w33s.",
        ".2333332.23333s.",
        "..sssss...ssss..",
        "................",
    ],
    'guante': [
        "................",
        "......1.1.1.....",
        ".....1h1h1h1....",
        ".....1h1h1h1.1..",
        ".....1h1h1h11h1.",
        ".....1h1h1h1h11.",
        ".....11111111s..",
        "..11.1111111ss..",
        "..1h1111111111..",
        "...1h11111111s..",
        "....11111111s...",
        ".....2222222....",
        ".....2H22222....",
        ".....2222222....",
        ".....2222222....",
        "................",
    ],
    'cuaderno': [
        "................",
        "................",
        "...11111111111..",
        "..1h1111111111..",
        "..1h1111hh11122.",
        "..1h111hhhh112..",
        "..1h11hhhhh11222",
        "..1h11hhhh111222",
        "..1h111hh1111122",
        "..1h11h111111122",
        "..1h111111111222",
        "..1h11111111122.",
        "..1h111111111222",
        "..1h1111111112..",
        "..13333333333...",
        "...3333333333...",
        "................",
    ],
}

DECOR = {'jaula': [], 'cuaderno': [], 'collar': [], 'guante': [('remaches', 'e8e0c8', 0)], 'prismaticos': [], 'silbato': []}


def iconos_extra(P, OBJ, _n):
    for k, v in PLANTILLAS.items():
        P[k] = _n(v)
    for o, (_a, _b, pl, cols, _c) in OBJETOS.items():
        OBJ[o] = (pl, cols, DECOR.get(pl, []))


# ---- texturas de bloque ----
def _img(f, semilla):
    rng = random.Random(semilla)
    im = Image.new('RGBA', (16, 16))
    for y in range(16):
        for x in range(16):
            im.putpixel((x, y), f(x, y, rng))
    return im


def tex_cristal(x, y, r):
    if x in (0, 15) or y in (0, 15):
        return (70, 92, 104, 255)                       # marco
    if (x == 2 and 2 <= y <= 5) or (x == 3 and 2 <= y <= 3) or (x + y == 18 and 9 <= x <= 13):
        return (235, 248, 255, 150)                     # brillos
    return (190, 225, 240, 55)                          # cristal casi transparente


def tex_mimbre(x, y, r):
    base = (176, 138, 78) if (x // 2 + y // 2) % 2 == 0 else (150, 112, 58)
    if x % 4 == 3 and y % 4 == 3:
        return (0, 0, 0, 0)                             # huecos del trenzado
    if (x + y) % 4 == 0:
        base = tuple(min(255, c + 22) for c in base)
    return base + (255,)


def tex_mimbre_arriba(x, y, r):
    if x in (0, 15) or y in (0, 15):
        return (120, 88, 44, 255)
    if 5 <= x <= 10 and 5 <= y <= 10:
        return (0, 0, 0, 0)                             # boca de la nasa
    return tex_mimbre(x, y, r)


def generar(A, D, escribir, es, en):
    T = os.path.join(A, 'textures/block')
    os.makedirs(T, exist_ok=True)
    _img(tex_cristal, 1).save(os.path.join(T, 'pecera_cristal.png'))
    _img(tex_mimbre, 2).save(os.path.join(T, 'nasa_mimbre.png'))
    _img(tex_mimbre_arriba, 3).save(os.path.join(T, 'nasa_arriba.png'))

    def caja(desde, hasta, tex, caras=('north', 'south', 'east', 'west', 'up', 'down')):
        return {'from': desde, 'to': hasta, 'faces': {c: {'texture': tex} for c in caras}}

    # pecera: suelo de arena y cuatro paredes de cristal de 1 píxel
    pecera = {'parent': 'minecraft:block/block', 'ambientocclusion': False,
              'textures': {'particle': 'animales:block/pecera_cristal', 'vidrio': 'animales:block/pecera_cristal', 'arena': 'minecraft:block/sand'},
              'elements': [caja([1, 0, 1], [15, 1, 15], '#arena'),
                           caja([0, 0, 0], [16, 15, 1], '#vidrio'), caja([0, 0, 15], [16, 15, 16], '#vidrio'),
                           caja([0, 0, 1], [1, 15, 15], '#vidrio'), caja([15, 0, 1], [16, 15, 15], '#vidrio')]}
    escribir(os.path.join(A, 'models/block/pecera.json'), pecera)
    escribir(os.path.join(A, 'blockstates/pecera.json'), {'variants': {'waterlogged=false': {'model': 'animales:block/pecera'},
                                                                       'waterlogged=true': {'model': 'animales:block/pecera'}}})
    # nasa: cesto de mimbre
    nasa = {'parent': 'minecraft:block/block',
            'textures': {'particle': 'animales:block/nasa_mimbre', 'lado': 'animales:block/nasa_mimbre', 'arriba': 'animales:block/nasa_arriba'},
            'elements': [{'from': [2, 0, 2], 'to': [14, 10, 14], 'faces': {
                'north': {'texture': '#lado', 'uv': [2, 6, 14, 16]}, 'south': {'texture': '#lado', 'uv': [2, 6, 14, 16]},
                'east': {'texture': '#lado', 'uv': [2, 6, 14, 16]}, 'west': {'texture': '#lado', 'uv': [2, 6, 14, 16]},
                'up': {'texture': '#arriba', 'uv': [2, 2, 14, 14]}, 'down': {'texture': '#lado', 'uv': [2, 2, 14, 14]}}},
                caja([5, 10, 5], [11, 12, 11], '#arriba', ('north', 'south', 'east', 'west'))]}
    escribir(os.path.join(A, 'models/block/nasa.json'), nasa)
    escribir(os.path.join(A, 'blockstates/nasa.json'), {'variants': {'': {'model': 'animales:block/nasa'}}})
    # comedero: abrevadero de madera con la comida a la altura que toque
    for n in range(5):
        el = [caja([0, 0, 3], [16, 2, 13], '#madera'), caja([0, 2, 3], [16, 7, 4], '#madera'), caja([0, 2, 12], [16, 7, 13], '#madera'),
              caja([0, 2, 4], [1, 7, 12], '#madera'), caja([15, 2, 4], [16, 7, 12], '#madera'),
              caja([1, 0, 2], [3, 3, 14], '#tronco'), caja([13, 0, 2], [15, 3, 14], '#tronco')]
        if n:
            el.append(caja([1, 2, 4], [15, 2 + n, 12], '#comida', ('up', 'north', 'south', 'east', 'west')))
        escribir(os.path.join(A, 'models/block/comedero_%d.json' % n), {
            'parent': 'minecraft:block/block',
            'textures': {'particle': 'minecraft:block/spruce_planks', 'madera': 'minecraft:block/spruce_planks',
                         'tronco': 'minecraft:block/stripped_spruce_log', 'comida': 'minecraft:block/hay_block_top'},
            'elements': el})
    escribir(os.path.join(A, 'blockstates/comedero.json'), {'variants': {'comida=%d' % n: {'model': 'animales:block/comedero_%d' % n} for n in range(5)}})
    for b, m in (('pecera', 'pecera'), ('nasa', 'nasa'), ('comedero', 'comedero_2')):
        escribir(os.path.join(A, 'items/%s.json' % b), {'model': {'type': 'minecraft:model', 'model': 'animales:block/%s' % m}})
        escribir(os.path.join(D, 'loot_table/blocks/%s.json' % b), {'type': 'minecraft:block', 'pools': [{'rolls': 1, 'entries': [
            {'type': 'minecraft:item', 'name': 'animales:%s' % b}], 'conditions': [{'condition': 'minecraft:survives_explosion'}]}],
            'random_sequence': 'animales:blocks/%s' % b})
    MC = os.path.join(os.path.dirname(D), 'minecraft')
    escribir(os.path.join(MC, 'tags/block/mineable/axe.json'), {'replace': False, 'values': ['animales:nasa', 'animales:comedero', 'animales:mesa_curtido']})
    for k, (a, b) in TEXTOS.items():
        es[k] = a
        en[k] = b
        if k.startswith('block.'):
            es['item' + k[5:]] = a
            en['item' + k[5:]] = b


def recetas(R, receta_forma, receta_libre):
    R['pecera'] = receta_forma(['G G', 'G G', 'GSG'], {'G': 'minecraft:glass', 'S': 'minecraft:sand'}, 'animales:pecera')
    R['nasa'] = receta_forma(['B B', 'BSB', 'BBB'], {'B': 'minecraft:bamboo', 'S': 'minecraft:string'}, 'animales:nasa')
    R['comedero'] = receta_forma(['P P', 'PPP', 'L L'], {'P': '#minecraft:planks', 'L': '#minecraft:logs'}, 'animales:comedero')
    R['silbato'] = receta_forma([' I', 'I '], {'I': 'minecraft:gold_ingot'}, 'animales:silbato')
    R['collar'] = receta_forma([' L ', 'L L', ' G '], {'L': 'minecraft:leather', 'G': 'minecraft:gold_nugget'}, 'animales:collar')
    R['jaula'] = receta_forma(['SSS', 'B B', 'SSS'], {'S': 'minecraft:stick', 'B': 'minecraft:iron_bars'}, 'animales:jaula')
    R['prismaticos'] = receta_libre(['minecraft:spyglass', 'minecraft:spyglass', 'minecraft:leather'], 'animales:prismaticos')
    R['guante_cetreria'] = receta_forma(['LL', 'LL', 'P '], {'L': 'minecraft:leather', 'P': '#animales:plumas'}, 'animales:guante_cetreria')
    R['cuaderno'] = receta_libre(['minecraft:book', 'minecraft:feather', 'minecraft:green_dye'], 'animales:cuaderno')
