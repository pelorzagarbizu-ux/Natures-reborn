"""Frailecillo atlántico (Fratercula arctica): pequeño y regordete, negro por arriba y blanco por debajo, cara blanca grisácea con
el ojo rodeado de rojo y una placa gris, collar negro, pico triangular enorme a franjas gris azulado, amarillo y rojo, y patas
naranjas palmeadas. Variantes: atlántico, cornudo (cuerno oscuro sobre el ojo, cara más blanca), moñudo (plumas amarillas y
cuerpo todo negro) y joven (cara gris, pico pequeño y apagado; raro)."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar, TRANSP
from pinceles2 import plumon

SEMILLA = [0]
BASE = dict(NEGRO='1a1818', NEGRO2='2a2828', BLANCO='f8f6f2', CARA='e8e6e2', CARA2='c8c8c8', PLACA='7a8a98', ANILLO='c84a2a', OJO='140c0c',
            P_ROJO='e84a20', P_AMAR='f0c040', P_AZUL='6a7a8a', ROSETA='f0b830', PATA='f07a2a', PATA2='d05a1a', CEJA='1a1818', VIENTRE='f8f6f2',
            PICO_LARGO='3')
TIPOS = [None,
         dict(CARA='f6f4f0', CARA2='dcdcdc', PLACA='8a98a4', ANILLO='d85a3a', P_ROJO='d83a28', P_AMAR='e8b838', CEJA='241c1a', ROSETA='e8b838'),
         dict(CARA='f4f2ee', CARA2='dedcd8', NEGRO='1c1a1a', NEGRO2='2a2626', VIENTRE='2a2828', CEJA='f0d040', PLACA='5a6a78', P_ROJO='e03a20',
              P_AMAR='f2c840', P_AZUL='5a6a7a', ROSETA='f2c840', PATA='e8501a', PATA2='c8401a', PICO_LARGO='3'),
         dict(CARA='9a9a98', CARA2='7a7a7a', PLACA='6a7480', ANILLO='6a6a6a', P_ROJO='7a6a60', P_AMAR='8a8a70', P_AZUL='5a6068', ROSETA='7a7a64',
              PATA='c89a7a', PATA2='a87a5a', CEJA='2a2828', VIENTRE='e4e2de', PICO_LARGO='2')]


def tipo():
    g = globals()
    d = dict(BASE)
    t = TIPOS[SEMILLA[0] // 13]
    if t:
        d.update(t)
    for k, v in d.items():
        g[k] = v if k == 'PICO_LARGO' else hx(v)


def restaurar():
    globals().update({k: (v if k == 'PICO_LARGO' else hx(v)) for k, v in BASE.items()})


def manto(p, cara, r):
    plumon(p, r, cara, NEGRO, oscurecer(NEGRO, 0.4), NEGRO2)


def vientre(p, cara, r):
    plumon(p, r, cara, VIENTRE, oscurecer(VIENTRE, 0.08), aclarar(VIENTRE, 0.03))


def cuerpo_l(p, cara, r):
    u, v, w, h = r
    if cara in ('arriba', 'detras'):
        manto(p, cara, r)
    elif cara in ('abajo', 'frente'):
        vientre(p, cara, r)
    else:
        vientre(p, cara, r)
        for x in range(u, u + w):
            for y in range(v, v + 2):
                p.put(x, y, NEGRO if p.rng.random() > 0.2 else NEGRO2)       # el manto baja por los lados


def pecho_l(p, cara, r):
    vientre(p, cara, r)


def cabeza_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, CARA if p.rng.random() > 0.3 else CARA2)
    if cara in ('arriba', 'detras'):
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, NEGRO if cara == 'detras' or p.rng.random() > 0.15 else NEGRO2)
    if cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):
            p.put(x, v, NEGRO)                                             # gorro oscuro
        xf = u + w - 2 if cara == 'lado_a' else u + 1
        d = -1 if cara == 'lado_a' else 1                                  # hacia atrás de la cabeza
        p.put(xf, v + 1, ANILLO); p.put(xf, v + 2, ANILLO); p.put(xf + d, v + 1, PLACA)    # ojo con adornos
        p.put(xf, v + 1, OJO)
        p.put(xf + d, v + 2, PLACA)
    elif cara == 'frente':
        p.put(u, v + 1, OJO); p.put(u + w - 1, v + 1, OJO)
        p.put(u, v + 2, ANILLO); p.put(u + w - 1, v + 2, ANILLO)
        for x in range(u, u + w):
            p.put(x, v, NEGRO)


def collar_l(p, cara, r):
    manto(p, cara, r)


def ceja_l(p, cara, r):
    plumon(p, r, cara, CEJA, oscurecer(CEJA, 0.3), aclarar(CEJA, 0.1))


def pico(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            k = (x - u) if cara in ('arriba', 'abajo', 'frente', 'detras') else 0
            if cara in ('lado_a', 'lado_b'):
                k = (u + w - 1 - x) if cara == 'lado_a' else (x - u)
                k = w - 1 - k
            p.put(x, y, P_ROJO if k <= 1 else (P_AMAR if k == 2 else P_AZUL))
    if cara in ('lado_a', 'lado_b'):
        for y in range(v, v + h):
            p.put(u + w - 1 if cara == 'lado_a' else u, y, ROSETA)         # roseta amarilla en la comisura


def pico_punta(p, cara, r):
    p.liso(r, cara, P_ROJO)


def ala_l(p, cara, r):
    manto(p, cara, r)


def cola_l(p, cara, r):
    manto(p, cara, r)


def pata_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, PATA if p.rng.random() > 0.2 else PATA2)


def pez(p, c, r):
    p.liso(r, c, hx('b8c4cc')); p.put(r[0], r[1], hx('6a7a8a'))


def modelo():
    tipo()
    cuerpo = P('body', (0, 19, 0), (-25, 0, 0), cajas=[
        C((-2.5, -3, -3), (5, 6, 6), cuerpo_l, clave='tronco'),
        C((-2, -2, -3.7), (4, 4, 1), pecho_l, clave='pecho'),
        C((-2, -3.5, -2), (4, 1, 4), manto, clave='lomo'),
    ], hijos=[
        P('right_wing', (-2.5, -2, -2), cajas=[C((-1, 0, 0), (1, 4, 6), ala_l, clave='ala')]),
        P('left_wing', (2.5, -2, -2), cajas=[C((0, 0, 0), (1, 4, 6), ala_l, clave='ala')]),
        P('tail', (0, -2, 2), (-15, 0, 0), cajas=[C((-1.5, 0, 0), (3, 1, 2), cola_l, clave='cola')]),
    ])
    cabeza = P('head', (0, 17, -2), cajas=[
        C((-2, -4, -2), (4, 4, 4), cabeza_l, clave='craneo'),
        C((-2.5, -1, -2.5), (5, 1, 5), collar_l, clave='collar'),
        C((-2.5, -3.5, -0.5), (1, 1, 3), ceja_l, clave='ceja_d'),
        C((1.5, -3.5, -0.5), (1, 1, 3), ceja_l, clave='ceja_i'),
        C((-1.5, -3, 1), (3, 2, 1), collar_l, clave='nuca'),
    ], hijos=[
        P('beak', (0, -2, -2), cajas=[
            C((-1, -1.5, -3), (2, 3, 3), pico, clave='pico'),
        ], hijos=[P('fish', (0, 1, -1.5), cajas=[
            C((-2.5, 0, -0.5), (5, 1, 1), pez, clave='pez1'),
            C((-2, 1, -0.3), (4, 1, 1), pez, clave='pez2'),
            C((-2.5, 2, -0.6), (5, 1, 1), pez, clave='pez1')])]),
    ])
    pata = lambda n, x: P(n, (x, 21, 0.5), cajas=[
        C((-0.5, 0, -0.5), (1, 2, 1), pata_l, clave='tarso'),
        C((-1.5, 2, -2.5), (3, 1, 3), pata_l, clave='pie'),
    ])
    return P('root', hijos=[cuerpo, cabeza, pata('right_leg', -1.75), pata('left_leg', 1.75)])


# ojos bien visibles
OJOS = dict(modo='lado', iris='c84a2a', desde=1, fila=0, brillo=True)
