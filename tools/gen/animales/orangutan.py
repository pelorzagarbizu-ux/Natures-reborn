"""Orangután: pelo largo rojo anaranjado desgreñado, cara desnuda gris oscura con bigote, brazos larguísimos que casi tocan
el suelo, mejillas anchas (flanges) y bolsa en la garganta, ojos pequeños y muy expresivos.
Variantes: de Borneo, de Sumatra (más claro y melenudo), de Tapanuli (canela, rizado) y rubio (raro)."""
from modelo import C, P
from comun import *
from pintura import pelaje, mezcla, oscurecer, aclarar, TRANSP

SEMILLA = [0]
BASE = dict(PELO='b0521e', PELO_OS='8a3a14', PELO_CL='cc6a2c', VIENTRE='a04a1e', CARA='4a3a34', CARA_CL='6a564c', FLANGE='5a4a42',
            OJO='140a06', IRIS='7a4a22', BIGOTE='3a1c0e', HOJA='3a7a2a', HOJA_CL='6aa04a')
TIPOS = [None,
         dict(PELO='c8782c', PELO_OS='a05a1c', PELO_CL='e09a48', VIENTRE='b8662a', CARA='5a4a40', CARA_CL='786458', FLANGE='6a584c', BIGOTE='6a3a1a'),
         dict(PELO='9a5a34', PELO_OS='6e3c1e', PELO_CL='b87a4a', VIENTRE='86502c', CARA='3a2e2a', CARA_CL='56463e', FLANGE='4a3c36', BIGOTE='2a160c'),
         dict(PELO='e4b078', PELO_OS='c08a50', PELO_CL='f4cc98', VIENTRE='d49c60', CARA='8a6a62', CARA_CL='a8867a', FLANGE='9a7a70', BIGOTE='b88a58')]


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
    pelaje(p, r, cara, PELO, PELO_OS, mechon=0.22, densidad=0.45)


def vientre_o(p, cara, r):
    pelaje(p, r, cara, VIENTRE, mezcla(VIENTRE, PELO_OS, 0.5), mechon=0.18, densidad=0.4)


def lomo_o(p, cara, r):
    pelaje(p, r, cara, mezcla(PELO, PELO_OS, 0.5), PELO_OS, mechon=0.2, densidad=0.45)


def flecos_o(c1, c2):
    def f(p, cara, r):
        u, v, w, h = r
        for x in range(u, u + w):
            largo = p.rng.randrange(max(1, h - 2), h + 1)
            for y in range(v, v + h):
                cc = c1() if p.rng.random() > 0.3 else c2()
                p.put(x, y, cc if y - v < largo else TRANSP)
    return f


def cara_o(p, cara, r):
    u, v, w, h = r
    if cara == 'frente':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, PELO if y - v < 1 else CARA)       # flequillo y cara
        for x in (u + 1, u + w - 2):
            p.put(x, v + 2, OJO)
            p.put(x, v + 1, oscurecer(CARA, 0.25))           # ceja marcada
        for x in range(u + 1, u + w - 1):
            p.put(x, v + 3, CARA_CL) if x not in (u + 1, u + w - 2) else None
    elif cara == 'arriba':
        pelaje(p, r, cara, PELO, PELO_CL, mechon=0.22, densidad=0.45)
    else:
        pelaje(p, r, cara, PELO, PELO_OS, mechon=0.22, densidad=0.45)
        if cara in ('lado_a', 'lado_b'):
            x = u + w - 2 if cara == 'lado_a' else u + 1
            for y in range(v + 2, v + h):
                p.put(x, y, PELO_OS)


def hocico_o(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, CARA_CL if p.rng.random() > 0.15 else CARA)
    if cara == 'frente':
        for x in range(u, u + w):
            p.put(x, v, BIGOTE)                              # bigote
        p.put(u + 1, v + 1, oscurecer(CARA, 0.4)); p.put(u + w - 2, v + 1, oscurecer(CARA, 0.4))   # fosas
        for x in range(u + 1, u + w - 1):
            p.put(x, v + h - 1, oscurecer(CARA, 0.35))       # boca


def flange_p(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, FLANGE if p.rng.random() > 0.2 else mezcla(FLANGE, CARA_CL, 0.5))


def barba_p(p, cara, r):
    flecos_o(lambda: PELO_OS, lambda: PELO)(p, cara, r)


def mano_o(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, mezcla(CARA, PELO_OS, 0.4) if p.rng.random() > 0.2 else CARA)


def dedo_o(p, cara, r):
    p.liso(r, cara, oscurecer(CARA, 0.1))


def hoja(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            cx = abs(x - u - (w - 1) / 2) / (w / 2); cy = (y - v) / max(1, h - 1)
            if cx > 1 - abs(cy - 0.5) * 0.9:
                p.put(x, y, TRANSP)
            else:
                p.put(x, y, HOJA if abs(x - u - (w - 1) / 2) > 0.6 else HOJA_CL)


def modelo():
    tipo()
    cuerpo = P('body', (0, 18.5, 0), (15, 0, 0), cajas=[
        C((-5, -11, -3.5), (10, 11, 7), pelo, clave='tronco'),
        C((-4, -6.5, -4.5), (8, 6, 1), vientre_o, clave='barriga'),
        C((-4.5, -11.8, -3), (9, 1, 6), lomo_o, clave='lomo'),
        C((-5.5, -10, -3), (1, 5, 5), pelo, clave='hombro'),
        C((4.5, -10, -3), (1, 5, 5), pelo, clave='hombro'),
        C((-5.5, -6, -4), (11, 7, 1), flecos_o(lambda: PELO, lambda: PELO_OS), clave='pelo_pecho'),
        C((-5.5, -7, 3), (11, 9, 1), flecos_o(lambda: PELO, lambda: PELO_OS), clave='pelo_lomo'),
    ])
    cabeza = P('head', (0, 8.2, -2.1), cajas=[
        C((-3.5, -6.5, -2.5), (7, 7, 5), cara_o, clave='craneo'),
        C((-2, -3.5, -4.5), (4, 3, 2), hocico_o, clave='hocico'),
        C((-5.5, -5.5, -3.5), (2, 6, 2), flange_p, clave='flange'),
        C((3.5, -5.5, -3.5), (2, 6, 2), flange_p, clave='flange'),
        C((-4, -7.6, -3), (8, 2, 6), pelo, clave='copete'),
        C((-2, -0.8, -4.4), (4, 3, 1), barba_p, clave='barba'),
        C((-3.8, -5.5, 1.5), (8, 7, 1), flecos_o(lambda: PELO, lambda: PELO_OS), clave='pelo_nuca'),
    ], hijos=[
        P('right_ear', (-3.5, -3, 0), cajas=[C((-1, -0.5, -0.5), (1, 1, 1), mano_o, clave='oreja')]),
        P('left_ear', (3.5, -3, 0), cajas=[C((0, -0.5, -0.5), (1, 1, 1), mano_o, clave='oreja')]),
    ])

    def brazo(n, x, lado):
        hijos = [P('umbrella', (0, 15, 0), cajas=[C((-6, 0, -6), (12, 0, 12), hoja)])] if lado < 0 else []
        return P(n, (x, 9, -1.75), cajas=[
            C((-2, -1, -2), (4, 7, 4), pelo, clave='brazo'),
            C((-1.5, 5.5, -1.5), (3, 6, 3), pelo, clave='antebrazo'),
            C((-2, 11, -1.5), (4, 2, 3), mano_o, clave='palma'),
            C((-2, 13, -1.5), (1, 3, 1), dedo_o, clave='dedo'),
            C((-0.5, 13, -1.5), (1, 3, 1), dedo_o, clave='dedo'),
            C((1, 13, -1.5), (1, 3, 1), dedo_o, clave='dedo'),
            C((-2.5 if lado < 0 else 2.5 - 1, 12, 0.5), (1, 2, 1), dedo_o, clave='pulgar'),
            C((-2.5, 2, -2.5), (5, 9, 0), flecos_o(lambda: PELO, lambda: PELO_CL), clave='pelo_brazo'),
        ], hijos=hijos)

    def pierna(n, x):
        return P(n, (x, 18, 1), cajas=[
            C((-1.5, 0, -1.5), (3, 4, 3), pelo, clave='muslo'),
            C((-1.5, 3.5, -1.5), (3, 2, 3), pelo, clave='pierna'),
            C((-1.5, 5, -2.5), (3, 1, 4), mano_o, clave='pie'),
        ])
    return P('root', hijos=[cuerpo, cabeza, brazo('right_arm', -7, -1), brazo('left_arm', 7, 1),
                            pierna('right_leg', -3), pierna('left_leg', 3)])
