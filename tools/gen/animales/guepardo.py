"""Guepardo: esbelto y de patas largas, color dorado con lunares negros macizos, vientre blanco,
'lágrimas' negras del ojo a la boca, cabeza pequeña, cola larga con anillos negros al final y punta blanca."""
from modelo import C, P
from comun import *
from pintura import pelaje, mezcla, oscurecer, aclarar
from pinceles2 import lunares, anillos

ORO = hx('d9a856'); ORO_CL = hx('e8c27c'); ORO_OS = hx('b98838'); BLANCO = hx('f1ead9'); NEGRO = hx('17120e')
OJO = hx('b8862a'); NARIZ = hx('3a2620')
SEMILLA = [0]
# Aspectos: 0 común, 1 rey (rayas en el lomo, rarísimo), 2 sahariano (pálido, manchas tenues), 3 fresa (rojizo)
TIPOS = [None,
         dict(ORO='d0a050', ORO_OS='a87a30', NEGRO='100c08'),
         dict(ORO='e8cfa0', ORO_CL='f2e0bc', ORO_OS='c8aa78', BLANCO='f6f0e2', NEGRO='6a5848'),
         dict(ORO='e3b57a', ORO_CL='efcb9a', ORO_OS='c08a50', BLANCO='f6ece0', NEGRO='8a3c20')]
BASE = {k: globals()[k] for k in ('ORO', 'ORO_CL', 'ORO_OS', 'BLANCO', 'NEGRO')}


def tipo():
    g = globals()
    t = TIPOS[SEMILLA[0] // 13]
    for k, v in BASE.items():
        g[k] = hx(t[k]) if t and k in t else v


def rayas_rey(p, cara, r):
    """Guepardo rey: tres rayas negras a lo largo del lomo."""
    if SEMILLA[0] // 13 != 1 or cara != 'arriba':
        return
    u, v, w, h = r
    for x in (u + 1, u + w // 2, u + w - 2):
        for y in range(v, v + h):
            if (y - v) % 5 != 4:
                p.put(x, y, NEGRO)


def piel(dens=3, vientre=True):
    def f(p, cara, r):
        pelaje(p, r, cara, ORO if cara != 'abajo' else BLANCO, mezcla(ORO, BLANCO, 0.75) if vientre else ORO_CL,
               mechon=0.07, densidad=0.15)
        lunares(p, r, cara, NEGRO, paso=dens, prob=0.8 if SEMILLA[0] // 13 != 1 else 0.45,
                semilla=r[0] * 3 + r[1])
        rayas_rey(p, cara, r)
    return f


def cara_g(p, cara, r):
    pelaje(p, r, cara, ORO, ORO_CL, mechon=0.05)
    u, v, w, h = r
    if cara == 'frente':
        for x0, dx in ((u + 1, 0), (u + w - 2, 0)):
            p.put(x0, v + 2, OJO)
            p.put(x0, v + 1, BLANCO)              # párpado claro
            for k in range(1, h - 2):            # lágrima negra hasta la boca
                p.put(x0, v + 2 + k, NEGRO)
        p.put(u + w // 2, v, NEGRO)
        p.put(u + w // 2 - 1, v + 1, NEGRO)
    elif cara == 'arriba':
        lunares(p, r, cara, NEGRO, paso=2, prob=0.6, semilla=5)


def hocico(p, cara, r):
    pelaje(p, r, cara, BLANCO, BLANCO, mechon=0.03)
    u, v, w, h = r
    if cara == 'frente':
        p.put(u + w // 2, v, NARIZ)
        if w > 2:
            p.put(u + w // 2 - 1, v, NARIZ)
        p.put(u, v, NEGRO); p.put(u + w - 1, v, NEGRO)   # final de las lágrimas


def oreja(p, cara, r):
    pelaje(p, r, cara, ORO_OS, ORO_OS)
    u, v, w, h = r
    if cara == 'detras':
        for x in range(u, u + w):
            p.put(x, v, NEGRO)


def cola(p, cara, r):
    pelaje(p, r, cara, ORO, ORO_CL, mechon=0.05)
    lunares(p, r, cara, NEGRO, paso=2, prob=0.7, semilla=r[0])


def cola_final(p, cara, r):
    anillos(p, r, cara, BLANCO, NEGRO, cada=2, grosor=1)
    u, v, w, h = r
    if cara == 'detras':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, BLANCO)


def pata(p, cara, r):
    pelaje(p, r, cara, ORO, mezcla(ORO, BLANCO, 0.4), mechon=0.05)
    lunares(p, r, cara, NEGRO, paso=2, prob=0.55, semilla=r[0], grande=0)


def modelo():
    tipo()
    cuerpo = P('body', (0, 12, 0), cajas=[
        C((-3, -3.5, -8), (6, 7, 7), piel()),
        C((-2.5, -3.2, -1), (5, 6, 7), piel()),
        C((-3, -3.6, 6), (6, 6, 4), piel()),
        C((-2.5, 0.5, -8), (5, 4, 5), piel(), clave='pecho'),
    ], hijos=[
        P('tail', (0, -2.5, 10), (-40, 0, 0), cajas=[C((-0.5, -0.5, 0), (1, 1, 8), cola)], hijos=[
            P('tail_tip', (0, 0, 8), (-20, 0, 0), cajas=[C((-0.5, -0.5, 0), (1, 1, 5), cola_final)]),
        ]),
    ])
    cabeza = P('head', (0, 10, -8), cajas=[
        C((-2.5, -2.5, -4), (5, 5, 4), cara_g),
        C((-1.5, 0, -5.5), (3, 2, 2), hocico),
    ], hijos=[
        P('jaw', (0, 2, -3), cajas=[C((-1.5, 0, -2.5), (3, 1, 3), lambda p, c, r: pelaje(p, r, c, BLANCO, BLANCO))]),
        P('right_ear', (-1.8, -2.4, -1), cajas=[C((-1, -1, -0.5), (2, 1, 1), oreja, clave='oreja')]),
        P('left_ear', (1.8, -2.4, -1), cajas=[C((-1, -1, -0.5), (2, 1, 1), oreja, clave='oreja')]),
    ])
    pd = lambda n, x: P(n, (x, 15, -6), cajas=[
        C((-1, 0, -1), (2, 8, 2), pata, clave='pd'),
        C((-1.2, 8, -1.6), (2, 1, 2), lambda p, c, r: pelaje(p, r, c, BLANCO, BLANCO), clave='zarpa'),
    ])
    pt = lambda n, x: P(n, (x, 14, 8), cajas=[
        C((-1.5, 0, -1.5), (3, 5, 3), piel(2, False), clave='muslo'),
        C((-1, 5, -0.5), (2, 4, 2), pata, clave='pt'),
        C((-1.2, 9, -1), (2, 1, 2), lambda p, c, r: pelaje(p, r, c, BLANCO, BLANCO), clave='zarpa'),
    ])
    return P('root', hijos=[cuerpo, cabeza, pd('right_front_leg', -1.8), pd('left_front_leg', 1.8),
                            pt('right_hind_leg', -2), pt('left_hind_leg', 2)])
