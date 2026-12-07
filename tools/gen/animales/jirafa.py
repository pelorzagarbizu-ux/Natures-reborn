"""Jirafa: patas y cuello larguísimos, osiconos, crin corta y manchas reticuladas."""
from modelo import C, P
from comun import *
from pintura import parches_pincel

CREMA = hx('f1dfb0'); MANCHA = hx('b5652a'); MANCHA_OS = hx('8a4a1e'); CRIN = hx('6a3a18')
PEZUNA = hx('3a2a1e'); OJO = hx('120c08'); HOCICO = hx('d8c08e')


def manchas(p, cara, r):
    if cara == 'abajo':
        p.pelo(r, cara, CREMA, ruido=0.05)
    else:
        parches_pincel(p, r, cara, CREMA, MANCHA, 4)


def pata(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            k = (y - v) / max(1, h - 1)
            c = MANCHA if k < 0.45 and (y // 3) % 2 == 0 else CREMA
            if y >= v + h - 2:
                c = PEZUNA
            p.put(x, y, c)


def modelo():
    cuello = P('neck', (0, -3.5, -5.5), (25, 0, 0), cajas=[
        C((-2, -22, -2), (4, 22, 4), manchas),
        C((0, -21, 2), (0, 20, 2), plano_recortado(CRIN, None, 0.8)),
    ], hijos=[
        P('head', (0, -21.5, 0), (-25, 0, 0), cajas=[
            C((-2, -3, -5), (4, 4, 6), manchas, detalle=ojos_lado(OJO, desde_frente=2, fila=1)),
            C((-1.5, -1.5, -8), (3, 3, 3), liso(HOCICO), detalle=nariz_frente(MANCHA_OS, 2, 0)),
            C((-1.5, -5, -1), (1, 2, 1), liso(MANCHA_OS)),
            C((0.5, -5, -1), (1, 2, 1), liso(MANCHA_OS)),
        ], hijos=[
            P('jaw', (0, 1.5, -5), cajas=[C((-1, 0, -3), (2, 1, 3), liso(HOCICO))]),
            P('right_ear', (-2, -2.5, 0), (0, 0, -60), cajas=[C((-0.5, -3, -0.5), (1, 3, 1), liso(CREMA), clave='oreja')]),
            P('left_ear', (2, -2.5, 0), (0, 0, 60), cajas=[C((-0.5, -3, -0.5), (1, 3, 1), liso(CREMA), clave='oreja')]),
        ]),
    ])
    cuerpo = P('body', (0, 3, 0), (-8, 0, 0), cajas=[
        C((-4, -4.5, -7), (8, 9, 14), manchas),
    ], hijos=[
        cuello,
        P('tail', (0, -3, 7), (25, 0, 0), cajas=[
            C((-0.5, 0, -0.5), (1, 9, 1), liso(MANCHA_OS)),
            C((-1, 9, -1), (2, 3, 2), liso(hx('1e1410'))),
        ]),
    ])
    p = lambda n, x, z, y: P(n, (x, y, z), cajas=[C((-1, 0, -1), (2, 24 - y, 2), pata, clave='pata%d' % (24 - y))])
    return P('root', hijos=[
        cuerpo,
        p('right_front_leg', -2.5, -5, 6.5), p('left_front_leg', 2.5, -5, 6.5),
        p('right_hind_leg', -2.5, 5, 8), p('left_hind_leg', 2.5, 5, 8),
    ])
