"""Cigueña: camisa blanca, frac negro, medias rojas y pico de castañuela."""
from animales.ave import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(blanco='f8f6f2', cl='ffffff', os='d6d8da', negro='1c1819', negro_cl='3a3438', ala='f4f2ee', cuello='f8f6f2', vientre='f8f6f2', cabeza='fcfaf6', pico='dc3e2c', pico_os='a82a1a', pata='dc4e3e', pata_os='a83426', ojo='3a1a10', linea='1a1414')
TIPOS = [{}, dict(blanco='282830', cl='4a5a66', os='16161c', ala='282830', cuello='30323c', vientre='f4f2ee', cabeza='30323c', negro='121218', negro_cl='34404a', pico='c8302a', pico_os='941e1a', pata='c8302a', pata_os='941e1a', linea='c8302a'),
         dict(blanco='f8eeea', cl='fffaf8', os='e4c8c4', ala='f4e2de', cuello='f8eeea', vientre='f8eeea', cabeza='d4402c', pico='ecc444', pico_os='c89a28', pata='d8706a', pata_os='b04c48', linea='6a1c14'), dict(pico='241f20', pico_os='100c0c', linea='d83a2a')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def plumon(q):
        V, L, S = desplegar(q)
        r = plumas(q, mez(c['blanco'], c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 6) > .6) * .6), c['os'], c['cl'], 2, .45); return mez(r, c['vientre'], (V > 11.5) * .9 * (q.pieza == 'body'))

    def ala(q):
        r = plumas(q, c['ala'] + 0 * q.X[..., None], c['os'], c['cl'], 2, .5); n = remeras(q, c['negro'] + 0 * q.X[..., None], c['negro'] * .6, c['negro_cl']); return mez(r, n, ((q.b > .15) | ('tip' in q.pieza) | (q.c > .75)) * 1.0)
    cuello = lambda q: mez(c['cuello'], c['os'], ((q.j % 3 == 2) & (_h(q.i, q.j, 0 * q.i, 3) > .5)) * .4)
    pico = lambda q: mez(mez(c['pico'], c['pico_os'], suave(q.z, -3, -8) * .5), c['pico_os'], ((q.cara in ('lado_a', 'lado_b')) & (q.j == q.h - 1)) * .6)
    zanca = lambda q: mez(c['pata'], c['pata_os'], (np.abs(q.Y - 15.6) < .8) * .8 + (q.j % 3 == 0) * .25)
    M, A, N, K_ = capa(plumon, .05), capa(ala, .03, tipo='liso'), capa(cuello, .05), capa(pico, .03, tipo='liso'); R = capa(lambda q: c['cabeza'] + 0 * q.X[..., None], .04)
    cuerpo = P('body', (0, 10, 0), (-10, 0, 0), cajas=[BC(0, -2.5, -4.25, 4.75, 5, 3.5, M), BC(0, -2.75, -1.25, 5.25, 5.4, 5, M), BC(0, -2, 3.25, 3.75, 3.5, 2, M)], hijos=[P('tail', (0, -.75, 5), (-14, 0, 0), cajas=[BC(0, -.5, -.5, 3, 1.4, 3, M)])] + alas(2.6, -2.5, -3.25, 8.5, 4.1, A))
    cabeza = P('head', (0, -3.75, 0), (6, 0, 0), cajas=[BC(0, -2.75, -2, 3.5, 3.1, 3.75, con_ojos(R, 'ave', t['ojo'], t['linea'], 1, 0)), BC(0, -1.1, -4.5, 1.6, 1.1, 2.75, K_), BC(0, -.95, -8.75, 1.1, .8, 4.5, K_)], hijos=[P('jaw', (0, 0, -1.75), cajas=[BC(0, -.05, -2.75, 1.4, .6, 2.9, boca(c['pico_os'])), BC(0, -.1, -6.75, .9, .5, 4.1, boca(c['pico_os']))])])
    n = P('neck', (0, 8.25, -3.75), (22, 0, 0), cajas=[BC(0, -3.75, -1.25, 2.6, 4.75, 2.6, N)], hijos=[P('neck_up', (0, -3.4, 0), (-28, 0, 0), cajas=[BC(0, -4, -1, 2.1, 4.75, 2.1, N)], hijos=[cabeza])])
    return P('root', hijos=[cuerpo, n] + patas_ave(1.4, 12.25, .5, (1.9, 2.5, 2.1), (1, 1), (2.4, 3, .6), M, zanca))
