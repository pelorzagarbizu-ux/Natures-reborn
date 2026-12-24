"""Urraca: de etiqueta, con brillos de aceite y las manos largas."""
from animales.ave import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(negro='1a1a22', cl='34343e', os='0c0c12', azul='2a5ab0', verde='2a8a70', blanco='f8f8f4', blanco_os='d8dad8', pico='2a2a30', pico_os='16161a', pata='2a2a30', pata_os='16161a', ojo='e8d8b0', linea='000000', oro='f4c838', oro_cl='fff0a0')
TIPOS = [{}, dict(azul='1a8a9a', verde='6a4ab0', negro='1c1a26', blanco='fbf6ea', pico='e8c028', pico_os='b89018'), dict(negro='5a4636', cl='786252', os='3e2e22', azul='8a6a4a', verde='a08050', blanco='f4ead8', blanco_os='d8c8b0', pico='5a4a40', pata='4a3c34', linea='1c120c'), dict(negro='c4c0bc', cl='dcdad8', os='a4a09c', azul='b4c8dc', verde='c0dcd0', blanco='ffffff', pico='d0a89c', pico_os='a88276', pata='d4aea2', pata_os='b08a7e', ojo='c04a5a', linea='8a807a')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])
    negra = lambda q: plumas(q, mez(c['negro'], c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 6) > .7) * .6), c['os'], c['cl'], 2, .5)
    brillo = lambda q: mez(negra(q), c['azul'], ((_h(q.i // 2, q.j // 2, 0 * q.i, 12) > .62) | ((q.cara == 'frente') & (q.b < -.3))) * .55)
    blanca = lambda q: plumas(q, c['blanco'] + 0 * q.X[..., None], c['blanco_os'], c['blanco'], 2, .5)

    def cuerpo_(q):      # panza blanca, hombro blanco, lo demas negro
        return mez(negra(q), blanca(q), ((q.y > .1) & (q.z > -2.4) & (q.z < 2.6) & (q.cara != 'arriba')) * 1.0)

    def ala(q):
        r = mez(negra(q), blanca(q), ((q.b < -.1) & (q.c < .35) & ('tip' not in q.pieza)) * 1.0); n = mez(remeras(q, c['azul'] + 0 * q.X[..., None], c['negro'], c['verde']), c['negro'], (q.c > .7) * .6); return mez(r, n, ((q.b > .1) | ('tip' in q.pieza)) * 1.0)
    rabo = lambda q: mez(mez(c['verde'], c['azul'], suave(q.c, -.6, .6)), c['negro'], ((q.i % 3 == 0) | (q.c > .8)) * .65)
    zanca = lambda q: mez(c['pata'], c['pata_os'], (q.j % 2 == 1) * .6)
    M, N, A, F = capa(cuerpo_, .06), capa(negra, .06), capa(ala, .03, tipo='liso'), capa(rabo, .03, tipo='liso'); K_ = capa(lambda q: mez(c['pico'], c['pico_os'], suave(q.b, 0, 1) * .8), .03, tipo='liso')
    cuerpo = P('body', (0, 17.25, 0), (-16, 0, 0), cajas=[BC(0, -2.1, -3.5, 4, 4.25, 3, M), BC(0, -2.25, -.9, 4.4, 4.5, 3.75, M), BC(0, -1.6, 2.5, 3.1, 3, 1.75, M)], hijos=[P('tail', (0, -.75, 3.75), (0, 0, 0), cajas=[BC(0, -.4, -.5, 2.4, .8, 4.75, F)], hijos=[P('tail_tip', (0, 0, 3.75), (-2, 0, 0), cajas=[BC(0, -.3, -.25, 2, .6, 5.25, F)])])] + alas(2.2, -2.1, -2.6, 6.75, 3.6, A, cuerda=.88, grueso=.7, punta=1.1))
    joya = capa(lambda q: mez(c['oro'], c['oro_cl'], ((q.i + q.j) % 3 == 0) * .9), .02, tipo='liso')
    cabeza = P('head', (0, -1.9, -.2), cajas=[BC(0, -2.75, -1.9, 3.4, 3.25, 3.6, con_ojos(capa(brillo, .06), 'ave', t['ojo'], t['linea'], 1, 1)), BC(0, -1.5, -4, 1.5, 1.25, 2.5, K_), BC(0, -1.25, -4.75, 1, 1.1, 1, K_)], hijos=[P('jaw', (0, -.35, -1.75), cajas=[BC(0, -.05, -2.5, 1.2, .6, 2.6, boca(c['pico_os']))]), P('loot', (0, -.4, -4.6), (0, 0, 20), cajas=[BC(0, -.6, -.6, 1.4, 1.4, .7, joya)])])
    n = P('neck', (0, 15.6, -2.75), (12, 0, 0), cajas=[BC(0, -2.25, -1.4, 2.9, 3.6, 3, N)], hijos=[cabeza])
    return P('root', hijos=[cuerpo, n] + patas_ave(1.2, 19, .4, (1.75, 2, 2), (.8, .8), (1.9, 2.6, .5), N, zanca, c['pata_os'] * .6))
