"""Morsa: mole de grasa de piel canela rosada, arrugada y con pelo ralo, cabeza pequeña con gran almohadilla de
bigotes rígidos, colmillos largos de marfil, ojos pequeños, aletas delanteras anchas y aletas traseras abiertas."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar
from pinceles2 import arrugas

PIEL = hx('b48469'); PIEL_OS = hx('8a604a'); PIEL_CL = hx('cfa085'); BIGOTE = hx('e8dcc0'); MARFIL = hx('efe5cc')
MARFIL_OS = hx('cbbb98'); OJO = hx('1a0f0a'); ALETA = hx('6e4c3c')

SEMILLA = [0]
# Aspectos: 0 del Pacífico (canela), 1 macho viejo (rosada, grande), 2 del Atlántico (parda oscura, algo menor), 3 joven ceniza (clara, pequeña)
BASE = dict(PIEL='b48469', PIEL_OS='8a604a', PIEL_CL='cfa085', BIGOTE='e8dcc0', MARFIL='efe5cc', MARFIL_OS='cbbb98', ALETA='6e4c3c')
TIPOS = [None,
         dict(PIEL='c89a86', PIEL_OS='a4705e', PIEL_CL='e4b8a2', BIGOTE='f0e4cc', MARFIL='f4ecd4', MARFIL_OS='d4c4a0', ALETA='8a5a4a'),
         dict(PIEL='8a6448', PIEL_OS='64442e', PIEL_CL='a88060', BIGOTE='d8caa8', MARFIL='e4d8b8', MARFIL_OS='bcab88', ALETA='503426'),
         dict(PIEL='a89484', PIEL_OS='80705e', PIEL_CL='c8b8a6', BIGOTE='ece4d4', MARFIL='f0eada', MARFIL_OS='d0c8b0', ALETA='6a5c50')]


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


def piel(p, cara, r):
    arrugas(p, r, cara, PIEL if cara != 'abajo' else PIEL_OS, PIEL_OS, PIEL_CL, densidad=0.45, semilla=r[0] + r[1], ruido=0.15)


def cabeza(p, cara, r):
    piel(p, cara, r)
    u, v, w, h = r
    if cara in ('lado_a', 'lado_b'):
        x = u + w - 3 if cara == 'lado_a' else u + 2
        p.put(x, v + 2, OJO)


def bigotera(p, cara, r):
    arrugas(p, r, cara, PIEL_CL, PIEL_OS, None, densidad=0.2, semilla=9, ruido=0.1)
    u, v, w, h = r
    if cara in ('frente', 'lado_a', 'lado_b'):
        for x in range(u, u + w):
            for y in range(v + 1, v + h):
                if (x + y) % 2 == 0:
                    p.put(x, y, BIGOTE)


def colmillo(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, MARFIL if (y - v) < h - 2 else MARFIL_OS)


def aleta(p, cara, r):
    arrugas(p, r, cara, ALETA, oscurecer(ALETA, 0.2), None, densidad=0.3, semilla=r[0], ruido=0.1)


def modelo():
    tipo()
    cuerpo = P('body', (0, 15, 0), cajas=[
        C((-6, -6, -8), (12, 12, 13), piel),
        C((-5, -7, -6), (10, 1, 9), piel, clave='lomo'),
        C((-6.5, -2, -7), (13, 2, 11), piel, clave='rollo'),
        C((-5, -6, -9.5), (10, 11, 2), piel, clave='papada'),
    ], hijos=[
        P('rear', (0, 1, 5), cajas=[C((-4.5, -4, 0), (9, 8, 6), piel)], hijos=[
            P('right_hind_flipper', (-2, 3, 6), (0, 25, 0), cajas=[C((-2, 0, 0), (3, 1, 5), aleta, clave='aleta_t')]),
            P('left_hind_flipper', (2, 3, 6), (0, -25, 0), cajas=[C((-1, 0, 0), (3, 1, 5), aleta, clave='aleta_t')]),
        ]),
    ])
    cab = P('head', (0, 11, -9), cajas=[
        C((-4.5, -4, -6), (9, 8, 7), cabeza),
        C((-4, 0, -9), (8, 5, 3), bigotera),
        C((-2, -1.5, -9.6), (4, 1, 1), cabeza, clave='nariz'),
        C((-5, -2, -3), (10, 7, 4), cabeza, clave='nuca'),
    ], hijos=[
        P('right_tusk', (-2, 4.5, -8), (-10, 0, 0), cajas=[C((-0.5, 0, -0.5), (1, 8, 1), colmillo, clave='colmillo')]),
        P('left_tusk', (2, 4.5, -8), (-10, 0, 0), cajas=[C((-0.5, 0, -0.5), (1, 8, 1), colmillo, clave='colmillo')]),
    ])
    aleta_d = lambda n, x, sgn: P(n, (x, 17, -5), (0, 0, 20 * sgn), cajas=[C((-1.5, 0, -2), (3, 7, 5), aleta, clave='aleta_d')])
    return P('root', hijos=[cuerpo, cab, aleta_d('right_front_leg', -5.5, 1), aleta_d('left_front_leg', 5.5, -1)])
