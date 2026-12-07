"""Nutria: cuerpo largo y flexible, cabeza plana con bigotes, cola gruesa que se afina. Puede llevar un pez en la boca."""
from modelo import C, P
from comun import *

PARDO = hx('5e4128'); PARDO_CL = hx('7a5636'); PARDO_OS = hx('3f2a18')
CREMA = hx('c9a986'); NARIZ = hx('2a1d16'); OJO = hx('120c08')
PEZ = hx('8f8a6a'); PEZ_OS = hx('5f5a44'); PEZ_VI = hx('d8d2b8')


def pez(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, PEZ_VI if cara == 'abajo' else (PEZ_OS if (x + y) % 3 == 0 else PEZ))
    if cara in ('lado_a', 'lado_b'):
        p.put(u + (w - 2 if cara == 'lado_a' else 1), v, OJO)


def modelo():
    cuerpo = P('body', (0, 19.5, 0), cajas=[
        C((-3, -2.5, -6), (6, 5, 12), pelo(PARDO, PARDO_CL, PARDO_OS, vientre=CREMA)),
    ], hijos=[
        P('tail', (0, -1, 6), (-8, 0, 0), cajas=[C((-1.5, -1, 0), (3, 2.5, 5), pelo(PARDO_OS))], hijos=[
            P('tail_mid', (0, 0.2, 5), cajas=[C((-1, -0.8, 0), (2, 2, 5), pelo(PARDO_OS))], hijos=[
                P('tail_tip', (0, 0.2, 5), cajas=[C((-0.5, -0.5, 0), (1, 1, 4), liso(PARDO_OS))]),
            ]),
        ]),
    ])
    cabeza = P('head', (0, 18.5, -6), cajas=[
        C((-2.5, -2, -4.5), (5, 4, 5), pelo(PARDO, PARDO_CL, PARDO_OS),
          detalle=juntar(ojos_frente(OJO, sep=0, fila=1), ojos_lado(OJO, desde_frente=0, fila=1))),
        C((-1.5, -0.5, -6.5), (3, 2.5, 2), liso(CREMA), detalle=nariz_frente(NARIZ, 2, 0)),
        C((-3.5, 0.5, -6), (7, 2, 0), plano_recortado(hx('e8e0d0'), None, 0.3)),     # bigotes
    ], hijos=[
        P('right_ear', (-2.5, -2, -1.5), cajas=[C((-0.5, -1, -0.5), (1, 1, 1), liso(PARDO_OS))]),
        P('left_ear', (2.5, -2, -1.5), cajas=[C((-0.5, -1, -0.5), (1, 1, 1), liso(PARDO_OS))]),
        P('fish', (0, 1.5, -6), (0, 90, 0), cajas=[
            C((-0.5, -1, -3), (1, 2, 6), pez),
            C((0, -1.5, 3), (0, 3, 2), color(PEZ_OS)),
        ]),
    ])
    pata = lambda n, x, z: P(n, (x, 21.5, z), cajas=[C((-1, 0, -1), (2, 2.5, 2), liso(PARDO_OS), clave='pata')])
    return P('root', hijos=[
        cuerpo, cabeza,
        pata('right_front_leg', -2, -4), pata('left_front_leg', 2, -4),
        pata('right_hind_leg', -2, 4.5), pata('left_hind_leg', 2, 4.5),
    ])
