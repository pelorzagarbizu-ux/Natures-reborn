"""Elefante africano: enorme, piel gris arrugada, orejas gigantes en abanico con venas rosadas por dentro,
trompa de tres tramos con punta, colmillos de marfil, patas como columnas con uñas y cola con pincel."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar
from pinceles2 import arrugas

GRIS = hx('8a8580'); GRIS_OS = hx('5f5a56'); GRIS_CL = hx('a39e98'); ROSA = hx('b98a86'); VENA = hx('8d6462')
MARFIL = hx('efe6cf'); MARFIL_OS = hx('cdbf9c'); UNA = hx('d8d0bc'); OJO = hx('16110e'); NEGRO = hx('2a2624')


def piel(dir='h', dens=0.22):
    def f(p, cara, r):
        arrugas(p, r, cara, GRIS if cara != 'abajo' else GRIS_OS, mezcla(GRIS, GRIS_OS, 0.65), None, densidad=dens, semilla=r[0] + r[1], direccion=dir, ruido=0.1)
        u, v, w, h = r
        if cara == 'arriba':   # polvo rojizo en el lomo
            for _ in range(w * h // 14):
                p.put(u + p.rng.randrange(w), v + p.rng.randrange(h), hx('928679'))
    return f


def cabeza(p, cara, r):
    piel('h', 0.6)(p, cara, r)
    u, v, w, h = r
    if cara in ('lado_a', 'lado_b'):
        x = u + w - 3 if cara == 'lado_a' else u + 2
        p.put(x, v + 5, OJO); p.put(x, v + 4, GRIS_OS); p.put(x - 1 if cara == 'lado_a' else x + 1, v + 6, GRIS_OS)


def trompa(p, cara, r):
    u, v, w, h = r
    arrugas(p, r, cara, GRIS, GRIS_OS, GRIS_CL, densidad=0.4, semilla=r[1])
    if cara in ('frente', 'lado_a', 'lado_b', 'detras'):
        for y in range(v, v + h, 2):   # anillos de la trompa
            for x in range(u, u + w):
                if p.rng.random() < 0.8:
                    p.put(x, y, GRIS_OS)


def punta(p, cara, r):
    trompa(p, cara, r)
    u, v, w, h = r
    if cara == 'abajo':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, NEGRO)


def oreja(p, cara, r):
    u, v, w, h = r
    if cara == 'frente':   # cara interior: rosada con venas
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, mezcla(ROSA, GRIS, 0.35) if p.rng.random() > 0.2 else ROSA)
        x = u + w // 2
        for y in range(v + 1, v + h - 1):
            x += p.rng.choice((-1, 0, 0, 1))
            x = max(u + 1, min(u + w - 2, x))
            p.put(x, y, VENA)
            if p.rng.random() < 0.3:
                p.put(x + p.rng.choice((-1, 1)), y, VENA)
        for x in range(u, u + w):
            p.put(x, v, GRIS); p.put(x, v + h - 1, GRIS_OS)
        for y in range(v, v + h):
            p.put(u, y, GRIS); p.put(u + w - 1, y, GRIS)
    else:
        arrugas(p, r, cara, GRIS, GRIS_OS, GRIS_CL, densidad=0.5, semilla=r[0], direccion='v')


def colmillo(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, MARFIL if (y - v) < h - 2 else MARFIL_OS)


def pata(p, cara, r):
    arrugas(p, r, cara, GRIS, mezcla(GRIS, GRIS_OS, 0.7), None, densidad=0.35, semilla=r[0] * 3, ruido=0.08)
    u, v, w, h = r
    if cara in ('frente', 'lado_a', 'lado_b', 'detras'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, GRIS_OS)
        if cara == 'frente':
            for x in (u + 1, u + w // 2, u + w - 2):
                p.put(x, v + h - 2, UNA); p.put(x, v + h - 1, UNA)
    elif cara == 'abajo':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, hx('4a4542'))


def cola(p, cara, r):
    arrugas(p, r, cara, GRIS_OS, NEGRO, None, densidad=0.3, semilla=1)


def pincel(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, NEGRO if p.rng.random() > 0.25 else hx('47403b'))


OJOS = dict(modo='lado', iris='d8b860', desde=1)


SEMILLA = [0]
# gris de sabana, rebozado en polvo rojo, oscuro de bosque
TONOS = [('8a8580', '5f5a56', 'a39e98'), ('a5705a', '74493b', 'bd8a70'), ('5d5955', '3b3836', '77726c')]


def modelo():
    global GRIS, GRIS_OS, GRIS_CL
    GRIS, GRIS_OS, GRIS_CL = (hx(c) for c in TONOS[SEMILLA[0] // 13])
    cuerpo = P('body', (0, 0, 0), cajas=[
        C((-9, -12, -19), (18, 21, 37), piel()),
        C((-8, -11, 18), (16, 18, 3), piel(), clave='grupa'),
        C((-7.5, -13.5, -16), (15, 2, 17), piel(), clave='cruz'),
        C((-8.5, 7, -15), (17, 3, 31), piel(), clave='panza'),
        C((-9.5, -9, -15), (19, 12, 9), piel(), clave='hombros'),
    ], hijos=[
        P('tail', (0, -8, 21), (-15, 0, 0), cajas=[C((-0.5, 0, -0.5), (1, 12, 1), cola)], hijos=[
            P('tail_tip', (0, 12, 0), cajas=[C((-1, 0, -1), (2, 3, 2), pincel)]),
        ]),
    ])
    tramo = lambda n, y0, w, h, hijos=(), pintar=trompa: P(n, (0, y0, 0), cajas=[C((-w / 2, 0, -w / 2), (w, h, w), pintar)], hijos=hijos)
    cabeza_p = P('head', (0, -6, -19), cajas=[
        C((-6, -8, -9), (12, 13, 9), cabeza),
        C((-5, -10, -8), (10, 2, 7), piel(), clave='frente'),
        C((-3, 1, -11), (6, 4, 3), piel('v'), clave='base_trompa'),
        C((-5, -11.5, -7), (4, 2, 5), piel(), clave='bulto'),
        C((1, -11.5, -7), (4, 2, 5), piel(), clave='bulto'),
        C((-3, 4.5, -8.5), (6, 2, 4), piel(), clave='barbilla'),
    ], hijos=[
        P('trunk', (0, 4, -9.5), (8, 0, 0), cajas=[C((-2, 0, -2), (4, 8, 4), trompa)], hijos=[
            tramo('trunk2', 8, 3, 8, hijos=[tramo('trunk3', 8, 2, 7, pintar=punta)]),
        ]),
        P('right_tusk', (-3.5, 3.5, -9), (55, 0, 8), cajas=[C((-0.5, 0, -0.5), (1, 7, 1), colmillo, clave='colmillo')]),
        P('left_tusk', (3.5, 3.5, -9), (55, 0, -8), cajas=[C((-0.5, 0, -0.5), (1, 7, 1), colmillo, clave='colmillo')]),
        P('right_ear', (-5.5, -6, -4), (0, 30, 0), cajas=[C((-12, -2, 0), (12, 15, 1), oreja, clave='oreja')]),
        P('left_ear', (5.5, -6, -4), (0, -30, 0), cajas=[C((0, -2, 0), (12, 15, 1), oreja, clave='oreja2')]),
    ])
    pierna = lambda n, x, z: P(n, (x, 8, z), cajas=[C((-3, 0, -3), (6, 16, 6), pata, clave='pata'),
                                                   C((-3.5, 12, -3.5), (7, 4, 7), pata, clave='pie')])
    return P('root', hijos=[cuerpo, cabeza_p, pierna('right_front_leg', -5.5, -13), pierna('left_front_leg', 5.5, -13),
                            pierna('right_hind_leg', -5.5, 13), pierna('left_hind_leg', 5.5, 13)])
