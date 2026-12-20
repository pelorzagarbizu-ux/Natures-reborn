"""Kiwi pardo (Apteryx mantelli): ave que no vuela, del tamaño de una gallina, con el cuerpo en forma de pera cubierto de
plumas finas como pelo, pardas y con vetas oscuras, sin alas ni cola visibles, cabeza pequeña con ojos diminutos, bigotes
sensibles junto al pico, pico larguísimo, fino y algo curvado hacia abajo con las narinas en la punta, y patas gruesas y fuertes
con tres dedos. Variantes: pardo común, manchado gris (más grande), rojizo de montaña y blanco (muy raro)."""
from modelo import C, P
from comun import *
from pintura import pelaje, mezcla, oscurecer, aclarar

SEMILLA = [0]
BASE = dict(PLUMA='7a5c3e', PLUMA2='94744e', VETA='4a3624', VIENTRE='8a6c4c', CABEZA='6a5038', PICO='d8c8ae', PICO_OSC='a89478', NARIZ='3a2a1e',
            OJO='0a0806', PATA='8a7a6a', PATA_OSC='5a4e42', BIGOTE='2e241a')
TIPOS = [None,
         dict(PLUMA='8a8478', PLUMA2='a29c90', VETA='4e4a44', VIENTRE='a09a8e', CABEZA='7a746a', PICO='cfc4b0', PATA='94887a', BIGOTE='3a352e'),
         dict(PLUMA='8a5a38', PLUMA2='a87448', VETA='4a2a18', VIENTRE='946444', CABEZA='7a4c30', PICO='d0b898', PATA='8a6e58', BIGOTE='34200f'),
         dict(PLUMA='f0ece4', PLUMA2='faf6ee', VETA='d8d2c6', VIENTRE='f4f0e8', CABEZA='e8e2d8', PICO='e8d8c4', PICO_OSC='c8b8a2', NARIZ='a87868',
              OJO='7a1c24', PATA='e0b8a8', PATA_OSC='c89a8c', BIGOTE='c8bca8')]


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


def plumas(p, cara, r, base=None, claro=None):
    """Plumas finas como pelo: mechones verticales de dos tonos con vetas oscuras."""
    u, v, w, h = r
    base = base or PLUMA
    claro = claro or PLUMA2
    for x in range(u, u + w):
        col = base if p.rng.random() < 0.5 else claro
        for y in range(v, v + h):
            c = col
            q = p.rng.random()
            if q < 0.2:
                c = VETA
            elif q < 0.38:
                c = claro if col == base else base
            p.put(x, y, mezcla(c, VETA, 0.15) if y - v >= h - 1 else c)


def cuerpo_l(p, cara, r):
    u, v, w, h = r
    if cara == 'abajo':
        plumas(p, cara, r, VIENTRE, PLUMA2)
    elif cara == 'arriba':
        plumas(p, cara, r, PLUMA, mezcla(PLUMA, VETA, 0.5))
    else:
        plumas(p, cara, r)
        for x in range(u, u + w):                       # vientre más claro
            if p.rng.random() < 0.6:
                p.put(x, v + h - 1, VIENTRE)


def vientre_l(p, cara, r):
    plumas(p, cara, r, VIENTRE, PLUMA2)


def cabeza_l(p, cara, r):
    u, v, w, h = r
    plumas(p, cara, r, CABEZA, mezcla(CABEZA, PLUMA2, 0.5))
    if cara == 'frente':
        p.put(u, v + 1, OJO); p.put(u + w - 1, v + 1, OJO)
        p.put(u, v, mezcla(CABEZA, VETA, 0.5)); p.put(u + w - 1, v, mezcla(CABEZA, VETA, 0.5))
    elif cara in ('lado_a', 'lado_b'):
        xf = u + w - 1 if cara == 'lado_a' else u
        d = -1 if cara == 'lado_a' else 1
        p.put(xf + d, v + 1, OJO); p.put(xf + d * 2, v + 1, mezcla(OJO, PLUMA2, 0.35))
        p.put(xf + d, v, mezcla(CABEZA, hx('ffffff'), 0.25))


def pico_l(punta):
    def f(p, cara, r):
        u, v, w, h = r
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, PICO if (x + y) % 5 else mezcla(PICO, PICO_OSC, 0.4))
        if cara in ('arriba',):
            for x in range(u, u + w):
                for y in range(v, v + h):
                    p.put(x, y, mezcla(PICO, PICO_OSC, 0.55))
        if punta and cara in ('frente', 'lado_a', 'lado_b', 'arriba'):
            if cara == 'frente':
                p.put(u, v, NARIZ)
            elif cara == 'arriba':
                p.put(u, v + h - 1, NARIZ)                                     # narinas en la punta
            else:
                xf = u if cara == 'lado_a' else u + w - 1
                p.put(xf, v, NARIZ)
    return f


def bigote(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, BIGOTE if p.rng.random() < 0.8 else TRANSP_)


TRANSP_ = (0, 0, 0, 0)


def pata_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, PATA if (x + y) % 3 else PATA_OSC)


def dedo(p, cara, r):
    p.liso(r, cara, PATA_OSC)


def muslo(p, cara, r):
    plumas(p, cara, r, PLUMA, PLUMA2)


def modelo():
    tipo()
    cuerpo = P('body', (0, 18.5, 0), (10, 0, 0), cajas=[
        C((-3, -3.5, -4.5), (6, 6, 5), cuerpo_l, clave='pecho'),
        C((-3.5, -4, -1.5), (7, 7, 5), cuerpo_l, clave='barriga'),
        C((-3, -3, 3), (6, 5, 3), cuerpo_l, clave='grupa'),
        C((-2.5, 3, -3), (5, 1, 6), vientre_l, clave='panza'),
    ], hijos=[
        P('right_wing', (-3.6, -2, 0), (0, 0, 5), cajas=[C((-0.5, 0, -1), (1, 3, 2), cuerpo_l, clave='ala')]),
        P('left_wing', (3.6, -2, 0), (0, 0, -5), cajas=[C((-0.5, 0, -1), (1, 3, 2), cuerpo_l, clave='ala')]),
        P('tail', (0, 0, 5.5), (0, 0, 0), cajas=[C((-1, -1, 0), (2, 2, 1), cuerpo_l, clave='cola')]),
    ])
    cabeza = P('head', (0, 19, -5.5), cajas=[
        C((-1.5, -2, -3), (3, 3, 3), cabeza_l, clave='craneo'),
        C((-1.5, -1.5, -0.5), (3, 3, 2), cabeza_l, clave='nuca'),
        C((-2, 0, -3), (1, 1, 1), bigote, clave='bigote'), C((1, 0, -3), (1, 1, 1), bigote, clave='bigote'),
    ], hijos=[
        P('beak', (0, 0, -3), (14, 0, 0), cajas=[C((-0.5, -0.5, -4), (1, 1, 4), pico_l(False), clave='pico')], hijos=[
            P('beak_tip', (0, 0, -4), (12, 0, 0), cajas=[C((-0.5, -0.5, -3), (1, 1, 3), pico_l(True), clave='punta')]),
        ]),
    ])
    pie = lambda n, x: P(n, (x, 21, 0.5), cajas=[
        C((-1.5, -1, -1.5), (3, 2, 3), muslo, clave='muslo'),
        C((-1, 1, -1), (2, 2, 2), pata_l, clave='tarso'),
        C((-1.5, 2.5, -3), (3, 1, 4), pata_l, clave='pie'),
        C((-1.5, 2.7, -4), (1, 1, 1), dedo, clave='dedo'), C((-0.5, 2.7, -4), (1, 1, 1), dedo, clave='dedo'), C((0.5, 2.7, -4), (1, 1, 1), dedo, clave='dedo'),
    ])
    return P('root', hijos=[cuerpo, cabeza, pie('right_leg', -1.9), pie('left_leg', 1.9)])
