"""Mofeta: negra con franjas blancas que se unen en la nuca, hocico fino y rosado, orejas pequeñas, patas cortas con
garras claras para escarbar y una cola enorme, esponjosa y en dos tramos con raya blanca."""
from modelo import C, P
from comun import *
from pintura import pelaje, mezcla, aclarar

NEGRO = hx('1c1c20'); NEGRO_CL = hx('2c2c32'); BLANCO = hx('f2f2f0'); BLANCO_OS = hx('d8d8d4'); OJO = hx('050505'); NARIZ = hx('4a3236')
GARRA = hx('d8cfba')

SEMILLA = [0]
ESTILO = 0   # 0 rayada, 1 manchada (franjas rotas), 2 dorso blanco
# Aspectos: 0 rayada (la clásica), 1 manchada (pequeña, franjas rotas), 2 de dorso blanco (grande), 3 canela (parda, rara)
BASE = dict(ESTILO=0, NEGRO='1c1c20', NEGRO_CL='2c2c32', BLANCO='f2f2f0', BLANCO_OS='d8d8d4', NARIZ='4a3236', GARRA='d8cfba')
TIPOS = [None,
         dict(ESTILO=1),
         dict(ESTILO=2),
         dict(NEGRO='4a3220', NEGRO_CL='5e4230', BLANCO='f0e4d0', BLANCO_OS='d8c8b0', NARIZ='a07a74', GARRA='e6dac0')]


def tipo():
    g = globals()
    d = dict(BASE)
    t = TIPOS[SEMILLA[0] // 13]
    if t:
        d.update(t)
    for k, v in d.items():
        g[k] = hx(v) if isinstance(v, str) else v


def restaurar():
    globals().update({k: hx(v) if isinstance(v, str) else v for k, v in BASE.items()})


def negro(p, cara, r):
    pelaje(p, r, cara, NEGRO, NEGRO_CL, mechon=0.12, densidad=0.25)


def lomo(p, cara, r):
    negro(p, cara, r)
    u, v, w, h = r
    if cara == 'arriba':
        for y in range(v, v + h):
            if ESTILO == 2:
                for x in range(u, u + w):
                    p.put(x, y, BLANCO if p.rng.random() > 0.12 else BLANCO_OS)
            elif ESTILO == 1:
                if y % 3 != 0:
                    for x in (u + 1, u + w - 2):
                        p.put(x, y, BLANCO)
            else:
                for x in (u + 1, u + w - 2):
                    p.put(x, y, BLANCO)
    elif cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):
            if ESTILO == 1 and x % 2:
                continue
            p.put(x, v, BLANCO if ESTILO == 2 else BLANCO_OS)
            if ESTILO == 2 and h > 2:
                p.put(x, v + 1, BLANCO_OS)


def cola_f(punta=False):
    def f(p, cara, r):
        pelaje(p, r, cara, NEGRO, NEGRO_CL, mechon=0.14, densidad=0.25)
        u, v, w, h = r
        if cara in ('arriba', 'frente', 'detras', 'abajo') or ESTILO == 2:
            for y in range(v, v + h):
                xs = range(u, u + w) if ESTILO == 2 else range(u + w // 2 - 1, u + w // 2 + 1)
                for x in xs:
                    p.put(x, y, BLANCO if p.rng.random() > 0.15 else BLANCO_OS)
        if punta and cara == 'detras':
            p.liso(r, cara, BLANCO)
    return f


def cabeza(p, cara, r):
    negro(p, cara, r)
    u, v, w, h = r
    if cara in ('frente', 'arriba'):
        for y in range(v, v + h):
            p.put(u + w // 2, y, BLANCO)
            if ESTILO == 2:
                p.put(u + w // 2 - 1, y, BLANCO)
    elif cara in ('lado_a', 'lado_b') and ESTILO == 1:
        p.put(u + w // 2, v, BLANCO)


def hocico(p, cara, r):
    pelaje(p, r, cara, NEGRO_CL, NEGRO, mechon=0.04)
    u, v, w, h = r
    if cara == 'frente':
        for x in range(u, u + w):
            p.put(x, v, NEGRO_CL)


def nariz_f(p, cara, r):
    p.liso(r, cara, NARIZ)


def pata(p, cara, r):
    negro(p, cara, r)


def garra(p, cara, r):
    p.liso(r, cara, GARRA)


OJOS = dict(modo='lado', iris='7a5434', desde=1, fila=1, brillo=True)


def modelo():
    tipo()
    cuerpo = P('body', (0, 20, 0), cajas=[
        C((-2.5, -2.5, -4), (5, 5, 4), lomo, clave='pecho'),
        C((-3, -2.8, 0), (6, 5, 4), lomo, clave='grupa'),
        C((-3.6, -1.6, 0.5), (1, 3, 3), negro, clave='cadera'),
        C((2.6, -1.6, 0.5), (1, 3, 3), negro, clave='cadera'),
        C((-3.2, -1.8, -3.8), (1, 3, 3), negro, clave='hombro'),
        C((2.2, -1.8, -3.8), (1, 3, 3), negro, clave='hombro'),
    ], hijos=[
        P('tail', (0, -2, 4), (45, 0, 0), cajas=[C((-2, -1.5, 0), (4, 4, 5), cola_f(), clave='cola_base'),
                                                C((-2.6, -1, 0.5), (1, 3, 3), cola_f(), clave='cola_lado'),
                                                C((1.6, -1, 0.5), (1, 3, 3), cola_f(), clave='cola_lado')], hijos=[
            P('tail_tip', (0, 0.5, 5), (50, 0, 0), cajas=[C((-2.5, -2, 0), (5, 5, 5), cola_f(True), clave='cola_punta')]),
        ]),
    ])
    cab = P('head', (0, 19.5, -4), cajas=[
        C((-2, -2, -4), (4, 4, 4), cabeza, detalle=ojos_lado(OJO, desde_frente=1, fila=1), clave='craneo'),
        C((-1, -0.5, -5.5), (2, 2, 2), hocico, clave='hocico'),
        C((-0.5, -0.3, -6.3), (1, 1, 1), nariz_f, clave='nariz'),
        C((-2.7, 0, -2.8), (1, 2, 2), negro, clave='mejilla'),
        C((1.7, 0, -2.8), (1, 2, 2), negro, clave='mejilla'),
    ], hijos=[
        P('right_ear', (-1.5, -2, -1.5), cajas=[C((-1, -1, -0.5), (2, 1, 1), liso(NEGRO), clave='oreja')]),
        P('left_ear', (1.5, -2, -1.5), cajas=[C((-1, -1, -0.5), (2, 1, 1), liso(NEGRO), clave='oreja')]),
    ])
    brazo = lambda n, x, z: P(n, (x, 22, z), cajas=[C((-1, 0, -1), (2, 1, 2), pata, clave='brazo'),
                                                   C((-1, 1, -1.5), (2, 1, 3), pata, clave='mano'),
                                                   C((-1, 1, -2.5), (2, 1, 1), garra, clave='garras')])
    pierna = lambda n, x, z: P(n, (x, 22, z), cajas=[C((-1.5, -1, -1.5), (3, 2, 3), pata, clave='muslo'),
                                                    C((-1, 1, -2), (2, 1, 3), pata, clave='pie'),
                                                    C((-1, 1, -3), (2, 1, 1), garra, clave='garras')])
    return P('root', hijos=[
        cuerpo, cab,
        brazo('right_front_leg', -1.5, -2.5), brazo('left_front_leg', 1.5, -2.5),
        pierna('right_hind_leg', -1.7, 2.5), pierna('left_hind_leg', 1.7, 2.5),
    ])
