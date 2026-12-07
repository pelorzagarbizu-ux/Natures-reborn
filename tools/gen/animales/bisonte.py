"""Bisonte: joroba enorme cubierta de lana espesa, cabeza baja con barba, cuernos curvos y cuartos traseros más finos."""
from modelo import C, P
from comun import *

LANA = hx('4a3020'); LANA_CL = hx('5e4030'); LANA_OS = hx('2e1c12'); CUERPO = hx('6b4a32'); CUERPO_CL = hx('7f5a3e')
CUERNO = hx('2a2420'); CUERNO_CL = hx('5a524a'); OJO = hx('0c0806'); HOCICO = hx('2a221e'); PEZUNA = hx('1c1612')


def lana(p, cara, r):
    p.pelo(r, cara, LANA, LANA_CL, LANA_OS, ruido=0.35)


def pata(p, cara, r):
    p.pelo(r, cara, LANA_OS, ruido=0.1)
    u, v, w, h = r
    if cara != 'arriba':
        for x in range(u, u + w):
            for y in range(v + h - 2, v + h):
                p.put(x, y, PEZUNA)


def cuerno(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, CUERNO_CL if y == v else CUERNO)


def modelo():
    cuerpo = P('body', (0, 11, 0), cajas=[
        C((-6, -7, -9), (12, 13, 10), lana),                                     # delantera lanuda y alta
        C((-6.5, -9, -8), (13, 4, 8), lana),                                     # joroba
        C((-5, -5, 1), (10, 10, 11), pelo(CUERPO, CUERPO_CL)),                   # cuartos traseros
    ], hijos=[
        P('tail', (0, -3.5, 12), (15, 0, 0), cajas=[C((-0.5, 0, 0), (1, 8, 1), liso(LANA_OS)), C((-1, 7, -0.5), (2, 3, 2), liso(LANA_OS))]),
    ])
    cabeza = P('head', (0, 11, -9), (15, 0, 0), cajas=[
        C((-4, -4, -6), (8, 8, 6), lana, detalle=ojos_lado(OJO, desde_frente=1, fila=3)),
        C((-3, 0, -8), (6, 4, 2), liso(HOCICO)),
        C((-2.5, 4, -6), (5, 4, 3), plano_recortado(LANA_OS, None, 0.9, desde_abajo=False)),   # barba
    ], hijos=[
        P('right_horn', (-4, -2, -3), cajas=[C((-2, -0.5, -0.5), (2, 1, 1), cuerno, clave='cb'), C((-2.5, -3, -0.5), (1, 3, 1), cuerno, clave='cp')]),
        P('left_horn', (4, -2, -3), cajas=[C((0, -0.5, -0.5), (2, 1, 1), cuerno, clave='cb'), C((1.5, -3, -0.5), (1, 3, 1), cuerno, clave='cp')]),
    ])
    pd = lambda n, x, z: P(n, (x, 16, z), cajas=[C((-2, 0, -2), (4, 8, 4), pata, clave='pata')])
    return P('root', hijos=[
        cuerpo, cabeza,
        pd('right_front_leg', -3.5, -5), pd('left_front_leg', 3.5, -5),
        pd('right_hind_leg', -3, 8), pd('left_hind_leg', 3, 8),
    ])
