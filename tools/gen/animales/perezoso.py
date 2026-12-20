"""Perezoso de tres dedos: pelaje lanudo gris-pardo con algas verdosas, cara redonda crema con antifaz oscuro
que le da una 'sonrisa', brazos largos con tres garras curvas color hueso. Cuelga boca abajo de las ramas.
Variantes: garganta parda, de dos dedos (Linneo), pigmeo y de collar."""
from modelo import C, P
from comun import *
from pintura import pelaje, mezcla, oscurecer, aclarar

SEMILLA = [0]
BASE = dict(PARDO='8b7d68', PARDO_OS='5f5444', VERDOSO='7d866a', CREMA='e5dcc6', MASCARA='3a2c22', DORSO='b9853f',
            GARRA='d9cfb4', GARRA_OS='9e9174', OJO='0b0806', NARIZ='2a201a', MELENA='6a5e4c')
TIPOS = [None,
         dict(PARDO='a89a7c', PARDO_OS='7a6c52', VERDOSO='a2a688', CREMA='efe4c8', MASCARA='8a6e56', DORSO='a89a7c',
              NARIZ='5a4636', MELENA='a89a7c'),
         dict(PARDO='7b7b60', PARDO_OS='4e4e3c', VERDOSO='63884f', CREMA='d6d6b8', MASCARA='2e2a20', DORSO='7b7b60',
              MELENA='6a7258'),
         dict(PARDO='6e5e4a', PARDO_OS='3e3428', VERDOSO='6a705a', CREMA='cbbf9f', MASCARA='2a2018', DORSO='3e3428',
              MELENA='2a2018')]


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


def lana(p, cara, r):
    pelaje(p, r, cara, PARDO, PARDO_OS, mechon=0.18, densidad=0.4)
    u, v, w, h = r
    for _ in range(w * h // 7):   # algas en el pelo
        p.put(u + p.rng.randrange(w), v + p.rng.randrange(h), VERDOSO)


def pecho(p, cara, r):
    pelaje(p, r, cara, mezcla(PARDO, CREMA, 0.3), PARDO, mechon=0.14, densidad=0.3)


def lomo_p(p, cara, r):
    pelaje(p, r, cara, PARDO_OS, PARDO, mechon=0.16, densidad=0.4)
    u, v, w, h = r
    if cara in ('arriba',):
        for x in range(u + 1, u + w - 1):
            for y in range(v + 1, v + h - 1):
                c = mezcla(PARDO_OS, DORSO, 0.5 if (x in (u + 1, u + w - 2) or y in (v + 1, v + h - 2)) else 0.9)
                p.put(x, y, c if p.rng.random() < 0.85 else PARDO)   # mancha dorsal


def melena_p(p, cara, r):
    pelaje(p, r, cara, MELENA, PARDO_OS, mechon=0.2, densidad=0.4)


def cara_p(p, cara, r):
    u, v, w, h = r
    lana(p, cara, r)
    if cara == 'frente':
        for x in range(u + 1, u + w - 1):
            for y in range(v + 1, v + h):
                p.put(x, y, CREMA)
        for x0, sgn in ((u + 1, 1), (u + w - 2, -1)):   # antifaz alargado hacia atras
            p.put(x0, v + 2, MASCARA); p.put(x0 + sgn, v + 2, OJO); p.put(x0, v + 3, MASCARA)
        p.put(u + w // 2, v + 3, NARIZ)
        if w > 4:
            p.put(u + w // 2 - 1, v + 3, NARIZ)
        for x in range(u + 1, u + w - 1):   # sonrisa
            p.put(x, v + 4, mezcla(CREMA, MASCARA, 0.4) if x in (u + 1, u + w - 2) else CREMA)
    elif cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):
            p.put(x, v + 2, mezcla(PARDO, MASCARA, 0.6))   # raya del antifaz hacia la oreja
            if x < u + 2 or x >= u + w - 2:
                p.put(x, v + 3, CREMA)


def hocico_p(p, cara, r):
    p.liso(r, cara, mezcla(CREMA, PARDO, 0.2))


def nariz_p(p, cara, r):
    p.liso(r, cara, NARIZ)


def garra(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, GARRA if y - v < max(1, h - 1) else GARRA_OS)


def mano(p, cara, r):
    pelaje(p, r, cara, PARDO_OS, PARDO, mechon=0.1, densidad=0.3)


def modelo():
    tipo()
    cuerpo = P('body', (0, 16, 1), cajas=[
        C((-3, -3, -5), (6, 6, 9), lana, clave='tronco'),
        C((-3.5, -2, -4), (7, 4, 7), lana, clave='flancos', inflar=0.2),
        C((-3, 2.5, -4), (6, 2, 8), plano_recortado(PARDO, PARDO_OS, 0.6, False), clave='fleco'),
        C((-2.5, -3.8, -4), (5, 1, 7), lomo_p, clave='lomo'),
        C((-2.5, 0.5, -5.2), (5, 3, 1), pecho, clave='pecho'),
        C((-3.8, -2, -5), (1, 4, 3), lana, clave='hombro'),
        C((2.8, -2, -5), (1, 4, 3), lana, clave='hombro'),
        C((-3.8, -2, 1.5), (1, 4, 3), lana, clave='cadera'),
        C((2.8, -2, 1.5), (1, 4, 3), lana, clave='cadera'),
    ])
    cabeza = P('head', (0, 15, -4), cajas=[
        C((-2.5, -2.5, -4), (5, 5, 4), cara_p, clave='craneo'),
        C((-3, -3, -3), (6, 2, 3), melena_p, clave='melena'),
        C((-1.5, 0, -5), (3, 2, 1), hocico_p, clave='hocico'),
        C((-1, 0.2, -5.6), (2, 1, 1), nariz_p, clave='nariz'),
    ])

    def miembro(n, x, y, z, ancho):
        return P(n, (x, y, z), cajas=[
            C((-1.5, 0, -1.5), (3, 4, 3), lana, clave='brazo'),
            C((-1, 3.5, -1), (2, 3, 2), lana, clave='antebrazo'),
            C((-2, 6, -1), (4, 1, 2), mano, clave='mano'),
            C((-2, 7, -1.4), (1, 2, 1), garra, clave='garra'),
            C((-0.5, 7, -1.4), (1, 2, 1), garra, clave='garra'),
            C((1, 7, -1.4), (1, 2, 1), garra, clave='garra'),
        ])
    return P('root', hijos=[cuerpo, cabeza,
                            miembro('right_front_leg', -3, 15, -2.5, 3), miembro('left_front_leg', 3, 15, -2.5, 3),
                            miembro('right_hind_leg', -3, 15, 3, 3), miembro('left_hind_leg', 3, 15, 3, 3)])
