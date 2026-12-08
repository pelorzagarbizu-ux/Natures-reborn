"""Cigüeña blanca: blanca con las plumas de vuelo negras, pico largo recto y patas largas rojas, ojo con piel negra alrededor."""
from molde4 import *
C_ = {'flanco': 'f8f6f2', 'ala': 'f4f2ee', 'punta_ala': '141212', 'cuello': 'f8f6f2', 'cabeza': 'fcfaf6', 'vientre': 'f8f6f2', 'cola': 'f4f2ee',
      'ojo': '1a1414', 'anillo_ojo': '1a1414'}
def modelo():
    return ave(C_, cuerpo=(6, 6, 10), cuello=(2, 7, -5), cabeza=(3, 3, 3), pico=(1, 1, 7), pico_color='d83a2a', pata=(1, 13), ala=(1, 5, 10),
               cola=(4, 1, 3), pata_color='d84a3a', inclinacion=-10, pico_rot=10)
