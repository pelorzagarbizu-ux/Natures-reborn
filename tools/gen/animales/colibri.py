"""Colibrí garganta rubí: diminuto, verde esmeralda metalizado, garganta roja brillante, vientre blanco grisáceo,
pico larguísimo como una aguja, alas que baten tan rápido que casi no se ven."""
from molde4 import *
C_ = {'flanco': '2a8a4a', 'ala': '5a7a62', 'cabeza': '2a9a5a', 'vientre': 'e8ece6', 'cola': '1a5a3a', 'ojo': '0a0a0a'}
def modelo():
    raiz = ave(C_, cuerpo=(3, 3, 5), cabeza=(3, 3, 3), pico=(1, 1, 5), pico_color='1a1818', pata=(1, 1), ala=(1, 2, 7), cola=(3, 1, 3),
               pata_color='1a1818', inclinacion=-30, dib=[('franja_pecho', 'd81a3a', ('cuerpo',))])
    raiz.buscar('head').cajas.append(C((-1.5, -1, -1.6), (3, 1, 1), liso('e81a3a'), clave='gola'))
    return raiz
