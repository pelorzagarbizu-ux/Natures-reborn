"""Martín pescador (Alcedo atthis): pequeño y rechoncho, dorso azul turquesa eléctrico con motas claras, pecho naranja intenso,
mancha blanca en el cuello, cabeza grande, pico largo y recto como una daga y patitas rojas. Variantes: común, pinto (blanco y
negro con banda en el pecho), de collar (gris pizarra con cresta despeinada y collar blanco) y de Esmirna (cuerpo pardo, ala azul,
pico rojo; raro)."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar, TRANSP
from pinceles2 import plumon

SEMILLA = [0]
BASE = dict(DORSO='1a8ab8', DORSO2='28b4d8', ALA='1a6a9a', CABEZA='1a7aaa', VIENTRE='e8782a', BANDA='e8782a', COLA='1a9ac8', MOTA='8ae0f0',
            MEJILLA='e8782a', GARGANTA='f8f6f2', PICO='141212', PICO2='2a2626', PATA='d83a2a', OJO='0a0a0a', CEJA='e8782a')
TIPOS = [None,
         dict(DORSO='1c1a1a', DORSO2='34302e', ALA='24201e', CABEZA='1c1a1a', VIENTRE='f8f6f2', BANDA='1c1a1a', COLA='24201e', MOTA='f4f2ee', MEJILLA='f8f6f2',
              GARGANTA='f8f6f2', CEJA='f8f6f2', PATA='3a3434'),
         dict(DORSO='5a7488', DORSO2='7a94a8', ALA='4a6478', CABEZA='5a7488', VIENTRE='f4f4f2', BANDA='b4623a', COLA='4a6478', MOTA='dce4ea', MEJILLA='5a7488',
              GARGANTA='f8f6f2', CEJA='f8f6f2', PATA='4a4440'),
         dict(DORSO='2a6ad8', DORSO2='4a8af0', ALA='2a5ac0', CABEZA='7a4a30', VIENTRE='7a4a30', BANDA='7a4a30', COLA='2a6ad8', MOTA='8ab8ff', MEJILLA='7a4a30',
              GARGANTA='f8f6f2', CEJA='7a4a30', PICO='d83a2a', PICO2='b02a1e', PATA='d83a2a')]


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


def metal(p, r, base, claro, oscuro):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            q = p.rng.random()
            p.put(x, y, claro if q < 0.22 else (oscuro if q > 0.82 else base))


def cuerpo_l(p, cara, r):
    u, v, w, h = r
    if cara == 'abajo':
        plumon(p, r, cara, VIENTRE, oscurecer(VIENTRE, 0.1), aclarar(VIENTRE, 0.05))
    elif cara == 'frente':
        plumon(p, r, cara, VIENTRE, oscurecer(VIENTRE, 0.1), aclarar(VIENTRE, 0.05))
        for x in range(u, u + w):
            p.put(x, v + h // 2, BANDA)                                 # banda del pecho
    elif cara in ('lado_a', 'lado_b'):
        metal(p, r, DORSO, DORSO2, oscurecer(DORSO, 0.2))
        for x in range(u, u + w):
            for y in range(v + h // 2, v + h):
                p.put(x, y, VIENTRE if p.rng.random() > 0.15 else oscurecer(VIENTRE, 0.1))
    else:
        metal(p, r, DORSO, DORSO2, oscurecer(DORSO, 0.2))


def cabeza_l(p, cara, r):
    u, v, w, h = r
    metal(p, r, CABEZA, aclarar(CABEZA, 0.15), oscurecer(CABEZA, 0.2))
    if cara in ('arriba',):
        for x in range(u, u + w):
            for y in range(v, v + h):
                if p.rng.random() < 0.2:
                    p.put(x, y, MOTA)                                   # motitas claras en la coronilla
    if cara in ('lado_a', 'lado_b'):
        xf = u + w - 2 if cara == 'lado_a' else u + 1
        d = -1 if cara == 'lado_a' else 1
        p.put(xf + d, v + 1, MEJILLA); p.put(xf + 2 * d, v + 1, MEJILLA); p.put(xf + d, v + 2, MEJILLA)   # mancha de la oreja
        p.put(xf - d, v + 1, CEJA); p.put(xf - d, v + 2, GARGANTA)
        p.put(xf, v + 1, OJO); p.put(xf, v + 2, aclarar(CABEZA, 0.1))
        p.put(xf, v + 3, GARGANTA)
    elif cara == 'frente':
        p.put(u, v + 1, OJO); p.put(u + w - 1, v + 1, OJO)
        for x in range(u + 1, u + w - 1):
            p.put(x, v + h - 1, GARGANTA)
    elif cara == 'abajo':
        p.liso(r, cara, GARGANTA)


def gola_l(p, cara, r):
    p.liso(r, cara, GARGANTA)


def cresta_l(p, cara, r):
    metal(p, r, CABEZA, aclarar(CABEZA, 0.2), oscurecer(CABEZA, 0.25))


def pico_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, PICO if p.rng.random() > 0.2 else PICO2)


def ala_l(p, cara, r):
    u, v, w, h = r
    metal(p, r, ALA, aclarar(ALA, 0.12), oscurecer(ALA, 0.2))
    if cara in ('lado_a', 'lado_b', 'arriba'):
        for x in range(u, u + w):
            for y in range(v, v + h):
                if p.rng.random() < 0.18:
                    p.put(x, y, MOTA)                                   # moteado claro de las coberteras


def cola_l(p, cara, r):
    metal(p, r, COLA, aclarar(COLA, 0.15), oscurecer(COLA, 0.25))


def pata_l(p, cara, r):
    p.liso(r, cara, PATA)


def modelo():
    tipo()
    cuerpo = P('body', (0, 21.5, 0), (-25, 0, 0), cajas=[
        C((-2, -2, -3), (4, 4, 6), cuerpo_l, clave='tronco'),
        C((-1.5, -2.5, -2), (3, 1, 5), cuerpo_l, clave='lomo'),
    ], hijos=[
        P('right_wing', (-2, -1, -2), cajas=[C((-1, 0, 0), (1, 3, 5), ala_l, clave='ala')]),
        P('left_wing', (2, -1, -2), cajas=[C((0, 0, 0), (1, 3, 5), ala_l, clave='ala')]),
        P('tail', (0, -1, 2.5), (-15, 0, 0), cajas=[C((-1, 0, 0), (2, 1, 3), cola_l, clave='cola')]),
    ])
    cabeza = P('head', (0, 20.5, -2.5), cajas=[
        C((-2, -4, -2), (4, 4, 4), cabeza_l, clave='craneo'),
        C((-1.5, -4.5, 0.5), (3, 1, 2), cresta_l, clave='cresta'),
    ], hijos=[P('beak', (0, -1.5, -2), cajas=[
        C((-1, -0.5, -3), (2, 1, 3), pico_l, clave='pico'),
        C((-0.5, -0.5, -6), (1, 1, 3), pico_l, clave='punta'),
    ])])
    pata = lambda n, x: P(n, (x, 23, 0.5), cajas=[
        C((-0.5, 0, -0.5), (1, 1, 1), pata_l, clave='tarso'),
        C((-1, 0, -2), (2, 1, 3), pata_l, clave='pie'),
    ])
    return P('root', hijos=[cuerpo, cabeza, pata('right_leg', -1.25), pata('left_leg', 1.25)])
