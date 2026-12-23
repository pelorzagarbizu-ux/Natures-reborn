"""Cangrejo: caparazon ancho, ojos en antenas y manos de portero."""
from animales.artropodo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(base='d8502c', cl='f48a5a', os='9a2e18', mancha='f4b48c', pinza='dc5430', punta='241414', pata='d85a34', vientre='f6dcc0', ojo='141010', linea='100a0a', tallo='e87a50', boca='7a2414')
TIPOS = [{}, dict(base='dcbc84', cl='f4deae', os='a88452', mancha='8e6a3c', pinza='e6c892', punta='6a4a24', pata='d0ae74', vientre='faf0d8', tallo='c8a468', boca='8a6438'), dict(base='4a62ac', cl='7a94dc', os='2c3c78', mancha='9ab0ea', pinza='f08438', punta='1c1838', pata='5a74bc', vientre='ccd8f4', tallo='6a84cc', boca='24305c'),
         dict(base='f6dcd4', cl='fff6f0', os='d8b0a6', mancha='ffffff', pinza='fae4dc', punta='c89890', pata='f4d8ce', vientre='ffffff', ojo='8a1a2c', linea='7a2030', tallo='f4d0c8', boca='d8a098')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0]); Q = quitina(c, 'base', 'cl', 'os', .7)

    def concha(q):
        r = Q(q); m = _h(q.i // 2, q.j // 2, 0 * q.i, 12) > .84; r = mez(r, c['mancha'], ((q.cara == 'arriba') & m) * .85); r = mez(r, c['os'], ((q.cara == 'arriba') & (np.abs(np.abs(q.x) - 1.6 - .25 * np.abs(q.z)) < .3)) * .5)
        r = mez(r, c['boca'], ((q.cara == 'frente') & (np.abs(q.x) < 1.4) & (q.b > -.1)) * .7 * (q.i % 2 == 0)); return mez(r, c['vientre'], ((q.cara == 'abajo') | ((q.b > .5) & (q.cara != 'arriba'))) * .85)
    M = capa(concha, .04, tipo='cuero'); N = capa(quitina(c, 'pinza', 'cl', 'os', .7), .03, tipo='liso'); G = capa(c['punta'], .03, tipo='liso'); Z = capa(lambda q: mez(c['pata'], c['os'], (np.floor(np.abs(q.x)) % 2 == 0) * .35), .03, tipo='liso'); Y = capa(lambda q: mez(c['pata'], c['punta'], suave(np.abs(q.x), 2.4, 4)), .03, tipo='liso')
    globo = lambda q: (np.broadcast_to(c['ojo'], q.X.shape + (3,)).astype(float) if q.cara != 'frente' else mez(c['ojo'], hx('ffffff'), ((q.i == 0) & (q.j < 2)) * 1.0), None)
    ojo = lambda l, s: P(l + '_eye', (s * 1.6, -2.1, -3.1), (0, 0, s * 8), cajas=[BC(0, -1.6, -.4, .75, 1.75, .75, capa(c['tallo'], .03)), BC(0, -3.1, -.85, 1.6, 1.75, 1.6, globo)])

    def pinza(l, s, k):
        mov = P(l + '_pincer', (0, -1.2 * k, -2.9 * k), cajas=[BC(0, -.9 * k, -2.9 * k, 1.5 * k, 1.25 * k, 3.1 * k, N), BC(0, -.5 * k, -3.5 * k, 1.1 * k, .9 * k, .9, G)])
        mano = P(l + '_hand', (0, 0, -3.1), (0, s * 60, 0), cajas=[BC(0, -1.75 * k, -3.25 * k, 2.25 * k, 3.5 * k, 3.75 * k, N), BC(0, .1, -6 * k, 1.6 * k, 1.5 * k, 3 * k, N), BC(0, .15, -6.6 * k, 1.1 * k, 1 * k, .9, G)], hijos=[mov])
        return P(l + '_claw', (s * 3.75, .1, -2.75), (-10, -s * 46, 0), cajas=[BC(0, -.8, -3.4, 1.6, 1.6, 3.6, N)], hijos=[mano])
    cab = P('head', (0, 0, 0), cajas=[BC(0, .1, -3.95, 2.75, 1.4, .75, capa(lambda q: mez(c['vientre'], c['boca'], (q.i % 2 == 0) * .6), .03, tipo='liso'))], hijos=[ojo('right', -1), ojo('left', 1)])
    cuerpo = P('body', (0, 20, 0), cajas=[BC(0, -2.4, -3.5, 9.5, 2.6, 6.25, M), BC(0, -1.75, -3, 11, 1.75, 4, M), BC(0, .1, -3, 8, 1.5, 5.5, capa(c['vientre'], .04, tipo='liso'))], hijos=[cab, pinza('right', -1, 1.1), pinza('left', 1, .9)] + patas_art(4, 3.75, .1, -1.6, 1.4, [-20, 0, 18, 38], [3.4, 3.6, 3.5, 3.1], 30, 66, (1.1, .85), Z, Y, 20))
    return P('root', hijos=[cuerpo])
