"""Puercoespín crestado (Hystrix cristata): cuerpo redondeado y bajo, pardo negruzco, con un enorme manto de púas largas
anilladas en blanco y negro que se barren hacia atrás, cresta de pelos blancos en la nuca, hocico romo y patas cortas con garras.
Las púas se erizan cuando se enfada. Variantes: crestado negro, indio pardo, del Cabo (muy blanco) y albino (raro)."""
from modelo import C, P
from comun import *
from pintura import pelaje, mezcla, oscurecer, aclarar, TRANSP

SEMILLA = [0]
BASE = dict(CUERPO='2a2420', CUERPO_CL='3a322c', PUA_OS='1e1a18', PUA_CL='f0ece4', CRESTA='e8e4dc', NARIZ='141010', UNA='5a5046', OJO='0e0a08')
TIPOS = [None,
         dict(CUERPO='4a3a2c', CUERPO_CL='5e4a38', PUA_OS='33261a', PUA_CL='eadfc6', CRESTA='dccfb4', UNA='6a5a48'),
         dict(CUERPO='1e1a18', CUERPO_CL='2c2622', PUA_OS='141210', PUA_CL='fffaf0', CRESTA='fffaf0'),
         dict(CUERPO='cfc2b2', CUERPO_CL='dfd4c6', PUA_OS='b6a894', PUA_CL='fffaf2', CRESTA='fffaf2', NARIZ='c07878', UNA='d8cfc0', OJO='7a1c24')]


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
    pelaje(p, r, cara, CUERPO, CUERPO_CL, mechon=0.08, densidad=0.3)


def lomo_l(p, cara, r):
    """Piel de bajo las púas: pardo con motas de púas cortas blancas."""
    u, v, w, h = r
    pelaje(p, r, cara, CUERPO, CUERPO_CL, mechon=0.1, densidad=0.35)
    for x in range(u, u + w):
        for y in range(v, v + h):
            if p.rng.random() < 0.12:
                p.put(x, y, mezcla(PUA_CL, CUERPO, 0.35))


def cabeza_l(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, CUERPO, CUERPO_CL, mechon=0.05)
    if cara in ('lado_a', 'lado_b'):
        xf = u + w - 1 if cara == 'lado_a' else u
        d = -1 if cara == 'lado_a' else 1
        for k in (1, 2):
            for y in (v + 1, v + 2):
                p.put(xf + d * k, y, OJO)
        p.put(xf + d * 2, v + 1, mezcla(OJO, hx('ffffff'), 0.55))
        for k in (1, 2):
            p.put(xf + d * k, v + 0, mezcla(CUERPO, PUA_CL, 0.35))
    elif cara == 'arriba':
        for x in range(u, u + w):
            for y in range(v, v + h):
                if p.rng.random() < 0.3:
                    p.put(x, y, mezcla(CUERPO, CRESTA, 0.5))


def hocico(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, CUERPO_CL, CUERPO, mechon=0.04)
    if cara == 'frente':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, NARIZ)


def mejilla(p, cara, r):
    pelaje(p, r, cara, CUERPO_CL, CUERPO, mechon=0.08)


def pata(p, cara, r):
    pelaje(p, r, cara, CUERPO, CUERPO_CL, mechon=0.06)


def una(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, UNA if (x + y) % 3 else mezcla(UNA, hx('ffffff'), 0.2))


def cresta_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        largo = p.rng.randrange(max(1, h - 2), h + 1)
        for y in range(v, v + h):
            c = CRESTA if p.rng.random() > 0.2 else mezcla(CRESTA, CUERPO, 0.35)
            p.put(x, y, c if y - v < largo else TRANSP)


def puas_l(p, cara, r):
    """Plano de púas: varillas sueltas de 1 px (algunas faltan, largos distintos) con la base oscura, anillos blancos y negros
    y la punta clara, para que se lea como un manto de púas y no como una lámina."""
    u, v, w, h = r
    for x in range(u, u + w):
        hueco = p.rng.random() < 0.28
        largo = max(3, int(h * (0.55 + 0.45 * p.rng.random())))
        fase = p.rng.randrange(3)
        for y in range(v, v + h):
            k = v + h - 1 - y                   # 0 en la base, largo-1 en la punta
            if k < 2:
                p.put(x, y, PUA_OS)                                   # la base siempre sujeta la púa
            elif hueco or k >= largo:
                p.put(x, y, TRANSP)
            elif k >= largo - 2:
                p.put(x, y, PUA_CL)
            else:
                p.put(x, y, PUA_CL if ((k + fase) // 3) % 2 == 0 else PUA_OS)


def modelo():
    tipo()
    cuerpo = P('body', (0, 17, 0), cajas=[
        C((-3, -3, -7), (6, 6, 5), pelo, clave='pecho'),
        C((-3.5, -3.5, -3), (7, 7, 6), lomo_l, clave='torso'),
        C((-3, -3, 3), (6, 6, 3), lomo_l, clave='grupa'),
        C((-2.5, 3, -6), (5, 1, 10), pelo, clave='panza'),
    ], hijos=[
        P('quills', (0, -3, -4), (-58, 0, 0), cajas=[
            C((-3, -9, 0), (6, 9, 0), puas_l, clave='p1'),
            C((-4, -10, 2), (8, 10, 0), puas_l, clave='p2'),
            C((-4, -11, 4), (8, 11, 0), puas_l, clave='p3'),
            C((-4, -11, 6), (8, 11, 0), puas_l, clave='p4'),
            C((-3.5, -10, 8), (7, 10, 0), puas_l, clave='p5'),
            C((-3, -9, 10), (6, 9, 0), puas_l, clave='p6'),
            C((0, -10, 1), (0, 10, 9), puas_l, clave='pm'),
        ]),
        P('right_quills', (-3.5, -2, 0), (0, 0, -38), cajas=[C((0, -8, -4), (0, 8, 10), puas_l, clave='pl1'),
                                                           C((0, -6, -2), (0, 6, 6), puas_l, clave='pl2')]),
        P('left_quills', (3.5, -2, 0), (0, 0, 38), cajas=[C((0, -8, -4), (0, 8, 10), puas_l, clave='pl1'),
                                                         C((0, -6, -2), (0, 6, 6), puas_l, clave='pl2')]),
    ])
    cabeza = P('head', (0, 17.5, -6.5), cajas=[
        C((-2, -2.5, -4), (4, 4, 4), cabeza_l, clave='craneo'),
        C((-1.5, -0.5, -6.5), (3, 3, 3), hocico, clave='hocico'),
        C((-2.5, -0.5, -3), (1, 2, 2), mejilla, clave='mejilla'), C((1.5, -0.5, -3), (1, 2, 2), mejilla, clave='mejilla'),
        C((-1, -4.5, -2.5), (2, 3, 4), cresta_l, clave='cresta'),
        C((-1.5, -1.5, -0.5), (3, 3, 3), pelo, clave='nuca'),
        C((-2.5, -3, -1.5), (1, 1, 1), mejilla, clave='oreja'), C((1.5, -3, -1.5), (1, 1, 1), mejilla, clave='oreja'),
    ])
    delantera = lambda n, x: P(n, (x, 20.5, -4), cajas=[
        C((-1.5, -2, -1.5), (3, 3, 3), pata, clave='brazo'),
        C((-1.5, 1, -2), (3, 1, 3), pata, clave='mano'),
        C((-1.5, 2, -3), (1, 1, 1), una, clave='garra'), C((0.5, 2, -3), (1, 1, 1), una, clave='garra'),
    ])
    trasera = lambda n, x: P(n, (x, 20.5, 4), cajas=[
        C((-1.5, -2, -1.5), (3, 3, 3), pata, clave='muslo'),
        C((-1.5, 1, -2), (3, 1, 3), pata, clave='pie'),
        C((-1.5, 2, -3), (1, 1, 1), una, clave='garra'), C((0.5, 2, -3), (1, 1, 1), una, clave='garra'),
    ])
    return P('root', hijos=[cuerpo, cabeza, delantera('right_front_leg', -2.6), delantera('left_front_leg', 2.6),
                            trasera('right_hind_leg', -2.4), trasera('left_hind_leg', 2.4)])
