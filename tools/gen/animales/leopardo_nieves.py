"""Leopardo de las nieves (v2): gris humo que se aclara hacia el vientre, rosetas grandes abiertas en el cuerpo,
manchas macizas en cabeza y patas, pelaje espeso, zarpas enormes, orejas pequeñas y redondas, ojos verde claro
y una cola larguísima y gruesa que se hace más esponjosa hacia la punta."""
from modelo import C, P
from comun import *
from pintura import pelaje, rosetas, mezcla, oscurecer, aclarar, franja_vientre

LOMO = hx('bdb8ab'); GRIS = hx('d4d0c4'); GRIS_CL = hx('e6e3da'); BLANCO = hx('f5f3ee'); AMARILLO = hx('ddd3b8')
ROSETA = hx('3e3d3b'); CENTRO = hx('a39d90'); MANCHA = hx('4a4946'); OJO = hx('b4ccb0'); PUPILA = hx('1a1a1a')
NARIZ = hx('c09a96'); NARIZ_OS = hx('8e6e6a')
SEMILLA = [0]
# Aspectos: 0 típico gris humo, 1 del Himalaya (amarillento), 2 pálido de invierno (casi blanco), 3 ahumado (muy oscuro, raro)
TIPOS = [None,
         dict(LOMO='c4b48a', GRIS='dccfae', GRIS_CL='ece3c8', AMARILLO='e0cc98', CENTRO='b09a6c'),
         dict(LOMO='dedad2', GRIS='ece9e2', GRIS_CL='f6f4ef', BLANCO='fcfbf8', AMARILLO='ece6d4', ROSETA='6a6864', CENTRO='c8c3b8', MANCHA='78766f'),
         dict(LOMO='8c8a84', GRIS='a8a59e', GRIS_CL='c0bdb4', AMARILLO='aaa38c', ROSETA='262624', CENTRO='6f6b62', MANCHA='2c2b29')]
BASE = {k: globals()[k] for k in ('LOMO', 'GRIS', 'GRIS_CL', 'BLANCO', 'AMARILLO', 'ROSETA', 'CENTRO', 'MANCHA')}


def tipo():
    g = globals()
    t = TIPOS[SEMILLA[0] // 13]
    for k, v in BASE.items():
        g[k] = hx(t[k]) if t and k in t else v


def piel(vientre=2, densidad=9, sem=0):
    def f(p, cara, r):
        if cara == 'abajo':
            pelaje(p, r, cara, BLANCO, BLANCO, mechon=0.04)
            return
        pelaje(p, r, cara, LOMO if cara == 'arriba' else GRIS, mezcla(GRIS, AMARILLO, 0.4), mechon=0.06, densidad=0.3)
        rosetas(p, r, cara, ROSETA, CENTRO, densidad=densidad, semilla=sem, mancha_simple=MANCHA)
        if vientre:
            franja_vientre(p, r, cara, BLANCO, vientre)
    return f


def manchado(p, cara, r):
    """Patas y cabeza: manchas macizas pequeñas, sin rosetas."""
    u, v, w, h = r
    pelaje(p, r, cara, GRIS, GRIS_CL, mechon=0.05)
    if cara == 'abajo':
        return
    for _ in range(max(1, (w * h) // 7)):
        x, y = u + p.rng.randrange(w), v + p.rng.randrange(h)
        p.put(x, y, MANCHA)


def craneo(p, cara, r):
    u, v, w, h = r
    manchado(p, cara, r)
    if cara == 'frente':
        for x0 in (u + 1, u + w - 3):
            p.put(x0, v + 2, OJO); p.put(x0 + 1, v + 2, OJO)
            p.put(x0 + (1 if x0 == u + 1 else 0), v + 2, PUPILA)
            p.put(x0 + (0 if x0 == u + 1 else 1), v + 3, MANCHA)     # lágrima oscura
        for x in range(u + 1, u + w - 1):
            p.put(x, v + h - 1, BLANCO)


def hocico(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, BLANCO, GRIS_CL, mechon=0.04)
    if cara == 'frente':
        p.put(u + w // 2 - 1, v, NARIZ); p.put(u + w // 2, v, NARIZ)
        p.put(u + w // 2, v + 1, NARIZ_OS)
        p.put(u, v + 1, MANCHA); p.put(u + w - 1, v + 1, MANCHA)
    if cara == 'arriba':
        for x in range(u, u + w):
            p.put(x, v, GRIS)


def oreja(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, MANCHA if cara == 'detras' else GRIS, GRIS)
    if cara == 'detras':
        p.put(u + w // 2, v + 1, BLANCO)
    if cara == 'frente':
        for x in range(u, u + w):
            p.put(x, v + h - 1, BLANCO)


def zarpa(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, GRIS_CL, BLANCO, mechon=0.04)
    if cara == 'frente':
        for x in range(u, u + w):
            p.put(x, v + h - 1, CENTRO if (x - u) % 2 else GRIS_CL)


def cola(sem, punta=False):
    def f(p, cara, r):
        u, v, w, h = r
        pelaje(p, r, cara, GRIS, GRIS_CL, mechon=0.07, densidad=0.4)
        if punta:
            for y in range(v, v + h):
                if (y - v) % 3 == 1:
                    for x in range(u, u + w):
                        p.put(x, y, ROSETA if p.rng.random() > 0.15 else MANCHA)
            for x in range(u, u + w):
                p.put(x, v + h - 1, ROSETA)
        else:
            rosetas(p, r, cara, ROSETA, CENTRO, densidad=8, semilla=sem, mancha_simple=MANCHA)
    return f


def modelo():
    tipo()
    cuerpo = P('body', (0, 12.5, 0), cajas=[
        C((-4, -4, -9), (8, 8, 8), piel(2, 9, 1)),             # hombros
        C((-4.3, -4.2, -1), (9, 8, 6), piel(2, 9, 2)),         # tronco
        C((-4, -4.3, 5), (8, 8, 5), piel(2, 9, 3)),            # caderas
        C((-3, 3.5, -6), (6, 1, 10), lambda p, c, r: pelaje(p, r, c, BLANCO, BLANCO)),   # pelo largo del vientre
    ], hijos=[
        P('tail', (0, -2.5, 10), (55, 0, 0), cajas=[C((-1.7, 0, -1.7), (4, 8, 4), cola(4), inflar=-0.2)], hijos=[
            P('tail_mid', (0, 8, 0), (-40, 0, 0), cajas=[C((-1.9, 0, -1.9), (4, 7, 4), cola(5))], hijos=[
                P('tail_tip', (0, 7, 0), (-40, 0, 0), cajas=[C((-2.2, 0, -2.2), (5, 7, 5), cola(6, True), inflar=-0.1)]),
            ]),
        ]),
    ])
    cabeza = P('head', (0, 10, -9), cajas=[
        C((-3.5, -3, -5), (7, 6, 5), craneo),
        C((-4.3, -0.5, -4.5), (1, 4, 3), manchado), C((3.3, -0.5, -4.5), (1, 4, 3), manchado),   # carrillos peludos
        C((-2, 0, -7), (4, 3, 2), hocico),
        C((-5, 1, -6.5), (10, 2, 0), plano_recortado(hx('f8f6f0'), None, 0.3)),
    ], hijos=[
        P('jaw', (0, 3, -5), cajas=[C((-1.5, 0, -2), (3, 1, 2), liso(BLANCO))]),
        P('right_ear', (-2.4, -3, -2), (0, 0, -15), cajas=[C((-1, -1.5, -0.5), (2, 2, 1), oreja, clave='oreja')]),
        P('left_ear', (2.4, -3, -2), (0, 0, 15), cajas=[C((-1, -1.5, -0.5), (2, 2, 1), oreja, clave='oreja')]),
    ])
    pt = lambda n, x, z, tras: P(n, (x, 16, z), cajas=[
        C((-2, -1.5, -2.2 if tras else -2), (4, 5, 5 if tras else 4), manchado, clave='muslo%d' % tras),
        C((-1.5, 3, -1.5), (3, 4, 3), manchado, clave='pata'),
        C((-2.2, 6.5, -3), (4, 1.5, 5), zarpa, clave='zarpa'),
    ])
    return P('root', hijos=[
        cuerpo, cabeza,
        pt('right_front_leg', -2.6, -6, 0), pt('left_front_leg', 2.6, -6, 0),
        pt('right_hind_leg', -2.6, 7, 1), pt('left_hind_leg', 2.6, 7, 1),
    ])
