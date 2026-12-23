"""Arana ciega de cueva: palida, patilarga y sin ojos; todo lo hace al tacto."""
from animales.artropodo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(base='e4d6b8', cl='fbf2dc', os='b8a47e', vello='fff8e6', pata='ecdcbc', pata_os='bca47a', queli='a4683c', mancha='a88e62', colmillo='4a2616', cicatriz='c8b490')
TIPOS = [{}, dict(base='b8a68c', cl='d8c8b0', os='867458', vello='e8dac0', pata='c4b296', pata_os='867254', queli='6e482c', mancha='6a583e', cicatriz='94826a'), dict(base='f6f0ec', cl='ffffff', os='d4c8c2', vello='ffffff', pata='faf2ee', pata_os='d8c4bc', queli='d0a090', mancha='d8c8c4', colmillo='8a5a4c', cicatriz='ecdcd8'),
         dict(base='4a3a36', cl='6e5a54', os='2a1f1c', vello='94807a', pata='5a4842', pata_os='c0442c', queli='a83420', mancha='cc4030', colmillo='180c0a', cicatriz='362a26')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0]); Q = quitina(c, 'base', 'cl', 'os')

    def abdomen(q):
        r = mez(c['base'], c['vello'], (_h(q.i, q.j // 2, 0 * q.i, 5) > .62) * .7) + 0 * q.X[..., None]; r = mez(r, c['os'], (_h(q.i, q.j // 2, 0 * q.i, 8) > .84) * .6); z = q.Z
        d = (q.cara == 'arriba') & (np.abs(q.x) < 2.2 - np.abs((z % 2.5) - 1.2) * 1.3) & (np.abs(q.x) > .4 + 0 * z); return mez(r, c['mancha'], d * .7)
    M, S, V = capa(abdomen, .08), capa(Q, .04, tipo='liso'), capa(lambda q: mez(c['pata'], c['pata_os'], ((np.floor(np.abs(q.x) * 1.0) % 3 == 0)) * .7 + (_h(q.i, q.j, 0 * q.i, 6) > .85) * .2), .04)
    cara = capa(lambda q: mez(Q(q), c['cicatriz'], ((q.cara == 'frente') & (q.j == 1) & (q.i % 3 == 1)) * .9), .04, tipo='liso')
    que = lambda l, s: P(l + '_fang', (s * .9, .4, -1.9), (14, 0, 0), cajas=[BC(0, -.6, -1.1, 1.5, 2.6, 1.6, capa(c['queli'], .05)), BC(0, 1.75, -.9, .75, 1.1, .75, capa(c['colmillo'], .02, tipo='liso'))])

    def palpo(l, s):
        return P(l + '_palp', (s * 1.6, .3, -1.6), (-14, -s * 20, 0), cajas=[BC(0, -.45, -3, .9, .9, 3.25, V)], hijos=[P(l + '_palp_tip', (0, 0, -2.9), (52, 0, 0), cajas=[BC(0, -.4, -2.5, .8, .8, 2.75, V)])])
    cab = P('head', (0, 0, -1.75), cajas=[BC(0, -1.6, -2, 4, 3, 2.25, cara)], hijos=[que('right', -1), que('left', 1), palpo('right', -1), palpo('left', 1)])
    abd = P('tail', (0, -.6, 2.25), (8, 0, 0), cajas=[BC(0, -2.6, 0, 5.25, 4.75, 5, M), BC(0, -2, 4.5, 4, 3.75, 1.75, M), BC(0, -3.1, 1, 3.75, .75, 3.25, M)], hijos=[P('spinners', (0, .6, 6.1), cajas=[BC(-.6, -.3, 0, .6, .6, .9, S), BC(.6, -.3, 0, .6, .6, .9, S)])])
    y0 = 18.75
    cuerpo = P('body', (0, y0, 0), cajas=[BC(0, -1.75, -2.25, 4.75, 3.25, 4.75, S)], hijos=[cab, abd] + patas_art(4, 2, .2, -1.6, 1.15, [-52, -16, 18, 52], [4.75, 4.25, 4.25, 5], 48, 66, (.95, .75), V, None, y0))
    return P('root', hijos=[cuerpo])
