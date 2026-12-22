"""Elefante africano: enorme, piel gris arrugada, orejas gigantes en abanico con venas rosadas por dentro,
trompa de tres tramos con punta, colmillos de marfil, patas como columnas con uñas y cola con pincel."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar
from pinceles2 import arrugas
from estilo import mechones, ojo

GRIS = hx('8a8580'); GRIS_OS = hx('5f5a56'); GRIS_CL = hx('a39e98'); ROSA = hx('b98a86'); VENA = hx('8d6462')
MARFIL = hx('efe6cf'); MARFIL_OS = hx('cdbf9c'); UNA = hx('d8d0bc'); OJO = hx('16110e'); NEGRO = hx('2a2624')


REDONDEAR = False
BLANCO = hx('fbf6ea')


def piel(dir='h', dens=0.22):
    def f(p, cara, r):
        base = GRIS_OS if cara == 'abajo' else GRIS
        mechones(p, r, base, dens=0.025, largo=1, sombra=0.06, luz=0.05)
        u, v, w, h = r
        if cara not in ('arriba', 'abajo'):   # arrugas: pliegues cortos y sueltos, con su brillo debajo
            for _ in range(int(w * h * dens / 14) + 1):
                x, y = u + p.rng.randrange(w), v + p.rng.randrange(h)
                for k in range(p.rng.randrange(2, 5)):
                    if x + k < u + w:
                        p.put(x + k, y, oscurecer(GRIS, 0.18))
                        if y + 1 < v + h:
                            p.put(x + k, y + 1, GRIS_CL)
    return f


def cabeza(p, cara, r):
    piel('h', 0.4)(p, cara, r)
    u, v, w, h = r
    if cara == 'frente' and w >= 12:   # los ojos, solo en la cara, con párpado arrugado
        ojo(p, u + 1, v + 6, hx('a06a2c'), GRIS_OS, OJO, BLANCO)
        ojo(p, u + w - 3, v + 6, hx('a06a2c'), GRIS_OS, OJO, BLANCO, espejo=True)
        for x0 in (u + 1, u + w - 4):
            for x in range(x0, x0 + 3):
                p.put(x, v + 4, oscurecer(GRIS, 0.22)); p.put(x, v + 8, oscurecer(GRIS, 0.15))


def trompa(p, cara, r):
    u, v, w, h = r
    mechones(p, r, GRIS, dens=0.04, largo=1)
    if cara not in ('arriba', 'abajo'):
        for y in range(v + 1, v + h, 3):   # anillos de la trompa
            for x in range(u, u + w):
                p.put(x, y, oscurecer(GRIS, 0.2))
                if y + 1 < v + h:
                    p.put(x, y + 1, GRIS_CL)


def punta(p, cara, r):
    trompa(p, cara, r)
    u, v, w, h = r
    if cara == 'abajo':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, mezcla(ROSA, NEGRO, 0.4))


def oreja(p, cara, r):
    u, v, w, h = r
    mechones(p, r, GRIS, dens=0.05, largo=1)
    if cara in ('frente', 'detras'):
        if cara == 'frente' and w > 6 and h > 6:   # interior rosado con nervios
            for x in range(u + 2, u + w - 2):
                for y in range(v + 2, v + h - 2):
                    p.put(x, y, mezcla(ROSA, GRIS, 0.45))
            for x0, paso in ((u + 3, 1), (u + w - 4, -1), (u + w // 2, 0)):
                x = x0
                for y in range(v + 3, v + h - 3):
                    p.put(x, y, mezcla(VENA, GRIS, 0.3))
                    if (y - v) % 3 == 0:
                        x = max(u + 2, min(u + w - 3, x + paso))
        for x in range(u, u + w):
            p.put(x, v, GRIS_CL); p.put(x, v + h - 1, GRIS_OS)


def colmillo(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, MARFIL if x - u < max(1, w - 1) else MARFIL_OS)


def pata(p, cara, r):
    piel('h', 0.3)(p, cara, r)
    u, v, w, h = r
    if cara == 'abajo':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, hx('4a4542'))


def una(p, cara, r):
    p.liso(r, cara, UNA if cara != 'abajo' else MARFIL_OS)


def cola(p, cara, r):
    mechones(p, r, GRIS_OS, dens=0.15)


def pincel(p, cara, r):
    mechones(p, r, NEGRO, dens=0.3, luz=0.2)


SEMILLA = [0]
# gris de sabana, rebozado en polvo rojo, oscuro de bosque
TONOS = [('8d8884', '64605c', 'a7a29c'), ('a5705a', '74493b', 'bd8a70'), ('615d59', '403e3b', '7c7771')]


def modelo():
    global GRIS, GRIS_OS, GRIS_CL
    GRIS, GRIS_OS, GRIS_CL = (hx(c) for c in TONOS[SEMILLA[0] // 13])
    cuerpo = P('body', (0, 0, 0), cajas=[
        C((-9, -12, -19), (18, 21, 36), piel()),
        C((-8, -11, 17), (16, 19, 4), piel(), clave='grupa'),
        C((-7.5, -14, -17), (15, 2, 18), piel(), clave='cruz'),
        C((-8, 9, -15), (16, 2, 29), piel(), clave='panza'),
        C((-9.5, -10, -17), (19, 15, 10), piel(), clave='hombros'),
        C((-9.4, -9, 7), (19, 13, 9), piel(), clave='ancas'),
    ], hijos=[
        P('tail', (0, -8, 21), (-15, 0, 0), cajas=[C((-0.5, 0, -0.5), (1, 12, 1), cola)], hijos=[
            P('tail_tip', (0, 12, 0), cajas=[C((-1, 0, -1), (2, 3, 2), pincel)]),
        ]),
    ])
    tramo = lambda n, y0, w, h, hijos=(), pintar=trompa: P(n, (0, y0, 0), cajas=[C((-w / 2, 0, -w / 2), (w, h, w), pintar)], hijos=hijos)

    def colmillos(n, x, giro):
        return P(n, (x, 4, -9), (35, 0, giro), cajas=[C((-1, 0, -1), (2, 6, 2), colmillo, clave='colmillo')], hijos=[
            P(n + '_b', (0, 5.5, 0), (40, 0, 0), cajas=[C((-0.5, 0, -0.5), (1, 5, 1), colmillo, clave='colmillo_b')])])

    def oreja_p(n, lado, giro):
        x = lambda x0, ancho: x0 if lado > 0 else -x0 - ancho
        return P(n, (5.5 * lado, -6, -4), (0, giro, 0), cajas=[
            C((x(0, 13), -3, 0), (13, 15, 1), oreja, clave='oreja' + n),
            C((x(2, 9), -5, 0), (9, 2, 1), oreja, clave='borde' + n),          # borde redondeado arriba
            C((x(2, 8), 12, 0), (8, 4, 1), oreja, clave='lobulo' + n),         # lóbulo que cae
        ])

    cabeza_p = P('head', (0, -6, -19), cajas=[
        C((-6, -8, -9), (12, 14, 9), cabeza),
        C((-5, -10, -8), (10, 2, 7), piel(), clave='frente'),
        C((-5, -12, -7), (4, 2, 6), piel(), clave='bulto'),                    # dos cúpulas en la coronilla
        C((1, -12, -7), (4, 2, 6), piel(), clave='bulto'),
        C((-3.5, 0, -11), (7, 6, 3), piel('v'), clave='base_trompa'),
    ], hijos=[
        P('trunk', (0, 3, -10), (8, 0, 0), cajas=[C((-2.5, 0, -2.5), (5, 9, 5), trompa)], hijos=[
            tramo('trunk2', 9, 4, 8, hijos=[tramo('trunk3', 8, 3, 6, pintar=punta)]),
        ]),
        colmillos('right_tusk', -4.5, 10),
        colmillos('left_tusk', 4.5, -10),
        oreja_p('right_ear', -1, 30),
        oreja_p('left_ear', 1, -30),
    ])

    def pierna(n, x, z):
        return P(n, (x, 8, z), cajas=[
            C((-3.5, -2, -3.5), (7, 7, 7), pata, clave='muslo'),
            C((-3, 4, -3), (6, 8, 6), pata, clave='pata'),
            C((-3.5, 12, -3.5), (7, 4, 7), pata, clave='pie'),
            C((-2.8, 14, -4), (1.5, 2, 1), una, clave='una'), C((-0.75, 14, -4), (1.5, 2, 1), una, clave='una'),
            C((1.3, 14, -4), (1.5, 2, 1), una, clave='una'),
        ])
    return P('root', hijos=[cuerpo, cabeza_p, pierna('right_front_leg', -5.5, -13), pierna('left_front_leg', 5.5, -13),
                            pierna('right_hind_leg', -5.5, 13), pierna('left_hind_leg', 5.5, 13)])
