"""Pingüino macaroni: mediano, cabeza, garganta y espalda negras, vientre blanco, penachos de plumas amarillo
anaranjado que nacen en la frente y caen hacia atrás, pico grueso y abultado marrón rojizo con piel rosa en la base,
ojos rojos con un parche rosado y patas rosadas. Variantes: macaroni, real (cara blanca), joven e isabelino."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar
from pinceles2 import plumon

SEMILLA = [0]
BASE = dict(NEGRO='17181d', NEGRO_CL='2a2c34', CARA='17181d', GARGANTA='17181d', BLANCO='f4f2ec', PENACHO='f0a224', PENACHO_CL='f8cf4a',
            PICO='9e3f22', PICO_CL='c25a32', ROSA='e8a2a0', OJO='b8241e', PATA='e59a90')
TIPOS = [None,
         dict(CARA='f4f2ec', GARGANTA='f4f2ec', PENACHO='f4c640', PENACHO_CL='fbe27a'),
         dict(NEGRO='3a3a42', NEGRO_CL='55565e', CARA='3a3a42', GARGANTA='3a3a42', PENACHO='e0c060', PENACHO_CL='f0dc88',
              PICO='6e4a36', PICO_CL='8a6048', ROSA='c8a8a0', PATA='b89088'),
         dict(NEGRO='6b5646', NEGRO_CL='86705c', CARA='6b5646', GARGANTA='6b5646', BLANCO='f0e8d8', PENACHO='f4d46a', PENACHO_CL='faea9a',
              PATA='e8b0a0')]


def tipo():
    g = globals()
    d = dict(BASE)
    t = TIPOS[SEMILLA[0] // 13]
    if t:
        d.update(t)
    for k, v in d.items():
        g[k] = hx(v)


def restaurar():
    globals().update({k: hx(v) for k, v in BASE.items()})


def negro_p(p, cara, r):
    plumon(p, r, cara, NEGRO, oscurecer(NEGRO, 0.4), NEGRO_CL)


def cuerpo_p(p, cara, r):
    u, v, w, h = r
    if cara == 'frente':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, BLANCO if p.rng.random() > 0.08 else mezcla(BLANCO, NEGRO, 0.1))
        for x in range(u, u + w):   # garganta que baja en pico
            for y in range(v, v + (3 if 0 < x - u < w - 1 else 1)):
                p.put(x, y, GARGANTA)
    elif cara == 'abajo':
        p.liso(r, cara, BLANCO)
    else:
        negro_p(p, cara, r)


def cabeza_p(p, cara, r):
    u, v, w, h = r
    if cara == 'arriba':
        plumon(p, r, cara, NEGRO, oscurecer(NEGRO, 0.4), NEGRO_CL)
        return
    plumon(p, r, cara, CARA, oscurecer(CARA, 0.4), mezcla(CARA, NEGRO_CL, 0.3) if CARA != BLANCO else mezcla(BLANCO, NEGRO, 0.06))
    if cara in ('lado_a', 'lado_b'):
        x = u + w - 2 if cara == 'lado_a' else u + 1
        p.put(x, v + 2, OJO)
        for dx in (-1, 0, 1):   # parche rosado alrededor del ojo
            xx = x + dx
            if u <= xx < u + w:
                p.put(xx, v + 3, ROSA)
        p.put(x + (1 if cara == 'lado_a' else -1), v + 2, ROSA)
        for k in range(w - 1):   # el penacho empieza encima del ojo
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


def mandibula(p, cara, r):
    for x in range(r[0], r[0] + r[2]):
        for y in range(r[1], r[1] + r[3]):
            p.put(x, y, oscurecer(PICO, 0.15) if p.rng.random() > 0.2 else PICO)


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
    negro_p(p, cara, r)
    u, v, w, h = r
    if cara in ('frente', 'lado_b'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, BLANCO)
    if cara in ('detras', 'lado_a'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, mezcla(BLANCO, NEGRO, 0.2))


def pata(p, cara, r):
    p.liso(r, cara, PATA)


def dedo(p, cara, r):
    p.liso(r, cara, oscurecer(PATA, 0.2))


def cola_p(p, cara, r):
    negro_p(p, cara, r)


def modelo():
    tipo()
    cuerpo = P('body', (0, 22, 0), cajas=[
        C((-3.5, -10, -2.5), (7, 10, 5), cuerpo_p, clave='tronco'),
        C((-3, -8.5, -3.3), (6, 8, 1), cuerpo_p, clave='panza'),
        C((-3, -9.5, 2.3), (6, 8, 1), negro_p, clave='lomo'),
    ], hijos=[
        P('head', (0, -10, -0.3), cajas=[
            C((-2.5, -4, -2), (5, 4, 4), cabeza_p, clave='craneo'),
            C((-1, -4.6, -2.1), (2, 1, 2), penacho, clave='frente_p'),
        ], hijos=[
            P('beak', (0, -1.8, -2), (12, 0, 0), cajas=[
                C((-1, -0.8, -2.5), (2, 2, 3), pico, clave='pico'),
                C((-1, 1.2, -2.2), (2, 1, 2), mandibula, clave='mandibula'),
            ]),
            P('right_crest', (-1.6, -3.4, -1.5), (-20, 25, 0), cajas=[
                C((-0.5, -1, 0), (1, 2, 4), penacho, clave='penacho'),
                C((-0.5, -0.5, 3.5), (1, 2, 3), penacho, clave='penacho2'),
                C((-0.5, 0.5, 1), (1, 1, 3), penacho, clave='penacho3')]),
            P('left_crest', (1.6, -3.4, -1.5), (-20, -25, 0), cajas=[
                C((-0.5, -1, 0), (1, 2, 4), penacho, clave='penacho'),
                C((-0.5, -0.5, 3.5), (1, 2, 3), penacho, clave='penacho2'),
                C((-0.5, 0.5, 1), (1, 1, 3), penacho, clave='penacho3')]),
        ]),
        P('right_wing', (-3.5, -8.5, 0), (0, 0, 8), cajas=[C((-1, 0, -1.5), (1, 7, 3), aleta, clave='aleta')]),
        P('left_wing', (3.5, -8.5, 0), (0, 0, -8), cajas=[C((0, 0, -1.5), (1, 7, 3), aleta, clave='aleta')]),
        P('tail', (0, -1, 2.5), (40, 0, 0), cajas=[C((-1.5, 0, 0), (3, 1, 3), cola_p, clave='cola')]),
    ])
    pie = lambda n, x: P(n, (x, 22, -0.8), cajas=[
        C((-1, 0, -1), (2, 1, 2), pata, clave='tobillo'),
        C((-2, 1, -2.5), (4, 1, 4), pata, clave='pie'),
        C((-2, 1.2, -3.4), (1, 1, 1), dedo, clave='dedo'),
        C((-0.5, 1.2, -3.4), (1, 1, 1), dedo, clave='dedo'),
        C((1, 1.2, -3.4), (1, 1, 1), dedo, clave='dedo')])
    return P('root', hijos=[cuerpo, pie('right_leg', -1.5), pie('left_leg', 1.5)])
