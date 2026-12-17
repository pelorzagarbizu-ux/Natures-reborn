"""Tejón de miel (ratel): negro por debajo y en las patas, manto gris plateado claro desde la frente hasta la cola,
piel gruesa, orejas casi invisibles, uñas largas pálidas. No le tiene miedo a nada."""
from molde4 import *
C_ = {'flanco': '1a1818', 'lomo': 'd8d4cc', 'claro': '262424', 'vientre': '141212', 'cara': '1a1818', 'hocico': '1a1818', 'nariz': '0c0a0a',
      'pata': '141212', 'unas': 'c8c0b0', 'cola': '1a1818'}
def modelo():
    raiz = cuadrupedo(C_, cuerpo=(7, 6, 12), pata=(2, 4), cabeza=(5, 4, 4), hocico=(3, 2, 2), oreja=(1, 1, 1), cola=('normal', 2, 4),
                      pies='zarpa', muslo=False, dib=[('manto', 'd0ccc4', ('cuerpo', 'cola'))], dib_cabeza=[('manto', 'd0ccc4', ('cabeza',))])
    raiz.buscar('head').cajas.append(C((-2, -2.6, -4), (4, 1, 4), liso('d8d4cc'), clave='gorro'))
    return raiz

# ojos bien visibles (2x2 con brillo)
OJOS = dict(modo='lado', iris='8a5a2a', desde=1, fila=1, brillo=True)
