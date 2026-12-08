"""Casuario: plumaje negro brillante que parece pelo, cuello y cabeza desnudos azul eléctrico, barbas rojas
colgantes, casco alto marrón sobre la cabeza, patas enormes con una uña de daga en el dedo interior."""
from molde4 import *
C_ = {'flanco': '141214', 'ala': '141214', 'cuello': '2a6ac8', 'cabeza': '3a7ad8', 'vientre': '1a181a', 'cola': '141214', 'ojo': 'c88a20'}
def modelo():
    raiz = ave(C_, cuerpo=(10, 10, 13), cuello=(3, 8, -25), cabeza=(3, 3, 4), pico=(1, 2, 3), pico_color='2a2420', pata=(2, 12), ala=(1, 6, 9),
               cola=(6, 3, 4), pata_color='6a6a5a', inclinacion=-15)
    cab = raiz.buscar('head')
    cab.cajas.append(C((-1, -7, -2), (2, 4, 4), cuerno('7a5a3a', '9a7a5a'), clave='casco'))
    cu = raiz.buscar('neck')
    cu.cajas += [C((-1.5, -3, -2.5), (1, 3, 1), liso('c82a2a'), clave='barba'), C((0.5, -3, -2.5), (1, 3, 1), liso('c82a2a'), clave='barba')]
    return raiz
