"""Oso polar: blanco amarillento, cuerpo largo y bajo, cuello largo, cabeza pequeña y alargada con hocico negro, patas enormes."""
from molde4 import *
C_ = {'flanco': 'ece6d6', 'lomo': 'e8e1d0', 'claro': 'f0ebde', 'vientre': 'f4efe2', 'cara': 'f4efe2', 'hocico': 'e8e0cc', 'nariz': '121012',
      'ojo': '121010', 'pata': 'e8e0ce', 'unas': '4a4440'}
# 0 blanco, 1 amarillento, 2 híbrido de polar y grizzly
VARIANTES = [C_,
             dict(C_, flanco='e6d29c', lomo='dcc486', claro='efe0b2', vientre='ecdcaa', cara='eedfb0', hocico='decc98', pata='dcc78e'),
             dict(C_, flanco='c2ab8a', lomo='a88e6c', claro='d8c6a8', vientre='b59c7a', cara='d4c0a0', hocico='c4ae8c', pata='6e553e', unas='2e2620')]
SEMILLA = [0]
OJOS = dict(modo='frente', iris='5a4028', desde=1, brillo=True, parpado='b8b0a0')


def modelo():
    v = SEMILLA[0] // 13
    C_ = VARIANTES[v]
    raiz = cuadrupedo(C_, ojos='frente', cuerpo=(12, 11, 20), pata=(5, 10), cabeza=(7, 6, 7), hocico=(3, 3, 4), oreja=(2, 2, 1),
                      orejas_rot=10, interior_oreja=['d8d0bc', 'c8b47e', '8a7050'][v], cola=('normal', 2, 2), pies='zarpa', mandibula=True, inclinacion=-2)
    return raiz
