"""Rana de cueva: pálida y fina, con patas de muelle y venas a la vista."""
from animales.reptil import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(lomo='dcc8bc', lomo2='c4aa9e', vientre='f4e8e0', mota='a8808a', ojo='c8485a', vena='d89a9a', linea='241a1e')
TIPOS = [{}, dict(lomo='a4ac8c', lomo2='889070', vientre='d8dcc0', mota='60684c', vena='b8c0a0', ojo='d8b03a'), dict(lomo='e4ac6c', lomo2='cc9250', vientre='f4dcb4', mota='9a6234', vena='e8b888', ojo='4a2a1a'), dict(lomo='403e4a', lomo2='2e2c38', vientre='6a6878', mota='e8c838', vena='7e7c90', ojo='e8c838')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def piel(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['lomo2'], suave(ruido(q.X * .5, q.Y * .5, q.Z * .5, 5), .4, .65) * .7)
        n = ruido(q.X * .7 + 3, V * .7, L * .7, 8); r = mez(r, c['vena'], (np.abs(n - .5) < .03) * .7); r = mez(r, c['mota'], manchas(q, 2, .24, 5, .9) * (V < 21.6) * .9)
        if q.pieza in ('shin', 'foot') or '_leg' in q.pieza:
            r = mez(r, c['mota'], ((q.Z + 40) % 1.75 < .6) * .55)
        return mez(r, c['vientre'], suave(V, 21.4, 22.4) * (q.pieza in ('body', 'head')) * .95)

    def rostro(q):
        x = np.abs(q.x); r = piel(q); r = mez(r, c['vientre'], ((q.y > .9) & (q.cara != 'arriba')) * .8); r = mez(r, c['linea'], ((q.cara not in ('arriba', 'abajo')) & (np.abs(q.y - .75) < .26)) * .75)
        return mez(r, c['linea'], ((q.cara == 'frente') & (np.abs(x - .75) < .26) & (np.abs(q.y + .75) < .26)) * .8)
    M_, R = capa(piel, .03, tipo='liso'), capa(rostro, .03, tipo='liso'); ojo = ojo_s(t['ojo'], t['linea'], lambda q: mez(c['lomo'], c['lomo2'], .4), c['lomo2'])
    cuerpo = P('body', (0, 20.25, 0), (-10, 0, 0), cajas=[BC(0, -1.9, -2.75, 4.7, 4.1, 3.5, M_), BC(0, -1.9, .25, 4.25, 4, 3.25, M_)])
    cabeza = P('head', (0, 19.25, -2.25), cajas=[BC(0, -1.6, -3.1, 5, 3.1, 3.75, R), BC(-1.6, -2.75, -2.6, 2.1, 2.1, 2.1, ojo), BC(1.6, -2.75, -2.6, 2.1, 2.1, 2.1, ojo)],
               hijos=[P('jaw', (0, 1.25, -.25), cajas=[BC(0, -.05, -2.6, 5 - .4, 1.1, 2.9, boca(c['vientre']))]), P('throat', (0, 1.4, -1), cajas=[BC(0, -.75, -1.6, 3.25, 1.6, 2.4, capa(mez(c['vientre'], c['vena'], .35), .03, tipo='liso'))])])

    def del_(n, x):
        s = np.sign(x)
        return P(n, (x, 20.75, -1.75), cajas=[BC(s * .3, -.75, -.75, 1.3, 1.75, 1.6, M_), BC(s * .6, .75, -.6, 1.3 - .3, 1.75, 1.25, M_), pie_en(s * .8, 3.25, 2, 1.9, -1.4, .6, piel, c['lomo2'], 4, c['vientre'])])

    def tras(n, x):
        s = np.sign(x)
        return P(n, (x, 20.5, 2), cajas=[BC(s * .5, -1.1, -2.75, 1.9, 2.4, 4.1, M_), BC(s * .9, 1, -1.75, 1.75, 1.9, 2.9, M_), pie_en(s * 1.25, 3.5, 2.25, 4.1, -4.1 + .75, .7, piel, c['lomo2'], 5, c['vientre'])])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 1.9, 2))
