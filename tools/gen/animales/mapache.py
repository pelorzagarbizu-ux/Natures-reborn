"""Mapache: antifaz negro, cejas blancas, lomo gris encorvado, manos negras y cola anillada."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='8c8680', lomo='605b57', claro='b4aea6', negro='201d1c', crema='f0ece2', nariz='141212', ojo='5a3a20', linea='0e0c0c')
TIPOS = [{}, dict(piel='a87048', lomo='744628', claro='d2a676', negro='3e261a', crema='f2e4cc', ojo='6a3a1c'), dict(piel='34302d', lomo='1e1b1a', claro='4c4742', negro='0e0c0c', crema='645e57', ojo='a87420'),
         dict(piel='e8dfcc', lomo='d0c2aa', claro='f6f0e4', negro='b8a08c', crema='fdfaf4', nariz='d8909a', ojo='c02c2c', linea='9a8474')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V + 1.2 * ruido(q.X * .7, 0, q.Z * .7, 3), 13.5, 16)); r = mez(r, c['claro'], suave(V, 17.5, 19.5) * .8 * (q.pieza == 'body'))
        return mez(r, c['negro'], ((_h(q.i, q.j // 3, S * 0, 5) > .88) & (V < 16)) * .5)

    def rostro(q):
        x = np.abs(q.x)
        r = mez(c['lomo'], c['piel'], suave(q.y, -3.5, -2))
        if q.cara == 'frente':
            r = mez(r, c['crema'], ((x > .9) & (q.y > -2.1) & (q.y < -1.4)) | (q.y > 1.4)); r = mez(r, c['negro'], ((x > .9) & (q.y > -1.4) & (q.y < 1.4)) | ((x < .5) & (q.y < 0)))
        elif q.cara in ('lado_a', 'lado_b'):
            fr = q.z < -1.5
            r = mez(r, c['negro'], fr & (q.y > -1.1) & (q.y < 1.4)); r = mez(r, c['crema'], fr & (((q.y > -2.1) & (q.y < -1.1)) | (q.y > 1.4)))
        return r
    cola = lambda q: mez(c['claro'], c['negro'], (((q.z + (5 if q.pieza == 'tail_tip' else 0) + .5) % 2.75 < 1.2) | ((q.pieza == 'tail_tip') & (q.z > 4.6))) * 1.0)
    pc, R, pco, N = capa(pelaje, .15, dientes=.9), capa(rostro, .05), capa(cola, .14), capa(lambda q: mez(c['negro'], c['piel'], suave(q.Y, 20.5, 19)), .1)
    cuerpo = P('body', (0, 17.5, 0), cajas=[BC(0, -3.25, -5, 7, 6.5, 5, pc), BC(0, -4, -.5, 8, 7.5, 6.5, pc), BC(0, -4.75, .5, 5, 1, 4, pc)], hijos=[
        P('tail', (0, -1.5, 5.5), (-28, 0, 0), cajas=[BC(0, -1.75, -.5, 3.5, 3.5, 5.75, pco)], hijos=[P('tail_tip', (0, 0, 5), (8, 0, 0), cajas=[BC(0, -1.75, -.25, 3.5, 3.5, 5.75, pco)])])])

    def ore(q):
        if q.cara == 'frente':
            return mez(c['crema'], c['lomo'], (np.abs(q.a) < .45) & (q.b > -.3))
        return mez(c['lomo'], c['crema'], (q.b < -.6) * 1.0)
    cabeza = P('head', (0, 16.5, -5), cajas=[
        BC(0, -3.25, -4, 8, 6, 5, con_ojos(R, 'dulce', t['ojo'], t['linea'], 2, 4)), BC(-4.25, .5, -2.5, 1, 2.25, 2.5, capa(c['crema'], .1)), BC(4.25, .5, -2.5, 1, 2.25, 2.5, capa(c['crema'], .1)),
        BC(0, .25, -6.5, 3, 2.25, 3, hocico(lambda q: c['crema'] if q.cara != 'arriba' else mez(c['crema'], c['lomo'], (np.abs(q.x) < .6) * .7), c['nariz'], c['linea'], 1, 1)),
    ], hijos=orejas(2.9, -2.8, -1.6, lambda l: [BC(0, -1.75, -.5, 2.5, 2.25, 1, capa(ore, .03))], 18))
    del_ = lambda n, x: P(n, (x, 18, -3.5), cajas=[BC(0, -.5, -1.25, 2.5, 3.5, 2.5, N), BC(0, 3, -1, 2, 1.75, 2, N), pie(6, 2.5, 3.25, -1.75, 1.25, c['negro'], c['lomo'], 3)])
    tras = lambda n, x: P(n, (x, 18, 3.5), cajas=[BC(0, -1, -1.75, 2.75, 4, 3.5, N), BC(0, 3, -1.25, 2.25, 1.75, 2.5, N), pie(6, 2.75, 3.75, -1.75, 1.25, c['negro'], c['lomo'], 3)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 2.2, 2.5))
