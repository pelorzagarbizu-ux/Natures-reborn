"""Morena: un calcetín de leopardo con dentadura."""
from animales.marino import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='d8a838', cl='f0cc6a', os='a87a1e', mota='4a2e14', mota_cl='7a5020', panza='f0d890', aleta='b88a28', boca='c86a5a', diente='fffbee', ojo='f8f0c8', linea='24160a')
TIPOS = [{}, dict(piel='6a8a3a', cl='8aac54', os='48622a', mota='55702e', mota_cl='7a9a48', panza='a8bc6a', aleta='527030', ojo='e8e0a0', linea='1c260e'), dict(piel='f0ece0', cl='ffffff', os='c8c0b0', mota='2a2624', mota_cl='4a4440', panza='f8f4ea', aleta='3a3430', ojo='f0d880', linea='1a1614'), dict(piel='f4d8c8', cl='fff0e6', os='d8b0a0', mota='f0a890', mota_cl='f8c4b0', panza='fff6f0', aleta='ecb8a4', boca='e89a94', ojo='e8506a', linea='9a6a60')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def piel(q):          # panal de manchas de leopardo
        u = q.X if q.cara in ('arriba', 'abajo', 'frente', 'detras') else q.Y; w = q.z if q.cara not in ('frente', 'detras') else q.Y; n = ruido(u * .9 + 20, w * .9 + 40, 0 * u + len(q.pieza), 6); r = mez(c['piel'], c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 5) > .6) * .6); m = _h(q.i // 3, (q.j + (q.i // 3 % 2) * 2) // 3, 0 * q.i + len(q.pieza), 11) > .42; borde = ((q.i % 3 == 2) | ((q.j + (q.i // 3 % 2) * 2) % 3 == 2))
        r = mez(r, mez(c['mota'], c['mota_cl'], (n > .55) * .6), (m & ~borde) * .95); return mez(r, c['panza'], (q.cara == 'abajo') * .8)

    def cresta(q):        # la aleta que recorre todo el lomo
        r = mez(c['aleta'], c['cl'], (q.b < -.6) * .7); return mez(r, c['mota'], (q.i % 4 == 0) * .4), ((q.b > -.75) | (_h(q.i // 2, 0 * q.i, 0 * q.i, 4) > .4)) * 1.0
    quij = lambda q: mez(c['boca'], c['diente'], ((np.abs(q.a) > .7) & (q.j % 2 == 0)) * 1.0) if q.cara == 'arriba' else mez(piel(q), c['diente'], ((q.j == 0) & (q.i % 2 == 0)) * 1.0)
    M, J, D = capa(piel, .03, tipo='liso'), capa(quij, .02, tipo='liso'), capa(c['diente'], .02, tipo='liso')
    n_ = 6; an = [3.6, 3.75, 3.6, 3.3, 2.8, 2.1, 1.2]; al = [5, 5.1, 4.8, 4.4, 3.8, 2.9, 1.8]; la = [5, 5, 5, 5, 5, 4.75]
    hijo = None
    for k in range(n_, 0, -1):
        hijo = P('seg%d' % k, (0, 0, la[k - 1] - .75 if k > 1 else 4.5), cajas=[BC(0, -al[k] / 2, -.6, an[k], al[k], (la[k] if k < 6 else 4.25) + .6, M), BC(0, -al[k] / 2 - 1.4, -.3, .25, 1.6, (la[k] if k < 6 else 4.5), cresta)], hijos=[hijo] if hijo else [])
    fosa = [BC(s * .75, -1.5, -7.1, .5, .75, .9, capa(c['cl'], .02)) for s in (-1, 1)]
    cabeza = P('head', (0, -.1, -3.5), cajas=[BC(0, -2.6, -3.75, 3.6, 4.6, 4.25, M), BC(0, -2.1, -6.6, 2.9, 2.6, 3.1, con_ojos(M, 'cuenta', t['ojo'], t['linea'], 1, 0)), BC(-1, .4, -6.2, .35, 1, .35, D), BC(1, .4, -6.2, .35, 1, .35, D)] + fosa, hijos=[P('jaw', (0, .6, -2), cajas=[BC(0, 0, -4.4, 2.6, 1.6, 4.75, J)])])
    return P('root', hijos=[P('body', (0, 21.25, 0), cajas=[BC(0, -2.5, -4, an[0], 5, 9, M), BC(0, -3.9, -2, .25, 1.6, 7, cresta)], hijos=[cabeza, hijo])])
