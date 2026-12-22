"""León: felino grande color arena con vientre crema, cola con borla oscura; el macho lleva una melena
abundante en capas (rubia por fuera, castaña oscura por dentro) que se oculta en las hembras."""
from modelo import C, P
from comun import *
from pintura import pelaje, mezcla, oscurecer, aclarar
from pinceles2 import degradado_v
from estilo import mechones, ojo

ARENA = hx('c99a55'); ARENA_CL = hx('dcb576'); ARENA_OS = hx('a87a3e'); CREMA = hx('ecd9b0')
MEL_FUERA = hx('9a6a2c'); MEL_DENTRO = hx('4e3016'); MEL_CL = hx('c08a40'); NEGRO = hx('241812'); NARIZ = hx('6e3b2e')
OJO = hx('c98f1e'); PUPILA = hx('1a120c')

# Colores de la leona: dorado más claro y uniforme, vientre y morro casi blancos (textura leon_1).
SEMILLA = [0]
# Aspectos: 0 macho dorado, 1 leona (dorado claro), 2 macho de melena negra (Kalahari), 3 león blanco (leucístico, raro)
TIPOS = [None,
         dict(ARENA='d4ab68', ARENA_CL='e6c892', ARENA_OS='a9813f', CREMA='f4ead2'),
         dict(ARENA='bf8f4f', ARENA_CL='d4a566', ARENA_OS='96692f', MEL_FUERA='2a1a10', MEL_DENTRO='140c06', MEL_CL='4a3320'),
         dict(ARENA='efe6d2', ARENA_CL='f8f2e4', ARENA_OS='cdbfa4', CREMA='fffaf0', MEL_FUERA='e6d9bc', MEL_DENTRO='bfae88', MEL_CL='f3ead4',
              NARIZ='c98a80', OJO='6aa0c0')]
BASE = {k: globals()[k] for k in ('ARENA', 'ARENA_CL', 'ARENA_OS', 'CREMA', 'MEL_FUERA', 'MEL_DENTRO', 'MEL_CL', 'NARIZ', 'OJO')}


def tipo():
    g = globals()
    t = TIPOS[SEMILLA[0] // 13]
    for k, v in BASE.items():
        g[k] = hx(t[k]) if t and k in t else v


REDONDEAR = False
BLANCO = hx('fff8ea')


def piel(vientre=True):
    def f(p, cara, r):
        mechones(p, r, CREMA if cara == 'abajo' else ARENA)
        u, v, w, h = r
        if cara == 'arriba':   # raya del lomo
            for x in range(u + w // 2 - 1, u + w // 2 + 1):
                for y in range(v, v + h):
                    p.put(x, y, ARENA_OS)
        elif vientre and cara != 'abajo' and h > 3:   # tripa clara con borde a dientes
            for x in range(u, u + w):
                p.put(x, v + h - 1, mezcla(ARENA, CREMA, 0.75))
                if (x - u) % 3 == 0:
                    p.put(x, v + h - 2, mezcla(ARENA, CREMA, 0.55))
    return f


def cara_leon(p, cara, r):
    mechones(p, r, ARENA, dens=0.06)
    u, v, w, h = r
    if cara == 'frente' and w >= 7:   # los ojos, solo en la cara
        ojo(p, u + 1, v + 2, OJO, ARENA_OS, PUPILA, BLANCO)
        ojo(p, u + w - 3, v + 2, OJO, ARENA_OS, PUPILA, BLANCO, espejo=True)
        for x in range(u + 3, u + w - 3):   # puente de la nariz, claro
            for y in range(v + 1, v + h):
                p.put(x, y, ARENA_CL)


def hocico(p, cara, r):
    mechones(p, r, mezcla(ARENA, CREMA, 0.7), dens=0.04)
    u, v, w, h = r
    if cara == 'frente':
        for x in range(u + 1, u + w - 1):
            p.put(x, v, NARIZ)
        for x in (u + w // 2 - 1, u + w // 2):
            p.put(x, v + 1, NARIZ)
            p.put(x, v + h - 1, oscurecer(CREMA, 0.35))
        for x in (u, u + w - 1):
            p.put(x, v + 1, ARENA_OS); p.put(x, v + 2, ARENA_OS)


def trufa(p, cara, r):
    p.liso(r, cara, NARIZ if cara != 'arriba' else aclarar(NARIZ, 0.12))


def mandibula(p, cara, r):
    mechones(p, r, CREMA, dens=0.04)
    u, v, w, h = r
    if cara == 'arriba':
        for x in range(u, u + w):
            for y in range(v, v + h):
                p.put(x, y, hx('b8504a'))
    elif cara == 'frente':
        p.put(u, v, BLANCO); p.put(u + w - 1, v, BLANCO)   # colmillos


def melena(tono):
    """Melena en mechones largos: de clara por fuera (tono 0) a oscura en las capas de atrás (tono 2)."""
    def f(p, cara, r):
        base = (mezcla(MEL_FUERA, MEL_CL, 0.5), MEL_FUERA, mezcla(MEL_FUERA, MEL_DENTRO, 0.6))[tono]
        mechones(p, r, base, dens=0.22, largo=3, sombra=0.22, luz=0.16)
        u, v, w, h = r
        if cara not in ('arriba', 'abajo'):   # puntas
            for x in range(u, u + w):
                if (x - u) % 2 == 0:
                    p.put(x, v + h - 1, oscurecer(base, 0.3))
    return f


def oreja(p, cara, r):
    mechones(p, r, ARENA, dens=0.05)
    u, v, w, h = r
    if cara == 'frente':
        for x in range(u + 1, u + w - 1):
            for y in range(v + 1, v + h):
                p.put(x, y, hx('6a3f30'))
    elif cara == 'detras':
        for x in range(u, u + w):
            p.put(x, v, NEGRO); p.put(x, v + 1, NEGRO)


def pata(p, cara, r):
    mechones(p, r, ARENA, dens=0.09)


def zarpa(p, cara, r):
    mechones(p, r, mezcla(ARENA, CREMA, 0.6), dens=0.04)
    u, v, w, h = r
    if cara == 'frente':
        for x in range(u + 1, u + w - 1, 2):
            p.put(x, v + h - 1, hx('6d5236'))


def cola(p, cara, r):
    mechones(p, r, ARENA, dens=0.08)


def borla(p, cara, r):
    mechones(p, r, mezcla(MEL_DENTRO, NEGRO, 0.4), dens=0.3, luz=0.18)


def modelo():
    tipo()
    cuerpo = P('body', (0, 11, 0), cajas=[
        C((-5, -4.5, -10), (10, 10, 9), piel()),                    # pecho hondo
        C((-4, -3.5, -1), (8, 8, 8), piel()),                       # cintura
        C((-4.5, -4, 6), (9, 9, 6), piel()),                        # grupa
        C((-3.5, -5.2, -9), (7, 1, 7), piel(False), clave='cruz'),
    ], hijos=[
        P('mane_body', (0, 0, 0), cajas=[
            C((-5.5, -6, -11), (11, 7, 6), melena(2), inflar=0.1),
            C((-4, 2, -11.5), (8, 6, 4), melena(2), clave='peto'),
            C((-2, -6.8, -8), (4, 2, 7), melena(2), clave='crin'),
        ]),
        P('tail', (0, -3, 11.5), (-55, 0, 0), cajas=[C((-0.5, -0.5, 0), (1, 1, 10), cola)], hijos=[
            P('tail_tip', (0, 0, 10), (25, 0, 0), cajas=[C((-1.5, -1.5, 0), (3, 3, 3), borla), C((-1, -1, 3), (2, 2, 1), borla)]),
        ]),
    ])
    cabeza = P('head', (0, 8, -10), cajas=[
        C((-4, -4, -5), (8, 7, 6), cara_leon),
        C((-2.5, -0.5, -8), (5, 3, 3), hocico),
        C((-1.5, -1.5, -7.5), (3, 1, 3), trufa),                    # puente de la nariz
        C((-3.5, -4.6, -5.3), (3, 1, 2), piel(False), clave='ceja'),
        C((0.5, -4.6, -5.3), (3, 1, 2), piel(False), clave='ceja'),
    ], hijos=[
        P('jaw', (0, 2.5, -4), cajas=[C((-2, 0, -3.6), (4, 2, 4), mandibula)]),
        P('right_ear', (-3, -4, -2.5), (0, 0, -12), cajas=[C((-1.5, -2.5, -0.5), (3, 3, 1), oreja, clave='oreja')]),
        P('left_ear', (3, -4, -2.5), (0, 0, 12), cajas=[C((-1.5, -2.5, -0.5), (3, 3, 1), oreja, clave='oreja')]),
        P('mane', (0, 0, 0), cajas=[
            C((-6.5, -7, -2), (13, 14, 6), melena(1)),                                    # capa grande
            C((-5.5, -6.2, -3.6), (11, 2, 2), melena(0), clave='flequillo'),              # aro claro alrededor de la cara
            C((-6, -4.5, -3.6), (2, 9, 2), melena(0), clave='patilla'),
            C((4, -4.5, -3.6), (2, 9, 2), melena(0), clave='patilla'),
            C((-5, 3.5, -3.8), (10, 4, 4), melena(0), clave='barba'),
            C((-3, 7.5, -2.5), (6, 2, 3), melena(1), clave='perilla'),
            C((-3, -8.4, -1.5), (6, 2, 4), melena(1), clave='copete'),
        ]),
    ])
    pd = lambda n, x: P(n, (x, 15, -7), cajas=[
        C((-2, -1, -2), (4, 8, 4), pata, clave='pd'),
        C((-2.5, 7, -3), (5, 2, 5), zarpa, clave='zarpa'),
    ])
    pt = lambda n, x: P(n, (x, 14, 9), cajas=[
        C((-2.5, -1, -2.5), (5, 6, 5), piel(False), clave='muslo'),
        C((-1.5, 4.5, -0.5), (3, 4, 3), pata, clave='pt'),
        C((-2.5, 8, -2.3), (5, 2, 5), zarpa, clave='zarpa'),
    ])
    return P('root', hijos=[cuerpo, cabeza, pd('right_front_leg', -3.5), pd('left_front_leg', 3.5),
                            pt('right_hind_leg', -3.5), pt('left_hind_leg', 3.5)])
