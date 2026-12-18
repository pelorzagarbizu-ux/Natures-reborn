"""Iguana marina de Galápagos: cuerpo bajo y rugoso, cresta de púas desde la nuca hasta la cola, cabeza roma con costra de sal
blanca, cola aplanada para nadar y patas abiertas con garras largas."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar
from pinceles2 import placas

CUERPO = hx('2e2c2a'); OSCURO = hx('1e1d1c'); CLARO = hx('4a4642'); VIENTRE = hx('4a443c'); MOTA1 = hx('8a3a2a'); MOTA2 = hx('4a6a3a')
PATA_C = hx('2e2c2a'); ESPINA = hx('8a8a7a'); SAL = hx('ece8e0'); OJO = hx('c0902a'); UNA = hx('8a8070'); PUNTOS = (0.04, 0.05)

SEMILLA = [0]
# Aspectos: 0 negra de Fernandina, 1 de Española (roja y verde, la "iguana navideña"), 2 gris de Santa Cruz (grande), 3 de Santa Fe (amarillenta, rara)
BASE = dict(CUERPO=CUERPO, OSCURO=OSCURO, CLARO=CLARO, VIENTRE=VIENTRE, MOTA1=MOTA1, MOTA2=MOTA2, PATA_C=PATA_C, ESPINA=ESPINA, SAL=SAL, OJO=OJO, PUNTOS=PUNTOS)
TIPOS = [None,
         dict(CUERPO='3a4a34', OSCURO='26331f', CLARO='56684a', VIENTRE='5a5a42', MOTA1='b8302a', MOTA2='5aa04a', PATA_C='8a2e26', ESPINA='c8c0a0', PUNTOS=(0.22, 0.16)),
         dict(CUERPO='5e6062', OSCURO='444648', CLARO='7a7c80', VIENTRE='6c6a64', MOTA1='34363a', MOTA2='8c8e90', PATA_C='54565a', ESPINA='a8a8a0', SAL='f6f4ee', PUNTOS=(0.08, 0.06)),
         dict(CUERPO='6e6438', OSCURO='544a28', CLARO='8e8250', VIENTRE='8e7e52', MOTA1='3a3018', MOTA2='b0a05c', PATA_C='60552e', ESPINA='d0c8a0', PUNTOS=(0.12, 0.1))]


def tipo():
    g = globals()
    d = dict(BASE)
    t = TIPOS[SEMILLA[0] // 13]
    if t:
        d.update(t)
    for k, v in d.items():
        g[k] = hx(v) if isinstance(v, str) else v


def restaurar():
    globals().update(BASE)


def piel(pata=False):
    def f(p, cara, r):
        u, v, w, h = r
        base = PATA_C if pata else CUERPO
        if cara == 'abajo':
            placas(p, r, cara, VIENTRE, oscurecer(VIENTRE, 0.2), None, tam=2, semilla=u)
            return
        placas(p, r, cara, base, OSCURO if cara == 'arriba' else oscurecer(base, 0.2), CLARO, tam=2, semilla=u + v)
        for x in range(u, u + w):
            for y in range(v, v + h):
                q = p.rng.random()
                if q < PUNTOS[0]:
                    p.put(x, y, MOTA1)
                elif q < PUNTOS[0] + PUNTOS[1]:
                    p.put(x, y, MOTA2)
        if cara in ('lado_a', 'lado_b') and h >= 3:
            for x in range(u, u + w):
                p.put(x, v + h - 1, mezcla(base, VIENTRE, 0.5))
    return f


def cabeza_p(p, cara, r):
    piel()(p, cara, r)
    u, v, w, h = r
    if cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, mezcla(CUERPO, VIENTRE, 0.6))


def sal(p, cara, r):
    u, v, w, h = r
    p.liso(r, cara, CLARO)
    for x in range(u, u + w):
        for y in range(v, v + h):
            if p.rng.random() < 0.6:
                p.put(x, y, SAL)


def hocico(p, cara, r):
    piel()(p, cara, r)
    u, v, w, h = r
    if cara == 'arriba':
        for x in range(u, u + w):
            if p.rng.random() < 0.5:
                p.put(x, v, SAL)                       # costra de sal junto a las narinas
    elif cara == 'frente':
        p.put(u, v, OSCURO); p.put(u + w - 1, v, OSCURO)


def espina(p, cara, r):
    p.liso(r, cara, ESPINA)
    u, v, w, h = r
    if cara in ('lado_a', 'lado_b', 'frente', 'detras'):
        for x in range(u, u + w):
            p.put(x, v, aclarar(ESPINA, 0.15))


def mandibula(p, cara, r):
    u, v, w, h = r
    p.liso(r, cara, mezcla(VIENTRE, CUERPO, 0.3))


def garra(p, cara, r):
    p.liso(r, cara, UNA)


def modelo():
    tipo()
    espinas = [C((-0.5, -2.8 - (0.6 if i % 2 == 0 else 0.2), -5 + 2 * i), (1, 2, 1), espina, clave='espina%d' % (i % 2)) for i in range(5)]
    cuerpo = P('body', (0, 20.5, 0), cajas=[
        C((-3, -2, -6), (6, 4, 11), piel()),
        C((-3.5, -1.5, -5.5), (7, 3, 4), piel(), clave='pecho'),
        C((-3.5, -1.5, 0), (7, 3, 4), piel(), clave='grupa'),
    ] + espinas, hijos=[
        P('tail', (0, -0.5, 5), (-3, 0, 0), cajas=[C((-1, -2, 0), (2, 4, 6), piel()),
                                                    C((-0.5, -2.7, 0.5), (1, 2, 1), espina, clave='espina0'), C((-0.5, -2.4, 2.5), (1, 2, 1), espina, clave='espina1'),
                                                    C((-0.5, -2.7, 4.5), (1, 2, 1), espina, clave='espina0')], hijos=[
            P('tail_tip', (0, 0, 6), cajas=[C((-0.5, -1.5, 0), (1, 3, 8), piel()),
                                             C((-0.5, -1.9, 1), (1, 2, 1), espina, clave='espina1'), C((-0.5, -1.9, 3.5), (1, 2, 1), espina, clave='espina0')]),
        ]),
    ])
    cabeza = P('head', (0, 20.2, -6), cajas=[
        C((-2, -2.5, -3), (4, 3, 3), cabeza_p, detalle=ojos_lado(OJO, desde_frente=1, fila=0)),
        C((-1.5, -2, -5), (3, 2, 2), hocico, clave='hocico'),
        C((-1.5, -3.5, -3), (3, 1, 2), sal, clave='costra'),
        C((-0.5, -3.5, -2), (1, 2, 1), espina, clave='espina1'), C((-0.5, -3.3, -0.5), (1, 2, 1), espina, clave='espina0'),
    ], hijos=[P('jaw', (0, 0.5, -0.5), cajas=[C((-1.5, 0, -4.5), (3, 1, 4), mandibula)])])

    def pata_l(n, x, z):
        s = 1 if x > 0 else -1
        return P(n, (x, 21, z), (0, 0, s * -30), cajas=[
            C((-1, 0, -1), (2, 2, 2), piel(True), clave='pierna'),
            C((-1, 1.5, -1.5), (2, 1, 3), piel(True), clave='pie'),
            C((-1, 1.8, -2.5), (1, 1, 1), garra, clave='garra'), C((0, 1.8, -2.5), (1, 1, 1), garra, clave='garra'),
        ])
    return P('root', hijos=[
        cuerpo, cabeza,
        pata_l('right_front_leg', -3.5, -4), pata_l('left_front_leg', 3.5, -4),
        pata_l('right_hind_leg', -3.5, 3.5), pata_l('left_hind_leg', 3.5, 3.5),
    ])
