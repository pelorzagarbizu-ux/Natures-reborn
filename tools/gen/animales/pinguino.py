"""Pinguino: de etiqueta, con pecho de amanecer, mejillas doradas y andares de barril."""
from animales.ave import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(negro='1d212b', negro_cl='343b4a', blanco='f6f4ee', sombra='d6dade', amarillo='f2d98a', naranja='f0a43a', gris='6d7380', pico='16171d', pico_r='e8936a', pata='2e2e33', ojo='4a2a18', linea='08080a', parche='1d212b', anillo='1d212b')
TIPOS = [{}, dict(amarillo='f2a83a', naranja='f27a1e', pico_r='ee6a2a', pata='34343a'), dict(negro='16161a', negro_cl='2c2c38', amarillo='f6f4ee', naranja='16161a', gris='16161a', pico='2a1c1a', pico_r='d8605a', pata='c08a86', anillo='fbfaf6', parche='16161a'),
         dict(negro='252c3c', negro_cl='3e4a60', gris='7a8496', amarillo='f6f4ee', naranja='252c3c', pico='f08a2a', pico_r='f6a850', pata='f09a40', parche='fbfaf6', anillo='252c3c')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0]); v = SEMILLA[0] // 13

    def traje(q):
        x = np.abs(q.X); espalda = plumas(q, mez(c['negro'], c['negro_cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 6) > .6) * .5), c['negro'] * .8, c['gris'], 2, .4)
        panza = mez(c['blanco'], c['sombra'], (_h(q.i // 2, q.j // 2, 0 * q.i, 6) > .7) * .5); panza = mez(panza, c['amarillo'], suave(q.Y, 13, 9.5) * .95)
        w = 3.3 - .8 * suave(q.Y, 11, 8.5); de = ((q.cara == 'frente') & (x < w)) | (q.cara == 'abajo') | ((q.cara in ('lado_a', 'lado_b')) & (q.Z < -2.2) & (q.Y > 13))
        borde = (q.cara == 'frente') & (np.abs(x - w) < .3); r = mez(espalda, panza, de * 1.0); return mez(r, c['negro'], borde * .8)

    def rostro(q):
        r = mez(c['negro'], c['negro_cl'], (_h(q.i, q.j, 0 * q.i, 6) > .72) * .5)
        if q.cara in ('lado_a', 'lado_b'):
            r = mez(r, c['naranja'], ((q.c > -.35) & (q.c < .45) & (q.y > -3.9) & (q.y < -.6)) * 1.0); r = mez(r, c['amarillo'], ((q.c > -.35) & (q.c < .45) & (q.y > -1.8)) * .7)
        if q.cara == 'arriba':
            r = mez(r, c['parche'], (np.abs(q.z + .3) < .8) * 1.0)
        return r

    def con_anillo(base):
        def m(q):
            img, a = base(q)
            if q.cara == 'frente' and v == 2:
                img = img.copy(); f = lambda i0: (q.i >= i0) & (q.i < i0 + 4) & (q.j >= 1) & (q.j < 6); img[(f(q.w // 2 - 5) | f(q.w // 2 + 1))] = c['anillo']
            return img, a
        return m

    def aleta(q):
        dentro = (np.mean(q.x) * (1 if 'left' in q.pieza else -1)) < .3
        r = plumas(q, c['negro'] + 0 * q.X[..., None], c['negro'] * .8, c['negro_cl'], 2, .4); return mez(r, c['blanco'], ((q.cara == ('lado_a' if 'left' in q.pieza else 'lado_b')) & (np.abs(q.c) < .7)) * 0.0 + ((q.cara == 'detras')) * .7)
    pico = lambda q: mez(c['pico'], c['pico_r'], ((q.cara in ('lado_a', 'lado_b')) & (q.b > .1)) * .95)
    M, R, A = capa(traje, .05, tipo='liso'), capa(rostro, .05, tipo='liso'), capa(aleta, .04, tipo='liso')
    cuerpo = P('body', (0, 16, 0), cajas=[BC(0, -6.25, -3, 6.5, 3, 5.75, M), BC(0, -3.75, -3.5, 7.75, 7.25, 6.75, M), BC(0, 3, -3.1, 7, 2.75, 6, M)], hijos=[P('tail', (0, 4.75, 2.5), (-30, 0, 0), cajas=[BC(0, -.5, 0, 3, 1, 2.25, capa(c['negro'], .1))])] + alas(3.6, -5.25, -1.6, 3.5, 8.75, A, grueso=.75, rot=(4, 0, 6), con_punta=False))
    cabeza = P('head', (0, 10, 0), cajas=[BC(0, -5, -2.75, 5.5, 5.25, 5.25, con_ojos(con_anillo(R), 'chico', t['ojo'], t['linea'], 1, 2)), BC(0, -2.1, -4.75, 1.75, 1.1, 2.25, capa(pico, .03, tipo='liso')), BC(0, -1.75, -5.6, 1.25, .9, 1.1, capa(c['pico'], .03, tipo='liso'))], hijos=[P('jaw', (0, -1.1, -2.5), cajas=[BC(0, 0, -2.6, 1.4, .6, 2.75, boca(c['pico']))])])
    return P('root', hijos=[cuerpo, cabeza] + patas_ave(1.9, 21.25, -.25, (2.75, .75, 3), (2, 1.75), (3.25, 4, 1), M, lambda q: c['pata'] + 0 * q.X[..., None], c['pata'] * .5))
