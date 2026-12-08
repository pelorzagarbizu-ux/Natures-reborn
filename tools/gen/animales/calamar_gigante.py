"""Calamar gigante: manto largo con aletas, ojos enormes, ocho brazos con ventosas y dos tentáculos larguísimos."""
from modelo import C, P
from comun import *

ROJO = hx('9c2f2a'); ROJO_CL = hx('c04a3e'); ROJO_OS = hx('6e1e1a'); VENTOSA = hx('f0b8a0'); OJO = hx('101014'); IRIS = hx('d8d0c0')


def manto(p, cara, r):
    p.pelo(r, cara, ROJO, ROJO_CL, ROJO_OS, ruido=0.2)
    u, v, w, h = r
    for _ in range(w * h // 10):
        p.put(u + p.rng.randrange(w), v + p.rng.randrange(h), ROJO_CL)


def brazo(p, cara, r):
    p.ventosas(r, cara, ROJO, VENTOSA)


def ojo_grande(p, caras):
    for n in ('lado_a', 'lado_b'):
        u, v, w, h = caras[n]
        x0 = u + 1
        for dx in range(3):
            for dy in range(3):
                p.put(x0 + dx, v + 1 + dy, IRIS if (dx, dy) != (1, 1) else OJO)
        p.put(x0 + 1, v + 2, OJO)


def modelo():
    # orientado nadando: el manto hacia atrás (+z) y los brazos hacia delante (-z)
    cuerpo = P('body', (0, 12, 0), cajas=[
        C((-4, -4, 0), (8, 8, 16), manto),
    ], hijos=[
        P('fins', (0, 0, 13), cajas=[C((-8, -0.5, 0), (16, 1, 5), liso(ROJO_OS))]),
    ])
    cabeza = P('head', (0, 12, 0), cajas=[C((-3.5, -3.5, -5), (7, 7, 5), manto, detalle=ojo_grande)])
    brazos = []
    import math
    for i in range(8):
        a = i * math.pi / 4
        x, y = math.cos(a) * 2.2, math.sin(a) * 2.2
        brazos.append(P('arm%d' % i, (x, 12 + y, -5), (0, 0, 0), cajas=[C((-0.5, -0.5, -10), (1, 1, 10), brazo, clave='brazo')]))
    brazos.append(P('tentacle_r', (-1, 12, -5), cajas=[C((-0.5, -0.5, -18), (1, 1, 18), brazo, clave='tent'), C((-1, -1, -20), (2, 2, 3), brazo, clave='maza')]))
    brazos.append(P('tentacle_l', (1, 12, -5), cajas=[C((-0.5, -0.5, -18), (1, 1, 18), brazo, clave='tent'), C((-1, -1, -20), (2, 2, 3), brazo, clave='maza')]))
    return P('root', hijos=[cuerpo, cabeza] + brazos)
