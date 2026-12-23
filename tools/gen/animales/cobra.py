"""Cobra: se levanta, abre la capucha y baila."""
from animales.ofidio import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(base='76693a', cl='928450', os='524826', banda='ece0a4', vientre='f0e4b4', cabeza='7e7040', capucha='ecd98c', marca='4a4020', ojo='e8a424', linea='120e08', boca='d89a94', gola='c89440')
TIPOS = [{}, dict(base='a27c46', cl='bc985e', os='745630', banda='b48e56', vientre='f8ecc4', cabeza='aa844c', capucha='f6e6b8', marca='2c1e10', gola='6a4a28'),
         dict(base='2a2828', cl='403c3c', os='161414', banda='34302f', vientre='868074', cabeza='2e2b2a', capucha='4a4442', marca='f0ecdc', ojo='d8382a', gola='f4f0e4'),
         dict(base='d0a640', cl='ecc868', os='987426', banda='f0d078', vientre='faeab8', cabeza='a27a34', capucha='f4dea0', marca='5a3e20', gola='5a3e20')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0]); v = SEMILLA[0] // 13

    def dib(q, l):
        r = mez(c['base'], c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 3) > .6) * .6) + 0 * q.X[..., None]; r = mez(r, c['os'], (_h(q.i, q.j, 0 * q.i, 8) > .86) * .5); d = (l + np.abs(q.x) * .7) % 6.0
        return mez(r, c['banda'], (d < 1.1) * (.95 if v in (0, 3) else .5) * (q.cara != 'abajo'))

    def gorro(q):       # por detras (arriba) el dibujo; por delante (abajo), crema con bandas en la garganta
        if q.cara == 'abajo':
            r = mez(c['capucha'], c['gola'], ((q.z < -1.5) & (np.floor(q.z / 1.5) % 2 == 0)) * .8); return mez(r, c['os'], (np.abs(q.a) > .85) * .4)
        r = mez(c['base'], c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 3) > .6) * .6) + 0 * q.X[..., None]; r = mez(r, c['os'], (np.abs(np.abs(q.x) - 3) < .3) * .6)
        if q.cara == 'arriba' and '3' in q.pieza:
            d = np.sqrt((np.abs(q.x) - 1.6) ** 2 + (q.z + 1.2) ** 2)
            r = mez(mez(r, c['marca'], ((d < 1.55) & (d > .8)) * 1.0), c['capucha'], (d <= .8) * .9) if v in (1, 2) else mez(r, c['banda'], (np.abs(q.z + 1.6 - np.abs(q.x) * .6) < .5) * .9)
        return r

    def rostro(q):
        r = mez(c['cabeza'], c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 3) > .6) * .5) + 0 * q.X[..., None]; return mez(r, c['vientre'], ((q.cara in ('lado_a', 'lado_b')) & (q.b > .35)) * .9)
    R = capa(rostro, .03, tipo='liso'); morro = capa(lambda q: mez(mez(c['cabeza'], c['vientre'], ((q.b > .3) & (q.cara != 'arriba')) * .9), c['linea'], ((q.cara == 'frente') & (np.abs(np.abs(q.x) - .75) < .3) & (q.j == 1)) * .9), .03, tipo='liso')
    J = capa(lambda q: mez(c['boca'], hx('fffbe8'), ((np.abs(q.a) > .8) & (q.c < -.6)) * 1.0) if q.cara == 'arriba' else c['vientre'], .02, tipo='liso'); H = capa(gorro, .02, tipo='liso')
    cabeza = P('head', (0, -.2, -3.9), cajas=[BC(0, -2, -3.6, 4.75, 2.9, 4.1, con_ojos(R, 'ave', t['ojo'], t['linea'], 2, 0)), BC(0, -.8, -5.4, 2.75, 1.6, 2.25, morro)], hijos=[P('jaw', (0, .75, -.5), cajas=[BC(0, -.05, -4.6, 3.4, .9, 4.75, J)]), lengua(.65, -4)])

    def capuchon(k):
        if k == 1:
            return []
        z, d, a = (-3.6, 4.6, 3.3) if k == 3 else (-4.2, 4.4, 2.75)
        return [P(n, (s * 1.3, -1.1, 0), (0, 0, s * 84), cajas=[B((0 if s > 0 else -a, -.35, z), (a, .7 if k == 3 else .66, d), H)]) for n, s in (('right_hood%d' % k, -1), ('left_hood%d' % k, 1))]
    g = lambda u: 1.5 + 2.2 * np.sin(np.pi * min(1, max(0, u * .8 + .22))) ** .8
    return ofidio(c, t, 12, 4, g, lambda u: .85 * g(u), dib, cabeza, c['vientre'], extra=capuchon)
