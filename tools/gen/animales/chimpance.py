"""Chimpancé: pelo negro corto, cara desnuda rosada clara con cejas marcadas, orejas grandes salientes,
brazos largos, nudillos al suelo; las crías tienen un mechón blanco en el trasero."""
from molde4 import *
C_ = {'flanco': '1e1a18', 'lomo': '161210', 'claro': '2a2420', 'vientre': '262020', 'ojo': '2a1a10'}
def modelo():
    raiz = primate(C_, cuerpo=(8, 9, 5), cabeza=(5, 5, 5), hocico=(4, 3, 2), brazo=(2, 13), pierna=(2, 7), oreja=(2, 3, 1),
                   cara_color='c8a08a', inclinacion=30)
    raiz.buscar('head').cajas.append(C((-2.5, -4, -2.7), (5, 1, 1), liso('a07a64'), clave='ceja'))
    raiz.buscar('left_arm').hijos.append(P('stick', (0, 11, -1), (80, 0, 0), cajas=[C((-0.5, -0.5, -5), (1, 1, 5), liso('6a4a2a'))]))
    return raiz
