"""Águila real: alas anchas con plumas primarias separadas, cabeza dorada, pico ganchudo amarillo y garras."""
from modelo import C, P
from comun import *

PARDO = hx('5a3f26'); PARDO_CL = hx('6e4e30'); PARDO_OS = hx('3e2a18'); DORADO = hx('c99a4a'); DORADO_CL = hx('e0b86a')
PICO = hx('e8c34a'); PICO_P = hx('2a2420'); GARRA = hx('e8c34a'); OJO = hx('6a3a10')


def plumas(base, borde):
    return lambda p, cara, r: p.plumas(r, cara, base, borde)


def pico(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, PICO)
    if cara in ('frente', 'abajo'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, PICO_P)


def modelo():
    def ala(lado):
        s = 1 if lado == 'left' else -1
        x0 = 0 if s == 1 else -7
        return P(lado + '_wing', (s * 3, -2, -2), cajas=[C((x0, -0.5, -1), (7, 2, 10), plumas(PARDO, PARDO_OS))], hijos=[
            P(lado + '_wing_tip', (s * 7, 0, 0), cajas=[
                C((0 if s == 1 else -7, 0, -1), (7, 1, 9), plumas(PARDO_OS, hx('2a1c10'))),
                C((6 if s == 1 else -7, 0, 8), (1, 0, 3), color(hx('2a1c10'))),
                C((4 if s == 1 else -5, 0, 8), (1, 0, 4), color(hx('2a1c10'))),
            ]),
        ])

    cuerpo = P('body', (0, 16, 0), (-25, 0, 0), cajas=[
        C((-3.5, -3.5, -4.5), (7, 7, 11), plumas(PARDO, PARDO_OS)),
    ], hijos=[
        ala('left'), ala('right'),
        P('tail', (0, -1, 6), (10, 0, 0), cajas=[C((-2.5, 0, 0), (5, 1, 6), plumas(PARDO_OS, PARDO))]),
        P('head', (0, -2.5, -4), (25, 0, 0), cajas=[
            C((-2, -3, -3.5), (4, 4, 4), plumas(DORADO, PARDO_CL), detalle=juntar(ojos_lado(OJO, desde_frente=0, fila=1, ceja=PARDO_OS))),
            C((-1, -2, -5.5), (2, 2, 2), pico),
            C((-0.5, -0.5, -5.5), (1, 1, 1), color(PICO_P)),
        ]),
    ])

    def pata(n, x):
        return P(n, (x, 19, 1), cajas=[C((-0.5, 0, -0.5), (1, 4, 1), liso(GARRA), clave='pata'), C((-1, 4, -2), (2, 1, 3), liso(GARRA), clave='pie')])
    return P('root', hijos=[cuerpo, pata('right_leg', -1.5), pata('left_leg', 1.5)])
