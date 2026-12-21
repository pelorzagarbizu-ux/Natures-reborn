"""Grillo de cueva: jorobado, sin alas, con antenas larguísimas y patas traseras enormes."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar

SEMILLA = [0]
BASE = {'LOMO': 'a8845a', 'LOMO2': '8e6c46', 'VIENTRE': 'd2b88c', 'BANDA': '5e4630', 'ANT': 'c8a878', 'OJO': '18100a', 'DENS': '0.10'}
TIPOS = [None] + [{'LOMO': '5e4632', 'LOMO2': '4a3624', 'VIENTRE': '8a7050', 'BANDA': '2c2018', 'ANT': '8a6e4e'},
                  {'LOMO': 'd8c8a0', 'LOMO2': 'c4b288', 'VIENTRE': 'ece0c0', 'BANDA': '9a8860', 'ANT': 'efe4c4', 'DENS': '0.05'},
                  {'LOMO': '3e5a40', 'LOMO2': '2e4630', 'VIENTRE': 'a0b878', 'BANDA': 'e8d048', 'ANT': 'd8c060', 'DENS': '0.2'}]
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


def cuerpo(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            col = LOMO if p.rng.random() > 0.3 else LOMO2
            if cara == 'abajo':
                col = mezcla(VIENTRE, LOMO2, 0.15 if (x + y) % 3 == 0 else 0.0)
            else:
                if (x - u) % 3 == 0:
                    col = mezcla(col, BANDA, 0.5)                      # bandas transversales
                if p.rng.random() < DENS:
                    col = BANDA
                if cara in ('lado_a', 'lado_b') and y > v + h * 0.6:
                    col = mezcla(col, VIENTRE, 0.5)
            p.put(x, y, col)


def cabeza_l(p, cara, r):
    u, v, w, h = r
    cuerpo(p, cara, r)
    if cara == 'frente':
        for x in range(u, u + w):
            p.put(x, v + h - 1, oscurecer(LOMO, 0.4))
        p.put(u, v + 1, OJO)
        p.put(u + w - 1, v + 1, OJO)
    if cara in ('lado_a', 'lado_b'):
        p.put(u + w - 2, v + 1, OJO)
        p.put(u + w - 2, v + 2, OJO)


def ojo_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, OJO if (x + y) % 3 else mezcla(OJO, LOMO, 0.3))


def antena(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, ANT if (x + y) % 4 else mezcla(ANT, BANDA, 0.4))


def pata_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            col = LOMO if (x + y) % 2 else LOMO2
            if (y - v) % 3 == 2:
                col = mezcla(col, BANDA, 0.45)
            p.put(x, y, col)


def muslo_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            col = LOMO if p.rng.random() > 0.25 else LOMO2
            if cara in ('lado_a', 'lado_b') and (x - u + (y - v)) % 3 == 0:
                col = mezcla(col, BANDA, 0.4)                          # estrías del muslo
            p.put(x, y, col)


def espina(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, BANDA)


def modelo():
    tipo()
    cabeza = P('head', (0, 18.4, -3), (8, 0, 0), cajas=[
        C((-1.5, -1.5, -3), (3, 3, 3), cabeza_l, clave='cabeza'),
        C((-2.2, -1.8, -2.5), (1, 1, 1), ojo_l, clave='ojoD'),
        C((1.2, -1.8, -2.5), (1, 1, 1), ojo_l, clave='ojoI'),
        C((-1, 0.5, -3.5), (2, 1, 1), cuerpo, clave='boca'),
    ], hijos=[
        P('right_antenna', (-0.7, -1, -2.8), (-35, -18, 0), cajas=[C((-0.25, -0.25, -6), (1, 1, 6), antena, clave='antena')], hijos=[
            P('right_antenna_tip', (0, 0, -6), (10, -10, 0), cajas=[C((-0.25, -0.25, -5), (1, 1, 5), antena, clave='antena2')])]),
        P('left_antenna', (0.7, -1, -2.8), (-35, 18, 0), cajas=[C((-0.25, -0.25, -6), (1, 1, 6), antena, clave='antena')], hijos=[
            P('left_antenna_tip', (0, 0, -6), (10, 10, 0), cajas=[C((-0.25, -0.25, -5), (1, 1, 5), antena, clave='antena2')])]),
    ])
    body = P('body', (0, 18.4, 0), (-6, 0, 0), cajas=[
        C((-2.5, -3, -3), (5, 5, 5), cuerpo, clave='torax'),
        C((-3, -5, -1), (6, 5, 6), cuerpo, clave='joroba'),
        C((-2.5, -3, 5), (5, 5, 4), cuerpo, clave='abdomen'),
    ], hijos=[
        P('tail', (0, 0, 8), cajas=[C((-0.5, -2, 0), (1, 1, 3), antena, clave='cerco'), C((0.5, -2, 0), (1, 1, 3), antena, clave='cerco')])])

    def pata_i(n, x, y, z, lado, yaw, fem, tib, rz, grosor=1):
        fx = fem if lado > 0 else -fem
        femur = C((0, -0.5, -0.5) if lado > 0 else (-fem, -0.5, -0.5), (fem, grosor, grosor), pata_l, clave='fe%d' % fem)
        tibia = C((-0.5, -0.5, -0.5), (grosor, tib, grosor), pata_l, clave='ti%d' % tib)
        pie = C((-1, tib - 1.5, -1), (2, 1, 2), espina, clave='pie')
        return P(n, (x, y, z), cajas=[], hijos=[P(n + '_f', (0, 0, 0), (0, yaw * lado, rz * lado), cajas=[femur], hijos=[
            P(n + '_t', (fx, 0, 0), (0, 0, -rz * lado), cajas=[tibia, pie])])])
    patas = []
    for lado, lado_n in ((-1, 'right'), (1, 'left')):
        patas.append(pata_i('%s_front_leg' % lado_n, 1.6 * lado, 19.4, -2.4, lado, 30, 3, 3, -35))
        patas.append(pata_i('%s_leg_mid' % lado_n, 1.9 * lado, 19.4, -0.2, lado, -5, 3, 3, -35))
        patas.append(pata_i('%s_hind_leg' % lado_n, 2.0 * lado, 18.6, 3.2, lado, -25, 4, 7, 30, 2))
    return P('root', hijos=[body, cabeza] + patas)
