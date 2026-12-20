"""Leopardo: felino esbelto de pelaje dorado con rosetas oscuras y cola larga."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar

SEMILLA = [0]
BASE = {'LOMO': 'd8b050', 'LOMO2': 'c8a040', 'VIENTRE': 'f0e4c0', 'MOTA': '2a1c10', 'MOTA2': '3a2a18', 'OJO': 'a8c828', 'NARIZ': 'd88888', 'DENS': '0.05'}
TIPOS = [None] + [{'LOMO': '1e1a18', 'LOMO2': '2a2420', 'VIENTRE': '3a342e', 'MOTA': '3a322c', 'MOTA2': '0a0808', 'OJO': 'd8b020'}, {'LOMO': 'e8dcc0', 'LOMO2': 'd8ccb0', 'VIENTRE': 'f8f4e8', 'MOTA': '7a6a58', 'OJO': 'a8c8d8'}, {'LOMO': 'e8a860', 'LOMO2': 'd89850', 'VIENTRE': 'f4dcb0', 'MOTA': '5a2a10'}]
FLAGS = ('DENS',)


def tipo():
    g = globals()
    d = dict(BASE)
    t = TIPOS[SEMILLA[0] // 13]
    if t:
        d.update(t)
    for k, v in d.items():
        g[k] = float(v) if k in FLAGS else hx(v)


def restaurar():
    globals().update({k: (float(v) if k in FLAGS else hx(v)) for k, v in BASE.items()})


def pelo(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            t = (y - v) / max(1, h - 1)
            col = LOMO if p.rng.random() > 0.3 else LOMO2
            if (x * 3 + y * 5) % 7 < 2:
                col = mezcla(col, LOMO2, 0.5)                       # mechones
            if p.rng.random() < 0.08:
                col = aclarar(col, 0.12)
            if cara == 'arriba' and x == u + w // 2:
                col = mezcla(col, MOTA2, 0.35)                      # raya del lomo
            if cara == 'abajo' or (cara in ('lado_a', 'lado_b', 'frente', 'detras') and t > 0.7):
                col = mezcla(col, VIENTRE, 0.85 if cara == 'abajo' else 0.55)
            if cara == 'frente' and abs(x - (u + w / 2 - 0.5)) < 1 and t > 0.3:
                col = mezcla(col, VIENTRE, 0.7)                     # babero del pecho
            if cara in ('arriba', 'lado_a', 'lado_b') and (x * 2 + y * 3) % 9 == 0: col = MOTA
            elif cara in ('arriba', 'lado_a', 'lado_b') and (x * 2 + y * 3) % 9 in (1, 8) and p.rng.random() < 0.4: col = mezcla(col, MOTA, 0.5)
            p.put(x, y, col)


def cara_l(p, cara, r):
    u, v, w, h = r
    pelo(p, cara, r)
    if cara == 'frente':
        for x in range(u, u + w):
            p.put(x, v + h - 1, MOTA2)                              # boca
        p.put(u + 1, v + 1, OJO); p.put(u + w - 2, v + 1, OJO)
        p.put(u + 1, v, oscurecer(LOMO2, 0.3)); p.put(u + w - 2, v, oscurecer(LOMO2, 0.3))   # cejas
        p.put(u + 1 if w > 3 else u, v + 1, OJO)
        if w >= 4:
            p.put(u + w // 2, v + h - 2, mezcla(VIENTRE, LOMO, 0.4))
    if cara in ('lado_a', 'lado_b'):
        ex = u + w - 2 if cara == 'lado_a' else u + 1
        p.put(ex, v + 1, OJO)
        p.put(ex, v, oscurecer(LOMO2, 0.3))
        p.put(u + w - 1 if cara == 'lado_a' else u, v + h - 1, MOTA2)


def hocico_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            c = mezcla(LOMO, VIENTRE, 0.55)
            if p.rng.random() < 0.15:
                c = aclarar(c, 0.1)
            p.put(x, y, c)
    if cara == 'frente':
        p.put(u + w // 2, v, NARIZ)
        if w > 1:
            p.put(u + w // 2 - 1, v, NARIZ)
        p.put(u, v + h - 1, MOTA2)
    if cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, mezcla(MOTA2, VIENTRE, 0.4))


def nariz_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, NARIZ)


def mejilla_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            c = mezcla(LOMO, VIENTRE, 0.6) if p.rng.random() > 0.3 else aclarar(mezcla(LOMO, VIENTRE, 0.6), 0.1)
            p.put(x, y, c)


def oreja_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            c = LOMO2 if p.rng.random() > 0.2 else MOTA2
            if cara == 'frente' and 0 < x - u < w - 1 and y - v > 0:
                c = mezcla(NARIZ, VIENTRE, 0.5)                     # interior de la oreja
            if y == v:
                c = oscurecer(c, 0.2)                               # borde
            p.put(x, y, c)


def pata_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            col = LOMO if p.rng.random() > 0.3 else LOMO2
            if (x * 3 + y * 5) % 7 < 2:
                col = mezcla(col, LOMO2, 0.5)
            if y >= v + h - 2:
                col = mezcla(col, MOTA2, 0.7)                       # patas más oscuras
            p.put(x, y, col)


def garra_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, mezcla(VIENTRE, MOTA2, 0.35))


def punta_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, MOTA2 if p.rng.random() > 0.2 else oscurecer(MOTA2, 0.2))


def cola_l(p, cara, r):
    pelo(p, cara, r)


def modelo():
    tipo()
    cabeza = P('head', (0, 15, -5), cajas=[
        C((-2, -2, -4), (4, 4, 4), cara_l, clave='craneo'),
        C((-1, -1.5, -5), (2, 2, 1), hocico_l, clave='hocico'),
        C((-0.5, -1.5, -6), (1, 1, 1), nariz_l, clave='nariz'),
        C((-3, -1, -4), (1, 2, 3), mejilla_l, clave='mejilla'),
        C((2, -1, -4), (1, 2, 3), mejilla_l, clave='mejilla'),
        C((-2, -3, -2.5), (1, 1, 1), oreja_l, clave='orejaD'),
        C((1, -3, -2.5), (1, 1, 1), oreja_l, clave='orejaI'),
    ])
    cola = P('tail', (0, -0.5, 5.5), cajas=[
        C((-1, -1, 0), (2, 2, 8), cola_l, clave='cola'),
        C((-1, -1, 8), (2, 2, 2), punta_l, clave='punta')])
    body = P('body', (0, 15.5, 0), cajas=[
        C((-2.5, -2.5, -5.5), (5, 5, 11), pelo, clave='torso'),
        C((-3.5, -2, 2.5), (1, 3, 3), pelo, clave='anca'),
        C((2.5, -2, 2.5), (1, 3, 3), pelo, clave='anca'),
        C((-3.5, -2, -5.5), (1, 3, 3), pelo, clave='hombro'),
        C((2.5, -2, -5.5), (1, 3, 3), pelo, clave='hombro'),
    ], hijos=[cola])

    def pata(n, x, z):
        return P(n, (x, 17.5, z), cajas=[
            C((-1, 0, -1), (2, 6, 2), pata_l, clave='pata'),
            C((-1.5, 5.5, -1.5), (3, 1, 3), pata_l, clave='zarpa'),
        ])
    return P('root', hijos=[body, cabeza, pata('right_front_leg', -1.5, -4), pata('left_front_leg', 1.5, -4),
                            pata('right_hind_leg', -1.5, 4), pata('left_hind_leg', 1.5, 4)])
