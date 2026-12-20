"""Geco leopardo (Eublepharis macularius): cuerpo bajo y ancho, cabeza triangular con ojos saltones de pupila vertical,
cola gruesa de almacén de grasa, patas abiertas a los lados y piel amarilla con motas negras. Variantes: clásico,
tangerina (naranja), mack snow (blanco con motas grises) y albino de rayas pardas (raro)."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar

SEMILLA = [0]
BASE = dict(LOMO='d8b848', LOMO2='c8a438', VIENTRE='f0e4b8', MOTA='3a2a1a', OJO='d8a020', PUPILA='0a0808', DENS='0.2', ANILLO='f4f0e0')
TIPOS = [None,
         dict(LOMO='e88c2c', LOMO2='d47820', VIENTRE='f8dca0', MOTA='6a3a18', DENS='0.1'),
         dict(LOMO='e8e4dc', LOMO2='d4d0c8', VIENTRE='f8f6f0', MOTA='6a6a70', OJO='4a4a50', DENS='0.18'),
         dict(LOMO='f0d878', LOMO2='e0c460', VIENTRE='fcf4d0', MOTA='9a6a38', OJO='c83a3a', PUPILA='6a0a0a', DENS='0.28')]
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
            elif (x - u + y - v) % 3 == 0 and cara != 'abajo':
                col = MOTA if p.rng.random() < 0.55 else col           # bandas oscuras en la cola
            p.put(x, y, col)


def modelo():
    tipo()
    cabeza = P('head', (0, 21.5, -5), cajas=[
        C((-2, -1.5, -4), (4, 3, 4), cabeza_l, clave='craneo'),
        C((-1.5, -1, -6), (3, 2, 2), cabeza_l, clave='hocico'),
        C((-3, -2.5, -3.5), (1, 1, 2), ojo_b, clave='ojoD'), C((2, -2.5, -3.5), (1, 1, 2), ojo_b, clave='ojoI'),
        C((-2, -1, -0.5), (4, 2, 2), piel, clave='nuca'),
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
