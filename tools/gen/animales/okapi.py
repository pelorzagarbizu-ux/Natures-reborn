"""Okapi: cuerpo marrón chocolate casi rojizo, patas y ancas con rayas blancas de cebra, tobillos blancos,
cara clara crema, orejas grandes, osiconos cortos con piel y cuello algo largo."""
from molde4 import *
C_ = {'flanco': '4a2418', 'lomo': '3a1a12', 'claro': '5a2c1e', 'vientre': '3a1c14', 'cara': 'e8dcc4', 'hocico': '2a1a14',
      'pata': 'f0e8dc', 'pezuna': '201814'}
def rayas(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, hx('f2ecdf'), hx('e4d8c4'), mechon=0.05)
    if cara not in ('arriba', 'abajo'):
        for y in range(v, v + h - 3):
            if (y - v) % 3 != 2:
                for x in range(u, u + w):
                    p.put(x, y, hx('2e1610'))
def modelo():
    raiz = cuadrupedo(C_, cuerpo=(9, 10, 18), pata=(3, 13), cuello=(5, 9, 5, -30), cabeza=(5, 6, 6), hocico=(4, 3, 4),
                      oreja=(3, 5, 1), orejas_rot=35, interior_oreja='d8c8b0', cola=('normal', 1, 9),
                      dib=[('rayas_h', '1e0e0a', ('pata',))], dib_cabeza=[], inclinacion=-4,
                      extras_cabeza=[C((-2, -4, -3), (1, 2, 1), liso('3a1a12'), clave='osicono'), C((1, -4, -3), (1, 2, 1), liso('3a1a12'), clave='osicono')],
                      extras_cuerpo=[C((-4.6, 0, 4), (9.2, 5, 5), rayas, inflar=0.1)])
    raiz.buscar('head').hijos.append(P('tongue', (0, 1.5, -9.5), cajas=[C((-0.5, 0, -4), (1, 1, 4), liso('3a3048'))]))
    return raiz

# ojos bien visibles (2x2 con brillo)
OJOS = dict(modo='lado', iris='8a5a2a', desde=1, fila=1, brillo=True)
