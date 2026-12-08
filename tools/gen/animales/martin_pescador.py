"""Martín pescador: dorso azul turquesa eléctrico, pecho naranja intenso, garganta y mancha del cuello blancas,
pico largo negro como una daga, patitas rojas, cabeza grande."""
from molde4 import *
C_ = {'flanco': '1a8ab8', 'ala': '1a6a9a', 'cabeza': '1a7aaa', 'vientre': 'e8782a', 'cola': '1a9ac8', 'ojo': '0a0a0a'}
def modelo():
    raiz = ave(C_, cuerpo=(3, 3, 5), cabeza=(3, 3, 3), pico=(1, 1, 4), pico_color='141212', pata=(1, 1), ala=(1, 3, 4), cola=(2, 1, 2),
               pata_color='d83a2a', inclinacion=-30, dib=[('motas', '8ae0f0', ('cabeza', 'ala'))])
    cab = raiz.buscar('head')
    cab.cajas += [C((-1.6, -1.5, -1), (0, 1, 2), liso('e8782a'), clave='mejilla'), C((1.6, -1.5, -1), (0, 1, 2), liso('e8782a'), clave='mejilla'),
                  C((-1.5, -0.6, -1.6), (3, 1, 1), liso('f8f6f2'), clave='garganta')]
    return raiz
