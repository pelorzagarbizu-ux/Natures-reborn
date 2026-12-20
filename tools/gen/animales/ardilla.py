"""Ardilla: pequeña y nerviosa, de cuerpo arqueado con ancas fuertes, cabeza con mejillas, incisivos y ojos grandes, orejas
con pinceles, manitas con dedos, patas traseras largas y una cola enorme y esponjosa en forma de S con anillos de pelo.
Lleva una bellota al comer."""
from modelo import C, P
from comun import *
from pintura import aclarar, oscurecer, mezcla

ROJO = hx('b5481c'); ROJO_CL = hx('cf6a32'); ROJO_OS = hx('8a3410'); CREMA = hx('f2e2c4')
OJO = hx('0e0a08'); BELL = hx('9a6a34'); CAPUCHON = hx('5a3c1c'); PINCEL = hx('5a2410'); PUNTA = hx('e8b07c')

SEMILLA = [0]
# Aspectos: 0 roja, 1 gris oriental (algo mayor), 2 negra (melánica), 3 de Abert (gris con lomo rojizo, vientre blanco, pinceles largos)
BASE = dict(ROJO='b5481c', ROJO_CL='cf6a32', ROJO_OS='8a3410', CREMA='f2e2c4', PINCEL='5a2410', PUNTA='e8b07c')
TIPOS = [None,
         dict(ROJO='7a7a78', ROJO_CL='9c9a94', ROJO_OS='54524e', CREMA='eee8dc', PINCEL='54524e', PUNTA='d8d4c8'),
         dict(ROJO='26221f', ROJO_CL='3a3430', ROJO_OS='141210', CREMA='4a4440', PINCEL='141210', PUNTA='5a524a'),
         dict(ROJO='8a8884', ROJO_CL='a8a6a0', ROJO_OS='5e5c58', CREMA='f6f2ea', PINCEL='2a2826', PUNTA='f0ece4')]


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


def cola(base, claro, oscuro, punta=False):
    def f(p, cara, r):
        pelo(base, claro, oscuro, ruido=0.28)(p, cara, r)
        u, v, w, h = r
        if cara not in ('arriba', 'abajo'):
            for y in range(v, v + h):
                if (y - v) % 3 == 0:                          # anillos de pelo más oscuros
                    for x in range(u, u + w):
                        if p.rng.random() < 0.55:
                            p.put(x, y, oscurecer(base, 0.12))
        if punta:
            for x in range(u, u + w):
                for y in range(v, min(v + 1, v + h)):
                    p.put(x, y, PUNTA)                         # punta clara de la cola
    return f


def modelo():
    tipo()
    cuerpo = P('body', (0, 20, 0), (-12, 0, 0), cajas=[
        C((-2, -2, -3.5), (4, 4, 3), pelo(ROJO, ROJO_CL, ROJO_OS, vientre=CREMA), clave='pecho'),
        C((-2, -2, -0.5), (4, 4, 3), pelo(ROJO, ROJO_CL, ROJO_OS, vientre=CREMA), clave='vientre'),
        C((-2.5, -2, 2), (5, 4, 3), pelo(ROJO, ROJO_CL, ROJO_OS, vientre=CREMA), clave='ancas'),
        C((-1, -2.6, -3), (2, 1, 7), pelo(ROJO_OS, ROJO, ROJO_OS), clave='lomo'),
        C((-3.2, -1, 2.2), (1, 3, 3), pelo(ROJO, ROJO_CL, ROJO_OS), clave='muslo_i'),
        C((2.2, -1, 2.2), (1, 3, 3), pelo(ROJO, ROJO_CL, ROJO_OS), clave='muslo_d'),
    ], hijos=[
        P('tail', (0, 0.5, 5), (-30, 0, 0), cajas=[
            C((-2, -5, -1), (4, 5, 3), cola(ROJO_CL, ROJO, ROJO_OS), clave='cola_base'),
            C((-2.7, -4, 0), (1, 3, 2), cola(ROJO_CL, ROJO, ROJO_OS), clave='cola_lado_i'),
            C((1.7, -4, 0), (1, 3, 2), cola(ROJO_CL, ROJO, ROJO_OS), clave='cola_lado_d'),
        ], hijos=[
            P('tail_top', (0, -5, 0), (55, 0, 0), cajas=[
                C((-2.5, -5, -1.5), (5, 5, 4), cola(ROJO_CL, ROJO, ROJO_OS, punta=True), clave='cola_punta'),
                C((-1.5, -5.8, -0.5), (3, 1, 2), cola(ROJO_CL, ROJO, ROJO_OS, punta=True), clave='cola_remate'),
            ]),
        ]),
    ])
    cabeza = P('head', (0, 18.3, -3.5), cajas=[
        C((-2, -2, -3), (4, 4, 3), pelo(ROJO, ROJO_CL), detalle=juntar(ojos_lado(OJO, desde_frente=0, fila=0),
            lambda p, c: [p.put(x, c['frente'][1] + 2, CREMA) for x in range(c['frente'][0], c['frente'][0] + 4)]), clave='craneo'),
        C((-1, -0.3, -5), (2, 2, 2), liso(CREMA), detalle=nariz_frente(hx('3a2018'), 1, 0), clave='hocico'),
        C((-2.7, -0.4, -3.2), (1, 2, 2), pelo(CREMA, ROJO_CL), clave='moflete_i'),
        C((1.7, -0.4, -3.2), (1, 2, 2), pelo(CREMA, ROJO_CL), clave='moflete_d'),
        C((-0.5, 1.5, -5), (1, 1, 1), liso(hx('f4eede')), clave='incisivos'),
        C((-2.3, -1.4, -2.4), (1, 1, 1), liso(OJO), clave='ojo_i'),
        C((1.3, -1.4, -2.4), (1, 1, 1), liso(OJO), clave='ojo_d'),
        C((-1.5, -2.4, -2.5), (3, 1, 2), pelo(ROJO_OS, ROJO), clave='frente'),
    ], hijos=[
        P('right_ear', (-1.3, -2, -1.2), cajas=[C((-1, -2, -0.5), (2, 2, 1), liso(ROJO_OS), clave='oreja'),
                                                 C((-0.5, -3.2, -0.5), (1, 1, 1), liso(PINCEL), clave='pincel')]),
        P('left_ear', (1.3, -2, -1.2), cajas=[C((-1, -2, -0.5), (2, 2, 1), liso(ROJO_OS), clave='oreja'),
                                               C((-0.5, -3.2, -0.5), (1, 1, 1), liso(PINCEL), clave='pincel')]),
        P('acorn', (0, 0.8, -5), cajas=[C((-1, -1, -1.5), (2, 2, 2), liso(BELL), clave='bellota'), C((-1.5, -1.5, -1.8), (3, 1, 3), liso(CAPUCHON), clave='capuchon'),
                                         C((-0.5, -2.5, -0.8), (1, 1, 1), liso(CAPUCHON), clave='rabito')]),
    ])

    def brazo(n, x, z):
        return P(n, (x, 21, z), cajas=[C((-0.5, 0, -0.5), (1, 2, 1), liso(ROJO_OS), clave='brazo'),
                                       C((-1, 2, -1.5), (2, 1, 2), liso(mezcla(ROJO_OS, CREMA, 0.3)), clave='manita'),
                                       C((-1, 2, -2.5), (1, 1, 1), liso(CAPUCHON), clave='dedo'), C((0, 2, -2.5), (1, 1, 1), liso(CAPUCHON), clave='dedo')])

    def pierna(n, x, z):
        return P(n, (x, 20, z), cajas=[C((-1, 0, -1.5), (2, 2, 3), pelo(ROJO, ROJO_OS), clave='muslo'),
                                       C((-0.5, 2, 0), (1, 1, 1), liso(ROJO_OS), clave='cana'),
                                       C((-1, 3, -2), (2, 1, 4), liso(mezcla(ROJO_OS, CREMA, 0.3)), clave='pie'),
                                       C((-1, 3, -3), (1, 1, 1), liso(CAPUCHON), clave='dedo'), C((0, 3, -3), (1, 1, 1), liso(CAPUCHON), clave='dedo')])
    return P('root', hijos=[
        cuerpo, cabeza,
        brazo('right_front_leg', -1.3, -2.5), brazo('left_front_leg', 1.3, -2.5),
        pierna('right_hind_leg', -2, 3.5), pierna('left_hind_leg', 2, 3.5),
    ])
