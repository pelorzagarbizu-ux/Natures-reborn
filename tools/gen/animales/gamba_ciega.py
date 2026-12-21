"""Gamba ciega de cueva: translúcida y rosada, sin ojos (solo muñones pálidos), con antenas larguísimas, pinzas finas,
abdomen segmentado que se curva, pleópodos y abanico de cola con urópodos. Se mueve como un pez (cuerpo + cola)."""
from modelo import C, P
from comun import hx, mezcla, oscurecer, aclarar

CUERPO = hx('f0cfc6')
SOMBRA = hx('d8a8a0')
VENA = hx('c07a74')
ORGANO = hx('d88a58')
PATA = hx('f8e0da')
JUNTA = hx('e0b4ac')
PUNTA = hx('e8a090')


def caparazon(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            c = CUERPO if p.rng.random() > 0.25 else mezcla(CUERPO, SOMBRA, 0.45)
            if cara == 'arriba':
                if x == u + w // 2:
                    c = VENA
                if y == v + h // 2 and x != u + w // 2:
                    c = ORGANO                    # el hígado se ve a través
            if cara in ('lado_a', 'lado_b'):
                if y == v + h - 1:
                    c = SOMBRA
                if y == v + h // 3:
                    c = mezcla(c, JUNTA, 0.6)    # surco cervical
            p.put(x, y, c)


def segmento(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            c = CUERPO if p.rng.random() > 0.3 else mezcla(CUERPO, SOMBRA, 0.4)
            if cara == 'arriba' and x == u + w // 2:
                c = VENA                           # intestino
            if cara in ('lado_a', 'lado_b') and (x in (u, u + w - 1)):
                c = JUNTA                          # junta del segmento
            if cara in ('lado_a', 'lado_b') and y == v + h - 1:
                c = SOMBRA
            p.put(x, y, c)


def fino(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, mezcla(PATA, SOMBRA, 0.3) if (x + y) % 2 else PATA)


def antena(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, mezcla(PATA, PUNTA, 0.35) if (x + y) % 3 == 0 else PATA)


def pinza(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, PUNTA if (x + y) % 4 == 0 else mezcla(PATA, JUNTA, 0.4))


def abanico(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            c = mezcla(CUERPO, SOMBRA, 0.35) if (x + y) % 3 == 0 else aclarar(CUERPO, 0.05)
            if x == u + w - 1 or y == v + h - 1:
                c = PUNTA                          # borde teñido
            p.put(x, y, c)


def modelo():
    cajas = [
        C((-1, -2, -4), (2, 3, 4), caparazon, clave='cefalotorax'),
        C((-1, -3, -6), (2, 1, 2), fino, clave='rostro'),
        C((0, -4, -5), (1, 1, 1), pinza, clave='diente'),
        C((-1, -1, -5), (1, 1, 1), fino, clave='muñon'),          # sin ojos: solo el muñón pálido
        C((0, -1, -5), (1, 1, 1), fino, clave='muñon'),
        C((-1, 0, -8), (1, 1, 3), antena, clave='antenula'),
        C((0, 0, -8), (1, 1, 3), antena, clave='antenula'),
        C((-1, -1, -13), (1, 1, 8), antena, clave='antena'),
        C((0, -1, -13), (1, 1, 8), antena, clave='antena'),
        C((-2, 0, -6), (1, 1, 3), pinza, clave='pinza'),
        C((1, 0, -6), (1, 1, 3), pinza, clave='pinza'),
        C((-1, -1, 0), (2, 3, 2), segmento, clave='abd1'),
        C((-1, 0, 2), (2, 3, 2), segmento, clave='abd2'),
        C((-1, 1, 4), (2, 3, 2), segmento, clave='abd3'),
        C((-2, 3, 0), (1, 1, 1), fino, clave='pleo'),
        C((1, 3, 0), (1, 1, 1), fino, clave='pleo'),
        C((-2, 3, 2), (1, 1, 1), fino, clave='pleo'),
        C((1, 3, 2), (1, 1, 1), fino, clave='pleo'),
        C((-2, 1, -3), (1, 2, 1), fino, clave='pata'),
        C((1, 1, -3), (1, 2, 1), fino, clave='pata'),
        C((-2, 1, -2), (1, 2, 1), fino, clave='pata'),
        C((1, 1, -2), (1, 2, 1), fino, clave='pata'),
        C((-2, 1, -1), (1, 2, 1), fino, clave='pata'),
        C((1, 1, -1), (1, 2, 1), fino, clave='pata'),
    ]
    cola = P('tail_fin', (0, 3, 6), cajas=[
        C((-1, 0, 0), (2, 1, 2), abanico, clave='telson'),
        C((-3, 0, 0), (2, 1, 3), abanico, clave='uropodo'),
        C((1, 0, 0), (2, 1, 3), abanico, clave='uropodo')])
    return P('root', hijos=[P('body', (0, 20, 0), cajas=cajas, hijos=[cola])])
