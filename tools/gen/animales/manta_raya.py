"""Manta raya gigante: cuerpo plano en rombo, negro azulado por arriba con dos manchas blancas en los 'hombros',
vientre blanco con pequeñas manchas oscuras únicas, aletas pectorales enormes en dos tramos (para aletear),
aletas cefálicas (los 'cuernos') a los lados de la boca ancha, ojos a los lados y una cola fina y corta."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar

NEGRO = hx('1e2430'); NEGRO_CL = hx('2c3442'); BLANCO = hx('eef0f0'); GRIS = hx('9aa4ae'); MANCHA = hx('3a4250')
OJO = hx('050608'); BOCA = hx('4a3a44')


def lomo(manchas_hombro=False):
    def f(p, cara, r):
        u, v, w, h = r
        for x in range(u, u + w):
            for y in range(v, v + h):
                if cara == 'abajo':
                    c = BLANCO if p.rng.random() > 0.05 else MANCHA
                elif cara == 'arriba':
                    c = NEGRO if p.rng.random() > 0.15 else NEGRO_CL
                else:
                    c = mezcla(NEGRO, GRIS, 0.3)
                p.put(x, y, c)
        if manchas_hombro and cara == 'arriba':
            # dos manchas blancas en forma de 'V' hacia delante
            for lado in (0, 1):
                for k in range(3):
                    x = (u + 1 + k) if lado == 0 else (u + w - 2 - k)
                    for y in range(v + h - 4 - k, v + h - 1 - k):
                        if v <= y < v + h:
                            p.put(x, y, mezcla(BLANCO, GRIS, 0.2))
    return f


def cabeza_p(p, cara, r):
    lomo()(p, cara, r)
    u, v, w, h = r
    if cara == 'frente':
        for x in range(u + 1, u + w - 1):
            p.put(x, v + h - 1, BOCA)
    elif cara in ('lado_a', 'lado_b'):
        x = u + w - 2 if cara == 'lado_a' else u + 1
        p.put(x, v, OJO)


def aleta(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            if cara == 'abajo':
                c = BLANCO if p.rng.random() > 0.04 else MANCHA
                # borde negro por debajo (la punta de las aletas)
                if (x - u) in (0, w - 1) or (y - v) in (0, h - 1):
                    c = mezcla(BLANCO, NEGRO, 0.6)
            elif cara == 'arriba':
                c = NEGRO if p.rng.random() > 0.15 else NEGRO_CL
            else:
                c = NEGRO
            p.put(x, y, c)


def cuerno(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, NEGRO_CL if cara != 'abajo' else GRIS)


def cola(p, cara, r):
    p.liso(r, cara, NEGRO)


def modelo():
    cuerpo = P('body', (0, 21, 0), cajas=[
        C((-5, -1.5, -6), (10, 3, 12), lomo(True)),
    ], hijos=[
        P('head', (0, 0.5, -6), cajas=[C((-4, -1.5, -2), (8, 2, 2), cabeza_p)], hijos=[
            P('right_horn', (-3.5, 0, -2), (0, 15, 0), cajas=[C((-1, -0.5, -3), (1, 1, 3), cuerno, clave='cuerno')]),
            P('left_horn', (3.5, 0, -2), (0, -15, 0), cajas=[C((0, -0.5, -3), (1, 1, 3), cuerno, clave='cuerno')]),
        ]),
        P('right_wing', (-5, 0, 0), cajas=[C((-7, -1, -6), (7, 1, 11), aleta, clave='ala')], hijos=[
            P('right_wing_tip', (-7, 0, -1), (0, 28, 0), cajas=[C((-6, -0.5, -3), (6, 1, 5), aleta, clave='punta')]),
        ]),
        P('left_wing', (5, 0, 0), cajas=[C((0, -1, -6), (7, 1, 11), aleta, clave='ala')], hijos=[
            P('left_wing_tip', (7, 0, -1), (0, -28, 0), cajas=[C((0, -0.5, -3), (6, 1, 5), aleta, clave='punta')]),
        ]),
        P('tail', (0, 0, 6), cajas=[C((-0.5, -0.5, 0), (1, 1, 8), cola)]),
    ])
    return P('root', hijos=[cuerpo])
