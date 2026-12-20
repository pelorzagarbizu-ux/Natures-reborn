"""Equidna (Tachyglossus aculeatus): monotrema con el lomo cubierto de púas cortas y gruesas, crema con la punta oscura,
sobre pelo pardo; cabeza pequeña sin orejas visibles, hocico largo y fino como un tubo con la lengua pegajosa, patas
cortas con grandes garras para cavar. Variantes: australiano crema, tasmano peludo pardo, de Nueva Guinea negro y albino (raro)."""
from modelo import C, P
from comun import *
from pintura import pelaje, mezcla, oscurecer, aclarar, TRANSP

SEMILLA = [0]
BASE = dict(PELO='4a3a2a', CLARO='5e4c38', VIENTRE='4e3e2e', PUA='e8d8a0', PUNTA='241a12', PUA2='c8b070', HOCICO='3a302a', NARIZ='141010',
            OJO='0a0808', UNA='2a2018', PUAS_MAX='0.26')
TIPOS = [None,
         dict(PELO='5a4430', CLARO='6e5640', VIENTRE='5e4a36', PUA='b89a62', PUNTA='3a2a1a', PUA2='9a7e4c', PUAS_MAX='0.16'),
         dict(PELO='1e1814', CLARO='2e261e', VIENTRE='26201a', PUA='8a7e6a', PUNTA='100c0a', PUA2='6a604e', HOCICO='2a2420', UNA='3a342c', PUAS_MAX='0.18'),
         dict(PELO='d0c4b0', CLARO='e0d6c4', VIENTRE='e0d6c4', PUA='fff4d8', PUNTA='e8b8a8', PUA2='f0e4c4', HOCICO='e0b8b0', NARIZ='d08088',
              OJO='7a1c24', UNA='e8dccb')]


def tipo():
    g = globals()
    d = dict(BASE)
    t = TIPOS[SEMILLA[0] // 13]
    if t:
        d.update(t)
    for k, v in d.items():
        g[k] = float(v) if k == 'PUAS_MAX' else hx(v)


def restaurar():
    globals().update({k: (float(v) if k == 'PUAS_MAX' else hx(v)) for k, v in BASE.items()})


def puas_cuerpo(p, cara, r):
    """Piel con púas: casi todo el lomo y los costados son púas cremas con la punta oscura."""
    u, v, w, h = r
    pelaje(p, r, cara, PELO, CLARO, mechon=0.1)
    if cara == 'abajo':
        return
    for x in range(u, u + w):
        for y in range(v, v + h):
            t = p.rng.random()
            if t < PUAS_MAX * 2.1:
                p.put(x, y, PUA)
                if y > v and p.rng.random() < 0.5:
                    p.put(x, y - 1, PUNTA)
            elif t < PUAS_MAX * 2.9:
                p.put(x, y, PUA2)


def puas_plano(p, cara, r):
    """Hilera de púas cortas que sobresalen del lomo."""
    u, v, w, h = r
    for x in range(u, u + w):
        largo = h if p.rng.random() < 0.6 else max(1, h - 1)
        for y in range(v, v + h):
            k = v + h - 1 - y
            if k >= largo:
                p.put(x, y, TRANSP)
            elif k >= largo - 1 and p.rng.random() < 0.4:
                p.put(x, y, PUNTA)
            else:
                p.put(x, y, PUA if p.rng.random() > 0.2 else PUA2)


def barriga(p, cara, r):
    pelaje(p, r, cara, VIENTRE, PELO, mechon=0.06)


def cabeza_l(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, PELO, CLARO, mechon=0.08)
    if cara == 'frente':
        p.put(u, v + 1, OJO); p.put(u + w - 1, v + 1, OJO)
        p.put(u, v, oscurecer(PELO, 0.3)); p.put(u + w - 1, v, oscurecer(PELO, 0.3))
    elif cara in ('lado_a', 'lado_b'):
        xf = u + w - 1 if cara == 'lado_a' else u
        d = -1 if cara == 'lado_a' else 1
        p.put(xf + d, v + 1, OJO); p.put(xf + d * 2, v + 1, OJO)
        p.put(xf + d, v, mezcla(OJO, PELO, 0.5))


def hocico(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, HOCICO, PELO, mechon=0.03)
    if cara == 'frente':
        p.put(u, v, NARIZ)


def pata(p, cara, r):
    pelaje(p, r, cara, PELO, CLARO, mechon=0.06)


def una(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, UNA if (x + y) % 2 else mezcla(UNA, hx('ffffff'), 0.12))


def huevo(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, hx('f0e8d4') if (x + y) % 3 else hx('d8ccb0'))


def modelo():
    tipo()
    cuerpo = P('body', (0, 18.5, 0), cajas=[
        C((-3.5, -2.5, -5), (7, 5, 10), puas_cuerpo, clave='tronco'),
        C((-4, -3.5, -4.5), (8, 3, 9), puas_cuerpo, clave='domo'),
        C((-3, 2.5, -4.5), (6, 1, 9), barriga, clave='panza'),
        C((0, -5.5, -5), (0, 2.5, 10), puas_plano, clave='cresta'),
        C((-4, -5.5, -3), (8, 2.5, 0), puas_plano, clave='p1'), C((-4, -5.5, 0), (8, 2.5, 0), puas_plano, clave='p1'),
        C((-4, -5.5, 3), (8, 2.5, 0), puas_plano, clave='p1'),
    ], hijos=[P('egg', (0, 2, 0), cajas=[C((-1, 0, -1.5), (2, 1.5, 3), huevo, clave='huevo')])])
    cabeza = P('head', (0, 18.5, -5.5), cajas=[
        C((-1.5, -1.5, -3), (3, 3, 3), cabeza_l, clave='craneo'),
        C((-0.5, -0.5, -8.5), (1, 1, 6), hocico, clave='hocico'),
        C((-1.5, -1.2, -0.5), (3, 3, 2), pata, clave='nuca'),
    ], hijos=[P('tongue', (0, 0.5, -8.5), cajas=[C((-0.5, 0, -3), (1, 0, 3), liso(hx('d86a7a')), clave='lengua')])])
    pt = lambda n, x, z, d: P(n, (x, 21.5, z), cajas=[
        C((-1.5, -1, -1.5), (3, 2, 3), pata, clave='pata'),
        C((-1.5, 1, -2.5 + d), (3, 1, 4), una, clave='garra'),
    ])
    return P('root', hijos=[cuerpo, cabeza,
                            pt('right_front_leg', -3, -3.5, 0), pt('left_front_leg', 3, -3.5, 0),
                            pt('right_hind_leg', -3, 4, 2), pt('left_hind_leg', 3, 4, 2)])
