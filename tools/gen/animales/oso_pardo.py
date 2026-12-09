"""Oso pardo: corpulento, joroba muscular en los hombros, cabeza ancha con hocico claro, orejas redondas, patas gruesas con garras."""
from molde4 import *
C_ = {'flanco': '5a3a22', 'lomo': '4a2e1a', 'claro': '74502f', 'vientre': '4e321e', 'cara': '6a4a2e', 'hocico': '8a6a4a', 'nariz': '161010',
      'ojo': '1a1008', 'pata': '3e2616', 'unas': 'e2d8c0'}
OJOS = dict(modo='frente', iris='b07a30', desde=1, brillo=True, parpado='2a1a10')


def modelo():
    raiz = cuadrupedo(C_, ojos='frente', cuerpo=(12, 11, 17), pata=(5, 10), cabeza=(8, 7, 6), hocico=(4, 3, 3), oreja=(3, 3, 1), orejas_rot=10,
                      interior_oreja='7a5a3e', cola=('normal', 2, 2), pies='zarpa', mandibula=True, inclinacion=3,
                      extras_cuerpo=[C((-5, -6.6, -8), (10, 3, 8), piel(C_), clave='joroba')])
    cab = raiz.buscar('head')
    cab.cajas.append(C((-3, 0.5, -6.5), (6, 2, 2), liso('6a4a2e'), clave='mofletes', inflar=0.1))
    return raiz
