"""Salamandra gigante: plancha de barro con papada de volantes, ojitos de alfiler y cola de remo."""
from animales.reptil import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(lomo='6e5c44', lomo2='54442e', vientre='a89878', mota='2e2418', claro='8a765a', ojo='d8c8a0', linea='120c08')
TIPOS = [{}, dict(lomo='7e6c52', lomo2='62523a', vientre='b8a888', mota='3a2e20', claro='9c886a'), dict(lomo='5a4e44', lomo2='423830', vientre='988878', mota='241a14', claro='766858'), dict(lomo='dc8e4e', lomo2='c4743a', vientre='f0c898', mota='8a4a1a', claro='f0ae72')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def piel(q):
        V, L, S = desplegar(q)
        n = ruido(q.X * .3, q.Y * .4, q.Z * .3, 5); r = mez(c['lomo'], c['lomo2'], suave(n, .4, .6) * .8); r = mez(r, c['claro'], suave(n, .62, .75) * .6)
        r = mez(r, c['mota'], manchas(q, 2.4, .33, 5, .9) * .85); r = mez(r, c['claro'], ((_h(q.i, q.j, 0 * q.i, 8) > .93)) * .7)
        return mez(r, c['vientre'], suave(V, 22.2, 23) * (q.pieza not in ('shin', 'foot')) * .8)

    def rostro(q):
        x = np.abs(q.x); r = piel(q); v = (_h(q.i // 2, q.j // 2, 0 * q.i, 8) > .72) & (q.cara != 'abajo'); r = mez(r, c['claro'], v * .75)
        r = mez(r, c['linea'], ((q.cara != 'arriba') & (q.cara != 'abajo') & (q.j == q.h - 2)) * .75)
        if q.cara == 'frente':
            r = mez(r, c['linea'], ((np.abs(x - .75) < .26) & (q.j == 1)) * .9); ojo = (np.abs(x - 2.75) < .5) & (q.j < 2); r = mez(r, c['linea'], ojo * 1.0); r = mez(r, c['ojo'], ((np.abs(x - 2.5) < .26) & (q.j == 0)) * 1.0)
        return r
    M_, R = capa(piel, .03, tipo='liso'), capa(rostro, .03, tipo='liso'); F = capa(lambda q: mez(c['claro'], c['lomo2'], (((q.z if q.cara != 'frente' else q.x) + 40) % 1.5 < .6) * .8), .03, tipo='liso')
    cuerpo = P('body', (0, 21, 0), cajas=[BC(0, -1.9, -7, 7, 3.9, 6, M_), BC(0, -2.1, -1.25, 7.75, 4.4, 5.5, M_), BC(0, -1.8, 4, 6.5, 3.8, 3.5, M_), BC(-4.1, .1, -6, 1, 1.25, 11.5, F), BC(4.1, .1, -6, 1, 1.25, 11.5, F)], hijos=[
        P('tail', (0, 0, 7.25), (0, 0, 0), cajas=[BC(0, -1.9, -.4, 4, 3.9, 4.5, M_)], hijos=[P('tail_mid', (0, 0, 3.75), cajas=[BC(0, -2.3, -.25, 2.4, 4.5, 4.5, M_)], hijos=[P('tail_tip', (0, 0, 4), cajas=[BC(0, -2.1, -.25, 1.4, 4, 3.75, M_), BC(0, -1.4, 3.25, 1, 2.6, 1.25, M_)])])])])
    cabeza = P('head', (0, 21, -6.75), cajas=[BC(0, -1.75, -5.5, 7.75, 2.75, 6, R), BC(0, -1.4, -6.5, 6, 2.25, 1.25, R)], hijos=[P('jaw', (0, .9, -.5), cajas=[BC(0, 0, -5.6, 7.25, 1.25, 5.9, boca(mez(c['vientre'], c['lomo'], .4)))])])
    D, T = pata(piel, c['lomo2'], c['claro'], 1.9, 1.3, 2.4, 2.6, .9, 4), pata(piel, c['lomo2'], c['claro'], 2.1, 1.3, 2.5, 2.75, .9, 5)
    return P('root', hijos=[cuerpo, cabeza] + patas((D, 3.1, 21, -4.25), (T, 2.9, 21, 5)))
