"""Alce: enorme, patas largas, hocico colgante, papada y astas palmeadas gigantes."""
from modelo import C, P
from comun import *

PELO = hx('4a3426'); PELO_CL = hx('5e4432'); PELO_OS = hx('33231a'); PATA = hx('a08a6a'); PATA_OS = hx('7a664c')
ASTA = hx('d6c49e'); ASTA_OS = hx('a8946c'); OJO = hx('0c0806'); HOCICO = hx('3a2a20'); PEZUNA = hx('1e1814')


def pata(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            k = (y - v) / max(1, h - 1)
            c = PELO_OS if k < 0.35 else (PATA if p.rng.random() > 0.1 else PATA_OS)
            if y >= v + h - 2:
                c = PEZUNA
            p.put(x, y, c)


def asta(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, ASTA if p.rng.random() > 0.15 else ASTA_OS)


def palma(lado):
    s = -1 if lado == 'r' else 1
    x0 = -8 if lado == 'r' else 0
    return [
        C((x0, -1, -1), (8, 1, 6), asta, clave='palma'),            # pala
        C((-0.5 + s * 1, -1, 0), (1, 1, 1), asta, clave='base'),    # raíz
        C((x0 + (0 if lado == 'r' else 7), -3, -1), (1, 2, 1), asta, clave='punta'),
        C((x0 + (2 if lado == 'r' else 5), -3, 0), (1, 2, 1), asta, clave='punta'),
        C((x0 + (4 if lado == 'r' else 3), -3, 2), (1, 2, 1), asta, clave='punta'),
        C((x0 + (1 if lado == 'r' else 6), -3, 4), (1, 2, 1), asta, clave='punta'),
    ]


def modelo():
    cuerpo = P('body', (0, 4, 0), cajas=[
        C((-5, -5, -9), (10, 11, 18), pelo(PELO, PELO_CL, PELO_OS)),
        C((-5.5, -7, -9.5), (11, 4, 9), pelo(PELO_OS, PELO)),   # cruz alta
    ], hijos=[P('tail', (0, -3, 9), (20, 0, 0), cajas=[C((-1, 0, 0), (2, 3, 1), liso(PELO_OS))])])
    cabeza = P('head', (0, 0, -9.5), (35, 0, 0), cajas=[
        C((-2.5, -3.5, -4), (5, 6, 5), pelo(PELO, PELO_CL), detalle=ojos_lado(OJO, desde_frente=1, fila=1)),
        C((-2.5, -2.5, -10), (5, 5, 6), pelo(PELO_CL, PELO)),
        C((-2.5, 1.5, -11), (5, 2, 2), liso(HOCICO)),                 # hocico colgante
        C((0, 2.5, -6), (0, 5, 3), plano_recortado(PELO_OS, None, 0.9, desde_abajo=False)),   # papada
    ], hijos=[
        P('right_antler', (-2.5, -3.5, -2), (-20, 0, -15), cajas=palma('r')),
        P('left_antler', (2.5, -3.5, -2), (-20, 0, 15), cajas=palma('l')),
        P('right_ear', (-2.5, -2.5, -0.5), (0, 0, -70), cajas=[C((-0.5, -3, -1), (1, 3, 2), liso(PELO), clave='oreja')]),
        P('left_ear', (2.5, -2.5, -0.5), (0, 0, 70), cajas=[C((-0.5, -3, -1), (1, 3, 2), liso(PELO), clave='oreja')]),
    ])
    p = lambda n, x, z: P(n, (x, 9, z), cajas=[C((-1.5, 0, -1.5), (3, 15, 3), pata, clave='pata')])
    return P('root', hijos=[
        cuerpo, cabeza,
        p('right_front_leg', -3, -6.5), p('left_front_leg', 3, -6.5),
        p('right_hind_leg', -3, 6.5), p('left_hind_leg', 3, 6.5),
    ])
