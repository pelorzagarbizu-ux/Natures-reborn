"""Kiwi: bola de plumas pardas que parecen pelo, sin alas ni cola visibles, pico larguísimo fino y curvado
con las narinas en la punta, bigotes junto al pico, patas gruesas fuertes."""
from molde4 import *
C_ = {'flanco': '7a5c3e', 'ala': '7a5c3e', 'cabeza': '6a5038', 'vientre': '8a6c4c', 'cola': '7a5c3e'}
def modelo():
    raiz = ave(C_, cuerpo=(6, 6, 7), cabeza=(3, 3, 3), pico=(1, 1, 6), pico_color='c8b8a0', pata=(2, 4), ala=(0, 0, 0), cola=(0, 0, 0),
               dib=[('motas', '4a3624', ('cuerpo', 'cabeza'))], pata_color='8a7a6a', inclinacion=-5, pico_rot=25)
    return raiz
