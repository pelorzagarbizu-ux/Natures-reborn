"""Búho real: plumaje pardo anaranjado con listas y motas oscuras, pecho leonado con rayas verticales negras,
disco facial más claro con el borde oscuro, cejas y penachos (orejas) grandes y oscuros, ojos naranja enormes,
garganta blanca, pico negro ganchudo, patas emplumadas color ante y garras negras."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar
from pinceles2 import plumon

PARDO = hx('8a5e36'); PARDO_OS = hx('5a3a20'); OCRE = hx('c08a4e'); OCRE_CL = hx('d8aa6c'); NEGRO = hx('1e140c')
BLANCO = hx('efe6d4'); NARANJA = hx('f08a14'); NARANJA_CL = hx('ffb030'); PUPILA = hx('050302'); ANTE = hx('d8b888')
PICO = hx('2a2420'); DISC = None
SEMILLA = [0]
STRIAS = [0.55]
# Aspectos: 0 real (pardo anaranjado), 1 nival (blanco con barras grises, sin penachos), 2 cornudo americano (gris pardo, disco rojizo),
# 3 lechuza común (dorada y blanca, cara en forma de corazón, ojos negros, sin penachos)
TIPOS = [None,
         dict(PARDO='ece8e0', PARDO_OS='9a948a', OCRE='f4f0e8', OCRE_CL='fbf9f4', NEGRO='3a3632', BLANCO='ffffff', NARANJA='f2c81c', NARANJA_CL='ffe858', ANTE='f0ece0'),
         dict(PARDO='6e5e4e', PARDO_OS='3e342a', OCRE='a89478', OCRE_CL='c8bca4', NEGRO='2a2018', BLANCO='f4f0e8', NARANJA='f4d020', NARANJA_CL='fff070', ANTE='c8b498', DISC='b87848'),
         dict(PARDO='c8955a', PARDO_OS='8c8e94', OCRE='f4ecdc', OCRE_CL='fbf6ec', NEGRO='3a2a20', BLANCO='ffffff', NARANJA='1c1410', NARANJA_CL='4a4038', ANTE='f0e4cc', PICO='e8d8c0', DISC='fbf8f0')]
STRIAS_T = [0.55, 0.3, 0.55, 0.1]
BASE = {k: globals()[k] for k in ('PARDO', 'PARDO_OS', 'OCRE', 'OCRE_CL', 'NEGRO', 'BLANCO', 'NARANJA', 'NARANJA_CL', 'ANTE', 'PICO')}


def tipo():
    g = globals()
    v = SEMILLA[0] // 13
    t = TIPOS[v]
    for k, val in BASE.items():
        g[k] = hx(t[k]) if t and k in t else val
    g['DISC'] = hx(t['DISC']) if t and 'DISC' in t else g['OCRE_CL']
    STRIAS[0] = STRIAS_T[v]


def variante():
    return SEMILLA[0] // 13


def moteado(base, oscuro, claro):
    def f(p, cara, r):
        u, v, w, h = r
        for x in range(u, u + w):
            for y in range(v, v + h):
                c = base
                q = p.rng.random()
                if q < 0.22:
                    c = oscuro
                elif q < 0.35:
                    c = claro
                if (y - v) % 3 == 0 and p.rng.random() < 0.5:
                    c = oscuro      # listado horizontal
                p.put(x, y, c)
    return f


def plastron(p, cara, r):
    """Pecho: fondo claro con rayas verticales oscuras que llevan barritas laterales (espina de pez)."""
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            c = OCRE_CL if p.rng.random() > 0.2 else OCRE
            p.put(x, y, c)
    if cara in ('frente', 'lado_a', 'lado_b'):
        for x in range(u + 1, u + w, 2):
            for y in range(v + 1, v + h):
                if p.rng.random() < STRIAS[0] + 0.3:
                    p.put(x, y, PARDO_OS if p.rng.random() > 0.3 else NEGRO)
                    if (y - v) % 3 == 1 and x + 1 < u + w and p.rng.random() < STRIAS[0] + 0.2:
                        p.put(x + 1, y, PARDO_OS)       # barrita lateral
        if cara == 'frente':
            for x in range(u, u + w):
                p.put(x, v, BLANCO)                      # garganta blanca


def pecho(p, cara, r):
    u, v, w, h = r
    if cara == 'frente':
        plastron(p, cara, r)
    else:
        moteado(PARDO, PARDO_OS, OCRE)(p, cara, r)
        if cara == 'abajo':
            for x in range(u, u + w):
                for y in range(v, v + h):
                    p.put(x, y, OCRE_CL if p.rng.random() > 0.3 else OCRE)


def cabeza_p(p, cara, r):
    u, v, w, h = r
    moteado(PARDO, PARDO_OS, OCRE)(p, cara, r)


def disco(p, cara, r):
    """Disco facial: plumas claras que irradian de los ojos, con el borde oscuro, ojos grandes y línea clara en medio."""
    u, v, w, h = r
    if cara != 'frente':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, DISC if p.rng.random() > 0.2 else OCRE)
        return
    for x in range(u, u + w):
        for y in range(v, v + h):
            borde = x in (u, u + w - 1)
            c = DISC if p.rng.random() > 0.25 else mezcla(DISC, OCRE, 0.5)
            if (x - u + y - v) % 3 == 0 and p.rng.random() < 0.5:
                c = mezcla(DISC, PARDO_OS, 0.25)          # plumitas radiales
            p.put(x, y, mezcla(DISC, NEGRO, 0.55) if borde else c)
    for x0 in (u + 1, u + w - 3):          # ojos de 2x2 con pupila y brillo
        for dx in range(2):
            for dy in range(2):
                p.put(x0 + dx, v + 1 + dy, NARANJA)
        p.put(x0 + (1 if x0 == u + 1 else 0), v + 2, PUPILA)
        p.put(x0 + (0 if x0 == u + 1 else 1), v + 1, NARANJA_CL)
        for dx in range(2):
            p.put(x0 + dx, v, PARDO_OS if variante() != 3 else mezcla(DISC, PARDO_OS, 0.3))     # ceja
    for y in range(v, v + h):               # línea clara entre los ojos
        p.put(u + w // 2, y, BLANCO if y < v + 3 else DISC)
    for x in range(u + 1, u + w - 1):
        p.put(x, v + h - 1, BLANCO if variante() != 3 else DISC)
    if variante() == 3:                     # cara en forma de corazón: esquinas recortadas
        for x, y in ((u, v), (u + w - 1, v), (u, v + h - 1), (u + w - 1, v + h - 1)):
            p.put(x, y, TRANSP)


def ceja(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, PARDO_OS if p.rng.random() > 0.3 else NEGRO)


def penacho(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            if variante() in (1, 3):
                p.put(x, y, TRANSP)          # nival y lechuza no tienen penachos
            else:
                p.put(x, y, PARDO_OS if p.rng.random() > 0.3 else NEGRO)
    if cara == 'frente' and variante() not in (1, 3):
        for y in range(v, v + h):
            p.put(u, y, OCRE)


def pico(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, PICO if y < v + h - 1 else oscurecer(PICO, 0.3))


def ala(p, cara, r):
    u, v, w, h = r
    moteado(PARDO, PARDO_OS, OCRE)(p, cara, r)
    if cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):          # remeras con barras
            if (x - u) % 2 == 0:
                for y in range(v + h // 2, v + h):
                    p.put(x, y, OCRE if (y - v) % 2 else PARDO_OS)


def remeras(p, cara, r):
    """Plumas de vuelo: franjas verticales barradas, con la punta más oscura."""
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            c = PARDO if (x - u) % 2 == 0 else mezcla(PARDO, PARDO_OS, 0.45)
            if (y - v) % 3 == 1:
                c = OCRE if variante() != 1 else mezcla(PARDO, PARDO_OS, 0.35)       # barras claras cruzando
            if y == v + h - 1:
                c = PARDO_OS
            if p.rng.random() < 0.06:
                c = aclarar(PARDO, 0.12)
            p.put(x, y, c)


def cola(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            c = PARDO_OS if (y - v) % 2 == 0 else OCRE
            if variante() == 1:
                c = mezcla(OCRE, PARDO_OS, 0.45) if (y - v) % 2 == 0 else OCRE
            if x == u + w // 2:
                c = aclarar(c, 0.1)
            p.put(x, y, c)


def pata(p, cara, r):
    """Pantalón de plumas ante, más claro y con flecos en el borde inferior."""
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            c = ANTE if p.rng.random() > 0.2 else OCRE_CL
            if y == v + h - 1 and (x - u) % 2 == 0:
                c = aclarar(ANTE, 0.1)
            p.put(x, y, c)


def garra(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, ANTE if p.rng.random() > 0.15 else oscurecer(ANTE, 0.12))


def uña(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, hx('4a3a2a') if variante() != 1 else hx('3a3632'))


def modelo():
    tipo()
    cuerpo = P('body', (0, 18, 0), (-12, 0, 0), cajas=[
        C((-3, -4, -2.5), (6, 4, 5), pecho),                                  # hombros
        C((-2.5, 0, -2), (5, 3, 4), pecho),                                   # barriga
        C((-2, 3, -1.5), (4, 1, 3), pecho),                                   # rabadilla
        C((-2, -3.5, -3), (4, 5, 1), plastron),                               # plastrón: pecho ligeramente saliente
    ], hijos=[
        P('right_wing', (-3, -3.5, -1), (0, 0, 0), cajas=[
            C((-1, 0, -1), (1, 7, 5), ala, clave='ala'),
            C((-2, 0, -1), (1, 4, 4), moteado(PARDO, PARDO_OS, OCRE), clave='ala'),        # cobertoras
            C((-1, 7, 0), (1, 3, 4), remeras, clave='ala'),                                # remeras que cuelgan
        ]),
        P('left_wing', (3, -3.5, -1), (0, 0, 0), cajas=[
            C((0, 0, -1), (1, 7, 5), ala, clave='ala'),
            C((1, 0, -1), (1, 4, 4), moteado(PARDO, PARDO_OS, OCRE), clave='ala'),
            C((0, 7, 0), (1, 3, 4), remeras, clave='ala'),
        ]),
        P('tail', (0, 3.5, 2.5), (35, 0, 0), cajas=[C((-2, 0, -0.5), (4, 4, 1), cola), C((-2.5, 3, -0.5), (5, 1, 1), cola)]),
    ])
    cabeza = P('head', (0, 14, -0.5), cajas=[
        C((-3.5, -5, -2.5), (7, 5, 5), cabeza_p),
        C((-3.5, -4.5, -3), (7, 4, 1), disco),                                # disco facial, con los ojos
        C((-3.5, -5.3, -3), (7, 1, 1), ceja),                                 # cejas
        C((-2.5, -0.5, -3), (5, 1, 1), plastron),                             # gorguera bajo el pico
    ], hijos=[
        P('beak', (0, -2, -2.5), cajas=[C((-0.5, 0, -1.5), (1, 2, 1), pico)]),
        P('right_tuft', (-2.2, -5, -0.5), (-10, 0, -20), cajas=[C((-0.5, -3, -1), (1, 3, 2), penacho, clave='penacho')]),
        P('left_tuft', (2.2, -5, -0.5), (-10, 0, 20), cajas=[C((-0.5, -3, -1), (1, 3, 2), penacho, clave='penacho')]),
    ])
    pata_p = lambda n, x: P(n, (x, 21, 0), cajas=[
        C((-1, 0, -1), (2, 2, 2), pata, clave='pata'),
        C((-1.7, 2, -2.2), (1, 1, 3), garra, clave='garra'), C((-0.5, 2, -2.2), (1, 1, 3), garra, clave='garra'),
        C((0.7, 2, -2.2), (1, 1, 3), garra, clave='garra'),
        C((-1.7, 2, -3.2), (1, 1, 1), uña, clave='uña'), C((-0.5, 2, -3.2), (1, 1, 1), uña, clave='uña'), C((0.7, 2, -3.2), (1, 1, 1), uña, clave='uña'),
    ])
    return P('root', hijos=[cuerpo, cabeza, pata_p('right_leg', -1.5), pata_p('left_leg', 1.5)])
