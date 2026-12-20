"""Nutria (v2): cuerpo sinuoso que se ensancha hacia las caderas, cabeza ancha y plana, almohadillas de bigotes,
garganta y pecho crema, patas palmeadas y cola gruesa que se afina en tres tramos."""
from modelo import C, P
from comun import *
from pintura import pelaje, franja_vientre, mezcla

LOMO = hx('4a3220'); PARDO = hx('664530'); PARDO_CL = hx('83603f'); CREMA = hx('d7bd98'); CREMA_OS = hx('b99c78')
NARIZ = hx('20160f'); OJO = hx('0c0806'); BRILLO = hx('8a7a6a'); PATA = hx('2e2016'); BIGOTE = hx('efe8da')
PEZ = hx('8f8a6a'); PEZ_OS = hx('5f5a44'); PEZ_VI = hx('d8d2b8')
CAB = None

SEMILLA = [0]
# Aspectos: 0 europea (parda), 1 marina (muy oscura con cabeza clara, grande), 2 gigante de río (chocolate, garganta crema, grande),
# 3 asiática (gris pardusca, menor)
BASE = dict(LOMO='4a3220', PARDO='664530', PARDO_CL='83603f', CREMA='d7bd98', CREMA_OS='b99c78', PATA='2e2016', CAB=None)
TIPOS = [None,
         dict(LOMO='2e2018', PARDO='42301f', PARDO_CL='5a4430', CREMA='e0d2b4', CREMA_OS='c4b494', PATA='221810', CAB='b8a384'),
         dict(LOMO='3a261a', PARDO='55382a', PARDO_CL='70503c', CREMA='f0e0bc', CREMA_OS='d0bc94', PATA='28180f'),
         dict(LOMO='5a4a3a', PARDO='7a6650', PARDO_CL='9a8468', CREMA='e4d8bc', CREMA_OS='c4b498', PATA='3c3026')]


def tipo():
    g = globals()
    d = dict(BASE)
    t = TIPOS[SEMILLA[0] // 13]
    if t:
        d.update(t)
    for k, v in d.items():
        g[k] = hx(v) if isinstance(v, str) else v


def restaurar():
    globals().update({k: (hx(v) if isinstance(v, str) else v) for k, v in BASE.items()})


def piel(vientre=0):
    def f(p, cara, r):
        if cara == 'abajo':
            pelaje(p, r, cara, CREMA_OS if not vientre else CREMA, CREMA_OS, mechon=0.06)
            return
        pelaje(p, r, cara, LOMO if cara == 'arriba' else PARDO, PARDO_CL, mechon=0.1, densidad=0.3)
        if vientre:
            franja_vientre(p, r, cara, CREMA, vientre)
    return f


def cabeza_pinta(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, (CAB or PARDO) if cara != 'arriba' else (CAB or LOMO), PARDO_CL if not CAB else CAB, mechon=0.08)
    if cara == 'frente':
        for x0 in (u, u + w - 1):
            p.put(x0, v + 1, OJO)
        p.put(u, v, BRILLO); p.put(u + w - 1, v, BRILLO)
        for x in range(u, u + w):
            p.put(x, v + h - 1, CREMA)
    if cara in ('lado_a', 'lado_b'):
        x = u + w - 1 if cara == 'lado_a' else u
        p.put(x, v + 1, OJO)
        for xx in range(u, u + w):
            p.put(xx, v + h - 1, CREMA)


def morro(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, CREMA, CREMA_OS, mechon=0.05)
    if cara == 'frente':
        for x in range(u + 1, u + w - 1):
            p.put(x, v, NARIZ)
        p.put(u + w // 2, v + 1, NARIZ)
        for x in (u, u + w - 1):
            for y in range(v, v + h):
                if (y - v) % 2 == 1:
                    p.put(x, y, CREMA_OS)
    if cara == 'arriba':
        for x in range(u, u + w):
            p.put(x, v + h - 1, PARDO)


def pata(p, cara, r):
    pelaje(p, r, cara, PATA, PATA, mechon=0.06)
    u, v, w, h = r
    if cara == 'frente':
        for x in range(u, u + w):
            p.put(x, v + h - 1, hx('4a3a2e'))


def pez(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, PEZ_VI if cara == 'abajo' else (PEZ_OS if (x + y) % 3 == 0 else PEZ))
    if cara in ('lado_a', 'lado_b'):
        p.put(u + (w - 2 if cara == 'lado_a' else 1), v, OJO)


OCULTAR = ('fish',)


def mejilla(p, cara, r):
    pelaje(p, r, cara, mezcla(PARDO, CREMA, 0.45), CREMA_OS, mechon=0.12, densidad=0.3)


def bigotera(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, CREMA, CREMA_OS, mechon=0.05)
    if cara in ('frente', 'lado_a', 'lado_b'):
        for x in range(u, u + w):
            for y in range(v, v + h):
                if (x + y) % 2 == 0:
                    p.put(x, y, PATA)          # puntos de donde salen los bigotes


def nariz(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, NARIZ)
    if cara == 'arriba':
        p.put(u, v, BRILLO)


def oreja(p, cara, r):
    pelaje(p, r, cara, LOMO, PARDO, mechon=0.05)
    u, v, w, h = r
    if cara in ('frente', 'lado_a', 'lado_b'):
        for x in range(u + 1, u + w - 1):
            p.put(x, v, CREMA_OS)               # borde interior claro


def dedo(p, cara, r):
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, hx('5a4636') if cara != 'abajo' else hx('1a120c'))


def cresta(p, cara, r):
    pelaje(p, r, cara, LOMO, PARDO, mechon=0.14, densidad=0.4)


def pelusa(p, cara, r):
    pelaje(p, r, cara, CREMA, CREMA_OS, mechon=0.14, densidad=0.35)


def modelo():
    tipo()
    cuerpo = P('body', (0, 19.5, 0), cajas=[
        C((-2.7, -2.4, -6.5), (5, 5, 5), piel(2)),          # pecho
        C((-3, -2.6, -1.5), (6, 5, 5), piel(1)),            # vientre
        C((-3.2, -2.8, 3.5), (6, 5, 4), piel(1)),           # caderas, lo más ancho
        C((-2, 1.5, -6.5), (4, 1, 4), lambda p, c, r: pelaje(p, r, c, CREMA, CREMA_OS)),   # pecho crema
        C((-1.5, -3.3, -5), (3, 1, 11), cresta, clave='lomo'),                              # cresta del lomo
        C((-3.4, -1.6, -5), (1, 3, 3), piel(1), clave='hombro_i'),                          # hombros
        C((2.4, -1.6, -5), (1, 3, 3), piel(1), clave='hombro_d'),
        C((-4, -1.8, 4), (1, 4, 3), piel(1), clave='cadera_i'),                             # caderas marcadas
        C((3, -1.8, 4), (1, 4, 3), piel(1), clave='cadera_d'),
        C((-2, 1.4, -7), (4, 2, 1), pelusa, clave='pelusa_pecho'),                          # mechón del pecho
        C((-2, 2.4, -2), (4, 1, 6), pelusa, clave='pelusa_vientre'),                        # pelusa de la barriga
    ], hijos=[
        P('tail', (0, -1, 7.5), (-8, 0, 0), cajas=[C((-2, -1.4, 0), (4, 3, 4), piel()), C((-1, -2.4, 0), (2, 1, 4), cresta, clave='cola_cresta')], hijos=[
            P('tail_mid', (0, 0.2, 4), cajas=[C((-1.5, -1, 0), (3, 2, 4), piel()), C((-0.5, -1.7, 0), (1, 1, 4), cresta, clave='cola_cresta2')], hijos=[
                P('tail_tip', (0, 0.2, 4), cajas=[C((-1, -0.7, 0), (2, 1, 5), piel()), C((-0.5, -0.9, 4), (1, 1, 1), piel(), clave='cola_punta')]),
            ]),
        ]),
    ])
    cabeza = P('head', (0, 18.3, -6.5), cajas=[
        C((-1.8, -1.6, -1.5), (4, 4, 2), piel(1)),                                   # cuello
        C((-2.7, -1.8, -5.5), (5, 4, 4), cabeza_pinta),                              # cráneo ancho y plano
        C((-2.4, -2.6, -5.3), (5, 1, 2), cresta, clave='frente'),                    # frente / cejas
        C((-3.4, -0.5, -4.7), (1, 3, 2), mejilla, clave='mejilla_i'),                # mejillas
        C((2.4, -0.5, -4.7), (1, 3, 2), mejilla, clave='mejilla_d'),
        C((-2, -0.3, -7.5), (4, 2, 2), morro),
        C((-1, -0.9, -8.3), (2, 1, 1), nariz, clave='nariz'),                        # trufa
        C((-3, 0.4, -7.2), (1, 2, 2), bigotera, clave='bigotera_i'),                 # almohadillas de bigotes
        C((2, 0.4, -7.2), (1, 2, 2), bigotera, clave='bigotera_d'),
        C((-4, 0.6, -7), (8, 2, 0), plano_recortado(BIGOTE, None, 0.35)),
        C((-1.5, 1.7, -7.2), (3, 1, 3), lambda p, c, r: pelaje(p, r, c, CREMA, CREMA)),   # barbilla
    ], hijos=[
        P('right_ear', (-2.5, -1.8, -2.5), cajas=[C((-1, -1, -0.5), (2, 1, 1), oreja, clave='oreja')]),
        P('left_ear', (2.5, -1.8, -2.5), cajas=[C((-1, -1, -0.5), (2, 1, 1), oreja, clave='oreja')]),
        P('fish', (0, 1.5, -7), (0, 90, 0), cajas=[
            C((-0.5, -1, -3), (1, 2, 6), pez),
            C((0, -1.5, 3), (0, 3, 2), color(PEZ_OS)),
        ]),
    ])

    def pt(n, x, z, trasera):
        cajas = [C((-1, 0, -1), (2, 2, 2), pata, clave='muslo_t' if trasera else 'brazo')]
        if trasera:
            cajas += [C((-1.5, -0.5, -1.5), (3, 2, 3), pata, clave='muslo'),
                      C((-2, 2, -2), (4, 1, 5), pata, clave='pie_t')]           # pie trasero grande y palmeado
            dz = -3
        else:
            cajas += [C((-1.5, 2, -2.5), (3, 1, 4), pata, clave='pie')]
            dz = -3.5
        cajas += [C((-1.5, 2, dz), (1, 1, 1), dedo, clave='dedo'), C((-0.5, 2, dz), (1, 1, 1), dedo, clave='dedo'), C((0.5, 2, dz), (1, 1, 1), dedo, clave='dedo')]
        return P(n, (x, 21, z), cajas=cajas)
    return P('root', hijos=[
        cuerpo, cabeza,
        pt('right_front_leg', -2, -4.5, False), pt('left_front_leg', 2, -4.5, False),
        pt('right_hind_leg', -2.3, 5, True), pt('left_hind_leg', 2.3, 5, True),
    ])
