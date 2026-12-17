"""Cóndor andino: enorme, negro con grandes paneles blancos en las alas, collar de plumón blanco, cabeza y cuello desnudos
gris rojizos con cresta carnosa en el macho, pico ganchudo."""
from molde4 import *
C_ = {'flanco': '161416', 'ala': '161416', 'punta_ala': '1e1c1e', 'cuello': '8a5a4a', 'cabeza': '7a4a3a', 'vientre': '1a181a', 'cola': '161416', 'ojo': '6a3a2a'}
def panel(p, cara, r):
    u, v, w, h = r
    plumon(p, r, cara, hx('161416'), hx('0e0c0e'), hx('262426'))
    if cara in ('lado_a', 'lado_b', 'arriba'):
        for x in range(u, u + w):
            for y in range(v, v + h):
                k = (x - u) if cara == 'lado_b' else (u + w - 1 - x)
                if cara == 'arriba' or 2 <= k <= w - 4:
                    if cara != 'arriba' or 2 <= (y - v) <= h - 4:
                        p.put(x, y, hx('e8e4e0') if p.rng.random() > 0.1 else hx('c8c4c0'))
def modelo():
    raiz = ave(C_, cuerpo=(7, 7, 12), cuello=(3, 4, -30), cabeza=(3, 3, 4), pico=(2, 2, 2), pico_color='d8c8a8', pata=(2, 5), ala=(1, 7, 13),
               cola=(6, 1, 6), pata_color='6a6058', inclinacion=-15)
    for n in ('right_wing', 'left_wing'):
        raiz.buscar(n).cajas[0].pintar = panel
    raiz.buscar('neck').cajas.append(C((-2.5, -1, -2.5), (5, 2, 5), liso('f2f0ec'), clave='collar'))
    raiz.buscar('head').cajas.append(C((-0.5, -4, -2), (1, 1, 3), liso('6a2a24'), clave='cresta'))
    return raiz

# ojos bien visibles (2x2 con brillo)
OJOS = dict(modo='lado', iris='8a2a1a', desde=1, fila=0, brillo=True)
