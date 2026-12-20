"""Cigüeña blanca (Ciconia ciconia): plumaje blanco con las plumas de vuelo negras, cuello largo y fino, pico rojo largo y recto,
ojo con piel negra alrededor, plumas colgando en el pecho y patas largas rojas. Variantes: blanca, negra (oscura con la barriga
blanca), de pico amarillo (cara roja desnuda, tinte rosado) y oriental (pico negro, anillo rojo en el ojo; rara)."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar, TRANSP
from pinceles2 import plumon

SEMILLA = [0]
BASE = dict(BLANCO='f8f6f2', BLANCO2='fffdfa', NEGRO='1a1616', ALA='f4f2ee', CUELLO='f8f6f2', VIENTRE='f8f6f2', CABEZA='fcfaf6',
            PICO='d83a2a', PICO_OSC='b02818', PATA='d84a3a', PATA2='b83428', PIEL='1a1414', OJO='140e0e', ANILLO_OJO='1a1414', PUNTA='1a1616')
TIPOS = [None,
         dict(BLANCO='24242c', BLANCO2='3a3c46', ALA='24242c', CUELLO='2a2c34', VIENTRE='f4f2ee', CABEZA='2a2c34', NEGRO='101014', PUNTA='101014',
              PICO='c8302a', PICO_OSC='a02420', PATA='c8302a', PATA2='a02420', PIEL='c8302a', ANILLO_OJO='c8302a'),
         dict(BLANCO='f6ece8', BLANCO2='fff8f4', ALA='f2e0dc', CUELLO='f6ece8', VIENTRE='f6ece8', CABEZA='d4402c', NEGRO='1a1616', PUNTA='1a1616',
              PICO='e8c040', PICO_OSC='c89a28', PATA='d8706a', PATA2='b85450', PIEL='d4402c', ANILLO_OJO='d4402c'),
         dict(PICO='221e1e', PICO_OSC='141010', PIEL='d83a2a', ANILLO_OJO='d83a2a', BLANCO='fafaf8', ALA='f6f6f4')]


def tipo():
    g = globals()
    d = dict(BASE)
    t = TIPOS[SEMILLA[0] // 13]
    if t:
        d.update(t)
    for k, v in d.items():
        g[k] = hx(v)


def restaurar():
    globals().update({k: hx(v) for k, v in BASE.items()})


def plumas(p, cara, r, base, claro=None):
    plumon(p, r, cara, base, oscurecer(base, 0.1), claro or aclarar(base, 0.05))


def cuerpo_l(p, cara, r):
    plumas(p, cara, r, BLANCO, BLANCO2)


def vientre_l(p, cara, r):
    plumas(p, cara, r, VIENTRE)


def cuello_l(p, cara, r):
    plumas(p, cara, r, CUELLO)


def pecho_l(p, cara, r):
    u, v, w, h = r
    plumas(p, cara, r, CUELLO, BLANCO2)
    for x in range(u, u + w):
        if (x - u) % 2 == 0:
            p.put(x, v + h - 1, oscurecer(CUELLO, 0.2))           # puntas de las plumas colgantes


def cabeza_l(p, cara, r):
    u, v, w, h = r
    plumas(p, cara, r, CABEZA)
    if cara in ('lado_a', 'lado_b'):
        xf = u + w - 2 if cara == 'lado_a' else u + 1
        d = 1 if cara == 'lado_a' else -1                                   # hacia el pico
        for dx, dy in ((0, 0), (0, 2), (d, 1), (d, 0), (d, 2)):
            p.put(xf + dx, v + dy, ANILLO_OJO)                              # piel desnuda alrededor del ojo
        p.put(xf, v + 1, ANILLO_OJO)
        p.put(xf, v + 1, OJO)
    elif cara == 'frente':
        p.put(u, v + 1, OJO); p.put(u + w - 1, v + 1, OJO)
        p.put(u, v + 2, ANILLO_OJO); p.put(u + w - 1, v + 2, ANILLO_OJO)


def pico_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, PICO if p.rng.random() > 0.12 else PICO_OSC)
    if cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, PICO_OSC)                         # borde de abajo más oscuro
    if cara == 'frente':
        p.put(u, v + 1, NEGRO); p.put(u + w - 1, v + 1, NEGRO)      # fosas nasales


def ala_l(p, cara, r):
    plumas(p, cara, r, ALA, BLANCO2)


def ala_negra(p, cara, r):
    u, v, w, h = r
    plumon(p, r, cara, NEGRO, oscurecer(NEGRO, 0.4), mezcla(NEGRO, hx('ffffff'), 0.12))


def pata_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, PATA if (y - v) % 3 else PATA2)


def pie_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, PATA if (x + y) % 3 else PATA2)


def cola_l(p, cara, r):
    plumas(p, cara, r, mezcla(BLANCO, NEGRO, 0.1))


def modelo():
    tipo()
    cuerpo = P('body', (0, 9, 0), (-10, 0, 0), cajas=[
        C((-3, -3, -5), (6, 6, 10), cuerpo_l, clave='tronco'),
        C((-2.5, 2.5, -4), (5, 1, 8), vientre_l, clave='panza'),
        C((-2.5, -3.5, -4), (5, 1, 7), cuerpo_l, clave='lomo'),
    ], hijos=[
        P('right_wing', (-3, -2, -4), cajas=[
            C((-1, 0, -1), (1, 3, 10), ala_l, clave='ala'),
            C((-1, 2.5, 0), (1, 2, 9), ala_negra, clave='ala_neg'),
        ]),
        P('left_wing', (3, -2, -4), cajas=[
            C((0, 0, -1), (1, 3, 10), ala_l, clave='ala'),
            C((0, 2.5, 0), (1, 2, 9), ala_negra, clave='ala_neg'),
        ]),
        P('tail', (0, -2, 4), (-15, 0, 0), cajas=[C((-2, 0, 0), (4, 1, 4), cola_l, clave='cola')]),
    ])
    cuello = P('neck', (0, 7, -4), (-5, 0, 0), cajas=[
        C((-1, -7, -1), (2, 7, 2), cuello_l, clave='cuello'),
        C((-2, -2.5, -2), (4, 3, 2), pecho_l, clave='pecho'),         # plumas colgantes del pecho
    ], hijos=[
        P('head', (0, -6.5, 0), (5, 0, 0), cajas=[
            C((-1.5, -2, -2), (3, 3, 3), cabeza_l, clave='craneo'),
            C((-1, -1.5, 0.5), (2, 2, 1), cuello_l, clave='nuca'),
        ], hijos=[
            P('beak', (0, -0.5, -2), (8, 0, 0), cajas=[
                C((-1, -1, -5), (2, 2, 5), pico_l, clave='pico'),
                C((-0.5, -0.5, -9), (1, 1, 4), pico_l, clave='punta'),
            ]),
        ]),
    ])
    pata = lambda n, x: P(n, (x, 10, 0.5), cajas=[
        C((-0.5, 0, -0.5), (1, 7, 1), pata_l, clave='muslo'),
        C((-0.5, 7, -0.5), (1, 7, 1), pata_l, clave='tibia'),
        C((-1.5, 14, -2.5), (3, 1, 4), pie_l, clave='pie'),
    ])
    return P('root', hijos=[cuerpo, cuello, pata('right_leg', -2), pata('left_leg', 2)])
