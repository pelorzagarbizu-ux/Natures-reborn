"""Orca: esmoquin blanco y negro, aleta de tiburon y sonrisa de no fiarse."""
from animales.marino import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(negro='1c1c22', cl='32323c', os='0e0e12', blanco='fbfaf6', blanco_os='d4d4d2', silla='7c7c86', ojo='3a2418', linea='000000', boca='c86a78', diente='fffcf0')
TIPOS = [{}, dict(negro='3a3c46', cl='50525e', os='262830', blanco='f4ecce', blanco_os='d6ccaa', silla='5c5e6a'),
         dict(negro='1a1a20', silla='b4b4bc'), dict(negro='c8c2bc', cl='e0dcd6', os='a49e98', blanco='fffdf8', blanco_os='ece4dc', silla='dedad4', ojo='7a3a3a', linea='8a7a78')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def piel(q):
        V, L, S = desplegar(q); r = mez(c['negro'], c['cl'], suave(ruido(q.X * .25, q.Y * .25, q.Z * .25, 5), .55, .75) * .5)
        onda_ = 1.4 * np.sin(L * .32) + .5 * np.sin(L * .9); panza = suave(V - onda_, 17.6, 18.2); llama = ((V > 13 + np.abs(L - 9.5) * .9) & (L > 4) & (L < 15)) * 1.0      # la llama blanca que sube por el costado
        r = mez(r, c['silla'], suave(V, 11.5, 9.5) * ((L > 1.5 + .8 * V * 0) & (L < 8)) * .8 * (np.abs(L - 4.8 + (V - 9) * .4) < 3)); r = mez(r, c['blanco'], np.maximum(panza, llama * (V > 12.5))); return mez(r, c['blanco_os'], (panza > .5) * (_h(q.i // 3, q.j // 3, 0 * q.i, 4) > .75) * .5)

    def rostro(q):
        V, L, S = desplegar(q); r = mez(c['negro'], c['cl'], suave(q.b, -.6, -1) * .5) + 0 * q.X[..., None]; r = mez(r, c['blanco'], suave(q.y, 2.6, 3.1))
        lado = q.cara in ('lado_a', 'lado_b'); e = ((q.z + 1.8) / 2.6) ** 2 + ((q.y + 1.4 + .25 * (q.z + 1.8)) / 1.3) ** 2; return mez(r, c['blanco'], (lado & (e < 1)) * 1.0)
    morro = lambda q: mez(mez(c['negro'], c['cl'], (q.cara == 'arriba') * .3), c['blanco'], (q.cara == 'abajo') * 1.0 + ((q.cara != 'arriba') & (q.j >= q.h - 1)) * .9)

    def mandibula(q):
        if q.cara == 'arriba':
            return mez(c['boca'], c['diente'], ((np.abs(q.a) > .72) | (q.c < -.75)) * (q.i + q.j) % 2 * 1.0)
        return mez(c['blanco'], c['diente'], .3) + 0 * q.X[..., None]
    aleta = lambda q: mez(mez(c['negro'], c['cl'], suave(q.c, .4, 1) * .5), c['blanco'], ((q.cara == 'abajo') & ('fluke' in q.pieza) & (np.abs(q.a) < .8)) * .95)
    M, R, F = capa(piel, .03, tipo='liso'), capa(rostro, .03, tipo='liso'), capa(aleta, .03, tipo='liso')
    dorsal = P('dorsal', (0, -5.5, 1), (-22, 0, 0), cajas=[BC(0, -4, -2.5, 1.5, 4.75, 5.5, F), BC(0, -7.5, -1.25, 1.25, 3.75, 4, F), BC(0, -10, 0, 1, 2.75, 2.75, F)])
    jaw = P('jaw', (0, 2.6, -1.5), cajas=[BC(0, -.25, -8.25, 7.25, 2.1, 8.5, capa(mandibula, .02, tipo='liso'))])
    cabeza = P('head', (0, -.25, -7), cajas=[BC(0, -4.75, -7, 11, 7.5, 8, ojos_l(R, t['ojo'], t['linea'], 5, 8)), BC(0, 2.5, -3, 10, 2, 4, R), BC(0, -2.6, -9.75, 8, 5.25, 3, capa(morro, .03, tipo='liso'))], hijos=[jaw])
    return P('root', hijos=[P('body', (0, 16, 0), cajas=[BC(0, -6, -7.75, 13, 12.25, 9.5, M), BC(0, -5.5, 1.5, 11.5, 11, 7.5, M)], hijos=[cabeza, dorsal, cola(-.25, 8.75, (8.75, 8.5, 7.5), (5.25, 5.5, 7), (8.5, 4.5, 1.2), M, F)] + aletas(5.75, 4, -5.5, 8, 5.5, 1.25, F, 30, 24))])
