"""Capibara: barril peludo marrón rojizo de pelo áspero, cabeza cuadrada con hocico romo, ojos y orejas pequeñas
en lo alto, nariz oscura, sin cola y patas cortas. Tranquilísima."""
from modelo import C, P
from comun import *
from pintura import pelaje, mezcla, oscurecer, aclarar

MAR = hx('8c5e3a'); MAR_OS = hx('623f25'); MAR_CL = hx('a87650'); HOCICO = hx('3b2a20'); OJO = hx('120c08')
PATA = hx('4a3122')


def pelo(p, cara, r):
    pelaje(p, r, cara, MAR if cara != 'abajo' else MAR_OS, mezcla(MAR, MAR_CL, 0.4), mechon=0.18, densidad=0.4)


def cabeza(p, cara, r):
    pelaje(p, r, cara, MAR, MAR_CL, mechon=0.12, densidad=0.3)
    u, v, w, h = r
    if cara in ('lado_a', 'lado_b'):
        x = u + 2 if cara == 'lado_a' else u + w - 3
        p.put(x, v + 1, OJO); p.put(x, v + 2, MAR_OS)


def hocico(p, cara, r):
    pelaje(p, r, cara, mezcla(MAR, HOCICO, 0.4), MAR_OS, mechon=0.08)
    u, v, w, h = r
    if cara == 'frente':
        for x in range(u + 1, u + w - 1):
            for y in range(v, v + 2):
                p.put(x, y, HOCICO)
        p.put(u + 1, v + 1, hx('140e0a')); p.put(u + w - 2, v + 1, hx('140e0a'))
        for x in range(u + 1, u + w - 1):
            p.put(x, v + h - 1, MAR_OS)


def oreja(p, cara, r):
    pelaje(p, r, cara, MAR_OS, HOCICO)


def pata(p, cara, r):
    pelaje(p, r, cara, MAR_OS, PATA, mechon=0.05)


OJOS = dict(modo='lado', iris='c8a050', desde=1)


def modelo():
    cuerpo = P('body', (0, 15, 0), cajas=[
        C((-4.5, -5, -8), (9, 9, 15), pelo),
        C((-4, -4.5, 7), (8, 8, 2), pelo, clave='grupa'),
        C((-4, -5.5, -6), (8, 1, 12), pelo, clave='lomo'),
        C((-5, -3, -5), (10, 6, 10), pelo, clave='panza', inflar=0.1),
    ])
    cab = P('head', (0, 12, -7), cajas=[
        C((-3, -3, -8), (6, 6, 8), cabeza),
        C((-2.5, -1, -10), (5, 5, 2), hocico),
        C((-2, -3.6, -9), (4, 1, 6), cabeza, clave='puente'),
        C((-3.4, -0.5, -6.5), (1, 3, 4), cabeza, clave='mejilla'),
        C((2.4, -0.5, -6.5), (1, 3, 4), cabeza, clave='mejilla'),
    ], hijos=[
        P('right_ear', (-2.6, -3, -1), cajas=[C((-1, -1, -0.5), (2, 1, 1), oreja, clave='oreja')]),
        P('left_ear', (2.6, -3, -1), cajas=[C((-1, -1, -0.5), (2, 1, 1), oreja, clave='oreja')]),
    ])
    pierna = lambda n, x, z: P(n, (x, 19, z), cajas=[C((-1.5, 0, -1.5), (3, 5, 3), pata, clave='pata'), C((-1.5, 4, -2.2), (3, 1, 1), lambda p, c, r: p.liso(r, c, HOCICO), clave='dedos')])
    return P('root', hijos=[cuerpo, cab, pierna('right_front_leg', -3, -5), pierna('left_front_leg', 3, -5),
                            pierna('right_hind_leg', -3, 5), pierna('left_hind_leg', 3, 5)])
