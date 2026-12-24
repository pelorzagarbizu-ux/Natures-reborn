"""Águila arpía: garras de oso y peinado de recién levantada."""
from animales.ave import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(gris='4a4c56', cl='6a6c78', os='2e3038', cara='a8acb4', cara_cl='ccd0d4', cresta='3a3c46', blanco='f2f2ee', blanco_os='d0d0ce', banda='24242a', remera='26262e', remera_cl='46464f', cola='2c2c34', cola_b='9a9ca2', pico='2a2a30', cera='4a4a52', pata='ecc83c', pata_os='c09a24', una='141416', ojo='e8d8b0', linea='141418')
TIPOS = [{}, dict(gris='5c5048', cl='7e7064', os='3a322c', cara='b8a898', cara_cl='d8ccbc', cresta='4a3e36', banda='3a2e28', remera='32281f', remera_cl='54463a', cola='3a3028', cola_b='a89884'), dict(gris='22222a', cl='3a3a46', os='121216', cara='5e6068', cara_cl='82848c', cresta='1a1a20', blanco='d8d8d6', blanco_os='b0b0b0', banda='101014', ojo='f0a830'), dict(gris='d8d8da', cl='f0f0f2', os='b8b8bc', cara='f4f4f4', cara_cl='ffffff', cresta='c4c4c8', blanco='ffffff', blanco_os='e4e4e4', banda='b0aeb2', remera='a8a6ac', remera_cl='c8c6cc', cola='c0bec4', cola_b='f0eef2', pico='8a7a78', cera='b09c98', ojo='8ab8e0', linea='6a666c')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0]); dorso = lambda q: plumas(q, mez(c['gris'], c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 6) > .62) * .5), c['os'], c['cl'], 3, .6)

    def pecho(q):        # peto negro arriba y panza blanca
        p = mez(plumas(q, c['blanco'] + 0 * q.X[..., None], c['blanco_os'], c['blanco'], 2, .6), c['banda'], suave(-q.z, 2.3, 2.9) * 1.0); return mez(dorso(q), p, ((q.y > -.6) & (q.cara != 'arriba')) * 1.0)

    def ala(q):
        n = remeras(q, c['remera'] + 0 * q.X[..., None], c['remera'] * .6, c['remera_cl']); n = mez(n, c['remera_cl'], ((q.i // 3) % 3 == 0) * .4); return mez(dorso(q), n, ((q.b > .15) | ('tip' in q.pieza)) * 1.0)
    capucha = lambda q: plumas(q, mez(c['cara'], c['cara_cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 5) > .5) * .7), mez(c['cara'], c['os'], .4), c['cara_cl'], 2, .5)
    rabo = lambda q: mez(c['cola'], c['cola_b'], ((np.floor((q.c + 1) * 3.2) % 2 == 0) & (q.cara != 'frente')) * .8)
    calzon = lambda q: mez(plumas(q, c['blanco'] + 0 * q.X[..., None], c['blanco_os'], c['blanco'], 2, .6), c['banda'], ((q.j % 4 == 1) & (_h(q.i // 2, q.j, 0 * q.i, 3) > .35)) * .7)
    zanca = lambda q: mez(c['pata'], c['pata_os'], (q.j % 2 == 1) * .5)
    M, A, N, F = capa(pecho, .07), capa(ala, .04, tipo='liso'), capa(capucha, .07), capa(rabo, .03, tipo='liso'); K = capa(lambda q: mez(c['cera'], c['pico'], suave(-q.c, -.4, .3)), .03, tipo='liso'); X = capa(lambda q: mez(c['cresta'], c['cl'], (q.i % 2 == 0) * .5), .06, dientes=1)
    cuerpo = P('body', (0, 14.75, 0), (-32, 0, 0), cajas=[BC(0, -3.5, -5, 6.5, 7.25, 4.25, M), BC(0, -3.75, -1.25, 7.25, 7.5, 5.5, M), BC(0, -2.75, 3.75, 5.5, 5.25, 2.75, M)],
               hijos=[P('tail', (0, -1, 5.5), (14, 0, 0), cajas=[BC(0, -.6, -.5, 4.25, 1.25, 4, F), BC(0, -.5, 3, 5, 1, 5, F)])] + alas(3.6, -3.6, -4, 11, 7, A, cuerda=.84, grueso=1.1, punta=1))
    cuerno = lambda n, s: P(n, (s * 1.3, -3.25, 1), (-38, s * 10, s * 24), cajas=[BC(0, -2.6, -.5, 1.9, 2.9, .75, X), BC(s * 1, -1.9, -.2, 1.75, 2.2, .75, X)])
    cabeza = P('head', (0, -2.6, -.4), (4, 0, 0), cajas=[BC(0, -3.4, -2.5, 4.4, 4.25, 4.75, con_ojos(N, 'ave', t['ojo'], t['linea'], 1, 2)), BC(-1.5, -3.5, -2.9, 1.6, .75, 3, N), BC(1.5, -3.5, -2.9, 1.6, .75, 3, N), BC(0, -1.4, -4.4, 1.9, 1.75, 2.25, K), BC(0, -1.1, -5.25, 1.25, 1.6, 1.1, K), BC(0, .25, -5.2, .9, 1.1, .9, K), BC(0, -2.5, 1.75, 4.6, 4, 1.5, N)], hijos=[cuerno('right_crest', -1), cuerno('left_crest', 1), P('crest', (0, -3.4, 1.2), (-40, 0, 0), cajas=[BC(0, -2.5, -.5, 2.4, 2.8, .75, X)]), P('jaw', (0, .1, -2.3), cajas=[BC(0, -.05, -2, 1.4, .6, 2.2, boca(c['cera']))])])
    n = P('neck', (0, 11.75, -3.3), (14, 0, 0), cajas=[BC(0, -3, -2.1, 4.6, 5, 4.4, N)], hijos=[cabeza])
    return P('root', hijos=[cuerpo, n] + patas_ave(2.1, 17.25, .75, (3.1, 3.75, 3.6), (1.75, 1.75), (3.75, 4.75, 1), capa(calzon, .1, dientes=.8), zanca, c['una']))
