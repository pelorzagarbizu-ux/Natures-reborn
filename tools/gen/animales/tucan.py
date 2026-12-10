"""Tucán toco: plumaje negro, babero blanco con borde amarillo, anillo azul alrededor del ojo, pico enorme naranja
con base amarilla, punta negra y línea roja, plumas rojas bajo la cola y patas gris azuladas."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar
from pinceles2 import plumon

NEGRO = hx('16161a'); NEGRO_CL = hx('2a2a32'); BLANCO = hx('f4f1e8'); AMARILLO = hx('f2c230'); NARANJA = hx('ee7d1d')
NARANJA_OS = hx('c95a10'); ROJO = hx('c8261e'); AZUL = hx('3b8fe0'); OJO = hx('0a0a0c'); PATA = hx('7d8aa3')


def cuerpo_p(p, cara, r):
    plumon(p, r, cara, NEGRO, hx('0c0c0f'), NEGRO_CL)
    u, v, w, h = r
    if cara == 'abajo':   # plumas rojas bajo la cola (al final del vientre)
        for y in range(v + h - 2, v + h):
            for x in range(u, u + w):
                p.put(x, y, ROJO)
    if cara == 'frente':  # babero blanco
        for x in range(u, u + w):
            for y in range(v, v + h - 1):
                p.put(x, y, BLANCO)
            p.put(x, v + h - 1, AMARILLO)


def cabeza_p(p, cara, r):
    plumon(p, r, cara, NEGRO, hx('0c0c0f'), NEGRO_CL)
    u, v, w, h = r
    if cara in ('lado_a', 'lado_b'):
        x = u + w - 2 if cara == 'lado_a' else u + 1
        p.put(x, v + 1, AZUL); p.put(x + (1 if cara == 'lado_a' else -1), v + 1, AZUL)
        p.put(x, v + 2, AZUL); p.put(x, v + 1, OJO) if False else None
        p.put(x, v + 1, OJO)
        for xx in range(u, u + w):   # garganta blanca
            p.put(xx, v + h - 1, BLANCO)
    elif cara == 'frente':
        for x in range(u, u + w):
            p.put(x, v + h - 1, BLANCO)


def pico(p, cara, r):
    u, v, w, h = r
    if cara in ('lado_a', 'lado_b', 'arriba', 'abajo'):
        largo = w if cara in ('lado_a', 'lado_b') else h
        for i in range(largo):
            t = i / max(1, largo - 1)
            if cara in ('lado_a', 'lado_b'):
                t = 1 - t if cara == 'lado_a' else t   # lado_a: punta a la izquierda
                c = AMARILLO if t < 0.15 else NEGRO if t > 0.88 else mezcla(NARANJA, NARANJA_OS, t)
                for y in range(v, v + h):
                    p.put(u + i, y, c)
                if 0.15 <= t <= 0.88:
                    p.put(u + i, v + h - 1, ROJO if t > 0.4 else NARANJA_OS)   # línea roja de la mandíbula
            else:
                c = AMARILLO if t < 0.15 else NEGRO if t > 0.88 else mezcla(NARANJA, NARANJA_OS, t)
                for x in range(u, u + w):
                    p.put(x, v + i, c)
    else:
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, NEGRO if cara == 'frente' else AMARILLO)


def ala(p, cara, r):
    plumon(p, r, cara, NEGRO, hx('0a0a0d'), hx('34343e'))
    u, v, w, h = r
    if cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):
            if (x - u) % 2 == 0:
                p.put(x, v + h - 1, hx('34343e'))


def cola(p, cara, r):
    plumon(p, r, cara, NEGRO, hx('0a0a0d'), NEGRO_CL)


def pata(p, cara, r):
    p.liso(r, cara, PATA)


def modelo():
    cuerpo = P('body', (0, 18.5, 0), (-15, 0, 0), cajas=[C((-2.5, -2.5, -4), (5, 5, 8), cuerpo_p)], hijos=[
        P('tail', (0, -1, 4), (25, 0, 0), cajas=[C((-1.5, -0.5, 0), (3, 1, 5), cola)]),
        P('right_wing', (-2.5, -2, -3), cajas=[C((-1, 0, 0), (1, 4, 8), ala, clave='ala'), C((-1, 1, 7.5), (1, 3, 3), ala, clave='primarias')]),
        P('left_wing', (2.5, -2, -3), cajas=[C((0, 0, 0), (1, 4, 8), ala, clave='ala'), C((0, 1, 7.5), (1, 3, 3), ala, clave='primarias')]),
    ])
    cabeza = P('head', (0, 16, -4), cajas=[
        C((-2, -2.5, -3), (4, 4, 4), cabeza_p),
    ], hijos=[P('beak', (0, -0.5, -3), (8, 0, 0), cajas=[C((-1.5, -1.5, -6), (3, 3, 6), pico)])])
    pata_p = lambda n, x: P(n, (x, 21, 0.5), cajas=[C((-0.5, 0, -0.5), (1, 3, 1), pata, clave='pata'), C((-1, 2.5, -1.2), (2, 1, 2), pata, clave='dedos')])
    return P('root', hijos=[cuerpo, cabeza, pata_p('right_leg', -1), pata_p('left_leg', 1)])
