"""Mapache: pelaje gris entrecano con raya oscura en el lomo, antifaz negro con cejas y hocico blancos, mejillas con
melenas, orejas redondeadas con borde blanco, manos oscuras con dedos y cola espesa con anillos y punta negra."""
from modelo import C, P
from comun import *
from pintura import pelaje, mezcla, oscurecer, aclarar
from pinceles2 import anillos

GRIS = hx('8a8580'); GRIS_CL = hx('b3aea6'); GRIS_OS = hx('5a5652'); NEGRO = hx('1a1818'); BLANCO = hx('efece4')
PARDO = hx('7a6a58'); NARIZ = hx('121010'); OJO = hx('050505')

SEMILLA = [0]
# Aspectos: 0 común, 1 canela (rojizo), 2 melánico (casi negro), 3 albino (crema, ojos rojos, antifaz pardo)
BASE = dict(GRIS='8a8580', GRIS_CL='b3aea6', GRIS_OS='5a5652', NEGRO='1a1818', BLANCO='efece4', PARDO='7a6a58', NARIZ='121010', OJO='050505')
TIPOS = [None,
         dict(GRIS='a0683c', GRIS_CL='d0a070', GRIS_OS='6a3e20', NEGRO='3a2216', BLANCO='f0e2c8', PARDO='8a5a30', NARIZ='2a1a12'),
         dict(GRIS='2c2926', GRIS_CL='4a4540', GRIS_OS='161412', NEGRO='0a0909', BLANCO='5a554e', PARDO='34302c', NARIZ='050505'),
         dict(GRIS='e6dcc8', GRIS_CL='f6f0e2', GRIS_OS='c4b49c', NEGRO='b49c88', BLANCO='fbf8f0', PARDO='d8c8b0', NARIZ='d8909a', OJO='8a1a1a')]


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


def pelo(p, cara, r):
    pelaje(p, r, cara, GRIS if cara != 'abajo' else GRIS_CL, mezcla(GRIS, PARDO, 0.3), mechon=0.14, densidad=0.35)
    u, v, w, h = r
    for _ in range(w * h // 9):
        p.put(u + p.rng.randrange(w), v + p.rng.randrange(h), mezcla(GRIS, GRIS_OS, 0.6) if p.rng.random() < 0.5 else mezcla(GRIS, GRIS_CL, 0.6))


def lomo(p, cara, r):
    pelo(p, cara, r)
    u, v, w, h = r
    if cara in ('arriba', 'lado_a', 'lado_b'):
        for x in range(u, u + w):
            for y in range(v, v + h):
                if cara != 'arriba' or p.rng.random() < 0.8:
                    p.put(x, y, mezcla(GRIS_OS, NEGRO, 0.35) if p.rng.random() < 0.8 else GRIS_OS)   # raya oscura en el lomo


def vientre(p, cara, r):
    pelaje(p, r, cara, GRIS_CL, mezcla(GRIS_CL, BLANCO, 0.4), mechon=0.18, densidad=0.4)


def cara_m(p, cara, r):
    pelo(p, cara, r)
    u, v, w, h = r
    if cara == 'frente':
        for x in range(u, u + w):
            p.put(x, v + 2, NEGRO)          # antifaz
            p.put(x, v + 1, BLANCO if 0 < x - u < w - 1 and (x - u) != w // 2 else GRIS)   # cejas
        for x0 in (u + 1, u + w - 2):
            p.put(x0, v + 2, OJO)
            p.put(x0, v + 3, NEGRO)
        for x in range(u + 1, u + w - 1):
            p.put(x, v + h - 1, BLANCO)
        p.put(u + w // 2, v + 1, NEGRO)    # raya negra entre los ojos
        p.put(u + w // 2, v, NEGRO)
    elif cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):
            p.put(x, v + 2, NEGRO)
        for x in range(u, u + w):
            p.put(x, v + h - 1, BLANCO)


def mejilla(p, cara, r):
    pelaje(p, r, cara, GRIS_CL, BLANCO, mechon=0.3, densidad=0.5)
    u, v, w, h = r
    if cara in ('lado_a', 'lado_b', 'frente'):
        for x in range(u, u + w):
            p.put(x, v, NEGRO)             # el antifaz llega hasta la mejilla


def hocico(p, cara, r):
    pelaje(p, r, cara, BLANCO, GRIS_CL, mechon=0.04)
    u, v, w, h = r
    if cara == 'frente':
        p.put(u + w // 2, v, NARIZ)
        if w > 2:
            p.put(u + w // 2 - 1, v, NARIZ)


def oreja(p, cara, r):
    pelaje(p, r, cara, GRIS_OS, NEGRO)
    u, v, w, h = r
    for x in range(u, u + w):
        p.put(x, v, BLANCO)


def cola_f(punta=False):
    def f(p, cara, r):
        anillos(p, r, cara, GRIS_CL, NEGRO, cada=2, grosor=1)
        u, v, w, h = r
        if punta and cara == 'detras':
            p.liso(r, cara, NEGRO)
    return f


def punta_cola(p, cara, r):
    p.liso(r, cara, NEGRO)
    u, v, w, h = r
    for _ in range(w * h // 3):
        p.put(u + p.rng.randrange(w), v + p.rng.randrange(h), GRIS_OS)


def brazo(p, cara, r):
    pelo(p, cara, r)


def mano(p, cara, r):
    pelaje(p, r, cara, GRIS_OS, NEGRO, mechon=0.1)
    u, v, w, h = r
    for _ in range(w * h // 3):
        p.put(u + p.rng.randrange(w), v + p.rng.randrange(h), NEGRO)


def modelo():
    tipo()
    cuerpo = P('body', (0, 17.5, 0), cajas=[
        C((-3, -3, -5), (6, 6, 4), pelo, clave='pecho'),
        C((-3, -3, -1), (6, 6, 3), pelo, clave='medio'),
        C((-3.5, -3.3, 2), (7, 6, 4), pelo, clave='grupa'),
        C((-1.5, -3.9, -4), (3, 1, 9), lomo, clave='lomo'),
        C((-2.5, 2.7, -4), (5, 1, 8), vientre, clave='barriga'),
        C((-3.7, -2.2, -4.5), (1, 3, 3), pelo, clave='hombro'),
        C((2.7, -2.2, -4.5), (1, 3, 3), pelo, clave='hombro'),
        C((-4.2, -1.2, 2.5), (1, 4, 3), pelo, clave='cadera'),
        C((3.2, -1.2, 2.5), (1, 4, 3), pelo, clave='cadera'),
    ], hijos=[P('tail', (0, -1.5, 5.5), (-30, 0, 0), cajas=[
        C((-2, -2, 0), (4, 4, 5), cola_f(), clave='cola_base'),
        C((-2.6, -1.4, 0.5), (1, 3, 3), cola_f(), clave='cola_lado'),
        C((1.6, -1.4, 0.5), (1, 3, 3), cola_f(), clave='cola_lado'),
    ], hijos=[P('tail_tip', (0, 0, 5), (8, 0, 0), cajas=[
        C((-1.5, -1.5, 0), (3, 3, 4), cola_f(), clave='cola_media'),
        C((-1.5, -1.5, 4), (3, 3, 2), punta_cola, clave='cola_punta'),
    ])])])
    cab = P('head', (0, 16.5, -5), cajas=[
        C((-3, -2.5, -3), (6, 5, 3), cara_m, clave='craneo'),
        C((-1.5, 0, -5), (3, 2, 2), hocico, clave='hocico'),
        C((-1, 0.2, -6), (2, 1, 1), liso(NARIZ), clave='nariz'),
        C((-3.6, -0.5, -2.6), (1, 3, 2), mejilla, clave='mejilla'),
        C((2.6, -0.5, -2.6), (1, 3, 2), mejilla, clave='mejilla'),
        C((-4, 1.5, -2.2), (1, 2, 2), mejilla, clave='mejilla_baja'),
        C((3, 1.5, -2.2), (1, 2, 2), mejilla, clave='mejilla_baja'),
        C((-1.5, -3.3, -2.5), (3, 1, 3), pelo, clave='frente'),
    ], hijos=[
        P('right_ear', (-2.2, -2.5, -1.5), (0, 0, -15), cajas=[C((-1, -2, -0.5), (2, 2, 1), oreja, clave='oreja'),
                                                              C((-0.5, -1.5, -1), (1, 1, 1), liso(aclarar(GRIS_CL, 0.1)), clave='oreja_int')]),
        P('left_ear', (2.2, -2.5, -1.5), (0, 0, 15), cajas=[C((-1, -2, -0.5), (2, 2, 1), oreja, clave='oreja'),
                                                            C((-0.5, -1.5, -1), (1, 1, 1), liso(aclarar(GRIS_CL, 0.1)), clave='oreja_int')]),
    ])

    def brazo_(n, x, z):
        return P(n, (x, 18, z), cajas=[C((-1, 0, -1), (2, 3, 2), brazo, clave='brazo'),
                                       C((-1, 3, -1.5), (2, 2, 2), mano, clave='mano'),
                                       C((-1, 5, -2.5), (2, 1, 1), liso(NEGRO), clave='dedos')])

    def pierna(n, x, z):
        return P(n, (x, 18, z), cajas=[C((-1.5, 0, -1.5), (3, 3, 3), pelo, clave='muslo'),
                                       C((-1, 3, -0.5), (2, 1, 2), mano, clave='cana'),
                                       C((-1, 4, -3), (2, 2, 4), mano, clave='pie'),
                                       C((-1, 5, -4), (2, 1, 1), liso(NEGRO), clave='dedos')])
    return P('root', hijos=[cuerpo, cab, brazo_('right_front_leg', -2, -3.5), brazo_('left_front_leg', 2, -3.5),
                            pierna('right_hind_leg', -2.4, 3.5), pierna('left_hind_leg', 2.4, 3.5)])
