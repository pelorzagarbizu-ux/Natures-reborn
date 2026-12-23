"""Cangrejo ermitaño: patas naranjas y una casa prestada a la espalda."""
from animales.artropodo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(base='d8683a', cl='f49a60', os='9a3e1c', pinza='c8502c', punta='3a1a14', pata='e07c48', vientre='f4d4b0', ojo='141010', linea='100a0a', tallo='f0a068', concha='e8d4b0', concha_os='b08c5e', concha_cl='fbf0da', banda='a86a3e', hueco='6a4028')
TIPOS = [{}, dict(concha='8a9aa8', concha_os='5a6a78', concha_cl='b8c6d0', banda='3e4c5a', hueco='2e3842'), dict(concha='e8a0a8', concha_os='b86a78', concha_cl='fcd0d0', banda='fdf0e8', hueco='7a3444'), dict(concha='4ab0a8', concha_os='2a7a78', concha_cl='8ae0d4', banda='f0e080', hueco='1a4a4a')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0]); Q = quitina(c, 'base', 'cl', 'os', .7)
    M = capa(Q, .04, tipo='cuero'); N = capa(quitina(c, 'pinza', 'cl', 'os', .7), .03, tipo='liso'); G = capa(c['punta'], .03, tipo='liso'); Z = capa(lambda q: mez(c['pata'], c['os'], (np.floor(np.abs(q.x)) % 2 == 0) * .4), .03, tipo='liso'); Y = capa(lambda q: mez(c['pata'], c['punta'], suave(np.abs(q.x), 2, 3.4)), .03, tipo='liso')

    def concha(q):        # vueltas de caracol: bandas y estrias
        r = mez(c['concha'], c['concha_cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 6) > .65) * .6); r = mez(r, c['banda'], ((np.floor(q.X * .9 + q.Y * .5 + 40) % 4 == 0)) * .7); r = mez(r, c['concha_os'], ((q.i % 4 == 0) & (q.cara != 'arriba')) * .45 + ((q.j == q.h - 1) & (q.cara != 'arriba')) * .6); return mez(r, c['concha_cl'], (q.j == 0) * .5)
    S_ = capa(concha, .03, tipo='liso'); H = capa(lambda q: mez(concha(q), c['hueco'], ((q.cara == 'frente') & (np.abs(q.a) < .8) & (np.abs(q.b) < .8)) * 1.0), .03, tipo='liso')
    casa = P('shell', (0, -.75, .6), (14, 0, 0), cajas=[BC(0, -3.75, -.75, 6, 6, 4, H), BC(0, -4.75, 1.25, 6.75, 6.5, 4.25, S_)], hijos=[P('whorl', (.5, -2.5, 5), (18, 24, 0), cajas=[BC(0, -2.25, -.25, 4.75, 4.6, 2.75, S_), BC(.25, -1.9, 2, 3.25, 3.1, 2, S_), BC(.5, -1.5, 3.6, 1.75, 1.75, 1.6, S_)])])
    globo = lambda q: (np.broadcast_to(c['ojo'], q.X.shape + (3,)).astype(float) if q.cara != 'frente' else mez(c['ojo'], hx('ffffff'), ((q.i == 0) & (q.j == 0)) * 1.0), None)
    ojo = lambda l, s: P(l + '_eye', (s * .9, -1.4, -2.6), (0, 0, s * 8), cajas=[BC(0, -1.9, -.3, .6, 2, .6, capa(c['tallo'], .03)), BC(0, -3, -.6, 1.2, 1.25, 1.2, globo)])

    def pinza(l, s, k):
        mov = P(l + '_pincer', (0, -.8 * k, -1.9 * k), cajas=[BC(0, -.7 * k, -2.1 * k, 1.25 * k, 1 * k, 2.25 * k, N), BC(0, -.4 * k, -2.6 * k, .9 * k, .75 * k, .75, G)])
        mano = P(l + '_hand', (0, 0, -1.9), (0, s * 56, 0), cajas=[BC(0, -1.4 * k, -2.25 * k, 1.9 * k, 2.75 * k, 2.6 * k, N), BC(0, .1, -4.1 * k, 1.4 * k, 1.2 * k, 2.1 * k, N), BC(0, .15, -4.6 * k, .9 * k, .8 * k, .75, G)], hijos=[mov])
        return P(l + '_claw', (s * 2, .4, -2.1), (-8, -s * 40, 0), cajas=[BC(0, -.6, -2.1, 1.2, 1.2, 2.25, N)], hijos=[mano])
    cab = P('head', (0, 0, 0), cajas=[BC(0, -.1, -3.1, 1.9, 1.1, .75, capa(lambda q: mez(c['vientre'], c['os'], (q.i % 2 == 0) * .6), .03, tipo='liso'))] , hijos=[ojo('right', -1), ojo('left', 1)] + [P(l + '_antenna', (s * .5, -.9, -2.9), (-34, -s * 24, 0), cajas=[BC(0, -.15, -3.4, .35, .35, 3.5, capa(c['tallo'], .03, tipo='liso'))]) for l, s in (('right', -1), ('left', 1))])
    cuerpo = P('body', (0, 20.75, 0), cajas=[BC(0, -1.6, -2.75, 4, 2.6, 4, M), BC(0, -1.25, 1, 3.25, 2.25, 1.5, M)], hijos=[cab, casa, pinza('right', -1, .85), pinza('left', 1, 1.15)] + patas_art(3, 1.75, .3, -1.4, 1.2, [-24, 4, 30], [2.6, 2.8, 2.6], 30, 66, (.95, .75), Z, Y, 20.75))
    return P('root', hijos=[cuerpo])
