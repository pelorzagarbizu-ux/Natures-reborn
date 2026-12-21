"""Salangana: pequeño vencejo de cueva, pardo oscuro con reflejo verdoso, vientre gris claro, rabadilla pálida,
alas largas y estrechas, cola corta con muesca, pico diminuto y negro, ojos pequeños y oscuros."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar, TRANSP

DORSO = hx('4a3e38'); DORSO2 = hx('342a26'); REFLEJO = hx('4e5a4c'); VIENTRE = hx('9a8e84'); GARGANTA = hx('b4a89a')
RABADILLA = hx('8a7e72'); PICO = hx('1a1410'); OJO = hx('0a0606'); BRILLO = hx('5a4a42'); PATA = hx('6a5a54')
SEMILLA = [0]
TIPOS = [None,
         dict(DORSO='5a4a3e', DORSO2='42362c', VIENTRE='a89a88', GARGANTA='c0b4a2', RABADILLA='d8cfc0', REFLEJO='5a5a46'),
         dict(DORSO='2e2826', DORSO2='1c1816', VIENTRE='6a625c', GARGANTA='7a726a', RABADILLA='4a4440', REFLEJO='34423c'),
         dict(DORSO='6a6460', DORSO2='4e4844', VIENTRE='c4bcb0', GARGANTA='dcd4c8', RABADILLA='bcb4a8', REFLEJO='6a7068')]
BASE = {k: globals()[k] for k in ('DORSO', 'DORSO2', 'VIENTRE', 'GARGANTA', 'RABADILLA', 'REFLEJO')}


def tipo():
    g = globals()
    t = TIPOS[SEMILLA[0] // 13]
    for k, val in BASE.items():
        g[k] = hx(t[k]) if t and k in t else val


def restaurar():
    for k, val in BASE.items():
        globals()[k] = val


def dorso_p(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            q = p.rng.random()
            c = DORSO
            if q < 0.25:
                c = DORSO2
            elif q < 0.38:
                c = REFLEJO
            p.put(x, y, c)


def cuerpo_p(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            if cara in ('frente', 'abajo', 'lado_a', 'lado_b') and y >= v + h // 2 or cara == 'abajo':
                c = VIENTRE if p.rng.random() > 0.25 else mezcla(VIENTRE, DORSO, 0.3)
            else:
                c = DORSO if p.rng.random() > 0.3 else (DORSO2 if p.rng.random() > 0.4 else REFLEJO)
            p.put(x, y, c)


def rabadilla_p(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, RABADILLA if p.rng.random() > 0.2 else mezcla(RABADILLA, DORSO, 0.4))


def cabeza_p(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            c = DORSO if p.rng.random() > 0.3 else DORSO2
            if cara in ('frente', 'abajo', 'lado_a', 'lado_b') and y >= v + h - 1:
                c = GARGANTA
            p.put(x, y, c)
    if cara == 'frente':                    # ojos pequeños, solo delante
        for x0 in (u, u + w - 1):
            p.put(x0, v + 1, OJO)
            p.put(x0, v + 2, DORSO2)


def ala_p(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            c = DORSO if p.rng.random() > 0.25 else DORSO2
            if p.rng.random() < 0.1:
                c = REFLEJO
            p.put(x, y, c)


def remera_p(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            c = DORSO2 if (x - u) % 2 == 0 else mezcla(DORSO2, DORSO, 0.5)
            if y >= v + h - 2:
                c = oscurecer(c, 0.15) if False else mezcla(c, OJO, 0.3)
            p.put(x, y, c)


def pico_p(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, PICO)


def pata_p(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, PATA)


def modelo():
    tipo()
    cuerpo = P('body', (0, 16, 0), (30, 0, 0), cajas=[
        C((-2.5, -3, -2.5), (5, 5, 5), cuerpo_p),                           # pecho
        C((-2, 2, -2), (4, 4, 4), cuerpo_p),                                # lomo y barriga
        C((-2, 5.5, -1.5), (4, 1, 3), rabadilla_p),                         # rabadilla clara
    ], hijos=[
        P('right_wing', (-2.5, -2.5, -1), cajas=[
            C((-1, 0, -1), (1, 5, 4), ala_p, clave='ala'),
        ], hijos=[P('right_wing_tip', (0, 5, -0.5), (-14, 0, 10), cajas=[
            C((-1, 0, 0), (1, 9, 3), remera_p, clave='rem'),                # punta del ala barrida hacia atrás
        ])]),
        P('left_wing', (2.5, -2.5, -1), cajas=[
            C((0, 0, -1), (1, 5, 4), ala_p, clave='ala'),
        ], hijos=[P('left_wing_tip', (0, 5, -0.5), (-14, 0, -10), cajas=[
            C((0, 0, 0), (1, 9, 3), remera_p, clave='rem'),
        ])]),
        P('tail', (0, 6, 0.5), (-10, 0, 0), cajas=[
            C((-2.5, 0, -0.5), (1, 4, 1), remera_p, clave='cola'),          # cola con muesca, más abierta
            C((1.5, 0, -0.5), (1, 4, 1), remera_p, clave='cola'),
            C((-1.5, 0, -0.5), (3, 2, 1), remera_p, clave='cola'),
        ]),
    ])
    cabeza = P('head', (0, 14.8, -1.8), cajas=[
        C((-2, -3.5, -2), (4, 4, 4), cabeza_p),
        C((-2.3, -2.5, -1.5), (1, 2, 2), cabeza_p),                          # mejillas
        C((1.3, -2.5, -1.5), (1, 2, 2), cabeza_p),
    ], hijos=[
        P('beak', (0, -1, -2), cajas=[C((-0.5, -0.5, -1), (1, 1, 1), pico_p)]),
    ])
    pata = lambda n, x: P(n, (x, 22, 1.5), cajas=[
        C((-0.5, 0, -0.5), (1, 2, 1), pata_p, clave='pata'),
        C((-1, 1.5, -1.5), (2, 0.5, 2), pata_p, clave='dedo'),
    ])
    return P('root', hijos=[cuerpo, cabeza, pata('right_leg', -1.2), pata('left_leg', 1.2)])
