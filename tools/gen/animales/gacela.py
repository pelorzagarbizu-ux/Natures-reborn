"""Gacela de Thomson: canela dorada, banda lateral negra muy marcada, vientre blanco, anca blanca, cara con
lista negra y blanca bajo el ojo, cuernos anillados en lira, cola corta negra que se mueve sin parar."""
from molde4 import *
C_ = {'flanco': 'c48a4e', 'lomo': 'b47a40', 'claro': 'd29a60', 'vientre': 'f4ece0', 'cara': 'c48a4e', 'hocico': 'e8dcc8', 'pezuna': '201814', 'cola': '1a1412'}
def cara(p, cara_, r):
    u, v, w, h = r
    if cara_ in ('lado_a', 'lado_b'):
        for k in range(w):
            p.put(kx(cara_, u, w, k), v + h // 2, hx('1e1612'))
            p.put(kx(cara_, u, w, k), v + h // 2 - 1, hx('f4ece0'))
def anillado(p, cara_, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, hx('2a221c') if (y - v) % 2 else hx('4a3e34'))
def modelo():
    raiz = cuadrupedo(C_, cuerpo=(6, 7, 11), pata=(2, 11), cuello=(3, 6, 3, -20), cabeza=(4, 4, 5), hocico=(3, 2, 3), oreja=(2, 4, 1),
                      orejas_rot=40, interior_oreja='f0e4d4', cola=('normal', 1, 3), dib=[('banda_lateral', '1a1412'), ('anca', 'f4ece0')],
                      dib_pata=[('calcetin', 'e8dcc8', ('pata',))], extras_cabeza=[C((-2, -2, -5), (4, 3, 5), cara, inflar=0.02)], inclinacion=-3)
    cab = raiz.buscar('head')
    cab.hijos += [P('right_horn', (-1, -2, -3), (-25, 0, -8), cajas=[C((-0.5, -6, -0.5), (1, 6, 1), anillado, clave='cuerno')]),
                  P('left_horn', (1, -2, -3), (-25, 0, 8), cajas=[C((-0.5, -6, -0.5), (1, 6, 1), anillado, clave='cuerno')])]
    return raiz
