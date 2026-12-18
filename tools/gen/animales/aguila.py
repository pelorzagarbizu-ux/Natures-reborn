"""Águila real: alas anchas con plumas primarias separadas, cabeza dorada, pico ganchudo amarillo y garras."""
from modelo import C, P
from comun import *
from pintura import aclarar, oscurecer

PARDO = hx('5a3f26'); PARDO_CL = hx('6e4e30'); PARDO_OS = hx('3e2a18'); DORADO = hx('c99a4a'); DORADO_CL = hx('e0b86a')
PICO = hx('e8c34a'); PICO_P = hx('2a2420'); GARRA = hx('e8c34a'); OJO = hx('6a3a10')
COLA = None; HOMBRO = None
SEMILLA = [0]
# Aspectos: 0 real (dorada), 1 calva (cabeza y cola blancas), 2 imperial (oscura, hombreras blancas, nuca crema), 3 de cola blanca (parda, cola blanca)
TIPOS = [None,
         dict(PARDO='3e2a1c', PARDO_CL='4e3826', PARDO_OS='2c1c10', DORADO='f2efe6', DORADO_CL='e4e0d4', PICO='f0c030', GARRA='f0c030', COLA='f4f2ea', OJO='d8a820'),
         dict(PARDO='2a1c12', PARDO_CL='3a2a1a', PARDO_OS='1c120a', DORADO='d8b878', DORADO_CL='e8cc90', PICO='b8a858', HOMBRO='f0eee6'),
         dict(PARDO='6a5238', PARDO_CL='84684a', PARDO_OS='4a3624', DORADO='b8a07c', DORADO_CL='cdb894', PICO='f0c838', GARRA='f0c838', COLA='f2f0e8', OJO='d8a820')]
BASE = {k: globals()[k] for k in ('PARDO', 'PARDO_CL', 'PARDO_OS', 'DORADO', 'DORADO_CL', 'PICO', 'GARRA', 'OJO', 'COLA', 'HOMBRO')}


def tipo():
    g = globals()
    t = TIPOS[SEMILLA[0] // 13]
    for k, v in BASE.items():
        g[k] = hx(t[k]) if t and k in t else v


def mezc(a, b, t):
    return tuple(int(a[k] * (1 - t) + b[k] * t) for k in range(3)) + ((a[3],) if len(a) > 3 else ())


def escamas(base, claro, oscuro, azar=0.08):
    """Plumas en filas que se solapan: cada pluma es una escama de 2 px con el borde inferior más oscuro."""
    def f(p, cara, r):
        u, v, w, h = r
        for x in range(u, u + w):
            for y in range(v, v + h):
                fila = (y - v) // 2
                par = (x - u + fila) % 2
                c = base
                if (y - v) % 2 == 1:
                    c = oscuro if par == 0 else base
                elif par == 1 and p.rng.random() < 0.45:
                    c = claro
                if p.rng.random() < azar:
                    c = claro
                p.put(x, y, c)
    return f


def plumas(base, borde):
    return escamas(base, aclarar(base, 0.12), borde)


def torso(p, cara, r):
    """Pecho y cuerpo: escamas de pluma; en el pecho, rayas verticales más claras; vientre más claro."""
    u, v, w, h = r
    if cara == 'abajo':
        escamas(mezc(PARDO, PARDO_CL, 0.7), aclarar(PARDO_CL, 0.15), PARDO)(p, cara, r)
        return
    escamas(PARDO, PARDO_CL, PARDO_OS)(p, cara, r)
    if cara in ('frente', 'lado_a', 'lado_b') and not HOMBRO and not COLA:
        for x in range(u + 1, u + w, 2):                  # rayas del pecho (águilas jóvenes y reales)
            for y in range(v + 1, v + h - 1):
                if p.rng.random() < 0.7:
                    p.put(x, y, mezc(PARDO_CL, DORADO, 0.35))
    if HOMBRO and cara == 'arriba':      # hombreras blancas del águila imperial
        for y in range(v + 1, v + 4):
            for x in (u, u + 1, u + w - 2, u + w - 1):
                p.put(x, y, HOMBRO)


def capa(p, cara, r):
    """Escapulares: una capa de plumas encima del lomo, más clara en los bordes."""
    escamas(PARDO_CL, aclarar(PARDO_CL, 0.15), PARDO)(p, cara, r)
    if HOMBRO and cara == 'arriba':
        u, v, w, h = r
        for y in range(v + 1, v + h - 1):
            for x in (u, u + w - 1):
                p.put(x, y, HOMBRO)


def cola_p(p, cara, r):
    """Cola barrada: bandas oscuras que cruzan las plumas y una punta más oscura."""
    u, v, w, h = r
    base = COLA if COLA else PARDO
    oscuro = mezc(COLA, PARDO_OS, 0.25) if COLA else PARDO_OS
    claro = aclarar(base, 0.14)
    for x in range(u, u + w):
        for y in range(v, v + h):
            banda = ((y - v) // 2) % 2
            c = oscuro if (banda == 1 and not COLA) else base
            if x == u + w // 2 and cara in ('arriba', 'abajo'):
                c = claro                                      # raquis central
            if p.rng.random() < 0.08:
                c = claro
            p.put(x, y, c)
    if not COLA and cara in ('arriba', 'abajo'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, PARDO_OS)                      # banda terminal


def remera(base, oscuro):
    """Plumas de vuelo: rayas finas a lo largo de cada pluma, con barras sutiles."""
    def f(p, cara, r):
        u, v, w, h = r
        for x in range(u, u + w):
            for y in range(v, v + h):
                c = base if (y - v) % 2 == 0 else oscuro
                if (x - u) % 4 == 3 and (y - v) % 2 == 0:
                    c = mezc(base, oscuro, 0.5)
                if p.rng.random() < 0.06:
                    c = aclarar(base, 0.1)
                p.put(x, y, c)
    return f


def pata_escamas(p, cara, r):
    """Tarso y dedos: escamas amarillas con juntas más oscuras."""
    u, v, w, h = r
    oscuro = oscurecer(GARRA, 0.22)
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, oscuro if (y - v) % 2 == 1 and (x - u) % 2 == 0 else GARRA)


def pantalon(p, cara, r):
    """Plumas de los muslos: 'pantalones' con el borde inferior más claro y deshilachado."""
    escamas(PARDO, PARDO_CL, PARDO_OS)(p, cara, r)
    u, v, w, h = r
    if cara in ('frente', 'detras', 'lado_a', 'lado_b'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, aclarar(PARDO_CL, 0.1) if x % 2 else PARDO_CL)


def cera(p, cara, r):
    u, v, w, h = r
    claro = aclarar(PICO, 0.2)
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, claro)


def pico(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, PICO if y < v + h - 1 or cara in ('arriba', 'detras') else oscurecer(PICO, 0.25))
    if cara in ('lado_a', 'lado_b'):
        delante = u + (w - 1 if cara == 'lado_a' else 0)
        atras = u + (0 if cara == 'lado_a' else w - 1)
        p.put(atras, v, oscurecer(PICO, 0.45))                 # fosa nasal
        p.put(delante, v + h - 1, oscurecer(PICO, 0.35))       # punta del pico, más oscura


def hackles(p, cara, r):
    """Plumas largas del cuello: flecos puntiagudos dorados, más oscuros en la raíz."""
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            c = DORADO if (y - v) < h - 1 else DORADO_CL
            if (x - u) % 2 == 1 and (y - v) >= h - 2:
                c = mezc(DORADO, PARDO_OS, 0.35)
            if p.rng.random() < 0.1:
                c = DORADO_CL
            p.put(x, y, c)


def modelo():
    tipo()
    OSC = hx('2a1c10')

    def ala(lado):
        s = 1 if lado == 'left' else -1
        x0 = 0 if s == 1 else -7
        dedos = []
        for z0, largo in ((-1, 6), (1, 8), (3, 8), (5, 7), (7, 5)):    # 5 primarias separadas, escalonadas
            xi = 3 if s == 1 else -3 - largo
            dedos.append(C((xi, 0, z0), (largo, 1, 2), remera(PARDO_OS, OSC)))
        return P(lado + '_wing', (s * 2.6, -1.6, -1.5), cajas=[
            C((x0, -0.5, -1), (7, 1, 8), remera(PARDO, PARDO_OS)),                              # brazo: plumas secundarias
            C((x0, -1.0, -1), (7, 1, 3), escamas(PARDO_CL, aclarar(PARDO_CL, 0.15), PARDO)),   # borde de ataque
            C((x0 + (1 if s == 1 else 0), -1.0, 2), (6, 1, 4), escamas(mezc(PARDO, PARDO_CL, 0.5), PARDO_CL, PARDO_OS)),   # cobertoras
            C((x0, -0.5, 7), (7, 1, 2), remera(PARDO_OS, OSC)),                                 # borde de salida
        ], hijos=[
            P(lado + '_wing_tip', (s * 7, 0, 0), cajas=[
                C((0 if s == 1 else -3, 0, -1), (3, 1, 10), remera(PARDO_OS, OSC)),
            ] + dedos),
        ])

    cuerpo = P('body', (0, 16, 0), (-25, 0, 0), cajas=[
        C((-2.5, -2.5, -4.5), (5, 5, 4), torso),                                    # pecho
        C((-2.2, -2.4, -0.5), (4, 5, 4), torso),                                    # cintura
        C((-1.9, -2.2, 3.5), (4, 4, 3), torso),                                     # grupa
        C((-2.7, -3.0, -3.0), (5, 1, 7), capa),                                     # escapulares sobre el lomo
        C((-2, 2.4, -3.5), (4, 1, 6), escamas(aclarar(PARDO_CL, 0.1), aclarar(PARDO_CL, 0.2), PARDO_CL)),   # vientre
    ], hijos=[
        ala('left'), ala('right'),
        P('tail', (0, -0.5, 6.3), (10, 0, 0), cajas=[
            C((-2, 0, 0), (4, 1, 3), cola_p),
            C((-3, 0, 3), (6, 1, 5), cola_p),
        ]),
        P('head', (0, -2.2, -4), (25, 0, 0), cajas=[
            C((-1.5, -2.5, -3.5), (3, 3, 4), plumas(DORADO, PARDO_CL), detalle=juntar(ojos_lado(OJO, desde_frente=0, fila=1, ceja=PARDO_OS))),
            C((-2, -2.9, -3), (4, 1, 3), plumas(DORADO, PARDO_OS)),                  # ceja saliente: mirada fiera
            C((-2, -1.9, -0.5), (4, 2, 3), hackles),                                 # plumas largas de la nuca
            C((-2.5, -0.1, -0.3), (5, 1, 3), hackles),                               # y las del cuello, más abiertas
            C((-1, -1.6, -4.5), (2, 2, 1), cera),                                    # cera amarilla
            C((-1, -1.6, -6.5), (2, 2, 2), pico),                                    # pico
            C((-1, 0.4, -6.5), (2, 1, 1), liso(oscurecer(PICO, 0.4))),               # gancho
            C((-0.5, 0.4, -5.5), (1, 1, 2), liso(oscurecer(PICO, 0.2))),             # mandíbula
        ]),
    ])

    def pata(n, x):
        return P(n, (x, 19, 1), cajas=[
            C((-1.5, -2.2, -1.5), (3, 4, 3), pantalon, clave='muslo'),                  # pantalón de plumas
            C((-0.5, 1.5, -0.5), (1, 3, 1), pata_escamas, clave='pata'),
            C((-2.1, 4, -2.5), (1, 1, 3), pata_escamas, clave='pie'), C((-0.5, 4, -2.5), (1, 1, 3), pata_escamas, clave='pie'),
            C((1.1, 4, -2.5), (1, 1, 3), pata_escamas, clave='pie'), C((-0.5, 4, 0.5), (1, 1, 2), pata_escamas, clave='pie'),
            C((-2.1, 4, -3.5), (1, 1, 1), liso(hx('4a3a1c')), clave='uña'), C((-0.5, 4, -3.5), (1, 1, 1), liso(hx('4a3a1c')), clave='uña'),
            C((1.1, 4, -3.5), (1, 1, 1), liso(hx('4a3a1c')), clave='uña'), C((-0.5, 4, 2.5), (1, 1, 1), liso(hx('4a3a1c')), clave='uña'),
        ])
    return P('root', hijos=[cuerpo, pata('right_leg', -1.4), pata('left_leg', 1.4)])
