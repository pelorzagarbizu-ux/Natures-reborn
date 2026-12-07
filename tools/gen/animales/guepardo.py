"""Guepardo: esbelto y de patas largas, color dorado con lunares negros macizos, vientre blanco,
'lágrimas' negras del ojo a la boca, cabeza pequeña, cola larga con anillos negros al final y punta blanca."""
from modelo import C, P
from comun import *
from pintura import pelaje, mezcla, oscurecer, aclarar
from pinceles2 import lunares, anillos

ORO = hx('d9a856'); ORO_CL = hx('e8c27c'); ORO_OS = hx('b98838'); BLANCO = hx('f1ead9'); NEGRO = hx('17120e')
OJO = hx('b8862a'); NARIZ = hx('3a2620')


def piel(dens=3, vientre=True):
    def f(p, cara, r):
        pelaje(p, r, cara, ORO if cara != 'abajo' else BLANCO, mezcla(ORO, BLANCO, 0.75) if vientre else ORO_CL,
               mechon=0.07, densidad=0.15)
        lunares(p, r, cara, NEGRO, paso=dens, prob=0.8, semilla=r[0] * 3 + r[1])
    return f


def cara_g(p, cara, r):
    pelaje(p, r, cara, ORO, ORO_CL, mechon=0.05)
    u, v, w, h = r
    if cara == 'frente':
        for x0, dx in ((u + 1, 0), (u + w - 2, 0)):
            p.put(x0, v + 2, OJO)
            p.put(x0, v + 1, BLANCO)              # párpado claro
            for k in range(1, h - 2):            # lágrima negra hasta la boca
                p.put(x0, v + 2 + k, NEGRO)
        p.put(u + w // 2, v, NEGRO)
        p.put(u + w // 2 - 1, v + 1, NEGRO)
    elif cara == 'arriba':
        lunares(p, r, cara, NEGRO, paso=2, prob=0.6, semilla=5)


def hocico(p, cara, r):
    pelaje(p, r, cara, BLANCO, BLANCO, mechon=0.03)
    u, v, w, h = r
    if cara == 'frente':
        p.put(u + w // 2, v, NARIZ)
        if w > 2:
            p.put(u + w // 2 - 1, v, NARIZ)
        p.put(u, v, NEGRO); p.put(u + w - 1, v, NEGRO)   # final de las lágrimas


def oreja(p, cara, r):
    pelaje(p, r, cara, ORO_OS, ORO_OS)
    u, v, w, h = r
    if cara == 'detras':
        for x in range(u, u + w):
            p.put(x, v, NEGRO)


def cola(p, cara, r):
    pelaje(p, r, cara, ORO, ORO_CL, mechon=0.05)
    lunares(p, r, cara, NEGRO, paso=2, prob=0.7, semilla=r[0])


def cola_final(p, cara, r):
    anillos(p, r, cara, BLANCO, NEGRO, cada=2, grosor=1)
    u, v, w, h = r
    if cara == 'detras':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, BLANCO)


def pata(p, cara, r):
    pelaje(p, r, cara, ORO, mezcla(ORO, BLANCO, 0.4), mechon=0.05)
    lunares(p, r, cara, NEGRO, paso=2, prob=0.55, semilla=r[0], grande=0)


def modelo():
    cuerpo = P('body', (0, 12, 0), cajas=[
        C((-3, -3.5, -8), (6, 7, 7), piel()),
        C((-2.5, -3.2, -1), (5, 6, 7), piel()),
        C((-3, -3.6, 6), (6, 6, 4), piel()),
        C((-2.5, 0.5, -8), (5, 4, 5), piel(), clave='pecho'),
    ], hijos=[
        P('tail', (0, -2.5, 10), (-40, 0, 0), cajas=[C((-0.5, -0.5, 0), (1, 1, 8), cola)], hijos=[
            P('tail_tip', (0, 0, 8), (-20, 0, 0), cajas=[C((-0.5, -0.5, 0), (1, 1, 5), cola_final)]),
        ]),
    ])
    cabeza = P('head', (0, 10, -8), cajas=[
        C((-2.5, -2.5, -4), (5, 5, 4), cara_g),
        C((-1.5, 0, -5.5), (3, 2, 2), hocico),
    ], hijos=[
        P('jaw', (0, 2, -3), cajas=[C((-1.5, 0, -2.5), (3, 1, 3), lambda p, c, r: pelaje(p, r, c, BLANCO, BLANCO))]),
        P('right_ear', (-1.8, -2.4, -1), cajas=[C((-1, -1, -0.5), (2, 1, 1), oreja, clave='oreja')]),
        P('left_ear', (1.8, -2.4, -1), cajas=[C((-1, -1, -0.5), (2, 1, 1), oreja, clave='oreja')]),
    ])
    pd = lambda n, x: P(n, (x, 15, -6), cajas=[
        C((-1, 0, -1), (2, 8, 2), pata, clave='pd'),
        C((-1.2, 8, -1.6), (2, 1, 2), lambda p, c, r: pelaje(p, r, c, BLANCO, BLANCO), clave='zarpa'),
    ])
    pt = lambda n, x: P(n, (x, 14, 8), cajas=[
        C((-1.5, 0, -1.5), (3, 5, 3), piel(2, False), clave='muslo'),
        C((-1, 5, -0.5), (2, 4, 2), pata, clave='pt'),
        C((-1.2, 9, -1), (2, 1, 2), lambda p, c, r: pelaje(p, r, c, BLANCO, BLANCO), clave='zarpa'),
    ])
    return P('root', hijos=[cuerpo, cabeza, pd('right_front_leg', -1.8), pd('left_front_leg', 1.8),
                            pt('right_hind_leg', -2), pt('left_hind_leg', 2)])
