"""Ornitorrinco: cuerpo aplanado de pelo marrón denso, pico de pato gris azulado y gomoso, cola plana y peluda,
patas cortas con membranas y un pequeño espolón en las traseras."""
from modelo import C, P
from comun import *
from pintura import pelaje, mezcla, oscurecer, aclarar

MAR = hx('6a4a32'); MAR_OS = hx('4a3220'); VIENTRE = hx('a58466'); PICO = hx('4d5662'); PICO_OS = hx('323943')
PICO_CL = hx('6d7784'); OJO = hx('0a0806'); PIE = hx('5a5048'); ESPOLON = hx('d9cfb4')


def pelo(p, cara, r):
    pelaje(p, r, cara, MAR if cara != 'abajo' else VIENTRE, mezcla(MAR, VIENTRE, 0.5), mechon=0.1, densidad=0.3)


def cara_o(p, cara, r):
    pelo(p, cara, r)
    u, v, w, h = r
    if cara in ('lado_a', 'lado_b'):
        x = u + 1 if cara == 'lado_a' else u + w - 2
        p.put(x, v + 1, OJO); p.put(x, v + 2, VIENTRE)


def pico(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, PICO if p.rng.random() > 0.2 else PICO_CL)
    if cara == 'arriba':
        p.put(u + 1, v + 1, PICO_OS); p.put(u + w - 2, v + 1, PICO_OS)   # orificios nasales
        for x in range(u, u + w):
            p.put(x, v + h - 1, PICO_OS)


def cola(p, cara, r):
    pelaje(p, r, cara, MAR_OS, MAR, mechon=0.12, densidad=0.4)


def pie(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, PIE if (x - u) % 2 == 0 else mezcla(PIE, PICO, 0.5))


def modelo():
    cuerpo = P('body', (0, 21, 0), cajas=[C((-2.5, -2, -4), (5, 3, 8), pelo)], hijos=[
        P('tail', (0, -0.5, 4), (-5, 0, 0), cajas=[C((-2.5, 0, 0), (5, 1, 5), cola)]),
    ])
    cab = P('head', (0, 20.5, -4), cajas=[
        C((-2, -1.5, -2), (4, 3, 2), cara_o),
    ], hijos=[P('bill', (0, 0.5, -2), cajas=[C((-2, -0.5, -4), (4, 1, 4), pico), C((-2.5, -1, -0.5), (5, 2, 1), pico, clave='escudo')])])
    pata_p = lambda n, x, z, espolon=False: P(n, (x, 22, z), cajas=[C((-0.5, 0, -0.5), (1, 1, 1), pie, clave='tobillo'), C((-1.5, 1, -2), (3, 1, 3), pie, clave='pie')] +
                                              ([C((-0.5 if x < 0 else 0, 0.5, 1.4), (1, 1, 1), lambda p, c, r: p.liso(r, c, ESPOLON), clave='espolon')] if espolon else []))
    return P('root', hijos=[cuerpo, cab, pata_p('right_front_leg', -2.8, -2.5), pata_p('left_front_leg', 2.8, -2.5),
                            pata_p('right_hind_leg', -2.8, 2.5, True), pata_p('left_hind_leg', 2.8, 2.5, True)])
