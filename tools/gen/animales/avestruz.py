"""Avestruz: faldon de plumas, cuello de periscopio, pestañas largas y muslos de corredor."""
from animales.ave import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(negro='221f20', negro_cl='3a3536', negro_os='121011', blanco='f4f1ea', blanco_os='cfc8ba', piel='dcaca2', piel_os='b88a80', piel_cl='ecc8be', cuello='c2b0aa', pico='d8b890', una='3a3028', ojo='4a2e1a', linea='1c1210')
TIPOS = [{}, dict(negro='7e6c5a', negro_cl='978470', negro_os='5c4e40', blanco='c4b7a4', blanco_os='a08f7c', piel='b8a898', piel_os='96867a', piel_cl='ccbcac', cuello='b0a294'),
         dict(cuello='9aaebe', piel='a4b6c6', piel_os='7e92a6', piel_cl='bccad6'), dict(cuello='e0786a', piel='e4806e', piel_os='bc5848', piel_cl='f0a090')]
HEMBRA = {'SEMILLA': [13]}


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def plumon(q):
        V, L, S = desplegar(q)
        r = mez(c['negro'], c['negro_cl'], (_h(q.i, (q.j + 2 * (q.i % 3)) // 4, 0 * q.i, 6) > .62) * .8); return mez(r, c['negro_os'], (_h(q.i, (q.j + 3 * (q.i % 2)) // 5, 0 * q.i, 9) > .72) * .7)

    def blanca(q):
        r = mez(c['blanco'], c['blanco_os'], (_h(q.i // 1, q.j // 4, 0 * q.i, 6) > .66) * .8); return r

    def ala(q):
        r = plumon(q); return mez(r, blanca(q), ((q.b > .1 + .25 * (_h(q.i // 2, 0 * q.i, 0 * q.i, 3) - .5)) | ('tip' in q.pieza)) * 1.0)

    def cuello(q):
        r = mez(c['cuello'], c['piel_os'], (_h(q.i, q.j // 2, 0 * q.i, 4) > .78) * .5); r = mez(r, c['piel_cl'], (q.i % 3 == 0) * .25)
        return r
    pierna = lambda q: mez(mez(c['piel'], c['piel_cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 4) > .7) * .5), c['piel_os'], (q.j % 4 == 3) * .3)
    zanca = lambda q: mez(c['piel'], c['piel_os'], (q.j % 3 == 2) * .5)
    M, A, N, K_ = capa(plumon, .16, dientes=1.2), capa(ala, .12, dientes=.8), capa(cuello, .05, tipo='cuero'), capa(blanca, .14, dientes=1)
    cuerpo = P('body', (0, 6.5, 0), (-3, 0, 0), cajas=[BC(0, -3.5, -6.5, 7.5, 7.5, 5, M), BC(0, -4.25, -2.5, 9.25, 9, 6.5, M), BC(0, -3.5, 3.25, 7.75, 7, 3.5, M)], hijos=[
        P('tail', (0, -1.5, 6), (22, 0, 0), cajas=[BC(0, -1.5, -.5, 5, 4, 3, K_), BC(0, -.75, 1.75, 6, 3, 2.25, K_)])] + alas(4.6, -3.6, -4, 9.5, 6, A, .9, 1))
    ceja = capa(c['negro_os'], .05)
    cabeza = P('head', (0, -6.5, 0), (4, 0, 0), cajas=[BC(0, -3, -2, 4, 3.5, 4, con_ojos(N, 'ave', t['ojo'], t['linea'], 1, 1)), BC(0, -.9, -4.25, 3, 1.1, 2.5, capa(lambda q: mez(c['pico'], c['una'], ((q.cara == 'arriba') & (np.abs(np.abs(q.x) - .5) < .3) & (q.c > .2)) * .8), .03, tipo='liso')), BC(0, -3.6, -1.25, 2.5, .75, 3, capa(lambda q: mez(c['negro'], c['negro_cl'], (q.i % 2 == 0) * .7), .15))],
               hijos=[P('jaw', (0, .2, -1.75), cajas=[BC(0, -.1, -2.3, 2.6, .75, 2.4, boca(c['pico'] * .85))])])
    n = P('neck', (0, 4, -6), (20, 0, 0), cajas=[BC(0, -2.5, -1.75, 3.25, 4, 3.25, M), BC(0, -7.75, -1.1, 2.1, 6, 2.2, N)], hijos=[P('neck_up', (0, -7.25, 0), (-22, 0, 0), cajas=[BC(0, -6.75, -.95, 1.9, 7.25, 1.9, N)], hijos=[cabeza])])
    return P('root', hijos=[cuerpo, n] + patas_ave(2.4, 10.5, .75, (3.25, 5, 3.75), (1.5, 1.6), (2.4, 4, 1), capa(pierna, .05, tipo='cuero'), zanca, c['una']))
