"""Manul: un cojín con cara de pocos amigos; orejas bajas a los lados, mofletes y cola de tubo anillada."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='a89e8c', lomo='8c8272', claro='c8bfae', crema='ece4d4', raya='4a4238', cola='9c9280', nariz='a86e64', ojo='c8c84a', linea='1a1410', ore='b8a894', garra='6a6052')
TIPOS = [{}, dict(piel='c49a68', lomo='a87e4e', claro='dcb888', crema='f4e6cc', raya='6a4426', cola='b88e5e', ore='d0a878', ojo='d8c23c'), dict(piel='7e7c7a', lomo='66645f', claro='9c9a96', crema='d2cec6', raya='2c2a28', cola='74726e', ore='8c8a84', ojo='a8cc58'), dict(piel='e6e0d2', lomo='d4ccba', claro='f6f2e8', crema='fcfaf4', raya='9a8e7a', cola='dcd4c4', ore='e8e0d0', ojo='7ac0d0')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q); r = mez(c['lomo'], c['piel'], suave(V, 13, 16)); r = mez(r, c['claro'], (_h(q.i, q.j // 4, 0 * q.i, 6) > .7) * .8); r = mez(r, c['crema'], (_h(q.i, q.j // 3, 0 * q.i, 14) > .9) * .7)
        r = mez(r, c['raya'], ((np.abs((L + .4 * np.sin(V) + 40) % 2.6 - 1.3) < .3) & (V < 18.5) & (L > 0)) * .6); return mez(r, c['crema'], suave(V, 20.5, 22) * (q.pieza == 'body') * .7)

    def rostro(q):
        r = mez(c['piel'], c['claro'], (_h(q.i, q.j // 3, 0 * q.i, 6) > .6) * .7); x = np.abs(q.x)
        if q.cara == 'frente':
            r = mez(r, c['raya'], ((_h(q.i // 2, q.j // 2, 0 * q.i, 12) > .68) & (q.y < -2.2)) * .85); r = mez(r, c['crema'], (((x > .9) & (x < 3) & (q.y > -2.2) & (q.y < -1.3)) | (q.y > .8)) * .95)
            return mez(r, c['raya'], ((x > 2.4) & (np.abs(q.y - .6 - (x - 2.4) * .35) < .27)) * .9)
        return mez(r, c['raya'], ((q.cara in ('lado_a', 'lado_b')) & (np.abs((q.y + 40) % 1.8 - .9) < .3) & (q.y > -.5)) * .7)
    cola = lambda q: mez(mez(c['cola'], c['claro'], (_h(q.i, q.j // 3, 0 * q.i, 6) > .7) * .6), c['raya'], (((q.z + 40) % 2 < .6) | ((q.pieza == 'tail_tip') & (q.z > 3.6))) * .95)
    pc, R, T = capa(pelaje, .2, dientes=.8), capa(rostro, .1), capa(cola, .16); N = capa(lambda q: mez(c['piel'], c['raya'], ((np.abs((q.Y + 40) % 1.7 - .8) < .25) & (q.Y < 22)) * .6), .12)
    cuerpo = P('body', (0, 17, 0), cajas=[BC(0, -3.75, -6, 8, 7.5, 6.25, pc), BC(0, -4, 0, 8.5, 8, 6.5, pc)], hijos=[P('tail', (0, -1.5, 6), (-24, 0, 0), cajas=[BC(0, -1.25, -.25, 2.75, 2.5, 4, T)], hijos=[P('tail_tip', (0, 0, 3.5), (18, 0, 0), cajas=[BC(0, -1.25, -.25, 2.75, 2.5, 4.75, T)])])])
    ore = oreja(c['ore'], c['crema'], c['ore'])
    moflete = capa(lambda q: mez(c['crema'], c['raya'], (np.abs((q.y + 40.4) % 2 - 1) < .3) * .8), .16, dientes=.8)
    cabeza = P('head', (0, 14.5, -5.75), cajas=[BC(0, -3.5, -4.25, 7.75, 6, 5, con_ojos(R, 'fiera', t['ojo'], t['linea'], 2, 4)), BC(0, .1, -5.4, 2.75, 2, 1.75, hocico(c['crema'], c['nariz'], c['linea'], .75, .6))],
               hijos=[P('right_beard', (-3.9, .2, -1.8), (0, 0, 8), cajas=[BC(-.35, -1.75, -1.75, 1.75, 4.25, 3.5, moflete)]), P('left_beard', (3.9, .2, -1.8), (0, 0, -8), cajas=[BC(.35, -1.75, -1.75, 1.75, 4.25, 3.5, moflete)]), P('jaw', (0, 1.8, -3), cajas=[BC(0, .1, -2, 2.4, .9, 2.75, boca(c['crema']))])] + orejas(3.5, -2.4, -1.4, lambda l: [BC(0, -1.6, -.5, 1.9, 1.9, 1, ore)], 58))
    del_ = lambda n, x: P(n, (x, 19, -3.75), cajas=[BC(0, -1.75, -1.5, 3, 3.5, 3.25, N), BC(0, 1.5, -1.2, 2.6, 2.25, 2.6, N), pie(5, 3, 3.5, -2, 1.75, c['claro'], c['garra'], 3)])
    tras = lambda n, x: P(n, (x, 19, 4), cajas=[BC(0, -2, -2, 3.25, 3.75, 4, N), BC(0, 1.5, -1, 2.6, 2.25, 2.6, N), pie(5, 3, 3.5, -1.75, 1.75, c['claro'], c['garra'], 3)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 2.4, 2.5))
