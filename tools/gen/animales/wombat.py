"""Wombat: barrigón, tonelete pardo gris con pelo áspero, cabeza ancha y plana, nariz grande desnuda gris, orejas
pequeñas redondeadas, patas cortísimas con uñas para cavar, sin cola visible."""
from molde4 import *
C_ = {'flanco': '7a6a5a', 'lomo': '6a5a4a', 'claro': '8a7a6a', 'vientre': '6a5c4e', 'cara': '7a6a5a', 'hocico': '5a524a', 'nariz': '2a2624',
      'pata': '5a4c40', 'unas': 'b8a898'}
def modelo():
    return cuadrupedo(C_, cuerpo=(8, 7, 11), pata=(2, 3), cabeza=(6, 5, 4), hocico=(4, 3, 2), oreja=(2, 2, 1), orejas_rot=20,
                      cola=('nada', 0, 0), pies='zarpa', muslo=False)
