"""Ciervo rojo: esbelto, cuello con melena en el macho, anca clara, morro negro y astas con candiles.
Tipos: 0 macho, 1 hembra (sin astas, más clara), 2 macho en terciopelo (astas forradas), 3 vareto (macho joven)."""
from comun import hx, mezcla, oscurecer, aclarar
from esqueleto import Esqueleto, tope
from ungulado import *
from modelo import P

SEMILLA = [0]
# lomo, flanco, vientre, cuello
TIPOS = [('6a3218', '8c4a26', 'c2a282', '4a2814'), ('8a5a36', 'a87448', 'd8c2a0', '7a5434'),
         ('8a3c18', 'ac5a2a', 'd0ac88', '6a3416'), ('78492a', '996238', 'ccac88', '664024')]
CREMA = hx('e8d8b4')


def especie():
    return SEMILLA[0] // 13


def c(i):
    return hx(TIPOS[especie()][i])


def piel(q, lp, cara):
    x, y, z = q
    col = capa(c(0), c(1), c(2), 5, 11.5)(q)
    if z > 6.0 and y < 11.5 and abs(x) < 3.6 - abs(y - 8) * 0.25:
        col = CREMA                                    # el espejo de la grupa
    elif z > 5.2 and y < 12.2 and cara != 'arriba' and abs(x) < 4.2 - abs(y - 8) * 0.25:
        col = mezcla(c(0), hx('201008'), 0.45)         # con su borde oscuro
    if cara == 'arriba' and abs(x) < 0.6 and z < 5:
        col = oscurecer(col, 0.22)
    return col


def cuello(q, lp, cara):
    x, y, z = q
    col = grano(c(3), x, y, z, 0.14, 0.1, 1.0)
    if int(x * 1.5 + y * 0.7 + z * 1.1 + 90) % 4 == 0:
        col = aclarar(col, 0.08)
    return col


def pata(q, lp, cara):
    x, y, z = q
    col = piel(q, lp, cara) if y < 15 else mezcla(c(0), hx('2a1a10'), tope((y - 15) / 5.0) * 0.6)
    return grano(col, x, y, z, 0.08, 0.04, 1.0)


def cara_(q, lp, cara):
    x, y, z = lp
    col = grano(mezcla(c(1), c(0), 0.4 if cara in ('arriba', 'frente') else 0.0), x, y, z, 0.1, 0.07, 1.0)
    if y > 0.8:
        col = mezcla(col, c(2), 0.6)
    return col


def morro(q, lp, cara):
    x, y, z = lp
    if z < -7.0:
        if cara == 'frente' and -0.2 < y < 0.8 and 0.3 < abs(x) < 1.3:
            return hx('000000')
        return hx('e0d0b0') if y > 1.2 else hx('1c1410')
    if y > 0.8:
        return c(2)
    return grano(mezcla(c(0), hx('3a2418'), 0.3), x, y, z, 0.1, 0.06, 1.0)


def oreja(q, lp, cara):
    x, y, z = lp
    if cara == 'frente' and abs(x) < 0.6 and -3.4 < y < -0.5:
        return hx('e8d4bc')
    return mezcla(c(0), hx('201008'), 0.35) if y < -3.0 else c(0)


def asta(t):
    def f(q, lp, cara):
        if especie() == 2:                             # terciopelo
            return grano(hx('6a4a34'), q[0], q[1], q[2], 0.1, 0.12, 1.0)
        col = mezcla(hx('5a4028'), hx('c8ae84'), t)
        if t >= 0.9 and lp[1] < -2.0:
            col = hx('f2e8d0')                         # puntas pulidas
        return oscurecer(col, 0.12) if int(abs(lp[1]) * 1.3 + 40) % 3 == 0 and t < 0.6 else col
    return f


def modelo():
    e = Esqueleto(especie)
    grandes = (0, 2)
    tail = e.parte('tail', (0, -3, 8), (25, 0, 0), [((-1, -0.5, -0.5), (2, 4, 1), plano('c8a474'), 'cola', {'inflar': 0.15})])
    body = e.parte('body', (0, 9, 0), (0, 0, 0), [
        ((-3.5, -4, -8), (7, 9, 8), piel, 'pecho'),
        ((-3.5, -4, 0), (7, 8, 8), piel, 'grupa', {'inflar': 0.1}),
    ], hijos=[tail])
    astas, orejas = [], []
    for nombre, s in (('right', -1), ('left', 1)):
        luchadera = e.parte(nombre + '_antler_t1', (0, -1, 0), (62, 0, 0), [
            ((-0.5, -4, -0.5), (1, 4, 1), asta(1.0), 'candil', {'solo': grandes})])
        central = e.parte(nombre + '_antler_t2', (0, -5, 0), (48, 0, 0), [
            ((-0.5, -4, -0.5), (1, 4, 1), asta(1.0), 'candil', {'solo': grandes})])
        c1 = e.parte(nombre + '_antler_t3', (0, -5, 0), (40, 0, -s * 10), [
            ((-0.5, -4, -0.5), (1, 4, 1), asta(1.0), 'candil', {'solo': grandes})])
        c2 = e.parte(nombre + '_antler_t4', (0, -5, 0), (-15, 0, s * 35), [
            ((-0.5, -4, -0.5), (1, 4, 1), asta(1.0), 'candil', {'solo': grandes})])
        alta = e.parte(nombre + '_antler_up', (0, -7, 0), (26, 0, -s * 8), [
            ((-0.5, -6, -0.5), (1, 6, 1), asta(0.55), 'alta', {'solo': grandes, 'inflar': 0.05})], hijos=[c1, c2])
        astas.append(e.parte(nombre + '_antler', (s * 1.4, -2.8, -1.2), (-24, 0, s * 26), [
            ((-0.5, -7, -0.5), (1, 8, 1), asta(0.15), 'asta', {'solo': grandes, 'inflar': 0.2}),
            ((-0.5, -5, -0.5), (1, 6, 1), asta(0.6), 'vara', {'solo': (3,), 'inflar': 0.05}),
        ], hijos=[luchadera, central, alta]))
        orejas.append(e.parte(nombre + '_ear', (s * 2, -2, 0.5), (0, s * 15, s * 58), [
            ((-1, -4, -0.5), (2, 4, 1), oreja, 'oreja', {})]))
    antlers = e.parte('antlers', (0, 0, 0), (0, 0, 0), hijos=astas)
    head = e.parte('head', (0, -9, 0), (-22, 0, 0), [
        ((-2.5, -3, -4), (5, 5, 6), cara_, 'craneo'),
        ((-1.5, -1.2, -8), (3, 3, 4), morro, 'morro', {'inflar': 0.1}),
    ], hijos=orejas + [antlers])
    neck = e.parte('neck', (0, 8, -6.5), (34, 0, 0), [
        ((-2, -9.5, -2), (4, 11, 4), cuello, 'cuello', {'inflar': 0.1}),
        ((-2.5, -5, -2.5), (5, 7, 5), cuello, 'base'),
        ((-2, -8, -3.5), (4, 8, 2), cuello, 'melena', {'solo': (0, 2)}),
    ], hijos=[head])
    raiz = P('root', hijos=[body, neck] + patas(e, 2.2, -6, 6, 12, 2, pata, casco))
    e.montar(raiz)
    recortar(neck.cajas[2])
    ojo(head.cajas[0], '241208', 'e4cca8', '8a5424')
    return raiz
