"""Tucán: plumaje, babero y pico según la especie. Toco (negro, babero blanco, pico naranja con punta negra), pico iris
(babero amarillo, pico verde, amarillo y rojo), arasarí de collar (verde, pecho amarillo con banda roja, pico crema y
negro) y tucancillo esmeralda (todo verde, cola con punta castaña)."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar
from pinceles2 import plumon
from estilo import mechones
REDONDEAR = False

OJO = hx('0a0a0c')
SEMILLA = [0]
BASE = dict(
    DORSO=('16161a', '0c0c0f', '2a2a32'), CABEZA=('16161a', '0c0c0f', '2a2a32'), BABERO='f4f1e8', BORDE='f2c230', VIENTRE='16161a',
    ROJO='c8261e', PIEL='3b8fe0', PATA='7d8aa3', LINEA='c8261e', COLA_PUNTA='16161a', MANCHA=None, BANDA=None,
    PICO=((0, 'f2c230'), (0.14, 'f6a022'), (0.5, 'ee7d1d'), (0.86, 'd8601a'), (0.88, '16161a'), (1, '16161a')))
TIPOS = [dict(),
         dict(DORSO=('1a1a1e', '0e0e12', '2c2c34'), CABEZA=('1a1a1e', '0e0e12', '2c2c34'), BABERO='f2d020', BORDE='e8e4c0', PIEL='6cb848',
              PATA='3b6fd0', LINEA='3aa0d8',
              PICO=((0, '6aa838'), (0.28, 'a8c838'), (0.55, 'e8c828'), (0.8, 'ee7d1d'), (1, 'c8261e'))),
         dict(DORSO=('2e5a2e', '1c3c1c', '457a45'), CABEZA=('1a1412', '0c0a08', '2c2220'), BABERO='f2d848', BORDE='f2d848', VIENTRE='f2d848',
              ROJO='b02a1e', PIEL='6a8a58', PATA='6a7a6a', LINEA='2a2a2a', COLA_PUNTA='2e5a2e', MANCHA='16161a', BANDA='c8261e',
              PICO=((0, '16161a'), (0.12, '16161a'), (0.2, 'f0e090'), (0.85, 'f6eec4'), (1, '3a3a3a'))),
         dict(DORSO=('2f9a4a', '1c6a30', '4ac068'), CABEZA=('2f9a4a', '1c6a30', '4ac068'), BABERO='3ab8a8', BORDE='4ac0b0', VIENTRE='3ab060',
              ROJO='9a4a28', PIEL='3b8fe0', PATA='6a7a8a', LINEA='2a2a2a', COLA_PUNTA='8a3a22',
              PICO=((0, '16161a'), (0.18, '2a2a2a'), (0.32, 'e8d040'), (0.85, 'c8d848'), (1, '2a2a2a')))]
G = {}


def tipo():
    v = SEMILLA[0] // 13
    d = dict(BASE); d.update(TIPOS[v])
    G.clear(); G.update(d)
    G['v'] = v


def restaurar():
    G.clear()


def c(k):
    x = G[k]
    return hx(x) if isinstance(x, str) else x


def trio(k):
    return tuple(hx(x) for x in G[k])


def grad(t):
    pts = G['PICO']
    for (a, ca), (b, cb) in zip(pts, pts[1:]):
        if t <= b:
            if b - a < 0.02:
                return hx(cb)
            return mezcla(hx(ca), hx(cb), (t - a) / (b - a))
    return hx(pts[-1][1])


def cuerpo_p(p, cara, r):
    b, o, l = trio('DORSO')
    mechones(p, r, b, dens=0.08, luz=0.12)
    u, v, w, h = r
    if cara == 'abajo':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, c('VIENTRE') if p.rng.random() > 0.15 else oscurecer(c('VIENTRE'), 0.15))
        for y in range(v + h - 2, v + h):          # plumas de debajo de la cola
            for x in range(u, u + w):
                p.put(x, y, c('ROJO'))
    elif cara == 'frente':
        for x in range(u, u + w):
            for y in range(v, v + h):
                col = c('BABERO') if p.rng.random() > 0.12 else aclarar(c('BABERO'), 0.1)
                p.put(x, y, col)
            p.put(x, v + h - 1, c('BORDE'))
        if G['MANCHA']:
            p.put(u + w // 2, v + h // 2, c('MANCHA')); p.put(u + w // 2 - 1, v + h // 2, c('MANCHA'))
        if G['BANDA']:
            for x in range(u, u + w):
                p.put(x, v + h - 2, c('BANDA')); p.put(x, v + h - 1, c('BANDA'))
    elif cara in ('lado_a', 'lado_b') and G['v'] != 0:
        for x in range(u, u + w):                  # flanco claro bajo el ala
            p.put(x, v + h - 1, c('VIENTRE') if G['v'] != 1 else b)


def lomo_p(p, cara, r):
    b, o, l = trio('DORSO')
    mechones(p, r, b, dens=0.1, largo=3, luz=0.14)
    u, v, w, h = r
    if cara == 'arriba' and G['v'] in (2, 3):
        for x in range(u, u + w):
            p.put(x, v + h - 1, c('ROJO') if G['v'] == 2 else aclarar(b, 0.15))     # rabadilla
    if cara == 'abajo':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, c('VIENTRE'))


def cabeza_p(p, cara, r):
    b, o, l = trio('CABEZA')
    mechones(p, r, b, dens=0.08, luz=0.12)
    u, v, w, h = r
    babero = c('BABERO') if G['v'] != 2 else b
    if cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, babero)
        x = u + w - 1 if cara == 'lado_a' else u
        for yy in (v, v + 1, v + 2):
            p.put(x, yy, c('PIEL'))                       # la piel de color asoma por el lado, sin ojo
    elif cara == 'frente' and w >= 5:                     # ojos solo en la cara, con su antifaz de color
        for x, d in ((u, 1), (u + w - 1, -1)):
            for yy in (v, v + 1, v + 2):
                p.put(x, yy, c('PIEL'))
            p.put(x, v + 1, OJO)
        for x in range(u, u + w):
            p.put(x, v + h - 1, babero)
    elif cara == 'abajo':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, c('BABERO'))


def pico_f(a, b_):
    """Parte del pico: el color depende de la posición a lo largo (de a a b_) para que las dos piezas casen."""
    def f(p, cara, r):
        u, v, w, h = r
        if cara in ('lado_a', 'lado_b', 'arriba', 'abajo'):
            largo = w if cara in ('lado_a', 'lado_b') else h
            for i in range(largo):
                t = i / max(1, largo - 1)
                if cara in ('lado_a', 'lado_b'):
                    t = 1 - t if cara == 'lado_a' else t     # lado_a: punta a la izquierda
                tt = a + (b_ - a) * t
                col = grad(tt)
                if cara in ('lado_a', 'lado_b'):
                    for y in range(v, v + h):
                        p.put(u + i, y, col if y != v + h - 1 else mezcla(col, c('LINEA'), 0.8))   # línea de la mandíbula
                    p.put(u + i, v, aclarar(col, 0.18))                                            # brillo del cañón
                else:
                    for x in range(u, u + w):
                        p.put(x, v + i, aclarar(col, 0.12) if cara == 'arriba' and x == u + w // 2 else col)
        else:
            col = grad(a) if cara == 'frente' else grad(b_)
            for x in range(u, u + w):
                for y in range(v, v + h):
                    p.put(x, y, col)
    return f


def ala(p, cara, r):
    b, o, l = trio('DORSO')
    plumon(p, r, cara, b, o, mezcla(l, b, 0.5))
    u, v, w, h = r
    if cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):
            if (x - u) % 2 == 0:
                p.put(x, v + h - 1, l)
        for y in range(v, v + h - 1):
            if G['v'] in (2, 3) and y % 2 == v % 2:
                for x in range(u, u + 2):
                    p.put(x, y, o)


def cola(p, cara, r):
    b, o, l = trio('DORSO')
    plumon(p, r, cara, b, o, l)
    u, v, w, h = r
    if cara in ('arriba', 'abajo'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, c('COLA_PUNTA'))
    if cara == 'abajo':
        for x in range(u, u + w):
            p.put(x, v, c('ROJO'))


def pata(p, cara, r):
    p.liso(r, cara, c('PATA'))


def garra(p, cara, r):
    p.liso(r, cara, oscurecer(c('PATA'), 0.35))


def modelo():
    tipo()
    cuerpo = P('body', (0, 18.5, 0), (-15, 0, 0), cajas=[
        C((-3, -2.8, -4), (6, 6, 4), cuerpo_p),                    # pecho redondo con el babero
        C((-2.5, -2.6, 0), (5, 5, 4), lomo_p),                        # lomo
        C((-1.5, -2, 4), (3, 3, 1), lomo_p),                        # rabadilla
    ], hijos=[
        P('tail', (0, -1, 4.5), (25, 0, 0), cajas=[C((-1.5, -0.5, 0), (3, 1, 4), cola), C((-1, -0.5, 4), (2, 1, 2), cola)]),
        P('right_wing', (-2.5, -2, -3), cajas=[C((-1, 0, 0), (1, 4, 6), ala, clave='ala'), C((-1, 1, 6), (1, 3, 4), ala, clave='primarias')]),
        P('left_wing', (2.5, -2, -3), cajas=[C((0, 0, 0), (1, 4, 6), ala, clave='ala'), C((0, 1, 6), (1, 3, 4), ala, clave='primarias')]),
    ])
    cabeza = P('head', (0, 15.2, -4), cajas=[
        C((-2.5, -3, -3), (5, 5, 4), cabeza_p),
        C((-1.5, -3.8, -2), (3, 1, 3), cabeza_p),                   # coronilla
        C((-1, -4.2, 0), (2, 1, 2), cabeza_p),                      # plumas de la nuca
        C((-1.5, -1.5, -0.5), (3, 4, 2.5), cabeza_p),               # cuello: une la cabeza con el pecho
    ], hijos=[P('beak', (0, -0.5, -3), (2, 0, 0), cajas=[
        C((-1, -2, -5), (2, 4, 5), pico_f(0.0, 0.58)),              # base del pico: alto y estrecho
    ], hijos=[P('tip', (0, 0, -5), (5, 0, 0), cajas=[
        C((-1, -1.7, -3), (2, 3, 3), pico_f(0.58, 0.88)),      # punta, algo curvada hacia abajo
        C((-0.5, -1.2, -4), (1, 2, 1), pico_f(0.88, 1.0)),
        C((-0.5, 1.0, -2.8), (1, 1, 2.8), pico_f(0.6, 0.9)),               # mandíbula inferior
    ])])])
    pata_p = lambda n, x: P(n, (x, 21, 0.5), cajas=[
        C((-0.5, 0, -0.5), (1, 3, 1), pata, clave='pata'),
        C((-1, 2.5, -1.8), (1, 1, 2), pata, clave='dedos'), C((0, 2.5, -1.8), (1, 1, 2), pata, clave='dedos'),
        C((-0.5, 2.5, 0.5), (1, 1, 1), pata, clave='dedos'),
        C((-1, 2.9, -2.6), (1, 1, 1), garra, clave='garra'), C((0, 2.9, -2.6), (1, 1, 1), garra, clave='garra'),
    ])
    return P('root', hijos=[cuerpo, cabeza, pata_p('right_leg', -1), pata_p('left_leg', 1)])
