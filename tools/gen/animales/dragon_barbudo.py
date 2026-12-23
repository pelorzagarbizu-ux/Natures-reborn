"""Dragón barbudo: panqueque con pinchos, cabeza en flecha y una barba que se oscurece cuando se enfada."""
from animales.reptil import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(lomo='c49a64', lomo2='8e6a40', vientre='ecdcb8', mota='e0c08a', ojo='6a3c14', anillo='9a7446', cabeza='c8a26e', linea='1a120c', garra='4a3826', pua='e8d4a4', barba='5a4a3c')
TIPOS = [{}, dict(lomo='d8742c', lomo2='a04a18', vientre='f4d0a0', mota='f09a50', anillo='b85a20', cabeza='e08a40', pua='f8c890', barba='6a3420'), dict(lomo='8a8478', lomo2='5e594f', vientre='c8c2b4', mota='a8a294', anillo='6c675c', cabeza='948e82', pua='ccc6b8', barba='34312c'), dict(lomo='ece4d0', lomo2='c8bca0', vientre='faf6ea', mota='f8f2e2', anillo='d4c8ac', cabeza='f0e8d6', pua='fcf8ee', barba='b8a888', ojo='3a2a4a')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def piel(q):
        V, L, S = desplegar(q); r = mez(c['lomo'], c['mota'], (_h(q.i // 2, q.j // 2, 0 * q.i, 5) > .64) * .7)
        if q.pieza == 'body':
            r = mez(r, c['lomo2'], ((np.abs((L + 40) % 2.7 - 1.3) < .55) & (np.abs(q.X) > .9) & (V < 21)) * .7); r = mez(r, c['mota'], ((np.abs((L + 41.3) % 2.7 - 1.3) < .5) & (np.abs(np.abs(q.X) - 1.8) < .7) & (V < 20.5)) * .8)
        r = mez(r, c['anillo'], ((q.z + 40) % 2 < .8) * .7) if 'tail' in q.pieza else r; r = mez(r, c['vientre'], suave(V, 21.8, 22.4) * (q.pieza == 'body') * .9); return esc(q, r, c['lomo2'], c['mota'], 2, .2)

    def rostro(q):
        r = mez(c['cabeza'], c['lomo2'], (_h(q.i // 2, q.j // 2, 0 * q.i, 5) > .72) * .5); return mez(r, c['vientre'], ((q.y > .5) & (q.cara != 'arriba')) * .5)
    M, R = capa(piel, .05, tipo='cuero'), capa(rostro, .04, tipo='cuero')

    def puas(q):         # hilera de pinchos que apuntan hacia fuera
        r = mez(c['pua'], c['lomo2'], (q.i % 3 == 2) * .6); lado = q.x if q.cara in ('arriba', 'abajo') else 0 * q.x
        if q.cara in ('arriba', 'abajo'):
            f = np.abs(q.a * .5 + (.5 if np.mean(q.x) > 0 else -.5)); return r, ((q.j % 3 < 2) | (f < .35)) * 1.0
        return r, (q.i % 3 < 2) * 1.0

    def barba(q):
        r = mez(c['barba'], c['cabeza'], (q.j == 0) * .6); r = mez(r, c['pua'], ((q.i % 3 == 1) & (q.j >= q.h - 2)) * .7); return r, ((q.j < q.h - 1) | (q.i % 3 != 0)) * 1.0
    cuerpo = P('body', (0, 20.5, 0), cajas=[BC(0, -1.4, -4, 5.25, 3.25, 2.75, M), BC(0, -1.6, -1.5, 7.25, 3.75, 4.25, M), BC(0, -1.3, 2.5, 5, 3.1, 1.75, M), BC(-4.1, .4, -3.25, 1.25, .6, 6.5, puas), BC(4.1, .4, -3.25, 1.25, .6, 6.5, puas)], hijos=[P('tail', (0, 0, 4), (-3, 0, 0), cajas=[BC(0, -1.1, -.3, 3, 2.25, 3.5, M)], hijos=[P('tail_mid', (0, .1, 3), cajas=[BC(0, -.8, -.25, 2, 1.75, 3.75, M)], hijos=[P('tail_tip', (0, .1, 3.25), cajas=[BC(0, -.5, -.25, 1.1, 1.1, 4, M)])])])])
    cabeza = P('head', (0, 19.5, -3.75), cajas=[BC(0, -1.6, -2.75, 4.75, 2.75, 3.25, con_ojos(R, 'chico', t['ojo'], t['linea'], 1, 1)), BC(0, -.1, -4, 3, 1.25, 1.75, R), BC(0, -1.4, .1, 5.75, 1, .8, puas)],
               hijos=[P('jaw', (0, .9, -.5), cajas=[BC(0, .1, -3.25, 3.25, .8, 3.5, boca(c['vientre']))]), P('beard', (0, 1, -.6), cajas=[BC(0, 0, -1.6, 4.75, 1.75, 2.5, barba)])])
    D_, T = pata(piel, c['lomo2'], c['garra'], 1.4, 1.0, 2.3, 2), pata(piel, c['lomo2'], c['garra'], 1.5, 1.0, 2.5, 2.1)
    return P('root', hijos=[cuerpo, cabeza] + patas((D_, 2.2, 20.75, -2.75), (T, 2.2, 20.75, 2.75)))
