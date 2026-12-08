"""Casuario: plumaje negro brillante que parece pelo y cae como una falda, cuello azul eléctrico con la nuca roja,
dos barbas rojas colgando de la garganta, casco alto marrón sobre la cabeza, pico negro, patas gruesas gris amarillento
con tres dedos y una uña de daga en el dedo interior."""
from molde4 import *
C_ = {'flanco': '141214', 'ala': '141214', 'cuello': '2a6ac8', 'cabeza': '3a7ad8', 'vientre': '1a181a', 'cola': '141214', 'ojo': 'c88a20',
      'anillo_ojo': '1a4a98'}
ROJO = 'd02a2a'


def nuca(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            t = (y - v) / max(1, h - 1)
            p.put(x, y, mezcla(hx('2a6ac8'), hx(ROJO), min(1, t * 1.6)) if cara != 'frente' else hx('2a6ac8'))


def casco(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            t = (y - v) / max(1, h - 1)
            c = mezcla(hx('a8845a'), hx('6a4a2a'), t)
            if (x + y) % 4 == 0:
                c = oscurecer(c, 0.1)
            p.put(x, y, c)


def pata_ave(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            c = hx('8a8a6a') if (y - v) % 2 else hx('7a7a5a')   # escamas de la pata
            p.put(x, y, c)


def modelo():
    raiz = ave(C_, cuerpo=(10, 9, 13), cuello=(4, 9, -15), cabeza=(4, 4, 5), pico=(2, 2, 4), pico_color='1e1c1c', pata=(3, 11),
               ala=(1, 5, 7), cola=(6, 2, 3), pata_color='7a7a5a', inclinacion=-12)
    body = raiz.buscar('body')
    body.cajas += [C((-5.5, 1, -6.5), (1, 6, 13), flecos('141214', '2a282a'), clave='falda_l'),
                   C((4.5, 1, -6.5), (1, 6, 13), flecos('141214', '2a282a'), clave='falda_l'),
                   C((-5, 1, 6.2), (10, 6, 1), flecos('141214', '2a282a'), clave='falda_t'),
                   C((-4, -6, -5), (8, 2, 10), flecos('1e1c1e', '141214'), inflar=0.2, clave='melena')]
    cu = raiz.buscar('neck')
    cu.cajas.append(C((-2, -9, 1), (4, 5, 1), nuca, inflar=0.05, clave='nuca'))
    cab = raiz.buscar('head')
    cab.cajas += [C((-1, -7, -3), (2, 3, 5), casco, clave='casco'), C((-1, -9, -2), (2, 2, 3), casco, clave='casco2')]
    cab.hijos += [P('wattles', (0, 0, -1.5), cajas=[C((-1.5, 0, -0.5), (1, 4, 1), liso(ROJO), clave='barba'),
                                                    C((0.5, 0, -0.5), (1, 3, 1), liso('e84a2a'), clave='barba2')])]
    for n in ('right_leg', 'left_leg'):
        pt = raiz.buscar(n)
        pt.cajas[0].pintar = pata_ave
        pt.cajas.append(C((-2, -2, -2), (4, 4, 4), piel(C_, (), 'pata', 0), clave='muslo'))   # muslo con plumas
        pt.cajas.append(C((-0.5, 10, -4), (1, 1, 2), liso('2a2620'), clave='daga'))            # uña de daga
    return raiz
