"""Manatí (Trichechus manatus): sirenio grande y lento, piel gris arrugada con algas y marcas, hocico ancho y abultado de cerdas gruesas,
ojos diminutos, aletas redondeadas con uñas y cola plana en forma de pala. Variantes: del Caribe (gris), amazónico (pardo con mancha blanca en el vientre),
cubierto de algas (verdoso) y albino (raro)."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar

SEMILLA = [0]
BASE = dict(PIEL='8c8a84', PIEL_OS='6e6c68', PIEL_CL='a8a69e', VIENTRE='b4b0a4', CERDA='3a3630', OJO='141210', ALGA='5a7a48', UNA='cfc8b8', MANCHA='0.0')
TIPOS = [None,
         dict(PIEL='7a6a58', PIEL_OS='5a4c3e', PIEL_CL='96866e', VIENTRE='e0d8c4', CERDA='2a2420', MANCHA='1.0'),
         dict(PIEL='6e7c62', PIEL_OS='4c5a44', PIEL_CL='8c9a7c', VIENTRE='9aa48a', ALGA='3e6a3a', MANCHA='0.0'),
         dict(PIEL='e0d6cc', PIEL_OS='c4b8ac', PIEL_CL='f2ece4', VIENTRE='faf4ec', CERDA='8a8078', OJO='b0343c', UNA='f0e8dc')]
FLAGS = ('MANCHA',)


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
            if cara == 'abajo':
                col = VIENTRE
            else:
                col = mezcla(PIEL_OS, PIEL, 0.5 + 0.5 * (1 - t)) if cara == 'arriba' else mezcla(PIEL, VIENTRE, max(0.0, (t - 0.55) * 1.6) if MANCHA else max(0.0, (t - 0.8) * 1.0))
            if (y - v) % 3 == 1 and p.rng.random() < 0.5:
                col = oscurecer(col, 0.1)                                    # arrugas
            if p.rng.random() < 0.1:
                col = aclarar(col, 0.06)
            if cara in ('arriba', 'lado_a', 'lado_b') and p.rng.random() < 0.05:
                col = mezcla(col, ALGA, 0.6)                                  # algas y marcas
            p.put(x, y, col)


def craneo(p, cara, r):
    u, v, w, h = r
    piel(p, cara, r)
    if cara == 'frente':
        for x in (u + 1, u + w - 2):
            p.put(x, v + 1, OJO)                                             # ojos diminutos, solo al frente


def hocico(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, mezcla(PIEL_CL, VIENTRE, 0.4) if p.rng.random() > 0.2 else PIEL)
    if cara == 'frente':
        for x in range(u, u + w):
            for y in range(v + 1, v + h):
                if (x + y) % 2 == 0:
                    p.put(x, y, CERDA)                                       # cerdas gruesas
        p.put(u + 1, v, oscurecer(PIEL, 0.5)); p.put(u + w - 2, v, oscurecer(PIEL, 0.5))   # fosas nasales


def aleta(p, cara, r):
    u, v, w, h = r
    piel(p, cara, r)
    if cara in ('frente',):
        for x in range(u, u + w):
            p.put(x, v + h - 1, UNA)


def cola(p, cara, r):
    u, v, w, h = r
    piel(p, cara, r)
    for x in range(u, u + w):
        p.put(x, v, oscurecer(PIEL, 0.12))


def modelo():
    tipo()
    cuerpo = P('body', (0, 14, 0), cajas=[
        C((-5, -4.5, -8), (10, 9, 16), piel, clave='torso'),
        C((-4, -5.5, -6), (8, 1, 12), piel, clave='lomo'),
        C((-4, 4.5, -6), (8, 1, 12), piel, clave='vientre'),
    ], hijos=[
        P('head', (0, 0.5, -8), cajas=[
            C((-3.5, -3, -5), (7, 6, 5), craneo, clave='craneo'),
            C((-3, -0.5, -7), (6, 3.5, 2), hocico, clave='hocico'),
            C((-2.5, 3, -6), (5, 2, 4), piel, clave='papada'),
        ], hijos=[P('jaw', (0, 3, -4), cajas=[C((-2.5, 0, -2.5), (5, 1, 2.5), piel, clave='mandibula')])]),
        P('tail', (0, 0, 8), cajas=[
            C((-4, -3.5, 0), (8, 7, 5), piel, clave='cola'),
            C((-3, -3, 5), (6, 6, 4), piel, clave='cola2'),
        ], hijos=[P('tail_fin', (0, 0, 9), cajas=[
            C((-5, -0.5, 0), (10, 1, 6), cola, clave='pala'),
            C((-4, -0.5, 6), (8, 1, 1), cola, clave='pala_borde'),
        ])]),
        P('right_fin', (-5, 3, -5), (0, 0, 30), cajas=[C((-4, 0, -1.5), (4, 1, 3), aleta, clave='aleta'), C((-6, 0, -1), (2, 1, 2), aleta, clave='aleta_p')]),
        P('left_fin', (5, 3, -5), (0, 0, -30), cajas=[C((0, 0, -1.5), (4, 1, 3), aleta, clave='aleta'), C((4, 0, -1), (2, 1, 2), aleta, clave='aleta_p')]),
    ])
    return P('root', hijos=[cuerpo])
