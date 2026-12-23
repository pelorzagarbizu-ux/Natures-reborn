"""Cuervo: negro con brillos de aceite, barba de plumas y cara de saber más que tú."""
from animales.ave import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(negro='1c1c26', cl='34344a', os='0e0e14', brillo='4a4a8a', brillo2='3a6a7a', pico='2c2c34', pico_os='16161c', pata='26262c', pata_os='141418', ojo='4a3020', linea='000000')
TIPOS = [{}, dict(negro='2a2422', cl='4a403a', os='161210', brillo='6a4a3a', brillo2='5a5a3a'), dict(negro='1c1c24', cl='8a8e96', os='6a6e76', brillo='9aa0a8', brillo2='a8acb4'), dict(negro='e8e6e2', cl='ffffff', os='c4c2c0', brillo='d8d4e8', brillo2='d0e0e4', pico='d8b8a8', pico_os='b08e80', pata='dcb8a8', pata_os='b8907f', ojo='6a90c0', linea='9a8a88')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0]); encapuchado = SEMILLA[0] // 13 == 2

    def pluma(q):
        negra = c['negro'] + 0 * q.X[..., None]
        if encapuchado and q.pieza == 'body':
            negra = c['cl'] + 0 * q.X[..., None]
        r = mez(negra, c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 6) > .7) * .6); r = mez(r, c['brillo'], (_h(q.i // 3, q.j // 2, 0 * q.i, 11) > .8) * .55); r = mez(r, c['brillo2'], (_h(q.i // 3, q.j // 2, 0 * q.i, 15) > .84) * .5); return plumas(q, r, c['os'], c['cl'], 2, .5)

    def ala(q):
        r = mez(pluma(q), c['negro'], .7 if encapuchado else 0); return mez(r, mez(remeras(q, c['negro'] + 0 * q.X[..., None], c['negro'] * .6, c['brillo']), c['brillo2'], ((q.j % 4 == 0) & (q.i % 3 == 0)) * .4), ((q.b > .1) | ('tip' in q.pieza)) * 1.0)
    zanca = lambda q: mez(c['pata'], c['pata_os'], (q.j % 2 == 1) * .6)
    M, A, F = capa(pluma, .06), capa(ala, .03, tipo='liso'), capa(lambda q: mez(c['negro'], c['brillo'], (q.i % 3 == 0) * .5), .03, tipo='liso'); K_ = capa(lambda q: mez(mez(c['pico'], c['pico_os'], suave(q.b, 0, 1) * .8), c['cl'] if not encapuchado else hx('4a4a54'), ((q.cara == 'arriba') & (np.abs(q.x) < .5)) * .6), .03, tipo='liso')
    cuerpo = P('body', (0, 17, 0), (-18, 0, 0), cajas=[BC(0, -2.4, -4, 4.5, 4.75, 3.25, M), BC(0, -2.6, -1.25, 5, 5.1, 4.5, M), BC(0, -1.9, 2.75, 3.75, 3.5, 2, M)], hijos=[P('tail', (0, -.75, 4.25), (2, 0, 0), cajas=[BC(0, -.45, -.5, 3, .95, 3.75, F), BC(0, -.35, 2.75, 3.5, .75, 2.5, F)])] + alas(2.5, -2.4, -3.1, 8.75, 4.25, A, cuerda=.88, grueso=.8, punta=1.05))
    cabeza = P('head', (0, -2.25, -.25), cajas=[BC(0, -3.1, -2.1, 3.75, 3.6, 4.1, con_ojos(M, 'ave', t['ojo'], t['linea'], 1, 1)), BC(0, -1.75, -4.75, 1.75, 1.5, 3, K_), BC(0, -1.5, -6, 1.25, 1.5, 1.5, K_)], hijos=[P('jaw', (0, -.35, -2), cajas=[BC(0, -.05, -3.5, 1.4, .75, 3.7, boca(c['pico_os']))])])
    n = P('neck', (0, 15, -3.1), (14, 0, 0), cajas=[BC(0, -2.75, -1.6, 3.25, 4.25, 3.4, M), BC(0, -.6, -2.1, 2.25, 2.25, 1, capa(pluma, .14, dientes=.8))], hijos=[cabeza])
    return P('root', hijos=[cuerpo, n] + patas_ave(1.4, 18.75, .5, (2, 2.25, 2.25), (.9, .9), (2.1, 3, .6), M, zanca, c['pata_os'] * .6))
