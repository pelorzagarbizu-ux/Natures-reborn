"""Hipopótamo: enorme y rechoncho, piel gris rosácea y lisa, patas cortas y gruesas, cabeza gigante con hocico ancho,
ojos y orejitas en lo alto, colmillos y cola corta."""
from molde4 import *
C_ = {'flanco': '8c7c88', 'lomo': '7a6a78', 'claro': 'a08e98', 'vientre': 'c4a8b0', 'cara': '988490', 'hocico': 'a8909c', 'nariz': '4a3a44',
      'ojo': '1a1214', 'pata': '7a6a76', 'pezuna': '3a2c34'}
SEMILLA = [0]
BASE = dict(C_)
TONOS = [BASE,
         # al sol: su "sudor rojo" le tiñe la piel
         dict(BASE, flanco='a0685e', lomo='8a4a42', claro='b68076', vientre='d0a29c', cara='a86c64', hocico='bc8880', pata='8a5850'),
         # pigmeo: casi negro, brillante, con la panza clara
         dict(BASE, flanco='3f3c40', lomo='2e2b30', claro='55515a', vientre='8a7a78', cara='46424a', hocico='5e545c', pata='38353a')]


def modelo():
    C_.clear()
    C_.update(TONOS[SEMILLA[0] // 13])
    raiz = cuadrupedo(C_, cuerpo=(14, 11, 22), pata=(5, 7), cabeza=(10, 8, 8), hocico=(10, 5, 5), oreja=(2, 2, 1), orejas_rot=15,
                      interior_oreja='c4a0a8', cola=('normal', 1, 4), mandibula=True, ojos='lado', inclinacion=0,
                      extras_cabeza=[C((-4, -5, -4), (3, 2, 3), piel(C_, (), 'cabeza', 0), clave='ojera'), C((1, -5, -4), (3, 2, 3), piel(C_, (), 'cabeza', 0), clave='ojera')])
    # colmillos pequeños en las comisuras, asomando desde la mandíbula (se abren con la boca)
    jaw = raiz.buscar('jaw')
    for x in (-4.6, 3.6):
        jaw.cajas.append(C((x, -1.2, -6.2), (1, 2, 1), liso('e6dcc0'), clave='colmillo'))
    return raiz
