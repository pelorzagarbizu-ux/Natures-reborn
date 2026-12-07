"""Tortuga gigante: caparazón en cúpula con placas, cuello largo y arrugado, patas de elefante."""
from modelo import C, P
from comun import *

CAP = hx('5f4f36'); CAP_L = hx('3a3022'); CAP_CL = hx('7d6a4a'); PIEL = hx('7b7464'); PIEL_OS = hx('5a5446')
UNA = hx('d8d0b8'); OJO = hx('101010')


def caparazon(p, cara, r):
    if cara == 'abajo':
        p.liso(r, cara, hx('b0a070'))
    else:
        p.caparazon(r, cara, CAP, CAP_L, CAP_CL)


def piel(p, cara, r):
    p.escamas(r, cara, PIEL, PIEL_OS)


def pata(p, cara, r):
    p.escamas(r, cara, PIEL, PIEL_OS)
    if cara == 'frente':
        u, v, w, h = r
        for x in range(u, u + w, 2):
            p.put(x, v + h - 1, UNA)


def modelo():
    concha = P('shell', (0, 17, 0), cajas=[
        C((-6, -4, -7), (12, 6, 14), caparazon),
        C((-5, -7, -6), (10, 3, 12), caparazon),
        C((-3, -8, -4), (6, 1, 8), caparazon),
        C((-6.5, 1, -7.5), (13, 1, 15), liso(CAP_L)),
    ])
    cabeza = P('neck', (0, 16.5, -6.5), (-25, 0, 0), cajas=[C((-1.5, -1.5, -5), (3, 3, 5), piel)], hijos=[
        P('head', (0, 0, -5), (25, 0, 0), cajas=[
            C((-2, -2.5, -4), (4, 3.5, 4), piel, detalle=ojos_lado(OJO, desde_frente=1, fila=1)),
        ], hijos=[P('jaw', (0, 1, -1), cajas=[C((-1.5, 0, -3), (3, 1, 3), liso(PIEL_OS))])]),
    ])
    p = lambda n, x, z: P(n, (x, 18.5, z), cajas=[C((-1.5, 0, -1.5), (3, 5.5, 3), pata, clave='pata')])
    return P('root', hijos=[
        concha, cabeza,
        p('right_front_leg', -4, -4.5), p('left_front_leg', 4, -4.5),
        p('right_hind_leg', -4, 4.5), p('left_hind_leg', 4, 4.5),
        P('tail', (0, 17, 7), (30, 0, 0), cajas=[C((-0.5, 0, 0), (1, 1, 2), liso(PIEL))]),
    ])
