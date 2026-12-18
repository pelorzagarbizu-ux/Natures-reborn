"""Hiena manchada: arena grisáceo con manchas pardo oscuro redondas, lomo caído (delante más alta que detrás),
crin corta y erizada a lo largo del cuello y el lomo, cabeza grande y ancha con hocico negro, orejas redondas,
mandíbula potente y una cola corta con borla negra."""
from modelo import C, P
from comun import *
from pintura import pelaje, mezcla, oscurecer, aclarar, franja_vientre
from pinceles2 import lunares

ARENA = hx('b39d78'); ARENA_CL = hx('c9b590'); ARENA_OS = hx('8e7a58'); MANCHA = hx('4a3a2a'); MANCHA_CL = hx('6a543c')
NEGRO = hx('1a1612'); CREMA = hx('d4c6a6'); OJO = hx('2a1a10'); BRILLO = hx('c8a050'); ENCIA = hx('9e5a50')
DIENTE = hx('ece2c8'); PLATA = hx('1a1612')
SEMILLA = [0]
# Aspectos: 0 manchada, 1 rayada (gris con rayas negras), 2 parda (oscura, sin manchas, crin plateada), 3 crema pálida (rara)
TIPOS = [None,
         dict(ARENA='a8a090', ARENA_CL='c0b8a8', ARENA_OS='857d6e', MANCHA='2c2824', MANCHA_CL='4a4540', CREMA='d0c8b8', PLATA='3a352f'),
         dict(ARENA='5e4a38', ARENA_CL='7a644c', ARENA_OS='46362a', MANCHA='2e2218', MANCHA_CL='4a3a2c', CREMA='8a745c', PLATA='cfc4aa', BRILLO='b88840'),
         dict(ARENA='d8c8a4', ARENA_CL='ebdcba', ARENA_OS='b8a47e', MANCHA='8a7458', MANCHA_CL='a89070', CREMA='f0e6cc', NEGRO='4a3e32', PLATA='8a7458', BRILLO='d8a850')]
BASE = {k: globals()[k] for k in ('ARENA', 'ARENA_CL', 'ARENA_OS', 'MANCHA', 'MANCHA_CL', 'CREMA', 'NEGRO', 'PLATA', 'BRILLO')}


def tipo():
    g = globals()
    t = TIPOS[SEMILLA[0] // 13]
    for k, v in BASE.items():
        g[k] = hx(t[k]) if t and k in t else v


def marcas(p, r, cara, sem, paso=3, prob=0.75, grande=0.6):
    """Manchas redondas (manchada, crema), rayas verticales (rayada) o nada (parda)."""
    v_ = SEMILLA[0] // 13
    if v_ == 2:
        return
    if v_ == 1:
        if cara == 'abajo':
            return
        u, v, w, h = r
        for x in range(u + (sem % 3), u + w, 3):
            largo = 0
            for y in range(v, v + h):
                if largo <= 0 and p.rng.random() < 0.25:
                    largo = p.rng.randrange(0, 3) * -1 - 1      # hueco: la raya se corta
                largo += 1
                if largo > 0 or largo == 0 and p.rng.random() < 0.9:
                    p.put(x, y, MANCHA_CL if p.rng.random() < 0.7 else MANCHA)
        return
    lunares(p, r, cara, MANCHA, paso=paso, prob=prob if v_ != 3 else prob * 0.6, semilla=sem, grande=grande)


def piel(vientre=2, sem=0):
    def f(p, cara, r):
        if cara == 'abajo':
            pelaje(p, r, cara, CREMA, CREMA, mechon=0.06)
            return
        pelaje(p, r, cara, ARENA_OS if cara == 'arriba' else ARENA, ARENA_CL, mechon=0.14, densidad=0.35)
        marcas(p, r, cara, sem + r[0] * 5 + r[1])
        if vientre:
            franja_vientre(p, r, cara, CREMA, vientre)
    return f


def crin(p, cara, r):
    """Crin erizada: flecos de altura irregular, oscuros en la punta."""
    u, v, w, h = r
    for x in range(u, u + w):
        alto = p.rng.randrange(max(1, h - 2), h + 1)
        for y in range(v, v + h):
            k = v + h - 1 - y
            if k < alto:
                p.put(x, y, PLATA if k >= alto - 1 else (MANCHA if p.rng.random() > 0.3 else ARENA_OS))
            else:
                p.put(x, y, TRANSP)


def cabeza_p(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, ARENA, ARENA_CL, mechon=0.08)
    if cara in ('lado_a', 'lado_b'):
        x = u + w - 2 if cara == 'lado_a' else u + 1
        p.put(x, v + 2, OJO)
        p.put(x, v + 1, ARENA_OS)
        marcas(p, (u, v + 3, w, h - 3), cara, 4, paso=2, prob=0.5, grande=0)
    elif cara == 'frente':
        for x0 in (u + 1, u + w - 2):
            p.put(x0, v + 2, OJO)
            p.put(x0, v + 1, BRILLO)
        for y in range(v + 2, v + h):   # cara oscura hacia el hocico
            p.put(u + w // 2, y, ARENA_OS); p.put(u + w // 2 - 1, y, ARENA_OS)


def hocico(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, MANCHA_CL, MANCHA, mechon=0.05)
    if cara == 'frente':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, MANCHA)
        for x in range(u + 1, u + w - 1):
            p.put(x, v, NEGRO); p.put(x, v + 1, NEGRO)
    elif cara == 'abajo':
        for x in range(u, u + w):
            p.put(x, v + h - 1, DIENTE)


def mandibula(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, MANCHA_CL, MANCHA, mechon=0.04)
    if cara == 'arriba':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, ENCIA)
        for x in range(u, u + w, 2):
            p.put(x, v, DIENTE)
    elif cara == 'frente':
        for x in range(u, u + w):
            p.put(x, v, DIENTE if (x - u) % 2 == 0 else ENCIA)


def oreja(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, ARENA_OS, ARENA_OS)
    if cara == 'frente':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, CREMA if (x not in (u, u + w - 1) and y != v) else NEGRO)
    elif cara == 'detras':
        for x in range(u, u + w):
            p.put(x, v, NEGRO)


def pata(p, cara, r):
    pelaje(p, r, cara, ARENA, CREMA, mechon=0.06)
    marcas(p, r, cara, r[0] + 1, paso=2, prob=0.55, grande=0)
    u, v, w, h = r
    if cara in ('frente', 'detras', 'lado_a', 'lado_b'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, MANCHA)


def borla(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        largo = h if (x - u) % 2 == 0 else h - 1
        for y in range(v, v + h):
            p.put(x, y, (NEGRO if p.rng.random() > 0.2 else MANCHA) if y - v < largo else TRANSP)


OJOS = dict(modo='lado', iris='d8a830', desde=1)


def modelo():
    tipo()
    cuerpo = P('body', (0, 11.5, 0), (-12, 0, 0), cajas=[
        C((-3.5, -4, -8), (7, 8, 8), piel(2, 1)),
        C((-3, -3.5, 0), (6, 7, 7), piel(2, 2), clave='grupa'),
    ], hijos=[
        P('mane', (0, -3.1, -8), cajas=[C((0, -3, 0), (0, 3, 15), crin)]),
        P('tail', (0, -2.5, 7), (35, 0, 0), cajas=[C((-0.5, 0, -0.5), (1, 4, 1), lambda p, c, r: pelaje(p, r, c, ARENA, ARENA_OS))],
          hijos=[P('tail_tip', (0, 4, 0), cajas=[C((-1, 0, -1), (2, 3, 2), borla)])]),
    ])
    cabeza = P('head', (0, 8, -8), cajas=[
        C((-3, -3, -5), (6, 6, 5), cabeza_p),
        C((-2, -0.5, -8), (4, 3, 3), hocico),
    ], hijos=[
        P('jaw', (0, 2.5, -4), cajas=[C((-2, 0, -4), (4, 1, 4), mandibula)]),
        P('right_ear', (-2.2, -3, -1.5), (0, 0, -20), cajas=[C((-1.5, -3, -0.5), (3, 3, 1), oreja, clave='oreja')]),
        P('left_ear', (2.2, -3, -1.5), (0, 0, 20), cajas=[C((-1.5, -3, -0.5), (3, 3, 1), oreja, clave='oreja')]),
    ])
    pd = lambda n, x: P(n, (x, 13, -5.5), cajas=[C((-1.5, 0, -1.5), (3, 11, 3), pata, clave='pd')])
    pt = lambda n, x: P(n, (x, 16, 5), cajas=[
        C((-1.5, 0, -2), (3, 4, 4), piel(0, 7), clave='muslo'),
        C((-1.5, 4, -1), (3, 4, 3), pata, clave='pt'),
    ])
    return P('root', hijos=[cuerpo, cabeza, pd('right_front_leg', -2.2), pd('left_front_leg', 2.2),
                            pt('right_hind_leg', -2.2), pt('left_hind_leg', 2.2)])
