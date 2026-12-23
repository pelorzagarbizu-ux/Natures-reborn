"""Armaduras 3D con el mismo detalle que los animales (2 texeles por pixel). Cada juego es un modelo humanoide entero hecho a medida:
la capa de fuera (casco, peto y botas) y la de las piernas. Escribe las texturas y las clases capas/Armadura<Juego>[Piernas]Layer.
  python3 tools/gen/armaduras_hd.py [hoja.png]"""
import math
import os
import sys

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import numpy as np  # noqa: E402

import escultor  # noqa: E402
from animales.sencillo import *  # noqa: F401,F403,E402
from escultor import _h, BC, B, mez, suave  # noqa: E402
from modelo import P, RAIZ, java_layer, repartir, render  # noqa: E402

O = lambda q: 0 * q.i
G = math.degrees


# ---------------------------------------------------------------- materiales
def pelo(c, cl=None, s=0, d=.4):
    f = (lambda q: mez(c, cl, (_h(q.i, q.j // 3, O(q), 4 + s) > .72) * .7)) if cl is not None else c
    return capa(f, .12, s=s, dientes=d)


def cuero(c, costura=None):
    """Cuero con pespunte claro junto al borde."""
    def f(q):
        r = np.broadcast_to(c, q.X.shape + (3,)).astype(float)
        if costura is not None and q.w > 5 and q.h > 4 and q.cara not in ('arriba', 'abajo'):
            b = ((q.j == 1) | (q.j == q.h - 2)) & (q.i % 3 != 2); r = mez(r, costura, b * .85)
        r = mez(r, c * .55, ((q.j == q.h - 1) & (q.h > 3)) * .6); return mez(r, c * 1.35, ((q.j == 0) & (q.h > 3)) * .5)
    return capa(f, .05, tipo='cuero')


def liso_(c, borde=.75):
    """Hueso o metal: liso con el filo oscuro abajo y brillo arriba."""
    def f(q):
        r = np.broadcast_to(c, q.X.shape + (3,)).astype(float); lat = q.cara not in ('arriba', 'abajo')
        return mez(mez(r, c * .6, ((q.j == q.h - 1) & lat & (q.h > 2)) * borde), np.minimum(c * 1.3 + 12, 255), ((q.j == 0) & (q.h > 2)) * .55)
    return capa(f, .03, tipo='liso')


def cuerno(base, punta, y0, y1):
    """Marfil con anillos, de la base oscura a la punta clara (en altura global y0..y1)."""
    def f(q):
        t = suave(q.Y, y0, y1) if y0 < y1 else suave(-q.Y, -y0, -y1); r = mez(base, punta, t); return mez(r, base * .7, ((q.j % 3 == 2) & (_h(q.i // 2, q.j, O(q), 3) > .25)) * .35)
    return capa(f, .03, tipo='liso')


def escamas(c, cl, os_, an=4, al=3):
    """Escamas en tresbolillo, cada una con su luz arriba y su sombra abajo."""
    def f(q):
        fi = q.j // al; u = (q.i + (fi % 2) * (an // 2)) % an; v = q.j % al; t = _h((q.i + (fi % 2) * (an // 2)) // an, fi, O(q), 6)
        r = mez(c, cl, (t > .6) * .45); r = mez(r, cl, ((v == 0) & (u > 0)) * .6); return mez(r, os_, ((u == 0) | ((v == al - 1) & ((u == 1) | (u == an - 1)))) * .75)
    return capa(f, .03, tipo='liso')


def placa(c, remache=None, ribete=None):
    """Placa gruesa de piel de rinoceronte: borde biselado, ribete y remaches en las esquinas."""
    def f(q):
        r = mez(c, c * .82, (_h(q.i // 2, q.j // 2, O(q), 9) > .7) * .6)
        if q.w < 4 or q.h < 4:
            return r
        b0 = (q.i == 0) | (q.j == 0); b1 = (q.i == q.w - 1) | (q.j == q.h - 1)
        if ribete is not None:
            m = b0 | b1; r = mez(r, ribete, m * 1.0); r = mez(r, ribete * .65, (b1 & ~b0) * .8)
            r = mez(r, c * .6, (((q.i == 1) | (q.j == 1)) & ~m) * .6)
        else:
            r = mez(mez(r, c * 1.35, b0 * .7), c * .5, (b1 & ~b0) * .8)
        if remache is not None and q.w > 6 and q.h > 5:
            e = np.isin(q.i, (2, q.w - 3)) & np.isin(q.j, (2, q.h - 3)); r = mez(r, remache, e * 1.0)
        return r
    return capa(f, .05, tipo='cuero')


def motas(c, m, cl):
    """Piel de guepardo."""
    def f(q):
        g = q.j // 4; u = (q.i + (g % 2) * 2 + 40) % 5; hay = _h((q.i + (g % 2) * 2 + 40) // 5, g, O(q), 5) > .2
        r = mez(c, cl, (_h(q.i, q.j // 3, O(q), 4) > .75) * .5); return mez(r, m, ((u < 2) & (q.j % 4 < 2) & hay) * 1.0)
    return capa(f, .08, dientes=.0)


def dientes(c, sep=3):
    """Hilera de colmillos recortados hacia abajo."""
    def f(q):
        if q.cara in ('arriba', 'abajo'):
            return np.zeros(q.X.shape + (3,)), np.zeros(q.X.shape)
        u = q.i % sep; k = q.h * (1 - np.abs(u - (sep - 1) / 2.0) / sep * 1.0); r = mez(c, c * .72, (q.j / float(q.h) > .6) * .5); return mez(r, c * .6, (u == sep - 1) * .5), ((q.j < k) & ~((u == sep - 1) & (q.j > 0))).astype(float)
    return f


def fleco(c, cl, sep=2):
    """Flecos que cuelgan con largos distintos."""
    def f(q):
        l = q.h * (.6 + .4 * _h(q.i // sep, O(q), O(q), 8)); r = mez(c, cl, (_h(q.i, O(q), O(q), 5) > .55) * .6); return mez(r, c * .65, (q.i % sep == 0) * .5), ((q.j < l)).astype(float)
    return f


def penacho(c, cl, os_):
    """Pluma plana: canon en medio, barbas en diagonal y la punta redondeada."""
    def f(q):
        m = (q.w - 1) / 2.0; d = np.abs(q.i - m); r = mez(c, os_, ((q.j + d).astype(int) % 3 == 0) * .5); r = mez(r, cl, (d < 1) * .9); r = mez(r, os_, (q.j < 2) * .7)
        t = q.j / float(q.h); al = d <= (m + .5) * np.where(t < .15, .5, np.where(t > .72, np.sqrt(np.clip(1 - ((t - .72) / .3) ** 2, 0, 1)), 1)); return r, al.astype(float)
    return f


def par(f):
    """Lo mismo a los dos lados: f(s, n) con s = -1 (derecha del jugador) o 1."""
    return [f(-1, 'r'), f(1, 'l')]


def hum(cab=((), ()), cue=((), ()), brazo=None, pierna=None):
    """Monta el humanoide de Minecraft: pivotes de siempre y las piezas que se den."""
    br = lambda s, n: brazo(s) if brazo else ((), ()); pi = lambda s, n: pierna(s) if pierna else ((), ())
    H_ = [P('head', (0, 0, 0), cajas=list(cab[0]), hijos=[P('hat')] + list(cab[1])), P('body', (0, 0, 0), cajas=list(cue[0]), hijos=list(cue[1]))]
    def aparta(a):       # el lado derecho, una pizca mas atras: asi no parpadea donde se cruza con el izquierdo o con el cuerpo
        for c in a[0]:
            c.origen = (c.origen[0], c.origen[1] - .02, c.origen[2] + .035)
        for h in a[1]:
            h.pivote = (h.pivote[0], h.pivote[1] - .02, h.pivote[2] + .035)
        return a
    for s, n in ((-1, 'right'), (1, 'left')):
        a = br(s, n) if s > 0 else aparta(br(s, n)); H_.append(P(n + '_arm', (5 * s, 2, 0), cajas=list(a[0]), hijos=list(a[1])))
        a = pi(s, n) if s > 0 else aparta(pi(s, n)); H_.append(P(n + '_leg', (1.9 * s, 12, 0), cajas=list(a[0]), hijos=list(a[1])))
    return P('root', hijos=H_)


NP = [0]


def Q(piv, rot, *cajas, hijos=()):
    NP[0] += 1; return P('q%d' % NP[0], piv, tuple(G(a) for a in rot), cajas=list(cajas), hijos=list(hijos))


def sombra_cara(c):
    """Interior del casco: el hueco de la cara queda abierto (transparente por delante)."""
    def f(q):
        rgb, al = c(q); al = np.ones(q.X.shape) if al is None else al
        if q.cara == 'frente':
            al = al * ~((np.abs(q.x) < 3.6) & (q.y > -5.6))
        return rgb, al
    return f


# ================================================================ POLAR: craneo de oso polar, piel blanca y cuero
def polar():
    B_, BC_, S_ = hx('eef2f2'), hx('ffffff'), hx('c4d0d6'); C, CO, H_, N = hx('80522e'), hx('d8b07c'), hx('f2e8d2'), hx('2a242c'); pb = pelo(B_, BC_); ps = pelo(S_, B_, 2); cu = cuero(C, CO); hu = liso_(H_); az = liso_(hx('5a8ab0'))
    morro = capa(lambda q: mez(B_, S_, ((q.y > -8.6) & (q.cara != 'arriba')) * .5), .06)
    cab = ([BC(0, -9.2, -4.8, 9.8, 9.6, 9.8, sombra_cara(pb)), BC(0, -10.6, -4.2, 8.4, 1.6, 8.6, pb), BC(0, -9.4, -8.6, 5.2, 3, 4, morro), BC(0, -9.9, -7.4, 3.4, .8, 3, morro), BC(0, -9.7, -9.3, 2.4, 1.4, 1, liso_(N)),
            BC(0, -6.6, -8.4, 4.8, .8, 3.8, liso_(hx('b86a6a'))), BC(0, -.6, -5.2, 10.6, 2.2, 10.6, sombra_cara(pelo(S_, BC_, 3, .8)))],
           par(lambda s, n: Q((3.6 * s, -10.2, -1.6), (0, -.25 * s, .3 * s), BC(0, -1.9, -.8, 3.6, 2.8, 1.6, pb), BC(0, -2.4, -.7, 2.4, .8, 1.4, pb), BC(0, -1.4, -1.05, 2, 2, .5, liso_(hx('e0b0a8')))))
           + par(lambda s, n: Q((1.9 * s, -6.6, -8), (0, 0, 0), BC(0, 0, -.5, 1, 2.6, 1, cuerno(hx('d8c8a0'), H_, -7, -4)), BC(-.95 * s, 0, .1, .7, 1.2, .7, hu)))
           + par(lambda s, n: Q((3 * s, -8.8, -5.1), (0, 0, 0), BC(0, -.7, -.3, 1.1, 1.4, .6, liso_(N)), BC(-.25 * s, -.7, -.45, .5, .5, .4, liso_(hx('ffffff')))))
           + par(lambda s, n: Q((5 * s, -5, -1.6), (0, 0, -.08 * s), BC(0, 0, -2, 1.2, 6.4, 4.4, pelo(B_, BC_, 5, 1.0)), BC(.3 * s, 5.4, -.4, .7, 2.2, .7, cu))))
    cue = ([BC(0, -.8, -3, 9.6, 12.6, 6, pb), BC(0, 10.6, -3.3, 10.2, 2, 6.6, cu), BC(0, 10.3, -3.9, 2.6, 2.6, .9, hu), BC(0, 10.9, -4.15, 1.2, 1.4, .5, az), BC(0, 12.2, -3.2, 9.9, 1.6, 6.4, pelo(S_, BC_, 6, 1.2))],
           [Q((0, -.6, 0), (.12, 0, 0), BC(0, -1.6, -3.9, 11, 3.2, 7.6, pelo(BC_, S_, 7, 1.0))), Q((0, 4.6, -3.1), (0, 0, -.72), BC(0, -6, -.35, 1.7, 12, .7, cu)), Q((0, 4.6, 3.1), (0, 0, .72), BC(0, -6, -.35, 1.7, 12, .7, cu)), Q((0, 4.4, -3.6), (0, 0, .79), BC(0, -1.2, -.5, 2.4, 2.4, .8, hu), BC(0, -.6, -.75, 1.2, 1.2, .5, az))]
           + [Q((x, 2.4 + abs(x) * -.25, -3.7), (.1, 0, 0), BC(0, 0, -.35, .8, 2.2, .7, cuerno(hx('cdb88a'), H_, 3, 5))) for x in (-3.2, 3.2)])
    brazo = lambda s: ([BC(.5 * s, -2.8, -2.8, 5.6, 8, 5.6, pb), BC(.5 * s, 5, -3.1, 5.9, 3.4, 6.2, cu), BC(.5 * s, 8.2, -3.25, 6.2, 1.8, 6.5, pelo(BC_, S_, 8, .9))],
                       [Q((.6 * s, -2.6, 0), (0, 0, .14 * s), BC(.4 * s, -1.6, -3.7, 6.6, 3.4, 7.4, pelo(B_, BC_, 9, 1.2)), BC(.6 * s, -2.4, -2.8, 5.4, 1.2, 5.6, pelo(BC_, S_, 4))), Q((3.4 * s, 9, 0), (0, 0, -.12 * s), *[BC(.2 * s, 0, z - .4, .8, 2.4, .8, cuerno(hx('3a3230'), hx('8a7a6a'), 10, 14)) for z in (-1.8, 0, 1.8)])])
    pierna = lambda s: ([BC(0, 6, -2.8, 5.2, 6.4, 5.6, pb), BC(0, 10.8, -3.1, 5.4, 1.5, 6.2, cu), BC(0, 7.6, -2.95, 5.5, .9, 5.9, cu)],
                        [Q((0, 6.2, 0), (0, 0, 0), BC(0, -1.4, -3.3, 6, 2.8, 6.6, pelo(BC_, S_, 11, 1.0))), Q((0, 10.4, -3), (.1, 0, 0), BC(0, -.4, -1.4, 4.8, 2, 1.8, pb), *[BC(x, .4, -2.3, .8, 1.1, 1.2, liso_(hx('4a403c'))) for x in (-1.5, 0, 1.5)])])
    fuera = hum(cab, cue, brazo, pierna)
    leg = lambda s: ([BC(0, -.4, -2.5, 5, 10, 5, pb), BC(0, 9.2, -2.6, 5.1, 1, 5.2, cu)], [Q((0, 5, -2.5), (0, 0, 0), BC(0, -1.6, -.7, 4, 3.6, 1, cu), BC(0, -.7, -1, 1.8, 1.8, .5, hu)), Q((1.9 * s, .4, 0), (0, 0, -.12 * s), BC(.6 * s, 0, -2.4, 1, 4.4, 4.8, pelo(S_, BC_, 12, 1.2)))])
    return fuera, hum(cue=([BC(0, 8, -2.5, 8.9, 4.6, 5, pb)], []), pierna=leg)


# ================================================================ SABANA: leon con melena, piel moteada, colmillos y plumas
def sabana():
    L, LC, M, MC, MO = hx('d8a256'), hx('f0d49c'), hx('7a4218'), hx('b06a28'), hx('4a2410'); C, CO, H_, N, R_ = hx('7a4a26'), hx('e0b87a'), hx('f4ead0'), hx('2a1a18'), hx('b8382a')
    pl = pelo(L, LC); mt = motas(L, hx('2c1a10'), LC); cu = cuero(C, CO); hu = liso_(H_)
    mel = lambda s, d=1.6: capa(lambda q: mez(mez(M, MC, (_h(q.i, q.j // 4, O(q), 3 + s) > .55) * .8), MO, (_h(q.i, q.j // 5, O(q), 9 + s) > .8) * .8), .12, s=s, dientes=d)
    def mecha(piv, rot, w, l, g, s):
        return Q(piv, rot, BC(0, 0, -g / 2.0, w, l, g, mel(s)))
    aro = []
    for k, a in enumerate(range(-140, 141, 28)):       # melena en dos coronas de mechones que salen hacia fuera
        r = math.radians(a); x, y = math.sin(r), -math.cos(r); aro.append(Q((x * 4.6, -4.2 + y * 4.4, -2.6), (0, 0, r + math.pi), BC(0, -.4, -1.3, 3.2, 4.4, 2.6, mel(k)))); aro.append(Q((x * 4.4, -4 + y * 4.2, 1.2), (0, 0, r + math.pi + .2), BC(0, -.4, -1.4, 3.4, 5.4, 2.8, mel(k + 20))))
    cab = ([BC(0, -9.1, -4.6, 9.4, 9.4, 9.4, sombra_cara(pl)), BC(0, -9.8, -6.6, 6.4, 2.6, 3, pl), BC(0, -9, -8.4, 4.2, 2.4, 2.4, capa(LC, .06)), BC(0, -9.2, -8.8, 2, 1.1, .8, liso_(hx('8a4a40'))), BC(0, -7.3, -4.9, 9.8, 1.5, .8, cu), BC(0, -7.6, -5.2, 1.6, 1.8, .6, liso_(hx('d8a030')))],
           aro + par(lambda s, n: Q((3.4 * s, -9.6, -3.4), (0, -.2 * s, .35 * s), BC(0, -2.2, -.6, 2.6, 2.6, 1.2, pl), BC(0, -1.7, -.85, 1.5, 1.9, .5, liso_(hx('5a3420'))))) + par(lambda s, n: Q((2.3 * s, -8.6, -5.3), (0, 0, .12 * s), BC(0, -.6, -1.55, 1.4, .9, .5, liso_(hx('f0b838'))), BC(0, -.6, -1.7, .5, .9, .4, liso_(N))))
           + par(lambda s, n: Q((1.4 * s, -6.8, -7.6), (0, 0, 0), BC(0, 0, -.4, .8, 2, .8, hu))) + [Q((-4.4, -5.4, 2), (.5, 0, -.3), BC(0, 0, 0, 2, 7, .1, penacho(hx('f4efe4'), hx('ffffff'), hx('8a3a28')))), Q((-4.9, -5, 3), (.7, 0, -.1), BC(0, 0, 0, 1.8, 6, .1, penacho(R_, hx('f0a080'), hx('4a1410'))))])
    cue = ([BC(0, -.7, -2.9, 9.4, 12.8, 5.8, mt), BC(0, 9.6, -3.2, 10, 1.8, 6.4, cu), BC(0, 9.3, -3.7, 2.2, 2.4, .8, liso_(hx('d8a030')))],
           [Q((0, .2, -3), (.18, 0, 0), BC(0, -.4, -.6, 8.4, 1, .8, cu), *[BC(x, .4, -.55, .9, 2.6 - abs(x) * .3, .7, cuerno(hx('cdb488'), H_, 1, 4)) for x in (-3.4, -2.2, -1, 0.2, 1.4, 2.6, 3.7)]), Q((0, 4.4, -3), (0, 0, .7), BC(0, -6, -.35, 1.8, 12, .7, cu)), Q((0, 4.4, 3), (0, 0, -.7), BC(0, -6, -.35, 1.8, 12, .7, cu)),
            Q((3.4, 10.8, -3.2), (0, -.1, 0), BC(0, -.4, -1.3, 2.6, 3, 1.6, cu), BC(0, -.6, -1.5, 2.8, 1.2, 1.9, cuero(C * .8, CO))), Q((0, -.4, 2.8), (.1, 0, 0), BC(0, -.6, -.4, 9, 5.4, 1.4, mel(40, 2.2))), Q((0, 11.2, 0), (0, 0, 0), BC(0, 0, -3, 9.6, 3, 6, fleco(C, CO, 3)))])
    brazo = lambda s: ([BC(.5 * s, -2.7, -2.7, 5.4, 6.4, 5.4, mt), BC(.5 * s, 5.8, -2.8, 5.6, 3.6, 5.6, cu), BC(.5 * s, 5.4, -3, 5.9, .8, 6, liso_(hx('d8a030'))), BC(.5 * s, 9, -3, 5.9, .8, 6, liso_(hx('d8a030')))],
                       [Q((.6 * s, -2.4, 0), (0, 0, .2 * s), BC(.4 * s, -1.5, -3.5, 6.2, 2.6, 7, mel(30 + s, 1.8)), BC(.4 * s, -2.1, -2.6, 4.8, 1, 5.2, mel(33))), *[Q((3.4 * s, -1, z), (.25 * (i - 1), 0, -.35 * s), BC(.1 * s, 0, -.9, .1, 5.4, 1.8, penacho_lado(hx('f4efe4') if i != 1 else R_, hx('ffffff'), hx('6a3a24')))) for i, z in enumerate((-1.6, 0, 1.6))]])
    pierna = lambda s: ([BC(0, 6.6, -2.7, 5, 5.8, 5.4, cu), BC(0, 11.2, -3, 5.3, 1.1, 6, cuero(C * .7)), BC(0, 8.6, -2.85, 5.2, .7, 5.7, liso_(hx('d8a030')))],
                        [Q((0, 6.4, 0), (0, 0, 0), BC(0, -1, -3.2, 5.8, 3, 6.4, mel(50 + s, 1.6))), Q((0, 10.4, -2.8), (.1, 0, 0), BC(0, -.2, -1.5, 4.6, 2, 1.8, pl), *[BC(x, .5, -2.4, .7, 1.1, 1.2, hu) for x in (-1.5, 0, 1.5)])])
    leg = lambda s: ([BC(0, -.4, -2.5, 4.9, 9.4, 5, mt), BC(0, 8, -2.6, 5.1, 1.2, 5.2, cu)], [Q((0, 4.6, -2.4), (0, 0, 0), BC(0, -1.4, -.6, 3.6, 3, .9, cu), *[BC(x, 1.4, -.55, .7, 1.4, .6, hu) for x in (-1.1, 0, 1.1)])])
    pier = hum(cue=([BC(0, 8.4, -2.5, 8.8, 4, 5, mt)], [Q((0, 11.4, -2.7), (-.06, 0, 0), BC(0, 0, -.3, 4.4, 6.4, .5, motas(LC, hx('2c1a10'), L)), BC(0, 6.2, -.25, 4.4, 1.6, .4, fleco(C, CO))), Q((0, 11.4, 2.7), (.06, 0, 0), BC(0, 0, -.2, 5, 7, .5, motas(LC, hx('2c1a10'), L)), BC(0, 6.8, -.15, 5, 1.6, .4, fleco(C, CO)))]), pierna=leg)
    return hum(cab, cue, brazo, pierna), pier


def penacho_lado(c, cl, os_):
    f = penacho(c, cl, os_)
    def g(q):
        return f(q) if q.cara in ('lado_a', 'lado_b') else (np.zeros(q.X.shape + (3,)), np.zeros(q.X.shape))
    return g


# ================================================================ ESCAMAS: cocodrilo con las fauces abiertas sobre la frente
def escamas_():
    E_, EC, EO, V, VO = hx('5e7a36'), hx('8aa654'), hx('34481e'), hx('d8cc98'), hx('a89a62'); H_, C = hx('f4eeda'), hx('4e3a24'); es = escamas(E_, EC, EO); eg = escamas(E_, EC, EO, 6, 4); hu = liso_(H_); os_ = capa(lambda q: mez(E_ * .8, EC, (q.j == 0) * .8), .04, tipo='liso'); cu = cuero(C, hx('b89a5a'))
    vi = capa(lambda q: mez(V, VO, (q.j % 4 == 3) * .8), .04, tipo='liso'); lengua = liso_(hx('c86a62'))
    pt = liso_(hx('d8cc98'))
    pua = lambda piv, rot, w, h, d: Q(piv, rot, BC(0, -h, -d / 2.0, w, h, d, os_), BC(0, -h - .7, -d / 4.0, w * .6, .9, d * .6, pt))
    cab = ([BC(0, -9.1, -4.7, 9.6, 9.4, 9.6, sombra_cara(es)), BC(0, -10.1, -3.6, 7.6, 1.4, 8, eg)],
           [Q((0, -8.2, -4.2), (-.12, 0, 0), BC(0, -1.9, -3.8, 7.4, 2.4, 4.4, eg), BC(0, -1.7, -8, 5.6, 2, 4.4, es), BC(0, -1.6, -10.4, 4.6, 2.1, 2.6, es), BC(0, -2.1, -10.2, 3, .8, 1.8, es), BC(-.8, -2.3, -9.9, .6, .4, .8, liso_(hx('1c2412'))), BC(.8, -2.3, -9.9, .6, .4, .8, liso_(hx('1c2412'))),
              BC(0, .3, -9.8, 4.2, .5, 9.8, lengua), BC(0, .3, -10.3, 4.6, 1.5, .1, dientes(H_)), BC(-2.7, .3, -8, .1, 1.5, 6, dientes(H_)), BC(2.7, .3, -8, .1, 1.5, 6, dientes(H_)), BC(-1.9, .2, -10.5, .8, 2.2, .8, hu), BC(1.9, .2, -10.5, .8, 2.2, .8, hu))]
           + par(lambda s, n: Q((2.7 * s, -9.8, -4.6), (0, .15 * s, 0), BC(0, -1.7, -1.2, 2.4, 2.2, 2.8, es), BC(0, -1.3, -1.45, 1.7, 1.3, .5, liso_(hx('f0c43a'))), BC(0, -1.3, -1.6, .5, 1.3, .4, liso_(hx('16120c')))))
           + par(lambda s, n: Q((4.9 * s, -3.4, -1.4), (.16, 0, 0), BC(0, 0, -5.4, 1.2, 2, 8.4, es), BC(0, -1.2, -5.2, .1, 1.3, 5.4, dientes(H_)), BC(0, 1.6, -4.8, 1, .8, 7, vi)))
           + [pua((x, -9.7, z), (-.35, 0, .16 * (x > 0) - .16 * (x < 0)), 1.5, 1.5, 2) for z in (-1.6, 1, 3.6) for x in (-2, 2)] + [pua((x, -7 + k * 2.6, 4.7), (-1.5, 0, 0), 1.6, 1.3, 1.9) for k in range(3) for x in (-2, 2)])
    cue = ([BC(0, -.7, -2.9, 9.4, 12.8, 5.8, es), BC(0, 1, -3.3, 6.8, 9.4, .9, vi), BC(0, 10.4, -3.2, 9.9, 1.7, 6.4, cu), BC(0, 10, -3.8, 2.4, 2.4, .9, hu), BC(0, -1.2, -3.3, 9.8, 1.6, 6.6, eg)],
           [pua((x, .8 + k * 2.6, 2.9), (-1.35, 0, 0), 1.8, 1.7, 2.2) for k in range(4) for x in (-2.2, 2.2)] + [pua((0, 2 + k * 2.6, 2.9), (-1.35, 0, 0), 1.4, 1.2, 1.8) for k in range(3)]
           + [Q((0, 11.4, 2.6), (.55, 0, 0), BC(0, -1.4, 0, 4.6, 3, 4.4, eg), hijos=[pua((-1.2, -1.3, 2), (0, 0, 0), 1, 1.2, 1.8), pua((1.2, -1.3, 2), (0, 0, 0), 1, 1.2, 1.8), Q((0, 0, 4.2), (-.2, 0, 0), BC(0, -1.1, 0, 3.2, 2.3, 4.2, es), hijos=[pua((0, -1, 2), (0, 0, 0), .9, 1.3, 2), Q((0, 0, 4), (-.25, 0, 0), BC(0, -.8, 0, 1.9, 1.6, 4, es), hijos=[pua((0, -.7, 1.8), (0, 0, 0), .8, 1.1, 2)])])])])
    brazo = lambda s: ([BC(.5 * s, -2.7, -2.7, 5.4, 8, 5.4, es), BC(.5 * s, 5, -3, 5.8, 4.4, 6, eg), BC(-1.9 * s, 5.4, -2.2, .8, 3.6, 4.4, vi)],
                       [Q((.4 * s, -2.8, 0), (0, 0, .16 * s), BC(.6 * s, -1.3, -3.6, 6.4, 1.8, 7.2, eg)), Q((.8 * s, -1.4, 0), (0, 0, .26 * s), BC(.7 * s, -1, -3.4, 6, 1.8, 6.8, es)), Q((1 * s, .2, 0), (0, 0, .36 * s), BC(.8 * s, -1, -3.1, 5.4, 1.6, 6.2, eg)), *[pua((1.4 * s, -4, z), (0, 0, .3 * s), 1.4, 1.9, 1.6) for z in (-2, 0.1, 2.2)],
                        *[Q((3.3 * s, 6 + k * 1.3, 0), (0, 0, (1.15 + .1 * k) * s), BC(0, -1.5, -.8, .8, 1.8, 1.6, os_)) for k in range(3)], Q((2.2 * s, 9.2, -1.4), (0, 0, -.1 * s), *[BC(0, 0, z, .8, 2, .8, liso_(hx('3a3226'))) for z in (-.8, .8, 2.4)])])
    pierna = lambda s: ([BC(0, 5.6, -2.8, 5.2, 6.8, 5.6, es), BC(0, 5.2, -3, 5.6, 1.4, 6, eg), BC(0, 11, -3, 5.3, 1.2, 6, cu)], [Q((0, 6.6, -2.8), (0, 0, 0), BC(0, 0, -.7, 3.4, 3.6, 1, vi)), Q((0, 10.2, -2.8), (.12, 0, 0), BC(0, -.2, -1.8, 5, 2, 2.2, eg), *[BC(x, .6, -3, .9, 1.2, 1.6, liso_(hx('3a3226'))) for x in (-1.6, 0, 1.6)]), *[pua((0, 6.8 + k * 1.9, 2.8), (-1.4, 0, 0), 1.3, 1.1, 1.6) for k in range(2)]])
    leg = lambda s: ([BC(0, -.4, -2.5, 4.9, 10, 5, es)], [Q((0, 4.4, -2.4), (0, 0, 0), BC(0, -1.4, -.8, 3.8, 3.4, 1.1, eg), BC(0, -.6, -1.2, 1.4, 1.6, .7, os_)), Q((2.2 * s, .2, 0), (0, 0, -.14 * s), BC(.3 * s, 0, -2.6, .9, 2.6, 5.2, eg)), Q((2.3 * s, 2.2, 0), (0, 0, -.1 * s), BC(.3 * s, 0, -2.3, .8, 2.4, 4.6, es))])
    return hum(cab, cue, brazo, pierna), hum(cue=([BC(0, 8.2, -2.5, 8.8, 4.2, 5, es), BC(0, 9, -2.7, 5, 3, .4, vi)], []), pierna=leg)


# ================================================================ COLOSO: yelmo de rinoceronte con colmillos de elefante, placas con bronce
def coloso():
    G_, GC, GO = hx('86807a'), hx('a8a29a'), hx('524d49'); BR, H_, HB = hx('c8923c'), hx('f4ead2'), hx('a88a5c'); pg = placa(G_, BR, None); pr = placa(G_, hx('f0c878'), BR); po = placa(GO, None, None); br = liso_(BR); hu = liso_(H_); cu = cuero(hx('4e3626'), hx('b08a56')); arr = capa(G_, .1, tipo='cuero')
    ma = lambda a, b: cuerno(HB, H_, a, b)
    cab = ([BC(0, -9.2, -4.8, 9.8, 9.8, 9.8, sombra_cara(pg)), BC(0, -10.3, -4.2, 7.4, 1.4, 8.4, arr), BC(0, -7.6, -5.4, 10.6, 1.8, 1.4, br), BC(0, -11, -3.4, 2.2, 1.2, 8, br), BC(0, -7, -5.8, 2, 4.4, 1, pr)],
           [Q((0, -9.2, -4.6), (.42, 0, 0), BC(0, -2.4, -1.8, 4, 3, 3.6, ma(-9, -14)), hijos=[Q((0, -2.2, 0), (.16, 0, 0), BC(0, -2.8, -1.4, 3, 3, 2.7, ma(-11, -17)), hijos=[Q((0, -2.6, 0), (-.28, 0, 0), BC(0, -2.6, -1, 2, 2.8, 1.9, ma(-13, -19)), hijos=[Q((0, -2.4, 0), (-.28, 0, 0), BC(0, -2.4, -.6, 1.1, 2.6, 1.1, hu))])])]),
            Q((0, -10.2, -1), (-.1, 0, 0), BC(0, -1.6, -1, 2.2, 2, 2, ma(-10, -14)), BC(0, -2.8, -.6, 1.2, 1.4, 1.2, hu))]
           + par(lambda s, n: Q((4.9 * s, -5.4, -2.6), (0, 0, 0), BC(.3 * s, -.6, -2.6, 1.2, 7, 4.6, pr))) + par(lambda s, n: Q((5.6 * s, .2, -3), (-1.25, .28 * s, 0), BC(0, -.9, -1, 1.8, 3.2, 1.8, br), BC(0, 2, -.8, 1.5, 2.8, 1.5, ma(2, -2)), hijos=[Q((0, 4.6, 0), (-.5, 0, 0), BC(0, 0, -.6, 1.1, 2.6, 1.2, hu), hijos=[Q((0, 2.4, 0), (-.5, 0, 0), BC(0, 0, -.35, .7, 1.8, .7, hu))])]))
           + par(lambda s, n: Q((4.4 * s, -9.4, 1.4), (-.1, .3 * s, .5 * s), BC(0, -2.8, -.7, 2.4, 3.2, 1.4, arr), BC(0, -2.2, -.9, 1.3, 2.4, .5, liso_(hx('c09488')))))
           + [Q((0, -1.4, 4.4), (.3, 0, 0), BC(0, 0, -.4, 9, 2, 1.4, pg)), Q((0, .2, 4.8), (.45, 0, 0), BC(0, 0, -.4, 8, 1.8, 1.3, pr))])
    cue = ([BC(0, -.9, -3.1, 9.8, 13, 6.2, pg), BC(0, 10.2, -3.4, 10.4, 2, 6.8, cu), BC(0, 9.7, -4.2, 3.4, 3, 1.1, br), BC(0, 10.4, -4.5, 1.6, 1.6, .5, hu)],
           [Q((0, .4, -3), (-.04, 0, 0), BC(0, 0, -1.4, 8.6, 4.8, 1.7, pr), BC(0, 4.6, -1.1, 6.8, 2.2, 1.4, pg), BC(0, 6.6, -.9, 5, 2, 1.2, pr)), Q((0, 2.6, -4.6), (0, 0, .785), BC(0, -1.2, -.5, 2.4, 2.4, .8, br), BC(0, -.6, -.75, 1.2, 1.2, .5, hu)), Q((0, 1, 3), (0, 0, 0), BC(0, 0, -.3, 8, 4, 1.4, pr), BC(0, 4.2, -.3, 7, 3, 1.2, pg), BC(0, 7.4, -.3, 6, 2.4, 1, pr)), Q((0, -1, 0), (0, 0, 0), BC(0, -.8, -3.7, 9, 1.6, 7.4, br))])
    brazo = lambda s: ([BC(.5 * s, -2.8, -2.8, 5.6, 7, 5.6, arr), BC(.5 * s, 4.4, -3.2, 6.2, 5.2, 6.4, pr), BC(.5 * s, 6.6, -3.5, 6.6, .9, 7, br)],
                       [Q((.6 * s, -2.6, 0), (0, 0, .12 * s), BC(.6 * s, -2.4, -4.2, 7.4, 3.2, 8.4, pr)), Q((1 * s, -.6, 0), (0, 0, .24 * s), BC(.8 * s, -1, -3.8, 6.8, 2.4, 7.6, pg)), Q((1.2 * s, 1.2, 0), (0, 0, .34 * s), BC(.9 * s, -1, -3.4, 6, 2.2, 6.8, pr)),
                        Q((2.4 * s, -4.6, 0), (0, 0, .5 * s), BC(0, -2.2, -1.2, 2.4, 2.4, 2.4, br), BC(0, -4.2, -.9, 1.8, 2.2, 1.8, ma(-4, -8)), hijos=[Q((0, -4, 0), (0, 0, -.35 * s), BC(0, -2.4, -.5, 1, 2.6, 1, hu))]), *[Q((3.7 * s, 5.4 + 3 * k, 0), (0, 0, 1.4 * s), BC(0, -1.4, -.6, 1.2, 1.6, 1.2, hu)) for k in range(2)]])
    pierna = lambda s: ([BC(0, 5.4, -2.9, 5.4, 7, 5.8, arr), BC(0, 10.8, -3.2, 5.6, 1.5, 6.4, cu), BC(0, 5.2, -3.1, 5.7, 1.2, 6.2, br)], [Q((0, 6, -2.8), (-.05, 0, 0), BC(0, 0, -1, 4.6, 4.4, 1.3, pr)), Q((0, 9.6, -2.6), (0, 0, 0), BC(0, 0, -2, 5.4, 2.5, 2.4, pg), *[BC(x, .9, -2.7, 1.4, 1.6, 1, hu) for x in (-1.75, 0, 1.75)])])
    leg = lambda s: ([BC(0, -.4, -2.5, 4.9, 10, 5, arr)], [Q((0, 4.4, -2.4), (0, 0, 0), BC(0, -1.8, -1, 4.2, 4, 1.3, pr), BC(0, -.6, -2, 1.6, 1.6, 1.2, br), BC(0, -.2, -3, .9, .9, 1.2, hu)), Q((2.2 * s, 0, 0), (0, 0, -.14 * s), BC(.4 * s, -.2, -2.9, 1.2, 3.2, 5.8, pr)), Q((2.4 * s, 2.6, 0), (0, 0, -.1 * s), BC(.4 * s, 0, -2.6, 1, 2.8, 5.2, pg))])
    return hum(cab, cue, brazo, pierna), hum(cue=([BC(0, 8.2, -2.5, 8.8, 4.2, 5, arr)], [Q((0, 11, -2.8), (-.05, 0, 0), BC(0, 0, -.5, 3.8, 4.4, .8, pr))]), pierna=leg)


# ================================================================ PLUMAS: botas con alas en los tobillos
def plumas():
    C, CO = hx('9a6434'), hx('f0d8a4'); cu = cuero(C, CO); bl, cr, ma = hx('fbf8ef'), hx('e8dcc0'), hx('8a5e36')
    def ala(s):
        out = []
        for k, (l, a, y) in enumerate(((7.4, -.5, 0), (6.6, -.15, 1), (5.6, .2, 1.9), (4.4, .55, 2.6))):
            out.append(Q((2.7 * s, 7 + y, .4 + .2 * k), (1.95 + a * .9, .32 * s, 0), BC(.05 * s * (k + 1), 0, -1, .1, l, 2.2, penacho_lado(bl if k % 2 == 0 else cr, hx('ffffff'), hx('c8a878')))))
        for k, (l, a) in enumerate(((3.4, -.3), (3, .1), (2.4, .5))):
            out.append(Q((2.95 * s, 7.4 + k * .7, .2), (1.95 + a, .4 * s, 0), BC(.05 * s, 0, -.8, .1, l, 1.7, penacho_lado(ma, hx('c89a62'), hx('4e3220')))))
        return out
    pierna = lambda s: ([BC(0, 6.4, -2.6, 4.9, 6, 5.2, cu), BC(0, 11.2, -2.9, 5.2, 1.1, 5.8, cuero(C * .6)), BC(0, 9.2, -2.75, 5.2, .7, 5.5, liso_(hx('e0b048')))],
                        [Q((0, 6.4, 0), (0, 0, 0), BC(0, -1, -3, 5.4, 1.9, 6, pelo(bl, cr, 3, 1.0))), Q((0, 10.4, -2.6), (.08, 0, 0), BC(0, -.2, -1.2, 4.4, 1.8, 1.6, cu)), Q((2.6 * s, 7.8, 0), (0, 0, 0), BC(.2 * s, -.8, -.9, .7, 1.8, 1.8, liso_(hx('e0b048'))))] + ala(s))
    return hum(pierna=pierna), None


JUEGOS = {'polar': ('Polar', polar), 'sabana': ('Sabana', sabana), 'escamas': ('Escamas', escamas_), 'coloso': ('Coloso', coloso), 'plumas': ('Plumas', plumas)}


def maniqui():
    c = capa(hx('8a7a6e'), .02, tipo='liso'); f = capa(hx('c09a80'), .02, tipo='liso'); oj = liso_(hx('2a2a3a'))
    return [P('m1', (0, 0, 0), cajas=[BC(0, -8, -4, 8, 8, 8, f), BC(-2, -4.4, -4.1, 1.6, 1, .3, oj), BC(2, -4.4, -4.1, 1.6, 1, .3, oj)]), P('m2', cajas=[BC(0, 0, -2, 8, 12, 4, c)])] + [P('m3%d' % s, (5 * s, 2, 0), cajas=[BC(1 * s, -2, -2, 4, 12, 4, f)]) for s in (-1, 1)] + [P('m4%d' % s, (1.9 * s, 12, 0), cajas=[BC(0, 0, -2, 4, 12, 4, c)]) for s in (-1, 1)]


def vista(raiz, yaw, pitch, w=420):
    tam = repartir(raiz); tex = escultor.textura(raiz, tam); import modelo
    ant = modelo._quads; modelo._quads = lambda r, oc=(): escultor.quads(r, oc)
    try:
        return render(raiz, tex, math.radians(yaw), math.radians(pitch), tam=(w, int(w * 1.45)), ocultar=())
    finally:
        modelo._quads = ant


def puesta(nombre):
    a, b = JUEGOS[nombre][1](); hijos = maniqui()
    for r in (a, b):
        if r:
            for h in r.hijos:
                h.nombre += '_x' * (r is b); hijos.append(h)
    return P('root', hijos=hijos)


def main():
    A = os.path.join(RAIZ, 'src/main/resources/assets/animales/textures/entity/equipment')
    for n, (cl, f) in JUEGOS.items():
        for r, suf, carpeta in zip(f(), ('', 'Piernas'), ('humanoid', 'humanoid_leggings')):
            if r is None:
                continue
            tam = repartir(r); escultor.textura(r, tam).save(os.path.join(A, carpeta, n + '.png')); clase = 'Armadura%s%sLayer' % (cl, suf)
            open(os.path.join(RAIZ, 'src/client/java/es/animales/client/model/capas/%s.java' % clase), 'w').write(java_layer(clase, r, tam)); print(clase, tam, sum(len(p.cajas) for p in r.todas()))


if __name__ == '__main__':
    if len(sys.argv) > 1:
        from PIL import Image
        ns = sys.argv[2:] or list(JUEGOS); ims = [im.crop((im.width // 7, im.height // 8, im.width * 6 // 7, im.height * 7 // 8)) for im in (vista(puesta(n), y, p, 640) for n in ns for y, p in ((-30, 8), (0, 0), (150, 10)))]
        w, h = ims[0].size; S = Image.new('RGB', (w * 3, h * -(-len(ims) // 3)))
        for i, im in enumerate(ims):
            S.paste(im, (i % 3 * w, i // 3 * h))
        S.save(sys.argv[1])
    else:
        main()
