"""Oso pardo: corpulento, joroba de los hombros, cabeza ancha con orejas redondas y patas gruesas con garras."""
from modelo import C, P
from comun import *

PARDO = hx('5b3a22'); PARDO_CL = hx('74502f'); PARDO_OS = hx('3e2616'); HOCICO = hx('8a6a4a'); NARIZ = hx('1a1210')
OJO = hx('0c0806'); GARRA = hx('e2d8c0')


def pata(p, cara, r):
    p.pelo(r, cara, PARDO_OS, PARDO, ruido=0.2)
    u, v, w, h = r
    if cara == 'frente':
        for x in range(u, u + w, 2):
            p.put(x, v + h - 1, GARRA)


def modelo():
    cuerpo = P('body', (0, 10, 0), cajas=[
        C((-6, -5, -9), (12, 11, 18), pelo(PARDO, PARDO_CL, PARDO_OS, ruido=0.25)),
        C((-5, -7, -8), (10, 3, 7), pelo(PARDO_CL, PARDO, PARDO_OS, ruido=0.25)),   # joroba
    ], hijos=[P('tail', (0, -3, 9), (40, 0, 0), cajas=[C((-1, 0, 0), (2, 2, 2), liso(PARDO_OS))])])
    cabeza = P('head', (0, 9, -9), cajas=[
        C((-4, -4, -6), (8, 7, 6), pelo(PARDO, PARDO_CL, PARDO_OS), detalle=ojos_frente(OJO, sep=1, fila=2)),
        C((-2, -0.5, -9), (4, 3.5, 3), liso(HOCICO), detalle=nariz_frente(NARIZ, 2, 0)),
    ], hijos=[
        P('jaw', (0, 3, -6), cajas=[C((-1.5, 0, -3), (3, 1, 3), liso(HOCICO))]),
        P('right_ear', (-3, -4, -2.5), cajas=[C((-1, -2, -0.5), (2, 2, 1), liso(PARDO_OS), clave='oreja')]),
        P('left_ear', (3, -4, -2.5), cajas=[C((-1, -2, -0.5), (2, 2, 1), liso(PARDO_OS), clave='oreja')]),
    ])
    p = lambda n, x, z: P(n, (x, 15, z), cajas=[C((-2.5, 0, -2.5), (5, 9, 5), pata, clave='pata')])
    return P('root', hijos=[
        cuerpo, cabeza,
        p('right_front_leg', -3.5, -6), p('left_front_leg', 3.5, -6),
        p('right_hind_leg', -3.5, 6), p('left_hind_leg', 3.5, 6),
    ])
