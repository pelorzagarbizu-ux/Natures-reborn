"""Casuario (Casuarius casuarius): ave enorme que no vuela, plumaje negro brillante y áspero que cae como pelo, cuello desnudo
azul eléctrico con la nuca y la garganta rojas, dos barbas rojas colgando, casco marrón alto sobre la cabeza, pico negro,
patas gruesas gris amarillento con tres dedos y una uña de daga en el interno. Variantes: austral (azul y rojo), unicolor
(cuello violeta con amarillo), enano de Bennett (más pequeño, cuello azul oscuro y naranja) y joven rayado pardo (raro)."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar, TRANSP
from molde4 import flecos

SEMILLA = [0]
BASE = dict(PLUMA='141214', PLUMA2='2a282a', BRILLO='3c3a40', AZUL='2a6ac8', AZUL2='4a8ae8', AZUL_OSC='1a4a98', ROJO='d02a2a', ROJO2='e84a2a',
            CASCO='a8845a', CASCO_OSC='6a4a2a', PICO='1e1c1c', OJO='c88a20', PATA='8a8a6a', PATA2='7a7a5a', UNA='2a2620', JUV='0')
TIPOS = [None,
         dict(AZUL='6a4ac0', AZUL2='8a6ae0', AZUL_OSC='3a2a88', ROJO='e8b828', ROJO2='f0d048', CASCO='b8946a', CASCO_OSC='7a5a38'),
         dict(AZUL='1a4aa0', AZUL2='3a6ac8', AZUL_OSC='0e2a68', ROJO='e87a20', ROJO2='f0983a', CASCO='9a7a58', CASCO_OSC='5a4028', PATA='8a8670'),
         dict(PLUMA='8a6a42', PLUMA2='4a3624', BRILLO='a88a5a', AZUL='b89a6a', AZUL2='d0b484', AZUL_OSC='8a6e48', ROJO='a8683a', ROJO2='c08650',
              CASCO='b89870', CASCO_OSC='8a6a48', PICO='3a3228', OJO='6a4a20', JUV='1')]


def tipo():
    g = globals()
    d = dict(BASE)
    t = TIPOS[SEMILLA[0] // 13]
    if t:
        d.update(t)
    for k, v in d.items():
        g[k] = v if k == 'JUV' else hx(v)


def restaurar():
    globals().update({k: (v if k == 'JUV' else hx(v)) for k, v in BASE.items()})


def plumaje(p, cara, r):
    """Plumas como pelo: mechones verticales negros con brillo; en el joven, rayas pardas y crema."""
    u, v, w, h = r
    for x in range(u, u + w):
        col = PLUMA if p.rng.random() < 0.6 else PLUMA2
        for y in range(v, v + h):
            c = col
            q = p.rng.random()
            if q < 0.12:
                c = BRILLO
            elif q < 0.28:
                c = PLUMA2 if col == PLUMA else PLUMA
            if JUV == '1' and (y - v) % 3 == 0:
                c = mezcla(c, hx('e8d8b0'), 0.5)
            p.put(x, y, c)


def cuello_l(p, cara, r):
    """Cuello desnudo: azul con arrugas verticales y manchas más oscuras; la nuca y la garganta enrojecen."""
    u, v, w, h = r
    for x in range(u, u + w):
        base = AZUL if (x - u) % 2 == 0 else mezcla(AZUL, AZUL2, 0.5)
        for y in range(v, v + h):
            t = (y - v) / max(1, h - 1)
            c = base
            q = p.rng.random()
            if q < 0.15:
                c = AZUL_OSC
            elif q > 0.9:
                c = AZUL2
            if cara in ('detras', 'lado_a', 'lado_b') and t > 0.45:
                c = mezcla(c, ROJO, min(1, (t - 0.45) * 2))              # la nuca y la parte baja enrojecen
            if cara == 'frente' and t > 0.7:
                c = mezcla(c, ROJO2, (t - 0.7) * 2)
            p.put(x, y, c)


def cabeza_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, AZUL if p.rng.random() > 0.2 else AZUL2)
    if cara == 'frente':
        for x0, x1 in ((u, u + 1), (u + w - 1, u + w - 2)):
            p.put(x0, v + 1, AZUL_OSC); p.put(x1, v + 1, OJO)
            p.put(x1, v + 2, AZUL_OSC)
        p.put(u + w // 2, v + h - 1, ROJO); p.put(u + w // 2 - 1, v + h - 1, ROJO)
    elif cara in ('lado_a', 'lado_b'):
        xf = u + w - 2 if cara == 'lado_a' else u + 1
        d = 1 if cara == 'lado_a' else -1
        for dx in (-1, 0, 1):
            for dy in (0, 1, 2):
                p.put(xf + dx, v + dy, AZUL_OSC)                      # anillo oscuro alrededor del ojo
        p.put(xf, v + 1, OJO); p.put(xf - d, v + 1, mezcla(OJO, hx('000000'), 0.5))
        p.put(xf, v + 0, mezcla(AZUL_OSC, hx('000000'), 0.4))
    elif cara == 'arriba':
        for x in range(u, u + w):
            p.put(x, v, AZUL_OSC)


def casco_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            t = (y - v) / max(1, h - 1)
            c = mezcla(CASCO, CASCO_OSC, t)
            if (x + y) % 4 == 0:
                c = oscurecer(c, 0.1)
            if cara in ('lado_a', 'lado_b') and (y - v) < 1:
                c = aclarar(CASCO, 0.2)
            p.put(x, y, c)


def pico_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, PICO if p.rng.random() > 0.15 else mezcla(PICO, hx('ffffff'), 0.12))
    if cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):
            p.put(x, v, mezcla(PICO, hx('ffffff'), 0.1))


def pata_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, PATA if (y - v) % 2 else PATA2)
            if p.rng.random() < 0.08:
                p.put(x, y, oscurecer(PATA, 0.25))


def dedo(p, cara, r):
    p.liso(r, cara, PATA2)


def una(p, cara, r):
    p.liso(r, cara, UNA)


def barba(color):
    def f(p, cara, r):
        u, v, w, h = r
        for x in range(u, u + w):
            for y in range(v, v + h):
                t = (y - v) / max(1, h - 1)
                p.put(x, y, mezcla(color, oscurecer(color, 0.2), t))
    return f


def modelo():
    tipo()
    cuerpo = P('body', (0, 9.5, 0), (-12, 0, 0), cajas=[
        C((-5, -4.5, -6.5), (10, 9, 13), plumaje, clave='tronco'),
        C((-4, -6, -5), (8, 2, 10), flecos(BASE['PLUMA'], BASE['PLUMA2']) if JUV != '1' else plumaje, inflar=0.2, clave='melena'),
        C((-5.5, 1, -6.5), (1, 6, 13), flecos(BASE['PLUMA'], BASE['PLUMA2']), clave='falda_l'),
        C((4.5, 1, -6.5), (1, 6, 13), flecos(BASE['PLUMA'], BASE['PLUMA2']), clave='falda_l'),
        C((-5, 1, 6.2), (10, 6, 1), flecos(BASE['PLUMA'], BASE['PLUMA2']), clave='falda_t'),
        C((-4, 1, -7), (8, 6, 1), flecos(BASE['PLUMA'], BASE['PLUMA2']), clave='falda_d'),
    ], hijos=[
        P('right_wing', (-5, -3.5, -5.5), cajas=[C((-1, 0, -1), (1, 6, 7), plumaje, clave='ala')]),
        P('left_wing', (5, -3.5, -5.5), cajas=[C((0, 0, -1), (1, 6, 7), plumaje, clave='ala')]),
        P('tail', (0, -3.5, 5.5), (-15, 0, 0), cajas=[C((-3, 0, 0), (6, 2, 3), plumaje, clave='cola'),
                                                   C((-3, 1.5, 0.5), (6, 4, 0), flecos(BASE['PLUMA'], BASE['PLUMA2']), clave='cola_f')]),
    ])
    cuello = P('neck', (0, 6, -5.5), (-15, 0, 0), cajas=[
        C((-2, -9, -2), (4, 9, 4), cuello_l, clave='cuello'),
        C((-2.3, -5, -1.5), (1, 4, 3), cuello_l, clave='papada'), C((1.3, -5, -1.5), (1, 4, 3), cuello_l, clave='papada'),
    ], hijos=[
        P('head', (0, -8.5, 0), (15, 0, 0), cajas=[
            C((-2.5, -4, -2.5), (5, 4, 5), cabeza_l, clave='craneo'),
            C((-1.5, -6, -2.5), (3, 2, 5), casco_l, clave='casco'),
            C((-1, -8, -2), (2, 2, 4), casco_l, clave='casco2'),
        ], hijos=[
            P('beak', (0, -2, -2.5), (8, 0, 0), cajas=[C((-1, -0.5, -6), (2, 2, 6), pico_l, clave='pico')]),
            P('wattles', (0, 0, -3), cajas=[C((-1.5, 0, -0.5), (1, 5, 1), barba(ROJO), clave='barba'),
                                            C((0.5, 0, -0.5), (1, 4, 1), barba(ROJO2), clave='barba2')]),
        ]),
    ])
    pata = lambda n, x: P(n, (x, 13, 0.5), cajas=[
        C((-2, -3, -2.5), (4, 4, 5), plumaje, clave='muslo'),
        C((-1.5, 1, -1.5), (3, 10, 3), pata_l, clave='tarso'),
        C((-2.5, 10.5, -4), (5, 1, 6), pata_l, clave='pie'),
        C((-2.5, 10.5, -5.5), (1, 1, 2), dedo, clave='dedo'), C((-0.5, 10.5, -5.5), (1, 1, 2), dedo, clave='dedo'), C((1.5, 10.5, -5.5), (1, 1, 2), dedo, clave='dedo'),
        C((-0.5, 9.5, -6.2), (1, 1, 2), una, clave='daga'),
    ])
    return P('root', hijos=[cuerpo, cuello, pata('right_leg', -3), pata('left_leg', 3)])
