"""Reno: cuello y melena casi blancos, morro peludo, astas grandes en forma de C y pezuñas anchas.
Tipos: 0 de la tundra, 1 nariz roja (rarísimo), 2 de bosque (oscuro), 3 de Svalbard (pálido y rechoncho)."""
from comun import hx, mezcla, oscurecer, aclarar
from esqueleto import Esqueleto, tope
from ungulado import *
from modelo import P

SEMILLA = [0]
REDONDEAR = False
# lomo, flanco, vientre, cuello, cara
TIPOS = [('5a4838', '7c6650', 'd8d0c0', 'e6e0d0', '4a3a2e')] * 2 + [
    ('2c1e16', '483224', '9a8a76', 'bcae96', '221812'), ('a8987e', 'c4b69c', 'eee9dc', 'f6f2e8', '7a6854')]


def especie():
    return SEMILLA[0] // 13


def c(i):
    return hx(TIPOS[especie()][i])


def piel(q, lp, cara):
    x, y, z = q
    col = capa(c(0), c(1), c(2), 7, 13.5)(q)
    if 11.6 < y + (z * 0.04) < 13.0 and cara in ('lado_a', 'lado_b'):
        col = mezcla(col, c(2), 0.55)                  # franja clara del costado
    elif 13.0 <= y < 14.0 and cara in ('lado_a', 'lado_b'):
        col = oscurecer(col, 0.15)
    if z > 6.5 and y < 13 and abs(x) < 3.4 - abs(y - 10) * 0.3:
        col = c(3)
    return col


def cuello(q, lp, cara):
    x, y, z = q
    col = grano(c(3), x, y, z, 0.08, 0.04, 1.0)
    if cara == 'arriba' or lp[2] > 1.4:
        col = mezcla(col, c(1), 0.55)
    if int(x * 1.6 + y * 0.6 + 90) % 4 == 0:
        col = oscurecer(col, 0.07)
    return col


def pata(q, lp, cara):
    x, y, z = q
    col = piel(q, lp, cara) if y < 15.5 else mezcla(c(1), c(4), 0.6)
    if y > 20.3:
        col = c(3)                                     # calcetín sobre la pezuña
    return grano(col, x, y, z, 0.08, 0.04, 1.0)


def cara_(q, lp, cara):
    x, y, z = lp
    col = grano(c(4), x, y, z, 0.12, 0.08, 1.0)
    if cara == 'arriba' or y < -1.8:
        col = mezcla(col, c(1), 0.6)
    return col


def morro(q, lp, cara):
    x, y, z = lp
    if especie() == 1 and cara == 'frente':
        if abs(x) < 1.6 and -1.2 < y < 1.4:
            return hx('ff9a86') if x < -0.3 and y < 0 else hx('e01c1c')
        return hx('9a0e0e') if y < 1.8 else hx('d8d0c0')
    if cara == 'frente':
        if -0.6 < y < 0.6 and 0.6 < abs(x) < 1.8:
            return hx('14100e')
        return hx('3a322c') if y < -0.4 else hx('e2dccd')
    return grano(mezcla(c(2), c(4), 0.25), x, y, z, 0.1, 0.05, 1.0)


def oreja(q, lp, cara):
    if cara == 'frente' and abs(lp[0]) < 0.6 and lp[1] > -2.6:
        return hx('f0e8d8')
    return c(0)


def asta(q, lp, cara):
    base = hx('b89c70') if especie() != 2 else hx('96764e')
    col = grano(base, q[0], q[1], q[2], 0.12, 0.14, 1.0)
    return col


def punta(q, lp, cara):
    return hx('ece0c2')


def pezuna(q, lp, cara):
    return hx('060504') if cara == 'frente' and abs(lp[0]) < 0.6 else hx('2a231e')


def ASTA():
    return [((-0.5, -8, -1), (1, 8, 2), asta, 'tronco', {'inflar': 0.05}),
            ((-0.5, -9, -1), (1, 1, 6), asta, 'viga', {'inflar': 0.05}),
            ((-0.5, -15, 4), (1, 6, 1), asta, 'subida'),
            ((-0.5, -16, 0), (1, 1, 5), asta, 'remate'),
            ((-0.5, -18, 0), (1, 2, 1), punta, 'punta_alta'),
            ((-0.5, -13, 1), (1, 1, 3), asta, 'candil'),
            ((-0.5, -15, 1), (1, 2, 1), punta, 'candil_punta'),
            ((-0.5, -11, 5), (1, 1, 2), punta, 'punta_tras'),
            ((-0.5, -5, -4), (1, 1, 3), asta, 'rama_frente'),
            ((-0.5, -8, -5), (1, 3, 2), punta, 'pala')]


def modelo():
    e = Esqueleto(especie)
    tail = e.parte('tail', (0, -3, 8), (25, 0, 0), [((-1, -0.5, -0.5), (2, 3, 2), plano('f0ece0'), 'cola')])
    body = e.parte('body', (0, 11, 0), (0, 0, 0), [
        ((-4, -4.5, -9), (8, 9, 9), piel, 'pecho'),
        ((-4, -4, 0), (8, 8, 8), piel, 'grupa', {'inflar': 0.05}),
        ((-3, -5.5, -8), (6, 1, 7), piel, 'cruz'),
    ], hijos=[tail])
    astas, orejas = [], []
    for nombre, s in (('right', -1), ('left', 1)):
        orejas.append(e.parte(nombre + '_ear', (s * 2.4, -2.4, 0.3), (0, s * 10, s * 55), [
            ((-1, -3, -0.5), (2, 3, 1), oreja, 'oreja', {})]))
        astas.append(e.parte(nombre + '_antler', (s * 1.6, -3, -1.2), (-10, 0, s * 22), ASTA()))
    head = e.parte('head', (0, -8.5, 0), (-24, 0, 0), [
        ((-2.5, -3, -5), (5, 5, 6), cara_, 'craneo'),
        ((-2, -1.5, -8.6), (4, 4, 4), morro, 'morro', {'inflar': 0.1}),
    ], hijos=orejas + astas)
    neck = e.parte('neck', (0, 9, -7.5), (40, 0, 0), [
        ((-2, -9, -2.5), (4, 11, 5), cuello, 'cuello', {'inflar': 0.1}),
        ((-2.5, -4, -3), (5, 6, 6), cuello, 'base'),
        ((-2, -7, -4.6), (4, 8, 2), cuello, 'melena'),
    ], hijos=[head])
    raiz = P('root', hijos=[body, neck] + patas(e, 2.5, -6.5, 5.5, 10, 2, pata, pezuna))
    e.montar(raiz)
    recortar(neck.cajas[2], 3)
    ojo(head.cajas[0], '14100c', 'd8d0c0', '8a5a2a')
    return raiz
