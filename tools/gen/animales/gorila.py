"""Gorila: brazos larguísimos apoyados en los nudillos, cresta alta, cara de cuero y lomo plateado."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='2a282c', lomo='1f1d21', claro='3c3a40', plata='a8a6a4', cara='38343a', cara_cl='4e4950', frente='2a282c', mano='1c1a1d', nariz='1a181b', ojo='8a4e1e', linea='0c0b0c', espalda=1)
TIPOS = [{}, dict(piel='4e443c', lomo='3c332c', claro='655a50', plata='b8aea0', frente='86482c', cara='3a322e', cara_cl='524842', mano='2c2622', espalda=1), dict(espalda=0)]


def modelo():
    t = dict(BASE, **TIPOS[SEMILLA[0] // 13]); c = {k: hx(v) for k, v in t.items() if k != 'espalda'}

    def pelaje(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], ruido(q.X * .4, q.Y * .3, q.Z * .4, 3)); r = mez(r, c['claro'], ((_h(q.i, (q.j + 2 * (q.i % 3)) // 5, S * 0, 6) > .82)) * .6)
        if t['espalda'] and q.pieza == 'body':
            r = mez(r, c['plata'], suave(L + .8 * ruido(V * .5, S * 4, 0 * V, 4), -1, 1.5) * (1 - suave(V, 9, 12)) * .9)
        if q.pieza == 'body' and q.cara == 'frente':
            r = mez(r, c['cara_cl'], ((np.abs(q.X) < 3.6) & (np.abs(q.X) > .4) & (q.Y > 6) & (q.Y < 11)) * .55)
        return r
    brazo = lambda q: mez(pelaje(q), c['mano'], (q.Y > 21.6) * .8)

    def rostro(q):
        r = mez(c['lomo'], c['frente'], suave(q.y, -1.5, -4) * .9); x = np.abs(q.x)
        if q.cara == 'frente':
            r = mez(r, c['cara'], ((x < 3) & (q.y > -2.4)) * 1.0); r = mez(r, c['cara_cl'], ((x < 3) & (q.y > -2.4) & (q.y < -1.6)) * .8)
        return r

    def jeta(q):
        r = mez(c['cara'], c['cara_cl'], suave(q.b, -.8, .4) * .7); x = np.abs(q.x)
        if q.cara == 'frente':
            r = mez(r, c['nariz'], ((np.abs(x - .75) < .5) & (q.b < -.2) & (q.b > -.75)) * 1.0); r = mez(r, c['linea'], ((np.abs(q.b - .3) < .15) & (x < 1.9)) * .7)
        return r
    pc, pb, R, J = capa(pelaje, .16, dientes=.5), capa(brazo, .13), capa(rostro, .08), capa(jeta, .03, tipo='cuero')
    cuerpo = P('body', (0, 11, 2), (-18, 0, 0), cajas=[BC(0, -7.5, -8.5, 13, 13, 8.5, pc), BC(0, -6, -.5, 11, 11, 7, pc), BC(0, -8.5, -7.5, 9, 1.5, 7, pc)])
    ore = capa(c['cara'], .04)
    cabeza = P('head', (0, 5, -6), cajas=[BC(0, -4.75, -5, 7, 8.5, 6.5, con_ojos(R, 'chico', t['ojo'], t['linea'], 1, 6)), BC(0, -6.25, -4, 4.5, 2, 5, R), BC(0, -2.75, -5.5, 6.25, 1, 1.25, capa(c['cara_cl'], .04)), BC(0, .5, -7, 4.75, 3.75, 2.5, J)],
               hijos=orejas(3.6, -.5, -1.5, lambda l: [BC(0, -1, -.5, .75, 1.75, 1.25, ore)], 0))

    def mano(q):
        return mez(c['mano'], c['cara_cl'], ((q.cara == 'frente') & (q.i % 3 == 0)) * .4)
    del_ = lambda n, x: P(n, (x, 5, -4), cajas=[BC(0, -2, -2.5, 5, 10, 5, pc), BC(0, 8, -2, 4.25, 9, 4.25, pb), BC(0, 16.5, -2.25, 4.5, 2.5, 4.75, capa(mano, .04))])
    tras = lambda n, x: P(n, (x, 15, 6), cajas=[BC(0, -2, -2.5, 4.5, 7, 5, pc), BC(0, 4.5, -1.75, 3.75, 3.25, 3.75, pb), BC(0, 7.25, -3, 4, 1.75, 5.5, capa(mano, .04))])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 6.8, 3.4))
