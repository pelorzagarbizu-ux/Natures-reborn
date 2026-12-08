"""Perezoso de tres dedos: pelaje lanudo gris-pardo con tono verdoso de algas, cara redonda crema con antifaz oscuro
que le da una 'sonrisa', brazos largos con tres garras curvas color hueso. Cuelga boca abajo de las ramas."""
from modelo import C, P
from comun import *
from pintura import pelaje, mezcla, oscurecer, aclarar

PARDO = hx('8b7d68'); PARDO_OS = hx('5f5444'); VERDOSO = hx('7d866a'); CREMA = hx('e5dcc6'); MASCARA = hx('3a2c22')
GARRA = hx('d9cfb4'); GARRA_OS = hx('9e9174'); OJO = hx('0b0806'); NARIZ = hx('2a201a')


def lana(p, cara, r):
    pelaje(p, r, cara, PARDO, PARDO_OS, mechon=0.18, densidad=0.45)
    u, v, w, h = r
    for _ in range(w * h // 5):   # algas en el pelo
        p.put(u + p.rng.randrange(w), v + p.rng.randrange(h), VERDOSO)


def cara_p(p, cara, r):
    u, v, w, h = r
    lana(p, cara, r)
    if cara == 'frente':
        for x in range(u + 1, u + w - 1):
            for y in range(v + 1, v + h):
                p.put(x, y, CREMA)
        for x0, sgn in ((u + 1, 1), (u + w - 2, -1)):   # antifaz alargado hacia atrás
            p.put(x0, v + 2, MASCARA); p.put(x0 + sgn, v + 2, OJO); p.put(x0, v + 3, MASCARA)
        p.put(u + w // 2, v + 3, NARIZ)
        if w > 4:
            p.put(u + w // 2 - 1, v + 3, NARIZ)
        for x in range(u + 1, u + w - 1):   # sonrisa
            p.put(x, v + 4, mezcla(CREMA, MASCARA, 0.4) if x in (u + 1, u + w - 2) else CREMA)


def garra(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, GARRA if (x - u) % 2 == 0 else GARRA_OS)


def modelo():
    cuerpo = P('body', (0, 18, 1), cajas=[
        C((-3, -3, -5), (6, 6, 9), lana),
        C((-3.5, -2, -4), (7, 4, 7), lana, clave='flancos', inflar=0.2),
        C((-3, 2.5, -4), (6, 2, 8), plano_recortado(PARDO, PARDO_OS, 0.6, False), clave='fleco'),
        C((-2.5, -3.6, -3), (5, 1, 6), lana, clave='lomo'),
    ])
    cabeza = P('head', (0, 17, -4), cajas=[
        C((-2.5, -2.5, -4), (5, 5, 4), cara_p),
        C((-3, -3, -3), (6, 2, 3), lana, clave='melena'),
        C((-1, 0.5, -4.6), (2, 1, 1), lambda p, c, r: p.liso(r, c, NARIZ), clave='nariz'),
    ])
    miembro = lambda n, x, y, z: P(n, (x, y, z), cajas=[
        C((-1, 0, -1), (2, 7, 2), lana, clave='brazo'),
        C((-1, 6.5, -2), (2, 1, 2), garra, clave='garra'),
        C((-1, 7, -2.6), (2, 1, 1), garra, clave='punta_garra'),
    ])
    return P('root', hijos=[cuerpo, cabeza,
                            miembro('right_front_leg', -3, 17, -2.5), miembro('left_front_leg', 3, 17, -2.5),
                            miembro('right_hind_leg', -3, 17, 3), miembro('left_hind_leg', 3, 17, 3)])
