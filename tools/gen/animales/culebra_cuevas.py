"""Culebra de cuevas: cuerpo largo y bajo de escamas oscuras con bandas claras y cabeza triangular."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar

SEMILLA = [0]
BASE = {'LOMO': '3a2e24', 'LOMO2': '2e241c', 'VIENTRE': 'd8c8a8', 'MOTA': '6a5a3a', 'OJO': 'd8b028', 'PUPILA': '0a0808', 'DENS': '0.1', 'ANILLO': 'c8b890'}
TIPOS = [None] + [{'LOMO': '5a6a3a', 'LOMO2': '4a5a2a', 'VIENTRE': 'd8d8a8', 'MOTA': '8a9a5a', 'ANILLO': 'e0e0b0'}, {'LOMO': '8a5a30', 'LOMO2': '7a4a20', 'VIENTRE': 'e8d0a0', 'MOTA': 'c88a48', 'ANILLO': 'f0d8a8'}, {'LOMO': 'd8d0c0', 'LOMO2': 'c8c0b0', 'VIENTRE': 'f8f4ec', 'MOTA': 'e0a8a8', 'OJO': 'c83a3a', 'ANILLO': 'f0c8c8'}]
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
    hy = 21.8
    cabeza = P('head', (0, 21.0, -5.5), cajas=[
        C((-1.5, -1.0, -4), (3, 2, 4), cabeza_l, clave='craneo'),
        C((-1.0, -0.5, -6), (2, 1, 2), cabeza_l, clave='hocico'),
        C((-2.5, -2.0, -3.5), (1, 1, 2), ojo_b, clave='ojoD'),
        C((1.5, -2.0, -3.5), (1, 1, 2), ojo_b, clave='ojoI'),
    ])
    cola = P('tail', (0, 0, 6.0), cajas=[C((-1.5, -1.2, 0), (3, 3, 8), cola_l, clave='cola1')], hijos=[
        P('tail_mid', (0, 0.2, 8), cajas=[C((-1.0, -0.7, 0), (2, 2, 8), cola_l, clave='cola2')], hijos=[
            P('tail_tip', (0, 0.2, 8), cajas=[C((-0.5, -0.2, 0), (1, 1, 6), cola_l, clave='cola3')])])])
    body = P('body', (0, 21.5, 0), cajas=[
        C((-1.5, -1.5, -6.0), (3, 3, 12), piel, clave='torso'),
        
    ], hijos=[cola])

    def pata(n, x, z, s):
        return P(n, (x, 22.2, z), (0, 0, s * 55), cajas=[C((-0.5, 0, -0.5), (1, 1, 1), pata_l, clave='pata'),
                                                          C((-1, 0.5, -1), (2, 1, 2), pata_l, clave='pie')])
    return P('root', hijos=[body, cabeza, pata('right_front_leg', -1.4, -4.0, -1), pata('left_front_leg', 1.4, -4.0, 1),
                            pata('right_hind_leg', -1.4, 4.0, -1), pata('left_hind_leg', 1.4, 4.0, 1)])
