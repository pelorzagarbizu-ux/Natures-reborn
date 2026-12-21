"""Murciélago vampiro común: pequeño y oscuro, nariz plana con almohadillas, orejas cortas y pulgares fuertes."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar, TRANSP

SEMILLA = [0]
BASE = {'EAR_IN': 'b88a86', 'GARRA': 'd8d0c0', 'OJO': '0a0808', 'FUR': '5a5052', 'FUR2': '4a4042', 'BELLY': '8c8280', 'EAR': '5a5052', 'NARIZ': 'a06a68', 'MORRO': '8a6460', 'MEMB': '3a3234', 'MEMB2': '221c1e', 'HUESO': '4a4042'}
TIPOS = [None] + [{'FUR': '7a5640', 'FUR2': '664434', 'BELLY': 'a88a74', 'EAR': '7a5640', 'MEMB': '4a3428', 'HUESO': '5a4030'}, {'FUR': '2a2628', 'FUR2': '1e1a1c', 'BELLY': '4a4446', 'EAR': '2a2628', 'MEMB': '221e20', 'MEMB2': '141012', 'HUESO': '3a3436'}, {'FUR': 'e8dcd8', 'FUR2': 'd6cac6', 'BELLY': 'f4eeea', 'EAR': 'e8dcd8', 'MEMB': 'c0aaa8', 'MEMB2': '9a8684', 'HUESO': 'b09c9a', 'NARIZ': 'e09a98', 'MORRO': 'd08a88', 'OJO': 'b01818'}]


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
    cabeza = P('head', (0, 20, -2), cajas=[
        C((-1.5, -1.5, -3), (3, 3, 3), cara_l, clave='craneo'),
        C((-1, -0.5, -3.6), (2, 1, 1), hoja_l, clave='hoja'),
        C((-1, 0.5, -3.4), (2, 1, 1), hoja_l, clave='almohadilla'),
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
    cola = P('tail', (0, 0.5, 2), cajas=[
        C((-2, 0, 0), (4, 1, 3), membrana_l, clave='membrana'),
    ])
    cuerpo = P('body', (0, 21, 0), cajas=[
        C((-1.5, -1.5, -2.5), (3, 3, 5), pelo, clave='torso'),
        C((-2, -1.5, -2.5), (4, 2, 2), pelo, clave='hombros'),
        C((-1.5, -2, -1), (3, 1, 3), pelo, clave='lomo'),
        C((-1, 0.5, -2.5 - 0.5), (2, 2, 1), pelo, clave='pecho'),
    ], hijos=[
        P('right_wing', (-1.5, -2, -2.5 + 0.5), cajas=[
            C((-1, 0, 0), (1, 4, 6), ala_l, clave='ala'),
            C((-1.5, 0, 0), (1, 4, 1), hueso_l, clave='brazo'),
            C((-1.5, -1, -0.5), (1, 1, 1), garra_l, clave='pulgar'),
            C((-1.5, -2, 0.5), (1, 2, 1), hueso_l, clave='muneca')],
          hijos=[P('right_wing_tip', (0, 4, 0), (6, 0, 16), cajas=[
            C((-1, 0, 0), (1, 6, 4), ala_l, clave='ala'),
            C((-1.5, 0, 0), (1, 6, 1), hueso_l, clave='brazo')])]),
        P('left_wing', (1.5, -2, -2.5 + 0.5), cajas=[
            C((0, 0, 0), (1, 4, 6), ala_l, clave='ala'),
            C((0.5, 0, 0), (1, 4, 1), hueso_l, clave='brazo'),
            C((0.5, -1, -0.5), (1, 1, 1), garra_l, clave='pulgar'),
            C((0.5, -2, 0.5), (1, 2, 1), hueso_l, clave='muneca')],
          hijos=[P('left_wing_tip', (0, 4, 0), (6, 0, -16), cajas=[
            C((0, 0, 0), (1, 6, 4), ala_l, clave='ala'),
            C((0.5, 0, 0), (1, 6, 1), hueso_l, clave='brazo')])]),
        cola,
    ])
    pata = lambda n, x: P(n, (x, 22, 1.5), cajas=[
        C((-0.5, 0, -0.5), (1, 1, 1), pata_l, clave='tarso'),
        C((-0.5, 1, -1.5), (1, 1, 2), pata_l, clave='pie'),
        C((-0.5, 1.5, -2), (1, 1, 1), garra_l, clave='dedo'),
    ])
    return P('root', hijos=[cuerpo, cabeza, pata('right_leg', -1), pata('left_leg', 1)])
