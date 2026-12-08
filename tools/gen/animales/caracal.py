"""Caracal: rojizo arena liso, vientre blanco con motas tenues, cara con marcas negras sobre los ojos y en los bigotes,
orejas largas negras por detrás con penachos negros larguísimos, patas traseras largas para saltar."""
from molde4 import *
C_ = {'flanco': 'b87a4a', 'lomo': 'a86c40', 'claro': 'c88a5a', 'vientre': 'f0e6d8', 'cara': 'f0e6d8', 'hocico': 'f0e6d8', 'nariz': 'b06a5a',
      'ojo': 'b89030', 'pata': 'b87a4a', 'unas': 'e8e0d0', 'cola': 'a86c40'}
def modelo():
    raiz = cuadrupedo(C_, cuerpo=(6, 6, 12), pata=(2, 9), cabeza=(5, 4, 5), hocico=(3, 2, 2), oreja=(2, 5, 1), orejas_rot=8,
                      punta_oreja='1a1412', cola=('caida', 2, 5), pies='zarpa', mandibula=True, dib=[('motas', 'c8b8a0', ('cuerpo',))])
    for n in ('right_ear', 'left_ear'):
        raiz.buscar(n).cajas.append(C((-0.5, -7, -0.5), (1, 2, 1), liso('141010'), clave='penacho'))
    raiz.buscar('head').cajas += [C((-2, -1, -5.2), (1, 2, 1), liso('1e1814'), clave='lagrimal'), C((1, -1, -5.2), (1, 2, 1), liso('1e1814'), clave='lagrimal')]
    return raiz
