"""Liebre ártica (Lepus arcticus): grande y robusta, pelaje denso y blanco puro en invierno (pardo grisáceo en verano, con
muda a medias en otoño), puntas de las orejas negras, ojos grandes ámbar oscuro, patas traseras larguísimas con pies anchos y
peludos para andar sobre la nieve, y cola corta y blanca. Variantes: blanca de invierno, pardo gris de verano, en muda y gris azulada."""
from modelo import C, P
from comun import *
from pintura import pelaje, mezcla, oscurecer, aclarar

SEMILLA = [0]
BASE = dict(PELO='f4f2ee', LOMO='eae6e0', CLARO='ffffff', VIENTRE='f8f6f2', PATA='f0ece6', NARIZ='c89a9a', OJO='2a1c10', IRIS='7a5226',
            PUNTA='1a1616', INTERIOR='e8d0cc', COLA='ffffff', MUDA='0')
TIPOS = [None,
         dict(PELO='8a7a64', LOMO='7a6a54', CLARO='a09078', VIENTRE='d8d0c0', PATA='e8e2d8', COLA='f4f0e8', INTERIOR='d8b8b0'),
         dict(PELO='d8d2c6', LOMO='a89a86', CLARO='f0ece4', VIENTRE='f4f0e8', PATA='f0ece6', MUDA='1'),
         dict(PELO='9a9aa0', LOMO='7e7e86', CLARO='b4b4ba', VIENTRE='dcdce0', PATA='d4d4d8', COLA='e8e8ec', INTERIOR='d0b8bc')]


def tipo():
    g = globals()
    d = dict(BASE)
    t = TIPOS[SEMILLA[0] // 13]
    if t:
        d.update(t)
    for k, v in d.items():
        g[k] = v if k == 'MUDA' else hx(v)


def restaurar():
    globals().update({k: (v if k == 'MUDA' else hx(v)) for k, v in BASE.items()})


def cuerpo_l(p, cara, r):
    u, v, w, h = r
    if cara == 'arriba':
        pelaje(p, r, cara, LOMO, PELO, mechon=0.08, densidad=0.3)
    elif cara == 'abajo':
        pelaje(p, r, cara, VIENTRE, PELO, mechon=0.05)
    else:
        pelaje(p, r, cara, PELO, mezcla(PELO, VIENTRE, 0.5), mechon=0.08, densidad=0.3)
        for x in range(u, u + w):
            p.put(x, v + h - 1, mezcla(PELO, VIENTRE, 0.6))
    if MUDA == '1' and cara != 'abajo':                       # muda: parches pardos sobre el blanco
        for x in range(u, u + w):
            for y in range(v, v + h):
                if p.rng.random() < 0.22 and (cara == 'arriba' or y - v < h - 1):
                    p.put(x, y, mezcla(hx('8a7a64'), PELO, 0.2 + p.rng.random() * 0.3))


def craneo(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, PELO if cara != 'arriba' else LOMO, mezcla(PELO, CLARO, 0.5), mechon=0.06)
    if MUDA == '1' and cara == 'arriba':
        for x in range(u, u + w):
            for y in range(v, v + h):
                if p.rng.random() < 0.3:
                    p.put(x, y, hx('9a8a72'))
    if cara in ('lado_a', 'lado_b'):
        xf = u + w - 1 if cara == 'lado_a' else u
        d = -1 if cara == 'lado_a' else 1
        for k in (1, 2):                                       # ojo grande de lado: 2x2 con brillo
            p.put(xf + d * k, v + 1, OJO); p.put(xf + d * k, v + 2, OJO)
        p.put(xf + d, v + 1, IRIS); p.put(xf + d * 2, v + 1, mezcla(OJO, hx('ffffff'), 0.5))
        p.put(xf + d * 3, v + 1, mezcla(PELO, hx('000000'), 0.12)); p.put(xf + d * 3, v + 2, mezcla(PELO, hx('000000'), 0.12))
    elif cara == 'frente':
        p.put(u, v + 2, OJO); p.put(u + w - 1, v + 2, OJO)


def hocico(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, PELO, CLARO, mechon=0.04)
    if cara == 'frente':
        p.put(u + w // 2, v, NARIZ); p.put(u + w // 2 - 1, v, NARIZ)
        p.put(u + w // 2, v + 1, oscurecer(PELO, 0.2))


def mejilla(p, cara, r):
    pelaje(p, r, cara, CLARO, PELO, mechon=0.08)


def oreja(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, PELO if cara != 'frente' else INTERIOR, mezcla(PELO, CLARO, 0.5), mechon=0.05)
    for x in range(u, u + w):
        for y in range(v, v + 2):
            p.put(x, y, PUNTA)                                  # punta negra


def pata(p, cara, r):
    pelaje(p, r, cara, PATA, CLARO, mechon=0.07)


def pie(p, cara, r):
    pelaje(p, r, cara, mezcla(PATA, CLARO, 0.5), CLARO, mechon=0.12, densidad=0.5)


def cola(p, cara, r):
    pelaje(p, r, cara, COLA, CLARO, mechon=0.12, densidad=0.45)


def modelo():
    tipo()
    cuerpo = P('body', (0, 15.5, 0), (9, 0, 0), cajas=[
        C((-2.5, -3, -5), (5, 5, 4), cuerpo_l, clave='pecho'),
        C((-2.5, -3.2, -1), (5, 6, 4), cuerpo_l, clave='lomo'),
        C((-3, -3, 3), (6, 6, 4), cuerpo_l, clave='grupa'),
    ], hijos=[
        P('tail', (0, -1.5, 7), (20, 0, 0), cajas=[C((-1.5, -1, -1), (3, 3, 3), cola, clave='cola')]),
    ])
    cabeza = P('head', (0, 14.5, -6.5), cajas=[
        C((-2, -2.5, -4), (4, 4, 4), craneo, clave='craneo'),
        C((-1.5, -0.5, -6), (3, 3, 2), hocico, clave='hocico'),
        C((-2.5, -1, -3.5), (1, 2, 3), mejilla, clave='mejilla'), C((1.5, -1, -3.5), (1, 2, 3), mejilla, clave='mejilla'),
        C((-1.5, -1.5, -0.5), (3, 4, 3), mejilla, clave='nuca'),
    ], hijos=[
        P('right_ear', (-1.2, -2.5, -1), (0, 0, -5), cajas=[C((-1, -7, -0.5), (2, 7, 1), oreja, clave='oreja')]),
        P('left_ear', (1.2, -2.5, -1), (0, 0, 5), cajas=[C((-1, -7, -0.5), (2, 7, 1), oreja, clave='oreja')]),
    ])
    delantera = lambda n, x: P(n, (x, 17.5, -4.5), cajas=[
        C((-1, -1, -1), (2, 5, 2), pata, clave='pata_d'),
        C((-1.5, 3.5, -2), (3, 1, 3), pie, clave='mano'),
    ])
    trasera = lambda n, x: P(n, (x, 17, 4.5), cajas=[
        C((-1.5, -2, -2), (3, 4, 4), pata, clave='muslo'),
        C((-1, 1.5, -1), (2, 4, 2), pata, clave='pierna'),
        C((-1.5, 5, -4), (3, 1, 6), pie, clave='pie_largo'),
    ])
    return P('root', hijos=[cuerpo, cabeza, delantera('right_front_leg', -1.8), delantera('left_front_leg', 1.8),
                            trasera('right_hind_leg', -2.6), trasera('left_hind_leg', 2.6)])
