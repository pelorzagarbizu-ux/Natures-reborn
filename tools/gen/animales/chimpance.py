"""Chimpancé: negro, cara clara con ceño, orejas de soplillo y andar sobre los nudillos."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='262120', lomo='171312', claro='3a3130', cara='c8a08a', cara_os='a07a64', labio='b07068', mano='b08e7c', barba='4a4240', nariz='4a3028', ojo='8a5a2a', linea='1a0e08')
TIPOS = [{}, dict(cara='4a3a34', cara_os='30241f', labio='6a4a44', mano='3a2e2a', piel='2a1f1a', lomo='1a120f', claro='42322a', nariz='140e0c'),
         dict(piel='4a4644', lomo='2e2a28', claro='7a7672', cara='b08e7c', cara_os='8a6a5a', mano='8a6e60', barba='d8d4cc'),
         dict(piel='1c1717', lomo='100c0c', claro='2e2626', cara='342828', cara_os='1e1616', labio='d07a80', mano='2a2020', barba='141010', nariz='0c0808')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(ruido(q.X * .5, q.Y * .2, q.Z * .5, 3), .25, .6))
        return mez(r, c['claro'], (_h(q.i, (q.j + 2 * (q.i % 3)) // 5, S * 0, 6) > .8) * .7)

    def rostro(q):
        r = mez(c['lomo'], c['piel'], .5); x = np.abs(q.x)
        if q.cara == 'frente':
            r = mez(r, c['cara'], (((q.y > -2.1) & (x < 2.2)) | ((q.y > -2.6) & (x > .5) & (x < 1.8))) * 1.0); r = mez(r, c['cara_os'], ((q.y > -.6) & (x < 2.2)) * .3)
        return mez(r, c['barba'], ((q.y > 1.4) & (q.cara in ('lado_a', 'lado_b', 'frente'))) * .8)

    def jeta(q):
        r = mez(c['cara'], c['cara_os'], suave(q.c, 0, 1) * .5); x = np.abs(q.x)
        if q.cara == 'frente':
            r = mez(r, c['nariz'], ((np.abs(x - .55) < .3) & (q.b < -.6)) * 1.0); r = mez(r, c['labio'], ((q.b > .4) & (x < 1.7)) * .7); r = mez(r, c['linea'], ((np.abs(q.b - .25) < .17) & (x < 1.7)) * .7)
        return r
    pc, R, J = capa(pelaje, .16, dientes=.6), capa(rostro, .06), capa(jeta, .03, tipo='cuero')
    cuerpo = P('body', (0, 13.25, 1.5), (-22, 0, 0), cajas=[BC(0, -5.5, -6.5, 8, 9.25, 6.5, pc), BC(0, -4.5, -.5, 7.5, 8.5, 5.5, pc)])

    def ore(q):
        return mez(c['cara_os'], c['cara'], ((np.abs(q.a) < .55) & (np.abs(q.b) < .55)) * 1.0) if q.cara == 'frente' else c['cara_os']
    cabeza = P('head', (0, 8.75, -4.25), cajas=[BC(0, -4, -4, 5.5, 6.5, 5.25, con_ojos(R, 'chico', t['ojo'], t['linea'], 1, 4)), BC(0, -2.5, -4.6, 5, 1, 1.25, capa(c['cara_os'], .04)), BC(0, .25, -6, 3.75, 2.75, 2.5, J)],
               hijos=orejas(2.6, -.25, -1.5, lambda s: [BC(s * 1.1, -1.5, -.5, 2.25, 2.75, .75, capa(ore, .03))], 0, 18))
    H = capa(lambda q: mez(c['mano'], c['cara_os'], ((q.cara == 'frente') & (q.i % 2 == 0)) * .5), .04)
    del_ = lambda n, x: P(n, (x, 8.75, -3), cajas=[BC(0, -1.25, -1.75, 3.25, 8, 3.5, pc), BC(0, 6.5, -1.4, 2.75, 6.25, 2.75, pc), BC(0, 12.5, -1.6, 3, 2.75, 3.25, H)])
    tras = lambda n, x: P(n, (x, 16.5, 4.25), cajas=[BC(0, -2, -2, 3.5, 5.5, 4, pc), BC(0, 3, -1.4, 2.75, 3, 2.75, pc), BC(0, 5.75, -2.25, 3, 1.75, 4.25, H)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 4.6, 2.5))
