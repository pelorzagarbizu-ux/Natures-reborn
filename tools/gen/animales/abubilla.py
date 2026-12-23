"""Abubilla: un indio con pijama de rayas."""
from animales.ave import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(canela='e09a5c', cl='f2bc84', os='b87238', negro='221c1e', blanco='fbf4e8', vientre='f8e4cc', pico='4a403e', pico_os='2c2624', pata='7a6e68', pata_os='544a46', ojo='1a1010', linea='6a3a1c', punta='181214')
TIPOS = [{}, dict(canela='c86a3a', cl='e08c58', os='9a4822', vientre='f0c8a8'), dict(canela='c8a888', cl='e2c8ac', os='9c7e60', vientre='f2e6d6', negro='3a3230'), dict(canela='f4d8b8', cl='fdeeda', os='d8b48c', negro='9a7a60', blanco='ffffff', vientre='fffaf2', pico='a89080', pico_os='8a7262', pata='c8b0a0', pata_os='a89080', punta='7a5a44')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])
    plumon = lambda q: plumas(q, mez(c['canela'], c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 6) > .6) * .5), c['os'], c['cl'], 2, .4)

    def cuerpo_(q):
        r = mez(plumon(q), c['vientre'], ((q.y > .9) & (q.cara != 'arriba')) * .9); return mez(r, mez(c['blanco'], c['negro'], (np.floor(q.z * .8 + 20) % 2 == 0) * 1.0), ((q.cara == 'arriba') & (q.z > -.6)) * 1.0)
    # rayas blancas y negras a lo ancho del ala
    ala = lambda q: mez(mez(c['negro'], c['blanco'], ((np.floor(q.b * 3.2 + q.c * 1.2 + 20) % 2 == 0)) * 1.0), plumon(q), ((q.b < -.5) & ('tip' not in q.pieza) & (q.c < .3)) * 1.0); rabo = lambda q: mez(c['negro'], c['blanco'], ((q.z > 2) & (q.z < 3.1)) * 1.0)
    pluma = lambda q: mez(mez(c['canela'], c['cl'], (q.i == q.w // 2) * .6), c['punta'], (q.b < -.45) * 1.0)
    M, A, R, F, X = capa(cuerpo_, .05), capa(ala, .03, tipo='liso'), capa(plumon, .05), capa(rabo, .03, tipo='liso'), capa(pluma, .03, tipo='liso'); K_ = capa(lambda q: mez(c['pico'], c['pico_os'], suave(q.b, 0, 1) * .7), .02, tipo='liso'); zanca = lambda q: mez(c['pata'], c['pata_os'], (q.j % 2 == 1) * .5)
    cuerpo = P('body', (0, 19, 0), (-20, 0, 0), cajas=[BC(0, -1.75, -3, 3.4, 3.6, 2.9, M), BC(0, -1.9, -.4, 3.75, 3.9, 3.5, M), BC(0, -1.4, 2.75, 2.75, 2.75, 1.5, M)], hijos=[P('tail', (0, -.6, 3.75), (10, 0, 0), cajas=[BC(0, -.4, -.3, 2.4, .8, 5, F)])] + alas(1.9, -1.9, -2.4, 6.5, 3.75, A, grueso=.7, punta=1.15))
    # cinco plumas en abanico, plegadas hacia atras
    cresta = [P('crest%d' % k, (0, -2.4, -1.5 + .62 * k), (-(46 + 9 * k), 0, 0), cajas=[BC(0, -(3.6 - .28 * abs(k - 1)), -.45, .7 - .02 * k, 3.9 - .28 * abs(k - 1), .95, X)]) for k in range(5)]
    cabeza = P('head', (0, 15.9, -2.1), cajas=[BC(0, -2.6, -2.1, 2.9, 3, 3.5, con_ojos(R, 'ave', t['ojo'], t['linea'], 1, 1)), BC(0, .1, -1.5, 2.6, 1.6, 2.6, R), BC(0, -1.25, -4.6, .9, .85, 2.75, K_), BC(0, -1, -6.9, .65, .7, 2.5, K_), BC(0, -.75, -8, .5, .6, 1.25, K_)], hijos=cresta + [P('jaw', (0, -.4, -1.9), cajas=[BC(0, -.05, -5.5, .55, .4, 5.6, boca(c['pico_os']))])])
    return P('root', hijos=[cuerpo, cabeza] + patas_ave(.95, 20.5, .4, (1.4, 1.5, 1.6), (.7, .7), (1.5, 2.4, .5), capa(c['vientre'], .08), zanca, c['pico_os']))
