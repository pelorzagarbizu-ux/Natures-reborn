"""Marmota (Marmota marmota): roedor rechoncho de montaña, pelo espeso pardo grisáceo con el lomo más oscuro y canoso,
cabeza redonda con el hocico y las mejillas claros, dientes incisivos anaranjados, orejas pequeñas y redondas, patas cortas
con uñas oscuras y cola corta y tupida más oscura. Se pone de pie para vigilar y silba. Variantes: alpina, de vientre amarillo,
bobak ocre de la estepa y pardo oscuro (raro)."""
from modelo import C, P
from comun import *
from pintura import pelaje, mezcla, oscurecer, aclarar

SEMILLA = [0]
BASE = dict(FLANCO='8a6e50', LOMO='6a5440', CLARO='9a8064', VIENTRE='c4a888', HOCICO='d8ccb8', NARIZ='2a201a', OJO='0a0806', IRIS='3a2a1c',
            PATA='5a4634', UNA='2a2018', COLA='3a2e24', DIENTE='e0902a')
TIPOS = [None,
         dict(FLANCO='8a6a44', LOMO='6a4a30', CLARO='a88a58', VIENTRE='d8a840', HOCICO='e4d4a8', COLA='5a4228', PATA='6a5238', CARAOSCURA='1'),
         dict(FLANCO='b49a6a', LOMO='9a7e50', CLARO='c8b080', VIENTRE='dcc498', HOCICO='e8dcc0', COLA='8a6e44', PATA='8a7048', DIENTE='e8a038'),
         dict(FLANCO='4e3e30', LOMO='34281e', CLARO='65503e', VIENTRE='7e6650', HOCICO='9a8670', COLA='24190f', PATA='3a2c20', UNA='140e08')]


def tipo():
    g = globals()
    d = dict(BASE)
    t = TIPOS[SEMILLA[0] // 13]
    if t:
        d.update(t)
    for k, v in d.items():
        g[k] = hx(v) if k != 'CARAOSCURA' else v
    if 'CARAOSCURA' not in d:
        g['CARAOSCURA'] = '0'


def restaurar():
    globals().update({k: hx(v) for k, v in BASE.items()})
    globals()['CARAOSCURA'] = '0'


def cuerpo_l(p, cara, r):
    u, v, w, h = r
    if cara == 'arriba':
        pelaje(p, r, cara, LOMO, mezcla(LOMO, CLARO, 0.5), mechon=0.1, densidad=0.4)
        for x in range(u, u + w):
            for y in range(v, v + h):
                if p.rng.random() < 0.12:
                    p.put(x, y, aclarar(LOMO, 0.35))                 # pelo cano
    elif cara == 'abajo':
        pelaje(p, r, cara, VIENTRE, CLARO, mechon=0.06)
    else:
        pelaje(p, r, cara, FLANCO, mezcla(FLANCO, VIENTRE, 0.5), mechon=0.1, densidad=0.35)
        for x in range(u, u + w):                       # vientre más claro
            p.put(x, v + h - 1, mezcla(FLANCO, VIENTRE, 0.7))
            if p.rng.random() < 0.5:
                p.put(x, v + h - 2, mezcla(FLANCO, VIENTRE, 0.4))


def craneo(p, cara, r):
    u, v, w, h = r
    base = LOMO if cara == 'arriba' else mezcla(LOMO, FLANCO, 0.45)
    pelaje(p, r, cara, base, mezcla(base, CLARO, 0.4), mechon=0.07)
    if cara == 'frente':
        for x0, x1 in ((u, u + 1), (u + w - 1, u + w - 2)):
            p.put(x0, v + 1, oscurecer(LOMO, 0.3)); p.put(x1, v + 1, OJO)
            p.put(x1, v + 2, IRIS) if False else None
            p.put(x1, v + 2, mezcla(IRIS, HOCICO, 0.2))
        p.put(u + w // 2, v, mezcla(LOMO, FLANCO, 0.5))
    elif cara in ('lado_a', 'lado_b'):
        xf = u + w - 1 if cara == 'lado_a' else u
        d = -1 if cara == 'lado_a' else 1
        p.put(xf + d * 2, v + 1, OJO); p.put(xf + d, v + 1, mezcla(OJO, IRIS, 0.5))
        p.put(xf + d * 2, v + 2, mezcla(IRIS, HOCICO, 0.2))
        p.put(xf + d, v, mezcla(HOCICO, FLANCO, 0.3))


def hocico(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, HOCICO, mezcla(HOCICO, FLANCO, 0.4), mechon=0.05)
    if cara == 'frente':
        for x in range(u + 1, u + w - 1):
            p.put(x, v, NARIZ)
        p.put(u + w // 2, v + 1, oscurecer(HOCICO, 0.4))                      # partidura del labio
        p.put(u + w // 2, v + h - 1, DIENTE); p.put(u + w // 2 - 1, v + h - 1, DIENTE)  # incisivos naranjas
    if cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):
            p.put(x, v, oscurecer(HOCICO, 0.15))


def mejilla(p, cara, r):
    pelaje(p, r, cara, HOCICO, mezcla(HOCICO, FLANCO, 0.5), mechon=0.08)


def oreja(p, cara, r):
    pelaje(p, r, cara, mezcla(LOMO, FLANCO, 0.4), LOMO, mechon=0.05)


def pata(p, cara, r):
    pelaje(p, r, cara, PATA, mezcla(PATA, FLANCO, 0.4), mechon=0.08)


def una(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, UNA)


def cola(parte):
    def f(p, cara, r):
        pelaje(p, r, cara, COLA if parte == 'punta' else mezcla(COLA, FLANCO, 0.25), COLA, mechon=0.12, densidad=0.45)
    return f


def modelo():
    tipo()
    cuerpo = P('body', (0, 18, 0), cajas=[
        C((-3.5, -3.5, -6), (7, 7, 5), cuerpo_l, clave='pecho'),
        C((-3.5, -3.5, -1), (7, 7, 5), cuerpo_l, clave='lomo'),
        C((-3, -3, 4), (6, 6, 3), cuerpo_l, clave='grupa'),
        C((-3, 3, -5), (6, 1, 11), cuerpo_l, clave='panza'),
    ], hijos=[
        P('tail', (0, -1.5, 7), (30, 0, 0), cajas=[
            C((-1.5, 0, -1.5), (3, 3, 3), cola('base'), clave='cola1'),
            C((-1.5, 2.5, -1.5), (3, 3, 3), cola('punta'), clave='cola2'),
        ]),
    ])
    cabeza = P('head', (0, 16.5, -6.5), cajas=[
        C((-3, -3, -4), (6, 5, 4), craneo, clave='craneo'),
        C((-1.5, -0.5, -6), (3, 3, 2), hocico, clave='hocico'),
        C((-3.5, -1, -3.5), (1, 3, 3), mejilla, clave='mejilla'), C((2.5, -1, -3.5), (1, 3, 3), mejilla, clave='mejilla'),
        C((-2.5, -2.5, -0.5), (5, 5, 3), mejilla, clave='nuca'),
        C((-3, -3.5, -1.5), (2, 1, 1), oreja, clave='oreja'), C((1, -3.5, -1.5), (2, 1, 1), oreja, clave='oreja'),
    ])
    pt = lambda n, x, z: P(n, (x, 20.5, z), cajas=[
        C((-1.5, -1.5, -1.5), (3, 3, 3), pata, clave='pata'),
        C((-1.5, 1.5, -2), (3, 1, 3), pata, clave='mano'),
        C((-1.5, 2, -2.5), (1, 1, 1), una, clave='una'), C((0.5, 2, -2.5), (1, 1, 1), una, clave='una'),
    ])
    return P('root', hijos=[cuerpo, cabeza,
                            pt('right_front_leg', -2.7, -4.5), pt('left_front_leg', 2.7, -4.5),
                            pt('right_hind_leg', -2.7, 5), pt('left_hind_leg', 2.7, 5)])
