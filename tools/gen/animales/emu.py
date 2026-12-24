"""Emú: un pajar con patas, cuello azul y cara de no fiarse de nadie."""
from animales.ave import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(pardo='6a5846', cl='8e7a62', os='44372c', punta='2a221c', cuello='7a9cb0', cuello_os='54748a', pelo='2a2422', pico='3a3a40', pico_os='242428', pata='6e665a', pata_os='4c463e', ojo='c8702a', linea='14100e')
TIPOS = [{}, dict(pardo='8e7250', cl='b4966c', os='624c34', punta='4a3826', cuello='8ab4c4', cuello_os='5e8a9c', pelo='4a3624'), dict(pardo='423a36', cl='60564e', os='2a2422', punta='161210', cuello='4a7aa8', cuello_os='305880', pelo='161210', ojo='e08a30'), dict(pardo='e8dcc8', cl='f8f0e2', os='ccbca2', punta='b8a488', cuello='b8dce8', cuello_os='90bccc', pelo='dccdb6', pico='c0a898', pico_os='a08878', pata='d0bca8', pata_os='b09a86', linea='7a6654', ojo='6aa0d0')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def paja(q):          # plumas como pelo, con la raya al medio
        V, L, S = desplegar(q); r = mez(c['pardo'], c['cl'], (_h(q.i, (q.j + 2 * (q.i % 3)) // 5, 0 * q.i, 6) > .55) * .8); r = mez(r, c['os'], (_h(q.i, (q.j + 3 * (q.i % 2)) // 4, 0 * q.i, 9) > .68) * .8); r = mez(r, c['punta'], ((q.cara != 'arriba') & (q.b > .72)) * .5); return mez(r, c['os'], ((q.cara == 'arriba') & (np.abs(q.x) < .3)) * .9)
    gola = lambda q: mez(mez(c['cuello'], c['cuello_os'], (_h(q.i, q.j // 3, 0 * q.i, 4) > .66) * .7), c['pelo'], ((q.cara == 'detras') | (_h(q.i, q.j // 4, 0 * q.i, 7) > .8)) * .85)

    def rostro(q):
        r = mez(c['cuello'], c['cuello_os'], (_h(q.i, q.j // 2, 0 * q.i, 4) > .7) * .5); return mez(r, c['pelo'], ((q.cara == 'arriba') | (q.b < -.55) | (q.cara == 'detras') | ((q.cara == 'frente') & (np.abs(q.x) < .3))) * .9)
    zanca = lambda q: mez(c['pata'], c['pata_os'], (q.j % 3 == 2) * .5)
    M, Mm, N, R, H = capa(paja, .22, dientes=1.6), capa(paja, .12, dientes=1), capa(gola, .05), capa(rostro, .05), capa(lambda q: mez(c['pelo'], c['os'], (q.i % 2 == 0) * .5), .14, dientes=1); K_ = capa(lambda q: mez(c['pico'], c['pico_os'], suave(q.b, 0, 1) * .7), .02, tipo='liso')
    cuerpo = P('body', (0, 6.5, 0), (-2, 0, 0), cajas=[BC(0, -3.4, -6.25, 7, 7, 4.75, M), BC(0, -4, -2.4, 8.5, 8.5, 6.25, M), BC(0, -3, 3.25, 7.25, 7.5, 3.75, M), BC(0, -.5, 5.75, 5.75, 5.5, 2, M)], hijos=[P('tail', (0, -1, 6.5), (0, 0, 0), cajas=[BC(0, -.75, -.5, 4.5, 4.5, 2, M)])] + alas(4, -2.75, -3, 6, 5.5, Mm, .6, .75))
    cabeza = P('head', (0, -5.75, 0), (4, 0, 0), cajas=[BC(0, -3, -2, 3.5, 3.5, 4, con_ojos(R, 'ave', t['ojo'], t['linea'], 1, 1)), BC(0, -1, -4.25, 2.4, 1, 2.6, K_), BC(0, -3.75, -1.5, 2.5, 1, 3.25, H)], hijos=[P('jaw', (0, .05, -1.75), cajas=[BC(0, -.1, -2.3, 2, .7, 2.4, boca(c['pico_os']))])])
    n = P('neck', (0, 4.25, -5.75), (22, 0, 0), cajas=[BC(0, -3.25, -1.75, 3.4, 5, 3.5, M), BC(0, -7, -1.25, 2.4, 4.75, 2.5, capa(gola, .1, dientes=.6))], hijos=[P('neck_up', (0, -6.5, 0), (-24, 0, 0), cajas=[BC(0, -6, -1, 2, 6.5, 2, N)], hijos=[cabeza])])
    return P('root', hijos=[cuerpo, n] + patas_ave(2.3, 11, .75, (3, 4.25, 3.75), (1.4, 1.5), (3, 4.25, .9), Mm, zanca, c['pico_os']))
