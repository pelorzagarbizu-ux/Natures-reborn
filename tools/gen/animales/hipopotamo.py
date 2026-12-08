"""Hipopótamo: cuerpo de barril, cabeza enorme con morro ancho, ojos y orejas arriba, colmillos al bostezar."""
from modelo import C, P
from comun import *

PIEL = hx('7e6a72'); PIEL_CL = hx('957f86'); PIEL_OS = hx('5e4e55'); ROSA = hx('d4999a'); ROSA_OS = hx('a8686c')
BOCA = hx('b45a62'); COLMILLO = hx('f0ead8'); OJO = hx('120a0c')


def piel(p, cara, r):
    p.pelo(r, cara, PIEL, PIEL_CL, PIEL_OS, ruido=0.08)
    u, v, w, h = r
    if cara in ('lado_a', 'lado_b', 'frente', 'detras') and h >= 4:
        for x in range(u, u + w):
            p.put(x, v + h - 1, ROSA if p.rng.random() > 0.3 else ROSA_OS)


def morro(p, cara, r):
    p.pelo(r, cara, PIEL_CL, PIEL, PIEL_OS, ruido=0.06)
    u, v, w, h = r
    if cara == 'frente':
        p.put(u + 2, v + 1, PIEL_OS); p.put(u + w - 3, v + 1, PIEL_OS)
    if cara == 'abajo':
        p.liso(r, cara, BOCA)


def mandibula(p, cara, r):
    u, v, w, h = r
    p.pelo(r, cara, PIEL_CL, ruido=0.05)
    if cara == 'arriba':
        p.liso(r, cara, BOCA)
        for x in (u, u + w - 1):
            p.put(x, v, COLMILLO)


def modelo():
    cuerpo = P('body', (0, 13, 0), cajas=[C((-6, -5, -8), (12, 10, 16), piel)], hijos=[
        P('tail', (0, -3, 8), (20, 0, 0), cajas=[C((-0.5, 0, 0), (1, 3, 1), liso(PIEL_OS))]),
    ])
    cabeza = P('head', (0, 11, -8), cajas=[
        C((-4.5, -4.5, -6), (9, 7, 6), piel, detalle=ojos_lado(OJO, desde_frente=1, fila=1)),
        C((-5, -2.5, -12), (10, 4, 6), morro),
        C((-3.5, -5.5, -4), (2, 1, 2), liso(PIEL)), C((1.5, -5.5, -4), (2, 1, 2), liso(PIEL)),   # bultos de los ojos
    ], hijos=[
        P('jaw', (0, 1.5, -6), cajas=[C((-4.5, 0, -6), (9, 2, 6), mandibula),
                                      C((-4, -2, -5.5), (1, 2, 1), liso(COLMILLO)), C((3, -2, -5.5), (1, 2, 1), liso(COLMILLO))]),
        P('right_ear', (-3, -4.5, -2), cajas=[C((-1, -1.5, 0), (1, 2, 1), liso(PIEL_OS), clave='oreja')]),
        P('left_ear', (3, -4.5, -2), cajas=[C((0, -1.5, 0), (1, 2, 1), liso(PIEL_OS), clave='oreja')]),
    ])
    p = lambda n, x, z: P(n, (x, 18, z), cajas=[C((-2, 0, -2), (4, 6, 4), piel, clave='pata')])
    return P('root', hijos=[
        cuerpo, cabeza,
        p('right_front_leg', -3.5, -5), p('left_front_leg', 3.5, -5),
        p('right_hind_leg', -3.5, 5), p('left_hind_leg', 3.5, 5),
    ])
