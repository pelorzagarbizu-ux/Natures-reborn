"""Caracal: dorado liso, orejas negras con pinceles larguísimos y rayas en la cara."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='c4864e', lomo='a4683a', claro='d8a470', crema='f4e8d8', negro='1a1412', nariz='b06a5a', ojo='c8a830', linea='1a100c', garra='8a6a48')
TIPOS = [{}, dict(piel='d8b078', lomo='bc9054', claro='e8cc9c', crema='f8f0de'), dict(piel='a4623a', lomo='824626', claro='bc7e50', crema='ecdccc', nariz='a05850'),
         dict(piel='332c28', lomo='221d1a', claro='463c36', crema='564c44', negro='0c0a09', nariz='5a4040', ojo='e0b830', linea='080606')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def cuero(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V, 7, 10)); r = mez(r, c['claro'], suave(V, 12, 14) * .7)
        return mez(r, c['crema'], ((V > 15) & (q.pieza == 'body')) * 1.0)
    pierna = lambda q: mez(c['piel'], c['claro'], suave(q.Y, 16, 21))

    def rostro(q):
        r = mez(c['lomo'], c['piel'], suave(q.y, -4, -2)); x = np.abs(q.x)
        if q.cara == 'frente':
            r = mez(r, c['negro'], ((np.abs(x - .75) < .3) & (q.y < -1.4)) * .9); r = mez(r, c['crema'], ((x > 1.5) & (x < 2.5) & (q.y < -1.6) & (q.y > -2.2)) * .9 + (q.y > .8) * 1.0)
            return mez(r, c['negro'], ((np.abs(x - 1.3) < .3) & (q.y > .4) & (q.y < 1)) * .8)
        return mez(r, c['crema'], (q.y > .9) * (q.cara != 'arriba'))
    cola = lambda q: mez(c['piel'], c['negro'], ((q.pieza == 'tail_tip') & (q.z > 3)) * 1.0)
    pc, pp, R, T = capa(cuero, .06), capa(pierna, .05), capa(rostro, .04), capa(cola, .06)
    cuerpo = P('body', (0, 11.75, 0), (-3, 0, 0), cajas=[BC(0, -3.5, -8, 6.25, 7.25, 7.5, pc), BC(0, -3.25, -.75, 5.75, 6.25, 4.5, pc), BC(0, -3.9, 2.75, 6.25, 7, 5.5, pc)], hijos=[
        P('tail', (0, -2.75, 7.75), (-42, 0, 0), cajas=[BC(0, -.9, -.25, 1.75, 1.75, 4.25, T)], hijos=[P('tail_tip', (0, 0, 3.75), (22, 0, 0), cajas=[BC(0, -.8, -.25, 1.6, 1.6, 4.75, T)])])])
    ore = oreja(c['negro'], c['crema'], c['negro'], .55, -.6); N = capa(c['negro'], .04)
    cabeza = P('head', (0, 8.25, -8.5), cajas=[BC(0, -3.5, -4.5, 6.25, 5.5, 5.5, con_ojos(R, 'fiera', t['ojo'], t['linea'], 1, 4)), BC(0, -.25, -6.25, 3.25, 2.25, 2.25, hocico(lambda q: c['crema'] if q.cara != 'arriba' else mez(c['piel'], c['claro'], np.abs(q.a) * .6), c['nariz'], c['linea'], .75, .75))],
               hijos=[P('jaw', (0, 1.6, -3.75), cajas=[BC(0, .25, -2.25, 2.75, 1.1, 3.25, boca(c['crema']))])] + [P(n, (s * 2.1, -3.2, -1.6), (0, 0, s * 12), cajas=[BC(0, -3.5, -.5, 2.25, 4, 1, ore)], hijos=[P(m, (0, -3.4, 0), (0, 0, s * 14), cajas=[BC(0, -2.5, -.25, .5, 2.75, .5, N)])]) for n, m, s in (('right_ear', 'right_tuft', -1), ('left_ear', 'left_tuft', 1))])
    del_ = lambda n, x: P(n, (x, 14, -5.5), cajas=[BC(0, -3, -1.6, 2.9, 6.5, 3.5, pc), BC(0, 3.25, -1.1, 2.25, 5.25, 2.25, pp), pie(10, 3, 3.5, -2, 1.5, c['claro'], c['garra'], 3)])
    tras = lambda n, x: P(n, (x, 13, 5.25), cajas=[BC(0, -3, -2.1, 3, 8, 4.75, pc), BC(0, 4.75, -.5, 2.25, 5, 2.25, pp), pie(11, 3, 3.5, -1.6, 1.5, c['claro'], c['garra'], 3)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 1.75, 1.75))
