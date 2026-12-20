"""Geco de cueva: pálido, de ojos enormes y patas largas con almohadillas."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar

SEMILLA = [0]
BASE = {'LOMO': 'c8b898', 'LOMO2': 'b8a888', 'VIENTRE': 'ece4d0', 'MOTA': '8a6a48', 'OJO': 'd8d048', 'PUPILA': '0a0808', 'DENS': '0.12', 'ANILLO': 'f4f0e0'}
TIPOS = [None] + [{'LOMO': 'b0b0a8', 'LOMO2': 'a0a098', 'VIENTRE': 'e4e4dc', 'MOTA': '505860', 'DENS': '0.18'}, {'LOMO': 'd8c0a0', 'LOMO2': 'c8b090', 'VIENTRE': 'f4ece0', 'MOTA': 'b88858', 'DENS': '0.2'}, {'LOMO': 'e8e0d4', 'LOMO2': 'dcd4c8', 'VIENTRE': 'fcf8f0', 'MOTA': 'd8b8b8', 'OJO': 'c83a3a', 'PUPILA': '6a0a0a', 'DENS': '0.08'}]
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
    hy = 19.8
    cabeza = P('head', (0, 19.0, -3.5), cajas=[
        C((-2.0, -1.5, -4), (4, 3, 4), cabeza_l, clave='craneo'),
        C((-1.5, -1.0, -6), (3, 2, 2), cabeza_l, clave='hocico'),
        C((-3.0, -2.5, -3.5), (2, 1, 3), ojo_b, clave='ojoD'),
        C((2.0, -2.5, -3.5), (2, 1, 3), ojo_b, clave='ojoI'),
    ])
    cola = P('tail', (0, 0, 4.0), cajas=[C((-1.0, -0.7, 0), (2, 2, 4), cola_l, clave='cola1')], hijos=[
        P('tail_mid', (0, 0.2, 4), cajas=[C((-0.5, -0.2, 0), (1, 1, 3), cola_l, clave='cola2')], hijos=[
            P('tail_tip', (0, 0.2, 3), cajas=[C((-0.5, -0.2, 0), (1, 1, 3), cola_l, clave='cola3')])])])
    body = P('body', (0, 19.5, 0), cajas=[
        C((-2.0, -1.5, -4.0), (4, 3, 8), piel, clave='torso'),
        
    ], hijos=[cola])

    def pata(n, x, z, s):
        return P(n, (x, 20.2, z), (0, 0, s * 55), cajas=[C((-0.5, 0, -0.5), (1, 3, 1), pata_l, clave='pata'),
                                                          C((-1, 2.5, -1), (2, 1, 2), pata_l, clave='pie')])
    return P('root', hijos=[body, cabeza, pata('right_front_leg', -1.9, -2.0, -1), pata('left_front_leg', 1.9, -2.0, 1),
                            pata('right_hind_leg', -1.9, 2.0, -1), pata('left_hind_leg', 1.9, 2.0, 1)])
