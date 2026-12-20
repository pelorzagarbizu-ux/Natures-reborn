"""Varano de roca: lagarto grande y esbelto, hocico largo, cola larga y fuerte."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar

SEMILLA = [0]
BASE = {'LOMO': '6a6458', 'LOMO2': '5a5448', 'VIENTRE': 'b8b098', 'MOTA': 'c8bc98', 'OJO': 'c88a28', 'PUPILA': '0a0808', 'DENS': '0.12', 'ANILLO': '8a8470'}
TIPOS = [None] + [{'LOMO': '7a5a40', 'LOMO2': '6a4a30', 'VIENTRE': 'c8a888', 'MOTA': 'd8b890', 'DENS': '0.14'}, {'LOMO': '4a4a44', 'LOMO2': '3a3a34', 'VIENTRE': '8a887a', 'MOTA': '9a9888', 'DENS': '0.12'}, {'LOMO': '8a7a40', 'LOMO2': '7a6a30', 'VIENTRE': 'd8c888', 'MOTA': 'e8d878', 'DENS': '0.2'}]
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


def piel(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            if cara == 'abajo':
                col = VIENTRE
            else:
                t = (y - v) / max(1, h - 1)
                col = LOMO if p.rng.random() > 0.25 else LOMO2
                if cara in ('lado_a', 'lado_b') and t > 0.7:
                    col = mezcla(LOMO, VIENTRE, 0.6)
                if (x // 2 + y) % 4 == 0 and cara != 'abajo': col = MOTA
                if p.rng.random() < DENS * (1.4 if cara == 'arriba' else (1.0 - t * 0.8)):
                    col = MOTA
            p.put(x, y, col)


def cabeza_l(p, cara, r):
    u, v, w, h = r
    piel(p, cara, r)
    if cara in ('lado_a', 'lado_b'):
        for k in range(1, w):
            p.put(u + k, v + h - 1, oscurecer(LOMO, 0.4))


def ojo_b(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, OJO)
    if cara == 'frente':
        p.put(u, v, PUPILA)


def pata_l(p, cara, r):
    piel(p, cara, r)
    u, v, w, h = r
    if cara in ('frente', 'lado_a', 'lado_b', 'detras'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, mezcla(LOMO, VIENTRE, 0.5))


def cola_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            col = LOMO if p.rng.random() > 0.25 else LOMO2
            if cara == 'abajo':
                col = VIENTRE
            elif 0 and (x - u) % 4 < 2:
                col = ANILLO
            p.put(x, y, col)


def modelo():
    tipo()
    hy = 18.3
    cabeza = P('head', (0, 17.5, -5.0), cajas=[
        C((-1.5, -1.5, -6), (3, 3, 6), cabeza_l, clave='craneo'),
        C((-1.0, -1.0, -8), (2, 2, 2), cabeza_l, clave='hocico'),
        C((-2.5, -2.5, -5.5), (1, 1, 2), ojo_b, clave='ojoD'),
        C((1.5, -2.5, -5.5), (1, 1, 2), ojo_b, clave='ojoI'),
    ])
    cola = P('tail', (0, 0, 5.5), cajas=[C((-1.5, -1.2, 0), (3, 3, 6), cola_l, clave='cola1')], hijos=[
        P('tail_mid', (0, 0.2, 6), cajas=[C((-1.0, -0.7, 0), (2, 2, 6), cola_l, clave='cola2')], hijos=[
            P('tail_tip', (0, 0.2, 6), cajas=[C((-0.5, -0.2, 0), (1, 1, 5), cola_l, clave='cola3')])])])
    body = P('body', (0, 18.0, 0), cajas=[
        C((-2.5, -2.0, -5.5), (5, 4, 11), piel, clave='torso'),
        
    ], hijos=[cola])

    def pata(n, x, z, s):
        return P(n, (x, 18.7, z), (0, 0, s * 55), cajas=[C((-0.5, 0, -0.5), (1, 4, 1), pata_l, clave='pata'),
                                                          C((-1, 3.5, -1), (2, 1, 2), pata_l, clave='pie')])
    return P('root', hijos=[body, cabeza, pata('right_front_leg', -2.4, -3.5, -1), pata('left_front_leg', 2.4, -3.5, 1),
                            pata('right_hind_leg', -2.4, 3.5, -1), pata('left_hind_leg', 2.4, 3.5, 1)])
