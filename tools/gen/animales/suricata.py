"""Suricata: pequeña y esbelta, pelaje gris arena con bandas oscuras en el lomo, antifaz oscuro alrededor de los ojos,
hocico puntiagudo, orejas negras diminutas, manos con garras largas para cavar, barriga de piel oscura y cola fina con
la punta negra. Se yergue sobre las patas traseras como centinela."""
from modelo import C, P
from comun import *
from pintura import pelaje, mezcla, oscurecer, aclarar

ARENA = hx('b49c76'); ARENA_CL = hx('d4c09a'); ARENA_OS = hx('8a7352'); BANDA = hx('5e4a34'); VIENTRE = hx('e0cfae')
NEGRO = hx('1c1712'); OJO = hx('0d0a08'); NARIZ = hx('2a201a')

SEMILLA = [0]
# Aspectos: 0 del Kalahari (arena), 1 rojiza (Namib), 2 plateada, 3 crema (clara, ojos oscuros rojizos)
BASE = dict(ARENA='b49c76', ARENA_CL='d4c09a', ARENA_OS='8a7352', BANDA='5e4a34', VIENTRE='e0cfae', NEGRO='1c1712', OJO='0d0a08', NARIZ='2a201a')
TIPOS = [None,
         dict(ARENA='b87c4c', ARENA_CL='d8a074', ARENA_OS='8a5430', BANDA='5a3418', VIENTRE='e6c8a0'),
         dict(ARENA='9c9a90', ARENA_CL='c4c2b6', ARENA_OS='6e6c62', BANDA='4a4840', VIENTRE='dcdad0'),
         dict(ARENA='e0d2b4', ARENA_CL='f0e6d0', ARENA_OS='bca88a', BANDA='b09878', VIENTRE='f6eedc', NEGRO='5a4a3c', OJO='3a1010', NARIZ='d49088')]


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


def lomo(p, cara, r):
    pelaje(p, r, cara, ARENA if cara != 'abajo' else VIENTRE, mezcla(ARENA, VIENTRE, 0.7), mechon=0.1, densidad=0.25)
    u, v, w, h = r
    if cara == 'arriba':   # bandas transversales oscuras
        for y in range(v + 1, v + h, 2):
            for x in range(u, u + w):
                if p.rng.random() < 0.85:
                    p.put(x, y, BANDA)
    elif cara in ('lado_a', 'lado_b'):
        for x in range(u + 1, u + w, 2):
            if p.rng.random() < 0.8:
                p.put(x, v, BANDA)
                if h > 2 and p.rng.random() < 0.5:
                    p.put(x, v + 1, mezcla(BANDA, ARENA, 0.5))


def panza_f(p, cara, r):
    pelaje(p, r, cara, mezcla(NEGRO, ARENA_OS, 0.55), mezcla(NEGRO, ARENA_OS, 0.4), mechon=0.05)


def cara_s(p, cara, r):
    pelaje(p, r, cara, ARENA_CL, VIENTRE, mechon=0.05)
    u, v, w, h = r
    if cara in ('lado_a', 'lado_b'):
        x = u + w - 2 if cara == 'lado_a' else u + 1
        for dx in (-1, 0, 1):
            if u <= x + dx < u + w:
                p.put(x + dx, v + 1, NEGRO)
                if h > 2:
                    p.put(x + dx, v + 2, NEGRO if dx != 1 else mezcla(NEGRO, ARENA_CL, 0.5))
        p.put(x, v + 1, OJO)
    elif cara == 'frente':
        p.put(u, v + 1, NEGRO); p.put(u + w - 1, v + 1, NEGRO)
        p.put(u, v + 2, NEGRO); p.put(u + w - 1, v + 2, NEGRO)
        p.put(u, v + 1, OJO); p.put(u + w - 1, v + 1, OJO)
    elif cara == 'arriba':
        for y in range(v, v + h):
            p.put(u + w // 2, y, ARENA_OS)


def hocico(p, cara, r):
    pelaje(p, r, cara, ARENA_CL, VIENTRE, mechon=0.04)
    u, v, w, h = r
    if cara == 'frente':
        for x in range(u, u + w):
            p.put(x, v, NARIZ)


def nariz_f(p, cara, r):
    p.liso(r, cara, NARIZ)


def oreja(p, cara, r):
    p.liso(r, cara, NEGRO)


def pata(p, cara, r):
    pelaje(p, r, cara, ARENA, ARENA_OS, mechon=0.06)


def garra(p, cara, r):
    p.liso(r, cara, NEGRO)


def pie(p, cara, r):
    pelaje(p, r, cara, ARENA_OS, mezcla(ARENA_OS, NEGRO, 0.4), mechon=0.06)


def cola_f(punta=False):
    def f(p, cara, r):
        pelaje(p, r, cara, ARENA, ARENA_OS, mechon=0.05)
        u, v, w, h = r
        if punta:
            p.liso(r, cara, NEGRO)
        elif cara in ('arriba', 'abajo', 'lado_a', 'lado_b'):
            for y in range(v + 1, v + h, 3):
                for x in range(u, u + w):
                    p.put(x, y, mezcla(ARENA, BANDA, 0.5))
    return f


def modelo():
    tipo()
    cuerpo = P('body', (0, 20.5, 2.5), cajas=[
        C((-1.5, -1.5, -7.5), (3, 3, 5), lomo, clave='pecho'),
        C((-1.5, -1.7, -2.5), (3, 3, 4), lomo, clave='cadera'),
        C((-1, 1, -7), (2, 1, 6), panza_f, clave='panza'),
        C((-2.2, -1.2, -7), (1, 2, 3), lomo, clave='hombro'),
        C((1.2, -1.2, -7), (1, 2, 3), lomo, clave='hombro'),
        C((-2.2, -1.2, -2), (1, 2, 3), lomo, clave='ancas'),
        C((1.2, -1.2, -2), (1, 2, 3), lomo, clave='ancas'),
    ], hijos=[
        P('head', (0, -1, -7.5), cajas=[
            C((-1.5, -1.5, -3), (3, 3, 3), cara_s, clave='craneo'),
            C((-1, -0.3, -4.7), (2, 2, 2), hocico, clave='hocico'),
            C((-0.5, -0.3, -5.5), (1, 1, 1), nariz_f, clave='nariz'),
            C((-2.2, 0, -2.6), (1, 2, 2), cara_s, clave='mejilla'),
            C((1.2, 0, -2.6), (1, 2, 2), cara_s, clave='mejilla'),
            C((-1, -2.2, -2.4), (2, 1, 2), lomo, clave='frente'),
        ], hijos=[
            P('right_ear', (-1.6, -1, -1), cajas=[C((-0.5, -1, 0), (1, 2, 1), oreja, clave='oreja')]),
            P('left_ear', (1.6, -1, -1), cajas=[C((-0.5, -1, 0), (1, 2, 1), oreja, clave='oreja')]),
        ]),
        P('right_front_leg', (-1.3, 1, -6), cajas=[C((-0.5, 0, -0.5), (1, 2, 1), pata, clave='brazo'),
                                                   C((-0.5, 2, -1), (1, 1, 2), pata, clave='mano'),
                                                   C((-0.5, 2, -2), (1, 1, 1), garra, clave='garra')]),
        P('left_front_leg', (1.3, 1, -6), cajas=[C((-0.5, 0, -0.5), (1, 2, 1), pata, clave='brazo'),
                                                 C((-0.5, 2, -1), (1, 1, 2), pata, clave='mano'),
                                                 C((-0.5, 2, -2), (1, 1, 1), garra, clave='garra')]),
        P('tail', (0, -0.5, 1.5), (-25, 0, 0), cajas=[C((-1, -1, 0), (2, 2, 3), cola_f(), clave='cola_base')],
          hijos=[P('tail_tip', (0, 0, 3), (10, 0, 0), cajas=[C((-0.5, -0.5, 0), (1, 1, 4), cola_f(), clave='cola_media'),
                                                             C((-0.5, -0.5, 4), (1, 1, 2), cola_f(True), clave='cola_punta')])]),
    ])
    pt = lambda n, x: P(n, (x, 21, 1.5), cajas=[C((-1, 0, -1), (2, 2, 2), pata, clave='muslo'),
                                                C((-0.5, 2, -2), (1, 1, 3), pie, clave='pie'),
                                                C((-0.5, 2, -3), (1, 1, 1), garra, clave='garra')])
    return P('root', hijos=[cuerpo, pt('right_hind_leg', -1.2), pt('left_hind_leg', 1.2)])
