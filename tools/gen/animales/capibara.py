"""Capibara: barril peludo marrón rojizo de pelo áspero, cabeza cuadrada con hocico romo, ojos y orejas pequeñas
en lo alto, nariz oscura, sin cola y patas cortas. Tranquilísima."""
from modelo import C, P
from comun import *
from pintura import pelaje, mezcla, oscurecer, aclarar

MAR = hx('8c5e3a'); MAR_OS = hx('623f25'); MAR_CL = hx('a87650'); HOCICO = hx('3b2a20'); OJO = hx('120c08')
PATA = hx('4a3122')

SEMILLA = [0]
# Aspectos: 0 común (pardo rojizo), 1 dorada (llanera), 2 gris (veterana, canosa y mayor), 3 leucística (crema, rara)
BASE = dict(MAR='8c5e3a', MAR_OS='623f25', MAR_CL='a87650', HOCICO='3b2a20', OJO='120c08', PATA='4a3122')
TIPOS = [None,
         dict(MAR='b08a4c', MAR_OS='7e5c30', MAR_CL='d0aa68', HOCICO='4a3626', PATA='6a4a30'),
         dict(MAR='75685c', MAR_OS='504640', MAR_CL='948678', HOCICO='342a26', PATA='3c322c'),
         dict(MAR='d8c4a2', MAR_OS='b49c78', MAR_CL='ecdcc0', HOCICO='a08068', PATA='a8906e', OJO='5a2020')]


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
    pelaje(p, r, cara, MAR if cara != 'abajo' else MAR_OS, mezcla(MAR, MAR_CL, 0.4), mechon=0.18, densidad=0.4)


def cabeza(p, cara, r):
    pelaje(p, r, cara, MAR, MAR_CL, mechon=0.12, densidad=0.3)
    u, v, w, h = r
    if cara in ('lado_a', 'lado_b'):
        x = u + 2 if cara == 'lado_a' else u + w - 3
        p.put(x, v + 1, OJO); p.put(x, v + 2, MAR_OS)


def hocico(p, cara, r):
    p.liso(r, cara, mezcla(MAR, HOCICO, 0.3))
    u, v, w, h = r
    if cara == 'frente':
        for x in range(u + 1, u + w - 1):
            for y in range(v, v + 2):
                p.put(x, y, HOCICO)
        p.put(u + 1, v + 1, hx('140e0a')); p.put(u + w - 2, v + 1, hx('140e0a'))
        for x in range(u + 1, u + w - 1):
            p.put(x, v + h - 1, MAR_OS)


def mejilla(p, cara, r):
    p.liso(r, cara, mezcla(MAR, MAR_CL, 0.3))


def oreja(p, cara, r):
    pelaje(p, r, cara, MAR_OS, HOCICO)


def pata(p, cara, r):
    pelaje(p, r, cara, MAR_OS, PATA, mechon=0.05)


OJOS = dict(modo='lado', iris='c8a050', desde=1)


def barriga(p, cara, r):
    pelaje(p, r, cara, mezcla(MAR, MAR_CL, 0.5), MAR, mechon=0.14, densidad=0.3)


def lomo_f(p, cara, r):
    pelaje(p, r, cara, MAR_OS, MAR, mechon=0.2, densidad=0.4)


def mandibula(p, cara, r):
    pelaje(p, r, cara, mezcla(MAR_CL, HOCICO, 0.15), MAR_CL, mechon=0.05)


def morrillo(p, cara, r):
    p.liso(r, cara, mezcla(HOCICO, MAR_OS, 0.4))


def dedos(p, cara, r):
    p.liso(r, cara, HOCICO)


def pie(p, cara, r):
    pelaje(p, r, cara, PATA, HOCICO, mechon=0.05)


def modelo():
    tipo()
    cuerpo = P('body', (0, 15, 0), cajas=[
        C((-4.5, -5, -8), (9, 9, 15), pelo, clave='tronco'),
        C((-4, -4.5, 7), (8, 8, 2), pelo, clave='grupa'),
        C((-4, -5.8, -6), (8, 1, 12), lomo_f, clave='lomo'),
        C((-5, -3, -5), (10, 6, 10), pelo, clave='costado', inflar=0.1),
        C((-4, 4, -6), (8, 1, 12), barriga, clave='barriga'),
        C((-5.6, -2, -7), (1, 5, 4), pelo, clave='hombro'),
        C((4.6, -2, -7), (1, 5, 4), pelo, clave='hombro'),
        C((-5.6, -2, 3), (1, 5, 4), pelo, clave='cadera'),
        C((4.6, -2, 3), (1, 5, 4), pelo, clave='cadera'),
    ])
    cab = P('head', (0, 12, -7), cajas=[
        C((-3, -3, -8), (6, 6, 8), cabeza, clave='craneo'),
        C((-2.5, -2, -10), (5, 5, 2), hocico, clave='hocico'),
        C((-1, -4.1, -9.5), (2, 1, 2), morrillo, clave='morrillo'),
        C((-2, -3.6, -9), (4, 1, 6), cabeza, clave='puente'),
        C((-3.4, -0.5, -6.5), (1, 3, 4), mejilla, clave='mejilla'),
        C((2.4, -0.5, -6.5), (1, 3, 4), mejilla, clave='mejilla'),
    ], hijos=[
        P('right_ear', (-2.6, -3, -1), cajas=[C((-1, -1, -0.5), (2, 1, 1), oreja, clave='oreja')]),
        P('left_ear', (2.6, -3, -1), cajas=[C((-1, -1, -0.5), (2, 1, 1), oreja, clave='oreja')]),
    ])
    pierna = lambda n, x, z: P(n, (x, 19, z), cajas=[C((-1.5, 0, -1.5), (3, 3, 3), pata, clave='brazo'),
                                                     C((-1, 3, -1), (2, 1, 2), pata, clave='cana'),
                                                     C((-1.5, 4, -2.5), (3, 1, 4), pie, clave='pie'),
                                                     C((-1.5, 4, -3.5), (3, 1, 1), dedos, clave='dedos')])
    return P('root', hijos=[cuerpo, cab, pierna('right_front_leg', -3, -5), pierna('left_front_leg', 3, -5),
                            pierna('right_hind_leg', -3, 5), pierna('left_hind_leg', 3, 5)])
