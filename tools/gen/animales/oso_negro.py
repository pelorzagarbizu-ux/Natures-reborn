"""Oso negro: cuerpo corpulento de pelaje oscuro, hocico claro, orejas redondas y garras."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar

SEMILLA = [0]
BASE = {'LOMO': '2c2622', 'LOMO2': '1c1816', 'VIENTRE': '3a322c', 'HOCICO': 'a88458', 'NARIZ': '0a0a0a', 'OJO': 'c08030', 'GARRA': 'd8d0b8'}
TIPOS = [None] + [
    {'LOMO': '6a4228', 'LOMO2': '583420', 'VIENTRE': '7a5234', 'HOCICO': 'c09c68'},
    {'LOMO': '7a5a38', 'LOMO2': '64482c', 'VIENTRE': '8a6a48', 'HOCICO': 'c8a878'},
    {'LOMO': 'd0c4a4', 'LOMO2': 'bcae8c', 'VIENTRE': 'dcd0b4', 'HOCICO': 'e8dcc0', 'GARRA': '9a8e78'}]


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


def pelo(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            col = LOMO if p.rng.random() > 0.35 else LOMO2
            if (x * 2 + y) % 5 == 0:
                col = mezcla(col, LOMO2, 0.6)                       # mechones largos
            if p.rng.random() < 0.1:
                col = aclarar(col, 0.14)                            # brillo del pelo
            if cara == 'abajo':
                col = mezcla(col, VIENTRE, 0.6)
            p.put(x, y, col)


def cara_l(p, cara, r):
    pelo(p, cara, r)
    u, v, w, h = r
    if cara == 'frente':
        for x in range(u + 1, u + w - 1):
            p.put(x, v + h - 1, mezcla(HOCICO, LOMO, 0.3))          # nace el hocico
        for ex in (u + 1, u + w - 2):                                # ojos de frente: ámbar con pupila y ceja
            p.put(ex, v + 2, OJO); p.put(ex, v + 3, (14, 10, 8)); p.put(ex, v + 1, oscurecer(LOMO2, 0.3))
    if cara in ('lado_a', 'lado_b'):
        fr = u + w - 1 if cara == 'lado_a' else u                   # borde que mira al frente
        ex = fr + (-1 if cara == 'lado_a' else 1)
        p.put(ex, v + 2, (14, 10, 8))                               # pupila
        p.put(ex + (-1 if cara == 'lado_a' else 1), v + 2, OJO)     # iris ámbar
        p.put(ex, v + 1, oscurecer(LOMO2, 0.3)); p.put(ex + (-1 if cara == 'lado_a' else 1), v + 1, oscurecer(LOMO2, 0.3))   # ceja


def hocico_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            c = HOCICO if p.rng.random() > 0.3 else mezcla(HOCICO, LOMO, 0.2)
            if p.rng.random() < 0.1:
                c = aclarar(c, 0.1)
            p.put(x, y, c)
    if cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, mezcla(HOCICO, LOMO2, 0.5))         # boca
    if cara == 'frente':
        for x in range(u, u + w):
            p.put(x, v + h - 1, mezcla(HOCICO, LOMO2, 0.5))


def nariz_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, NARIZ)
    if cara == 'arriba':
        p.put(u, v, mezcla(NARIZ, (90, 90, 96), 0.5))               # brillo húmedo


def ojo_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, OJO)
    p.put(u, v, (240, 210, 140))                                    # reflejo


def ceja_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, oscurecer(LOMO2, 0.2))


def oreja_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            c = LOMO if p.rng.random() > 0.3 else LOMO2
            if cara in ('frente', 'lado_a', 'lado_b') and (x - u) in range(1, w - 1) and (y - v) in range(1, h):
                c = mezcla(HOCICO, LOMO, 0.4)                       # interior claro
            p.put(x, y, c)


def mejilla_l(p, cara, r):
    pelo(p, cara, r)


def pecho_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, mezcla(LOMO, VIENTRE, 0.5) if p.rng.random() > 0.3 else LOMO)
    if cara == 'frente':
        for y in range(v, v + h):
            p.put(u + w // 2, y, mezcla(HOCICO, LOMO, 0.6))         # mancha clara del pecho


def pata_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            col = LOMO if p.rng.random() > 0.35 else LOMO2
            if (x + y * 2) % 5 == 0:
                col = mezcla(col, LOMO2, 0.6)
            if p.rng.random() < 0.08:
                col = aclarar(col, 0.14)
            p.put(x, y, col)


def zarpa_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            col = oscurecer(LOMO2, 0.15) if p.rng.random() > 0.3 else LOMO2
            if cara == 'abajo':
                col = mezcla(col, (60, 50, 46), 0.5)                # almohadilla
            p.put(x, y, col)


def garra_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, mezcla(GARRA, LOMO2, 0.45))


def cola_l(p, cara, r):
    pelo(p, cara, r)


def modelo():
    tipo()
    cabeza = P('head', (0, 13, -6.5), cajas=[
        C((-3, -3, -4), (6, 6, 4), cara_l, clave='craneo'),
        C((-1.5, 0, -7), (3, 3, 3), hocico_l, clave='hocico'),
        C((-1, 0, -7.5), (2, 1, 1), nariz_l, clave='nariz'),
        C((-3, -3.5, -3.2), (6, 1, 2), ceja_l, clave='ceja'),
        C((-3.5, 0, -2.5), (1, 3, 2), mejilla_l, clave='mejilla'),
        C((2.5, 0, -2.5), (1, 3, 2), mejilla_l, clave='mejilla'),
        C((-3.5, -4.5, -2.5), (2, 2, 2), oreja_l, clave='orejaD'),
        C((1.5, -4.5, -2.5), (2, 2, 2), oreja_l, clave='orejaI'),
    ])
    cola = P('tail', (0, -2, 5.5), cajas=[
        C((-1, 0, 0), (2, 2, 1), cola_l, clave='cola'),
    ])
    body = P('body', (0, 14.5, 0), cajas=[
        C((-4, -3.5, -5.5), (8, 7, 11), pelo, clave='torso'),
        C((-3, -4.5, -5), (6, 1, 4), pelo, clave='giba'),
        C((-3.5, -3.5, -6.5), (7, 6, 3), pecho_l, clave='pecho'),
        C((-3.5, -3, 4), (7, 6, 2), pelo, clave='grupa'),
        C((-3, 3, -3), (6, 1, 7), pelo, clave='barriga'),
    ], hijos=[cola])

    def pata(n, x, z, tras):
        cajas = [
            C((-1.5, 0, -1.5), (3, 2, 3), pata_l, clave='muslo'),
            C((-1.5, 2, -1.5), (3, 2, 3), pata_l, clave='canilla'),
            C((-1.5, 4, -2.5), (3, 2, 5), zarpa_l, clave='zarpa'),
            C((-1.5, 5, -3.3), (1, 1, 1), garra_l, clave='dedo'),
            C((-0.5, 5, -3.3), (1, 1, 1), garra_l, clave='dedo'),
            C((0.5, 5, -3.3), (1, 1, 1), garra_l, clave='dedo'),
        ]
        return P(n, (x, 18, z), cajas=cajas)
    return P('root', hijos=[body, cabeza,
                            pata('right_front_leg', -2.5, -3.5, False), pata('left_front_leg', 2.5, -3.5, False),
                            pata('right_hind_leg', -2.5, 3.5, True), pata('left_hind_leg', 2.5, 3.5, True)])
