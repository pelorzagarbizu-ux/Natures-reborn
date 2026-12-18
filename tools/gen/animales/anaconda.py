"""Anaconda: gruesísima y larguísima. Dorso con grandes manchas ovaladas negras, costados con ocelos de centro claro,
vientre con placas, cabeza ancha y plana con ojos y narinas arriba y franja naranja tras el ojo."""
from modelo import C, P
from comun import *
from pintura import mezcla, oscurecer, aclarar

FLANCO = hx('4a5a2a'); VIENTRE = hx('c8b870'); MANCHA = hx('141a0a'); OCELO = hx('d8c060'); OJO = hx('e8a02a'); FRANJA = hx('d8782a')
LENGUA = hx('c02a3a'); BOCA = hx('c08070'); DIENTE = hx('eee8cc')
SEMILLA = [0]
# Aspectos: 0 verde (la clásica), 1 amarilla (tonos dorados), 2 oscura de manchas amarillas, 3 leucística (casi blanca, rara)
BASE0 = dict(FLANCO=FLANCO, VIENTRE=VIENTRE, MANCHA=MANCHA, OCELO=OCELO, OJO=OJO, FRANJA=FRANJA)
TIPOS = [None,
         dict(FLANCO='b49a42', VIENTRE='ece0a8', MANCHA='5a3c1a', OCELO='f0dc80', OJO='c88020', FRANJA='8a4a1a'),
         dict(FLANCO='2a3320', VIENTRE='a89a60', MANCHA='0c100a', OCELO='e0c030', OJO='e8c040', FRANJA='e8b020'),
         dict(FLANCO='e8e0c0', VIENTRE='faf6e6', MANCHA='c8b890', OCELO='fffaee', OJO='e06070', FRANJA='f0d8c0')]
TRAMOS = 16; LARGO = 5; GROSOR = 7


def tipo():
    g = globals()
    d = dict(BASE0)
    t = TIPOS[SEMILLA[0] // 13]
    if t:
        d.update(t)
    for k, v in d.items():
        g[k] = hx(v) if isinstance(v, str) else v


def restaurar():
    globals().update(BASE0)


def cuerpo(par):
    def f(p, cara, r):
        u, v, w, h = r
        if cara == 'abajo':
            for y in range(v, v + h):
                for x in range(u, u + w):
                    p.put(x, y, VIENTRE if (y - v) % 2 == 0 else oscurecer(VIENTRE, 0.12))
            return
        p.escamas(r, cara, FLANCO, oscurecer(FLANCO, 0.14), aclarar(FLANCO, 0.06))
        if cara == 'arriba':
            cx, cy = u + (w - 1) / 2, v + (h - 1) / 2
            rx, ry = max(1.0, (w - 1) / 2 - (0.4 if par else 1.2)), max(1.0, h / 2)
            for x in range(u, u + w):
                for y in range(v, v + h):
                    if ((x - cx) / rx) ** 2 + ((y - cy) / ry) ** 2 <= (1.0 if par else 0.55):
                        p.put(x, y, MANCHA)
        elif cara in ('lado_a', 'lado_b'):
            cx, cy = u + w // 2, v + h // 2 - 1
            if par:   # ocelo: anillo oscuro con centro claro
                for dx in (-1, 0, 1):
                    for dy in (-1, 0, 1):
                        p.put(cx + dx, cy + dy, MANCHA)
                p.put(cx, cy, OCELO)
            else:
                p.put(cx, cy, MANCHA)
            for x in range(u, u + w):
                p.put(x, v + h - 1, mezcla(FLANCO, VIENTRE, 0.55))
    return f


def cabeza_p(p, cara, r):
    u, v, w, h = r
    p.escamas(r, cara, FLANCO, oscurecer(FLANCO, 0.14), aclarar(FLANCO, 0.06))
    if cara == 'arriba':
        for x in range(u, u + w):
            for y in range(v, v + h):
                if (x - u) % 2 == 0 and (y - v) % 2 == 0:
                    p.put(x, y, oscurecer(FLANCO, 0.2))   # escudos de la cabeza
        for y in range(v, v + h):
            p.put(u + w // 2, y, MANCHA) if y % 3 == 0 else None   # raya central discontinua
    elif cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, mezcla(FLANCO, DIENTE, 0.45))
        if w >= 3:   # franja naranja que sale del ojo
            for x in range(u, u + w):
                p.put(x, v, FRANJA)


def hocico(p, cara, r):
    cabeza_p(p, cara, r)
    u, v, w, h = r
    if cara == 'frente':
        p.put(u, v, oscurecer(FLANCO, 0.5)); p.put(u + w - 1, v, oscurecer(FLANCO, 0.5))
    elif cara == 'arriba':
        p.put(u, v, oscurecer(FLANCO, 0.5)); p.put(u + w - 1, v, oscurecer(FLANCO, 0.5))   # narinas


def ojo(p, cara, r):
    u, v, w, h = r
    p.liso(r, cara, oscurecer(FLANCO, 0.2))
    if cara in ('lado_a', 'lado_b', 'arriba', 'frente'):
        p.put(u + w // 2, v, OJO)
        p.put(u + w // 2, v + (1 if h > 1 else 0), hx('0c0a08'))


def mandibula(p, cara, r):
    u, v, w, h = r
    if cara == 'arriba':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, BOCA)
    else:
        p.liso(r, cara, mezcla(VIENTRE, FLANCO, 0.2))
        if cara in ('lado_a', 'lado_b'):
            for x in range(u, u + w, 2):
                p.put(x, v, DIENTE)


def modelo():
    tipo()
    cola = None
    for i in reversed(range(TRAMOS)):
        g = GROSOR if i < TRAMOS - 3 else max(1, GROSOR - (i - (TRAMOS - 4)))
        par = i % 2 == 0
        nodo = P('seg%d' % i, (0, 0, LARGO if i else 0),
                 cajas=[C((-g / 2, -g, 0), (g, g, LARGO), cuerpo(par), clave='seg%d_%d' % (g, i % 2))], hijos=[cola] if cola else [])
        cola = nodo
    cabeza = P('head', (0, 0, 0.5), cajas=[
        C((-4, -5, -4), (8, 5, 4), cabeza_p, clave='nuca'),
        C((-3, -4, -7), (6, 4, 3), cabeza_p, clave='sien'),
        C((-2, -3, -10), (4, 3, 3), hocico, clave='hocico'),
        C((-3.5, -5.9, -6), (1, 1, 2), ojo, clave='ojo'), C((2.5, -5.9, -6), (1, 1, 2), ojo, clave='ojo'),
    ], hijos=[
        P('jaw', (0, 0, -1), cajas=[C((-2.5, -1, -9), (5, 1, 9), mandibula)]),
        P('tongue', (0, -0.8, -10), cajas=[C((-0.5, 0, -2), (1, 0, 2), color(LENGUA)), C((-1, 0, -4), (1, 0, 2), color(LENGUA)), C((0, 0, -4), (1, 0, 2), color(LENGUA))]),
    ])
    return P('root', hijos=[P('body', (0, 24, 0), hijos=[cabeza, cola])])
