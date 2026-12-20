"""Fénec (Vulpes zerda): el zorro más pequeño, pelaje crema arena, orejas gigantes con el interior rosado y franja de pelo,
ojos enormes y oscuros, hocico fino con nariz negra, patas finas con pies peludos y una cola tupida con la punta negra.
Variantes: arena clara, dorado rojizo, blanco pálido y tostado oscuro (raro)."""
from modelo import C, P
from comun import *
from pintura import pelaje, mezcla, oscurecer, aclarar

SEMILLA = [0]
BASE = dict(ARENA='e8cc9c', ARENA_OS='d0aa72', ARENA_CL='f4e2bc', BLANCO='fbf4e8', NEGRO='1a1410', NARIZ='141010', ROSA='eab4a4', OJO='1a120c', PUNTA='2a1e16')
TIPOS = [None,
         dict(ARENA='dcae72', ARENA_OS='bc8a4e', ARENA_CL='ecc890', BLANCO='f6e8d0', ROSA='e4a090', PUNTA='3a2418'),
         dict(ARENA='f2e8d6', ARENA_OS='dccdb2', ARENA_CL='faf4e8', BLANCO='fffaf0', ROSA='f0c4bc', PUNTA='4a3a30'),
         dict(ARENA='b08a5c', ARENA_OS='8c6a40', ARENA_CL='c8a478', BLANCO='e4d4b8', ROSA='cc8c7c', PUNTA='1a1008')]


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


def cuerpo_l(p, cara, r):
    u, v, w, h = r
    if cara == 'arriba':
        pelaje(p, r, cara, ARENA_OS, ARENA, mechon=0.08, densidad=0.3)
    elif cara == 'abajo':
        pelaje(p, r, cara, BLANCO, ARENA_CL, mechon=0.05)
    else:
        pelaje(p, r, cara, ARENA, mezcla(ARENA, ARENA_CL, 0.5), mechon=0.08, densidad=0.3)
        for x in range(u, u + w):
            p.put(x, v + h - 1, mezcla(ARENA_CL, BLANCO, 0.6))


def pecho_l(p, cara, r):
    pelaje(p, r, cara, BLANCO, ARENA_CL, mechon=0.06)


def craneo(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, ARENA if cara != 'arriba' else ARENA_OS, ARENA_CL, mechon=0.06)
    if cara == 'frente':
        for x0, x1 in ((u, u + 1), (u + w - 2, u + w - 1)):       # ojos enormes: 2x2 oscuros con un brillo
            for y in (v + 1, v + 2):
                p.put(x0, y, OJO); p.put(x1, y, OJO)
        p.put(u, v + 1, BLANCO) if False else None
        p.put(u + 1, v + 1, mezcla(OJO, BLANCO, 0.55)); p.put(u + w - 2, v + 1, mezcla(OJO, BLANCO, 0.55))   # brillo
        p.put(u + 2, v + 3, ARENA_OS)                                  # mancha de la trufa
        p.put(u + 1, v + 3, NEGRO); p.put(u + w - 2, v + 3, NEGRO)    # lagrimal oscuro
    elif cara in ('lado_a', 'lado_b'):
        xf = u + w - 1 if cara == 'lado_a' else u
        d = -1 if cara == 'lado_a' else 1
        for k in (0, 1):
            for y in (v + 1, v + 2):
                p.put(xf + d * k, y, OJO)
        p.put(xf + d, v + 1, mezcla(OJO, BLANCO, 0.55))
        for x in range(u, u + w):
            p.put(x, v + h - 1, BLANCO)


def hocico(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, mezcla(ARENA_CL, BLANCO, 0.5), BLANCO, mechon=0.03)
    if cara == 'frente':
        for x in range(u, u + w):
            p.put(x, v, NARIZ)
    if cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, BLANCO)


def mejilla(p, cara, r):
    pelaje(p, r, cara, mezcla(ARENA_CL, BLANCO, 0.6), BLANCO, mechon=0.08)


def oreja(p, cara, r):
    u, v, w, h = r
    if cara == 'frente':
        for x in range(u, u + w):
            for y in range(v, v + h):
                borde = x in (u, u + w - 1) or y == v
                p.put(x, y, mezcla(BLANCO, ARENA_CL, 0.4) if borde else (ROSA if p.rng.random() > 0.12 else mezcla(ROSA, BLANCO, 0.4)))
    else:
        pelaje(p, r, cara, ARENA, ARENA_OS, mechon=0.08)
        if cara in ('detras', 'arriba', 'lado_a', 'lado_b'):
            for x in range(u, u + w):
                p.put(x, v, mezcla(ARENA_OS, NEGRO, 0.2))       # punta algo más oscura


def muslo(p, cara, r):
    pelaje(p, r, cara, ARENA, mezcla(ARENA, ARENA_CL, 0.5), mechon=0.08, densidad=0.3)


def pata(p, cara, r):
    pelaje(p, r, cara, mezcla(ARENA, ARENA_CL, 0.6), ARENA_CL, mechon=0.05)


def pie(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, ARENA_CL, mezcla(ARENA_CL, BLANCO, 0.5), mechon=0.12, densidad=0.45)    # pies peludos
    if cara == 'frente':
        for x in range(u, u + w):
            p.put(x, v + h - 1, mezcla(ARENA, NEGRO, 0.25))


def cola(parte):
    def f(p, cara, r):
        u, v, w, h = r
        pelaje(p, r, cara, ARENA if parte == 'base' else mezcla(ARENA, ARENA_OS, 0.5), mezcla(ARENA, ARENA_CL, 0.5), mechon=0.1, densidad=0.45)
        if cara == 'abajo':
            pelaje(p, r, cara, ARENA_CL, BLANCO, mechon=0.06)
        if parte == 'punta' and cara != 'arriba':
            for x in range(u, u + w):
                for y in range(v + h // 2, v + h):
                    p.put(x, y, PUNTA if p.rng.random() > 0.1 else oscurecer(PUNTA, 0.2))
    return f


def modelo():
    tipo()
    cuerpo = P('body', (0, 16.5, 0), cajas=[
        C((-2, -2, -4), (4, 4, 6), cuerpo_l, clave='tronco'),
        C((-2, -1.8, 2), (4, 4, 2), cuerpo_l, clave='grupa'),
        C((-1.5, 1.5, -4.5), (3, 1, 3), pecho_l, clave='pechera'),
        C((-2.5, -0.5, 1.5), (1, 3, 3), muslo, clave='anca'), C((1.5, -0.5, 1.5), (1, 3, 3), muslo, clave='anca'),
    ], hijos=[
        P('tail', (0, -1, 4), (35, 0, 0), cajas=[C((-1.5, 0, -1.5), (3, 4, 3), cola('base'), clave='cola1')], hijos=[
            P('tail_tip', (0, 3.5, 0), (15, 0, 0), cajas=[C((-1.5, 0, -1.5), (3, 4, 3), cola('punta'), clave='cola2')])]),
    ])
    cabeza = P('head', (0, 14.5, -4), cajas=[
        C((-2.5, -2.5, -3.5), (5, 4, 4), craneo, clave='craneo'),
        C((-3, -1, -3), (1, 3, 3), mejilla, clave='mejilla'), C((2, -1, -3), (1, 3, 3), mejilla, clave='mejilla'),
        C((-1, 0, -5.5), (2, 1, 2), hocico, clave='hocico'),
        C((-0.5, -0.2, -5.8), (1, 1, 1), color(NARIZ), clave='trufa'),
        C((-1.5, -1.5, 0), (3, 3, 2), mejilla, clave='nuca'),
    ], hijos=[
        P('jaw', (0, 1.2, -3), cajas=[C((-1, 0, -2.5), (2, 1, 2), liso(BLANCO), clave='mandibula')]),
        P('right_ear', (-1.8, -2.4, -1), (0, 0, -26), cajas=[C((-2, -6, -0.5), (4, 6, 1), oreja, clave='oreja')]),
        P('left_ear', (1.8, -2.4, -1), (0, 0, 26), cajas=[C((-2, -6, -0.5), (4, 6, 1), oreja, clave='oreja')]),
    ])
    pt = lambda n, x, z: P(n, (x, 18.5, z), cajas=[
        C((-1, -0.5, -1), (2, 3, 2), muslo, clave='muslo'),
        C((-0.5, 2.5, -0.5), (1, 2, 1), pata, clave='pata'),
        C((-1, 4.5, -1.5), (2, 1, 3), pie, clave='pie'),
    ])
    return P('root', hijos=[
        cuerpo, cabeza,
        pt('right_front_leg', -1.2, -3), pt('left_front_leg', 1.2, -3),
        pt('right_hind_leg', -1.4, 3), pt('left_hind_leg', 1.4, 3),
    ])
