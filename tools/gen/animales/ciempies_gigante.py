"""Ciempiés gigante: cuerpo largo y segmentado, rojizo con patas amarillas, antenas, mandíbulas venenosas y cola con dos pinzas."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar

SEMILLA = [0]
BASE = {'LOMO': 'a8442c', 'LOMO2': '8a3622', 'VIENTRE': 'd8a058', 'JUNTA': '3a1a10', 'PATA': 'e0b45c', 'MANDI': '1c1008', 'DENS': '0.0'}
TIPOS = [None] + [{'LOMO': '4a3a2c', 'LOMO2': '382a1e', 'VIENTRE': '8a7050', 'JUNTA': '1a120a', 'PATA': 'b89a5a'},
                  {'LOMO': '4c6a38', 'LOMO2': '3a5228', 'VIENTRE': 'c8c070', 'JUNTA': '1a2810', 'PATA': 'e8d868'},
                  {'LOMO': 'd8d0b8', 'LOMO2': 'c0b89c', 'VIENTRE': 'f0ecd8', 'JUNTA': '6a6048', 'PATA': 'fff8e0', 'MANDI': '6a2a1a'}]
FLAGS = ('DENS',)


def tipo():
    g = globals()
    d = dict(BASE)
    t = TIPOS[SEMILLA[0] // 13]
    if t:
        d.update(t)
    for k, v in d.items():
        g[k] = float(v) if k in FLAGS else hx(v)


def restaurar():
    globals().update({k: (float(v) if k in FLAGS else hx(v)) for k, v in BASE.items()})


def segmento(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            col = LOMO if p.rng.random() > 0.3 else LOMO2
            if cara == 'abajo':
                col = VIENTRE
            else:
                if cara in ('arriba', 'lado_a', 'lado_b') and (x - u) % w in (0, w - 1) and cara != 'arriba':
                    col = JUNTA
                if cara == 'arriba' and (y - v) in (0, h - 1):
                    col = JUNTA                                        # junta entre segmentos
                if cara == 'arriba' and (x - u) == w // 2:
                    col = oscurecer(col, 0.12)
                if cara in ('lado_a', 'lado_b') and y > v + h * 0.65:
                    col = mezcla(col, VIENTRE, 0.5)
            p.put(x, y, col)


def cabeza_l(p, cara, r):
    u, v, w, h = r
    segmento(p, cara, r)
    if cara == 'arriba':
        for x in range(u, u + w):
            p.put(x, v, oscurecer(LOMO, 0.3))
    if cara == 'frente':
        p.put(u, v + 1, MANDI)
        p.put(u + w - 1, v + 1, MANDI)


def mandibula(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, mezcla(MANDI, LOMO, 0.3 * (1 - (y - v) / max(1, h))))


def antena(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, PATA if (x + y) % 3 else mezcla(PATA, JUNTA, 0.4))


def pata(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, PATA if (x + y) % 2 else mezcla(PATA, LOMO2, 0.3))


def cerco(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, mezcla(PATA, LOMO, 0.3) if (x + y) % 2 else LOMO2)


def modelo():
    tipo()
    cabeza = P('head', (0, 21.6, -9), cajas=[
        C((-2, -1.5, -3), (4, 3, 3), cabeza_l, clave='cabeza'),
        C((-1.5, 0.5, -4.5), (1, 2, 1.5 if False else 2), mandibula, clave='mandD'),
        C((0.5, 0.5, -4.5), (1, 2, 2), mandibula, clave='mandI'),
    ], hijos=[
        P('right_antenna', (-1, -1, -2.8), (-8, -22, 0), cajas=[C((-0.25, -0.25, -5), (1, 1, 5), antena, clave='ant')]),
        P('left_antenna', (1, -1, -2.8), (-8, 22, 0), cajas=[C((-0.25, -0.25, -5), (1, 1, 5), antena, clave='ant')])])
    seg = lambda z, ancho=4: C((-ancho / 2, -1.5, z), (ancho, 3, 3), segmento, clave='seg%d' % ancho)
    body = P('body', (0, 21.5, 0), cajas=[
        C((-2, -1.5, -9), (4, 3, 3), segmento, clave='seg4'),
        C((-2, -1.5, -6), (4, 3, 3), segmento, clave='seg4'),
        C((-2, -1.5, -3), (4, 3, 3), segmento, clave='seg4'),
        C((-2, -1.5, 0), (4, 3, 3), segmento, clave='seg4'),
        C((-2, -1.5, 3), (4, 3, 3), segmento, clave='seg4'),
        C((-2, -1.5, 6), (4, 3, 3), segmento, clave='seg4'),
    ], hijos=[
        P('tail', (0, 0, 9), cajas=[
            C((-1.5, -1, 0), (3, 2, 3), segmento, clave='seg3'),
            C((-1.5, -1, 3), (3, 2, 3), segmento, clave='seg3'),
            C((-1.5, -0.5, 6), (1, 1, 3), cerco, clave='cercoD'),
            C((0.5, -0.5, 6), (1, 1, 3), cerco, clave='cercoI')])])

    def pata_ci(n, x, z, lado):
        return P(n, (x, 22.2, z), (0, 0, 0), cajas=[], hijos=[P(n + '_s', (0, 0, 0), (0, 12 * lado, -25 * lado), cajas=[
            C((0, -0.5, -0.5) if lado > 0 else (-4, -0.5, -0.5), (4, 1, 1), pata, clave='pata4'),
            C((3.5, 0, -0.5) if lado > 0 else (-4.5, 0, -0.5), (1, 2, 1), pata, clave='pie1')])])
    patas = []
    zs = [('front', -7.5), ('a', -4.5), ('b', -1.5), ('c', 1.5), ('d', 4.5), ('hind', 7.5)]
    for nom, z in zs:
        for lado, ln in ((-1, 'right'), (1, 'left')):
            n = '%s_%s_leg' % (ln, nom) if nom in ('front', 'hind') else '%s_leg_%s' % (ln, nom)
            patas.append(pata_ci(n, 2.0 * lado, z, lado))
    return P('root', hijos=[body, cabeza] + patas)
