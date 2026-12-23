"""Salamandra de cueva: naranja brillante con lunares negros, esbelta y de ojos saltones."""
from animales.reptil import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(lomo='ec7c2c', lomo2='d4621a', vientre='f4c088', mota='1a1210', ojo='e8b83a', claro='f8a45a', linea='140c08')
TIPOS = [{}, dict(lomo='dcc434', lomo2='c4a81c', vientre='f0e898', mota='2a2010', claro='f0e068'), dict(lomo='cc4c3c', lomo2='ac3226', vientre='e89878', mota='2a1210', claro='e47a62'), dict(lomo='3e3e3e', lomo2='2c2c2c', vientre='5a5a5a', mota='ec7c2c', claro='565656')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def piel(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['lomo2'], (_h(q.i // 2, q.j // 2, 0 * q.i, 5) > .7) * .4); r = mez(r, c['claro'], ((q.cara == 'arriba') & (np.abs(q.x) < .5)) * .5); r = mez(r, c['vientre'], suave(V, 22.2, 22.8) * (q.pieza not in ('shin', 'foot')) * .9)
        if q.pieza == 'body':
            r = mez(r, c['lomo2'] * .85, (((L + 40) % 1.6 < .3) & (V > 21) & (V < 22.6)) * .5)
        return mez(r, c['mota'], manchas(q, 1.35, .3, 5, .8) * (V < 22.3) * (q.pieza not in ('foot',)))

    def rostro(q):
        x = np.abs(q.x); r = mez(c['lomo'], c['mota'], ((_h(q.i // 2, q.j // 2, 0 * q.i, 9) > .78) & (q.cara != 'frente')) * 1.0); r = mez(r, c['vientre'], ((q.y > .5) & (q.cara != 'arriba')) * .8); r = mez(r, c['linea'], ((q.cara not in ('arriba', 'abajo')) & (np.abs(q.y - .75) < .26)) * .5)
        return mez(r, c['linea'], ((q.cara == 'frente') & (np.abs(x - .5) < .26) & (q.j == 3)) * .8)
    M_, R = capa(piel, .02, tipo='liso'), capa(rostro, .02, tipo='liso'); ojo = ojo_s(t['ojo'], t['linea'], c['mota'] if SEMILLA[0] // 13 != 3 else c['lomo'], c['mota'])
    cuerpo = P('body', (0, 21, 0), cajas=[BC(0, -1.25, -4.25, 3.1, 2.75, 3.75, M_), BC(0, -1.4, -1, 3.5, 3, 3.5, M_), BC(0, -1.25, 2.25, 3, 2.75, 2, M_)], hijos=[
        P('tail', (0, 0, 4), (0, 0, 0), cajas=[BC(0, -1.1, -.4, 2.1, 2.4, 3.75, M_)], hijos=[P('tail_mid', (0, .1, 3.1), cajas=[BC(0, -1, -.25, 1.5, 2, 3.75, M_)], hijos=[P('tail_tip', (0, .1, 3.25), cajas=[BC(0, -.7, -.25, 1, 1.4, 3.75, M_)])])])])
    cabeza = P('head', (0, 20.6, -4), cajas=[BC(0, -1.4, -3.4, 3.9, 2.6, 3.9, R), BC(0, -.2, -4.1, 3, 1.4, 1, R), BC(-1.4, -2.1, -3.55, 1.6, 2, 1.75, ojo), BC(1.4, -2.1, -3.55, 1.6, 2, 1.75, ojo)], hijos=[P('jaw', (0, 1.1, -.5), cajas=[BC(0, -.05, -2.75, 3.5, .7, 3, boca(c['vientre']))])])
    D, T = pata(piel, c['lomo2'], c['vientre'], 1, 1.1, 1.75, 1.6, .6), pata(piel, c['lomo2'], c['vientre'], 1.1, 1.1, 1.9, 1.75, .6, 5)
    return P('root', hijos=[cuerpo, cabeza] + patas((D, 1.25, 21.25, -2.75), (T, 1.25, 21.25, 2.75)))
