"""Sapo partero de cueva: sapo robusto y verrugoso que lleva los huevos enrollados en las patas traseras."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar

SEMILLA = [0]
BASE = {'LOMO': '8a7458', 'LOMO2': '76624a', 'VIENTRE': 'cbb89a', 'MOTA': '4a3a2a', 'OJO': '2a1c0c', 'PUPILA': 'e8c860', 'DENS': '0.12', 'VENA': 'a08a6a', 'HUEVO': 'ece0b0'}
TIPOS = [None] + [{'LOMO': '7c8a5c', 'LOMO2': '68764a', 'VIENTRE': 'c4cba0', 'MOTA': '3a4428', 'VENA': '8c9a70'},
                  {'LOMO': '7c808a', 'LOMO2': '686c76', 'VIENTRE': 'bcc0c8', 'MOTA': '363a46', 'VENA': '8c90a0', 'HUEVO': 'd8e4d0'},
                  {'LOMO': 'a8583a', 'LOMO2': '924830', 'VIENTRE': 'e0b890', 'MOTA': '4a2216', 'DENS': '0.2', 'VENA': 'b87a5a', 'HUEVO': 'f4ecb8'}]
FLAGS = ('DENS',)


def tipo():
    g = globals()
    d = dict(BASE)
    t = TIPOS[SEMILLA[0] // 13]
    if t:
        d.update(t)
    for k, v in d.items():
        g[k] = float(v) if k in FLAGS else hx(v)


def restaurar():
    globals().update({k: (float(v) if k in FLAGS else hx(v)) for k, v in BASE.items()})


def piel(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            t = (y - v) / max(1, h - 1)
            col = LOMO if p.rng.random() > 0.25 else LOMO2
            if (x + y) % 3 == 0:
                col = mezcla(col, LOMO2, 0.3)                       # piel húmeda con brillos
            if cara == 'abajo':
                col = mezcla(VIENTRE, VENA, 0.12 if (x * 3 + y) % 4 == 0 else 0.0)  # venas visibles al ser translúcida
            else:
                if cara in ('lado_a', 'lado_b') and t > 0.6:
                    col = mezcla(col, VIENTRE, 0.55)
                if p.rng.random() < DENS * (1.3 if cara == 'arriba' else 0.8):
                    col = MOTA
                elif (x * 5 + y * 3) % 7 == 0 and cara != 'abajo':
                    col = aclarar(col, 0.12) if p.rng.random() < 0.5 else oscurecer(col, 0.18)   # verrugas
                if cara == 'arriba' and (x - u) % 4 == 1 and p.rng.random() < 0.5:
                    col = mezcla(col, VENA, 0.35)
            p.put(x, y, col)


def cabeza_l(p, cara, r):
    u, v, w, h = r
    piel(p, cara, r)
    if cara in ('lado_a', 'lado_b'):
        for k in range(0, w):
            p.put(u + k, v + h - 1, oscurecer(LOMO, 0.5))           # boca ancha
        p.put(u + w // 2, v + h // 2, mezcla(LOMO, MOTA, 0.5))       # tímpano
    if cara == 'frente':
        for k in range(w):
            p.put(u + k, v + h - 1, oscurecer(LOMO, 0.5))
    if cara == 'arriba':
        p.put(u + w // 2, v + 1, oscurecer(LOMO, 0.3))


def hocico_l(p, cara, r):
    u, v, w, h = r
    piel(p, cara, r)
    if cara == 'frente':
        p.put(u + 1, v, oscurecer(LOMO, 0.55))
        p.put(u + w - 2, v, oscurecer(LOMO, 0.55))
        for k in range(w):
            p.put(u + k, v + h - 1, oscurecer(LOMO, 0.5))
    if cara in ('lado_a', 'lado_b'):
        p.put(u + w - 1, v, oscurecer(LOMO, 0.5))


def mandibula_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, mezcla(VIENTRE, LOMO, 0.2) if (x + y) % 2 else VIENTRE)


def garganta_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, mezcla(VIENTRE, VENA, 0.25) if (x * 2 + y) % 3 == 0 else aclarar(VIENTRE, 0.04))


def ojo_b(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, OJO)
    if cara == 'frente':
        p.put(u, v, PUPILA)
        p.put(u + w - 1, v + h - 1, mezcla(OJO, PUPILA, 0.25))
    elif cara in ('lado_a', 'lado_b'):
        p.put(u + w // 2, v + h // 2, PUPILA)
    else:
        p.put(u, v, oscurecer(OJO, 0.2))
        p.put(u + w - 1, v + h - 1, mezcla(OJO, LOMO, 0.35))


def parpado_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, mezcla(LOMO2, MOTA, 0.3) if p.rng.random() > 0.3 else LOMO2)


def huevos_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            col = HUEVO if (x + y) % 2 else aclarar(HUEVO, 0.08)
            if (x * 3 + y * 2) % 5 == 0:
                col = mezcla(col, MOTA, 0.35)                       # puntito del embrión
            p.put(x, y, col)


def pata_l(p, cara, r):
    u, v, w, h = r
    piel(p, cara, r)
    if cara in ('frente', 'lado_a', 'lado_b', 'detras'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, mezcla(LOMO, VIENTRE, 0.5))


def muslo_l(p, cara, r):
    u, v, w, h = r
    piel(p, cara, r)
    if cara in ('lado_a', 'lado_b'):
        for y in range(v, v + h, 2):
            p.put(u + w // 2, y, mezcla(LOMO, MOTA, 0.3))           # músculo marcado


def dedo_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, mezcla(VIENTRE, LOMO2, 0.3))
    if cara in ('frente', 'arriba'):
        p.put(u, v, aclarar(VIENTRE, 0.1))                          # almohadilla de la punta


def palma_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            col = mezcla(VIENTRE, LOMO2, 0.25)
            if (x - u) % 2 == 0 and cara in ('arriba', 'abajo'):
                col = mezcla(col, VENA, 0.35)                       # membrana entre los dedos
            p.put(x, y, col)


def modelo():
    tipo()
    cabeza = P('head', (0, 20.4, -3.2), cajas=[
        C((-2.5, -1.5, -4), (5, 3, 4), cabeza_l, clave='craneo'),
        C((-2, -0.5, -6), (4, 2, 2), hocico_l, clave='hocico'),
        C((-2, 1.5, -5.5), (4, 1, 5), mandibula_l, clave='mandibula'),
        C((-2, 1, -2.5), (4, 1, 3), garganta_l, clave='garganta'),
        C((-3.5, -3, -3.5), (2, 2, 2), ojo_b, clave='ojoD'),
        C((1.5, -3, -3.5), (2, 2, 2), ojo_b, clave='ojoI'),
        C((-3.5, -3.5, -3.5), (2, 1, 2), parpado_l, clave='parpadoD'),
        C((1.5, -3.5, -3.5), (2, 1, 2), parpado_l, clave='parpadoI'),
    ])
    body = P('body', (0, 21.4, 0), cajas=[
        C((-2.5, -2, -3), (5, 4, 7), piel, clave='torso'),
        C((-2, -2.5, 1), (4, 1, 3), piel, clave='lomo'),
        C((-2, -3, -1), (4, 1, 3), huevos_l, clave='huevos'),
        C((-1.5, -3.5, 0), (3, 1, 2), huevos_l, clave='huevos2'),
        C((-2, -1.5, -3.5), (4, 3, 1), piel, clave='pecho'),
        C((-3, -1, 0.5), (1, 2, 3), cabeza_l if False else piel, clave='parotida'),
        C((2, -1, 0.5), (1, 2, 3), piel, clave='parotida'),
    ])

    def delantera(n, x, s):
        return P(n, (x, 22, -2.2), (0, 0, s * 8), cajas=[
            C((-0.5, 0, -0.5), (1, 2, 1), pata_l, clave='brazo'),
            C((-1.5, 1.5, -1.5), (3, 1, 3), palma_l, clave='mano'),
            C((-1.5, 1.5, -2.5), (1, 1, 1), dedo_l, clave='dedo'),
            C((0.5, 1.5, -2.5), (1, 1, 1), dedo_l, clave='dedo')])

    def trasera(n, x, s):
        return P(n, (x, 21.6, 2.8), (0, 0, s * 6), cajas=[
            C((-1, -0.5, -1.5), (2, 3, 3), muslo_l, clave='muslo'),
            C((-0.5, 2, -2.5), (1, 1, 3), pata_l, clave='pierna'),
            C((-1.5, 0.5, -1), (1, 2, 2), huevos_l, clave='huevoPata'),
            C((0.5, 1, -0.5), (1, 1, 1), huevos_l, clave='huevoPata2'),
            C((-1.5, 2, -4.5), (3, 1, 3), palma_l, clave='pie'),
            C((-1.5, 2, -5.5), (1, 1, 1), dedo_l, clave='dedo'),
            C((0.5, 2, -5.5), (1, 1, 1), dedo_l, clave='dedo')])
    return P('root', hijos=[body, cabeza, delantera('right_front_leg', -2.4, -1), delantera('left_front_leg', 2.4, 1),
                            trasera('right_hind_leg', -2.9, -1), trasera('left_hind_leg', 2.9, 1)])
