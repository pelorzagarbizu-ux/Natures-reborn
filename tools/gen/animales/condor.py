"""Cóndor andino (Vultur gryphus): enorme, negro con la parte alta de las alas blanca, collar de plumón blanco, cabeza y cuello
desnudos y arrugados, cresta carnosa en el macho y pico ganchudo color hueso. Variantes: macho andino, hembra (sin cresta, ojo
pardo rojizo), joven pardo (sin collar, cabeza gris) y de California (cabeza anaranjada, sin blanco; raro)."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar, TRANSP
from pinceles2 import plumon

SEMILLA = [0]
BASE = dict(PLUMA='161416', PLUMA2='262426', PANEL='e8e4e0', COLLAR='f2f0ec', PIEL='8a5a4a', PIEL2='6a3a30', CRESTA='7a2a24',
            PICO='d8c8a8', PICO_OSC='b0a080', OJO='1a0a08', IRIS='8a2a1a', PATA='6a6058', PATA2='4a423c', PECHO='1a181a')
TIPOS = [None,
         dict(CRESTA='8a5a4a', IRIS='7a3a24', PIEL='94645a', PIEL2='744640', PANEL='d8d4d0'),
         dict(PLUMA='5a4a3e', PLUMA2='7a6858', PANEL='6a584a', COLLAR='8a7a6a', PIEL='8a8480', PIEL2='6a6460', CRESTA='8a8480', PECHO='5e4e42', IRIS='5a3a24'),
         dict(PANEL='181618', COLLAR='1c1a1c', PIEL='e08a3a', PIEL2='c0602a', CRESTA='d86a30', PICO='e8dcc0', IRIS='a02a1a', PECHO='1c1a1c')]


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


def negro(p, cara, r, base=None):
    base = base or PLUMA
    plumon(p, r, cara, base, oscurecer(base, 0.3), PLUMA2 if base == PLUMA else aclarar(base, 0.08))


def cuerpo_l(p, cara, r):
    negro(p, cara, r)


def pecho_l(p, cara, r):
    negro(p, cara, r, PECHO)


def ala_alta(p, cara, r):
    u, v, w, h = r
    negro(p, cara, r)
    if cara in ('lado_a', 'lado_b', 'arriba'):
        for x in range(u, u + w):
            for y in range(v, v + h):
                k = (x - u) if cara == 'lado_b' else (u + w - 1 - x)
                if cara == 'arriba':
                    ok = 2 <= (y - v) <= h - 3
                else:
                    ok = 2 <= k <= w - 3 and 1 <= (y - v) <= h - 2
                if ok:
                    p.put(x, y, PANEL if p.rng.random() > 0.1 else oscurecer(PANEL, 0.12))   # panel blanco de las alas


def ala_baja(p, cara, r):
    u, v, w, h = r
    negro(p, cara, r)
    if cara in ('lado_a', 'lado_b', 'abajo'):
        for x in range(u, u + w):
            if (x - u) % 2 == 0:
                p.put(x, v + h - 1, oscurecer(PLUMA, 0.5))           # puntas de las plumas primarias


def collar_l(p, cara, r):
    plumon(p, r, cara, COLLAR, oscurecer(COLLAR, 0.1), aclarar(COLLAR, 0.05))


def cuello_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            q = p.rng.random()
            p.put(x, y, PIEL if q > 0.3 else PIEL2)
    for y in range(v + 1, v + h, 2):
        for x in range(u, u + w):
            p.put(x, y, oscurecer(PIEL, 0.15))                         # arrugas del cuello


def cabeza_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, PIEL if p.rng.random() > 0.25 else PIEL2)
    if cara in ('lado_a', 'lado_b'):
        xf = u + w - 2 if cara == 'lado_a' else u + 1
        p.put(xf, v + 1, OJO); p.put(xf + (1 if cara == 'lado_a' else -1), v + 1, IRIS); p.put(xf, v, IRIS)
    elif cara == 'frente':
        p.put(u, v + 1, OJO); p.put(u + w - 1, v + 1, OJO)


def cresta_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, CRESTA if p.rng.random() > 0.2 else oscurecer(CRESTA, 0.18))


def pico_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, PICO if p.rng.random() > 0.15 else PICO_OSC)
    if cara == 'frente':
        p.put(u, v, oscurecer(PICO, 0.4)); p.put(u + w - 1, v, oscurecer(PICO, 0.4))   # fosas nasales


def pata_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, PATA if p.rng.random() > 0.3 else PATA2)


def cola_l(p, cara, r):
    negro(p, cara, r)


def modelo():
    tipo()
    cuerpo = P('body', (0, 16.5, 0), (-8, 0, 0), cajas=[
        C((-3.5, -3.5, -6), (7, 7, 12), cuerpo_l, clave='tronco'),
        C((-3, -2.5, -6.7), (6, 5, 1), pecho_l, clave='pecho'),
        C((-3, -4, -5), (6, 1, 10), cuerpo_l, clave='lomo'),
    ], hijos=[
        P('right_wing', (-3.5, -2.5, -4.5), cajas=[
            C((-1, 0, 0), (1, 4, 12), ala_alta, clave='ala'),
            C((-1, 4, 1), (1, 2, 11), ala_baja, clave='ala_baja'),
        ]),
        P('left_wing', (3.5, -2.5, -4.5), cajas=[
            C((0, 0, 0), (1, 4, 12), ala_alta, clave='ala'),
            C((0, 4, 1), (1, 2, 11), ala_baja, clave='ala_baja'),
        ]),
        P('tail', (0, -2.5, 5), (-15, 0, 0), cajas=[C((-3, 0, 0), (6, 1, 6), cola_l, clave='cola')]),
    ])
    cuello = P('neck', (0, 14, -5.5), (-35, 0, 0), cajas=[
        C((-1.5, -3, -1.5), (3, 3, 3), cuello_l, clave='cuello'),
        C((-3, -1, -3), (6, 3, 6), collar_l, clave='collar'),
        C((-2.5, -2.5, -2.5), (5, 2, 5), collar_l, clave='collar2'),
    ], hijos=[
        P('head', (0, -2.5, 0), (35, 0, 0), cajas=[
            C((-2, -3.5, -2.5), (4, 4, 5), cabeza_l, clave='craneo'),
            C((-1.5, -3, 2), (3, 3, 1), cuello_l, clave='nuca'),
            C((-0.5, -4.5, -2.5), (1, 1, 4), cresta_l, clave='cresta'),
        ], hijos=[
            P('beak', (0, -1.5, -2.5), cajas=[
                C((-1, -1, -4), (2, 2, 4), pico_l, clave='pico'),
                C((-0.5, 0.5, -4.5), (1, 2, 1), pico_l, clave='gancho'),
            ]),
        ]),
    ])
    pata = lambda n, x: P(n, (x, 19, 0.5), cajas=[
        C((-1, 0, -1), (2, 4, 2), pata_l, clave='tarso'),
        C((-1.5, 4, -2.5), (3, 1, 4), pata_l, clave='pie'),
    ])
    return P('root', hijos=[cuerpo, cuello, pata('right_leg', -2.25), pata('left_leg', 2.25)])


# ojos bien visibles (2x2 con brillo)
OJOS = dict(modo='lado', iris='8a2a1a', desde=1, fila=0, brillo=True)
