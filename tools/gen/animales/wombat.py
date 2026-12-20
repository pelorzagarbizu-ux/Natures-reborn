"""Wombat (Vombatus ursinus): marsupial cavador con forma de barril, pelo áspero pardo grisáceo, cabeza ancha y aplanada,
nariz grande desnuda, ojos diminutos, orejas pequeñas redondeadas, patas cortísimas con grandes uñas y sin cola visible.
Variantes: pardo común, gris claro (de nariz peluda), pardo oscuro y albino (raro)."""
from modelo import C, P
from comun import *
from pintura import pelaje, mezcla, oscurecer, aclarar

SEMILLA = [0]
BASE = dict(PELO='7a6a58', LOMO='5e5042', CLARO='978672', VIENTRE='a08f7a', HOCICO='6a5e50', NARIZ='2a2422', OJO='0c0a08', UNA='c8bca8', OREJA='5a4c40')
TIPOS = [None,
         dict(PELO='8e8a82', LOMO='6e6a64', CLARO='aaa69c', VIENTRE='b8b4aa', HOCICO='8a867c', NARIZ='4a4440', OREJA='6a665e'),
         dict(PELO='4e4036', LOMO='362c24', CLARO='6a5a4a', VIENTRE='5e5044', HOCICO='4a4036', NARIZ='1a1614', OREJA='3a3028'),
         dict(PELO='d8cdb8', LOMO='c8bca6', CLARO='e6dcc8', VIENTRE='eee6d6', HOCICO='e0d2c0', NARIZ='d09a98', OJO='7a1c24', UNA='f0e8d8', OREJA='e8bcb0')]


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


def tonel(p, cara, r):
    u, v, w, h = r
    if cara == 'arriba':
        pelaje(p, r, cara, LOMO, PELO, mechon=0.12, densidad=0.4)
    elif cara == 'abajo':
        pelaje(p, r, cara, VIENTRE, CLARO, mechon=0.06)
    else:
        pelaje(p, r, cara, PELO, mezcla(PELO, CLARO, 0.5), mechon=0.08, densidad=0.25)
        for x in range(u, u + w):                       # pelo áspero: motas oscuras y claras sueltas
            for y in range(v, v + h):
                q = p.rng.random()
                if q < 0.025:
                    p.put(x, y, oscurecer(PELO, 0.25))
                elif q > 0.985:
                    p.put(x, y, aclarar(PELO, 0.2))


def cabeza_l(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, PELO if cara != 'arriba' else LOMO, CLARO, mechon=0.1, densidad=0.35)
    if cara == 'frente':
        for x0 in (u + 1, u + w - 2):                   # ojos pequeños y separados, con ceja oscura
            p.put(x0, v + 2, OJO); p.put(x0, v + 1, oscurecer(PELO, 0.3))
        p.put(u + 1, v + 2, OJO); p.put(u + w - 2, v + 2, OJO)
    elif cara in ('lado_a', 'lado_b'):
        xf = u + w - 1 if cara == 'lado_a' else u
        d = -1 if cara == 'lado_a' else 1
        p.put(xf + d * 2, v + 2, OJO); p.put(xf + d * 2, v + 1, oscurecer(PELO, 0.3))
        p.put(xf + d * 1, v + 2, mezcla(OJO, PELO, 0.4))


def hocico(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, HOCICO, PELO, mechon=0.05)
    if cara == 'frente':
        for x in range(u, u + w):
            for y in range(v, v + h - 1):
                p.put(x, y, NARIZ)                      # nariz desnuda grande
        for x in range(u, u + w):
            p.put(x, v + h - 1, mezcla(HOCICO, CLARO, 0.5))
        p.put(u + 1, v + 1, mezcla(NARIZ, hx('ffffff'), 0.2)); p.put(u + w - 2, v + 1, mezcla(NARIZ, hx('ffffff'), 0.2))
    if cara == 'arriba':
        for x in range(u, u + w):
            p.put(x, v, NARIZ)


def mejilla(p, cara, r):
    pelaje(p, r, cara, mezcla(PELO, CLARO, 0.3), CLARO, mechon=0.1)


def oreja(p, cara, r):
    pelaje(p, r, cara, OREJA, PELO, mechon=0.05)


def pata(p, cara, r):
    pelaje(p, r, cara, mezcla(PELO, LOMO, 0.5), LOMO, mechon=0.1)


def mano(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, mezcla(LOMO, PELO, 0.5), LOMO, mechon=0.05)


def una(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, UNA if (x + y) % 2 == 0 else mezcla(UNA, LOMO, 0.35))


def modelo():
    tipo()
    cuerpo = P('body', (0, 16.5, 0), cajas=[
        C((-4, -4, -6), (8, 8, 6), tonel, clave='pecho'),
        C((-4.5, -4.5, -1), (9, 9, 6), tonel, clave='barriga'),
        C((-4, -4, 4), (8, 8, 4), tonel, clave='grupa'),
        C((-3.5, 4, -5), (7, 1, 12), tonel, clave='panza'),
    ])
    cabeza = P('head', (0, 15, -7), cajas=[
        C((-3.5, -3, -5), (7, 6, 5), cabeza_l, clave='craneo'),
        C((-2, -0.5, -8), (4, 3, 3), hocico, clave='hocico'),
        C((-4, -1, -4), (1, 3, 3), mejilla, clave='mejilla'), C((3, -1, -4), (1, 3, 3), mejilla, clave='mejilla'),
        C((-3, -2.5, -0.5), (6, 5, 4), mejilla, clave='nuca'),
    ], hijos=[
        P('right_ear', (-2.6, -3, -1.5), (0, 0, -14), cajas=[C((-1, -2, -0.5), (2, 2, 1), oreja, clave='oreja')]),
        P('left_ear', (2.6, -3, -1.5), (0, 0, 14), cajas=[C((-1, -2, -0.5), (2, 2, 1), oreja, clave='oreja')]),
    ])
    pt = lambda n, x, z: P(n, (x, 19.5, z), cajas=[
        C((-2, -2, -2), (4, 4, 4), pata, clave='pata'),
        C((-2, 1.5, -2.5), (4, 1, 4), mano, clave='mano'),
        C((-1.5, 2, -3.5), (1, 1, 1), una, clave='una'), C((-0.5, 2, -3.5), (1, 1, 1), una, clave='una'), C((0.5, 2, -3.5), (1, 1, 1), una, clave='una'),
    ])
    return P('root', hijos=[
        cuerpo, cabeza,
        pt('right_front_leg', -3.2, -4.5), pt('left_front_leg', 3.2, -4.5),
        pt('right_hind_leg', -3.2, 5.5), pt('left_hind_leg', 3.2, 5.5),
    ])
