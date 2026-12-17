"""Cebra: équido robusto con rayas negras sobre blanco (cada semilla da un dibujo distinto), crin corta y tiesa
rayada, hocico negro, orejas grandes con punta oscura, cola con borla y cascos negros."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar
from pinceles2 import rayas_cebra

NEGRO = hx('1d1a1a'); BLANCO = hx('f1eee6'); GRIS = hx('3b3735'); HOCICO = hx('2a2523'); CASCO = hx('2e2a28')
OJO = hx('0a0808')
SEMILLA = [0]


SOMBRA = hx('a98a66')
# 0 de las llanuras, 1 de las llanuras con rayas "sombra", 2 de Grévy, 3 de montaña


def especie():
    return SEMILLA[0] // 13


def solo(especies, pintar):
    """Caja que solo existe en algunas especies (todas comparten la forma)."""
    def f(p, c, r):
        if especie() in especies:
            pintar(p, c, r)
    f.invisible = lambda: especie() not in especies
    return f


def rayas(p, r, cara, sep, semilla, vert):
    """Las rayas de cada especie."""
    e = especie()
    if e == 2:      # Grévy: rayas finísimas y muy juntas
        rayas_cebra(p, r, cara, NEGRO, BLANCO, sep=1, semilla=semilla, verticales=vert, grosores=(1,))
        return
    if e == 1:      # sombra: huecos anchos con una raya parda en medio
        rayas_cebra(p, r, cara, NEGRO, BLANCO, sep=3, semilla=semilla, verticales=vert, grosores=(2, 2, 3))
        u, v, w, h = r
        if cara == 'abajo':
            return
        marcas = []
        for x in range(u, u + w):
            for y in range(v, v + h):
                lados = [(x - 1, y), (x + 1, y)] if vert else [(x, y - 1), (x, y + 1)]
                if all(u <= i < u + w and v <= j < v + h and p.img.getpixel((i, j))[:3] == BLANCO[:3] for i, j in lados + [(x, y)]):
                    marcas.append((x, y))
        for x, y in marcas:
            p.put(x, y, SOMBRA)
        return
    rayas_cebra(p, r, cara, NEGRO, BLANCO, sep=sep, semilla=semilla, verticales=vert)


def rayado(sep=2, vert=True):
    def f(p, cara, r):
        u, v, w, h = r
        if cara == 'abajo':
            for x in range(u, u + w):
                for y in range(v, v + h):
                    p.put(x, y, BLANCO)
            return
        rayas(p, r, cara, sep, SEMILLA[0] + u, vert)
        if especie() == 2 and cara in ('lado_a', 'lado_b') and h > 6:   # Grévy: barriga blanca
            for x in range(u, u + w):
                for y in range(v + h - 3, v + h):
                    p.put(x, y, BLANCO)
        if especie() == 3 and w > 12 and cara in ('lado_a', 'lado_b'):   # montaña: ancas con rayas tumbadas
            x0 = u if cara == 'lado_a' else u + w - 8
            for x in range(x0, x0 + 8):
                for y in range(v, v + h):
                    p.put(x, y, NEGRO if (y - v) % 3 < 2 else BLANCO)
        if especie() == 3 and cara == 'detras':
            for x in range(u, u + w):
                for y in range(v, v + h):
                    p.put(x, y, NEGRO if (y - v) % 3 < 2 else BLANCO)
    return f


def cabeza_pinta(p, cara, r):
    rayas(p, r, cara, 1, SEMILLA[0] + 7, cara not in ('lado_a', 'lado_b'))
    u, v, w, h = r
    if cara in ('lado_a', 'lado_b'):
        x = u + 1 if cara == 'lado_a' else u + w - 2
        p.put(x, v + 1, OJO); p.put(x, v + 2, GRIS)


def hocico(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            base = hx('6a4632') if especie() == 2 else HOCICO
            p.put(x, y, base if p.rng.random() > 0.15 else GRIS)
    if cara == 'frente':
        p.put(u + 1, v + 1, NEGRO); p.put(u + w - 2, v + 1, NEGRO)


def crin(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, BLANCO)
    for y in range(v, v + h):   # bandas que siguen a las rayas del cuello
        if (y - v + SEMILLA[0]) % 3 < 2:
            for x in range(u, u + w):
                p.put(x, y, NEGRO)
    if cara == 'arriba':
        for y in range(v, v + h):
            p.put(u + w // 2, y, NEGRO)


def oreja(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, BLANCO if y > v + 1 else NEGRO)
    if cara == 'frente':
        for y in range(v + 2, v + h):
            p.put(u + w // 2, y, hx('cfc8bc'))


def pata(p, cara, r):
    rayas(p, r, cara, 1, SEMILLA[0] + 3, False)


def casco(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, CASCO if y < v + h - 1 or cara == 'abajo' else NEGRO)


def cola(p, cara, r):
    rayas_cebra(p, r, cara, NEGRO, BLANCO, sep=1, semilla=SEMILLA[0] + 9, verticales=False)


def borla(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, NEGRO if p.rng.random() > 0.2 else GRIS)


def modelo():
    cuerpo = P('body', (0, 11, 0), cajas=[
        C((-5, -5, -10), (10, 10, 21), rayado(2)),
        C((-4.5, -5.5, 8), (9, 9, 3), rayado(2), clave='grupa'),
    ], hijos=[
        P('tail', (0, -4, 11), (-30, 0, 0), cajas=[C((-0.5, 0, -0.5), (1, 7, 1), cola)], hijos=[
            P('tail_tip', (0, 7, 0), cajas=[C((-1, 0, -1), (2, 4, 2), borla)]),
        ]),
    ])
    cuello = P('neck', (0, 7, -9), (35, 0, 0), cajas=[
        C((-2, -9, -2.5), (4, 11, 6), rayado(1, vert=False)),
        C((-0.5, -5, -4.5), (1, 4, 2), solo((3,), rayado(1, vert=False)), clave='papada'),   # montaña
    ], hijos=[
        P('mane', (0, 0, 0), cajas=[C((-0.5, -11, 2.5), (1, 11, 2), crin)]),
        P('head', (0, -9, 0), (-35, 0, 0), cajas=[
            C((-2.5, -4, -6), (5, 5, 7), cabeza_pinta),
            C((-2, -2.5, -10), (4, 4, 4), hocico),
            C((-1, -5, -2), (2, 2, 2), crin, clave='tupe'),
            C((-3.2, -8, 0), (2, 2, 1), solo((2,), oreja), clave='punta_oreja_g'),   # Grévy: orejas grandes
            C((1.2, -8, 0), (2, 2, 1), solo((2,), oreja), clave='punta_oreja_g'),
        ], hijos=[
            P('right_ear', (-1.6, -4, 0), (0, 0, -15), cajas=[C((-1, -3, -0.5), (2, 3, 1), oreja, clave='oreja')]),
            P('left_ear', (1.6, -4, 0), (0, 0, 15), cajas=[C((-1, -3, -0.5), (2, 3, 1), oreja, clave='oreja')]),
        ]),
    ])
    pierna = lambda n, x, z: P(n, (x, 14, z), cajas=[
        C((-1.5, 0, -1.5), (3, 8, 3), pata, clave='pata'),
        C((-1.5, 8, -1.5), (3, 2, 3), casco, clave='casco'),
    ])
    return P('root', hijos=[cuerpo, cuello, pierna('right_front_leg', -3, -7), pierna('left_front_leg', 3, -7),
                            pierna('right_hind_leg', -3, 8), pierna('left_hind_leg', 3, 8)])
