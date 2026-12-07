"""Mapache: pelaje gris entrecano, antifaz negro con cejas y hocico blancos, orejas redondeadas con borde blanco,
manos oscuras ágiles y cola espesa con cinco anillos negros."""
from modelo import C, P
from comun import *
from pintura import pelaje, mezcla, oscurecer, aclarar
from pinceles2 import anillos

GRIS = hx('8a8580'); GRIS_CL = hx('b3aea6'); GRIS_OS = hx('5a5652'); NEGRO = hx('1a1818'); BLANCO = hx('efece4')
PARDO = hx('7a6a58'); NARIZ = hx('121010'); OJO = hx('050505')


def pelo(p, cara, r):
    pelaje(p, r, cara, GRIS if cara != 'abajo' else GRIS_CL, mezcla(GRIS, PARDO, 0.3), mechon=0.14, densidad=0.35)
    u, v, w, h = r
    for _ in range(w * h // 4):
        p.put(u + p.rng.randrange(w), v + p.rng.randrange(h), GRIS_OS if p.rng.random() < 0.5 else GRIS_CL)


def cara_m(p, cara, r):
    pelo(p, cara, r)
    u, v, w, h = r
    if cara == 'frente':
        for x in range(u, u + w):
            p.put(x, v + 2, NEGRO)          # antifaz
            p.put(x, v + 1, BLANCO if 0 < x - u < w - 1 and (x - u) != w // 2 else GRIS)   # cejas
        for x0 in (u + 1, u + w - 2):
            p.put(x0, v + 2, OJO)
            p.put(x0, v + 3, NEGRO)
        for x in range(u + 1, u + w - 1):
            p.put(x, v + h - 1, BLANCO)
        p.put(u + w // 2, v + 1, NEGRO)    # raya negra entre los ojos
    elif cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):
            p.put(x, v + 2, NEGRO)
        for x in range(u, u + w):
            p.put(x, v + h - 1, BLANCO)


def hocico(p, cara, r):
    pelaje(p, r, cara, BLANCO, GRIS_CL, mechon=0.04)
    u, v, w, h = r
    if cara == 'frente':
        p.put(u + w // 2, v, NARIZ)
        if w > 2:
            p.put(u + w // 2 - 1, v, NARIZ)


def oreja(p, cara, r):
    pelaje(p, r, cara, GRIS_OS, NEGRO)
    u, v, w, h = r
    for x in range(u, u + w):
        p.put(x, v, BLANCO)


def cola(p, cara, r):
    anillos(p, r, cara, GRIS_CL, NEGRO, cada=2, grosor=1)
    u, v, w, h = r
    if cara == 'detras':
        p.liso(r, cara, NEGRO)


def pata(p, cara, r):
    pelo(p, cara, r)
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v + h // 2, v + h):
            p.put(x, y, NEGRO if p.rng.random() > 0.15 else GRIS_OS)


def modelo():
    cuerpo = P('body', (0, 17.5, 0), cajas=[
        C((-3, -3, -5), (6, 6, 10), pelo),
        C((-3.5, -3.2, 0), (7, 6, 5), pelo, clave='grupa'),
    ], hijos=[P('tail', (0, -2, 5), (-30, 0, 0), cajas=[C((-1.5, -1.5, 0), (3, 3, 9), cola)])])
    cab = P('head', (0, 16.5, -5), cajas=[
        C((-3, -2.5, -3), (6, 5, 3), cara_m),
        C((-1.5, 0, -5), (3, 2, 2), hocico),
        C((-3.6, -0.5, -2.6), (1, 3, 2), cara_m, clave='mejilla'),
        C((2.6, -0.5, -2.6), (1, 3, 2), cara_m, clave='mejilla'),
    ], hijos=[
        P('right_ear', (-2, -2.5, -1.5), (0, 0, -15), cajas=[C((-1, -2, -0.5), (2, 2, 1), oreja, clave='oreja')]),
        P('left_ear', (2, -2.5, -1.5), (0, 0, 15), cajas=[C((-1, -2, -0.5), (2, 2, 1), oreja, clave='oreja')]),
    ])
    pierna = lambda n, x, z: P(n, (x, 18.5, z), cajas=[C((-1, 0, -1), (2, 6, 2), pata, clave='pata')])
    return P('root', hijos=[cuerpo, cab, pierna('right_front_leg', -2, -3.5), pierna('left_front_leg', 2, -3.5),
                            pierna('right_hind_leg', -2.2, 3.5), pierna('left_hind_leg', 2.2, 3.5)])
