"""Búfalo cafre: macizo, negro grisáceo con poco pelo, cuernos enormes que se unen en un escudo (boss) sobre la frente
y bajan y vuelven a subir en gancho, orejas caídas con flecos, morro ancho y húmedo."""
from molde4 import *
C_ = {'flanco': '2a2624', 'lomo': '221e1c', 'claro': '363230', 'vientre': '262220', 'hocico': '201c1a', 'nariz': '0e0c0c', 'pezuna': '141010', 'cola': '161212'}
def modelo():
    raiz = cuadrupedo(C_, cuerpo=(13, 12, 18), pata=(4, 10), cabeza=(8, 7, 7), hocico=(6, 4, 3), oreja=(3, 2, 1), orejas_rot=-30,
                      cola=('plumero', 2, 9), interior_oreja='5a4a40', mandibula=False, cabeza_rot=20,
                      extras_cuerpo=[C((-6, -8, -8), (12, 4, 8), piel(C_), clave='giba')],
                      extras_cabeza=[C((-5, -5, -6), (10, 2, 4), cuerno('3a3430'), clave='boss')])
    cab = raiz.buscar('head')
    cab.hijos += [P('right_horn', (-5, -4, -4), (0, 0, 0), cajas=[C((-4, 0, -1.5), (4, 2, 3), cuerno('3a3430'), clave='cu1')],
                    hijos=[P('right_horn_tip', (-4, 1, 0), (0, 0, 70), cajas=[C((-3, -1, -1), (3, 2, 2), cuerno('4a443e', '7a7066'), clave='cu2')])]),
                  P('left_horn', (5, -4, -4), cajas=[C((0, 0, -1.5), (4, 2, 3), cuerno('3a3430'), clave='cu1')],
                    hijos=[P('left_horn_tip', (4, 1, 0), (0, 0, -70), cajas=[C((0, -1, -1), (3, 2, 2), cuerno('4a443e', '7a7066'), clave='cu2')])])]
    for n in ('right_ear', 'left_ear'):
        raiz.buscar(n).cajas.append(C((-1.5, -0.5, -0.5), (3, 2, 0), flecos('3a3430', '5a4a40'), clave='fleco_oreja'))
    raiz.buscar('body').cajas.append(C((-3, 4, -9.5), (6, 3, 4), piel(C_), clave='papada'))
    return raiz

# ojos bien visibles (2x2 con brillo)
OJOS = dict(modo='lado', iris='a87a3a', desde=1, fila=2, brillo=True)
