"""Gibón (Hylobates lar): simio pequeño y ágil de brazos larguísimos, sin cola, pelaje denso con un aro blanco alrededor de la cara y manos y pies claros.
Variantes: negro de manos blancas, pardo canela, plateado y blanco crema (raro)."""
from modelo import C, P
from comun import *
from pintura import pelaje, mezcla, oscurecer, aclarar, TRANSP

SEMILLA = [0]
BASE = dict(PELO='22201e', PELO_OS='121010', PELO_CL='3a3632', VIENTRE='2a2826', CARA='1e1a18', CARA_OS='100c0c', LABIO='4a3a38',
            MANO='ece6d8', OJO='2a1608', BARBA='22201e', ARO='f0ece0')
TIPOS = [None,
         dict(PELO='8a6a42', PELO_OS='5e4428', PELO_CL='b08a58', VIENTRE='a08258', MANO='d8c8a0', BARBA='8a6a42', ARO='f4ead0', CARA='2a2018'),
         dict(PELO='8a8c92', PELO_OS='5a5c64', PELO_CL='b8bac0', VIENTRE='a0a2a8', MANO='e8eaee', BARBA='8a8c92', ARO='f4f4f6', CARA='26262a'),
         dict(PELO='eadcc0', PELO_OS='c8b898', PELO_CL='f6ecd8', VIENTRE='e0d2b4', MANO='faf2e0', BARBA='eadcc0', ARO='ffffff', CARA='4a3c34', OJO='3a2010')]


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


def pelo(p, cara, r):
    pelaje(p, r, cara, PELO, PELO_CL, mechon=0.12, densidad=0.3)


def lomo_c(p, cara, r):
    pelaje(p, r, cara, PELO_OS, PELO, mechon=0.14, densidad=0.3)


def vientre_c(p, cara, r):
    pelaje(p, r, cara, VIENTRE, PELO_CL, mechon=0.1, densidad=0.3)


def cara_c(p, cara, r):
    u, v, w, h = r
    if cara == 'frente':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, ARO if (y - v < 1 or x in (u, u + w - 1)) else CARA)
        for x, fuera in ((u + 1, u), (u + w - 2, u + w - 1)):
            p.put(x, v + 1, OJO)
            p.put(fuera, v + 1, hx('e8dccc'))
            p.put(x, v + 2, CARA_OS)
    elif cara == 'arriba':
        pelaje(p, r, cara, PELO, PELO_CL, mechon=0.14, densidad=0.35)
    else:
        pelaje(p, r, cara, PELO, PELO_CL, mechon=0.14, densidad=0.35)
        if cara in ('lado_a', 'lado_b'):
            for y in range(v, v + 2):
                p.put(u + (w - 1 if cara == 'lado_a' else 0), y, ARO)
            x = u if cara == 'lado_a' else u + w - 1
            for y in range(v + 2, v + h):
                p.put(x, y, CARA_OS)


def hocico_c(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, CARA if p.rng.random() > 0.12 else CARA_OS)
    if cara == 'frente':
        p.put(u + 1, v, CARA_OS); p.put(u + w - 2, v, CARA_OS)     # fosas
        for x in range(u + 1, u + w - 1):
            p.put(x, v + h - 1, LABIO)


def ceja_c(p, cara, r):
    p.liso(r, cara, CARA_OS)


def labio_c(p, cara, r):
    p.liso(r, cara, LABIO)


def oreja_c(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, CARA if (cara == 'frente' and 0 < y - v < h - 1) else mezcla(CARA, PELO, 0.4))


def barba_c(p, cara, r):
    pelaje(p, r, cara, BARBA, mezcla(BARBA, CARA, 0.3), mechon=0.15, densidad=0.4)


def mano_c(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, MANO if p.rng.random() > 0.15 else oscurecer(MANO, 0.15))


def dedo_c(p, cara, r):
    p.liso(r, cara, oscurecer(MANO, 0.1))


def modelo():
    tipo()
    cuerpo = P('body', (0, 17, 0), (20, 0, 0), cajas=[
        C((-3, -8, -2), (6, 8, 4), pelo, clave='tronco'),
        C((-3.5, -8.8, -2), (7, 2, 4), pelo, clave='hombros'),
        C((-2, -4, -2.9), (4, 4, 1), vientre_c, clave='barriga'),
        C((-2.5, -8.8, -1.5), (5, 1, 3), lomo_c, clave='lomo'),
    ])
    cabeza = P('head', (0, 9.2, -1), cajas=[
        C((-2, -4, -2), (4, 4, 4), cara_c, clave='craneo'),
        C((-2, -4, -2.9), (4, 1, 1), ceja_c, clave='ceja'),
        C((-1.5, -2, -3.4), (3, 2, 1), hocico_c, clave='hocico'),
        C((-1, -0.4, -3.2), (2, 1, 1), labio_c, clave='labio'),
        C((-1, 0, -2.5), (2, 1, 2), barba_c, clave='barbilla'),
        C((-2.5, -4.6, -2), (5, 1, 4), pelo, clave='copete'),
        C((-2.5, -3, -1), (1, 3, 3), pelo, clave='patilla'), C((1.5, -3, -1), (1, 3, 3), pelo, clave='patilla'),
    ], hijos=[
        P('right_ear', (-2, -2, 0), cajas=[C((-1, -1, -0.5), (1, 2, 1), oreja_c, clave='oreja')]),
        P('left_ear', (2, -2, 0), cajas=[C((0, -1, -0.5), (1, 2, 1), oreja_c, clave='oreja')]),
    ])

    def brazo(n, x, lado):
        return P(n, (x, 9.6, -1), cajas=[
            C((-1, -1, -1), (2, 7, 2), pelo, clave='brazo'),
            C((-1, 6, -1), (2, 7, 2), pelo, clave='antebrazo'),
            C((-1.5, 12, -1.5), (3, 2, 3), mano_c, clave='palma'),
            C((-1.5, 14, -1), (1, 2, 1), dedo_c, clave='dedo'),
            C((-0.5, 14, -1), (1, 2, 1), dedo_c, clave='dedo'),
            C((0.5, 14, -1), (1, 2, 1), dedo_c, clave='dedo'),
        ])

    def pierna(n, x):
        return P(n, (x, 17.5, 1), cajas=[
            C((-1.5, 0, -1.5), (3, 3, 3), pelo, clave='muslo'),
            C((-1, 3, -1), (2, 2, 2), pelo, clave='pierna'),
            C((-1.5, 5, -2), (3, 1, 3), mano_c, clave='pie'),
        ])
    return P('root', hijos=[cuerpo, cabeza, brazo('right_arm', -4, -1), brazo('left_arm', 4, 1),
                            pierna('right_leg', -2), pierna('left_leg', 2)])
