"""Gorila de llanura (espalda plateada): enorme, pelaje negro con lomo gris plateado, pecho y cara de piel oscura
sin pelo, cresta sagital, arcos de las cejas marcados, brazos larguísimos y anda sobre los nudillos."""
from modelo import C, P
from comun import *
from pintura import pelaje, mezcla, oscurecer, aclarar

NEGRO = hx('1d1c1f'); NEGRO_CL = hx('2f2d33'); PLATA = hx('aaa59d'); PLATA_OS = hx('7c7872'); PIEL = hx('2c2726')
PIEL_CL = hx('423a38'); OJO = hx('3a2410'); BRILLO = hx('d0b38a')


def pelo(plateado=False):
    def f(p, cara, r):
        pelaje(p, r, cara, NEGRO_CL, NEGRO, mechon=0.15, densidad=0.35)
        u, v, w, h = r
        if plateado and PLATEADO[0] and cara in ('arriba', 'lado_a', 'lado_b', 'detras'):
            hasta = h if cara == 'arriba' else max(2, h // 3)
            for x in range(u, u + w):
                for y in range(v, v + hasta):
                    if p.rng.random() < 0.85 - 0.4 * ((y - v) / max(1, hasta)):
                        p.put(x, y, PLATA if p.rng.random() > 0.3 else PLATA_OS)
    return f


def pecho(p, cara, r):
    pelo()(p, cara, r)
    u, v, w, h = r
    if cara == 'frente':   # pectorales de piel desnuda
        for x in range(u + 2, u + w - 2):
            for y in range(v + 1, v + h // 2 + 1):
                p.put(x, y, PIEL if p.rng.random() > 0.15 else PIEL_CL)
        for y in range(v + 1, v + h // 2 + 1):
            p.put(u + w // 2, y, NEGRO)


def cara_g(p, cara, r):
    pelo()(p, cara, r)
    u, v, w, h = r
    if cara == 'frente':
        for x in range(u + 1, u + w - 1):
            for y in range(v + 2, v + h):
                p.put(x, y, PIEL if p.rng.random() > 0.1 else PIEL_CL)
        for x in range(u + 1, u + w - 1):
            p.put(x, v + 2, NEGRO)          # arco de las cejas
        for x0 in (u + 2, u + w - 3):
            p.put(x0, v + 3, OJO); p.put(x0, v + 4, PIEL_CL)
            p.put(x0 + (1 if x0 < u + w // 2 else -1), v + 3, BRILLO) if False else None


def hocico(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, PIEL if p.rng.random() > 0.12 else PIEL_CL)
    if cara == 'frente':
        p.put(u + 1, v, NEGRO); p.put(u + w - 2, v, NEGRO)   # fosas nasales anchas
        for x in range(u + 1, u + w - 1):
            p.put(x, v + h - 1, hx('151214'))


def mano(p, cara, r):
    pelo()(p, cara, r)
    u, v, w, h = r
    if cara in ('abajo', 'frente'):
        for x in range(u, u + w):
            for y in range(v + (h - 2 if cara == 'frente' else 0), v + h):
                p.put(x, y, PIEL)
        if cara == 'frente':
            for x in range(u, u + w, 2):
                p.put(x, v + h - 2, NEGRO)


def pie(p, cara, r):
    mano(p, cara, r)


OJOS = dict(modo='frente', iris='b08038', desde=1, fila=2, brillo=True)


SEMILLA = [0]
PLATEADO = [True]
# pelo oscuro, pelo claro, frente/cresta, ¿lomo plateado?
TIPOS = [('1d1c1f', '2f2d33', None, True),       # de montaña, espalda plateada
         ('3d332d', '574a40', '7a4028', True),   # de llanura occidental: pardo grisáceo y frente rojiza
         ('1a181a', '2a272c', None, False)]      # joven o hembra: espalda negra


def modelo():
    global NEGRO, NEGRO_CL
    o, c, frente, PLATEADO[0] = TIPOS[SEMILLA[0] // 13]
    NEGRO, NEGRO_CL = hx(o), hx(c)

    def cresta(p, cara, r):
        if frente:
            pelaje(p, r, cara, hx('8d4c30'), hx(frente), mechon=0.15, densidad=0.35)
        else:
            pelo()(p, cara, r)
    cuerpo = P('body', (0, 11, 2), (-18, 0, 0), cajas=[
        C((-6, -7, -8), (12, 13, 9), pecho),
        C((-5, -6, 1), (10, 10, 5), pelo(True), clave='lomo_bajo'),
        C((-5.5, -8.5, -7), (11, 2, 12), pelo(True), clave='espalda'),
        C((-4.5, 1, -7), (9, 5, 7), pelo(), clave='barriga'),
        C((-6.5, -9, -8), (13, 3, 5), pelo(True), clave='trapecios'),
    ])
    cabeza = P('head', (0, 5, -6.5), cajas=[
        C((-3.5, -4, -5), (7, 8, 6), cara_g),
        C((-2, -6, -3), (4, 2, 4), cresta, clave='cresta'),
        C((-2.5, 0, -6.5), (5, 4, 2), hocico),
        C((-3.5, -3, -5.6), (7, 1, 1), lambda p, c, r: p.liso(r, c, NEGRO), clave='ceja'),
        C((-1.5, 0.3, -7.3), (3, 2, 1), hocico, clave='nariz'),
        C((-4.2, -1, -2.5), (1, 2, 2), cara_g, clave='oreja'),
        C((3.2, -1, -2.5), (1, 2, 2), cara_g, clave='oreja'),
        C((-2.5, 3.6, -6), (5, 1, 3), hocico, clave='menton'),
    ])
    brazo = lambda n, x: P(n, (x, 4, -4), cajas=[
        C((-2, -1, -2), (4, 10, 4), pelo(True), clave='hombro'),
        C((-2, 9, -2), (4, 9, 4), pelo(), clave='antebrazo'),
        C((-2, 18, -2.5), (4, 2, 5), mano, clave='mano'),
        C((-2.3, 17, -3), (5, 2, 2), mano, clave='nudillos'),
    ])
    pierna = lambda n, x: P(n, (x, 15, 6), cajas=[
        C((-2, 0, -2), (4, 5, 4), pelo(), clave='muslo'),
        C((-2, 5, -1.5), (4, 3, 3), pelo(), clave='espinilla'),
        C((-2, 8, -3), (4, 1, 5), pie, clave='pie'),
    ])
    return P('root', hijos=[cuerpo, cabeza, brazo('right_arm', -7), brazo('left_arm', 7),
                            pierna('right_leg', -3.5), pierna('left_leg', 3.5)])
