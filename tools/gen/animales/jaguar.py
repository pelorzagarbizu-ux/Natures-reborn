"""Jaguar: robusto y musculoso, dorado intenso con rosetas grandes de borde grueso y uno o dos puntos dentro,
vientre blanco con manchas macizas, cabeza grande y ancha con mandíbula potente, ojos ámbar, cola más corta que
la del leopardo con anillos negros al final. Variante rara: jaguar negro (melánico) con las rosetas apenas visibles."""
from modelo import C, P
from comun import *
from pintura import pelaje, mezcla, oscurecer, aclarar, franja_vientre
from pinceles2 import lunares, anillos

SEMILLA = [0]


def col():
    tipo = SEMILLA[0] // 13   # 0 dorado, 1 melánico, 2 del Pantanal (pálido y grande), 3 blanco (leucístico, rarísimo)
    if tipo == 2:
        return dict(ORO=hx('e0b058'), ORO_CL=hx('f0cc7c'), ORO_OS=hx('bc8a38'), BLANCO=hx('f8f2e4'),
                    NEGRO=hx('1c140c'), PUNTO=hx('4a321a'), OJO=hx('d8a028'))
    if tipo == 3:
        return dict(ORO=hx('ece2cc'), ORO_CL=hx('f6efdf'), ORO_OS=hx('cfc2a8'), BLANCO=hx('fffcf4'),
                    NEGRO=hx('5a4a3a'), PUNTO=hx('8a7458'), OJO=hx('d8b048'))
    if tipo == 1:   # melánico
        return dict(ORO=hx('2a2420'), ORO_CL=hx('3a322a'), ORO_OS=hx('1e1a16'), BLANCO=hx('3a3430'),
                    NEGRO=hx('100c0a'), PUNTO=hx('15110e'), OJO=hx('d8b030'))
    return dict(ORO=hx('d8992e'), ORO_CL=hx('ebb352'), ORO_OS=hx('b37a1e'), BLANCO=hx('f4ecdc'),
                NEGRO=hx('16100a'), PUNTO=hx('3a2412'), OJO=hx('d8a028'))


NARIZ = hx('b07a6a'); PUPILA = hx('0c0a08')


def rosetas_jaguar(p, r, cara, k, sem):
    """Rosetas: anillos negros de 3x3 (alguno roto) con el centro pardo oscuro y un punto negro dentro,
    en rejilla desplazada y apretada como en el jaguar."""
    import random
    u, v, w, h = r
    rnd = random.Random(sem + u * 13 + v * 7)
    if w < 3 or h < 3:
        lunares(p, r, cara, k['NEGRO'], paso=2, prob=0.6, semilla=sem)
        return
    fila = 0
    for y0 in range(v + rnd.randrange(2), v + h - 1, 4):
        for x0 in range(u - 1 + (3 if fila % 2 else 0) + rnd.randrange(2), u + w, 5):
            hueco = rnd.randrange(8)
            anillo = [(0, 0), (1, 0), (2, 0), (2, 1), (2, 2), (1, 2), (0, 2), (0, 1)]
            for i, (dx, dy) in enumerate(anillo):
                x, y = x0 + dx, y0 + dy
                if u <= x < u + w and v <= y < v + h and (i != hueco or rnd.random() < 0.5):
                    p.put(x, y, k['NEGRO'])
            if u <= x0 + 1 < u + w and v <= y0 + 1 < v + h:
                p.put(x0 + 1, y0 + 1, k['PUNTO'] if rnd.random() < 0.6 else oscurecer(k['ORO_OS'], 0.1))
        fila += 1


def piel(vientre=2, sem=0):
    def f(p, cara, r):
        k = col()
        if cara == 'abajo':
            pelaje(p, r, cara, k['BLANCO'], k['BLANCO'], mechon=0.05)
            lunares(p, r, 'lado_a', k['NEGRO'], paso=3, prob=0.6, semilla=sem, grande=0.5)
            return
        pelaje(p, r, cara, k['ORO_OS'] if cara == 'arriba' else k['ORO'], k['ORO_CL'], mechon=0.07, densidad=0.25)
        rosetas_jaguar(p, r, cara, k, sem + r[0])
        if vientre:
            franja_vientre(p, r, cara, k['BLANCO'], vientre)
    return f


def pata(p, cara, r):
    k = col()
    pelaje(p, r, cara, k['ORO'], mezcla(k['ORO'], k['BLANCO'], 0.4), mechon=0.05)
    lunares(p, r, cara, k['NEGRO'], paso=2, prob=0.45, semilla=r[0] + 3, grande=0)


def craneo(p, cara, r):
    k = col()
    u, v, w, h = r
    pelaje(p, r, cara, k['ORO'], k['ORO_CL'], mechon=0.05)
    lunares(p, r, cara, k['NEGRO'], paso=2, prob=0.55, semilla=11, grande=0)
    if cara == 'frente':
        for x0 in (u + 1, u + w - 2):
            p.put(x0, v + 2, k['OJO'])
            p.put(x0, v + 1, k['BLANCO'] if SEMILLA[0] // 13 != 1 else k['ORO_CL'])
            p.put(x0 + (1 if x0 == u + 1 else -1), v + 2, PUPILA)
        for x in range(u + 1, u + w - 1):
            p.put(x, v + h - 1, k['BLANCO'])
    elif cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, k['BLANCO'])


def hocico(p, cara, r):
    k = col()
    u, v, w, h = r
    pelaje(p, r, cara, k['BLANCO'], k['BLANCO'], mechon=0.03)
    if cara == 'frente':
        for x in range(u + 1, u + w - 1):
            p.put(x, v, NARIZ if SEMILLA[0] // 13 != 1 else hx('2a2220'))
        p.put(u + w // 2, v + 1, k['NEGRO'])
        p.put(u, v + h - 1, k['NEGRO']); p.put(u + w - 1, v + h - 1, k['NEGRO'])
    if cara == 'arriba':
        for x in range(u, u + w):
            p.put(x, v, k['ORO'])


def mandibula(p, cara, r):
    k = col()
    pelaje(p, r, cara, k['BLANCO'], k['BLANCO'], mechon=0.02)
    u, v, w, h = r
    if cara == 'arriba':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, hx('a86058'))
        p.put(u, v, hx('f4f0e4')); p.put(u + w - 1, v, hx('f4f0e4'))   # colmillos


def oreja(p, cara, r):
    k = col()
    pelaje(p, r, cara, k['ORO_OS'], k['ORO_OS'])
    u, v, w, h = r
    if cara == 'detras':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, k['NEGRO'])
        p.put(u + w // 2, v + h - 1, k['BLANCO'])
    elif cara == 'frente':
        for x in range(u, u + w):
            p.put(x, v + h - 1, k['BLANCO'])


def cola(p, cara, r):
    k = col()
    pelaje(p, r, cara, k['ORO'], k['ORO_CL'], mechon=0.05)
    lunares(p, r, cara, k['NEGRO'], paso=2, prob=0.7, semilla=r[0], grande=0.3)


def cola_final(p, cara, r):
    k = col()
    anillos(p, r, cara, k['ORO'], k['NEGRO'], cada=2, grosor=1)
    u, v, w, h = r
    if cara == 'detras':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, k['NEGRO'])


def zarpa(p, cara, r):
    k = col()
    pelaje(p, r, cara, mezcla(k['ORO'], k['BLANCO'], 0.5), k['BLANCO'], mechon=0.04)


def mejilla_j(p, cara, r):
    k = col()
    u, v, w, h = r
    pelaje(p, r, cara, k['ORO'], k['BLANCO'], mechon=0.06)
    lunares(p, r, cara, k['NEGRO'], paso=2, prob=0.5, semilla=r[0] + 21, grande=0)
    if cara in ('frente', 'lado_a', 'lado_b'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, k['BLANCO'])


def bigotera(p, cara, r):
    k = col()
    u, v, w, h = r
    pelaje(p, r, cara, k['BLANCO'], k['BLANCO'], mechon=0.02)
    if cara in ('frente', 'lado_a', 'lado_b'):
        for x in range(u, u + w, 2):
            p.put(x, v + (x - u) % 2, k['PUNTO'])     # poros de los bigotes


def musculo(sem):
    def f(p, cara, r):
        k = col()
        pelaje(p, r, cara, k['ORO'], k['ORO_CL'], mechon=0.07)
        rosetas_jaguar(p, r, cara, k, sem + r[0])
    return f


def zarpa_j(p, cara, r):
    k = col()
    zarpa(p, cara, r)
    u, v, w, h = r
    if cara == 'frente':
        for x in range(u, u + w):
            if (x - u) % 2 == 1:
                p.put(x, v + h - 1, oscurecer(k['ORO'], 0.45))
    elif cara == 'abajo':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, hx('2a1e18'))


def modelo():
    cuerpo = P('body', (0, 11, 0), cajas=[
        C((-4, -4.5, -8), (8, 9, 7), piel(2, 1)),                      # pecho ancho
        C((-3.5, -4, -1), (7, 8, 4), piel(2, 5), clave='vientre'),
        C((-3.7, -4.3, 3), (7, 8, 6), piel(2, 2), clave='lomo'),
        C((-3.5, 2.5, -2), (7, 2, 6), piel(0, 6), clave='barriga'),     # barriga colgante
        C((-3, -5.5, -8), (6, 1, 5), musculo(3), clave='cruz'),         # omóplatos marcados
        C((-3, -4, -10.5), (6, 6, 3), musculo(4), clave='cuello'),      # cuello grueso
    ], hijos=[
        P('tail', (0, -3, 9), (-38, 0, 0), cajas=[C((-1, -1, 0), (2, 2, 6), cola, inflar=0.1)], hijos=[
            P('tail_tip', (0, 0, 6), (-15, 0, 0), cajas=[C((-1, -1, 0), (2, 2, 4), cola_final)]),
        ]),
    ])
    cabeza = P('head', (0, 8.5, -10), cajas=[
        C((-3.5, -3.5, -5), (7, 6, 5), craneo),                          # cabeza enorme
        C((-4.5, 0, -4.5), (9, 3, 4), mejilla_j),                         # mejillas anchas
        C((-2, 0, -7.5), (4, 2, 3), hocico),
        C((-2.5, 1, -7), (5, 1, 2), bigotera, clave='bigotera'),
        C((-1, -1.5, -6.5), (2, 1, 2), lambda p, c, r: pelaje(p, r, c, col()['ORO'], col()['ORO_CL']), clave='puente'),
    ], hijos=[
        P('jaw', (0, 2, -4.5), cajas=[C((-2, 0, -2.8), (4, 1, 3), mandibula)]),
        P('right_ear', (-2.5, -3.5, -1.5), (0, 0, -10), cajas=[C((-1, -2, -0.5), (2, 2, 1), oreja, clave='oreja')]),
        P('left_ear', (2.5, -3.5, -1.5), (0, 0, 10), cajas=[C((-1, -2, -0.5), (2, 2, 1), oreja, clave='oreja')]),
    ])
    pd = lambda n, x: P(n, (x, 13.5, -5.5), cajas=[
        C((-2, -1.5, -2), (4, 5, 4), musculo(8), clave='brazo'),        # antebrazo musculoso
        C((-1.5, 3.5, -1.5), (3, 6, 3), pata, clave='pd'),
        C((-2, 9.5, -2.5), (4, 1, 4), zarpa_j, clave='zarpa'),
    ])
    pt = lambda n, x: P(n, (x, 13, 6.5), cajas=[
        C((-2, -0.5, -2.5), (4, 6, 5), piel(0, 9), clave='muslo'),
        C((-1.5, 5.5, -1), (3, 4, 3), pata, clave='pt'),
        C((-2, 10, -2), (4, 1, 4), zarpa_j, clave='zarpa'),
    ])
    return P('root', hijos=[cuerpo, cabeza, pd('right_front_leg', -2.5), pd('left_front_leg', 2.5),
                            pt('right_hind_leg', -2.5), pt('left_hind_leg', 2.5)])
