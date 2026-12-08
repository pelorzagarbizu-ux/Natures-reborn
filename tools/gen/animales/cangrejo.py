"""Cangrejo rojo de roca: caparazón ancho rojo anaranjado con manchas, ojos negros sobre pedúnculos, dos pinzas grandes
con la punta negra y ocho patas articuladas a los lados. Anda de lado."""
from modelo import C, P
from comun import *
from pintura import oscurecer, aclarar
R = hx('c84a2a'); R2 = hx('a83a20'); CL = hx('e88a5a'); NEG = hx('1a1010')
def capa(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            c = R if cara != 'abajo' else CL
            if cara == 'arriba' and p.rng.random() < 0.2: c = R2
            if cara == 'arriba' and p.rng.random() < 0.06: c = hx('e8c8a0')
            p.put(x, y, c)
def pata(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, R if (x + y) % 3 else R2)
def pinza(p, cara, r):
    u, v, w, h = r
    capa(p, cara, r)
    if cara in ('frente', 'lado_a', 'lado_b'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, NEG)
def modelo():
    hijos = [P('eyes', (0, -2, -3), cajas=[C((-2, -2, -0.5), (1, 2, 1), lambda p, c, r: (p.liso(r, c, R2), p.put(r[0], r[1], NEG)), clave='ojo'),
                                           C((1, -2, -0.5), (1, 2, 1), lambda p, c, r: (p.liso(r, c, R2), p.put(r[0], r[1], NEG)), clave='ojo')])]
    for i, s in enumerate((-1, 1)):
        n = 'right' if s < 0 else 'left'
        hijos.append(P(n + '_claw', (s * 3.5, 0, -3), (0, s * -25, 0), cajas=[C((-1.5 if s < 0 else -1.5, -1, -2), (3, 2, 2), pata, clave='brazo')], hijos=[
            P(n + '_pincer', (0, 0, -2), cajas=[C((-2, -2, -4), (4, 3, 4), pinza, clave='pinza')], hijos=[
                P(n + '_pincer_tip', (0, 1, -4), cajas=[C((-1.5, -1, -2), (3, 1, 2), lambda p, c, r: p.liso(r, c, NEG), clave='punta')])])]))
        for k in range(4):
            hijos.append(P('%s_leg_%d' % (n, k), (s * 3.5, 0.5, -1.5 + k * 1.3), (0, 0, s * 35),
                           cajas=[C((0 if s > 0 else -6, -0.5, -0.5), (6, 1, 1), pata, clave='pata')]))
    body = P('body', (0, 21, 0), cajas=[C((-4, -2, -3.5), (8, 3, 7), capa)], hijos=hijos)
    return P('root', hijos=[body])
