"""Salamandra gigante china: cuerpo enorme y aplanado, cabeza ancha, ojos diminutos y piel rugosa."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar

SEMILLA = [0]
BASE = {'LOMO': '6a5a44', 'LOMO2': '5a4a34', 'VIENTRE': 'a89878', 'MOTA': '2e2418', 'OJO': '0a0808', 'PUPILA': '0a0808', 'DENS': '0.22', 'ANILLO': 'f4f0e0'}
TIPOS = [None] + [{'LOMO': '7a6a52', 'LOMO2': '6a5a42', 'VIENTRE': 'b8a888', 'MOTA': '3a2e20'}, {'LOMO': '5a4e44', 'LOMO2': '4a3e34', 'VIENTRE': '988878', 'MOTA': '241a14'}, {'LOMO': 'd88a4a', 'LOMO2': 'c87a3a', 'VIENTRE': 'f0c898', 'MOTA': '8a4a1a'}]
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
                if False:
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
    cabeza = P('head', (0, 20.2, -6.5), cajas=[
        C((-3, -1, -5), (6, 2, 5), cabeza_l, clave='craneo'),
        C((-2.5, -0.5, -7), (5, 1, 2), hocico_l, clave='hocico'),
        C((-3, -2, -4.5), (6, 1, 2), ceja_l, clave='ceja'),
        C((-2.5, 1, -6.5), (5, 1, 6.5), mandibula_l, clave='mandibula'),
        C((-4, -1.5, -4.5), (1, 1, 2), ojo_b, clave='ojoD'),
        C((3, -1.5, -4.5), (1, 1, 2), ojo_b, clave='ojoI'),
        C((-3, -0.5, 0), (6, 1, 1), piel, clave='nuca'),
    ])
    cola = P('tail', (0, 0, 7), cajas=[C((-2, -1.7, 0), (4, 4, 6), cola_l, clave='cola1')], hijos=[
        P('tail_mid', (0, 0.2, 6), cajas=[C((-1.5, -1.2, 0), (3, 3, 5), cola_l, clave='cola2')], hijos=[
            P('tail_tip', (0, 0.2, 5), cajas=[C((-0.5, -0.2, 0), (1, 1, 4), cola_l, clave='cola3')])])])
    body = P('body', (0, 20.5, 0), cajas=[
        C((-3, -1.5, -7), (6, 3, 14), piel, clave='torso'),
        C((-2.5, -1.2, -8.5), (5, 2, 2), piel, clave='cuello'),
        C((-3, -2, 5), (6, 1, 2), piel, clave='cadera'),
    ], hijos=[cola])

    def pata(n, x, z, s):
        return P(n, (x, 21.7, z), (0, 0, s * 55), cajas=[
            C((-0.5, 0, -0.5), (1, 2, 1), pata_l, clave='pata'),
            C((-1, 1.5, -1), (2, 1, 2), pata_l, clave='pie'),
            C((-1, 1.5, -2), (1, 1, 1), dedo_l, clave='dedo'),
            C((0, 1.5, -2), (1, 1, 1), dedo_l, clave='dedo')])
    return P('root', hijos=[body, cabeza, pata('right_front_leg', -2.8, -5, -1), pata('left_front_leg', 2.8, -5, 1),
                            pata('right_hind_leg', -2.8, 5, -1), pata('left_hind_leg', 2.8, 5, 1)])
