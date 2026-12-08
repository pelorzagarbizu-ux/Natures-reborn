"""Cisne vulgar: blanco puro, cuello largo en S, pico naranja con un tubérculo negro en la base y la cara negra,
alas que levanta arqueadas cuando se enfada, patas negras palmeadas."""
from molde4 import *
C_ = {'flanco': 'fcfcfa', 'ala': 'f8f8f4', 'cuello': 'fcfcfa', 'cabeza': 'fcfcfa', 'vientre': 'fcfcfa', 'cola': 'f4f4f0', 'ojo': '0a0a0a', 'anillo_ojo': '141414'}
def modelo():
    raiz = ave(C_, cuerpo=(7, 6, 12), cuello=(2, 9, -20), cabeza=(2, 3, 4), pico=(2, 1, 3), pico_color='e87a2a', pata=(1, 3), ala=(1, 5, 11),
               cola=(5, 2, 3), pata_color='1a1818', inclinacion=-5)
    raiz.buscar('head').cajas.append(C((-1, -2.5, -3), (2, 1, 1), liso('141414'), clave='tuberculo'))
    return raiz
