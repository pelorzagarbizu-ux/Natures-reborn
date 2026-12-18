"""Flamenco: patas larguísimas, cuello en S, pico curvado con punta negra y plumaje rosa. Cuatro especies: común (rosa
pálido), del Caribe (rojo anaranjado), chileno (rosa grisáceo con patas grises y rodillas rosas) y enano (carmín
intenso con el pico rojo oscuro)."""
from modelo import C, P
from comun import *
from pintura import aclarar, oscurecer, mezcla

ROSA = hx('f28aa0'); ROSA_CL = hx('f9b4c2'); ROSA_OS = hx('d8607d'); ALA_N = hx('1e1a1c')
PATA = hx('e2768a'); PICO = hx('f4d6cf'); PUNTA = hx('1a1414'); OJO = hx('f2c23a'); RODILLA = None
SEMILLA = [0]
BASE = dict(ROSA=ROSA, ROSA_CL=ROSA_CL, ROSA_OS=ROSA_OS, PATA=PATA, PICO=PICO, RODILLA=None)
TIPOS = [None,
         dict(ROSA='f0603a', ROSA_CL='f88e5e', ROSA_OS='c8402a', PATA='e8704e', PICO='f8cab4'),
         dict(ROSA='e8a8b6', ROSA_CL='f4ccd2', ROSA_OS='c47a8e', PATA='b4aeb0', PICO='f0e4e0', RODILLA='e07890'),
         dict(ROSA='d8508c', ROSA_CL='ec7eaa', ROSA_OS='a02e66', PATA='c04474', PICO='8e2c3c')]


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


def pl(a=None, b=None, c=None):
    def f(p, cara, r):
        p.plumas(r, cara, a or ROSA, b or ROSA_OS, c or ROSA_CL)
    return f


def pecho(p, cara, r):
    p.plumas(r, cara, ROSA, ROSA_OS, ROSA_CL)
    u, v, w, h = r
    if cara == 'frente':
        for x in range(u, u + w):
            for y in range(v + h // 2, v + h):
                if p.rng.random() < 0.5:
                    p.put(x, y, ROSA_CL)       # pecho más claro y esponjado


def cobertoras(p, cara, r):
    """Cobertoras del ala: plumas rosas en hileras, con los bordes más oscuros."""
    u, v, w, h = r
    p.plumas(r, cara, ROSA, ROSA_OS, ROSA_CL)
    if cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):
            for y in range(v, v + h):
                if (y - v) % 2 == 1 and p.rng.random() < 0.5:
                    p.put(x, y, ROSA_OS)


def remeras(p, cara, r):
    """Plumas de vuelo negras, con un toque azulado."""
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            c = ALA_N if (x - u) % 2 == 0 else mezcla(ALA_N, hx('3a3a4a'), 0.5)
            if p.rng.random() < 0.1:
                c = hx('3a3a4a')
            p.put(x, y, c)


def terciarias(p, cara, r):
    """Plumas largas que cuelgan sobre el costado: rosa fuerte con la punta clara."""
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            c = ROSA_OS if (x - u) % 2 == 0 else ROSA
            if y == v + h - 1:
                c = ROSA_CL
            p.put(x, y, c)


def cuello_p(p, cara, r):
    p.plumas(r, cara, ROSA_CL, ROSA, aclarar(ROSA_CL, 0.1))
    u, v, w, h = r
    if cara in ('lado_a', 'lado_b'):
        for y in range(v, v + h):
            if p.rng.random() < 0.3:
                p.put(u + (0 if cara == 'lado_a' else w - 1), y, ROSA)


def cabeza_p(p, cara, r):
    p.plumas(r, cara, ROSA_CL, ROSA_CL)


def pico_base(p, cara, r):
    """Raíz del pico: rosa claro, con la piel de la cara más viva."""
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            c = PICO if y < v + h - 1 else mezcla(PICO, ROSA, 0.4)
            if cara in ('lado_a', 'lado_b') and x in (u, u + w - 1):
                c = mezcla(PICO, ROSA, 0.4)
            p.put(x, y, c)


def punta_pico(p, cara, r):
    """Punta del pico, negra: el pico se dobla hacia abajo como una cuchara."""
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            ancho = w if cara in ('lado_a', 'lado_b') else h
            i = (x - u) if cara == 'lado_b' else (u + w - 1 - x)
            c = PICO if (cara in ('lado_a', 'lado_b') and i < 1) else PUNTA
            p.put(x, y, c)


def muslo(p, cara, r):
    p.plumas(r, cara, ROSA, ROSA_OS, ROSA_CL)


def pata_p(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            c = PATA
            if RODILLA and y - v < 2:
                c = RODILLA                              # el chileno tiene las "rodillas" rosas
            elif y - v == 2 and p.rng.random() < 0.3:
                c = oscurecer(PATA, 0.15)
            p.put(x, y, c)


def dedo(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, oscurecer(PATA, 0.12) if (x + y) % 3 else PATA)


def uña(p, cara, r):
    p.liso(r, cara, oscurecer(PATA, 0.45))


def rabadilla(p, cara, r):
    p.plumas(r, cara, ROSA_CL, ROSA)


OJOS = dict(modo='lado', iris='f0d040', desde=1, brillo=False)


def modelo():
    tipo()
    cuerpo = P('body', (0, 7, 0), (-10, 0, 0), cajas=[
        C((-3.5, -3.5, -4.5), (7, 7, 4), pecho),
        C((-3, -3.5, -0.5), (6, 6, 5), pl()),
        C((-2.5, -2.5, 4.5), (5, 4, 4), rabadilla),
        C((-2, 0.5, 8.5), (4, 2, 2), rabadilla),
    ], hijos=[
        P('right_wing', (-3, -2, -3), cajas=[C((-1, 0, 0), (1, 4, 6), cobertoras, clave='ala'), C((-1, 0.5, 6), (1, 3, 4), remeras, clave='remeras'),
                                            C((-1.5, 1.5, 0.5), (1, 3, 8), terciarias, clave='terciarias')]),
        P('left_wing', (3, -2, -3), cajas=[C((0, 0, 0), (1, 4, 6), cobertoras, clave='ala'), C((0, 0.5, 6), (1, 3, 4), remeras, clave='remeras'),
                                          C((0.5, 1.5, 0.5), (1, 3, 8), terciarias, clave='terciarias')]),
        P('neck', (0, -2, -4), (-15, 0, 0), cajas=[C((-1, -7, -1), (2, 7, 2), cuello_p), C((-1.5, -2, -1.5), (3, 2, 3), cuello_p)], hijos=[
            P('neck_upper', (0, -7, 0), (40, 0, 0), cajas=[C((-1, -6, -1), (2, 6, 2), cuello_p)], hijos=[
                P('head', (0, -6, 0), (-25, 0, 0), cajas=[
                    C((-1.5, -2.5, -2.5), (3, 3, 4), cabeza_p, detalle=ojos_lado(OJO, desde_frente=1, fila=1)),
                ], hijos=[
                    P('beak', (0, -1, -2.5), (25, 0, 0), cajas=[C((-1, -0.5, -3), (2, 2, 3), pico_base)], hijos=[
                        P('beak_tip', (0, 0, -3), (30, 0, 0), cajas=[C((-1, -0.5, -2.5), (2, 2, 3), punta_pico, clave='punta_pico')]),
                    ]),
                ]),
            ]),
        ]),
    ])
    pata = lambda n, x: P(n, (x, 10, 1), cajas=[
        C((-1, 0, -1), (2, 4, 2), muslo, clave='muslo'),
        C((-0.5, 3, -0.5), (1, 10, 1), pata_p, clave='pata'),
        C((-1.5, 13, -3.5), (1, 1, 4), dedo, clave='pie'), C((-0.5, 13, -4.5), (1, 1, 5), dedo, clave='pie'), C((0.5, 13, -3.5), (1, 1, 4), dedo, clave='pie'),
        C((-0.5, 13, 0.5), (1, 1, 1), dedo, clave='pie'),
    ])
    return P('root', hijos=[cuerpo, pata('right_leg', -1.5), pata('left_leg', 1.5)])
