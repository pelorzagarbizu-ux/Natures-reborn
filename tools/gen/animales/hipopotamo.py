"""Hipopótamo: enorme y rechoncho, piel gris rosácea y lisa, patas cortas y gruesas, cabeza gigante con hocico ancho,
ojos y orejitas en lo alto, colmillos y cola corta."""
from molde4 import *
C_ = {'flanco': '8c7c88', 'lomo': '7a6a78', 'claro': 'a08e98', 'vientre': 'c4a8b0', 'cara': '988490', 'hocico': 'a8909c', 'nariz': '4a3a44',
      'ojo': '1a1214', 'pata': '7a6a76', 'pezuna': '3a2c34'}
def modelo():
    raiz = cuadrupedo(C_, cuerpo=(14, 11, 22), pata=(5, 7), cabeza=(10, 8, 8), hocico=(10, 5, 5), oreja=(2, 2, 1), orejas_rot=15,
                      interior_oreja='c4a0a8', cola=('normal', 1, 4), mandibula=True, ojos='lado', inclinacion=0,
                      extras_cabeza=[C((-2.2, 2.5, -13), (1, 2, 1), liso('f0e8d4'), clave='colmillo'), C((1.2, 2.5, -13), (1, 2, 1), liso('f0e8d4'), clave='colmillo'),
                                     C((-4, -5, -4), (3, 2, 3), piel(C_, (), 'cabeza', 0), clave='ojera'), C((1, -5, -4), (3, 2, 3), piel(C_, (), 'cabeza', 0), clave='ojera')])
    return raiz
