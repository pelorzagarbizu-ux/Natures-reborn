"""Marmota alpina: pardo grisáceo con el lomo más oscuro y canoso, hocico y mejillas claras, dientes delanteros
naranjas, orejas pequeñas, cola corta y tupida oscura. Se pone de pie para silbar."""
from molde4 import *
C_ = {'flanco': '8a6e50', 'lomo': '6a5440', 'claro': '9a8064', 'vientre': 'c4a888', 'cara': '6a5440', 'hocico': 'd8ccb8', 'nariz': '2a201a',
      'pata': '5a4634', 'unas': '2a2018', 'cola': '3a2e24'}
def dientes(p, cara, r):
    u, v, w, h = r
    p.liso(r, cara, hx('e0902a'))
def modelo():
    raiz = cuadrupedo(C_, cuerpo=(6, 6, 9), pata=(2, 3), cabeza=(5, 4, 4), hocico=(3, 2, 2), oreja=(1, 1, 1), cola=('normal', 2, 4),
                      pies='zarpa', muslo=False, dib=[('motas', 'b8a890', ('cuerpo',))])
    raiz.buscar('head').cajas.append(C((-0.5, 2, -6.1), (1, 1, 0), dientes))
    return raiz
