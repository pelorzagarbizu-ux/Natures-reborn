"""Leopardo de las nieves: gris perla con rosetas, pelaje denso, patas anchas y una cola larguísima y gruesa."""
from modelo import C, P
from comun import *

GRIS = hx('d6d3c8'); GRIS_CL = hx('e8e6de'); GRIS_OS = hx('b4b0a4'); ROSETA = hx('4a4a48'); CENTRO = hx('a8a296')
BLANCO = hx('f4f2ec'); OJO = hx('a8c4b8'); NARIZ = hx('c4a0a0')


def piel(p, cara, r):
    if cara == 'abajo':
        p.pelo(r, cara, BLANCO, ruido=0.05)
    else:
        p.manchas(r, cara, GRIS, ROSETA, CENTRO)


def modelo():
    cuerpo = P('body', (0, 12.5, 0), cajas=[C((-4, -4, -9), (8, 8, 18), piel)], hijos=[
        P('tail', (0, -2.5, 9), (55, 0, 0), cajas=[C((-1.5, 0, -1.5), (3, 8, 3), piel)], hijos=[
            P('tail_mid', (0, 8, 0), (-40, 0, 0), cajas=[C((-1.5, 0, -1.5), (3, 7, 3), piel)], hijos=[
                P('tail_tip', (0, 7, 0), (-40, 0, 0), cajas=[C((-1.5, 0, -1.5), (3, 6, 3), piel)]),
            ]),
        ]),
    ])
    cabeza = P('head', (0, 10, -9), cajas=[
        C((-3.5, -3, -5), (7, 6, 5), piel, detalle=juntar(ojos_frente(OJO, sep=1, fila=2, brillo=None), lambda p, c: [p.put(x, c['frente'][1] + 5, BLANCO) for x in range(c['frente'][0] + 2, c['frente'][0] + 5)])),
        C((-2, 0, -7), (4, 3, 2), liso(BLANCO), detalle=nariz_frente(NARIZ, 2, 0)),
    ], hijos=[
        P('jaw', (0, 3, -5), cajas=[C((-1.5, 0, -2), (3, 1, 2), liso(GRIS_CL))]),
        P('right_ear', (-2.5, -3, -2), cajas=[C((-1, -1.5, -0.5), (2, 2, 1), liso(GRIS_OS), clave='oreja')]),
        P('left_ear', (2.5, -3, -2), cajas=[C((-1, -1.5, -0.5), (2, 2, 1), liso(GRIS_OS), clave='oreja')]),
    ])
    p = lambda n, x, z: P(n, (x, 16, z), cajas=[C((-1.5, 0, -1.5), (3, 7, 3), piel, clave='pata'), C((-2, 7, -2.5), (4, 1, 4), liso(GRIS_CL), clave='pie')])
    return P('root', hijos=[
        cuerpo, cabeza,
        p('right_front_leg', -2.5, -6), p('left_front_leg', 2.5, -6),
        p('right_hind_leg', -2.5, 6), p('left_hind_leg', 2.5, 6),
    ])
