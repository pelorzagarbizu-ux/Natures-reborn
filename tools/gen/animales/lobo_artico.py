"""Lobo ártico (v2): pelaje blanco muy espeso con toques crema y gris perla en el lomo, gorguera grande en cuello y pecho,
cabeza ancha con orejas cortas redondeadas, hocico con labios y nariz negros, ojos ámbar y cola espesa colgando."""
from modelo import C, P
from comun import *
from pintura import pelaje, mezcla, oscurecer, aclarar

BLANCO = hx('f1f0ea'); BLANCO_CL = hx('fbfbf8'); CREMA = hx('e6dfcf'); PERLA = hx('cdd2d4'); PERLA_OS = hx('a9b1b5')
NEGRO = hx('1c1c20'); IRIS = hx('d4a440'); PUPILA = hx('141414'); ROSA = hx('b88a86'); HOC = hx('f1f0ea')
SEMILLA = [0]
# Aspectos: 0 blanco ártico, 1 crema (pelaje de verano), 2 gris de tundra (manto oscuro en el lomo), 3 negro (raro)
TIPOS = [None,
         dict(BLANCO='ebe4d2', BLANCO_CL='f5efe0', CREMA='dccdaa', PERLA='c9b894', PERLA_OS='a8946c'),
         dict(BLANCO='b4b0a6', BLANCO_CL='d2cec4', CREMA='cdc4b0', PERLA='5c5b59', PERLA_OS='4a4948', IRIS='c89a38', HOC='cfcabe'),
         dict(BLANCO='34313a', BLANCO_CL='46424c', CREMA='3c3842', PERLA='1f1d24', PERLA_OS='5a5560', NEGRO='0c0b0e', IRIS='e0b030', HOC='6e6a76')]
BASE = {k: globals()[k] for k in ('BLANCO', 'BLANCO_CL', 'CREMA', 'PERLA', 'PERLA_OS', 'NEGRO', 'IRIS', 'HOC')}


def tipo():
    g = globals()
    t = TIPOS[SEMILLA[0] // 13]
    for k, v in BASE.items():
        g[k] = hx(t[k]) if t and k in t else v


def pelo(lomo=None, base=None, densidad=0.3):
    def f(p, cara, r):
        nonlocal lomo, base
        lomo = lomo or PERLA; base = base or BLANCO
        if cara == 'abajo':
            pelaje(p, r, cara, CREMA, CREMA)
            return
        pelaje(p, r, cara, lomo if cara == 'arriba' else mezcla(lomo, base, 0.6), base, mechon=0.06, densidad=densidad)
    return f


def gorguera(p, cara, r):
    pelaje(p, r, cara, BLANCO_CL, BLANCO, mechon=0.05, densidad=0.4)
    u, v, w, h = r
    if cara in ('frente', 'lado_a', 'lado_b', 'detras'):
        for x in range(u, u + w):
            if p.rng.random() < 0.6:
                p.put(x, v + h - 1, CREMA)


def craneo(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, BLANCO if cara != 'arriba' else PERLA, BLANCO, mechon=0.05)
    if cara == 'frente':
        for x0 in (u + 1, u + w - 3):
            p.put(x0, v + 2, IRIS); p.put(x0 + 1, v + 2, IRIS)
            p.put(x0 + (1 if x0 == u + 1 else 0), v + 2, PUPILA)
            p.put(x0, v + 1, PERLA_OS); p.put(x0 + 1, v + 1, PERLA_OS)    # ceja gris
            p.put(x0 + (0 if x0 == u + 1 else 1), v + 3, NEGRO)            # rabillo oscuro
        p.put(u + w // 2, v, PERLA); p.put(u + w // 2 - 1, v, PERLA)


def hocico(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, HOC, mezcla(HOC, CREMA, 0.5), mechon=0.04)
    if cara == 'frente':
        p.put(u + w // 2, v + 1, PERLA_OS)                 # surco bajo la trufa
        for x in range(u, u + w):
            p.put(x, v + h - 1, NEGRO if x in (u, u + w - 1) else PERLA_OS)
    if cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, NEGRO)
    if cara == 'arriba':
        for x in range(u, u + w):
            p.put(x, v + h - 1 if False else v, BLANCO)


def oreja(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, PERLA, BLANCO)
    if cara == 'frente':
        for x in range(u, u + w):
            for y in range(v + 1, v + h):
                p.put(x, y, ROSA if x == u + w // 2 else CREMA)


def pata(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, BLANCO, CREMA, mechon=0.05)
    if cara == 'frente':
        for x in range(u, u + w):
            p.put(x, v + h - 1, PERLA_OS if (x - u) % 2 else CREMA)


def cola(punta=False):
    def f(p, cara, r):
        pelaje(p, r, cara, PERLA if not punta else PERLA_OS, BLANCO if not punta else PERLA, mechon=0.08, densidad=0.4)
    return f


def modelo():
    tipo()
    cuerpo = P('body', (0, 12.5, 0), cajas=[
        C((-3.7, -3.5, -8), (7, 7, 7), pelo()),               # pecho
        C((-3.4, -3.2, -1), (7, 6, 6), pelo()),               # cintura más fina
        C((-3.6, -3.4, 5), (7, 6, 4), pelo()),                # caderas
        C((-4.8, -4.6, -9.5), (10, 9, 6), gorguera),          # gorguera espesa
        C((-3.5, 3, -9), (7, 2, 4), gorguera),                # pechera colgante
    ], hijos=[
        P('tail', (0, -2.5, 9), (35, 0, 0), cajas=[
            C((-1.5, 0, -1.5), (3, 5, 3), cola()),
            C((-2, 4, -2), (4, 4, 4), cola()),
            C((-1.5, 8, -1.5), (3, 2, 3), cola(True)),
        ]),
    ])
    cabeza = P('head', (0, 10, -9.5), cajas=[
        C((-3.5, -3, -5), (7, 6, 5), craneo),
        C((-4, -1, -4), (1, 4, 3), gorguera), C((3, -1, -4), (1, 4, 3), gorguera),     # mejillas peludas
        C((-1.5, 0, -9), (3, 3, 4), hocico),
        C((-1, -0.5, -9.2), (2, 1, 1), color(NEGRO)),            # trufa
    ], hijos=[
        P('jaw', (0, 3, -5), cajas=[C((-1.5, 0, -4), (3, 1, 4), liso(CREMA))]),
        P('right_ear', (-2.2, -3, -2), (0, 0, -8), cajas=[C((-1, -2, -0.5), (2, 2, 1), oreja, clave='oreja')]),
        P('left_ear', (2.2, -3, -2), (0, 0, 8), cajas=[C((-1, -2, -0.5), (2, 2, 1), oreja, clave='oreja')]),
    ])
    pt = lambda n, x, z: P(n, (x, 16, z), cajas=[
        C((-1.5, -1, -1.5), (3, 4, 3), pelo(PERLA, BLANCO), clave='muslo'),
        C((-1, 2.5, -1), (2, 5, 2), pata, clave='pata'),
        C((-1.3, 7, -1.8), (3, 1, 3), pata, clave='pie'),
    ])
    return P('root', hijos=[
        cuerpo, cabeza,
        pt('right_front_leg', -2.1, -5.5), pt('left_front_leg', 2.1, -5.5),
        pt('right_hind_leg', -2.1, 6.5), pt('left_hind_leg', 2.1, 6.5),
    ])
