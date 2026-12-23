"""Culebra de cuevas: fina, con linea clara a lo largo del lomo."""
from animales.ofidio import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(lomo='4e3e30', cl='6c5844', os='30241a', linea_l='d0b884', mancha='241a12', vientre='e4d4b0', ojo='e8c030', linea='120c08', boca='d89a94', collar='e8c868')
TIPOS = [{}, dict(lomo='6a7c42', cl='8a9e5c', os='485628', linea_l='e6ecb0', mancha='38441e', vientre='e6e8b8', collar='f0e070'), dict(lomo='a4683a', cl='c88a54', os='744422', linea_l='f4d8a4', mancha='6a3a1c', vientre='f2dcb4', collar='f6e2b0'),
         dict(lomo='e4dccc', cl='faf4e8', os='c2b8a4', linea_l='fffdf6', mancha='d0c4ae', vientre='fffaf0', ojo='d85a68', linea='a89a90', collar='f4e4dc')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def dib(q, l):
        r = mez(c['lomo'], c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 3) > .65) * .6) + 0 * q.X[..., None]; r = mez(r, c['os'], (_h(q.i, q.j, 0 * q.i, 8) > .86) * .5)
        if q.cara == 'arriba':
            r = mez(r, c['mancha'], ((np.abs(np.abs(q.x) - 1) < .5) & (l % 2.2 < 1)) * .85); r = mez(r, c['linea_l'], (np.abs(q.x) < .5) * .95)
        elif q.cara in ('lado_a', 'lado_b'):
            r = mez(r, c['mancha'], ((np.abs(q.b) < .3) & ((l + 1.1) % 2.2 < 1)) * .7)
        return mez(r, c['collar'], (l < 1.6) * .95 * (q.cara != 'abajo'))

    def rostro(q):
        r = mez(c['lomo'], c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 3) > .6) * .5) + 0 * q.X[..., None]; return mez(r, c['vientre'], ((q.cara in ('lado_a', 'lado_b')) & (q.b > .4)) * .9)
    R = capa(rostro, .02, tipo='liso'); morro = capa(lambda q: mez(mez(rostro(q), c['vientre'], ((q.b > .4) & (q.cara != 'arriba')) * .9), c['linea'], ((q.cara == 'frente') & (np.abs(np.abs(q.x) - .6) < .3) & (q.j == 0)) * .8), .02, tipo='liso')
    cabeza = P('head', (0, -.2, -3), cajas=[BC(0, -1.5, -3, 3.5, 2.1, 3.4, con_ojos(R, 'ave', t['ojo'], t['linea'], 1, 0)), BC(0, -.7, -4.4, 2.25, 1.25, 1.75, morro)], hijos=[P('jaw', (0, .5, -.5), cajas=[BC(0, -.05, -3.6, 2.4, .75, 3.75, boca(c['vientre']))]), lengua(.45, -3)])
    g = lambda u: 1.3 + 1.6 * np.sin(np.pi * min(1, max(0, u * .85 + .2))) ** .8
    return ofidio(c, t, 13, 3.2, g, lambda u: .9 * g(u), dib, cabeza, c['vientre'])
