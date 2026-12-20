"""Pelícano blanco (Pelecanus onocrotalus): ave acuática enorme, plumaje blanco rosado con las plumas de vuelo negras, cuello
largo en S, pico larguísimo y plano con un gancho en la punta y una gran bolsa colgante que se hincha al pescar, ojos pequeños
con la piel desnuda alrededor, penacho en la nuca y patas cortas con los cuatro dedos unidos por una membrana. Variantes:
blanco, pardo (cuello blanco y amarillo), dálmata (gris rizado con pico gris) y rosado (raro)."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar, TRANSP
from pinceles2 import plumon
from molde4 import flecos

SEMILLA = [0]
BASE = dict(BLANCO='f4ece8', BLANCO2='fffaf6', ROSADO='f0d4cc', NEGRO='1a1818', GRIS='8a8a90', PICO='e8c040', PICO_OSC='c89a28', BOLSA='e88a4a', BOLSA2='f4a868',
            GANCHO='b84a2a', OJO='3a2a20', ANILLO='e8c8a0', PATA='e89a7a', PATA2='d07a5a', CRESTA='f0e8e4')
TIPOS = [None,
         dict(BLANCO='8a7258', BLANCO2='a08a6c', ROSADO='6e5a44', NEGRO='3a2e24', PICO='a89a7a', PICO_OSC='807658', BOLSA='c8664a', BOLSA2='e08a5a',
              ANILLO='f0e8c0', PATA='4a3e34', PATA2='342a22', CRESTA='f0e4a0', CUELLO_CL='1'),
         dict(BLANCO='d4d0c8', BLANCO2='ece8e0', ROSADO='dcd0c8', NEGRO='4a4a50', PICO='b4b4b0', PICO_OSC='8a8a88', BOLSA='e8a070', BOLSA2='f0bc90',
              ANILLO='e8d8b0', PATA='7a7a7e', PATA2='5a5a5e', CRESTA='e4e0d8'),
         dict(BLANCO='f0d8d4', BLANCO2='fcece8', ROSADO='e8b4b0', NEGRO='a8928c', PICO='d8c8a8', PICO_OSC='b0a080', BOLSA='f0a890', BOLSA2='f8c8b0',
              ANILLO='f0c8b8', PATA='e8a4a0', PATA2='c88084', CRESTA='f4e0dc')]


def tipo():
    g = globals()
    d = dict(BASE)
    d['CUELLO_CL'] = '0'
    t = TIPOS[SEMILLA[0] // 13]
    if t:
        d.update(t)
    for k, v in d.items():
        g[k] = v if k == 'CUELLO_CL' else hx(v)


def restaurar():
    globals().update({k: hx(v) for k, v in BASE.items()})
    globals()['CUELLO_CL'] = '0'


def plumas(p, cara, r, base=None, claro=None):
    base = base or BLANCO
    claro = claro or BLANCO2
    plumon(p, r, cara, base, oscurecer(base, 0.12), claro)
    u, v, w, h = r
    if cara in ('frente', 'lado_a', 'lado_b', 'detras', 'arriba', 'abajo'):
        for x in range(u, u + w):
            for y in range(v, v + h):
                if p.rng.random() < 0.03:
                    p.put(x, y, ROSADO)


def cuerpo_l(p, cara, r):
    plumas(p, cara, r)


def cuello_l(p, cara, r):
    base = BLANCO2 if CUELLO_CL == '1' else BLANCO
    plumas(p, cara, r, base, BLANCO2)


def cabeza_l(p, cara, r):
    u, v, w, h = r
    base = CRESTA if CUELLO_CL == '1' else BLANCO
    plumas(p, cara, r, base, BLANCO2)
    if cara in ('lado_a', 'lado_b'):
        xf = u + w - 2 if cara == 'lado_a' else u + 1
        for dx in (-1, 0, 1):
            p.put(xf + dx, v + 1, ANILLO)                              # piel desnuda clara alrededor del ojo
            p.put(xf + dx, v + 2, ANILLO)
        p.put(xf, v + 1, OJO); p.put(xf, v + 2, mezcla(OJO, ANILLO, 0.5))
    elif cara == 'frente':
        p.put(u, v + 1, OJO); p.put(u + w - 1, v + 1, OJO)
        p.put(u, v + 2, ANILLO); p.put(u + w - 1, v + 2, ANILLO)


def pico_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, PICO if p.rng.random() > 0.15 else PICO_OSC)
    if cara == 'arriba':
        for y in range(v, v + h):
            p.put(u + w // 2, y, PICO_OSC)                            # cresta central del pico
        p.put(u + w // 2, v, GANCHO); p.put(u + w // 2 - 1, v, GANCHO)  # gancho en la punta
    if cara in ('lado_a', 'lado_b'):
        for y in range(v, v + h):
            p.put(u if cara == 'lado_a' else u + w - 1, y, GANCHO)


def gancho(p, cara, r):
    p.liso(r, cara, GANCHO)


def bolsa_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            q = p.rng.random()
            p.put(x, y, BOLSA if q > 0.25 else BOLSA2)
    if cara in ('lado_a', 'lado_b', 'abajo'):
        for x in range(u, u + w):
            if (x - u) % 3 == 0:
                for y in range(v, v + h):
                    p.put(x, y, oscurecer(BOLSA, 0.12))               # venas de la bolsa


def ala_l(p, cara, r):
    plumas(p, cara, r)


def ala_punta(p, cara, r):
    u, v, w, h = r
    plumon(p, r, cara, NEGRO, oscurecer(NEGRO, 0.4), mezcla(NEGRO, hx('ffffff'), 0.15))


def pata_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, PATA if (y - v) % 2 else PATA2)


def pie_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, PATA if (x + y) % 4 else PATA2)


def cola_l(p, cara, r):
    plumas(p, cara, r, mezcla(BLANCO, NEGRO, 0.08), BLANCO)


def modelo():
    tipo()
    cuerpo = P('body', (0, 16.5, 0), (-10, 0, 0), cajas=[
        C((-3.5, -3.5, -5.5), (7, 7, 11), cuerpo_l, clave='tronco'),
        C((-3, 3, -4.5), (6, 1, 9), cuerpo_l, clave='panza'),
        C((-3, -4, -4), (6, 1, 8), cuerpo_l, clave='lomo'),
    ], hijos=[
        P('right_wing', (-3.5, -2.5, -4.5), cajas=[
            C((-1, 0, -1), (1, 4, 11), ala_l, clave='ala'),
            C((-1, 3.5, 0.5), (1, 2, 9), ala_punta, clave='ala_punta'),
        ]),
        P('left_wing', (3.5, -2.5, -4.5), cajas=[
            C((0, 0, -1), (1, 4, 11), ala_l, clave='ala'),
            C((0, 3.5, 0.5), (1, 2, 9), ala_punta, clave='ala_punta'),
        ]),
        P('tail', (0, -2.5, 4.5), (-15, 0, 0), cajas=[C((-2.5, 0, 0), (5, 1, 4), cola_l, clave='cola')]),
    ])
    cuello = P('neck', (0, 14, -4.5), (-20, 0, 0), cajas=[
        C((-1.5, -6, -1.5), (3, 6, 3), cuello_l, clave='cuello'),
        C((-1.3, -3, -2), (2.6, 3, 1), cuello_l, clave='pecho_c'),
    ], hijos=[
        P('head', (0, -5.5, 0), (20, 0, 0), cajas=[
            C((-1.5, -3, -2), (3, 3, 4), cabeza_l, clave='craneo'),
            C((-1, -4.5, 1), (2, 2, 2), flecos(BASE['CRESTA'], BASE['BLANCO2']) if False else cuello_l, clave='penacho'),
            C((-1, -3.5, 1.5), (2, 3, 1), cuello_l, clave='nuca'),
        ], hijos=[
            P('beak', (0, -1, -2), cajas=[
                C((-1, -0.5, -9), (2, 1, 9), pico_l, clave='pico'),
                C((-0.5, -0.2, -9.7), (1, 1.5, 1), gancho, clave='gancho'),
            ], hijos=[P('pouch', (0, 0.5, 0), cajas=[C((-1, 0, -8), (2, 2, 7), bolsa_l, clave='bolsa')])]),
        ]),
    ])
    pata = lambda n, x: P(n, (x, 19.5, 0.5), cajas=[
        C((-0.5, 0, -0.5), (1, 4, 1), pata_l, clave='tarso'),
        C((-2, 4, -2.5), (4, 1, 5), pie_l, clave='pie'),
        C((-2, 4, -3.5), (1, 1, 1), pata_l, clave='dedo'), C((-0.5, 4, -3.5), (1, 1, 1), pata_l, clave='dedo'), C((1, 4, -3.5), (1, 1, 1), pata_l, clave='dedo'),
    ])
    return P('root', hijos=[cuerpo, cuello, pata('right_leg', -2.25), pata('left_leg', 2.25)])
