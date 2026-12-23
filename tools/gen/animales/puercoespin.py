"""Puercoespín: chato y oscuro, cresta despeinada y un abanico de púas a rayas de verdad."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='332b26', lomo='221c18', claro='4a4038', pua_os='1e1814', pua_cl='f0ece4', cresta='e0dace', nariz='141010', garra='8a7e6c', ojo='4a2a14', linea='0c0806', morro='463c34')
TIPOS = [{}, dict(piel='54422f', lomo='3a2c1e', claro='6e5840', pua_os='33261a', pua_cl='eadfc6', cresta='dccfb4', morro='6a5640'), dict(piel='282320', lomo='1a1614', claro='3a332e', pua_os='141210', pua_cl='fffaf0', cresta='fffaf0', morro='38302a'),
         dict(piel='cfc2b2', lomo='b4a694', claro='e2d8ca', pua_os='b09c86', pua_cl='fffaf2', cresta='fffaf2', nariz='c07878', garra='b0a48e', ojo='9a1c24', linea='7a5a50', morro='dcc8bc')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V, 14, 18)); return mez(r, c['claro'], (_h(q.i, (q.j + 2 * (q.i % 3)) // 4, S * 0, 6) > .74) * .6)
    rostro = lambda q: mez(mez(c['lomo'], c['piel'], suave(q.y, -2.5, -1)), c['morro'], ((q.cara == 'frente') & (q.y > .3)) * .7)

    def pua(q):
        z = q.z if q.cara in ('arriba', 'abajo', 'lado_a', 'lado_b') else np.where(q.cara == 'detras', 9, 0) + 0 * q.x
        return mez(c['pua_os'], c['pua_cl'], ((np.floor((z + 50.2) / 1.6) % 2 == 0) | (z > 6.6)) * 1.0)
    U = capa(pua, .03, tipo='liso'); pc, R, N = capa(pelaje, .15, dientes=.5), capa(rostro, .07), capa(lambda q: mez(c['lomo'], c['piel'], .5), .08)

    def haz(n, piv, rot, filas):
        return P(n, piv, rot, cajas=[BC(x, y, z, .75, .75, l, U) for x, y, z, l in filas])
    cuerpo = P('body', (0, 17, 0), cajas=[BC(0, -3, -6, 6.25, 6.5, 6.5, pc), BC(0, -4, 0, 7.5, 7.75, 6, pc)], hijos=[
        haz('quills', (0, -3.4, -2.5), (30, 0, 0), [(-2.6, 0, 0, 8.5), (-1.2, -.4, .5, 9.5), (.3, -.1, 0, 8.75), (1.7, -.5, .4, 9.5), (3, 0, 0, 8.25), (-1.9, .9, 2.4, 8.5), (-.4, .7, 2.8, 9), (1, .9, 2.4, 8.75), (2.4, .8, 2.8, 8.25)]),
        haz('rear_quills', (0, -2.4, 3.4), (8, 0, 0), [(-3, 0, 0, 6), (-1.6, -.6, .3, 7), (0, -.9, .2, 7.5), (1.6, -.6, .3, 7), (3, 0, 0, 6), (-2.3, 1.4, .6, 5.75), (-.8, 1, .8, 6.5), (.8, 1.1, .7, 6.5), (2.3, 1.4, .6, 5.75)]),
        haz('right_quills', (-3.2, -1.4, -.75), (10, -26, 0), [(0, -.8, 0, 7), (-.2, .5, .5, 7.5), (0, 1.8, .2, 6.5), (.1, 3, .8, 5.5)]), haz('left_quills', (3.2, -1.4, -.75), (10, 26, 0), [(0, -.8, 0, 7), (.2, .5, .5, 7.5), (0, 1.8, .2, 6.5), (-.1, 3, .8, 5.5)]),
        P('tail', (0, 0, 5.75), (-12, 0, 0), cajas=[BC(0, -.75, -.25, 1.75, 1.75, 2.5, capa(c['pua_cl'], .1))])])
    cr = capa(lambda q: mez(c['cresta'], c['piel'], (_h(q.i, q.j // 3, 0 * q.i, 6) > .7) * .6), .16, dientes=1)
    ore = oreja(c['piel'], c['morro'], c['piel'], .4, -.2)
    cabeza = P('head', (0, 16.25, -5.5), cajas=[BC(0, -2.75, -4, 5, 5, 4.75, con_ojos(R, 'chico', t['ojo'], t['linea'], 1, 2)), BC(0, -.4, -5.75, 3.5, 2.6, 2.25, hocico(c['morro'], c['nariz'], c['linea'], .75, .75))],
               hijos=[P('crest', (0, -2.4, -2.5), (34, 0, 0), cajas=[BC(0, -.5, 0, 2.5, 1, 5.5, cr), BC(0, -1.1, 1, 1.25, .75, 5.25, cr)])] + orejas(2.4, -1, -.75, lambda l: [BC(0, -.9, -.4, 1, 1.5, .8, ore)], 20))
    del_ = lambda n, x: P(n, (x, 19.25, -3.75), cajas=[BC(0, -1.5, -1.25, 2.25, 3.5, 2.6, N), BC(0, 1.5, -.9, 1.9, 2, 2, N), pie(4.75, 2.25, 2.75, -1.7, 1.2, c['piel'], c['garra'], 3, c['garra'])])
    tras = lambda n, x: P(n, (x, 19, 3.25), cajas=[BC(0, -2, -1.6, 2.6, 4.25, 3.4, pc), BC(0, 1.75, -.9, 2, 2, 2.1, N), pie(5, 2.3, 3, -1.6, 1.25, c['piel'], c['garra'], 3, c['garra'])])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 2.1, 2.5))
