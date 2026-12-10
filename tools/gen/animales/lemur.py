"""Lémur de cola anillada: gris pardo en el lomo, vientre y patas blancos, cara blanca con antifaz negro triangular
alrededor de unos ojos naranjas enormes, hocico negro de zorro, cola larguísima con anillos blancos y negros."""
from molde4 import *
C_ = {'flanco': '8a8682', 'lomo': '7a6e64', 'claro': '9a9690', 'vientre': 'f0ece6', 'ojo': 'e88a1a', 'cola': 'f0ece6'}
def anillos_cola(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            k = (x - u) if cara in ('lado_a', 'lado_b') else (y - v)
            if cara in ('lado_a', 'lado_b'):
                k = w - 1 - (x - u) if cara == 'lado_a' else (x - u)
            p.put(x, y, hx('141212') if (k // 2) % 2 else hx('f0ece6'))
def antifaz(p, cara, r):
    u, v, w, h = r
    if cara != 'frente':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, TRANSP)
        return
    p.liso(r, cara, hx('f0ece6'))
    if cara == 'frente':
        for x0 in (u, u + 1, u + w - 2, u + w - 1):
            for y in range(v, v + h):
                p.put(x0, y, hx('1a1616'))
        p.put(u + 1, v + 1, hx('e88a1a')); p.put(u + w - 2, v + 1, hx('e88a1a'))
ANG_PUNTA = -65


def modelo():
    raiz = primate(C_, cuerpo=(5, 6, 5), cabeza=(5, 4, 4), hocico=(3, 2, 3), brazo=(2, 8), pierna=(2, 7), oreja=(1, 2, 1),
                   cara_color='1a1616', cola=(2, 16), inclinacion=55)
    raiz.buscar('head').cajas.append(C((-2.5, -3, -2.1), (5, 3, 0), antifaz))
    cola = raiz.buscar('tail')
    cola.cajas[0] = C((-1, -1, 0), (2, 2, 10), anillos_cola, clave='cola_base')
    cola.hijos.append(P('tail_tip', (0, 0, 10), (ANG_PUNTA, 0, 0), cajas=[C((-1, -1, 0), (2, 2, 7), anillos_cola, clave='cola_punta')]))
    return raiz
