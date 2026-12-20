"""Monstruo de Gila: cuerpo grueso de piel perlada negra con bandas rosa anaranjado y cola corta almacén de grasa."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar

SEMILLA = [0]
BASE = {'LOMO': '1a1612', 'LOMO2': '2a2218', 'VIENTRE': '3a2e22', 'MOTA': 'e8884a', 'OJO': '1a0a0a', 'PUPILA': '0a0808', 'DENS': '0.2', 'ANILLO': 'e8a068'}
TIPOS = [None] + [{'LOMO': '2a1e14', 'LOMO2': '3a2a1c', 'MOTA': 'f0a858', 'ANILLO': 'f0b878', 'DENS': '0.25'}, {'LOMO': '141010', 'LOMO2': '1e1a16', 'MOTA': 'd8604a', 'ANILLO': 'e87a5a', 'DENS': '0.18'}, {'LOMO': '3a3028', 'LOMO2': '4a3e32', 'VIENTRE': '5a4a3a', 'MOTA': 'f0d078', 'ANILLO': 'f4dc98', 'DENS': '0.22'}]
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
    hy = 20.3
    cabeza = P('head', (0, 19.5, -4.0), cajas=[
        C((-2.0, -1.5, -3), (4, 3, 3), cabeza_l, clave='craneo'),
        C((-1.5, -1.0, -5), (3, 2, 2), cabeza_l, clave='hocico'),
        C((-3.0, -2.5, -2.5), (1, 1, 2), ojo_b, clave='ojoD'),
        C((2.0, -2.5, -2.5), (1, 1, 2), ojo_b, clave='ojoI'),
    ])
    cola = P('tail', (0, 0, 4.5), cajas=[C((-1.5, -1.2, 0), (3, 3, 3), cola_l, clave='cola1')], hijos=[
        P('tail_mid', (0, 0.2, 3), cajas=[C((-1.0, -0.7, 0), (2, 2, 3), cola_l, clave='cola2')], hijos=[
            P('tail_tip', (0, 0.2, 3), cajas=[C((-0.5, -0.2, 0), (1, 1, 2), cola_l, clave='cola3')])])])
    body = P('body', (0, 20.0, 0), cajas=[
        C((-3.0, -2.0, -4.5), (6, 4, 9), piel, clave='torso'),
        
    ], hijos=[cola])

    def pata(n, x, z, s):
        return P(n, (x, 20.7, z), (0, 0, s * 55), cajas=[C((-0.5, 0, -0.5), (1, 2, 1), pata_l, clave='pata'),
                                                          C((-1, 1.5, -1), (2, 1, 2), pata_l, clave='pie')])
    return P('root', hijos=[body, cabeza, pata('right_front_leg', -2.9, -2.5, -1), pata('left_front_leg', 2.9, -2.5, 1),
                            pata('right_hind_leg', -2.9, 2.5, -1), pata('left_hind_leg', 2.9, 2.5, 1)])
