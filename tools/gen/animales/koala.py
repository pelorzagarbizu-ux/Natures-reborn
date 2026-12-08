"""Koala: cuerpo redondo gris, cabeza grande, orejas peludas blancas y una nariz negra enorme."""
from modelo import C, P
from comun import *

GRIS = hx('8e9296'); GRIS_CL = hx('a9adb0'); GRIS_OS = hx('6c7074'); BLANCO = hx('eeece6')
NARIZ = hx('1e1e22'); OJO = hx('141416'); GARRA = hx('2e2a28')


def oreja(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            borde = x in (u, u + w - 1) or y == v
            p.put(x, y, BLANCO if borde or p.rng.random() < 0.3 else GRIS_CL)


def modelo():
    cuerpo = P('body', (0, 16, 0), cajas=[
        C((-4, -4, -4.5), (8, 8, 9), pelo(GRIS, GRIS_CL, GRIS_OS)),
    ])
    cabeza = P('head', (0, 12, -4.5), cajas=[
        C((-4, -3.5, -5.5), (8, 7, 6), pelo(GRIS, GRIS_CL, GRIS_OS),
          detalle=juntar(ojos_frente(OJO, sep=1, fila=2), lambda p, c: [p.put(x, c['frente'][1] + c['frente'][3] - 1, BLANCO) for x in range(c['frente'][0] + 2, c['frente'][0] + 6)])),
        C((-1.5, -1, -7), (3, 4, 2), liso(NARIZ)),
    ], hijos=[
        P('right_ear', (-4, -3, -2.5), (0, 0, -15), cajas=[C((-3, -2.5, -0.5), (4, 4, 1), oreja, clave='oreja')]),
        P('left_ear', (4, -3, -2.5), (0, 0, 15), cajas=[C((-1, -2.5, -0.5), (4, 4, 1), oreja, clave='oreja')]),
    ])

    def pata_p(p, cara, r):
        p.pelo(r, cara, GRIS_OS, ruido=0.1)
        u, v, w, h = r
        if cara == 'frente':
            for x in range(u, u + w, 1):
                p.put(x, v + h - 1, GARRA)

    pata = lambda n, x, z: P(n, (x, 19, z), cajas=[C((-1.5, 0, -1.5), (3, 5, 3), pata_p, clave='pata')])
    return P('root', hijos=[
        cuerpo, cabeza,
        pata('right_front_leg', -2.5, -3), pata('left_front_leg', 2.5, -3),
        pata('right_hind_leg', -2.5, 3), pata('left_hind_leg', 2.5, 3),
    ])
