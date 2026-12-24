"""Kakapo: loro con forma de cojín. No vuela, pero le pone empeño."""
from animales.ave import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(verde='7a9a3a', cl='a8c454', os='4a6424', negro='2e3a1c', panza='c8cc6a', cara='c4a868', cara_os='98804a', pico='b8b4a4', pico_os='8a8678', cera='c8b0a0', pata='8a8c90', pata_os='64666c', ojo='1a120e', linea='1c2410')
TIPOS = [{}, dict(verde='9a9438', cl='c8c058', os='645e22', negro='3e3816', panza='dcd070', cara='d8b468', cara_os='a8864a'), dict(verde='4a8a5a', cl='70b47c', os='2c5a3a', negro='1c3424', panza='9cc88c', cara='b0a878', cara_os='847e54'), dict(verde='f0e47a', cl='fcf6b0', os='ccbc50', negro='c0a84a', panza='fdf8cc', cara='fbeec4', cara_os='e0c88c', pico='ecd8c8', pico_os='c8ac9c', pata='e0c0b4', pata_os='c09c90', linea='8a7a40', ojo='a03a4a')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def musgo(q):        # jaspeado de musgo
        r = mez(c['verde'], c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 6) > .5) * .7); r = mez(r, c['negro'], ((_h(q.i // 2, q.j, 0 * q.i, 9) > .7) & (q.j % 2 == 0)) * .8); return plumas(q, r, c['os'], c['cl'], 2, .5)
    pecho = lambda q: mez(musgo(q), mez(c['panza'], c['verde'], (_h(q.i // 2, q.j, 0 * q.i, 4) > .66) * .7), ((q.y > .4) & (q.cara != 'arriba')) * .9)

    def rostro(q):       # disco de bigotes, casi de lechuza
        x = np.abs(q.x); r = musgo(q); d = (q.cara == 'frente') | ((q.cara in ('lado_a', 'lado_b')) & (q.c < -.35)); r = mez(r, mez(c['cara'], c['cara_os'], ((q.i + q.j // 2) % 3 == 0) * .7), (d & (q.b > -.6)) * 1.0); return r
    ala = lambda q: mez(musgo(q), remeras(q, mez(c['verde'], c['os'], .4) + 0 * q.X[..., None], c['negro'], c['cl']), ((q.b > .3) | ('tip' in q.pieza)) * .9)
    zanca = lambda q: mez(c['pata'], c['pata_os'], (q.j % 2 == 1) * .5)
    M, A, R, F = capa(pecho, .12, dientes=.6), capa(ala, .05, dientes=.5), capa(rostro, .08), capa(lambda q: mez(musgo(q), c['negro'], (q.j % 4 == 0) * .4), .05); K_ = capa(lambda q: mez(c['cera'], mez(c['pico'], c['pico_os'], suave(q.b, 0, 1) * .6), (q.b > -.6) * 1.0), .03, tipo='liso'); B_ = capa(lambda q: mez(c['cara'], c['cara_os'], (q.i % 2 == 0) * .6), .1, dientes=1)
    cuerpo = P('body', (0, 16, 0), (-26, 0, 0), cajas=[BC(0, -3, -4.5, 6, 6.5, 4, M), BC(0, -3.4, -1, 7, 7.5, 5, M), BC(0, -2.4, 3.5, 5, 5, 2.25, M)], hijos=[P('tail', (0, -.75, 5), (4, 0, 0), cajas=[BC(0, -.75, -.5, 4, 1.4, 4.75, F)])] + alas(3.4, -3, -3.4, 8, 5, A, cuerda=.84, grueso=.9, punta=.9))
    cabeza = P('head', (0, 12.75, -2.75), cajas=[BC(0, -4, -2.75, 5.25, 4.75, 5, con_ojos(R, 'ave', t['ojo'], t['linea'], 2, 2)), BC(0, .25, -2.25, 4.75, 2, 4, M), BC(0, -2.1, -4, 1.9, 1.75, 1.75, K_), BC(0, -1.1, -4.5, 1.4, 1.75, 1, K_), BC(-1.75, -1.4, -3.25, 1.75, 2.25, 1, B_), BC(1.75, -1.4, -3.25, 1.75, 2.25, 1, B_)], hijos=[P('lids', (0, -2, -2.35), cajas=[BC(sg * 1.75, -.9, 0, 1.9, 1.75, .45, capa(lambda q: mez(c['cara'], c['linea'], (q.j == q.h - 1) * .9), .02)) for sg in (-1, 1)]), P('jaw', (0, -.4, -2.6), cajas=[BC(0, -.1, -1.1, 1.4, .8, 1.2, boca(c['pico_os']))])])
    return P('root', hijos=[cuerpo, cabeza] + patas_ave(1.9, 19.25, .6, (2.5, 2, 2.75), (1.25, 1.25), (2.75, 3.5, .8), M, zanca, c['pata_os'] * .6))
