"""Lémur de cola anillada: gris pardo en el lomo, vientre y patas blancos, cara blanca con antifaz negro alrededor de unos
ojos naranjas enormes, hocico negro de zorro, cola larguísima con anillos blancos y negros.
Variantes: de cola anillada, sifaka (blanco con gorro pardo), de gola roja y de gola blanco y negro."""
from modelo import C, P
from comun import *
from pintura import pelaje, mezcla, oscurecer, aclarar, TRANSP

SEMILLA = [0]
BASE = dict(LOMO='7a6e64', FLANCO='8a8682', CLARO='9a9690', VIENTRE='f0ece6', CARA='f0ece6', NEGRO='1a1616', OJO='e88a1a',
            COLA='f0ece6', COLA_OS='141212', ANILLOS='1', ORE='f0ece6', MANO='b4b0a8')
TIPOS = [None,
         dict(LOMO='b8a078', FLANCO='f0ece4', CLARO='fffaf0', VIENTRE='fffaf0', CARA='3a2c24', NEGRO='1a1210', OJO='d8a020', COLA='f4efe6', COLA_OS='f4efe6',
              ANILLOS='0', ORE='3a2c24', MANO='e8e2d6'),
         dict(LOMO='b0381c', FLANCO='b8421e', CLARO='cc5a2c', VIENTRE='7a2a18', CARA='1e1614', NEGRO='100c0c', OJO='c88020', COLA='b0381c', COLA_OS='b0381c',
              ANILLOS='0', ORE='b0381c', MANO='1e1614'),
         dict(LOMO='141212', FLANCO='141212', CLARO='f4f0e8', VIENTRE='141212', CARA='141212', NEGRO='0a0808', OJO='d89a20', COLA='141212', COLA_OS='141212',
              ANILLOS='0', ORE='f4f0e8', MANO='141212')]


def tipo():
    g = globals()
    d = dict(BASE)
    t = TIPOS[SEMILLA[0] // 13]
    if t:
        d.update(t)
    for k, v in d.items():
        g[k] = v if k == 'ANILLOS' else hx(v)
    g['ANILLOS'] = d['ANILLOS'] == '1'


def restaurar():
    globals().update({k: hx(v) for k, v in BASE.items() if k != 'ANILLOS'})
    globals()['ANILLOS'] = True


def pelo(p, cara, r):
    pelaje(p, r, cara, LOMO if cara != 'abajo' else VIENTRE, FLANCO, mechon=0.12, densidad=0.3)


def flanco_l(p, cara, r):
    pelaje(p, r, cara, FLANCO, mezcla(FLANCO, CLARO, 0.5), mechon=0.1, densidad=0.3)


def vientre_l(p, cara, r):
    pelaje(p, r, cara, VIENTRE, mezcla(VIENTRE, CLARO, 0.5), mechon=0.1, densidad=0.25)


def cara_l(p, cara, r):
    u, v, w, h = r
    if cara == 'frente':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, CARA)
        for x in (u, u + 1, u + w - 2, u + w - 1):         # antifaz alrededor de los ojos
            for y in (v + 1, v + 2):
                p.put(x, y, NEGRO)
        p.put(u + 2, v + 1, NEGRO) if w > 4 else None
        for x in (u + 1, u + w - 2):
            p.put(x, v + 1, OJO)
    elif cara == 'arriba':
        pelaje(p, r, cara, mezcla(LOMO, CARA, 0.4) if SEMILLA[0] // 13 == 0 else CARA, FLANCO, mechon=0.1, densidad=0.3)
    else:
        pelaje(p, r, cara, CARA, mezcla(CARA, FLANCO, 0.5), mechon=0.1, densidad=0.3)
        if cara in ('lado_a', 'lado_b'):
            x = u + w - 1 if cara == 'lado_a' else u
            p.put(x, v + 1, NEGRO); p.put(x, v + 2, NEGRO)


def hocico_l(p, cara, r):
    u, v, w, h = r
    claro = SEMILLA[0] // 13 == 0
    for x in range(u, u + w):
        for y in range(v, v + h):
            if claro:
                p.put(x, y, mezcla(CARA, NEGRO, 0.12) if p.rng.random() > 0.1 else CARA)
            else:
                p.put(x, y, NEGRO if p.rng.random() > 0.1 else mezcla(NEGRO, CARA, 0.2))
    if claro and cara in ('frente', 'arriba'):
        for x in range(u + w // 2 - 0, u + w // 2 + 1):
            for y in range(v, v + h):
                p.put(x, y, NEGRO)   # filtrum y lomo de la nariz oscuros


def nariz_l(p, cara, r):
    p.liso(r, cara, oscurecer(NEGRO, 0.2))


def oreja_l(p, cara, r):
    pelaje(p, r, cara, ORE, mezcla(ORE, CARA, 0.5), mechon=0.1, densidad=0.3)


def mano_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, MANO if p.rng.random() > 0.15 else oscurecer(MANO, 0.12))


def cola_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            if not ANILLOS:
                p.put(x, y, COLA if p.rng.random() > 0.15 else oscurecer(COLA, 0.1))
                continue
            k = (x - u) if cara in ('lado_a', 'lado_b') else (y - v)
            if cara in ('lado_a', 'lado_b'):
                k = w - 1 - (x - u) if cara == 'lado_a' else (x - u)
            p.put(x, y, COLA_OS if (k // 2) % 2 else COLA)


ANG_PUNTA = -65


def modelo():
    tipo()
    cuerpo = P('body', (0, 17.5, 0), (55, 0, 0), cajas=[
        C((-2.5, -6, -2.5), (5, 6, 5), pelo, clave='tronco'),
        C((-2, -3.5, -3.4), (4, 4, 1), vientre_l, clave='pecho'),
        C((-2, -6.8, -2), (4, 1, 4), pelo, clave='lomo'),
        C((-3, -5, -2), (1, 3, 3), flanco_l, clave='hombro'),
        C((2, -5, -2), (1, 3, 3), flanco_l, clave='hombro'),
    ], hijos=[
        P('tail', (0, -1, 2.5), (40, 0, 0), cajas=[C((-1.5, -1.5, 0), (3, 3, 10), cola_l, clave='cola_base')], hijos=[
            P('tail_tip', (0, 0, 10), (ANG_PUNTA, 0, 0), cajas=[C((-1.5, -1.5, 0), (3, 3, 7), cola_l, clave='cola_punta')])])])
    cabeza = P('head', (0, 11.4, -1.5), cajas=[
        C((-2.5, -4, -2), (5, 4, 4), cara_l, clave='craneo'),
        C((-1.5, -2.5, -5), (3, 2, 3), hocico_l, clave='hocico'),
        C((-1, -2.8, -5.4), (2, 1, 1), nariz_l, clave='nariz'),
        C((-2.6, -4.6, -1.5), (5, 1, 3), pelo, clave='copete'),
    ], hijos=[
        P('right_ear', (-2.5, -3.5, 0), cajas=[C((-1.5, -1.5, -0.5), (2, 2, 1), oreja_l, clave='oreja')]),
        P('left_ear', (2.5, -3.5, 0), cajas=[C((-0.5, -1.5, -0.5), (2, 2, 1), oreja_l, clave='oreja')]),
    ])

    def brazo(n, x):
        return P(n, (x, 13, -1.25), cajas=[
            C((-1, -1, -1), (2, 4, 2), flanco_l, clave='brazo'),
            C((-1, 3, -1), (2, 3, 2), flanco_l, clave='antebrazo'),
            C((-1, 6, -1.5), (2, 1, 3), mano_l, clave='mano'),
            C((-1, 6.5, -2.3), (1, 1, 1), mano_l, clave='dedo'),
            C((0, 6.5, -2.3), (1, 1, 1), mano_l, clave='dedo'),
        ])

    def pierna(n, x):
        return P(n, (x, 17, 1), cajas=[
            C((-1, 0, -1.5), (2, 4, 3), flanco_l, clave='muslo'),
            C((-1, 3.5, -1), (2, 2.5, 2), flanco_l, clave='pierna'),
            C((-1, 6, -2.5), (2, 1, 4), mano_l, clave='pie'),
        ])
    return P('root', hijos=[cuerpo, cabeza, brazo('right_arm', -3.5), brazo('left_arm', 3.5),
                            pierna('right_leg', -1.75), pierna('left_leg', 1.75)])
