"""Mofeta: negra con dos franjas blancas que se unen en la cabeza, cola enorme y esponjosa."""
from modelo import C, P
from comun import *

NEGRO = hx('1c1c20'); NEGRO_CL = hx('2c2c32'); BLANCO = hx('f2f2f0'); BLANCO_OS = hx('d8d8d4'); OJO = hx('050505'); NARIZ = hx('3a2a2e')


def lomo(p, cara, r):
    p.pelo(r, cara, NEGRO, NEGRO_CL, ruido=0.1)
    u, v, w, h = r
    if cara == 'arriba':
        for y in range(v, v + h):
            for x in (u + 1, u + w - 2):
                p.put(x, y, BLANCO)
    if cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):
            p.put(x, v, BLANCO_OS)


def cola(p, cara, r):
    p.pelo(r, cara, NEGRO, NEGRO_CL, ruido=0.3)
    u, v, w, h = r
    if cara in ('arriba', 'frente', 'detras'):
        for y in range(v, v + h):
            for x in range(u + w // 2 - 1, u + w // 2 + 1):
                p.put(x, y, BLANCO if p.rng.random() > 0.15 else BLANCO_OS)


def cabeza(p, cara, r):
    p.pelo(r, cara, NEGRO, NEGRO_CL, ruido=0.08)
    u, v, w, h = r
    if cara in ('frente', 'arriba'):
        for y in range(v, v + h):
            p.put(u + w // 2, y, BLANCO)


OJOS = dict(modo='lado', iris='7a5434', desde=1, fila=1, brillo=True)


def modelo():
    cuerpo = P('body', (0, 20, 0), cajas=[C((-2.5, -2.5, -4), (5, 5, 8), lomo)], hijos=[
        P('tail', (0, -2, 4), (45, 0, 0), cajas=[C((-2, -1, 0), (4, 3, 5), cola)], hijos=[
            P('tail_tip', (0, 0.5, 5), (50, 0, 0), cajas=[C((-2.5, -1.5, 0), (5, 4, 5), cola)]),
        ]),
    ])
    cab = P('head', (0, 19.5, -4), cajas=[
        C((-2, -2, -3.5), (4, 3.5, 4), cabeza, detalle=ojos_lado(OJO, desde_frente=1, fila=1)),
        C((-1, -0.5, -5), (2, 2, 2), liso(NEGRO_CL), detalle=nariz_frente(NARIZ, 1, 0)),
    ], hijos=[
        P('right_ear', (-1.5, -2, -1), cajas=[C((-0.5, -1, 0), (1, 1, 1), liso(NEGRO), clave='oreja')]),
        P('left_ear', (1.5, -2, -1), cajas=[C((-0.5, -1, 0), (1, 1, 1), liso(NEGRO), clave='oreja')]),
    ])
    p = lambda n, x, z: P(n, (x, 22, z), cajas=[C((-1, 0, -1), (2, 2, 2), liso(NEGRO), clave='pata')])
    return P('root', hijos=[
        cuerpo, cab,
        p('right_front_leg', -1.5, -2.5), p('left_front_leg', 1.5, -2.5),
        p('right_hind_leg', -1.5, 2.5), p('left_hind_leg', 1.5, 2.5),
    ])
