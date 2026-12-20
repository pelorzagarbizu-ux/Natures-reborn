"""Ornitorrinco: cuerpo bajo y compacto de pelo denso y aceitoso, cabeza redondeada con ojitos, pico ancho y aplanado de
pato (gris azulado y gomoso, con fosas), cola plana de castor, patas cortas abiertas hacia los lados con pies palmeados
y un espolón en los talones traseros."""
from modelo import C, P
from comun import *
from pintura import pelaje, mezcla, oscurecer, aclarar

MAR = hx('6a4a32'); MAR_OS = hx('4a3220'); VIENTRE = hx('a58466'); PICO = hx('4d5662'); PICO_OS = hx('323943')
PICO_CL = hx('6d7784'); OJO = hx('0a0806'); PIE = hx('5a5048'); ESPOLON = hx('d9cfb4')

SEMILLA = [0]
# Aspectos: 0 pardo clásico, 1 de Tasmania (chocolate, grande), 2 rojizo, 3 leucístico (crema, pico rosado; rara)
BASE = dict(MAR='6a4a32', MAR_OS='4a3220', VIENTRE='a58466', PICO='4d5662', PICO_OS='323943', PICO_CL='6d7784', PIE='5a5048')
TIPOS = [None,
         dict(MAR='4e3626', MAR_OS='33241a', VIENTRE='86684e', PICO='3e464f', PICO_OS='282e36', PICO_CL='58626e', PIE='463e38'),
         dict(MAR='8a5636', MAR_OS='62381f', VIENTRE='c09470', PICO='55606c', PICO_OS='38404a', PICO_CL='76818e', PIE='6a5648'),
         dict(MAR='d4c2a4', MAR_OS='b09c7e', VIENTRE='ece0cc', PICO='c89a9a', PICO_OS='9c6e72', PICO_CL='dcb4b0', PIE='c0a496')]


def tipo():
    g = globals()
    d = dict(BASE)
    t = TIPOS[SEMILLA[0] // 13]
    if t:
        d.update(t)
    for k, v in d.items():
        g[k] = hx(v)


def restaurar():
    globals().update({k: hx(v) for k, v in BASE.items()})


def pelo(p, cara, r):
    pelaje(p, r, cara, MAR if cara != 'abajo' else VIENTRE, mezcla(MAR, VIENTRE, 0.5), mechon=0.1, densidad=0.3)


def cara_o(p, cara, r):
    pelo(p, cara, r)
    u, v, w, h = r
    if cara in ('lado_a', 'lado_b'):
        x = u + 1 if cara == 'lado_a' else u + w - 2
        p.put(x, v + 1, OJO)
        p.put(x, v + 2, mezcla(MAR, VIENTRE, 0.6))      # mancha clara bajo el ojo
    elif cara == 'frente':
        for x in range(u, u + w):
            p.put(x, v + h - 1, mezcla(MAR, VIENTRE, 0.5))


def pico_sup(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, PICO if p.rng.random() > 0.2 else PICO_CL)
    if cara == 'arriba':
        p.put(u + 1, v + 1, PICO_OS); p.put(u + w - 2, v + 1, PICO_OS)   # fosas nasales
        for x in range(u, u + w):
            p.put(x, v + h - 1, PICO_OS)
    elif cara == 'frente':
        for x in range(u, u + w):
            p.put(x, v + h - 1, PICO_OS)


def pico_inf(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, mezcla(PICO, PICO_CL, 0.5) if cara != 'abajo' else PICO_CL)


def escudo(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, PICO_OS if (x + y) % 2 else PICO)


def cola(p, cara, r):
    pelaje(p, r, cara, MAR_OS, MAR, mechon=0.12, densidad=0.4)
    u, v, w, h = r
    if cara == 'arriba':
        for x in range(u, u + w, 2):
            for y in range(v + 1, v + h, 2):
                p.put(x, y, mezcla(MAR_OS, MAR, 0.4))


def pie(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, PIE if (x - u) % 2 == 0 else mezcla(PIE, PICO, 0.5))


def pata(p, cara, r):
    pelaje(p, r, cara, MAR_OS, MAR, mechon=0.1)


def espolon(p, cara, r):
    p.liso(r, cara, ESPOLON)


def modelo():
    tipo()
    cuerpo = P('body', (0, 21.5, 0), cajas=[
        C((-3, -2, -4.5), (6, 4, 9), pelo, clave='torso'),
        C((-2.5, -2.5, -3), (5, 1, 6), pelo, clave='lomo'),
    ], hijos=[
        P('tail', (0, 0.5, 4.5), (6, 0, 0), cajas=[C((-3, -0.5, 0), (6, 1, 7), cola)]),
    ])
    cab = P('head', (0, 21, -4.5), cajas=[
        C((-2.5, -2, -3), (5, 4, 3), cara_o),
    ], hijos=[P('bill', (0, 0.5, -3), cajas=[
        C((-2.5, -0.5, -5), (5, 1, 5), pico_sup, clave='pico'),
        C((-2, 0.5, -4), (4, 1, 4), pico_inf, clave='mandibula'),
        C((-3, -1, -0.5), (6, 2, 1), escudo, clave='escudo'),
    ])])

    def pata_p(n, x, z, trasera=False):
        lado = -1 if x < 0 else 1
        cajas = [C((-1, 0, -1), (2, 1, 2), pata, clave='muslo'), C((-1.5, 1, -2.5), (3, 1, 4), pie, clave='pie')]
        if trasera:
            cajas.append(C((-0.5, 0, 1), (1, 1, 1), espolon, clave='espolon'))
        return P(n, (x, 22, z), (0, 0, 30 * lado), cajas=cajas)
    return P('root', hijos=[cuerpo, cab, pata_p('right_front_leg', -3.2, -3), pata_p('left_front_leg', 3.2, -3),
                            pata_p('right_hind_leg', -3.2, 3, True), pata_p('left_hind_leg', 3.2, 3, True)])
