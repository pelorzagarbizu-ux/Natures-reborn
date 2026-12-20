"""Cisne vulgar (Cygnus olor): blanco puro, cuello largo en S, cuerpo grande y ovalado con las alas arqueadas, cola puntiaguda, pico
naranja con la uña negra y un tubérculo negro en la base, antifaz negro, patas negras palmeadas. Variantes: vulgar, negro (cuerpo
oscuro con las plumas de vuelo blancas y pico rojo con banda blanca), cantor (pico amarillo con la punta negra, sin tubérculo) y de
cuello negro (cuerpo blanco, cuello negro, pico gris azulado con tubérculo rojo; raro)."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar, TRANSP
from pinceles2 import plumon

SEMILLA = [0]
BASE = dict(PLUMA='fcfcfa', PLUMA2='ffffff', CUELLO='fcfcfa', CABEZA='fcfcfa', ALA='f8f8f4', ALA_TIP='f8f8f4', COLA='f4f4f0', PICO='e87a2a', PICO_TIP='141414',
            TUBERC='141414', MASCARA='141414', PATA='1a1818', OJO='3a2418', ANILLO='d8d0c4', BANDA='e87a2a')
TIPOS = [None,
         dict(PLUMA='24242a', PLUMA2='3a3a42', CUELLO='24242a', CABEZA='24242a', ALA='24242a', ALA_TIP='f4f4f0', COLA='1e1e24', PICO='d83a2a', PICO_TIP='f8f6f2',
              TUBERC='d83a2a', MASCARA='24242a', PATA='3a3a3e', OJO='c84a2a', ANILLO='e8c8a0', BANDA='f8f6f2'),
         dict(PICO='f0c830', PICO_TIP='141414', TUBERC='f0c830', MASCARA='f0c830', PATA='24222a', ANILLO='f0c830', BANDA='f0c830'),
         dict(CUELLO='1c1c22', CABEZA='1c1c22', PICO='a8b4bc', PICO_TIP='a8b4bc', TUBERC='d02a2a', MASCARA='d02a2a', PATA='e89a9a', OJO='1a1010', ANILLO='f4f4f0', BANDA='a8b4bc')]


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


def plumas(p, cara, r, base, claro=None):
    plumon(p, r, cara, base, oscurecer(base, 0.08), claro or aclarar(base, 0.04))


def cuerpo_l(p, cara, r):
    plumas(p, cara, r, PLUMA, PLUMA2)


def cuello_l(p, cara, r):
    plumas(p, cara, r, CUELLO)


def cabeza_l(p, cara, r):
    u, v, w, h = r
    plumas(p, cara, r, CABEZA)
    if cara in ('lado_a', 'lado_b'):
        for dx in (w - 2, w - 1) if cara == 'lado_a' else (0, 1):
            for y in range(v + 1, v + h):
                p.put(u + dx, y, MASCARA)                              # antifaz entre el pico y el ojo
        xf = u + w - 2 if cara == 'lado_a' else u + 1
        p.put(xf, v + 1, OJO); p.put(xf, v, ANILLO)
        p.put(xf + (-1 if cara == 'lado_a' else 1), v + 1, ANILLO)
    elif cara == 'frente':
        for x in range(u, u + w):
            for y in range(v + 1, v + h):
                p.put(x, y, MASCARA)
        p.put(u, v + 1, OJO); p.put(u + w - 1, v + 1, OJO)


def tuberculo(p, cara, r):
    p.liso(r, cara, TUBERC)


def pico_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, PICO if p.rng.random() > 0.1 else oscurecer(PICO, 0.12))
    if cara in ('lado_a', 'lado_b'):
        front = u + w - 1 if cara == 'lado_a' else u
        for y in range(v, v + h):
            p.put(front, y, PICO_TIP)                                # uña / punta del pico
        mid = front - 1 if cara == 'lado_a' else front + 1
        if BANDA != PICO and BANDA != PICO_TIP:
            for y in range(v, v + h):
                p.put(mid, y, BANDA)
    elif cara in ('arriba', 'abajo'):
        for x in range(u, u + w):
            p.put(x, v, PICO_TIP)


def ala_l(p, cara, r):
    plumas(p, cara, r, ALA, aclarar(ALA, 0.05))


def ala_tip(p, cara, r):
    plumas(p, cara, r, ALA_TIP, aclarar(ALA_TIP, 0.04))


def cola_l(p, cara, r):
    plumas(p, cara, r, COLA)


def pata_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, PATA if p.rng.random() > 0.2 else oscurecer(PATA, 0.2))


def modelo():
    tipo()
    cuerpo = P('body', (0, 19, 0), (-5, 0, 0), cajas=[
        C((-3.5, -3, -6), (7, 6, 12), cuerpo_l, clave='tronco'),
        C((-3, -2, -6.7), (6, 4, 1), cuerpo_l, clave='pecho'),
        C((-3, -3.5, -5), (6, 1, 10), cuerpo_l, clave='lomo'),
        C((-1.5, -7, -8), (3, 5, 3), cuello_l, clave='cuello_bajo'),
    ], hijos=[
        P('right_wing', (-3.5, -2.5, -5), (0, 0, 6), cajas=[
            C((-1, 0, 0), (1, 4, 9), ala_l, clave='ala'),
            C((-1, 0.5, 9), (1, 3, 3), ala_tip, clave='ala_punta'),
        ]),
        P('left_wing', (3.5, -2.5, -5), (0, 0, -6), cajas=[
            C((0, 0, 0), (1, 4, 9), ala_l, clave='ala'),
            C((0, 0.5, 9), (1, 3, 3), ala_tip, clave='ala_punta'),
        ]),
        P('tail', (0, -2, 5), (-15, 0, 0), cajas=[C((-2.5, 0, 0), (5, 2, 3), cola_l, clave='cola'), C((-1, 0, 3), (2, 1, 2), cola_l, clave='cola_p')]),
    ])
    cuello = P('neck', (0, 13, -6.5), (-25, 0, 0), cajas=[
        C((-1.5, -3, -1.5), (3, 3, 3), cuello_l, clave='base'),
        C((-1, -9, -1), (2, 6, 2), cuello_l, clave='cuello'),
    ], hijos=[
        P('head', (0, -8.5, 0), (25, 0, 0), cajas=[
            C((-1.5, -3, -2), (3, 3, 4), cabeza_l, clave='craneo'),
            C((-1, -2, 1.5), (2, 2, 1), cuello_l, clave='nuca'),
        ], hijos=[P('beak', (0, -1, -2), cajas=[C((-1, -0.5, -4), (2, 1, 4), pico_l, clave='pico'), C((-1, -1.5, -1.5), (2, 1, 1), tuberculo, clave='tuberculo')])]),
    ])
    pata = lambda n, x: P(n, (x, 21, 0.5), cajas=[
        C((-0.5, 0, -0.5), (1, 2, 1), pata_l, clave='tarso'),
        C((-1.5, 2, -2.5), (3, 1, 4), pata_l, clave='pie'),
    ])
    return P('root', hijos=[cuerpo, cuello, pata('right_leg', -2.25), pata('left_leg', 2.25)])
