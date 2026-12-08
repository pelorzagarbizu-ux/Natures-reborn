"""Puercoespín crestado: cuerpo negro pardo, enorme manto de púas largas blancas y negras anilladas en el lomo y una
cresta de pelos blancos en la nuca. Las púas se erizan cuando se enfada."""
from molde4 import *
C_ = {'flanco': '2a2420', 'lomo': '1e1a18', 'claro': '3a322c', 'vientre': '2a2420', 'cara': '2a2420', 'hocico': '3a302a', 'nariz': '141010',
      'pata': '2a2420', 'unas': '5a5046'}
def modelo():
    raiz = cuadrupedo(C_, cuerpo=(6, 5, 9), pata=(2, 4), cabeza=(4, 4, 4), hocico=(3, 2, 2), oreja=(1, 1, 1), cola=('nada', 0, 0),
                      pies='zarpa', muslo=False)
    body = raiz.buscar('body')
    pu = puas('1e1a18', 'f0ece4')
    body.hijos += [P('quills', (0, -2.5, -3), (-55, 0, 0), cajas=[C((-4, -8, 0), (8, 8, 0), pu, clave='p1'),
                                                                  C((-3.5, -7, 3), (7, 7, 0), pu, clave='p2'),
                                                                  C((-3, -6, 6), (6, 6, 0), pu, clave='p3')]),
                   P('right_quills', (-3, -2, 0), (0, 0, -35), cajas=[C((0, -6, -4), (0, 6, 9), pu, clave='pl')]),
                   P('left_quills', (3, -2, 0), (0, 0, 35), cajas=[C((0, -6, -4), (0, 6, 9), pu, clave='pl')])]
    raiz.buscar('head').cajas.append(C((-1, -5, -2), (2, 3, 3), flecos('e8e4dc', 'c8c4bc')))
    return raiz
