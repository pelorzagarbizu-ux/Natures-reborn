"""Pulpo común: manto bulboso rojo anaranjado con textura de papilas, ojos grandes con pupila horizontal
y ocho brazos de dos tramos con ventosas claras por debajo. Se camufla tomando el color del fondo."""
import math
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar

ROJO = hx('c4553a'); ROJO_OS = hx('8e3424'); ROJO_CL = hx('dd7a58'); VENTOSA = hx('f0c6aa'); OJO = hx('e8d27a')
PUPILA = hx('140a06')


def piel(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            q = p.rng.random()
            p.put(x, y, ROJO_CL if q < 0.15 else ROJO_OS if q < 0.3 else ROJO)


def cabeza(p, cara, r):
    piel(p, cara, r)
    u, v, w, h = r
    if cara in ('lado_a', 'lado_b'):
        x = u + w // 2
        p.put(x - 1, v + 1, OJO); p.put(x, v + 1, PUPILA); p.put(x + 1, v + 1, OJO)
        p.put(x, v, ROJO_OS)


def brazo(p, cara, r):
    piel(p, cara, r)
    u, v, w, h = r
    if cara in ('frente',):   # cara interior con ventosas
        for y in range(v, v + h, 2):
            for x in range(u, u + w):
                p.put(x, y, VENTOSA)


def modelo():
    brazos = []
    for k in range(8):
        a = math.radians(k * 45 + 22.5)
        x, z = round(math.sin(a) * 2.2, 2), round(-math.cos(a) * 2.2, 2)
        yaw = -(k * 45 + 22.5)
        brazos.append(P('arm%d' % k, (x, 4, z), (-40, yaw, 0), cajas=[C((-1, 0, -1), (2, 4, 2), brazo, clave='brazo')], hijos=[
            P('arm%d_tip' % k, (0, 4, 0), cajas=[C((-0.5, 0, -0.5), (1, 5, 1), brazo, clave='punta'), C((-0.5, 4.5, -1.5), (1, 1, 2), brazo, clave='rizo')]),
        ]))
    cuerpo = P('body', (0, 14, 0), cajas=[
        C((-3, 0, -3), (6, 4, 6), cabeza),
        C((-3.5, -7, -2.5), (7, 7, 7), piel, clave='manto'),
        C((-3, -8.5, -1.5), (6, 2, 5), piel, clave='punta_manto'),
        C((-3.8, 0.5, -1), (1, 2, 2), cabeza, clave='ojo'),
        C((2.8, 0.5, -1), (1, 2, 2), cabeza, clave='ojo'),
        C((2.6, 1.5, 1.5), (1, 1, 2), piel, clave='sifon'),
    ], hijos=brazos)
    return P('root', hijos=[cuerpo])
