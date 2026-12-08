"""Orca: negra brillante con vientre blanco que sube en los costados, mancha blanca ovalada tras el ojo, silla
gris detrás de la aleta, aleta dorsal altísima (macho), aletas pectorales redondas como remos."""
from molde4 import *
C_ = {'lomo': '0e0e10', 'vientre': 'f4f4f2', 'corte': 0.62}
def mancha(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, hx('f4f4f2'))
def modelo():
    raiz = cetaceo(C_, cuerpo=(12, 12, 26), cabeza=(11, 10, 8), cola=(18, 1, 7), aleta=(1, 12, 5), aleta_pecho=(7, 1, 6))
    cab = raiz.buscar('head')
    cab.cajas += [C((-5.6, -4, -5), (0, 2, 4), mancha, clave='mancha'), C((5.6, -4, -5), (0, 2, 4), mancha, clave='mancha')]
    raiz.buscar('body').cajas.append(C((-3, -6.1, 3), (6, 0, 5), liso('6a6a70'), clave='silla'))
    cab = raiz.buscar('head')
    def boca(p, cara, r):
        u, v, w, h = r
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, hx('f4f4f2') if cara != 'arriba' else hx('c86a7a'))
        if cara == 'arriba':
            for x in range(u, u + w, 2):
                p.put(x, v, hx('fffcf0'))   # dientes
    cab.hijos.append(P('jaw', (0, 4, -1), cajas=[C((-4.5, 0, -7), (9, 1, 7), boca)]))
    return raiz
