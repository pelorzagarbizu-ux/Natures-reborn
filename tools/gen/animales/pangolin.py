"""Pangolín: único mamífero cubierto de escamas de queratina, grandes, pardo oliva y superpuestas como tejas; cabeza pequeña
y cónica con hocico fino sin escamas, patas delanteras con garras enormes para abrir termiteros, cola larga y ancha, y se
enrolla en bola. Variantes: pardo oliva, rojizo, gris plomo (gigante) y albino rosado (raro)."""
from modelo import C, P
from comun import *
from pintura import pelaje, mezcla, oscurecer, aclarar

SEMILLA = [0]
BASE = dict(ESC='7a6444', ESC_OS='4a3a26', ESC_CL='9a8458', ESC_LA='5e4a30', PIEL='c8b0a0', PIEL_OS='b09484', NARIZ='3a2a24', UNA='3a302a', OJO='1a1210')
TIPOS = [None,
         dict(ESC='8a5a3a', ESC_OS='56341e', ESC_CL='aa7a52', ESC_LA='6c4228', PIEL='d4b4a0', PIEL_OS='bc9884'),
         dict(ESC='6a6a64', ESC_OS='3e3e3a', ESC_CL='8a8a82', ESC_LA='52524c', PIEL='b8a8a0', PIEL_OS='9c8c86', UNA='2a2624'),
         dict(ESC='e0cdb4', ESC_OS='bca68c', ESC_CL='f4e8d6', ESC_LA='ccb69c', PIEL='f0c8c0', PIEL_OS='dcaaa4', NARIZ='c07878', UNA='c8b8a8', OJO='7a1c24')]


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


def _tono(x, y, sal):
    """Cada escama lleva un matiz propio (determinista) para que no parezca un patrón repetido."""
    return ((x * 7 + y * 13 + sal * 5) % 5) / 5.0


def escamas(sal=0, tam=3):
    def f(p, cara, r):
        u, v, w, h = r
        if cara == 'abajo':
            pelaje(p, r, cara, PIEL, PIEL_OS, mechon=0.05)
            return
        for x in range(u, u + w):
            for y in range(v, v + h):
                cx = (x - u) // tam
                fx = (x - u) % tam
                fy = (y - v + (cx % 2) * (tam // 2 + 1)) % tam
                base = mezcla(ESC, ESC_CL, _tono(cx, (y - v + (cx % 2) * 2) // tam, sal) * 0.5)
                if fy == tam - 1:
                    col = ESC_OS                                   # borde inferior en sombra (la teja de abajo)
                elif fx == 0:
                    col = ESC_LA
                elif fy == 0:
                    col = ESC_CL
                else:
                    col = base
                p.put(x, y, col)
    return f


def cara_l(p, cara, r):
    u, v, w, h = r
    if cara == 'arriba':
        escamas(2, 2)(p, cara, r)
        return
    pelaje(p, r, cara, PIEL, PIEL_OS, mechon=0.05)
    if cara in ('lado_a', 'lado_b'):
        xf = u + w - 1 if cara == 'lado_a' else u
        d = -1 if cara == 'lado_a' else 1
        for k in (1, 2):
            for y in (v + 1, v + 2):
                p.put(xf + d * k, y, OJO)
        p.put(xf + d * 2, v + 1, mezcla(OJO, hx('ffffff'), 0.5))       # brillo
        for k in (0, 1, 2, 3):
            p.put(xf + d * k, v, ESC) if k < 2 else None                 # las escamas llegan a la frente
    elif cara == 'frente':
        for x in range(u, u + w):
            p.put(x, v, ESC)


def hocico(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, PIEL, mezcla(PIEL, PIEL_OS, 0.5), mechon=0.04)
    if cara == 'frente':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, NARIZ if (x in (u + w // 2 - 1, u + w // 2) and y == v + h // 2) else PIEL_OS)


def pata(p, cara, r):
    pelaje(p, r, cara, PIEL, PIEL_OS, mechon=0.06)


def pata_esc(p, cara, r):
    escamas(4, 2)(p, cara, r) if cara != 'abajo' else pelaje(p, r, cara, PIEL, PIEL_OS, mechon=0.05)


def una(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, UNA if (x + y) % 3 else mezcla(UNA, hx('ffffff'), 0.25))


def pie(p, cara, r):
    pelaje(p, r, cara, mezcla(PIEL, PIEL_OS, 0.5), PIEL_OS, mechon=0.05)


def modelo():
    tipo()
    cuerpo = P('body', (0, 17, 0), cajas=[
        C((-3, -3, -7), (6, 6, 5), escamas(0), clave='pecho'),
        C((-3.5, -3.5, -3), (7, 7, 7), escamas(1), clave='torso'),
        C((-3, -3, 4), (6, 6, 3), escamas(3), clave='grupa'),
        C((-1.5, -4.3, -5), (3, 1, 10), escamas(2, 3), clave='cresta'),
        C((-2.5, 3, -6), (5, 1, 10), pata, clave='panza'),
    ], hijos=[
        P('tail', (0, -0.5, 7), (-8, 0, 0), cajas=[C((-2, -2, 0), (4, 3, 6), escamas(5), clave='cola1')], hijos=[
            P('tail_2', (0, 0, 5.5), (-8, 0, 0), cajas=[C((-1.5, -1.5, 0), (3, 3, 6), escamas(6), clave='cola2')], hijos=[
                P('tail_tip', (0, 0, 5.5), (-10, 0, 0), cajas=[C((-1, -1, 0), (2, 2, 4), escamas(7, 2), clave='cola3')])])]),
    ])
    cabeza = P('head', (0, 17, -7), cajas=[
        C((-2, -2, -4), (4, 3, 4), cara_l, clave='craneo'),
        C((-1, -0.5, -6.5), (2, 2, 3), hocico, clave='hocico'),
        C((-1.5, -1.5, -0.5), (3, 3, 3), escamas(8, 2), clave='nuca'),
    ])
    delantera = lambda n, x: P(n, (x, 21, -4), cajas=[
        C((-1.5, -3, -1.5), (3, 4, 3), pata_esc, clave='brazo'),
        C((-1, 1, -1), (2, 2, 2), pata, clave='mano'),
        C((-1.5, 2, -3.5), (1, 1, 3), una, clave='garra'), C((0.5, 2, -3.5), (1, 1, 3), una, clave='garra'),
    ])
    trasera = lambda n, x: P(n, (x, 21, 4.5), cajas=[
        C((-1.5, -3, -1.5), (3, 4, 3), pata_esc, clave='muslo'),
        C((-1, 1, -1), (2, 2, 2), pata, clave='pierna'),
        C((-1.5, 2, -2.5), (3, 1, 3), pie, clave='pie'),
    ])
    return P('root', hijos=[cuerpo, cabeza, delantera('right_front_leg', -3.2), delantera('left_front_leg', 3.2),
                            trasera('right_hind_leg', -2.8), trasera('left_hind_leg', 2.8)])
