"""Condor: un paraguas enorme con collar de plumon y cara de funeral."""
from animales.ave import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(negro='1c1a1e', cl='343038', os='0e0c10', panel='e8e4e0', panel_os='b4b0ac', collar='f6f3ec', collar_os='cfc8bc', piel='a8604e', piel_os='74382e', cresta='7a2c26', pico='e4d4b0', pico_os='4a4038', pata='6e645c', pata_os='46403a', ojo='c8402a', linea='2a100c', vientre='1e1c20')
TIPOS = [{}, dict(cresta='a8604e', piel='8a5a52', piel_os='5e3a34', ojo='a8302a', panel='d8d4d0'),
         dict(negro='6a5444', cl='8a7260', os='4a382c', panel='8a7462', panel_os='6e5a4a', collar='a89078', collar_os='806a56', piel='7a726c', piel_os='565050', cresta='7a726c', pico='4a4440', vientre='7a6452', ojo='6a4a30'),
         dict(panel='232026', panel_os='1a181c', collar='26232a', collar_os='141216', piel='f09a48', piel_os='d0602a', cresta='e8743a', pico='f0e4c4', pico_os='c89a60', ojo='b82a1c', vientre='242028')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])
    pecho = lambda q: plumas(q, mez(mez(c['negro'], c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 6) > .62) * .6), c['vientre'], (q.cara == 'abajo') * .8), c['os'], c['cl'], 3, .7)

    def ala(q):
        r = plumas(q, c['negro'] + 0 * q.X[..., None], c['os'], c['cl'], 2, .6)
        if 'tip' in q.pieza:
            return mez(remeras(q, c['negro'] + 0 * q.X[..., None], c['os'], c['cl']), c['panel'], ((q.b < -.2) & (q.c > -.3)) * 1.0)
        r = mez(r, c['panel'], ((q.b > .05) & (q.c > -.55)) * 1.0); return mez(r, c['panel_os'], ((q.b > .05) & (q.c > -.55) & (q.j % 2 == 1)) * .55)
    gorguera = lambda q: mez(mez(c['collar'], c['collar_os'], (_h(q.i, q.j // 2, 0 * q.i, 3) > .6) * .8), c['collar_os'], (q.j == q.h - 1) * .6)

    def pellejo(q):
        r = mez(c['piel'], c['piel_os'], ((q.j % 3 == 2) & (_h(q.i // 2, q.j, 0 * q.i, 4) > .3)) * .7); return mez(r, c['piel_os'], (_h(q.i, q.j, 0 * q.i, 7) > .85) * .5)
    pico = lambda q: mez(c['pico_os'], c['pico'], suave(q.Z, -8.2, -9.0))
    rabo = lambda q: mez(c['negro'], c['os'], (q.i % 2 == 0) * .7)
    zanca = lambda q: mez(c['pata'], c['pata_os'], (q.j % 2 == 1) * .5)
    M, A, N, X = capa(pecho, .06), capa(ala, .03, tipo='liso'), capa(pellejo, .04, tipo='cuero'), capa(pico, .03, tipo='liso'); G = capa(gorguera, .1, dientes=.6)
    cuerpo = P('body', (0, 15, 0), (-26, 0, 0), cajas=[BC(0, -3.25, -4.75, 6, 6.75, 4, M), BC(0, -3.75, -1.25, 7.25, 7.5, 6, M), BC(0, -2.75, 4.25, 5.5, 5.25, 2.5, M)], hijos=[P('tail', (0, -1.1, 6), (13, 0, 0), cajas=[BC(0, -.6, -.5, 5, 1.2, 5.5, capa(rabo, .03, tipo='liso'))])] + alas(3.7, -3.6, -4.25, 12, 7.25, A, cuerda=.82, grueso=1.1, punta=1.25))
    cresta = P('crest', (0, -2.6, -2.1), cajas=[BC(0, -1.4, -1.6, .9, 1.75, 3, capa(c['cresta'], .04, tipo='cuero'))])
    cabeza = P('head', (0, -3.1, 0), (-14, 0, 0), cajas=[BC(0, -2.75, -2.25, 3, 3.1, 3.75, con_ojos(N, 'ave', t['ojo'], t['linea'], 1, 1)), BC(0, -1.6, -4.5, 1.6, 1.4, 2.5, X), BC(0, -1.25, -5.4, 1.25, 1.75, 1.1, X)], hijos=[cresta, P('jaw', (0, -.3, -2), cajas=[BC(0, 0, -2.4, 1.1, .6, 2.5, boca(c['pico_os']))])])
    n = P('neck', (0, 11.75, -3.6), (30, 0, 0), cajas=[BC(0, -1.1, -2.4, 5, 2.25, 5, G), BC(0, -1.9, -1.9, 3.75, 1.25, 3.9, G), BC(0, -4, -1.1, 2.25, 3, 2.25, N)], hijos=[cabeza])
    if SEMILLA[0] // 13 in (1, 2, 3):
        cresta.cajas[0].mat = lambda q: (np.zeros(q.X.shape + (3,)), np.zeros(q.X.shape))
    return P('root', hijos=[cuerpo, n] + patas_ave(1.9, 18.25, .75, (2.75, 2.5, 3.1), (1.25, 1.25), (3, 4, .7), M, zanca, c['pata_os'] * .5))
