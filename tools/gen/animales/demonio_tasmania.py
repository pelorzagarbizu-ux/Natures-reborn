"""Demonio de Tasmania: negro con una franja blanca en el pecho (y a veces en el anca), cabeza enorme y ancha,
orejas rojizas sin pelo por dentro, mandíbula potente con dientes, cola gruesa corta."""
from molde4 import *
C_ = {'flanco': '1a1616', 'lomo': '141010', 'claro': '262020', 'vientre': '1e1a1a', 'cara': '1a1616', 'hocico': '2a2222', 'nariz': 'c87878',
      'ojo': '0a0808', 'pata': '1a1616', 'unas': '8a8078', 'cola': '1a1616'}
def mandibula(p, cara, r):
    u, v, w, h = r
    p.liso(r, cara, hx('2a2222'))
    if cara == 'frente' or cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):
            p.put(x, v, hx('f0ece0') if (x - u) % 2 == 0 else hx('8a2a2a'))
def modelo():
    raiz = cuadrupedo(C_, cuerpo=(6, 6, 9), pata=(2, 5), cabeza=(6, 5, 5), hocico=(4, 2, 3), oreja=(2, 2, 1), orejas_rot=25,
                      interior_oreja='c86a6a', cola=('normal', 3, 4), pies='zarpa', mandibula=True, dib=[('franja_pecho', 'f0ece4')])
    raiz.buscar('jaw').cajas[0].pintar = mandibula
    return raiz
