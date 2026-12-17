"""Okapi: lomo caoba aterciopelado, rayas blancas en ancas y patas, calcetines blancos, cara crema, orejas enormes.
Tipos: 0 macho (más oscuro, con osiconos), 1 hembra (rojiza, sin osiconos y algo mayor)."""
from comun import hx, mezcla, oscurecer, aclarar
from esqueleto import Esqueleto, tope
from ungulado import *
from modelo import P

SEMILLA = [0]
TIPOS = [('2a120c', '43200f', '30170e'), ('5a2614', '7a3a1c', '4a2414')]   # lomo, flanco, vientre
BLANCO = hx('f0eadc')


def especie():
    return SEMILLA[0] // 13


def c(i):
    return hx(TIPOS[especie()][i])


def terciopelo(q):
    x, y, z = q
    col = mezcla(c(0), c(1), tope((y - 4) / 5.0))
    col = mezcla(col, c(2), tope((y - 12) / 2.0))
    r = ruido(x, y, z, 1.6)
    if 4.5 < y < 7.0 and r > 0.55:
        col = aclarar(col, 0.1)                        # brillo del pelo
    elif r < 0.15:
        col = oscurecer(col, 0.1)
    return col


def piel(q, lp, cara):
    x, y, z = q
    col = terciopelo(q)
    if z > 2.5 and y > 6.5 and cara != 'arriba':
        onda = y - (z - 2.5) * 0.28 + abs(x) * (0.0 if cara != 'detras' else 0.5)
        if onda % 3.0 < 1.15 and onda > 7.5 and z > 8.0 - (y - 6.5) * 0.9:
            col = BLANCO
    return col


def cuello(q, lp, cara):
    return terciopelo(q)


def pata(q, lp, cara):
    x, y, z = q
    atras = z > 0
    if y < (19 if atras else 17):
        if y > 11 and (y + z * 0.25) % 2.8 < 1.2:
            return BLANCO
        return terciopelo(q)
    if y < 20.0 and atras or 17 <= y < 18.2:
        return c(0)                                    # liga oscura sobre el calcetín
    if y > 21.6:
        return c(0)
    return grano(BLANCO, x, y, z, 0.06, 0.02, 1.0)


def cara_(q, lp, cara):
    x, y, z = lp
    crema = grano(hx('ddd0b8'), x, y, z, 0.07, 0.05, 1.0)
    if cara == 'arriba' or y < -1.8 or (cara == 'frente' and abs(x) < 1.0):
        return mezcla(c(0), c(1), 0.5)                 # frente y raya de la nariz
    if z > -0.5:
        return terciopelo(q)
    return crema


def morro(q, lp, cara):
    x, y, z = lp
    if cara == 'frente' and -0.4 < y < 0.8 and 0.6 < abs(x) < 1.8:
        return hx('050302')
    if y > 1.0 and z > -7.0:
        return hx('ddd0b8')
    return grano(hx('2a1a16'), x, y, z, 0.1, 0.12, 1.0)


def oreja(q, lp, cara):
    x, y, z = lp
    if cara == 'frente':
        if abs(x) < 0.6 and y < -0.6 and y > -5.0:
            return hx('c89a8a')
        if y < -5.0:
            return hx('140806')
        return hx('e6d8c0')
    return hx('140806') if y < -5.0 else mezcla(c(0), c(1), 0.4)


def osicono(q, lp, cara):
    return hx('cbb89a') if lp[1] < -2.2 else c(0)


def modelo():
    e = Esqueleto(especie)
    tail = e.parte('tail', (0, -3, 8), (18, 0, 0), [
        ((-0.5, -0.5, -0.5), (1, 6, 1), piel, 'cola', {'inflar': 0.15}),
        ((-1, 5, -1), (2, 3, 2), plano('180a06'), 'borla')])
    body = e.parte('body', (0, 9, 0), (0, 0, 0), [
        ((-4, -4.5, -8), (8, 9, 8), piel, 'pecho'),
        ((-4, -3.5, 0), (8, 8, 8), piel, 'grupa', {'inflar': 0.1}),
        ((-3, -5.5, -7), (6, 1, 7), piel, 'cruz'),
    ], hijos=[tail])
    orejas = []
    for nombre, s in (('right', -1), ('left', 1)):
        orejas.append(e.parte(nombre + '_ear', (s * 2.4, -2.4, -0.2), (0, s * 10, s * 48), [
            ((-1.5, -6, -0.5), (3, 6, 1), oreja, 'oreja', {})]))
    cuernos = e.parte('ossicones', (0, -2.8, -2), (-20, 0, 0), [
        ((-2, -3, -0.5), (1, 3, 1), osicono, 'osicono', {'solo': (0,), 'inflar': 0.1}),
        ((1, -3, -0.5), (1, 3, 1), osicono, 'osicono', {'solo': (0,), 'inflar': 0.1})])
    tongue = e.parte('tongue', (0, 1.5, -8), (0, 0, 0), [((-0.5, 0, -4), (1, 1, 4), plano('3a3050'), 'lengua')])
    head = e.parte('head', (0, -9.5, 0), (-28, 0, 0), [
        ((-3, -3, -4.5), (6, 5, 6), cara_, 'craneo'),
        ((-2, -1.5, -9), (4, 3, 5), morro, 'morro'),
    ], hijos=orejas + [cuernos, tongue])
    neck = e.parte('neck', (0, 8, -6.5), (32, 0, 0), [
        ((-2, -10, -2), (4, 12, 5), cuello, 'cuello'),
        ((-2.5, -4, -2.5), (5, 6, 6), cuello, 'base'),
        ((-0.5, -10, 2.6), (1, 9, 1), plano('1c0a06'), 'crin'),
    ], hijos=[head])
    raiz = P('root', hijos=[body, neck] + patas(e, 2.4, -6, 6, 12, 2, pata, casco))
    e.montar(raiz)
    ojo(head.cajas[0], '1a0c08', 'efe6d4', '7a4a24')
    return raiz
