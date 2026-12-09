"""Flamenco: patas larguísimas, cuello en S, pico curvado con punta negra y plumaje rosa."""
from modelo import C, P
from comun import *
from pintura import aclarar

ROSA = hx('f28aa0'); ROSA_CL = hx('f9b4c2'); ROSA_OS = hx('d8607d'); ALA_N = hx('1e1a1c')
PATA = hx('e2768a'); PICO = hx('f4d6cf'); PUNTA = hx('1a1414'); OJO = hx('f2c23a')


def ala(p, cara, r):
    p.plumas(r, cara, ROSA, ROSA_OS, ROSA_CL)
    u, v, w, h = r
    if cara in ('lado_a', 'lado_b'):
        x0 = u if cara == 'lado_a' else u + w - 3
        for x in range(x0, x0 + 3):
            for y in range(v + h - 2, v + h):
                p.put(x, y, ALA_N)


def pico(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, PICO)
    if cara in ('lado_a', 'lado_b', 'abajo', 'frente'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, PUNTA)


OJOS = dict(modo='lado', iris='f0d040', desde=1, brillo=False)


def modelo():
    cuerpo = P('body', (0, 7, 0), (-10, 0, 0), cajas=[
        C((-3.5, -3.5, -4.5), (7, 7, 10), lambda p, c, r: p.plumas(r, c, ROSA, ROSA_OS, ROSA_CL)),
        C((-2.5, -2.5, 5.5), (5, 4, 4), lambda p, c, r: p.plumas(r, c, ROSA_CL, ROSA)),
    ], hijos=[
        P('right_wing', (-3, -2, -3), cajas=[C((-1, 0, 0), (1, 5, 9), ala)]),
        P('left_wing', (3, -2, -3), cajas=[C((0, 0, 0), (1, 5, 9), ala)]),
        P('neck', (0, -2, -4), (-15, 0, 0), cajas=[C((-1, -7, -1), (2, 7, 2), lambda p, c, r: p.plumas(r, c, ROSA_CL, ROSA))], hijos=[
            P('neck_upper', (0, -7, 0), (40, 0, 0), cajas=[C((-1, -6, -1), (2, 6, 2), lambda p, c, r: p.plumas(r, c, ROSA_CL, ROSA))], hijos=[
                P('head', (0, -6, 0), (-25, 0, 0), cajas=[
                    C((-1.5, -2.5, -2.5), (3, 3, 4), lambda p, c, r: p.plumas(r, c, ROSA_CL, ROSA_CL),
                      detalle=ojos_lado(OJO, desde_frente=1, fila=1)),
                ], hijos=[
                    P('beak', (0, -1, -2.5), (35, 0, 0), cajas=[C((-1, -0.5, -3), (2, 2, 3), pico), C((-1, -0.3, -4), (2, 1, 1), liso(hx('141212')), clave='punta_pico')]),
                ]),
            ]),
        ]),
    ])
    pata = lambda n, x: P(n, (x, 10, 1), cajas=[
        C((-0.5, 0, -0.5), (1, 13, 1), liso(PATA), clave='pata'),
        C((-1.5, 13, -2.5), (3, 1, 4), liso(PATA), clave='pie'),
    ])
    return P('root', hijos=[cuerpo, pata('right_leg', -1.5), pata('left_leg', 1.5)])
