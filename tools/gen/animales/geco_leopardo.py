"""Geco leopardo: sonrisa permanente, parpados de estrella y cola gorda a anillos."""
from animales.reptil import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(lomo='dcbc4c', lomo2='c49a30', vientre='f4ead0', mota='43301e', ojo='c8a040', anillo='6a4a28', linea='1a120a', rosa='e8c8a8')
TIPOS = [{}, dict(lomo='ec922e', lomo2='cc701a', vientre='f8dca0', mota='7a421a', anillo='b0601e', rosa='f8d0a0'), dict(lomo='e8e4dc', lomo2='ccc8c0', vientre='f8f6f0', mota='606068', ojo='8a8a94', anillo='84848c', rosa='f0dcd8'), dict(lomo='f4de84', lomo2='dcc05c', vientre='fcf4d0', mota='a8743c', ojo='d84a4a', anillo='c0905a', rosa='f8d8c0', linea='7a3a2a')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def piel(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['lomo2'], (_h(q.i // 2, q.j // 2, 0 * q.i, 5) > .7) * .4)
        if 'tail' in q.pieza:
            r = mez(mez(r, c['vientre'], .3), c['anillo'], ((q.z + 40.4) % 2 < .9) * .85)
        else:
            r = mez(r, c['mota'], manchas(q, 1.55, .36, 5, .7) * (V < 21.3) * .95)
        r = mez(r, c['vientre'], suave(V, 21.2, 21.9) * (q.pieza == 'body')); return mez(r, c['vientre'], ((q.pieza in ('shin', 'foot')) * .55))

    def rostro(q):
        r = mez(c['lomo'], c['mota'], ((_h(q.i // 2, q.j // 2, 0 * q.i, 9) > .78) & (q.y < .4)) * .85); r = mez(r, c['vientre'], ((q.y > .5) & (q.cara != 'arriba')) * .9)
        return mez(r, c['linea'], ((q.cara in ('lado_a', 'lado_b')) & (np.abs(q.y - .75) < .25) & (q.z < -.8)) * .5)

    def morro(q):
        x = np.abs(q.x); r = mez(mez(c['lomo'], c['rosa'], .5), c['vientre'], (q.b > .1) * .7); return mez(r, c['linea'], ((q.cara == 'frente') & (((np.abs(x - .5) < .26) & (q.j == 0)) | ((q.j == q.h - 1) | ((q.j == q.h - 2) & (x > 1.2))))) * .7)
    M, R, H = capa(piel, .03, tipo='liso'), capa(rostro, .03, tipo='liso'), capa(morro, .02, tipo='liso')
    cuerpo = P('body', (0, 19.75, 0), cajas=[BC(0, -1.4, -4, 3.75, 3.25, 3.5, M), BC(0, -1.75, -1, 4.5, 3.9, 3.5, M), BC(0, -1.4, 2.25, 3.6, 3.1, 2.1, M)], hijos=[
        P('tail', (0, .1, 4), (-6, 0, 0), cajas=[BC(0, -1, -.4, 2, 2, 1.9, M), BC(0, -1.4, 1, 3, 2.9, 2.9, M)], hijos=[P('tail_tip', (0, .1, 3.5), cajas=[BC(0, -1.1, -.1, 2.4, 2.25, 2.4, M), BC(0, -.6, 2, 1.25, 1.25, 2, M)])])])
    cabeza = P('head', (0, 18.75, -3.75), cajas=[BC(0, -1.9, -3.25, 4.9, 3.4, 3.75, con_ojos(R, 'chico', t['ojo'], t['linea'], 1, 1)), BC(0, -.1, -4.4, 3.6, 1.6, 1.75, H), BC(-1.6, -2.3, -2.9, 1.6, .75, 1.75, capa(mez(c['lomo'], c['vientre'], .45), .03, tipo='liso')), BC(1.6, -2.3, -2.9, 1.6, .75, 1.75, capa(mez(c['lomo'], c['vientre'], .45), .03, tipo='liso'))],
               hijos=[P('jaw', (0, 1.4, -.5), cajas=[BC(0, -.05, -3.6, 3.4, .75, 3.75, boca(c['vientre']))])])
    D, T = pata(piel, c['lomo2'], c['vientre'], 1.25, 1.1, 2.1, 1.9, .7), pata(piel, c['lomo2'], c['vientre'], 1.4, 1.1, 2.25, 2, .7)
    return P('root', hijos=[cuerpo, cabeza] + patas((D, 1.6, 20.25, -2.6), (T, 1.6, 20.25, 2.6)))
