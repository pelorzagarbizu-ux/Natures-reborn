"""Correcaminos: rayas, cresta despeinada, cola de timón y unas patas que no paran."""
from animales.ave import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(pardo='6a5238', cl='a88c62', os='3a2a1c', crema='eee0c2', cresta='3c3240', cresta_cl='6a5a78', cola='2c2a30', cola_b='4a6a62', pico='6a6258', pico_os='4a443c', pata='8a94a0', pata_os='646e7a', azul='4a8ad0', rojo='e0582c', ojo='e0a030', linea='1c1410')
TIPOS = [{}, dict(pardo='8e6236', cl='c8965a', os='5a3818', crema='f6e4c0', cresta='5a3a24', cresta_cl='8a5e3a', cola='4a3220', cola_b='7a5a3a'), dict(pardo='545250', cl='84827e', os='2c2a2a', crema='d8d6d0', cresta='26262c', cresta_cl='4a4a56', cola='1e1e22', cola_b='3a4a58', azul='6aa8e0'), dict(pardo='d4c4a4', cl='ece0c6', os='b09c78', crema='faf4e4', cresta='c0a880', cresta_cl='dcc8a4', cola='c4b494', cola_b='dccdb0', pico='b8a68c', pico_os='98866c', pata='c4b8a4', pata_os='a4987f', azul='a0c0dc', linea='7a6448')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def rayado(q):       # estrias a lo largo del cuerpo
        r = mez(c['pardo'], c['cl'], (_h(q.i, q.j // 3, 0 * q.i, 6) > .52) * .9); r = mez(r, c['os'], (_h(q.i, q.j // 3, 0 * q.i, 9) > .72) * .8); return mez(r, c['crema'], ((q.pieza == 'body') & (q.y > .5) & (q.cara != 'arriba')) * .9)

    def garganta(q):
        r = rayado(q); return mez(r, mez(c['crema'], c['os'], (_h(q.i, q.j // 2, 0 * q.i, 4) > .7) * .8), (q.cara in ('frente', 'lado_a', 'lado_b')) * .75)
    ala = lambda q: mez(mez(rayado(q), c['crema'], ((q.j % 3 == 2) & (_h(q.i // 2, q.j, 0 * q.i, 2) > .4)) * .8), remeras(q, c['cola'] + 0 * q.X[..., None], c['os'], c['cola_b']), ((q.b > .35) | ('tip' in q.pieza)) * 1.0)

    def rostro(q):
        r = rayado(q); lado = q.cara in ('lado_a', 'lado_b'); r = mez(r, c['crema'], (q.y > .1) * .7); r = mez(r, c['azul'], (lado & (np.abs(q.y + 1.0) < .35) & (q.c > -.5) & (q.c < .3)) * 1.0); return mez(r, c['rojo'], (lado & (np.abs(q.y + 1.0) < .35) & (q.c >= .3)) * 1.0)
    rabo = lambda q: mez(mez(c['cola'], c['cola_b'], (q.i % 2) * .7), c['crema'], ((q.c > .86) | ((q.cara in ('lado_a', 'lado_b')) & (q.i % 5 == 0))) * .9)
    zanca = lambda q: mez(c['pata'], c['pata_os'], (q.j % 2 == 1) * .5)
    M, A, R, F, N = capa(rayado, .06), capa(ala, .03, tipo='liso'), capa(rostro, .04), capa(rabo, .03, tipo='liso'), capa(garganta, .05); X = capa(lambda q: mez(c['cresta'], c['cresta_cl'], (q.i % 2 == 0) * .7), .1, dientes=.8); K_ = capa(lambda q: mez(c['pico'], c['pico_os'], suave(q.b, .2, 1) * .7), .03, tipo='liso')
    cuerpo = P('body', (0, 16, 0), (-4, 0, 0), cajas=[BC(0, -1.9, -3.75, 3.6, 3.75, 3.25, M), BC(0, -2.1, -1, 4, 4.1, 3.75, M), BC(0, -1.5, 2.5, 3, 2.9, 1.75, M)], hijos=[P('tail', (0, -.75, 3.75), (14, 0, 0), cajas=[BC(0, -.45, -.5, 2.6, .9, 4.5, F)], hijos=[P('tail_tip', (0, 0, 3.75), (6, 0, 0), cajas=[BC(0, -.3, -.25, 2.25, .7, 5.75, F)])])] + alas(2, -1.9, -2.75, 6.25, 3.1, A, grueso=.6))
    cabeza = P('head', (0, -3, -.1), cajas=[BC(0, -2.6, -1.9, 3, 2.9, 3.6, con_ojos(R, 'ave', t['ojo'], t['linea'], 1, 1)), BC(0, -1.4, -4.4, 1.1, 1, 2.75, K_), BC(0, -1.3, -5.9, .8, .9, 1.75, K_), BC(0, -.8, -6.1, .6, .8, .6, K_)],
               hijos=[P('jaw', (0, -.4, -1.75), cajas=[BC(0, -.05, -3.75, .9, .5, 3.9, boca(c['pico_os']))]), P('crest', (0, -2.4, .6), (28, 0, 0), cajas=[BC(0, -1.9, -1.5, 1.25, 2, 2.75, X), BC(0, -1.25, .75, 1, 1.4, 1.75, X)])])
    n = P('neck', (0, 14.9, -3), (24, 0, 0), cajas=[BC(0, -3.4, -1.1, 2.4, 4.4, 2.5, N)], hijos=[cabeza])
    return P('root', hijos=[cuerpo, n] + patas_ave(1.1, 17.25, .5, (1.6, 2, 1.9), (.75, .8), (1.75, 2.6, .5), M, zanca, c['linea']))
