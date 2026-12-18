"""Calamar gigante: manto largo y afilado con aletas en rombo, ojos enormes, pico, ocho brazos de dos tramos y dos tentáculos
larguísimos que acaban en maza con ventosas."""
import math
from modelo import C, P
from comun import *
from pintura import aclarar, oscurecer, mezcla

ROJO = hx('9c2f2a'); ROJO_CL = hx('c04a3e'); ROJO_OS = hx('6e1e1a'); VENTOSA = hx('f0b8a0'); IRIS = hx('d8c890'); OJO = hx('08080c'); ALETA = hx('7c2420')
FOTO = None; MOTAS = None

SEMILLA = [0]
# Aspectos: 0 gigante (rojo oscuro), 1 colosal (pálido rosado, enorme), 2 de Humboldt (rojo vivo con motas blancas, pequeño),
# 3 de aguas negras (casi negro con fotóforos azules)
BASE = dict(ROJO='9c2f2a', ROJO_CL='c04a3e', ROJO_OS='6e1e1a', VENTOSA='f0b8a0', IRIS='d8c890', ALETA='7c2420', FOTO=None, MOTAS=None)
TIPOS = [None,
         dict(ROJO='c89890', ROJO_CL='e4bcb0', ROJO_OS='9c6e68', VENTOSA='f8e0d4', IRIS='9cc0d0', ALETA='b08078'),
         dict(ROJO='c8281e', ROJO_CL='e8503c', ROJO_OS='8a1812', VENTOSA='f4c8b0', IRIS='e8d890', ALETA='a02018', MOTAS='f8ece4'),
         dict(ROJO='3a1c28', ROJO_CL='5a2c3c', ROJO_OS='1e0e16', VENTOSA='c89ab0', IRIS='5ab4e8', ALETA='2a1420', FOTO='6ad4ff')]


def tipo():
    g = globals()
    d = dict(BASE)
    t = TIPOS[SEMILLA[0] // 13]
    if t:
        d.update(t)
    for k, v in d.items():
        g[k] = hx(v) if isinstance(v, str) else v


def restaurar():
    globals().update({k: (hx(v) if isinstance(v, str) else v) for k, v in BASE.items()})


def _motas(p, r):
    u, v, w, h = r
    if MOTAS:
        for _ in range(w * h // 9):
            p.put(u + p.rng.randrange(w), v + p.rng.randrange(h), MOTAS)
    if FOTO:
        for _ in range(max(1, w * h // 16)):
            p.put(u + p.rng.randrange(w), v + p.rng.randrange(h), FOTO)


def manto(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            q = p.rng.random()
            c = ROJO_CL if q < 0.2 else ROJO_OS if q < 0.34 else ROJO
            if cara == 'arriba':
                c = oscurecer(c, 0.12)
                if x == u + w // 2:
                    c = oscurecer(c, 0.12)       # línea oscura del dorso
            elif cara == 'abajo':
                c = mezcla(c, VENTOSA, 0.25)     # vientre más claro
            p.put(x, y, c)
    _motas(p, r)


def aleta(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            q = p.rng.random()
            p.put(x, y, ROJO_CL if q < 0.15 else ALETA)
    if cara in ('arriba', 'abajo'):
        for x in range(u, u + w, 3):
            for y in range(v, v + h):
                p.put(x, y, oscurecer(ALETA, 0.15))
    _motas(p, r)


def brazo(p, cara, r):
    p.ventosas(r, cara, ROJO, VENTOSA)
    u, v, w, h = r
    if cara in ('frente', 'abajo'):
        for x in range(u, u + w):
            for y in range(v, v + h, 2):
                p.put(x, y, VENTOSA)
    _motas(p, r)


def maza(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, ROJO_CL if (x + y) % 3 else ROJO)
    if cara in ('abajo', 'lado_a', 'lado_b', 'frente'):
        for x in range(u, u + w):
            for y in range(v, v + h):
                if (x + y) % 2 == 0:
                    p.put(x, y, VENTOSA)


def ojo(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, ROJO_OS)
    if cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, IRIS)
        for x in range(u + 1, u + w - 1):
            for y in range(v + 1, v + h - 1):
                p.put(x, y, OJO)
        p.put(u + 1, v + 1, (235, 232, 226, 255))        # brillo


def cabeza(p, cara, r):
    manto(p, cara, r)
    u, v, w, h = r
    if cara == 'frente':
        for x in range(u + 2, u + w - 2):
            p.put(x, v + h - 1, ROJO_OS)


def pico(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, hx('2a1a14') if (x + y) % 3 else hx('4a3024'))


def modelo():
    tipo()
    cuerpo = P('body', (0, 12, 0), cajas=[
        C((-4, -4, 0), (8, 8, 9), manto, clave='manto_a'),
        C((-3.5, -3.5, 9), (7, 7, 5), manto, clave='manto_b'),
        C((-2.5, -2.5, 14), (5, 5, 4), manto, clave='manto_c'),
        C((-1.5, -1.5, 18), (3, 3, 3), manto, clave='manto_d'),
    ], hijos=[
        P('fins', (0, 0, 13), cajas=[
            C((-4, -0.5, 1), (8, 1, 7), aleta, clave='aleta_c'),
            C((-8, -0.5, 3), (16, 1, 4), aleta, clave='aleta_a'),
            C((-5, -0.5, 7), (10, 1, 2), aleta, clave='aleta_b'),
        ]),
    ])
    brazos = []
    for k in range(8):
        a = k * math.pi / 4
        x, y = round(math.cos(a) * 2.3, 2), round(math.sin(a) * 2.3, 2)
        brazos.append(P('arm%d' % k, (x, 12 + y, -5), (0, 0, 0), cajas=[C((-1, -1, -8), (2, 2, 8), brazo, clave='brazo')], hijos=[
            P('arm%d_tip' % k, (0, 0, -8), cajas=[C((-0.5, -0.5, -6), (1, 1, 6), brazo, clave='punta')]),
        ]))
    for lado, x in (('r', -1.3), ('l', 1.3)):
        brazos.append(P('tentacle_' + lado, (x, 12, -5), cajas=[C((-0.5, -0.5, -15), (1, 1, 15), brazo, clave='tent')], hijos=[
            P('club_' + lado, (0, 0, -15), cajas=[C((-1.5, -1.5, -6), (3, 3, 6), maza, clave='maza')]),
        ]))
    cab = P('head', (0, 12, 0), cajas=[
        C((-3.5, -3.5, -5), (7, 7, 5), cabeza, clave='cabeza'),
        C((-1, 0.5, -6.5), (2, 2, 2), pico, clave='pico'),
        C((-1, 3.5, -3.5), (2, 1, 3), manto, clave='sifon'),
        C((-5.5, -2, -4.5), (2, 4, 4), ojo, clave='ojo_i'),
        C((3.5, -2, -4.5), (2, 4, 4), ojo, clave='ojo_d'),
    ])
    return P('root', hijos=[cuerpo, cab] + brazos)
