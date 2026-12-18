"""Tortuga gigante: caparazón en cúpula de escudos con reborde marginal, cuello largo y arrugado, cabeza de pico córneo,
patas de elefante con grandes escamas y uñas romas."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar
from pinceles2 import placas, arrugas

CAP = hx('5f4f36'); CAP_L = hx('3a3022'); CAP_CL = hx('7d6a4a'); PIEL = hx('7b7464'); PIEL_OS = hx('5a5446')
UNA = hx('d8d0b8'); OJO = hx('101010'); PICO = hx('a89a6a'); BARRIGA = hx('b0a070'); ESTRELLA = None

SEMILLA = [0]
# Aspectos: 0 de Galápagos (pardo), 1 de Aldabra (gris oscuro), 2 sulcata (arena y pálida), 3 estrellada de la India (negra con estrellas amarillas)
BASE = dict(CAP=CAP, CAP_L=CAP_L, CAP_CL=CAP_CL, PIEL=PIEL, PIEL_OS=PIEL_OS, UNA=UNA, PICO=PICO, BARRIGA=BARRIGA, ESTRELLA=None)
TIPOS = [None,
         dict(CAP='4a4a48', CAP_L='2a2a2a', CAP_CL='666662', PIEL='5a5850', PIEL_OS='3e3c36', BARRIGA='8a8470'),
         dict(CAP='b89a5a', CAP_L='7a6232', CAP_CL='d4b87a', PIEL='b09c74', PIEL_OS='8a7650', PICO='c8b484', BARRIGA='d8c890'),
         dict(CAP='2a2418', CAP_L='14100a', CAP_CL='3e3626', PIEL='8a7a56', PIEL_OS='605238', ESTRELLA='e8c838', BARRIGA='a89868')]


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


def caparazon(p, cara, r):
    u, v, w, h = r
    if cara == 'abajo':
        placas(p, r, cara, BARRIGA, oscurecer(BARRIGA, 0.2), None, tam=3, semilla=u)
        return
    placas(p, r, cara, CAP, CAP_L, CAP_CL, tam=4, semilla=u + v)
    if ESTRELLA:   # rayas amarillas que salen del centro de cada escudo
        for x in range(u, u + w):
            for y in range(v, v + h):
                if (x - u + y - v) % 4 == 0 and (x + y) % 2 == 0:
                    p.put(x, y, ESTRELLA)
    if cara in ('lado_a', 'lado_b') and h >= 2:
        for x in range(u, u + w):
            p.put(x, v + h - 1, oscurecer(CAP, 0.35))


def reborde(p, cara, r):
    u, v, w, h = r
    if cara == 'abajo':
        p.liso(r, cara, BARRIGA)
        return
    p.liso(r, cara, CAP_L)
    for x in range(u, u + w, 2):       # escudos marginales en sierra
        p.put(x, v, CAP_CL)
        if h > 1:
            p.put(x, v + 1, CAP)


def piel(p, cara, r):
    u, v, w, h = r
    placas(p, r, cara, PIEL, PIEL_OS, aclarar(PIEL, 0.06), tam=2, semilla=u)
    if cara in ('lado_a', 'lado_b', 'arriba'):
        arrugas(p, r, cara, PIEL, PIEL_OS, None, densidad=0.3, semilla=u + 3)


def pata(p, cara, r):
    u, v, w, h = r
    placas(p, r, cara, PIEL, PIEL_OS, aclarar(PIEL, 0.05), tam=2, semilla=u + v)
    if cara == 'frente':
        for x in range(u, u + w):
            p.put(x, v + h - 1, UNA if (x - u) % 2 == 0 else PIEL_OS)   # uñas romas
        for x in range(u, u + w, 2):
            p.put(x, v + 1, oscurecer(PIEL, 0.3))                          # escama grande


def pico(p, cara, r):
    u, v, w, h = r
    p.liso(r, cara, PICO)
    if cara == 'frente':
        p.put(u, v, oscurecer(PICO, 0.5)); p.put(u + w - 1, v, oscurecer(PICO, 0.5))   # narinas
    if cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, oscurecer(PICO, 0.25))


def modelo():
    tipo()
    concha = P('shell', (0, 17, 0), cajas=[
        C((-6, -5, -7), (12, 4, 14), caparazon),
        C((-5, -8, -6), (10, 3, 12), caparazon),
        C((-3, -9, -4), (6, 1, 8), caparazon),
        C((-7, -1, -8), (14, 2, 16), reborde, clave='reborde'),
        C((-5.5, 1, -6.5), (11, 1, 13), liso(BARRIGA), clave='peto'),
        C((-3, -3, -8.5), (6, 3, 1), reborde, clave='cuello_c'),   # borde delantero sobre el cuello
    ])
    cabeza = P('neck', (0, 16.5, -6.5), (-25, 0, 0), cajas=[C((-1.5, -1.5, -5), (3, 3, 5), piel)], hijos=[
        P('head', (0, 0, -5), (25, 0, 0), cajas=[
            C((-2, -2.5, -4), (4, 3, 4), piel, detalle=ojos_lado(OJO, desde_frente=1, fila=1)),
            C((-1, -1.5, -5), (2, 2, 1), pico, clave='pico'),
            C((-2, -3, -3), (4, 1, 2), piel, clave='frente'),
        ], hijos=[P('jaw', (0, 1, -1), cajas=[C((-1.5, 0, -3), (3, 1, 3), pico, clave='mandibula')])]),
    ])
    p = lambda n, x, z: P(n, (x, 18.5, z), cajas=[C((-1.5, 0, -1.5), (3, 5.5, 3), pata, clave='pata'), C((-2, 3.5, -2), (4, 2, 4), pata, clave='pie')])
    return P('root', hijos=[
        concha, cabeza,
        p('right_front_leg', -4, -4.5), p('left_front_leg', 4, -4.5),
        p('right_hind_leg', -4, 4.5), p('left_hind_leg', 4, 4.5),
        P('tail', (0, 17, 7), (30, 0, 0), cajas=[C((-1, 0, 0), (2, 1, 3), piel)]),
    ])
