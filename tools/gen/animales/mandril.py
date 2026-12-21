"""Mandril (Mandrillus sphinx): el mayor de los monos, pelaje oliváceo pardo, hocico largo con franja roja en la nariz y crestas azules en las mejillas,
barba amarilla anaranjada, cola corta y nalgas coloridas. Variantes: macho adulto, hembra (más apagada), joven de colores pálidos y oscuro (raro)."""
from modelo import C, P
from comun import *
from pintura import pelaje, mezcla, oscurecer, aclarar, TRANSP

SEMILLA = [0]
BASE = dict(PELO='5a4c30', PELO_OS='3a301c', PELO_CL='8a7a4c', VIENTRE='b0a888', CARA='1a1618', CARA_OS='0e0a0c', LABIO='7a1c24',
            MANO='3a3236', OJO='2a1608', BARBA='e0a838', NARIZ='d01c24', CRESTA='2a5ccc', NALGA='c02a4a')
TIPOS = [None,
         dict(PELO='6a5c44', PELO_OS='4a3e2c', PELO_CL='988c6c', VIENTRE='c0b8a0', NARIZ='7a2a30', CRESTA='5a6a8c', BARBA='d8c4a0', NALGA='8a4a50', CARA='2a2428'),
         dict(PELO='7a6c4c', PELO_OS='584a30', PELO_CL='a89868', VIENTRE='d0c8a8', NARIZ='e0505a', CRESTA='7a9ae0', BARBA='f0d890', NALGA='d86a7a', CARA='3a3236'),
         dict(PELO='2c2418', PELO_OS='181008', PELO_CL='4a3c24', VIENTRE='5a5040', NARIZ='a01824', CRESTA='1a3c9a', BARBA='b88420', NALGA='8a1830', CARA='100c0e')]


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
                p.put(x, y, PELO_OS if y - v < 1 else CARA)
        for x, fuera in ((u + 1, u), (u + w - 2, u + w - 1)):
            p.put(x, v + 1, OJO)
            p.put(fuera, v + 1, hx('d8c8a0'))
            p.put(x, v + 2, CARA_OS)
        p.put(u + w // 2, v + 3, NARIZ)
    elif cara == 'arriba':
        pelaje(p, r, cara, PELO_OS, PELO, mechon=0.14, densidad=0.35)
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
            p.put(x, y, CARA if p.rng.random() > 0.15 else CARA_OS)
    if cara == 'frente':
        for y in range(v, v + h - 1):
            p.put(u + w // 2 - 1, y, NARIZ); p.put(u + w // 2, y, NARIZ)       # franja roja de la nariz
        for x in range(u + 1, u + w - 1):
            p.put(x, v + h - 1, LABIO)
    elif cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):
            for y in range(v, v + h - 1):
                p.put(x, y, CRESTA if (x - u) % 2 == 0 else mezcla(CRESTA, CARA, 0.5))       # crestas azules acanaladas


def nalga_c(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, NALGA if (cara in ('frente', 'detras') and (x - u) % 3 != 1) else mezcla(NALGA, PELO, 0.5))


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
    cuerpo = P('body', (0, 17.5, 0), (30, 0, 0), cajas=[
        C((-4, -9, -2.5), (8, 9, 5), pelo, clave='tronco'),
        C((-4.5, -9.8, -2.5), (9, 3, 5), pelo, clave='hombros'),
        C((-3, -5, -3.4), (6, 5, 1), vientre_c, clave='barriga'),
        C((-3.5, -9.8, -2), (7, 1, 4), lomo_c, clave='lomo'),
        C((-3.5, -3, 2.4), (7, 4, 1), nalga_c, clave='grupa'),
    ], hijos=[
        P('tail', (0, -2.5, 2.5), (-60, 0, 0), cajas=[C((-1, -3, -1), (2, 3, 2), pelo, clave='cola')]),
    ])
    cabeza = P('head', (0, 8.85, -1.5), cajas=[
        C((-2.5, -5, -2.5), (5, 5, 5), cara_c, clave='craneo'),
        C((-2.5, -5, -3.4), (5, 1, 1), ceja_c, clave='ceja'),
        C((-2, -3, -5.5), (4, 3, 3), hocico_c, clave='hocico'),
        C((-1.5, -0.8, -5.3), (3, 1, 1), labio_c, clave='labio'),
        C((-1.5, 0, -4.5), (3, 2, 3), barba_c, clave='barbilla'),
        C((-3, -5.6, -2.5), (6, 1, 5), pelo, clave='copete'),
        C((-3, -3, -2), (1, 4, 4), pelo, clave='patilla'), C((2, -3, -2), (1, 4, 4), pelo, clave='patilla'),
    ], hijos=[
        P('right_ear', (-2.5, -2.5, 0), cajas=[C((-2, -1.5, -0.5), (2, 3, 1), oreja_c, clave='oreja')]),
        P('left_ear', (2.5, -2.5, 0), cajas=[C((0, -1.5, -0.5), (2, 3, 1), oreja_c, clave='oreja')]),
    ])

    def brazo(n, x, lado):
        return P(n, (x, 10, -1.25), cajas=[
            C((-1.5, -1, -1.5), (3, 6, 3), pelo, clave='brazo'),
            C((-1, 4.5, -1), (2, 5, 2), pelo, clave='antebrazo'),
            C((-1.5, 9, -1), (3, 2, 2), mano_c, clave='palma'),
            C((-1.5, 11, -1), (1, 2, 1), dedo_c, clave='dedo'),
            C((-0.5, 11, -1), (1, 2, 1), dedo_c, clave='dedo'),
            C((0.5, 11, -1), (1, 2, 1), dedo_c, clave='dedo'),
        ])

    def pierna(n, x):
        return P(n, (x, 17, 1), cajas=[
            C((-1.5, 0, -1.5), (3, 4, 3), pelo, clave='muslo'),
            C((-1, 3.5, -1), (2, 2.5, 2), pelo, clave='pierna'),
            C((-1.5, 6, -2.5), (3, 1, 4), mano_c, clave='pie'),
        ])
    return P('root', hijos=[cuerpo, cabeza, brazo('right_arm', -5, -1), brazo('left_arm', 5, 1),
                            pierna('right_leg', -2.5), pierna('left_leg', 2.5)])
