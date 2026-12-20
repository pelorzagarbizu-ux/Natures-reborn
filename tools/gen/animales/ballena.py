"""Ballena jorobada (Megaptera novaeangliae): gris azulado muy oscuro con la garganta y el vientre blancos con surcos, bultos
(tubérculos) en la cabeza y la mandíbula, aletas pectorales larguísimas con el borde ondulado, joroba baja con una aleta pequeña
y cola con el borde dentado y la cara inferior blanca. Variantes: oscura, de aletas blancas, gris moteada (con percebes) y blanca
(albina, rara)."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar, TRANSP

SEMILLA = [0]
BASE = dict(LOMO='2a323a', VIENTRE='e8e8e4', SURCO='c8c8c4', ALETA_ARR='2a323a', ALETA_ABA='e8e8e4', MOTA='4a525a', CORTE='0.72', PMOTA='0.04',
            OJO='0a0a0c', ANILLO='5a626a', BULTO='4a525a')
TIPOS = [None,
         dict(ALETA_ARR='e8ecee', CORTE='0.55', LOMO='303840', BULTO='505860'),
         dict(LOMO='7a8088', VIENTRE='a8aeb4', SURCO='9aa0a6', ALETA_ARR='6a7078', ALETA_ABA='a8aeb4', MOTA='e4e4de', CORTE='0.85', PMOTA='0.07', BULTO='b4b8b4'),
         dict(LOMO='ecece8', VIENTRE='fcfcf8', SURCO='dcdcd8', ALETA_ARR='f4f4f0', ALETA_ABA='fcfcf8', MOTA='d4d4d0', CORTE='0.8', OJO='3a2a2a', BULTO='dcdcd8', ANILLO='c4c4c0')]
FLAGS = ('CORTE', 'PMOTA')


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
                col = SURCO if (x - u) % 2 else VIENTRE                       # surcos de la garganta y el vientre
            elif cara == 'arriba':
                col = aclarar(LOMO, 0.05) if p.rng.random() < 0.15 else LOMO
                if p.rng.random() < PMOTA:
                    col = MOTA
            elif cara in ('lado_a', 'lado_b'):
                d = t - CORTE + (0.05 if p.rng.random() < 0.3 else 0)
                col = LOMO if d < 0 else (VIENTRE if p.rng.random() > 0.08 else SURCO)
                if col == LOMO and p.rng.random() < PMOTA:
                    col = MOTA
            else:
                col = LOMO if t < 0.7 else VIENTRE
            p.put(x, y, col)


def cabeza_l(p, cara, r):
    u, v, w, h = r
    piel(p, cara, r)
    if cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):
            f = frente_de(cara, x, u, w)
            if f < 0.8:
                p.put(x, v + int(h * 0.62), oscurecer(LOMO, 0.3))               # línea de la boca
        ox = (u + w - 1 - int(0.78 * (w - 1))) if cara == 'lado_a' else (u + int(0.78 * (w - 1)))
        p.put(ox, v + int(h * 0.62) + 1, OJO); p.put(ox, v + int(h * 0.62), ANILLO)    # ojo pequeño junto a la comisura


def bultos(p, cara, r):
    u, v, w, h = r
    p.liso(r, cara, LOMO)
    for x in range(u, u + w, 2):
        for y in range(v, v + h, 2):
            p.put(x, y, BULTO)


def surcos(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, SURCO if (x - u) % 2 else VIENTRE)


def mandibula(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, LOMO if cara == 'arriba' and p.rng.random() > 0.2 else (SURCO if (x - u) % 2 else VIENTRE))


def dorsal_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, LOMO if p.rng.random() > 0.1 else aclarar(LOMO, 0.08))


def aleta_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            col = ALETA_ABA if cara == 'abajo' else ALETA_ARR
            if p.rng.random() < 0.1:
                col = aclarar(col, 0.05) if col != ALETA_ARR or ALETA_ARR != LOMO else MOTA
            if cara in ('frente', 'detras') or (cara in ('lado_a', 'lado_b') and (x - u) % 3 == 0):
                col = oscurecer(col, 0.12)                                       # borde ondulado con bultitos
            p.put(x, y, col)


def caudal_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            col = VIENTRE if cara == 'abajo' else LOMO
            if cara in ('arriba', 'abajo') and (y - v) == h - 1 and (x - u) % 2 == 0:
                col = oscurecer(col, 0.2) if cara == 'abajo' else aclarar(col, 0.08)       # borde posterior dentado
            if cara == 'abajo' and p.rng.random() < 0.15:
                col = SURCO
            p.put(x, y, col)


def modelo():
    tipo()
    cuerpo = P('body', (0, 14, 0), cajas=[
        C((-10, -9, -16), (20, 18, 32), piel, clave='torso'),
        C((-9, -10, -13), (18, 1, 24), piel, clave='lomo'),
        C((-8, 9, -12), (16, 1, 22), surcos, clave='vientre'),
        C((-1, -13, 6), (2, 3, 6), dorsal_l, clave='joroba1'),
        C((-1, -15, 7), (2, 2, 3), dorsal_l, clave='joroba2'),
    ], hijos=[
        P('head', (0, 0, -16), cajas=[
            C((-9, -7, -16), (18, 14, 16), cabeza_l, clave='craneo'),
            C((-8, -6, -17), (16, 11, 1), piel, clave='morro'),
            C((-6, -8, -15), (12, 1, 12), bultos, clave='bultos'),
            C((-9, -6, -2), (18, 12, 4), piel, clave='nuca'),
        ], hijos=[P('jaw', (0, 5, -2), cajas=[C((-8, 0, -15), (16, 2, 15), mandibula, clave='mandibula'),
                                              C((-2, 2, -16), (4, 1, 2), bultos, clave='barbilla')])]),
        P('tail', (0, 0, 16), cajas=[
            C((-8, -7, 0), (16, 14, 10), piel, clave='cola'),
            C((-6, -5, 10), (12, 10, 8), piel, clave='cola2'),
        ], hijos=[P('tail_fin', (0, 0, 17), cajas=[
            C((-15, -1, 0), (13, 2, 9), caudal_l, clave='caudal'),
            C((2, -1, 0), (13, 2, 9), caudal_l, clave='caudal'),
            C((-2, -1, 0), (4, 2, 5), caudal_l, clave='caudal_c'),
        ])]),
        P('right_fin', (-10, 7, -9), (0, 0, 30), cajas=[
            C((-10, 0, -3), (10, 2, 7), aleta_l, clave='pecho'),
            C((-20, 0, -2), (10, 2, 5), aleta_l, clave='pecho_p'),
        ]),
        P('left_fin', (10, 7, -9), (0, 0, -30), cajas=[
            C((0, 0, -3), (10, 2, 7), aleta_l, clave='pecho'),
            C((10, 0, -2), (10, 2, 5), aleta_l, clave='pecho_p'),
        ]),
    ])
    return P('root', hijos=[cuerpo])
