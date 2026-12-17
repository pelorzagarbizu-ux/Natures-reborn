"""Jirafa (v2): manchas poligonales reticuladas, cruz alta y grupa caída, cuello que se afina, cabeza alargada,
osiconos con penacho negro, crin corta, rodillas marcadas y cola con borla negra."""
from modelo import C, P
from comun import *
from pintura import voronoi, pelaje, mezcla, oscurecer

CREMA = hx('f3e3bd'); CREMA_OS = hx('e1cc9c')
MANCHAS = [hx('a8571f'), hx('b9672a'), hx('94481a'), hx('a95e26')]
MANCHA_OS = hx('6e3412'); CRIN = hx('5a2c10'); PEZUNA = hx('2e241c'); OJO = hx('120c08'); PESTANA = hx('3a2414')
HOCICO = hx('dcc49a'); HOCICO_OS = hx('b39a72'); NEGRO = hx('1c1410')


SEMILLA = [0]
OCULTAR = ('tongue',)
# fondo, manchas, ancho de la línea, ¿bordes dentados?
TIPOS = [(None, None, 1.0, False),                                                  # del norte: manchas grandes, líneas beige
         ('fbf4e2', ['7c2f14', '8a3818', '6d2810', '843418'], 0.7, False),           # reticulada: rojo oscuro y red blanca fina
         ('ecd29a', ['4a2a14', '573219', '3f220f', '502d16'], 1.1, True)]           # masái: chocolate, con forma de hoja


def pintar_manchas(p, r, cara, tam, borde, sem):
    fondo, tonos, ancho, dentado = TIPOS[SEMILLA[0] // 13]
    base = CREMA if fondo is None else hx(fondo)
    col = MANCHAS if tonos is None else [hx(t) for t in tonos]
    voronoi(p, r, cara, base, col, tam=tam, borde=borde * ancho, semilla=sem)
    if dentado:   # bordes rotos, como hojas de parra
        u, v, w, h = r
        for x in range(u, u + w):
            for y in range(v, v + h):
                if p.rng.random() < 0.16:
                    p.put(x, y, base)


def manchas(tam=4.5, sem=0):
    def f(p, cara, r):
        if cara == 'abajo':
            pelaje(p, r, cara, CREMA, CREMA)
            return
        pintar_manchas(p, r, cara, tam, 1, sem)
    return f


def pata(p, cara, r):
    """Manchas arriba que se hacen pequeñas y desaparecen hacia abajo; pezuña oscura."""
    u, v, w, h = r
    pintar_manchas(p, r, cara, 3.5, 0.8, u + v)
    for x in range(u, u + w):
        for y in range(v, v + h):
            k = (y - v) / max(1, h - 1)
            if k > 0.45 and p.rng.random() < (k - 0.35) * 1.8:
                p.put(x, y, CREMA if p.rng.random() > 0.15 else CREMA_OS)
            if y >= v + h - 2:
                p.put(x, y, PEZUNA)
            elif y == v + int(h * 0.55):
                p.put(x, y, CREMA_OS)          # rodilla


def cabeza_pinta(p, cara, r):
    u, v, w, h = r
    if cara in ('lado_a', 'lado_b'):
        pintar_manchas(p, r, cara, 2.5, 1, 77)
        x = u + w - 2 if cara == 'lado_a' else u + 1
        p.put(x, v + 1, OJO); p.put(x, v, PESTANA)
        for xx in range(u, u + w):
            p.put(xx, v + h - 1, CREMA)
    elif cara == 'frente':
        pelaje(p, r, cara, CREMA, CREMA_OS)
        p.put(u + w // 2, v, MANCHA_OS)
    else:
        pelaje(p, r, cara, CREMA_OS, CREMA_OS)
        if cara == 'arriba':
            p.put(u + w // 2, v + h // 2, MANCHA_OS)


def hocico(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, HOCICO, HOCICO_OS, mechon=0.05)
    if cara == 'frente':
        p.put(u, v, MANCHA_OS); p.put(u + w - 1, v, MANCHA_OS)
        for x in range(u, u + w):
            p.put(x, v + h - 1, HOCICO_OS)


def osicono(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, NEGRO if (y - v) < 1 or cara == 'arriba' else CREMA_OS)


def borla(p, cara, r):
    pelaje(p, r, cara, NEGRO, hx('2e2018'), mechon=0.1)


def modelo():
    cabeza = P('head', (0, -11.5, 0), (-30, 0, 0), cajas=[
        C((-2.5, -3.5, -4), (5, 4.5, 5), cabeza_pinta),
        C((-2, -2.5, -9), (4, 3.5, 5), cabeza_pinta),                  # cara alargada
        C((-1.8, -1.5, -10.5), (4, 3, 2), hocico),                      # morro
        C((-1.8, -5.5, -1.5), (1, 2, 1), osicono), C((0.8, -5.5, -1.5), (1, 2, 1), osicono),
        C((-0.5, -4, -4.5), (1, 1, 2), lambda p, c, r: pelaje(p, r, c, MANCHA_OS, MANCHA_OS)),    # bulto frontal
    ], hijos=[
        P('jaw', (0, 1, -6), cajas=[C((-1.5, 0, -4.5), (3, 1, 4), liso(HOCICO_OS))], hijos=[
            P('tongue', (0, 0, -0.5), cajas=[C((-0.5, -0.4, -4), (1, 1, 4), liso(hx('5a3a6e')), clave='lengua')]),
        ]),
        P('right_ear', (-2.5, -3, 0), (0, 0, -80), cajas=[C((-0.5, -3, -1), (1, 3, 2), lambda p, c, r: pelaje(p, r, c, CREMA, CREMA_OS), clave='oreja')]),
        P('left_ear', (2.5, -3, 0), (0, 0, 80), cajas=[C((-0.5, -3, -1), (1, 3, 2), lambda p, c, r: pelaje(p, r, c, CREMA, CREMA_OS), clave='oreja')]),
    ])
    cuello = P('neck', (0, -4, -6.5), (22, 0, 0), cajas=[
        C((-2.5, -11, -2.5), (5, 11, 5), manchas(5, 1)),
        C((0, -11, 2.5), (0, 11, 2), plano_recortado(CRIN, MANCHA_OS, 0.85)),
    ], hijos=[
        P('neck_upper', (0, -10.5, 0), cajas=[
            C((-2, -12, -2), (4, 12, 4), manchas(4.5, 2)),
            C((0, -12, 2), (0, 12, 2), plano_recortado(CRIN, MANCHA_OS, 0.85)),
        ], hijos=[cabeza]),
    ])
    cuerpo = P('body', (0, 2.5, 0), (-9, 0, 0), cajas=[
        C((-4.5, -5.5, -8), (9, 10, 8), manchas(6.5, 3)),             # cruz alta y pecho
        C((-4, -4.5, 0), (8, 9, 8), manchas(6.5, 4)),                 # grupa más baja
        C((-3, 3.5, -6), (6, 2, 10), manchas(6, 5)),                  # vientre
    ], hijos=[
        cuello,
        P('tail', (0, -3.5, 8), (18, 0, 0), cajas=[
            C((-0.5, 0, -0.5), (1, 10, 1), lambda p, c, r: pelaje(p, r, c, CREMA_OS, MANCHA_OS)),
            C((-1, 9, -1), (2, 5, 2), borla),
        ]),
    ])
    pt = lambda n, x, z, y: P(n, (x, y, z), cajas=[
        C((-1.5, 0, -1.5), (3, 6, 3), manchas(3.5, 7), clave='muslo%d' % y),
        C((-1, 5.5, -1), (2, 24 - y - 5, 2), pata, clave='pata%d' % (24 - y)),
    ])
    return P('root', hijos=[
        cuerpo,
        pt('right_front_leg', -2.5, -5.5, 6), pt('left_front_leg', 2.5, -5.5, 6),
        pt('right_hind_leg', -2.3, 5.5, 7.5), pt('left_hind_leg', 2.3, 5.5, 7.5),
    ])
