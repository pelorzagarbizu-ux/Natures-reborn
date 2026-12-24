"""Cangrejo araña gigante: cuatro metros de patas y un cuerpo que cabe en un plato."""
from animales.artropodo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(base='d85a2e', cl='f49060', os='9a3416', mancha='f8d8b8', pata='e07038', pata_cl='fbe0c4', punta='5a2414', pinza='e8784a', vientre='f8dcc0', pua='f8c0a0', ojo='141010', linea='100a0a', boca='7a2c18')
TIPOS = [{}, dict(base='b83a3a', cl='e07068', os='78201e', mancha='f4c8b8', pata='c84a44', pata_cl='f4d8cc', punta='4a1414', pinza='d85a50', pua='f0a89c'), dict(base='c89a5a', cl='e8c488', os='8e683a', mancha='fff0d0', pata='d0a468', pata_cl='fbecd0', punta='5e4022', pinza='dcb47a', pua='f4dcb0', boca='7a5430'), dict(base='f4e4e0', cl='ffffff', os='d8bcb8', mancha='ffffff', pata='f8e8e4', pata_cl='ffffff', punta='d8a49c', pinza='fcf0ec', vientre='ffffff', pua='ffffff', ojo='9a1a30', linea='8a4a50', boca='dca8a0')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0]); Q = quitina(c, 'base', 'cl', 'os', .7)
    concha = lambda q: mez(mez(Q(q), c['mancha'], ((q.cara == 'arriba') & (_h(q.i // 2, q.j // 2, 0 * q.i, 12) > .82)) * .9), c['vientre'], ((q.cara == 'abajo') | ((q.b > .6) & (q.cara != 'arriba'))) * .85)

    def zanca(q):         # bandas claras en las articulaciones
        r = mez(c['pata'], c['os'], (_h(q.i // 2, q.j, 0 * q.i, 5) > .8) * .4); x = np.abs(q.x); r = mez(r, c['pata_cl'], ((np.floor(x) % 6 < 1.5)) * .9); return mez(r, c['punta'], suave(x, 17, 20) * ('tib' in q.pieza))
    M, Z = capa(concha, .04, tipo='cuero'), capa(zanca, .03, tipo='liso'); N = capa(quitina(c, 'pinza', 'cl', 'os', .7), .03, tipo='liso'); G = capa(c['punta'], .03, tipo='liso'); U = capa(c['pua'], .02, tipo='liso')
    globo = lambda q: (np.broadcast_to(c['pata_cl'] * .8, q.X.shape + (3,)).astype(float) if q.cara != 'frente' else mez(c['ojo'], hx('ffffff'), ((q.i == 0) & (q.j == 0)) * 1.0), None)
    ojo = lambda l, s: P(l + '_eye', (s * 1.1, -.9, -3.6), (0, 0, s * 12), cajas=[BC(0, -.9, -.4, .6, 1.1, .6, capa(c['pinza'], .03)), BC(0, -2, -.8, 1.3, 1.3, 1.3, globo)])

    def pinza(l, s):      # brazos larguisimos con una pinza pequena al final
        mov = P(l + '_pincer', (0, -.5, -7.25), cajas=[BC(0, -.4, -2.75, .8, .8, 3, N), BC(0, -.25, -3.4, .5, .5, .9, G)])
        mano = P(l + '_hand', (0, 0, -7.25), (0, s * 64, 0), cajas=[BC(0, -.75, -7.4, 1.4, 1.6, 7.75, N), BC(0, .2, -10, .9, .75, 2.9, N), BC(0, .3, -10.6, .5, .5, .9, G)], hijos=[mov])
        return P(l + '_claw', (s * 2.25, .4, -2.6), (20, -s * 38, 0), cajas=[BC(0, -.6, -7.5, 1.2, 1.2, 8, Z)], hijos=[mano])
    puas = [BC(x, y, z, .6, 1.1, .6, U) for x, y, z in ((-1.6, -4, -1.5), (1.6, -4, -1.5), (0, -4.3, .5), (-2, -3.7, 2), (2, -3.7, 2), (0, -4, 3))] + [BC(s * .75, -1.1, -5.6, .5, .5, 1.75, U) for s in (-1, 1)]
    cab = P('head', (0, 0, 0), cajas=[BC(0, .3, -4.1, 1.9, 1.25, .75, capa(lambda q: mez(c['vientre'], c['boca'], (q.i % 2 == 0) * .6), .03, tipo='liso'))], hijos=[ojo('right', -1), ojo('left', 1)])
    cuerpo = P('body', (0, 11, 0), cajas=[BC(0, -2.6, -2.75, 6, 4, 6.5, M), BC(0, -3.4, -1.5, 4.5, 1.25, 4.5, M), BC(0, -1.75, -4, 3.6, 2.75, 1.75, M)] + puas, hijos=[cab, pinza('right', -1), pinza('left', 1)] + patas_art(4, 2.6, .5, -1.75, 1.5, [-42, -14, 14, 42], [8.5, 9.5, 9.5, 8.5], 34, 66, (1.25, .85), Z, None, 11))
    return P('root', hijos=[cuerpo])
