"""Panda rojo: pelaje rojo óxido intenso, vientre y patas negro parduzco, cara redonda con hocico, mejillas y cejas
blancas y una 'lágrima' rojiza bajo cada ojo, orejas grandes triangulares con borde blanco, y cola larguísima y
espesa con anillos alternos óxido y crema anaranjada."""
from modelo import C, P
from comun import *
from pintura import pelaje, mezcla, oscurecer, aclarar
from pinceles2 import anillos

OXIDO = hx('c4561c'); OXIDO_OS = hx('92380e'); OXIDO_CL = hx('dc7a34'); NEGRO = hx('2a1610'); NEGRO_CL = hx('43261a')
BLANCO = hx('f4ece0'); CREMA = hx('e9a866'); LAGRIMA = hx('a8461c'); NARIZ = hx('17100c'); OJO = hx('0b0705')


def pelo(p, cara, r):
    if cara == 'abajo':
        pelaje(p, r, cara, NEGRO, NEGRO_CL, mechon=0.1)
        return
    pelaje(p, r, cara, OXIDO, mezcla(OXIDO, OXIDO_OS, 0.5), mechon=0.14, densidad=0.35)
    u, v, w, h = r
    if cara in ('lado_a', 'lado_b', 'frente', 'detras') and h >= 4:
        for x in range(u, u + w):   # vientre negro que sube por los costados
            for y in range(v + h - 2 - (p.rng.random() < 0.4), v + h):
                p.put(x, y, NEGRO)
    if cara == 'arriba':
        for y in range(v, v + h):
            if p.rng.random() < 0.5:
                p.put(u + w // 2, y, OXIDO_CL)


def cara_p(p, cara, r):
    pelaje(p, r, cara, OXIDO_CL, OXIDO, mechon=0.08)
    u, v, w, h = r
    if cara == 'frente':
        for x0, sgn in ((u + 1, 1), (u + w - 2, -1)):
            p.put(x0, v + 1, BLANCO); p.put(x0 + sgn, v + 1, BLANCO)   # cejas blancas
            p.put(x0, v + 2, OJO)
            p.put(x0, v + 3, LAGRIMA); p.put(x0, v + 4, LAGRIMA)       # lágrimas
        for x in (u, u + w - 1):   # mejillas blancas
            for y in range(v + 2, v + h):
                p.put(x, y, BLANCO)
    elif cara in ('lado_a', 'lado_b'):
        x = u + w - 1 if cara == 'lado_a' else u
        for y in range(v + 2, v + h):
            p.put(x, y, BLANCO)


def hocico(p, cara, r):
    pelaje(p, r, cara, BLANCO, BLANCO, mechon=0.03)
    u, v, w, h = r
    if cara == 'frente':
        p.put(u + w // 2, v, NARIZ)
        if w > 2:
            p.put(u + w // 2 - 1, v, NARIZ)


def oreja(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, OXIDO_OS, NEGRO)
    if cara == 'frente':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, BLANCO if (x == u or x == u + w - 1 or y == v) else OXIDO_OS)


def cola(p, cara, r):
    anillos(p, r, cara, OXIDO, CREMA, cada=3, grosor=1)
    u, v, w, h = r
    if cara == 'detras':
        p.liso(r, cara, OXIDO_OS)


def pata(p, cara, r):
    pelaje(p, r, cara, NEGRO, NEGRO_CL, mechon=0.08)


def modelo():
    cuerpo = P('body', (0, 17.5, 0), cajas=[
        C((-3, -3, -5), (6, 6, 10), pelo),
        C((-3.2, -3.4, 0), (6, 6, 5), pelo, clave='grupa', inflar=0.2),
        C((-2.5, 1, -5.4), (5, 3, 4), pelo, clave='pecho'),
    ], hijos=[P('tail', (0, -2, 5), (-25, 0, 0), cajas=[C((-1.5, -1.5, 0), (3, 3, 10), cola), C((-2, -2, 2), (4, 4, 6), cola, clave='cola_ancha', inflar=0.05)])])
    cab = P('head', (0, 16, -5), cajas=[
        C((-3, -2.5, -4), (6, 5, 4), cara_p),
        C((-1.5, 0.3, -5.5), (3, 2, 2), hocico),
        C((-3.7, 0, -3.5), (1, 2, 3), hocico, clave='mejilla'),
        C((2.7, 0, -3.5), (1, 2, 3), hocico, clave='mejilla'),
        C((-3.3, -2.9, -3.5), (6, 1, 3), cara_p, clave='frente'),
    ], hijos=[
        P('right_ear', (-2.2, -2.5, -2), (0, 0, -20), cajas=[C((-1, -2, -0.5), (2, 2, 1), oreja, clave='oreja')]),
        P('left_ear', (2.2, -2.5, -2), (0, 0, 20), cajas=[C((-1, -2, -0.5), (2, 2, 1), oreja, clave='oreja')]),
    ])
    pierna = lambda n, x, z: P(n, (x, 18.5, z), cajas=[C((-1, 0, -1), (2, 6, 2), pata, clave='pata')])
    return P('root', hijos=[cuerpo, cab, pierna('right_front_leg', -2, -3.5), pierna('left_front_leg', 2, -3.5),
                            pierna('right_hind_leg', -2.2, 3.5), pierna('left_hind_leg', 2.2, 3.5)])
