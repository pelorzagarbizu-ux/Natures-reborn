"""Oso polar: blanco crema con sombras amarillentas en el lomo y las patas, cabeza larga y estrecha con perfil recto,
hocico negro, labios oscuros, ojos pequeños negros, orejas pequeñas y redondas, cuello largo, cruz alta,
patas enormes con mucho pelo y almohadillas negras, y uñas oscuras."""
from modelo import C, P
from comun import *
from pintura import pelaje, mezcla, oscurecer, aclarar

BLANCO = hx('f2eee2'); CREMA = hx('e6dcc4'); AMARILLO = hx('d8cba6'); SOMBRA = hx('c4b896'); NEGRO = hx('141210')
OJO = hx('0a0a0a'); UNA = hx('3a3630'); ENCIA = hx('6a3a3e')


def piel(p, cara, r):
    pelaje(p, r, cara, mezcla(BLANCO, CREMA, 0.6) if cara == 'arriba' else BLANCO, mezcla(BLANCO, AMARILLO, 0.55), mechon=0.07, densidad=0.22)


def cabeza_p(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, BLANCO, CREMA, mechon=0.08)
    if cara in ('lado_a', 'lado_b'):
        x = u + w - 2 if cara == 'lado_a' else u + 1
        p.put(x, v + 1, OJO)
    elif cara == 'frente':
        for x0 in (u + 1, u + w - 2):
            p.put(x0, v + 1, OJO)


def hocico(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, BLANCO, CREMA, mechon=0.05)
    if cara == 'frente':
        for x in range(u, u + w):
            p.put(x, v, NEGRO if abs(x - u - (w - 1) / 2) < 1 else BLANCO)
        p.put(u + w // 2, v + 1, NEGRO)
        for x in range(u, u + w):
            p.put(x, v + h - 1, NEGRO)          # labio
    elif cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, NEGRO)


def mandibula(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, CREMA, CREMA, mechon=0.04)
    if cara == 'arriba':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, ENCIA)


def oreja(p, cara, r):
    pelaje(p, r, cara, CREMA, CREMA)
    u, v, w, h = r
    if cara == 'frente':
        p.put(u + w // 2, v + h - 1, SOMBRA)


def pata(p, cara, r):
    pelaje(p, r, cara, BLANCO, mezcla(CREMA, AMARILLO, 0.5), mechon=0.07, densidad=0.25)


def zarpa(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, CREMA, SOMBRA, mechon=0.08)
    if cara == 'abajo':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, NEGRO)
    elif cara == 'frente':
        for x in range(u, u + w):
            if (x - u) % 2 == 0:
                p.put(x, v + h - 1, UNA)


def modelo():
    cuerpo = P('body', (0, 11, 0), cajas=[
        C((-5, -5.5, -9), (10, 11, 9), piel),          # hombros (cruz alta)
        C((-4.5, -4.5, 0), (9, 10, 9), piel, clave='grupa'),
    ], hijos=[
        P('tail', (0, -3, 9), (30, 0, 0), cajas=[C((-1, 0, 0), (2, 2, 1), piel)]),
    ])
    cabeza = P('head', (0, 8, -9), cajas=[
        C((-2.5, -3, -3), (5, 5, 4), lambda p, c, r: pelaje(p, r, c, BLANCO, CREMA, mechon=0.1), clave='cuello'),
        C((-3, -3.5, -7), (6, 5, 5), cabeza_p),
        C((-2, -1.5, -10.5), (4, 3, 4), hocico),
    ], hijos=[
        P('jaw', (0, 1.5, -7), cajas=[C((-1.5, 0, -3.5), (3, 1, 4), mandibula)]),
        P('right_ear', (-2.5, -3.5, -4), cajas=[C((-1, -1.5, -0.5), (2, 2, 1), oreja, clave='oreja')]),
        P('left_ear', (2.5, -3.5, -4), cajas=[C((-1, -1.5, -0.5), (2, 2, 1), oreja, clave='oreja')]),
    ])
    pd = lambda n, x: P(n, (x, 15, -5.5), cajas=[
        C((-2, 0, -2), (4, 8, 4), pata, clave='pd'),
        C((-2.5, 8, -3), (5, 1, 5), zarpa, clave='zarpa'),
    ])
    pt = lambda n, x: P(n, (x, 15, 6), cajas=[
        C((-2, 0, -2.5), (4, 8, 5), pata, clave='pt'),
        C((-2.5, 8, -3), (5, 1, 5), zarpa, clave='zarpa'),
    ])
    return P('root', hijos=[cuerpo, cabeza, pd('right_front_leg', -3), pd('left_front_leg', 3),
                            pt('right_hind_leg', -3), pt('left_hind_leg', 3)])
