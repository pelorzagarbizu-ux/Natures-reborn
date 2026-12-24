"""Musaraña elefante: patas de alambre, trompa de juguete y prisa, mucha prisa."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='a8683a', lomo='7e4622', claro='c88c58', grupa='e0a830', vientre='f4e2c8', cara='c48850', trompa='4a3a38', trompa_cl='7a625c', ore='d8a08c', ore_f='6a4430', pata='2e2422', cola='3a2c2a', cola_p='f0e8dc', aro='fbf2e2', ojo='0c0808', linea='1a0e0a')
TIPOS = [{}, dict(piel='c0a47c', lomo='9c8260', claro='d8c09c', grupa='c0a47c', vientre='fffaf0', cara='ccb490', trompa='8a6a5c', trompa_cl='b09080', pata='a08468', cola='8a7058', ore_f='a88c6c'), dict(piel='4a3c38', lomo='2e2624', claro='6a5852', grupa='a83c24', vientre='8a7468', cara='7a6860', trompa='2a2020', trompa_cl='4e403e', pata='181212', cola='1c1616', ore_f='342a28'), dict(piel='f0e4cc', lomo='dccdb0', claro='fbf4e4', grupa='f4c8a0', vientre='ffffff', cara='fbf0dc', trompa='e0a498', trompa_cl='f0c0b4', pata='e8b8a8', cola='e8c8b8', ore='f4c0b4', ore_f='ecdcc0', linea='8a6a5a')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):        # la grupa dorada y un ajedrezado en el lomo
        V, L, S = desplegar(q); r = mez(c['lomo'], c['piel'], suave(V, 15.5, 17.5)); r = mez(r, c['claro'], (_h(q.i, q.j // 3, 0 * q.i, 6) > .74) * .5); d = (V < 17.4) & ((np.floor(L * .8 + 20) + np.floor(np.abs(q.X) * 1.1)) % 2 == 0) & (L < 1); r = mez(r, c['lomo'] * .6, d * .6); r = mez(r, c['grupa'], ((L > 1.6) & (V < 19)) * .95); return mez(r, c['vientre'], ((V > 19.3) & (q.pieza == 'body')) * 1.0)

    def rostro(q):
        x = np.abs(q.x); r = mez(c['lomo'], c['cara'], suave(q.y, -2, -.8)); r = mez(r, c['aro'], ((q.cara == 'frente') & (x > .2) & (q.j < 5)) * .7); return mez(r, c['vientre'], ((q.y > .5) & (q.cara != 'arriba')) * .9)
    tro = lambda q: mez(mez(c['trompa'], c['trompa_cl'], (q.j % 2 == 0) * .5), c['cara'], ((q.pieza == 'trunk') & (q.c > .2)) * .7)
    pc, R, N, X = capa(pelaje, .09, dientes=.4), capa(rostro, .05), capa(c['pata'], .04), capa(tro, .03, tipo='cuero'); T = capa(lambda q: mez(c['cola'], c['cola_p'], ((q.pieza == 'tail_tip') & (q.z > 2)) * 1.0), .04, tipo='cuero'); ore = capa(lambda q: mez(c['ore_f'], c['ore'], ((q.cara == 'frente') & (np.hypot(q.a, q.b) < .75)) * 1.0), .03)
    trompa = P('trunk', (0, -.2, -2.6), (12, 0, 0), cajas=[BC(0, -.7, -2, 1.4, 1.4, 2.4, X)], hijos=[P('trunk_mid', (0, 0, -1.8), (16, 0, 0), cajas=[BC(0, -.5, -1.9, 1, 1, 2.1, X)], hijos=[P('trunk_tip', (0, 0, -1.7), (14, 0, 0), cajas=[BC(0, -.4, -1.75, .8, .8, 1.9, X), BC(0, -.5, -2, 1, 1, .5, capa(c['trompa'] * .7, .02, tipo='liso'))])])])
    big = [B((-3 if s < 0 else .7, .1 + .5 * k, -2.9), (2.3, .12, .12), capa(c['linea'], .01, tipo='liso')) for s in (-1, 1) for k in (0, 1)]
    cuerpo = P('body', (0, 17.5, 0), (-6, 0, 0), cajas=[BC(0, -1.9, -3.6, 3.6, 3.9, 3.9, pc), BC(0, -2.5, 0, 4.25, 4.75, 4, pc)], hijos=[P('tail', (0, -.4, 3.75), (-10, 0, 0), cajas=[BC(0, -.4, -.25, .8, .8, 4, T)], hijos=[P('tail_mid', (0, 0, 3.6), (14, 0, 0), cajas=[BC(0, -.35, -.25, .7, .7, 4, T)], hijos=[P('tail_tip', (0, 0, 3.6), (12, 0, 0), cajas=[BC(0, -.3, -.25, .6, .6, 3.5, T)])])])])
    cabeza = P('head', (0, 15.75, -3.2), cajas=[BC(0, -2.1, -2.75, 3.5, 3.25, 3.5, con_ojos(R, 'dulce', t['ojo'], t['linea'], 1, 1))] + big, hijos=[trompa] + orejas(1.35, -1.7, -.1, lambda l: [BC(0, -2.1, -.35, 1.9, 2.4, .7, ore)], 26, 12))
    del_ = lambda n, x: P(n, (x, 18.75, -2.4), cajas=[BC(0, -1, -.7, 1.1, 2.4, 1.5, pc), BC(0, 1.2, -.4, .7, 3.5, .8, N), pie(5.25, .9, 1.5, -.9, .6, c['pata'], c['pata'] * .5, 3)])
    tras = lambda n, x: P(n, (x, 18.25, 2.1), cajas=[BC(0, -1.6, -1.5, 1.6, 3.6, 3, pc), BC(0, 1.75, -.3, .8, 3.5, .9, N), pie(5.75, 1, 2.6, -1.6, .6, c['pata'], c['pata'] * .5, 3)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 1.15, 1.5))
