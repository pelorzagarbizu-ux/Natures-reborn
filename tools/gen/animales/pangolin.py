"""Pangolín: cubierto de grandes escamas pardo oliva superpuestas como piñas, cabeza pequeña cónica con hocico fino
sin escamas, larga cola ancha también escamada, patas con uñas enormes. Se enrolla en bola."""
from molde4 import *
C_ = {'flanco': '7a6444', 'lomo': '6a5438', 'claro': '8a7450', 'vientre': 'c8b0a0', 'cara': 'c8b0a0', 'hocico': 'c0a494', 'nariz': '3a2a24',
      'pata': 'b49a88', 'unas': '3a302a', 'cola': '7a6444'}
def escamas(p, cara, r):
    u, v, w, h = r
    if cara == 'abajo':
        pelaje(p, r, cara, hx('c8b0a0'), hx('b8a090'), mechon=0.05); return
    for x in range(u, u + w):
        for y in range(v, v + h):
            fx, fy = (x - u) % 3, (y - v + ((x - u) // 3) % 2) % 3
            col = hx('7a6444')
            if fy == 2: col = hx('4a3a26')
            elif fx == 0: col = hx('5e4a30')
            elif fy == 0: col = hx('9a8458')
            p.put(x, y, col)
def modelo():
    raiz = cuadrupedo(C_, cuerpo=(6, 6, 11), pata=(2, 4), cabeza=(3, 3, 4), hocico=(2, 2, 2), oreja=(0, 0, 0), cola=('normal', 4, 10),
                      pies='zarpa', muslo=False, inclinacion=-8)
    body = raiz.buscar('body'); body.cajas[0].pintar = escamas
    t = raiz.buscar('tail'); t.cajas[0].pintar = escamas; t.cajas[0].tam = (4, 2, 10)
    raiz.buscar('head').cajas[0].pintar = escamas
    return raiz

# ojos bien visibles (2x2 con brillo)
OJOS = dict(modo='lado', iris='5a3a20', desde=1, fila=0, brillo=True)
