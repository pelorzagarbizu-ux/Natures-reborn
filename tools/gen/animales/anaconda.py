"""Anaconda: una tuberia con lunares y mucha paciencia."""
from animales.ofidio import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(base='6e7a34', cl='8c9a48', os='485222', mancha='1e2414', aro='3e4a20', ocelo='d8b83c', vientre='e4d47c', ojo='e0a030', linea='10120a', franja='c87c2c', boca='d89a94')
TIPOS = [{}, dict(base='ccac4c', cl='e4c868', os='947a2c', mancha='4a3018', aro='7a5a24', ocelo='f6e28c', vientre='f6eab4', franja='8a4c1c'),
         dict(base='38462c', cl='4e5e3c', os='222c1a', mancha='0c100a', aro='1a2214', ocelo='f0d034', vientre='b8a868', ojo='f0d048', franja='f0c028'),
         dict(base='f2ead0', cl='fffaea', os='d4c8a4', mancha='d8c496', aro='e8d8b0', ocelo='fffdf2', vientre='fffcf0', ojo='e06a78', linea='b09a90', franja='f4d4b4')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def dib(q, l):
        r = mez(c['base'], c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 3) > .6) * .6) + 0 * q.X[..., None]; r = mez(r, c['os'], (_h(q.i, q.j, 0 * q.i, 8) > .86) * .5)
        if q.cara == 'arriba':
            for s, f in ((-1, 0.0), (1, 2.6)):
                d = np.sqrt(((q.x - s * 1.5) / 1.35) ** 2 + ((((l + f) % 5.5) - 2.75) / 1.6) ** 2); r = mez(r, c['aro'], (d < 1.25) * .7); r = mez(r, c['mancha'], (d < 1) * 1.0)
        elif q.cara in ('lado_a', 'lado_b'):
            d = np.sqrt((((l + 1.2) % 5.5 - 2.75) / 1.4) ** 2 + ((q.y + .1) / 1.3) ** 2); r = mez(r, c['mancha'], (d < 1.15) * 1.0); r = mez(r, c['ocelo'], (d < .7) * 1.0)
        return r

    def rostro(q):
        r = mez(c['base'], c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 3) > .6) * .6) + 0 * q.X[..., None]; r = mez(r, c['mancha'], ((q.cara == 'arriba') & (np.abs(q.x) < .8 + .25 * (q.z + 4))) * .7)
        lado = q.cara in ('lado_a', 'lado_b'); r = mez(r, c['franja'], (lado & (np.abs(q.b + .2) < .22)) * 1.0); r = mez(r, c['mancha'], (lado & (np.abs(q.b - .15) < .16)) * 1.0); return mez(r, c['vientre'], (lado & (q.b > .55)) * .8)
    R = capa(rostro, .03, tipo='liso'); morro = capa(lambda q: mez(mez(rostro(q), c['vientre'], ((q.b > .4) & (q.cara != 'arriba')) * .8), c['linea'], ((q.cara == 'frente') & (np.abs(np.abs(q.x) - 1) < .3) & (q.j == 1)) * .9), .03, tipo='liso')
    J = capa(lambda q: c['boca'] if q.cara == 'arriba' else c['vientre'], .03, tipo='liso')
    cabeza = P('head', (0, -.3, -5), cajas=[BC(0, -2.4, -4.5, 6, 3.5, 5, con_ojos(R, 'ave', t['ojo'], t['linea'], 3, 1)), BC(0, -1.5, -7.5, 4.25, 2.6, 3.25, morro)], hijos=[P('jaw', (0, 1, -.5), cajas=[BC(0, -.1, -6.5, 5, 1.4, 6.75, J)]), lengua(.85, -6)])
    g = lambda u: 1.6 + 5.9 * np.sin(np.pi * min(1, max(0, u * .93 + .09))) ** .7
    return ofidio(c, t, 13, 5.25, g, lambda u: .88 * g(u), dib, cabeza, c['vientre'])
