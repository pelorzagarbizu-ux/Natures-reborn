"""Avestruz (macho): plumaje negro esponjoso, alas y cola con plumas blancas, cuello largo casi desnudo gris rosado
con plumón ralo, cabeza pequeña con ojos enormes y pestañas, pico ancho y plano, muslos desnudos y patas largas
rosadas con escamas y dos dedos (uno enorme con uña). La hembra (textura _1) es parda grisácea."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar
from pinceles2 import plumon

NEGRO = hx('1a1818'); NEGRO_CL = hx('2e2a2a'); BLANCO = hx('f2efe8'); BLANCO_OS = hx('d4cfc4')
PIEL = hx('d8a8a0'); PIEL_OS = hx('b88a82'); PIEL_CL = hx('e8c0b8'); CUELLO = hx('b8a8a4'); OJO = hx('1a1008')
PICO = hx('d8b890'); UNA = hx('3a3028')

SEMILLA = [0]
# Aspectos: 0 macho común, 1 hembra (parda), 2 somalí (cuello y muslos gris azulado), 3 masái (cuello y muslos rojo vivo)
BASE = dict(CUELLO=CUELLO, PIEL=PIEL, PIEL_OS=PIEL_OS, PIEL_CL=PIEL_CL)
TIPOS = [None, None,
         dict(CUELLO='9aaebe', PIEL='a4b6c6', PIEL_OS='7e92a6', PIEL_CL='bccad6'),
         dict(CUELLO='e0786a', PIEL='e4806e', PIEL_OS='bc5848', PIEL_CL='f0a090')]


def tipo():
    t = TIPOS[SEMILLA[0] // 13]
    if t:
        g = globals()
        for k, v in t.items():
            g[k] = hx(v)


def restaurar():
    globals().update(BASE)


HEMBRA = {'NEGRO': hx('7a6a5a'), 'NEGRO_CL': hx('8e7e6c'), 'BLANCO': hx('bfb2a0'), 'BLANCO_OS': hx('a89a88'),
          'PIEL': hx('b8a898'), 'PIEL_OS': hx('9a8a7a'), 'PIEL_CL': hx('ccbcac')}


def cuerpo_p(p, cara, r):
    plumon(p, r, cara, NEGRO, hx('0e0c0c'), NEGRO_CL)


def ala(p, cara, r):
    u, v, w, h = r
    plumon(p, r, cara, NEGRO, hx('0e0c0c'), NEGRO_CL)
    if cara in ('lado_a', 'lado_b', 'abajo', 'detras'):
        for x in range(u, u + w):
            for y in range(v + h // 2, v + h):
                p.put(x, y, BLANCO if p.rng.random() > 0.15 else BLANCO_OS)


def cola(p, cara, r):
    plumon(p, r, cara, BLANCO, BLANCO_OS, aclarar(BLANCO, 0.05))


def plumero(p, cara, r):
    """Plumas blancas que cuelgan del borde de las alas (plano recortado)."""
    u, v, w, h = r
    for x in range(u, u + w):
        largo = h if (x - u) % 2 == 0 else max(1, h - 1 - p.rng.randrange(2))
        for y in range(v, v + h):
            p.put(x, y, (BLANCO if p.rng.random() > 0.2 else BLANCO_OS) if y - v < largo else TRANSP)


def cuello_p(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            c = CUELLO if p.rng.random() > 0.25 else mezcla(CUELLO, PIEL, 0.5)
            if p.rng.random() < 0.04:
                c = NEGRO_CL           # plumón ralo
            p.put(x, y, c)
    if cara in ('lado_a', 'lado_b', 'frente', 'detras'):
        for x in range(u, u + w):      # collar de plumas negras en la base
            p.put(x, v + h - 1, NEGRO)
            if p.rng.random() < 0.6:
                p.put(x, v + h - 2, NEGRO)


def cabeza_p(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, CUELLO)
    if cara in ('lado_a', 'lado_b'):
        x = u + w - 2 if cara == 'lado_a' else u + 1
        p.put(x, v + 1, OJO); p.put(x + (1 if cara == 'lado_a' else -1), v + 1, OJO)
        p.put(x, v, NEGRO_CL)          # pestañas
    elif cara == 'arriba':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, mezcla(CUELLO, NEGRO_CL, 0.4) if p.rng.random() < 0.5 else CUELLO)


def pico(p, cara, r):
    p.liso(r, cara, PICO)
    u, v, w, h = r
    if cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, oscurecer(PICO, 0.25))


def muslo(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, PIEL if p.rng.random() > 0.15 else PIEL_CL)


def pata(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            c = PIEL
            if cara == 'frente' and (y - v) % 2 == 0:
                c = PIEL_OS            # escamas delanteras
            p.put(x, y, c)


def dedo(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, PIEL_OS)
    if cara == 'frente':
        for x in range(u, u + w):
            p.put(x, v + h - 1, UNA)


def plumaje_suelto(p, cara, r):
    """Plumas negras sueltas que cuelgan del vientre y los costados (plano con flecos)."""
    u, v, w, h = r
    for x in range(u, u + w):
        largo = p.rng.randrange(max(1, h - 2), h + 1)
        for y in range(v, v + h):
            p.put(x, y, (NEGRO if p.rng.random() > 0.25 else NEGRO_CL) if y - v < largo else TRANSP)


def rodilla(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, PIEL_OS if p.rng.random() > 0.3 else PIEL)


def escamas_pata(p, cara, r):
    """Tarso: escamas grandes por delante (rojizas en el macho) y piel lisa detrás."""
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            c = PIEL
            if cara == 'frente':
                c = mezcla(PIEL, hx('c86a5a'), 0.5) if (y - v) % 2 == 0 else oscurecer(PIEL, 0.15)
            elif cara in ('lado_a', 'lado_b') and (y - v) % 3 == 0:
                c = PIEL_OS
            p.put(x, y, c)


def dedo_grande(p, cara, r):
    dedo(p, cara, r)
    u, v, w, h = r
    if cara == 'arriba':
        for x in range(u, u + w):
            for y in range(v, v + h, 2):
                p.put(x, y, oscurecer(PIEL_OS, 0.15))


def una(p, cara, r):
    p.liso(r, cara, UNA)


def ojo_grande(p, cara, r):
    cabeza_p(p, cara, r)
    u, v, w, h = r
    if cara in ('lado_a', 'lado_b'):
        x = u + w - 3 if cara == 'lado_a' else u + 1
        for dx in range(2):
            p.put(x + dx, v + 1, OJO)
            p.put(x + dx, v, NEGRO)                 # pestañas largas
        p.put(x + (0 if cara == 'lado_a' else 1), v + 1, hx('6a4a2a'))   # iris pardo
        p.put(x + (1 if cara == 'lado_a' else 0), v + 2, CUELLO)


def pico_p(p, cara, r):
    pico(p, cara, r)
    u, v, w, h = r
    if cara == 'arriba':
        p.put(u, v + h - 2, oscurecer(PICO, 0.4)); p.put(u + w - 1, v + h - 2, oscurecer(PICO, 0.4))   # orificios nasales


def modelo():
    tipo()
    cuerpo = P('body', (0, 7, 0), (-6, 0, 0), cajas=[
        C((-4, -4, -5), (8, 8, 10), cuerpo_p),
        C((-3.5, -3, -7), (7, 6, 3), cuerpo_p, clave='pecho'),           # pecho redondeado
        C((-3.5, -3.5, 5), (7, 6, 3), cuerpo_p, clave='rabadilla'),
        C((-3.5, -5, -4), (7, 1, 9), cuerpo_p, clave='lomo'),            # lomo abombado
        C((-2, 4, -6), (4, 1, 3), lambda p, c, r: p.liso(r, c, mezcla(PIEL, CUELLO, 0.5)), clave='callo'),  # callo del pecho
    ], hijos=[
        P('right_wing', (-4, -3, -4), (0, 0, 10), cajas=[C((-1, 0, 0), (1, 5, 9), ala, clave='ala'),
                                                            C((-1, 5, 0), (0, 4, 10), plumero, clave='plumero')]),
        P('left_wing', (4, -3, -4), (0, 0, -10), cajas=[C((0, 0, 0), (1, 5, 9), ala, clave='ala'),
                                                          C((1, 5, 0), (0, 4, 10), plumero, clave='plumero')]),
        P('tail', (0, -2.5, 7), (-35, 0, 0), cajas=[C((-3, -2, 0), (6, 4, 3), cola),
                                                    C((-3.5, -3, 2), (7, 5, 0), plumero, clave='penacho')]),
        P('belly_fluff', (0, 4, -3), cajas=[C((-4, 0, 0), (8, 3, 0), plumaje_suelto, clave='fleco'),
                                           C((-4, 0, 6), (8, 3, 0), plumaje_suelto, clave='fleco')]),
    ])
    cabeza = P('neck', (0, 3.5, -6.5), (14, 0, 0), cajas=[
        C((-1.5, -4, -1.5), (3, 4, 3), cuerpo_p, clave='base_cuello'),
        C((-1, -15, -1), (2, 11, 2), cuello_p),
    ], hijos=[
        P('head', (0, -15, 0), (-14, 0, 0), cajas=[
            C((-1.5, -2.5, -2.5), (3, 3, 4), ojo_grande),
        ], hijos=[
            P('beak', (0, -0.5, -2.5), cajas=[C((-1.5, -0.5, -2.5), (3, 1, 3), pico_p)]),
        ]),
    ])
    pierna = lambda n, x: P(n, (x, 10, 1), cajas=[
        C((-2, -1, -2), (4, 6, 4), muslo, clave='muslo'),                # muslo potente
        C((-1, 5, -1), (2, 2, 2), rodilla, clave='rodilla'),
        C((-0.5, 7, -0.5), (1, 6, 1), escamas_pata, clave='pata'),
        C((-1, 13, -3.5), (2, 1, 4), dedo_grande, clave='dedo'),
        C((-1, 13, -4.5), (1, 1, 1), una, clave='una'),
        C((1, 13, -2.5), (1, 1, 2), dedo, clave='dedo_chico'),
    ])
    return P('root', hijos=[cuerpo, cabeza, pierna('right_leg', -2.2), pierna('left_leg', 2.2)])
