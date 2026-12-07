"""Pingüino macaroni: mediano, cabeza, garganta y espalda negras, vientre blanco, penachos de plumas amarillo
anaranjado que nacen en la frente y caen hacia atrás, pico grueso y abultado marrón rojizo con piel rosa en la base,
ojos rojos y patas rosadas."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar
from pinceles2 import plumon

NEGRO = hx('17181d'); NEGRO_CL = hx('2a2c34'); BLANCO = hx('f4f2ec'); PENACHO = hx('f0a224'); PENACHO_CL = hx('f8cf4a')
PICO = hx('9e3f22'); PICO_CL = hx('c25a32'); ROSA = hx('e8a2a0'); OJO = hx('b8241e'); PATA = hx('e59a90')


def cuerpo_p(p, cara, r):
    u, v, w, h = r
    if cara == 'frente':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, BLANCO if p.rng.random() > 0.08 else hx('e4e0d6'))
        for x in range(u, u + w):   # garganta negra que baja en pico
            for y in range(v, v + (2 if 0 < x - u < w - 1 else 1)):
                p.put(x, y, NEGRO)
    elif cara == 'abajo':
        p.liso(r, cara, BLANCO)
    else:
        plumon(p, r, cara, NEGRO, hx('0e0f13'), NEGRO_CL)


def cabeza_p(p, cara, r):
    plumon(p, r, cara, NEGRO, hx('0e0f13'), NEGRO_CL)
    u, v, w, h = r
    if cara in ('lado_a', 'lado_b'):
        x = u + w - 2 if cara == 'lado_a' else u + 1
        p.put(x, v + 2, OJO)
        # el penacho empieza encima del ojo
        for k in range(w - 1):
            xx = (x - k) if cara == 'lado_a' else (x + k)
            if u <= xx < u + w:
                p.put(xx, v + 1, PENACHO if k % 2 == 0 else PENACHO_CL)
    elif cara == 'frente':
        p.put(u + 1, v + 1, PENACHO); p.put(u + w - 2, v + 1, PENACHO)


def pico(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, PICO if p.rng.random() > 0.2 else PICO_CL)
    if cara in ('lado_a', 'lado_b'):
        x = u + w - 1 if cara == 'lado_a' else u
        for y in range(v, v + h):
            p.put(x, y, ROSA)   # piel rosada en la comisura


def penacho(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, PENACHO_CL if (x + y) % 3 == 0 else PENACHO)
    if cara in ('lado_a', 'lado_b'):
        for y in range(v, v + h):   # plumas sueltas en la punta
            if p.rng.random() < 0.5:
                p.put(u if cara == 'lado_a' else u + w - 1, y, (0, 0, 0, 0))


def aleta(p, cara, r):
    plumon(p, r, cara, NEGRO, hx('0e0f13'), NEGRO_CL)
    u, v, w, h = r
    if cara in ('frente', 'lado_b'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, BLANCO)


def pata(p, cara, r):
    p.liso(r, cara, PATA)


def modelo():
    cuerpo = P('body', (0, 22, 0), cajas=[C((-3, -10, -2.5), (6, 10, 5), cuerpo_p), C((-2.5, -8.5, -3.2), (5, 8, 1), cuerpo_p, clave='panza')], hijos=[
        P('head', (0, -10, -0.3), cajas=[C((-2, -4, -2), (4, 4, 4), cabeza_p)], hijos=[
            P('beak', (0, -1.8, -2), (12, 0, 0), cajas=[C((-1, -0.8, -2.5), (2, 2, 3), pico)]),
            P('right_crest', (-1.6, -3.4, -1.5), (-20, 25, 0), cajas=[C((-0.5, -1, 0), (1, 2, 4), penacho, clave='penacho'), C((-0.5, -0.5, 3.5), (1, 2, 3), penacho, clave='penacho2')]),
            P('left_crest', (1.6, -3.4, -1.5), (-20, -25, 0), cajas=[C((-0.5, -1, 0), (1, 2, 4), penacho, clave='penacho'), C((-0.5, -0.5, 3.5), (1, 2, 3), penacho, clave='penacho2')]),
        ]),
        P('right_wing', (-3, -8.5, 0), (0, 0, 8), cajas=[C((-1, 0, -1.5), (1, 6, 3), aleta, clave='aleta')]),
        P('left_wing', (3, -8.5, 0), (0, 0, -8), cajas=[C((0, 0, -1.5), (1, 6, 3), aleta, clave='aleta')]),
        P('tail', (0, -1, 2.5), (40, 0, 0), cajas=[C((-1.5, 0, 0), (3, 1, 2), lambda p, c, r: p.liso(r, c, NEGRO))]),
    ])
    pie = lambda n, x: P(n, (x, 22, -0.8), cajas=[C((-1, 0, -1), (2, 1, 2), pata, clave='tobillo'), C((-1.5, 1, -2.5), (3, 1, 4), pata, clave='pie')])
    return P('root', hijos=[cuerpo, pie('right_leg', -1.3), pie('left_leg', 1.3)])
