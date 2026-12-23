"""Hiena: hombros altos y grupa caída, cuello fuerte, morro negro, orejas redondas y manchas."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='c0ac84', lomo='a08c68', claro='d6c6a2', mancha='463626', negro='2c221c', crin='7a6446', nariz='141010', ojo='a87c34', linea='181210')
TIPOS = [{}, dict(piel='b4ac9c', lomo='948c7c', claro='cac4b6', mancha='342e2a', negro='26221f', crin='4c443c'), dict(piel='6a523c', lomo='503c2c', claro='836a50', mancha='34261b', negro='201813', crin='cdbf9f', ojo='b88840'),
         dict(piel='e6d8b6', lomo='d0be98', claro='f2e8cc', mancha='a48c68', negro='6a5844', crin='c0a880', ojo='d8a850', linea='4a3c2e')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0]); k = SEMILLA[0] // 13

    def pelaje(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V + ruido(q.X * .6, 0, q.Z * .6, 3), 8, 11)); r = mez(r, c['claro'], (suave(V, 15, 17) if q.pieza == 'body' else 0 * V) * .7)
        if k == 1:                           # rayada
            return mez(r, c['mancha'], ((np.abs((L + .8 * ruido(L * .3, V * .4, S * 5, 4) * 3) % 3 - 1.5) < .5) & (V > 9)) * .95)
        if k == 2:                           # parda: manto oscuro y lacio
            return mez(r, c['negro'], ((_h(q.i, q.j // 4, S * 0, 5) > .8)) * .5)
        d, _, z = celdas(S * 5 + .5, V / 2.6, L / 2.6, 11, .5)
        return mez(r, c['mancha'], ((d < .26 + .07 * z) & (V > 8.5) & (V < 19)) * .92)

    def pierna(q):
        r = mez(c['piel'], c['negro'], suave(q.Y, 19, 22) * .8)
        if k in (1, 2):
            return mez(r, c['mancha'], ((q.Y % 2.5 < .8) & (q.Y > 13)) * .9)
        V, L, S = desplegar(q); d, _, z = celdas(S * 5 + .5, V / 2.2, L / 2.2, 15, .5)
        return mez(r, c['mancha'], ((d < .24) & (q.Y < 20)) * .85)

    def rostro(q):
        r = mez(c['lomo'], c['piel'], suave(q.y, -3.5, -1.5)); x = np.abs(q.x)
        if q.cara == 'frente':
            r = mez(r, c['negro'], ((x < 1.6) & (q.y > -.6)) * .7)
        return mez(r, c['negro'], (q.y > 2) * .4)
    crin = lambda q: mez(c['crin'], c['negro'], ((_h(q.i, q.j // 3, 0 * q.i, 4) > .7) | (q.b < -.5) * (k != 2)) * .7)
    pc, pp, R, C = capa(pelaje, .11, dientes=.6), capa(pierna, .07), capa(rostro, .06), capa(crin, .18, dientes=.8)
    cuerpo = P('body', (0, 11.5, 0), (-12, 0, 0), cajas=[BC(0, -4.5, -8.5, 7.5, 9, 8.5, pc), BC(0, -4, 0, 6.5, 7.5, 7.5, pc)], hijos=[
        P('mane', (0, -4.1, -8), cajas=[BC(0, -2, -1, 2.5, 2.25, 8, C), BC(0, -1, 6.5, 1.5, 1.25, 5, C)]),
        P('tail', (0, -2.5, 7), (35, 0, 0), cajas=[BC(0, 0, -.5, 1.25, 4.5, 1.25, pc)], hijos=[P('tail_tip', (0, 4, 0), cajas=[BC(0, 0, -.75, 2, 4, 2, capa(c['negro'], .16))])])])
    ore = oreja(c['negro'], mez(c['claro'], c['negro'], .25), c['lomo'])
    cabeza = P('head', (0, 8, -8), cajas=[
        BC(0, -3.75, -5, 7, 6.75, 6, con_ojos(R, 'fiera', t['ojo'], t['linea'], 1, 3)), BC(0, -.75, -8.75, 4, 3.5, 4.25, hocico(lambda q: mez(c['negro'], c['piel'], suave(q.c, .3, 1) * .7), c['nariz'], c['linea'] * .5, 1.25, 1)),
    ], hijos=[P('jaw', (0, 2.5, -4), cajas=[BC(0, 0, -4, 3.5, 1.25, 4.75, boca(c['negro']))])] + orejas(2.6, -3.3, -1.5, lambda l: [BC(0, -2.5, -.5, 3, 2.75, 1, ore), BC(0, -3, -.5, 2, .5, 1, capa(c['negro']))], 22))
    del_ = lambda n, x: P(n, (x, 13, -5.5), cajas=[BC(0, -3.5, -2, 3.5, 7.5, 4, pc), BC(0, 4, -1.25, 2.5, 5.5, 2.5, pp), pie(11, 3.25, 3.75, -2, 1.5, c['negro'], c['negro'] * .5, 3)])
    tras = lambda n, x: P(n, (x, 16, 5), cajas=[BC(0, -3.5, -2.25, 3.25, 7, 4.5, pc), BC(0, 3.5, -.5, 2.25, 3, 2.25, pp), pie(8, 3, 3.5, -1.5, 1.5, c['negro'], c['negro'] * .5, 3)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 2.3, 2.1))
