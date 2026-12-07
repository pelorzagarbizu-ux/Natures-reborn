"""Lobo ártico: blanco crema con pelaje espeso en el cuello, hocico largo, orejas cortas y cola peluda."""
from modelo import C, P
from comun import *

BLANCO = hx('eeeee8'); BLANCO_CL = hx('fafaf6'); GRIS = hx('c8ced2'); GRIS_OS = hx('a8b0b6'); NARIZ = hx('1e1e22'); OJO = hx('c8a04a')


def modelo():
    cuerpo = P('body', (0, 13, 0), cajas=[
        C((-3.5, -3.5, -7), (7, 7, 14), pelo(BLANCO, BLANCO_CL, GRIS, ruido=0.2)),
        C((-4.5, -4.5, -8), (9, 8, 6), pelo(BLANCO_CL, BLANCO, GRIS, ruido=0.3)),   # gorguera
    ], hijos=[
        P('tail', (0, -2.5, 7), (45, 0, 0), cajas=[C((-1.5, 0, -1.5), (3, 9, 3), pelo(BLANCO, BLANCO_CL, GRIS_OS, ruido=0.3))]),
    ])
    cabeza = P('head', (0, 10.5, -8), cajas=[
        C((-3, -3, -5), (6, 6, 5), pelo(BLANCO, BLANCO_CL, GRIS), detalle=ojos_frente(OJO, sep=1, fila=2, ceja=GRIS)),
        C((-1.5, 0, -9), (3, 3, 4), pelo(BLANCO_CL, BLANCO), detalle=nariz_frente(NARIZ, 2, 0)),
    ], hijos=[
        P('jaw', (0, 3, -5), cajas=[C((-1.5, 0, -4), (3, 1, 4), liso(BLANCO))]),
        P('right_ear', (-2, -3, -2), cajas=[C((-1, -2, -0.5), (2, 2, 1), liso(GRIS), clave='oreja')]),
        P('left_ear', (2, -3, -2), cajas=[C((-1, -2, -0.5), (2, 2, 1), liso(GRIS), clave='oreja')]),
    ])
    p = lambda n, x, z: P(n, (x, 16, z), cajas=[C((-1, 0, -1), (2, 8, 2), pelo(BLANCO, GRIS), clave='pata')])
    return P('root', hijos=[
        cuerpo, cabeza,
        p('right_front_leg', -2, -5), p('left_front_leg', 2, -5),
        p('right_hind_leg', -2, 5.5), p('left_hind_leg', 2, 5.5),
    ])
