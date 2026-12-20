"""Escorpión del desierto: caparazón ámbar con placas segmentadas más oscuras, pinzas gruesas,
ocho patas articuladas y cola de cinco segmentos curvada sobre el lomo con aguijón negro brillante."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar

SEMILLA = [0]
BASE = dict(AMBAR='c99b4c', AMBAR_OS='8e6528', AMBAR_CL='e3bd72', JUNTA='5e4219', NEGRO='1a120a', AGUIJON='2a1c10', BRILLO='f2d898',
            OJO='0a0603', BULBO='d38a2c')
# 0 del desierto (ámbar), 1 emperador (negro azulado), 2 amarillo pálido (cola fina), 3 asiático verdoso (raro)
TIPOS = [None,
         dict(AMBAR='2c2c36', AMBAR_OS='14141a', AMBAR_CL='484a5c', JUNTA='0a0a0e', NEGRO='050508', AGUIJON='0e0e12', BRILLO='6a6e86', BULBO='1e1e28'),
         dict(AMBAR='e0cc72', AMBAR_OS='b09a42', AMBAR_CL='f2e6a0', JUNTA='7a6828', NEGRO='3a2e10', AGUIJON='5a4418', BRILLO='fff2b8', BULBO='d8b848'),
         dict(AMBAR='4c5a30', AMBAR_OS='2a3418', AMBAR_CL='6a7a48', JUNTA='161c0c', NEGRO='0c1006', AGUIJON='1a1208', BRILLO='a8b878', BULBO='5a6a38')]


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



def placa(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            t = (y - v) / max(1, h - 1)
            c = mezcla(AMBAR_CL, AMBAR_OS, t) if cara not in ('arriba', 'abajo') else (AMBAR if cara == 'arriba' else AMBAR_OS)
            p.put(x, y, c if p.rng.random() > 0.12 else oscurecer(c, 0.1))
    if cara == 'arriba':
        for y in range(v, v + h, 2):   # juntas entre segmentos
            for x in range(u, u + w):
                p.put(x, y, JUNTA)
        for y in range(v + 1, v + h, 2):
            p.put(u + w // 2, y, BRILLO)


def cabeza(p, cara, r):
    placa(p, cara, r)
    u, v, w, h = r
    if cara == 'arriba':
        p.put(u + w // 2 - 1, v + 1, OJO); p.put(u + w // 2, v + 1, OJO)
        p.put(u + 1, v, OJO); p.put(u + w - 2, v, OJO)


def segmento(p, cara, r):
    placa(p, cara, r)
    u, v, w, h = r
    if cara in ('lado_a', 'lado_b', 'frente', 'detras'):
        for x in range(u, u + w):
            p.put(x, v, JUNTA)


def aguijon(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, AGUIJON if p.rng.random() > 0.2 else hx('4a3420'))
    p.put(u, v, hx('8a6a40'))


def bulbo(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, mezcla(AMBAR, BULBO, 0.5))
    p.put(u, v, BRILLO)


def pinza(p, cara, r):
    placa(p, cara, r)
    u, v, w, h = r
    if cara == 'frente':
        for y in range(v, v + h):
            p.put(u + w // 2, y, NEGRO)


def pata(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, AMBAR_CL if (x - u) % 2 == 0 else AMBAR)


def modelo():
    tipo()
    tramo = lambda n, rot, tam, hijos=(), pintar=segmento, z0=0: P(n, (0, 0, z0), (rot, 0, 0), cajas=[
        C((-tam[0] / 2, -tam[1] / 2, 0), tam, pintar)], hijos=hijos)
    cola = P('tail', (0, -1, 5), (45, 0, 0), cajas=[C((-1, -1, 0), (2, 2, 2), segmento, clave='seg')], hijos=[
        tramo('tail2', 40, (2, 2, 2), z0=2, hijos=[
            tramo('tail3', 40, (2, 2, 2), z0=2, hijos=[
                tramo('tail4', 40, (2, 2, 2), z0=2, hijos=[
                    P('stinger', (0, 0, 2), (35, 0, 0), cajas=[
                        C((-1, -1, 0), (2, 2, 2), bulbo),
                        C((-0.5, 0, 1.5), (1, 1, 2), aguijon),
                    ]),
                ]),
            ]),
        ]),
    ])
    brazo = lambda lado: P(('right' if lado < 0 else 'left') + '_claw', (2 * lado, 0, -4), (0, -35 * lado, 0), cajas=[
        C((-0.5, -0.5, -3), (1, 1, 3), pata, clave='brazo'),
    ], hijos=[
        P(('right' if lado < 0 else 'left') + '_pincer', (0, 0, -3), (0, 35 * lado, 0), cajas=[
            C((-1.5, -1, -3), (3, 2, 3), pinza, clave='pinza'),
            C((-1.5 if lado < 0 else 0.5, -0.5, -5), (1, 1, 2), pinza, clave='dedo'),
            C((-0.5, -0.5, -5), (1, 1, 2), pinza, clave='dedo2'),
        ]),
    ])
    patas = []
    for k, z in enumerate((-2.5, -1, 0.5, 2)):
        for lado, nombre in ((-1, 'right'), (1, 'left')):
            patas.append(P('%s_leg%d' % (nombre, k), (2.2 * lado, 0.5, z), (0, (25 - k * 15) * lado * -1, -40 * lado),
                           cajas=[C((0, -0.5, -0.5) if lado > 0 else (-4, -0.5, -0.5), (4, 1, 1), pata, clave='pata'),
                                  C((3.5, -0.5, -0.5) if lado > 0 else (-4.5, -0.5, -0.5), (1, 2, 1), pata, clave='tarso')]))
    cuerpo = P('body', (0, 21.5, 0), cajas=[
        C((-2.5, -1.5, -4), (5, 2, 4), cabeza),
        C((-2, -1.5, 0), (4, 2, 5), segmento, clave='abdomen'),
        C((-2.5, -1, -4.4), (5, 1, 1), segmento, clave='frente_c'),
        C((-1.5, 0.5, -4.8), (1, 1, 1), pinza, clave='quelicero'),
        C((0.5, 0.5, -4.8), (1, 1, 1), pinza, clave='quelicero'),
        C((-1.5, 0.4, -1), (3, 1, 6), segmento, clave='vientre'),
    ], hijos=[cola, brazo(-1), brazo(1)] + patas)
    return P('root', hijos=[cuerpo])
