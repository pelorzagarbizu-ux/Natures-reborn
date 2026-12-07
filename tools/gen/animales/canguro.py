"""Canguro: erguido sobre unas patas traseras enormes, brazos cortos, orejas largas y una cola gruesa que hace de contrapeso."""
from modelo import C, P
from comun import *

CANELA = hx('b37a4a'); CANELA_CL = hx('c99260'); CANELA_OS = hx('8e5c34'); CREMA = hx('ead4b4')
OJO = hx('16100c'); NARIZ = hx('2a1c16')


def modelo():
    cuerpo = P('body', (0, 12, 1), (-22, 0, 0), cajas=[
        C((-3, -10, -3), (6, 11, 6), pelo(CANELA, CANELA_CL, CANELA_OS),
          detalle=lambda p, c: [p.put(x, y, CREMA) for x in range(c['frente'][0] + 1, c['frente'][0] + 5) for y in range(c['frente'][1] + 3, c['frente'][1] + 11)]),
    ], hijos=[
        P('head', (0, -10, -0.5), (22, 0, 0), cajas=[
            C((-2, -3.5, -3), (4, 4, 4), pelo(CANELA, CANELA_CL), detalle=ojos_lado(OJO, desde_frente=1, fila=1)),
            C((-1.5, -1.5, -6), (3, 3, 3), pelo(CANELA_CL), detalle=nariz_frente(NARIZ, 2, 0)),
        ], hijos=[
            P('right_ear', (-1.5, -3.5, 0), (-10, 0, -10), cajas=[C((-0.5, -4, -1), (1, 4, 2), liso(CANELA_OS), clave='oreja')]),
            P('left_ear', (1.5, -3.5, 0), (-10, 0, 10), cajas=[C((-0.5, -4, -1), (1, 4, 2), liso(CANELA_OS), clave='oreja')]),
        ]),
        P('right_arm', (-2.5, -7, -2.5), (-20, 0, 0), cajas=[C((-1, 0, -1), (2, 5, 2), liso(CANELA_OS), clave='brazo')]),
        P('left_arm', (2.5, -7, -2.5), (-20, 0, 0), cajas=[C((-1, 0, -1), (2, 5, 2), liso(CANELA_OS), clave='brazo')]),
    ])
    cola = P('tail', (0, 14, 4), (60, 0, 0), cajas=[C((-1.5, 0, -1.5), (3, 8, 3), pelo(CANELA_OS))], hijos=[
        P('tail_tip', (0, 8, 0), (20, 0, 0), cajas=[C((-1, 0, -1), (2, 7, 2), pelo(CANELA_OS))]),
    ])

    def pata(n, x):
        return P(n, (x, 15, 2), (-30, 0, 0), cajas=[C((-1.5, 0, -2.5), (3, 6, 5), pelo(CANELA, CANELA_CL), clave='muslo')], hijos=[
            P(n + '_foot', (0, 5.5, 1), (30, 0, 0), cajas=[C((-1, 0, -6), (2, 2, 7), liso(CANELA_OS), clave='pie')]),
        ])
    return P('root', hijos=[cuerpo, cola, pata('right_leg', -2.5), pata('left_leg', 2.5)])
