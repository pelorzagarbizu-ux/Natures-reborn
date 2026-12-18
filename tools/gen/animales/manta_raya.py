"""Manta raya gigante: cuerpo plano en rombo, negro azulado por arriba con manchas blancas en los 'hombros' en forma de V,
vientre blanco con manchas únicas y hendiduras branquiales, aletas pectorales enormes en tres tramos (para aletear), aletas
cefálicas (los 'cuernos') a los lados de la boca ancha, ojos a los lados, cola fina con una pequeña dorsal."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar

NEGRO = hx('1e2430'); NEGRO_CL = hx('2c3442'); BLANCO = hx('eef0f0'); GRIS = hx('9aa4ae'); MANCHA = hx('3a4250')
OJO = hx('050608'); BOCA = hx('4a3a44'); HOMBRO = hx('eef0f0'); P_MANCHA = 0.05

SEMILLA = [0]
# Aspectos: 0 oceánica (hombros blancos), 1 de arrecife (más gris, hombro difuso), 2 melánica (casi negra), 3 diablo pequeño (azulada)
BASE = dict(NEGRO='1e2430', NEGRO_CL='2c3442', BLANCO='eef0f0', GRIS='9aa4ae', MANCHA='3a4250', HOMBRO='eef0f0', P_MANCHA=0.05)
TIPOS = [None,
         dict(NEGRO='343c48', NEGRO_CL='4a5462', BLANCO='f4f4ee', GRIS='b0b8c0', MANCHA='5a6270', HOMBRO='aab4bc', P_MANCHA=0.09),
         dict(NEGRO='0e1016', NEGRO_CL='1a1e28', BLANCO='b8bcc4', GRIS='6a727c', MANCHA='20242c', HOMBRO='3a4250', P_MANCHA=0.3),
         dict(NEGRO='3a5c78', NEGRO_CL='4e7292', BLANCO='e4eef4', GRIS='a4c0d4', MANCHA='5a7894', HOMBRO='cce0ee', P_MANCHA=0.03)]


def tipo():
    g = globals()
    d = dict(BASE)
    t = TIPOS[SEMILLA[0] // 13]
    if t:
        d.update(t)
    for k, v in d.items():
        g[k] = hx(v) if isinstance(v, str) else v


def restaurar():
    globals().update({k: (hx(v) if isinstance(v, str) else v) for k, v in BASE.items()})


def lomo(manchas_hombro=False, branquias=False):
    def f(p, cara, r):
        u, v, w, h = r
        for x in range(u, u + w):
            for y in range(v, v + h):
                if cara == 'abajo':
                    c = BLANCO if p.rng.random() > P_MANCHA else MANCHA
                elif cara == 'arriba':
                    c = NEGRO if p.rng.random() > 0.15 else NEGRO_CL
                else:
                    c = mezcla(NEGRO, GRIS, 0.3)
                p.put(x, y, c)
        if branquias and cara == 'abajo':
            for k in range(5):
                y = v + 2 + k * 2
                for x in (u + 1, u + 2, u + w - 3, u + w - 2):
                    if y < v + h:
                        p.put(x, y, MANCHA)
        if manchas_hombro and cara == 'arriba':
            # dos manchas blancas en forma de 'V' hacia delante
            for lado in (0, 1):
                for k in range(4):
                    x = (u + 1 + k) if lado == 0 else (u + w - 2 - k)
                    for y in range(v + h - 5 - k, v + h - 1 - k):
                        if v <= y < v + h:
                            p.put(x, y, mezcla(HOMBRO, GRIS, 0.15))
    return f


def cabeza_p(p, cara, r):
    lomo()(p, cara, r)
    u, v, w, h = r
    if cara == 'frente':
        for x in range(u + 1, u + w - 1):
            p.put(x, v + h - 1, BOCA)
    elif cara == 'abajo':
        for x in range(u + 1, u + w - 1):
            p.put(x, v + 1, BOCA)


def ojo(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, OJO if cara in ('lado_a', 'lado_b', 'frente') else NEGRO)


def aleta(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            if cara == 'abajo':
                c = BLANCO if p.rng.random() > P_MANCHA * 0.8 else MANCHA
                # borde oscuro en la punta y en el borde de salida
                if (x - u) in (0, w - 1) or (y - v) in (0, h - 1):
                    c = mezcla(BLANCO, NEGRO, 0.6)
            elif cara == 'arriba':
                c = NEGRO if p.rng.random() > 0.15 else NEGRO_CL
            else:
                c = NEGRO
            p.put(x, y, c)


def cuerno(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, NEGRO_CL if cara != 'abajo' else GRIS)


def cola(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, NEGRO if cara != 'abajo' else mezcla(NEGRO, GRIS, 0.4))


def punta_cola(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, mezcla(NEGRO, GRIS, 0.2))


def modelo():
    tipo()
    cuerpo = P('body', (0, 21, 0), cajas=[
        C((-5, -2, -6), (10, 4, 13), lomo(True, True), clave='centro'),
        C((-7, -1.5, -3), (14, 3, 8), lomo(False, False), clave='hombros'),
        C((-0.5, -3.5, 3), (1, 2, 3), cola, clave='dorsal'),
    ], hijos=[
        P('head', (0, 0.5, -6), cajas=[C((-5, -1.5, -3), (10, 3, 3), cabeza_p),
                                       C((-5.5, -0.5, -2.5), (1, 1, 1), ojo, clave='ojo_d'), C((4.5, -0.5, -2.5), (1, 1, 1), ojo, clave='ojo_i')], hijos=[
            P('right_horn', (-3.5, 0, -3), (0, 15, 0), cajas=[C((-1.5, -0.5, -4), (2, 1, 4), cuerno, clave='cuerno')]),
            P('left_horn', (3.5, 0, -3), (0, -15, 0), cajas=[C((-0.5, -0.5, -4), (2, 1, 4), cuerno, clave='cuerno')]),
        ]),
        P('right_wing', (-7, 0, 0), cajas=[C((-6, -1, -6), (6, 2, 12), aleta, clave='ala')], hijos=[
            P('right_wing_tip', (-6, 0, -1), (0, 20, 0), cajas=[C((-6, -0.5, -3), (6, 1, 8), aleta, clave='punta')], hijos=[
                P('right_wing_tip2', (-6, 0, 0), (0, 22, 0), cajas=[C((-5, -0.5, -1.5), (5, 1, 5), aleta, clave='punta2')]),
            ]),
        ]),
        P('left_wing', (7, 0, 0), cajas=[C((0, -1, -6), (6, 2, 12), aleta, clave='ala')], hijos=[
            P('left_wing_tip', (6, 0, -1), (0, -20, 0), cajas=[C((0, -0.5, -3), (6, 1, 8), aleta, clave='punta')], hijos=[
                P('left_wing_tip2', (6, 0, 0), (0, -22, 0), cajas=[C((0, -0.5, -1.5), (5, 1, 5), aleta, clave='punta2')]),
            ]),
        ]),
        P('tail', (0, 0, 7), cajas=[C((-1, -0.5, 0), (2, 1, 8), cola, clave='cola')], hijos=[
            P('tail_tip', (0, 0, 8), cajas=[C((-0.5, -0.5, 0), (1, 1, 7), punta_cola, clave='cola2')]),
        ]),
    ])
    return P('root', hijos=[cuerpo])
