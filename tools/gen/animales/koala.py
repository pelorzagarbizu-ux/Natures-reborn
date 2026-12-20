"""Koala: pelaje gris plomizo y espeso, cabeza redonda con orejas grandes y peludas de borde blanco, nariz negra enorme,
pecho y barbilla claros, brazos fuertes con garras largas para trepar. Variantes: Nueva Gales, Queensland, Victoria y rubio."""
from modelo import C, P
from comun import *
from pintura import pelaje, mezcla, oscurecer, aclarar

SEMILLA = [0]
BASE = dict(LOMO='7c8084', FLANCO='868a8e', CLARO='a2a6aa', VIENTRE='d8d8d2', CARA='b4b6b6', NARIZ='16161a', OJO='1a1a1c',
            PATA='6a6e74', UNAS='e0dccc', OREJA_CL='f2efe8', OREJA_IN='ece8e0', RABADILLA='b0b0aa')
TIPOS = [None,
         dict(LOMO='9a9ea2', FLANCO='a6aaae', CLARO='c0c3c6', VIENTRE='e6e6e0', CARA='cfd1d2', RABADILLA='c8c8c2', PATA='80848a'),
         dict(LOMO='6e625a', FLANCO='7a6e66', CLARO='948880', VIENTRE='cfc6b8', CARA='a69c92', RABADILLA='9a8c7c', PATA='5c5048', NARIZ='1a1412'),
         dict(LOMO='b09a7c', FLANCO='bca688', CLARO='d2c0a2', VIENTRE='ece0cc', CARA='dccfb8', RABADILLA='d6c6a8', PATA='a08a6c', NARIZ='3a2a24')]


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
    pelaje(p, r, cara, FLANCO if cara != 'abajo' else VIENTRE, mezcla(FLANCO, CLARO, 0.5), mechon=0.14, densidad=0.35)


def lomo_k(p, cara, r):
    pelaje(p, r, cara, LOMO, FLANCO, mechon=0.16, densidad=0.4)


def vientre_k(p, cara, r):
    pelaje(p, r, cara, VIENTRE, mezcla(VIENTRE, CLARO, 0.4), mechon=0.1, densidad=0.3)


def rabadilla(p, cara, r):
    pelaje(p, r, cara, RABADILLA, mezcla(RABADILLA, FLANCO, 0.5), mechon=0.14, densidad=0.4)


def cara_k(p, cara, r):
    pelaje(p, r, cara, CARA, mezcla(CARA, CLARO, 0.5), mechon=0.1, densidad=0.3)
    u, v, w, h = r
    if cara == 'frente':
        for x in (u + 2, u + w - 3):          # ojos pequenos y juntos
            p.put(x, v + 2, OJO)
            p.put(x, v + 1, mezcla(CARA, FLANCO, 0.6))   # ceja suave
    elif cara in ('lado_a', 'lado_b'):
        for y in range(v + 4, v + h - 1):
            p.put(u if cara == 'lado_a' else u + w - 1, y, mezcla(CARA, CLARO, 0.5))


def mejilla_k(p, cara, r):
    pelaje(p, r, cara, mezcla(CARA, CLARO, 0.5), CLARO, mechon=0.14, densidad=0.3)


def nariz_k(p, cara, r):
    p.liso(r, cara, NARIZ)
    u, v, w, h = r
    if cara == 'frente':
        p.put(u + 1, v + 1, aclarar(NARIZ, 0.25))


def barbilla_k(p, cara, r):
    p.liso(r, cara, mezcla(VIENTRE, CARA, 0.3))


def oreja_k(p, cara, r):
    u, v, w, h = r
    if cara in ('frente',):
        for x in range(u, u + w):
            for y in range(v, v + h):
                borde = x in (u, u + w - 1) or y in (v, v + h - 1)
                p.put(x, y, OREJA_CL if borde else OREJA_IN)
    else:
        pelaje(p, r, cara, FLANCO, CLARO, mechon=0.12, densidad=0.3)
        for x in range(u, u + w):
            p.put(x, v, OREJA_CL)


def pata_k(p, cara, r):
    pelaje(p, r, cara, PATA, FLANCO, mechon=0.1, densidad=0.3)


def palma(p, cara, r):
    p.liso(r, cara, mezcla(PATA, NARIZ, 0.5))


def garra(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, UNAS if y - v < max(1, h - 1) else mezcla(UNAS, PATA, 0.4))


def modelo():
    tipo()
    cuerpo = P('body', (0, 15, 0), cajas=[
        C((-4, -5, -5), (8, 8, 10), pelo, clave='tronco'),
        C((-4.5, -3.5, -4), (9, 6, 8), pelo, clave='flancos', inflar=0.1),
        C((-3.5, -5.8, -4), (7, 1, 9), lomo_k, clave='lomo'),
        C((-3, 3, -4), (6, 1, 8), vientre_k, clave='panza'),
        C((-3.5, 1.5, -5.6), (7, 3, 1), vientre_k, clave='pecho'),
        C((-4.5, -3, 2), (9, 6, 3), rabadilla, clave='rabadilla'),
        C((-5, -2, -4.5), (1, 4, 4), pelo, clave='hombro'),
        C((4, -2, -4.5), (1, 4, 4), pelo, clave='hombro'),
    ])
    cabeza = P('head', (0, 10.5, -5), cajas=[
        C((-4.5, -4, -5), (9, 8, 6), cara_k, clave='craneo'),
        C((-3.5, 1.5, -5.5), (7, 2, 1), mejilla_k, clave='hocico_claro'),
        C((-1.5, -0.5, -6.8), (3, 3, 2), nariz_k, clave='nariz'),
        C((-2.5, 3.3, -5.3), (5, 1, 3), barbilla_k, clave='barbilla'),
        C((-5.3, -1, -3.5), (1, 5, 3), mejilla_k, clave='mejilla'),
        C((4.3, -1, -3.5), (1, 5, 3), mejilla_k, clave='mejilla'),
    ], hijos=[
        P('right_ear', (-4, -2.5, -1.5), (0, 0, -50), cajas=[C((-3, -3.5, -1), (6, 4, 2), oreja_k, clave='oreja')]),
        P('left_ear', (4, -2.5, -1.5), (0, 0, 50), cajas=[C((-3, -3.5, -1), (6, 4, 2), oreja_k, clave='oreja')]),
    ])

    def brazo(n, x, z):
        return P(n, (x, 15, z), cajas=[
            C((-1.5, 0, -1.5), (3, 4, 3), pata_k, clave='brazo'),
            C((-1.5, 3.5, -1.5), (3, 3, 3), pata_k, clave='antebrazo'),
            C((-1.5, 6.4, -1.5), (3, 1, 3), palma, clave='mano'),
            C((-1.5, 7.4, -2), (1, 1, 1), garra, clave='garra'),
            C((-0.5, 7.4, -2), (1, 1, 1), garra, clave='garra'),
            C((0.5, 7.4, -2), (1, 1, 1), garra, clave='garra'),
        ])

    def pierna(n, x, z):
        return P(n, (x, 17, z), cajas=[
            C((-1.5, 0, -2), (3, 3, 4), pata_k, clave='muslo'),
            C((-1.5, 2.5, -1), (3, 3, 3), pata_k, clave='pierna'),
            C((-1.5, 5.4, -2), (3, 1, 4), palma, clave='pie'),
            C((-1, 6.4, -2.6), (2, 1, 1), garra, clave='garra_p'),
        ])
    return P('root', hijos=[cuerpo, cabeza, brazo('right_front_leg', -4, -3), brazo('left_front_leg', 4, -3),
                            pierna('right_hind_leg', -3.5, 3), pierna('left_hind_leg', 3.5, 3)])
