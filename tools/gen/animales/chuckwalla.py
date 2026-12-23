"""Chuckwalla: panzón con la piel dos tallas grande, cabeza oscura y cola de zanahoria."""
from animales.reptil import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(lomo='a4825e', lomo2='7c5c3e', vientre='ccb494', mota='c8a478', ojo='3a2410', anillo='dccca8', cabeza='5c4632', linea='14100a', garra='3a2a1c')
TIPOS = [{}, dict(lomo='bc9260', lomo2='946a3e', vientre='d8c098', mota='dcb480', cabeza='70502e'), dict(lomo='6e5e4e', lomo2='4a3c30', vientre='98887a', mota='88765f', anillo='b8a890', cabeza='342a22'), dict(lomo='cc643c', lomo2='9c4022', vientre='e0a888', mota='e49068', anillo='ecd4a8', cabeza='3a2a24')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def piel(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['mota'], (_h(q.i // 2, q.j // 2, 0 * q.i, 5) > .66) * .6)
        if q.pieza == 'body':
            r = mez(r, c['cabeza'], suave(-L + (V - 19) * .3, 2.4, 4.4) * .8); r = mez(r, c['lomo2'], ((np.abs((V + .5 * np.sin(L * 1.2)) % 1.6 - .8) < .22) & (V > 18) & (V < 22)) * .7)
        elif 'tail' in q.pieza:
            r = mez(r, c['anillo'], suave(q.Z, 5, 10) * .7); r = mez(r, c['lomo2'], ((q.z + 40) % 1.5 < .5) * .35)
        else:
            r = mez(r, c['cabeza'], .45)
        r = mez(r, c['vientre'], suave(V, 22, 22.8) * (q.pieza == 'body') * .8); return esc(q, r, c['lomo2'], c['mota'], 2, .18)

    def rostro(q):
        r = mez(c['cabeza'], c['lomo2'], (_h(q.i // 2, q.j // 2, 0 * q.i, 5) > .6) * .6); return mez(r, c['lomo'], ((q.y > .9) & (q.cara != 'arriba')) * .5)

    def morro(q):
        x = np.abs(q.x); return mez(rostro(q), c['linea'], ((q.cara == 'frente') & (np.abs(x - .5) < .26) & (q.j == 0)) * .9 + ((q.j == q.h - 1) & (q.cara != 'arriba')) * .5)
    M, R, H = capa(piel, .04, tipo='cuero'), capa(rostro, .04, tipo='cuero'), capa(morro, .03, tipo='cuero'); F = capa(lambda q: mez(c['lomo2'], c['lomo'], suave(q.a, -.5, 1) * .6), .04, tipo='cuero')
    cuerpo = P('body', (0, 20, 0), cajas=[BC(0, -1.75, -4.25, 5.25, 4, 3.25, M), BC(0, -2, -1.4, 7.25, 4.75, 4.4, M), BC(0, -1.6, 2.6, 5, 3.9, 2, M), BC(-3.7, .4, -.9, .9, 1.4, 3.4, F), BC(3.7, .4, -.9, .9, 1.4, 3.4, F)], hijos=[
        P('tail', (0, .2, 4.25), (-6, 0, 0), cajas=[BC(0, -1.4, -.4, 3.4, 3, 3.5, M)], hijos=[P('tail_mid', (0, .1, 2.9), cajas=[BC(0, -1.1, -.25, 2.5, 2.25, 3, M)], hijos=[P('tail_tip', (0, .1, 2.6), cajas=[BC(0, -.75, -.25, 1.5, 1.5, 2.75, M)])])])])
    cabeza = P('head', (0, 19.25, -4), cajas=[BC(0, -1.75, -2.75, 4.5, 3.4, 3.25, con_ojos(R, 'chico', t['ojo'], t['linea'], 1, 1)), BC(0, -.25, -3.75, 3.25, 1.75, 1.5, H)], hijos=[P('jaw', (0, 1.4, -.5), cajas=[BC(0, -.1, -3, 3.1, .8, 3.2, boca(c['lomo']))])])
    D, T = pata(piel, c['lomo2'], c['garra'], 1.6, 1.1, 2.4, 2.1), pata(piel, c['lomo2'], c['garra'], 1.8, 1.1, 2.6, 2.3)
    return P('root', hijos=[cuerpo, cabeza] + patas((D, 2.3, 20.5, -2.75), (T, 2.3, 20.5, 3)))
