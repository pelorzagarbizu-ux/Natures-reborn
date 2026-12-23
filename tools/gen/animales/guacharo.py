"""Guacharo: ave de cueva, parda y moteada, con bigotes y pico de gancho."""
from animales.ave import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(pardo='9a6640', cl='ba8456', os='5e3c2c', vientre='c49a6a', mota='f6ecd8', cola='8a5838', cola_os='4a2e22', ala='7e5236', ala_os='4a2e20', pico='dcc8a0', pico_os='94805e', cerda='2e1e16', pata='c4a298', pata_os='94746c', ojo='c8502c', linea='1a0c08')
TIPOS = [{}, dict(pardo='684432', cl='885a42', os='3a241c', vientre='866044', cola='5a3a2c', cola_os='2e1c14', ala='523426', ala_os='2c1a12'),
         dict(pardo='857466', cl='a69484', os='52463c', vientre='b4a694', cola='74665a', cola_os='443a32', ala='6c5e52', ala_os='3e342c'),
         dict(pardo='b8885a', cl='dcae78', os='7a5638', vientre='e0c298', mota='ffffff', cola='a87a50', cola_os='6e4a30', ala='9a7048', ala_os='644428')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pluma(q):
        r = plumas(q, mez(c['pardo'], c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 6) > .6) * .6), c['os'], c['cl'], 3, .6); r = mez(r, c['vientre'], ((q.cara in ('abajo', 'frente')) | ((q.cara in ('lado_a', 'lado_b')) & (q.b > .4))) * .75)
        m = (_h(q.i // 3, q.j // 3, 0 * q.i, 9) > .74) & (q.i % 3 == 1); r = mez(r, c['mota'], (m & (q.j % 3 == 1)) * 1.0); return mez(r, c['os'], (m & (q.j % 3 == 2)) * .7)

    def ala(q):
        n = remeras(q, mez(c['ala'], c['ala_os'], (q.i // 2 % 4 == 0) * .7), c['ala_os'], c['cl']); r = mez(pluma(q), n, ((q.b > .1) | ('tip' in q.pieza)) * 1.0); return mez(r, c['mota'], ((np.abs(q.b - .05) < .12) & (q.i % 4 == 1) & ('tip' not in q.pieza)) * 1.0)
    rabo = lambda q: mez(mez(c['cola'], c['cola_os'], (q.j // 2 % 3 == 0) * .8), c['mota'], ((q.i == 0) | (q.i == q.w - 1)) * (q.j % 4 == 1) * .9)
    pico = lambda q: mez(c['pico'], c['pico_os'], (q.cara == 'arriba') * .4 + (q.j == q.h - 1) * .4)
    bigote = lambda q: (np.broadcast_to(c['cerda'], q.X.shape + (3,)).astype(float), ((q.i % 2 == 0) & (q.cara in ('frente', 'detras'))).astype(float))
    zanca = lambda q: mez(c['pata'], c['pata_os'], (q.j % 2 == 1) * .5)
    M, A, X = capa(pluma, .06), capa(ala, .03, tipo='liso'), capa(pico, .02, tipo='liso')
    cuerpo = P('body', (0, 18, 0), (-34, 0, 0), cajas=[BC(0, -2.4, -3.75, 4.75, 5, 3.25, M), BC(0, -2.6, -1, 5.25, 5.25, 4.5, M), BC(0, -1.9, 3, 4, 3.75, 2, M)], hijos=[P('tail', (0, -.9, 4.5), (18, 0, 0), cajas=[BC(0, -.5, -.5, 3.5, 1, 7, capa(rabo, .03, tipo='liso'))])] + alas(2.7, -2.6, -3, 9.25, 4.5, A, cuerda=.82, grueso=.8, punta=1.25))
    cabeza = P('head', (0, 14.9, -2.1), cajas=[BC(0, -3.75, -2.5, 4.5, 4.25, 4.5, con_ojos(M, 'ave', t['ojo'], t['linea'], 1, 2)), BC(0, -2, -4.25, 2, 1.6, 2, X), BC(0, -1.6, -5, 1.25, 2, 1, X), BC(0, -1.4, -3.4, 4.25, 1.75, .5, bigote), BC(0, .1, -2, 4, 1.4, 3.5, M)], hijos=[P('jaw', (0, -.4, -2.2), cajas=[BC(0, 0, -1.75, 1.6, .6, 2, boca(c['pico_os']))])])
    return P('root', hijos=[cuerpo, cabeza] + patas_ave(1.3, 20.4, .6, (1.75, 1.4, 2), (.9, .9), (2, 2.5, .6), M, zanca, c['cerda']))
