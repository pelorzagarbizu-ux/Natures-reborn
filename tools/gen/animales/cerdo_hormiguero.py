"""Cerdo hormiguero: cuerpo arqueado, hocico largo tubular, orejas largas y cola gruesa."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar

SEMILLA = [0]
BASE = {'LOMO': 'b0a090', 'LOMO2': 'a09080', 'VIENTRE': 'd0c4b4', 'MOTA': 'c8a888', 'MOTA2': '5a4a40', 'OJO': '0a0808', 'NARIZ': 'd09898', 'DENS': '0.1'}
TIPOS = [None] + [{'LOMO': '8a7a6a', 'LOMO2': '7a6a5a', 'VIENTRE': 'b4a898'}, {'LOMO': 'c8a878', 'LOMO2': 'b89868', 'VIENTRE': 'e0c8a0'}, {'LOMO': 'd4c8c0', 'LOMO2': 'c4b8b0', 'VIENTRE': 'ece4dc', 'NARIZ': 'e8a8a8'}]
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


def pelo(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            t = (y - v) / max(1, h - 1)
            col = LOMO if p.rng.random() > 0.3 else LOMO2
            if (x * 3 + y * 5) % 7 < 2:
                col = mezcla(col, LOMO2, 0.5)                       # mechones
            if p.rng.random() < 0.08:
                col = aclarar(col, 0.12)
            if cara == 'arriba' and x == u + w // 2:
                col = mezcla(col, MOTA2, 0.35)                      # raya del lomo
            if cara == 'abajo' or (cara in ('lado_a', 'lado_b', 'frente', 'detras') and t > 0.7):
                col = mezcla(col, VIENTRE, 0.85 if cara == 'abajo' else 0.55)
            if cara == 'frente' and abs(x - (u + w / 2 - 0.5)) < 1 and t > 0.3:
                col = mezcla(col, VIENTRE, 0.7)                     # babero del pecho
            pass
            p.put(x, y, col)


def cara_l(p, cara, r):
    u, v, w, h = r
    pelo(p, cara, r)
    if cara == 'frente':
        for x in range(u, u + w):
            p.put(x, v + h - 1, MOTA2)                              # boca
        p.put(u + 1, v + 1, OJO); p.put(u + w - 2, v + 1, OJO)
        p.put(u + 1, v, oscurecer(LOMO2, 0.3)); p.put(u + w - 2, v, oscurecer(LOMO2, 0.3))   # cejas
        p.put(u + 1 if w > 3 else u, v + 1, OJO)
        if w >= 4:
            p.put(u + w // 2, v + h - 2, mezcla(VIENTRE, LOMO, 0.4))
    if cara in ('lado_a', 'lado_b'):
        ex = u + w - 2 if cara == 'lado_a' else u + 1
        p.put(ex, v + 1, OJO)
        p.put(ex, v, oscurecer(LOMO2, 0.3))
        p.put(u + w - 1 if cara == 'lado_a' else u, v + h - 1, MOTA2)


def hocico_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            c = mezcla(LOMO, VIENTRE, 0.55)
            if p.rng.random() < 0.15:
                c = aclarar(c, 0.1)
            p.put(x, y, c)
    if cara == 'frente':
        p.put(u + w // 2, v, NARIZ)
        if w > 1:
            p.put(u + w // 2 - 1, v, NARIZ)
        p.put(u, v + h - 1, MOTA2)
    if cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, mezcla(MOTA2, VIENTRE, 0.4))


def nariz_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, NARIZ)


def mejilla_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            c = mezcla(LOMO, VIENTRE, 0.35) if p.rng.random() > 0.3 else aclarar(mezcla(LOMO, VIENTRE, 0.35), 0.1)
            p.put(x, y, c)


def oreja_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            c = LOMO2 if p.rng.random() > 0.2 else MOTA2
            if cara == 'frente' and 0 < x - u < w - 1 and y - v > 0:
                c = mezcla(NARIZ, VIENTRE, 0.5)                     # interior de la oreja
            if y == v:
                c = oscurecer(c, 0.2)                               # borde
            p.put(x, y, c)


def pelaje_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            if p.rng.random() < 0.15:
                c = LOMO if p.rng.random() > 0.4 else LOMO2
                if p.rng.random() < 0.3:
                    c = aclarar(c, 0.18)
                if cara == 'abajo' or (y - v) / max(1, h - 1) > 0.7:
                    c = mezcla(c, VIENTRE, 0.5)
                p.put(x, y, c)
            else:
                p.put(x, y, TRANSP)


def punta_oreja_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, MOTA2)


def ojo_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, OJO)
    p.put(u, v, aclarar(OJO, 0.55) if cara in ('frente', 'lado_a', 'lado_b') else OJO)   # brillo


def ceja_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, oscurecer(mezcla(LOMO2, MOTA2, 0.4), 0.1) if p.rng.random() > 0.3 else MOTA2)


def mandibula_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, mezcla(VIENTRE, LOMO, 0.25) if p.rng.random() > 0.2 else aclarar(VIENTRE, 0.05))


def vientre_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, mezcla(VIENTRE, LOMO2, 0.3) if p.rng.random() > 0.25 else VIENTRE)


def colmillo_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, (240, 236, 220))


def bigote_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, mezcla(LOMO2, VIENTRE, 0.45))


def cerda_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, mezcla(LOMO2, MOTA2, 0.5) if p.rng.random() > 0.3 else oscurecer(LOMO2, 0.25))


def muslo_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            col = LOMO if p.rng.random() > 0.3 else LOMO2
            if (x * 3 + y * 5) % 7 < 2:
                col = mezcla(col, LOMO2, 0.5)
            p.put(x, y, col)


def pata_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            col = LOMO if p.rng.random() > 0.3 else LOMO2
            if (x * 3 + y * 5) % 7 < 2:
                col = mezcla(col, LOMO2, 0.5)
            if y >= v + h - 2:
                col = mezcla(col, MOTA2, 0.7)                       # patas más oscuras
            p.put(x, y, col)


def garra_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, mezcla(VIENTRE, MOTA2, 0.35))


def punta_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, MOTA2 if p.rng.random() > 0.2 else oscurecer(MOTA2, 0.2))


def cola_l(p, cara, r):
    pelo(p, cara, r)
    u, v, w, h = r
    if 0:
        for x in range(u, u + w):
            for y in range(v, v + h):
                if (x - u + y - v) % 4 < 1 and cara != 'abajo':
                    p.put(x, y, MOTA2)                              # anillos de la cola


def modelo():
    tipo()
    cabeza = P('head', (0, 15.4, -4), cajas=[
        C((-1.5, -2, -4), (3, 4, 4), cara_l, clave='craneo'),
        C((-1, -1.5, -8), (2, 3, 4), hocico_l, clave='hocico'),
        C((-1, 1.5, -7.5), (2, 1, 6), mandibula_l, clave='mandibula'),
        C((-0.5, -2.5, -8), (1, 1, 4), hocico_l, clave='puente'),
        C((-2, -1, -7.5), (1, 2, 3), mejilla_l, clave='belfo'),
        C((1, -1, -7.5), (1, 2, 3), mejilla_l, clave='belfo'),
        C((-2.5, 1.5, -3), (1, 1, 2), mejilla_l, clave='barba'),
        C((1.5, 1.5, -3), (1, 1, 2), mejilla_l, clave='barba'),
        C((-0.5, -1.5, -9), (1, 1, 1), nariz_l, clave='nariz'),
        C((-1.5, -3, -3.5), (3, 1, 2), ceja_l, clave='ceja'),
        C((-2, -1, -3.5), (1, 1, 1), ojo_l, clave='ojo'),
        C((1, -1, -3.5), (1, 1, 1), ojo_l, clave='ojo'),
        C((-2, -2.5, -4.5), (4, 5, 5), pelaje_l, clave='furC'),
        C((-2.5, -0.5, -3), (1, 2, 3), mejilla_l, clave='mejilla'),
        C((1.5, -0.5, -3), (1, 2, 3), mejilla_l, clave='mejilla'),
        C((-1.5, -5, -2.5), (1, 3, 1), oreja_l, clave='orejaD'),
        C((0.5, -5, -2.5), (1, 3, 1), oreja_l, clave='orejaI'),
    ])
    cola = P('tail', (0, -0.6, 4.5), cajas=[
        C((-1.5, -1.5, 0), (3, 3, 6), cola_l, clave='cola'),
        C((-1.5, -1.5, 6), (3, 3, 2), punta_l, clave='punta'),
        C((-2, -2, -0.5), (4, 4, 9), pelaje_l, clave='furT')])
    body = P('body', (0, 16, 0), cajas=[
        C((-3, -3, -4.5), (6, 6, 9), pelo, clave='torso'),
        C((-3.5, -3.5, -5), (7, 7, 10), pelaje_l, clave='furB'),
        C((-3, -3.5, -4.5), (6, 6, 3), pelo, clave='pecho'),
        C((-3, -3, 1.5), (6, 6, 3), pelo, clave='grupa'),
        C((-2, -3, -6), (4, 5, 2), pelo, clave='cuello'),
        C((-2, 3, -2.5), (4, 1, 5), vientre_l, clave='barriga'),
        C((-4, -2.5, 1.5), (1, 4, 3), pelo, clave='anca'),
        C((3, -2.5, 1.5), (1, 4, 3), pelo, clave='anca'),
        C((-4, -2.5, -4.5), (1, 4, 3), pelo, clave='hombro'),
        C((3, -2.5, -4.5), (1, 4, 3), pelo, clave='hombro'),
        C((-2, -4, -1.8), (4, 1, 4), pelo, clave='lomo'),
        C((-2.5, 2.5, -5), (5, 1, 2), vientre_l, clave='gola'),
        C((-2, 3.5, -1.5), (1, 1, 1), vientre_l, clave='fleco'),
        C((1, 3.5, -1.5), (1, 1, 1), vientre_l, clave='fleco'),
        C((-2, 3.5, 0.5), (1, 1, 1), vientre_l, clave='fleco'),
        C((1, 3.5, 0.5), (1, 1, 1), vientre_l, clave='fleco'),
    ], hijos=[cola])

    def pata(n, x, z):
        return P(n, (x, 18.5, z), cajas=[
            C((-1.5, 0, -1.5), (3, 2, 3), muslo_l, clave='muslo'),
            C((-1, 2, -1), (2, 3, 2), pata_l, clave='canilla'),
            C((-1.5, 4.5, -2.5), (3, 1, 4), pata_l, clave='zarpa'),
            C((-1, 1, 1), (1, 1, 1), pata_l, clave='jarrete'),
            C((-1.5, 4.5, -3.5), (1, 1, 1), garra_l, clave='dedo'),
            C((-0.5, 4.5, -3.5), (1, 1, 1), garra_l, clave='dedo'),
            C((0.5, 4.5, -3.5), (1, 1, 1), garra_l, clave='dedo'),
            C((-1, 4.5, -2.5), (1, 1, 1), garra_l, clave='garra'),
            C((0, 4.5, -2.5), (1, 1, 1), garra_l, clave='garra'),
        ])
    return P('root', hijos=[body, cabeza, pata('right_front_leg', -2, -3), pata('left_front_leg', 2, -3),
                            pata('right_hind_leg', -2, 3), pata('left_hind_leg', 2, 3)])
