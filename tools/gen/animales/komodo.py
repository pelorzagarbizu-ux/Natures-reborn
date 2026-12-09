"""Dragón de Komodo: cuerpo bajo y largo, patas abiertas a los lados, cola gruesa, lengua bífida amarilla."""
from modelo import C, P
from comun import *

PIEL = hx('5d5a45'); PIEL_CL = hx('726e56'); PIEL_OS = hx('46432f'); VIENTRE = hx('8a8466'); LENGUA = hx('e2c84a')
OJO = hx('d8a020'); GARRA = hx('2a2620')


def escamas(p, cara, r):
    if cara == 'abajo':
        p.escamas(r, cara, VIENTRE, PIEL_CL)
    else:
        p.escamas(r, cara, PIEL, PIEL_OS, PIEL_CL)


def pata(p, cara, r):
    p.escamas(r, cara, PIEL, PIEL_OS)
    if cara == 'frente':
        u, v, w, h = r
        for x in range(u, u + w):
            p.put(x, v + h - 1, GARRA)


OJOS = dict(modo='lado', iris='e8c830', desde=1, fila=0)


def modelo():
    cuerpo = P('body', (0, 19.5, 0), cajas=[C((-3.5, -2.5, -8), (7, 5, 16), escamas)], hijos=[
        P('tail', (0, -0.5, 8), (-5, 0, 0), cajas=[C((-2.5, -1.5, 0), (5, 4, 9), escamas)], hijos=[
            P('tail_tip', (0, 0.5, 9), (5, 0, 0), cajas=[C((-1.5, -1, 0), (3, 3, 10), escamas)]),
        ]),
    ])
    cabeza = P('neck', (0, 19, -8), cajas=[C((-2.5, -2, -3), (5, 4, 3), escamas)], hijos=[
        P('head', (0, 0, -3), cajas=[
            C((-2.5, -2, -5), (5, 3.5, 5), escamas, detalle=ojos_lado(OJO, desde_frente=2, fila=0)),
            C((-1.5, -1, -7), (3, 2.5, 2), escamas),
        ], hijos=[
            P('jaw', (0, 1.5, -1), cajas=[C((-2, 0, -6), (4, 1, 6), liso(VIENTRE))]),
            P('tongue', (0, 0.5, -7), cajas=[C((-0.5, 0, -3), (1, 0, 3), color(LENGUA))]),
        ]),
    ])

    def pata_l(n, x, z):
        s = 1 if x > 0 else -1
        return P(n, (x, 20, z), (0, 0, s * -35), cajas=[C((-1, 0, -1), (2, 4, 2), pata, clave='pata'), C((-1.5, 3.5, -2.5), (3, 1, 3), pata, clave='pie')])
    return P('root', hijos=[
        cuerpo, cabeza,
        pata_l('right_front_leg', -3.5, -5), pata_l('left_front_leg', 3.5, -5),
        pata_l('right_hind_leg', -3.5, 5), pata_l('left_hind_leg', 3.5, 5),
    ])
