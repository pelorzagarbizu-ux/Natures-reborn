"""Gacela: esbelta, de patas largas y finas, cola corta que no para, cuernos anillados en lira.
Tipos: 0 de Thomson (banda negra marcada, rabadilla blanca), 1 de Grant (mayor, banda parda, blanco subiendo por el lomo),
2 dorcas (pálida y pequeña, banda tenue)."""
from comun import hx, mezcla, oscurecer, aclarar
from esqueleto import Esqueleto, tope
from ungulado import *
from modelo import P

SEMILLA = [0]
# lomo, flanco, banda, vientre, cuerno
TIPOS = [('a8683a', 'c48a4e', '1c1410', 'f6eee2', '2a221c'), ('9a7448', 'b89060', '6a4a30', 'f4ecde', '3a3026'),
         ('c9a572', 'dcbc8a', 'a07c52', 'f8f0e2', '3a3228')]
BLANCO = hx('f8f0e4')


def especie():
    return SEMILLA[0] // 13


def c(i):
    return hx(TIPOS[especie()][i])


def piel(q, lp, cara):
    x, y, z = q
    col = mezcla(c(0), c(1), tope((y - 5.0) / 3.0))
    lado = cara in ('lado_a', 'lado_b', 'frente', 'detras')
    if cara != 'arriba':
        if y > 10.6:
            col = c(3)
        elif y > 9.1 and z < 5.5:
            col = c(2)
        elif y > 9.1:
            col = mezcla(c(1), c(2), 0.35)
        if y > 10.6 and y < 11.2 and cara != 'abajo':
            col = mezcla(c(3), c(1), 0.25)
    col = grano(col, x, y, z, 0.1, 0.06, 1.2)
    if z > 5.6 and cara != 'abajo' and y < 11.3 and abs(x) < (3.0 if especie() != 1 else 3.2):
        col = BLANCO                                     # rabadilla
        if cara == 'detras' and abs(x) < 0.7:
            col = c(2)                                   # raya de la cola
    if especie() == 1 and cara == 'arriba' and z > 4.0:
        col = BLANCO                                     # Grant: el blanco sube por el lomo
    return col


def cuello(q, lp, cara):
    x, y, z = q
    col = grano(mezcla(c(1), c(0), 0.3), x, y, z, 0.1, 0.06, 1.2)
    if lp[2] > 0.4 and cara != 'arriba':
        col = mezcla(col, c(3), 0.55)                    # garganta clara
    return col


def pata(q, lp, cara):
    x, y, z = q
    col = mezcla(c(1), c(3), tope((y - 12.5) / 5.5))
    if y > 20.6:
        col = mezcla(c(2), c(0), 0.3) if especie() == 0 else c(0)   # rodillera oscura
    return grano(col, x, y, z, 0.07, 0.04, 1.0)


def cara_(q, lp, cara):
    x, y, z = lp
    col = grano(mezcla(c(1), c(0), 0.4 if cara in ('arriba', 'frente') else 0.0), x, y, z, 0.08, 0.05, 1.0)
    if cara in ('lado_a', 'lado_b'):
        if 0.3 < y < 1.2:
            col = BLANCO                                 # lista clara sobre la oscura
        elif 1.2 <= y < 2.4:
            col = c(2) if especie() != 2 else mezcla(c(2), c(1), 0.4)
        elif y >= 2.4:
            col = BLANCO
    return col


def morro(q, lp, cara):
    x, y, z = lp
    if cara == 'frente':
        if y < 0.4 and 0.2 < abs(x) < 1.2:
            return hx('000000')
        return hx('141010') if y < 0.0 else hx('e8dccb')
    if y > 0.8:
        return BLANCO
    return mezcla(c(2), c(1), 0.5) if y > -0.4 else c(1)


def oreja(q, lp, cara):
    x, y, z = lp
    if cara == 'frente' and abs(x) < 0.6 and -3.2 < y < -0.5:
        return hx('f0e4d4')
    return c(2) if y < -3.2 else c(1)


def cuerno(t):
    def f(q, lp, cara):
        col = mezcla(c(4), hx('6a5c4c'), t)
        return col if int(abs(lp[1]) + 40) % 2 else oscurecer(col, 0.35)   # anillos
    return f


def modelo():
    e = Esqueleto(especie)
    tail = e.parte('tail', (0, -3, 5.5), (35, 0, 0), [((-0.5, -0.5, -0.5), (1, 3, 1), plano('140e0a'), 'cola', {'inflar': 0.15})])
    body = e.parte('body', (0, 9, 0), (0, 0, 0), [
        ((-3, -3.5, -5.5), (6, 7, 6), piel, 'pecho'),
        ((-3, -3.3, 0), (6, 6.8, 6), piel, 'grupa', {'inflar': 0.05}),
    ], hijos=[tail])
    cuernos, orejas = [], []
    for nombre, s in (('right', -1), ('left', 1)):
        punta = e.parte(nombre + '_horn_tip', (0, -4.5, 0), (46, 0, -s * 8), [
            ((-0.5, -4, -0.5), (1, 4, 1), cuerno(0.7), 'cu2', {'inflar': 0.05})])
        cuernos.append(e.parte(nombre + '_horn', (s * 1.0, -2.4, -1.0), (-14, 0, s * 12), [
            ((-0.5, -5, -0.5), (1, 5, 1), cuerno(0.2), 'cu1', {'inflar': 0.1})], hijos=[punta]))
        orejas.append(e.parte(nombre + '_ear', (s * 1.8, -1.8, 0.8), (0, s * 12, s * 62), [
            ((-1, -4, -0.5), (2, 4, 1), oreja, 'oreja', {})]))
    head = e.parte('head', (0, -7, 0), (-22, 0, 0), [
        ((-2, -2.5, -4), (4, 4, 5), cara_, 'craneo'),
        ((-1.5, -1, -7), (3, 2.5, 3), morro, 'morro', {'inflar': 0.05}),
    ], hijos=cuernos + orejas)
    neck = e.parte('neck', (0, 7.5, -5.2), (32, 0, 0), [
        ((-1.5, -7, -1.5), (3, 8, 3), cuello, 'cuello', {'inflar': 0.05}),
        ((-2, -3.5, -2), (4, 5, 4), cuello, 'base'),
    ], hijos=[head])
    raiz = P('root', hijos=[body, neck] + patas(e, 1.8, -4.5, 4.5, 11, 2, pata, casco))
    e.montar(raiz)
    ojo(head.cajas[0], '120c08', 'f0e4d0', '5a3418')
    return raiz
