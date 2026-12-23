"""Grillo de cueva: jorobado, zancudo y con antenas de tres veces su tamano."""
from animales.artropodo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(base='c08a50', cl='e4b478', os='82562c', banda='6a4220', pata='d8a468', pata_os='8a5c30', antena='c89a64', vientre='f0d4a4', ojo='1c120a', linea='1c120a')
TIPOS = [{}, dict(base='6a5444', cl='907460', os='42332a', banda='2e221a', pata='8a705c', pata_os='4a3a2e', antena='8a705c', vientre='ae967e'), dict(base='e4ccaa', cl='fbeccf', os='bc9e78', banda='a88860', pata='f4e0c0', pata_os='c8a880', antena='f0dcbc', vientre='fff6e2'),
         dict(base='8e9450', cl='b6bc74', os='5e6430', banda='444a20', pata='a8ae68', pata_os='666c34', antena='a8ae68', vientre='dade9c')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0]); Q = quitina(c, 'base', 'cl', 'os')

    def anillos(q):
        r = Q(q); r = mez(r, c['banda'], ((q.cara != 'abajo') & ((q.z + 20) % 1.75 < .5)) * .85); return mez(r, c['vientre'], ((q.cara == 'abajo') | ((q.b > .5) & (q.cara != 'arriba'))) * .8)
    M = capa(anillos, .04, tipo='liso'); Z = capa(lambda q: mez(c['pata'], c['pata_os'], (np.floor(np.abs(q.x) * 1.0) % 2 == 0) * .55), .03, tipo='liso'); A = capa(lambda q: mez(c['antena'], c['pata_os'], (np.floor(q.z) % 3 == 0) * .6), .02, tipo='liso')
    rostro = capa(lambda q: mez(Q(q), c['cl'], (q.b < -.2) * .5), .03, tipo='liso')

    def ant(n, s):
        return P(n, (s * .75, -1.5, -1.9), (-34, -s * 16, 0), cajas=[BC(0, -.25, -5, .5, .5, 5, A)], hijos=[P(n + '_mid', (0, 0, -4.9), (22, -s * 16, 0), cajas=[BC(0, -.25, -5.5, .5, .5, 5.5, A)], hijos=[P(n + '_tip', (0, 0, -5.4), (24, -s * 22, 0), cajas=[BC(0, -.25, -5.5, .5, .5, 5.5, A)])])])
    palpo = lambda n, s: P(n, (s * .7, 1.5, -1.8), (32, -s * 10, 0), cajas=[BC(0, 0, -.4, .6, 1.9, .6, Z)])
    cab = P('head', (0, -.4, -3.6), (8, 0, 0), cajas=[BC(0, -2.1, -2, 3.25, 3.9, 2.5, con_ojos(rostro, 'ave', t['ojo'], t['linea'], 1, 1))], hijos=[ant('right_antenna', -1), ant('left_antenna', 1), palpo('right_palp', -1), palpo('left_palp', 1)])
    ov = P('tail', (0, .6, 5), (-8, 0, 0), cajas=[BC(0, -.4, 0, .75, .75, 2.75, capa(c['os'], .03, tipo='liso'))], hijos=[P(n, (s * .8, -.4, 0), (10, s * 20, 0), cajas=[BC(0, -.25, 0, .5, .5, 2.5, A)]) for n, s in (('right_cercus', -1), ('left_cercus', 1))])
    muslo = lambda s, l: [B((0 if s > 0 else -3.2, -.95, -.6), (3.2, 1.9, 1.2), Z), B((3 if s > 0 else -l - .3, -.6, -.45), (l - 2.7, 1.2, .9), Z)]
    y0 = 18.75
    cuerpo = P('body', (0, y0, 0), cajas=[BC(0, -2.6, -3.75, 4, 4.4, 3, M), BC(0, -3.25, -1.25, 4.5, 5.25, 4, M), BC(0, -2.25, 2.5, 3.6, 4, 2.75, M)], hijos=[cab, ov] + patas_art(2, 1.7, 1, -2.4, 1.9, [-38, 6], [2.9, 3], 26, 64, (.8, .6), Z, None, y0) + [pata_art('%s2' % l, s, 1.9, .2, 1.6, 52, 6.75, 46, 74, (1.4, .75), Z, None, y0, muslo) for l, s in (('r', -1), ('l', 1))])
    return P('root', hijos=[cuerpo])
