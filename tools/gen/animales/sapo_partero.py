"""Sapo partero: rechoncho, verrugoso y con ojos de oro."""
from animales.reptil import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(lomo='8a7458', lomo2='6e5a42', vientre='cbb89a', mota='4a3a2a', ojo='e8c860', vena='c89a78', linea='1a1008', verruga='a89070')
TIPOS = [{}, dict(lomo='7c8a5c', lomo2='626e44', vientre='c4cba0', mota='3a4428', verruga='9cac7c'), dict(lomo='7c808a', lomo2='626670', vientre='bcc0c8', mota='363a46', verruga='9ea2ae'), dict(lomo='a8583a', lomo2='8a422a', vientre='e0b890', mota='4a2216', verruga='c87a58')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def piel(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['lomo2'], suave(ruido(q.X * .5, q.Y * .5, q.Z * .5, 5), .4, .65) * .7)
        r = mez(r, c['mota'], manchas(q, 1.9, .34, 5, .9) * (V < 21.6) * .75); v = _h(q.i // 2, q.j // 2, 0 * q.i, 9)
        r = mez(r, c['verruga'], ((v > .74) & (q.i % 2 == 0) & (q.j % 2 == 0)) * 1.0); r = mez(r, c['mota'], ((v > .74) & (q.i % 2 == 1) & (q.j % 2 == 1)) * .6)
        if q.pieza in ('shin', 'foot') or '_leg' in q.pieza:
            r = mez(r, c['mota'], ((q.Z + 40) % 1.75 < .6) * .55)
        return mez(r, c['vientre'], suave(V, 21.4, 22.4) * (q.pieza in ('body', 'head')) * .95)

    def rostro(q):
        x = np.abs(q.x); r = piel(q); r = mez(r, c['vientre'], ((q.y > .9) & (q.cara != 'arriba')) * .8); r = mez(r, c['linea'], ((q.cara not in ('arriba', 'abajo')) & (np.abs(q.y - .75) < .26)) * .75)
        return mez(r, c['linea'], ((q.cara == 'frente') & (np.abs(x - .5) < .26) & (np.abs(q.y + .75) < .26)) * .8)
    M_, R = capa(piel, .03, tipo='cuero'), capa(rostro, .03, tipo='cuero'); ojo = ojo_s(t['ojo'], t['linea'], lambda q: mez(c['lomo'], c['lomo2'], .4), c['lomo2'])
    cuerpo = P('body', (0, 20.25, 0), (-10, 0, 0), cajas=[BC(0, -1.9, -2.75, 6.1, 4.1, 3.5, M_), BC(0, -1.9, .25, 5.6, 4, 3.25, M_), BC(-2.2, -2.4, -2.1, 1.25, .75, 2.4, M_), BC(2.2, -2.4, -2.1, 1.25, .75, 2.4, M_)])
    cabeza = P('head', (0, 19.25, -2.25), cajas=[BC(0, -1.6, -3.1, 5.75, 3.1, 3.75, R), BC(-1.75, -2.75, -2.6, 2.1, 2.1, 2.1, ojo), BC(1.75, -2.75, -2.6, 2.1, 2.1, 2.1, ojo)],
               hijos=[P('jaw', (0, 1.25, -.25), cajas=[BC(0, -.05, -2.6, 5.75 - .4, 1.1, 2.9, boca(c['vientre']))]), P('throat', (0, 1.4, -1), cajas=[BC(0, -.75, -1.6, 3.25, 1.6, 2.4, capa(mez(c['vientre'], c['vena'], .35), .03, tipo='liso'))])])

    def del_(n, x):
        s = np.sign(x)
        return P(n, (x, 20.75, -1.75), cajas=[BC(s * .3, -.75, -.75, 1.6, 1.75, 1.6, M_), BC(s * .6, .75, -.6, 1.6 - .3, 1.75, 1.25, M_), pie_en(s * .8, 3.25, 2, 1.9, -1.4, .6, piel, c['lomo2'], 4, c['vientre'])])

    def tras(n, x):
        s = np.sign(x)
        return P(n, (x, 20.5, 2), cajas=[BC(s * .5, -1.1, -2.75, 1.9, 2.4, 4.1, M_), BC(s * .9, 1, -1.75, 1.75, 1.9, 2.9, M_), pie_en(s * 1.25, 3.5, 2.25, 3.4, -3.4 + .75, .7, piel, c['lomo2'], 5, c['vientre'])])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 2.3, 2.6))
