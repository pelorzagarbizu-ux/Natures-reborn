"""Iguana marina: negra grisácea con manchas rojizas y verdosas, cresta de púas desde la nuca a la cola, cabeza roma
cubierta de bultos blancos de sal, cola larga aplanada para nadar, garras largas."""
from molde4 import *
C_ = {'flanco': '2a2a2a', 'lomo': '1e1e1e', 'claro': '3a3634', 'vientre': '3a3632', 'cara': '4a4440', 'hocico': '5a524a', 'nariz': '1a1a1a',
      'ojo': '8a6a20', 'pata': '2a2a2a', 'unas': '8a8070', 'cola': '2a2a2a'}
def sal(p, cara, r):
    u, v, w, h = r
    p.liso(r, cara, hx('3a3632'))
    for x in range(u, u + w):
        for y in range(v, v + h):
            if p.rng.random() < 0.35:
                p.put(x, y, hx('e8e4dc'))
def modelo():
    raiz = cuadrupedo(C_, cuerpo=(6, 4, 11), pata=(2, 3), cabeza=(4, 3, 4), hocico=(3, 2, 1), oreja=(0, 0, 0), cola=('normal', 3, 14),
                      pies='zarpa', muslo=False, dib=[('placas', '2e2c2a'), ('motas', '8a3a2a', ('cuerpo',)), ('motas', '4a6a3a', ('cuerpo', 'cola'))])
    raiz.buscar('tail').rot = (0.05, 0, 0)
    raiz.buscar('head').cajas.append(C((-2, -3.5, -4), (4, 1, 4), sal, inflar=0.1))
    raiz.buscar('body').cajas.append(C((0, -3, -5), (0, 1, 10), crestas_f(), clave='cresta'))
    raiz.buscar('tail').cajas.append(C((0, -2.5, 0), (0, 1, 10), crestas_f(), clave='cresta'))
    for n in ('right_front_leg', 'left_front_leg', 'right_hind_leg', 'left_hind_leg'):
        p_ = raiz.buscar(n); p_.rot = (0, 0, 0.5 if 'right' in n else -0.5)
    return raiz
def crestas_f():
    def f(p, cara, r):
        u, v, w, h = r
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, hx('8a8a7a') if (x - u) % 2 == 0 or y > v else TRANSP)
    return f
