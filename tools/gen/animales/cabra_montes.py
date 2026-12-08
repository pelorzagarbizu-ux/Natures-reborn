"""Cabra montés ibérica: pardo grisácea con marcas negras en las patas delanteras, el pecho y el lomo (macho),
barbita, cuernos gruesos y nudosos curvados hacia atrás y afuera, pezuñas con almohadilla para trepar."""
from molde4 import *
C_ = {'flanco': '8a7458', 'lomo': '7a644a', 'claro': '9a8466', 'vientre': 'd8ccb8', 'cara': '8a7458', 'hocico': '6a5a48', 'pezuna': '2a2420', 'cola': '2a2420'}
def nudoso(p, cara_, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, hx('6a6054') if (y - v) % 2 else hx('5a5046'))
def modelo():
    raiz = cuadrupedo(C_, cuerpo=(8, 8, 13), pata=(3, 9), cuello=(4, 5, 4, -15), cabeza=(5, 5, 6), hocico=(3, 3, 3), oreja=(2, 3, 1),
                      orejas_rot=50, cola=('normal', 1, 2), dib=[('lomo_oscuro', '2a2420'), ('franja_pecho', '2a2420')],
                      dib_pata=[('calcetin', '2a2420', ('pata',))], inclinacion=-2)
    cab = raiz.buscar('head')
    cab.cajas.append(C((-1, 2.5, -6), (2, 3, 2), flecos('3a322a')))
    cab.hijos += [P('right_horn', (-1.5, -2.5, -3), (-55, 0, -10), cajas=[C((-1, -5, -1), (2, 5, 2), nudoso, clave='c1')], hijos=[
                      P('right_horn_tip', (0, -5, 0), (-45, 0, -15), cajas=[C((-0.5, -4, -0.5), (1, 4, 1), nudoso, clave='c2')])]),
                  P('left_horn', (1.5, -2.5, -3), (-55, 0, 10), cajas=[C((-1, -5, -1), (2, 5, 2), nudoso, clave='c1')], hijos=[
                      P('left_horn_tip', (0, -5, 0), (-45, 0, 15), cajas=[C((-0.5, -4, -0.5), (1, 4, 1), nudoso, clave='c2')])])]
    return raiz
