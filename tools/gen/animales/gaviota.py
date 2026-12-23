"""Gaviota: traje blanco impecable, pico amarillo con mancha roja y cero vergüenza."""
from animales.ave import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(blanco='f8f8f6', cl='ffffff', os='dadee2', gris='98a4b0', gris_os='78848f', gris_cl='b4bec8', negro='22242a', negro_cl='f4f4f2', pico='f2bc2c', pico_os='cc9018', mancha='dc3a22', pata='ecc040', pata_os='c49a28', ojo='f0dc80', linea='8a3a1c')
TIPOS = [{}, dict(gris='4a5058', gris_os='34383e', gris_cl='666c74', pata='e8a8a0', pata_os='c8847c'), dict(blanco='b09a80', cl='ccb89e', os='8a745c', gris='8a7660', gris_os='6a5846', gris_cl='a8947c', negro='3a3028', negro_cl='6a5a4a', pico='4a4038', pico_os='302a24', mancha='6a5a4c', pata='d0a898', pata_os='b08878', ojo='3a2418', linea='4a3a2c'), dict(blanco='f8f8f6', gris='c4ccd4', gris_os='a6b0ba', gris_cl='dce2e6', pico='c8302a', pico_os='98201c', mancha='5a1410', pata='c83a30', pata_os='98281f', ojo='2a1410', linea='6a1c18')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0]); capucha = SEMILLA[0] // 13 == 3

    def pecho(q):
        r = plumas(q, mez(c['blanco'], c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 6) > .6) * .6), c['os'], c['cl'], 2, .4); return mez(r, plumas(q, c['gris'] + 0 * q.X[..., None], c['gris_os'], c['gris_cl'], 2, .4), ((q.pieza == 'body') & ((q.cara == 'arriba') | (q.y < -1)) & (q.Z > -3)) * 1.0)

    def ala(q):
        r = plumas(q, c['gris'] + 0 * q.X[..., None], c['gris_os'], c['gris_cl'], 2, .5); r = mez(r, c['cl'], (q.b > .8) * .9 * ('tip' not in q.pieza)); n = mez(mez(c['gris'], c['gris_os'], (q.j % 2) * .5), c['negro'], (q.c > .1) * 1.0); n = mez(n, c['negro_cl'], ((q.c > .3) & (_h(q.i // 2, q.j // 2, 0 * q.i, 3) > .8)) * 1.0); return mez(r, n, (('tip' in q.pieza) | (q.c > .72)) * 1.0)
    rostro = lambda q: mez(mez(c['blanco'], c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 5) > .6) * .5), c['negro'], (capucha & (q.pieza == 'head') & (q.y < 1)) * .92)
    pico = lambda q: mez(mez(c['pico'], c['pico_os'], suave(q.b, .2, 1) * .5), c['mancha'], ((q.z < -4) & (q.b > .1)) * .95)
    zanca = lambda q: mez(c['pata'], c['pata_os'], (q.j % 2 == 1) * .4)
    M, A, R, K_ = capa(pecho, .04), capa(ala, .03, tipo='liso'), capa(rostro, .04), capa(pico, .02, tipo='liso'); F = capa(lambda q: mez(mez(c['blanco'], c['os'], (q.i % 2) * .5), c['negro'], ((SEMILLA[0] // 13 == 2) & (q.c > .4)) * .8), .03, tipo='liso')
    cuerpo = P('body', (0, 17.25, 0), (-8, 0, 0), cajas=[BC(0, -2.4, -4, 4.4, 4.6, 3.25, M), BC(0, -2.6, -1.25, 5, 5, 4.75, M), BC(0, -1.9, 3, 3.6, 3.4, 2, M)], hijos=[P('tail', (0, -.9, 4.5), (4, 0, 0), cajas=[BC(0, -.45, -.5, 3, 1, 3.75, F)])] + alas(2.5, -2.3, -3, 9.25, 3.9, A, grueso=.75, punta=.95))
    cabeza = P('head', (0, -2.6, -.25), cajas=[BC(0, -2.9, -2, 3.5, 3.4, 4, con_ojos(R, 'ave', t['ojo'], t['linea'], 1, 1)), BC(0, -1.4, -4.4, 1.4, 1.1, 2.75, K_), BC(0, -1.25, -5.25, 1.1, 1.5, 1.1, K_)], hijos=[P('jaw', (0, -.35, -1.9), cajas=[BC(0, -.05, -2.9, 1.2, .6, 3.1, boca(c['pico_os']))])])
    n = P('neck', (0, 15.75, -3.25), (18, 0, 0), cajas=[BC(0, -3.1, -1.4, 2.9, 4.4, 3, R)], hijos=[cabeza])
    return P('root', hijos=[cuerpo, n] + patas_ave(1.3, 19, .5, (1.75, 1.75, 2), (.8, .8), (2.5, 2.9, .5), M, zanca, c['pata_os'] * .6))
