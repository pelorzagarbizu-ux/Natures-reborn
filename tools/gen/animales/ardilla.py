"""Ardilla roja: pequeña y nerviosa, pinceles en las orejas y una cola enorme en forma de S. Lleva una bellota al comer."""
from modelo import C, P
from comun import *

ROJO = hx('b5481c'); ROJO_CL = hx('cf6a32'); ROJO_OS = hx('8a3410'); CREMA = hx('f2e2c4')
OJO = hx('0e0a08'); BELL = hx('9a6a34'); CAPUCHON = hx('5a3c1c')


def modelo():
    cuerpo = P('body', (0, 20.5, 0), (-15, 0, 0), cajas=[
        C((-1.5, -1.5, -2.5), (3, 3, 5), pelo(ROJO, ROJO_CL, ROJO_OS, vientre=CREMA)),
    ], hijos=[
        P('tail', (0, -0.5, 2.5), (-25, 0, 0), cajas=[C((-1.5, -5, 0), (3, 5, 3), pelo(ROJO_CL, ROJO, ROJO_OS, ruido=0.25))], hijos=[
            P('tail_top', (0, -5, 0), (75, 0, 0), cajas=[C((-1.5, -4, -0.5), (3, 4, 3), pelo(ROJO_CL, ROJO, ROJO_OS, ruido=0.25))]),
        ]),
    ])
    cabeza = P('head', (0, 19, -2.5), cajas=[
        C((-1.5, -2, -2.5), (3, 3, 3), pelo(ROJO, ROJO_CL), detalle=juntar(ojos_lado(OJO, desde_frente=0, fila=0),
            lambda p, c: [p.put(x, c['frente'][1] + 2, CREMA) for x in range(c['frente'][0], c['frente'][0] + 3)])),
        C((-1, -0.5, -3.5), (2, 1.5, 1), liso(CREMA), detalle=nariz_frente(hx('3a2018'), 1, 0)),
    ], hijos=[
        P('right_ear', (-1, -2, -1), cajas=[C((-0.5, -2, 0), (1, 2, 0), plano_recortado(ROJO_OS, ROJO, 0.9))]),
        P('left_ear', (1, -2, -1), cajas=[C((-0.5, -2, 0), (1, 2, 0), plano_recortado(ROJO_OS, ROJO, 0.9))]),
        P('acorn', (0, 0.5, -3.5), cajas=[C((-1, -1, -1.5), (2, 2, 2), liso(BELL)), C((-1, -1.5, -1.5), (2, 1, 2), liso(CAPUCHON))]),
    ])
    pata = lambda n, x, z, h: P(n, (x, 24 - h, z), cajas=[C((-0.5, 0, -0.5), (1, h, 1), liso(ROJO_OS), clave='pata%d' % h)])
    return P('root', hijos=[
        cuerpo, cabeza,
        pata('right_front_leg', -1, -1.5, 2), pata('left_front_leg', 1, -1.5, 2),
        pata('right_hind_leg', -1, 2, 3), pata('left_hind_leg', 1, 2, 3),
    ])
