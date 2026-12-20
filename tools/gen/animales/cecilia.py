"""Cecilia: anfibio sin patas, alargado como una lombriz, con anillos y cabeza roma."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar

SEMILLA = [0]
BASE = {'LOMO': '5a5a7a', 'LOMO2': '4a4a6a', 'VIENTRE': '9a9ab0', 'MOTA': '7a7a9a', 'OJO': '4a4a6a', 'PUPILA': '3a3a5a', 'DENS': '0.0', 'ANILLO': 'e8d878'}
TIPOS = [None] + [{'LOMO': 'c88aa0', 'LOMO2': 'b87a90', 'VIENTRE': 'e8b8c8', 'MOTA': 'd89ab0'}, {'LOMO': '3a3a3a', 'LOMO2': '2e2e2e', 'VIENTRE': '6a6a6a', 'MOTA': '4a4a4a'}, {'LOMO': '5a8a8a', 'LOMO2': '4a7a7a', 'VIENTRE': '98b8b8', 'MOTA': '6a9a9a'}]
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
            t = (y - v) / max(1, h - 1)
            col = LOMO if p.rng.random() > 0.3 else LOMO2
            if (x + y) % 2 == 0:
                col = mezcla(col, LOMO2, 0.35)                      # escamas en filas alternas
            if cara == 'arriba' and x == u + w // 2:
                col = mezcla(col, MOTA, 0.45)                       # línea de la columna
            if cara == 'abajo':
                col = mezcla(VIENTRE, LOMO2, 0.15 if (x + y) % 2 else 0.0)
            else:
                if cara in ('lado_a', 'lado_b') and t > 0.65:
                    col = mezcla(col, VIENTRE, 0.6)
                if (x // 2 + y) % 4 == 0 and cara != 'abajo':
                    col = mezcla(col, MOTA, 0.55)
                if p.rng.random() < DENS * (1.4 if cara == 'arriba' else (1.0 - t * 0.8)):
                    col = MOTA
                    if p.rng.random() < 0.3:
                        col = oscurecer(MOTA, 0.2)
            p.put(x, y, col)


def cabeza_l(p, cara, r):
    u, v, w, h = r
    piel(p, cara, r)
    if cara in ('lado_a', 'lado_b'):
        for k in range(1, w):
            p.put(u + k, v + h - 1, oscurecer(LOMO, 0.45))           # línea de la boca
        p.put(u + w - 1, v + max(0, h - 2), oscurecer(LOMO, 0.3))
    if cara == 'frente':
        p.put(u + 1, v + h - 1, oscurecer(LOMO, 0.45))
        if w >= 3:
            p.put(u + w - 2, v + h - 1, oscurecer(LOMO, 0.45))
    if cara == 'arriba':
        p.put(u + w // 2, v, oscurecer(LOMO, 0.3))


def hocico_l(p, cara, r):
    u, v, w, h = r
    piel(p, cara, r)
    if cara == 'frente':
        p.put(u, v, oscurecer(LOMO, 0.5))                          # fosas nasales
        p.put(u + w - 1, v, oscurecer(LOMO, 0.5))
    if cara in ('lado_a', 'lado_b'):
        p.put(u + w - 1, v, oscurecer(LOMO, 0.5))


def ceja_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, mezcla(LOMO2, MOTA, 0.4) if p.rng.random() > 0.4 else oscurecer(LOMO2, 0.2))


def mandibula_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, mezcla(VIENTRE, LOMO, 0.25) if (x + y) % 2 else VIENTRE)


def ojo_b(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, OJO)
    if cara == 'frente':
        p.put(u, v, PUPILA)
    elif cara in ('lado_a', 'lado_b'):
        p.put(u + w // 2, v, oscurecer(OJO, 0.45))
    else:
        p.put(u, v, oscurecer(OJO, 0.3))


def pata_l(p, cara, r):
    u, v, w, h = r
    piel(p, cara, r)
    if cara in ('frente', 'lado_a', 'lado_b', 'detras'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, mezcla(LOMO, VIENTRE, 0.5))


def dedo_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, mezcla(VIENTRE, LOMO2, 0.35))
    if cara in ('frente', 'arriba'):
        p.put(u, v, oscurecer(LOMO2, 0.4))                         # uña


def espina_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, mezcla(LOMO2, MOTA, 0.5) if p.rng.random() > 0.3 else oscurecer(LOMO2, 0.25))


def cola_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            col = LOMO if p.rng.random() > 0.25 else LOMO2
            if (x + y) % 2 == 0:
                col = mezcla(col, LOMO2, 0.35)
            if cara == 'abajo':
                col = mezcla(VIENTRE, LOMO2, 0.2)
            elif False and (x - u) % 4 < 2:
                col = ANILLO
            elif cara == 'arriba' and x == u + w // 2:
                col = mezcla(col, MOTA, 0.4)
            p.put(x, y, col)


def modelo():
    tipo()
    cabeza = P('head', (0, 21.9, -6.5), cajas=[
        C((-1, -1, -3), (2, 2, 3), cabeza_l, clave='craneo'),
        C((-0.5, -0.5, -5), (1, 1, 2), hocico_l, clave='hocico'),
        C((-1, -2, -2.5), (2, 1, 2), ceja_l, clave='ceja'),
        C((-0.5, 1, -4.5), (1, 1, 4.5), mandibula_l, clave='mandibula'),
        C((-2, -1.5, -2.5), (1, 1, 2), ojo_b, clave='ojoD'),
        C((1, -1.5, -2.5), (1, 1, 2), ojo_b, clave='ojoI'),
        C((-1, -0.5, 0), (2, 1, 1), piel, clave='nuca'),
    ])
    cola = P('tail', (0, 0, 7), cajas=[C((-0.5, -0.2, 0), (1, 1, 1), cola_l, clave='cola1')], hijos=[
        P('tail_mid', (0, 0.2, 1), cajas=[C((-0.5, -0.2, 0), (1, 1, 1), cola_l, clave='cola2')], hijos=[
            P('tail_tip', (0, 0.2, 1), cajas=[C((-0.5, -0.2, 0), (1, 1, 1), cola_l, clave='cola3')])])])
    body = P('body', (0, 22, 0), cajas=[
        C((-1.5, -1, -7), (3, 2, 14), piel, clave='torso'),
        C((-1, -0.7, -8.5), (2, 1, 2), piel, clave='cuello'),
        C((-1.5, -1.5, 5), (3, 1, 2), piel, clave='cadera'),
    ], hijos=[cola])

    def pata(n, x, z, s):
        return P(n, (x, 22.7, z), (0, 0, s * 55), cajas=[
            C((-0.5, 0, -0.5), (1, 1, 1), pata_l, clave='pata'),
            C((-1, 0.5, -1), (2, 1, 2), pata_l, clave='pie'),
            C((-1, 0.5, -2), (1, 1, 1), dedo_l, clave='dedo'),
            C((0, 0.5, -2), (1, 1, 1), dedo_l, clave='dedo')])
    return P('root', hijos=[body, cabeza, pata('right_front_leg', -1.3, -5, -1), pata('left_front_leg', 1.3, -5, 1),
                            pata('right_hind_leg', -1.3, 5, -1), pata('left_hind_leg', 1.3, 5, 1)])
