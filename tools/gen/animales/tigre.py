"""Tigre: cuerpo largo y musculoso, cabeza ancha con patillas, rayas negras, cola larga en dos tramos."""
from modelo import C, P
from comun import *

NAR = hx('d9741f'); NAR_CL = hx('eb8f36'); NAR_OS = hx('b85e17')
RAYA = hx('1a1210'); BLANCO = hx('f2ebde'); BLANCO_OS = hx('d8cfbe')
NARIZ = hx('c47a6e'); OJO = hx('d9b52a'); PUPILA = hx('1a1210')


def piel(vientre=True):
    def f(p, cara, r):
        if cara == 'abajo' and vientre:
            p.pelo(r, cara, BLANCO, ruido=0.05)
            return
        p.rayas(r, cara, NAR, RAYA, NAR_CL)
        u, v, w, h = r
        if vientre and cara in ('lado_a', 'lado_b') and h >= 5:
            for x in range(u, u + w):
                for y in range(v + h - 2, v + h):
                    p.put(x, y, BLANCO if p.rng.random() > 0.15 else BLANCO_OS)
    return f


def cabeza_pinta(p, cara, r):
    u, v, w, h = r
    p.pelo(r, cara, NAR, NAR_CL, NAR_OS, ruido=0.08)
    if cara == 'frente':
        # rayas de la frente y manchas blancas encima de los ojos
        for k, x in enumerate((u + w // 2 - 2, u + w // 2, u + w // 2 + 2)):
            for y in range(v, v + 2 + (k == 1)):
                p.put(x, y, RAYA)
        for x0 in (u + 1, u + w - 3):
            p.put(x0, v + 2, BLANCO); p.put(x0 + 1, v + 2, BLANCO)
            p.put(x0, v + 3, OJO); p.put(x0 + 1, v + 3, PUPILA)
        for y in range(v + h - 2, v + h):
            for x in range(u + 1, u + w - 1):
                p.put(x, y, BLANCO)
    elif cara in ('lado_a', 'lado_b'):
        for y in range(v + 1, v + h - 1, 2):
            p.put(u + w // 2, y, RAYA); p.put(u + w // 2 + 1, y + 1, RAYA)
        for x in range(u, u + w):
            p.put(x, v + h - 1, BLANCO)
    elif cara == 'arriba':
        for x in range(u + 1, u + w - 1, 2):
            for y in range(v, v + h, 1):
                if (x + y) % 3 == 0:
                    p.put(x, y, RAYA)


def hocico(p, cara, r):
    p.pelo(r, cara, BLANCO, ruido=0.05)
    if cara == 'frente':
        u, v, w, h = r
        for x in range(u + 1, u + w - 1):
            p.put(x, v, NARIZ)
        p.put(u + w // 2, v + 1, hx('8a4a40'))
        for x in (u, u + w - 1):
            p.put(x, v + 1, BLANCO_OS)
    if cara == 'arriba':
        u, v, w, h = r
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, NAR if (x - u) in (0, w - 1) else NAR_CL)


def pata(p, cara, r):
    p.rayas(r, cara, NAR, RAYA, NAR_CL)
    u, v, w, h = r
    if cara in ('frente', 'lado_a', 'lado_b', 'detras'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, BLANCO)


def zarpa(p, cara, r):
    p.pelo(r, cara, NAR_CL if cara in ('arriba', 'lado_a', 'lado_b', 'detras') else BLANCO, ruido=0.05)
    if cara == 'frente':
        u, v, w, h = r
        for x in range(u, u + w, 2):
            p.put(x, v + h - 1, hx('3a3330'))


def cola(punta=False):
    def f(p, cara, r):
        u, v, w, h = r
        for x in range(u, u + w):
            for y in range(v, v + h):
                k = y - v
                c = NAR if k % 4 < 2 else RAYA
                if punta and k >= h - 3:
                    c = RAYA
                if punta and cara in ('frente', 'detras'):
                    c = RAYA
                p.put(x, y, c)
    return f


def modelo():
    cuerpo = P('body', (0, 11, 0), cajas=[
        C((-4.5, -4.5, -10), (9, 9, 20), piel()),
        C((-5, -5, -11), (10, 6, 8), piel(False)),           # pecho y hombros potentes
    ], hijos=[
        P('tail', (0, -3.5, 10), (50, 0, 0), cajas=[C((-1, 0, -1), (2, 9, 2), cola())], hijos=[
            P('tail_tip', (0, 9, 0), (-30, 0, 0), cajas=[C((-1, 0, -1), (2, 8, 2), cola(True))]),
        ]),
    ])
    cabeza = P('head', (0, 8, -11), cajas=[
        C((-4.5, -4, -7), (9, 8, 7), cabeza_pinta),
        C((-2.5, 0.5, -10), (5, 3.5, 3), hocico),
        C((-6, -1.5, -5), (12, 5, 0), plano_recortado(BLANCO, None, 0.7)),   # patillas
    ], hijos=[
        P('jaw', (0, 4, -6), cajas=[C((-2, 0, -4), (4, 1.5, 4), liso(BLANCO_OS))]),
        P('right_ear', (-3, -4, -3), cajas=[C((-1.5, -2.5, -0.5), (3, 3, 1), liso(NAR_OS), detalle=lambda p, c: p.put(c['frente'][0] + 1, c['frente'][1] + 1, BLANCO))]),
        P('left_ear', (3, -4, -3), cajas=[C((-1.5, -2.5, -0.5), (3, 3, 1), liso(NAR_OS), detalle=lambda p, c: p.put(c['frente'][0] + 1, c['frente'][1] + 1, BLANCO))]),
    ])
    pata_d = lambda n, x, z: P(n, (x, 14, z), cajas=[C((-2, 0, -2), (4, 8, 4), pata, clave='pata_d'), C((-2.5, 8, -3), (5, 2, 5), zarpa, clave='zarpa')])
    pata_t = lambda n, x, z: P(n, (x, 13, z), cajas=[C((-2, 0, -2.5), (4, 9, 5), pata, clave='pata_t'), C((-2.5, 9, -3), (5, 2, 5), zarpa, clave='zarpa')])
    return P('root', hijos=[
        cuerpo, cabeza,
        pata_d('right_front_leg', -3, -7), pata_d('left_front_leg', 3, -7),
        pata_t('right_hind_leg', -3, 7), pata_t('left_hind_leg', 3, 7),
    ])
