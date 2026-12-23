"""Demonio de Tasmania: cabezón negro, collar blanco, orejas rosas y colmillos."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='262020', lomo='181414', claro='383030', hocico='3a3030', blanco='f0ece4', nariz='1a1212', ojo='7a3020', linea='080606', oreja='d07878', garra='b0a698', colmillo='f4eee0', anca=0)
TIPOS = [{}, dict(anca=1), dict(piel='4a3e34', lomo='33291f', claro='605246', hocico='64564a', blanco='e8e0d0', oreja='c08070', anca=1),
         dict(piel='dcd4c8', lomo='cac2b4', claro='ece6dc', hocico='e6dace', blanco='fffaf2', nariz='e49a9a', oreja='e8a0a0', ojo='9a1c24', linea='6a3a3a', garra='c0b6a6', anca=0)]


def modelo():
    t = dict(BASE, **TIPOS[SEMILLA[0] // 13]); c = {k: hx(v) for k, v in t.items() if k != 'anca'}

    def pelaje(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V, 15.5, 18)); r = mez(r, c['claro'], (_h(q.i, (q.j + 2 * (q.i % 3)) // 4, S * 0, 6) > .76) * .6)
        if q.pieza == 'body':
            o = .5 * ruido(V * .7, S * 5, 0 * V, 4)
            r = mez(r, c['blanco'], ((V > 15.7) & (L < -3 + o) & (L > -5 + o)) * 1.0 + ((q.cara == 'frente') & (V > 17.5) & (np.abs(q.X) < 3)) * 1.0)
            if t['anca']:
                r = mez(r, c['blanco'], ((V > 15.6) & (V < 17.4) & (L > 3) & (L < 5.4)) * 1.0)
        return r

    def rostro(q):
        r = mez(c['lomo'], c['piel'], suave(q.y, -3, -1)); x = np.abs(q.x)
        return mez(r, c['hocico'], ((q.cara == 'frente') & (q.y > .4)) * .8)
    pc, R, N = capa(pelaje, .11, dientes=.4), capa(rostro, .06), capa(lambda q: mez(c['lomo'], c['piel'], .6), .07)
    cuerpo = P('body', (0, 17.5, 0), cajas=[BC(0, -3.25, -6, 6.5, 6.5, 6.25, pc), BC(0, -3, 0, 6, 6, 5.75, pc)], hijos=[
        P('tail', (0, -1.5, 5.5), (-14, 0, 0), cajas=[BC(0, -1.1, -.25, 2.25, 2.25, 3.25, pc)], hijos=[P('tail_tip', (0, 0, 2.75), (-4, 0, 0), cajas=[BC(0, -.8, -.25, 1.6, 1.6, 3.25, N)])])])
    ore = oreja(c['oreja'], mez(c['oreja'], hx('ffffff'), .25), c['oreja'] * .8, .5, -.5); co = capa(c['colmillo'], .03, tipo='liso')
    cabeza = P('head', (0, 16, -5.25), cajas=[BC(0, -3.4, -4.5, 6.4, 5.6, 5, con_ojos(R, 'chico', t['ojo'], t['linea'], 2, 4)), BC(0, -.6, -6.9, 3.75, 2.5, 3, hocico(c['hocico'], c['nariz'], c['linea'], .75, .75, False)),
                                              BC(-1.4, 1.75, -6.7, .5, 1, .5, co), BC(1.4, 1.75, -6.7, .5, 1, .5, co)],
               hijos=[P('jaw', (0, 1.75, -3.75), cajas=[BC(0, .4, -2.7, 3, 1.1, 3.4, boca(c['hocico']))])] + orejas(2.4, -3, -1.6, lambda l: [BC(0, -2.1, -.5, 2.4, 2.4, .9, ore)], 24))
    del_ = lambda n, x: P(n, (x, 19, -3.75), cajas=[BC(0, -1.75, -1.25, 2.5, 3.75, 2.75, capa(lambda q: mez(c['piel'], c['blanco'], ((q.Y < 18.4) & (q.Z < -3.4)) * 1.0), .07)), BC(0, 1.75, -.9, 2, 2.25, 2, N), pie(5, 2.5, 3, -1.9, 1.25, c['piel'], c['lomo'], 3, c['garra'])])
    tras = lambda n, x: P(n, (x, 19, 3.75), cajas=[BC(0, -2, -1.75, 2.75, 4, 3.5, pc), BC(0, 1.75, -.75, 2, 2.25, 2, N), pie(5, 2.4, 3, -1.6, 1.25, c['piel'], c['lomo'], 3, c['garra'])])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 2.3, 2))
