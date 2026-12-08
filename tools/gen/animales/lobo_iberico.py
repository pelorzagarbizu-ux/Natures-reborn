"""Lobo ibérico: pardo grisáceo con tonos leonados, labios blancos, marcas negras en las patas delanteras (de ahí
signatus), manto oscuro en el lomo, ojos ámbar, orejas tiesas, cola gruesa con punta negra."""
from molde4 import *
C_ = {'flanco': '8a7a64', 'lomo': '5a4e42', 'claro': 'a8967a', 'vientre': 'd8ccb8', 'cara': 'e8e0d0', 'hocico': 'b4a488', 'nariz': '141210',
      'ojo': 'c89030', 'pata': '9a8a70', 'unas': '2a2420', 'cola': '6a5c4c'}
def modelo():
    raiz = cuadrupedo(C_, cuerpo=(7, 8, 14), pata=(2, 10), cabeza=(6, 5, 5), hocico=(3, 3, 4), oreja=(2, 3, 1), orejas_rot=10,
                      interior_oreja='e8dcc8', cola=('caida', 3, 9), dib=[('manto', '4a4036', ('cuerpo', 'cola'))],
                      dib_pata=[('franja_pecho', '2a2420', ('pata',))], pies='zarpa', mandibula=True)
    raiz.buscar('head').cajas.append(C((-3.6, -1, -5), (7.2, 4, 3), flecos('c8b898', 'a89878')))
    raiz.buscar('tail').cajas.append(C((-1.5, -1.5, 7), (3, 3, 2), liso('1e1a16'), inflar=0.05))
    return raiz
