"""Ardilla: pinceles en las orejas, tripa crema y una cola de plumero más grande que ella."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='c05424', lomo='963c14', claro='d87a42', crema='f2e2c4', pincel='6a2c14', punta='f0c090', nariz='3a1c14', ojo='3a1c0c', linea='1a0c06', pata='a8461c')
TIPOS = [{}, dict(piel='858480', lomo='5e5c56', claro='a8a69e', crema='f2ece0', pincel='5a5852', punta='dedacc', pata='74726c'), dict(piel='2e2926', lomo='1a1715', claro='463e38', crema='564e48', pincel='141210', punta='5a524a', pata='221e1c', ojo='6a3a1c'),
         dict(piel='8a8884', lomo='646058', claro='acaaa4', crema='fbf8f2', pincel='2a2826', punta='f6f3ec', pata='706e68')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V, 16.5, 18.5)); r = mez(r, c['claro'], (_h(q.i, (q.j + 2 * (q.i % 3)) // 3, S * 0, 6) > .74) * .6)
        return mez(r, c['crema'], (((V > 20) | ((q.cara == 'frente') & (np.abs(q.X) < 1.3))) & (q.pieza == 'body')) * 1.0)

    def rostro(q):
        x = np.abs(q.x); r = mez(c['lomo'], c['piel'], suave(q.y, -2.5, -1)); return mez(r, c['crema'], (((q.y > .7) & (q.cara != 'arriba')) | ((q.cara == 'frente') & (x > .9) & (q.y < -1.1))) * .9)

    def cola(q):
        r = mez(c['piel'], c['claro'], (_h(q.i, q.j // 3, 0 * q.i, 6) > .6) * .7); lado = q.cara in ('lado_a', 'lado_b')
        return mez(mez(r, c['lomo'], (lado & (np.abs(q.b) < .4)) * .5), c['punta'], ((lado & (np.abs(q.b) > .72)) | ((q.cara in ('arriba', 'abajo')) & (np.abs(q.a) > .55)) | ((q.pieza == 'tail_tip') & (q.z > 4))) * .55)
    pc, R, T, pp = capa(pelaje, .11, dientes=.4), capa(rostro, .05), capa(cola, .2, dientes=.5), capa(c['pata'], .05)
    cuerpo = P('body', (0, 19.25, 0), (-12, 0, 0), cajas=[BC(0, -2, -3.75, 3.5, 4, 4, pc), BC(0, -2.4, 0, 4, 4.5, 3.75, pc)], hijos=[
        P('tail', (0, 0, 3.25), (64, 0, 0), cajas=[BC(0, -1.4, -.25, 2.75, 2.75, 3.75, T)], hijos=[P('tail_mid', (0, 0, 3.25), (38, 0, 0), cajas=[BC(0, -1.75, -.25, 3.5, 3.5, 4, T)], hijos=[P('tail_tip', (0, 0, 3.4), (-62, 0, 0), cajas=[BC(0, -1.9, -.25, 3.75, 3.75, 4.75, T)])])])])
    ore = oreja(c['piel'], c['crema'], c['piel'], .4, -.2); N = capa(c['pincel'], .06)
    cabeza = P('head', (0, 17, -3.5), cajas=[BC(0, -2.5, -3, 4, 3.75, 3.75, con_ojos(R, 'chico', t['ojo'], t['linea'], 1, 1)), BC(0, -.25, -4, 1.9, 1.5, 1.4, hocico(c['crema'], c['nariz'], c['linea'], .5, .5))],
               hijos=[P(n, (s * 1.35, -2.25, -.8), (0, 0, s * 12), cajas=[BC(0, -1.5, -.4, 1.25, 1.75, .8, ore), BC(0, -2.75, -.25, .6, 1.5, .5, N)]) for n, s in (('right_ear', -1), ('left_ear', 1))])
    del_ = lambda n, x: P(n, (x, 20.5, -2.4), cajas=[BC(0, -1, -.75, 1.3, 2.25, 1.6, pc), BC(0, 1, -.5, 1, 1.75, 1.1, pp), pie(3.5, 1.2, 1.9, -1.2, .8, c['pata'], c['lomo'] * .7, 2)])
    tras = lambda n, x: P(n, (x, 20.25, 2), cajas=[BC(0, -1.5, -1.6, 1.8, 3.25, 3.1, pc), BC(0, 1.4, -.4, 1.1, 1.6, 1.3, pp), pie(3.75, 1.4, 3, -1.75, .8, c['pata'], c['lomo'] * .7, 2)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 1.1, 1.45))
