"""Secretario: un águila en zancos, con plumas de escribano en la nuca y mallas negras."""
from animales.ave import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(gris='b4bcc4', cl='d2d8dc', os='8c96a0', negro='1e1c20', negro_cl='3a383e', piel='f08a2c', piel_os='c8601a', pico='5a6470', cera='c8ccd0', vientre='e8ebec', pata='e0a08c', pata_os='b87a68', ojo='6a4a20', linea='141216')
TIPOS = [{}, dict(gris='8e969e', cl='aab2ba', os='6a727a', piel='d83e24', piel_os='a82814', vientre='c4cacc'), dict(gris='c4ae90', cl='dccaae', os='9c866a', negro='3a2a1e', negro_cl='5a4632', piel='f2c03a', piel_os='cc9420', vientre='eee2cc'), dict(gris='f0f0ec', cl='ffffff', os='d0d2d0', negro='9a948c', negro_cl='b8b2a8', piel='f0a48a', piel_os='d47e64', vientre='fcfcf8', pico='c8b8a8', linea='8a6a5a')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def plumon(q):
        r = plumas(q, mez(c['gris'], c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 6) > .6) * .5), c['os'], c['cl'], 2, .5); return mez(r, c['vientre'], ((q.pieza == 'body') & (q.y > .6) & (q.cara != 'arriba')) * .8)

    def ala(q):
        r = plumas(q, mez(c['gris'], c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 7) > .66) * .5), c['os'], c['cl'], 2, .5); return mez(r, remeras(q, c['negro'] + 0 * q.X[..., None], c['negro'] * .6, c['negro_cl']), ((q.b > .1) | ('tip' in q.pieza)) * 1.0)
    malla = lambda q: mez(c['negro'], c['negro_cl'], (_h(q.i, q.j // 2, 0 * q.i, 6) > .7) * .7)

    def rostro(q):
        r = mez(c['gris'], c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 5) > .6) * .5); cara = (q.cara == 'frente') | ((q.cara in ('lado_a', 'lado_b')) & (q.c < .15) & (q.b > -.7)); return mez(r, mez(c['piel'], c['piel_os'], (_h(q.i, q.j, 0 * q.i, 3) > .75) * .5), cara * 1.0)
    rabo = lambda q: mez(mez(c['gris'], c['cl'], (q.i % 2) * .4), c['negro'], ((np.abs(q.c - .45) < .16) | (q.c > .82)) * (q.cara in ('arriba', 'abajo', 'lado_a', 'lado_b', 'detras')) * .95)
    zanca = lambda q: mez(c['pata'], c['pata_os'], (q.j % 3 == 0) * .4 + (np.abs(q.Y - 14.6) < .7) * .6)
    M, A, X, R, F, N = capa(plumon, .05), capa(ala, .03, tipo='liso'), capa(malla, .12), capa(rostro, .04), capa(rabo, .03, tipo='liso'), capa(lambda q: mez(c['vientre'], c['gris'], (_h(q.i, q.j // 2, 0 * q.i, 3) > .55) * .5), .05)
    K_ = capa(lambda q: mez(c['cera'], c['pico'], suave(q.z, -3.0, -3.6)), .03, tipo='liso')
    plum = lambda k, x, y, a, l: P('quill_%d' % k, (x, y, 1.5), (a, x * 14, 0), cajas=[BC(0, -.3, -.25, .75, .6, l, X), BC(0, -.45, l - 1.5, 1.25, .9, 1.75, X)])
    cuerpo = P('body', (0, 8.75, 0), (-10, 0, 0), cajas=[BC(0, -2.6, -4.75, 4.9, 5.25, 3.75, M), BC(0, -2.9, -1.5, 5.6, 5.75, 5, M), BC(0, -2.1, 3, 4.25, 4, 2.25, M)], hijos=[P('tail', (0, -.75, 4.75), (-16, 0, 0), cajas=[BC(0, -.5, -.5, 3.25, 1.2, 4, F)], hijos=[P('tail_tip', (0, 0, 3), (4, 0, 0), cajas=[BC(0, -.35, -.25, 1.75, .75, 7.5, F)])])] + alas(2.8, -2.6, -3.5, 9, 4.6, A))
    cabeza = P('head', (0, -3.5, -.1), (4, 0, 0), cajas=[BC(0, -3, -2.1, 3.6, 3.4, 4, con_ojos(R, 'ave', t['ojo'], t['linea'], 1, 1)), BC(0, -1.5, -3.75, 1.5, 1.4, 2, K_), BC(0, -1.2, -4.5, 1, 1.6, 1.1, capa(c['pico'], .03, tipo='liso'))],
               hijos=[P('jaw', (0, -.05, -2), cajas=[BC(0, -.05, -1.6, 1.2, .5, 1.75, boca(c['pico']))])] + [plum(0, -.9, -2.6, 30, 4.5), plum(1, .9, -2.6, 30, 4.5), plum(2, 0, -2.9, 46, 5), plum(3, -.6, -1.4, 4, 4.75), plum(4, .6, -1.4, 4, 4.75)])
    n = P('neck', (0, 6.9, -3.6), (16, 0, 0), cajas=[BC(0, -4.25, -1.2, 2.6, 5.5, 2.6, N)], hijos=[cabeza])
    return P('root', hijos=[cuerpo, n] + patas_ave(1.5, 10.75, .5, (2.5, 5, 2.75), (1.1, 1.1), (2.25, 3, .75), X, zanca, c['linea']))
