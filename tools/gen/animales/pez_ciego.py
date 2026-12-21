"""Pez ciego de cueva: translúcido y rosado, sin ojos (solo hundimientos de piel), cabeza chata con barbillas,
columna y vísceras que se transparentan, aletas finas casi incoloras. Se mueve como un pez (cuerpo + cola)."""
from modelo import C, P
from comun import hx, mezcla, oscurecer, aclarar

PIEL = hx('ecc4bc')
VIENTRE = hx('f8e8e2')
SOMBRA = hx('cc9a94')
COLUMNA = hx('b87c78')
ORGANO = hx('d49080')
BRANQUIA = hx('d06a62')
ALETA = hx('f4d8d2')
RAYA = hx('e4b0a8')


def cabeza(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            c = PIEL if p.rng.random() > 0.2 else mezcla(PIEL, SOMBRA, 0.35)
            if cara in ('lado_a', 'lado_b'):
                if y > v + h * 0.6:
                    c = mezcla(c, VIENTRE, 0.6)
                if x == u + w // 2 and y == v + 1:
                    c = SOMBRA                    # hundimiento donde irían los ojos (sin ojo)
            if cara == 'frente' and y == v + h - 1:
                c = BRANQUIA                      # boca
            if cara == 'arriba' and x == u + w // 2:
                c = mezcla(c, COLUMNA, 0.3)
            p.put(x, y, c)


def cuerpo(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            c = PIEL if p.rng.random() > 0.25 else mezcla(PIEL, SOMBRA, 0.3)
            if cara in ('lado_a', 'lado_b'):
                if y > v + h * 0.6:
                    c = mezcla(c, VIENTRE, 0.65)
                if y == v + h // 3:
                    c = COLUMNA if (x - u) % 2 == 0 else mezcla(COLUMNA, PIEL, 0.4)   # columna vertebral
                if y == v + h // 3 + 1 and (x - u) % 3 == 1:
                    c = RAYA                      # línea lateral
                if y == v + h - 2 and 0 < x - u < w - 1 and (x - u) % 2 == 0:
                    c = ORGANO                    # vísceras
                if x == u:
                    c = mezcla(c, BRANQUIA, 0.45) if cara == 'lado_a' else c    # opérculo
            if cara == 'arriba' and x == u + w // 2:
                c = mezcla(c, COLUMNA, 0.35)
            if cara == 'abajo':
                c = VIENTRE
            p.put(x, y, c)


def aleta(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            c = ALETA if (x + y) % 2 else mezcla(ALETA, PIEL, 0.5)
            if (x - u) % 2 == 0 and (y - v) % 1 == 0 and h > 1:
                c = mezcla(c, RAYA, 0.4)           # radios
            p.put(x, y, c)


def barbilla(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, mezcla(ALETA, SOMBRA, 0.25))


def modelo():
    cajas = [
        C((-1, -1, -5), (2, 2, 2), cabeza, clave='hocico'),
        C((-1, -2, -3), (2, 3, 2), cabeza, clave='cabeza'),
        C((-1, -2, -1), (2, 3, 4), cuerpo, clave='tronco'),
        C((-1, -1, 3), (2, 2, 2), cuerpo, clave='pedunculo'),
        C((0, -4, 0), (0, 2, 3), aleta, clave='dorsal'),
        C((0, 1, 1), (0, 1, 2), aleta, clave='anal'),
        C((1, 1, -2), (2, 0, 2), aleta, clave='pectoral_d'),
        C((-3, 1, -2), (2, 0, 2), aleta, clave='pectoral_i'),
        C((1, 1, 1), (1, 0, 1), aleta, clave='pelvica_d'),
        C((-2, 1, 1), (1, 0, 1), aleta, clave='pelvica_i'),
        C((1, 0, -5), (0, 2, 2), barbilla, clave='barbilla'),
        C((-1, 0, -5), (0, 2, 2), barbilla, clave='barbilla'),
    ]
    cola = P('tail_fin', (0, 0, 5), cajas=[
        C((0, -2, 0), (0, 4, 3), aleta, clave='cola'),
        C((0, -1, 3), (0, 2, 1), aleta, clave='cola2')])
    return P('root', hijos=[P('body', (0, 22, 0), cajas=cajas, hijos=[cola])])
