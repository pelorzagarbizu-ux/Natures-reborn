"""Rinoceronte blanco: corpulento, piel gris-pizarra con pliegues que parecen placas de armadura (hombros, flancos,
muslos), dos cuernos (el delantero largo y curvado), cabeza baja y alargada, orejas en tubo y cola con mechón."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar
from pinceles2 import arrugas

GRIS = hx('7d7872'); GRIS_OS = hx('544f4b'); GRIS_CL = hx('9a958d'); CUERNO = hx('9d8f78'); CUERNO_OS = hx('6f6352')
CUERNO_CL = hx('c3b597'); OJO = hx('120e0c'); NEGRO = hx('262220')


def piel(pliegue=None):
    """pliegue: lista de columnas/filas relativas donde dibujar el surco de la 'armadura'."""
    def f(p, cara, r):
        arrugas(p, r, cara, GRIS, GRIS_OS, GRIS_CL, densidad=0.45, semilla=r[0] + 3 * r[1])
        u, v, w, h = r
        if pliegue and cara in ('lado_a', 'lado_b'):
            for k in pliegue:
                x = u + int(k * w)
                for y in range(v, v + h):
                    if 0 <= x - u < w:
                        p.put(x, y, GRIS_OS)
                        if x + 1 < u + w and p.rng.random() < 0.6:
                            p.put(x + 1, y, GRIS_CL)
        if cara in ('lado_a', 'lado_b', 'frente', 'detras') and h > 5:
            for x in range(u, u + w):   # borde inferior del pliegue del vientre
                p.put(x, v + h - 2, GRIS_OS)
    return f


def cabeza(p, cara, r):
    arrugas(p, r, cara, GRIS, GRIS_OS, GRIS_CL, densidad=0.5, semilla=r[0])
    u, v, w, h = r
    if cara in ('lado_a', 'lado_b'):
        x = u + 2 if cara == 'lado_a' else u + w - 3
        p.put(x, v + 3, OJO); p.put(x, v + 2, GRIS_OS)
        for k in range(3):
            p.put(x + (k + 1) * (1 if cara == 'lado_a' else -1), v + 3 + (k > 1), GRIS_OS)


def morro(p, cara, r):
    arrugas(p, r, cara, GRIS_CL, GRIS_OS, None, densidad=0.4, semilla=r[1])
    u, v, w, h = r
    if cara == 'frente':
        for x in range(u, u + w):
            p.put(x, v + h - 1, NEGRO)     # boca ancha (rinoceronte blanco: labio cuadrado)
        p.put(u + 1, v + 1, NEGRO); p.put(u + w - 2, v + 1, NEGRO)


def cuerno(p, cara, r):
    u, v, w, h = r
    for y in range(v, v + h):
        for x in range(u, u + w):
            c = mezcla(CUERNO_CL, CUERNO_OS, (y - v) / max(1, h - 1)) if cara not in ('arriba', 'abajo') else CUERNO
            p.put(x, y, c if p.rng.random() > 0.15 else oscurecer(c, 0.1))
    if cara not in ('arriba', 'abajo'):
        for x in range(u, u + w):
            if p.rng.random() < 0.6:
                p.put(x, v + p.rng.randrange(h), CUERNO_OS)   # vetas


def oreja(p, cara, r):
    arrugas(p, r, cara, GRIS, GRIS_OS, None, densidad=0.3, semilla=2)
    u, v, w, h = r
    if cara == 'frente':
        for y in range(v + 1, v + h):
            p.put(u + w // 2, y, hx('3e3936'))
        for x in range(u, u + w):
            p.put(x, v, NEGRO)


def pata(p, cara, r):
    arrugas(p, r, cara, GRIS, GRIS_OS, GRIS_CL, densidad=0.7, semilla=r[0])
    u, v, w, h = r
    if cara == 'frente':
        for x in (u, u + w // 2, u + w - 1):
            p.put(x, v + h - 1, CUERNO_OS)
    if cara in ('lado_a', 'lado_b', 'frente', 'detras'):
        for x in range(u, u + w):
            p.put(x, v + 2, GRIS_OS)   # pliegue de la rodilla


def cola(p, cara, r):
    arrugas(p, r, cara, GRIS_OS, NEGRO, None, densidad=0.2, semilla=4)


OJOS = dict(modo='lado', iris='c8a050', desde=1)


SEMILLA = [0]
ESPECIE = ['blanco']
# especie, gris, sombra, luz
TIPOS = [('blanco', '8b867f', '5e5954', 'a8a39b'), ('negro', '675c53', '433b35', '837669'), ('indio', '76736f', '4a4845', '928f89')]


def nada(p, cara, r):
    """Caja invisible: en esa especie no existe (los tres comparten forma)."""


def solo(especies, pintar):
    def f(p, c, r):
        (pintar if ESPECIE[0] in especies else nada)(p, c, r)
    f.invisible = lambda: ESPECIE[0] not in especies
    return f


def modelo():
    global GRIS, GRIS_OS, GRIS_CL
    ESPECIE[0], g, o, c = TIPOS[SEMILLA[0] // 13]
    GRIS, GRIS_OS, GRIS_CL = hx(g), hx(o), hx(c)
    pliegues = [0.22, 0.45, 0.72] if ESPECIE[0] == 'indio' else [0.3, 0.72]
    cuerpo = P('body', (0, 10, 0), cajas=[
        C((-6.5, -7, -11), (13, 13, 22), piel(pliegues)),
        C((-6, -8.5, -10), (12, 2, 8), piel(), clave='joroba'),
        C((-6, -6.5, 10), (12, 11, 3), piel(), clave='grupa'),
    ], hijos=[
        P('tail', (0, -5, 13), (-20, 0, 0), cajas=[C((-0.5, 0, -0.5), (1, 6, 1), cola)], hijos=[
            P('tail_tip', (0, 6, 0), cajas=[C((-1, 0, -1), (2, 2, 1), lambda p, c, r: p.liso(r, c, NEGRO))]),
        ]),
    ])
    cabeza_p = P('head', (0, 8, -11), (25, 0, 0), cajas=[
        C((-3.5, -3, -9), (7, 7, 9), cabeza),
        C((-3, -1.5, -13), (6, 6, 4), morro),
        C((-1, 4, -13.6), (2, 2, 1), solo(('negro',), morro), clave='labio_gancho'),
        C((-4, -2.5, -1), (8, 8, 2), cabeza, clave='pliegue_cuello'),
        C((-3.8, 1, -8), (1, 3, 5), cabeza, clave='carrillo'),
        C((2.8, 1, -8), (1, 3, 5), cabeza, clave='carrillo'),
    ], hijos=[
        P('horn', (0, -1.5, -11.5), (-12, 0, 0), cajas=[
            C((-1.5, -4, -1.5), (3, 4, 3), cuerno, clave='cuerno_base'),
            C((-1, -7, -1), (2, 3, 2), cuerno, clave='cuerno_med'),
            C((-0.5, -9, -0.2), (1, 2, 1), solo(('blanco', 'negro'), cuerno), clave='cuerno_punta'),
        ]),
        P('horn2', (0, -3, -7.5), (-10, 0, 0), cajas=[
            C((-1, -3, -1), (2, 3, 2), solo(('blanco', 'negro'), cuerno), clave='cuerno2'),
            C((-0.5, -6, -0.5), (1, 3, 1), solo(('negro',), cuerno), clave='cuerno2_punta'),
        ]),
        P('right_ear', (-2.8, -3, -1), (-15, 0, -25), cajas=[C((-1, -3, -0.5), (2, 3, 1), oreja, clave='oreja')]),
        P('left_ear', (2.8, -3, -1), (-15, 0, 25), cajas=[C((-1, -3, -0.5), (2, 3, 1), oreja, clave='oreja')]),
    ])
    pierna = lambda n, x, z: P(n, (x, 16, z), cajas=[C((-2.5, 0, -2.5), (5, 8, 5), pata, clave='pata')])
    return P('root', hijos=[cuerpo, cabeza_p, pierna('right_front_leg', -4, -7), pierna('left_front_leg', 4, -7),
                            pierna('right_hind_leg', -4, 8), pierna('left_hind_leg', 4, 8)])
