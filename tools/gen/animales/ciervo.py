"""Ciervo rojo: castaño rojizo con cuello más oscuro y crin en el macho, anca clara crema, astas grandes con muchas
puntas (sólo machos), orejas grandes, hocico gris oscuro. La hembra (textura _1) sin astas, más clara."""
from molde4 import *
C_ = {'flanco': '8a4a2a', 'lomo': '7a4024', 'claro': '9a5834', 'vientre': 'c8a888', 'cara': '8a4a2a', 'hocico': '4a3a30', 'pezuna': '201814', 'cola': 'd8c4a4'}
HEMBRA = {'C_': dict(C_, flanco='9a6a44', lomo='8a5a3a', claro='aa7a54', vientre='d8c0a0')}
def modelo():
    raiz = cuadrupedo(C_, cuerpo=(8, 9, 15), pata=(2, 12), cuello=(5, 8, 5, -25), cabeza=(5, 5, 6), hocico=(3, 3, 4), oreja=(2, 4, 1),
                      orejas_rot=45, interior_oreja='d8c4a8', cola=('normal', 2, 2), dib=[('anca', 'e0cca8')], inclinacion=-3)
    cuello = raiz.buscar('neck')
    cuello.cajas.append(C((-3, -7, -3.5), (6, 6, 4), flecos('5a3018', '6a3a20'), inflar=0.2))
    cab = raiz.buscar('head')
    asta = cuerno('8a7458', 'e8dcc4')
    def lado(s, n):
        return P(n, (s * 1.5, -2.5, -2.5), (-20, 0, s * 25), cajas=[C((-0.5, -8, -0.5), (1, 8, 1), asta, clave='asta')], hijos=[
            P(n + '_t1', (0, -3, 0), (-40, 0, 0), cajas=[C((-0.5, -4, -0.5), (1, 4, 1), asta, clave='punta')]),
            P(n + '_t2', (0, -6, 0), (30, 0, s * 20), cajas=[C((-0.5, -4, -0.5), (1, 4, 1), asta, clave='punta')]),
            P(n + '_t3', (0, -8, 0), (-10, 0, -s * 30), cajas=[C((-0.5, -3, -0.5), (1, 3, 1), asta, clave='punta2')])])
    cab.hijos += [P('antlers', (0, 0, 0), hijos=[lado(-1, 'right_antler'), lado(1, 'left_antler')])]
    raiz.buscar('tail').cajas.append(C((-2, -1, -0.5), (4, 3, 1), liso('f0e6d0'), clave='espejo'))
    return raiz
