"""Guácharo: ave nocturna de cueva, pardo canela con motas blancas en alas y cola, pico claro ganchudo con cerdas largas,
ojos enormes oscuros, alas largas que sobrepasan la cola larga, patas pequeñas y débiles."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar, TRANSP

BASE_C = hx('8c5a38'); OSC = hx('55352a'); ROJIZO = hx('b0703e'); MOTA = hx('f0e6d2'); PICO = hx('d8c8a4'); PICO_OS = hx('8a7a60')
OJO = hx('1a0c08'); BRILLO = hx('c8643e'); PATA = hx('b89a94'); CERDA = hx('2a1c14'); VIENTRE = hx('b88a5c')
SEMILLA = [0]
TIPOS = [None,
         dict(BASE_C='5e3c2c', OSC='34201a', ROJIZO='80502e', VIENTRE='7a5638'),
         dict(BASE_C='7a6a5c', OSC='4a3e34', ROJIZO='94806c', VIENTRE='a89a88'),
         dict(BASE_C='a87c50', OSC='6a4a32', ROJIZO='c89460', VIENTRE='d4b488', MOTA='ffffff')]
BASE = {k: globals()[k] for k in ('BASE_C', 'OSC', 'ROJIZO', 'VIENTRE', 'MOTA')}


def tipo():
    g = globals()
    t = TIPOS[SEMILLA[0] // 13]
    for k, val in BASE.items():
        g[k] = hx(t[k]) if t and k in t else val


def restaurar():
    for k, val in BASE.items():
        globals()[k] = val


def plumas(base, oscuro, claro, motas=0.0):
    def f(p, cara, r):
        u, v, w, h = r
        for x in range(u, u + w):
            for y in range(v, v + h):
                c = base
                q = p.rng.random()
                if q < 0.2:
                    c = oscuro
                elif q < 0.34:
                    c = claro
                if motas and p.rng.random() < motas and (x + y) % 2 == 0:
                    c = MOTA
                p.put(x, y, c)
    return f


def cuerpo_p(p, cara, r):
    u, v, w, h = r
    plumas(BASE_C, OSC, ROJIZO, 0.1)(p, cara, r)
    if cara in ('frente', 'abajo'):
        for x in range(u, u + w):
            for y in range(v, v + h):
                if p.rng.random() < 0.8:
                    p.put(x, y, VIENTRE if p.rng.random() > 0.3 else ROJIZO)
        if cara == 'frente':
            for x in range(u, u + w):
                for y in range(v, v + h):
                    if p.rng.random() < 0.12:
                        p.put(x, y, MOTA)


def cabeza_p(p, cara, r):
    u, v, w, h = r
    plumas(BASE_C, OSC, ROJIZO, 0.08)(p, cara, r)
    if cara == 'frente':           # ojos enormes, solo delante
        for x0 in (u, u + w - 2):
            for dx in range(2):
                for dy in range(2):
                    p.put(x0 + dx, v + 1 + dy, OJO)
            p.put(x0 + (0 if x0 == u else 1), v + 1, BRILLO)
            for dx in range(2):
                p.put(x0 + dx, v, OSC)
        p.put(u + w // 2, v + 1, PICO_OS)


def ala_p(p, cara, r):
    u, v, w, h = r
    plumas(BASE_C, OSC, ROJIZO, 0.0)(p, cara, r)
    for x in range(u, u + w):
        for y in range(v, v + h):
            if (x * 3 + y * 5) % 7 == 0 and p.rng.random() < 0.8:
                p.put(x, y, MOTA)          # motas blancas en filas


def remera_p(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            c = OSC if (x - u) % 2 == 0 else mezcla(OSC, BASE_C, 0.4)
            if y == v + h - 1:
                c = mezcla(c, OSC, 0.4)
            if p.rng.random() < 0.12:
                c = MOTA
            p.put(x, y, c)


def cola_p(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            c = BASE_C if (y - v) % 3 else OSC       # barras oscuras
            if p.rng.random() < 0.15:
                c = MOTA if (y - v) % 3 else ROJIZO
            p.put(x, y, c)


def pico_p(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, PICO if p.rng.random() > 0.2 else mezcla(PICO, PICO_OS, 0.4))
    if cara in ('arriba',):
        for x in range(u, u + w):
            p.put(x, v, PICO_OS)


def gancho_p(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, PICO_OS if cara in ('frente', 'abajo') else mezcla(PICO, PICO_OS, 0.6))


def cerda_p(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, CERDA if p.rng.random() > 0.15 else OSC)


def pata_p(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, PATA if p.rng.random() > 0.25 else mezcla(PATA, OSC, 0.3))


def dedo_p(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, mezcla(PATA, OSC, 0.45))


def modelo():
    tipo()
    cuerpo = P('body', (0, 16, 0), (50, 0, 0), cajas=[
        C((-3.5, -4, -3), (7, 6, 6), cuerpo_p),                            # pecho ancho
        C((-3, 2, -2.5), (6, 4, 5), cuerpo_p),                             # lomo y barriga
        C((-2.5, 6, -2), (5, 2, 4), cuerpo_p),                             # rabadilla
        C((-3, -3.5, -3.8), (6, 5, 1), cuerpo_p),                          # pecho saliente
    ], hijos=[
        P('right_wing', (-3.5, -3.5, -1), cajas=[
            C((-1, 0, -1), (1, 7, 5), ala_p, clave='ala'),
            C((-2, 0, -1.5), (1, 5, 5), ala_p, clave='ala'),               # cobertoras
            C((-1, 7, 0), (1, 7, 4), remera_p, clave='rem'),               # remeras largas
        ]),
        P('left_wing', (3.5, -3.5, -1), cajas=[
            C((0, 0, -1), (1, 7, 5), ala_p, clave='ala'),
            C((1, 0, -1.5), (1, 5, 5), ala_p, clave='ala'),
            C((0, 7, 0), (1, 7, 4), remera_p, clave='rem'),
        ]),
        P('tail', (0, 7, 0.5), (-15, 0, 0), cajas=[
            C((-3, 0, -0.5), (6, 5, 1), cola_p, clave='cola'),
            C((-3.5, 4, -0.5), (7, 4, 1), cola_p, clave='cola'),
            C((-3, 7.5, -0.5), (6, 3, 1), cola_p, clave='cola'),
        ]),
    ])
    cabeza = P('head', (0, 14.5, -3.5), cajas=[
        C((-3, -4.5, -3), (6, 5, 5), cabeza_p),
        C((-3.4, -3.5, -2), (1, 3, 3), plumas(BASE_C, OSC, ROJIZO)),       # mejillas
        C((2.4, -3.5, -2), (1, 3, 3), plumas(BASE_C, OSC, ROJIZO)),
        C((-2.5, -5, -2.5), (5, 1, 4), plumas(OSC, OSC, BASE_C)),          # frente oscura
    ], hijos=[
        P('beak', (0, -1.5, -3), cajas=[
            C((-1.5, -0.5, -2), (3, 1, 2), pico_p),
            C((-1, 0.5, -2), (2, 1, 1), gancho_p),                         # gancho
            C((-0.5, 1.5, -2), (1, 1, 1), gancho_p),
            C((-2.5, -0.3, -1.5), (1, 1, 3), cerda_p, clave='cerda'),      # cerdas largas
            C((1.5, -0.3, -1.5), (1, 1, 3), cerda_p, clave='cerda'),
        ]),
    ])
    pata = lambda n, x: P(n, (x, 21, 2), cajas=[
        C((-0.5, 0, -0.5), (1, 3, 1), pata_p, clave='pata'),
        C((-1.5, 2.5, -2.5), (3, 0.5, 3), dedo_p, clave='dedo'),
    ])
    return P('root', hijos=[cuerpo, cabeza, pata('right_leg', -2), pata('left_leg', 2)])
