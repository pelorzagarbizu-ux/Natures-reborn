"""Garza real: gris, elegante y con una paciencia infinita."""
from animales.ave import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(gris='8a98a8', cl='aab8c4', os='647282', claro='e4e8ea', negro='22242c', blanco='f8f8f6', remera='363c4a', remera_cl='525a6a', pico='e8a838', pico_os='c07c24', pata='8a7a54', pata_os='665a3c', ojo='f0d040', linea='1a1c22')
TIPOS = [{}, dict(gris='6a5a6a', cl='8a7888', os='4a3c4a', claro='d8a878', blanco='e8b888', negro='2a1c22', remera='3a2c3a', remera_cl='564456', pico='d89838', pata='a07040', pata_os='7a5430'), dict(gris='5a6a7e', cl='78889c', os='3e4a5c', claro='c8d0d8', negro='14161e', remera='20242e', remera_cl='3c4250', pico='d8c060', pico_os='a89040', pata='4a4a44', pata_os='30302c'), dict(gris='f0f2f2', cl='ffffff', os='d0d6d8', claro='ffffff', negro='d8dcde', blanco='ffffff', remera='dce2e4', remera_cl='f4f6f6', pico='f4c848', pico_os='d09c2c', pata='3a3a3a', pata_os='222222', linea='7a8084')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0]); plumon = lambda q: plumas(q, mez(c['gris'], c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 6) > .62) * .5), c['os'], c['cl'], 2, .5)

    def pecho(q):        # panza clara con una lista negra a cada lado
        r = mez(plumon(q), c['claro'], ((q.y > .8) & (q.cara != 'arriba')) * .9); return mez(r, c['negro'], ((np.abs(q.y - 1.1) < .4) & (q.cara in ('lado_a', 'lado_b'))) * .8)
    ala = lambda q: mez(mez(plumon(q), c['negro'], ((q.c < -.7) & ('tip' not in q.pieza)) * .9), remeras(q, c['remera'] + 0 * q.X[..., None], c['remera'] * .65, c['remera_cl']), ((q.b > .2) | ('tip' in q.pieza)) * 1.0)
    gola = lambda q: mez(mez(c['blanco'], c['claro'], (q.i % 2 == 0) * .5), c['negro'], ((q.cara == 'frente') & (np.abs(np.abs(q.x) - .5) < .3) & (_h(q.i, q.j // 2, 0 * q.i, 3) > .4)) * .9)
    rostro = lambda q: mez(c['blanco'], c['negro'], (((q.cara in ('lado_a', 'lado_b', 'detras')) & (q.b < -.35)) | ((q.cara == 'arriba') & (np.abs(q.x) > .8))) * 1.0)
    K_ = capa(lambda q: mez(c['pico'], c['pico_os'], ((q.cara == 'arriba') | (q.b < -.3)) * .6), .02, tipo='liso'); zanca = lambda q: mez(c['pata'], c['pata_os'], (q.j % 3 == 0) * .4 + (np.abs(q.Y - 15.2) < .7) * .7)
    M, A, N, R, H = capa(pecho, .06), capa(ala, .03, tipo='liso'), capa(gola, .05), capa(rostro, .05), capa(c['negro'], .02, tipo='liso'); L = capa(lambda q: mez(c['claro'], c['gris'], (q.i % 2 == 0) * .7), .06, dientes=1.2)
    cuerpo = P('body', (0, 9.5, 0), (-12, 0, 0), cajas=[BC(0, -2.5, -4.75, 4.75, 5, 3.75, M), BC(0, -2.75, -1.4, 5.25, 5.5, 5.4, M), BC(0, -2, 3.5, 4, 3.75, 2.25, M), BC(0, 1.6, -5, 3, 2.75, 1.25, L)], hijos=[P('tail', (0, -.6, 5.25), (-6, 0, 0), cajas=[BC(0, -.5, -.5, 3.25, 1.25, 3.25, M)])] + alas(2.6, -2.6, -3.5, 9.25, 4.75, A, punta=1.1))
    penacho = P('crest', (0, -2.1, 1.4), (-14, 0, 0), cajas=[BC(-.4, -.2, -.2, .4, .35, 5, H), BC(.4, .1, -.2, .4, .35, 4, H)])
    cabeza = P('head', (0, -6.25, 0), (6, 0, 0), cajas=[BC(0, -2.4, -2, 2.6, 2.5, 3.75, con_ojos(R, 'ave', t['ojo'], t['linea'], 1, 1)), BC(0, -1.25, -5.5, 1.25, 1.1, 3.75, K_), BC(0, -1.1, -8, .9, .9, 2.75, K_)], hijos=[penacho, P('jaw', (0, -.25, -1.75), cajas=[BC(0, -.05, -5.75, .9, .5, 5.9, boca(c['pico_os']))])])
    n = P('neck', (0, 7.5, -4), (30, 0, 0), cajas=[BC(0, -5.5, -1.1, 2.1, 6.75, 2.2, N)], hijos=[P('neck_up', (0, -5.1, 0), (-42, 0, 0), cajas=[BC(0, -6.25, -.95, 1.75, 6.9, 1.9, N)], hijos=[cabeza])])
    return P('root', hijos=[cuerpo, n] + patas_ave(1.4, 12, .5, (1.9, 2.75, 2.2), (.9, .9), (2.6, 3.75, .55), M, zanca, c['linea']))
