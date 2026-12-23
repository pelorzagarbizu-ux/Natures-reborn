"""Ornitorrinco: pico de pato, cuerpo aplastado, pies palmeados y cola de pala."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='7a5438', lomo='553822', claro='98704e', vientre='c09c7a', pico='56606e', pico_os='363e4a', pico_cl='7a8696', pie_='5a5048', ojo='4a2a14', linea='140c08', mancha='c8a888')
TIPOS = [{}, dict(piel='573d2b', lomo='3a291e', claro='745440', vientre='94755a', pico='464f59', pico_os='2c333b', pico_cl='66717e', pie_='463e38', mancha='a08468'), dict(piel='9a6240', lomo='6e4026', claro='b87e58', vientre='d0a480', pico='5e6a78', pico_os='3e4752', pico_cl='84909e', pie_='6a5648'),
         dict(piel='dccbae', lomo='bca88a', claro='eee2cc', vientre='f2e8d6', pico='d0a2a2', pico_os='a8787c', pico_cl='e8c4c0', pie_='c0a496', mancha='f6eee0', ojo='8a2c30', linea='7a5a4a')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V + ruido(q.X * .6, 0, q.Z * .6, 3), 17, 19.5)); r = mez(r, c['claro'], (_h(q.i, (q.j + 2 * (q.i % 3)) // 3, S * 0, 6) > .76) * .5)
        return mez(r, c['vientre'], ((V > 21.6) & (q.pieza == 'body')) * .85)

    def rostro(q):
        r = mez(c['lomo'], c['piel'], suave(q.y, -2, -.8)); return mez(r, c['mancha'], ((q.cara == 'frente') & (np.abs(q.x) > 1.9) & (q.y > .2)) * .8)

    def pico(q):
        x = np.abs(q.x); r = mez(c['pico'], c['pico_cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 5) > .75) * .5)
        if q.cara == 'arriba':
            r = mez(r, c['pico_os'], ((np.abs(x - .75) < .3) & (q.c < -.35) & (q.c > -.7)) * 1.0)
        return mez(r, c['pico_os'], ((q.cara in ('frente', 'lado_a', 'lado_b')) & (q.b > .2)) * .8)

    def cola(q):
        r = mez(c['lomo'], c['piel'], (_h(q.i // 2, q.j // 3, 0 * q.i, 6) > .5) * .7); return mez(r, c['lomo'] * .8, ((q.cara == 'arriba') & ((q.i + q.j) % 4 == 0)) * .4)
    pc, R, K_, T, N = capa(pelaje, .11, dientes=.4), capa(rostro, .06), capa(pico, .04, tipo='cuero'), capa(cola, .12), capa(lambda q: mez(c['lomo'], c['piel'], .6), .07)
    cuerpo = P('body', (0, 20, 0), cajas=[BC(0, -2, -5.5, 5.5, 4.25, 5.5, pc), BC(0, -2.25, -.25, 6.25, 4.75, 5.75, pc)], hijos=[
        P('tail', (0, -.5, 5.25), (-6, 0, 0), cajas=[BC(0, -.75, -.25, 4.25, 1.75, 4, T)], hijos=[P('tail_tip', (0, 0, 3.5), (4, 0, 0), cajas=[BC(0, -.65, -.25, 4.75, 1.4, 3.75, T), BC(0, -.5, 3.25, 3.25, 1.1, 1, T)])])])
    cabeza = P('head', (0, 19.5, -5.25), cajas=[BC(0, -2.25, -3.25, 4.75, 4, 3.75, con_ojos(R, 'chico', t['ojo'], t['linea'], 1, 1)), BC(0, .1, -4.25, 5.25, 1.6, 1.25, K_), BC(0, .3, -7.5, 4.75, .9, 3.75, K_)],
               hijos=[P('jaw', (0, 1.25, -3.25), cajas=[BC(0, .05, -3.75, 4, .5, 4, boca(c['pico_os']))])])
    del_ = lambda n, x: P(n, (x, 21, -3.5), cajas=[BC(0, -1, -.9, 2, 2.1, 2, N), BC(0, 1, -.75, 1.75, 1.25, 1.75, N), pie(3, 3.25, 3.25, -2.1, .8, c['pie_'], c['pie_'] * .6, 4)])
    tras = lambda n, x: P(n, (x, 21, 3.5), cajas=[BC(0, -1.25, -1.1, 2.1, 2.4, 2.4, N), BC(0, 1, -.75, 1.75, 1.25, 1.75, N), pie(3, 2.6, 3, -1.4, .8, c['pie_'], c['pie_'] * .6, 4)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 2.9, 2.9))
