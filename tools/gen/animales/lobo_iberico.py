"""Lobo ibérico (Canis lupus signatus): más esbelto que el lobo común, pelaje pardo grisáceo con tonos leonados, manto
oscuro en el lomo, labios y garganta claros, rayas negras en las patas delanteras (de ahí 'signatus'), mancha oscura en
la base de la cola y punta negra, ojos ámbar, orejas tiesas con borde oscuro y gorguera de pelo en cuello y mejillas.
Variantes: común pardo grisáceo, leonado rojizo, gris frío y negro (raro)."""
from modelo import C, P
from comun import *
from pintura import pelaje, mezcla, oscurecer, aclarar

SEMILLA = [0]
BASE = dict(FLANCO='8a7a64', LOMO='4a4036', CLARO='b4a488', VIENTRE='d8ccb8', CARA='9a8a72', LABIO='e8e0d0', NARIZ='141210',
            IRIS='d49a30', RAYA='1e1a16', COLA='6a5c4c', PUNTA='1e1a16', GORG='a89878', OREJA='7a6a56')
TIPOS = [None,
         dict(FLANCO='a8814f', LOMO='5e402a', CLARO='cfa874', VIENTRE='ead8b8', CARA='b08c5c', GORG='c8a070', COLA='8a6a44', OREJA='8a6038', IRIS='d8a030'),
         dict(FLANCO='84847f', LOMO='3e3e40', CLARO='a6a6a0', VIENTRE='d4d2cc', CARA='96968f', GORG='a8a8a2', COLA='64645f', OREJA='6a6a66', IRIS='c8a838'),
         dict(FLANCO='2e2a28', LOMO='181615', CLARO='3e3836', VIENTRE='4a4442', CARA='34302e', LABIO='4a4442', GORG='3a3532', COLA='24201e',
              OREJA='22201e', RAYA='100e0d', PUNTA='0e0c0b', IRIS='e0b030')]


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


def cuerpo_l(p, cara, r):
    u, v, w, h = r
    if cara == 'arriba':
        pelaje(p, r, cara, mezcla(LOMO, FLANCO, 0.35), FLANCO, mechon=0.08, densidad=0.3)
    elif cara == 'abajo':
        pelaje(p, r, cara, VIENTRE, CLARO, mechon=0.06)
    else:
        pelaje(p, r, cara, FLANCO, mezcla(FLANCO, CLARO, 0.5), mechon=0.08, densidad=0.3)
        for x in range(u, u + w):                       # el vientre aclara
            if p.rng.random() < 0.65:
                p.put(x, v + h - 1, mezcla(CLARO, VIENTRE, 0.5))


def manto(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, LOMO, mezcla(LOMO, FLANCO, 0.4), mechon=0.1, densidad=0.35)
    for x in range(u, u + w):
        for y in range(v, v + h):
            if p.rng.random() < 0.18:
                p.put(x, y, oscurecer(LOMO, 0.25))


def gorguera(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, GORG, mezcla(GORG, CLARO, 0.5), mechon=0.1, densidad=0.4)
    if cara in ('frente', 'lado_a', 'lado_b', 'detras'):
        for x in range(u, u + w):
            if p.rng.random() < 0.55:
                p.put(x, v + h - 1, oscurecer(GORG, 0.15))


def garganta(p, cara, r):
    pelaje(p, r, cara, VIENTRE, mezcla(VIENTRE, CLARO, 0.5), mechon=0.08, densidad=0.3)


def craneo(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, CARA if cara != 'arriba' else mezcla(CARA, LOMO, 0.4), mezcla(CARA, CLARO, 0.4), mechon=0.06)
    if cara == 'frente':
        for x0, x1 in ((u, u + 1), (u + w - 1, u + w - 2)):       # ojo ámbar: borde oscuro fuera, iris dentro
            p.put(x0, v + 2, RAYA); p.put(x1, v + 2, IRIS)
            p.put(x0, v + 1, oscurecer(CARA, 0.3)); p.put(x1, v + 1, oscurecer(CARA, 0.3))
            p.put(x1, v + 3, RAYA)
        p.put(u + 2, v + 2, NARIZ); p.put(u + w - 3, v + 2, NARIZ)   # pupilas
        p.put(u + w // 2, v, mezcla(CARA, LOMO, 0.5)); p.put(u + w // 2 - 1, v, mezcla(CARA, LOMO, 0.5))
    elif cara in ('lado_a', 'lado_b'):
        d = 1 if cara == 'lado_a' else -1
        xf = u + w - 1 if cara == 'lado_a' else u
        p.put(xf - d, v + 2, IRIS); p.put(xf - 2 * d, v + 2, IRIS)
        p.put(xf, v + 2, IRIS); p.put(xf - 3 * d, v + 2, RAYA); p.put(xf - d, v + 1, oscurecer(CARA, 0.3)); p.put(xf - d, v + 3, RAYA)


def hocico(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, mezcla(CARA, CLARO, 0.5), mezcla(CARA, CLARO, 0.7), mechon=0.04)
    if cara == 'frente':
        for x in range(u, u + w):
            p.put(x, v + h - 1, LABIO)
        p.put(u + w // 2, v + 1, oscurecer(CARA, 0.2))
    if cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, LABIO)                              # labios claros
            p.put(x, v + h - 2, mezcla(LABIO, CARA, 0.4))
    if cara == 'arriba':
        for y in range(v, v + h):
            p.put(u + w // 2, y, oscurecer(CARA, 0.3))               # línea oscura del puente


def oreja(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, OREJA, CARA, mechon=0.05)
    if cara == 'frente':
        for x in range(u, u + w):
            for y in range(v + 1, v + h):
                p.put(x, y, mezcla(VIENTRE, OREJA, 0.3))
    if cara in ('frente', 'detras', 'arriba'):
        for x in range(u, u + w):
            p.put(x, v, RAYA)                                        # borde oscuro


def muslo(p, cara, r):
    pelaje(p, r, cara, FLANCO, mezcla(FLANCO, CLARO, 0.4), mechon=0.08)


def pata_d(p, cara, r):
    """Pata delantera: pardo claro y raya negra por delante (marca del lobo ibérico)."""
    u, v, w, h = r
    pelaje(p, r, cara, mezcla(FLANCO, CLARO, 0.6), CLARO, mechon=0.06)
    if cara == 'frente':
        for y in range(v, v + h - 1):
            p.put(u + w // 2, y, RAYA)


def pata_t(p, cara, r):
    pelaje(p, r, cara, mezcla(FLANCO, CLARO, 0.6), CLARO, mechon=0.06)


def pie(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, mezcla(CLARO, FLANCO, 0.5), CLARO, mechon=0.04)
    if cara == 'frente':
        for x in range(u, u + w, 2):
            p.put(x, v + h - 1, RAYA)


def cola(parte):
    def f(p, cara, r):
        u, v, w, h = r
        if parte == 'punta':
            pelaje(p, r, cara, PUNTA, oscurecer(PUNTA, 0.1), mechon=0.08, densidad=0.4)
        else:
            pelaje(p, r, cara, COLA, mezcla(COLA, FLANCO, 0.5), mechon=0.1, densidad=0.4)
            if parte == 'base' and cara in ('arriba', 'lado_a', 'lado_b', 'detras', 'frente'):
                for x in range(u, u + w):                       # mancha oscura en la raíz de la cola
                    for y in range(v, v + max(1, h // 3)):
                        if p.rng.random() < 0.8:
                            p.put(x, y, mezcla(COLA, LOMO, 0.8))
    return f


def modelo():
    tipo()
    cuerpo = P('body', (0, 12.5, 0), cajas=[
        C((-3, -3, -8), (6, 7, 7), cuerpo_l, clave='pecho'),
        C((-2.5, -2.8, -1), (5, 6, 6), cuerpo_l, clave='cintura'),
        C((-3, -3, 5), (6, 6, 4), cuerpo_l, clave='grupa'),
        C((-1.5, -3.8, -7), (3, 1, 15), manto, clave='manto'),
        C((-3.7, -4.3, -9.5), (7, 8, 4), gorguera, clave='gorguera'),
        C((-2.5, 3, -9.2), (5, 2, 3), garganta, clave='pechera'),
        C((-3.5, -1, 4.5), (1, 5, 4), muslo, clave='anca'), C((2.5, -1, 4.5), (1, 5, 4), muslo, clave='anca'),
    ], hijos=[
        P('tail', (0, -2.5, 9), (35, 0, 0), cajas=[
            C((-1.5, 0, -1.5), (3, 5, 3), cola('base'), clave='cola1'),
            C((-2, 4, -2), (4, 6, 4), cola('media'), clave='cola2'),
            C((-1.5, 9, -1.5), (3, 3, 3), cola('punta'), clave='cola3'),
        ]),
    ])
    cabeza = P('head', (0, 9.5, -9.5), cajas=[
        C((-3, -3, -5), (6, 5, 5), craneo, clave='craneo'),
        C((-4, -1, -4), (1, 4, 3), gorguera, clave='mejilla'), C((3, -1, -4), (1, 4, 3), gorguera, clave='mejilla'),
        C((-1.5, -0.5, -10), (3, 2, 5), hocico, clave='hocico'),
        C((-1, -0.8, -10.3), (2, 1, 1), color(NARIZ), clave='trufa'),
        C((-2, -2.5, -0.5), (4, 5, 4), gorguera, clave='nuca'),
    ], hijos=[
        P('jaw', (0, 1.5, -5), cajas=[C((-1.5, 0, -4.8), (3, 1, 5), liso(LABIO), clave='mandibula')]),
        P('right_ear', (-2.2, -3, -1.5), (0, 0, -8), cajas=[C((-1.5, -4, -0.5), (3, 4, 1), oreja, clave='oreja')]),
        P('left_ear', (2.2, -3, -1.5), (0, 0, 8), cajas=[C((-1.5, -4, -0.5), (3, 4, 1), oreja, clave='oreja')]),
    ])
    pt = lambda n, x, z, pata: P(n, (x, 15.5, z), cajas=[
        C((-1.5, -1, -1.5), (3, 4, 3), muslo, clave='muslo'),
        C((-1, 2.5, -1), (2, 5, 2), pata, clave='pata_' + ('d' if pata is pata_d else 't')),
        C((-1.5, 7, -2), (3, 1, 3), pie, clave='pie'),
    ])
    return P('root', hijos=[
        cuerpo, cabeza,
        pt('right_front_leg', -2.2, -6, pata_d), pt('left_front_leg', 2.2, -6, pata_d),
        pt('right_hind_leg', -2.2, 6.5, pata_t), pt('left_hind_leg', 2.2, 6.5, pata_t),
    ])
