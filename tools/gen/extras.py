"""Segunda tanda: armaduras (texturas que se ven puestas), mesa de curtido, flecha, iconos de efectos,
recetas, etiquetas y textos extra. Lo llama recursos.main()."""
import os
import random
from PIL import Image

from pintura import hx, mezcla, aclarar, oscurecer

T = (0, 0, 0, 0)

# ------------------------------------------------------------------ armaduras puestas (64x32, distribución vanilla)


def caras(u, v, w, h, d):
    return {'arriba': (u + d, v, w, d), 'abajo': (u + d + w, v, w, d), 'der': (u, v + d, d, h),
            'frente': (u + d, v + d, w, h), 'izq': (u + d + w, v + d, d, h), 'detras': (u + 2 * d + w, v + d, w, h)}


CABEZA = caras(0, 0, 8, 8, 8)
SOMBRERO = caras(32, 0, 8, 8, 8)
CUERPO = caras(16, 16, 8, 12, 4)
BRAZO = caras(40, 16, 4, 12, 4)
PIERNA = caras(0, 16, 4, 12, 4)


def pintar(img, region, f, filas=None, saltar=()):
    """Rellena cada cara de una caja con f(x_local, y_local, cara, w, h). filas=(desde, hasta) recorta las caras laterales."""
    for nombre, (u, v, w, h) in region.items():
        if nombre in saltar:
            continue
        for y in range(h):
            if filas and nombre not in ('arriba', 'abajo') and not (filas[0] <= y < filas[1]):
                continue
            if filas and nombre == 'arriba' and filas[0] > 0:
                continue
            if filas and nombre == 'abajo' and filas[1] < h:
                continue
            for x in range(w):
                c = f(x, y, nombre, w, h)
                if c is not None:
                    img.putpixel((u + x, v + y), c)


def pat_polar(rng):
    base, sombra, luz, cuero, azul = hx('e9eef0'), hx('c4ced4'), hx('ffffff'), hx('8a6a4a'), hx('aab8c2')

    def f(x, y, cara, w, h):
        q = rng.random()
        t = y / max(1, h - 1)
        c = mezcla(luz, sombra, t * 0.6) if q > 0.25 else (azul if q < 0.08 else base)
        if cara not in ('arriba', 'abajo') and (x + y * 3) % 5 == 0:
            c = sombra   # mechones
        if cara not in ('arriba', 'abajo') and y == h - 1:
            c = None if (x % 2 and rng.random() < 0.6) else luz   # flecos de pelo largo
        if cara == 'frente' and w == 8 and h == 12 and x in (3, 4) and 1 < y < h - 2:
            c = cuero if y % 3 else hx('3a2a1a')   # cierre de cuero con botones
        return c
    return f


def pat_sabana(rng):
    base, osc, mancha, cuero, hebilla = hx('d4a35c'), hx('b0803e'), hx('1c1410'), hx('6a4220'), hx('d8c070')

    def f(x, y, cara, w, h):
        c = mezcla(base, osc, y / max(1, h - 1) * 0.5) if rng.random() > 0.2 else osc
        if (x * 7 + y * 13 + (x // 2) * 3) % 11 == 0:
            c = mancha
            if rng.random() < 0.4:
                c = hx('3a2414')
        if cara in ('frente', 'detras') and w == 8 and h == 12 and abs((x - y * 0.6) - 1) < 1:
            c = cuero if y != 6 else hebilla   # correa en bandolera con hebilla
        if y == h - 1 and cara not in ('arriba', 'abajo'):
            c = cuero
        if y == 0 and cara not in ('arriba', 'abajo') and h == 12:
            c = cuero
        return c
    return f


def pat_escamas(rng):
    base, linea, luz, vientre, cresta = hx('5f6e3c'), hx('2e3820'), hx('8a9a5c'), hx('cdc59a'), hx('9aa86a')

    def f(x, y, cara, w, h):
        lx, ly = (x + (y // 2) % 2) % 3, y % 2
        c = linea if ly == 0 and lx == 0 else (luz if ly == 0 else mezcla(base, linea, 0.15 * (y / max(1, h))))
        if cara == 'frente' and 2 <= x < w - 2 and h >= 8:
            c = vientre if (y % 2) else hx('a39c74')   # placas del vientre en franjas
        if cara == 'detras' and x in (w // 2 - 1, w // 2) and y % 2 == 0:
            c = cresta   # escudos de la columna
        if cara == 'arriba' and x in (w // 2 - 1, w // 2):
            c = cresta
        return c
    return f


def pat_coloso(rng):
    base, arr, luz, marfil, marfil_os = hx('8a8178'), hx('4e4843'), hx('a39a90'), hx('efe6cf'), hx('c8bb98')

    def f(x, y, cara, w, h):
        c = mezcla(luz, base, y / max(1, h - 1)) if rng.random() > 0.15 else arr
        if y % 4 == 3:
            c = arr   # junta entre placas
        elif y % 4 == 0 and cara not in ('arriba', 'abajo'):
            c = luz   # canto iluminado de cada placa
        if cara in ('frente', 'der', 'izq', 'detras') and y % 4 in (1, 2) and x % 4 in (1, 2) and (x // 4 + y // 4) % 2 == 0:
            c = marfil if (y % 4 == 1 and x % 4 == 1) else marfil_os   # remaches de marfil de 2x2
        return c
    return f


def pat_plumas(rng):
    base, punta, osc, cuero = hx('f1ead8'), hx('6a4a2c'), hx('cdbf9c'), hx('7a5a3a')

    def f(x, y, cara, w, h):
        c = cuero if y >= h - 1 else (base if (x + y) % 3 else osc)
        if cara not in ('arriba', 'abajo') and y < h - 1 and (y - (x % 2)) % 3 == 2:
            c = punta   # puntas de las plumas en escalera
        return c
    return f


RIBETE = {'polar': ('ffffff', 'd7dfe3'), 'sabana': ('6a4220', 'd8c070'), 'escamas': ('3a4527', 'cdc59a'),
          'coloso': ('efe6cf', 'c8bb98'), 'plumas': ('7a5a3a', 'd8c070')}


def bisel(img, region, filas=None):
    """Relieve de cada cara: arriba e izquierda más claras, abajo y derecha más oscuras (como una placa)."""
    px = img.load()
    for nombre, (u, v, w, h) in region.items():
        y0, y1 = (filas if filas and nombre not in ('arriba', 'abajo') else (0, h))
        for y in range(y0, y1):
            for x in range(w):
                c = px[u + x, v + y]
                if c[3] == 0:
                    continue
                if nombre == 'abajo':
                    px[u + x, v + y] = oscurecer(c, 0.18)
                elif y == y0 and nombre != 'arriba':
                    px[u + x, v + y] = aclarar(c, 0.18)
                elif y == y1 - 1 or x == w - 1:
                    px[u + x, v + y] = oscurecer(c, 0.22)
                elif x == 0:
                    px[u + x, v + y] = aclarar(c, 0.08)


def ribetes(img, nombre):
    """Detalles fijos: borde alrededor de la cara del casco, cuello y cinturón con hebilla en el peto,
    puños en las mangas y caña de las botas."""
    px = img.load()
    rib, hebilla = (hx(c) for c in RIBETE[nombre])
    # casco: marco alrededor del hueco de la cara
    u, v, w, h = CABEZA['frente']
    for x in range(w):
        for y in range(h):
            if px[u + x, v + y][3] and (x in (0, w - 1) or y in (1, h - 1)):
                px[u + x, v + y] = rib
    # peto: cuello arriba, cinturón y hebilla abajo
    for cara in ('frente', 'detras', 'der', 'izq'):
        u, v, w, h = CUERPO[cara]
        for x in range(w):
            if px[u + x, v][3]:
                px[u + x, v] = rib
            if px[u + x, v + h - 2][3]:
                px[u + x, v + h - 2] = oscurecer(rib, 0.25) if nombre != 'polar' else hx('8a6a4a')
        if cara == 'frente':
            px[u + w // 2, v + h - 2] = hebilla
            px[u + w // 2 - 1, v + h - 2] = hebilla
    # mangas: puños
    for cara in ('frente', 'detras', 'der', 'izq'):
        u, v, w, h = BRAZO[cara]
        for x in range(w):
            for y in (h - 1, h - 2):
                if px[u + x, v + y][3]:
                    px[u + x, v + y] = rib if y == h - 2 or nombre != 'polar' else aclarar(rib, 0.1)
    # botas: caña con ribete
    for cara in ('frente', 'detras', 'der', 'izq'):
        u, v, w, h = PIERNA[cara]
        for x in range(w):
            if px[u + x, v + 7][3]:
                px[u + x, v + 7] = rib
    if nombre == 'coloso':   # hombreras de marfil
        for cara in ('arriba', 'der', 'izq', 'frente', 'detras'):
            u, v, w, h = BRAZO[cara]
            for x in range(w):
                for y in range(0 if cara == 'arriba' else 0, h if cara == 'arriba' else 3):
                    if px[u + x, v + y][3]:
                        px[u + x, v + y] = hx('efe6cf') if (x + y) % 3 else hx('c8bb98')


def armadura(nombre, patron, semilla, capa1=True, capa2=True, solo_botas=False):
    rng = random.Random(semilla)
    f = patron(rng)
    l1 = Image.new('RGBA', (64, 32), T)
    l2 = Image.new('RGBA', (64, 32), T)
    if solo_botas:
        pintar(l1, PIERNA, f, filas=(7, 12))
    else:
        cara_libre = lambda x, y, cara, w, h: None if (cara == 'frente' and 1 <= x < w - 1 and 2 <= y < h - 1 and nombre != 'sabana') else f(x, y, cara, w, h)
        pintar(l1, CABEZA, cara_libre)
        if nombre == 'sabana':   # melena de león alrededor de la cara
            mel, mel_os = hx('9a6a2c'), hx('4e3016')
            pintar(l1, SOMBRERO, lambda x, y, cara, w, h: None if cara == 'frente' and 1 <= x < w - 1 and 1 <= y < h - 1
                   else (mel if rng.random() > 0.35 else mel_os))
            for nm in ('frente',):
                u, v, w, h = CABEZA[nm]
                for x in range(1, w - 1):
                    for y in range(2, h - 1):
                        l1.putpixel((u + x, v + y), T)
        pintar(l1, CUERPO, f)
        pintar(l1, BRAZO, f)
        pintar(l1, PIERNA, f, filas=(7, 12))
        pintar(l2, CUERPO, f, filas=(8, 12))
        pintar(l2, PIERNA, f, filas=(0, 9))
        ribetes(l1, nombre)
        for reg in (CABEZA, CUERPO, BRAZO):
            bisel(l1, reg)
        bisel(l1, PIERNA, (7, 12))
        bisel(l2, CUERPO, (8, 12))
        bisel(l2, PIERNA, (0, 9))
    if solo_botas:
        u, v, w, h = PIERNA['frente']
        bisel(l1, PIERNA, (7, 12))
    return l1, l2


def generar_armaduras(A, escribir):
    import armaduras2
    import armaduras3d
    armaduras2.generar(A, escribir)
    armaduras3d.generar(A)


def generar_armaduras_antiguas(A, escribir):
    for nombre, patron, solo in (('polar', pat_polar, False), ('sabana', pat_sabana, False), ('escamas', pat_escamas, False),
                                 ('coloso', pat_coloso, False), ('plumas', pat_plumas, True)):
        l1, l2 = armadura(nombre, patron, hash(nombre) % 999, solo_botas=solo)
        for capa, img in (('humanoid', l1), ('humanoid_leggings', l2)):
            ruta = os.path.join(A, 'textures/entity/equipment/%s/%s.png' % (capa, nombre))
            os.makedirs(os.path.dirname(ruta), exist_ok=True)
            img.save(ruta)
        escribir(os.path.join(A, 'equipment/%s.json' % nombre), {'layers': {
            'humanoid': [{'texture': 'animales:%s' % nombre}],
            'humanoid_leggings': [{'texture': 'animales:%s' % nombre}],
        }})


# ------------------------------------------------------------------ mesa de curtido (bloque)

def generar_mesa(A, D, escribir):
    rng = random.Random(5)
    madera, madera_os, madera_cl = hx('8a5a32'), hx('5e3c20'), hx('a8723f')
    piel, piel_os, piel_cl, clavo = hx('d4b07a'), hx('a8844e'), hx('e8cc9a'), hx('3a3a3e')

    def tablas(img, y0=0):
        for y in range(16):
            for x in range(16):
                c = madera if rng.random() > 0.15 else madera_os
                if (y + y0) % 4 == 3:
                    c = madera_os
                if x in (0, 15):
                    c = madera_cl
                img.putpixel((x, y), c)

    arriba = Image.new('RGBA', (16, 16))
    tablas(arriba)
    for y in range(2, 14):        # piel tensada sobre el marco
        for x in range(2, 14):
            c = piel if rng.random() > 0.2 else (piel_os if rng.random() < 0.5 else piel_cl)
            arriba.putpixel((x, y), c)
    for p in ((2, 2), (13, 2), (2, 13), (13, 13), (7, 2), (7, 13), (2, 7), (13, 7)):
        arriba.putpixel(p, clavo)
    for x in range(3, 13):
        arriba.putpixel((x, 3), piel_cl)
    lado = Image.new('RGBA', (16, 16))
    tablas(lado)
    for x in range(16):
        lado.putpixel((x, 0), madera_os); lado.putpixel((x, 1), madera_cl)
    for y in range(3, 11):        # piel colgando del lateral
        for x in range(4, 12):
            borde = y == 10 and x % 2 == 0
            lado.putpixel((x, y), piel_os if borde else (piel if rng.random() > 0.2 else piel_cl))
    for y in range(11, 16):       # patas
        for x in range(16):
            if 3 <= x <= 12:
                lado.putpixel((x, y), T if y > 12 else madera_os)
    abajo = Image.new('RGBA', (16, 16))
    tablas(abajo, 1)
    for nm, img in (('mesa_curtido_arriba', arriba), ('mesa_curtido_lado', lado), ('mesa_curtido_abajo', abajo)):
        ruta = os.path.join(A, 'textures/block/%s.png' % nm)
        os.makedirs(os.path.dirname(ruta), exist_ok=True)
        img.save(ruta)
    escribir(os.path.join(A, 'models/block/mesa_curtido.json'), {'parent': 'minecraft:block/cube_bottom_top', 'textures': {
        'top': 'animales:block/mesa_curtido_arriba', 'side': 'animales:block/mesa_curtido_lado', 'bottom': 'animales:block/mesa_curtido_abajo'}})
    escribir(os.path.join(A, 'blockstates/mesa_curtido.json'), {'variants': {'': {'model': 'animales:block/mesa_curtido'}}})
    escribir(os.path.join(A, 'items/mesa_curtido.json'), {'model': {'type': 'minecraft:model', 'model': 'animales:block/mesa_curtido'}})
    escribir(os.path.join(D, 'loot_table/blocks/mesa_curtido.json'), {'type': 'minecraft:block', 'pools': [{
        'rolls': 1, 'entries': [{'type': 'minecraft:item', 'name': 'animales:mesa_curtido'}],
        'conditions': [{'condition': 'minecraft:survives_explosion'}]}], 'random_sequence': 'animales:blocks/mesa_curtido'})
    escribir(os.path.join(D, '../minecraft/tags/block/mineable/axe.json'), {'replace': False, 'values': ['animales:mesa_curtido']})


# ------------------------------------------------------------------ flecha y efectos

def generar_flecha_y_efectos(A):
    flecha = Image.new('RGBA', (32, 32), T)
    pluma, pluma_cl, palo, punta, punta_cl = hx('6a4a2c'), hx('f1ead8'), hx('8a6a40'), hx('9a9a9a'), hx('d8d8d8')
    for x in range(16):           # vista de lado: pluma (izq), astil, punta (der)
        for y in range(5):
            c = None
            if x <= 4 and y != 2:
                c = pluma if (x + y) % 2 else pluma_cl
            elif y == 2 and 1 <= x <= 12:
                c = palo
            elif x >= 12 and abs(y - 2) <= 15 - x:
                c = punta_cl if y < 2 else punta
            if c:
                flecha.putpixel((x, y), c)
    for x in range(5):            # vista de atrás: cruz de plumas
        flecha.putpixel((x, 7), pluma); flecha.putpixel((2, 5 + x), pluma_cl)
    ruta = os.path.join(A, 'textures/entity/projectiles/flecha_aguila.png')
    os.makedirs(os.path.dirname(ruta), exist_ok=True)
    flecha.save(ruta)

    def icono(fn, nombre):
        img = Image.new('RGBA', (18, 18), T)
        fn(img)
        ruta = os.path.join(A, 'textures/mob_effect/%s.png' % nombre)
        os.makedirs(os.path.dirname(ruta), exist_ok=True)
        img.save(ruta)

    def gota(img):
        rojo, osc, luz = hx('b81c1c'), hx('6e0e0e'), hx('f06060')
        for y in range(2, 16):
            r = max(0, min(6, (y - 2) // 2 if y < 11 else 6 - (y - 11)))
            for x in range(9 - r, 9 + r + 1):
                img.putpixel((x, y), osc if x in (9 - r, 9 + r) or y == 15 else rojo)
        img.putpixel((7, 9), luz); img.putpixel((7, 10), luz); img.putpixel((8, 8), luz)

    def ojo(img):
        verde, osc, luz = hx('7fb238'), hx('3e5a1a'), hx('c8e88a')
        for y in range(5, 13):
            r = 7 - abs(y - 9) * 2
            for x in range(9 - r, 9 + r + 1):
                img.putpixel((x, y), osc if abs(x - 9) == r else verde)
        for y in range(7, 12):
            img.putpixel((9, y), hx('101408'))
        img.putpixel((6, 8), luz); img.putpixel((12, 10), osc)
    icono(gota, 'sangrado')
    icono(ojo, 'camuflaje')


# ------------------------------------------------------------------ recetas y etiquetas

def receta_forma(patron, clave, resultado, n=1):
    return {'type': 'minecraft:crafting_shaped', 'category': 'equipment', 'pattern': patron,
            'key': clave, 'result': {'id': resultado, 'count': n}}


def receta_libre(ingredientes, resultado, n=1):
    return {'type': 'minecraft:crafting_shapeless', 'category': 'misc', 'ingredients': ingredientes,
            'result': {'id': resultado, 'count': n}}


def coccion(tipo, entrada, salida, xp=0.35, tiempo=200):
    return {'type': 'minecraft:' + tipo, 'category': 'food', 'ingredient': entrada, 'result': {'id': salida},
            'experience': xp, 'cookingtime': tiempo}


def generar_recetas(D, escribir):
    R = {}
    piezas = {'casco': ['XXX', 'X X'], 'peto': ['X X', 'XXX', 'XXX'], 'pantalon': ['XXX', 'X X', 'X X'], 'botas': ['X X', 'X X']}
    for set_, mat in (('polar', 'animales:piel_curtida_polar'), ('sabana', 'animales:piel_curtida_sabana'),
                      ('escamas', 'animales:escamas_curtidas'), ('coloso', 'animales:piel_curtida_gruesa')):
        for pieza, pat in piezas.items():
            R['%s_%s' % (pieza, set_)] = receta_forma(pat, {'X': mat}, 'animales:%s_%s' % (pieza, set_))
    R['botas_plumas'] = receta_forma(['P P', 'L L'], {'P': '#animales:plumas', 'L': 'minecraft:leather'}, 'animales:botas_plumas')
    R['mesa_curtido'] = receta_forma(['SLS', 'PPP', 'P P'], {'S': 'minecraft:stick', 'L': 'minecraft:leather', 'P': '#minecraft:planks'},
                                     'animales:mesa_curtido')
    R['hacha_castor'] = receta_libre(['minecraft:iron_axe', 'animales:diente_castor', 'animales:diente_castor'], 'animales:hacha_castor')
    R['cana_nutria'] = receta_libre(['minecraft:fishing_rod', 'animales:bigote_nutria', 'animales:bigote_nutria'], 'animales:cana_nutria')
    R['daga_tiburon'] = receta_forma(['DD', 'S '], {'D': 'animales:diente_tiburon', 'S': 'minecraft:stick'}, 'animales:daga_tiburon')
    R['arpon_morsa'] = receta_forma(['  C', ' S ', 'S  '], {'C': 'animales:colmillo_morsa', 'S': 'minecraft:stick'}, 'animales:arpon_morsa')
    R['flecha_aguila'] = receta_forma(['F', 'S', 'P'], {'F': 'minecraft:flint', 'S': 'minecraft:stick', 'P': 'animales:pluma_aguila'},
                                      'animales:flecha_aguila', 4)
    R['escudo_caparazon'] = receta_forma(['TIT', 'TTT', ' T '], {'T': 'animales:trozo_caparazon', 'I': 'minecraft:iron_ingot'},
                                         'animales:escudo_caparazon')
    R['tinta_pulpo_a_tinte'] = receta_libre(['animales:tinta_pulpo'], 'minecraft:black_dye', 2)
    R['libro_con_tinta_pulpo'] = receta_libre(['minecraft:book', 'animales:tinta_pulpo', '#animales:plumas'], 'minecraft:writable_book')
    for crudo, asado in (('carne_jabali', 'carne_jabali_cocinada'), ('carne_bisonte', 'carne_bisonte_cocinada'),
                         ('carne_alce', 'carne_alce_cocinada'), ('carne_cocodrilo', 'carne_cocodrilo_cocinada'),
                         ('tentaculo_calamar', 'tentaculo_calamar_cocinado')):
        R[asado] = coccion('smelting', 'animales:' + crudo, 'animales:' + asado)
        R[asado + '_ahumador'] = coccion('smoking', 'animales:' + crudo, 'animales:' + asado, tiempo=100)
        R[asado + '_hoguera'] = coccion('campfire_cooking', 'animales:' + crudo, 'animales:' + asado, tiempo=600)
    R['pescado_ahumado'] = coccion('smoking', 'minecraft:cooked_cod', 'animales:pescado_ahumado', 0.2, 200)
    import tercera
    tercera.recetas(R, coccion, receta_libre, receta_forma)
    import funciones
    funciones.recetas(R, receta_forma, receta_libre)
    import cuarta
    cuarta.recetas(R, coccion, receta_libre, receta_forma)
    for nombre, r in R.items():
        escribir(os.path.join(D, 'recipe/%s.json' % nombre), r)


def generar_etiquetas(D, escribir):
    MC = os.path.join(os.path.dirname(D), 'minecraft')
    escribir(os.path.join(D, 'tags/item/plumas.json'), {'values': ['minecraft:feather', 'animales:pluma_aguila', 'animales:pluma_flamenco',
                                                                    'animales:pluma_tucan', 'animales:pluma_pavo_real',
                                                                    'animales:pluma_buho', 'animales:pluma_avestruz',
                                                                    'animales:pluma_condor', 'animales:pluma_cisne']})
    import tercera
    tercera.etiquetas(D, MC, escribir)
    import cuarta
    cuarta.etiquetas(D, MC, escribir)
    polar = ['animales:%s_polar' % p for p in ('casco', 'peto', 'pantalon', 'botas')]
    escribir(os.path.join(MC, 'tags/item/freeze_immune_wearables.json'), {'replace': False, 'values': polar})
    escribir(os.path.join(MC, 'tags/item/arrows.json'), {'replace': False, 'values': ['animales:flecha_aguila']})
    for set_, mat in (('polar', 'piel_curtida_polar'), ('sabana', 'piel_curtida_sabana'), ('escamas', 'escamas_curtidas'),
                      ('coloso', 'piel_curtida_gruesa'), ('plumas', 'pluma_aguila')):
        escribir(os.path.join(D, 'tags/item/repara_%s.json' % set_), {'values': ['animales:' + mat]})
    escribir(os.path.join(D, 'tags/item/repara_caparazon.json'), {'values': ['animales:trozo_caparazon']})
    escribir(os.path.join(D, 'tags/item/repara_diente.json'), {'values': ['animales:diente_tiburon', 'animales:diente_castor']})
    # cada pieza en su etiqueta de armadura (para encantamientos)
    for etiqueta, pieza in (('head_armor', 'casco'), ('chest_armor', 'peto'), ('leg_armor', 'pantalon'), ('foot_armor', 'botas')):
        vals = ['animales:%s_%s' % (pieza, s) for s in ('polar', 'sabana', 'escamas', 'coloso')]
        if pieza == 'botas':
            vals.append('animales:botas_plumas')
        escribir(os.path.join(MC, 'tags/item/%s.json' % etiqueta), {'replace': False, 'values': vals})


TEXTOS = {
    'block.animales.mesa_curtido': ('Mesa de curtido', 'Tanning Table'),
    'item.animales.mesa_curtido': ('Mesa de curtido', 'Tanning Table'),
    'entity.animales.leona': ('Leona', 'Lioness'),
    'entity.animales.pava_real': ('Pava real', 'Peahen'),
    'entity.animales.reno_nariz_roja': ('Reno de nariz roja', 'Red-Nosed Reindeer'),
    'entity.animales.avestruz_hembra': ('Avestruz hembra', 'Female Ostrich'),
    'effect.animales.sangrado': ('Sangrado', 'Bleeding'),
    'effect.animales.camuflaje': ('Camuflaje', 'Camouflage'),
    'entity.animales.flecha_aguila': ('Flecha de pluma de águila', 'Eagle Feather Arrow'),
    'animales.mesa.uso': ('Usa una piel cruda sobre la mesa para curtirla', 'Use a raw pelt on the table to tan it'),
    'animales.mesa.no_vale': ('Esto no se puede curtir', 'This cannot be tanned'),
    'animales.presa.hecha': ('Presa de castor construida (%s)', 'Beaver dam built (%s)'),
    'animales.presa.deshecha': ('Última presa deshecha', 'Last dam undone'),
    'animales.presa.nada': ('No hay ninguna presa que deshacer', 'There is no dam to undo'),
    'animales.presa.fallo': ('No hay sitio para la presa aquí', 'There is no room for a dam here'),
}


def generar(es, en, escribir, A, D):
    generar_armaduras(A, escribir)
    generar_mesa(A, D, escribir)
    generar_flecha_y_efectos(A)
    generar_recetas(D, escribir)
    generar_etiquetas(D, escribir)
    import funciones
    funciones.generar(A, D, escribir, es, en)
    import cuarta
    TEXTOS.update(cuarta.TEXTOS)
    import naturalista
    TEXTOS.update(naturalista.TEXTOS)
    import espeleologo
    TEXTOS.update(espeleologo.TEXTOS)
    for k, (a, b) in TEXTOS.items():
        es[k] = a
        en[k] = b
