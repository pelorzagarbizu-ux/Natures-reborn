"""Foca común (v2): cuerpo rechoncho en forma de huso con manchitas oscuras en anillo, vientre claro,
cabeza redonda de ojos enormes, bigotes y narinas en V, aletas delanteras con uñas y aletas traseras en abanico."""
from modelo import C, P
from comun import *
from pintura import pelaje, rosetas, franja_vientre, oscurecer, aclarar

LOMO = hx('5f646d'); GRIS = hx('80858e'); GRIS_CL = hx('a3a7ae'); VIENTRE = hx('cfd1d3'); VIENTRE_OS = hx('b7babe')
MOTA = hx('3c3f45'); MOTA_CL = hx('6c7078'); OJO = hx('08080a'); BRILLO = hx('c8ccd2'); NARIZ = hx('2a2b30')
UNA = hx('2e2a28'); BIGOTE = hx('efeee8')
ARPA = None; DENS = 7

SEMILLA = [0]
# Aspectos: 0 común (gris moteada), 1 de Groenlandia (plateada con 'arpa' oscura), 2 monje (parda, vientre claro, grande),
# 3 de Weddell (oscura con motitas claras, grande)
BASE = dict(LOMO='5f646d', GRIS='80858e', GRIS_CL='a3a7ae', VIENTRE='cfd1d3', VIENTRE_OS='b7babe', MOTA='3c3f45', MOTA_CL='6c7078', ARPA=None, DENS=7)
TIPOS = [None,
         dict(LOMO='b9b8b0', GRIS='d2d1ca', GRIS_CL='e8e7e0', VIENTRE='f4f3ee', VIENTRE_OS='dedcd4', MOTA='2a2a2c', MOTA_CL='58585c', ARPA='2c2c30', DENS=40),
         dict(LOMO='4a3a30', GRIS='5e4a3c', GRIS_CL='7a6250', VIENTRE='e4dccc', VIENTRE_OS='c8bca8', MOTA='382a22', MOTA_CL='5a4838', DENS=60),
         dict(LOMO='3c3a42', GRIS='5a5a66', GRIS_CL='a8a8b4', VIENTRE='c0c0c8', VIENTRE_OS='9a9aa6', MOTA='cfd0d8', MOTA_CL='8a8a96', DENS=4)]


def tipo():
    g = globals()
    d = dict(BASE)
    t = TIPOS[SEMILLA[0] // 13]
    if t:
        d.update(t)
    for k, v in d.items():
        g[k] = hx(v) if isinstance(v, str) else v


def restaurar():
    globals().update({k: (hx(v) if isinstance(v, str) else v) for k, v in BASE.items()})


def motas(p, r, cara, densidad=7):
    """Moteado de foca común: puntitos sueltos de 1-2 px y algún anillito pequeño, más densos en el lomo."""
    u, v, w, h = r
    n = max(1, (w * h) // max(1, densidad * DENS // 7))
    for _ in range(n):
        x, y = u + p.rng.randrange(w), v + p.rng.randrange(h)
        if cara != 'arriba' and (y - v) > h * 0.7:
            continue
        t = p.rng.random()
        if t < 0.55:
            p.put(x, y, MOTA)
        elif t < 0.85:
            p.put(x, y, MOTA); p.put(min(u + w - 1, x + 1), y, MOTA_CL)
        else:
            for dx, dy in ((0, -1), (-1, 0), (1, 0), (0, 1)):
                if u <= x + dx < u + w and v <= y + dy < v + h:
                    p.put(x + dx, y + dy, MOTA)


def moteado(vientre=2, sem=0):
    def f(p, cara, r):
        if cara == 'abajo':
            pelaje(p, r, cara, VIENTRE, VIENTRE_OS, mechon=0.04)
            return
        pelaje(p, r, cara, LOMO if cara == 'arriba' else GRIS, GRIS_CL, mechon=0.05, densidad=0.12)
        motas(p, r, cara)
        if ARPA and sem in (2, 3) and cara in ('arriba', 'lado_a', 'lado_b'):
            # la 'arpa': silla oscura que cubre el lomo y baja por los costados
            u, v, w, h = r
            for x in range(u, u + w):
                for y in range(v, v + h):
                    lim = h if cara == 'arriba' else h * 0.4
                    if (y - v) < lim and (cara != 'arriba' or 1 <= (x - u) < w - 1):
                        p.put(x, y, ARPA)
        if vientre:
            franja_vientre(p, r, cara, VIENTRE, vientre)
    return f


def cabeza_pinta(p, cara, r):
    u, v, w, h = r
    if cara == 'abajo':
        pelaje(p, r, cara, VIENTRE, VIENTRE)
        return
    pelaje(p, r, cara, GRIS if cara != 'arriba' else LOMO, GRIS_CL, mechon=0.04, densidad=0.1)
    motas(p, r, cara, densidad=10)
    if cara == 'frente':
        # ojos grandes, negros y brillantes
        for x0 in (u, u + w - 2):
            for dx in range(2):
                for dy in range(2):
                    p.put(x0 + dx, v + 1 + dy, OJO)
            p.put(x0 + (1 if x0 == u else 0), v + 1, BRILLO)
        for x in range(u + 1, u + w - 1):
            p.put(x, v + h - 1, VIENTRE)


def morro(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, GRIS_CL, VIENTRE, mechon=0.04)
    if cara == 'frente':
        p.put(u + w // 2 - 1, v, NARIZ); p.put(u + w // 2, v, NARIZ)
        p.put(u + w // 2 - 1, v + 1, NARIZ)
        for x in (u, u + w - 1):
            p.put(x, v + 1, MOTA)
        for x in range(u, u + w):
            p.put(x, v + h - 1, VIENTRE_OS)


def aleta(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, LOMO, GRIS, mechon=0.05)
    if cara in ('frente', 'lado_a', 'lado_b'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, UNA if (x - u) % 2 == 0 else LOMO)


def abanico(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, LOMO if (x - u) % 2 else oscurecer(LOMO, 0.15))


def modelo():
    tipo()
    cuerpo = P('body', (0, 19.5, 0), cajas=[
        C((-3.2, -3, -6), (7, 6, 5), moteado(2, 1)),          # pecho
        C((-3.7, -3.8, -1.5), (8, 7, 6), moteado(2, 2)),      # barriga, lo más gordo
        C((-1.5, 2.6, -5), (3, 1, 8), lambda p, c, r: pelaje(p, r, c, VIENTRE, VIENTRE_OS)),
    ], hijos=[
        P('rear', (0, 0.5, 4.5), cajas=[C((-2.7, -2.7, 0), (6, 5, 5), moteado(1, 3))], hijos=[
            P('tail', (0, 0.8, 5), cajas=[
                C((-3.5, 0, 0), (3, 1, 4), abanico), C((0.5, 0, 0), (3, 1, 4), abanico),
                C((-1.5, -0.5, -0.5), (3, 2, 2), moteado(0, 4)),
            ]),
        ]),
        P('right_flipper', (-3.5, 1.5, -3.5), (0, 0, 30), cajas=[C((-1, 0, -1.5), (1, 4, 3), aleta, clave='aleta')]),
        P('left_flipper', (3.5, 1.5, -3.5), (0, 0, -30), cajas=[C((0, 0, -1.5), (1, 4, 3), aleta, clave='aleta')]),
    ])
    cabeza = P('head', (0, 17.3, -6), cajas=[
        C((-2, -1.5, -1), (4, 4, 2), moteado(1, 5)),                        # cuello grueso
        C((-2.7, -2.7, -5.5), (5, 5, 5), cabeza_pinta),
        C((-1.5, -0.2, -7), (3, 2.5, 2), morro),
        C((-4, 0.5, -6.5), (8, 2, 0), plano_recortado(BIGOTE, None, 0.35)),
    ])
    return P('root', hijos=[cuerpo, cabeza])
