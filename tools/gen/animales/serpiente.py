"""Serpiente de cascabel: cuerpo en seis tramos con rombos, cabeza triangular, lengua bífida y cascabel."""
from modelo import C, P
from comun import *

BASE = hx('b39a6a'); ROMBO = hx('5a4026'); ROMBO_CL = hx('d8c49a'); VIENTRE = hx('e0d4b0'); OJO = hx('d8a020'); LENGUA = hx('b02a3a')
CASC = hx('c8b48a'); CASC_OS = hx('8a7652')


def escamas(p, cara, r):
    u, v, w, h = r
    if cara == 'abajo':
        p.liso(r, cara, VIENTRE)
        return
    p.escamas(r, cara, BASE, oscurecer(BASE, 0.12))
    if cara == 'arriba':
        cx = u + w // 2
        for y in range(v, v + h):
            k = abs(((y - v) % 4) - 2)
            for x in range(cx - (2 - k), cx + (2 - k) + 1):
                p.put(x, y, ROMBO)
            p.put(cx, y, ROMBO_CL if k == 0 else ROMBO)


def cascabel(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, CASC if (y - v) % 2 == 0 else CASC_OS)


def modelo():
    hijo = P('rattle', (0, 0, 4), cajas=[C((-0.5, -0.5, 0), (1, 1, 1), cascabel), C((-0.5, -0.5, 1), (1, 1, 1), cascabel), C((-0.5, -0.5, 2), (1, 1, 1), cascabel)])
    anchos = [3, 3, 3, 2, 2, 1]
    for i in reversed(range(6)):
        w = anchos[i]
        hijo = P('seg%d' % i, (0, 0, 4 if i > 0 else 0), cajas=[C((-w / 2, -1, 0), (w, 2, 4), escamas, clave='seg%d' % w)], hijos=[hijo])
    cuerpo = P('body', (0, 23, -4), cajas=[], hijos=[hijo])
    cabeza = P('head', (0, 22.5, -4), cajas=[
        C((-2, -1.5, -4), (4, 2, 4), escamas, detalle=ojos_lado(OJO, desde_frente=1, fila=0)),
    ], hijos=[
        P('tongue', (0, -0.5, -4), cajas=[C((-0.5, 0, -2), (1, 0, 2), color(LENGUA))]),
    ])
    return P('root', hijos=[cuerpo, cabeza])
