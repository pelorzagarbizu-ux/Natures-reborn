"""Alce (v2, más alargado): cuerpo largo y profundo con cruz muy alta y grupa caída, patas larguísimas grisáceas,
cabeza larga con morro colgante y belfo, papada (campana), astas palmeadas enormes con puntas."""
from modelo import C, P
from comun import *
from pintura import pelaje, mezcla, oscurecer, aclarar

LOMO = hx('2e1f16'); PELO = hx('4a3122'); PELO_CL = hx('5f4230'); VIENTRE = hx('251812')
PATA = hx('9a8a72'); PATA_OS = hx('766652'); ASTA = hx('d9c8a0'); ASTA_OS = hx('a8936a'); ASTA_P = hx('efe4c8')
OJO = hx('0a0604'); MORRO = hx('3a281e'); NARIZ = hx('1c1410'); PEZUNA = hx('1e1814')


SEMILLA = [0]
# lomo, pelo, pelo claro, vientre, pata, pata oscura, morro
TIPOS = [
    ('2e1f16', '4a3122', '5f4230', '251812', '9a8a72', '766652', '3a281e'),   # americano
    ('1f140e', '33211a', '46301f', '190f0a', '87765e', '665640', '2a1c15'),   # de Alaska: gigante y casi negro
    ('4e4038', '6e5c4e', '857262', '3e332c', 'bcb0a0', '968a7a', '57453a'),   # europeo: pardo grisáceo
    ('d8cfbe', 'ebe4d4', 'f6f1e6', 'c6bba8', 'e2dac8', 'c4b9a4', 'bfae9a'),   # blanco (muy raro)
]


def especie():
    return SEMILLA[0] // 13


def solo(especies, pintar):
    """Caja que solo existe en algunas especies (todas comparten la forma)."""
    def f(p, c, r):
        if especie() in especies:
            pintar(p, c, r)
    f.invisible = lambda: especie() not in especies
    return f


def piel(p, cara, r):
    if cara == 'abajo':
        pelaje(p, r, cara, VIENTRE, VIENTRE)
        return
    pelaje(p, r, cara, LOMO if cara == 'arriba' else PELO, mezcla(PELO, VIENTRE, 0.4), mechon=0.1, densidad=0.28)


def cruz(p, cara, r):
    pelaje(p, r, cara, LOMO, PELO, mechon=0.12, densidad=0.35)


def pata(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, PATA, PATA_OS, mechon=0.06)
    for x in range(u, u + w):
        for y in range(v + h - 2, v + h):
            p.put(x, y, PEZUNA)


def muslo(p, cara, r):
    pelaje(p, r, cara, PELO, mezcla(PELO, PATA, 0.5), mechon=0.08)


def cabeza_pinta(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, PELO, PELO_CL, mechon=0.08)
    if cara in ('lado_a', 'lado_b'):
        x = u + w - 2 if cara == 'lado_a' else u + 1
        p.put(x, v + 2, OJO)
        p.put(x, v + 1, oscurecer(PELO, 0.3))


def morro(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, MORRO, PELO, mechon=0.06)
    if cara == 'frente':
        p.put(u + 1, v + h - 3, NARIZ); p.put(u + w - 2, v + h - 3, NARIZ)
        for x in range(u, u + w):
            p.put(x, v + h - 1, oscurecer(MORRO, 0.3))


def asta(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            c = ASTA if p.rng.random() > 0.12 else ASTA_OS
            if cara == 'abajo':
                c = ASTA_OS
            p.put(x, y, c)
    if cara == 'arriba':
        for x in range(u, u + w, 2):
            p.put(x, v, ASTA_P)


def palma(lado):
    """Pala ancha con cinco puntas en el borde exterior y una en la base delantera."""
    der = lado == 'r'
    x0 = -9 if der else 0
    pala, rama = solo((0, 1, 3), asta), solo((2,), asta)
    cajas = [
        C((-0.5 + (-1 if der else 0), -1, 0), (2, 2, 2), asta, clave='raiz'),
        C((x0, -1.5, -1.5), (9, 1, 7), pala, clave='pala'),
        C((x0 + (1 if der else 1), -2, -1), (7, 1, 5), pala, clave='pala_alta'),
        C((x0 + (2 if der else 3), -1, -3), (1, 1, 2), asta, clave='brow'),      # punta delantera
    ]
    for k, z in enumerate((-1.5, 0.5, 2.5, 4.5)):
        xp = x0 if der else x0 + 8
        cajas.append(C((xp, -4, z), (1, 3, 1), pala, clave='punta'))
    cajas.append(C((x0 + (2 if der else 6), -4, 5), (1, 3, 1), pala, clave='punta'))
    # Alaska: la pala se alarga hacia fuera, con dos puntas más
    fuera = x0 - 6 if der else x0 + 9
    cajas.append(C((fuera, -2.5, -1), (6, 1, 6), solo((1,), asta), clave='ala'))
    for z in (-1, 1.5, 4):
        cajas.append(C((fuera if der else fuera + 5, -7.5, z), (1, 5, 1), solo((1,), asta), clave='punta_ala'))
    # europeo: una vara con candiles
    cajas.append(C((-7 if der else 0, -1, 0.5), (7, 1, 1), rama, clave='vara'))
    for x, alto in ((2, 3), (4, 5), (6, 4)):
        cajas.append(C((-x - 1 if der else x, -1 - alto, 0.5), (1, alto, 1), rama, clave='candil%d' % alto))
    return cajas


OJOS = dict(modo='lado', iris='c89a40', desde=1)


def modelo():
    global LOMO, PELO, PELO_CL, VIENTRE, PATA, PATA_OS, MORRO
    LOMO, PELO, PELO_CL, VIENTRE, PATA, PATA_OS, MORRO = [hx(c) for c in TIPOS[especie()]]
    cuerpo = P('body', (0, 2, 0), cajas=[
        C((-5, -6, -12), (10, 12, 11), piel),                 # pecho profundo
        C((-4.5, -5, -1), (9, 10, 13), piel),                 # tronco y grupa
        C((-4, -9, -11), (8, 4, 9), cruz),                    # cruz muy alta
        C((-3, -10, -9), (6, 2, 5), cruz),
    ], hijos=[P('tail', (0, -3.5, 12), (20, 0, 0), cajas=[C((-1, 0, 0), (2, 3, 1), lambda p, c, r: pelaje(p, r, c, LOMO, LOMO))])])
    cabeza = P('head', (0, -2.5, -12), (28, 0, 0), cajas=[
        C((-2.5, -3, -1), (5, 5, 3), cruz),                    # nuca
        C((-3, -3.5, -5), (6, 6, 5), cabeza_pinta),             # cráneo
        C((-2.5, -2.5, -11), (5, 5, 6), cabeza_pinta),          # cara larga
        C((-3, -2, -13), (6, 6, 3), morro),                     # morro colgante y bulboso
        C((-2.5, 3.5, -12.5), (5, 1, 2), liso(oscurecer(MORRO, 0.2))),   # belfo
        C((0, 2.5, -7), (0, 7, 3), plano_recortado(LOMO, None, 0.9, desde_abajo=False)),   # campana (papada)
    ], hijos=[
        P('right_antler', (-3, -3.5, -2.5), (-30, 0, -14), cajas=palma('r')),
        P('left_antler', (3, -3.5, -2.5), (-30, 0, 14), cajas=palma('l')),
        P('right_ear', (-3, -3, -1), (0, 0, -60), cajas=[C((-0.5, -4, -1), (1, 4, 2), lambda p, c, r: pelaje(p, r, c, PELO, PELO_CL), clave='oreja')]),
        P('left_ear', (3, -3, -1), (0, 0, 60), cajas=[C((-0.5, -4, -1), (1, 4, 2), lambda p, c, r: pelaje(p, r, c, PELO, PELO_CL), clave='oreja')]),
    ])
    pt = lambda n, x, z, y: P(n, (x, y, z), cajas=[
        C((-2, -1, -2), (4, 6, 4), muslo, clave='muslo%d' % y),
        C((-1.5, 4.5, -1.5), (3, 24 - y - 4.5, 3), pata, clave='pata%d' % y),
    ])
    return P('root', hijos=[
        cuerpo, cabeza,
        pt('right_front_leg', -3.2, -8.5, 7), pt('left_front_leg', 3.2, -8.5, 7),
        pt('right_hind_leg', -3, 8.5, 7), pt('left_hind_leg', 3, 8.5, 7),
    ])
