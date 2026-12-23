"""Quetzal: medio metro de pájaro y un metro de cola."""
from animales.ave import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(verde='1f9a5a', cl='4ad88a', os='0f6a40', azul='2ab0b0', pecho='d8262e', pecho_cl='f04c48', negro='16201e', blanco='f6f6f2', pico='f2d038', pico_os='c8a020', pata='6a6a5a', pata_os='4a4a3e', ojo='14100e', linea='0a3a24')
TIPOS = [{}, dict(verde='6a8a6e', cl='94b494', os='4a6650', azul='8aa89a', pecho='b88a80', pecho_cl='d0a498', pico='4a4640', pico_os='302c28'), dict(verde='1f7ac0', cl='54b4f0', os='104e86', azul='6a5ad8', linea='0c2a4a'), dict(verde='e4c03c', cl='fbe67a', os='b08c1c', azul='f0a83c', pecho='e8622c', pecho_cl='f8905a', linea='6a4a0c')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def brillo(q):        # verde metalico que tira a azul
        r = mez(c['verde'], c['azul'], suave(ruido(q.X * .6, q.Y * .6, q.Z * .6, 4), .45, .7) * .6); r = mez(r, c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 6) > .7) * .7); return plumas(q, r, c['os'], c['cl'], 2, .6)

    def cuerpo_(q):
        r = brillo(q); p = mez(c['pecho'], c['pecho_cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 5) > .6) * .6); return mez(r, p, ((q.y > .1) & (q.z > -1.6) & (q.cara != 'arriba')) * 1.0)
    ala = lambda q: mez(brillo(q), remeras(q, c['negro'] + 0 * q.X[..., None], c['negro'] * .6, c['os']), ((q.b > .1) | ('tip' in q.pieza)) * 1.0)
    velo = lambda q: mez(mez(c['verde'], c['cl'], (q.i % 2 == 0) * .6), c['os'], (_h(q.i, q.j // 3, 0 * q.i, 5) > .72) * .7); bajo = lambda q: mez(c['blanco'], c['negro'], (q.cara == 'arriba') * 1.0)
    M, A, R, X, W = capa(cuerpo_, .06), capa(ala, .03, tipo='liso'), capa(brillo, .09, dientes=.7), capa(velo, .03, tipo='liso'), capa(bajo, .03, tipo='liso'); K_ = capa(lambda q: mez(c['pico'], c['pico_os'], (q.b > .3) * .6), .02, tipo='liso'); zanca = lambda q: mez(c['pata'], c['pata_os'], (q.j % 2 == 1) * .5)
    cinta = lambda n, z, l, h, rx: P(n, (0, 0, z), (rx, 0, 0), cajas=[BC(s * .75, -.25 - .1 * (s > 0), -.3, 1.1, .4, l + .3, X) for s in (-1, 1)], hijos=h)
    cola = P('tail', (0, -.75, 3.4), (25, 0, 0), cajas=[BC(0, .1, -.4, 2.75, .7, 5.5, W), BC(0, -.6, -.5, 2.9, .75, 4, R)], hijos=[cinta('tail_mid', 3, 6.5, [cinta('tail_tip', 6.25, 6.5, [cinta('tail_end', 6.25, 5.5, [], 0)], 5)], 13)])
    cuerpo = P('body', (0, 17.25, 0), (-44, 0, 0), cajas=[BC(0, -2.1, -3.25, 3.9, 4.25, 3, M), BC(0, -2.25, -.5, 4.25, 4.4, 3.75, M), BC(0, -1.6, 2.9, 3, 3.1, 1.5, M)], hijos=[cola] + alas(2.15, -2.25, -2.5, 6.75, 4, A, cuerda=.85, grueso=.7, punta=1.15))
    cabeza = P('head', (0, 13.75, -1.5), cajas=[BC(0, -3.25, -2.1, 3.5, 3.6, 3.75, con_ojos(R, 'ave', t['ojo'], t['linea'], 1, 1)), BC(0, .1, -1.6, 3.1, 1.6, 2.9, R), BC(0, -1.4, -3.25, 1.5, 1.25, 1.4, K_)], hijos=[P('crest', (0, -3.1, -.6), (-8, 0, 0), cajas=[BC(0, -1.25, -1.75, 1.75, 1.6, 3.6, capa(brillo, .12, dientes=1)), BC(0, -1.75, -1, .9, 1, 2.4, capa(brillo, .1, dientes=1))]), P('jaw', (0, -.35, -2), cajas=[BC(0, -.05, -1, 1.1, .5, 1.1, boca(c['pico_os']))])])
    return P('root', hijos=[cuerpo, cabeza] + patas_ave(1.1, 19.75, .4, (1.6, 1.75, 1.75), (.75, .75), (1.75, 2.4, .5), capa(c['pecho'], .1), zanca, c['pata_os'] * .6))
