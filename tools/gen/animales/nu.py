"""Ñu azul: gris pizarra azulado con rayas verticales oscuras en el cuello y el lomo, crin negra en la nuca,
barba negra colgante, cara negra larga, cuernos curvados hacia los lados y arriba, cola negra larga y crinada."""
from molde4 import *
C_ = {'flanco': '6c6c70', 'lomo': '5a5a60', 'claro': '7c7c82', 'vientre': '5a5a5e', 'cara': '1c1a1a', 'hocico': '1c1a1a', 'pezuna': '1a1818', 'cola': '161414'}
def modelo():
    raiz = cuadrupedo(C_, cuerpo=(9, 11, 16), pata=(2, 12), cuello=(5, 7, 6, -10), cabeza=(5, 6, 6), hocico=(4, 4, 4), oreja=(2, 3, 1),
                      orejas_rot=60, cola=('plumero', 3, 7), dib=[('rayas_v', '3e3e44', ('cuerpo', 'cuello'))], inclinacion=-6,
                      dib_cabeza=[('manto', '1c1a1a', ('cabeza',))],
                      extras_cabeza=[C((-5, -4, -4), (3, 1, 1), cuerno('2a2622'), clave='cuerno'), C((2, -4, -4), (3, 1, 1), cuerno('2a2622'), clave='cuerno')])
    cuello = raiz.buscar('neck')
    cuello.cajas.append(C((-1, -8, -1), (2, 8, 6), flecos('161414', '2a2828')))
    cuello.cajas.append(C((-1, -1, -5), (2, 5, 2), flecos('161414')))
    cab = raiz.buscar('head')
    cab.hijos.append(P('horn_tips', (0, -4, -3.5), cajas=[C((-5, -3, 0), (1, 3, 1), cuerno('2a2622', '6a625a'), clave='punta'),
                                                          C((4, -3, 0), (1, 3, 1), cuerno('2a2622', '6a625a'), clave='punta')]))
    raiz.buscar('body').cajas.append(C((-3.5, 4.5, -8.5), (7, 2, 5), piel(C_), clave='papada'))
    return raiz

# ojos bien visibles (2x2 con brillo)
OJOS = dict(modo='lado', iris='8a5a2a', desde=1, fila=1, brillo=True)
