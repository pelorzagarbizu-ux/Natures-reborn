"""Frailecillo atlántico: negro por arriba, blanco por debajo, cara blanca grisácea, pico triangular enorme a franjas
rojo, amarillo y gris azulado, ojo con adornos, patas naranjas."""
from molde4 import *
C_ = {'flanco': '1a1818', 'ala': '141212', 'cabeza': 'e8e6e2', 'vientre': 'f8f6f2', 'cola': '141212', 'ojo': '1a1010', 'anillo_ojo': 'c84a2a'}
def pico(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            k = (x - u) if cara in ('arriba', 'abajo', 'frente', 'detras') else 0
            if cara in ('lado_a', 'lado_b'):
                k = (u + w - 1 - x) if cara == 'lado_a' else (x - u)
                k = w - 1 - k
            p.put(x, y, hx('e84a20') if k <= 1 else (hx('f0c040') if k == 2 else hx('6a7a8a')))
def modelo():
    raiz = ave(C_, cuerpo=(5, 6, 6), cabeza=(4, 4, 4), pico=(2, 3, 3), pico_color='e84a20', pata=(1, 3), ala=(1, 4, 6), cola=(3, 1, 2),
               pata_color='f07a2a', inclinacion=-25, dib=[('manto', '1a1818', ('cabeza',))])
    raiz.buscar('beak').cajas[0].pintar = pico
    raiz.buscar('beak').cajas.append(C((-1, -1.5, -3), (2, 3, 3), pico, inflar=0.01))
    pez = lambda p, c, r: (p.liso(r, c, hx('b8c4cc')), p.put(r[0], r[1], hx('6a7a8a')))
    raiz.buscar('beak').hijos.append(P('fish', (0, 1, -1.5), cajas=[C((-2.5, 0, -0.5), (5, 1, 1), pez, clave='pez1'),
                                                                  C((-2, 1, -0.3), (4, 1, 1), pez, clave='pez2'),
                                                                  C((-2.5, 2, -0.6), (5, 1, 1), pez, clave='pez1')]))
    return raiz
