"""Anaconda verde: gruesísima, verde oliva oscuro con grandes manchas ovaladas negras en el lomo y manchas con centro
amarillo en los costados, vientre amarillento, franja naranja tras el ojo."""
from molde4 import *
C_ = {'flanco': '4a5a2a', 'cabeza': '4a5a2a', 'vientre': 'c8b870', 'ojo': 'e8a02a'}
def modelo():
    return serpiente(C_, grosor=4, tramos=9, largo=5, cabeza=(5, 3, 5), dib=[('manchas', '141a0a', ('cuerpo',))])
