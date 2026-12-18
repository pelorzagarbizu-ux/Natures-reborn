"""Tiburón blanco: torpedo gris pizarra por arriba y blanco por abajo con la línea de separación marcada,
gran aleta dorsal, aletas pectorales largas, hocico cónico, boca con filas de dientes triangulares,
ojos negros y aleta caudal en media luna."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar

GRIS = hx('6c7a86'); GRIS_OS = hx('4c5863'); GRIS_CL = hx('8996a1'); BLANCO = hx('eef0ee'); DIENTE = hx('f6f4ec')
ENCIA = hx('b05a5e'); OJO = hx('050608'); BRANQ = hx('3d4750'); PATRON = None

SEMILLA = [0]
# Aspectos: 0 blanco, 1 tigre (rayas verticales), 2 azul (esbelto y azulado), 3 ballena (manchas blancas, enorme y muy raro)
BASE = dict(GRIS=GRIS, GRIS_OS=GRIS_OS, GRIS_CL=GRIS_CL, BLANCO=BLANCO, BRANQ=BRANQ, PATRON=None)
TIPOS = [None,
         dict(GRIS='7a8068', GRIS_OS='4e5242', GRIS_CL='969c82', BLANCO='dcdccc', BRANQ='3e4234', PATRON='tigre'),
         dict(GRIS='3a5a88', GRIS_OS='28406a', GRIS_CL='5a7cae', BLANCO='e6eef4', BRANQ='22344e'),
         dict(GRIS='3e5a70', GRIS_OS='2a4052', GRIS_CL='5c7a90', BLANCO='dde6e4', BRANQ='22323e', PATRON='ballena')]


def tipo():
    g = globals()
    d = dict(BASE)
    t = TIPOS[SEMILLA[0] // 13]
    if t:
        d.update(t)
    for k, v in d.items():
        g[k] = hx(v) if isinstance(v, str) and k != 'PATRON' else v


def restaurar():
    globals().update(BASE)


def piel(linea=0.55):
    """Contrasombreado: gris arriba, blanco abajo con borde irregular."""
    def f(p, cara, r):
        u, v, w, h = r
        for x in range(u, u + w):
            corte = int(h * linea) + (1 if p.rng.random() < 0.3 else 0)
            for y in range(v, v + h):
                if cara == 'arriba':
                    c = GRIS_OS if p.rng.random() < 0.2 else GRIS
                elif cara == 'abajo':
                    c = BLANCO
                else:
                    c = (GRIS if p.rng.random() > 0.12 else GRIS_CL) if y - v < corte else BLANCO
                if c != BLANCO and cara != 'abajo':
                    if PATRON == 'tigre' and (x - u + (y - v) // 2) % 4 == 0 and p.rng.random() < 0.85:
                        c = GRIS_OS
                    elif PATRON == 'ballena' and (x * 2 + y) % 5 == 0 and p.rng.random() < 0.75:
                        c = BLANCO
                p.put(x, y, c)
    return f


def cabeza(p, cara, r):
    piel(0.6)(p, cara, r)
    u, v, w, h = r
    if cara in ('lado_a', 'lado_b'):
        x = u + w - 3 if cara == 'lado_a' else u + 2
        p.put(x, v + 2, OJO)
        for k in range(3):   # hendiduras branquiales
            xx = (u + 1 + k) if cara == 'lado_a' else (u + w - 2 - k)
            for y in range(v + 2, v + h - 1):
                if (k % 2) == 0:
                    p.put(xx, y, BRANQ)


def mandibula(p, cara, r):
    u, v, w, h = r
    if cara == 'arriba':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, ENCIA)
        for y in range(v, v + h):
            p.put(u, y, DIENTE); p.put(u + w - 1, y, DIENTE)
        for x in range(u, u + w):
            p.put(x, v, DIENTE)
    else:
        piel(0.0)(p, cara, r)
        if cara in ('lado_a', 'lado_b', 'frente'):
            for x in range(u, u + w):
                if (x - u) % 2 == 0:
                    p.put(x, v, DIENTE)


def aleta(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, GRIS if p.rng.random() > 0.15 else GRIS_OS)
    if cara in ('lado_a', 'lado_b', 'frente', 'detras'):
        for x in range(u, u + w):
            p.put(x, v, GRIS_OS)


def modelo():
    tipo()
    cuerpo = P('body', (0, 16, 0), cajas=[
        C((-4, -4, -8), (8, 8, 14), piel()),
        C((-4.5, -3, -6), (9, 6, 10), piel(), clave='lomo'),
        C((-3, 4, 2), (2, 1, 3), aleta, clave='pelvica'),
        C((1, 4, 2), (2, 1, 3), aleta, clave='pelvica'),
    ], hijos=[
        P('dorsal_fin', (0, -4, -2), (-30, 0, 0), cajas=[C((-0.5, -6, -1), (1, 6, 5), aleta)]),
        P('right_fin', (-4, 2, -4), (0, 20, 40), cajas=[C((-6, -0.5, -1), (6, 1, 4), aleta, clave='pectoral')]),
        P('left_fin', (4, 2, -4), (0, -20, -40), cajas=[C((0, -0.5, -1), (6, 1, 4), aleta, clave='pectoral')]),
        P('tail', (0, 0, 6), cajas=[C((-3, -3, 0), (6, 6, 8), piel())], hijos=[
            P('tail2', (0, 0, 8), cajas=[C((-1.5, -2, 0), (3, 4, 6), piel()), C((-0.5, -4, 1), (1, 2, 3), aleta, clave='dorsal2'), C((-0.5, 2, 1), (1, 2, 2), aleta, clave='anal')], hijos=[
                P('tail_fin', (0, 0, 6), cajas=[
                    C((-0.5, -9, -1), (1, 9, 4), aleta, clave='caudal_arriba'),
                    C((-0.5, 0, -1), (1, 6, 3), aleta, clave='caudal_abajo'),
                ]),
            ]),
        ]),
    ])
    cab = P('head', (0, 16, -8), cajas=[
        C((-3.5, -3.5, -7), (7, 6, 7), cabeza),
        C((-2.5, -2.5, -10), (5, 4, 3), piel(0.7), clave='hocico'),
    ], hijos=[P('jaw', (0, 2.5, -3), cajas=[C((-3, 0, -6), (6, 1, 6), mandibula)])])
    return P('root', hijos=[cuerpo, cab])
