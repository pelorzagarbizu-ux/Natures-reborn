"""Orangután: pelo largo rojo anaranjado desgreñado, cara desnuda gris oscura, brazos larguísimos que tocan el suelo,
mejillas anchas (flanges) en los machos adultos, ojos pequeños y muy expresivos."""
from molde4 import *
C_ = {'flanco': 'b0521e', 'lomo': '9a4418', 'claro': 'c86428', 'vientre': '9a4a20', 'ojo': '1a0e08'}
def modelo():
    raiz = primate(C_, cuerpo=(10, 11, 7), cabeza=(6, 6, 5), hocico=(4, 3, 2), brazo=(3, 17), pierna=(3, 6), oreja=(1, 1, 1),
                   cara_color='4a3a34', inclinacion=15)
    cab = raiz.buscar('head')
    cab.cajas += [C((-5, -5, -2), (2, 5, 1), liso('5a4a42'), clave='flange'), C((3, -5, -2), (2, 5, 1), liso('5a4a42'), clave='flange')]
    for n in ('right_arm', 'left_arm'):
        raiz.buscar(n).cajas.append(C((-1.5, 2, -2.5), (3, 10, 1), flecos('b0521e', 'c86428'), clave='pelo_brazo'))
    raiz.buscar('body').cajas.append(C((-5.5, -6, -4), (11, 7, 1), flecos('b0521e', '9a4418'), clave='pelo_pecho'))
    def hoja(p, cara, r):
        u, v, w, h = r
        for x in range(u, u + w):
            for y in range(v, v + h):
                cx = abs(x - u - (w - 1) / 2) / (w / 2); cy = (y - v) / max(1, h - 1)
                if cx > 1 - abs(cy - 0.5) * 0.9:
                    p.put(x, y, TRANSP)
                else:
                    p.put(x, y, hx('3a7a2a') if abs(x - u - (w - 1) / 2) > 0.6 else hx('6aa04a'))
    raiz.buscar('right_arm').hijos.append(P('umbrella', (0, 15, 0), cajas=[C((-6, 0, -6), (12, 0, 12), hoja)]))
    return raiz

# ojos bien visibles (2x2 con brillo)
OJOS = dict(modo='frente', iris='7a4a22', desde=1, fila=1, brillo=True)
