"""Leopardo: felino esbelto de pelaje dorado con rosetas oscuras y cola larga."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar

SEMILLA = [0]
BASE = {'LOMO': 'd8b050', 'LOMO2': 'c4a038', 'VIENTRE': 'f4ecd0', 'MOTA': '2a1c10', 'MOTA2': '1a1008', 'OJO': 'a8d030', 'NARIZ': 'd88888'}
TIPOS = [None] + [
    {'LOMO': '2a2422', 'LOMO2': '221c1a', 'VIENTRE': '3a342e', 'MOTA': '4a403a', 'MOTA2': '0a0808', 'OJO': 'e0b820'},
    {'LOMO': 'e4dcc4', 'LOMO2': 'd4ccb4', 'VIENTRE': 'f8f4e8', 'MOTA': '5a5048', 'MOTA2': '2a2420', 'OJO': 'a8d0e0'},
    {'LOMO': 'e0a050', 'LOMO2': 'cc8c40', 'VIENTRE': 'f4dcb0', 'MOTA': '5a2a10', 'MOTA2': '2a1208'}]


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


def fondo(p, x, y):
    col = LOMO if p.rng.random() > 0.3 else LOMO2
    if (x * 3 + y * 5) % 7 < 2:
        col = mezcla(col, LOMO2, 0.5)
    if p.rng.random() < 0.07:
        col = aclarar(col, 0.1)
    return col


def roseta(p, col, x, y, u, v):
    """Rosetas alargadas: anillo oscuro de 4x3 con centro dorado oscuro, en filas desfasadas, y motas en los huecos."""
    fila = (y - v + 3) // 4
    cx = (x - u + (2 if fila % 2 else 0)) % 5
    ly = (y - v + 3) % 4
    if cx < 4 and ly < 3:
        if cx in (1, 2) and ly == 1:
            return oscurecer(LOMO, 0.2)
        if p.rng.random() > 0.1:
            return MOTA
    elif p.rng.random() < 0.3:
        return MOTA                                                 # motas sueltas entre rosetas
    return col


def pelo(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            t = (y - v) / max(1, h - 1)
            col = fondo(p, x, y)
            if cara in ('arriba', 'lado_a', 'lado_b'):
                col = roseta(p, col, x, y, u, v)
            if cara == 'abajo' or (cara in ('lado_a', 'lado_b', 'frente', 'detras') and t > 0.72):
                col = mezcla(col, VIENTRE, 0.9 if cara == 'abajo' else 0.7)
            p.put(x, y, col)


def cara_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            col = fondo(p, x, y)
            if cara in ('arriba', 'lado_a', 'lado_b', 'frente') and p.rng.random() < 0.16:
                col = MOTA                                          # motas pequeñas de la cara
            if cara == 'abajo':
                col = mezcla(col, VIENTRE, 0.9)
            p.put(x, y, col)
    if cara == 'frente':
        p.put(u + 1, v + 1, OJO); p.put(u + w - 2, v + 1, OJO)
        p.put(u + 1, v + 2, MOTA2); p.put(u + w - 2, v + 2, MOTA2)   # lágrima negra
        p.put(u + 1, v, oscurecer(LOMO2, 0.3)); p.put(u + w - 2, v, oscurecer(LOMO2, 0.3))
        for x in range(u + 1, u + w - 1):
            p.put(x, v + h - 1, mezcla(VIENTRE, LOMO, 0.3))
    if cara in ('lado_a', 'lado_b'):
        ex = u + w - 2 if cara == 'lado_a' else u + 1
        p.put(ex, v + 1, OJO)
        p.put(ex, v + 2, MOTA2)
        p.put(ex + (-1 if cara == 'lado_a' else 1), v + 3, MOTA2)     # lágrima hacia la boca


def hocico_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            c = mezcla(LOMO, VIENTRE, 0.65)
            if p.rng.random() < 0.15:
                c = aclarar(c, 0.08)
            p.put(x, y, c)
    if cara == 'frente':
        p.put(u + w // 2, v, NARIZ)
        if w > 1:
            p.put(u + w // 2 - 1, v, NARIZ)
        for x in range(u, u + w):
            p.put(x, v + h - 1, MOTA2)                              # boca
        p.put(u, v + h - 2, MOTA); p.put(u + w - 1, v + h - 2, MOTA)  # puntos de los bigotes
    if cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, mezcla(MOTA2, VIENTRE, 0.4))


def nariz_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, NARIZ)


def mejilla_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            c = mezcla(LOMO, VIENTRE, 0.4)
            if p.rng.random() < 0.2:
                c = aclarar(c, 0.1)
            p.put(x, y, c)


def oreja_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            c = LOMO2
            if cara == 'frente':
                c = mezcla(NARIZ, VIENTRE, 0.55) if 0 < x - u < w - 1 or w < 3 else LOMO2
            if cara == 'detras':
                c = MOTA2                                           # reverso negro
                if x == u + w // 2 and y == v + 1:
                    c = (236, 232, 220)                             # mancha blanca
            if cara == 'arriba':
                c = MOTA2
            p.put(x, y, c)


def ojo_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, OJO)


def ceja_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, mezcla(LOMO2, MOTA2, 0.45))


def mandibula_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, mezcla(VIENTRE, LOMO, 0.15))


def vientre_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, mezcla(VIENTRE, LOMO2, 0.25) if p.rng.random() > 0.25 else VIENTRE)


def colmillo_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, (240, 236, 220))


def bigote_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, (232, 228, 214))


def muslo_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            col = fondo(p, x, y)
            if cara in ('lado_a', 'lado_b') and (x * 2 + y * 3) % 5 == 0:
                col = MOTA                                          # manchas macizas
            if cara == 'frente' or cara == 'detras':
                col = mezcla(col, VIENTRE, 0.3) if y - v > h // 2 else col
            p.put(x, y, col)


def pata_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            col = fondo(p, x, y)
            if cara in ('lado_a', 'lado_b', 'frente', 'detras') and (x * 2 + y * 3) % 6 == 0:
                col = MOTA
            if y >= v + h - 1:
                col = mezcla(col, VIENTRE, 0.5)                     # zarpa clara
            p.put(x, y, col)


def garra_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, mezcla(VIENTRE, MOTA2, 0.15))


def punta_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, MOTA2 if cara != 'abajo' else mezcla(VIENTRE, MOTA2, 0.3))


def cola_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            col = fondo(p, x, y)
            if cara == 'abajo':
                col = mezcla(col, VIENTRE, 0.8)
            elif (x - u) % 3 == 2:
                col = MOTA                                          # anillos de la cola
            p.put(x, y, col)


def cuello_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            col = fondo(p, x, y)
            if cara in ('arriba', 'lado_a', 'lado_b') and p.rng.random() < 0.2:
                col = MOTA
            if cara == 'abajo' or (y - v) / max(1, h - 1) > 0.6:
                col = mezcla(col, VIENTRE, 0.8)                     # garganta clara
            p.put(x, y, col)


def modelo():
    tipo()
    cabeza = P('head', (0, 15, -7), cajas=[
        C((-2.5, -2.5, -4), (5, 5, 4), cara_l, clave='craneo'),
        C((-1.5, 0, -6), (3, 2, 2), hocico_l, clave='hocico'),
        C((-1, 1.7, -5.5), (2, 1, 2), mandibula_l, clave='mandibula'),
        C((-0.5, -0.5, -6.6), (1, 1, 1), nariz_l, clave='nariz'),
        C((-2.5, -3, -3), (5, 1, 2), ceja_l, clave='ceja'),
        C((-3.5, -0.5, -3.5), (1, 3, 3), mejilla_l, clave='mejilla'),
        C((2.5, -0.5, -3.5), (1, 3, 3), mejilla_l, clave='mejilla'),
        C((-0.5, 1.2, -6.1), (1, 1, 1), colmillo_l, clave='colmillo'),
        C((-4.5, 0.3, -4.5), (2, 1, 1), bigote_l, clave='bigote'),
        C((2.5, 0.3, -4.5), (2, 1, 1), bigote_l, clave='bigote'),
        C((-4.5, 1.2, -4.5), (2, 1, 1), bigote_l, clave='bigote'),
        C((2.5, 1.2, -4.5), (2, 1, 1), bigote_l, clave='bigote'),
        C((-3, -4, -1.5), (2, 2, 1), oreja_l, clave='orejaD'),
        C((1, -4, -1.5), (2, 2, 1), oreja_l, clave='orejaI'),
    ])
    cola = P('tail', (0, -1, 6.5), cajas=[
        C((-1, -1, 0), (2, 2, 7), cola_l, clave='cola1'),
        C((-1, -0.5, 7), (2, 2, 4), cola_l, clave='cola2'),
        C((-1, -1, 11), (2, 2, 3), cola_l, clave='cola3'),
        C((-1, -2, 14), (2, 2, 2), punta_l, clave='punta'),
    ])
    body = P('body', (0, 15.5, 0), cajas=[
        C((-3, -3, -6.5), (6, 6, 4), pelo, clave='pecho'),
        C((-2, -2.5, -2.5), (4, 4, 6), pelo, clave='cintura'),
        C((-2.5, -2.5, 3.5), (5, 5, 3), pelo, clave='grupa'),
        C((-2.5, -3.5, -5), (2, 1, 3), pelo, clave='escapula'),
        C((0.5, -3.5, -5), (2, 1, 3), pelo, clave='escapula'),
        C((-2.5, -2, -9.5), (5, 4, 3), cuello_l, clave='cuello'),
        C((-1.5, 2.5, -2.5), (3, 1, 5), vientre_l, clave='barriga'),
        C((-3.5, -2, 2), (1, 5, 5), pelo, clave='anca'),
        C((2.5, -2, 2), (1, 5, 5), pelo, clave='anca'),
    ], hijos=[cola])

    def pata(n, x, z, tras):
        cajas = [
            C((-2, -1, -2), (4, 4, 4), muslo_l, clave='muslot') if tras else C((-1.5, 0, -1.5), (3, 3, 3), muslo_l, clave='muslo'),
            C((-1, 3, -1), (2, 2, 2), pata_l, clave='canilla'),
            C((-1.5, 5, -2.5), (3, 1, 4), pata_l, clave='zarpa'),
            C((-1.5, 5, -3.2), (1, 1, 1), garra_l, clave='dedo'),
            C((-0.5, 5, -3.2), (1, 1, 1), garra_l, clave='dedo'),
            C((0.5, 5, -3.2), (1, 1, 1), garra_l, clave='dedo'),
        ]
        if tras:
            cajas.append(C((-1, 2, 1), (2, 1, 1), pata_l, clave='jarrete'))
        return P(n, (x, 18, z), cajas=cajas)
    return P('root', hijos=[body, cabeza,
                            pata('right_front_leg', -2, -4.5, False), pata('left_front_leg', 2, -4.5, False),
                            pata('right_hind_leg', -1.5, 4.5, True), pata('left_hind_leg', 1.5, 4.5, True)])
