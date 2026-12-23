"""Serpiente de cascabel: rombos en el lomo, cabeza de flecha y maraca en la cola."""
from animales.ofidio import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(base='c4a872', cl='dcc696', os='8a7048', rombo='6a4a2c', borde='f0e2bc', vientre='ecdfba', ojo='e8a820', linea='1c140c', a1='221c16', a2='f0e8d2', casc='d8c69a', casc_os='94805a', ceja='7a5c38', boca='d08a84')
TIPOS = [{}, dict(base='d0ac4a', cl='e6c868', os='94742a', rombo='2a2216', borde='8a7430', vientre='f2e6b8', a1='1a140c', a2='2e2616', casc='564a30', casc_os='2a2418', ceja='6a5420'),
         dict(base='e6d4aa', cl='f6eacc', os='c0a878', rombo='b08c58', borde='fbf4dc', vientre='fbf5e2', a1='9a7848', a2='f4e8cc', casc='f0e4c0', casc_os='c4ae80', ceja='b0905c'),
         dict(base='bc6a44', cl='d88a62', os='864228', rombo='743420', borde='f0cca2', vientre='f4dcbc', a1='2c1c16', a2='f4e4d0', ceja='743420', ojo='f0b030')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0]); T = 16 * 3.5

    def dib(q, l):
        r = mez(c['base'], c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 3) > .65) * .5) + 0 * q.X[..., None]; r = mez(r, c['os'], (_h(q.i, q.j, 0 * q.i, 8) > .85) * .5); m = np.abs((l % 5.25) - 2.6)
        if q.cara == 'arriba':
            d = np.abs(q.x) * 1.25 + m; r = mez(r, c['borde'], (d < 2.6) * 1.0); r = mez(r, c['rombo'], (d < 2.0) * 1.0); r = mez(r, c['base'], (d < .7) * .8)
        elif q.cara in ('lado_a', 'lado_b'):
            r = mez(r, c['rombo'], ((np.abs(m - 2.4) < .6) & (np.abs(q.b - .1) < .4)) * .9)
        return mez(r, mez(c['a1'], c['a2'], (np.floor(l / 1.75) % 2 == 0) * 1.0), (l > T - 9) * 1.0)

    def rostro(q):
        r = dib(q, 0 * q.x + 2.6 + 2.6) if q.cara != 'arriba' else mez(c['base'], c['cl'], (_h(q.i, q.j, 0 * q.i, 3) > .6) * .5); r = mez(r, c['rombo'], ((q.cara == 'arriba') & (np.abs(np.abs(q.x) - 1.4) < .5) & (q.z > -3)) * .8 + ((q.cara in ('lado_a', 'lado_b')) & (np.abs(q.b + .1) < .25)) * .9)
        return mez(r, c['borde'], ((q.cara in ('lado_a', 'lado_b')) & (q.b > .5)) * .9)
    R = capa(rostro, .02, tipo='liso'); morro = capa(lambda q: mez(mez(c['base'], c['borde'], (q.b > .3) * .8), c['linea'], ((q.cara == 'frente') & (np.abs(np.abs(q.x) - .75) < .3) & (q.j == 1)) * .9), .02, tipo='liso')
    J = capa(lambda q: mez(c['boca'], hx('fffbe8'), ((q.cara == 'arriba') & (np.abs(q.a) > .8) & (q.c < -.6)) * 1.0) if q.cara == 'arriba' else c['vientre'], .02, tipo='liso'); K = capa(c['ceja'], .05)
    cabeza = P('head', (0, -.4, -3.4), cajas=[BC(0, -1.6, -3.5, 4.75, 2.25, 4, con_ojos(R, 'ave', t['ojo'], t['linea'], 2, 0)), BC(-1.6, -2, -3.9, 1.25, .6, 1.75, K), BC(1.6, -2, -3.9, 1.25, .6, 1.75, K), BC(0, -1, -5.4, 2.9, 1.6, 2.25, morro)], hijos=[P('jaw', (0, .6, -.5), cajas=[BC(0, -.05, -4.6, 3.5, .9, 4.75, J)]), lengua(.55, -4)])
    M = capa(lambda q: mez(c['casc'], c['casc_os'], (np.floor(q.z * 2) % 2 == 0) * .8), .03, tipo='liso')
    cas = P('rattle', (0, -.2, 3.4), cajas=[BC(0, -.75, 0, 1.75, 1.5, 1.6, M), BC(0, -.6, 1.4, 1.4, 1.25, 1.5, M), BC(0, -.5, 2.75, 1, 1, 1.25, M)])
    g = lambda u: 2.6 + 1.6 * np.sin(np.pi * min(1, u * 1.15 + .12)) ** .8 - .9 * max(0, u - .7) / .3
    return ofidio(c, t, 12, 3.5, g, lambda u: .82 * g(u), dib, cabeza, c['vientre'], fin=cas)
