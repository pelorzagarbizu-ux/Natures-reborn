"""Pulpo: manto bulboso con papilas y manchas, ojos saltones con pupila horizontal y párpado, sifón y ocho brazos de dos
tramos con ventosas claras. Se camufla tomando el color del fondo."""
import math
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar

ROJO = hx('c4553a'); ROJO_OS = hx('8e3424'); ROJO_CL = hx('dd7a58'); VENTOSA = hx('f0c6aa'); OJO = hx('e8d27a'); PUPILA = hx('140a06'); ANILLO = None

SEMILLA = [0]
# Aspectos: 0 común (rojo anaranjado), 1 gigante del Pacífico (rojo oscuro, enorme), 2 de anillos azules (amarillento, pequeño),
# 3 blanco rosado (de cueva, raro)
BASE = dict(ROJO=ROJO, ROJO_OS=ROJO_OS, ROJO_CL=ROJO_CL, VENTOSA=VENTOSA, OJO=OJO, ANILLO=None)
TIPOS = [None,
         dict(ROJO='a03a30', ROJO_OS='6e241e', ROJO_CL='c4584a', VENTOSA='e8b8a0', OJO='d8a040'),
         dict(ROJO='d8b868', ROJO_OS='a8884a', ROJO_CL='eed48c', VENTOSA='f6e8c0', OJO='f0e090', ANILLO='3a8aff'),
         dict(ROJO='e8d4cc', ROJO_OS='c0a8a4', ROJO_CL='f6ece6', VENTOSA='fff4ee', OJO='f4c8d0')]


def tipo():
    g = globals()
    d = dict(BASE)
    t = TIPOS[SEMILLA[0] // 13]
    if t:
        d.update(t)
    for k, v in d.items():
        g[k] = hx(v) if isinstance(v, str) else v


def restaurar():
    globals().update(BASE)


def piel(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            q = p.rng.random()
            p.put(x, y, ROJO_CL if q < 0.15 else ROJO_OS if q < 0.3 else ROJO)
    for _ in range(max(1, w * h // 14)):   # papilas: punto claro con sombra debajo
        x, y = u + p.rng.randrange(w), v + p.rng.randrange(max(1, h - 1))
        p.put(x, y, aclarar(ROJO_CL, 0.1))
        if y + 1 < v + h:
            p.put(x, y + 1, ROJO_OS)
    if ANILLO:   # anillos azules con centro oscuro
        for _ in range(max(1, w * h // 7)):
            x, y = u + p.rng.randrange(w), v + p.rng.randrange(h)
            p.put(x, y, ANILLO)
    if cara == 'abajo':
        for x in range(u, u + w):
            for y in range(v, v + h):
                if (x + y) % 2 == 0:
                    p.put(x, y, mezcla(ROJO, VENTOSA, 0.4))


def cabeza(p, cara, r):
    piel(p, cara, r)
    u, v, w, h = r
    if cara in ('lado_a', 'lado_b', 'frente'):
        x = u + w // 2
        p.put(x - 1, v + 1, OJO); p.put(x, v + 1, PUPILA); p.put(x + 1, v + 1, OJO)
        p.put(x, v, ROJO_OS)


def ojo(p, cara, r):
    u, v, w, h = r
    piel(p, cara, r)
    if cara in ('lado_a', 'lado_b', 'frente', 'arriba', 'detras'):
        for x in range(u, u + w):
            p.put(x, v, ROJO_OS)                 # párpado
        for x in range(u, u + w):
            for y in range(v + 1, v + h):
                p.put(x, y, OJO)
        p.put(u + w // 2, v + h // 2 + (1 if h > 2 else 0), PUPILA)
        if w > 1:
            p.put(u + w // 2 - 1, v + h // 2 + (1 if h > 2 else 0), PUPILA)


def brazo(p, cara, r):
    piel(p, cara, r)
    u, v, w, h = r
    if cara in ('frente', 'abajo'):   # cara interior con ventosas
        for y in range(v, v + h, 2):
            for x in range(u, u + w):
                p.put(x, y, VENTOSA)


def modelo():
    tipo()
    brazos = []
    for k in range(8):
        a = math.radians(k * 45 + 22.5)
        x, z = round(math.sin(a) * 2.2, 2), round(-math.cos(a) * 2.2, 2)
        yaw = -(k * 45 + 22.5)
        brazos.append(P('arm%d' % k, (x, 4, z), (-40, yaw, 0), cajas=[C((-1.5, 0, -1.5), (3, 2, 3), brazo, clave='base'), C((-1, 2, -1), (2, 3, 2), brazo, clave='brazo')], hijos=[
            P('arm%d_tip' % k, (0, 5, 0), cajas=[C((-0.5, 0, -0.5), (1, 4, 1), brazo, clave='punta'), C((-0.5, 3.5, -1.5), (1, 1, 2), brazo, clave='rizo')]),
        ]))
    cuerpo = P('body', (0, 14, 0), cajas=[
        C((-3, 0, -3), (6, 4, 6), cabeza),
        C((-3.5, -7, -2.5), (7, 7, 7), piel, clave='manto'),
        C((-3, -8.5, -1.5), (6, 2, 5), piel, clave='punta_manto'),
        C((-4.5, -0.5, -1.5), (2, 3, 3), ojo, clave='ojo'),
        C((2.5, -0.5, -1.5), (2, 3, 3), ojo, clave='ojo'),
        C((-0.5, 0.8, -3.8), (1, 1, 1), piel, clave='sifon'),
        C((-1, 3, -3.5), (2, 1, 1), piel, clave='pico'),
    ], hijos=brazos)
    return P('root', hijos=[cuerpo])
