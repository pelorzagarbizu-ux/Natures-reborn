"""Liebre ártica: blanca pura en invierno (textura _1 parda gris en verano), puntas de las orejas negras, ojos
oscuros, patas traseras larguísimas con pies anchos peludos, cola corta blanca."""
from molde4 import *
C_ = {'flanco': 'f4f2ee', 'lomo': 'eae6e0', 'claro': 'ffffff', 'vientre': 'f8f6f2', 'cara': 'f4f2ee', 'hocico': 'f8f6f2', 'nariz': 'c89a9a',
      'ojo': '3a2a18', 'pata': 'f0ece6', 'unas': 'c8c0b8', 'cola': 'ffffff'}
HEMBRA = {'C_': dict(C_, flanco='8a7a64', lomo='7a6a54', claro='9a8a74', cara='8a7a64', pata='e8e2d8')}
def modelo():
    raiz = cuadrupedo(C_, cuerpo=(5, 6, 9), pata=(2, 5), cabeza=(4, 4, 5), hocico=(3, 2, 1), oreja=(2, 6, 1), orejas_rot=5,
                      punta_oreja='1a1616', interior_oreja='e8d0cc', cola=('pompon', 3, 2), pies='zarpa', inclinacion=-15)
    for n in ('right_hind_leg', 'left_hind_leg'):
        raiz.buscar(n).cajas.append(C((-1, 3, -4), (2, 1, 4), liso('e8e4de'), clave='pie_largo'))
    return raiz
