"""Colibrí garganta rubí: diminuto, verde esmeralda metalizado, garganta roja brillante, vientre blanco grisáceo,
pico larguísimo como una aguja, alas que baten tan rápido que casi no se ven."""
from molde4 import *
C_ = {'flanco': '2a8a4a', 'ala': '3a4a3e', 'cabeza': '2a9a5a', 'vientre': 'e8ece6', 'cola': '1a5a3a', 'ojo': '0a0a0a'}
def modelo():
    raiz = ave(C_, cuerpo=(2, 2, 4), cabeza=(2, 2, 2), pico=(1, 1, 4), pico_color='1a1818', pata=(1, 1), ala=(0, 2, 5), cola=(2, 0, 3),
               pata_color='1a1818', inclinacion=-30, dib=[('franja_pecho', 'd81a3a', ('cuerpo',))])
    raiz.buscar('head').cajas.append(C((-1, -0.6, -1.1), (2, 1, 1), liso('e81a3a'), clave='gola'))
    return raiz
