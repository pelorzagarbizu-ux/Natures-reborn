"""Picozapato: una estatua gris con un zueco por pico y mirada de mal genio."""
from animales.ave import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(gris='7c8a98', cl='9aa8b4', os='566472', vientre='a8b2ba', remera='4a5662', remera_cl='66727e', pico='d4b088', pico_os='8e6e52', mancha='6a5442', gancho='4a3a30', pata='4a4e52', pata_os='33373a', ojo='f0e08a', linea='2a2e34')
TIPOS = [{}, dict(gris='5a6470', cl='768290', os='3c444e', vientre='8a949c', remera='323a42', pico='b89878', pico_os='76604a'), dict(gris='8e8270', cl='aca08c', os='6a6050', vientre='c0b6a2', remera='564c3e', remera_cl='72664e', pico='dcbc7c', pico_os='a07e44'),
         dict(gris='dcdfe0', cl='f2f4f4', os='b4babe', vientre='f4f4f2', remera='a8b0b6', remera_cl='c4cace', pico='ecc8a0', pico_os='b88e68', mancha='a8866a', gancho='8a6a54', pata='9a8e84', pata_os='78706a', linea='6a6e72')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def plumon(q):
        V, L, S = desplegar(q); r = plumas(q, mez(c['gris'], c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 6) > .62) * .5), c['os'], c['cl'], 3, .6); return mez(r, c['vientre'], ((q.pieza == 'body') & (q.y > .8) & (q.cara != 'arriba')) * .7)

    def ala(q):
        r = plumas(q, mez(c['gris'], c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 7) > .66) * .5), c['os'], c['cl'], 2, .6); n = remeras(q, c['remera'] + 0 * q.X[..., None], c['remera'] * .65, c['remera_cl']); return mez(r, n, ((q.b > .15) | ('tip' in q.pieza)) * 1.0)
    rostro = lambda q: plumas(q, mez(c['gris'], c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 5) > .6) * .5), c['os'], c['cl'], 2, .4)

    def zueco(q):        # el pico: ancho, moteado, con quilla y un gancho en la punta
        r = mez(c['pico'], c['pico_os'], suave(q.b, .1, .9) * .5); r = mez(r, c['mancha'], ((_h(q.i // 2, q.j // 2, 0 * q.i, 13) > .8) | ((q.cara == 'arriba') & (np.abs(q.x) < .5))) * .6)
        r = mez(r, c['linea'], ((q.j == q.h - 1) & (q.cara != 'arriba')) * .5); return mez(r, c['gancho'], ((q.cara == 'frente') & (np.abs(q.x) < .6) & (q.b > -.2)) * .9)
    zanca = lambda q: mez(c['pata'], c['pata_os'], (q.j % 3 == 0) * .5 + (np.abs(q.Y - 15.4) < .7) * .7)
    M, A, N, R, K_ = capa(plumon, .06), capa(ala, .03, tipo='liso'), capa(rostro, .06), capa(rostro, .05), capa(zueco, .03, tipo='liso')
    cuerpo = P('body', (0, 9.75, 0), (-16, 0, 0), cajas=[BC(0, -3, -5, 6, 6.25, 4, M), BC(0, -3.4, -1.5, 7, 7, 5.75, M), BC(0, -2.5, 3.75, 5, 4.75, 2.5, M)], hijos=[P('tail', (0, -.75, 5.75), (-8, 0, 0), cajas=[BC(0, -.6, -.5, 3.75, 1.5, 3.5, M)])] + alas(3.5, -3.1, -3.75, 10, 5.4, A))
    penacho = P('crest', (0, -3.1, 2), (24, 0, 0), cajas=[BC(0, -1.5, -.25, 1.25, 1.75, 1.25, N), BC(0, -1.9, .5, .75, 1, .9, N)])
    cabeza = P('head', (0, -5.5, -.25), (8, 0, 0), cajas=[BC(0, -3.75, -2.5, 5, 4.4, 5, con_ojos(R, 'ave', t['ojo'], t['linea'], 2, 1)), BC(0, -1.9, -6.75, 4.6, 2.4, 4.5, K_), BC(0, -1.6, -8, 3.6, 2.4, 1.5, K_)],
               hijos=[penacho, P('jaw', (0, .4, -2), cajas=[BC(0, -.1, -5.4, 4.25, 1.4, 5.5, boca(c['pico_os']))])])
    n = P('neck', (0, 7.75, -4), (14, 0, 0), cajas=[BC(0, -6, -1.6, 3.4, 7.25, 3.4, N)], hijos=[cabeza])
    return P('root', hijos=[cuerpo, n] + patas_ave(1.9, 12.5, .75, (2.4, 3, 2.75), (1.2, 1.2), (3, 4.4, .75), M, zanca, c['pata_os'] * .6))
