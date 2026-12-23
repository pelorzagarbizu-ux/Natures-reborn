"""Grulla coronada: va de gala todos los días."""
from animales.ave import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(gris='8a929c', cl='b0b8c0', os='646c78', negro='1c1c22', negro_cl='3c3c46', blanco='f8f6f2', crema='ece0c0', granate='8a3424', corona='e8b83c', corona_cl='fce08a', roja='d8282c', cuello='a4acb4', pico='5a5c64', pico_os='34363c', pata='3a3c44', pata_os='22242a', ojo='c8dcf0', linea='141218')
TIPOS = [{}, dict(gris='34363e', cl='50545e', os='1e2026', cuello='4a4e58', granate='6a2418', crema='d8c8a0', corona='d8a030'), dict(gris='a8a094', cl='cac2b4', os='807868', cuello='c0b8aa', granate='a85a34', negro='3a3230', negro_cl='5a504c', corona='f0c860'), dict(gris='ece8e2', cl='ffffff', os='c8c4be', cuello='f4f0ea', negro='a49a92', negro_cl='c4bab2', granate='d0a088', corona='f8e4a8', corona_cl='fff6d8', pico='b0a498', pico_os='90857a', pata='b0a49a', pata_os='90857a', linea='6a5e58', roja='e86a68')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def plumon(q):
        r = mez(c['gris'], c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 6) > .6) * .5); return plumas(q, r, c['os'], c['cl'], 2, .5)

    def ala(q):
        n = remeras(q, mez(c['granate'], c['negro'], suave(q.c, -.2, .5)), c['negro'], c['negro_cl']); r = plumas(q, c['blanco'] + 0 * q.X[..., None], c['crema'], c['blanco'], 2, .8); r = mez(r, c['crema'], ((q.b > -.1) & (q.b < .3) & (q.i % 3 == 0)) * .9); return mez(r, n, ((q.b > .3) | (q.c > .7) | (('tip' in q.pieza) & (q.b > -.3))) * 1.0)
    gola = lambda q: mez(c['cuello'], c['os'], ((q.i % 2 == 0) & (_h(q.i, q.j // 4, 0 * q.i, 3) > .35)) * .6)

    def rostro(q):
        x = np.abs(q.x); r = c['negro'] + 0 * q.X[..., None]; lado = q.cara in ('lado_a', 'lado_b'); r = mez(r, c['blanco'], (lado & (q.c > -.5) & (q.c < .5) & (q.b > -.35)) * 1.0); return mez(r, c['roja'], (lado & (q.c > -.5) & (q.c < .5) & (q.b > -.6) & (q.b < -.3)) * 1.0)
    M, A, N, R = capa(plumon, .06), capa(ala, .03, tipo='liso'), capa(gola, .08, dientes=.6), capa(rostro, .04); K_ = capa(lambda q: mez(c['pico'], c['pico_os'], suave(q.b, 0, 1) * .6), .02, tipo='liso'); Z = capa(c['roja'], .03, tipo='liso'); zanca = lambda q: mez(c['pata'], c['pata_os'], (np.abs(q.Y - 14.6) < .9) * .8 + (q.j % 3 == 0) * .3)

    def espiga(q):        # hebras sueltas de oro
        a = (_h(q.i, 0 * q.i, 0 * q.i, 7) * 3.4 < q.j) & ((q.i + q.j // 3) % 2 == 0) | (q.b > .55); return mez(c['corona'], c['corona_cl'], (_h(q.i, q.j // 2, 0 * q.i, 3) > .5) * .8), a * 1.0
    corona = P('crest', (0, -2.4, .9), (-14, 0, 0), cajas=[BC(0, -4.6, -1.9, 4.75, 4.75, .15, espiga), BC(0, -5, -.7, 5.75, 5.1, .15, espiga), BC(0, -4.6, .5, 4.75, 4.75, .15, espiga), BC(0, -4.9, -2.4, .15, 5, 4.4, espiga), BC(-1.4, -4.5, -2, .15, 4.6, 3.6, espiga), BC(1.4, -4.5, -2, .15, 4.6, 3.6, espiga)])
    cuerpo = P('body', (0, 9, 0), (-8, 0, 0), cajas=[BC(0, -2.6, -4.5, 4.75, 5.1, 3.75, M), BC(0, -2.9, -1.25, 5.4, 5.6, 5.25, M), BC(0, -2.1, 3.5, 4, 3.75, 2.25, M)], hijos=[P('tail', (0, -.6, 5.25), (-24, 0, 0), cajas=[BC(0, -.9, -.5, 3.6, 2, 3.75, capa(lambda q: remeras(q, mez(c['granate'], c['negro'], suave(q.c, -.4, .6)), c['negro'], c['negro_cl']), .06, dientes=.8))])] + alas(2.7, -2.75, -3.4, 9.25, 4.6, A, punta=1.1))
    cabeza = P('head', (0, -4.4, 0), (6, 0, 0), cajas=[BC(0, -2.5, -1.9, 2.9, 2.75, 3.5, con_ojos(R, 'ave', t['ojo'], t['linea'], 1, 0)), BC(0, -3, -2.1, 2.4, 1, 1.75, capa(c['negro'], .1)), BC(0, -1, -4.6, 1.1, 1, 3, K_), BC(0, .1, -1.5, 1.1, 1.75, .8, Z)], hijos=[corona, P('jaw', (0, 0, -1.7), cajas=[BC(0, -.05, -2.75, .9, .5, 2.9, boca(c['pico_os']))])])
    n = P('neck', (0, 7.25, -3.9), (18, 0, 0), cajas=[BC(0, -4.4, -1.2, 2.5, 5.5, 2.5, N)], hijos=[P('neck_up', (0, -4, 0), (-24, 0, 0), cajas=[BC(0, -4.6, -.9, 1.8, 5.1, 1.8, N)], hijos=[cabeza])])
    return P('root', hijos=[cuerpo, n] + patas_ave(1.4, 11.25, .5, (2, 2.6, 2.2), (.95, .95), (2.4, 3.1, .6), M, zanca))
