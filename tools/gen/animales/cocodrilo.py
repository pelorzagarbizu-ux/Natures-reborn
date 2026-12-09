"""Cocodrilo del Nilo: largo y bajo, escamas en placas verde oliva con escudos dorsales en hileras, vientre amarillento,
ojos saltones sobre la cabeza, hocico largo con dientes que asoman, cola potente con doble cresta y patas abiertas."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar
from pinceles2 import placas, crestas

OLIVA = hx('5c6a3a'); OLIVA_OS = hx('3b4627'); OLIVA_CL = hx('7c8a52'); VIENTRE = hx('cdc59a'); VIENTRE_L = hx('a39c74')
DIENTE = hx('f2eedc'); OJO = hx('d3b33a'); PUPILA = hx('120f06'); BOCA = hx('d9a38a')


def escamas(cresta=True):
    def f(p, cara, r):
        if cara == 'abajo':
            placas(p, r, cara, VIENTRE, VIENTRE_L, None, tam=2, semilla=r[0])
            return
        placas(p, r, cara, OLIVA, OLIVA_OS, OLIVA_CL, tam=3 if cara == 'arriba' else 2, semilla=r[0] + r[1])
        u, v, w, h = r
        if cresta:
            crestas(p, r, cara, OLIVA, OLIVA_CL, cada=2)
        if cara in ('lado_a', 'lado_b') and h >= 3:
            for x in range(u, u + w):   # transición al vientre
                p.put(x, v + h - 1, mezcla(OLIVA, VIENTRE, 0.6))
                if p.rng.random() < 0.4:
                    p.put(x, v + h - 2, OLIVA_OS)
    return f


def craneo(p, cara, r):
    escamas(False)(p, cara, r)
    u, v, w, h = r
    if cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, DIENTE if (x - u) % 2 == 0 else OLIVA_OS)


def hocico(p, cara, r):
    escamas(False)(p, cara, r)
    u, v, w, h = r
    if cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):   # dientes superiores que asoman
            p.put(x, v + h - 1, DIENTE if (x - u) % 2 == 0 else OLIVA_OS)
    elif cara == 'frente':
        p.put(u + 1, v, OLIVA_OS); p.put(u + w - 2, v, OLIVA_OS)   # narinas


def mandibula(p, cara, r):
    u, v, w, h = r
    if cara == 'arriba':   # interior de la boca
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, BOCA)
        for y in range(v, v + h, 2):
            p.put(u, y, DIENTE); p.put(u + w - 1, y, DIENTE)
    else:
        escamas(False)(p, cara, r)
        if cara in ('lado_a', 'lado_b'):
            for x in range(u + 1, u + w, 2):
                p.put(x, v, DIENTE)


def ojo(p, cara, r):
    u, v, w, h = r
    p.liso(r, cara, OLIVA)
    if cara in ('lado_a', 'lado_b', 'frente'):
        p.put(u + w // 2, v, OJO)
        if w > 1:
            p.put(u + w // 2 - (cara == 'lado_b'), v, PUPILA)


def pata(p, cara, r):
    escamas(False)(p, cara, r)


OJOS = dict(modo='lado', iris='e8c830', desde=1, fila=0)


def modelo():
    tramo = lambda n, z0, tam, hijos=(): P(n, (0, 0, z0), cajas=[C((-tam[0] / 2, -tam[1] / 2, 0), tam, escamas())], hijos=hijos)
    cuerpo = P('body', (0, 20.5, 0), cajas=[
        C((-4, -2.5, -8), (8, 5, 16), escamas()),
        C((-2.5, -3.4, -7), (1, 1, 14), ojo, clave='escudo'),
        C((1.5, -3.4, -7), (1, 1, 14), ojo, clave='escudo'),
        C((-4.6, -1.5, -6), (1, 3, 12), escamas(False), clave='flanco'),
        C((3.6, -1.5, -6), (1, 3, 12), escamas(False), clave='flanco'),
    ], hijos=[
        P('tail', (0, -0.5, 8), cajas=[C((-3, -2, 0), (6, 4, 8), escamas()), C((-0.5, -3, 0), (1, 1, 8), ojo, clave='cresta_cola')], hijos=[
            tramo('tail2', 8, (4, 3, 8), [tramo('tail3', 8, (2, 2, 8))]),
        ]),
    ])
    cabeza = P('head', (0, 20, -8), cajas=[
        C((-3, -2.5, -6), (6, 4, 6), craneo),
        C((-2, -1.5, -14), (4, 3, 8), hocico),
        C((-2.6, -3.5, -4.5), (1, 1, 2), ojo, clave='ojo'),
        C((1.6, -3.5, -4.5), (1, 1, 2), ojo, clave='ojo'),
        C((-1.5, -2.2, -13.6), (3, 1, 2), hocico, clave='narinas'),
        C((-3.4, -2, -6), (1, 3, 5), craneo, clave='carrillo'),
        C((2.4, -2, -6), (1, 3, 5), craneo, clave='carrillo'),
    ], hijos=[P('jaw', (0, 1.5, -5), cajas=[C((-2.5, 0, -9), (5, 1, 9), mandibula)])])
    pata_p = lambda n, x, z, sgn: P(n, (x, 20.5, z), (0, 0, 30 * sgn), cajas=[
        C((-1, 0, -1), (2, 3, 2), pata, clave='pata'),
        C((-1.5, 2.5, -2), (3, 1, 3), pata, clave='pie'),
    ])
    return P('root', hijos=[cuerpo, cabeza, pata_p('right_front_leg', -4, -5, 1), pata_p('left_front_leg', 4, -5, -1),
                            pata_p('right_hind_leg', -4, 5, 1), pata_p('left_hind_leg', 4, 5, -1)])
