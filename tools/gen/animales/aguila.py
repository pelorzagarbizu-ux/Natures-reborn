"""Águila real: alas anchas con plumas primarias separadas, cabeza dorada, pico ganchudo amarillo y garras."""
from modelo import C, P
from comun import *

PARDO = hx('5a3f26'); PARDO_CL = hx('6e4e30'); PARDO_OS = hx('3e2a18'); DORADO = hx('c99a4a'); DORADO_CL = hx('e0b86a')
PICO = hx('e8c34a'); PICO_P = hx('2a2420'); GARRA = hx('e8c34a'); OJO = hx('6a3a10')
COLA = None; HOMBRO = None
SEMILLA = [0]
# Aspectos: 0 real (dorada), 1 calva (cabeza y cola blancas), 2 imperial (oscura, hombreras blancas, nuca crema), 3 de cola blanca (parda, cola blanca)
TIPOS = [None,
         dict(PARDO='3e2a1c', PARDO_CL='4e3826', PARDO_OS='2c1c10', DORADO='f2efe6', DORADO_CL='e4e0d4', PICO='f0c030', GARRA='f0c030', COLA='f4f2ea', OJO='d8a820'),
         dict(PARDO='2a1c12', PARDO_CL='3a2a1a', PARDO_OS='1c120a', DORADO='d8b878', DORADO_CL='e8cc90', PICO='b8a858', HOMBRO='f0eee6'),
         dict(PARDO='6a5238', PARDO_CL='84684a', PARDO_OS='4a3624', DORADO='b8a07c', DORADO_CL='cdb894', PICO='f0c838', GARRA='f0c838', COLA='f2f0e8', OJO='d8a820')]
BASE = {k: globals()[k] for k in ('PARDO', 'PARDO_CL', 'PARDO_OS', 'DORADO', 'DORADO_CL', 'PICO', 'GARRA', 'OJO', 'COLA', 'HOMBRO')}


def tipo():
    g = globals()
    t = TIPOS[SEMILLA[0] // 13]
    for k, v in BASE.items():
        g[k] = hx(t[k]) if t and k in t else v


def plumas(base, borde):
    return lambda p, cara, r: p.plumas(r, cara, base, borde)


def torso(p, cara, r):
    p.plumas(r, cara, PARDO, PARDO_OS)
    if HOMBRO and cara == 'arriba':      # hombreras blancas del águila imperial
        u, v, w, h = r
        for y in range(v + 1, v + 4):
            for x in (u, u + 1, u + w - 2, u + w - 1):
                p.put(x, y, HOMBRO)


def cola_p(p, cara, r):
    if COLA:
        p.plumas(r, cara, COLA, PARDO_CL if cara != 'abajo' else COLA)
    else:
        p.plumas(r, cara, PARDO_OS, PARDO)


def pico(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, PICO)
    if cara in ('frente', 'abajo'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, PICO_P)


def modelo():
    tipo()
    OSC = hx('2a1c10')

    def ala(lado):
        s = 1 if lado == 'left' else -1
        x0 = 0 if s == 1 else -7
        dedos = []
        for z0, largo in ((-1, 6), (1, 7), (3, 7), (5, 5)):      # plumas primarias separadas, las del borde de ataque más largas
            xi = 3 if s == 1 else -3 - largo
            dedos.append(C((xi, 0, z0), (largo, 1, 2), plumas(PARDO_OS, OSC)))
        return P(lado + '_wing', (s * 2.6, -1.6, -1.5), cajas=[
            C((x0, -0.5, -1), (7, 1, 8), plumas(PARDO, PARDO_OS)),                  # brazo del ala
            C((x0, -1.0, -1), (7, 1, 3), plumas(PARDO_CL, PARDO)),                  # borde de ataque más claro
            C((x0 + (1 if s == 1 else 0), -1.0, 2), (6, 1, 4), plumas(PARDO_CL, PARDO_OS)),   # cobertoras
        ], hijos=[
            P(lado + '_wing_tip', (s * 7, 0, 0), cajas=[
                C((0 if s == 1 else -3, 0, -1), (3, 1, 8), plumas(PARDO_OS, OSC)),
            ] + dedos),
        ])

    cuerpo = P('body', (0, 16, 0), (-25, 0, 0), cajas=[
        C((-2.5, -2.5, -4.5), (5, 5, 4), torso),                                    # pecho
        C((-2.2, -2.4, -0.5), (4, 5, 4), torso),                                    # cintura
        C((-1.9, -2.2, 3.5), (4, 4, 3), torso),                                     # grupa
    ], hijos=[
        ala('left'), ala('right'),
        P('tail', (0, -0.5, 6.3), (10, 0, 0), cajas=[
            C((-2, 0, 0), (4, 1, 3), cola_p),
            C((-3, 0, 3), (6, 1, 5), cola_p),
        ]),
        P('head', (0, -2.2, -4), (25, 0, 0), cajas=[
            C((-1.5, -2.5, -3.5), (3, 3, 4), plumas(DORADO, PARDO_CL), detalle=juntar(ojos_lado(OJO, desde_frente=0, fila=1, ceja=PARDO_OS))),
            C((-2, -2.9, -3), (4, 1, 3), plumas(DORADO, PARDO_OS)),                  # ceja saliente: mirada fiera
            C((-2, -1.5, -0.5), (4, 3, 3), plumas(DORADO_CL, DORADO)),              # collar de plumas del cuello
            C((-0.5, -1.7, -6), (1, 2, 3), pico),                                    # pico
            C((-0.5, 0.1, -6), (1, 1, 1), liso(hx('8a6a18'))),                                     # gancho
            C((-0.5, -0.4, -5.2), (1, 1, 2), liso(PICO_P)),                          # mandíbula
        ]),
    ])

    def pata(n, x):
        return P(n, (x, 19, 1), cajas=[
            C((-1, -2.5, -1), (2, 3, 2), plumas(PARDO, PARDO_OS), clave='muslo'),      # pantalón de plumas
            C((-0.5, 0.5, -0.5), (1, 3, 1), liso(GARRA), clave='pata'),
            C((-2.1, 3.5, -2.5), (1, 1, 3), liso(GARRA), clave='pie'), C((-0.5, 3.5, -2.5), (1, 1, 3), liso(GARRA), clave='pie'),
            C((1.1, 3.5, -2.5), (1, 1, 3), liso(GARRA), clave='pie'),
            C((-2.1, 3.5, -3.5), (1, 1, 1), liso(hx('6a5418')), clave='uña'), C((-0.5, 3.5, -3.5), (1, 1, 1), liso(hx('6a5418')), clave='uña'),
            C((1.1, 3.5, -3.5), (1, 1, 1), liso(hx('6a5418')), clave='uña'),
        ])
    return P('root', hijos=[cuerpo, pata('right_leg', -1.4), pata('left_leg', 1.4)])
