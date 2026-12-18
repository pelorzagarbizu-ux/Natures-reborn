"""Tigre (v2): hombros y cuartos traseros musculosos, piel colgante en el vientre, gorguera blanca en las mejillas,
rayas dobles que se afinan hacia el vientre, máscara facial clásica y cola anillada con punta negra."""
from modelo import C, P
from comun import *
from pintura import pelaje, rayas_tigre, franja_vientre, borde_inferior, mezcla

NAR_OS = hx('b9561a'); NAR = hx('dd7420'); NAR_CL = hx('f09a3e'); CREMA = hx('f6dcb0')
BLANCO = hx('f6f0e4'); BLANCO_OS = hx('ddd3c2'); RAYA = hx('17100c'); RAYA2 = hx('3a2214')
NARIZ = hx('d48a7c'); NARIZ_OS = hx('8e4c44'); IRIS = hx('e4b62c'); PUPILA = hx('120c08'); LABIO = hx('2a1a14')
SEMILLA = [0]
# Aspectos: 0 de Bengala, 1 siberiano (más pálido), 2 blanco (rayas pardas, ojos azules), 3 dorado (muy raro)
TIPOS = [None,
         dict(NAR_OS='c9803c', NAR='e39a4e', NAR_CL='f2bb74', CREMA='f8e8c8', RAYA='2a1a10', RAYA2='4a3020'),
         dict(NAR_OS='e4dccc', NAR='f0e8d8', NAR_CL='f8f2e8', CREMA='fffaf0', BLANCO='fffcf6', BLANCO_OS='e8e0d0', RAYA='6a5a4c',
              RAYA2='8a7a6a', IRIS='5a9ad0', NARIZ='e8a0a0'),
         dict(NAR_OS='d8b068', NAR='e8c680', NAR_CL='f4dc9c', CREMA='fbeccc', RAYA='9a5a24', RAYA2='b87838')]
BASE = {k: globals()[k] for k in ('NAR_OS', 'NAR', 'NAR_CL', 'CREMA', 'BLANCO', 'BLANCO_OS', 'RAYA', 'RAYA2', 'IRIS', 'NARIZ')}


def tipo():
    g = globals()
    t = TIPOS[SEMILLA[0] // 13]
    for k, v in BASE.items():
        g[k] = hx(t[k]) if t and k in t else v


def piel(vientre=0, sem=0, raya_alto=1.0):
    """Lomo naranja oscuro que se aclara hacia los costados, vientre blanco y rayas."""
    def f(p, cara, r):
        if cara == 'abajo':
            pelaje(p, r, cara, BLANCO, BLANCO, mechon=0.05)
            return
        pelaje(p, r, cara, NAR_OS if cara == 'arriba' else NAR, NAR_CL, mechon=0.07)
        rayas_tigre(p, r, cara, RAYA, separacion=3, alto_max=raya_alto, semilla=sem)
        if vientre:
            franja_vientre(p, r, cara, CREMA, vientre)
            franja_vientre(p, r, cara, BLANCO, max(1, vientre - 1))
    return f


def piel_blanca(p, cara, r):
    pelaje(p, r, cara, BLANCO, BLANCO_OS, mechon=0.05)


def gorguera(p, cara, r):
    """Patillas de las mejillas: blanco con mechones y una raya negra que las cruza."""
    pelaje(p, r, cara, BLANCO, CREMA, mechon=0.08)
    u, v, w, h = r
    if cara in ('lado_a', 'lado_b', 'frente', 'detras'):
        for k in range(w):
            y = v + 1 + (k * h) // max(1, w + 2)
            p.put(u + k, min(v + h - 1, y), RAYA)


def craneo(p, cara, r):
    u, v, w, h = r
    if cara == 'abajo':
        pelaje(p, r, cara, BLANCO, BLANCO)
        return
    pelaje(p, r, cara, NAR, NAR_CL, mechon=0.06)
    if cara == 'frente':
        # rayas de la frente: tres bandas verticales y arcos sobre los ojos
        cx = u + w // 2
        for y in range(v, v + 3):
            p.put(cx, y, RAYA)
        for y in range(v, v + 2):
            p.put(cx - 2, y, RAYA); p.put(cx + 2, y, RAYA)
        p.put(cx - 3, v, RAYA2); p.put(cx + 3, v, RAYA2)
        # manchas blancas encima de los ojos, ojos con contorno negro
        for x0 in (u + 1, u + w - 3):
            p.put(x0, v + 3, BLANCO); p.put(x0 + 1, v + 3, BLANCO)
            p.put(x0, v + 4, IRIS); p.put(x0 + 1, v + 4, PUPILA if x0 == u + 1 else IRIS)
            if x0 != u + 1:
                p.put(x0, v + 4, PUPILA)
            p.put(x0 - (1 if x0 == u + 1 else -2), v + 4, RAYA)
            p.put(x0, v + 5, RAYA); p.put(x0 + 1, v + 5, BLANCO)
        # parte baja blanca (donde nace el hocico)
        for x in range(u + 1, u + w - 1):
            p.put(x, v + h - 1, BLANCO)
            if u + 2 <= x < u + w - 2:
                p.put(x, v + h - 2, BLANCO)
    elif cara in ('lado_a', 'lado_b'):
        rayas_tigre(p, r, cara, RAYA, separacion=2, alto_max=0.8, semilla=5)
        for x in range(u, u + w):
            p.put(x, v + h - 1, BLANCO)
    elif cara == 'arriba':
        rayas_tigre(p, r, cara, RAYA, separacion=2, semilla=9)
    elif cara == 'detras':
        rayas_tigre(p, r, cara, RAYA, separacion=2, semilla=11)


def hocico(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, BLANCO, BLANCO_OS, mechon=0.04)
    if cara == 'arriba':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, NAR_CL if (x - u) in (0, w - 1) else NAR)
        for y in range(v, v + h):
            p.put(u + w // 2, y, NAR_OS)
    if cara == 'frente':
        for x in range(u + 1, u + w - 1):
            p.put(x, v, NARIZ)
        p.put(u + w // 2, v, NARIZ_OS)
        p.put(u + w // 2, v + 1, LABIO)
        for x in range(u, u + w):
            p.put(x, v + h - 1, LABIO if x in (u + 1, u + w - 2) else BLANCO_OS)
        # puntos de los bigotes
        for x in (u, u + w - 1):
            p.put(x, v + 1, RAYA2)
    if cara in ('lado_a', 'lado_b'):
        for x in range(u, u + w):
            p.put(x, v + h - 1, LABIO)


def oreja(p, cara, r):
    u, v, w, h = r
    if cara in ('detras',):
        pelaje(p, r, cara, RAYA, RAYA)
        p.put(u + w // 2, v + 1, BLANCO)        # el "ocelo" blanco de la oreja
    elif cara == 'frente':
        pelaje(p, r, cara, NAR, NAR_OS)
        for x in range(u, u + w):
            for y in range(v + 1, v + h):
                p.put(x, y, BLANCO_OS if x - u in (1,) else NAR_OS)
    else:
        pelaje(p, r, cara, NAR_OS, NAR_OS)


def pata(sem):
    def f(p, cara, r):
        if cara in ('detras',):
            pelaje(p, r, cara, BLANCO, CREMA)
            return
        pelaje(p, r, cara, NAR, NAR_CL, mechon=0.06)
        rayas_tigre(p, r, cara, RAYA, separacion=3, alto_max=0.6, semilla=sem)
    return f


def zarpa(p, cara, r):
    u, v, w, h = r
    pelaje(p, r, cara, NAR_CL if cara != 'frente' else BLANCO, BLANCO, mechon=0.04)
    if cara == 'frente':
        for x in range(u, u + w):
            p.put(x, v + h - 1, BLANCO_OS if (x - u) % 2 else hx('8a8070'))
    if cara == 'abajo':
        pelaje(p, r, cara, hx('3a2a22'), hx('3a2a22'))


def cola(punta=False):
    def f(p, cara, r):
        u, v, w, h = r
        for x in range(u, u + w):
            for y in range(v, v + h):
                k = y - v
                anillo = k % 4 < 2 if not punta else (k % 3 == 0)
                c = mezcla(NAR, NAR_CL, 0.3) if anillo else RAYA
                if cara == 'abajo' or (cara == 'detras' and not punta):
                    c = BLANCO if anillo else RAYA
                if punta and k >= h - 3:
                    c = RAYA
                p.put(x, y, c)
    return f


def modelo():
    tipo()
    cuerpo = P('body', (0, 11, 0), cajas=[
        C((-5, -5, -11), (10, 10, 9), piel(2, 1)),                        # pecho y hombros
        C((-4.5, -4.5, -2), (9, 9, 7), piel(2, 2)),                       # tronco
        C((-4.7, -5, 5), (9, 9, 6), piel(2, 3)),                          # cuartos traseros
        C((-3.5, 3.5, -7), (7, 2, 12), piel_blanca),                      # piel colgante del vientre
        C((-4, -6, -10), (3, 1, 5), piel(0, 4)), C((1, -6, -10), (3, 1, 5), piel(0, 5)),   # omóplatos
        C((-5.2, -4.5, -12), (10, 7, 2), piel(0, 6)),                     # cuello
    ], hijos=[
        P('tail', (0, -3.5, 11), (55, 0, 0), cajas=[C((-1.5, 0, -1.5), (3, 10, 3), cola())], hijos=[
            P('tail_tip', (0, 10, 0), (-35, 0, 0), cajas=[C((-1.3, 0, -1.3), (3, 8, 3), cola(True), inflar=-0.2)]),
        ]),
    ])
    cabeza = P('head', (0, 8, -12), cajas=[
        C((-4.5, -4, -7), (9, 8, 7), craneo),
        C((-5.5, -0.5, -6), (2, 5, 4), gorguera), C((3.5, -0.5, -6), (2, 5, 4), gorguera),      # mejillas
        C((-2.5, 0.5, -10), (5, 3, 3), hocico),
        C((-3, -3, -7.5), (6, 1, 1), lambda p, c, r: pelaje(p, r, c, NAR_OS, NAR_OS)),         # entrecejo
        C((-7, 1, -6.5), (14, 3, 0), plano_recortado(hx('f8f4ec'), None, 0.35)),               # bigotes
    ], hijos=[
        P('jaw', (0, 3.5, -6.5), cajas=[C((-2, 0, -3.5), (4, 1, 4), piel_blanca),
                                        C((-1.5, -0.5, -3.5), (1, 1, 1), color(hx('f4f0e8'))), C((0.5, -0.5, -3.5), (1, 1, 1), color(hx('f4f0e8')))]),
        P('right_ear', (-3, -4, -3), (0, 0, -10), cajas=[C((-1.5, -3, -0.5), (3, 3, 1), oreja, clave='oreja')]),
        P('left_ear', (3, -4, -3), (0, 0, 10), cajas=[C((-1.5, -3, -0.5), (3, 3, 1), oreja, clave='oreja')]),
    ])
    pata_d = lambda n, x, z: P(n, (x, 13, z), cajas=[
        C((-2.3, 0, -2.5), (5, 6, 5), pata(20)),               # antebrazo musculoso
        C((-2, 5.5, -2), (4, 3, 4), pata(21), clave='canilla'),
        C((-2.5, 9, -3.5), (5, 2, 6), zarpa, clave='zarpa'),
    ])
    pata_t = lambda n, x, z: P(n, (x, 12, z), cajas=[
        C((-2.5, -1, -3), (5, 7, 7), pata(22)),                # muslo
        C((-1.8, 5.5, -1), (4, 4, 4), pata(23), clave='corva'),
        C((-2.5, 10, -3), (5, 2, 6), zarpa, clave='zarpa'),
    ])
    return P('root', hijos=[
        cuerpo, cabeza,
        pata_d('right_front_leg', -3, -7.5), pata_d('left_front_leg', 3, -7.5),
        pata_t('right_hind_leg', -3, 7.5), pata_t('left_hind_leg', 3, 7.5),
    ])
