"""Tarsio: todo ojos; cabe en una mano, dedos con ventosas, muslos de rana y cola de cuerda con plumero."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='9a7c60', lomo='80644a', claro='b89a7c', vientre='d0bca2', cara='a88a6c', ojera='5a4030', iris='e0861c', iris_os='a8540e', nariz='8a5a4e', linea='140c0a', ojo='e0861c', ore='d8b0a0', mano='8a7060', cola='6a5240')
TIPOS = [{}, dict(piel='8a8680', lomo='716d68', claro='a8a49c', vientre='d4d0c8', cara='98948c', ojera='46423e', iris='e8b82a', iris_os='b07c12', mano='76726c', cola='4e4a46'), dict(piel='b8683a', lomo='9a5028', claro='d48a58', vientre='f0ceA4'.lower(), cara='c47a4a', ojera='6a3018', mano='9a5c3c', cola='7a3c1e'), dict(piel='4a3e38', lomo='38302c', claro='62544c', vientre='8a7a6e', cara='564842', ojera='1e1816', iris='d84a1c', iris_os='962a0c', mano='3a302c', cola='241e1c')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q); r = mez(c['lomo'], c['piel'], suave(V, 16.5, 18.5)); r = mez(r, c['claro'], (_h(q.i, q.j // 3, 0 * q.i, 6) > .75) * .6); return mez(r, c['vientre'], ((V > 20.2) & (q.pieza == 'body')) * .85)
    pc = capa(pelaje, .14, dientes=.4); R = capa(lambda q: mez(c['cara'], c['claro'], (_h(q.i, q.j // 3, 0 * q.i, 6) > .7) * .5), .08); N = capa(c['mano'], .06)

    def ojazo(q):        # globo entero: aro oscuro, iris naranja y pupila pequena
        r = mez(c['iris'], c['iris_os'], (q.b > .1) * .7); m = np.maximum(np.abs(q.a), np.abs(q.b))
        if q.cara != 'frente':
            return mez(c['ojera'], c['iris_os'], 0 * q.X)
        r = mez(r, c['ojera'], ((q.i == 0) | (q.j == 0) | (q.i == q.w - 1) | (q.j == q.h - 1)) * 1.0); r = mez(r, c['linea'], (m < .25) * 1.0); return mez(r, hx('ffffff'), ((q.i == 1) & (q.j == 1)) * 1.0)
    O = capa(ojazo, .02, tipo='liso'); cola = capa(lambda q: mez(c['cola'], c['piel'], (q.pieza == 'tail') * .5), .1); plum = capa(c['cola'], .2, dientes=.6)
    cuerpo = P('body', (0, 19, 0), (-26, 0, 0), cajas=[BC(0, -2, -2.5, 3.5, 3.75, 3, pc), BC(0, -2.1, .25, 3.75, 4, 3, pc)], hijos=[P('tail', (0, -.5, 3), (-8, 0, 0), cajas=[BC(0, -.4, -.25, .8, .8, 4.5, cola)], hijos=[P('tail_mid', (0, 0, 4), (16, 0, 0), cajas=[BC(0, -.35, -.25, .7, .7, 4.5, cola)], hijos=[P('tail_tip', (0, 0, 4), (20, 0, 0), cajas=[BC(0, -.6, -.25, 1.25, 1.25, 3.75, plum)])])])])
    ore = oreja(c['ore'], mez(c['ore'], c['ojera'], .3), c['piel'], .5, -.4)
    cabeza = P('head', (0, 15.9, -2.2), cajas=[BC(0, -3, -2.75, 5.5, 4.25, 3.75, R), BC(-1.45, -2.4, -3.35, 2.5, 2.5, 1.25, O), BC(1.45, -2.4, -3.35, 2.5, 2.5, 1.25, O), BC(0, -.15, -3.5, 1.75, 1.25, 1.25, hocico(c['claro'], c['nariz'], c['linea'], .5, .5))],
               hijos=orejas(2.4, -2.3, -.4, lambda l: [BC(0, -2.75, -.35, 2, 3, .75, ore)], 34) + [P('jaw', (0, .9, -1.6), cajas=[BC(0, .1, -1.6, 1.9, .6, 2, boca(c['claro']))])])
    mano = lambda y, z, l: pie(y, 1.6, l, z, .75, c['mano'], c['ore'], 4)
    del_ = lambda n, x: P(n, (x, 19.25, -1.9), cajas=[BC(0, -.6, -.6, 1, 2.75, 1.2, pc), BC(0, 1.75, -.5, .75, 2.4, .8, N), mano(4.75, -1.4, 1.9)])
    tras = lambda n, x: P(n, (x, 19.5, 2), cajas=[BC(0, -1.25, -1.75, 1.6, 2.6, 3, pc), BC(0, 1, -.25, .9, 3, 1, N), mano(4.5, -2, 2.9)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 1.4, 1.6))
