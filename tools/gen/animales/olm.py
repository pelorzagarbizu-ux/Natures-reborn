"""Olm: cuerpo alargado y pálido, cabeza chata, patas finas y cola aplanada."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar

SEMILLA = [0]
BASE = {'LOMO': 'ecd0c4', 'LOMO2': 'e0c4b8', 'VIENTRE': 'f8ece4', 'MOTA': 'd8a8a0', 'OJO': 'ecd0c4', 'PUPILA': 'd8b8b0', 'DENS': '0.04', 'ANILLO': 'f4f0e0'}
TIPOS = [None] + [{'LOMO': 'e8e0d8', 'LOMO2': 'dcd4cc', 'VIENTRE': 'f8f4ee', 'MOTA': 'c8c0b8'}, {'LOMO': 'dcb8a8', 'LOMO2': 'd0a898', 'VIENTRE': 'f0d8cc', 'MOTA': 'b88878'}, {'LOMO': '3a3a3a', 'LOMO2': '2e2e2e', 'VIENTRE': '5a5a5a', 'MOTA': '1a1a1a', 'OJO': '3a3a3a', 'PUPILA': '2a2a2a'}]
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
                pass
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
    hy = 22.3
    cabeza = P('head', (0, 21.5, -5.5), cajas=[
        C((-1.0, -1.0, -4), (2, 2, 4), cabeza_l, clave='craneo'),
        C((-0.5, -0.5, -6), (1, 1, 2), cabeza_l, clave='hocico'),
        C((-2.0, -2.0, -3.5), (1, 1, 2), ojo_b, clave='ojoD'),
        C((1.0, -2.0, -3.5), (1, 1, 2), ojo_b, clave='ojoI'),
    ])
    cola = P('tail', (0, 0, 6.0), cajas=[C((-1.5, -1.2, 0), (3, 3, 5), cola_l, clave='cola1')], hijos=[
        P('tail_mid', (0, 0.2, 5), cajas=[C((-1.0, -0.7, 0), (2, 2, 4), cola_l, clave='cola2')], hijos=[
            P('tail_tip', (0, 0.2, 4), cajas=[C((-0.5, -0.2, 0), (1, 1, 3), cola_l, clave='cola3')])])])
    body = P('body', (0, 22.0, 0), cajas=[
        C((-1.5, -1.0, -6.0), (3, 2, 12), piel, clave='torso'),
        
    ], hijos=[cola])

    def pata(n, x, z, s):
        return P(n, (x, 22.7, z), (0, 0, s * 55), cajas=[C((-0.5, 0, -0.5), (1, 1, 1), pata_l, clave='pata'),
                                                          C((-1, 0.5, -1), (2, 1, 2), pata_l, clave='pie')])
    return P('root', hijos=[body, cabeza, pata('right_front_leg', -1.4, -4.0, -1), pata('left_front_leg', 1.4, -4.0, 1),
                            pata('right_hind_leg', -1.4, 4.0, -1), pata('left_hind_leg', 1.4, 4.0, 1)])
