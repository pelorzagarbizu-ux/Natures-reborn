"""Reno: pardo grisáceo con el cuello y la melena del pecho casi blancos, vientre y anca claros, cara oscura con
hocico peludo gris claro, astas enormes y ramificadas color hueso (con la 'pala' delantera sobre la frente),
pezuñas anchas negras y una colita blanca."""
from modelo import C, P
from comun import *
from pintura import pelaje, mezcla, oscurecer, aclarar, franja_vientre

PARDO = hx('7a6550'); PARDO_OS = hx('5a4a3a'); PARDO_CL = hx('94806a'); CREMA = hx('e8e2d4'); CREMA_OS = hx('cfc6b4')
GRIS = hx('b8b0a2'); CARA = hx('4e4034'); HUESO = hx('d8c9a8'); HUESO_OS = hx('a8966e'); TERCIO = hx('8a7a5c')
SEMILLA = [0]   # variante 1 (rara): nariz roja
ROJO = hx('d81e1e'); ROJO_OS = hx('9a1010'); ROJO_BRILLO = hx('ff8a7a')
PEZUNA = hx('1e1a16'); OJO = hx('0c0a08'); NARIZ = hx('3a3430')


def piel(vientre=2):
    def f(p, cara, r):
        if cara == 'abajo':
            pelaje(p, r, cara, CREMA, CREMA, mechon=0.05)
            return
        pelaje(p, r, cara, PARDO_OS if cara == 'arriba' else PARDO, PARDO_CL, mechon=0.12, densidad=0.3)
        if vientre:
            franja_vientre(p, r, cara, CREMA_OS, vientre)
    return f


def anca(p, cara, r):
    piel(2)(p, cara, r)
    u, v, w, h = r
    if cara == 'detras':   # anca blanca alrededor de la cola
        for x in range(u + 1, u + w - 1):
            for y in range(v + 1, v + h):
                p.put(x, y, CREMA if p.rng.random() > 0.1 else CREMA_OS)


def cuello(p, cara, r):
    pelaje(p, r, cara, CREMA, mezcla(CREMA, GRIS, 0.5), mechon=0.12, densidad=0.35)
    u, v, w, h = r
    if cara == 'arriba':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, mezcla(CREMA, PARDO_CL, 0.4))


def melena(p, cara, r):
    """Melena colgante del pecho: flecos blancos largos."""
    u, v, w, h = r
    for x in range(u, u + w):
        largo = h if (x - u) % 2 == 0 else h - 1 - p.rng.randrange(2)
        for y in range(v, v + h):
            p.put(x, y, (CREMA if p.rng.random() > 0.2 else CREMA_OS) if y - v < largo else TRANSP)


def cabeza_p(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, CARA, PARDO, mechon=0.08)
    if cara in ('lado_a', 'lado_b'):
        x = u + w - 2 if cara == 'lado_a' else u + 1
        p.put(x, v + 1, OJO)
        p.put(x, v + 2, GRIS)      # anillo claro bajo el ojo
    elif cara == 'frente':
        for x in range(u + 1, u + w - 1):
            p.put(x, v, PARDO_CL)


def hocico(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, GRIS, CREMA_OS, mechon=0.1)
    if cara == 'frente' and SEMILLA[0]:
        # nariz roja grande y brillante
        for x in range(u, u + w):
            for y in range(v, v + h - 1):
                borde = x in (u, u + w - 1) or y == v + h - 2
                p.put(x, y, ROJO_OS if borde else ROJO)
        p.put(u + 1, v, ROJO_BRILLO); p.put(u + 1, v + 1, ROJO_BRILLO)
    elif cara == 'frente':
        p.put(u + 1, v + 1, NARIZ); p.put(u + w - 2, v + 1, NARIZ)
        for x in range(u, u + w):
            p.put(x, v + h - 1, CREMA)


def asta(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            c = HUESO if p.rng.random() > 0.18 else TERCIO
            if cara in ('lado_b', 'detras', 'abajo'):
                c = oscurecer(c, 0.12)
            p.put(x, y, c)
    if cara == 'arriba':
        for x in range(u, u + w):
            p.put(x, v, aclarar(HUESO, 0.15))


def pala(p, cara, r):
    """Pala delantera de las astas: plano con borde dentado."""
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            borde = (y == v and (x - u) % 2 == 1)
            p.put(x, y, TRANSP if borde else (HUESO if p.rng.random() > 0.2 else HUESO_OS))


def oreja(p, cara, r):
    pelaje(p, r, cara, PARDO, PARDO_CL)
    u, v, w, h = r
    if cara == 'frente':
        for y in range(v, v + h):
            p.put(u + w // 2, y, CREMA)


def pata(p, cara, r):
    pelaje(p, r, cara, PARDO_OS, PARDO, mechon=0.06)
    u, v, w, h = r
    if cara in ('frente', 'detras', 'lado_a', 'lado_b'):
        for x in range(u, u + w):   # calcetín claro sobre la pezuña
            p.put(x, v + h - 1, CREMA)
            p.put(x, v + h - 2, CREMA_OS if p.rng.random() > 0.4 else CREMA)


def pezuna(p, cara, r):
    p.liso(r, cara, PEZUNA)
    u, v, w, h = r
    if cara == 'frente':
        for y in range(v, v + h):
            p.put(u + w // 2, y, hx('3a342e'))   # pezuña partida


def ASTA(x):
    """Asta en forma de C: sube, se va hacia atrás y vuelve hacia delante arriba, con candiles hacia delante."""
    return [
        C((x, -8, -1), (1, 8, 2), asta, clave='tronco'),
        C((x, -9, -1), (1, 1, 6), asta, clave='viga'),
        C((x, -15, 4), (1, 6, 1), asta, clave='subida'),
        C((x, -16, 0), (1, 1, 5), asta, clave='remate'),
        C((x, -18, 0), (1, 2, 1), asta, clave='punta_alta'),
        C((x, -13, 1), (1, 1, 3), asta, clave='candil'),
        C((x, -14, 1), (1, 1, 1), asta, clave='candil_punta'),
        C((x, -11, 5), (1, 1, 2), asta, clave='punta_tras'),
        C((x, -5, -4), (1, 1, 3), asta, clave='rama_frente'),
    ]


OJOS = dict(modo='lado', iris='c8a050', desde=1)


def modelo():
    cuerpo = P('body', (0, 11, 0), cajas=[
        C((-4, -4, -9), (8, 8, 9), piel()),
        C((-3.8, -3.8, 0), (8, 8, 8), anca, clave='anca'),
    ], hijos=[
        P('tail', (0, -3, 8), (25, 0, 0), cajas=[C((-1, 0, 0), (2, 2, 1), lambda p, c, r: pelaje(p, r, c, CREMA, CREMA))]),
    ])
    cabeza = P('neck', (0, 9, -8), (38, 0, 0), cajas=[C((-2, -9, -2.5), (4, 10, 5), cuello)], hijos=[
        P('mane', (0, -6, -2.6), (-30, 0, 0), cajas=[C((-2, 0, 0), (4, 6, 0), melena)]),
        P('head', (0, -8.5, 0), (-22, 0, 0), cajas=[
            C((-2.5, -3, -5), (5, 5, 6), cabeza_p),
            C((-2, -1.5, -8.5), (4, 4, 4), hocico),
        ], hijos=[
            P('right_ear', (-2.5, -2.5, -0.5), (0, 0, -55), cajas=[C((-0.5, -3, -1), (1, 3, 2), oreja, clave='oreja')]),
            P('left_ear', (2.5, -2.5, -0.5), (0, 0, 55), cajas=[C((-0.5, -3, -1), (1, 3, 2), oreja, clave='oreja')]),
            # astas: tronco que sube y se curva hacia atrás, con puntas hacia delante y la pala sobre la frente
            P('right_antler', (-1.5, -3, -1.5), (-10, 0, -22), cajas=ASTA(-1), hijos=[
                P('right_shovel', (-0.5, -5, -3), (20, 0, 10), cajas=[C((0, -3, -3), (0, 3, 3), pala, clave='pala')])]),
            P('left_antler', (1.5, -3, -1.5), (-10, 0, 22), cajas=ASTA(0)),
        ]),
    ])
    pata_d = lambda n, x, z, y0, largo: P(n, (x, y0, z), cajas=[
        C((-1.5, 0, -1.5), (3, largo - 1, 3), pata, clave='pata%d' % largo),
        C((-1.75, largo - 1, -1.9), (3, 1, 3), pezuna, clave='pezuna'),
    ])
    return P('root', hijos=[cuerpo, cabeza,
                            pata_d('right_front_leg', -2.3, -6.5, 14, 10), pata_d('left_front_leg', 2.3, -6.5, 14, 10),
                            pata_d('right_hind_leg', -2.3, 5.5, 14, 10), pata_d('left_hind_leg', 2.3, 5.5, 14, 10)])
