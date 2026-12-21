"""Gamba ciega de cueva: translúcida y rosada, sin ojos, con antenas largas y rostro puntiagudo. Se mueve como un pez (cuerpo + abanico de cola)."""
from modelo import C, P
from comun import hx, mezcla, oscurecer, aclarar

CUERPO = hx('f0cfc6')
SOMBRA = hx('d8a8a0')
VENA = hx('c88a84')
PATA = hx('f8e0da')


def cuerpo(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            c = CUERPO if p.rng.random() > 0.25 else mezcla(CUERPO, SOMBRA, 0.5)
            if cara == 'arriba' and x == u + w // 2:
                c = VENA                      # el intestino se ve a través
            if cara in ('lado_a', 'lado_b') and y == v + h - 1:
                c = SOMBRA
            p.put(x, y, c)


def fino(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, mezcla(PATA, SOMBRA, 0.3) if (x + y) % 2 else PATA)


def abanico(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, mezcla(CUERPO, SOMBRA, 0.35) if (x + y) % 3 == 0 else aclarar(CUERPO, 0.05))


def modelo():
    cajas = [
        C((-1, -2, -3), (2, 3, 3), cuerpo, clave='cefalotorax'),
        C((-1, -3, -5), (2, 1, 2), fino, clave='rostro'),
        C((-1, -1, 0), (2, 2, 2), cuerpo, clave='abd1'),
        C((-1, 0, 2), (2, 2, 2), cuerpo, clave='abd2'),
        C((-1, -1, -8), (1, 1, 5), fino, clave='antena'),
        C((0, -1, -8), (1, 1, 5), fino, clave='antena'),
        C((-2, 1, -2), (1, 2, 1), fino, clave='pata'),
        C((1, 1, -2), (1, 2, 1), fino, clave='pata'),
        C((-2, 1, 0), (1, 2, 1), fino, clave='pata'),
        C((1, 1, 0), (1, 2, 1), fino, clave='pata'),
    ]
    cola = P('tail_fin', (0, 2, 4), cajas=[
        C((-2, -1, 0), (4, 1, 2), abanico, clave='abanico')])
    return P('root', hijos=[P('body', (0, 21, 0), cajas=cajas, hijos=[cola])])
