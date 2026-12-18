"""Pingüinos: emperador (alto, pecho amarillo dorado, manchas naranjas en las mejillas), rey (más pequeño, pecho y
mejillas naranja fuerte), de Adelia (negro y blanco, anillo blanco en el ojo) y papúa (parche blanco sobre el ojo,
pico y patas naranjas). Se deslizan sobre la tripa."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar
from pinceles2 import plumon

NEGRO = hx('1b1e26'); NEGRO_CL = hx('2c313d'); BLANCO = hx('f3f1ea'); AMARILLO = hx('f2d98a'); NARANJA = hx('f0a43a')
GRIS = hx('6d7380'); PICO_N = hx('121318'); PICO_R = hx('e8936a'); PATA = hx('2a2a2e'); OJO = hx('050506')
ANILLO = None; PARCHE = None; MEJILLA_ALTA = False
SEMILLA = [0]
BASE = dict(NEGRO=NEGRO, NEGRO_CL=NEGRO_CL, AMARILLO=AMARILLO, NARANJA=NARANJA, GRIS=GRIS, PICO_R=PICO_R, PATA=PATA, ANILLO=None, PARCHE=None, MEJILLA_ALTA=False)
TIPOS = [None,
         dict(AMARILLO='f2a83a', NARANJA='f27a1e', PICO_R='ee6a2a', PATA='34343a', MEJILLA_ALTA=True),
         dict(NEGRO='121216', NEGRO_CL='242430', AMARILLO='f4f2ec', NARANJA='121216', PICO_R='d8605a', PATA='9a6060', ANILLO='f6f4ee'),
         dict(NEGRO='252c3c', NEGRO_CL='3a4458', GRIS='7a8496', AMARILLO='f4f2ec', NARANJA='252c3c', PICO_R='f08a2a', PATA='f09a40', PARCHE='f6f4ee')]


def tipo():
    g = globals()
    d = dict(BASE)
    t = TIPOS[SEMILLA[0] // 13]
    if t:
        d.update(t)
    for k, v in d.items():
        g[k] = hx(v) if isinstance(v, str) else v


def restaurar():
    globals().update(BASE)


def cuerpo_f(a, b):
    """Parte del cuerpo; a..b es la franja de altura del cuerpo entero (0 arriba, 1 abajo) para que el degradado del pecho case."""
    def f(p, cara, r):
        u, v, w, h = r
        if cara == 'frente':
            for y in range(v, v + h):
                t = a + (b - a) * (y - v) / max(1, h - 1)
                c = mezcla(AMARILLO, BLANCO, min(1, t * 2.4))
                for x in range(u, u + w):
                    p.put(x, y, c if p.rng.random() > 0.08 else mezcla(c, GRIS, 0.2))
            for y in range(v, v + h):   # borde oscuro de la espalda que rodea el vientre
                p.put(u, y, NEGRO); p.put(u + w - 1, y, NEGRO)
        elif cara == 'abajo':
            p.liso(r, cara, BLANCO)
        else:
            plumon(p, r, cara, NEGRO, mezcla(NEGRO, hx('000000'), 0.4), GRIS if cara == 'detras' else NEGRO_CL)
            if cara in ('lado_a', 'lado_b'):
                col = (u + w - 1) if cara == 'lado_a' else u
                for y in range(v + (2 if a < 0.1 else 0), v + h):
                    p.put(col, y, BLANCO)
                    if w > 5 and a > 0.3:
                        p.put(col - 1 if cara == 'lado_a' else col + 1, y, BLANCO if p.rng.random() > 0.5 else NEGRO)
    return f


def cabeza_p(p, cara, r):
    plumon(p, r, cara, NEGRO, mezcla(NEGRO, hx('000000'), 0.4), NEGRO_CL)
    u, v, w, h = r
    if cara in ('lado_a', 'lado_b'):
        x = u + w - 2 if cara == 'lado_a' else u + 1
        d = 1 if cara == 'lado_a' else -1
        interior = range(u, u + 2) if cara == 'lado_a' else range(u + w - 2, u + w)
        if NARANJA != NEGRO:   # mancha de la oreja (emperador y rey); en el rey, más alta y viva
            for xx in interior:
                for y in range(v + (1 if MEJILLA_ALTA else 2), v + h):
                    p.put(xx, y, NARANJA if y < v + h - 1 else AMARILLO)
        if ANILLO:
            for xx, yy in ((x, v + 1), (x + d, v + 2), (x - d, v + 2), (x, v + 3), (x + d, v + 1), (x - d, v + 1), (x + d, v + 3), (x - d, v + 3)):
                if u <= xx < u + w:
                    p.put(xx, yy, ANILLO)
        if PARCHE:
            for xx in (x - d, x, x + d):
                for yy in (v + 1,):
                    if u <= xx < u + w:
                        p.put(xx, yy, PARCHE)
            p.put(x - d, v + 2, PARCHE)
        p.put(x, v + 2, OJO)
    elif cara == 'frente':
        for x in range(u + 1, u + w - 1):
            p.put(x, v + h - 1, AMARILLO)
        if PARCHE:
            for x in range(u + 1, u + w - 1):
                p.put(x, v + 1, PARCHE)


def pico(p, cara, r):
    u, v, w, h = r
    p.liso(r, cara, PICO_N)
    if cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, PICO_R if (x - u) < w - 1 or cara == 'lado_b' else PICO_N)
    elif cara == 'abajo':
        p.liso(r, cara, PICO_R)


def aleta(p, cara, r):
    plumon(p, r, cara, NEGRO, mezcla(NEGRO, hx('000000'), 0.4), NEGRO_CL)
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            if y == v + h - 1 and cara != 'arriba':
                p.put(x, y, BLANCO)                  # borde blanco de la punta
    if cara in ('frente', 'lado_b'):
        for y in range(v + 2, v + h - 1):
            p.put(u + w - 1 if cara == 'lado_b' else u, y, BLANCO)   # borde delantero claro


def pata(p, cara, r):
    p.liso(r, cara, PATA)


def pie_p(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            c = PATA if (x - u) % 2 == 0 or cara != 'arriba' else oscurecer(PATA, 0.2)
            p.put(x, y, c)


def garra(p, cara, r):
    p.liso(r, cara, oscurecer(PATA, 0.5))


def modelo():
    tipo()
    cuerpo = P('body', (0, 22, 0), cajas=[
        C((-3.5, -13, -3), (7, 5, 6), cuerpo_f(0.0, 0.38)),                 # pecho
        C((-4, -8, -3.5), (8, 6, 7), cuerpo_f(0.38, 0.84), clave='barriga'),    # barriga redondeada
        C((-3, -2, -3), (6, 2, 6), cuerpo_f(0.84, 1.0), clave='base'),
        C((-3, -14, -2.6), (6, 2, 5), cuerpo_f(0.0, 0.1), clave='cuello'),
    ], hijos=[
        P('head', (0, -13, -0.5), cajas=[C((-2.5, -5, -2.5), (5, 5, 5), cabeza_p)], hijos=[
            P('beak', (0, -2.5, -2.5), (10, 0, 0), cajas=[C((-0.5, -0.5, -3), (1, 1, 3), pico), C((-0.5, 0.3, -2.6), (1, 1, 2), pico, clave='mandibula')]),
        ]),
        P('right_wing', (-3.5, -11, 0), (0, 0, 8), cajas=[C((-1, 0, -1.5), (1, 9, 3), aleta, clave='aleta')]),
        P('left_wing', (3.5, -11, 0), (0, 0, -8), cajas=[C((0, 0, -1.5), (1, 9, 3), aleta, clave='aleta')]),
        P('tail', (0, -2, 3.2), (55, 0, 0), cajas=[C((-1.5, 0, 0), (3, 1, 3), lambda p, c, r: p.liso(r, c, NEGRO))]),
    ])
    pie = lambda n, x: P(n, (x, 22, -1), cajas=[
        C((-1, 0, -1), (2, 1, 2), pata, clave='tobillo'),
        C((-1.5, 1, -2.5), (1, 1, 4), pie_p, clave='pie'), C((-0.5, 1, -3), (1, 1, 4), pie_p, clave='pie'), C((0.5, 1, -2.5), (1, 1, 4), pie_p, clave='pie'),
        C((-1.5, 1, -3), (1, 1, 1), garra, clave='garra'), C((-0.5, 1, -3.5), (1, 1, 1), garra, clave='garra'), C((0.5, 1, -3), (1, 1, 1), garra, clave='garra'),
    ])
    return P('root', hijos=[cuerpo, pie('right_leg', -1.5), pie('left_leg', 1.5)])
