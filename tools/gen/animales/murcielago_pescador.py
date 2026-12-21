"""Murciélago pescador: grande y anaranjado, con franja clara en el lomo, labios de bulldog y patas enormes con garras largas."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar, TRANSP

SEMILLA = [0]
BASE = {'EAR_IN': 'd89a8a', 'GARRA': '3a2c22', 'OJO': '0a0808', 'FUR': 'd8984e', 'FUR2': 'c0803a', 'BELLY': 'f0dcb8', 'EAR': 'c8883e', 'NARIZ': 'b8785a', 'MORRO': 'b8785a', 'MEMB': '5a4030', 'MEMB2': '3a281c', 'HUESO': '8a5a34'}
TIPOS = [None] + [{'FUR': '8a8478', 'FUR2': '746e64', 'BELLY': 'cfc8b8', 'EAR': '8a8478', 'MEMB': '4a4640', 'HUESO': '6a665a', 'NARIZ': '8a6a60', 'MORRO': '8a6a60'}, {'FUR': 'b8683a', 'FUR2': '9e5430', 'BELLY': 'e0b88c', 'EAR': 'a85c34', 'MEMB': '5a3626', 'HUESO': '7a4a2c'}, {'FUR': 'e8c890', 'FUR2': 'd6b67c', 'BELLY': 'f8ecd4', 'EAR': 'd8b880', 'MEMB': '8a6a4a', 'MEMB2': '5a4430', 'HUESO': 'a88460'}]


def tipo():
    g = globals()
    d = dict(BASE)
    t = TIPOS[SEMILLA[0] // 13]
    if t:
        d.update(t)
    for k, v in d.items():
        g[k] = hx(v)


def restaurar():
    globals().update({k: hx(v) for k, v in BASE.items()})


def pelo(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            t = (y - v) / max(1, h - 1)
            col = FUR if p.rng.random() > 0.3 else FUR2
            if (x * 2 + y * 3) % 5 == 0:
                col = mezcla(col, FUR2, 0.6)                        # mechones
            if p.rng.random() < 0.09:
                col = aclarar(col, 0.12)
            if cara == 'abajo' or (cara in ('lado_a', 'lado_b', 'frente') and t > 0.6):
                col = mezcla(col, BELLY, 0.8 if cara == 'abajo' else 0.5)
            p.put(x, y, col)


def cara_l(p, cara, r):
    pelo(p, cara, r)
    u, v, w, h = r
    if cara == 'frente':
        p.put(u, v + 1, OJO); p.put(u + w - 1, v + 1, OJO)           # ojos solo de frente
        p.put(u, v, oscurecer(FUR2, 0.3)); p.put(u + w - 1, v, oscurecer(FUR2, 0.3))
        for x in range(u + 1, u + w - 1):
            p.put(x, v + h - 1, mezcla(MORRO, BELLY, 0.3))
    if cara in ('lado_a', 'lado_b'):
        p.put(u + w - 1 if cara == 'lado_a' else u, v + h - 1, MORRO)   # comisura


def morro_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, MORRO if p.rng.random() > 0.25 else aclarar(MORRO, 0.1))


def hoja_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            c = NARIZ if p.rng.random() > 0.2 else oscurecer(NARIZ, 0.15)
            p.put(x, y, c)
    if cara == 'frente' and w >= 3:
        p.put(u + w // 2, v, oscurecer(NARIZ, 0.5))                  # fosa nasal


def oreja_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            c = EAR if p.rng.random() > 0.25 else oscurecer(EAR, 0.12)
            if cara == 'frente' and 0 < x - u < w - 1 or (cara == 'frente' and w <= 2):
                c = EAR_IN if y - v >= 1 else c                      # interior rosado
            if (y - v) % 2 == 1 and p.rng.random() < 0.5:
                c = oscurecer(c, 0.08)                               # pliegues
            if y == v:
                c = oscurecer(c, 0.2)                                # punta
            p.put(x, y, c)


def ala_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, MEMB if p.rng.random() > 0.25 else mezcla(MEMB, MEMB2, 0.3))
    if cara in ('lado_a', 'lado_b'):
        for k in (0.3, 0.65, 1.0):                                   # dedos alargados de la mano
            ex = u + int(round(k * (w - 1)))
            n = max(w, h)
            for i in range(n + 1):
                px = u + int(round((ex - u) * i / n)); py = v + int(round((h - 1) * i / n))
                p.put(px, py, MEMB2)
        for x in range(u, u + w):
            p.put(x, v, HUESO)                                       # brazo en el borde de ataque
    if cara == 'abajo':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, mezcla(MEMB, MEMB2, 0.3))


def hueso_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, HUESO if p.rng.random() > 0.2 else oscurecer(HUESO, 0.15))


def membrana_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, MEMB if p.rng.random() > 0.3 else mezcla(MEMB, MEMB2, 0.35))
    if cara in ('arriba', 'abajo'):
        for y in range(v, v + h):
            p.put(u + w // 2, y, MEMB2)                              # cola dentro de la membrana


def pata_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, mezcla(MEMB, FUR, 0.5) if p.rng.random() > 0.2 else MEMB2)


def garra_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, GARRA)


def modelo():
    tipo()
    cabeza = P('head', (0, 20, -2.5), cajas=[
        C((-1.5, -1.5, -3), (3, 3, 3), cara_l, clave='craneo'),
        C((-1.5, 0.5, -3.4), (3, 1, 1), hoja_l, clave='labio'),
        C((-1.5, 1.5, -3.2), (3, 1, 1), hoja_l, clave='labio2'),
        C((-1.5, 1, -3 + 0.5), (3, 1, 3 - 1), pelo, clave='mejillas'),
    ], hijos=[
        P('beak', (0, 0.5, -3), cajas=[C((-1, -0.5, -1), (2, 1, 1), morro_l, clave='hocico')]),
        P('right_ear', (-1, -1.5, -0.5), (0, 0, -28), cajas=[
            C((-2 + 1, -2, -0.5), (2, 2, 1), oreja_l, clave='oreja'),
            C((-2 + 1.5, -3, -0.5), (1, 1, 1), oreja_l, clave='oreja_m'),
            C((-0.5, -4, -0.5), (1, 1, 1), oreja_l, clave='oreja_t')]),
        P('left_ear', (1, -1.5, -0.5), (0, 0, 28), cajas=[
            C((0, -2, -0.5), (2, 2, 1), oreja_l, clave='oreja'),
            C((0.5, -3, -0.5), (1, 1, 1), oreja_l, clave='oreja_m'),
            C((0.5, -4, -0.5), (1, 1, 1), oreja_l, clave='oreja_t')]),
    ])
    cola = P('tail', (0, 0.5, 2.5), cajas=[
        C((-2, 0, 0), (4, 1, 3), membrana_l, clave='membrana'),
    ])
    cuerpo = P('body', (0, 21, 0), cajas=[
        C((-2, -1.5, -3), (4, 3, 6), pelo, clave='torso'),
        C((-2.5, -1.5, -3), (5, 2, 2), pelo, clave='hombros'),
        C((-2, -2, -1), (4, 1, 3), pelo, clave='lomo'),
        C((-1, 0.5, -3 - 0.5), (2, 2, 1), pelo, clave='pecho'),
    ], hijos=[
        P('right_wing', (-2, -2, -3 + 0.5), cajas=[
            C((-1, 0, 0), (1, 4, 7), ala_l, clave='ala'),
            C((-1.5, 0, 0), (1, 4, 1), hueso_l, clave='brazo'),
            C((-1.5, -1, -0.5), (1, 1, 1), garra_l, clave='pulgar'),
            C((-1.5, -2, 0.5), (1, 2, 1), hueso_l, clave='muneca')],
          hijos=[P('right_wing_tip', (0, 4, 0), (6, 0, 16), cajas=[
            C((-1, 0, 0), (1, 7, 5), ala_l, clave='ala'),
            C((-1.5, 0, 0), (1, 7, 1), hueso_l, clave='brazo')])]),
        P('left_wing', (2, -2, -3 + 0.5), cajas=[
            C((0, 0, 0), (1, 4, 7), ala_l, clave='ala'),
            C((0.5, 0, 0), (1, 4, 1), hueso_l, clave='brazo'),
            C((0.5, -1, -0.5), (1, 1, 1), garra_l, clave='pulgar'),
            C((0.5, -2, 0.5), (1, 2, 1), hueso_l, clave='muneca')],
          hijos=[P('left_wing_tip', (0, 4, 0), (6, 0, -16), cajas=[
            C((0, 0, 0), (1, 7, 5), ala_l, clave='ala'),
            C((0.5, 0, 0), (1, 7, 1), hueso_l, clave='brazo')])]),
        cola,
    ])
    pata = lambda n, x: P(n, (x, 22, 2), cajas=[
        C((-0.5, 0, -0.5), (1, 1, 1), pata_l, clave='tarso'),
        C((-1, 1, -2.5), (2, 1, 3), pata_l, clave='pie'),
        C((-1, 1.5, -3), (1, 1, 1), garra_l, clave='dedo'),
        C((0, 1.5, -3), (1, 1, 1), garra_l, clave='dedo'),
    ])
    return P('root', hijos=[cuerpo, cabeza, pata('right_leg', -1), pata('left_leg', 1)])
