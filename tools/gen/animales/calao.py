"""Cálao: un pico encima de otro pico."""
from animales.ave import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(negro='1e1c22', cl='383640', os='100e12', blanco='f6f2e6', crema='f0dca0', gola='f0c860', pico='f2b428', pico2='e8842a', casco='f6cc48', casco_os='c8781e', negro_p='1a1618', pata='6a6a5a', pata_os='4a4a40', ojo='c8301e', linea='0a0808', piel='2a2428', fruta='c83a2c', fruta_h='5a9a3a')
TIPOS = [{}, dict(negro='2e2622', cl='4c403a', os='1a1412', crema='d8c090', gola='e8b070', pico='e0c088', pico2='c89458', casco='d04a28', casco_os='8e2c18', ojo='e08a30'), dict(negro='26303a', cl='40505e', os='161c24', gola='f4ead0', crema='f6f2e6', pico='f0e4c0', pico2='d8c088', casco='ece0b8', casco_os='b8a070', negro_p='2a2a30', ojo='4a90d0', piel='3a7ab8'), dict(negro='e4ded4', cl='fbf8f2', os='c8beb0', crema='fff2cc', gola='fbe4a8', pico='f8d080', pico2='f0a868', casco='fce0a0', casco_os='e0a860', negro_p='c0a48c', pata='d4c0ac', pata_os='b8a08a', piel='ecc0b4', linea='8a6c5c')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0]); dorso = lambda q: plumas(q, mez(c['negro'], c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 6) > .66) * .5), c['os'], c['cl'], 2, .4)

    def pecho(q):
        return mez(dorso(q), c['blanco'], ((q.Z > 2.4) & (q.y > 0) & (q.cara != 'arriba')) * 1.0)
    gola = lambda q: mez(c['crema'], c['gola'], (_h(q.i, q.j // 2, 0 * q.i, 5) > .45) * .8)
    rostro = lambda q: mez(gola(q), c['piel'], ((q.cara == 'frente') | ((q.cara in ('lado_a', 'lado_b')) & (q.c < -.1) & (q.b < .5))) * 1.0)
    ala = lambda q: mez(mez(dorso(q), remeras(q, c['os'] + 0 * q.X[..., None], c['os'] * .7, c['negro']), ((q.b > .25) | ('tip' in q.pieza)) * 1.0), c['blanco'], (((np.abs(q.b - .12) < .12) & ('tip' not in q.pieza)) | (q.c > .84)) * 1.0)
    rabo = lambda q: mez(c['blanco'], c['negro'], ((q.Z > 9) & (q.c > -.35) & (q.c < .45)) * 1.0) if q.d > 5 else mez(c['blanco'], c['crema'], .4) + 0 * q.X[..., None]

    def rabo(q):
        return mez(mez(c['blanco'], c['crema'], (q.i % 3 == 0) * .4), c['negro'], ((q.c > -.1) & (q.c < .5)) * 1.0)
    pico = lambda q: mez(mez(c['pico'], c['pico2'], suave(-q.c, -.2, .9) * .8), c['negro_p'], ((q.c > .8) & (q.cara != 'frente')) * 1.0)
    casco = lambda q: mez(mez(c['casco'], c['casco_os'], suave(-q.c, .2, 1) * .7), c['negro_p'], (((q.cara == 'arriba') & (q.c < -.7)) | (q.c > .86)) * .9)
    zanca = lambda q: mez(c['pata'], c['pata_os'], (q.j % 2 == 1) * .5)
    M, A, G, F = capa(pecho, .06), capa(ala, .03, tipo='liso'), capa(gola, .1, dientes=.6), capa(rabo, .03, tipo='liso'); X, Y = capa(pico, .02, tipo='liso'), capa(casco, .03, tipo='liso')
    cuerpo = P('body', (0, 15.75, 0), (-26, 0, 0), cajas=[BC(0, -2.6, -3.75, 5, 5.25, 3.25, M), BC(0, -2.75, -.75, 5.5, 5.75, 4.75, M), BC(0, -2, 3.5, 4, 4, 2, M)], hijos=[P('tail', (0, -.9, 4.75), (6, 0, 0), cajas=[BC(0, -.45, -.5, 3.4, .9, 9, F)])] + alas(2.75, -2.75, -3.25, 8.75, 5, A, cuerda=.86, grueso=.8, punta=1.15))
    fruta = capa(lambda q: mez(c['fruta'], c['fruta_h'], ((q.cara == 'arriba') & (np.abs(q.a) < .5)) * 1.0), .02, tipo='liso')
    cabeza = P('head', (0, -2.75, -.25), cajas=[BC(0, -3.5, -2.25, 3.9, 4, 4.25, con_ojos(capa(rostro, .05), 'ave', t['ojo'], t['linea'], 1, 2)), BC(0, -2.5, -5.5, 2, 2, 3.75, X), BC(0, -2.1, -8, 1.75, 1.9, 2.75, X), BC(0, -1.4, -9.5, 1.4, 1.6, 1.75, X), BC(0, -4.6, -5.5, 2.4, 2.25, 5.5, Y), BC(0, -4.25, -6.25, 1.9, 1.6, 1, Y)],
               hijos=[P('jaw', (0, -.5, -2), cajas=[BC(0, -.05, -6.75, 1.5, 1, 6.9, boca(c['pico2']))]), P('fruit', (0, -.75, -8.5), cajas=[BC(0, -.75, -.75, 1.5, 1.5, 1.5, fruta)])])
    n = P('neck', (0, 13.5, -2.6), (10, 0, 0), cajas=[BC(0, -3.4, -1.75, 3.6, 5, 3.6, G)], hijos=[cabeza])
    return P('root', hijos=[cuerpo, n] + patas_ave(1.5, 18.5, .5, (2.1, 2.25, 2.4), (1, 1), (2.4, 3, .7), capa(c['blanco'], .12), zanca, c['pata_os'] * .6))
