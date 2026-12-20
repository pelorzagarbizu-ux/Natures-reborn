"""Topo de nariz estrellada (Condylura cristata): cuerpo cilíndrico de pelo aterciopelado, ojos diminutos, hocico con
la famosa estrella de 22 tentáculos rosados, manos como palas con uñas claras y cola corta. Variantes: negro
aterciopelado, pardo, gris plomo y albino rosado (raro)."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar

SEMILLA = [0]
BASE = dict(PEL='3a302c', PEL2='4a403a', VIENTRE='5a4e46', ROSA='e89aa0', ROSA2='f4c0c0', UNA='d8ccb8', OJO='0a0808')
TIPOS = [None,
         dict(PEL='5a4636', PEL2='6a5442', VIENTRE='8a7258'),
         dict(PEL='5e6268', PEL2='70747a', VIENTRE='8e9298'),
         dict(PEL='f0d8d0', PEL2='f8e6e0', VIENTRE='fcf0ec', ROSA='e8808c', ROSA2='f4a8b0', UNA='fcf4ec', OJO='b8506a')]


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
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            if cara == 'abajo':
                col = VIENTRE
            else:
                t = (y - v) / max(1, h - 1)
                col = PEL if cara == 'arriba' or t < 0.6 else mezcla(PEL, VIENTRE, 0.5)
                if p.rng.random() < 0.3:
                    col = PEL2
            p.put(x, y, col)


def cabeza_l(p, cara, r):
    u, v, w, h = r
    pelo(p, cara, r)
    if cara in ('lado_a', 'lado_b'):
        x = u + w - 2 if cara == 'lado_a' else u + 1
        p.put(x, v + 1, OJO)                                           # ojo diminuto
    if cara == 'frente':
        p.put(u + 1, v + 1, OJO); p.put(u + w - 2, v + 1, OJO)


def hocico_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, mezcla(PEL, ROSA, 0.6) if cara != 'abajo' else ROSA)


def estrella(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, ROSA if p.rng.random() > 0.35 else ROSA2)


def mano(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, mezcla(ROSA, PEL, 0.3) if cara in ('abajo', 'frente') else PEL)
    if cara == 'frente':
        for x in range(u, u + w):
            p.put(x, v + h - 1, UNA)


def una(p, cara, r):
    p.liso(r, cara, UNA)


def pata_t(p, cara, r):
    pelo(p, cara, r)
    u, v, w, h = r
    if cara in ('frente', 'lado_a', 'lado_b', 'detras'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, mezcla(ROSA, PEL, 0.4))


def cola_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, mezcla(PEL, ROSA, 0.4) if p.rng.random() > 0.3 else PEL2)


def modelo():
    tipo()
    pts = [(-2, -0.5), (1, -0.5), (-0.5, -2), (-0.5, 1), (-1.75, -1.75), (0.75, -1.75), (-1.75, 0.75), (0.75, 0.75)]
    star = P('star', (0, 0.5, -6), cajas=[C((-1, -1, -1), (2, 2, 1), estrella, clave='centro')] +
             [C((x, y, -1), (1, 1, 1), estrella, clave='dedo%d' % k) for k, (x, y) in enumerate(pts)])
    cabeza = P('head', (0, 19, -4), cajas=[
        C((-2, -2.5, -4), (4, 4, 5), cabeza_l, clave='craneo'),
        C((-1.5, -1.5, -6), (3, 2, 2), hocico_l, clave='hocico'),
        C((-2.5, -2, -1), (5, 4, 3), pelo, clave='nuca'),
    ], hijos=[star])
    body = P('body', (0, 20, 0), cajas=[
        C((-3, -3.5, -4.5), (6, 5, 9), pelo, clave='torso'),
        C((-2.5, -4, -2.5), (5, 1, 6), pelo, clave='lomo'),
    ], hijos=[P('tail', (0, 0, 4.5), cajas=[C((-0.5, -0.5, 0), (1, 1, 3), cola_l, clave='cola')])])
    def mano_p(n, x):
        s = 1 if x > 0 else -1
        return P(n, (x, 21, -3.5), cajas=[C((-1, 0, -1), (2, 1, 2), pata_t, clave='brazo'),
                                          C((-2 if s < 0 else -1, 0.5, -3), (3, 3, 4), mano, clave='pala%d' % s),
                                          C((-1.5 if s < 0 else -1.5, 2, -4), (1, 1, 1), una, clave='una1'),
                                          C((-0.5, 2, -4), (1, 1, 1), una, clave='una2'),
                                          C((0.5, 2, -4), (1, 1, 1), una, clave='una3')])
    def pata_p(n, x):
        return P(n, (x, 21, 3), cajas=[C((-1, 0, -1.5), (2, 3, 3), pata_t, clave='trasera')])
    return P('root', hijos=[body, cabeza, mano_p('right_front_leg', -3.5), mano_p('left_front_leg', 3.5),
                            pata_p('right_hind_leg', -2.5), pata_p('left_hind_leg', 2.5)])
