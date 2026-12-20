"""Rata topo desnuda (Heterocephalus glaber): cuerpo de salchicha sin pelo, piel rosada y arrugada con pelillos sueltos,
ojos diminutos, cabeza achatada con dos incisivos enormes fuera de los labios, patitas cortas y cola fina.
Variantes: rosa, gris rosada, beige dorada y reina (más grande y más arrugada, rara)."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar

SEMILLA = [0]
BASE = dict(PIEL='e0a8a0', PIEL2='c88c88', ARRUGA='b87474', DIENTE='f0e0a8', DIENTE2='d8c488', OJO='1a1010', BOCA='8a5050')
TIPOS = [None,
         dict(PIEL='b8a0a0', PIEL2='a08888', ARRUGA='8a7070'),
         dict(PIEL='dcc088', PIEL2='c4a470', ARRUGA='a08658'),
         dict(PIEL='cc8c88', PIEL2='b47474', ARRUGA='985858', DIENTE='e8d490')]


def tipo():
    g = globals()
    d = dict(BASE)
    t = TIPOS[SEMILLA[0] // 13]
    if t:
        d.update(t)
    for k, v in d.items():
        g[k] = hx(v)


def restaurar():
    globals().update({k: hx(v) for k, v in BASE.items()})


def piel(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            col = PIEL if p.rng.random() > 0.2 else PIEL2
            if cara in ('lado_a', 'lado_b', 'arriba') and (y - v) % 3 == 1 and p.rng.random() < 0.7:
                col = ARRUGA                                           # arrugas transversales
            if cara == 'abajo':
                col = mezcla(PIEL, PIEL2, 0.3)
            p.put(x, y, col)


def cabeza_l(p, cara, r):
    u, v, w, h = r
    piel(p, cara, r)
    if cara in ('lado_a', 'lado_b'):
        x = u + w - 2 if cara == 'lado_a' else u + 1
        p.put(x, v + 1, OJO)
        for k in range(w):
            if p.rng.random() < 0.5:
                p.put(u + k, v + h - 1, BOCA)
    if cara == 'frente':
        p.put(u, v + 1, OJO); p.put(u + w - 1, v + 1, OJO)


def diente(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, DIENTE if y - v < h - 1 else DIENTE2)


def pata_l(p, cara, r):
    piel(p, cara, r)


def cola_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, PIEL2)


def modelo():
    tipo()
    cabeza = P('head', (0, 20.5, -4.5), cajas=[
        C((-1.5, -2, -3), (3, 3, 4), cabeza_l, clave='craneo'),
        C((-1.5, -0.5, -5), (3, 2, 2), piel, clave='hocico'),
        C((-1, 1, -5.5), (1, 2, 1), diente, clave='dienteA'),
        C((0, 1, -5.5), (1, 2, 1), diente, clave='dienteB'),
        C((-2, -1.5, -0.5), (4, 3, 2), piel, clave='nuca'),
    ])
    body = P('body', (0, 21, 0), cajas=[
        C((-2.5, -2.5, -4.5), (5, 4, 9), piel, clave='torso'),
    ], hijos=[P('tail', (0, 0.5, 4.5), cajas=[C((-0.5, -0.5, 0), (1, 1, 3), cola_l, clave='cola')])])
    pata = lambda n, x, z: P(n, (x, 22, z), cajas=[C((-0.5, 0, -1), (1, 2, 2), pata_l, clave='pata')])
    return P('root', hijos=[body, cabeza, pata('right_front_leg', -2.5, -3), pata('left_front_leg', 2.5, -3),
                            pata('right_hind_leg', -2.5, 3), pata('left_hind_leg', 2.5, 3)])
