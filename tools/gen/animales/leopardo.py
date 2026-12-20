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
            if cara == 'abajo' or (cara in ('lado_a', 'lado_b', 'frente', 'detras') and t > 0.75):
                col = mezcla(col, VIENTRE, 0.8 if cara == 'abajo' else 0.55)
            if cara in ('arriba', 'lado_a', 'lado_b') and (x + y // 2) % 5 == 0 and p.rng.random() < 0.8: col = MOTA
            p.put(x, y, col)


def cara_l(p, cara, r):
    pelo(p, cara, r)
    u, v, w, h = r
    if cara == 'frente':
        for x in range(u, u + w):
            p.put(x, v + h - 1, MOTA2)
        p.put(u + 1, v + 1, OJO); p.put(u + w - 2, v + 1, OJO)
    if cara in ('lado_a', 'lado_b'):
        p.put(u + w - 2 if cara == 'lado_a' else u + 1, v + 1, OJO)


def hocico_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, mezcla(LOMO, VIENTRE, 0.5))
    if cara == 'frente':
        p.put(u + w // 2, v, NARIZ)
        if w > 1: p.put(u + w // 2 - 1, v, NARIZ)


def oreja_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, LOMO2 if p.rng.random() > 0.2 else MOTA2)


def pata_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            col = LOMO if p.rng.random() > 0.3 else LOMO2
            if y >= v + h - 2: col = MOTA2
            p.put(x, y, col)


def cola_l(p, cara, r):
    pelo(p, cara, r)


def modelo():
    tipo()
    cabeza = P('head', (0, 15.0, -5.0), cajas=[
        C((-2.0, -2.0, -4), (4, 4, 4), cara_l, clave='craneo'),
        C((-1.0, -1.5, -5), (2, 2, 1), hocico_l, clave='hocico'),
        C((-2.0, -3.0, -2.0), (1, 1, 1), oreja_l, clave='orejaD'), C((1.0, -3.0, -2.0), (1, 1, 1), oreja_l, clave='orejaI'),
        
    ])
    cola = P('tail', (0, -0.5, 5.5), cajas=[C((-1.0, -1.0, 0), (2, 2, 10), cola_l, clave='cola')])
    body = P('body', (0, 15.5, 0), cajas=[C((-2.5, -2.5, -5.5), (5, 5, 11), pelo, clave='torso')], hijos=[cola])

    def pata(n, x, z, grande):
        return P(n, (x, 17.5, z), cajas=[C((-1.0, 0, -1.0), (2, 6.5, 2), pata_l, clave='pata'),
                ])
    return P('root', hijos=[body, cabeza, pata('right_front_leg', -1.5, -4.0, 0), pata('left_front_leg', 1.5, -4.0, 0),
                            pata('right_hind_leg', -1.5, 4.0, 0), pata('left_hind_leg', 1.5, 4.0, 0)])
