"""Orangután: melena rojiza que cuelga, brazos larguísimos, mofletes en disco y barbita."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='b0521e', lomo='8a3a14', claro='cc6a2c', cara='4a3a34', cara_cl='6a564c', disco='5a4a42', barba='d07a34', mano='3a2c28', nariz='1c1210', ojo='7a4a22', linea='140a06')
TIPOS = [{}, dict(piel='c8782c', lomo='a05a1c', claro='e09a48', cara='5a4a40', cara_cl='786458', disco='6a584c', barba='e8a858', mano='4a3a30'),
         dict(piel='9a5a34', lomo='6e3c1e', claro='b87a4a', cara='3a2e2a', cara_cl='56463e', disco='4a3c36', barba='b87a4a', mano='2e2420'),
         dict(piel='e4b078', lomo='c08a50', claro='f4cc98', cara='8a6a62', cara_cl='a8867a', disco='9a7a70', barba='f4d4a4', mano='7a5c54', nariz='4a302c', linea='3a2420')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(ruido(q.X * .5, q.Y * .15, q.Z * .5, 3), .25, .6)); r = mez(r, c['claro'], (_h(q.i, (q.j + 2 * (q.i % 3)) // 6, S * 0, 6) > .74) * .7)
        return mez(r, c['cara_cl'], ((q.pieza == 'body') & (q.cara == 'frente') & (np.abs(q.X) < 2.2) & (q.Y > 8) & (q.Y < 11)) * .5)
    brazo = lambda q: mez(pelaje(q), c['lomo'], suave(q.Y, 18, 21.5) * .6)

    def rostro(q):
        r = mez(c['lomo'], c['piel'], suave(q.y, -4, -2)); x = np.abs(q.x)
        if q.cara == 'frente':
            r = mez(r, c['cara'], ((q.y > -2.2) | ((q.y > -2.8) & (x > .6))) * 1.0); r = mez(r, c['cara_cl'], ((q.y > -.3) & (x < 2.6)) * .5)
        return r

    def disco(q):
        r = mez(c['disco'], c['cara'], (np.abs(q.a) > .6) * .45)
        return r if q.cara == 'frente' else mez(c['disco'], c['piel'], .55 * (q.cara != 'abajo'))

    def jeta(q):
        r = mez(c['cara'], c['cara_cl'], suave(q.b, -.9, .2) * .9); x = np.abs(q.x)
        if q.cara == 'frente':
            r = mez(r, c['nariz'], ((np.abs(x - .6) < .4) & (q.b < -.45) & (q.b > -.8)) * 1.0); r = mez(r, c['linea'], ((np.abs(q.b - .3) < .14) & (x < 1.8)) * .75)
        return r
    pc, pb, R, J = capa(pelaje, .22, dientes=1.6), capa(brazo, .2, dientes=1.3), capa(rostro, .07), capa(jeta, .03, tipo='cuero')
    cuerpo = P('body', (0, 11.5, 2), (-24, 0, 0), cajas=[BC(0, -6.75, -7.5, 10.5, 12, 7.5, pc), BC(0, -5.5, -.5, 9.5, 10.5, 6, pc)])
    D = capa(disco, .04, tipo='cuero')
    cabeza = P('head', (0, 6.5, -5), cajas=[BC(0, -4.75, -4.75, 6.5, 8, 6, con_ojos(R, 'chico', t['ojo'], t['linea'], 1, 5)), BC(0, -5.75, -3.75, 4.5, 1.5, 4.5, capa(pelaje, .18, dientes=.6)),
                                          BC(-4, -3, -4.25, 2.25, 6.75, 1.5, D), BC(4, -3, -4.25, 2.25, 6.75, 1.5, D), BC(0, .25, -6.75, 4.5, 3.75, 2.5, J), BC(0, 3.75, -5.75, 3, 2.25, 1.75, capa(c['barba'], .16, dientes=.8))])

    def mano(q):
        return mez(c['mano'], c['cara_cl'], ((q.cara == 'frente') & (q.i % 2 == 0)) * .35)
    H = capa(mano, .04)
    del_ = lambda n, x: P(n, (x, 6.5, -3.5), cajas=[BC(0, -1.75, -2.25, 4.25, 9.75, 4.5, pb), BC(0, 7.5, -1.9, 3.75, 7.5, 3.75, pb), BC(0, 14.75, -1.9, 3.5, 2.75, 3.75, H)])
    tras = lambda n, x: P(n, (x, 16, 4.75), cajas=[BC(0, -2, -2.25, 4, 6, 4.5, pb), BC(0, 3.5, -1.6, 3.25, 3.25, 3.25, pb), BC(0, 6.25, -2.5, 3.5, 1.75, 4.75, H)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 5.8, 2.9))
