"""Medusa: campana translúcida en cúpula escalonada con canales radiales, gónadas visibles por dentro, flecos en el borde,
cuatro brazos orales con volantes y cuatro juegos de tentáculos finos de distinto largo. Variantes: luna (lavanda con
anillos rosados), dorada (ortiga de mar, con rayas pardas), de cristal (casi transparente, azul hielo) y carmesí (rara).
Brilla un poco en la oscuridad."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar

SEMILLA = [0]
BASE = dict(CAMP='b8c4f0', CAMP2='d0d8f8', BORDE='8a9ae0', ANILLO='e89ac8', BRAZO='e8a8d0', TENT='8a9ae0', RAYA='8a9ae0', RAYAS='0')
TIPOS = [None,
         dict(CAMP='e8b060', CAMP2='f4cc80', BORDE='b8742c', ANILLO='c85a28', BRAZO='d4743c', TENT='c8602c', RAYA='9a4a18', RAYAS='1'),
         dict(CAMP='c8ecf0', CAMP2='e4f8fa', BORDE='7ec8d8', ANILLO='6ab4e0', BRAZO='a0dcec', TENT='88d0e0', RAYA='a8dce8'),
         dict(CAMP='c0283c', CAMP2='e0485c', BORDE='801828', ANILLO='f08090', BRAZO='a01c30', TENT='701020', RAYA='801828')]
FLAGS = ('RAYAS',)


def tipo():
    g = globals()
    d = dict(BASE)
    t = TIPOS[SEMILLA[0] // 13]
    if t:
        d.update(t)
    for k, v in d.items():
        g[k] = float(v) if k in FLAGS else hx(v)


def restaurar():
    globals().update({k: (float(v) if k in FLAGS else hx(v)) for k, v in BASE.items()})


def campana(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            col = CAMP if p.rng.random() > 0.15 else CAMP2
            if cara in ('lado_a', 'lado_b', 'frente', 'detras'):
                if (x - u) % 3 == 1:
                    col = mezcla(col, BORDE, 0.25)                      # canales radiales
                if RAYAS > 0.5 and (x - u) % 3 == 1:
                    col = RAYA
            p.put(x, y, col)
    if cara in ('lado_a', 'lado_b', 'frente', 'detras'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, BORDE)


def borde(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, BORDE if (cara == 'abajo' or y == v + h - 1 or p.rng.random() > 0.5) else CAMP)


def gonadas(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, CAMP2)
    if cara in ('arriba', 'abajo'):
        cx, cy = u + w / 2, v + h / 2
        for x in range(u, u + w):
            for y in range(v, v + h):
                for ox, oy in ((-1.7, -1.7), (1.7, -1.7), (-1.7, 1.7), (1.7, 1.7)):
                    d = ((x + 0.5 - cx - ox) ** 2 + (y + 0.5 - cy - oy) ** 2) ** 0.5
                    if 0.7 < d < 1.6:
                        p.put(x, y, ANILLO)
    else:
        for x in range(u, u + w):
            p.put(x, v, ANILLO)


def estomago(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, mezcla(ANILLO, CAMP2, 0.45) if p.rng.random() > 0.2 else ANILLO)


def flecos(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, mezcla(CAMP, BORDE, 0.35) if ((x - u) % 3 == 0 and y - v < 2) or ((x - u) % 3 == 1 and y == v) else TRANSP)


def brazo(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            ola = abs(((y - v) % 4) - 1.5) + abs(x - (u + (w - 1) / 2)) * 0.6
            p.put(x, y, BRAZO if ola < 2.2 + (y - v) * 0.02 and (y - v) < h - 1 - (x - u) % 2 else TRANSP)


def hilos(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        largo = h - ((x * 5) % 4) * 2                                   # cada hilo con su largo
        for y in range(v, v + h):
            p.put(x, y, mezcla(TENT, aclarar(TENT, 0.2), (y - v) / h) if (x - u) % 3 == 0 and (y - v) < largo else TRANSP)


def modelo():
    tipo()
    t0 = P('tentacles_0', (0, 0, 0), cajas=[C((-6, 0, -6), (12, 12, 0), hilos, clave='hilos12'), C((-6, 0, 6), (12, 12, 0), hilos, clave='hilos12')])
    t1 = P('tentacles_1', (0, 0, 0), (0, 90, 0), cajas=[C((-6, 0, -6), (12, 10, 0), hilos, clave='hilos10'), C((-6, 0, 6), (12, 10, 0), hilos, clave='hilos10')])
    t2 = P('tentacles_2', (0, 0, 0), (0, 45, 0), cajas=[C((-4, 0, -4), (8, 8, 0), hilos, clave='hilos8'), C((-4, 0, 4), (8, 8, 0), hilos, clave='hilos8')])
    t3 = P('tentacles_3', (0, 0, 0), (0, 135, 0), cajas=[C((-4, 0, -4), (8, 8, 0), hilos, clave='hilos8'), C((-4, 0, 4), (8, 8, 0), hilos, clave='hilos8')])
    a0 = P('arm_0', (0, 0, 0), (0, 0, 0), cajas=[C((-2, 0, 0), (4, 9, 0), brazo, clave='brazo9')])
    a1 = P('arm_1', (0, 0, 0), (0, 90, 0), cajas=[C((-2, 0, 0), (4, 7, 0), brazo, clave='brazo7')])
    a2 = P('arm_2', (0, 0, 0), (0, 45, 0), cajas=[C((-2, 0, 0), (4, 8, 0), brazo, clave='brazo8')])
    a3 = P('arm_3', (0, 0, 0), (0, 135, 0), cajas=[C((-2, 0, 0), (4, 6, 0), brazo, clave='brazo6')])
    body = P('body', (0, 12, 0), cajas=[
        C((-3, -9, -3), (6, 1, 6), campana, clave='c1'),
        C((-5, -8, -5), (10, 1, 10), campana, clave='c2'),
        C((-6, -7, -6), (12, 2, 12), campana, clave='c3'),
        C((-7, -5, -7), (14, 3, 14), campana, clave='c4'),
        C((-4, -4.5, -4), (8, 1, 8), gonadas, clave='gonadas'),
        C((-2, -3.5, -2), (4, 3, 4), estomago, clave='estomago'),
    ], hijos=[P('skirt', (0, -2, 0), cajas=[C((-7, 0, -7), (14, 1, 14), borde, clave='borde'),
                                          C((-6, 1, -6), (12, 2, 12), flecos, clave='flecos')],
                hijos=[t0, t1, t2, t3, a0, a1, a2, a3])])
    return P('root', hijos=[body])
