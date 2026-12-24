"""Ave del paraíso: un pájaro que guarda un incendio bajo las alas."""
from animales.ave import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(pardo='6e3a26', cl='90563a', os='4a2418', capa='f2c83a', capa_cl='fbe682', gorja='1f8a4a', gorja_cl='5ad880', negro='1c1614', velo='e8622a', velo_cl='fba45a', velo_p='fbe0b8', pico='8ab0c8', pico_os='5a8098', pata='7a5a50', pata_os='5a4038', ojo='f0d84a', linea='1a0e0a')
TIPOS = [{}, dict(pardo='5a3428', velo='d8302a', velo_cl='f0685a', velo_p='f8c0a8', capa='e8b428'), dict(pardo='1e2a4a', cl='34487a', os='121a32', capa='2a3a6a', capa_cl='4a62a8', gorja='1a1e2c', gorja_cl='3ab0d8', velo='2a7ad8', velo_cl='6ab8f4', velo_p='c0e4fb', pico='e8eef2', pico_os='b0bcc4', ojo='f4f8fa'), dict(pardo='e8d4c0', cl='f8eadc', os='ccb49c', capa='fbf0c0', capa_cl='fffbe4', gorja='b8dcb8', gorja_cl='e0f8dc', negro='a08c80', velo='f4c8d0', velo_cl='fbe4e8', velo_p='ffffff', pata='d0b0a0', pata_os='b09080', linea='8a7060')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])
    dorso = lambda q: plumas(q, mez(c['pardo'], c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 6) > .62) * .6), c['os'], c['cl'], 2, .5)

    def rostro(q):
        r = mez(c['capa'], c['capa_cl'], (_h(q.i, q.j // 2, 0 * q.i, 6) > .6) * .7); b = ((q.b > .05) & (q.cara != 'arriba') & (q.cara != 'detras')) & ((q.cara == 'frente') | (q.c < .3)); r = mez(r, mez(c['gorja'], c['gorja_cl'], ((q.i + q.j) % 2 == 0) * .7), b * 1.0); return mez(r, c['negro'], ((q.cara == 'frente') & (np.abs(q.b + .15) < .3)) * 1.0)
    ala = lambda q: mez(dorso(q), remeras(q, c['os'] + 0 * q.X[..., None], c['os'] * .7, c['cl']), ((q.b > .15) | ('tip' in q.pieza)) * 1.0)

    def velo(q):         # hebras finisimas que se deshacen hacia la punta
        r = mez(c['velo'], c['velo_cl'], suave(q.c, -.7, .4)); r = mez(r, c['velo_p'], suave(q.c, .3, 1)); r = mez(r, c['velo'], ((q.i % 2 == 0) & (_h(q.i, q.j // 4, 0 * q.i, 5) > .4)) * .45); a = (q.c < .1) | ((_h(q.i, 0 * q.i, 0 * q.i, 7) > q.c * .9 - .1) & ((q.i % 2 == 0) | (q.c < .55))); return r, a * 1.0
    zanca = lambda q: mez(c['pata'], c['pata_os'], (q.j % 2 == 1) * .5)
    M, A, R = capa(dorso, .06), capa(ala, .03, tipo='liso'), capa(rostro, .06); K_ = capa(lambda q: mez(c['pico'], c['pico_os'], (q.b > .3) * .6), .02, tipo='liso'); H = capa(c['negro'], .01, tipo='liso')
    tren = P('train', (0, -.6, 1.5), (6, 0, 0), hijos=[P('plume_%d' % i, ((i - 3) * .55, .25 * abs(i - 3), 0), (-3 * abs(i - 3), (i - 3) * 5, (i - 3) * 24), cajas=[BC(0, -.06, 0, 4, .12, 12 - .7 * abs(i - 3), velo)]) for i in range(7)])
    cola = P('tail', (0, -.4, 3.25), (4, 0, 0), cajas=[BC(0, -.3, -.4, 2.5, .75, 4.25, capa(lambda q: remeras(q, dorso(q), c['os'], c['cl']), .03, tipo='liso')), BC(-.5, 0, 3, .25, .25, 10, H), BC(.5, 0, 3, .25, .25, 10, H)])
    cuerpo = P('body', (0, 17.5, 0), (-24, 0, 0), cajas=[BC(0, -2, -3.1, 3.75, 4, 2.9, M), BC(0, -2.1, -.5, 4, 4.25, 3.5, M), BC(0, -1.5, 2.75, 2.9, 2.9, 1.5, M)], hijos=[tren, cola] + alas(2.1, -2.1, -2.4, 6.25, 3.75, A, cuerda=.86, grueso=.7, punta=1.1))
    cabeza = P('head', (0, 14.6, -1.75), cajas=[BC(0, -3.1, -2, 3.4, 3.5, 3.6, con_ojos(R, 'ave', t['ojo'], t['linea'], 1, 1)), BC(0, .1, -1.5, 3, 1.5, 2.8, R), BC(0, -1.5, -4.25, 1.25, 1.1, 2.5, K_)], hijos=[P('jaw', (0, -.45, -1.9), cajas=[BC(0, -.05, -2.1, 1, .5, 2.2, boca(c['pico_os']))])])
    return P('root', hijos=[cuerpo, cabeza] + patas_ave(1.1, 19.5, .4, (1.6, 1.75, 1.75), (.75, .75), (1.9, 2.5, .5), M, zanca, c['pata_os'] * .6))
