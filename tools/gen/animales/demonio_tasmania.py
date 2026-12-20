"""Demonio de Tasmania (Sarcophilus harrisii): marsupial robusto y bajo, negro con una franja blanca en el pecho y a menudo
manchas blancas en el anca, cabeza enorme y ancha con mandíbula potente, orejas rosadas casi sin pelo que se enrojecen,
bigotes claros, cola gruesa y corta donde guarda grasa. Variantes: negro con franja, doble mancha blanca, pardo grisáceo y albino (raro)."""
from modelo import C, P
from comun import *
from pintura import pelaje, mezcla, oscurecer, aclarar

SEMILLA = [0]
BASE = dict(PELO='1c1818', LOMO='141010', CLARO='2a2424', VIENTRE='221e1e', HOCICO='2e2626', NARIZ='d08080', BLANCO='f0ece4',
            OREJA='d07878', OJO='0a0808', UNA='8a8078', BOCA='8a2a2a', DIENTE='f0ece0', MANCHA_ANCA='0')
TIPOS = [None,
         dict(MANCHA_ANCA='1'),
         dict(PELO='3a3028', LOMO='2a221c', CLARO='4e4238', VIENTRE='44382e', HOCICO='54483c', BLANCO='e4dccc', OREJA='c08070', MANCHA_ANCA='1'),
         dict(PELO='d8d0c4', LOMO='cac2b4', CLARO='e6dfd4', VIENTRE='eee8de', HOCICO='e0d4c8', BLANCO='fffaf2', NARIZ='e49a9a', OREJA='e8a0a0',
              OJO='7a1c24', UNA='d8cfc0', MANCHA_ANCA='0')]
G = {}


def tipo():
    g = globals()
    d = dict(BASE)
    t = TIPOS[SEMILLA[0] // 13]
    if t:
        d.update(t)
    for k, v in d.items():
        g[k] = v if k == 'MANCHA_ANCA' else hx(v)


def restaurar():
    globals().update({k: (v if k == 'MANCHA_ANCA' else hx(v)) for k, v in BASE.items()})


def cuerpo_l(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, PELO if cara != 'arriba' else LOMO, CLARO, mechon=0.07, densidad=0.3)
    if cara == 'abajo':
        pelaje(p, r, cara, VIENTRE, PELO, mechon=0.05)


def pecho_l(p, cara, r):
    """Pecho: franja blanca ancha que cruza de lado a lado por delante (la marca del demonio)."""
    u, v, w, h = r
    pelaje(p, r, cara, PELO if cara != 'arriba' else LOMO, CLARO, mechon=0.07, densidad=0.3)
    if cara in ('frente', 'lado_a', 'lado_b'):
        for x in range(u, u + w):
            for y in range(v + 1, v + h - 1):
                if p.rng.random() < 0.88:
                    p.put(x, y, BLANCO if p.rng.random() > 0.15 else mezcla(BLANCO, PELO, 0.3))


def grupa_l(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, PELO if cara != 'arriba' else LOMO, CLARO, mechon=0.07, densidad=0.3)
    if MANCHA_ANCA == '1' and cara in ('lado_a', 'lado_b', 'arriba'):
        for x in range(u + 1, u + w - 1):
            for y in range(v + 1, v + max(2, h - 1)):
                if p.rng.random() < 0.85:
                    p.put(x, y, BLANCO)


def craneo(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, PELO, CLARO, mechon=0.05)
    if cara == 'frente':
        for x0, x1 in ((u, u + 1), (u + w - 1, u + w - 2)):
            p.put(x0, v + 2, oscurecer(PELO, 0.5)); p.put(x1, v + 2, OJO)
            p.put(x1, v + 1, mezcla(OJO, hx('ffffff'), 0.45))
            p.put(x0, v + 1, PELO)
        for x in (u + 2, u + w - 3):                   # bigotes claros sobre el ojo
            p.put(x, v, mezcla(PELO, BLANCO, 0.45))
    elif cara in ('lado_a', 'lado_b'):
        xf = u + w - 1 if cara == 'lado_a' else u
        d = -1 if cara == 'lado_a' else 1
        for k in (1, 2):
            p.put(xf + d * k, v + 2, OJO)
        p.put(xf + d * 2, v + 1, mezcla(OJO, hx('ffffff'), 0.45))
        for y in range(v + 3, v + h):
            p.put(xf + d * 3, y, mezcla(PELO, BLANCO, 0.2))          # bigotes


def hocico(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, HOCICO, PELO, mechon=0.04)
    if cara == 'frente':
        for x in range(u + 1, u + w - 1):
            p.put(x, v, NARIZ)                                       # nariz rosada ancha
        for x in range(u, u + w):
            p.put(x, v + h - 1, mezcla(HOCICO, BLANCO, 0.3))
    if cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, mezcla(HOCICO, BLANCO, 0.25))


def mejilla(p, cara, r):
    pelaje(p, r, cara, PELO, CLARO, mechon=0.07)


def mandibula(p, cara, r):
    u, v, w, h = r
    p.liso(r, cara, HOCICO)
    if cara in ('frente', 'lado_a', 'lado_b', 'arriba'):
        for x in range(u, u + w):
            p.put(x, v, DIENTE if (x - u) % 2 == 0 else BOCA)


def oreja(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, OREJA, mezcla(OREJA, PELO, 0.3), mechon=0.05)
    if cara in ('frente',):
        for x in range(u, u + w):
            p.put(x, v, mezcla(OREJA, PELO, 0.5))
    if cara in ('detras', 'lado_a', 'lado_b'):
        for x in range(u, u + w):
            for y in range(v, v + h):
                if y == v or p.rng.random() < 0.45:
                    p.put(x, y, mezcla(PELO, OREJA, 0.35))


def pata(p, cara, r):
    pelaje(p, r, cara, PELO, CLARO, mechon=0.06)


def pie(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, mezcla(PELO, UNA, 0.15), PELO, mechon=0.04)
    if cara == 'frente':
        for x in range(u, u + w):
            p.put(x, v + h - 1, UNA if (x - u) % 2 == 0 else PELO)


def cola(parte):
    def f(p, cara, r):
        pelaje(p, r, cara, PELO if parte == 'base' else mezcla(PELO, CLARO, 0.3), LOMO, mechon=0.1, densidad=0.4)
    return f


def modelo():
    tipo()
    cuerpo = P('body', (0, 17, 0), cajas=[
        C((-3.5, -3.5, -7), (7, 7, 5), pecho_l, clave='pecho'),
        C((-3, -3.2, -2), (6, 6, 5), cuerpo_l, clave='cintura'),
        C((-3.5, -3.7, 3), (7, 7, 4), grupa_l, clave='grupa'),
        C((-2.5, 3, -6), (5, 1, 10), cuerpo_l, clave='panza'),
    ], hijos=[
        P('tail', (0, -2, 7), (30, 0, 0), cajas=[
            C((-1.5, 0, -1.5), (3, 3, 3), cola('base'), clave='cola1'),
            C((-1.5, 2.5, -1.5), (3, 3, 3), cola('media'), clave='cola2'),
        ]),
    ])
    cabeza = P('head', (0, 16.5, -7.5), cajas=[
        C((-3.5, -3, -5), (7, 6, 5), craneo, clave='craneo'),
        C((-4, -1, -4), (1, 3, 3), mejilla, clave='mejilla'), C((3, -1, -4), (1, 3, 3), mejilla, clave='mejilla'),
        C((-2, -0.5, -8), (4, 2, 3), hocico, clave='hocico'),
        C((-3, -2, -0.5), (6, 5, 4), mejilla, clave='nuca'),
    ], hijos=[
        P('jaw', (0, 1.5, -5), cajas=[C((-1.5, 0, -3.3), (3, 1, 4), mandibula, clave='mandibula')]),
        P('right_ear', (-2.8, -3, -1.8), (0, 0, -22), cajas=[C((-1.5, -3, -0.5), (3, 3, 1), oreja, clave='oreja')]),
        P('left_ear', (2.8, -3, -1.8), (0, 0, 22), cajas=[C((-1.5, -3, -0.5), (3, 3, 1), oreja, clave='oreja')]),
    ])
    pt = lambda n, x, z, y: P(n, (x, y, z), cajas=[
        C((-1.5, -1, -1.5), (3, 4, 3), pata, clave='muslo'),
        C((-1.5, 2.5, -1.5), (3, 2, 3), pata, clave='pata'),
        C((-1.5, 4, -2.5), (3, 1, 4), pie, clave='pie'),
    ])
    return P('root', hijos=[
        cuerpo, cabeza,
        pt('right_front_leg', -2.5, -5, 19.5), pt('left_front_leg', 2.5, -5, 19.5),
        pt('right_hind_leg', -2.5, 5, 19.5), pt('left_hind_leg', 2.5, 5, 19.5),
    ])
