"""Oso polar: blanco amarillento, cuerpo largo y bajo, cuello largo, cabeza pequeña y alargada con hocico negro, patas enormes."""
from molde4 import *
C_ = {'flanco': 'ece6d6', 'lomo': 'e8e1d0', 'claro': 'f0ebde', 'vientre': 'f4efe2', 'cara': 'f4efe2', 'hocico': 'e8e0cc', 'nariz': '121012',
      'ojo': '121010', 'pata': 'e8e0ce', 'unas': '4a4440'}
OJOS = dict(modo='frente', iris='5a4028', desde=1, brillo=True, parpado='b8b0a0')


def modelo():
    raiz = cuadrupedo(C_, ojos='frente', cuerpo=(12, 11, 20), pata=(5, 10), cabeza=(7, 6, 7), hocico=(3, 3, 4), oreja=(2, 2, 1),
                      orejas_rot=10, interior_oreja='d8d0bc', cola=('normal', 2, 2), pies='zarpa', mandibula=True, inclinacion=-2)
    return raiz
