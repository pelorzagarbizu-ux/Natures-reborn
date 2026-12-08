"""Búho real: plumaje pardo anaranjado con listas y motas oscuras, pecho leonado con rayas verticales negras,
disco facial más claro con el borde oscuro, cejas y penachos (orejas) grandes y oscuros, ojos naranja enormes,
garganta blanca, pico negro ganchudo, patas emplumadas color ante y garras negras."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar
from pinceles2 import plumon

PARDO = hx('8a5e36'); PARDO_OS = hx('5a3a20'); OCRE = hx('c08a4e'); OCRE_CL = hx('d8aa6c'); NEGRO = hx('1e140c')
BLANCO = hx('efe6d4'); NARANJA = hx('f08a14'); NARANJA_CL = hx('ffb030'); PUPILA = hx('050302'); ANTE = hx('d8b888')
PICO = hx('2a2420')


def moteado(base, oscuro, claro):
    def f(p, cara, r):
        u, v, w, h = r
        for x in range(u, u + w):
            for y in range(v, v + h):
                c = base
                q = p.rng.random()
                if q < 0.22:
                    c = oscuro
                elif q < 0.35:
                    c = claro
                if (y - v) % 3 == 0 and p.rng.random() < 0.5:
                    c = oscuro      # listado horizontal
                p.put(x, y, c)
    return f


def pecho(p, cara, r):
    u, v, w, h = r
    if cara == 'frente':
        for x in range(u, u + w):
            for y in range(v, v + h):
                c = OCRE_CL if p.rng.random() > 0.2 else OCRE
                if (x - u) % 2 == 1 and p.rng.random() < 0.55 and y > v:
                    c = PARDO_OS if p.rng.random() > 0.3 else NEGRO   # rayas verticales del pecho
                p.put(x, y, c)
        for x in range(u, u + w):
            p.put(x, v, BLANCO)     # garganta blanca
    else:
        moteado(PARDO, PARDO_OS, OCRE)(p, cara, r)
        if cara == 'abajo':
            for x in range(u, u + w):
                for y in range(v, v + h):
                    p.put(x, y, OCRE_CL if p.rng.random() > 0.3 else OCRE)


def cabeza_p(p, cara, r):
    u, v, w, h = r
    moteado(PARDO, PARDO_OS, OCRE)(p, cara, r)
    if cara == 'frente':
        # disco facial: ocre claro con borde negro
        for x in range(u, u + w):
            for y in range(v, v + h):
                borde = x in (u, u + w - 1)
                p.put(x, y, NEGRO if borde else (OCRE_CL if p.rng.random() > 0.2 else OCRE))
        for x0 in (u + 1, u + w - 3):          # ojos naranja de 2x2 con pupila
            for dx in range(2):
                for dy in range(2):
                    p.put(x0 + dx, v + 1 + dy, NARANJA)
            p.put(x0 + (1 if x0 == u + 1 else 0), v + 2, PUPILA)
            p.put(x0 + (0 if x0 == u + 1 else 1), v + 1, NARANJA_CL)
            for dx in range(2):
                p.put(x0 + dx, v, PARDO_OS)     # ceja
        for y in range(v, v + h):               # línea clara entre los ojos
            p.put(u + w // 2, y, BLANCO if y < v + 3 else OCRE_CL)
        for x in range(u + 1, u + w - 1):
            p.put(x, v + h - 1, BLANCO)


def penacho(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, PARDO_OS if p.rng.random() > 0.3 else NEGRO)
    if cara == 'frente':
        for y in range(v, v + h):
            p.put(u, y, OCRE)


def pico(p, cara, r):
    p.liso(r, cara, PICO)


def ala(p, cara, r):
    u, v, w, h = r
    moteado(PARDO, PARDO_OS, OCRE)(p, cara, r)
    if cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):          # remeras con barras
            if (x - u) % 2 == 0:
                for y in range(v + h // 2, v + h):
                    p.put(x, y, OCRE if (y - v) % 2 else PARDO_OS)


def cola(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, PARDO_OS if (y - v) % 2 == 0 else OCRE)


def pata(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, ANTE if p.rng.random() > 0.2 else OCRE_CL)


def garra(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, ANTE)
    if cara in ('frente', 'arriba'):
        for x in range(u, u + w, 2):
            p.put(x, v + h - 1 if cara == 'frente' else v, NEGRO)


def modelo():
    cuerpo = P('body', (0, 18, 0), (-12, 0, 0), cajas=[
        C((-3, -4, -2.5), (6, 8, 5), pecho),
    ], hijos=[
        P('right_wing', (-3, -3.5, -1), (0, 0, 0), cajas=[C((-1, 0, -1), (1, 7, 5), ala, clave='ala')]),
        P('left_wing', (3, -3.5, -1), (0, 0, 0), cajas=[C((0, 0, -1), (1, 7, 5), ala, clave='ala')]),
        P('tail', (0, 3.5, 2.5), (35, 0, 0), cajas=[C((-2, 0, -0.5), (4, 3, 1), cola)]),
    ])
    cabeza = P('head', (0, 14, -0.5), cajas=[
        C((-3.5, -5, -2.5), (7, 5, 5), cabeza_p),
    ], hijos=[
        P('beak', (0, -2, -2.5), cajas=[C((-0.5, 0, -1), (1, 2, 1), pico)]),
        P('right_tuft', (-2.2, -5, -0.5), (-10, 0, -20), cajas=[C((-0.5, -3, -1), (1, 3, 2), penacho, clave='penacho')]),
        P('left_tuft', (2.2, -5, -0.5), (-10, 0, 20), cajas=[C((-0.5, -3, -1), (1, 3, 2), penacho, clave='penacho')]),
    ])
    pata_p = lambda n, x: P(n, (x, 21, 0), cajas=[
        C((-1, 0, -1), (2, 2, 2), pata, clave='pata'),
        C((-1, 2, -2), (2, 1, 3), garra, clave='garra'),
    ])
    return P('root', hijos=[cuerpo, cabeza, pata_p('right_leg', -1.5), pata_p('left_leg', 1.5)])
