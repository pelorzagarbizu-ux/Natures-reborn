"""Pájaro carpintero: martillo negro y blanco con la cabeza en llamas."""
from animales.ave import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(negro='1e1e24', cl='3a3a46', os='101014', blanco='f4f0e4', rojo='d8281e', rojo_cl='f2563a', pico='c8bca0', pico_os='8e8468', vientre='1e1e24', pata='6a7078', pata_os='4a5058', ojo='f0d870', linea='101014')
TIPOS = [{}, dict(vientre='f0e6d0', rojo='c8221c', negro='26242a', pico='4a4a52', pico_os='303038', ojo='5a2a1a'), dict(negro='5a8a3e', cl='84b05a', os='3e6428', blanco='d8e0b0', vientre='c8d49a', pico='5a5e58', pico_os='3e423c', ojo='f0f0e0', linea='1c1c1c'), dict(negro='8a4a26', cl='b06a3a', os='5e2e14', blanco='f2ddb4', rojo='f0b428', rojo_cl='fad860', vientre='c88a54', pico='e8d8a0', pico_os='b8a870', linea='2c160a')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])
    dorso = lambda q: plumas(q, mez(c['negro'], c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 6) > .66) * .6), c['os'], c['cl'], 2, .5)

    def pecho(q):
        r = dorso(q); return mez(r, plumas(q, c['vientre'] + 0 * q.X[..., None], c['vientre'] * .8, c['blanco'], 2, .5), ((q.y > .3) & (q.cara != 'arriba')) * 1.0)
    ala = lambda q: mez(dorso(q), mez(c['os'], c['blanco'], ((q.j % 3 == 1) & (_h(q.i // 2, q.j, 0 * q.i, 5) > .35)) * 1.0), ((q.b > .05) | ('tip' in q.pieza)) * 1.0)

    def rostro(q):
        r = dorso(q); lado = q.cara in ('lado_a', 'lado_b'); r = mez(r, c['blanco'], (lado & (np.abs(q.y + .55) < .55)) * 1.0 + ((q.cara == 'frente') & (q.y > -.2)) * .9); r = mez(r, c['rojo'], (lado & (q.y > .1) & (q.y < .8) & (q.c < 0)) * 1.0); return mez(r, mez(c['rojo'], c['rojo_cl'], (q.i % 2) * .5), ((q.cara == 'arriba') | (q.y < -2)) * 1.0)
    X = capa(lambda q: mez(c['rojo'], c['rojo_cl'], (_h(q.i, q.j // 2, 0 * q.i, 4) > .5) * .7), .1, dientes=.6); cuello = lambda q: mez(dorso(q), c['blanco'], ((q.cara in ('lado_a', 'lado_b')) & (np.abs(q.c) < .4)) * 1.0)
    zanca = lambda q: mez(c['pata'], c['pata_os'], (q.j % 2 == 1) * .5); rabo = lambda q: mez(c['os'], c['negro'], (q.i % 2) * .8)
    M, A, R, N, F = capa(pecho, .05), capa(ala, .03, tipo='liso'), capa(rostro, .04), capa(cuello, .05), capa(rabo, .03, tipo='liso'); K_ = capa(lambda q: mez(c['pico'], c['pico_os'], suave(q.b, 0, 1) * .8), .02, tipo='liso')
    cuerpo = P('body', (0, 18.25, 0), (-32, 0, 0), cajas=[BC(0, -1.9, -3, 3.6, 3.75, 2.75, M), BC(0, -2, -.5, 3.9, 3.9, 3.25, M), BC(0, -1.4, 2.5, 2.75, 2.6, 1.5, M)], hijos=[P('tail', (0, -.25, 3.5), (-6, 0, 0), cajas=[BC(0, -.4, -.25, 2, .8, 4.5, F)])] + alas(2, -2, -2.4, 6.25, 3.25, A, cuerda=.82, grueso=.6, punta=1.1))
    cabeza = P('head', (0, 15.5, -1.9), cajas=[BC(0, -3.4, -2, 3, 3.1, 3.5, con_ojos(R, 'ave', t['ojo'], t['linea'], 1, 1)), BC(0, -.75, -1.25, 2.5, 2, 2.5, N), BC(0, -1.75, -5, 1, .9, 3.25, K_)], hijos=[P('jaw', (0, -.9, -1.75), cajas=[BC(0, -.05, -3, .8, .5, 3.1, boca(c['pico_os']))]), P('crest', (0, -3.1, -.5), (22, 0, 0), cajas=[BC(0, -1.6, -1, 1.5, 1.9, 2.75, X), BC(0, -1.5, 1.4, 1.1, 1.4, 1.75, X)])])
    return P('root', hijos=[cuerpo, cabeza] + patas_ave(1, 20.25, .75, (1.4, 1.4, 1.6), (.7, .7), (1.75, 2.4, .5), capa(c['vientre'], .08), zanca, c['linea']))
