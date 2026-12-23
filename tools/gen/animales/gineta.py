"""Gineta: fina como un hurón, manchada en hileras, cara de zorrillo y cola anillada más larga que ella."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='c0aa86', lomo='a48e6a', claro='d8c6a4', vientre='ece2cc', mancha='2a1e16', hocico='4a382a', nariz='6a463e', ojo='a8641c', linea='100a08', ore='e8c8b4', pata='3c2e24', cola='cdb892')
TIPOS = [{}, dict(piel='8e8a84', lomo='74706a', claro='aeaaa2', vientre='dcd8d0', mancha='1c1a1a', cola='a29e96', pata='2a2828'), dict(piel='c08650', lomo='a46c38', claro='d8a470', vientre='f0dcbc', mancha='4a2412', cola='cc9660', pata='4a2a18', hocico='6a4026'), dict(piel='2e2826', lomo='221d1c', claro='3e3634', vientre='4a4240', mancha='100c0c', cola='342e2c', pata='161212', hocico='1a1514', ore='8a6a60', ojo='d8a030')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q); r = mez(c['lomo'], c['piel'], suave(V, 14, 16.5)); r = mez(r, c['claro'], (_h(q.i, q.j // 3, 0 * q.i, 6) > .8) * .5)
        fi = np.floor((V - 13.4) / 1.45); u = (L + fi * .8 + 40) % 2; r = mez(r, c['mancha'], ((u < 1.25) & (((V - 13.4) % 1.45) < .85) & (V > 13.4) & (V < 19)) * .92)
        r = mez(r, c['mancha'], ((V < 13.1) & (L > -5)) * .85); return mez(r, c['vientre'], ((V > 19.2) & (q.pieza == 'body')) * .9)

    def rostro(q):
        r = mez(c['lomo'], c['piel'], suave(q.y, -2.4, -1)); x = np.abs(q.x)
        if q.cara == 'frente':
            return mez(r, c['vientre'], (((x > .55) & (x < 1.9) & ((q.y < -1.7) | (q.y > .35)))) * .95)
        return mez(r, c['mancha'], ((q.cara in ('lado_a', 'lado_b')) & (np.abs(q.y + .3) < .3)) * .7)
    cola = lambda q: mez(c['cola'], c['mancha'], (((q.z + 60) % 2.3 < 1.05) | ((q.pieza == 'tail_tip') & (q.z > 4))) * .95)
    pc, R, T, N = capa(pelaje, .06, dientes=.2), capa(rostro, .05), capa(cola, .13, dientes=.3), capa(lambda q: mez(c['piel'], c['pata'], suave(q.Y, 19.5, 21.5)), .06)
    cuerpo = P('body', (0, 17, 0), cajas=[BC(0, -2.4, -6, 4.25, 4.4, 5.75, pc), BC(0, -2.6, -.5, 4.5, 4.75, 6.75, pc)], hijos=[P('tail', (0, -1.6, 6), (-18, 0, 0), cajas=[BC(0, -1, -.25, 2.1, 2, 5, T)], hijos=[P('tail_mid', (0, 0, 4.5), (12, 0, 0), cajas=[BC(0, -1, -.25, 2, 2, 5.25, T)], hijos=[P('tail_tip', (0, 0, 4.75), (14, 0, 0), cajas=[BC(0, -.85, -.25, 1.75, 1.75, 5.25, T)])])])])
    ore = oreja(c['piel'], c['ore'], c['lomo'], .5, -.4); moro = lambda q: mez(c['hocico'], c['vientre'], ((q.b > .2) & (q.cara != 'arriba')) * .95)
    cabeza = P('head', (0, 15.75, -5.75), cajas=[BC(0, -2.25, -3.25, 4.25, 3.75, 3.75, con_ojos(R, 'chico', t['ojo'], t['linea'], 1, 2)), BC(0, -.25, -5.25, 2, 1.65, 2.5, hocico(moro, c['nariz'], c['linea'], .75, .6))],
               hijos=orejas(1.5, -2, -.8, lambda l: [BC(0, -2, -.5, 1.75, 2.25, 1, ore)], 18) + [P('jaw', (0, 1.15, -2.6), cajas=[BC(0, .1, -2.1, 1.6, .75, 2.5, boca(c['vientre']))])])
    del_ = lambda n, x: P(n, (x, 18.5, -4.25), cajas=[BC(0, -1.25, -1, 1.75, 3, 2.1, pc), BC(0, 1.5, -.75, 1.4, 3.25, 1.5, N), pie(5.5, 1.75, 2.25, -1.4, .9, c['pata'], c['pata'] * .5, 3)])
    tras = lambda n, x: P(n, (x, 18.25, 4.5), cajas=[BC(0, -1.5, -1.5, 2, 3.75, 3.1, pc), BC(0, 1.75, -.5, 1.4, 3.25, 1.5, N), pie(5.75, 1.75, 2.4, -1.15, .9, c['pata'], c['pata'] * .5, 3)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 1.5, 1.5))
