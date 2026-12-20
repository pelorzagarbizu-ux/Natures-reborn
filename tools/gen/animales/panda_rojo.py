"""Panda rojo: pelaje rojo óxido con el lomo más claro, vientre, pecho y patas negro parduzco, cara redonda con hocico,
mejillas y cejas blancas y una 'lágrima' rojiza bajo cada ojo, orejas grandes con el interior blanco, y cola larguísima
y espesa con anillos alternos óxido y crema anaranjada y la punta oscura."""
from modelo import C, P
from comun import *
from pintura import pelaje, mezcla, oscurecer, aclarar
from pinceles2 import anillos

OXIDO = hx('c4561c'); OXIDO_OS = hx('92380e'); OXIDO_CL = hx('dc7a34'); NEGRO = hx('2a1610'); NEGRO_CL = hx('43261a')
BLANCO = hx('f4ece0'); CREMA = hx('e9a866'); LAGRIMA = hx('a8461c'); NARIZ = hx('17100c'); OJO = hx('0b0705')

SEMILLA = [0]
# Aspectos: 0 del Himalaya (el clásico), 1 de Styan (más oscuro y marcado), 2 dorado (xantico), 3 albino (crema, ojos rojos)
BASE = dict(OXIDO='c4561c', OXIDO_OS='92380e', OXIDO_CL='dc7a34', NEGRO='2a1610', NEGRO_CL='43261a', BLANCO='f4ece0', CREMA='e9a866',
            LAGRIMA='a8461c', NARIZ='17100c', OJO='0b0705')
TIPOS = [None,
         dict(OXIDO='8c3012', OXIDO_OS='5c200a', OXIDO_CL='a84a20', NEGRO='1e0e0a', NEGRO_CL='33190f', BLANCO='e8dccc', CREMA='c88050', LAGRIMA='7a2c10'),
         dict(OXIDO='dc9a3c', OXIDO_OS='b0701e', OXIDO_CL='ecb85c', NEGRO='5a3a20', NEGRO_CL='76502e', BLANCO='f8f0e0', CREMA='f4d896', LAGRIMA='c07a30'),
         dict(OXIDO='efe0c8', OXIDO_OS='cdb898', OXIDO_CL='f8f0e2', NEGRO='cdb498', NEGRO_CL='ddc8aa', BLANCO='fcf8f0', CREMA='f6ecd8', LAGRIMA='e0b8a0', NARIZ='d88a94', OJO='8a1a1a')]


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
    if cara == 'abajo':
        pelaje(p, r, cara, NEGRO, NEGRO_CL, mechon=0.1)
        return
    pelaje(p, r, cara, OXIDO, mezcla(OXIDO, OXIDO_OS, 0.5), mechon=0.14, densidad=0.3)
    u, v, w, h = r
    if cara in ('lado_a', 'lado_b', 'frente', 'detras') and h >= 4:
        for x in range(u, u + w):   # vientre negro que sube por los costados
            for y in range(v + h - 2 - (p.rng.random() < 0.4), v + h):
                p.put(x, y, NEGRO)


def lomo(p, cara, r):
    pelaje(p, r, cara, OXIDO_CL, mezcla(OXIDO_CL, OXIDO, 0.5), mechon=0.14, densidad=0.3)


def pecho_f(p, cara, r):
    pelaje(p, r, cara, NEGRO, NEGRO_CL, mechon=0.12)


def cara_p(p, cara, r):
    pelaje(p, r, cara, OXIDO_CL, OXIDO, mechon=0.08)
    u, v, w, h = r
    if cara == 'frente':
        for x0, sgn in ((u + 1, 1), (u + w - 2, -1)):
            p.put(x0, v + 1, BLANCO); p.put(x0 + sgn, v + 1, BLANCO)   # cejas blancas
            p.put(x0, v + 2, OJO)
            p.put(x0, v + 3, LAGRIMA); p.put(x0, v + 4, LAGRIMA)       # lágrimas
        for x in (u, u + w - 1):   # mejillas blancas
            for y in range(v + 2, v + h):
                p.put(x, y, BLANCO)
    elif cara in ('lado_a', 'lado_b'):
        x = u + w - 1 if cara == 'lado_a' else u
        for y in range(v + 2, v + h):
            p.put(x, y, BLANCO)


def hocico(p, cara, r):
    pelaje(p, r, cara, BLANCO, BLANCO, mechon=0.03)
    u, v, w, h = r
    if cara == 'frente':
        p.put(u + w // 2, v, NARIZ)
        if w > 2:
            p.put(u + w // 2 - 1, v, NARIZ)


def mejilla(p, cara, r):
    pelaje(p, r, cara, BLANCO, mezcla(BLANCO, OXIDO_CL, 0.3), mechon=0.3, densidad=0.5)


def oreja(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, OXIDO_OS, NEGRO)
    if cara == 'frente':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, BLANCO if (x == u or x == u + w - 1 or y == v) else OXIDO_OS)


def cola_f(punta=False):
    def f(p, cara, r):
        anillos(p, r, cara, OXIDO, CREMA, cada=3, grosor=1)
        if punta and cara == 'detras':
            p.liso(r, cara, OXIDO_OS)
    return f


def punta_cola(p, cara, r):
    pelaje(p, r, cara, OXIDO_OS, NEGRO, mechon=0.12)


def pata(p, cara, r):
    pelaje(p, r, cara, NEGRO, NEGRO_CL, mechon=0.08)


def muslo(p, cara, r):
    pelo(p, cara, r)


def modelo():
    tipo()
    cuerpo = P('body', (0, 17.5, 0), cajas=[
        C((-3, -3, -5), (6, 6, 4), pelo, clave='pecho_c'),
        C((-3, -3, -1), (6, 6, 3), pelo, clave='medio'),
        C((-3.2, -3.4, 2), (6, 6, 4), pelo, clave='grupa', inflar=0.2),
        C((-1, -3.9, -4), (2, 1, 9), lomo, clave='lomo'),
        C((-2.5, 0.6, -5.6), (5, 3, 3), pecho_f, clave='pecho'),
        C((-3.7, -2.2, -4.5), (1, 3, 3), pelo, clave='hombro'),
        C((2.7, -2.2, -4.5), (1, 3, 3), pelo, clave='hombro'),
        C((-4.0, -1.2, 2.5), (1, 4, 3), pelo, clave='cadera'),
        C((3.0, -1.2, 2.5), (1, 4, 3), pelo, clave='cadera'),
    ], hijos=[P('tail', (0, -2, 5.5), (-25, 0, 0), cajas=[
        C((-1.5, -1.5, 0), (3, 3, 5), cola_f(), clave='cola_base'),
        C((-2, -2, 1), (4, 4, 4), cola_f(), clave='cola_ancha', inflar=0.05),
    ], hijos=[P('tail_tip', (0, 0, 5), (6, 0, 0), cajas=[
        C((-2, -2, 0), (4, 4, 4), cola_f(), clave='cola_media'),
        C((-1.5, -1.5, 4), (3, 3, 3), punta_cola, clave='cola_punta'),
    ])])])
    cab = P('head', (0, 16, -5), cajas=[
        C((-3, -2.5, -4), (6, 5, 4), cara_p, clave='craneo'),
        C((-1.5, 0.5, -5.8), (3, 2, 2), hocico, clave='hocico'),
        C((-1, 0.5, -6.6), (2, 1, 1), liso(NARIZ), clave='nariz'),
        C((-3.8, 0, -3.5), (1, 2, 3), mejilla, clave='mejilla'),
        C((2.8, 0, -3.5), (1, 2, 3), mejilla, clave='mejilla'),
        C((-4.2, 1.6, -3), (1, 2, 2), mejilla, clave='mejilla_baja'),
        C((3.2, 1.6, -3), (1, 2, 2), mejilla, clave='mejilla_baja'),
        C((-3.3, -2.9, -3.5), (6, 1, 3), cara_p, clave='frente'),
    ], hijos=[
        P('right_ear', (-2.4, -2.5, -2), (0, 0, -20), cajas=[C((-1.5, -3, -0.5), (3, 3, 1), oreja, clave='oreja'),
                                                            C((-1, -2.2, -1), (2, 2, 1), liso(BLANCO), clave='oreja_int')]),
        P('left_ear', (2.4, -2.5, -2), (0, 0, 20), cajas=[C((-1.5, -3, -0.5), (3, 3, 1), oreja, clave='oreja'),
                                                          C((-1, -2.2, -1), (2, 2, 1), liso(BLANCO), clave='oreja_int')]),
    ])

    def brazo(n, x, z):
        return P(n, (x, 18, z), cajas=[C((-1, 0, -1), (2, 3, 2), pata, clave='brazo'),
                                       C((-1, 3, -1.5), (2, 2, 3), pata, clave='mano'),
                                       C((-1, 5, -2.5), (2, 1, 1), liso(NEGRO_CL), clave='dedos')])

    def pierna(n, x, z):
        return P(n, (x, 18, z), cajas=[C((-1.5, 0, -1.5), (3, 3, 3), muslo, clave='muslo'),
                                       C((-1, 3, -0.5), (2, 1, 2), pata, clave='cana'),
                                       C((-1, 4, -3), (2, 2, 4), pata, clave='pie'),
                                       C((-1, 5, -4), (2, 1, 1), liso(NEGRO_CL), clave='dedos')])
    return P('root', hijos=[cuerpo, cab, brazo('right_front_leg', -2, -3.5), brazo('left_front_leg', 2, -3.5),
                            pierna('right_hind_leg', -2.4, 3.5), pierna('left_hind_leg', 2.4, 3.5)])
