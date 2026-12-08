"""Pelícano blanco: blanco rosado con las plumas de vuelo negras, pico larguísimo amarillo con la bolsa colgante
naranja (se hincha al pescar), patas rosas palmeadas, un penacho en la nuca."""
from molde4 import *
C_ = {'flanco': 'f4ece8', 'ala': 'f0e8e4', 'punta_ala': '1a1818', 'cuello': 'f4ece8', 'cabeza': 'f8f2ee', 'vientre': 'f8f0ec', 'cola': 'f0e8e4', 'ojo': '3a2a20', 'anillo_ojo': 'e8c8a0'}
def modelo():
    raiz = ave(C_, cuerpo=(7, 7, 11), cuello=(2, 6, -20), cabeza=(3, 3, 4), pico=(2, 1, 9), pico_color='e8c040', pata=(1, 5), ala=(1, 6, 11),
               cola=(5, 1, 3), pata_color='e89a7a', inclinacion=-10)
    raiz.buscar('beak').hijos.append(P('pouch', (0, 0.5, 0), cajas=[C((-1, 0, -8), (2, 2, 7), liso('e88a4a'))]))
    raiz.buscar('head').cajas.append(C((-0.5, -4, 1), (1, 2, 2), flecos('f0e8e4')))
    return raiz
