"""Tejón: cuerpo bajo y ancho gris plata, cara blanca con dos franjas negras, uñas de excavador."""
from modelo import C, P
from comun import *

GRIS = hx('8a8680'); GRIS_CL = hx('a8a49c'); GRIS_OS = hx('5e5a56'); NEGRO = hx('1a1a1c'); BLANCO = hx('f0efea')
UNA = hx('d8d0bc'); OJO = hx('050505')


def cara(p, cara_n, r):
    u, v, w, h = r
    if cara_n in ('frente', 'arriba'):
        for x in range(u, u + w):
            for y in range(v, v + h):
                k = x - u
                franja = k in (1, w - 2) if cara_n == 'frente' else k in (1, w - 2)
                p.put(x, y, NEGRO if franja else BLANCO)
    elif cara_n in ('lado_a', 'lado_b'):
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, NEGRO if y - v < h - 1 else BLANCO)
    else:
        p.liso(r, cara_n, NEGRO)


def hocico(p, cara_n, r):
    p.liso(r, cara_n, BLANCO)
    if cara_n == 'frente':
        u, v, w, h = r
        for x in range(u, u + w):
            p.put(x, v, NEGRO)


def pata(p, cara_n, r):
    p.liso(r, cara_n, NEGRO)
    if cara_n == 'frente':
        u, v, w, h = r
        for x in range(u, u + w):
            p.put(x, v + h - 1, UNA)


def modelo():
    cuerpo = P('body', (0, 19, 0), cajas=[C((-3.5, -3, -5.5), (7, 5, 11), pelo(GRIS, GRIS_CL, GRIS_OS, ruido=0.3, vientre=NEGRO))], hijos=[
        P('tail', (0, -2, 5.5), (20, 0, 0), cajas=[C((-1, 0, 0), (2, 1, 3), pelo(GRIS_CL))]),
    ])
    cabeza = P('head', (0, 18.5, -5.5), cajas=[
        C((-2.5, -2, -4), (5, 4, 4), cara, detalle=lambda p, c: [p.put(c['frente'][0] + 1, c['frente'][1] + 2, OJO), p.put(c['frente'][0] + 3, c['frente'][1] + 2, OJO)]),
        C((-1, 0, -6), (2, 2, 2), hocico),
    ], hijos=[
        P('right_ear', (-2, -2, -1), cajas=[C((-0.5, -1, 0), (1, 1, 1), liso(BLANCO), clave='oreja')]),
        P('left_ear', (2, -2, -1), cajas=[C((-0.5, -1, 0), (1, 1, 1), liso(BLANCO), clave='oreja')]),
    ])
    p = lambda n, x, z: P(n, (x, 21, z), cajas=[C((-1, 0, -1), (2, 3, 2), pata, clave='pata')])
    return P('root', hijos=[
        cuerpo, cabeza,
        p('right_front_leg', -2.2, -3.5), p('left_front_leg', 2.2, -3.5),
        p('right_hind_leg', -2.2, 3.5), p('left_hind_leg', 2.2, 3.5),
    ])
