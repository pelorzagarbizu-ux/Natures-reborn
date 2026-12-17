"""Yak: enorme, pelo larguísimo negro pardo que cuelga hasta casi el suelo, giba en la cruz, cabeza baja,
cuernos curvados blanco hueso, cola de crin. Variante doméstica blanca y negra (textura _1)."""
from molde4 import *
C_ = {'flanco': '2a221e', 'lomo': '241c18', 'claro': '3a2e28', 'vientre': '1e1814', 'cara': '2a221e', 'hocico': '3a302a', 'pezuna': '141010', 'cola': '1c1612'}
def modelo():
    raiz = cuadrupedo(C_, cuerpo=(12, 11, 18), pata=(4, 9), cabeza=(7, 7, 7), hocico=(5, 3, 3), oreja=(2, 2, 1), orejas_rot=-40,
                      cola=('plumero', 4, 8), cabeza_rot=25, extras_cuerpo=[C((-5, -8.5, -8), (10, 4, 7), piel(C_), clave='giba')])
    body = raiz.buscar('body')
    body.cajas += [C((-6.5, 2, -9), (1, 7, 18), flecos('2a221e', '3a2e28'), clave='falda_l'),
                   C((5.5, 2, -9), (1, 7, 18), flecos('2a221e', '3a2e28'), clave='falda_l'),
                   C((-6, 2, -9.5), (12, 7, 1), flecos('2a221e', '3a2e28'), clave='falda_f')]
    cab = raiz.buscar('head')
    cab.cajas.append(C((-3.5, -4.5, -7), (7, 3, 6), flecos('241c18'), inflar=0.2))
    hueso = cuerno('e8e0cc', 'a89c88')
    cab.hijos += [P('right_horn', (-3.5, -3, -4), (0, 0, -10), cajas=[C((-3, -1, -1), (3, 2, 2), hueso, clave='c1')],
                    hijos=[P('right_horn_tip', (-3, 0, 0), (-20, 0, 60), cajas=[C((-1, -4, -0.5), (1.5, 4, 1), hueso, clave='c2')])]),
                  P('left_horn', (3.5, -3, -4), (0, 0, 10), cajas=[C((0, -1, -1), (3, 2, 2), hueso, clave='c1')],
                    hijos=[P('left_horn_tip', (3, 0, 0), (-20, 0, -60), cajas=[C((-0.5, -4, -0.5), (1.5, 4, 1), hueso, clave='c2')])])]
    # alforjas (se ven cuando lleva cofre)
    def alforja(p, cara, r):
        u, v, w, h = r
        for x in range(u, u + w):
            for y in range(v, v + h):
                c = hx('8a5a2e') if (y - v) % 3 else hx('6a4220')
                if y == v + 1:
                    c = hx('c8a040')   # hebilla / correa
                p.put(x, y, c)
    raiz.buscar('body').hijos.append(P('bags', (0, -3, 0), cajas=[C((-8, 0, -3), (2, 6, 7), alforja, clave='alforja'),
                                                                 C((6, 0, -3), (2, 6, 7), alforja, clave='alforja'),
                                                                 C((-6, -1, -2), (12, 1, 2), liso('5a3a1c'), clave='correa')]))
    return raiz

# ojos bien visibles (2x2 con brillo)
OJOS = dict(modo='lado', iris='a87a3a', desde=1, fila=2, brillo=True)
