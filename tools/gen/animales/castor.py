"""Castor: cuerpo rechoncho marrón oscuro con pelo brillante, cola plana negra con escamas, incisivos naranjas,
orejas pequeñas redondas, manos pequeñas y patas traseras grandes y palmeadas."""
from modelo import C, P
from comun import *
from pintura import pelaje, mezcla, oscurecer, aclarar
from pinceles2 import placas

MAR = hx('6b4630'); MAR_OS = hx('442b1b'); MAR_CL = hx('8e6544'); VIENTRE = hx('8a6a4c')
COLA = hx('2b2622'); COLA_L = hx('15120f'); COLA_CL = hx('46403a'); DIENTE = hx('e8821e'); NARIZ = hx('1b1411'); OJO = hx('0a0706')
PIE = hx('2e2420')


def piel(vientre=True):
    def f(p, cara, r):
        pelaje(p, r, cara, MAR if cara != 'abajo' else VIENTRE, MAR_OS if vientre else MAR, mechon=0.14, densidad=0.3)
        u, v, w, h = r
        if cara == 'arriba':   # brillo de pelo mojado a lo largo del lomo
            for y in range(v, v + h):
                if p.rng.random() < 0.6:
                    p.put(u + w // 2, y, MAR_CL)
        if vientre and cara in ('lado_a', 'lado_b', 'frente') and h >= 4:
            for x in range(u, u + w):
                p.put(x, v + h - 1, VIENTRE)
    return f


def cara_castor(p, cara, r):
    pelaje(p, r, cara, MAR, mezcla(MAR, VIENTRE, 0.5), mechon=0.1)
    u, v, w, h = r
    if cara in ('lado_a', 'lado_b'):
        x = u + w - 2 if cara == 'lado_a' else u + 1
        p.put(x, v + 1, OJO); p.put(x + (1 if cara == 'lado_a' else -1), v + 2, MAR_OS)


def hocico(p, cara, r):
    pelaje(p, r, cara, mezcla(MAR, VIENTRE, 0.4), VIENTRE, mechon=0.06)
    u, v, w, h = r
    if cara == 'frente':
        for x in range(u, u + w):
            p.put(x, v, NARIZ if (x - u) in (0, w - 1) else mezcla(NARIZ, MAR, 0.4))
        if h > 1:   # bigotes
            p.put(u, v + 1, hx('d9cbb6')); p.put(u + w - 1, v + 1, hx('d9cbb6'))


def dientes(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, DIENTE if (x - u) != w // 2 or w < 2 else hx('b85e12'))


def cola(p, cara, r):
    placas(p, r, cara, COLA, COLA_L, COLA_CL, tam=2, semilla=3)


def mano(p, cara, r):
    pelaje(p, r, cara, MAR_OS, PIE, mechon=0.05)


def pie(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, PIE if p.rng.random() > 0.2 else COLA_CL)
    if cara == 'arriba':   # dedos separados por membrana más clara
        for x in range(u, u + w, 2):
            for y in range(v, v + h):
                p.put(x, y, hx('3c302a'))


def oreja(p, cara, r):
    pelaje(p, r, cara, MAR_OS, MAR_OS)


OJOS = dict(modo='lado', iris='c89a40', desde=1)


def modelo():
    cuerpo = P('body', (0, 18, 0), cajas=[
        C((-3.5, -3, -6), (7, 6, 6), piel()),
        C((-4.5, -4, -1), (9, 8, 7), piel()),          # grupa redonda
        C((-3.5, -4.6, -4), (7, 1, 9), piel(False)),   # lomo arqueado
    ], hijos=[
        P('tail', (0, 0.5, 6), (-10, 0, 0), cajas=[C((-2.5, -0.5, 0), (5, 1, 7), cola)]),
    ])
    cabeza = P('head', (0, 17, -6), cajas=[
        C((-2.5, -2.5, -4), (5, 5, 4), cara_castor),
        C((-2, -0.5, -6), (4, 3, 2), hocico),
        C((-1, 2.3, -5.6), (2, 2, 1), dientes),
        C((-3, -1, -4), (1, 3, 3), cara_castor, clave='mejilla'),
        C((2, -1, -4), (1, 3, 3), cara_castor, clave='mejilla'),
    ], hijos=[
        P('right_ear', (-2.3, -2.2, -1.5), cajas=[C((-0.5, -1, -0.5), (1, 1, 1), oreja, clave='oreja')]),
        P('left_ear', (2.3, -2.2, -1.5), cajas=[C((-0.5, -1, -0.5), (1, 1, 1), oreja, clave='oreja')]),
    ])
    pd = lambda n, x: P(n, (x, 21, -4), cajas=[C((-1, 0, -1), (2, 3, 2), mano, clave='mano')])
    pt = lambda n, x: P(n, (x, 20, 4), cajas=[
        C((-1.5, 0, -1.5), (3, 3, 3), piel(False), clave='muslo'),
        C((-1.5, 3, -3.5), (3, 1, 5), pie, clave='pie'),
    ])
    return P('root', hijos=[cuerpo, cabeza, pd('right_front_leg', -2.2), pd('left_front_leg', 2.2),
                            pt('right_hind_leg', -3), pt('left_hind_leg', 3)])
