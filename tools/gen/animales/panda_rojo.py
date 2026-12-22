"""Panda rojo: cara redonda con cejas y mofletes blancos, patas negras y cola gorda anillada."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='c8602a', lomo='a84a1c', claro='dc8246', negro='35201a', blanco='f8efe2', anillo='eeb47c', lagrima='a04218', nariz='1c1310', ojo='4a2814', linea='24140e')
TIPOS = [{}, dict(piel='943a18', lomo='74290e', claro='ac5228', negro='26150f', blanco='eadfd0', anillo='c88454', lagrima='74290e'),
         dict(piel='dea246', lomo='c4842c', claro='eebc6a', negro='6a4828', blanco='faf4e6', anillo='f6dca0', lagrima='b87830'),
         dict(piel='f0e2cc', lomo='dccab0', claro='f8f0e2', negro='d2bca0', blanco='fdfaf4', anillo='e2d0b4', lagrima='e0bca4', nariz='d88a94', ojo='b02828', linea='b89a88')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q)
        return mez(mez(c['lomo'], c['piel'], suave(V, 13, 15.5)), c['negro'], (V > 18.6) * 1.0)

    def rostro(q):
        x = np.abs(q.x)
        r = mez(c['piel'], c['claro'], suave(q.y, -3, -1) * .6)
        if q.cara == 'frente':
            r = mez(r, c['blanco'], ((x > 1.4) & (x < 3.1) & (q.y < -1.4) & (q.y > -2.1)) | ((x > 2.9) & (q.y > .4)) | ((x < 1.6) & (q.y > 0)))
            r = mez(r, c['lagrima'], (x > 1.6) & (x < 2.9) & (q.y > 1))
        elif q.cara in ('lado_a', 'lado_b'):
            r = mez(r, c['blanco'], ((q.y > .4) & (q.c < .1)) * 1.0)
        return r
    cola = lambda q: mez(mez(c['piel'], c['anillo'], ((q.z + (5 if q.pieza == 'tail_tip' else 0) + .75) % 3 < 1.25) * 1.0), c['negro'], ((q.pieza == 'tail_tip') & (q.z > 5)) * 1.0)
    pc, R, pco, N = capa(pelaje, .13, dientes=.9), capa(rostro, .05), capa(cola, .13), capa(lambda q: mez(c['negro'], c['lagrima'], (_h(q.i, q.j // 3, 0 * q.i, 4) > .88) * .3), .12)
    cuerpo = P('body', (0, 17.5, 0), cajas=[BC(0, -3.25, -5, 6.5, 6.5, 5, pc), BC(0, -3.5, 0, 7, 6.75, 6, pc)], hijos=[
        P('tail', (0, -2, 5.5), (-25, 0, 0), cajas=[BC(0, -2, -.5, 4, 4, 5.5, pco)], hijos=[P('tail_tip', (0, 0, 5), (6, 0, 0), cajas=[BC(0, -2.25, -.25, 4.5, 4.5, 6.25, pco)])])])

    def ore(q):
        if q.cara == 'frente':
            return mez(c['blanco'], c['negro'], ((np.abs(q.a) < .4) & (q.b > -.3)) * .85)
        return c['lomo']
    cabeza = P('head', (0, 16, -5), cajas=[
        BC(0, -3.25, -4.25, 7.5, 6, 5, con_ojos(R, 'dulce', t['ojo'], t['linea'], 2, 4)),
        BC(-4.1, .25, -2.75, 1, 2.5, 2.5, capa(c['blanco'])), BC(4.1, .25, -2.75, 1, 2.5, 2.5, capa(c['blanco'])),
        BC(0, .25, -5.75, 3, 2.25, 2, hocico(c['blanco'], c['nariz'], c['linea'], 1, 1)),
    ], hijos=orejas(2.8, -2.8, -1.8, lambda l: [BC(0, -2.25, -.5, 2.75, 2.5, 1, capa(ore, .03))], 20))
    del_ = lambda n, x: P(n, (x, 18, -3.5), cajas=[BC(0, -.5, -1.25, 2.75, 3.5, 2.5, N), BC(0, 3, -1, 2.25, 1.5, 2, N), pie(6, 2.75, 3.25, -1.75, 1.5, c['negro'], c['negro'] * .55, 2)])
    tras = lambda n, x: P(n, (x, 18, 3.5), cajas=[BC(0, -1, -1.75, 3, 4, 3.5, N), BC(0, 3, -1.25, 2.5, 1.5, 2.5, N), pie(6, 2.75, 3.5, -1.75, 1.5, c['negro'], c['negro'] * .55, 2)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 2.1, 2.2))
