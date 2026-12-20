"""Caracal: lince del desierto, pequeño y esbelto, pelaje rojizo arena liso, vientre y mentón blancos, orejas largas negras por
detrás con un penacho negro larguísimo, marcas negras sobre los ojos y a los lados del hocico, patas largas y cola corta.
Variantes: arena rojizo, dorado claro, rojizo oscuro y negro (raro)."""
from modelo import C, P
from comun import *
from pintura import pelaje, mezcla, oscurecer, aclarar

SEMILLA = [0]
BASE = dict(LEON='b87a4a', LEON_OS='9a5e34', LEON_CL='d09a68', BLANCO='f0e6d8', NEGRO='1a1412', NARIZ='b06a5a', OJO='c8a830', PUNTA='1a1412')
TIPOS = [None,
         dict(LEON='d0a46c', LEON_OS='b4864c', LEON_CL='e4c490', BLANCO='f6eedc', OJO='d0b030'),
         dict(LEON='9c5a34', LEON_OS='7c4020', LEON_CL='b87848', BLANCO='e8dccc', NARIZ='a05850'),
         dict(LEON='2c2622', LEON_OS='1c1816', LEON_CL='3e3632', BLANCO='4a423c', NEGRO='0c0a09', NARIZ='5a4040', OJO='e0b830', PUNTA='0c0a09')]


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


def cuerpo_l(p, cara, r):
    u, v, w, h = r
    if cara == 'arriba':
        pelaje(p, r, cara, LEON_OS, LEON, mechon=0.06, densidad=0.25)
    elif cara == 'abajo':
        pelaje(p, r, cara, BLANCO, BLANCO, mechon=0.04)
    else:
        pelaje(p, r, cara, LEON, mezcla(LEON, LEON_CL, 0.5), mechon=0.06, densidad=0.25)
        for x in range(u, u + w):                       # el vientre blanquea
            p.put(x, v + h - 1, mezcla(LEON_CL, BLANCO, 0.6))
            if p.rng.random() < 0.4:
                p.put(x, v + h - 2, mezcla(LEON_CL, BLANCO, 0.3))


def pecho_l(p, cara, r):
    pelaje(p, r, cara, mezcla(BLANCO, LEON_CL, 0.3), BLANCO, mechon=0.05)


def cuello_l(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, LEON if cara != 'abajo' else BLANCO, LEON_CL, mechon=0.06)
    if cara in ('lado_a', 'lado_b', 'frente'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, BLANCO); p.put(x, v + h - 2, mezcla(LEON_CL, BLANCO, 0.5))


def craneo(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, LEON, LEON_CL, mechon=0.05)
    if cara == 'frente':
        for x0, x1 in ((u, u + 1), (u + w - 1, u + w - 2)):       # ojo grande: borde oscuro por fuera, iris y pupila hacia dentro
            p.put(x0, v + 2, NEGRO); p.put(x1, v + 2, OJO)
            p.put(x0, v + 1, LEON_OS); p.put(x1, v + 1, BLANCO)      # ceja
            p.put(x1, v + 3, NEGRO)                                 # lagrimal
        p.put(u + 2, v + 1, NEGRO)                                    # marca entre los ojos
        p.put(u + w // 2, v, LEON_OS); p.put(u + w // 2 - 1, v, LEON_OS)
    elif cara in ('lado_a', 'lado_b'):
        d = 1 if cara == 'lado_a' else -1
        xf = u + w - 1 if cara == 'lado_a' else u                 # borde de delante de la cara lateral
        p.put(xf - d, v + 2, OJO); p.put(xf - 2 * d, v + 2, OJO)
        p.put(xf, v + 2, NEGRO); p.put(xf - d, v + 1, BLANCO); p.put(xf - d, v + 3, NEGRO)
        for x in range(u, u + w):
            p.put(x, v + h - 1, BLANCO)


def hocico(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, BLANCO, BLANCO, mechon=0.03)
    if cara == 'frente':
        p.put(u + w // 2, v, NARIZ); p.put(u + w // 2 - 1, v, NARIZ) if w > 2 else None
        for x in (u, u + w - 1):
            p.put(x, v + 1, NEGRO)
    if cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):
            p.put(x, v, NEGRO if (x - u) % 2 == 0 else LEON_OS)     # bigotes negros
    if cara == 'arriba':
        for y in range(v, v + h):
            p.put(u + w // 2, y, LEON_CL)


def mejilla(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, mezcla(LEON_CL, BLANCO, 0.5), BLANCO, mechon=0.08)
    if cara == 'frente':
        p.put(u, v, NEGRO)


def mandibula(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, BLANCO, BLANCO, mechon=0.02)
    if cara == 'arriba':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, NARIZ)


def oreja(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, LEON, LEON_OS)
    if cara == 'detras':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, NEGRO)
        p.put(u + w // 2, v + h - 1, mezcla(NEGRO, BLANCO, 0.4))
    elif cara == 'frente':
        for x in range(u, u + w):
            for y in range(v + 1, v + h):
                p.put(x, y, BLANCO if x != u else LEON_OS)
    elif cara == 'arriba':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, NEGRO)


def muslo(p, cara, r):
    pelaje(p, r, cara, LEON, mezcla(LEON, LEON_CL, 0.4), mechon=0.06, densidad=0.25)


def pata(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, mezcla(LEON, LEON_CL, 0.5), LEON_CL, mechon=0.05)
    if cara == 'frente':
        for y in range(v, v + h - 1):
            if p.rng.random() < 0.5:
                p.put(u + w // 2, y, oscurecer(LEON, 0.15))


def zarpa(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, LEON_CL, mezcla(BLANCO, LEON, 0.5), mechon=0.1, densidad=0.4)
    if cara == 'frente':
        for x in range(u, u + w, 2):
            p.put(x, v + h - 1, oscurecer(LEON, 0.35))             # dedos
    elif cara == 'abajo':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, mezcla(NARIZ, NEGRO, 0.5))


def cola(parte):
    def f(p, cara, r):
        if parte == 'punta':
            pelaje(p, r, cara, PUNTA, oscurecer(PUNTA, 0.1), mechon=0.06, densidad=0.4)
        else:
            pelaje(p, r, cara, LEON if parte == 'base' else mezcla(LEON, LEON_OS, 0.4), mezcla(LEON, LEON_CL, 0.5), mechon=0.08, densidad=0.4)
            if cara == 'abajo':
                pelaje(p, r, cara, mezcla(LEON_CL, BLANCO, 0.5), LEON_CL, mechon=0.06)
    return f


def modelo():
    tipo()
    cuerpo = P('body', (0, 12.5, 0), cajas=[
        C((-2.5, -3, -7), (5, 6, 6), cuerpo_l, clave='pecho'),
        C((-2, -2.8, -1), (4, 5, 5), cuerpo_l, clave='cintura'),
        C((-2.5, -3, 4), (5, 6, 4), cuerpo_l, clave='grupa'),
        C((-1.5, 2.5, -7.5), (3, 2, 4), pecho_l, clave='pechera'),
        C((-2, -3.4, -9), (4, 5, 3), cuello_l, clave='cuello'),
        C((-3, -1, 3.5), (1, 5, 5), muslo, clave='anca'), C((2, -1, 3.5), (1, 5, 5), muslo, clave='anca'),
    ], hijos=[
        P('tail', (0, -1.5, 8), (28, 0, 0), cajas=[C((-1, 0, -1), (2, 5, 2), cola('base'), clave='cola1')], hijos=[
            P('tail_tip', (0, 4.5, 0), (25, 0, 0), cajas=[C((-1, 0, -1), (2, 3, 2), cola('punta'), clave='cola2')])]),
    ])
    cabeza = P('head', (0, 10, -9), cajas=[
        C((-2.5, -2.5, -4), (5, 4, 4), craneo, clave='craneo'),
        C((-3, -1, -3), (1, 3, 3), mejilla, clave='mejilla'), C((2, -1, -3), (1, 3, 3), mejilla, clave='mejilla'),
        C((-1.5, -0.5, -6), (3, 2, 2), hocico, clave='hocico'),
        C((-1, -0.8, -6.3), (2, 1, 1), color(NARIZ), clave='trufa'),
        C((-1.5, -2, -0.5), (3, 4, 3), cuello_l, clave='nuca'),
    ], hijos=[
        P('jaw', (0, 1.5, -3), cajas=[C((-1.5, 0, -3), (3, 1, 3), mandibula, clave='mandibula')]),
        P('right_ear', (-2, -2.5, -1.5), (0, 0, -10), cajas=[C((-1, -5, -0.5), (2, 5, 1), oreja, clave='oreja'),
                                                           C((-0.5, -8, -0.5), (1, 3, 1), color(NEGRO), clave='penacho')]),
        P('left_ear', (2, -2.5, -1.5), (0, 0, 10), cajas=[C((-1, -5, -0.5), (2, 5, 1), oreja, clave='oreja'),
                                                         C((-0.5, -8, -0.5), (1, 3, 1), color(NEGRO), clave='penacho')]),
    ])
    pt = lambda n, x, z, g: P(n, (x, 15, z), cajas=[
        C((-1.5, -1.5, -1.5), (3, 5, 3), muslo, clave='muslo' + g),
        C((-1, 3, -1), (2, 5, 2), pata, clave='pata'),
        C((-1.5, 8, -2), (3, 1, 3), zarpa, clave='zarpa'),
    ])
    return P('root', hijos=[
        cuerpo, cabeza,
        pt('right_front_leg', -1.9, -5.5, 'd'), pt('left_front_leg', 1.9, -5.5, 'd'),
        pt('right_hind_leg', -2.0, 5.5, 't'), pt('left_hind_leg', 2.0, 5.5, 't'),
    ])
