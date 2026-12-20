"""Araña ciega de cueva: pálida, sin ojos, con patas largas y finas, abdomen redondo y quelíceros."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar

SEMILLA = [0]
BASE = {'LOMO': 'd8cdb4', 'LOMO2': 'c4b898', 'VIENTRE': 'e8e0cc', 'MOTA': '8a7a5c', 'PELO': 'f0e8d4', 'QUELI': '8a5a3a', 'DENS': '0.10'}
TIPOS = [None] + [{'LOMO': 'a89a84', 'LOMO2': '948670', 'VIENTRE': 'c8bca8', 'MOTA': '5a4e3c', 'PELO': 'd4c8b0', 'QUELI': '5a3a24'},
                  {'LOMO': 'ece8e4', 'LOMO2': 'dcd6d0', 'VIENTRE': 'f8f4f0', 'MOTA': 'b0a8a8', 'PELO': 'ffffff', 'QUELI': 'b08a7a', 'DENS': '0.05'},
                  {'LOMO': '3a2e2c', 'LOMO2': '2c2220', 'VIENTRE': '5a4a46', 'MOTA': 'b83828', 'PELO': '7a6a64', 'QUELI': '8a2a1a', 'DENS': '0.2'}]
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


def cuerpo(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            col = LOMO if p.rng.random() > 0.3 else LOMO2
            if (x + y) % 2 == 0:
                col = mezcla(col, LOMO2, 0.3)
            if cara == 'abajo':
                col = mezcla(VIENTRE, LOMO2, 0.2 if (x + y) % 3 == 0 else 0.0)
            elif p.rng.random() < DENS:
                col = MOTA
            if p.rng.random() < 0.08:
                col = PELO                                           # pelillos sensoriales
            p.put(x, y, col)


def abdomen(p, cara, r):
    u, v, w, h = r
    cuerpo(p, cara, r)
    if cara in ('arriba',):
        for k in range(h):
            if k % 3 == 1:
                for x in range(u + 1, u + w - 1):
                    p.put(x, v + k, mezcla(LOMO, MOTA, 0.45))         # bandas en el abdomen
        p.put(u + w // 2, v + h // 2, MOTA)
    if cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, mezcla(LOMO, VIENTRE, 0.5))


def cefalotorax(p, cara, r):
    u, v, w, h = r
    cuerpo(p, cara, r)
    if cara == 'arriba':
        for k in range(h):
            p.put(u + w // 2, v + k, oscurecer(LOMO, 0.22))           # surco central
    if cara == 'frente':
        for x in range(u + 1, u + w - 1):
            p.put(x, v + 1, mezcla(LOMO, PELO, 0.5))                  # sin ojos: piel lisa


def queliceros(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            t = (y - v) / max(1, h - 1)
            p.put(x, y, mezcla(LOMO, QUELI, 0.35 + 0.6 * t))          # colmillo oscuro en la punta


def palpo(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, mezcla(LOMO2, MOTA, 0.25) if (x + y) % 2 else LOMO2)


def pata(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            col = LOMO if (x + y) % 2 else LOMO2
            if p.rng.random() < 0.1:
                col = PELO
            if (x - u) % 3 == 2:
                col = mezcla(col, MOTA, 0.35)                        # anillos de la pata
            p.put(x, y, col)


def tarso(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, mezcla(LOMO2, MOTA, 0.4) if y == v + h - 1 else mezcla(LOMO, MOTA, 0.2))


def hilera(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, mezcla(VIENTRE, MOTA, 0.3))


def modelo():
    tipo()
    cabeza = P('head', (0, 19.2, -2), cajas=[
        C((-2, -1.5, -3), (4, 3, 3), cefalotorax, clave='cefalotorax'),
        C((-1.5, -1, -4), (3, 2, 1), cefalotorax, clave='frente'),
        C((-1.5, 0.5, -4.8), (1, 2, 1), queliceros, clave='queliceroD'),
        C((0.5, 0.5, -4.8), (1, 2, 1), queliceros, clave='queliceroI'),
        C((-2.5, 0, -3.8), (1, 1, 2), palpo, clave='palpoD'),
        C((1.5, 0, -3.8), (1, 1, 2), palpo, clave='palpoI'),
    ])
    body = P('body', (0, 19, 1), cajas=[
        C((-1, -0.5, -1.5), (2, 2, 2), cuerpo, clave='pedicelo'),
        C((-3, -3, 0.5), (6, 5, 7), abdomen, clave='abdomen'),
        C((-1.5, -0.5, 7.5), (3, 2, 1), hilera, clave='hilera'),
    ])

    def pata_ar(n, x, z, lado, yaw):
        return P(n, (x, 19.8, z), cajas=[], hijos=[P(n + '_s', (0, 0, 0), (0, yaw * lado, -32 * lado), cajas=[
            C((0, -0.5, -0.5) if lado > 0 else (-5, -0.5, -0.5), (5, 1, 1), pata, clave='fémur'),
            C((4.5, 0.5, -0.5) if lado > 0 else (-5.5, 0.5, -0.5), (1, 4, 1), tarso, clave='tibia')])])
    nombres = [('front', -2.8, 38), ('mid_a', -1.0, 12), ('mid_b', 0.8, -12), ('hind', 2.6, -38)]
    patas = []
    for nom, z, yaw in nombres:
        for lado, lado_n in ((-1, 'right'), (1, 'left')):
            patas.append(pata_ar('%s_%s_leg' % (lado_n, nom) if nom in ('front', 'hind') else '%s_leg_%s' % (lado_n, nom), 1.5 * lado, z, lado, yaw))
    return P('root', hijos=[body, cabeza] + patas)
