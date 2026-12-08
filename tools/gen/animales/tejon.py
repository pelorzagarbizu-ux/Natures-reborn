"""Tejón (v2, más alargado): cuerpo largo y bajo en forma de cuña, pelaje gris plateado entrecano, patas y vientre negros,
cabeza afilada blanca con dos franjas negras que van del hocico a las orejas, orejas con borde blanco y uñas largas."""
from modelo import C, P
from comun import *
from pintura import pelaje, mezcla, oscurecer, aclarar

GRIS = hx('8d8984'); GRIS_CL = hx('b3afa8'); GRIS_OS = hx('5f5b57'); NEGRO = hx('1a1a1c'); NEGRO_CL = hx('2c2c30')
BLANCO = hx('f2f1ec'); BLANCO_OS = hx('d6d4cc'); UNA = hx('d8cfba'); OJO = hx('050505'); NARIZ = hx('101012')


def entrecano(vientre=True):
    """Pelos con punta negra y blanca sobre gris: aspecto plateado."""
    def f(p, cara, r):
        u, v, w, h = r
        if cara == 'abajo':
            pelaje(p, r, cara, NEGRO, NEGRO_CL)
            return
        pelaje(p, r, cara, GRIS if cara != 'arriba' else mezcla(GRIS, GRIS_CL, 0.3), GRIS_OS, mechon=0.1, densidad=0.2)
        for _ in range((w * h) // 3):
            x, y = u + p.rng.randrange(w), v + p.rng.randrange(h)
            p.put(x, y, NEGRO_CL if p.rng.random() < 0.45 else GRIS_CL)
        if vientre and cara in ('lado_a', 'lado_b', 'frente', 'detras'):
            for x in range(u, u + w):
                n = 1 + (p.rng.random() < 0.5)
                for y in range(v + h - n, v + h):
                    p.put(x, y, NEGRO)
    return f


def cabeza_pinta(cara_pos):
    """cara_pos: 'craneo' u 'hocico'. Blanco con dos franjas negras longitudinales."""
    def f(p, cara, r):
        u, v, w, h = r
        if cara == 'abajo':
            pelaje(p, r, cara, NEGRO, NEGRO)
            return
        pelaje(p, r, cara, BLANCO, BLANCO_OS, mechon=0.04)
        if cara == 'arriba':
            # dos franjas negras a lo largo, blanco en el centro y en los bordes
            for y in range(v, v + h):
                for x in (u + 1, u + w - 2):
                    p.put(x, y, NEGRO)
                    if w >= 5:
                        p.put(x + (1 if x == u + 1 else -1), y, NEGRO_CL if p.rng.random() < 0.3 else BLANCO)
        elif cara == 'frente':
            for y in range(v, v + h):
                for x in (u + 1, u + w - 2):
                    p.put(x, y, NEGRO)
            if cara_pos == 'craneo':
                p.put(u + 1, v + 2, OJO); p.put(u + w - 2, v + 2, OJO)
        elif cara in ('lado_a', 'lado_b'):
            for x in range(u, u + w):
                for y in range(v, v + h - 1):
                    p.put(x, y, NEGRO)
                p.put(x, v + h - 1, BLANCO)
            if cara_pos == 'craneo':
                x = u + w - 2 if cara == 'lado_a' else u + 1
                p.put(x, v + 1, hx('3a3a40'))
        elif cara == 'detras':
            pelaje(p, r, cara, GRIS, GRIS_OS)
    return f


def nariz(p, cara, r):
    pelaje(p, r, cara, NARIZ, NARIZ)
    if cara == 'frente':
        u, v, w, h = r
        p.put(u, v, hx('3a3a40')); p.put(u + w - 1, v, hx('3a3a40'))


def pata(p, cara, r):
    pelaje(p, r, cara, NEGRO, NEGRO_CL, mechon=0.06)
    u, v, w, h = r
    if cara == 'frente':
        for x in range(u, u + w):
            p.put(x, v + h - 1, UNA)


def oreja(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, NEGRO, NEGRO)
    for x in range(u, u + w):
        p.put(x, v, BLANCO)


def modelo():
    cuerpo = P('body', (0, 19.5, 0), cajas=[
        C((-3, -2.8, -8), (6, 5, 5), entrecano()),           # hombros
        C((-3.6, -3.1, -3), (7, 6, 6), entrecano()),         # tronco ancho
        C((-3.4, -2.9, 3), (7, 5, 5), entrecano()),          # caderas
        C((-3.8, -3.3, -1), (8, 2, 6), entrecano(False)),    # pelaje más largo de los costados
    ], hijos=[
        P('tail', (0, -2, 8), (15, 0, 0), cajas=[C((-1.5, -0.5, 0), (3, 2, 3), entrecano(False))]),
    ])
    cabeza = P('head', (0, 19, -8), cajas=[
        C((-2.5, -2.2, -4), (5, 4, 4), cabeza_pinta('craneo')),
        C((-1.5, -1.2, -7), (3, 3, 3), cabeza_pinta('hocico')),
        C((-1, -0.7, -8), (2, 1.5, 1), nariz),
        C((-2, 1.5, -4), (4, 1, 3), lambda p, c, r: pelaje(p, r, c, NEGRO, NEGRO)),   # garganta negra
    ], hijos=[
        P('right_ear', (-2.2, -2, -1), (0, 0, -20), cajas=[C((-0.5, -1, -0.5), (1, 1, 1), oreja, clave='oreja')]),
        P('left_ear', (2.2, -2, -1), (0, 0, 20), cajas=[C((-0.5, -1, -0.5), (1, 1, 1), oreja, clave='oreja')]),
    ])
    pt = lambda n, x, z, larga: P(n, (x, 21, z), cajas=[
        C((-1, 0, -1), (2, 3, 2), pata, clave='pata'),
        C((-1.3, 2.4, -2 if larga else -1.6), (3, 1, 3), pata, clave='mano' if larga else 'pie'),
    ])
    return P('root', hijos=[
        cuerpo, cabeza,
        pt('right_front_leg', -2.2, -5.5, True), pt('left_front_leg', 2.2, -5.5, True),
        pt('right_hind_leg', -2.4, 5.5, False), pt('left_hind_leg', 2.4, 5.5, False),
    ])
