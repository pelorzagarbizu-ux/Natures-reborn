"""Tejón melero o ratel (Mellivora capensis): cuerpo largo y bajo, muy musculoso, negro por debajo y en las patas con un
manto gris plateado que va de la frente a la cola, piel gruesa y suelta, cabeza plana y pequeña, orejas casi invisibles, ojos
diminutos y feroces, cola corta y uñas largas y pálidas en las patas delanteras. Variantes: gris plateado, blanco crema, ocre
del Cabo y melánico (raro)."""
from modelo import C, P
from comun import *
from pintura import pelaje, mezcla, oscurecer, aclarar

SEMILLA = [0]
BASE = dict(NEGRO='1a1818', NEGRO2='262424', MANTO='d0ccc4', MANTO2='b8b4ac', NARIZ='0c0a0a', OJO='0a0808', IRIS='8a5a2a', UNA='d0c8b6')
TIPOS = [None,
         dict(MANTO='ece8e0', MANTO2='d4d0c6'),
         dict(MANTO='c8b48a', MANTO2='ac9870', NEGRO='2a2220', NEGRO2='382e2a', IRIS='7a4a20'),
         dict(MANTO='2e2a28', MANTO2='3e3836', NEGRO='141212', NEGRO2='1e1c1c', UNA='a89c88')]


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


def negro(p, cara, r):
    pelaje(p, r, cara, NEGRO, NEGRO2, mechon=0.08, densidad=0.3)


def manto(p, cara, r):
    """Manto claro: el borde inferior se deshace en pelo negro (límite irregular entre manto y costados)."""
    u, v, w, h = r
    pelaje(p, r, cara, MANTO, MANTO2, mechon=0.1, densidad=0.35)
    if cara in ('lado_a', 'lado_b', 'frente', 'detras'):
        for x in range(u, u + w):
            if p.rng.random() < 0.6:
                p.put(x, v + h - 1, mezcla(MANTO, NEGRO, 0.6))


def cuerpo_l(p, cara, r):
    u, v, w, h = r
    if cara == 'arriba':
        pelaje(p, r, cara, MANTO, MANTO2, mechon=0.1, densidad=0.35)
    elif cara == 'abajo':
        pelaje(p, r, cara, NEGRO, NEGRO2, mechon=0.05)
    else:
        pelaje(p, r, cara, NEGRO, NEGRO2, mechon=0.08, densidad=0.3)
        for x in range(u, u + w):                       # el manto baja un poco por el costado
            p.put(x, v, MANTO if p.rng.random() < 0.9 else mezcla(MANTO, NEGRO, 0.5))
            p.put(x, v + 1, MANTO if p.rng.random() < 0.8 else mezcla(MANTO, NEGRO, 0.5))
            if p.rng.random() < 0.55:
                p.put(x, v + 2, mezcla(MANTO, NEGRO, 0.5))


def craneo(p, cara, r):
    u, v, w, h = r
    if cara == 'arriba':
        pelaje(p, r, cara, MANTO, MANTO2, mechon=0.08, densidad=0.3)
        return
    pelaje(p, r, cara, NEGRO, NEGRO2, mechon=0.06)
    if cara in ('frente', 'lado_a', 'lado_b'):
        for x in range(u, u + w):
            p.put(x, v, MANTO if p.rng.random() < 0.85 else mezcla(MANTO, NEGRO, 0.5))       # el manto baja a la frente
    if cara == 'frente':
        for x0, x1 in ((u, u + 1), (u + w - 1, u + w - 2)):
            p.put(x0, v + 2, oscurecer(NEGRO, 0.4)); p.put(x1, v + 2, IRIS)
            p.put(x1, v + 1, mezcla(IRIS, hx('ffffff'), 0.5))
    elif cara in ('lado_a', 'lado_b'):
        xf = u + w - 1 if cara == 'lado_a' else u
        d = -1 if cara == 'lado_a' else 1
        p.put(xf + d, v + 2, IRIS); p.put(xf + d * 2, v + 2, OJO)
        p.put(xf + d, v + 1, mezcla(IRIS, hx('ffffff'), 0.5))


def hocico(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, NEGRO, NEGRO2, mechon=0.04)
    if cara == 'frente':
        for x in range(u, u + w):
            p.put(x, v, NARIZ)
        p.put(u + w // 2, v + 1, oscurecer(NEGRO, 0.3))


def oreja(p, cara, r):
    pelaje(p, r, cara, NEGRO, NEGRO2, mechon=0.04)


def pata(p, cara, r):
    pelaje(p, r, cara, NEGRO, NEGRO2, mechon=0.06)


def una(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, UNA if (x + y) % 2 else mezcla(UNA, hx('ffffff'), 0.2))


def cola(p, cara, r):
    u, v, w, h = r
    if cara == 'arriba':
        pelaje(p, r, cara, MANTO, MANTO2, mechon=0.1)
    else:
        pelaje(p, r, cara, mezcla(NEGRO, MANTO, 0.15), NEGRO2, mechon=0.1, densidad=0.4)


def modelo():
    tipo()
    cuerpo = P('body', (0, 18, 0), cajas=[
        C((-3.5, -3, -7), (7, 6, 5), cuerpo_l, clave='pecho'),
        C((-3.2, -3, -2), (6, 5, 5), cuerpo_l, clave='cintura'),
        C((-3.5, -3, 3), (7, 6, 5), cuerpo_l, clave='grupa'),
        C((-3, 2.5, -6), (6, 1, 12), negro, clave='panza'),
    ], hijos=[
        P('tail', (0, -2, 8), (35, 0, 0), cajas=[C((-1, 0, -1), (2, 4, 2), cola, clave='cola')]),
    ])
    cabeza = P('head', (0, 17.5, -7), cajas=[
        C((-2.5, -2.5, -4), (5, 4, 4), craneo, clave='craneo'),
        C((-1.5, -0.5, -6), (3, 2, 2), hocico, clave='hocico'),
        C((-2.5, -2, -0.5), (5, 4, 3), negro, clave='nuca'),
        C((-3, -2.5, -2.5), (1, 1, 1), oreja, clave='oreja'), C((2, -2.5, -2.5), (1, 1, 1), oreja, clave='oreja'),
    ])
    delantera = lambda n, x: P(n, (x, 20, -5), cajas=[
        C((-2, -1.5, -2), (4, 3, 4), pata, clave='brazo'),
        C((-1.5, 1.5, -2), (3, 2, 3), pata, clave='mano'),
        C((-1.5, 3, -3.5), (1, 1, 2), una, clave='garra'), C((-0.5, 3, -3.5), (1, 1, 2), una, clave='garra'), C((0.5, 3, -3.5), (1, 1, 2), una, clave='garra'),
    ])
    trasera = lambda n, x: P(n, (x, 20.5, 5), cajas=[
        C((-1.5, -1.5, -2), (3, 3, 4), pata, clave='muslo'),
        C((-1.5, 1.5, -2), (3, 2, 3), pata, clave='pie'),
        C((-1, 3, -3), (2, 1, 1), una, clave='garra'),
    ])
    return P('root', hijos=[cuerpo, cabeza, delantera('right_front_leg', -3.2), delantera('left_front_leg', 3.2),
                            trasera('right_hind_leg', -3), trasera('left_hind_leg', 3)])
