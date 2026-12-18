"""Lince ibérico: pardo leonado con manchas negras bien marcadas en filas, vientre y garganta blancos,
patas largas con manchas pequeñas, cola corta con la punta negra, orejas en punta con pinceles negros,
patillas colgantes (barbas) blancas con rayas negras, ojos ámbar con 'lágrima' oscura y hocico corto."""
from modelo import C, P
from comun import *
from pintura import pelaje, mezcla, oscurecer, aclarar, franja_vientre
from pinceles2 import lunares

LEON = hx('b88a52'); LEON_CL = hx('cfa46c'); LEON_OS = hx('966c3a'); BLANCO = hx('f2ebdc'); NEGRO = hx('17110c')
GRIS = hx('a8977c'); OJO = hx('d8a030'); PUPILA = hx('120e0a'); NARIZ = hx('8e5a4a'); ROSA = hx('c8907c')
SEMILLA = [0]
# Aspectos: 0 ibérico, 1 boreal (gris pardo, manchas tenues), 2 rojo (rojizo), 3 del Canadá (plateado, casi sin manchas, raro)
TIPOS = [None,
         dict(LEON='a89a80', LEON_CL='c2b69c', LEON_OS='8a7c62', BLANCO='f4efe4', NEGRO='2a231c', OJO='c8b84a'),
         dict(LEON='b8703c', LEON_CL='d48c52', LEON_OS='96562a', BLANCO='f4e8d4', NEGRO='1c1008'),
         dict(LEON='8c8a82', LEON_CL='a8a69c', LEON_OS='6c6a62', BLANCO='eeece6', NEGRO='3a3834', OJO='d0c050')]
BASE = {k: globals()[k] for k in ('LEON', 'LEON_CL', 'LEON_OS', 'BLANCO', 'NEGRO', 'OJO')}


def tipo():
    g = globals()
    t = TIPOS[SEMILLA[0] // 13]
    for k, v in BASE.items():
        g[k] = hx(t[k]) if t and k in t else v


def estilo_manchas():
    """(paso, probabilidad, tamaño) de las manchas según el aspecto: el ibérico lleva filas apretadas y marcadas."""
    return {0: (2, 0.8, 0.2), 1: (3, 0.5, 0.0), 2: (3, 0.8, 0.25), 3: (3, 0.18, 0.0)}[SEMILLA[0] // 13]


def piel(vientre=2, paso=3, sem=0):
    def f(p, cara, r):
        if cara == 'abajo':
            pelaje(p, r, cara, BLANCO, BLANCO, mechon=0.04)
            return
        pelaje(p, r, cara, LEON_OS if cara == 'arriba' else LEON, mezcla(LEON, LEON_CL, 0.6), mechon=0.08, densidad=0.25)
        pa, pr, gr = estilo_manchas()
        lunares(p, r, cara, NEGRO, paso=pa, prob=pr, semilla=sem + r[0] * 3 + r[1], grande=gr)
        if vientre:
            franja_vientre(p, r, cara, BLANCO, vientre)
    return f


def pata(p, cara, r):
    pelaje(p, r, cara, LEON, mezcla(LEON, BLANCO, 0.35), mechon=0.05)
    lunares(p, r, cara, NEGRO, paso=2, prob=0.5, semilla=r[0] + 5, grande=0)
    u, v, w, h = r
    if cara in ('frente', 'detras', 'lado_a', 'lado_b'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, oscurecer(LEON, 0.25))


def craneo(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, LEON, LEON_CL, mechon=0.05)
    if cara == 'arriba':
        lunares(p, r, cara, NEGRO, paso=2, prob=0.7, semilla=3, grande=0)
        for y in range(v, v + h):   # rayas finas en la frente
            if (y - v) % 2 == 0:
                p.put(u + w // 2 - 1, y, NEGRO); p.put(u + w // 2 + 1, y, NEGRO)
    elif cara == 'frente':
        for x0, dx in ((u + 1, 1), (u + w - 3, 0)):
            p.put(x0, v + 2, OJO); p.put(x0 + 1, v + 2, OJO)
            p.put(x0 + dx, v + 2, PUPILA)     # pupila hacia dentro
            p.put(x0, v + 1, BLANCO); p.put(x0 + 1, v + 1, BLANCO)   # ceja clara
            p.put(x0 + (1 - dx), v + 3, NEGRO)                      # lágrima negra
        p.put(u + w // 2, v, NEGRO); p.put(u + w // 2 - 1, v + 1, LEON_OS)
        for x in range(u + 1, u + w - 1):
            p.put(x, v + h - 1, BLANCO)
    elif cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, BLANCO)


def hocico(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, BLANCO, BLANCO, mechon=0.03)
    if cara == 'frente':
        p.put(u + w // 2 - 1, v, NARIZ); p.put(u + w // 2, v, NARIZ)
        p.put(u + w // 2 - 1, v + 1, ROSA if w > 3 else NARIZ)
        for x in (u, u + w - 1):    # bigoteras
            p.put(x, v + 1, LEON_OS)
    if cara == 'arriba':
        for x in range(u, u + w):
            p.put(x, v, LEON)


def mandibula(p, cara, r):
    pelaje(p, r, cara, BLANCO, BLANCO, mechon=0.02)
    u, v, w, h = r
    if cara == 'arriba':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, ROSA)


def oreja(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, LEON_OS, LEON_OS)
    if cara == 'detras':          # dorso de la oreja: negro con mancha gris
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, NEGRO)
        p.put(u + w // 2, v + h - 1, GRIS)
    elif cara == 'frente':
        for x in range(u, u + w):
            for y in range(v + 1, v + h):
                p.put(x, y, BLANCO if x != u else LEON_OS)


def pincel(p, cara, r):
    """Pinceles negros de las puntas de las orejas: plano recortado."""
    u, v, w, h = r
    for x in range(u, u + w):
        alto = h if (x - u) % 2 == 0 else max(1, h - 2)
        for y in range(v, v + h):
            p.put(x, y, NEGRO if (v + h - 1 - y) < alto else TRANSP)


def barba(p, cara, r):
    """Patillas colgantes: blancas con rayas negras verticales y el borde inferior en flecos."""
    u, v, w, h = r
    for x in range(u, u + w):
        largo = h if (x - u) % 2 == 0 else h - 1
        for y in range(v, v + h):
            if y - v >= largo:
                p.put(x, y, TRANSP)
            elif (x - u) == 1 and 0 < y - v < h - 1:
                p.put(x, y, NEGRO)
            else:
                p.put(x, y, BLANCO if y - v < h - 2 else mezcla(BLANCO, GRIS, 0.4))


def cola(p, cara, r):
    pelaje(p, r, cara, LEON, LEON_CL, mechon=0.06)
    lunares(p, r, cara, NEGRO, paso=2, prob=0.4, semilla=9, grande=0)


def cola_punta(p, cara, r):
    """Punta de la cola: negra por arriba y por los lados, blanca por debajo (como el lince ibérico)."""
    pelaje(p, r, cara, BLANCO if cara == 'abajo' else NEGRO, BLANCO if cara == 'abajo' else NEGRO, mechon=0.05)


def nuca(p, cara, r):
    """Cuello: rayas negras longitudinales en la nuca (típicas del lince) y gorguera blanca debajo."""
    u, v, w, h = r
    pelaje(p, r, cara, LEON if cara != 'abajo' else BLANCO, LEON_CL, mechon=0.08)
    if cara == 'arriba':
        for x in (u + 1, u + w - 2):
            for y in range(v, v + h):
                p.put(x, y, NEGRO if p.rng.random() > 0.15 else LEON_OS)
    elif cara in ('lado_a', 'lado_b', 'frente'):
        for x in range(u, u + w):
            for y in range(v + h - 2, v + h):
                p.put(x, y, BLANCO if p.rng.random() > 0.2 else GRIS)


def mejilla(p, cara, r):
    """Parte baja y ancha de la cara: pelo blanco con rayas negras que salen de los ojos."""
    u, v, w, h = r
    pelaje(p, r, cara, mezcla(LEON, BLANCO, 0.4), BLANCO, mechon=0.1)
    if cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):
            if (x - u) % 2 == 0:
                p.put(x, v, NEGRO)
    elif cara == 'frente':
        p.put(u, v, NEGRO); p.put(u + w - 1, v, NEGRO)
        for x in range(u + 1, u + w - 1):
            p.put(x, v + h - 1, BLANCO)


def zarpa_l(p, cara, r):
    pelaje(p, r, cara, LEON_CL, mezcla(BLANCO, LEON, 0.5), mechon=0.12, densidad=0.4)
    u, v, w, h = r
    if cara == 'frente':
        for x in range(u, u + w, 2):
            p.put(x, v + h - 1, oscurecer(LEON, 0.35))   # dedos
    elif cara == 'abajo':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, hx('3a2a22'))


def hombro(p, cara, r):
    pelaje(p, r, cara, LEON, LEON_CL, mechon=0.08)
    lunares(p, r, cara, NEGRO, paso=2, prob=0.6, semilla=r[0] + 17, grande=0.3)


def modelo():
    tipo()
    cuerpo = P('body', (0, 10.5, 0), (-3, 0, 0), cajas=[
        C((-3, -3.5, -8), (6, 7, 6), piel(2, 3, 1)),                         # pecho
        C((-2.8, -3.2, -2), (6, 6, 4), piel(2, 3, 2), clave='vientre'),       # cintura
        C((-3, -3.8, 2), (6, 7, 6), piel(2, 3, 3), clave='cadera'),          # cadera más alta
        C((-2.5, 0.5, -8.5), (5, 4, 4), piel(1, 3, 4), clave='pecho'),
        C((-2, -4.5, -8), (4, 1, 4), hombro, clave='cruz'),                  # cruz (omóplatos)
        C((-2.5, -5, -10), (5, 5, 3), nuca, clave='nuca'),
    ], hijos=[
        P('tail', (0, -3, 7.5), (-40, 0, 0), cajas=[C((-1, -1, 0), (2, 2, 3), cola)], hijos=[
            P('tail_tip', (0, 0, 3), (-10, 0, 0), cajas=[C((-1.1, -1.1, 0), (2, 2, 2), cola_punta, inflar=0.1)]),
        ]),
    ])
    cabeza = P('head', (0, 7.5, -9.5), cajas=[
        C((-3, -3, -4.5), (6, 4, 5), craneo),
        C((-4, 1, -4.5), (8, 2, 5), mejilla),                                # cara ancha con gorguera
        C((-2, -0.2, -6.5), (4, 2, 2), hocico),
        C((-1, -1, -5.5), (2, 1, 1), lambda p, c, r: pelaje(p, r, c, LEON, LEON_CL), clave='puente'),
    ], hijos=[
        P('jaw', (0, 2, -4), cajas=[C((-2, 0, -2.5), (4, 1, 3), mandibula)]),
        P('right_beard', (-3.9, 1.5, -2), (0, 0, 6), cajas=[C((0, 0, -2), (0, 4, 4), barba, clave='barba')]),
        P('left_beard', (3.9, 1.5, -2), (0, 0, -6), cajas=[C((0, 0, -2), (0, 4, 4), barba, clave='barba')]),
        P('right_ear', (-2.2, -3, -1.8), (0, 0, -10), cajas=[C((-1, -3, -0.5), (2, 3, 1), oreja, clave='oreja')], hijos=[
            P('right_tuft', (0, -3, 0), cajas=[C((-0.5, -3, 0), (1, 3, 0), pincel, clave='pincel')]),
        ]),
        P('left_ear', (2.2, -3, -1.8), (0, 0, 10), cajas=[C((-1, -3, -0.5), (2, 3, 1), oreja, clave='oreja')], hijos=[
            P('left_tuft', (0, -3, 0), cajas=[C((-0.5, -3, 0), (1, 3, 0), pincel, clave='pincel')]),
        ]),
    ])
    pd = lambda n, x: P(n, (x, 13.5, -6), cajas=[
        C((-1.5, -1, -1.5), (3, 4, 3), hombro, clave='brazo'),
        C((-1, 3, -1), (2, 6, 2), pata, clave='pd'),
        C((-1.5, 9, -2), (3, 1, 3), zarpa_l, clave='zarpa', inflar=0.15),
    ])
    pt = lambda n, x: P(n, (x, 12, 5.5), cajas=[
        C((-1.5, 0, -2), (3, 6, 4), piel(0, 2, 7), clave='muslo'),
        C((-1, 6, -0.5), (2, 5, 2), pata, clave='pt'),
        C((-1.5, 11, -1.5), (3, 1, 3), zarpa_l, clave='zarpa', inflar=0.15),
    ])
    return P('root', hijos=[cuerpo, cabeza, pd('right_front_leg', -1.8), pd('left_front_leg', 1.8),
                            pt('right_hind_leg', -1.9), pt('left_hind_leg', 1.9)])
