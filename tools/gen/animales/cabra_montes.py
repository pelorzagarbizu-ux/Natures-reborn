"""Cabra montés: robusta, de patas cortas y fuertes, barbita, cuernos gruesos con nudos curvados hacia atrás.
Tipos: 0 ibérica (parda, marcas negras en patas y pecho), 1 alpina (gris pardo, vientre claro, cuernos enormes),
2 siberiana (arenosa, raya dorsal oscura, barba larga y cuernos larguísimos)."""
from comun import hx, mezcla, oscurecer, aclarar
from esqueleto import Esqueleto, tope
from ungulado import *
from modelo import P

SEMILLA = [0]
# lomo, flanco, vientre, marcas, cuerno
TIPOS = [('6e5a42', '8a7458', 'd8ccb8', '241e1a', '5a5046'), ('68594a', '8a7a68', 'e4dac6', '4a3e34', '6a5e50'),
         ('8a6a44', 'c4a474', 'f0e4cc', '3a2a1c', '5e5040')]


def especie():
    return SEMILLA[0] // 13


def c(i):
    return hx(TIPOS[especie()][i])


def piel(q, lp, cara):
    x, y, z = q
    col = mezcla(c(0), c(1), tope((y - 6.0) / 4.0))
    col = mezcla(col, c(2), tope((y - 12.0) / 3.0))
    if cara == 'arriba' and abs(x) < 1.3 + (0.4 if especie() != 2 else 0.0):
        col = mezcla(col, c(3), 0.8 if especie() != 1 else 0.3)           # raya del lomo
    if z < -4.0 and y > 10.0 and y < 13.0 and cara != 'arriba' and especie() == 0:
        col = mezcla(col, c(3), 0.85)                                      # mancha del pecho
    if z > 5.5 and cara != 'abajo' and y < 11.5 and especie() == 1:
        col = mezcla(col, c(2), 0.6)
    return grano(col, x, y, z, 0.12, 0.07, 1.3)


def cuello(q, lp, cara):
    x, y, z = q
    col = grano(mezcla(c(1), c(0), 0.3), x, y, z, 0.1, 0.07, 1.2)
    if especie() == 2 and cara != 'arriba' and lp[2] > 0.5:
        col = mezcla(col, c(2), 0.4)
    return col


def pata(q, lp, cara):
    x, y, z = q
    col = piel(q, lp, cara) if y < 15.0 else mezcla(c(1), c(2), 0.2)
    if y > 16.0:
        base = c(3) if especie() == 0 else mezcla(c(1), c(3), 0.55)
        col = mezcla(col, base, tope((y - 16.0) / 2.0) * (1.0 if z < 0 or especie() != 2 else 0.5))
    if y > 21.2:
        col = mezcla(c(2), c(1), 0.5)                                       # calcetín claro sobre la pezuña
    return grano(col, x, y, z, 0.1, 0.05, 1.0)


def cara_(q, lp, cara):
    x, y, z = lp
    col = grano(mezcla(c(1), c(0), 0.4 if cara in ('arriba', 'frente') else 0.0), x, y, z, 0.1, 0.06, 1.0)
    if cara in ('lado_a', 'lado_b'):
        if y > 1.5:
            col = mezcla(col, c(2), 0.5)                                    # mejilla clara
    if cara == 'arriba' or (cara == 'frente' and abs(x) < 0.8):
        col = mezcla(col, c(3), 0.4)
    return col


def morro(q, lp, cara):
    x, y, z = lp
    if cara == 'frente':
        if y < 0.6 and 0.3 < abs(x) < 1.2:
            return hx('000000')
        return hx('1c1612') if y < 0.0 else mezcla(c(2), c(1), 0.4)
    return mezcla(c(2), c(1), 0.5) if y > 0.6 else mezcla(c(1), c(3), 0.3)


def barba(q, lp, cara):
    return mezcla(c(3), hx('0e0a08'), 0.4) if int(q[1] * 1.4 + 40) % 3 else c(3)


def oreja(q, lp, cara):
    if cara == 'frente' and abs(lp[0]) < 0.4:
        return hx('d8c0b0')
    return mezcla(c(0), c(1), 0.5)


def cuerno(t):
    def f(q, lp, cara):
        col = mezcla(c(4), hx('a89a82'), t)
        n = int(abs(lp[1]) * 0.9 + abs(lp[0]) + 40)
        if n % 3 == 0:
            col = oscurecer(col, 0.3)                                       # nudos
        return col
    return f


def modelo():
    e = Esqueleto(especie)
    tail = e.parte('tail', (0, -3.5, 7), (40, 0, 0), [((-1, -0.5, -0.5), (2, 3, 1), plano('2a2420'), 'cola', {'inflar': 0.1})])
    body = e.parte('body', (0, 11, 0), (0, 0, 0), [
        ((-4, -4.5, -6.5), (8, 9, 7), piel, 'pecho'),
        ((-3.8, -4, 0.5), (7.6, 8, 6.5), piel, 'grupa'),
    ], hijos=[tail])
    cuernos, orejas = [], []
    for nombre, s in (('right', -1), ('left', 1)):
        lejos = e.parte(nombre + '_horn_far', (0, -4, 0), (-30, 0, -s * 8), [
            ((-0.5, -4, -0.5), (1, 4, 1), cuerno(0.95), 'cu3', {'solo': (2,), 'inflar': 0.05})])
        punta = e.parte(nombre + '_horn_tip', (0, -5, 0), (-45, 0, -s * 15), [
            ((-0.5, -4, -0.5), (1, 4, 1), cuerno(0.8), 'cu2', {'inflar': 0.05})], hijos=[lejos])
        cuernos.append(e.parte(nombre + '_horn', (s * 1.6, -2.5, -2.4), (-55, 0, s * 10), [
            ((-1, -5, -1), (2, 5, 2), cuerno(0.1), 'cu1', {'inflar': 0.1})], hijos=[punta]))
        orejas.append(e.parte(nombre + '_ear', (s * 2.4, -1.8, 0.6), (0, s * 12, s * 55), [
            ((-1, -3, -0.5), (2, 3, 1), oreja, 'oreja', {})]))
    head = e.parte('head', (0, -6, 0), (-20, 0, 0), [
        ((-2.5, -2.5, -4), (5, 5, 6), cara_, 'craneo'),
        ((-1.5, -1, -7), (3, 3, 3), morro, 'morro', {'inflar': 0.05}),
        ((-1, 2.2, -6.5), (2, 3, 2), barba, 'barba'),
        ((-1, 4.6, -6.2), (2, 3, 1), barba, 'barba2', {'solo': (2,)}),
    ], hijos=cuernos + orejas)
    neck = e.parte('neck', (0, 9, -6), (26, 0, 0), [
        ((-2, -6, -2), (4, 7, 4), cuello, 'cuello', {'inflar': 0.1}),
        ((-2.5, -3.5, -2.5), (5, 5, 5), cuello, 'base'),
    ], hijos=[head])
    raiz = P('root', hijos=[body, neck] + patas(e, 2.6, -4.5, 5, 9, 3, pata, casco))
    e.montar(raiz)
    recortar(head.cajas[2], 1)
    ojo(head.cajas[0], '1c1008', 'c8b890', 'b08030')
    return raiz
