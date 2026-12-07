"""Pingüino emperador: alto y erguido, espalda y cabeza negro azulado, vientre blanco que se vuelve amarillo dorado
en el pecho, manchas naranjas detrás de las mejillas, pico largo negro con franja naranja-rosada y aletas negras
con el borde blanco. Se desliza sobre la tripa."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar
from pinceles2 import plumon

NEGRO = hx('1b1e26'); NEGRO_CL = hx('2c313d'); BLANCO = hx('f3f1ea'); AMARILLO = hx('f2d98a'); NARANJA = hx('f0a43a')
GRIS = hx('6d7380'); PICO_N = hx('121318'); PICO_R = hx('e8936a'); PATA = hx('2a2a2e'); OJO = hx('050506')


def cuerpo_p(p, cara, r):
    u, v, w, h = r
    if cara == 'frente':
        for y in range(v, v + h):
            t = (y - v) / max(1, h - 1)
            c = mezcla(AMARILLO, BLANCO, min(1, t * 2.2))
            for x in range(u, u + w):
                p.put(x, y, c if p.rng.random() > 0.08 else hx('e6e2d6'))
        for y in range(v, v + h):   # borde negro de la espalda que rodea el vientre
            p.put(u, y, NEGRO); p.put(u + w - 1, y, NEGRO)
    elif cara == 'abajo':
        p.liso(r, cara, BLANCO)
    else:
        plumon(p, r, cara, NEGRO, hx('11131a'), GRIS if cara == 'detras' else NEGRO_CL)
        if cara in ('lado_a', 'lado_b'):
            col = (u + w - 1) if cara == 'lado_a' else u
            for y in range(v + 2, v + h):
                p.put(col, y, BLANCO)


def cabeza_p(p, cara, r):
    plumon(p, r, cara, NEGRO, hx('0f1117'), NEGRO_CL)
    u, v, w, h = r
    if cara in ('lado_a', 'lado_b'):
        x = u + w - 2 if cara == 'lado_a' else u + 1
        p.put(x, v + 2, OJO)
        for xx in (range(u, u + 2) if cara == 'lado_a' else range(u + w - 2, u + w)):   # mancha de la oreja
            for y in range(v + 2, v + h):
                p.put(xx, y, NARANJA if y < v + h - 1 else AMARILLO)
    elif cara == 'frente':
        for x in range(u + 1, u + w - 1):
            p.put(x, v + h - 1, AMARILLO)


def pico(p, cara, r):
    u, v, w, h = r
    p.liso(r, cara, PICO_N)
    if cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, PICO_R if (x - u) < w - 1 or cara == 'lado_b' else PICO_N)
    elif cara == 'abajo':
        p.liso(r, cara, PICO_R)


def aleta(p, cara, r):
    plumon(p, r, cara, NEGRO, hx('0f1117'), NEGRO_CL)
    u, v, w, h = r
    if cara in ('frente', 'lado_b'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, BLANCO)


def pata(p, cara, r):
    p.liso(r, cara, PATA)


def modelo():
    cuerpo = P('body', (0, 22, 0), cajas=[
        C((-3.5, -13, -3), (7, 13, 6), cuerpo_p),
        C((-3, -1, -2.5), (6, 1, 5), cuerpo_p, clave='base'),
        C((-3, -11, -3.6), (6, 10, 1), cuerpo_p, clave='panza'),
        C((-3, -14, -2.6), (6, 2, 5), cuerpo_p, clave='cuello'),
    ], hijos=[
        P('head', (0, -13, -0.5), cajas=[C((-2.5, -5, -2.5), (5, 5, 5), cabeza_p)], hijos=[
            P('beak', (0, -2.5, -2.5), (10, 0, 0), cajas=[C((-0.5, -0.5, -3), (1, 1, 3), pico), C((-0.5, 0.3, -2.6), (1, 1, 2), pico, clave='mandibula')]),
        ]),
        P('right_wing', (-3.5, -11, 0), (0, 0, 8), cajas=[C((-1, 0, -1.5), (1, 8, 3), aleta, clave='aleta')]),
        P('left_wing', (3.5, -11, 0), (0, 0, -8), cajas=[C((0, 0, -1.5), (1, 8, 3), aleta, clave='aleta')]),
        P('tail', (0, -1, 3), (40, 0, 0), cajas=[C((-1.5, 0, 0), (3, 1, 2), lambda p, c, r: p.liso(r, c, NEGRO))]),
    ])
    pie = lambda n, x: P(n, (x, 22, -1), cajas=[C((-1, 0, -1), (2, 1, 2), pata, clave='tobillo'), C((-1.5, 1, -2.5), (3, 1, 4), pata, clave='pie')])
    return P('root', hijos=[cuerpo, pie('right_leg', -1.5), pie('left_leg', 1.5)])
