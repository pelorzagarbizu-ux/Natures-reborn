"""Rata de monte: roedor pequeño de orejas grandes y cola larga."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar

SEMILLA = [0]
BASE = {'LOMO': '8a7864', 'LOMO2': '7a6854', 'VIENTRE': 'd8ccb8', 'MOTA': '6a5844', 'MOTA2': '3a2a20', 'OJO': '0a0808', 'NARIZ': 'c08888', 'DENS': '0.1'}
TIPOS = [None] + [{'LOMO': '6a625a', 'LOMO2': '5a524a', 'VIENTRE': 'b8b0a4'}, {'LOMO': 'a08060', 'LOMO2': '906f50', 'VIENTRE': 'e0d0b0'}, {'LOMO': 'e0d8cc', 'LOMO2': 'd0c8bc', 'VIENTRE': 'f4f0e8', 'OJO': 'a82828'}]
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
    cabeza = P('head', (0, 20.2, -3.0), cajas=[
        C((-1.5, -1.5, -3), (3, 3, 3), cara_l, clave='craneo'),
        C((-1.0, -1.0, -5), (2, 2, 2), hocico_l, clave='hocico'),
        C((-1.5, -3.5, -1.5), (1, 2, 1), oreja_l, clave='orejaD'), C((0.5, -3.5, -1.5), (1, 2, 1), oreja_l, clave='orejaI'),
        
    ])
    cola = P('tail', (0, -0.30000000000000004, 3.5), cajas=[C((-0.5, -0.5, 0), (1, 1, 7), cola_l, clave='cola')])
    body = P('body', (0, 20.5, 0), cajas=[C((-2.0, -1.5, -3.5), (4, 3, 7), pelo, clave='torso')], hijos=[cola])

    def pata(n, x, z, grande):
        return P(n, (x, 21.5, z), cajas=[C((-0.5, 0, -0.5), (1, 2.5, 1), pata_l, clave='pata'),
                ])
    return P('root', hijos=[body, cabeza, pata('right_front_leg', -1.5, -2.5, 0), pata('left_front_leg', 1.5, -2.5, 0),
                            pata('right_hind_leg', -1.5, 2.5, 0), pata('left_hind_leg', 1.5, 2.5, 0)])
