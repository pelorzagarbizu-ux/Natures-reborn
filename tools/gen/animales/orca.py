"""Orca (Orcinus orca): negra brillante con el vientre blanco que sube por los costados detrás de la aleta, parche blanco
ovalado tras el ojo, silla gris detrás de la aleta dorsal altísima (macho), cabeza redondeada con la mandíbula blanca, aletas
pectorales anchas como remos y cola con muesca. Variantes: clásica, antártica (capa gris pizarra y tinte amarillento), de silla
abierta (silla grande y parche grande) y leucística (casi blanca; rara)."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar, TRANSP

SEMILLA = [0]
BASE = dict(LOMO='0e0e10', VIENTRE='f4f4f2', SILLA='6a6a70', PARCHE='f4f4f2', OJO='1a1010', ANILLO='4a4a52', ENCIA='c86a7a', DIENTE='fffcf0', TINTE='f4f4f2')
TIPOS = [None,
         dict(LOMO='26282e', VIENTRE='f0ecdc', SILLA='4a4c54', PARCHE='f0ecdc', TINTE='ece4c0', ANILLO='5a5c64'),
         dict(LOMO='101012', SILLA='a4a4aa', PARCHE='ffffff', ANILLO='54545c'),
         dict(LOMO='b4b0ac', VIENTRE='fffaf4', SILLA='d8d4d0', PARCHE='fffaf4', TINTE='fff4e8', OJO='3a2a2a', ANILLO='9a8a8a')]


def tipo():
    g = globals()
    d = dict(BASE)
    t = TIPOS[SEMILLA[0] // 13]
    if t:
        d.update(t)
    for k, v in d.items():
        g[k] = hx(v)


def restaurar():
    globals().update({k: hx(v) for k, v in BASE.items()})


def frente_de(cara, x, u, w):
    """0 en el morro, 1 en la cola, para las caras laterales."""
    return (u + w - 1 - x) / max(1, w - 1) if cara == 'lado_a' else (x - u) / max(1, w - 1)


def piel(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            t = (y - v) / max(1, h - 1)
            if cara == 'abajo':
                col = VIENTRE if p.rng.random() > 0.1 else TINTE
            elif cara == 'arriba':
                col = aclarar(LOMO, 0.05) if p.rng.random() < 0.15 else LOMO
                if (y - v) > h * 0.55:
                    col = SILLA if p.rng.random() > 0.12 else LOMO     # silla gris tras la aleta
            elif cara in ('lado_a', 'lado_b'):
                f = frente_de(cara, x, u, w)
                corte = 0.62
                if 0.42 < f < 0.9:
                    corte = 0.62 - 0.26 * min(1.0, (f - 0.42) / 0.12) * (1 if f < 0.8 else max(0.0, (0.9 - f) / 0.1))   # el blanco sube por el costado
                col = LOMO if t < corte else (VIENTRE if p.rng.random() > 0.1 else TINTE)
                if 0.5 < f < 0.78 and t < 0.3:
                    col = SILLA if p.rng.random() > 0.15 else LOMO
                elif col == LOMO and p.rng.random() < 0.12:
                    col = aclarar(LOMO, 0.06)
                if abs(t - corte) < 0.04 and p.rng.random() < 0.5:
                    col = mezcla(LOMO, VIENTRE, 0.5)
            else:
                col = LOMO if t < 0.6 else VIENTRE
            p.put(x, y, col)


def cabeza_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            t = (y - v) / max(1, h - 1)
            if cara == 'abajo':
                col = VIENTRE
            elif cara == 'arriba':
                col = LOMO if p.rng.random() > 0.12 else aclarar(LOMO, 0.06)
            else:
                col = LOMO if t < 0.66 else VIENTRE                       # mandíbula blanca
                if p.rng.random() < 0.1 and col == LOMO:
                    col = aclarar(LOMO, 0.06)
            p.put(x, y, col)
    if cara in ('lado_a', 'lado_b'):
        for dx in (3, 4, 5, 6):
            for dy in (1, 2):
                xx = (u + w - 1 - dx) if cara == 'lado_a' else (u + dx)
                p.put(xx, v + dy, PARCHE)                                    # parche blanco tras el ojo
        for dy in (1, 2):
            xx = (u + w - 3) if cara == 'lado_a' else (u + 2)
            p.put(xx, v + dy + 1, ANILLO)
        ox = (u + w - 3) if cara == 'lado_a' else (u + 2)
        p.put(ox, v + 2, OJO)                                                # ojo pequeño


def melon_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, LOMO if (cara != 'abajo' and (y - v) / max(1, h - 1) < 0.7) else VIENTRE)


def mandibula(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, VIENTRE if cara != 'arriba' else ENCIA)
    if cara == 'arriba':
        for x in range(u, u + w, 2):
            p.put(x, v, DIENTE)                                              # dientes


def silla_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, SILLA if p.rng.random() > 0.12 else LOMO)


def aleta_oscura(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, VIENTRE if cara == 'abajo' else (LOMO if p.rng.random() > 0.1 else aclarar(LOMO, 0.06)))


def dorsal_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, LOMO if p.rng.random() > 0.08 else aclarar(LOMO, 0.08))


def caudal_l(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, VIENTRE if cara == 'abajo' else (LOMO if p.rng.random() > 0.1 else aclarar(LOMO, 0.06)))


def cola_l(p, cara, r):
    piel(p, cara, r)


def modelo():
    tipo()
    cuerpo = P('body', (0, 17, 0), cajas=[
        C((-6, -6, -9), (12, 12, 18), piel, clave='torso'),
        C((-5, -7, -6), (10, 1, 8), piel, clave='lomo'),
        C((-3, -7, 2), (6, 1, 6), silla_l, clave='silla'),
        C((-5, 6, -6), (10, 1, 12), piel, clave='quilla'),
        C((-0.5, -13, 0), (1, 6, 7), dorsal_l, clave='dorsal1'),
        C((-0.5, -18, 1), (1, 5, 5), dorsal_l, clave='dorsal2'),
        C((-0.5, -21, 2), (1, 3, 3), dorsal_l, clave='dorsal3'),
    ], hijos=[
        P('head', (0, 0, -9), cajas=[
            C((-5, -4.5, -8), (10, 9, 8), cabeza_l, clave='craneo'),
            C((-4, -3.5, -10), (8, 5, 2), melon_l, clave='melon'),
            C((-4, -4, -1), (8, 8, 3), piel, clave='nuca'),
        ], hijos=[P('jaw', (0, 3, -1), cajas=[C((-4, 0, -7), (8, 1, 7), mandibula, clave='mandibula')])]),
        P('tail', (0, 0, 9), cajas=[
            C((-4, -4, 0), (8, 8, 8), cola_l, clave='cola'),
            C((-3, -3, 8), (6, 6, 3), cola_l, clave='cola2'),
        ], hijos=[P('tail_fin', (0, 0, 11), cajas=[
            C((-9, -0.5, 0), (8, 1, 6), caudal_l, clave='caudal'),
            C((1, -0.5, 0), (8, 1, 6), caudal_l, clave='caudal'),
            C((-1, -0.5, 0), (2, 1, 3), caudal_l, clave='caudal_c'),
        ])]),
        P('right_fin', (-6, 4, -4), (0, 0, 30), cajas=[
            C((-6, 0, -3), (6, 1, 6), aleta_oscura, clave='pecho'),
            C((-9, 0, -2), (3, 1, 4), aleta_oscura, clave='pecho_p'),
        ]),
        P('left_fin', (6, 4, -4), (0, 0, -30), cajas=[
            C((0, 0, -3), (6, 1, 6), aleta_oscura, clave='pecho'),
            C((6, 0, -2), (3, 1, 4), aleta_oscura, clave='pecho_p'),
        ]),
    ])
    return P('root', hijos=[cuerpo])
