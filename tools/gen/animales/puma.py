"""Puma: leonado liso sin manchas, vientre y garganta blancos, hocico blanco con marca negra en los bigotes,
dorso de las orejas negro, cola larguísima con punta negra, patas traseras muy potentes."""
from molde4 import *
C_ = {'flanco': 'b88a5a', 'lomo': 'a8784a', 'claro': 'c89a6a', 'vientre': 'f0e6d8', 'cara': 'f0e6d8', 'hocico': 'f0e6d8', 'nariz': 'c87868',
      'ojo': 'a88a30', 'pata': 'b88a5a', 'unas': 'e8e0d0', 'cola': 'b88a5a'}
def bigote(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, hx('f0e6d8'), hx('f0e6d8'), mechon=0.03)
    if cara in ('lado_a', 'lado_b', 'frente'):
        for x in range(u, u + w):
            if cara != 'frente' or x in (u, u + w - 1):
                p.put(x, v, hx('2a2018'))
def modelo():
    raiz = cuadrupedo(C_, cuerpo=(6, 7, 16), pata=(3, 11), cabeza=(5, 5, 5), hocico=(3, 2, 2), oreja=(2, 2, 1), orejas_rot=20,
                      punta_oreja='1e1814', cola=('caida', 2, 14), pies='zarpa', mandibula=True,
                      extras_cabeza=[C((-2, 1, -6), (4, 2, 2), bigote, inflar=0.05)])
    raiz.buscar('tail').cajas.append(C((-1, -1, 12), (2, 2, 3), liso('1e1814'), inflar=0.1))
    raiz.buscar('tail').cajas.append(C((-1.5, -1.5, 9), (3, 3, 3), liso('a8784a'), clave='cola_gruesa'))
    raiz.buscar('head').cajas.append(C((-2.5, -0.5, -5.2), (1, 2, 1), liso('1e1814'), clave='lagrimal'))
    raiz.buscar('head').cajas.append(C((1.5, -0.5, -5.2), (1, 2, 1), liso('1e1814'), clave='lagrimal'))
    return raiz
