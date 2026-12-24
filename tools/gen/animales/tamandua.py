"""Tamandúa: oso hormiguero de árbol, con chaleco."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='dcb47c', lomo='c89c60', claro='ecd0a0', negro='2a2220', negro_cl='4a3e38', morro='c8a070', nariz='1c1412', ore='c08c70', ore_f='d8b080', garra='e0d4bc', cola='b8926c', cola_m='6a4a3a', ojo='1a100c', linea='4a301c')
TIPOS = [{}, dict(piel='c07c44', lomo='a4622e', claro='d89c66', morro='b07444', negro='241814', cola='a06a48'), dict(piel='4a403a', lomo='342c28', claro='6a5e56', negro='1c1816', negro_cl='342c28', morro='5e524a', ore_f='4a403a', cola='5a4c44', cola_m='2e2622', ojo='6a3a1c', linea='0c0806'), dict(piel='f4e8cc', lomo='e8d8b4', claro='fffaea', negro='c0a488', negro_cl='d8c0a4', morro='f0dcc0', nariz='d08c84', ore_f='f0e0c0', ore='f0b8a8', cola='f0dcc0', cola_m='dcb8a4', linea='9a7c5c')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def chaleco(q):       # tirantes negros por los hombros y el lomo entero
        V, L, S = desplegar(q); r = mez(c['lomo'], c['piel'], suave(V, 13, 16)); r = mez(r, c['claro'], (_h(q.i, q.j // 3, 0 * q.i, 6) > .76) * .5); n = mez(c['negro'], c['negro_cl'], (_h(q.i, q.j // 3, 0 * q.i, 8) > .75) * .7)
        z = (L > -.8 + .25 * np.sin(V * 1.7)) & (L < 4.6) & (V > 12.6) | ((np.abs(L + 2.7 - (V - 13) * .25) < 1.0) & (V > 12)); return mez(r, n, (z & (q.pieza == 'body')) * 1.0)
    pierna = lambda q: mez(c['piel'], c['claro'], suave(q.Y, 18, 21) * .5)
    morro_ = lambda q: mez(mez(c['piel'], c['morro'], suave(-q.c, -.6, .6)), c['nariz'], ((q.cara == 'frente') | (q.c < -.86)) * 1.0); rabo = lambda q: mez(mez(c['piel'], c['cola'], suave(q.c, -1, .3)), c['cola_m'], ((_h(q.i // 2, q.j // 2, 0 * q.i, 8) > .72) & (q.pieza != 'tail')) * .9)
    rostro = lambda q: mez(mez(c['lomo'], c['piel'], suave(q.y, -2, -.8)), c['negro'], ((q.cara == 'frente') & (q.i % 100 >= 0) & (np.abs(np.abs(q.x) - 1.2) < .9) & (q.y > -1.6) & (q.y < .1)) * .45)
    pc, pp, R, X, T = capa(chaleco, .1, dientes=.4), capa(pierna, .08), capa(rostro, .05), capa(morro_, .05), capa(rabo, .06); K_ = capa(c['garra'], .02, tipo='liso')
    cuerpo = P('body', (0, 16, 0), cajas=[BC(0, -2.6, -5.5, 5, 5.5, 5.5, pc), BC(0, -3, -.25, 5.5, 6.25, 5.75, pc)], hijos=[P('tail', (0, -1.5, 5), (-26, 0, 0), cajas=[BC(0, -1.1, -.3, 2.2, 2.2, 5.5, T)], hijos=[P('tail_mid', (0, 0, 4.9), (10, 0, 0), cajas=[BC(0, -.8, -.3, 1.6, 1.6, 5.25, T)], hijos=[P('tail_tip', (0, 0, 4.7), (26, 0, 0), cajas=[BC(0, -.6, -.3, 1.2, 1.2, 4.75, T)])])])])
    ore = oreja(c['ore_f'], c['ore'], c['ore_f'], .5, -.4)
    cabeza = P('head', (0, 14.75, -5), (16, 0, 0), cajas=[BC(0, -1.9, -3, 3.4, 3.4, 3.6, con_ojos(R, 'chico', t['ojo'], t['linea'], 1, 1)), BC(0, -.75, -5.75, 2.2, 2.1, 3, X), BC(0, -.4, -8, 1.5, 1.5, 2.6, X)], hijos=orejas(1.6, -1.4, .2, lambda l: [BC(0, -1.75, -.4, 1.6, 2, .9, ore)], 34) + [P('tongue', (0, .6, -7.6), cajas=[BC(0, 0, -3.75, .4, .3, 4, capa(hx('d8788a'), .02, tipo='liso'))])])

    del_ = lambda n, x: P(n, (x, 17.5, -3.9), cajas=[BC(0, -1.75, -1.25, 2.4, 4.4, 2.75, pc), BC(0, 2.4, -.95, 2, 3.25, 2, pp), pie(6.5, 2.1, 2.5, -1.4, 1.2, c['piel'], c['negro'], 3)])
    tras = lambda n, x: P(n, (x, 17.5, 3.9), cajas=[BC(0, -1.9, -1.6, 2.5, 4.75, 3.5, pc), BC(0, 2.6, -.7, 2, 3, 2, pp), pie(6.5, 2.1, 3, -1.5, 1.2, c['piel'], c['negro'], 3, c['garra'])])
    pa = cuatro(del_, tras, 1.7, 1.75)
    for p in pa[:2]:       # la garra grande de cada mano
        s = np.sign(p.pivote[0]); mano = p.hijos[0].hijos[0]; y, z = mano.cajas[0].origen[1], mano.cajas[0].origen[2]; mano.cajas += [BC(0, y + .2, z - 1.4, .6, .75, 1.6, K_), BC(-s * .75, y + .4, z - .75, .4, .5, .9, K_)]
    return P('root', hijos=[cuerpo, cabeza] + pa)
