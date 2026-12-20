"""Colibrí garganta rubí (Archilochus colubris): diminuto, verde esmeralda metalizado, garganta roja brillante, vientre blanco
grisáceo, pico largo como una aguja y cola ahorquillada. Variantes: garganta rubí, de Anna (cabeza y garganta rosa magenta),
violeta (orejas violetas y vientre azul verdoso) y abeja (diminuto, gris azulado con la cabeza roja; raro)."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar, TRANSP
from pinceles2 import plumon

SEMILLA = [0]
BASE = dict(VERDE='2a8a4a', VERDE2='3aaa62', VERDE3='1a6a3a', CORONA='2a9a5a', GOLA='e81a3a', GOLA2='ff5a6a', VIENTRE='e8ece6', ALA='5a7a62', ALA2='3a5a46',
            COLA='1a5a3a', OREJA='2a9a5a', OJO='0a0a0a', PICO='1a1818', PATA='1a1818')
TIPOS = [None,
         dict(CORONA='d0206a', GOLA='d8207a', GOLA2='ff5aa8', OREJA='d0206a', VERDE='3a8a4a', VIENTRE='d4d8cc'),
         dict(VERDE='2a8a6a', VERDE2='3aaa88', VERDE3='1a6a54', CORONA='2a9a7a', GOLA='3a5ad0', GOLA2='6a8aff', OREJA='7a2ad0', VIENTRE='2a7a9a', COLA='1a3a6a',
              ALA='4a6a7a', ALA2='2a4a5a'),
         dict(VERDE='5a8aa8', VERDE2='7aaac8', VERDE3='3a6a88', CORONA='e82a2a', GOLA='f03a3a', GOLA2='ff7a6a', OREJA='e82a2a', VIENTRE='d8dce0', COLA='2a4a6a',
              ALA='5a6a7a', ALA2='3a4a5a')]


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


def metal(p, r, cara, base, claro, oscuro):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            q = p.rng.random()
            p.put(x, y, claro if q < 0.25 else (oscuro if q > 0.8 else base))   # destellos metálicos


def cuerpo_l(p, cara, r):
    u, v, w, h = r
    if cara in ('abajo', 'frente'):
        plumon(p, r, cara, VIENTRE, oscurecer(VIENTRE, 0.1), aclarar(VIENTRE, 0.04))
    elif cara in ('lado_a', 'lado_b'):
        metal(p, r, cara, VERDE, VERDE2, VERDE3)
        for x in range(u, u + w):
            for y in range(v + h - 1, v + h):
                p.put(x, y, VIENTRE)
    else:
        metal(p, r, cara, VERDE, VERDE2, VERDE3)


def cabeza_l(p, cara, r):
    u, v, w, h = r
    metal(p, r, cara, CORONA, aclarar(CORONA, 0.15), oscurecer(CORONA, 0.2))
    if cara in ('lado_a', 'lado_b'):
        xf = u + w - 2 if cara == 'lado_a' else u + 1
        d = -1 if cara == 'lado_a' else 1
        p.put(xf, v + 1, OJO); p.put(xf + d, v + 1, BLANCO_OJO)
        p.put(xf + d, v + 2, OREJA); p.put(xf + 2 * d if 0 <= (xf + 2 * d - u) < w else xf + d, v + 2, OREJA)
    elif cara == 'frente':
        p.put(u, v + 1, OJO); p.put(u + w - 1, v + 1, OJO)


BLANCO_OJO = hx('f4f4f0')


def gola_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, GOLA if p.rng.random() > 0.3 else GOLA2)         # garganta iridiscente


def pico_l(p, cara, r):
    p.liso(r, cara, PICO)


def ala_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, ALA if (x - u) % 2 == 0 or p.rng.random() > 0.4 else ALA2)    # plumas largas y finas


def cola_l(p, cara, r):
    metal(p, r, cara, COLA, mezcla(COLA, VERDE2, 0.4), oscurecer(COLA, 0.3))


def pata_l(p, cara, r):
    p.liso(r, cara, PATA)


def modelo():
    tipo()
    cuerpo = P('body', (0, 22.5, 0), (-30, 0, 0), cajas=[
        C((-1.5, -1.5, -2.5), (3, 3, 5), cuerpo_l, clave='tronco'),
        C((-1, -2, -2), (2, 1, 4), cuerpo_l, clave='lomo'),
    ], hijos=[
        P('right_wing', (-1.5, -0.5, -1.5), cajas=[C((-1, 0, 0), (1, 2, 6), ala_l, clave='ala')]),
        P('left_wing', (1.5, -0.5, -1.5), cajas=[C((0, 0, 0), (1, 2, 6), ala_l, clave='ala')]),
        P('tail', (0, -0.5, 1.5), (-15, 0, 0), cajas=[
            C((-1.5, 0, 0), (3, 1, 2), cola_l, clave='cola'),
            C((-1.5, 0, 2), (1, 1, 1), cola_l, clave='cola_i'),
            C((0.5, 0, 2), (1, 1, 1), cola_l, clave='cola_i'),
        ]),
    ])
    cabeza = P('head', (0, 22, -1.5), cajas=[
        C((-1.5, -3, -1.5), (3, 3, 3), cabeza_l, clave='craneo'),
        C((-1.5, -1.5, -2.1), (3, 2, 1), gola_l, clave='gola'),
    ], hijos=[P('beak', (0, -1, -1.5), cajas=[C((-0.5, -0.5, -5), (1, 1, 5), pico_l, clave='pico')])])
    pata = lambda n, x: P(n, (x, 23, 0.5), cajas=[
        C((-0.5, 0, -0.5), (1, 1, 1), pata_l, clave='tarso'),
        C((-1, 0, -2), (2, 1, 3), pata_l, clave='pie'),
    ])
    return P('root', hijos=[cuerpo, cabeza, pata('right_leg', -1.25), pata('left_leg', 1.25)])
