"""Dragón de Komodo: cuerpo macizo y bajo, piel arrugada de escamas pequeñas, cuello largo con papada, cabeza de hocico
largo con párpados pesados, lengua amarilla bífida, patas fuertes con garras largas y cola gruesa que se afila."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar
from pinceles2 import placas, arrugas

PIEL = hx('5d5a45'); PIEL_CL = hx('726e56'); PIEL_OS = hx('46432f'); VIENTRE = hx('8a8466'); LENGUA = hx('e2c84a')
OJO = hx('d8a020'); GARRA = hx('2a2620'); DIENTE = hx('e6e0c4'); BOCA = hx('b8806a'); MANCHA = None; BANDA = None

SEMILLA = [0]
# Aspectos: 0 de la isla de Komodo (gris pardo), 1 de Rinca (rojizo), 2 varano de agua (oscuro con motas amarillas),
# 3 varano arborícola esmeralda (verde, muy pequeño y raro)
BASE = dict(PIEL=PIEL, PIEL_CL=PIEL_CL, PIEL_OS=PIEL_OS, VIENTRE=VIENTRE, OJO=OJO, GARRA=GARRA, MANCHA=None, BANDA=None)
TIPOS = [None,
         dict(PIEL='7a5a3c', PIEL_CL='94704a', PIEL_OS='56402a', VIENTRE='b09470', OJO='c8741c'),
         dict(PIEL='2e3128', PIEL_CL='45493a', PIEL_OS='1c1e17', VIENTRE='7a7456', OJO='caa42a', MANCHA='d8c35a'),
         dict(PIEL='3f9a4a', PIEL_CL='5cb860', PIEL_OS='2a6e36', VIENTRE='9ccf8a', OJO='e8b020', GARRA='6a5a3a', BANDA='2a6e36')]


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


def piel(arruga=True):
    def f(p, cara, r):
        u, v, w, h = r
        if cara == 'abajo':
            placas(p, r, cara, VIENTRE, mezcla(VIENTRE, PIEL_OS, 0.35), None, tam=2, semilla=u)
            return
        placas(p, r, cara, PIEL, PIEL_OS, PIEL_CL, tam=2, semilla=u + v)
        if arruga and cara in ('lado_a', 'lado_b', 'arriba'):
            arrugas(p, r, cara, PIEL, PIEL_OS, PIEL_CL, densidad=0.25, semilla=u)
        if MANCHA and cara in ('lado_a', 'lado_b', 'arriba'):
            for _ in range(max(1, w * h // 9)):
                p.put(u + p.rng.randrange(w), v + p.rng.randrange(max(1, h - 1)), MANCHA)
        if BANDA and cara in ('lado_a', 'lado_b', 'arriba') and w >= 3:
            for x in range(u, u + w):
                if (x - u) % 4 == 0:
                    for y in range(v, v + h - (1 if cara != 'arriba' else 0)):
                        p.put(x, y, BANDA)
        if cara in ('lado_a', 'lado_b') and h >= 3:   # el flanco se aclara hacia la barriga
            for x in range(u, u + w):
                p.put(x, v + h - 1, mezcla(PIEL, VIENTRE, 0.55))
    return f


def papada(p, cara, r):
    u, v, w, h = r
    if cara in ('lado_a', 'lado_b', 'frente', 'detras', 'abajo'):
        placas(p, r, cara, VIENTRE, mezcla(VIENTRE, PIEL_OS, 0.4), None, tam=2, semilla=u)
        for x in range(u, u + w, 2):
            p.put(x, v, mezcla(VIENTRE, PIEL_OS, 0.5))   # pliegues de la garganta
    else:
        piel()(p, cara, r)


def craneo(p, cara, r):
    piel(False)(p, cara, r)
    u, v, w, h = r
    if cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, mezcla(PIEL, DIENTE, 0.25) if (x - u) % 2 == 0 else PIEL_OS)   # comisura y labio


def hocico(p, cara, r):
    piel(False)(p, cara, r)
    u, v, w, h = r
    if cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, DIENTE if (x - u) % 2 == 0 else PIEL_OS)   # dientes superiores
    elif cara == 'frente':
        p.put(u, v, PIEL_OS); p.put(u + w - 1, v, PIEL_OS)   # fosas nasales


def mandibula(p, cara, r):
    u, v, w, h = r
    if cara == 'arriba':   # interior de la boca
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, BOCA)
        for y in range(v, v + h, 2):
            p.put(u, y, DIENTE); p.put(u + w - 1, y, DIENTE)
    else:
        placas(p, r, cara, VIENTRE, mezcla(VIENTRE, PIEL_OS, 0.4), None, tam=2, semilla=u)
        if cara in ('lado_a', 'lado_b'):
            for x in range(u + 1, u + w, 2):
                p.put(x, v, DIENTE)


def parpado(p, cara, r):
    u, v, w, h = r
    piel(False)(p, cara, r)
    if cara in ('lado_a', 'lado_b'):
        p.put(u + w // 2, v + h - 1, PIEL_OS)


def garra(p, cara, r):
    p.liso(r, cara, GARRA)


def pata(p, cara, r):
    piel(False)(p, cara, r)


OJOS = dict(modo='lado', iris='e8c830', desde=1, fila=0)


def modelo():
    tipo()
    cuerpo = P('body', (0, 19.5, 0), cajas=[
        C((-3, -2, -8), (6, 4, 16), piel()),
        C((-3.5, -2.5, -8), (7, 5, 7), piel()),               # pecho ancho
        C((-3.5, -2.5, 1), (7, 5, 7), piel()),                # grupa
        C((-1.5, -2.9, -7), (3, 1, 14), piel(False), clave='lomo'),
        C((-4.1, -1.5, -7), (1, 3, 4), piel(False), clave='hombro'), C((3.1, -1.5, -7), (1, 3, 4), piel(False), clave='hombro'),
        C((-4.1, -1.5, 3), (1, 3, 4), piel(False), clave='cadera'), C((3.1, -1.5, 3), (1, 3, 4), piel(False), clave='cadera'),
    ], hijos=[
        P('tail', (0, -0.5, 8), (-5, 0, 0), cajas=[C((-2.5, -1.5, 0), (5, 4, 9), piel())], hijos=[
            P('tail_tip', (0, 0.5, 9), (5, 0, 0), cajas=[C((-1.5, -1, 0), (3, 3, 10), piel())]),
        ]),
    ])
    cabeza = P('neck', (0, 19, -8), cajas=[
        C((-2, -2, -4), (4, 4, 4), piel()),
        C((-2, 1.5, -3.5), (4, 2, 3), papada, clave='papada'),
    ], hijos=[
        P('head', (0, 0, -4), cajas=[
            C((-2.5, -2, -5), (5, 3, 5), craneo, detalle=ojos_lado(OJO, desde_frente=2, fila=0)),
            C((-1.5, -1.5, -9), (3, 2, 4), hocico),
            C((-2.5, -2.8, -4), (1, 1, 2), parpado, clave='ceja'), C((1.5, -2.8, -4), (1, 1, 2), parpado, clave='ceja'),
            C((-1, -2.1, -8.6), (2, 1, 1), hocico, clave='narinas'),
        ], hijos=[
            P('jaw', (0, 1, -1), cajas=[C((-2, 0, -7), (4, 1, 7), mandibula)]),
            P('tongue', (0, 0.5, -9), cajas=[C((-0.5, 0, -3), (1, 0, 3), color(LENGUA)), C((-1, 0, -5), (1, 0, 2), color(LENGUA)),
                                              C((0, 0, -5), (1, 0, 2), color(LENGUA))]),
        ]),
    ])

    def pata_l(n, x, z):
        s = 1 if x > 0 else -1
        return P(n, (x, 20, z), (0, 0, s * -35), cajas=[
            C((-1.5, 0, -1.5), (3, 3, 3), pata, clave='muslo'),
            C((-1, 2.5, -1), (2, 2, 2), pata, clave='pierna'),
            C((-1.5, 3.5, -2.5), (1, 1, 3), pata, clave='dedo'), C((-0.5, 3.5, -3), (1, 1, 3), pata, clave='dedo'), C((0.5, 3.5, -2.5), (1, 1, 3), pata, clave='dedo'),
            C((-1.5, 3.5, -3.5), (1, 1, 1), garra, clave='garra'), C((-0.5, 3.5, -4), (1, 1, 1), garra, clave='garra'), C((0.5, 3.5, -3.5), (1, 1, 1), garra, clave='garra'),
        ])
    return P('root', hijos=[
        cuerpo, cabeza,
        pata_l('right_front_leg', -3.5, -5), pata_l('left_front_leg', 3.5, -5),
        pata_l('right_hind_leg', -3.5, 5), pata_l('left_hind_leg', 3.5, 5),
    ])
