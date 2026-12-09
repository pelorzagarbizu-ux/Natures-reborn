"""Bisonte: joroba enorme, cabeza gigante y baja con barba, pelaje largo y oscuro en la parte delantera, cuernos cortos,
cuartos traseros más claros y estrechos."""
from molde4 import *
C_ = {'flanco': '4a3020', 'lomo': '3a2418', 'claro': '5a3c28', 'vientre': '3e281a', 'cara': '3a2418', 'hocico': '2a1c14', 'nariz': '120c0a',
      'ojo': 'a07838', 'pata': '5a4a3a', 'pezuna': '1a1410'}
def modelo():
    raiz = cuadrupedo(C_, cuerpo=(11, 12, 17), pata=(4, 10), cabeza=(8, 8, 6), hocico=(5, 4, 3), oreja=(2, 2, 1), orejas_rot=40,
                      cola=('plumero', 2, 7), inclinacion=-4, ojos='frente',
                      extras_cuerpo=[C((-5, -7.4, -9), (10, 5, 9), flecos('3a2416', '2a1a10'), clave='joroba', inflar=0.2),
                                     C((-5.6, 0, -9.4), (11, 5, 5), flecos('3a2416', '2a1a10'), clave='pechera', inflar=0.1)])
    cab = raiz.buscar('head')
    asta = cuerno('1e1812', '0c0a08')
    for s, n in ((-1, 'right_horn'), (1, 'left_horn')):
        cab.hijos.append(P(n, (s * 4, -3, -3), (0, 0, s * 20), cajas=[C((-0.5, -3, -0.5), (1, 3, 1), asta, clave='cuerno')],
                           hijos=[P(n + '_t', (0, -3, 0), (0, 0, -s * 40), cajas=[C((-0.5, -3, -0.5), (1, 3, 1), asta, clave='cuernop')])]))
    cab.cajas.append(C((-2, 3, -6.5), (4, 4, 3), flecos('2e1c12', '1e120a'), clave='barba'))
    return raiz
