"""Equidna: bola de púas cortas amarillentas con punta oscura sobre pelo pardo, hocico largo fino como un tubo,
patas cortas con garras grandes vueltas hacia atrás."""
from molde4 import *
C_ = {'flanco': '4a3a2a', 'lomo': '3a2e22', 'claro': '5a4a38', 'vientre': '4a3a2a', 'cara': '4a3a2a', 'hocico': '2a2420', 'nariz': '141010',
      'pata': '3a2e22', 'unas': '1a1410'}
def puas_cortas(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, hx('4a3a2a'), hx('5a4a38'), mechon=0.1)
    if cara != 'abajo':
        # púas sueltas al azar: base crema, punta oscura y alguna más corta y amarillenta
        for x in range(u, u + w):
            for y in range(v, v + h):
                t = p.rng.random()
                if t < 0.30:
                    p.put(x, y, hx('e8d8a0'))
                    if y > v and p.rng.random() < 0.7:
                        p.put(x, y - 1, hx('241a12'))
                elif t < 0.42:
                    p.put(x, y, hx('c8b070'))
def modelo():
    raiz = cuadrupedo(C_, cuerpo=(6, 4, 8), pata=(2, 3), cabeza=(3, 3, 3), hocico=(1, 1, 5), oreja=(0, 0, 0), cola=('nada', 0, 0),
                      pies='zarpa', muslo=False)
    b = raiz.buscar('body'); b.cajas[0].pintar = puas_cortas
    b.cajas.append(C((-3, -2.5, -4), (6, 1, 8), puas_cortas, inflar=0.3, clave='lomo'))
    raiz.buscar('head').hijos.append(P('tongue', (0, 0.5, -7.5), cajas=[C((-0.5, 0, -3), (1, 0, 3), liso('d86a7a'))]))
    def huevo(p, cara, r):
        u, v, w, h = r
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, hx('f0e8d4') if (x + y) % 3 else hx('d8ccb0'))
    raiz.buscar('body').hijos.append(P('egg', (0, 2, 0), cajas=[C((-1, 0, -1.5), (2, 1.5, 3), huevo)]))
    return raiz
