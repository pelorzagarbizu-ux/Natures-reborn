"""Medusa luna: campana translúcida azul lavanda con cuatro anillos rosados en el centro, borde con flecos y
largos tentáculos finos y brazos orales ondulantes. Brilla un poco en la oscuridad."""
from modelo import C, P
from comun import *
from pintura import oscurecer, aclarar
CAMP = hx('b8c4f0'); BORDE = hx('8a9ae0'); ANILLO = hx('e89ac8')
def campana(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, CAMP if p.rng.random() > 0.15 else aclarar(CAMP, 0.12))
    if cara == 'arriba':
        cx, cy = u + w / 2, v + h / 2
        for x in range(u, u + w):
            for y in range(v, v + h):
                for ox, oy in ((-2, -2), (2, -2), (-2, 2), (2, 2)):
                    d = ((x + 0.5 - cx - ox) ** 2 + (y + 0.5 - cy - oy) ** 2) ** 0.5
                    if 0.8 < d < 1.8:
                        p.put(x, y, ANILLO)
    if cara in ('lado_a', 'lado_b', 'frente', 'detras'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, BORDE)
def tentaculo(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, BORDE if (x - u) % 2 == 0 and p.rng.random() > 0.2 else TRANSP)
def brazo(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, ANILLO if abs(((y - v) % 4) - 1.5) + (x - u) % 2 < 2.5 else TRANSP)
def modelo():
    tent = [P('tentacles_%d' % i, (0, 0, 0), (0, i * 90, 0), cajas=[C((-5, 0, -5), (10, 10, 0), tentaculo, clave='tent')]) for i in range(2)]
    brazos = [P('arm_%d' % i, (0, 0, 0), (0, 45 + i * 90, 0), cajas=[C((-2, 0, 0), (4, 8, 0), brazo, clave='brazo')]) for i in range(2)]
    body = P('body', (0, 12, 0), cajas=[C((-6, -6, -6), (12, 6, 12), campana), C((-4, -8, -4), (8, 2, 8), campana, clave='cupula')],
             hijos=[P('skirt', (0, 0, 0), cajas=[C((-6, 0, -6), (12, 2, 12), tentaculo, inflar=0.2)], hijos=tent + brazos)])
    return P('root', hijos=[body])
