"""Foca: salchicha moteada con ojos de luna llena, bigotes y aletas de guante."""
from animales.reptil import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='80858e', lomo='5f646d', claro='a3a7ae', vientre='d4d6d8', mota='3c3f45', arpa='5f646d', ojo='1a1212', linea='16161a', nariz='1c1c20', garra='2c2e34')
TIPOS = [{}, dict(piel='d2d1ca', lomo='b9b8b0', claro='e8e7e0', vientre='f6f5f0', mota='8a8a86', arpa='2c2c30', nariz='201e20'), dict(piel='5e4a3c', lomo='4a3a30', claro='7a6250', vientre='e4dccc', mota='382a22', arpa='4a3a30'), dict(piel='5a5a66', lomo='3c3a42', claro='a8a8b4', vientre='c0c0c8', mota='cfd0d8', arpa='3c3a42')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0]); v = SEMILLA[0] // 13

    def pelaje(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V + ruido(q.X * .4, 0, q.Z * .4, 3), 16.5, 19)); r = mez(r, c['claro'], (_h(q.i, (q.j + 2 * (q.i % 3)) // 3, S * 0, 6) > .82) * .35)
        if v == 1:       # silla de montar de la foca arpa
            r = mez(r, c['arpa'], ((np.abs(L - 2 - (V - 17) * .8) < 1.4) & (V < 21.5) & (q.pieza == 'body')) * .95); r = mez(r, c['mota'], manchas(q, 3, .2, 5) * .5)
        elif v != 2:
            r = mez(r, c['mota'], manchas(q, 1.7, .27, 5, .9) * (V < 21.4) * .85); r = mez(r, c['claro'], manchas(q, 2.1, .22, 9, .9) * (V < 21.6) * .6)
        return mez(r, c['vientre'], suave(V, 21, 22.2) * .9)

    def rostro(q):
        r = mez(c['lomo'], c['piel'], suave(q.y, -3, -1)); r = mez(r, c['arpa'], (v == 1) * ((q.cara != 'arriba') | True) * .85); r = mez(r, c['claro'], ((q.cara == 'frente') & (q.y > .3)) * .4); return mez(r, c['vientre'], ((q.y > 1.3) & (q.cara != 'arriba')) * .7)

    def morro(q):
        x = np.abs(q.x); r = mez(c['claro'], c['vientre'], .5)
        if q.cara == 'frente':
            r = mez(r, c['nariz'], ((x < .8) & (q.j < 2)) * 1.0); r = mez(r, c['linea'], ((x < .3) & (q.j >= 2)) * .8 + ((q.j == q.h - 1) & (x < 1.6)) * .6); r = mez(r, c['linea'], ((x > .9) & (q.i % 2 == 0) & (q.j == 2)) * .6)
        return r
    aleta = lambda q: mez(mez(c['lomo'], c['piel'], .4), c['garra'], (((q.i % 2 == 0) & (q.cara in ('arriba', 'frente')) & (q.c < -.6)) | (q.cara == 'frente') & (q.i % 2 == 0)) * .8)
    F2 = lambda q: mez(mez(c['lomo'], c['piel'], .4), c['garra'], ((q.i % 2 == 0) & (q.c > .4)) * .6)
    pc, R, A = capa(pelaje, .07), capa(rostro, .05), capa(aleta, .05); W = capa(hx('e8e8e4'), .01, tipo='liso')
    cuerpo = P('body', (0, 20, 0), cajas=[BC(0, -3, -6, 6.75, 6.5, 4, pc), BC(0, -3.5, -2.5, 8, 7.5, 6.5, pc)], hijos=[
        P('tail', (0, .75, 3.5), (0, 0, 0), cajas=[BC(0, -3, 0, 6.5, 6, 4.25, pc)], hijos=[P('tail_tip', (0, .9, 3.75), (0, 0, 0), cajas=[BC(0, -2, 0, 4.5, 4, 3, pc),
            BC(-1.5, .25, 2.5, 2.4, .9, 4, capa(F2, .05)), BC(1.5, .25, 2.5, 2.4, .9, 4, capa(F2, .05)), BC(-2.4, .4, 5, 1.6, .75, 2.1, capa(F2, .05)), BC(2.4, .4, 5, 1.6, .75, 2.1, capa(F2, .05))])])])
    bigote = lambda s: [BC(s * 2.5, .1 + .6 * k, -4.9, 1.9, .2, .2, W) for k in range(2)]
    cabeza = P('head', (0, 17.75, -5.25), cajas=[BC(0, -1.6, -1.75, 5.9, 4.75, 3, pc), BC(0, -3, -4.25, 5.5, 5, 4, con_ojos(R, 'dulce', t['ojo'], t['linea'], 1, 2)), BC(0, -.25, -5.25, 3.75, 2.2, 1.5, capa(morro, .02))] + bigote(1) + bigote(-1),
               hijos=[P('jaw', (0, 1.6, -1), cajas=[BC(0, -.05, -3.9, 3, .9, 3.75, boca(c['vientre']))])])
    del_ = lambda n, x: P(n, (x, 20.75, -3.5), cajas=[BC(np.sign(x) * .4, -1, -1, 1.4, 1.75, 2.25, pc), BC(np.sign(x) * .7, .5, -1, 1.25, 1.6, 2.3, A), BC(np.sign(x) * 1.4, 2.25, -1.9, 2.75, 1, 3, A)])
    tras = lambda n, x: P(n, (x, 21, 1.5), cajas=[BC(0, -.5, -.5, 1, 1, 1, pc), BC(0, .5, -.5, 1, 1, 1, pc), BC(0, 1.5, -.5, 1, 1, 1, pc)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 3.4, 1.5))
