"""Genera iconos de objetos y huevos, modelos de objeto, idiomas y tablas de botín desde datos.py."""
import json
import os
import random
import sys

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from PIL import Image  # noqa: E402

from datos import ANIMALES, OBJETOS, HERRAMIENTAS  # noqa: E402
from plantillas2 import P2  # noqa: E402
from pintura import hx, aclarar, oscurecer  # noqa: E402

RAIZ = os.path.dirname(os.path.dirname(os.path.dirname(os.path.abspath(__file__))))
A = os.path.join(RAIZ, 'src/main/resources/assets/animales')
D = os.path.join(RAIZ, 'src/main/resources/data/animales')

# Plantillas 16x16. Letras: 1 color principal, 2 secundario, 3 tercero, c claro, o oscuro, b borde, . vacío
PLANTILLAS = {
    'piel': [
        "................",
        "..bb........bb..",
        ".b11b......b11b.",
        ".b1111bbbb1111b.",
        "..b1112112111b..",
        "...b11111111b...",
        "...b12111121b...",
        "...b11122111b...",
        "...b11111111b...",
        "...b12111121b...",
        "..b1111221111b..",
        ".b111b1111b111b.",
        ".b11b.b11b.b11b.",
        "..bb...bb...bb..",
        "................",
        "................",
    ],
    'pluma': [
        "................",
        "...........bb...",
        "..........b11b..",
        ".........b1c1b..",
        "........b11c1b..",
        ".......b11c11b..",
        "......b11c11b...",
        ".....b11c111b...",
        "....b12c111b....",
        "....b2c111b.....",
        "...b2c11bb......",
        "...bc22b........",
        "..bcbb..........",
        ".bcb............",
        ".bb.............",
        "................",
    ],
    'carne': [
        "................",
        "................",
        ".....bbbbb......",
        "...bb11111bb....",
        "..b111c11111b...",
        "..b11c1111111b..",
        ".b1111111c111b..",
        ".b11111111111b..",
        ".b1112111111b...",
        "..b12221111b....",
        "...b222bbbb.....",
        "....b2b.........",
        ".....b..........",
        "................",
        "................",
        "................",
    ],
    'colmillo': [
        "................",
        "............bb..",
        "...........bcb..",
        "..........bc1b..",
        "..........bc1b..",
        ".........bc11b..",
        "........bc11b...",
        ".......bc111b...",
        "......bc111b....",
        ".....b1111b.....",
        "....b1112b......",
        "...b1222b.......",
        "...b22bb........",
        "...bbb..........",
        "................",
        "................",
    ],
    'asta': [
        "................",
        ".b...b...b......",
        "b1b.b1b.b1b..b..",
        "b1b.b1b.b1b.b1b.",
        "b1bb11bb11bb11b.",
        ".b1111111111c1b.",
        "..b11111111c1b..",
        "...b1111111c1b..",
        "....bb2111c1b...",
        "......b2111b....",
        "......b2211b....",
        "......b2211b....",
        ".......b22b.....",
        ".......bbbb.....",
        "................",
        "................",
    ],
    'bellota': [
        "................",
        ".......bb.......",
        ".......b2b......",
        ".....bbb2bbb....",
        "....b22222222b..",
        "...b2o2o2o2o2b..",
        "...bbbbbbbbbbb..",
        "....b1c11111b...",
        "....b1c11111b...",
        "....b1c11111b...",
        ".....b1c111b....",
        ".....b11111b....",
        "......b111b.....",
        ".......bbb......",
        "................",
        "................",
    ],
    'puas': [
        "................",
        "..........c.....",
        ".....c....2..c..",
        ".....2...2...2..",
        "..c..2...2..2...",
        "...2..2..2..2...",
        "...2..2.2..2....",
        "....2..22.2..c..",
        ".....2.2.22.2...",
        ".c....222..2....",
        "..22..222.2.....",
        "....2222222.....",
        ".......22.......",
        "................",
        "................",
        "................",
    ],
    'caparazon': [
        "................",
        "................",
        ".....bbbbbb.....",
        "...bb1121211b...",
        "..b11212221211b.",
        "..b2222b2222b2b.",
        ".b1121b121b121b.",
        ".b1121b121b121b.",
        ".b2222b2222b22b.",
        "..b121b12121bb..",
        "..b121b1211b....",
        "...bbbbbbbb.....",
        "................",
        "................",
        "................",
        "................",
    ],
    'escama': [
        "................",
        "................",
        "......bbbb......",
        "....bb1111bb....",
        "...b11c11111b...",
        "...b1c111111b...",
        "..b1c11112111b..",
        "..b1111121111b..",
        "..b1111211111b..",
        "...b11211111b...",
        "...b12111112b...",
        "....b111112b....",
        ".....bb22bb.....",
        ".......bb.......",
        "................",
        "................",
    ],
    'muda': [
        "................",
        "..........bbb...",
        ".........b1o1b..",
        ".........b121b..",
        "........b1o1b...",
        ".......b121b....",
        "......b1o1b.....",
        ".....b121b......",
        "....b1o1b.......",
        "...b121b........",
        "..b1o1b.........",
        "..b121b.........",
        "..b1o1b.........",
        "...bbb..........",
        "................",
        "................",
    ],
    'tentaculo': [
        "................",
        "...bbb..........",
        "..b111b.........",
        "..b1c11b........",
        "...b1c11b.......",
        "....b1211b......",
        ".....b1121b.....",
        "......b1121b....",
        ".......b1211b...",
        "........b1121b..",
        ".........b121b..",
        "..........b11b..",
        "...........bb...",
        "................",
        "................",
        "................",
    ],
}


PLANTILLAS.update(P2)


def icono(plantilla, colores, semilla):
    rng = random.Random(semilla)
    c = [hx(x) for x in colores] + [hx(colores[-1])] * 3
    pal = {'1': c[0], '2': c[1], '3': c[2], 'c': aclarar(c[0], 0.3), 'o': oscurecer(c[0], 0.35),
           'b': oscurecer(c[1] if plantilla in ('pluma',) else c[0], 0.55)}
    img = Image.new('RGBA', (16, 16), (0, 0, 0, 0))
    for y, fila in enumerate(PLANTILLAS[plantilla]):
        for x, ch in enumerate(fila):
            if ch == '.':
                continue
            col = pal[ch]
            if ch in '12' and rng.random() < 0.12:
                col = oscurecer(col, 0.1)
            img.putpixel((x, y), col)
    return pulir(img, plantilla, colores)


DIBUJO = {   # dibujo del material sobre el icono: (tipo, color)
    'sabana': ('manchas', '1c1410'), 'polar': ('pelo', 'ffffff'), 'escamas': ('escamas', '3a4527'), 'coloso': ('remaches', 'efe6cf'),
    'piel_guepardo': ('manchas', '17120e'), 'piel_leopardo': ('rosetas', '3c3c3c'), 'piel_tigre': ('rayas', '1c1410'),
    'piel_cebra': ('rayas', '1d1a1a'), 'plumas': ('plumas', '6a4a2c'),
}


def pulir(img, plantilla, colores):
    """Da volumen al icono: luz arriba-izquierda, sombra abajo-derecha y contorno oscuro donde toca el vacío."""
    w, h = img.size
    px = img.load()
    lleno = lambda x, y: 0 <= x < w and 0 <= y < h and px[x, y][3] > 0
    out = img.copy()
    po = out.load()
    for y in range(h):
        for x in range(w):
            if not lleno(x, y):
                continue
            r, g, b, a = px[x, y]
            borde_arr = not lleno(x - 1, y) or not lleno(x, y - 1)
            borde_abj = not lleno(x + 1, y) or not lleno(x, y + 1)
            c = (r, g, b, a)
            if borde_abj and not borde_arr:
                c = oscurecer(c, 0.18)
            elif borde_arr and not borde_abj and lleno(x + 1, y + 1):
                c = aclarar(c, 0.12)
            po[x, y] = c[:3] + (a,) if len(c) == 4 else c + (a,)
    return out


def dibujo_material(img, tipo, color, semilla):
    rng = random.Random(semilla)
    c = hx(color)
    px = img.load()
    w, h = img.size
    dentro = lambda x, y: 0 <= x < w and 0 <= y < h and px[x, y][3] > 0 and all(
        0 <= x + dx < w and 0 <= y + dy < h and px[x + dx, y + dy][3] > 0 for dx, dy in ((1, 0), (-1, 0), (0, 1), (0, -1)))
    for y in range(h):
        for x in range(w):
            if not dentro(x, y):
                continue
            if tipo == 'manchas' and (x * 5 + y * 3) % 7 == 0 and rng.random() < 0.8:
                px[x, y] = c
            elif tipo == 'rosetas' and (x % 4 == 0 and y % 3 == 0):
                px[x, y] = c
            elif tipo == 'rayas' and (x + y // 3) % 4 == 0:
                px[x, y] = c
            elif tipo == 'escamas' and ((x + (y // 2) % 2) % 2 == 0 and y % 2 == 0):
                px[x, y] = c
            elif tipo == 'remaches' and x % 3 == 1 and y % 3 == 1:
                px[x, y] = c
            elif tipo == 'pelo' and rng.random() < 0.18:
                px[x, y] = c
            elif tipo == 'plumas' and (x + y) % 3 == 0:
                px[x, y] = c


FORMA_HUEVO = [
    "......####......", ".....######.....", "....########....", "...##########...",
    "...##########...", "..############..", "..############..", ".##############.",
    ".##############.", ".##############.", ".##############.", ".##############.",
    "..############..", "..############..", "...##########...", ".....######.....",
]


def huevo(base, motas, semilla):
    rng = random.Random(semilla)
    b, m = hx(base), hx(motas)
    img = Image.new('RGBA', (16, 16), (0, 0, 0, 0))
    for y, fila in enumerate(FORMA_HUEVO):
        for x, ch in enumerate(fila):
            if ch != '#':
                continue
            vec = [(x + dx, y + dy) for dx, dy in ((1, 0), (-1, 0), (0, 1), (0, -1))]
            borde = any(not (0 <= a < 16 and 0 <= c < 16) or FORMA_HUEVO[c][a] != '#' for a, c in vec)
            col = oscurecer(b, 0.4) if borde else (oscurecer(b, 0.15) if x > 9 or y > 11 else b)
            if not borde and rng.random() < 0.22:
                col = m if rng.random() < 0.8 else aclarar(m, 0.2)
            img.putpixel((x, y), col)
    img.putpixel((5, 3), (255, 255, 255, 200))
    img.putpixel((4, 4), (255, 255, 255, 140))
    return img


def escribir(ruta, datos):
    os.makedirs(os.path.dirname(ruta), exist_ok=True)
    with open(ruta, 'w', encoding='utf-8') as fh:
        if isinstance(datos, (dict, list)):
            json.dump(datos, fh, ensure_ascii=False, indent=2)
            fh.write('\n')
        else:
            fh.write(datos)


def modelo_objeto(nombre):
    escribir(os.path.join(A, 'items/%s.json' % nombre), {'model': {'type': 'minecraft:model', 'model': 'animales:item/%s' % nombre}})
    padre = 'minecraft:item/handheld' if nombre in HERRAMIENTAS else 'minecraft:item/generated'
    escribir(os.path.join(A, 'models/item/%s.json' % nombre), {'parent': padre, 'textures': {'layer0': 'animales:item/%s' % nombre}})


def tabla_botin(botin):
    pools = []
    for obj, mn, mx, saqueo in botin:
        nombre = obj if ':' in obj else 'animales:' + obj
        funcs = [{'function': 'minecraft:set_count', 'count': {'type': 'minecraft:uniform', 'min': mn, 'max': mx}}]
        if saqueo:
            funcs.append({'function': 'minecraft:enchanted_count_increase', 'enchantment': 'minecraft:looting',
                          'count': {'type': 'minecraft:uniform', 'min': 0, 'max': saqueo}})
        pools.append({'rolls': 1, 'entries': [{'type': 'minecraft:item', 'name': nombre, 'functions': funcs}]})
    return {'type': 'minecraft:entity', 'pools': pools, 'random_sequence': 'animales:entities/x'}


def main(solo=None):
    es, en = {}, {}
    for i, (n_es, n_en, c1, c2, botin) in ANIMALES.items():
        if solo and i not in solo:
            continue
        es['entity.animales.%s' % i] = n_es
        en['entity.animales.%s' % i] = n_en
        es['item.animales.%s_spawn_egg' % i] = 'Huevo generador de %s' % (n_es[0].lower() + n_es[1:]) if not n_es.startswith('Dragón') else 'Huevo generador de dragón de Komodo'
        en['item.animales.%s_spawn_egg' % i] = '%s Spawn Egg' % n_en
        import iconos16
        iconos16.huevo(i, c1, c2).save(os.path.join(A, 'textures/item/%s_spawn_egg.png' % i))
        modelo_objeto('%s_spawn_egg' % i)
        t = tabla_botin(botin)
        t['random_sequence'] = 'animales:entities/%s' % i
        escribir(os.path.join(D, 'loot_table/entities/%s.json' % i), t)
    for o, (n_es, n_en, plantilla, colores, _comida) in OBJETOS.items():
        es['item.animales.%s' % o] = n_es
        en['item.animales.%s' % o] = n_en
        import iconos16
        img = iconos16.icono(o)   # iconos nuevos estilo Minecraft (16x16), dibujados por plantillas
        if img is None:
            import iconos
            img = iconos.icono(o, hash(o) % 991) if o in iconos.OBJ else icono(plantilla, colores, hash(o) % 997)
        img.save(os.path.join(A, 'textures/item/%s.png' % o))
        modelo_objeto(o)
    import extras
    extras.generar(es, en, escribir, A, D)
    # nombres de las etiquetas de objetos (los usan los visores de recetas)
    ETIQUETAS = {
        'plumas': ('Plumas', 'Feathers'),
        'pescado_crudo': ('Pescado crudo', 'Raw Fish'),
        'repara_diente': ('Repara herramientas de colmillo', 'Repairs Tusk Tools'),
        'repara_polar': ('Repara armadura polar', 'Repairs Polar Armor'),
        'repara_coloso': ('Repara armadura de coloso', 'Repairs Colossus Armor'),
        'repara_plumas': ('Repara objetos de plumas', 'Repairs Feather Gear'),
        'repara_escamas': ('Repara armadura de escamas', 'Repairs Scale Armor'),
        'repara_sabana': ('Repara armadura de sabana', 'Repairs Savanna Armor'),
        'repara_caparazon': ('Repara armadura de caparazón', 'Repairs Shell Armor'),
    }
    # pestaña del modo creativo
    es['itemGroup.animales'] = "Nature's Reborn"
    en['itemGroup.animales'] = "Nature's Reborn"
    # nombre y descripción del mod en la lista de mods (Mod Menu)
    es['modmenu.nameTranslation.animales'] = "Nature's Reborn"
    en['modmenu.nameTranslation.animales'] = "Nature's Reborn"
    es['modmenu.descriptionTranslation.animales'] = ('Añade 134 animales y peces reales, cada uno con su modelo, animaciones, sonidos y botín, '
                                                     'con domesticación, armaduras, herramientas y un aldeano naturalista.')
    en['modmenu.descriptionTranslation.animales'] = ('Adds 134 real-life animals and fish, each with its own model, animations, sounds and drops, '
                                                     'plus taming, armor, tools and a Naturalist villager.')
    for t, (t_es, t_en) in ETIQUETAS.items():
        es['tag.item.animales.%s' % t] = t_es
        en['tag.item.animales.%s' % t] = t_en
    for k, a, b in (('voz', 'Animal: voz', 'Animal calls'), ('grito', 'Animal: grito', 'Animal roars'), ('dano', 'Animal herido', 'Animal hurts'), ('muerte', 'Animal muere', 'Animal dies'), ('bajo', 'Animal gruñe bajito', 'Animal murmurs')):
        es['subtitles.animales.' + k] = a; en['subtitles.animales.' + k] = b
    import cuaderno
    c_es, c_en = cuaderno.textos()
    es.update(c_es)
    en.update(c_en)
    escribir(os.path.join(A, 'lang/es_es.json'), dict(sorted(es.items())))
    escribir(os.path.join(A, 'lang/en_us.json'), dict(sorted(en.items())))
    # hoja de iconos para revisar
    hoja = Image.new('RGBA', (16 * len(OBJETOS) + 16 * len(ANIMALES), 16), (60, 60, 60, 255))
    for k, o in enumerate(OBJETOS):
        hoja.paste(Image.open(os.path.join(A, 'textures/item/%s.png' % o)).convert('RGBA').resize((16, 16)), (16 * k, 0))
    os.makedirs(os.path.join(RAIZ, 'build/preview'), exist_ok=True)
    hoja.resize((hoja.width * 4, 64), Image.NEAREST).save(os.path.join(RAIZ, 'build/preview/objetos.png'))
    print('objetos', len(OBJETOS), 'animales', len(es) // 2)


if __name__ == '__main__':
    main()
