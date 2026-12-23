"""Pavo real: pecho azul electrico, coronita de alfileres y una cola con cien ojos."""
from animales.ave import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(azul='1a4fb0', azul_cl='3a8ae8', azul_os='0f2e72', verde='3a8a4a', bronce='8a7a2a', bronce_cl='c0a844', crema='e8dcc0', pardo='7a5a3a', canela='c07a3a', blanco='f4f4f0', pata='a8a49a', pico='c8c0b0', o_an='d0a838', o_ce='0c1a6a', o_tu='34b8b0', ojo='2a1a10', linea='0a1430')
TIPOS = [{}, dict(azul='3a6a4a', azul_cl='5a9a6a', azul_os='2a4a34', verde='6a5a44', bronce='7a6a52', bronce_cl='9a8a70', crema='d8ccb4', canela='8a6a4a', linea='1a1a14'),
         dict(azul='dcdcd6', azul_cl='fdfdfa', azul_os='b4b4ae', verde='dcd8c8', bronce='ece8d8', bronce_cl='f6f2e6', crema='f8f4ea', pardo='d4d0c4', canela='e6dcc4', blanco='ffffff', pata='d8b8a8', pico='e8c8b0', o_an='e8dcb8', o_ce='b4b4ac', o_tu='d8d8d0', linea='8a7a74'),
         dict(azul='2a7a3a', azul_cl='56ba62', azul_os='18481f', verde='4a8a2a', bronce='a09020', bronce_cl='d8c040', crema='d8cc9c', pardo='5a6a2a', canela='b07828', pata='6a6a60', pico='4a4a46', o_ce='16348a', o_tu='3a8aa8', o_an='d8b030', linea='0c1c0e')]
HEMBRA = {'SEMILLA': [13]}


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pecho(q):
        V, L, S = desplegar(q)
        r = mez(c['azul'], c['azul_cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 6) > .6) * .6); r = plumas(q, r, c['azul_os'], c['azul_cl'], 2, .5)
        r = mez(r, c['verde'], suave(L, -1, 2) * .8 * (q.pieza == 'body')); return mez(r, c['bronce_cl'], ((q.cara == 'arriba') & (q.pieza == 'body') & (L > -1.5) & ((q.i + q.j) % 3 == 0)) * .8)

    def ala(q):
        r = mez(c['crema'], c['pardo'], ((q.j % 2 == 0) ^ (_h(q.i // 2, q.j, 0 * q.i, 3) > .8)) * .85); r = mez(r, c['canela'], ((q.b > .5) | ('tip' in q.pieza)) * .95); return remeras(q, r, c['pardo'], c['crema']) if 'tip' in q.pieza else r

    def rostro(q):
        r = mez(c['azul'], c['azul_cl'], (_h(q.i, q.j, 0 * q.i, 6) > .7) * .5); return mez(r, c['blanco'], ((q.cara in ('lado_a', 'lado_b')) & (q.c < -.1) & (np.abs(q.y + 1.6) < .6)) * 1.0 + ((q.cara == 'frente') & (q.j == 0)) * .85)

    def pluma(q):
        z = q.z; x = np.abs(q.x); r = mez(c['bronce'], c['bronce_cl'], ((q.i + 2 * q.j) % 3 == 0) * .7); r = mez(r, c['verde'], ((q.i + q.j) % 4 == 0) * .6); r = mez(r, c['crema'], (x < .3) * .6)
        for z0, k in ((15.4, 1.0), (9.2, .72)):
            d = np.sqrt((q.x / (1.7 * k)) ** 2 + ((z - z0) / (1.9 * k)) ** 2)
            r = mez(r, c['o_an'], (d < 1) * 1.0); r = mez(r, c['o_tu'], (d < .74) * 1.0); r = mez(r, c['o_ce'], (d < .42) * 1.0)
        return r
    M, A, R, F = capa(pecho, .07), capa(ala, .04, tipo='liso'), capa(rostro, .05), capa(pluma, .02, tipo='liso')
    tren = P('train', (0, -2, 3.25), (-10, 0, 0), hijos=[P('feather_%d' % i, (0, -.5 + .16 * abs(i - 5) + .07 * (i % 2), 0), (0, (i - 5) * 2.2, 0), cajas=[BC(0, -.1, 0, 1.5, .5, 7, F), BC(0, -.1, 6.5, 3.75 - .1 * (i % 2), .5, 11 - .35 * abs(i - 5), F)]) for i in range(11)])
    cuerpo = P('body', (0, 14.5, 0), (-4, 0, 0), cajas=[BC(0, -2.5, -4, 4.75, 4.9, 3.75, M), BC(0, -2.6, -.75, 5, 5.1, 4.75, M)], hijos=[P('tail', (0, -.75, 3.75), (-12, 0, 0), cajas=[BC(0, -.75, -.25, 3.5, 1.75, 4, capa(lambda q: mez(c['canela'], c['pardo'], (q.i % 2 == 0) * .6), .1))]), tren] + alas(2.5, -2.1, -2.75, 6.5, 3.6, A))
    cresta = P('crest', (0, -2.75, .5), (-14, 0, 0), cajas=[b for k in (-2, -1, 0, 1, 2) for b in (BC(k * .8, -2.25 + .15 * abs(k), 0, .5, 2.4, .5, capa(c['azul_os'], .02, tipo='liso')), BC(k * .8, -3 + .15 * abs(k), -.1, .7, 1, .7, capa(c['azul_cl'], .05)))])
    cabeza = P('head', (0, -5, 0), (-2, 0, 0), cajas=[BC(0, -2.75, -1.75, 3.5, 3.1, 3.25, con_ojos(R, 'ave', t['ojo'], t['linea'], 1, 1)), BC(0, -1.1, -3.4, 1.25, 1, 1.75, capa(c['pico'], .03, tipo='liso'))], hijos=[cresta, P('jaw', (0, -.1, -1.5), cajas=[BC(0, -.1, -1.6, 1, .5, 1.75, boca(c['pico'] * .85))])])
    n = P('neck', (0, 13, -3), (8, 0, 0), cajas=[BC(0, -2, -1.4, 2.9, 3.4, 2.9, M), BC(0, -5.5, -1, 2.1, 4, 2.1, M)], hijos=[cabeza])
    zanca = lambda q: mez(c['pata'], c['pata'] * .7, (q.j % 2 == 1) * .4)
    return P('root', hijos=[cuerpo, n] + patas_ave(1.3, 17, .5, (2, 2, 2.25), (.9, .9), (2, 2.75, .6), capa(c['pardo'], .1), zanca))
