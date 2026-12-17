"""Yak: mole peluda con giba, faldón de pelo hasta casi el suelo, cabeza baja, cuernos abiertos y cola de plumero.
Tipos: 0 salvaje (negro con morro gris), 1 pardo rojizo, 2 dorado, 3 pío (blanco y negro). Con cofre lleva alforjas."""
from comun import hx, mezcla, oscurecer, aclarar
from esqueleto import Esqueleto, tope
from ungulado import *
from modelo import P, C

SEMILLA = [0]
# lomo, pelo, mechón, morro, cuerno
TIPOS = [
    ('1c1512', '2a201c', '43342a', 'a8a098', 'd8d0bc'),
    ('4a2a18', '6a3c22', '8c5a34', 'c8b8a4', 'e0d8c4'),
    ('a87a42', 'c89c5c', 'e2c285', 'e8d8c0', '6a5a48'),
    ('2a2220', '362c28', '4a3e36', 'e8e0d4', 'd8d0bc'),
]


def especie():
    return SEMILLA[0] // 13


def c(i):
    return hx(TIPOS[especie()][i])


def blanco(q):
    """Las manchas del yak pío."""
    x, y, z = q
    return especie() == 3 and (ruido(x * 0.6, y, z, 4.0) > 0.55 or (y > 17 and ruido(x, y, z, 3.0) > 0.4))


def pelo(q, lp, cara):
    x, y, z = q
    col = mezcla(c(0), c(1), tope((y - 5) / 5.0))
    k = int(x * 1.6 + z * 1.15 + 90)
    if cara != 'arriba':
        if k % 4 == 0:
            col = mezcla(col, c(2), 0.75)
        elif k % 4 == 2:
            col = oscurecer(col, 0.18)
    col = grano(col, x, y, z, 0.12, 0.06, 1.0)
    if blanco(q):
        col = mezcla(hx('e8e4da'), col, 0.08)
    return col


def cabeza(q, lp, cara):
    x, y, z = lp
    col = grano(mezcla(c(1), c(0), 0.4), x, y, z, 0.12, 0.1, 1.0)
    if especie() == 3 and cara == 'frente' and abs(x) < 1.2:
        col = hx('e8e4da')
    return col


def morro(q, lp, cara):
    x, y, z = lp
    if cara == 'frente' and 0.8 < y < 2.2 and 0.8 < abs(x) < 2.4:
        return hx('0a0807')
    col = grano(c(3), x, y, z, 0.08, 0.06, 1.0)
    return oscurecer(col, 0.45) if cara == 'frente' and y > 2.8 else col


def hueso(t):
    def f(q, lp, cara):
        col = mezcla(c(4), oscurecer(c(4), 0.45), t)
        return oscurecer(col, 0.1) if int(abs(lp[0]) * 1.0 + abs(lp[1])) % 3 == 0 and t < 0.5 else col
    return f


def pata(q, lp, cara):
    col = pelo(q, lp, cara)
    return col


def alforja(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            col = hx('a02c24') if (y - v) in (0, 1) else (hx('8a5a2e') if (x + y) % 5 else hx('6a4220'))
            if y - v == 2 and (x - u) % 3 == 1:
                col = hx('e0b850')
            p.put(x, y, col)


def modelo():
    e = Esqueleto(especie)
    tail = e.parte('tail', (0, -4, 9), (20, 0, 0), [
        ((-1, -0.5, -1), (2, 4, 2), pelo, 'cola'),
        ((-2, 2, -1.5), (4, 11, 4), pelo, 'plumero')])
    body = e.parte('body', (0, 12, 0), (0, 0, 0), [
        ((-6, -6, -9), (12, 11, 18), pelo, 'cuerpo'),
        ((-5, -9, -9), (10, 4, 8), pelo, 'giba'),
        ((-4, -10, -8), (8, 1, 5), pelo, 'giba2'),
        ((-6.6, 1, -9.2), (1, 6, 18), pelo, 'falda_l'),
        ((5.6, 1, -9.2), (1, 6, 18), pelo, 'falda_l'),
        ((-6, 2, -9.7), (12, 6, 1), pelo, 'falda_f'),
        ((-6, 2, 8.7), (12, 5, 1), pelo, 'falda_t'),
    ], hijos=[tail])
    bags = P('bags', (0, -3, 0), cajas=[C((-8, 0, -3), (2, 6, 7), alforja, clave='alforja'),
                                        C((6, 0, -3), (2, 6, 7), alforja, clave='alforja'),
                                        C((-6, -3.3, -2), (12, 1, 2), lambda p, ca, r: p.liso(r, ca, hx('5a3a1c')), clave='correa')])
    body.hijos.append(bags)
    cuernos, orejas = [], []
    for nombre, s in (('right', -1), ('left', 1)):
        caja = lambda x0, y0, z0, w, h, d, s=s: ((x0 if s > 0 else -x0 - w, y0, z0), (w, h, d))
        punta = e.parte(nombre + '_horn_tip', (s * 4, 0, 0), (-10, 0, -s * 15), [
            (*caja(-1, -5, -0.5, 1, 5, 1), hueso(0.55), 'cu2', {'inflar': 0.15})])
        cuernos.append(e.parte(nombre + '_horn', (s * 3.2, -2.5, -2.5), (0, s * 10, -s * 8), [
            (*caja(0, -1, -1, 4, 2, 2), hueso(0.05), 'cu1')], hijos=[punta]))
        orejas.append(e.parte(nombre + '_ear', (s * 3.5, 0.5, -0.5), (0, 0, s * 20), [
            (*caja(0, -1, -0.5, 3, 2, 1), cabeza, 'oreja')]))
    head = e.parte('head', (0, 10, -10), (18, 0, 0), [
        ((-3.5, -3.5, -6), (7, 7, 7), cabeza, 'craneo'),
        ((-2.5, -0.8, -9), (5, 4, 3), morro, 'morro', {'inflar': 0.1}),
        ((-3, -4.6, -5), (6, 2, 5), pelo, 'tupe'),
        ((-3, 3.5, -5), (6, 4, 4), pelo, 'barba'),
    ], hijos=cuernos + orejas)
    raiz = P('root', hijos=[body, head] + patas(e, 3.8, -6, 6.5, 8, 4, pata, casco))
    e.montar(raiz)
    for k in (3, 4, 5, 6):
        recortar(body.cajas[k], 3)
    recortar(tail.cajas[1], 3)
    recortar(head.cajas[3])
    ojo(head.cajas[0], '0a0807', '7a6a5c', 'a8702c')
    return raiz
