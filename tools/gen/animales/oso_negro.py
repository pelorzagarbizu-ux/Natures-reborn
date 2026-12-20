"""Oso negro: cuerpo corpulento de pelaje oscuro, hocico claro, orejas redondas y garras."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar

SEMILLA = [0]
BASE = {'LOMO': '2a2420', 'LOMO2': '1e1a18', 'VIENTRE': '3a322c', 'MOTA': '4a3e34', 'MOTA2': '14100e', 'OJO': '0a0808', 'NARIZ': '0a0a0a', 'DENS': '0.1'}
TIPOS = [None] + [{'LOMO': '5a3a24', 'LOMO2': '4a2e1c', 'VIENTRE': '6a4a30', 'MOTA2': '2a1a10'}, {'LOMO': '6a4a30', 'LOMO2': '5a3c24', 'VIENTRE': '8a6a48', 'MOTA2': '3a2616'}, {'LOMO': 'c8c0a8', 'LOMO2': 'b8b098', 'VIENTRE': 'd8d0b8', 'MOTA2': '5a5448'}]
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
            pass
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
    cabeza = P('head', (0, 15.4, -4.5), cajas=[
        C((-2.5, -2.5, -4), (5, 5, 4), cara_l, clave='craneo'),
        C((-1.5, -2.0, -6), (3, 2, 2), hocico_l, clave='hocico'),
        C((-2.5, -3.5, -2.0), (2, 1, 1), oreja_l, clave='orejaD'), C((0.5, -3.5, -2.0), (2, 1, 1), oreja_l, clave='orejaI'),
        
    ])
    cola = P('tail', (0, -0.6000000000000001, 5.0), cajas=[C((-1.0, -1.0, 0), (2, 2, 1), cola_l, clave='cola')])
    body = P('body', (0, 16.0, 0), cajas=[C((-3.5, -3.0, -5.0), (7, 6, 10), pelo, clave='torso')], hijos=[cola])

    def pata(n, x, z, grande):
        return P(n, (x, 18.5, z), cajas=[C((-1.5, 0, -1.5), (3, 5.5, 3), pata_l, clave='pata'),
                C((-1.5, 4.5, -2.5), (3, 1, 1), pata_l, clave='garra'),])
    return P('root', hijos=[body, cabeza, pata('right_front_leg', -2.0, -3.0, 0), pata('left_front_leg', 2.0, -3.0, 0),
                            pata('right_hind_leg', -2.0, 3.0, 0), pata('left_hind_leg', 2.0, 3.0, 0)])
