"""Gibón: menudo, de brazos interminables, manos blancas y cerco blanco en la cara."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='2a2624', lomo='191615', claro='423c38', cara='241e1c', labio='4a3a38', mano='ece6d8', aro='f0ece0', nariz='0c0909', ojo='8a4a1e', linea='0c0808')
TIPOS = [{}, dict(piel='8a6a42', lomo='68492c', claro='b08a58', mano='e0d2ac', aro='f4ead0', cara='2a2018'), dict(piel='8a8c92', lomo='686a72', claro='b0b2b8', mano='e8eaee', aro='f4f4f6', cara='2e2e32'),
         dict(piel='eadcc0', lomo='d0c0a0', claro='f8f0de', mano='faf2e0', aro='ffffff', cara='4a3c34', nariz='241a16')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(ruido(q.X * .6, q.Y * .2, q.Z * .6, 3), .25, .6))
        return mez(r, c['claro'], (_h(q.i, (q.j + 2 * (q.i % 3)) // 4, S * 0, 6) > .78) * .7)

    def rostro(q):
        r = mez(c['lomo'], c['piel'], .7); x = np.abs(q.x)
        if q.cara == 'frente':
            r = mez(r, c['aro'], ((x < 2.4) & (q.y > -2)) * 1.0); r = mez(r, c['cara'], ((x < 1.95) & (q.y > -1.4)) * 1.0)
        return mez(r, c['aro'], ((q.cara in ('lado_a', 'lado_b')) & (q.z < -2.9) & (q.y > -1.5)) * .8)

    def jeta(q):
        r = mez(c['cara'], c['labio'], ((q.cara == 'frente') & (q.b > .2)) * .8); x = np.abs(q.x)
        return mez(r, c['nariz'], ((q.cara == 'frente') & (x < .8) & (q.b < -.35)) * 1.0)
    pc, R = capa(pelaje, .15, dientes=.7), capa(rostro, .06)
    cuerpo = P('body', (0, 14, 1.75), (-40, 0, 0), cajas=[BC(0, -3.25, -6.25, 5.75, 6.25, 6.25, pc), BC(0, -2.75, -.5, 5.25, 5.25, 4.25, pc)])
    cabeza = P('head', (0, 9, -2.75), cajas=[BC(0, -3.75, -3.5, 5, 5.25, 4.75, con_ojos(R, 'chico', t['ojo'], t['linea'], 0, 4)), BC(0, .1, -4.5, 2.5, 1.5, 1.5, capa(jeta, .03, tipo='cuero')), BC(0, -4.25, -2.75, 3.5, .75, 3.5, pc)])
    H = capa(lambda q: mez(c['mano'], c['cara'], ((q.cara == 'frente') & (q.i % 2 == 0) & (q.b > 0)) * .3), .05)
    del_ = lambda n, x: P(n, (x, 9.75, -2), cajas=[BC(0, -1, -1.25, 2.25, 7.5, 2.5, pc), BC(0, 6.25, -1, 1.9, 5.75, 2, pc), BC(0, 11.75, -1.25, 2.25, 2.5, 2.5, H)])
    tras = lambda n, x: P(n, (x, 16, 3.25), cajas=[BC(0, -1.5, -1.5, 2.5, 5.5, 3, pc), BC(0, 3.5, -1, 1.9, 3.25, 2, pc), BC(0, 6.5, -1.75, 2.25, 1.5, 3.25, H)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 3.4, 1.75))
