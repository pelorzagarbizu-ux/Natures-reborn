"""Narval: gris moteado de negro en el lomo y blanco en el vientre, cabeza redonda sin pico, colmillo espiral
larguísimo que sale del labio superior izquierdo, sin aleta dorsal (sólo una cresta baja)."""
from molde4 import *
C_ = {'lomo': '6a6e72', 'vientre': 'e8e8e4', 'corte': 0.5}
def espiral(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, hx('f0ead8') if (x + y) % 3 else hx('c8bca0'))
def modelo():
    raiz = cetaceo(C_, cuerpo=(9, 8, 20), cabeza=(8, 7, 6), cola=(12, 1, 5), aleta=(0, 0, 0), aleta_pecho=(4, 1, 3),
                   dib=[('motas', '2a2e32', ('cuerpo', 'cabeza'))])
    raiz.buscar('head').hijos.append(P('tusk', (-1.5, 1, -6), cajas=[C((-0.5, -0.5, -22), (1, 1, 22), espiral)]))
    return raiz
