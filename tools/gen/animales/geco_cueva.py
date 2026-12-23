"""Geco de cueva: fino como una ramita, a franjas, con ojazos encendidos."""
from animales.reptil import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(lomo='c8b898', lomo2='a89470', vientre='ece4d0', mota='7e5c3c', ojo='d8d048', anillo='f4f0e0', linea='1a120c')
TIPOS = [{}, dict(lomo='b0b0a8', lomo2='92928a', vientre='e4e4dc', mota='464e56'), dict(lomo='d8c0a0', lomo2='c0a47e', vientre='f4ece0', mota='b07c48'), dict(lomo='ece4d8', lomo2='d8cec0', vientre='fcf8f0', mota='d8acac', ojo='d83a3a', linea='7a3a36')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def piel(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['lomo2'], (_h(q.i // 2, q.j // 2, 0 * q.i, 5) > .7) * .45); pie_ = q.pieza in ('shin', 'foot')
        if q.pieza == 'body':
            u = (L + 40.6 + .35 * np.abs(q.x)) % 3.0; r = mez(r, c['mota'], ((u < 1.1) & (V < 21.3)) * .95); r = mez(r, c['anillo'], ((u > 1.1) & (u < 1.55) & (V < 21.3)) * .75)
        elif 'tail' in q.pieza:
            u = (q.z + 40.3) % 2.25; r = mez(r, c['mota'], (u < 1.2) * .9); r = mez(r, c['anillo'], ((u > 1.2) & (u < 1.7)) * .8)
        else:
            r = mez(r, c['mota'], (_h(q.i // 2, q.j // 2, 0 * q.i, 12) > .8) * .6)
        return mez(r, c['vientre'], suave(V, 21.2, 21.8) * (q.pieza == 'body') + pie_ * .35)

    def rostro(q):
        r = mez(c['lomo'], c['mota'], ((q.cara == 'arriba') & (((q.i + q.j) % 4 < 1) | (q.c > .6))) * .85); r = mez(r, c['mota'], ((q.cara in ('lado_a', 'lado_b')) & (np.abs(q.y + .3) < .35)) * .8)
        return mez(r, c['vientre'], ((q.y > .5) & (q.cara != 'arriba')) * .85)

    def morro(q):
        x = np.abs(q.x); return mez(mez(c['lomo'], c['vientre'], (q.b > 0) * .7), c['linea'], ((q.cara == 'frente') & (np.abs(x - .5) < .26) & (q.j == 0)) * .8 + ((q.j == q.h - 1) & (q.cara != 'arriba')) * .5)
    B_, R, H = capa(piel, .02, tipo='liso'), capa(rostro, .02, tipo='liso'), capa(morro, .02, tipo='liso')
    cuerpo = P('body', (0, 19.75, 0), cajas=[BC(0, -1.1, -3.75, 3, 2.6, 3.25, B_), BC(0, -1.35, -1, 3.6, 3.1, 3.4, B_), BC(0, -1.1, 2.1, 2.9, 2.5, 1.9, B_)], hijos=[
        P('tail', (0, 0, 3.75), (-8, 0, 0), cajas=[BC(0, -.9, -.4, 2.1, 2, 3, B_)], hijos=[P('tail_mid', (0, .1, 2.4), cajas=[BC(0, -.75, -.25, 1.6, 1.5, 3, B_)], hijos=[P('tail_tip', (0, 0, 2.6), (8, 0, 0), cajas=[BC(0, -.5, -.25, 1, 1, 3, B_)])])])])
    ojo = ojo_s(t['ojo'], t['linea'], lambda q: mez(c['lomo'], c['mota'], .3), c['anillo'])
    cabeza = P('head', (0, 19, -3.5), cajas=[BC(0, -1.5, -2.75, 4, 2.75, 3.25, R), BC(0, -.4, -4, 2.9, 1.65, 1.6, H), BC(-1.4, -2.1, -2.85, 1.6, 2, 1.9, ojo), BC(1.4, -2.1, -2.85, 1.6, 2, 1.9, ojo)], hijos=[P('jaw', (0, 1.1, -.5), cajas=[BC(0, -.05, -3.3, 2.75, .7, 3.4, boca(c['vientre']))])])
    D, T = pata(piel, c['lomo2'], c['anillo'], 1, 1.3, 1.9, 1.75, .6), pata(piel, c['lomo2'], c['anillo'], 1.1, 1.3, 2, 1.9, .6)
    return P('root', hijos=[cuerpo, cabeza] + patas((D, 1.2, 20, -2.5), (T, 1.2, 20, 2.4)))
