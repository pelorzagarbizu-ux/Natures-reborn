"""Narval (Monodon monoceros): gris moteado de negro en el lomo y blanco en el vientre, cabeza redonda y abultada sin pico, boca
pequeña, colmillo espiral larguísimo que sale del labio superior izquierdo, sin aleta dorsal (sólo una cresta baja) y cola con
los lóbulos curvados. Variantes: típico moteado, anciano pálido, juvenil gris azulado y leucístico (blanco; raro)."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar, TRANSP

SEMILLA = [0]
BASE = dict(LOMO='6a6e72', LOMO2='8a8e92', MOTA='2a2e32', VIENTRE='e8e8e4', MARFIL='f0ead8', MARFIL2='c8bca0', OJO='0a0a0c', ANILLO='4a4e52', DENS='0.30')
TIPOS = [None,
         dict(LOMO='b4b6b8', LOMO2='cacccc', MOTA='6a6e72', VIENTRE='f4f4f0', DENS='0.14'),
         dict(LOMO='4a5a6a', LOMO2='6a7a8a', MOTA='3a4a5a', VIENTRE='a8b4bc', DENS='0.06', MARFIL='e0dac8'),
         dict(LOMO='e8e6e0', LOMO2='f4f2ee', MOTA='c4c0b8', VIENTRE='fcfaf6', DENS='0.07', OJO='3a2a2a', ANILLO='d4a8a8')]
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


def frente_de(cara, x, u, w):
    return (u + w - 1 - x) / max(1, w - 1) if cara == 'lado_a' else (x - u) / max(1, w - 1)


def piel(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            t = (y - v) / max(1, h - 1)
            if cara == 'abajo':
                col = VIENTRE
            elif cara == 'arriba':
                col = LOMO if p.rng.random() > 0.2 else LOMO2
                if p.rng.random() < DENS * 1.4:
                    col = MOTA                                          # el moteado negro es más denso en el lomo
            elif cara in ('lado_a', 'lado_b'):
                corte = 0.62
                col = LOMO if t < corte else VIENTRE
                if abs(t - corte) < 0.06 and p.rng.random() < 0.5:
                    col = mezcla(LOMO, VIENTRE, 0.5)
                if col == LOMO and p.rng.random() < DENS * (1.2 - t):
                    col = MOTA
                elif col == LOMO and p.rng.random() < 0.2:
                    col = LOMO2
            else:
                col = LOMO if t < 0.6 else VIENTRE
            p.put(x, y, col)


def cabeza_l(p, cara, r):
    u, v, w, h = r
    piel(p, cara, r)
    if cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):
            f = frente_de(cara, x, u, w)
            if f < 0.7:
                p.put(x, v + int(h * 0.7), oscurecer(LOMO, 0.35))        # boca pequeña
        ox = (u + w - 1 - int(0.7 * (w - 1))) if cara == 'lado_a' else (u + int(0.7 * (w - 1)))
        p.put(ox, v + int(h * 0.5), OJO); p.put(ox, v + int(h * 0.5) - 1, ANILLO)
    if cara == 'arriba':
        pass


def colmillo(fase):
    def f(p, cara, r):
        u, v, w, h = r
        ph = {'arriba': 0, 'lado_a': 1, 'abajo': 2, 'lado_b': 3}.get(cara, 0) + fase
        for x in range(u, u + w):
            for y in range(v, v + h):
                if cara in ('arriba', 'abajo', 'lado_a', 'lado_b'):
                    k = ((x - u) + ph * 2) // 2
                else:
                    k = 0
                p.put(x, y, MARFIL if k % 4 < 2 else MARFIL2)         # estrías en espiral
    return f


def aleta_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, VIENTRE if cara == 'abajo' else (LOMO if p.rng.random() > 0.2 else LOMO2))


def caudal_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, VIENTRE if cara == 'abajo' else (LOMO if p.rng.random() > 0.15 else MOTA))


def cresta_l(p, cara, r):
    p.liso(r, cara, LOMO)


def modelo():
    tipo()
    cuerpo = P('body', (0, 19, 0), cajas=[
        C((-4.5, -4, -8), (9, 8, 16), piel, clave='torso'),
        C((-3.5, -4.6, -6), (7, 1, 10), piel, clave='lomo'),
        C((-3.5, 3.6, -6), (7, 1, 10), piel, clave='quilla'),
        C((-0.5, -5.6, 2), (1, 1, 8), cresta_l, clave='cresta'),
    ], hijos=[
        P('head', (0, 0, -8), cajas=[
            C((-4, -3.5, -6), (8, 7, 6), cabeza_l, clave='craneo'),
            C((-3, -5, -5), (6, 2, 4), cabeza_l, clave='frente'),
            C((-3, -2.5, -7), (6, 4, 1), piel, clave='morro'),
            C((-3.5, -3, -1), (7, 6, 3), piel, clave='nuca'),
        ], hijos=[P('tusk', (-1.5, 1, -6), cajas=[
            C((-1, -1, -14), (2, 2, 14), colmillo(0), clave='colmillo1'),
            C((-0.5, -0.5, -24), (1, 1, 10), colmillo(1), clave='colmillo2'),
        ])]),
        P('tail', (0, 0, 8), cajas=[
            C((-3.5, -3, 0), (7, 6, 6), piel, clave='cola'),
            C((-2.5, -2, 6), (5, 4, 3), piel, clave='cola2'),
        ], hijos=[P('tail_fin', (0, 0, 9), cajas=[
            C((-6, -0.5, 0), (5, 1, 5), caudal_l, clave='caudal'),
            C((1, -0.5, 0), (5, 1, 5), caudal_l, clave='caudal'),
            C((-1, -0.5, 0), (2, 1, 2), caudal_l, clave='caudal_c'),
        ])]),
        P('right_fin', (-4.5, 2, -4), (0, 0, 30), cajas=[
            C((-4, 0, -2), (4, 1, 4), aleta_l, clave='pecho'),
            C((-5, 0, -1), (1, 1, 2), aleta_l, clave='pecho_p'),
        ]),
        P('left_fin', (4.5, 2, -4), (0, 0, -30), cajas=[
            C((0, 0, -2), (4, 1, 4), aleta_l, clave='pecho'),
            C((4, 0, -1), (1, 1, 2), aleta_l, clave='pecho_p'),
        ]),
    ])
    return P('root', hijos=[cuerpo])
