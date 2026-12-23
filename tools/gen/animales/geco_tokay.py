"""Geco tokay: gris azulado con lunares naranjas, ojazos amarillos y ventosas en los dedos."""
from animales.reptil import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(lomo='6c90a8', lomo2='4e6e86', vientre='ccd8dc', mota='ec7a2c', ojo='e8c828', anillo='ecf0f0', linea='141a20', punto='c4dce6')
TIPOS = [{}, dict(lomo='8e9e6e', lomo2='6c7c4c', vientre='d4dcc0', mota='dc5c1e', punto='c8d4a4'), dict(lomo='4e5a68', lomo2='343e4a', vientre='98a4a8', mota='d06e2a', punto='8898a8'), dict(lomo='7eb6ce', lomo2='5a94b0', vientre='e0eef0', mota='f4ae34', ojo='f0e060', punto='d0ecf4')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def piel(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['lomo2'], (_h(q.i // 2, q.j // 2, 0 * q.i, 5) > .66) * .5); r = mez(r, c['punto'], manchas(q, 1.5, .24, 21, .5) * .8); r = mez(r, c['mota'], manchas(q, 1.9, .34, 5, .7) * (V < 22) * 1.0)
        if 'tail' in q.pieza:
            r = mez(r, c['anillo'], ((q.z + 40) % 2.5 < .75) * .8)
        r = mez(r, c['vientre'], suave(V, 21.9, 22.5) * (q.pieza == 'body')); return esc(q, r, c['lomo2'], c['punto'], 2, .15)

    def rostro(q):
        r = mez(c['lomo'], c['mota'], ((_h(q.i // 2, q.j // 2, 0 * q.i, 9) > .8) & (q.y < .6)) * .95); r = mez(r, c['punto'], (_h(q.i // 2, q.j // 2, 0 * q.i, 12) > .84) * .7); return mez(r, c['vientre'], ((q.y > .6) & (q.cara != 'arriba')) * .7)

    def morro(q):
        x = np.abs(q.x); return mez(rostro(q), c['linea'], ((q.cara == 'frente') & (np.abs(x - .5) < .26) & (q.j == 0)) * .9 + ((q.j == q.h - 1) & (q.cara != 'arriba')) * .55)
    M, R, H = capa(piel, .03, tipo='cuero'), capa(rostro, .03, tipo='cuero'), capa(morro, .02, tipo='cuero')
    cuerpo = P('body', (0, 20, 0), cajas=[BC(0, -1.4, -4.5, 4.25, 3.25, 3.75, M), BC(0, -1.75, -1.1, 5.25, 3.9, 3.9, M), BC(0, -1.4, 2.5, 4.25, 3.1, 2.25, M)], hijos=[
        P('tail', (0, 0, 4.4), (-5, 0, 0), cajas=[BC(0, -1.1, -.4, 2.6, 2.4, 3.6, M)], hijos=[P('tail_mid', (0, .1, 3), cajas=[BC(0, -.9, -.25, 2, 1.9, 3.5, M)], hijos=[P('tail_tip', (0, .1, 3), cajas=[BC(0, -.6, -.25, 1.25, 1.25, 3.25, M)])])])])
    ojo = ojo_s(t['ojo'], t['linea'], piel, c['punto'])
    cabeza = P('head', (0, 19.25, -4.25), cajas=[BC(0, -1.6, -3.5, 5.5, 3, 4, R), BC(0, -.6, -5, 4.1, 2, 2, H), BC(-1.75, -2.25, -3.6, 2.1, 2.1, 2, ojo), BC(1.75, -2.25, -3.6, 2.1, 2.1, 2, ojo)], hijos=[P('jaw', (0, 1.3, -.5), cajas=[BC(0, -.05, -4.25, 4, .9, 4.25, boca(c['vientre']))])])

    D, T = pata(piel, c['lomo2'], c['mota'], 1.4, 1.3, 2.4, 2.6, .7, 5), pata(piel, c['lomo2'], c['mota'], 1.6, 1.3, 2.6, 2.75, .7, 5)
    return P('root', hijos=[cuerpo, cabeza] + patas((D, 1.9, 20.5, -3), (T, 1.9, 20.5, 2.9)))
