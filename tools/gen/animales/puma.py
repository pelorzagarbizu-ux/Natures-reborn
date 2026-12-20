"""Puma (Puma concolor): felino grande de color liso, cuerpo largo y bajo, patas traseras potentes, cabeza pequeña y
redonda con hocico blanco y bigotes negros, dorso de las orejas negro, garganta y vientre blancos y una cola larguísima
con la punta negra que cuelga y se curva hacia arriba. Variantes: leonado, plateado, rojizo y claro (raro)."""
from modelo import C, P
from comun import *
from pintura import pelaje, mezcla, oscurecer, aclarar

SEMILLA = [0]
BASE = dict(LEON='b88a5a', LEON_OS='9a6c40', LEON_CL='d0a874', BLANCO='f0e6d8', NEGRO='1e1814', NARIZ='c87868', OJO='c8b040', PUNTA='1e1814')
TIPOS = [None,
         dict(LEON='9c9486', LEON_OS='7c7468', LEON_CL='b8b0a0', BLANCO='e8e4dc', OJO='b8c050'),
         dict(LEON='b4724a', LEON_OS='945230', LEON_CL='cc9266', BLANCO='f2e2d0', NARIZ='b8605c', OJO='c8a030'),
         dict(LEON='d8c8a4', LEON_OS='bca880', LEON_CL='e8dcc0', BLANCO='faf4e8', NARIZ='d88888', OJO='8ab0c0', NEGRO='54483c', PUNTA='54483c')]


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


def cuerpo_l(p, cara, r):
    u, v, w, h = r
    if cara == 'arriba':
        pelaje(p, r, cara, LEON_OS, LEON, mechon=0.06, densidad=0.25)
    elif cara == 'abajo':
        pelaje(p, r, cara, BLANCO, BLANCO, mechon=0.04)
    else:
        pelaje(p, r, cara, LEON, mezcla(LEON, LEON_CL, 0.5), mechon=0.06, densidad=0.25)
        for x in range(u, u + w):                       # el vientre blanquea
            p.put(x, v + h - 1, mezcla(LEON_CL, BLANCO, 0.6))
            if p.rng.random() < 0.4:
                p.put(x, v + h - 2, mezcla(LEON_CL, BLANCO, 0.3))


def pecho_l(p, cara, r):
    pelaje(p, r, cara, mezcla(BLANCO, LEON_CL, 0.3), BLANCO, mechon=0.05)


def cuello_l(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, LEON if cara != 'abajo' else BLANCO, LEON_CL, mechon=0.06)
    if cara in ('lado_a', 'lado_b', 'frente'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, BLANCO); p.put(x, v + h - 2, mezcla(LEON_CL, BLANCO, 0.5))


def craneo(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, LEON, LEON_CL, mechon=0.05)
    if cara == 'frente':
        for x0, x1 in ((u, u + 1), (u + w - 1, u + w - 2)):       # ojo grande: borde oscuro por fuera, iris y pupila hacia dentro
            p.put(x0, v + 2, NEGRO); p.put(x1, v + 2, OJO)
            p.put(x0, v + 1, LEON_OS); p.put(x1, v + 1, BLANCO)      # ceja
            p.put(x1, v + 3, NEGRO)                                 # lagrimal
        p.put(u + 2, v + 2, NEGRO); p.put(u + w - 3, v + 2, NEGRO)    # pupilas
        p.put(u + w // 2, v, LEON_OS); p.put(u + w // 2 - 1, v, LEON_OS)
    elif cara in ('lado_a', 'lado_b'):
        d = 1 if cara == 'lado_a' else -1
        xf = u + w - 1 if cara == 'lado_a' else u                 # borde de delante de la cara lateral
        p.put(xf - d, v + 2, OJO); p.put(xf - 2 * d, v + 2, OJO)
        p.put(xf, v + 2, NEGRO); p.put(xf - d, v + 1, BLANCO); p.put(xf - d, v + 3, NEGRO)
        for x in range(u, u + w):
            p.put(x, v + h - 1, BLANCO)


def hocico(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, BLANCO, BLANCO, mechon=0.03)
    if cara == 'frente':
        p.put(u + w // 2, v, NARIZ); p.put(u + w // 2 - 1, v, NARIZ) if w > 2 else None
        for x in (u, u + w - 1):
            p.put(x, v + 1, NEGRO)
    if cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):
            p.put(x, v, NEGRO if (x - u) % 2 == 0 else LEON_OS)     # bigotes negros
    if cara == 'arriba':
        for y in range(v, v + h):
            p.put(u + w // 2, y, LEON_CL)


def mejilla(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, mezcla(LEON_CL, BLANCO, 0.5), BLANCO, mechon=0.08)
    if cara == 'frente':
        p.put(u, v, NEGRO)


def mandibula(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, BLANCO, BLANCO, mechon=0.02)
    if cara == 'arriba':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, NARIZ)


def oreja(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, LEON, LEON_OS)
    if cara == 'detras':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, NEGRO)
        p.put(u + w // 2, v + h - 1, mezcla(NEGRO, BLANCO, 0.4))
    elif cara == 'frente':
        for x in range(u, u + w):
            for y in range(v + 1, v + h):
                p.put(x, y, BLANCO if x != u else LEON_OS)
    elif cara == 'arriba':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, NEGRO)


def muslo(p, cara, r):
    pelaje(p, r, cara, LEON, mezcla(LEON, LEON_CL, 0.4), mechon=0.06, densidad=0.25)


def pata(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, mezcla(LEON, LEON_CL, 0.5), LEON_CL, mechon=0.05)
    if cara == 'frente':
        for y in range(v, v + h - 1):
            if p.rng.random() < 0.5:
                p.put(u + w // 2, y, oscurecer(LEON, 0.15))


def zarpa(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, LEON_CL, mezcla(BLANCO, LEON, 0.5), mechon=0.1, densidad=0.4)
    if cara == 'frente':
        for x in range(u, u + w, 2):
            p.put(x, v + h - 1, oscurecer(LEON, 0.35))             # dedos
    elif cara == 'abajo':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, mezcla(NARIZ, NEGRO, 0.5))


def cola(parte):
    def f(p, cara, r):
        if parte == 'punta':
            pelaje(p, r, cara, PUNTA, oscurecer(PUNTA, 0.1), mechon=0.06, densidad=0.4)
        else:
            pelaje(p, r, cara, LEON if parte == 'base' else mezcla(LEON, LEON_OS, 0.4), mezcla(LEON, LEON_CL, 0.5), mechon=0.08, densidad=0.4)
            if cara == 'abajo':
                pelaje(p, r, cara, mezcla(LEON_CL, BLANCO, 0.5), LEON_CL, mechon=0.06)
    return f


def modelo():
    tipo()
    cuerpo = P('body', (0, 13, 0), cajas=[
        C((-3, -3, -9), (6, 7, 7), cuerpo_l, clave='pecho'),
        C((-2.5, -2.8, -2), (5, 6, 6), cuerpo_l, clave='cintura'),
        C((-3, -3, 4), (6, 7, 5), cuerpo_l, clave='grupa'),
        C((-2, 3, -9.5), (4, 2, 4), pecho_l, clave='pechera'),
        C((-2.5, -3.6, -11), (5, 6, 3), cuello_l, clave='cuello'),
        C((-3.6, -1, 4), (1, 6, 5), muslo, clave='anca'), C((2.6, -1, 4), (1, 6, 5), muslo, clave='anca'),
        C((-3.6, -2, -8), (1, 5, 3), muslo, clave='hombro'), C((2.6, -2, -8), (1, 5, 3), muslo, clave='hombro'),
    ], hijos=[
        P('tail', (0, -1.5, 9), (15, 0, 0), cajas=[C((-1.5, 0, -1.5), (3, 6, 3), cola('base'), clave='cola1')], hijos=[
            P('tail_2', (0, 5.5, 0), (15, 0, 0), cajas=[C((-1.5, 0, -1.5), (3, 7, 3), cola('media'), clave='cola2')], hijos=[
                P('tail_tip', (0, 6.5, 0), (45, 0, 0), cajas=[C((-1.5, 0, -1.5), (3, 5, 3), cola('punta'), clave='cola3')])])]),
    ])
    cabeza = P('head', (0, 10, -11), cajas=[
        C((-3, -3, -5), (6, 5, 5), craneo, clave='craneo'),
        C((-3.5, -1, -4), (1, 3, 3), mejilla, clave='mejilla'), C((2.5, -1, -4), (1, 3, 3), mejilla, clave='mejilla'),
        C((-1.5, -0.5, -7.5), (3, 2, 3), hocico, clave='hocico'),
        C((-1, -0.8, -7.8), (2, 1, 1), color(NARIZ), clave='trufa'),
        C((-2, -2.5, -0.5), (4, 5, 4), cuello_l, clave='nuca'),   # se esconde dentro del cuello y lo sigue al bajar la cabeza
    ], hijos=[
        P('jaw', (0, 1.5, -4), cajas=[C((-1.5, 0, -3.8), (3, 1, 4), mandibula, clave='mandibula')]),
        P('right_ear', (-2.4, -3, -1.5), (0, 0, -12), cajas=[C((-1, -2, -0.5), (2, 2, 1), oreja, clave='oreja')]),
        P('left_ear', (2.4, -3, -1.5), (0, 0, 12), cajas=[C((-1, -2, -0.5), (2, 2, 1), oreja, clave='oreja')]),
    ])
    pt = lambda n, x, z: P(n, (x, 16.5, z), cajas=[
        C((-1.5, -1.5, -1.5), (3, 4, 3), muslo, clave='muslo'),
        C((-1, 2.5, -1), (2, 4, 2), pata, clave='pata'),
        C((-1.5, 6.5, -2.5), (3, 1, 4), zarpa, clave='zarpa'),
    ])
    return P('root', hijos=[
        cuerpo, cabeza,
        pt('right_front_leg', -2.2, -6.5), pt('left_front_leg', 2.2, -6.5),
        pt('right_hind_leg', -2.4, 6.5), pt('left_hind_leg', 2.4, 6.5),
    ])
