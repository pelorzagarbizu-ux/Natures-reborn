"""Varano de roca: esbelto, cuello alto de vigía, ocelos claros y cola anillada."""
from animales.reptil import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(lomo='6e6858', lomo2='524c3e', vientre='b8b098', mota='d0c4a2', ojo='c88a28', anillo='9a927a', linea='14110c', garra='26221a', lengua='6a5a8a')
TIPOS = [{}, dict(lomo='7e5e42', lomo2='5e422a', vientre='c8a888', mota='dcbc94', anillo='ac8660'), dict(lomo='4c4c46', lomo2='34342e', vientre='8a887a', mota='a09e8c', anillo='74726a'), dict(lomo='8a7a40', lomo2='665626', vientre='d8c888', mota='ecdc80', anillo='c8b45c')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def piel(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['lomo2'], suave(ruido(q.X * .4, q.Y * .4, q.Z * .4, 5), .42, .65) * .7)
        if 'tail' in q.pieza:
            r = mez(r, c['anillo'], (np.abs((q.z + 40) % 2 - .5) < .5) * .85)
        elif q.pieza == 'body':
            a = manchas(q, 1.9, .42, 3, .3); b = manchas(q, 1.9, .2, 3, .3); r = mez(r, c['lomo2'], a * .8); r = mez(r, c['mota'], b)
        else:
            r = mez(r, c['mota'], (_h(q.i // 2, q.j // 2, 0 * q.i, 12) > .82) * .7)
        r = mez(r, c['vientre'], suave(V, 21.6, 22.4) * (q.pieza not in ('foot', 'shin')) * .9); return esc(q, r, c['lomo2'], c['mota'], 2, .22)

    def rostro(q):
        r = piel(q); r = mez(r, c['lomo2'] * .7, ((q.cara in ('lado_a', 'lado_b')) & (np.abs(q.y + .4) < .3)) * .9); return mez(r, c['vientre'], ((q.y > .3) & (q.cara != 'arriba')) * .7)

    def morro(q):
        r = mez(rostro(q), c['mota'], (q.cara == 'arriba') * .25); x = np.abs(q.x); return mez(r, c['linea'], ((q.cara == 'frente') & (np.abs(x - .5) < .26) & (q.j == 0)) * .9 + ((q.j == q.h - 1) & (q.cara != 'arriba')) * .4)
    M, R, H = capa(piel, .03, tipo='cuero'), capa(rostro, .03, tipo='cuero'), capa(morro, .03, tipo='cuero')
    cuerpo = P('body', (0, 19.25, 0), cajas=[BC(0, -1.4, -4, 3.75, 3.1, 3.5, M), BC(0, -1.7, -1, 4.5, 3.6, 3.5, M), BC(0, -1.4, 2.25, 3.6, 3, 2.25, M)], hijos=[
        P('tail', (0, -.1, 4.25), (-8, 0, 0), cajas=[BC(0, -1, -.4, 2.4, 2.25, 4.5, M)], hijos=[P('tail_mid', (0, 0, 3.75), cajas=[BC(0, -.75, -.25, 1.6, 1.6, 4.75, M)], hijos=[P('tail_tip', (0, 0, 4.25), cajas=[BC(0, -.5, -.25, 1, 1.1, 5, M)])])])])
    L_ = capa(c['lengua'], .02, tipo='liso')
    cabeza = P('head', (0, 0, -3.25), (24, 0, 0), cajas=[BC(0, -1.4, -2.75, 3.5, 2.5, 3.25, R), BC(0, -.75, -5, 2.4, 1.75, 2.75, H), BC(-1.2, -1.75, -2.9, 1.5, 1.5, 1.75, ojo_s(t['ojo'], t['linea'], piel, c['lomo2'])), BC(1.2, -1.75, -2.9, 1.5, 1.5, 1.75, ojo_s(t['ojo'], t['linea'], piel, c['lomo2']))],
               hijos=[P('jaw', (0, .9, -.5), cajas=[BC(0, -.1, -4.25, 2.25, .75, 4.5, boca(c['vientre']))]), P('tongue', (0, .85, -4.75), cajas=[BC(0, 0, -1.75, .4, .2, 2.25, L_), BC(-.3, 0, -2.4, .3, .2, .9, L_), BC(.3, 0, -2.4, .3, .2, .9, L_)])])
    cuello = P('neck', (0, 18.75, -3.5), (-30, 0, 0), cajas=[BC(0, -1.1, -3.75, 2.75, 2.4, 4.25, M)], hijos=[cabeza])
    D, T = pata(piel, c['lomo2'], c['garra'], 1.3, 1.2, 2.5, 1.9), pata(piel, c['lomo2'], c['garra'], 1.5, 1.2, 2.75, 2.1)
    return P('root', hijos=[cuerpo, cuello] + patas((D, 1.6, 19.75, -2.6), (T, 1.6, 19.75, 2.9)))
