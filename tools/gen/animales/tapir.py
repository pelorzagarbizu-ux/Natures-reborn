"""Tapir malayo: mitad delantera y patas negras, manta blanca en el lomo y el anca, trompa móvil corta,
orejas redondas con borde blanco y ojos pequeños."""
from molde4 import *
C_ = {'flanco': '1c1a1c', 'lomo': '1c1a1c', 'claro': '2a282a', 'vientre': '161416', 'hocico': '262426', 'nariz': '0c0a0c', 'pezuna': '141214'}
def manta(p, cara, r):
    pelaje(p, r, cara, hx('ece8e2'), hx('d8d4cc'), mechon=0.04)
def modelo():
    raiz = cuadrupedo(C_, cuerpo=(10, 10, 18), pata=(3, 8), cabeza=(6, 7, 7), hocico=(4, 3, 3), oreja=(3, 3, 1), orejas_rot=15,
                      punta_oreja='e8e4dc', cola=('normal', 1, 2), muslo=True, pies='zarpa',
                      extras_cuerpo=[C((-5, -5, -2), (10, 7, 10), manta, inflar=0.15)], dib=[])
    cab = raiz.buscar('head')
    cab.hijos.append(P('trunk', (0, 1.5, -10), (20, 0, 0), cajas=[C((-1.5, -1, -3), (3, 2, 3), liso('262426'))]))
    return raiz

# ojos bien visibles (2x2 con brillo)
OJOS = dict(modo='lado', iris='8a5a2a', desde=1, fila=2, brillo=True)
