"""Oso hormiguero gigante: hocico larguísimo en tubo, gris pardo, banda diagonal negra con borde blanco que va del
pecho a media espalda, patas delanteras claras con 'brazalete' negro y garras enormes (camina sobre los nudillos),
patas traseras oscuras, crin corta en el lomo y una cola enorme como una bandera de pelo largo colgante.
Lengua larga y fina (oculta salvo cuando come)."""
from modelo import C, P
from comun import *
from pintura import pelaje, mezcla, oscurecer, aclarar

GRIS = hx('8a8070'); GRIS_CL = hx('a89e8c'); GRIS_OS = hx('5e564a'); NEGRO = hx('1c1814'); BLANCO = hx('e8e2d2')
CREMA = hx('cfc6b2'); OJO = hx('050505'); GARRA = hx('3a342c'); LENGUA = hx('c85a6a'); PARDO_OS = hx('3e362c')
SEMILLA = [0]
ANCHO = 1.5      # medio ancho de la banda negra
# Tipos: 0 gigante común, 1 del Pantanal (oscuro), 2 del Cerrado (claro y plateado), 3 tamandúa (miel con chaleco negro)
TIPOS = [None,
         dict(GRIS='5c5246', GRIS_CL='7a6e5e', GRIS_OS='3e362c', CREMA='9a8e78', BLANCO='bcb3a0', PARDO_OS='2a241c', PATA_CL='a89c86'),
         dict(GRIS='a8a090', GRIS_CL='c8c0ae', GRIS_OS='7a7264', CREMA='e0d8c4', BLANCO='f0ead8', PARDO_OS='544c40', NEGRO='3a322a', PATA_CL='e4dcc8'),
         dict(GRIS='c8a672', GRIS_CL='dec08c', GRIS_OS='a88858', CREMA='e0c896', BLANCO='e0c896', NEGRO='1c1814', PARDO_OS='7a5e38', PATA_CL='d8bc88', ANCHO=3.2)]
BASE = {k: globals()[k] for k in ('GRIS', 'GRIS_CL', 'GRIS_OS', 'CREMA', 'BLANCO', 'PARDO_OS', 'NEGRO', 'ANCHO')}
BASE['PATA_CL'] = CREMA


def tipo():
    g = globals()
    t = TIPOS[SEMILLA[0] // 13]
    for k, v in BASE.items():
        g[k] = (hx(t[k]) if k != 'ANCHO' else t[k]) if t and k in t else v
    g['PATA_CL'] = hx(t['PATA_CL']) if t else CREMA


def solo(especies, pintar):
    """Caja que solo existe en algunas especies (todas comparten la forma)."""
    def f(p, c, r):
        if SEMILLA[0] // 13 in especies:
            pintar(p, c, r)
    f.invisible = lambda: SEMILLA[0] // 13 not in especies
    return f


def lomo(p, cara, r):
    """Cuerpo con la banda negra diagonal bordeada de blanco en los lados."""
    pelaje(p, r, cara, GRIS, GRIS_CL, mechon=0.14, densidad=0.35)
    u, v, w, h = r
    if cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):
            k = (x - u) if cara == 'lado_a' else (u + w - 1 - x)   # 0 en la parte delantera
            # la banda baja desde el pecho (abajo delante) hasta media espalda (arriba detrás)
            centro = (h - 1) - k * (h / (w * 0.75))
            for y in range(v, v + h):
                d = (y - v) - centro
                if -ANCHO <= d <= ANCHO:
                    p.put(x, y, NEGRO)
                elif ANCHO < d <= ANCHO + 1 or -ANCHO - 1 <= d < -ANCHO:
                    p.put(x, y, BLANCO)
    elif cara == 'frente':
        for x in range(u, u + w):
            for y in range(v + h // 2, v + h):
                p.put(x, y, NEGRO if abs(x - u - w / 2) > 1 else BLANCO)
    elif cara == 'arriba':
        for y in range(v, v + h):
            p.put(u + w // 2, y, PARDO_OS)


def crin(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        alto = p.rng.randrange(1, h + 1)
        for y in range(v, v + h):
            p.put(x, y, (GRIS_OS if p.rng.random() > 0.3 else GRIS) if v + h - 1 - y < alto else TRANSP)


def cabeza_p(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, GRIS_CL, GRIS, mechon=0.06)
    if cara in ('lado_a', 'lado_b'):
        x = u + 1 if cara == 'lado_a' else u + w - 2
        p.put(x, v + 1, OJO)


def hocico(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, GRIS_CL, CREMA, mechon=0.05)
    if cara == 'frente':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, NEGRO)
    elif cara in ('lado_a', 'lado_b'):
        x = u if cara == 'lado_a' else u + w - 1
        for y in range(v, v + h):
            p.put(x, y, PARDO_OS)


def oreja(p, cara, r):
    pelaje(p, r, cara, GRIS, GRIS)


def pata_d(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, PATA_CL, BLANCO, mechon=0.06)
    if cara in ('frente', 'detras', 'lado_a', 'lado_b'):
        for x in range(u, u + w):         # brazalete negro en la muñeca
            for y in range(v + h - 3, v + h - 1):
                p.put(x, y, NEGRO)


def pata_t(p, cara, r):
    pelaje(p, r, cara, GRIS_OS, PARDO_OS, mechon=0.08)


def garra(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, GARRA if (x - u) % 2 == 0 else oscurecer(GARRA, 0.3))


def cola(p, cara, r):
    pelaje(p, r, cara, GRIS_OS, GRIS, mechon=0.2, densidad=0.4)


def flecos(p, cara, r):
    """Pelo largo colgante de la cola: flecos oscuros irregulares."""
    u, v, w, h = r
    for x in range(u, u + w):
        largo = p.rng.randrange(max(1, h - 3), h + 1)
        for y in range(v, v + h):
            p.put(x, y, (PARDO_OS if p.rng.random() > 0.25 else GRIS_OS) if y - v < largo else TRANSP)


def lengua(p, cara, r):
    p.liso(r, cara, LENGUA)


OJOS = dict(modo='lado', iris='b89040', desde=1)


def modelo():
    tipo()
    cuerpo = P('body', (0, 12, 0), cajas=[
        C((-3.5, -4, -8), (7, 8, 9), lomo),
        C((-3.2, -3.8, 1), (6, 7, 6), lambda p, c, r: pelaje(p, r, c, GRIS, GRIS_CL, mechon=0.14, densidad=0.35), clave='grupa'),
    ], hijos=[
        P('mane', (0, -4, -8), cajas=[C((0, -2, 0), (0, 2, 14), solo((0, 1, 2), crin), clave='crin')]),
        P('tail', (0, -2.5, 7), (-20, 0, 0), cajas=[
            C((-2, -1.5, 0), (4, 3, 9), cola),
            C((0, 1.5, 0), (0, 6, 10), solo((0, 1, 2), flecos), clave='flecos'),
        ]),
    ])
    cabeza = P('head', (0, 10, -8), (20, 0, 0), cajas=[
        C((-2, -2, -4), (4, 4, 4), cabeza_p),
        C((-1, -1, -11), (2, 2, 7), hocico),
    ], hijos=[
        P('tongue', (0, 0.6, -10.8), cajas=[C((-0.5, -0.3, -6), (1, 0, 6), lengua)]),
        P('right_ear', (-1.8, -2, -1), cajas=[C((-1, -1, 0), (1, 1, 1), oreja, clave='oreja')]),
        P('left_ear', (1.8, -2, -1), cajas=[C((0, -1, 0), (1, 1, 1), oreja, clave='oreja')]),
    ])
    pdl = lambda n, x: P(n, (x, 14, -5.5), cajas=[
        C((-1.5, 0, -1.5), (3, 9, 3), pata_d, clave='pd'),
        C((-1.5, 9, -1), (3, 1, 3), garra, clave='nudillos'),
        C((-1.5, 8.5, 1.5), (3, 1, 1), garra, clave='garra'),     # garras dobladas hacia atrás
    ])
    ptl = lambda n, x: P(n, (x, 14, 5), cajas=[
        C((-1.5, 0, -1.5), (3, 9, 3), pata_t, clave='pt'),
        C((-1.5, 9, -2.5), (3, 1, 4), garra, clave='pie'),
    ])
    return P('root', hijos=[cuerpo, cabeza, pdl('right_front_leg', -2.2), pdl('left_front_leg', 2.2),
                            ptl('right_hind_leg', -2.2), ptl('left_hind_leg', 2.2)])
