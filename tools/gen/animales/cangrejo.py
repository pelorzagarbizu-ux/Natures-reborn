"""Cangrejo: caparazón ancho en dos escalones con crestas y puntas en el borde delantero, ojos negros sobre pedúnculos,
boca en la panza, dos pinzas grandes (brazo, palma, dedo fijo y dedo móvil) y ocho patas de dos tramos. Anda de lado.
Variantes: rojo de roca, arenoso, azul de manglar (pinzas naranja) y albino (rosado pálido; raro)."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar

SEMILLA = [0]
BASE = dict(R='c84a2a', R2='a83a20', CL='e88a5a', MAN='e8c8a0', NEG='1a1010', PIN='c84a2a', PUNTA='1a1010')
TIPOS = [None,
         dict(R='d8b878', R2='b89458', CL='f0e0b8', MAN='8a6a38', PIN='d8b878', PUNTA='5a3a1a'),
         dict(R='4a5a9a', R2='36447a', CL='a8b4d8', MAN='7a8ac8', PIN='e87a2a', PUNTA='1a1030'),
         dict(R='f0d0c8', R2='dcb4aa', CL='fcf0ec', MAN='ffffff', NEG='7a1a2a', PIN='f4dcd4', PUNTA='b88a84')]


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


def capa(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            c = R if cara != 'abajo' else CL
            if cara == 'arriba':
                if p.rng.random() < 0.2:
                    c = R2
                if p.rng.random() < 0.07:
                    c = MAN
                if (x - u) % 3 == 1 and 1 <= y - v < h - 1:
                    c = mezcla(R, R2, 0.5)                                # crestas del caparazón
            elif p.rng.random() < 0.15:
                c = R2
            p.put(x, y, c)


def borde(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, R2 if cara != 'abajo' else CL)


def pata(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, R if (x + y) % 3 else R2)


def pinza(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            c = PIN if cara != 'abajo' else CL
            if p.rng.random() < 0.15:
                c = oscurecer(PIN, 0.15)
            p.put(x, y, c)


def dedo(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, PUNTA if (x - u) >= w - 1 or cara == 'frente' or y == v + h - 1 else PIN)


def ojo(p, cara, r):
    p.liso(r, cara, NEG)


def tallo(p, cara, r):
    p.liso(r, cara, R2)


def boca(p, cara, r):
    p.liso(r, cara, oscurecer(CL, 0.3))


def modelo():
    tipo()
    hijos = [P('eyes', (0, -2, -3), cajas=[C((-2.5, -3, -0.5), (1, 2, 1), tallo, clave='tallo'), C((1.5, -3, -0.5), (1, 2, 1), tallo, clave='tallo'),
                                           C((-3, -4, -1), (2, 1, 2), ojo, clave='ojo'), C((1, -4, -1), (2, 1, 2), ojo, clave='ojo')]),
             P('mouth', (0, 1, -3), cajas=[C((-2, 0, -1), (4, 1, 1), boca, clave='boca')])]
    for i, s in enumerate((-1, 1)):
        n = 'right' if s < 0 else 'left'
        hijos.append(P(n + '_claw', (s * 4.5, 0, -3), (0, s * -25, 0), cajas=[C((-1, -1, -3), (2, 2, 3), pata, clave='brazo')], hijos=[
            P(n + '_pincer', (0, 0, -3), cajas=[C((-2, -2, -4), (4, 3, 4), pinza, clave='palma'),
                                                C((-2 if s > 0 else 1, -1, -7), (1, 2, 3), dedo, clave='fijo')], hijos=[
                P(n + '_pincer_tip', (0, 0, -4), cajas=[C((1 if s > 0 else -2, -1, -3), (1, 2, 3), dedo, clave='movil')])])]))
        for k in range(4):
            ox = 0 if s > 0 else -3
            hijos.append(P('%s_leg_%d' % (n, k), (s * 4.5, 0.5, -2 + k * 1.5), (0, s * (-12 + k * 8), s * 30), cajas=[C((ox, -0.5, -0.5), (3, 1, 1), pata, clave='muslo')], hijos=[
                P('%s_shin_%d' % (n, k), (s * 3, 0, 0), (0, 0, s * 60), cajas=[C((ox, -0.5, -0.5), (3, 1, 1), pata, clave='tibia')])]))
    body = P('body', (0, 21, 0), cajas=[
        C((-5, -2, -4), (10, 3, 8), capa, clave='caparazon'),
        C((-4, -3, -3), (8, 1, 6), capa, clave='escalon'),
        C((-5, 1, -4), (10, 1, 8), borde, clave='faldon'),
        C((-4, -2, -5), (1, 1, 1), borde, clave='punta'), C((-1, -2, -5), (2, 1, 1), borde, clave='punta2'), C((3, -2, -5), (1, 1, 1), borde, clave='punta'),
    ], hijos=hijos)
    return P('root', hijos=[body])
