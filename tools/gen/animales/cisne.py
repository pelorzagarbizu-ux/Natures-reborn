"""Cisne: cojin de plumas, cuello de signo de interrogacion y antifaz negro."""
from animales.ave import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(pluma='fbfaf6', cl='ffffff', os='d2d8de', cuello='fbfaf6', cabeza='fbfaf6', ala_t='f4f4f0', pico='ec7e2e', pico_t='141414', tub='141414', masc='141414', pata='201e1e', ojo='3a2418', linea='141414')
TIPOS = [{}, dict(pluma='28282f', cl='46464f', os='16161b', cuello='28282f', cabeza='28282f', ala_t='f4f4f0', pico='dc3e2e', pico_t='f8f6f2', tub='dc3e2e', masc='28282f', pata='3a3a3e', ojo='d84a2a', linea='0c0c0e'),
         dict(pico='f0c830', tub='f0c830', masc='f0c830', pata='24222a', linea='2a2418'), dict(cuello='1c1c22', cabeza='1c1c22', pico='a8b4bc', pico_t='a8b4bc', tub='d42e2c', masc='1c1c22', pata='e89a9a', linea='060608')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0]); v = SEMILLA[0] // 13

    def plumon(q):
        r = mez(c['pluma'], c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 6) > .6) * .6); return plumas(q, r, c['os'], c['cl'], 2, .5)

    def ala(q):
        r = plumas(q, c['pluma'] + 0 * q.X[..., None], c['os'], c['cl'], 3, .6) if 'tip' not in q.pieza else c['ala_t'] + 0 * q.X[..., None]; return mez(r, remeras(q, c['pluma'] + 0 * q.X[..., None], c['os'], c['cl']), ((q.b > .2) & ('tip' not in q.pieza)) * 1.0) if 'tip' not in q.pieza else remeras(q, r, c['os'], c['cl'])
    cuello = lambda q: mez(c['cuello'], c['os'] if v != 3 else c['cuello'] * 1.6, ((q.j % 3 == 2) & (_h(q.i, q.j, 0 * q.i, 3) > .5)) * .4)
    rostro = lambda q: mez(c['cabeza'] + 0 * q.X[..., None], c['masc'], ((q.y > -.95) & (((q.cara == 'frente')) | ((q.cara in ('lado_a', 'lado_b')) & (q.c < -.45)))) * 1.0)
    pico = lambda q: mez(mez(c['pico'], c['pico_t'], (q.z < -4) * 1.0), c['linea'], ((q.cara in ('lado_a', 'lado_b')) & (q.j == q.h - 1)) * .4)
    M, A, N, R, K_ = capa(plumon, .05), capa(ala, .03, tipo='liso'), capa(cuello, .05), capa(rostro, .04), capa(pico, .03, tipo='liso')
    cuerpo = P('body', (0, 17.25, 0), (-3, 0, 0), cajas=[BC(0, -2.75, -6, 6.5, 6, 3.75, M), BC(0, -3.5, -3, 8, 7.25, 7.5, M), BC(0, -3, 4, 6.5, 5.5, 3, M)], hijos=[P('tail', (0, -1.25, 6.5), (16, 0, 0), cajas=[BC(0, -1.25, -.5, 4.5, 2.5, 2.5, M), BC(0, -.75, 1.5, 3, 1.5, 1.75, M)])] + alas(3.75, -3.75, -4, 11.5, 5.25, A, grueso=1, rot=(4, 0, 0)))
    cabeza = P('head', (0, -5.75, 0), (6, 0, 0), cajas=[BC(0, -2.5, -2.25, 3.5, 3.25, 4, con_ojos(R, 'ave', t['ojo'], t['linea'], 1, 0)), BC(0, -.9, -5, 2.25, 1.2, 3, K_), BC(0, -1.75, -3.1, 1.25, 1.1, 1.25, capa(c['tub'], .03, tipo='liso'))], hijos=[P('jaw', (0, .2, -2), cajas=[BC(0, 0, -2.75, 1.9, .6, 2.9, boca(c['pico'] * .85))])])
    n = P('neck', (0, 15.75, -5), (28, 0, 0), cajas=[BC(0, -3.5, -1.5, 3.1, 4.75, 3.1, N), BC(0, -6.75, -1.1, 2.25, 4, 2.25, N)], hijos=[P('neck_up', (0, -6.25, 0), (-36, 0, 0), cajas=[BC(0, -6, -1, 2, 6.75, 2, N)], hijos=[cabeza])])
    return P('root', hijos=[cuerpo, n] + patas_ave(1.9, 20.5, .5, (2.1, 1.25, 2.25), (1.1, 1.1), (3, 3.25, .6), M, lambda q: c['pata'] + 0 * q.X[..., None]))
