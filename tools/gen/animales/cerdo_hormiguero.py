"""Cerdo hormiguero: cuerpo arqueado, hocico largo tubular, orejas largas y cola gruesa."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar

SEMILLA = [0]
BASE = {'LOMO': 'b0a090', 'LOMO2': 'a09080', 'VIENTRE': 'd0c4b4', 'MOTA': 'c8a888', 'MOTA2': '5a4a40', 'OJO': '0a0808', 'NARIZ': 'd09898', 'DENS': '0.1'}
TIPOS = [None] + [{'LOMO': '8a7a6a', 'LOMO2': '7a6a5a', 'VIENTRE': 'b4a898'}, {'LOMO': 'c8a878', 'LOMO2': 'b89868', 'VIENTRE': 'e0c8a0'}, {'LOMO': 'd4c8c0', 'LOMO2': 'c4b8b0', 'VIENTRE': 'ece4dc', 'NARIZ': 'e8a8a8'}]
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
    cabeza = P('head', (0, 15.4, -4.0), cajas=[
        C((-2.0, -2.0, -4), (4, 4, 4), cara_l, clave='craneo'),
        C((-1.0, -1.5, -8), (2, 3, 4), hocico_l, clave='hocico'),
        C((-1.5, -5.0, -2.0), (1, 3, 1), oreja_l, clave='orejaD'), C((0.5, -5.0, -2.0), (1, 3, 1), oreja_l, clave='orejaI'),
        
    ])
    cola = P('tail', (0, -0.6000000000000001, 4.5), cajas=[C((-1.5, -1.5, 0), (3, 3, 6), cola_l, clave='cola')])
    body = P('body', (0, 16.0, 0), cajas=[C((-3.0, -3.0, -4.5), (6, 6, 9), pelo, clave='torso')], hijos=[cola])

    def pata(n, x, z, grande):
        return P(n, (x, 18.5, z), cajas=[C((-1.0, 0, -1.0), (2, 5.5, 2), pata_l, clave='pata'),
                C((-1.0, 4.5, -2.0), (2, 1, 1), pata_l, clave='garra'),])
    return P('root', hijos=[body, cabeza, pata('right_front_leg', -2.0, -3.0, 0), pata('left_front_leg', 2.0, -3.0, 0),
                            pata('right_hind_leg', -2.0, 3.0, 0), pata('left_hind_leg', 2.0, 3.0, 0)])
