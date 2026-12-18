"""Pavo real (macho): cuello y pecho azul cobalto metálico, cara blanca con línea azul, cresta en abanico de plumitas
con la punta azul, dorso verde bronce escamado, alas listadas pardo y crema con primarias canela, y una cola
(tren) larguísima de plumas verde bronce con ocelos azules que despliega en abanico. Patas gris claro.
La hembra (textura _1) es parda grisácea con el cuello verde y sin tren vistoso."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar
from pinceles2 import plumon

AZUL = hx('1a4fb0'); AZUL_CL = hx('2f78d8'); AZUL_OS = hx('0f2e72'); VERDE = hx('3a7a3a'); BRONCE = hx('8a7a2a')
BRONCE_CL = hx('b0a040'); CREMA = hx('e8dcc0'); PARDO = hx('7a5a3a'); CANELA = hx('c07a3a'); BLANCO = hx('f4f4f0')
OJO = hx('0a0a0a'); PATA = hx('a8a49a'); PICO = hx('b8b0a0')
OCELO_ANILLO = hx('c8a030'); OCELO_CENTRO = hx('0c1a6a'); OCELO_TURQ = hx('30a8a0')
TREN = [True]
SEMILLA = [0]
# Aspectos: 0 azul (común de la India), 1 pava (hembra), 2 blanco (leucístico), 3 verde de Java
TIPOS = [None, None,
         dict(AZUL='dcdcd6', AZUL_CL='fafaf6', AZUL_OS='b0b0aa', VERDE='dcd8c8', BRONCE='ece8d8', BRONCE_CL='f6f2e6', CREMA='f8f4ea',
              PARDO='d4d0c4', CANELA='e6dcc4', BLANCO='ffffff', PATA='d8b8a8', PICO='e8c8b0', OCELO_ANILLO='e8dcb8', OCELO_CENTRO='bcbcb4', OCELO_TURQ='d8d8d0'),
         dict(AZUL='2a7a3a', AZUL_CL='4aaa54', AZUL_OS='18481f', VERDE='4a8a2a', BRONCE='a09020', BRONCE_CL='d4bc3a', CREMA='d8cc9c',
              PARDO='5a6a2a', CANELA='b07828', PATA='6a6a60', PICO='3a3a38', OCELO_CENTRO='16348a', OCELO_TURQ='3a8aa8', OCELO_ANILLO='d8b030')]
BASE = {k: globals()[k] for k in ('AZUL', 'AZUL_CL', 'AZUL_OS', 'VERDE', 'BRONCE', 'BRONCE_CL', 'CREMA', 'PARDO', 'CANELA', 'BLANCO', 'PATA', 'PICO',
                                  'OCELO_ANILLO', 'OCELO_CENTRO', 'OCELO_TURQ')}


def tipo():
    g = globals()
    t = TIPOS[SEMILLA[0] // 13]
    if t:
        for k, val in t.items():
            g[k] = hx(val)


def restaurar():
    globals().update(BASE)

HEMBRA = {
    'AZUL': hx('3a6a4a'), 'AZUL_CL': hx('4e8a5e'), 'AZUL_OS': hx('2a4a34'), 'VERDE': hx('6a5a44'), 'BRONCE': hx('7a6a52'),
    'BRONCE_CL': hx('9a8a70'), 'TREN': [False],
}


def cuello_p(p, cara, r):
    plumon(p, r, cara, AZUL, AZUL_OS, AZUL_CL)


def cabeza_p(p, cara, r):
    plumon(p, r, cara, AZUL, AZUL_OS, AZUL_CL)
    u, v, w, h = r
    if cara in ('lado_a', 'lado_b'):
        x = u + w - 2 if cara == 'lado_a' else u + 1
        for xx in range(u, u + w):   # franjas blancas sobre y bajo el ojo
            p.put(xx, v + 1, BLANCO if abs(xx - x) <= 1 else AZUL)
        p.put(x, v + 1, OJO)
        p.put(x, v + 2, BLANCO); p.put(x + (1 if cara == 'lado_b' else -1), v + 2, BLANCO)


def cresta(p, cara, r):
    """Cresta: varillas finas con una bolita azul en la punta (plano)."""
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            if (x - u) % 2 == 0:
                p.put(x, y, AZUL_CL if y - v < 1 else hx('3a3a40'))
            else:
                p.put(x, y, TRANSP)


def dorso(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            # escamado: cada pluma con borde oscuro en forma de U
            bx, by = (x - u) % 2, (y - v + ((x - u) // 2) % 2) % 2
            c = BRONCE if by == 0 else VERDE
            if bx == 1 and by == 1:
                c = oscurecer(VERDE, 0.3)
            p.put(x, y, c)
    if cara == 'frente':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, AZUL if p.rng.random() > 0.15 else AZUL_CL)
    elif cara == 'abajo':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, oscurecer(AZUL, 0.35) if TREN[0] else oscurecer(CREMA, 0.1))


def ala(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            c = CREMA if (x + y) % 3 == 0 else PARDO
            if TREN[0] and (x - u) > w * 0.7 and cara in ('lado_a', 'lado_b'):
                c = CANELA   # primarias canela
            p.put(x, y, c)


def pluma_tren(p, cara, r):
    """Pluma del tren: raquis claro, barbas verde que se vuelven bronce hacia la punta y dos ocelos grandes
    (centro azul noche, anillo turquesa y halo dorado) cerca del final."""
    u, v, w, h = r
    cx = (w - 1) / 2
    for x in range(u, u + w):
        for y in range(v, v + h):
            k = y - v
            t = k / max(1, h - 1)
            dx = abs(x - u - cx)
            c = mezcla(VERDE, BRONCE_CL, t) if dx > 0.6 else aclarar(BRONCE_CL, 0.2)
            if p.rng.random() < 0.12:
                c = oscurecer(c, 0.15)
            if TREN[0] and h >= 8:
                for oy in (h - 3.5, h - 10.5):
                    d = ((k - oy) ** 2 / 2.2 + dx ** 2) ** 0.5
                    if d < 0.8:
                        c = OCELO_CENTRO
                    elif d < 1.35:
                        c = OCELO_TURQ
                    elif d < 1.95:
                        c = OCELO_ANILLO
            if k == h - 1 and dx > 1:
                c = TRANSP
            p.put(x, y, c)


def cola_corta(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, PARDO if (x + y) % 2 else oscurecer(PARDO, 0.2))


def pata(p, cara, r):
    p.liso(r, cara, PATA)


def pico(p, cara, r):
    p.liso(r, cara, PICO)


def ala_p(p, cara, r):
    """Ala plegada: secundarias barradas en crema y pardo, y primarias canela en la punta."""
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            c = mezcla(CREMA, PARDO, 0.45) if (y - v) % 2 == 0 else mezcla(PARDO, oscurecer(PARDO, 0.2), 0.5)
            if (x - u) % 3 == 1 and p.rng.random() < 0.5:
                c = oscurecer(c, 0.15)
            if TREN[0] and (x - u) > w * 0.72 and cara in ('lado_a', 'lado_b'):
                c = CANELA if (y - v) % 3 else oscurecer(CANELA, 0.2)
            if y == v + h - 1:
                c = oscurecer(c, 0.25)
            p.put(x, y, c)


def escapulares(p, cara, r):
    """Plumas del hombro: verde bronce escamado, con el borde de cada pluma más claro."""
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            c = BRONCE if (x + y) % 2 == 0 else VERDE
            if (y - v) % 2 == 1 and (x - u) % 2 == 0:
                c = BRONCE_CL
            p.put(x, y, c)


def pecho_p(p, cara, r):
    """Pecho azul cobalto metálico con reflejos; el vientre oscuro."""
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            c = AZUL if p.rng.random() > 0.2 else (AZUL_CL if p.rng.random() > 0.4 else AZUL_OS)
            if cara == 'abajo':
                c = oscurecer(AZUL if TREN[0] else CREMA, 0.3)
            if y - v >= h - 1 and cara in ('frente', 'lado_a', 'lado_b'):
                c = mezcla(c, VERDE, 0.4) if TREN[0] else mezcla(c, CREMA, 0.4)
            p.put(x, y, c)


def collar(p, cara, r):
    """Base del cuello: plumitas azules con una línea de escamas verdes."""
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            c = AZUL if p.rng.random() > 0.25 else AZUL_CL
            if y - v == h - 1:
                c = BRONCE if (x - u) % 2 == 0 else VERDE
            p.put(x, y, c)


def pierna(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, mezcla(PARDO, CREMA, 0.3) if (x + y) % 2 else PARDO)


def modelo():
    tipo()
    N = 9
    plumas = []
    for i in range(N):
        plumas.append(P('feather_%d' % i, (0, -i * 0.05, 0), (0, (i - 4) * 5, 0),
                        cajas=[C((-2, 0, 0), (4, 0, 17 + (1 if i in (3, 4, 5) else 0)), pluma_tren, clave='pluma')]))
    cuerpo = P('body', (0, 14, 0), (-8, 0, 0), cajas=[
        C((-2.5, -2.5, -4), (5, 5, 3), pecho_p),                 # pecho
        C((-2, -2.5, -1), (4, 4, 5), dorso),                     # lomo y grupa
        C((-2, 1.5, -1), (4, 1, 4), pecho_p),                    # vientre
    ], hijos=[
        P('right_wing', (-2.5, -2, -3), cajas=[C((-1, 0, 0), (1, 4, 7), ala_p, clave='ala'), C((-1.5, 0, 0.5), (1, 2, 5), escapulares, clave='ala')]),
        P('left_wing', (2.5, -2, -3), cajas=[C((0, 0, 0), (1, 4, 7), ala_p, clave='ala'), C((0.5, 0, 0.5), (1, 2, 5), escapulares, clave='ala')]),
        P('tail', (0, 0, 3.5), (-6, 0, 0), cajas=[C((-1.5, -1, 0), (3, 2, 2), cola_corta), C((-2, -1.5, 1), (4, 1, 1), escapulares)]),
        P('train', (0, -1.5, 3), (14, 0, 0), hijos=plumas),
    ])
    cabeza = P('neck', (0, 12, -3.5), (12, 0, 0), cajas=[C((-1, -7, -1), (2, 7, 2), cuello_p), C((-1.5, -2, -1.5), (3, 2, 3), collar)], hijos=[
        P('head', (0, -7, 0), (-12, 0, 0), cajas=[C((-1.5, -2, -2), (3, 2, 3), cabeza_p)], hijos=[
            P('beak', (0, -0.5, -2), cajas=[C((-0.5, -0.5, -1.5), (1, 1, 2), pico)]),
            P('crest', (0, -2, -0.5), (-10, 0, 0), cajas=[C((-2.5, -3, 0), (5, 3, 0), cresta)]),
        ]),
    ])
    pata_p = lambda n, x: P(n, (x, 17, 0.5), cajas=[
        C((-1, -1, -1), (2, 2, 2), pierna, clave='pierna'),
        C((-0.5, 1, -0.5), (1, 5, 1), pata, clave='pata'),
        C((-1.5, 6, -2.5), (1, 1, 3), pata, clave='dedos'), C((-0.5, 6, -2.5), (1, 1, 3), pata, clave='dedos'), C((0.5, 6, -2.5), (1, 1, 3), pata, clave='dedos'),
    ])
    return P('root', hijos=[cuerpo, cabeza, pata_p('right_leg', -1.2), pata_p('left_leg', 1.2)])
