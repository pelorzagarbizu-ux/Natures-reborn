"""Geco tokay (Gekko gecko): grande, gris azulado con motas naranjas, cabeza ancha, ojos amarillos, cola con bandas claras y dedos con almohadillas."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar

SEMILLA = [0]
BASE = dict(LOMO='6a8aa0', LOMO2='5a7a90', VIENTRE='c8d4d8', MOTA='e8782a', OJO='e8c828', PUPILA='0a0808', DENS='0.14', ANILLO='e8ecec')
TIPOS = [None,
         dict(LOMO='8a9a6a', LOMO2='7a8a5a', VIENTRE='d4dcc0', MOTA='d8581a', DENS='0.12'),
         dict(LOMO='4a5460', LOMO2='3a4450', VIENTRE='98a4a8', MOTA='c86a28', DENS='0.1'),
         dict(LOMO='7ab0c8', LOMO2='68a0b8', VIENTRE='e0eef0', MOTA='f0a830', OJO='f0e060', DENS='0.2')]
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
                if p.rng.random() < DENS * (1.4 if cara == 'arriba' else (1.0 - t * 0.8)):
                    col = MOTA
            p.put(x, y, col)


def cabeza_l(p, cara, r):
    u, v, w, h = r
    piel(p, cara, r)
    if cara in ('lado_a', 'lado_b'):
        for k in range(w):
            if k > 0:
                p.put(u + k, v + h - 1, oscurecer(LOMO, 0.4))           # línea de la boca


def ojo_b(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, OJO)
    if cara == 'frente':
        p.put(u, v, PUPILA)                                            # pupila vertical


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
            elif (x - u) % 4 < 2 and cara != 'abajo':
                col = ANILLO                                           # bandas claras en la cola
            p.put(x, y, col)


def modelo():
    tipo()
    cabeza = P('head', (0, 21.5, -5), cajas=[
        C((-2.5, -1.5, -4), (5, 3, 4), cabeza_l, clave='craneo'),
        C((-2, -1, -6), (4, 2, 2), cabeza_l, clave='hocico'),
        C((-3.5, -2.5, -3.5), (1, 1, 2), ojo_b, clave='ojoD'), C((2.5, -2.5, -3.5), (1, 1, 2), ojo_b, clave='ojoI'),
        C((-2.5, -1, -0.5), (5, 2, 2), piel, clave='nuca'),
    ])
    cola = P('tail', (0, 0, 5), cajas=[C((-1.5, -1.2, 0), (3, 3, 4), cola_l, clave='cola1')], hijos=[
        P('tail_mid', (0, 0.3, 4), cajas=[C((-1, -0.7, 0), (2, 2, 4), cola_l, clave='cola2')], hijos=[
            P('tail_tip', (0, 0.2, 4), cajas=[C((-0.5, -0.5, 0), (1, 1, 3), cola_l, clave='cola3')])])])
    body = P('body', (0, 22, 0), cajas=[
        C((-2.5, -1.7, -5), (5, 3, 10), piel, clave='torso'),
        C((-2, -2.2, -3), (4, 1, 6), piel, clave='lomo'),
    ], hijos=[cola])
    def pata(n, x, z, s):
        return P(n, (x, 22.2, z), (0, 0, s * 55), cajas=[C((-0.5, 0, -0.5), (1, 3, 1), pata_l, clave='pata'),
                                                        C((-1, 2.5, -1), (2, 1, 2), pata_l, clave='pie')])
    return P('root', hijos=[body, cabeza, pata('right_front_leg', -2.4, -3, -1), pata('left_front_leg', 2.4, -3, 1),
                            pata('right_hind_leg', -2.4, 3, -1), pata('left_hind_leg', 2.4, 3, 1)])
