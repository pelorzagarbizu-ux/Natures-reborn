"""Tapir: cuerpo bajo y redondeado con grupa alta, patas cortas, cabeza cuña con trompa corta y orejas redondas de borde claro.
Tipos: 0 malayo (negro con manta blanca), 1 sudamericano (pardo con crin en la nuca), 2 de Baird (pardo, mejillas y garganta claras),
3 de montaña (lanudo, negro azulado, labios blancos)."""
from comun import hx, mezcla, oscurecer, aclarar
from esqueleto import Esqueleto, tope
from ungulado import *
from modelo import P

SEMILLA = [0]
# lomo, flanco, vientre, cara/claro, trompa
TIPOS = [('16141a', '1c1a1e', '121014', '221f24', '2a2628'), ('4a3a2e', '5e4a3a', '4a3a30', '6a5444', '2e2622'),
         ('4e3e32', '66523f', '56463a', 'b8a484', '34302a'), ('22242a', '2e3036', '2a2a2e', '3a3c42', 'ddd8d0')]
MANTA = hx('ece8e0')


def especie():
    return SEMILLA[0] // 13


def c(i):
    return hx(TIPOS[especie()][i])


def piel(q, lp, cara):
    x, y, z = q
    col = mezcla(c(0), c(1), tope((y - 6.0) / 4.0))
    col = grano(col, x, y, z, 0.12, 0.07, 1.0 if especie() != 3 else 1.6)
    if especie() == 3 and ruido(x, y, z, 0.9) > 0.7:
        col = aclarar(col, 0.1)                                              # pelo lanoso
    if especie() == 0 and cara != 'abajo' and z > -2.2 and y < (12.2 if z < 1.0 else 13.2):
        col = mezcla(MANTA, c(0), 0.0)                                       # manta blanca
        if ruido(x, y, z, 1.2) < 0.15:
            col = hx('d8d4cc')
    if especie() == 0 and cara != 'abajo' and -2.8 < z <= -2.2 and y < 12.2:
        col = mezcla(c(0), MANTA, 0.5)
    return col


def pata(q, lp, cara):
    x, y, z = q
    col = piel(q, lp, cara) if y < 15.0 or especie() != 0 else c(0)
    if especie() == 0 and y >= 15.0:
        col = grano(c(0), x, y, z, 0.1, 0.05, 1.0)
    if especie() == 0 and z > 2 and y < 16.5:
        col = grano(MANTA, x, y, z, 0.06, 0.03, 1.0) if cara == 'lado_a' or cara == 'lado_b' else col
    if y > 21.5:
        col = oscurecer(col, 0.35)
    return col


def cara_(q, lp, cara):
    x, y, z = lp
    base = c(1) if especie() != 0 else c(0)
    col = grano(mezcla(base, c(0), 0.3), x, y, z, 0.1, 0.06, 1.0)
    if especie() == 2 and (y > 0.8 or (cara in ('lado_a', 'lado_b') and z < -1.5)):
        col = grano(c(3), x, y, z, 0.1, 0.07, 1.0)                           # mejillas y garganta claras
    if especie() == 1 and cara in ('lado_a', 'lado_b') and y > 1.5:
        col = mezcla(col, c(3), 0.4)
    return col


def hocico(q, lp, cara):
    x, y, z = lp
    col = grano(mezcla(c(4), c(1), 0.3), x, y, z, 0.1, 0.08, 1.0)
    if especie() == 3:
        col = hx('d8d2c8')
    if especie() == 2 and y > 1.0:
        col = c(3)
    return col


def trompa(q, lp, cara):
    x, y, z = lp
    if cara == 'frente':
        if 0.2 < y < 1.5 and 0.4 < abs(x) < 1.3:
            return hx('050405')
        return hx('d8d2c8') if especie() == 3 else mezcla(c(4), hx('000000'), 0.2)
    return hx('d8d2c8') if especie() == 3 else grano(c(4), x, y, z, 0.1, 0.1, 1.0)


def oreja(q, lp, cara):
    x, y, z = lp
    if y < -1.6:
        return hx('eae6de')                                                  # borde claro
    return mezcla(c(1), c(0), 0.4) if cara != 'frente' else hx('3a2a2c')


def crin(q, lp, cara):
    return oscurecer(c(1), 0.35) if int(q[2] * 1.2 + 40) % 2 else c(0)


def modelo():
    e = Esqueleto(especie)
    tail = e.parte('tail', (0, -3, 9), (30, 0, 0), [((-1, -0.5, -0.5), (2, 3, 1), piel, 'cola', {'inflar': 0.1})])
    body = e.parte('body', (0, 11, 0), (0, 0, 0), [
        ((-5, -5, -9), (10, 10, 9), piel, 'pecho'),
        ((-5.2, -5.5, 0), (10, 11, 9), piel, 'grupa', {'inflar': 0.1}),
        ((-4, -6.8, -4), (8, 2, 9), piel, 'lomo'),
    ], hijos=[tail])
    orejas = []
    for nombre, s in (('right', -1), ('left', 1)):
        orejas.append(e.parte(nombre + '_ear', (s * 2.8, -3.5, -0.5), (0, s * 8, s * 18), [
            ((-1.5, -2.5, -0.5), (3, 3, 1), oreja, 'oreja', {})]))
    tr = e.parte('trunk', (0, 1.2, -9.2), (14, 0, 0), [((-1.5, -0.8, -3), (3, 3, 3), trompa, 'trompa')])
    head = e.parte('head', (0, 9.5, -8.5), (14, 0, 0), [
        ((-3, -3.5, -6), (6, 7, 7), cara_, 'craneo'),
        ((-2.5, -0.3, -9), (5, 4, 3), hocico, 'hocico', {'inflar': 0.05}),
        ((-0.5, -4.8, -4.5), (1, 2, 6), crin, 'crin', {'solo': (1, 3)}),
    ], hijos=orejas + [tr])
    raiz = P('root', hijos=[body, head] + patas(e, 3.3, -6.2, 6.5, 8, 3, pata, casco))
    e.montar(raiz)
    ojo(head.cajas[0], '0c0808', 'a89a88', '5a3a1c')
    return raiz
