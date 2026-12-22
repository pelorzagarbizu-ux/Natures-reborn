"""León: felino grande color arena con vientre crema, cola con borla oscura; el macho lleva una melena
abundante en capas (rubia por fuera, castaña oscura por dentro) que se oculta en las hembras."""
from modelo import C, P
from comun import *
from pintura import pelaje, mezcla, oscurecer, aclarar
from pinceles2 import degradado_v

ARENA = hx('c99a55'); ARENA_CL = hx('dcb576'); ARENA_OS = hx('a87a3e'); CREMA = hx('ecd9b0')
MEL_FUERA = hx('9a6a2c'); MEL_DENTRO = hx('4e3016'); MEL_CL = hx('c08a40'); NEGRO = hx('241812'); NARIZ = hx('6e3b2e')
OJO = hx('c98f1e'); PUPILA = hx('1a120c')

# Colores de la leona: dorado más claro y uniforme, vientre y morro casi blancos (textura leon_1).
SEMILLA = [0]
# Aspectos: 0 macho dorado, 1 leona (dorado claro), 2 macho de melena negra (Kalahari), 3 león blanco (leucístico, raro)
TIPOS = [None,
         dict(ARENA='d4ab68', ARENA_CL='e6c892', ARENA_OS='a9813f', CREMA='f4ead2'),
         dict(ARENA='bf8f4f', ARENA_CL='d4a566', ARENA_OS='96692f', MEL_FUERA='2a1a10', MEL_DENTRO='140c06', MEL_CL='4a3320'),
         dict(ARENA='efe6d2', ARENA_CL='f8f2e4', ARENA_OS='cdbfa4', CREMA='fffaf0', MEL_FUERA='e6d9bc', MEL_DENTRO='bfae88', MEL_CL='f3ead4',
              NARIZ='c98a80', OJO='6aa0c0')]
BASE = {k: globals()[k] for k in ('ARENA', 'ARENA_CL', 'ARENA_OS', 'CREMA', 'MEL_FUERA', 'MEL_DENTRO', 'MEL_CL', 'NARIZ', 'OJO')}


def tipo():
    g = globals()
    t = TIPOS[SEMILLA[0] // 13]
    for k, v in BASE.items():
        g[k] = hx(t[k]) if t and k in t else v


def piel(vientre=True):
    def f(p, cara, r):
        pelaje(p, r, cara, ARENA if cara != 'abajo' else CREMA, mezcla(ARENA, CREMA, 0.6) if vientre else ARENA_CL,
               mechon=0.08, densidad=0.18)
        u, v, w, h = r
        if cara == 'arriba':
            for x in range(u + w // 2 - 1, u + w // 2 + 1):
                for y in range(v, v + h):
                    if p.rng.random() < 0.5:
                        p.put(x, y, ARENA_OS)
    return f


def cara_leon(p, cara, r):
    pelaje(p, r, cara, ARENA, ARENA_CL, mechon=0.06)
    u, v, w, h = r
    if cara == 'frente':
        for x0 in (u + 1, u + w - 3):
            p.put(x0, v + 3, OJO); p.put(x0 + 1, v + 3, PUPILA)
            p.put(x0, v + 2, ARENA_OS); p.put(x0 + 1, v + 2, ARENA_OS)
        for y in range(v + 1, v + 3):   # entrecejo
            p.put(u + w // 2, y, ARENA_OS)
        for x in range(u + 1, u + w - 1):
            p.put(x, v + h - 1, CREMA)
    elif cara in ('lado_a', 'lado_b'):
        x = u + w - 1 if cara == 'lado_a' else u
        p.put(x, v + 3, OJO)


def hocico(p, cara, r):
    pelaje(p, r, cara, mezcla(ARENA, CREMA, 0.5), CREMA, mechon=0.05)
    u, v, w, h = r
    if cara == 'frente':
        for x in range(u + 1, u + w - 1):
            p.put(x, v, NARIZ)
        p.put(u + w // 2, v + 1, NARIZ)
        for x in (u, u + w - 1):   # puntos de los bigotes
            p.put(x, v + 2, NEGRO)
    elif cara == 'arriba':
        for y in range(v, v + h):
            p.put(u + w // 2, y, ARENA)


def mandibula(p, cara, r):
    pelaje(p, r, cara, CREMA, CREMA, mechon=0.04)
    u, v, w, h = r
    if cara == 'arriba':
        for x in range(u, u + w):
            p.put(x, v, hx('b8504a'))


def melena(p, cara, r):
    u, v, w, h = r
    if cara == 'frente':   # alrededor de la cara: castaño oscuro, el hueco central lo tapa la cara
        pelaje(p, r, cara, MEL_DENTRO, MEL_FUERA, mechon=0.2, densidad=0.4)
    else:
        pelaje(p, r, cara, MEL_FUERA if cara != 'abajo' else MEL_DENTRO, MEL_DENTRO, mechon=0.22, densidad=0.45)
    for _ in range(w * h // 3):
        x, y = u + p.rng.randrange(w), v + p.rng.randrange(h)
        p.put(x, y, MEL_CL if p.rng.random() < 0.4 else MEL_DENTRO)


def oreja(p, cara, r):
    pelaje(p, r, cara, ARENA_OS, ARENA_OS)
    u, v, w, h = r
    if cara == 'detras':
        for x in range(u, u + w):
            p.put(x, v, NEGRO)


def pata(p, cara, r):
    pelaje(p, r, cara, ARENA, mezcla(ARENA, CREMA, 0.5), mechon=0.06)


def zarpa(p, cara, r):
    pelaje(p, r, cara, CREMA, CREMA)
    u, v, w, h = r
    if cara == 'frente':
        for x in range(u, u + w, 2):
            p.put(x, v + h - 1, hx('b9a07a'))


def cola(p, cara, r):
    pelaje(p, r, cara, ARENA, ARENA_CL, mechon=0.06)


def borla(p, cara, r):
    pelaje(p, r, cara, NEGRO, MEL_DENTRO, mechon=0.15, densidad=0.5)


def modelo():
    tipo()
    cuerpo = P('body', (0, 11, 0), cajas=[
        C((-4.5, -4, -10), (9, 9, 9), piel()),
        C((-4, -3.5, -1), (8, 8, 8), piel()),
        C((-4.2, -3.8, 7), (8, 8, 5), piel()),
        C((-4, -4.6, -8), (8, 1, 14), piel(False), clave='lomo'),
    ], hijos=[
        P('mane_body', (0, 0, 0), cajas=[C((-5, -5.5, -11), (10, 5, 8), melena, inflar=0.1)]),
        P('tail', (0, -3, 11.5), (-55, 0, 0), cajas=[C((-0.5, -0.5, 0), (1, 1, 9), cola)], hijos=[
            P('tail_tip', (0, 0, 9), (25, 0, 0), cajas=[C((-1, -1, 0), (2, 2, 3), borla)]),
        ]),
    ])
    cabeza = P('head', (0, 8, -10), cajas=[
        C((-3.5, -3.5, -5), (7, 7, 6), cara_leon),
        C((-2.5, 0, -8), (5, 3, 3), hocico),
        C((-4, 0, -4.5), (1, 3, 3), cara_leon, clave='carrillo'),
        C((3, 0, -4.5), (1, 3, 3), cara_leon, clave='carrillo'),
        C((-3, -3.6, -4.5), (6, 1, 4), cara_leon, clave='frente'),
    ], hijos=[
        P('jaw', (0, 3, -4), cajas=[C((-2, 0, -3.8), (4, 1, 4), mandibula)]),
        P('right_ear', (-2.6, -3.3, -2), cajas=[C((-1, -1.5, -0.5), (2, 2, 1), oreja, clave='oreja')]),
        P('left_ear', (2.6, -3.3, -2), cajas=[C((-1, -1.5, -0.5), (2, 2, 1), oreja, clave='oreja')]),
        P('mane', (0, 0, 0), cajas=[
            C((-6, -6.5, -2.5), (12, 13, 6), melena),
            C((-5, 5, -3.5), (10, 3, 5), melena, clave='barba'),
        ]),
    ])
    pd = lambda n, x: P(n, (x, 15, -7), cajas=[
        C((-1.5, 0, -1.5), (3, 7, 3), pata, clave='pd'),
        C((-2, 7, -2.5), (4, 2, 4), zarpa, clave='zarpa'),
    ])
    pt = lambda n, x: P(n, (x, 14, 9), cajas=[
        C((-2, 0, -2), (4, 5, 4), piel(False), clave='muslo'),
        C((-1.5, 4, -1), (3, 4, 3), pata, clave='pt'),
        C((-2, 8, -1.8), (4, 2, 4), zarpa, clave='zarpa'),
    ])
    return P('root', hijos=[cuerpo, cabeza, pd('right_front_leg', -3), pd('left_front_leg', 3),
                            pt('right_hind_leg', -3), pt('left_hind_leg', 3)])
