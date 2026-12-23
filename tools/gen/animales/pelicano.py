"""Pelicano: un cubo con alas; bolsa naranja, moñito despeinado y andares de funcionario."""
from animales.ave import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(blanco='f6eeea', cl='fffcfa', os='dcccc6', negro='1e1a1a', negro_cl='3c3636', pico='e8c040', pico_os='c0922a', bolsa='ea8c4a', bolsa_cl='f8b070', gancho='b84a2a', ojo='4a2a18', pata='ec9e7c', pata_os='c0704e', cresta='f4e8d0', cuello='f6eeea', linea='6a4a3a')
TIPOS = [{}, dict(blanco='8a7258', cl='ac9676', os='66523e', negro='3a2e24', negro_cl='564636', pico='a89a7a', pico_os='807658', bolsa='c8664a', bolsa_cl='e08a5a', pata='4a3e34', pata_os='2e261e', cresta='f0e4a0', cuello='f4eccc', linea='2a1c12'),
         dict(blanco='d4d0c8', cl='f0ece4', os='b0aca4', negro='4a4a50', negro_cl='6a6a72', pico='b4b4b0', pico_os='8a8a88', bolsa='e8a070', bolsa_cl='f6c49a', pata='7a7a7e', pata_os='545458', cresta='e4e0d8', cuello='dcd8d0'),
         dict(blanco='f0d0cc', cl='fcece8', os='dca8a4', negro='a8928c', negro_cl='c4b0a8', pico='d8c8a8', pico_os='b0a080', bolsa='f0a890', bolsa_cl='fccab4', pata='e8a4a0', pata_os='c07c7c', cresta='f4e0dc', cuello='f4dcd8')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])
    plumon = lambda q: plumas(q, mez(c['blanco'], c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 6) > .6) * .6), c['os'], c['cl'], 2, .45)

    def ala(q):
        r = plumas(q, c['blanco'] + 0 * q.X[..., None], c['os'], c['cl'], 2, .55); n = remeras(q, c['negro'] + 0 * q.X[..., None], c['negro'] * .6, c['negro_cl']); return mez(r, n, ((q.b > .3) | ('tip' in q.pieza)) * 1.0)
    cuello = lambda q: mez(c['cuello'], c['os'], ((q.j % 3 == 2) & (_h(q.i, q.j, 0 * q.i, 3) > .5)) * .4)
    pico = lambda q: mez(mez(c['pico'], c['pico_os'], ((np.abs(q.x) < .3) & (q.cara == 'arriba')) * .7 + ((q.cara in ('lado_a', 'lado_b')) & (q.j == q.h - 1)) * .7), c['gancho'], (q.z < -9.4) * 1.0)
    bolsa = lambda q: hx('b85a3a') if q.cara == 'arriba' else mez(mez(c['bolsa'], c['bolsa_cl'], (q.i % 3 == 0) * .6), c['pico_os'], (q.j == 0) * .7)
    zanca = lambda q: mez(c['pata'], c['pata_os'], (q.j % 2 == 1) * .35)
    M, A, N = capa(plumon, .05), capa(ala, .03, tipo='liso'), capa(cuello, .05); Z = capa(bolsa, .04, tipo='cuero')
    cuerpo = P('body', (0, 15.75, 0), (-8, 0, 0), cajas=[BC(0, -3, -5, 6.75, 7, 3.75, M), BC(0, -3.5, -2, 8, 8, 6.25, M), BC(0, -2.75, 3.75, 6, 5.75, 2.5, M)], hijos=[P('tail', (0, -.5, 6), (-6, 0, 0), cajas=[BC(0, -.75, -.5, 4.25, 2, 2.75, M)])] + alas(3.9, -3.4, -4, 10.5, 5.5, A, grueso=1))
    monio = capa(lambda q: mez(c['cresta'], c['os'], (q.i % 2 == 0) * .4), .16, dientes=.8)
    cabeza = P('head', (0, -3.75, 0), (8, 0, 0), cajas=[BC(0, -3, -2.25, 4, 3.75, 4.25, con_ojos(N, 'ave', t['ojo'], t['linea'], 1, 1)), BC(0, -1.25, -10, 2, .9, 8, capa(pico, .03, tipo='liso')), BC(0, -2.5, 1.5, 1.5, 1.5, 2.5, monio), BC(0, -3.6, .5, 1.25, 1, 2.75, monio)],
               hijos=[P('jaw', (0, -.4, -1.75), cajas=[BC(0, 0, -7.75, 1.75, .6, 7.75, Z)], hijos=[P('pouch', (0, .4, -.25), cajas=[BC(0, 0, -6.4, 1.6, 1.75, 6.25, Z)])])])
    n = P('neck', (0, 13.5, -4.5), (30, 0, 0), cajas=[BC(0, -4, -1.6, 3.25, 5.25, 3.25, N)], hijos=[P('neck_up', (0, -3.75, 0), (-38, 0, 0), cajas=[BC(0, -4, -1.25, 2.6, 4.75, 2.6, N)], hijos=[cabeza])])
    return P('root', hijos=[cuerpo, n] + patas_ave(1.9, 19.75, .6, (2.25, 1.5, 2.4), (1.25, 1.25), (3.25, 3.5, .6), M, zanca))
