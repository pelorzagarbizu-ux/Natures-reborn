"""Chimpancé: pelo negro corto, cara desnuda rosada clara con cejas marcadas, orejas grandes salientes,
brazos largos, nudillos al suelo. Variantes: común, de cara oscura, anciano canoso y bonobo (raro)."""
from modelo import C, P
from comun import *
from pintura import pelaje, mezcla, oscurecer, aclarar, TRANSP

SEMILLA = [0]
BASE = dict(PELO='1e1a18', PELO_OS='100d0c', PELO_CL='33292a', VIENTRE='2a2422', CARA='c8a08a', CARA_OS='a07a64', LABIO='b07068',
            MANO='b08e7c', OJO='1a0e08', BARBA='1e1a18', PALO='6a4a2a')
TIPOS = [None,
         dict(CARA='4a3a34', CARA_OS='30241f', LABIO='6a4a44', MANO='3a2e2a', PELO='241a16', PELO_OS='140e0c', PELO_CL='3c2c24'),
         dict(PELO='4a4644', PELO_OS='2a2624', PELO_CL='7a7672', VIENTRE='6a6662', CARA='b08e7c', CARA_OS='8a6a5a', MANO='8a6e60', BARBA='d8d4cc'),
         dict(PELO='141010', PELO_OS='080606', PELO_CL='241c1c', VIENTRE='1c1818', CARA='2a2020', CARA_OS='1a1212', LABIO='d07a80', MANO='2a2020', BARBA='141010')]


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
                p.put(x, y, PELO if y - v < 1 else CARA)
        for x in (u + 1, u + w - 2):
            p.put(x, v + 2, OJO)
            p.put(x, v + 1, CARA_OS)
    elif cara == 'arriba':
        pelaje(p, r, cara, PELO, PELO_CL, mechon=0.14, densidad=0.35)
    else:
        pelaje(p, r, cara, PELO, PELO_CL, mechon=0.14, densidad=0.35)
        if cara in ('lado_a', 'lado_b'):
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


def palo_c(p, cara, r):
    p.liso(r, cara, PALO)


def modelo():
    tipo()
    cuerpo = P('body', (0, 17.5, 0), (30, 0, 0), cajas=[
        C((-4, -9, -2.5), (8, 9, 5), pelo, clave='tronco'),
        C((-4.5, -9.8, -2.5), (9, 3, 5), pelo, clave='hombros'),
        C((-3, -5, -3.4), (6, 5, 1), vientre_c, clave='barriga'),
        C((-3.5, -9.8, -2), (7, 1, 4), lomo_c, clave='lomo'),
        C((-3.5, -3, 2.4), (7, 4, 1), lomo_c, clave='grupa'),
    ])
    cabeza = P('head', (0, 8.85, -1.5), cajas=[
        C((-2.5, -5, -2.5), (5, 5, 5), cara_c, clave='craneo'),
        C((-2.5, -4.4, -3.4), (5, 1, 1), ceja_c, clave='ceja'),
        C((-2, -3.5, -4.5), (4, 3, 2), hocico_c, clave='hocico'),
        C((-1.5, -0.8, -4.3), (3, 1, 1), labio_c, clave='labio'),
        C((-1.5, 0, -3.5), (3, 1, 2), barba_c, clave='barbilla'),
        C((-3, -5.6, -2.5), (6, 1, 5), pelo, clave='copete'),
    ], hijos=[
        P('right_ear', (-2.5, -2.5, 0), cajas=[C((-2, -1.5, -0.5), (2, 3, 1), oreja_c, clave='oreja')]),
        P('left_ear', (2.5, -2.5, 0), cajas=[C((0, -1.5, -0.5), (2, 3, 1), oreja_c, clave='oreja')]),
    ])

    def brazo(n, x, lado):
        hijos = [P('stick', (0, 11, -1), (80, 0, 0), cajas=[C((-0.5, -0.5, -5), (1, 1, 5), palo_c)])] if lado > 0 else []
        return P(n, (x, 10, -1.25), cajas=[
            C((-1.5, -1, -1.5), (3, 6, 3), pelo, clave='brazo'),
            C((-1, 4.5, -1), (2, 5, 2), pelo, clave='antebrazo'),
            C((-1.5, 9, -1), (3, 2, 2), mano_c, clave='palma'),
            C((-1.5, 11, -1), (1, 2, 1), dedo_c, clave='dedo'),
            C((-0.5, 11, -1), (1, 2, 1), dedo_c, clave='dedo'),
            C((0.5, 11, -1), (1, 2, 1), dedo_c, clave='dedo'),
        ], hijos=hijos)

    def pierna(n, x):
        return P(n, (x, 17, 1), cajas=[
            C((-1.5, 0, -1.5), (3, 4, 3), pelo, clave='muslo'),
            C((-1, 3.5, -1), (2, 2.5, 2), pelo, clave='pierna'),
            C((-1.5, 6, -2.5), (3, 1, 4), mano_c, clave='pie'),
        ])
    return P('root', hijos=[cuerpo, cabeza, brazo('right_arm', -5, -1), brazo('left_arm', 5, 1),
                            pierna('right_leg', -2.5), pierna('left_leg', 2.5)])
