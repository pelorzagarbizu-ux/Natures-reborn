"""Cobra: cuerpo esbelto con finas bandas claras, cabeza redondeada de ojos grandes con mandíbula, capucha ancha que se abre
al alzarse (con marca de anteojos en la india) y lengua bífida."""
from molde4 import TRANSP
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar

FLANCO = hx('5a5032'); CABEZA = hx('6a5e3a'); VIENTRE = hx('e8dca8'); OJO = hx('0a0a0a'); CAPUCHA = hx('e8d8a0'); BANDA = hx('c8b870')
LENGUA = hx('c02a3a'); BOCA = hx('c08070'); DIENTE = hx('f0ead0'); IRIS = hx('d8b040'); GAFAS = None; GARGANTA = None

SEMILLA = [0]
# Aspectos: 0 cobra real (oliva con bandas), 1 india de anteojos (pardo claro con marca en la capucha), 2 escupidora negra
# (negra con banda blanca en la garganta), 3 egipcia (dorada con banda oscura en el cuello)
BASE0 = dict(FLANCO=FLANCO, CABEZA=CABEZA, VIENTRE=VIENTRE, OJO=OJO, CAPUCHA=CAPUCHA, BANDA=BANDA, IRIS=IRIS, GAFAS=None, GARGANTA=None)
TIPOS = [None,
         dict(FLANCO='8a6a3a', CABEZA='967644', VIENTRE='f0e4b8', CAPUCHA='f0e0b0', BANDA='a8864a', GAFAS='2a1c0e', IRIS='c89830'),
         dict(FLANCO='1e1c1a', CABEZA='262422', VIENTRE='6a6458', CAPUCHA='8a8478', BANDA='2e2c2a', GARGANTA='e8e4d4', IRIS='b02a20'),
         dict(FLANCO='b8923a', CABEZA='8a6428', VIENTRE='f2e2a8', CAPUCHA='e8d49a', BANDA='d8b458', GARGANTA='4a3218', IRIS='d8a020')]
NS = 9


def tipo():
    g = globals()
    d = dict(BASE0)
    t = TIPOS[SEMILLA[0] // 13]
    if t:
        d.update(t)
    for k, v in d.items():
        g[k] = hx(v) if isinstance(v, str) else v


def restaurar():
    globals().update(BASE0)


def cuerpo(garganta=False):
    def f(p, cara, r):
        u, v, w, h = r
        if cara == 'abajo':
            for y in range(v, v + h):
                for x in range(u, u + w):
                    p.put(x, y, VIENTRE if (y - v) % 2 == 0 else oscurecer(VIENTRE, 0.12))
            return
        p.escamas(r, cara, FLANCO, oscurecer(FLANCO, 0.12), aclarar(FLANCO, 0.05))
        if cara in ('arriba', 'lado_a', 'lado_b'):   # fina banda clara por tramo
            for x in range(u, u + w):
                p.put(x, v, BANDA)
        if cara in ('lado_a', 'lado_b'):
            for x in range(u, u + w):
                p.put(x, v + h - 1, mezcla(FLANCO, VIENTRE, 0.5))
        if garganta and GARGANTA and cara in ('lado_a', 'lado_b', 'arriba'):
            for x in range(u, u + w):
                for y in range(v, v + h):
                    p.put(x, y, GARGANTA)
    return f


def cabeza_p(p, cara, r):
    u, v, w, h = r
    p.liso(r, cara, CABEZA)
    p.escamas(r, cara, CABEZA, oscurecer(CABEZA, 0.14), aclarar(CABEZA, 0.05))
    if cara == 'arriba':   # escudos grandes de la cabeza
        for x in range(u, u + w):
            for y in range(v, v + h):
                if (x - u) % 2 == 0 and (y - v) % 2 == 0:
                    p.put(x, y, oscurecer(CABEZA, 0.18))
    elif cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, mezcla(CABEZA, VIENTRE, 0.6))   # labios claros


def hocico(p, cara, r):
    cabeza_p(p, cara, r)
    u, v, w, h = r
    if cara == 'frente':
        p.put(u, v, oscurecer(CABEZA, 0.5)); p.put(u + w - 1, v, oscurecer(CABEZA, 0.5))


def ojo(p, cara, r):
    u, v, w, h = r
    p.liso(r, cara, oscurecer(CABEZA, 0.1))
    if cara in ('lado_a', 'lado_b', 'frente'):
        p.put(u + w // 2, v, IRIS)
        p.put(u + w // 2, v + (1 if h > 1 else 0), OJO)


def mandibula(p, cara, r):
    u, v, w, h = r
    if cara == 'arriba':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, BOCA)
    else:
        p.liso(r, cara, mezcla(VIENTRE, CABEZA, 0.3))
        if cara in ('lado_a', 'lado_b'):
            for x in range(u, u + w, 2):
                p.put(x, v, DIENTE)


def capucha(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            borde = abs(x - u - (w - 1) / 2) > (w / 2) * (0.55 + 0.45 * (y - v) / max(1, h - 1))
            if borde:
                p.put(x, y, TRANSP)
                continue
            if cara == 'detras':
                col = FLANCO if (y - v) % 3 else BANDA
                if GAFAS:   # marca de anteojos: dos ojos unidos por un arco
                    cx = u + (w - 1) / 2
                    if (abs(x - (cx - 2)) < 1.2 and abs(y - (v + 2)) < 1.2) or (abs(x - (cx + 2)) < 1.2 and abs(y - (v + 2)) < 1.2):
                        col = GAFAS
                    elif y == v + 4 and abs(x - cx) < 2.6:
                        col = GAFAS
                    elif y == v + 3 and abs(abs(x - cx) - 2) < 1.1:
                        col = GAFAS
                p.put(x, y, col)
            else:
                p.put(x, y, GARGANTA if (GARGANTA and y - v > h // 2) else CAPUCHA)


def modelo():
    tipo()
    cola = None
    for i in reversed(range(NS)):
        g = 4 if i < NS - 3 else max(1, 4 - (i - (NS - 4)))
        nodo = P('seg%d' % i, (0, 0, 5 if i else 0), cajas=[C((-g / 2, -g, 0), (g, g, 5), cuerpo(i < 2), clave='seg%d_%d' % (g, 1 if i < 2 else 0))],
                 hijos=[cola] if cola else [])
        cola = nodo
    cabeza = P('head', (0, 0, 0.5), cajas=[
        C((-2.5, -3.5, -3), (5, 3, 3), cabeza_p, clave='nuca'),
        C((-2, -3, -6), (4, 2, 3), cabeza_p, clave='sien'),
        C((-1.5, -2, -8), (3, 2, 2), hocico, clave='hocico'),
        C((-3, -3, -5), (1, 2, 2), ojo, clave='ojo'), C((2, -3, -5), (1, 2, 2), ojo, clave='ojo'),
    ], hijos=[
        P('hood', (0, -0.5, -0.5), cajas=[C((-5, -8, 0), (10, 8, 0), capucha)]),
        P('jaw', (0, 0, -1), cajas=[C((-1.5, -1, -7), (3, 1, 7), mandibula)]),
        P('tongue', (0, -0.8, -8), cajas=[C((-0.5, 0, -2), (1, 0, 2), color(LENGUA)), C((-1, 0, -4), (1, 0, 2), color(LENGUA)), C((0, 0, -4), (1, 0, 2), color(LENGUA))]),
    ])
    return P('root', hijos=[P('body', (0, 24, 0), hijos=[cabeza, cola])])
