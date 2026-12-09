"""Koala: pelaje gris plomizo y espeso, cabeza redonda con orejas grandes y peludas de borde blanco, nariz negra enorme,
pecho y barbilla claros, patas con garras largas para trepar."""
from molde4 import *
C_ = {'flanco': '868a8e', 'lomo': '7c8084', 'claro': '92969a', 'vientre': 'd8d8d2', 'cara': 'b4b6b6', 'hocico': '1c1c20', 'nariz': '121214',
      'ojo': '1a1a1c', 'pata': '70747a', 'unas': 'e0dccc', 'pezuna': '2a2a2e'}
OJOS = dict(modo='frente', iris='7a5a30', desde=2, brillo=True)


def modelo():
    raiz = cuadrupedo(C_, ojos='frente', cuerpo=(8, 8, 9), pata=(3, 8), cabeza=(8, 7, 6), hocico=(2, 3, 2), oreja=(5, 4, 1), orejas_rot=28,
                      interior_oreja='ece8e0', punta_oreja='f2efe8', cola=('nada', 0, 0), pies='zarpa', mandibula=False,
                      ojo_grande=False, inclinacion=-4)
    cab = raiz.buscar('head')
    # nariz grande y redondeada, y una barbilla clara
    cab.cajas.append(C((-1.5, -0.5, -7.6), (3, 3, 1.6), liso('16161a'), inflar=0.15, clave='nariz_g'))
    cab.cajas.append(C((-2.5, 2.5, -6.8), (5, 1.4, 3), liso('dcdcd6'), clave='barbilla'))
    return raiz
