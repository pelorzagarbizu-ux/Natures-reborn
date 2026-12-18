"""Serpiente de cascabel: cuerpo en nueve tramos con rombos de borde claro, manchas laterales, cabeza triangular con mandíbula,
fosetas y cejas, lengua bífida y cola anillada con cascabel."""
from modelo import C, P
from comun import *
from pintura import mezcla

BASE = hx('b39a6a'); ROMBO = hx('5a4026'); ROMBO_CL = hx('d8c49a'); VIENTRE = hx('e0d4b0'); OJO = hx('d8a020'); LENGUA = hx('b02a3a')
CASC = hx('c8b48a'); CASC_OS = hx('8a7652'); ANILLO_A = hx('1c1812'); ANILLO_B = hx('e8e0c8'); BOCA = hx('c08070'); DIENTE = hx('f0ead0')

SEMILLA = [0]
# Aspectos: 0 cascabel de diamante occidental, 1 cascabel de los bosques (dorada con bandas negras), 2 cornuda del desierto
# (arena clara y pequeña), 3 cascabel de diamante rojo (rojiza, rara)
BASE0 = dict(BASE=BASE, ROMBO=ROMBO, ROMBO_CL=ROMBO_CL, VIENTRE=VIENTRE, OJO=OJO, ANILLO_A=ANILLO_A, ANILLO_B=ANILLO_B, CASC=CASC, CASC_OS=CASC_OS)
TIPOS = [None,
         dict(BASE='c4a450', ROMBO='241e12', ROMBO_CL='7a6a30', VIENTRE='ece0b0', OJO='c8a020', ANILLO_A='14110a', ANILLO_B='241e12', CASC='3a3220', CASC_OS='1c1810'),
         dict(BASE='dccaa0', ROMBO='9a7a4a', ROMBO_CL='f0e6c8', VIENTRE='f6efd8', OJO='d8b040', ANILLO_A='8a6a3a', ANILLO_B='ecdfc0', CASC='e6d8b0', CASC_OS='b8a276'),
         dict(BASE='a85a38', ROMBO='5e2a1a', ROMBO_CL='e6c298', VIENTRE='ecd2b0', OJO='d89020', ANILLO_A='2a1a14', ANILLO_B='ecd8c0')]
ANILLOS = 3  # tramos del final con anillos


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


def escamas(p, cara, r):
    u, v, w, h = r
    if cara == 'abajo':
        p.liso(r, cara, VIENTRE)
        for x in range(u, u + w):
            p.put(x, v + h - 1, mezcla(VIENTRE, BASE, 0.3))   # escamas ventrales
        return
    p.escamas(r, cara, BASE, oscurecer(BASE, 0.12))
    if cara == 'arriba':
        # un rombo oscuro con borde claro por tramo: encadenados forman la hilera de diamantes
        cx = u + w // 2
        for y in range(v, v + h):
            k = abs(y - (v + h // 2))
            for x in range(u, u + w):
                d = abs(x - cx + (0.5 if w % 2 == 0 else 0))
                if d + k < (w / 2):
                    p.put(x, y, ROMBO)
                elif d + k < (w / 2) + 1:
                    p.put(x, y, ROMBO_CL)
    elif cara in ('lado_a', 'lado_b'):
        p.put(u + w // 2, v + 1, ROMBO)                       # mancha lateral
        for x in range(u, u + w):
            p.put(x, v + h - 1, mezcla(BASE, VIENTRE, 0.6))


def anillo(color):
    def f(p, cara, r):
        u, v, w, h = r
        p.liso(r, cara, color if cara != 'abajo' else VIENTRE)
        if cara in ('arriba', 'lado_a', 'lado_b'):
            for x in range(u, u + w):
                p.put(x, v, mezcla(color, BASE, 0.4))
    return f


def cascabel(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, CASC if (y - v) % 2 == 0 else CASC_OS)


def cabeza_p(p, cara, r):
    escamas(p, cara, r)
    u, v, w, h = r
    if cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, mezcla(BASE, DIENTE, 0.35))   # labio claro
    if cara == 'arriba':
        for x in range(u, u + w):
            p.put(x, v, ROMBO)                                  # mancha de la nuca


def hocico(p, cara, r):
    p.escamas(r, cara, BASE, oscurecer(BASE, 0.12))
    u, v, w, h = r
    if cara in ('lado_a', 'lado_b'):
        p.put(u + w // 2, v, oscurecer(BASE, 0.5))              # foseta térmica
        p.put(u, v + h - 1, DIENTE)
    elif cara == 'frente':
        p.put(u, v, oscurecer(BASE, 0.5)); p.put(u + w - 1, v, oscurecer(BASE, 0.5))


def mandibula(p, cara, r):
    u, v, w, h = r
    if cara == 'arriba':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, BOCA)
    else:
        p.liso(r, cara, mezcla(VIENTRE, BASE, 0.25))
        if cara in ('lado_a', 'lado_b'):
            for x in range(u, u + w, 2):
                p.put(x, v, DIENTE)


def ceja(p, cara, r):
    p.liso(r, cara, oscurecer(BASE, 0.3))


OJOS = dict(modo='lado', iris='f0c020', desde=1, fila=0)
NS = 9


def modelo():
    tipo()
    anchos = [3, 4, 4, 4, 4, 3, 3, 2, 2]
    hijo = P('rattle', (0, 0, 3), cajas=[C((-0.5, -0.5, 0), (1, 1, 1), cascabel), C((-0.5, -0.5, 1), (1, 1, 1), cascabel), C((-0.5, -0.5, 2), (1, 1, 1), cascabel)])
    for i in reversed(range(NS)):
        w = anchos[i]
        if i >= NS - ANILLOS:
            col = ANILLO_A if (NS - 1 - i) % 2 == 0 else ANILLO_B
            cajas = [C((-w / 2, -1.5, 0), (w, 3, 3), anillo(col), clave='anillo%d_%d' % (w, i)), C((-w / 2 + 0.5, -2, 0.5), (max(1, w - 1), 1, 2), anillo(col), clave='lomoa%d_%d' % (w, i))]
        else:
            cajas = [C((-w / 2, -1.5, 0), (w, 3, 3), escamas, clave='seg%d' % w), C((-w / 2 + 0.5, -2, 0), (max(1, w - 1), 1, 3), escamas, clave='lomo%d' % w)]
        hijo = P('seg%d' % i, (0, 0, 3 if i > 0 else 0), cajas=cajas, hijos=[hijo])
    cuerpo = P('body', (0, 23, -4), cajas=[], hijos=[hijo])
    cabeza = P('head', (0, 22.8, -4), cajas=[
        C((-3, -1.5, -1), (6, 3, 3), cabeza_p, clave='nuca'),
        C((-2, -1.5, -4), (4, 3, 3), cabeza_p, detalle=ojos_lado(OJO, desde_frente=1, fila=0, alto=2, brillo=hx('fff2b0'))),
        C((-1.5, -1, -6), (3, 2, 2), hocico, clave='hocico'),
        C((-2.5, -2.4, -3.6), (1, 1, 2), ceja, clave='ceja'), C((1.5, -2.4, -3.6), (1, 1, 2), ceja, clave='ceja'),
    ], hijos=[
        P('jaw', (0, 1.5, -1), cajas=[C((-1.5, 0, -5), (3, 1, 5), mandibula)]),
        P('tongue', (0, 0.5, -6), cajas=[C((-0.5, 0, -2), (1, 0, 2), color(LENGUA)), C((-1, 0, -4), (1, 0, 2), color(LENGUA)), C((0, 0, -4), (1, 0, 2), color(LENGUA))]),
    ])
    return P('root', hijos=[cuerpo, cabeza])
