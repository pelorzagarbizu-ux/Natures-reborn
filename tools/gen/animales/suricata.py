"""Suricata: pequeña y esbelta, pelaje gris arena con bandas oscuras en el lomo, antifaz oscuro alrededor de los ojos,
hocico puntiagudo, orejas negras diminutas y cola fina con la punta negra. Puede erguirse sobre las patas traseras."""
from modelo import C, P
from comun import *
from pintura import pelaje, mezcla, oscurecer, aclarar

ARENA = hx('b49c76'); ARENA_CL = hx('d4c09a'); ARENA_OS = hx('8a7352'); BANDA = hx('5e4a34'); VIENTRE = hx('e0cfae')
NEGRO = hx('1c1712'); OJO = hx('0d0a08'); NARIZ = hx('2a201a')


def lomo(p, cara, r):
    pelaje(p, r, cara, ARENA if cara != 'abajo' else VIENTRE, mezcla(ARENA, VIENTRE, 0.7), mechon=0.1, densidad=0.25)
    u, v, w, h = r
    if cara == 'arriba':   # bandas transversales oscuras
        for y in range(v + 1, v + h, 2):
            for x in range(u, u + w):
                if p.rng.random() < 0.8:
                    p.put(x, y, BANDA)
    elif cara in ('lado_a', 'lado_b'):
        for x in range(u + 1, u + w, 2):
            if p.rng.random() < 0.7:
                p.put(x, v, BANDA)


def cara_s(p, cara, r):
    pelaje(p, r, cara, ARENA_CL, VIENTRE, mechon=0.05)
    u, v, w, h = r
    if cara in ('lado_a', 'lado_b'):
        x = u + w - 2 if cara == 'lado_a' else u + 1
        for dx in (-1, 0, 1):
            if u <= x + dx < u + w:
                p.put(x + dx, v + 1, NEGRO)
        p.put(x, v + 1, OJO)
    elif cara == 'frente':
        p.put(u, v + 1, NEGRO); p.put(u + w - 1, v + 1, NEGRO)
    elif cara == 'arriba':
        for y in range(v, v + h):
            p.put(u + w // 2, y, ARENA_OS)


def hocico(p, cara, r):
    pelaje(p, r, cara, ARENA_CL, VIENTRE, mechon=0.04)
    u, v, w, h = r
    if cara == 'frente':
        for x in range(u, u + w):
            p.put(x, v, NARIZ)


def oreja(p, cara, r):
    p.liso(r, cara, NEGRO)


def pata(p, cara, r):
    pelaje(p, r, cara, ARENA, ARENA_OS, mechon=0.06)
    u, v, w, h = r
    for x in range(u, u + w):
        p.put(x, v + h - 1, NEGRO)


def cola(p, cara, r):
    pelaje(p, r, cara, ARENA, ARENA_OS, mechon=0.05)
    u, v, w, h = r
    if cara in ('lado_a', 'lado_b'):
        for x in (range(u + w - 2, u + w) if cara == 'lado_b' else range(u, u + 2)):
            for y in range(v, v + h):
                p.put(x, y, NEGRO)
    elif cara in ('arriba', 'abajo'):
        for y in range(v + h - 2, v + h):
            for x in range(u, u + w):
                p.put(x, y, NEGRO)
    elif cara == 'detras':
        p.liso(r, cara, NEGRO)


def modelo():
    cuerpo = P('body', (0, 20.5, 2.5), cajas=[
        C((-1.5, -1.5, -7.5), (3, 3, 5), lomo),
        C((-1.5, -1.7, -2.5), (3, 3, 4), lomo, clave='cadera'),
        C((-1, 1, -7), (2, 1, 6), lambda p, c, r: pelaje(p, r, c, VIENTRE, VIENTRE), clave='panza'),
    ], hijos=[
        P('head', (0, -1, -7.5), cajas=[
            C((-1.5, -1.5, -3), (3, 3, 3), cara_s),
            C((-1, -0.5, -4.5), (2, 2, 2), hocico),
        ], hijos=[
            P('right_ear', (-1.5, -1, -1), cajas=[C((-0.5, -0.5, 0), (1, 1, 1), oreja, clave='oreja')]),
            P('left_ear', (1.5, -1, -1), cajas=[C((-0.5, -0.5, 0), (1, 1, 1), oreja, clave='oreja')]),
        ]),
        P('right_front_leg', (-1, 1, -6), cajas=[C((-0.5, 0, -0.5), (1, 3, 1), pata, clave='pata')]),
        P('left_front_leg', (1, 1, -6), cajas=[C((-0.5, 0, -0.5), (1, 3, 1), pata, clave='pata')]),
        P('tail', (0, -0.5, 1.5), (-25, 0, 0), cajas=[C((-0.5, -0.5, 0), (1, 1, 7), cola)]),
    ])
    pt = lambda n, x: P(n, (x, 21, 1.5), cajas=[C((-0.6, 0, -0.6), (1, 3, 2), pata, clave='pt')])
    return P('root', hijos=[cuerpo, pt('right_hind_leg', -1.2), pt('left_hind_leg', 1.2)])
