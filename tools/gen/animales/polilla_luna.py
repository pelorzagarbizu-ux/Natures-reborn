"""Polilla luna: verde como un fantasma, con dos colas de cometa."""
from animales.alado import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(cuerpo='f4f0e4', cl='ffffff', os='d8cdb8', a1='a8e0a0', a2='d4f8c4', borde='8a4a6a', filo='f4e8a0', lunar='f8d060', lunar_os='5a2a3a', ant_='c8a04a', pata='a8587a', ojo='140c10', linea='1c1014')
TIPOS = [{}, dict(a1='8ac8e8', a2='c4ecfc', borde='3a5a9a', filo='e0f0ff', lunar='f4f0a0', lunar_os='2a3a6a', pata='5a7ab0'), dict(cuerpo='f4dca0', cl='fff0c8', os='d0ac60', a1='f0b83a', a2='fce08a', borde='a83a2a', filo='f8a0a0', lunar='f07a8a', lunar_os='6a1e1e', ant_='a86a2a', pata='b85a3a'), dict(cuerpo='fcf4f8', cl='ffffff', os='e0d0dc', a1='f4dcec', a2='ffffff', borde='c88ab8', filo='ffffff', lunar='b8a0f0', lunar_os='7a5aa0', ant_='e0b8d0', pata='d8a0c0', ojo='5a2a50', linea='8a5a80')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0]); M = capa(lambda q: mez(mez(c['cuerpo'], c['cl'], (_h(q.i, q.j // 2, 0 * q.i, 5) > .55) * .8), c['os'], (_h(q.i, q.j // 2, 0 * q.i, 8) > .8) * .6), .22, dientes=.7); N = capa(c['pata'], .03, tipo='liso')

    def lunar(col, s, q, x, z):
        d = np.hypot(s * q.x - x, q.z - z); col = mez(col, c['lunar_os'], (d < 1.05) * 1.0); col = mez(col, c['lunar'], (d < .8) * 1.0); return mez(col, c['cl'], (np.hypot(s * q.x - x + .3, q.z - z) < .35) * 1.0)

    def sup(s):
        def f(q):
            r, g, u, w = ovalo(q, s, 4.9, -2.2, 5.6, 3.1, -26); col = mez(c['a1'], c['a2'], suave(r, .8, .1)); col = mez(col, c['a1'] * .85, ((np.abs(((g + 9) * 2.1) % 1 - .5) < .08) & (r > .25)) * .5); lejos = q.z < -2.2 - .5 * (s * q.x - 4.9)
            col = mez(col, c['borde'], ((r > .84) & lejos) * 1.0); col = mez(col, c['filo'], ((r > .88) & ~lejos) * .9); return lunar(col, s, q, 5.4, -2.4), r < 1
        return f

    def inf(s):
        def f(q):
            r, g, u, w = ovalo(q, s, 2.9, 2.2, 3.4, 2.8, 48); z = q.z; cx = 3.2 + .22 * (z - 4) + .5 * np.sin((z - 4) * .55); cola = (z > 3.4) & (np.abs(s * q.x - cx) < np.clip(1.3 - .12 * (z - 3.4), .5, 2) + (z > 10.8) * .35) & (z < 12.6)
            col = mez(c['a1'], c['a2'], suave(r, .8, .1)); col = mez(col, c['filo'], ((r > .85) & ~cola) * .9); col = mez(col, mez(c['a1'], c['borde'], suave(z, 9, 12) * .5), (cola & (r > .8)) * .9); return lunar(col, s, q, 3, 2.4), (r < 1) | cola
        return f

    def pluma(q):         # antenas de helecho
        return mez(c['ant_'], c['cl'], (q.j % 2 == 0) * .3) + 0 * q.X[..., None], ((np.abs(q.a) < .3) | (q.j % 2 == 0)) * 1.0
    ant = lambda l, s: P(l + '_antenna', (s * .6, -1, -1.2), (-38, -s * 34, 0), cajas=[BC(0, -.1, -3, 1.75, .2, 3.1, pluma)])
    cab = P('head', (0, -.3, -2.1), cajas=[BC(0, -1.1, -1.4, 2.25, 2, 1.75, con_ojos(M, 'cuenta', t['ojo'], t['linea'], 1, 0))], hijos=[ant('right', -1), ant('left', 1)])
    al = [ala(l + '_wing', s, .7, -.9, -.6, (0, 0, -8), 10.8, -7.4, 10, sup(s)) for l, s in (('right', -1), ('left', 1))] + [ala(l + '_wing_low', s, .7, -.6, .4, (0, 0, -4), 8, -1.6, 14.4, inf(s)) for l, s in (('right', -1), ('left', 1))]
    cuerpo = P('body', (0, 21.4, 0), (-4, 0, 0), cajas=[BC(0, -1.3, -2.25, 2.5, 2.5, 3.5, M)], hijos=[cab, P('tail', (0, 0, 1), (-4, 0, 0), cajas=[BC(0, -1, 0, 2.1, 2.1, 4, M)])] + al + patas_art(3, .8, .8, -1.5, .9, [-34, 4, 34], [1.4, 1.5, 1.7], 22, 70, (.45, .38), N, None, 21.4))
    return P('root', hijos=[cuerpo])
