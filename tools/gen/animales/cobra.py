"""Cobra real: oliva pardo con bandas claras amarillentas finas, vientre crema, capucha estrecha que se abre al
levantarse, ojos negros redondos, lengua bífida."""
from molde4 import *
C_ = {'flanco': '5a5032', 'cabeza': '6a5e3a', 'vientre': 'e8dca8', 'ojo': '0a0a0a', 'capucha': 'e8d8a0', 'banda': 'c8b870'}
def modelo():
    return serpiente(C_, grosor=4, tramos=9, largo=5, cabeza=(4, 3, 5), dib=[('rayas_h', 'b8a860', ('cuerpo',))], capucha=(10, 8))
