"""Nutria (v2): cuerpo sinuoso que se ensancha hacia las caderas, cabeza ancha y plana, almohadillas de bigotes,
garganta y pecho crema, patas palmeadas y cola gruesa que se afina en tres tramos."""
from modelo import C, P
from comun import *
from pintura import pelaje, franja_vientre, mezcla

LOMO = hx('4a3220'); PARDO = hx('664530'); PARDO_CL = hx('83603f'); CREMA = hx('d7bd98'); CREMA_OS = hx('b99c78')
NARIZ = hx('20160f'); OJO = hx('0c0806'); BRILLO = hx('8a7a6a'); PATA = hx('2e2016'); BIGOTE = hx('efe8da')
PEZ = hx('8f8a6a'); PEZ_OS = hx('5f5a44'); PEZ_VI = hx('d8d2b8')


def piel(vientre=0):
    def f(p, cara, r):
        if cara == 'abajo':
            pelaje(p, r, cara, CREMA_OS if not vientre else CREMA, CREMA_OS, mechon=0.06)
            return
        pelaje(p, r, cara, LOMO if cara == 'arriba' else PARDO, PARDO_CL, mechon=0.1, densidad=0.3)
        if vientre:
            franja_vientre(p, r, cara, CREMA, vientre)
    return f


def cabeza_pinta(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, PARDO if cara != 'arriba' else LOMO, PARDO_CL, mechon=0.08)
    if cara == 'frente':
        for x0 in (u, u + w - 1):
            p.put(x0, v + 1, OJO)
        p.put(u, v, BRILLO); p.put(u + w - 1, v, BRILLO)
        for x in range(u, u + w):
            p.put(x, v + h - 1, CREMA)
    if cara in ('lado_a', 'lado_b'):
        x = u + w - 1 if cara == 'lado_a' else u
        p.put(x, v + 1, OJO)
        for xx in range(u, u + w):
            p.put(xx, v + h - 1, CREMA)


def morro(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, CREMA, CREMA_OS, mechon=0.05)
    if cara == 'frente':
        for x in range(u + 1, u + w - 1):
            p.put(x, v, NARIZ)
        p.put(u + w // 2, v + 1, NARIZ)
        for x in (u, u + w - 1):
            for y in range(v, v + h):
                if (y - v) % 2 == 1:
                    p.put(x, y, CREMA_OS)
    if cara == 'arriba':
        for x in range(u, u + w):
            p.put(x, v + h - 1, PARDO)


def pata(p, cara, r):
    pelaje(p, r, cara, PATA, PATA, mechon=0.06)
    u, v, w, h = r
    if cara == 'frente':
        for x in range(u, u + w):
            p.put(x, v + h - 1, hx('4a3a2e'))


def pez(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, PEZ_VI if cara == 'abajo' else (PEZ_OS if (x + y) % 3 == 0 else PEZ))
    if cara in ('lado_a', 'lado_b'):
        p.put(u + (w - 2 if cara == 'lado_a' else 1), v, OJO)


OCULTAR = ('fish',)


def modelo():
    cuerpo = P('body', (0, 19.5, 0), cajas=[
        C((-2.7, -2.4, -6.5), (5, 5, 5), piel(2)),          # pecho
        C((-3, -2.6, -1.5), (6, 5, 5), piel(1)),            # vientre
        C((-3.2, -2.8, 3.5), (6, 5, 4), piel(1)),           # caderas, lo más ancho
        C((-2, 1.5, -6.5), (4, 1, 4), lambda p, c, r: pelaje(p, r, c, CREMA, CREMA_OS)),   # pecho crema
    ], hijos=[
        P('tail', (0, -1, 7.5), (-8, 0, 0), cajas=[C((-2, -1.4, 0), (4, 3, 4), piel())], hijos=[
            P('tail_mid', (0, 0.2, 4), cajas=[C((-1.5, -1, 0), (3, 2, 4), piel())], hijos=[
                P('tail_tip', (0, 0.2, 4), cajas=[C((-1, -0.7, 0), (2, 1, 5), piel())]),
            ]),
        ]),
    ])
    cabeza = P('head', (0, 18.3, -6.5), cajas=[
        C((-1.8, -1.6, -1.5), (4, 4, 2), piel(1)),                                   # cuello
        C((-2.7, -1.8, -5.5), (5, 4, 4), cabeza_pinta),                              # cráneo ancho y plano
        C((-2, -0.3, -7.5), (4, 2, 2), morro),
        C((-4, 0.6, -7), (8, 2, 0), plano_recortado(BIGOTE, None, 0.35)),
        C((-1.5, 1.7, -7.2), (3, 1, 3), lambda p, c, r: pelaje(p, r, c, CREMA, CREMA)),   # barbilla
    ], hijos=[
        P('right_ear', (-2.5, -1.8, -2.5), cajas=[C((-0.5, -1, -0.5), (1, 1, 1), lambda p, c, r: pelaje(p, r, c, LOMO, LOMO), clave='oreja')]),
        P('left_ear', (2.5, -1.8, -2.5), cajas=[C((-0.5, -1, -0.5), (1, 1, 1), lambda p, c, r: pelaje(p, r, c, LOMO, LOMO), clave='oreja')]),
        P('fish', (0, 1.5, -7), (0, 90, 0), cajas=[
            C((-0.5, -1, -3), (1, 2, 6), pez),
            C((0, -1.5, 3), (0, 3, 2), color(PEZ_OS)),
        ]),
    ])
    pt = lambda n, x, z, h: P(n, (x, 24 - h, z), cajas=[
        C((-1, 0, -1), (2, h, 2), pata, clave='pata%d' % h),
        C((-1.5, h - 0.6, -2), (3, 1, 3), pata, clave='pie'),
    ])
    return P('root', hijos=[
        cuerpo, cabeza,
        pt('right_front_leg', -2, -4.5, 3), pt('left_front_leg', 2, -4.5, 3),
        pt('right_hind_leg', -2.3, 5, 3), pt('left_hind_leg', 2.3, 5, 3),
    ])
