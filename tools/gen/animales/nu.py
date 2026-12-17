"""Ñu: cruz alta y grupa baja, cara larga y negra, crin erizada, barba colgante y cola de crin.
Tipos: 0 azul (gris pizarra con rayas, barba negra), 1 de barba blanca (pardo grisáceo), 2 negro (chocolate, cola blanca,
cuernos hacia delante)."""
from comun import hx, mezcla, oscurecer, aclarar
from esqueleto import Esqueleto, tope
from ungulado import *
from modelo import P

SEMILLA = [0]
# lomo, flanco, vientre, cara, crin, barba, cola
TIPOS = [
    ('4a505a', '6e747c', '585a5e', '1a1818', '141212', '161414', '141212'),
    ('6a5a4a', '8a7a66', '74665a', '241c18', '1c1612', 'e6dfce', '201a16'),
    ('2a1c14', '4a3222', '3a281c', '140e0a', 'cbb896', '18100a', 'efe9da'),
]


def especie():
    return SEMILLA[0] // 13


def c(i):
    return hx(TIPOS[especie()][i])


def piel(q, lp, cara):
    col = capa(c(0), c(1), c(2), 5, 12)(q)
    x, y, z = q
    if especie() < 2 and cara != 'abajo' and -12 < z < 1 and y < 12.5 and (z + y * 0.18) % 2.6 < 1.0:
        col = oscurecer(col, 0.3)                       # rayas del cuello y la paletilla
    return col


def cara_(q, lp, cara):
    x, y, z = lp
    col = grano(c(3), x, y, z, 0.15, 0.06, 1.0)
    if cara in ('lado_a', 'lado_b') and y > 1.0:
        col = mezcla(col, c(1), 0.35)
    return col


def morro(q, lp, cara):
    x, y, z = lp
    if cara == 'frente' and 0.0 < y < 1.6 and 0.8 < abs(x) < 2.4:
        return hx('050404')
    col = grano(hx('2a2422'), x, y, z, 0.1, 0.1, 1.0)
    return oscurecer(col, 0.3) if cara == 'frente' and y > 2.0 else col


def cuerno_(t):
    return lambda q, lp, cara: mezcla(hx('5a5046'), hx('1e1a16'), t)


def pelo(i):
    return fleco(TIPOS_[i], None)


def crin(i):
    def f(q, lp, cara):
        k = int(q[2] * 1.6 + q[0] + 90)
        return c(i) if k % 3 else mezcla(c(i), c(1), 0.35)
    return f


def pata(q, lp, cara):
    col = piel(q, lp, cara) if q[1] < 15 else mezcla(c(2), c(1), 0.5)
    if q[1] > 19.5:
        col = mezcla(col, c(3), 0.35)
    return col


def oreja(q, lp, cara):
    return mezcla(c(1), hx('c8a89a'), 0.5) if cara == 'frente' and abs(lp[1]) < 0.6 and abs(lp[0]) < 3.2 else mezcla(c(0), c(3), 0.35)


def modelo():
    e = Esqueleto(especie)
    azul, negro = (0, 1), (2,)
    tail = e.parte('tail', (0, -3, 8), (28, 0, 0), [
        ((-0.5, -0.5, -0.5), (1, 5, 1), crin(6), 'cola', {'inflar': 0.2}),
        ((-1.5, 4, -1), (3, 8, 2), crin(6), 'cola_crin')])
    body = e.parte('body', (0, 9, 0), (0, 0, 0), [
        ((-4.5, -5, -8), (9, 10, 8), piel, 'pecho'),
        ((-4, -4, 0), (8, 8, 8), piel, 'grupa'),
        ((-3, -6.5, -7), (6, 2, 7), piel, 'cruz'),
    ], hijos=[tail])
    cuernos, orejas = [], []
    for nombre, s in (('right', -1), ('left', 1)):
        caja = lambda x0, y0, z0, w, h, d, s=s: ((x0 if s > 0 else -x0 - w, y0, z0), (w, h, d))
        punta = e.parte(nombre + '_horn_tip', (s * 4, 0, 0), (0, 0, -s * 10), [
            (*caja(-1, -3.5, -0.5, 1, 4, 1), cuerno_(0.9), 'cu2', {'solo': azul, 'inflar': 0.1})])
        cuernos.append(e.parte(nombre + '_horn', (s * 2, -2.6, -1.5), (0, s * 8, s * 10), [
            (*caja(0, -0.8, -0.8, 4, 2, 2), cuerno_(0.2), 'cu1', {'solo': azul, 'inflar': -0.1})], hijos=[punta]))
        fin = e.parte(nombre + '_horn_n_tip', (0, 0.5, -3.5), (-15, 0, s * 12), [
            ((-0.5, -5, -0.5), (1, 5, 1), cuerno_(0.9), 'cn2', {'solo': negro, 'inflar': 0.1})])
        cuernos.append(e.parte(nombre + '_horn_n', (s * 2, -3, -2.5), (25, -s * 25, 0), [
            ((-1, -0.8, -4), (2, 2, 4), cuerno_(0.3), 'cn1', {'solo': negro, 'inflar': -0.1})], hijos=[fin]))
        orejas.append(e.parte(nombre + '_ear', (s * 2.8, -0.8, 0), (0, s * 15, s * 18), [
            (*caja(0, -1, -0.5, 4, 2, 1), oreja, 'oreja')]))
    head = e.parte('head', (0, -1, -5), (44, 0, 0), [
        ((-3, -3, -5), (6, 6, 6), cara_, 'craneo'),
        ((-2.5, -2.4, -10), (5, 5, 5), morro, 'morro'),
        ((-1.5, -3.6, -6), (3, 1, 6), crin(5), 'tupe'),
    ], hijos=cuernos + orejas)
    neck = e.parte('neck', (0, 6.5, -7.5), (-8, 0, 0), [
        ((-2.5, -3.5, -5), (5, 8, 6), piel, 'cuello'),
        ((-0.5, -6.5, -5), (1, 4, 7), crin(4), 'crin'),
        ((-1, 4, -5), (2, 4, 6), crin(5), 'barba'),
    ], hijos=[head])
    raiz = P('root', hijos=[body, neck] + patas(e, 2.8, -6, 6.5, 11, 2, pata, casco))
    e.montar(raiz)
    recortar(neck.cajas[1])
    recortar(neck.cajas[2])
    recortar(tail.cajas[1])
    ojo(head.cajas[0], '0a0807', '6a5a50', 'b0702c')
    return raiz
