"""Bisonte (v2, más grande): cabeza enorme y baja con flequillo lanudo, joroba gigante, lana espesa en cabeza,
hombros y patas delanteras ("zahones"), barba larga, cuartos traseros de pelo corto y claro, cuernos cortos curvos."""
from modelo import C, P
from comun import *
from pintura import pelaje, mezcla, oscurecer, aclarar

LANA = hx('3f2618'); LANA_CL = hx('5a3a26'); LANA_OS = hx('25150c'); RIZO = hx('6e4a30')
CORTO = hx('694329'); CORTO_CL = hx('7c5234'); CORTO_OS = hx('4c2f1c')
CUERNO = hx('231d1a'); CUERNO_CL = hx('4e4640'); OJO = hx('0a0604'); OJO_B = hx('5a4a40'); HOCICO = hx('2a201c')
NARIZ = hx('151010'); PEZUNA = hx('1c1612')


def lana(oscura=False):
    """Lana rizada: fondo oscuro con rizos claros en grupos y mechones colgando en el borde inferior."""
    def f(p, cara, r):
        base = LANA_OS if oscura else LANA
        pelaje(p, r, cara, base, LANA_CL if cara != 'abajo' else base, mechon=0.12, densidad=0.35)
        u, v, w, h = r
        for _ in range((w * h) // 6):
            x, y = u + p.rng.randrange(w), v + p.rng.randrange(h)
            p.put(x, y, RIZO if p.rng.random() < 0.6 else LANA_CL)
            if x + 1 < u + w:
                p.put(x + 1, y, LANA_CL)
        if cara in ('frente', 'detras', 'lado_a', 'lado_b'):
            for x in range(u, u + w):
                if p.rng.random() < 0.5:
                    p.put(x, v + h - 1, LANA_OS)
    return f


def corto(p, cara, r):
    pelaje(p, r, cara, CORTO_OS if cara == 'arriba' else CORTO, CORTO_CL, mechon=0.08, densidad=0.25)


def pata_t(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, CORTO_OS, LANA, mechon=0.08)
    for x in range(u, u + w):
        for y in range(v + h - 2, v + h):
            p.put(x, y, PEZUNA)


def pata_d(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, LANA_OS, LANA_OS, mechon=0.08)
    for x in range(u, u + w):
        for y in range(v + h - 2, v + h):
            p.put(x, y, PEZUNA)
    if cara == 'frente':
        p.put(u + w // 2, v + h - 2, hx('3a302a'))


def cara_pinta(p, cara, r):
    u, v, w, h = r
    lana(True)(p, cara, r)
    if cara in ('lado_a', 'lado_b'):
        x = u + w - 2 if cara == 'lado_a' else u + 1
        p.put(x, v + 3, OJO); p.put(x + (1 if cara == 'lado_b' else -1), v + 3, OJO_B)


def hocico(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, HOCICO, HOCICO, mechon=0.06)
    if cara == 'frente':
        p.put(u + 1, v + 1, NARIZ); p.put(u + w - 2, v + 1, NARIZ)
        for x in range(u, u + w):
            p.put(x, v + h - 1, hx('3a2e28'))


def cuerno(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, CUERNO_CL if y == v else CUERNO)


def modelo():
    cuerpo = P('body', (0, 7, 0), cajas=[
        C((-7.5, -8, -12), (15, 15, 12), lana()),                    # pecho y hombros lanudos
        C((-6.5, -11.5, -11), (13, 5, 9), lana()),                   # joroba
        C((-5, -13, -9.5), (10, 2, 6), lana(True)),                  # cresta de la joroba
        C((-6, -6, 0), (12, 12, 13), corto),                          # cuartos traseros
        C((-6.4, -7, -0.5), (13, 13, 3), lana()),                    # transición de la lana al pelo corto
        C((-5, 6, -11), (10, 2, 8), lana(True)),                     # flecos bajo el pecho
    ], hijos=[
        P('tail', (0, -4.5, 13), (12, 0, 0), cajas=[
            C((-0.5, 0, -0.5), (1, 10, 1), lambda p, c, r: pelaje(p, r, c, CORTO_OS, LANA)),
            C((-1.5, 9, -1.5), (3, 4, 3), lana(True)),
        ]),
    ])
    cabeza = P('head', (0, 9, -12), (18, 0, 0), cajas=[
        C((-5, -5, -7), (10, 10, 7), cara_pinta),                     # cabeza enorme
        C((-5.5, -7, -6.5), (11, 4, 6), lana()),                      # flequillo lanudo
        C((-3.5, 1, -9.5), (7, 4, 3), hocico),
        C((-3.5, 5, -7), (7, 5, 5), plano_recortado(LANA_OS, None, 0.9, desde_abajo=False)),   # barba
        C((-2.5, 5, -6.5), (5, 3, 4), lana(True)),                    # mentón
    ], hijos=[
        P('right_horn', (-5, -3, -4), cajas=[C((-2, -0.5, -0.5), (2, 2, 2), cuerno, clave='cb'), C((-2.5, -3, -0.5), (1, 3, 1), cuerno, clave='cp')]),
        P('left_horn', (5, -3, -4), cajas=[C((0, -0.5, -0.5), (2, 2, 2), cuerno, clave='cb'), C((1.5, -3, -0.5), (1, 3, 1), cuerno, clave='cp')]),
    ])
    pd = lambda n, x, z: P(n, (x, 13, z), cajas=[
        C((-3, -1, -3), (6, 7, 6), lana(), clave='zahon'),            # "zahones" de lana
        C((-2, 5, -2), (4, 6, 4), pata_d, clave='pata_d'),
    ])
    pt = lambda n, x, z: P(n, (x, 12, z), cajas=[
        C((-2.5, 0, -3), (5, 5, 6), corto, clave='muslo'),
        C((-1.8, 4.5, -1.8), (4, 7.5, 4), pata_t, clave='pata_t'),
    ])
    return P('root', hijos=[
        cuerpo, cabeza,
        pd('right_front_leg', -4.5, -7), pd('left_front_leg', 4.5, -7),
        pt('right_hind_leg', -3.8, 9), pt('left_hind_leg', 3.8, 9),
    ])
