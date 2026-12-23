"""Flamenco: bola de algodon rosa sobre dos palillos, cuello en S y pico de bumeran."""
from animales.ave import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(rosa='f28aa0', cl='fab8c6', os='da6482', pata='e2768a', rodilla='c85a74', pico='f6dcd4', punta='1a1414', negro='221a1c', ojo='f2c23a', linea='6a2a3a')
TIPOS = [{}, dict(rosa='f0603a', cl='f98e62', os='cc432c', pata='e8704e', rodilla='c04a30', pico='f8cab4', linea='5a1a10'), dict(rosa='e8a8b6', cl='f6d2d8', os='c88296', pata='b4aeb0', rodilla='e07890', pico='f0e4e0'),
         dict(rosa='d8508c', cl='ee82ae', os='a63268', pata='c04474', rodilla='942c54', pico='8e2c3c', linea='4a1028')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def plumon(q):
        V, L, S = desplegar(q)
        r = mez(c['rosa'], c['cl'], suave(ruido(q.X * .4, q.Y * .4, q.Z * .4, 3), .4, .65) * .7); r = mez(r, c['os'], suave(L, 1, 5) * .35 * (q.pieza == 'body'))
        return plumas(q, r, c['os'], c['cl'], 2, .3)

    def ala(q):
        r = mez(c['rosa'], c['os'], suave(q.b, -.6, .3) * .5); r = plumas(q, r, c['os'], c['cl'], 2, .35 * 1)
        r = remeras(q, r, c['os'], c['cl']); return mez(r, c['negro'], ((q.b > .45) & (q.c > -.3)) * 1.0 + ('tip' in q.pieza) * .95)
    cuello = lambda q: mez(plumon(q), c['cl'], .35)
    zanca = lambda q: mez(c['pata'], c['rodilla'], (np.abs(q.Y - 14.2) < .8) * .9 + (q.j % 3 == 0) * .2)

    def pico(q):
        return mez(c['pico'], c['punta'], (q.z < -3.1) * 1.0)
    M, A, N, R = capa(plumon, .08), capa(ala, .04, tipo='liso'), capa(cuello, .06), capa(lambda q: mez(plumon(q), c['cl'], .3), .05)
    cuerpo = P('body', (0, 9, 0), (-6, 0, 0), cajas=[BC(0, -2.4, -4, 4.75, 4.75, 3.5, M), BC(0, -2.75, -1.25, 5.5, 5.5, 5, M), BC(0, -2, 3.25, 4, 3.75, 2, M)], hijos=[P('tail', (0, -1, 5), (-24, 0, 0), cajas=[BC(0, -.5, -.5, 2.75, 1.4, 2.75, M)])] + alas(2.75, -2.4, -3, 7.75, 3.9, A))
    cabeza = P('head', (0, -4.5, 0), (2, 0, 0), cajas=[BC(0, -3, -1.9, 3.5, 3.25, 3.5, con_ojos(R, 'ave', t['ojo'], t['linea'], 1, 1)), BC(0, -1.1, -3.25, 2, 1.75, 1.75, capa(c['pico'], .03, tipo='liso')), BC(0, -.7, -4.5, 1.9, 2.25, 1.5, capa(lambda q: mez(c['pico'], c['punta'], ((q.b > -.3) | (q.cara == 'frente')) * 1.0), .03, tipo='liso'))],
               hijos=[P('jaw', (0, .5, -1.5), cajas=[BC(0, 0, -2.6, 1.6, .9, 2.6, capa(c['punta'], .03, tipo='liso'))])])
    n = P('neck', (0, 7.75, -3.5), (26, 0, 0), cajas=[BC(0, -5, -1, 2, 5.75, 2, N)], hijos=[P('neck_up', (0, -4.6, 0), (-28, 0, 0), cajas=[BC(0, -4.75, -.85, 1.7, 5.25, 1.7, N)], hijos=[cabeza])])
    return P('root', hijos=[cuerpo, n] + patas_ave(1.4, 11.25, .5, (1.9, 2.4, 2), (1, 1), (2.25, 2.75, .6), M, zanca))
