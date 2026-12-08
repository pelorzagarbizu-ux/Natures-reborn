"""Ballena jorobada: gris azulado oscuro con el vientre blanco con surcos, bultos (tubérculos) en la cabeza, aletas
pectorales larguísimas blancas, joroba baja con aleta pequeña, cola con el borde dentado y la cara inferior blanca."""
from molde4 import *
C_ = {'lomo': '2a323a', 'vientre': 'e8e8e4', 'corte': 0.7, 'caudal_abajo': 'e8e8e4'}
def surcos(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, hx('d0d0cc') if (x - u) % 2 else hx('f0f0ec'))
def bultos(p, cara, r):
    u, v, w, h = r
    p.liso(r, cara, hx('2a323a'))
    for x in range(u, u + w, 2):
        for y in range(v, v + h, 2):
            p.put(x, y, hx('4a525a'))
def modelo():
    raiz = cetaceo(C_, cuerpo=(20, 18, 48), cabeza=(18, 14, 18), cola=(30, 2, 10), aleta=(2, 3, 6), aleta_pecho=(20, 2, 7))
    cab = raiz.buscar('head')
    cab.cajas += [C((-6, -7.5, -18), (12, 1, 14), bultos, clave='bultos'), C((-8, 6.1, -17), (16, 1, 16), surcos, clave='surcos')]
    for n in ('right_fin', 'left_fin'):
        raiz.buscar(n).cajas[0].pintar = liso('e0e0dc')
    return raiz
