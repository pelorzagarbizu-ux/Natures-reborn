"""Camaleón velado: cuerpo aplanado de lado con cresta dorsal dentada, casco alto en la cabeza, ojos en torretas
que giran por separado, cola enroscada en espiral y patas en pinza. La textura es clara (verde pálido con bandas
y motas) porque el juego la tiñe con el color del bloque que pisa."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar

BASE = hx('e6efd6'); BANDA = hx('c3d3a6'); MOTA = hx('f8fbef'); OSCURO = hx('9fb07e'); CRESTA = hx('d4e0b8')
OJO = hx('101408'); TORRETA = hx('dbe7c4'); LENGUA = hx('e48aa0')


def piel(bandas=True):
    def f(p, cara, r):
        u, v, w, h = r
        for x in range(u, u + w):
            for y in range(v, v + h):
                q = p.rng.random()
                p.put(x, y, MOTA if q < 0.1 else oscurecer(BASE, 0.05) if q < 0.25 else BASE)
        if bandas and cara in ('lado_a', 'lado_b'):
            for x in range(u + 1, u + w, 3):   # bandas verticales irregulares
                for y in range(v, v + h - 1):
                    if p.rng.random() < 0.85:
                        p.put(x, y, BANDA)
                if p.rng.random() < 0.5 and x + 1 < u + w:
                    p.put(x + 1, v + h // 2, BANDA)
            for x in range(u, u + w):     # línea lateral clara
                p.put(x, v + h - 2, MOTA)
        if cara == 'abajo':
            for x in range(u, u + w):
                for y in range(v, v + h):
                    p.put(x, y, MOTA)
    return f


def cresta(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, CRESTA if (x - u) % 2 == 0 else OSCURO)


def cabeza(p, cara, r):
    piel(False)(p, cara, r)
    u, v, w, h = r
    if cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):   # línea de la boca
            p.put(x, v + h - 1, OSCURO)


def torreta(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, TORRETA if p.rng.random() > 0.2 else BANDA)
    if cara == 'frente':
        p.put(u + w // 2, v + h // 2, OJO)


def lengua(p, cara, r):
    p.liso(r, cara, LENGUA)


def pata(p, cara, r):
    piel(False)(p, cara, r)


def modelo():
    tramo = lambda n, rot, z0, hijos=(): P(n, (0, 0, z0), (rot, 0, 0), cajas=[C((-0.5, -0.5, 0), (1, 1, 3), piel(False), clave='cola')], hijos=hijos)
    cuerpo = P('body', (0, 19.5, 0), cajas=[
        C((-1.5, -2.5, -4), (3, 5, 7), piel()),
        C((-0.5, -4, -3), (1, 2, 6), cresta),
    ], hijos=[
        P('tail', (0, 0.5, 3), (-15, 0, 0), cajas=[C((-0.5, -0.5, 0), (1, 1, 3), piel(False), clave='cola')], hijos=[
            tramo('tail2', -50, 3, [tramo('tail3', -65, 3, [tramo('tail4', -75, 3)])]),
        ]),
    ])
    cab = P('head', (0, 19, -4), cajas=[
        C((-1.5, -2, -3), (3, 4, 3), cabeza),
        C((-1, -3.5, -1.5), (2, 2, 3), cresta, clave='casco'),
        C((-0.5, -5, -0.5), (1, 2, 3), cresta, clave='casco_alto'),
    ], hijos=[
        P('right_eye', (-1.4, -0.8, -1.8), cajas=[C((-1, -1, -1), (1, 2, 2), torreta, clave='ojo')]),
        P('left_eye', (1.4, -0.8, -1.8), cajas=[C((0, -1, -1), (1, 2, 2), torreta, clave='ojo')]),
        P('tongue', (0, 1, -3), cajas=[C((-0.5, -0.5, -1), (1, 1, 1), lengua)]),
    ])
    pata_p = lambda n, x, z: P(n, (x, 21, z), cajas=[C((-0.5, 0, -0.5), (1, 3, 1), pata, clave='pata')])
    return P('root', hijos=[cuerpo, cab, pata_p('right_front_leg', -1.8, -2.5), pata_p('left_front_leg', 1.8, -2.5),
                            pata_p('right_hind_leg', -1.8, 2), pata_p('left_hind_leg', 1.8, 2)])
