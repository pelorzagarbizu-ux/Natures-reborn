"""Pinguino macaroni: cejas de estrella de rock, pico gordo rojizo y mirada de malas pulgas."""
from animales.ave import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(negro='17181d', negro_cl='30333e', cara='17181d', garganta='17181d', blanco='f6f4ee', sombra='d8dade', penacho='f0a224', penacho_cl='fcd850', pico='9e3f22', pico_cl='cc6038', rosa='e8a2a0', ojo='c8281e', pata='e59a90', linea='08080a')
TIPOS = [{}, dict(cara='f4f2ec', garganta='f4f2ec', penacho='f4c640', penacho_cl='fbe27a'), dict(negro='3a3a42', negro_cl='5a5b64', cara='3a3a42', garganta='3a3a42', penacho='e0c060', penacho_cl='f0dc88', pico='6e4a36', pico_cl='8a6048', rosa='c8a8a0', pata='b89088'),
         dict(negro='6b5646', negro_cl='8c7662', cara='6b5646', garganta='6b5646', blanco='f0e8d8', sombra='dccfba', penacho='f4d46a', penacho_cl='faea9a', pata='e8b0a0', linea='3a2a20')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def traje(q):
        x = np.abs(q.X); espalda = plumas(q, mez(c['negro'], c['negro_cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 6) > .6) * .5), c['negro'] * .8, c['negro_cl'], 2, .4)
        panza = mez(c['blanco'], c['sombra'], (_h(q.i // 2, q.j // 2, 0 * q.i, 6) > .7) * .5); top = 14.9 - .5 * x
        r = mez(espalda, panza, (((q.cara == 'frente') & (x < 2.6)) | (q.cara == 'abajo') | ((q.cara in ('lado_a', 'lado_b')) & (q.Z < -1.6))) * 1.0); return mez(r, c['garganta'], ((q.Y < top) & (q.cara == 'frente') & (x < 2.6)) * 1.0)
    rostro = lambda q: mez(mez(c['negro'], c['negro_cl'], (_h(q.i, q.j, 0 * q.i, 6) > .72) * .5), c['cara'], ((q.y > -2.1) & (q.cara != 'arriba') & (q.cara != 'detras')) * 1.0)
    pico = lambda q: mez(mez(c['pico'], c['pico_cl'], (q.i % 3 == 1) * .7 + (q.cara == 'arriba') * .3), c['rosa'], ((q.b > .75) & (q.cara in ('lado_a', 'lado_b'))) * .9)
    aleta = lambda q: mez(plumas(q, c['negro'] + 0 * q.X[..., None], c['negro'] * .8, c['negro_cl'], 2, .4), c['blanco'], (q.cara == 'detras') * .8)
    oro = lambda q: mez(c['penacho'], c['penacho_cl'], (_h(q.i, q.j // 2, 0 * q.i, 5) > .5) * .9)
    M, R, A, O = capa(traje, .05, tipo='liso'), capa(rostro, .05, tipo='liso'), capa(aleta, .04, tipo='liso'), capa(oro, .1)

    def pen(n, s):
        return P(n, (s * 1.5, -4.1, -2.4), (-10, s * 14, 0), cajas=[BC(s * .3, -.5, -.4, 1.75, .9, 3, O), BC(s * .8, -.35, 2, 1, .75, 3.25, O), BC(s * 1.2, .3, 1.25, .6, .6, 3.25, O)])
    cuerpo = P('body', (0, 18, 0), cajas=[BC(0, -4.25, -2.4, 5, 2.5, 4.75, M), BC(0, -2.25, -2.75, 6, 5, 5.4, M), BC(0, 2.4, -2.5, 5.5, 1.75, 5, M)], hijos=[P('tail', (0, 3.25, 2.25), (-28, 0, 0), cajas=[BC(0, -.4, 0, 2.25, .8, 2, capa(c['negro'], .1))])] + alas(2.8, -3.6, -1.25, 2.75, 6, A, grueso=.65, rot=(4, 0, 8), con_punta=False))
    cabeza = P('head', (0, 14, 0), cajas=[BC(0, -4.5, -2.5, 4.75, 4.75, 4.75, con_ojos(R, 'ave', t['ojo'], t['linea'], 2, 3)), BC(0, -2, -4.5, 1.75, 1.5, 2.25, capa(pico, .03, tipo='liso'))], hijos=[pen('right_crest', -1), pen('left_crest', 1), P('jaw', (0, -.6, -2.25), cajas=[BC(0, -.1, -2, 1.4, .75, 2.25, boca(c['pico']))])])
    return P('root', hijos=[cuerpo, cabeza] + patas_ave(1.5, 21.75, -.1, (2.1, .5, 2.4), (1.6, 1.4), (2.6, 3.1, .85), M, lambda q: c['pata'] + 0 * q.X[..., None], c['linea']))
