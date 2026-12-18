"""Jabalí: lomo alto con crin erizada, cabeza grande, jeta y colmillos curvos."""
from modelo import C, P
from comun import *

PELO = hx('5a4a3a'); PELO_CL = hx('7a6a58'); PELO_OS = hx('3a2e24')
CRIN = hx('231a13'); CRIN_P = hx('5d4a38')
JETA = hx('3a2c27'); NARIZ = hx('6e4b45'); FOSA = hx('1d1512')
MARFIL = hx('eee3c8'); MARFIL_OS = hx('cdbf9d')
PEZUNA = hx('1e1814')
CABEZA = hx('665544')
SEMILLA = [0]
# Tipos: 0 europeo (pardo oscuro), 1 mediterráneo (gris pardo claro), 2 siberiano (casi negro, de pelo largo)
TIPOS = [None,
         dict(PELO='7a6a58', PELO_CL='9a8a76', PELO_OS='4a3e32', CRIN='3a2e24', CRIN_P='8a7a66', JETA='4a3a32', CABEZA='8a7a68'),
         dict(PELO='2a221c', PELO_CL='4a3e34', PELO_OS='1a1410', CRIN='0e0a08', CRIN_P='3e3228', JETA='241a16', CABEZA='3a2e26')]
BASE = {k: globals()[k] for k in ('PELO', 'PELO_CL', 'PELO_OS', 'CRIN', 'CRIN_P', 'JETA', 'CABEZA')}


def tipo():
    g = globals()
    t = TIPOS[SEMILLA[0] // 13]
    for k, v in BASE.items():
        g[k] = hx(t[k]) if t else v


def pata_pinta(p, cara, r):
    p.pelo(r, cara, PELO_OS, ruido=0.1)
    u, v, w, h = r
    if cara != 'arriba':
        for x in range(u, u + w):
            for y in range(v + h - 2, v + h):
                p.put(x, y, PEZUNA)


def colmillo(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, MARFIL if y < v + h - 1 else MARFIL_OS)


OJOS = dict(modo='lado', iris='c8902a', desde=1)


def modelo():
    tipo()
    cuerpo = P('body', (0, 13, 1), cajas=[
        C((-4.5, -4.5, -8), (9, 9, 15), pelo(PELO, PELO_CL, PELO_OS, vientre=hx('3c3027'))),
        C((-5, -6.5, -8.5), (10, 5, 8), pelo(PELO_OS, PELO, CRIN)),                 # cruz alta (hombros)
    ], hijos=[
        P('mane', (0, -6.5, -4), cajas=[C((0, -3, -5), (0, 3, 13), plano_recortado(CRIN, CRIN_P, 0.8))]),
        P('tail', (0, -2.5, 7), (12, 0, 0), cajas=[
            C((-0.5, 0, 0), (1, 5, 1), pelo(PELO_OS)),
            C((-1, 4, -0.5), (2, 2, 2), liso(CRIN)),
        ]),
    ])
    cabeza = P('head', (0, 11.5, -7.2), (12, 0, 0), cajas=[
        C((-3.5, -3.5, -6), (7, 7, 6), pelo(CABEZA, PELO_CL, PELO_OS),
          detalle=ojos_lado(hx('120d0a'), desde_frente=1, fila=2, brillo=None, ceja=hx('1e1712'))),
        C((-2, -0.5, -10), (4, 4, 4), pelo(JETA, ruido=0.08)),                        # hocico
        C((-2, -0.5, -10.5), (4, 3, 1), liso(NARIZ), detalle=nariz_frente(FOSA, 4, 1, None)),  # disco nasal
    ], hijos=[
        P('right_ear', (-2.5, -3.5, -2), (0, 0, -25), cajas=[C((-1, -3, 0), (2, 3, 1), pelo(PELO_OS))]),
        P('left_ear', (2.5, -3.5, -2), (0, 0, 25), cajas=[C((-1, -3, 0), (2, 3, 1), pelo(PELO_OS))]),
        P('jaw', (0, 3.5, -5), cajas=[C((-1.5, 0, -4.5), (3, 1, 4), liso(JETA))]),
        P('right_tusk', (-2.2, 2, -8.5), (-20, 0, -10), cajas=[C((-0.5, -3, -0.5), (1, 3, 1), colmillo, clave='colmillo')]),
        P('left_tusk', (2.2, 2, -8.5), (-20, 0, 10), cajas=[C((-0.5, -3, -0.5), (1, 3, 1), colmillo, clave='colmillo')]),
    ])
    pata = lambda n, x, z: P(n, (x, 17.5, z), cajas=[C((-1.5, 0, -1.5), (3, 6.5, 3), pata_pinta, clave='pata')])
    return P('root', hijos=[
        cuerpo, cabeza,
        pata('right_front_leg', -2.6, -4.5), pata('left_front_leg', 2.6, -4.5),
        pata('right_hind_leg', -2.6, 5.5), pata('left_hind_leg', 2.6, 5.5),
    ])


def cria(img, raiz):
    """Jabato: pelaje más claro con rayas crema a lo largo del lomo."""
    from pintura import Pincel
    import random
    p = Pincel(img, random.Random(3))
    for parte in raiz.todas():
        for c in parte.cajas:
            if c.pintar.__name__ == 'f' and parte.nombre in ('body',):
                for nombre, r in c.caras().items():
                    u, v, w, h = r
                    if nombre in ('lado_a', 'lado_b', 'arriba'):
                        for y in range(v, v + h):
                            for x in range(u, u + w):
                                base = hx('7a5b3e') if (y - v) % 3 else hx('d8c08e')
                                if nombre == 'arriba':
                                    base = hx('7a5b3e') if (x - u) % 3 else hx('d8c08e')
                                p.put(x, y, base if p.rng.random() > 0.1 else aclarar(base, 0.1))
    return img
