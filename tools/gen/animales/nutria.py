"""Nutria: alargada y bajita, cabeza plana con babero crema y cola gruesa que se afila."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='74503a', lomo='523625', claro='946c4e', crema='e0c8a4', cara='74503a', pata='38271b', nariz='16100e', ojo='1c110c', linea='140c0a', pez='8aa0ae', pez_cl='d2dde2')
TIPOS = [{}, dict(piel='4c3826', lomo='33241a', claro='66503a', crema='e4d8be', cara='c4b08e', pata='241a13'), dict(piel='624232', lomo='432b1e', claro='80604a', crema='f2e4c4', cara='624232', pata='2c1d14'), dict(piel='887460', lomo='655340', claro='a69278', crema='e8dec4', cara='887460', pata='443729')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V + ruido(q.X * .7, 0, q.Z * .7, 3), 16.5, 18.5)); r = mez(r, c['claro'], ((_h(q.i, q.j // 4, S * 0, 6) > .84)) * .4)
        return mez(r, c['crema'], ((V > 20.6 - .25 * np.clip(-L - 2, 0, 6)) & (q.pieza == 'body')) * .85)

    def rostro(q):
        r = mez(mez(c['lomo'], c['cara'], .5), c['cara'], suave(q.y, -2.5, -1))
        return mez(r, c['crema'], (q.y > .2) & (q.cara != 'arriba'))
    cola = lambda q: mez(c['lomo'], c['piel'], (q.cara in ('lado_a', 'lado_b')) * .7)
    pc, R, T, N = capa(pelaje, .1, dientes=.4), capa(rostro, .05), capa(cola, .09), capa(lambda q: mez(c['piel'], c['pata'], suave(q.Y, 21, 22.5)), .06)
    pez = capa(lambda q: mez(c['pez'], c['pez_cl'], (q.y > .1) * 1.0), .05, tipo='liso')
    cuerpo = P('body', (0, 19.5, 0), cajas=[BC(0, -2.75, -6.5, 5.5, 5.5, 6, pc), BC(0, -3, -.5, 6, 5.75, 8, pc)], hijos=[
        P('tail', (0, -1, 7.5), (-10, 0, 0), cajas=[BC(0, -1.5, -.5, 3.5, 3.25, 4.75, T)], hijos=[P('tail_mid', (0, .2, 4), cajas=[BC(0, -1.25, -.25, 2.5, 2.5, 4.5, T)], hijos=[P('tail_tip', (0, .2, 4), cajas=[BC(0, -.75, -.25, 1.5, 1.5, 5, T)])])])])
    ore = oreja(c['lomo'], c['claro'], c['lomo'])
    cabeza = P('head', (0, 18.3, -6.5), cajas=[
        BC(0, -2.75, -4.5, 6, 4.75, 5, con_ojos(R, 'dulce', t['ojo'], t['linea'], 1, 2)), BC(0, -.5, -6.5, 4, 2.5, 2.5, hocico(c['crema'], c['nariz'], c['linea'], 1, 1)),
    ], hijos=orejas(2.7, -1.6, -1.5, lambda l: [BC(0, -1, -.5, 1.25, 1.25, 1, ore)], 24) + [P('fish', (0, 1.5, -7), (0, 90, 0), cajas=[BC(0, -1, -3, 1, 2, 5, pez), BC(0, -1.5, 1.75, .5, 3, 1.75, pez)])])
    del_ = lambda n, x: P(n, (x, 21, -4.5), cajas=[BC(0, -1.5, -1, 2.25, 2.25, 2.25, N), BC(0, .75, -.75, 1.75, 1.5, 1.75, N), pie(3, 2.75, 3, -1.75, 1, c['pata'], c['pata'] * .5, 3)])
    tras = lambda n, x: P(n, (x, 21, 5), cajas=[BC(0, -1.75, -1.5, 2.75, 2.75, 3.25, N), BC(0, 1, -.75, 2, 1.25, 2, N), pie(3, 3.25, 3.75, -1.75, 1, c['pata'], c['pata'] * .5, 3)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 2.1, 2.3))
