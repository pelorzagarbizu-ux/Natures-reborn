"""Camaleón velado (v2): verde intenso con bandas verticales amarillo-turquesa, motas naranjas, línea lateral clara,
vientre amarillo verdoso, casco alto con borde dentado, cresta dorsal de dientecillos, ojos cónicos con anillo y
pupila, labios marcados, cola en espiral y patas en pinza. En el juego solo matiza su verde hacia el color del suelo."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar

VERDE = hx('5fae3a'); VERDE_CL = hx('8fd25a'); VERDE_OS = hx('3a7a26'); TURQ = hx('3fb8a0'); AMAR = hx('e2d84a')
NARANJA = hx('e88a2a'); VIENTRE = hx('c9dc78'); OJO = hx('101408'); IRIS = hx('d8c040'); LENGUA = hx('e48aa0'); BOCA = hx('2e5a1e')

SEMILLA = [0]
# Aspectos: 0 velado, 1 pantera (turquesa con bandas rojas), 2 común (oliva con motas claras), 3 enano de hojarasca (pardo)
BASE = dict(VERDE=VERDE, VERDE_CL=VERDE_CL, VERDE_OS=VERDE_OS, TURQ=TURQ, AMAR=AMAR, NARANJA=NARANJA, VIENTRE=VIENTRE, IRIS=IRIS)
TIPOS = [None,
         dict(VERDE='3a9ab0', VERDE_CL='6ac8d0', VERDE_OS='1f6a80', TURQ='2fb8c8', AMAR='d84830', NARANJA='f08a30', VIENTRE='a8d8c0', IRIS='e8a030'),
         dict(VERDE='8a9a4a', VERDE_CL='b0b86a', VERDE_OS='5a6a30', TURQ='d0c898', AMAR='d8d098', NARANJA='b07a3a', VIENTRE='d8d4a0', IRIS='c8a030'),
         dict(VERDE='8a6a3a', VERDE_CL='b08a50', VERDE_OS='5a4224', TURQ='a88a5a', AMAR='c8a868', NARANJA='a85a2a', VIENTRE='c8b080', IRIS='d8c040')]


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


def piel(bandas=True):
    def f(p, cara, r):
        u, v, w, h = r
        for x in range(u, u + w):
            for y in range(v, v + h):
                t = (y - v) / max(1, h - 1)
                c = mezcla(VERDE_CL, VERDE, t) if cara not in ('arriba', 'abajo') else (VERDE if cara == 'arriba' else VIENTRE)
                q = p.rng.random()
                p.put(x, y, aclarar(c, 0.12) if q < 0.12 else oscurecer(c, 0.1) if q < 0.24 else c)
        if bandas and cara in ('lado_a', 'lado_b'):
            for k, x in enumerate(range(u + 1, u + w, 3)):   # bandas verticales: amarillo arriba, turquesa abajo
                for y in range(v, v + h - 1):
                    if p.rng.random() < 0.9:
                        p.put(x, y, AMAR if y < v + h // 2 else TURQ)
                if x + 1 < u + w and h > 3:
                    p.put(x + 1, v + h // 2, TURQ)
            for _ in range(w * h // 10):     # motas naranjas
                p.put(u + p.rng.randrange(w), v + p.rng.randrange(max(1, h - 1)), NARANJA)
            for x in range(u, u + w):       # línea lateral clara y vientre
                p.put(x, v + h - 2, aclarar(VIENTRE, 0.25))
                p.put(x, v + h - 1, VIENTRE)
        if cara == 'arriba':
            for y in range(v, v + h, 2):
                p.put(u + w // 2, y, VERDE_OS)
    return f


def cresta(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            diente = (x - u) % 2 == 0
            if cara in ('lado_a', 'lado_b') and y == v and not diente:
                p.put(x, y, (0, 0, 0, 0))      # borde dentado
            else:
                p.put(x, y, AMAR if diente and y <= v + 1 else VERDE_CL)


def cabeza(p, cara, r):
    piel(False)(p, cara, r)
    u, v, w, h = r
    if cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):   # labio y línea de la boca hasta atrás
            p.put(x, v + h - 1, BOCA)
            p.put(x, v + h - 2, AMAR if (x - u) % 2 else VERDE_CL)
        x = u + w - 1 if cara == 'lado_a' else u
        p.put(x, v + 1, TURQ)
    elif cara == 'frente':
        p.put(u, v + h - 1, BOCA); p.put(u + w - 1, v + h - 1, BOCA)
        p.put(u + w // 2, v + 1, VERDE_OS)


def casco(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, mezcla(VERDE_CL, VERDE, (y - v) / max(1, h - 1)))
    if cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, AMAR)   # borde amarillo del casco
            if (x - u) % 2 == 0:
                p.put(x, v, (0, 0, 0, 0))


def torreta(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, VERDE if (x + y) % 3 else VERDE_OS)   # escamitas en anillos
    if cara in ('frente', 'lado_a', 'lado_b'):
        p.put(u + w // 2, v + h // 2, IRIS)
        if w > 1 and cara == 'frente':
            p.put(u + w // 2, v + h // 2, OJO)


def lengua(p, cara, r):
    p.liso(r, cara, LENGUA)


def pata(p, cara, r):
    piel(False)(p, cara, r)
    u, v, w, h = r
    for x in range(u, u + w):
        p.put(x, v + h - 1, VERDE_OS)


def pinza(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, VERDE_OS if (x - u) % 2 == 0 else VERDE)


def modelo():
    tipo()
    tramo = lambda n, rot, z0, largo, hijos=(): P(n, (0, 0, z0), (rot, 0, 0), cajas=[C((-0.5, -0.5, 0), (1, 1, largo), piel(False), clave='cola%d' % largo)], hijos=hijos)
    cuerpo = P('body', (0, 19.5, 0), cajas=[
        C((-1.5, -2.5, -4), (3, 5, 7), piel()),
        C((-1, -3, -3.5), (2, 1, 6), piel(False), clave='lomo'),
        C((-0.5, -4.5, -3.5), (1, 2, 7), cresta),
        C((-1.5, 2, -3), (3, 1, 5), piel(False), clave='vientre'),
    ], hijos=[
        P('tail', (0, 0.5, 3), (-15, 0, 0), cajas=[C((-1, -1, 0), (2, 2, 3), piel(False), clave='cola_base'),
                                               C((-0.5, -1.8, 0), (1, 1, 3), cresta, clave='cresta_cola')], hijos=[
            tramo('tail2', -50, 3, 3, [tramo('tail3', -65, 3, 3, [tramo('tail4', -75, 3, 2)])]),
        ]),
    ])
    cab = P('head', (0, 19, -4), cajas=[
        C((-1.5, -2, -3), (3, 4, 3), cabeza),
        C((-1, -1, -4), (2, 3, 1), cabeza, clave='hocico'),
        C((-1, -4, -1.5), (2, 2, 3), casco, clave='casco'),
        C((-0.5, -5.5, -0.5), (1, 2, 3), casco, clave='casco_alto'),
    ], hijos=[
        P('right_eye', (-1.4, -0.8, -1.8), cajas=[C((-1, -1, -1), (1, 2, 2), torreta, clave='ojo')]),
        P('left_eye', (1.4, -0.8, -1.8), cajas=[C((0, -1, -1), (1, 2, 2), torreta, clave='ojo')]),
        P('tongue', (0, 1, -4), cajas=[C((-0.5, -0.5, -1), (1, 1, 1), lengua)]),
    ])
    pata_p = lambda n, x, z: P(n, (x, 21, z), cajas=[
        C((-0.5, 0, -0.5), (1, 3, 1), pata, clave='pata'),
        C((-1, 2.5, -1), (2, 1, 2), pinza, clave='pinza'),
    ])
    return P('root', hijos=[cuerpo, cab, pata_p('right_front_leg', -1.8, -2.5), pata_p('left_front_leg', 1.8, -2.5),
                            pata_p('right_hind_leg', -1.8, 2), pata_p('left_hind_leg', 1.8, 2)])
