"""Lagarto de gorguera: flaco y normal... hasta que abre el paraguas del cuello."""
from animales.reptil import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(lomo='9a8468', lomo2='6c5844', vientre='d0c0a4', mota='b8a486', ojo='c8902c', anillo='54443a', cabeza='a48e72', linea='140e0a', garra='3a2c22', gor='c85a2a', gor2='e8b03c', gor3='7a5a40', boca='f0a8a0')
TIPOS = [{}, dict(lomo='7e7468', lomo2='544c44', vientre='c0b8a8', mota='9a9082', cabeza='8a8074', gor='d8a030', gor2='f2dc7a', gor3='6a6052'), dict(lomo='b06a42', lomo2='7c4226', vientre='e0b894', mota='cc8a60', cabeza='b8744a', gor='d83a24', gor2='f08a3c', gor3='7c4428'), dict(lomo='4e4640', lomo2='302a26', vientre='8a8078', mota='665c54', cabeza='544a44', gor='a83a5a', gor2='e8849a', gor3='3a322e')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def piel(q):
        V, L, S = desplegar(q); r = mez(c['lomo'], c['mota'], (_h(q.i // 2, q.j // 2, 0 * q.i, 5) > .7) * .6)
        r = mez(r, c['lomo2'], ((np.abs((L + .5 * np.sin(V * 2) + 40) % 2.6 - 1.3) < .5) & (V < 20.5)) * .65) if q.pieza == 'body' else r
        r = mez(r, c['anillo'], ((q.z + 40) % 2.4 < .9) * .75) if 'tail' in q.pieza else r; r = mez(r, c['vientre'], suave(V, 20.5, 21.5) * (q.pieza == 'body') * .9); return esc(q, r, c['lomo2'], c['mota'], 2, .16)

    def rostro(q):
        r = mez(c['cabeza'], c['lomo2'], (_h(q.i // 2, q.j // 2, 0 * q.i, 5) > .7) * .4); return mez(r, c['vientre'], ((q.y > .5) & (q.cara != 'arriba')) * .7)

    def gorg(q):         # varillas, manchas de colores y el borde dentado
        if q.cara not in ('frente', 'detras'):
            return np.zeros(q.X.shape + (3,)), np.zeros(q.X.shape)
        u = (q.i if q.cara == 'frente' else q.w - 1 - q.i) / K; u = u if q.pieza == 'left_frill' else (q.w / K - .5 - u) if q.pieza == 'right_frill' else np.abs(u - q.w / K / 2.0)
        v = q.j / K - (4.5 if q.pieza != 'frill_low' else 0); rad = np.sqrt(u ** 2 + v ** 2); ang = np.arctan2(v, u + .01); R_ = 6.4 + .35 * np.sin(ang * 22)
        r = mez(c['gor3'], c['gor'], suave(rad, 1.6, 3) * (rad < 5.2) * 1.0); r = mez(r, c['gor2'], ((_h((ang * 5).astype(int) + 20, (rad * 1.1).astype(int), 0 * q.i, 5) > .55) & (rad > 2) & (rad < 5.4)) * .9); r = mez(r, c['gor3'], (np.abs((ang * 3.2 + 40) % 1 - .5) < .09) * .6)
        if q.cara == 'detras':
            r = mez(r, c['lomo'], .55)
        return r, (rad < R_) * 1.0
    M, R = capa(piel, .04, tipo='cuero'), capa(rostro, .04, tipo='cuero'); esp = gorg
    cuerpo = P('body', (0, 19, 0), cajas=[BC(0, -1.6, -4, 3.75, 3.5, 4.25, M), BC(0, -1.75, 0, 4, 3.75, 4, M)], hijos=[P('tail', (0, -.2, 3.75), (-4, 0, 0), cajas=[BC(0, -1.1, -.25, 2.25, 2.25, 4.75, M)], hijos=[P('tail_mid', (0, .1, 4.25), cajas=[BC(0, -.75, -.25, 1.5, 1.5, 5, M)], hijos=[P('tail_tip', (0, .1, 4.5), cajas=[BC(0, -.5, -.25, 1, 1, 5.5, M)])])])])
    cabeza = P('head', (0, 17.75, -4), cajas=[BC(0, -1.6, -3.1, 3.5, 2.75, 3.6, con_ojos(R, 'chico', t['ojo'], t['linea'], 1, 1)), BC(0, -.6, -4.75, 2.25, 1.6, 2, capa(rostro, .03, tipo='cuero'))],
               hijos=[P('jaw', (0, .9, -.5), cajas=[BC(0, .1, -4, 2.4, .8, 4.25, boca(c['vientre']))]),
                      P('left_frill', (1.2, 0, .3), (0, -70, 0), cajas=[B((0, -4.5, -.15), (6.5, 9, .3), esp)]), P('right_frill', (-1.2, 0, .3), (0, 70, 0), cajas=[B((-6.5, -4.5, -.15), (6.5, 9, .3), esp)]), P('frill_low', (0, .9, .2), (62, 0, 0), cajas=[BC(0, 0, -.15, 8, 6, .3, esp)])])
    D_, T = pata(piel, c['lomo2'], c['garra'], 1.25, .8, 2.2, 1.9), pata(piel, c['lomo2'], c['garra'], 1.5, .9, 3, 2.1)
    return P('root', hijos=[cuerpo, cabeza] + patas((D_, 1.6, 19.5, -2.75), (T, 1.6, 19.5, 2.75)))
