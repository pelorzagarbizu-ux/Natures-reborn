"""Piezas comunes de los mamiferos marinos: aletas, cola que ondula en tres tramos y ojos a los lados del morro."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401


def aletas(x, y, z, largo, fondo, grueso, mat, caida=28, atras=18, punta=None):
    """Aletas pectorales; punta=(largo, fondo): segundo tramo articulado."""
    out = []
    for n, s in (('right', -1), ('left', 1)):
        L = (lambda l, d, g, dz, m: B((0 if s > 0 else -l, -g / 2.0, dz), (l, g, d), m))
        hijo = [P(n + '_fin_tip', (s * (largo - .4), 0, fondo * .1), cajas=[L(punta[0], punta[1], grueso * .8, 0, mat)])] if punta else []
        out.append(P(n + '_fin', (s * x, y, z), (0, -s * atras, s * caida), cajas=[L(largo, fondo, grueso, 0, mat)], hijos=hijo))
    return out


def cola(y, z, t1, t2, lobulo, m1, m2, barrido=24, solape=1.0):
    """t1, t2 = (ancho, alto, largo) de los dos tramos; lobulo = (ancho, fondo, grueso) de cada mitad de la aleta."""
    lo, fo, gr = lobulo; f = []
    for n, s in (('right_fluke', -1), ('left_fluke', 1)):
        f.append(P(n, (0, 0, 0), (0, -s * barrido, 0), cajas=[B((-.5 if s > 0 else -lo + .5, -gr / 2.0 - (.03 if s > 0 else 0), 0), (lo, gr, fo), m2), B((lo * .55 if s > 0 else -lo * .55 - lo * .45 - .6, -gr * .4, fo * .45), (lo * .45 + .6, gr * .8, fo * .7), m2)]))
    aleta = P('tail_fin', (0, 0, t2[2] - .75), hijos=f)
    medio = P('tail_mid', (0, .15 * t1[1] * 0, t1[2] - solape), cajas=[BC(0, -t2[1] / 2.0, -.5, t2[0], t2[1], t2[2] + .5, m1)], hijos=[aleta])
    return P('tail', (0, y, z), cajas=[BC(0, -t1[1] / 2.0, -solape, t1[0], t1[1], t1[2] + solape, m1)], hijos=[medio])


def ojos_l(base, iris, linea, fila, sep):
    """Ojos en la cara de delante de la cabeza, bien separados, uno a cada lado del morro."""
    return con_ojos(base, 'dulce', iris, linea, sep - 1, fila)
