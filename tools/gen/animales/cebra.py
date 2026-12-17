"""Cebra: cuerpo de équido (pecho, barril, grupa, patas con corvejón, cuello grueso, cabeza larga con quijada).
Las rayas se pintan según la posición de cada píxel en el animal montado, no cara por cara: así dan la vuelta al
cuerpo sin cortarse, forman el abanico de las ancas y los anillos de las patas, como en las cebras de verdad.
Tipos: 0 de las llanuras, 1 de las llanuras con rayas "sombra", 2 de Grévy, 3 de montaña."""
import math

import numpy as np

from modelo import C, P, _rot
from comun import *

NEGRO = hx('201c1b'); BLANCO = hx('f2eee4'); CREMA = hx('ded6c6'); SOMBRA = hx('a5825c')
HOCICO = hx('2b2523'); PARDO = hx('6e4a34'); CASCO = hx('33302d'); ROSA = hx('b39a90')
SEMILLA = [0]
ALZA = 2.0      # el cuerpo va 2 px más alto que en el dibujo de las rayas (patas largas)


def especie():
    return SEMILLA[0] // 13


def tope(v, a=0.0, b=1.0):
    return max(a, min(b, v))


# ---------------------------------------------------------------- las rayas, en coordenadas del animal
def franja(s, periodo, grueso):
    """True si la posición s cae en raya negra."""
    return (s / periodo) % 1.0 < grueso


def cuerpo_rayas(x, y, z):
    """Tronco: rayas verticales delante que se abren en abanico sobre las ancas."""
    e = especie()
    periodo, grueso = [(4.0, 0.5), (5.0, 0.42), (2.0, 0.5), (3.0, 0.5)][e]
    giro = 2.0      # donde empieza el abanico
    if z <= giro:
        s = z - 0.22 * (y - 11) * tope((giro - z) / 4)
    else:
        if e == 3:                       # montaña: ancas con rayas tumbadas y anchas
            if y < 9.0 + (z - giro) * -0.45 + 4.0:
                return franja(y, 2.8, 0.55)
            s = z
        else:
            ang = math.atan2(z - giro, max(0.5, 17.5 - y))     # 0 = vertical, 90º = hacia atrás
            s = giro + ang * 8.5
            periodo *= 1.1
    # hacia la barriga las rayas se afinan hasta desaparecer
    if e == 2 and y > 13.0:
        return False                                  # Grévy: barriga blanca limpia
    grueso *= 1.0 - tope((y - 13.2) / 2.6) * 0.65
    return franja(s, periodo, grueso)


def color_cuerpo(x, y, z, cara_mundo):
    e = especie()
    if cara_mundo == 'abajo':
        return NEGRO if abs(x) < 0.8 and e != 2 else BLANCO
    if cara_mundo == 'arriba' and abs(x) < 0.9:
        return NEGRO                                      # raya del lomo
    if cara_mundo == 'arriba' and e == 2 and abs(x) < 2.0:
        return BLANCO
    if cara_mundo in ('frente', 'detras'):               # pecho en uves y nalgas con rayas tumbadas
        periodo = [3.0, 3.4, 2.0, 2.6][e]
        alto = y - abs(x) * 0.6 if cara_mundo == 'frente' else y + abs(x) * 0.25
        if abs(x) < 0.6 and cara_mundo == 'detras':
            return NEGRO
        return NEGRO if y < 14.6 and franja(alto, periodo, 0.45) else BLANCO
    if cuerpo_rayas(x, y, z):
        return NEGRO
    if e == 1:
        periodo = 5.0
        s = z - 0.22 * (y - 11) if z <= 2 else 2.0 + math.atan2(z - 2, max(0.5, 17.5 - y)) * 8.5
        per = periodo if z <= 2 else periodo * 1.12
        if 0.62 < (s / per) % 1.0 < 0.82 and y < 14:
            return SOMBRA
    return BLANCO if y < 14.6 else CREMA


def color_pata(x, y, z, trasera):
    e = especie()
    if trasera and y < 14.0:
        return NEGRO if cuerpo_rayas(x, y + ALZA, z) else BLANCO
    periodo = 2.0 if e == 2 else 3.0
    if y >= 21.0:
        return NEGRO if y >= 21.6 else BLANCO
    grueso = 0.5 if e != 1 else 0.42
    if franja(y + 0.25 * z * 0.3, periodo, grueso):
        return NEGRO
    return SOMBRA if e == 1 and franja(y + periodo * 0.28, periodo, 0.16) else BLANCO


def cuello_rayas(ly, lz):
    e = especie()
    periodo = [4.0, 5.0, 2.0, 3.0][e]
    return franja(ly + 0.25 * lz + 0.4, periodo, 0.5 if e != 1 else 0.44)


# ---------------------------------------------------------------- pintores (reciben posición del píxel)
def p_tronco(q, lp, cara):
    return color_cuerpo(q[0], q[1] + ALZA, q[2], cara)


def p_delantera(q, lp, cara):
    return color_pata(q[0], q[1], q[2], False)


def p_trasera(q, lp, cara):
    return color_pata(q[0], q[1], q[2], True)


def p_cuello(q, lp, cara):
    if cuello_rayas(lp[1], lp[2]):
        return NEGRO
    if especie() == 1 and cuello_rayas(lp[1] + 1.2, lp[2]) is False and franja(lp[1] + 0.25 * lp[2] + 1.9, 5.0, 0.2):
        return SOMBRA
    return BLANCO


def p_crin(q, lp, cara):
    if cara == 'arriba' and lp[1] < -9:
        return NEGRO
    if lp[2] > 3.4 and cara != 'frente' and lp[1] > -12 and franja(lp[1] + 1.0, 2.0, 0.35):
        return NEGRO                                   # mechones oscuros en la punta
    return NEGRO if cuello_rayas(lp[1], lp[2]) else BLANCO


def p_cabeza(q, lp, cara):
    x, y, z = lp
    ax = abs(x)
    if cara == 'arriba' or (cara == 'frente' and y < -1):   # testuz: tres rayas a lo largo
        if z < -7.0:
            return PARDO if especie() != 2 else BLANCO
        return NEGRO if ax < 0.5 or 1.4 <= ax < 2.5 else BLANCO
    if cara == 'abajo':
        return BLANCO
    if cara == 'detras':
        return NEGRO if franja(y, 3.0, 0.5) else BLANCO
    # carrillos: blanco limpio alrededor del ojo, anillos rectos hacia el morro y una raya en la quijada
    if y > 1.2:
        return NEGRO if franja(z + 0.5, 3.0, 0.34) else BLANCO
    if z > -3.0:
        return NEGRO if y < -3.0 or z > 2.0 or y > 0.2 else BLANCO
    return NEGRO if franja(z - 1.0, 2.0, 0.5) else BLANCO


def p_hocico(q, lp, cara):
    x, y, z = lp
    base = PARDO if especie() == 2 else HOCICO
    if z > -8.0 and cara != 'frente':
        return PARDO                                   # degradado pardo antes del morro
    if cara == 'frente':
        if -1.6 < y < -0.4 and 0.5 < abs(x) < 1.6:
            return NEGRO                               # ollares
        if y > 0.6:
            return ROSA if abs(x) < 1.0 and especie() == 2 else NEGRO
    return base


def p_oreja(q, lp, cara):
    x, y, z = lp
    if y < -3.6:
        return NEGRO
    if cara == 'frente':
        return ROSA if abs(x) < 0.6 and y > -3.0 else BLANCO
    return NEGRO if -2.6 < y < -1.4 else BLANCO


def p_cola(q, lp, cara):
    return NEGRO if franja(lp[1], 2.0, 0.4) else BLANCO


def p_borla(q, lp, cara):
    return NEGRO


def p_casco(q, lp, cara):
    return NEGRO if cara == 'abajo' or q[1] > 23 else CASCO


def p_papada(q, lp, cara):
    return NEGRO if cuello_rayas(lp[1], lp[2]) else BLANCO


# ---------------------------------------------------------------- de la cara de la textura al espacio
def esquinas(c):
    g = c.inflar
    x0, y0, z0 = (o - g for o in c.origen)
    x1, y1, z1 = (o + t + g for o, t in zip(c.origen, c.tam))
    return {
        'frente': [(x1, y0, z0), (x0, y0, z0), (x0, y1, z0)],
        'detras': [(x0, y0, z1), (x1, y0, z1), (x0, y1, z1)],
        'lado_a': [(x1, y0, z1), (x1, y0, z0), (x1, y1, z1)],
        'lado_b': [(x0, y0, z0), (x0, y0, z1), (x0, y1, z0)],
        'arriba': [(x1, y0, z1), (x0, y0, z1), (x1, y0, z0)],
        'abajo': [(x1, y1, z0), (x0, y1, z0), (x1, y1, z1)],
    }


def pintor(c, R, T, color, solo=None):
    """Pinta cada píxel preguntando a `color` por su posición en el animal (q) y en su pieza (lp)."""
    def f(p, cara, r):
        if solo and especie() not in solo:
            return
        u, v, w, h = r
        a, b, d = (np.array(e, float) for e in esquinas(c)[cara])   # arriba-izq, arriba-der, abajo-izq
        for i in range(w):
            for j in range(h):
                lp = a + (b - a) * (i + 0.5) / w + (d - a) * (j + 0.5) / h
                base = color(T + R @ lp, lp, cara)
                n = p.rng.randrange(-4, 5)
                p.put(u + i, v + j, tuple(int(tope(k + n, 0, 255)) for k in base[:3]) + (255,))
    if solo:
        f.invisible = lambda: especie() not in solo
    return f


def ojos(c_cabeza):
    """Ojos grandes y claros a los lados de la cabeza, con brillo y un cerco blanco para que se vean."""
    def f(p, caras):
        for cara in ('lado_a', 'lado_b'):
            u, v, w, h = caras[cara]
            # la columna 0 de lado_a es la de atrás; en lado_b, la de delante
            col = (lambda k: u + w - 1 - k) if cara == 'lado_a' else (lambda k: u + k)
            for k in range(0, 4):
                for j in range(0, 5):
                    p.put(col(k), v + j, BLANCO)
            for k in (1, 2):
                for j in (1, 2, 3):
                    p.put(col(k), v + j, hx('120d0b'))
            p.put(col(1), v + 1, hx('ffffff'))
    return f


def montar(p, R, T, lista):
    """Recorre el esqueleto en reposo y da a cada caja su pintor según dónde queda."""
    R2 = R @ _rot(*p.rot)
    T2 = T + R @ np.array(p.pivote, float)
    for c, color, solo in lista.get(p.nombre, ()):
        c.pintar = pintor(c, R2, T2, color, solo)
    for h in p.hijos:
        montar(h, R2, T2, lista)


def modelo():
    lista = {}

    def parte(nombre, pivote, rot, cajas, hijos=()):
        """cajas: (origen, tamaño, color, clave, {solo, inflar})."""
        hechas, info = [], []
        for origen, tam, color, clave, *op in cajas:
            op = op[0] if op else {}
            c = C(origen, tam, liso(BLANCO), clave=clave, inflar=op.get('inflar', 0.0))
            hechas.append(c)
            info.append((c, color, op.get('solo')))
        lista[nombre] = info
        return P(nombre, pivote, rot, cajas=hechas, hijos=hijos)

    tail = parte('tail', (0, -4.5, 9.5), (28, 0, 0), [
        ((-0.5, -0.5, -0.5), (1, 6, 1), p_cola, 'cola', {'inflar': 0.15}),
    ], hijos=[parte('tail_tip', (0, 5.5, 0), (-10, 0, 0), [
        ((-1, 0, -1), (2, 5, 2), p_borla, 'borla'),
        ((-0.5, 5, -0.5), (1, 2, 1), p_borla, 'borla_fin'),
    ])])
    body = parte('body', (0, 9, 0), (0, 0, 0), [
        ((-4.5, -4.5, -5), (9, 9, 10), p_tronco, 'barril'),
        ((-5, -5, -9), (10, 10, 5), p_tronco, 'pecho', {'inflar': 0.05}),
        ((-5, -5.5, 3.5), (10, 10, 6), p_tronco, 'grupa', {'inflar': 0.05}),
        ((-4, -6.3, 4.5), (8, 1, 4), p_tronco, 'lomo_grupa'),
        ((-2, -6, -8), (4, 1, 5), p_tronco, 'cruz'),
        ((-3.5, 3.9, -5), (7, 1, 9), p_tronco, 'barriga'),
        ((-3.5, -4.5, 9.3), (7, 7, 1), p_tronco, 'nalga'),
        ((-3.5, -3.5, -10), (7, 7, 1), p_tronco, 'pechera'),
    ], hijos=[tail])

    orejas = []
    for nombre, lado in (('right_ear', -1), ('left_ear', 1)):
        orejas.append(parte(nombre, (lado * 2.0, -3.8, 0.4), (-8, 0, lado * 18), [
            ((-1.5, -5, -0.5), (3, 5, 1), p_oreja, 'oreja'),
            ((-1, -7, -0.6), (2, 2, 1), p_oreja, 'oreja_g', {'solo': (2,)}),
        ]))
    head = parte('head', (0, -9.3, -0.3), (-10, 0, 0), [
        ((-3, -4, -3), (6, 6, 6), p_cabeza, 'craneo'),
        ((-2.5, -3.2, -7), (5, 5, 4), p_cabeza, 'cara'),
        ((-2.5, -2.6, -10), (5, 4, 3), p_hocico, 'morro', {'inflar': 0.1}),
        ((-2, 1.2, -5.5), (4, 2, 6), p_cabeza, 'quijada'),
        ((-0.5, -6, -3), (1, 2, 4), p_crin, 'tupe'),
    ], hijos=orejas)
    mane = parte('mane', (0, 0, 0), (0, 0, 0), [
        ((-0.5, -13, 2.3), (1, 13, 2), p_crin, 'crin', {'inflar': 0.1}),
    ])
    neck = parte('neck', (0, 7, -7), (38, 0, 0), [
        ((-2.5, -4, -3), (5, 7, 6), p_cuello, 'cuello_base', {'inflar': 0.15}),
        ((-2, -10, -2.5), (4, 7, 5), p_cuello, 'cuello'),
        ((-0.5, -6, -4), (1, 5, 2), p_papada, 'papada', {'solo': (3,)}),
    ], hijos=[mane, head])

    patas = []
    for nombre, x, z in (('right_front_leg', -3.1, -6.5), ('left_front_leg', 3.1, -6.5)):
        patas.append(parte(nombre, (x, 11, z), (0, 0, 0), [
            ((-1.5, -1.5, -1.5), (3, 8, 3), p_delantera, 'brazo', {'inflar': 0.25}),
            ((-1, 6, -1), (2, 5, 2), p_delantera, 'cana_d', {'inflar': 0.15}),
            ((-1.5, 11, -1.7), (3, 2, 3), p_casco, 'casco'),
        ]))
    for nombre, x, z in (('right_hind_leg', -3.2, 7), ('left_hind_leg', 3.2, 7)):
        patas.append(parte(nombre, (x, 11, z), (0, 0, 0), [
            ((-2, -3, -2.5), (4, 7, 5), p_trasera, 'muslo', {'inflar': 0.15}),
            ((-1.5, 3.5, -0.6), (3, 4, 3), p_trasera, 'corvejon'),
            ((-1, 7, 0), (2, 4, 2), p_trasera, 'cana_t', {'inflar': 0.15}),
            ((-1.5, 11, -0.7), (3, 2, 3), p_casco, 'casco'),
        ]))

    raiz = P('root', hijos=[body, neck] + patas)
    montar(raiz, np.eye(3), np.zeros(3), lista)
    craneo = head.cajas[0]
    craneo.detalle = ojos(craneo)
    return raiz
