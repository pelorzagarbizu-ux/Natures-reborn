"""Fénec: zorrito diminuto color crema arena, orejas gigantes rosadas por dentro, ojos grandes oscuros, hocico fino
con nariz negra, cola tupida con punta negra, pies peludos."""
from molde4 import *
C_ = {'flanco': 'e8cc9c', 'lomo': 'd8b884', 'claro': 'f2dcb0', 'vientre': 'f8f0e4', 'cara': 'f8f0e4', 'hocico': 'f2e4cc', 'nariz': '141010',
      'ojo': '1a120c', 'pata': 'e8cc9c', 'unas': 'c8b090', 'cola': 'd8b884'}
def modelo():
    raiz = cuadrupedo(C_, cuerpo=(4, 4, 7), pata=(1, 5), cabeza=(4, 3, 3), hocico=(2, 1, 2), oreja=(3, 6, 1), orejas_rot=28,
                      interior_oreja='f0c4b0', cola=('caida', 3, 6), pies='zarpa', ojo_grande=True, muslo=False)
    raiz.buscar('tail').cajas.append(C((-1.5, -1.5, 5), (3, 3, 2), liso('2a1e16'), inflar=0.1))
    return raiz
