"""Foca: cuerpo de salchicha moteado, cabeza redonda con bigotes, aletas delanteras y cola en abanico."""
from modelo import C, P
from comun import *

GRIS = hx('7d8088'); GRIS_CL = hx('9a9da4'); GRIS_OS = hx('5c5f66'); VIENTRE = hx('c9ccd0')
MOTA = hx('4a4c52'); OJO = hx('0a0a0c'); NARIZ = hx('2a2a2e')


def moteado(p, cara, r):
    if cara == 'abajo':
        p.pelo(r, cara, VIENTRE, ruido=0.06)
    else:
        p.manchas(r, cara, GRIS, MOTA)


def modelo():
    cuerpo = P('body', (0, 20, 0), cajas=[
        C((-3.5, -3.5, -6), (7, 7, 12), moteado),
    ], hijos=[
        P('rear', (0, 0.5, 6), cajas=[C((-2.5, -2.5, 0), (5, 5, 5), moteado)], hijos=[
            P('tail', (0, 1, 5), cajas=[C((-3.5, 0, 0), (7, 1, 3), liso(GRIS_OS))]),
        ]),
        P('right_flipper', (-3.5, 2, -3), (0, 0, 30), cajas=[C((-1, 0, -1.5), (1, 4, 3), liso(GRIS_OS), clave='aleta')]),
        P('left_flipper', (3.5, 2, -3), (0, 0, -30), cajas=[C((0, 0, -1.5), (1, 4, 3), liso(GRIS_OS), clave='aleta')]),
    ])
    cabeza = P('head', (0, 17.5, -6), cajas=[
        C((-2.5, -2.5, -4.5), (5, 5, 5), pelo(GRIS, GRIS_CL, GRIS_OS),
          detalle=ojos_frente(OJO, sep=0, fila=1, ancho=2, alto=2, brillo=hx('9aa0a8'))),
        C((-1.5, 0, -6), (3, 2, 2), liso(GRIS_CL), detalle=nariz_frente(NARIZ, 2, 0)),
        C((-3.5, 0.5, -5.5), (7, 2, 0), plano_recortado(hx('e8e8e4'), None, 0.3)),
    ])
    return P('root', hijos=[cuerpo, cabeza])
