"""Koala: cabezón, orejas de algodón, narizota de cuero y barriga blanca."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='8c9094', lomo='72767c', claro='abafb3', blanco='eceae4', nariz='201e22', ojo='4a3420', linea='181618', garra='34302e', pata='6c7076')
TIPOS = [{}, dict(piel='a8acb0', lomo='8f9398', claro='c6c9cc', blanco='f4f3ee', pata='868a90'), dict(piel='80746a', lomo='665a50', claro='9e9286', blanco='e0d8ca', pata='5c5048'), dict(piel='c8b294', lomo='b09878', claro='decdb0', blanco='f6eedf', nariz='4a3630', linea='3a2a22', pata='a48c6c')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V + 1.3 * ruido(q.X * .7, 0, q.Z * .7, 3), 9, 13)); r = mez(r, c['claro'], ((_h(q.i, (q.j + 2 * (q.i % 3)) // 4, S * 0, 6) > .82)) * .5)
        if q.pieza == 'body':
            r = mez(r, c['blanco'], ((V > 18) | ((q.cara == 'frente') & (np.abs(q.X) < 2.8) & (q.Y > 12))) * .95)
            r = mez(r, c['blanco'], ((q.cara == 'detras') & (q.Y > 15) & (_h(q.i // 2, q.j // 2, S * 0, 9) > .45)) * .7)
        return r
    pierna = lambda q: mez(mez(c['piel'], c['pata'], suave(q.Y, 18, 21)), c['blanco'], ((np.abs(q.X) < 2.6) & (q.cara in ('lado_a', 'lado_b'))) * .5)

    def rostro(q):
        r = mez(c['lomo'], c['piel'], suave(q.y, -4.5, -2.5)); x = np.abs(q.x)
        r = mez(r, c['claro'], ((q.cara == 'frente') & (x > 1.5) & (q.y > -1)) * .5)
        return mez(r, c['blanco'], (q.y > 2.2) * (q.cara != 'arriba') * .95)

    def napia(q):
        return mez(c['nariz'], hx('5a565c') if SEMILLA[0] != 39 else c['nariz'] * 1.4, ((q.cara == 'frente') & (q.a < -.1) & (q.a > -.6) & (q.b < -.35)) * .7 + (q.cara == 'arriba') * .5)

    def ore(q):
        if q.cara == 'frente':
            return mez(c['claro'], c['blanco'], ((np.abs(q.a) < .7) & (q.b > -.6)) * 1.0)
        return mez(c['piel'], c['blanco'], (np.abs(q.a) > .8) * .6 if q.cara == 'detras' else (_h(q.i, q.j, 0 * q.i, 4) > .5) * .7)
    pc, pp, R, O = capa(pelaje, .18, dientes=1.0), capa(pierna, .1, dientes=.5), capa(rostro, .1), capa(ore, .2)
    cuerpo = P('body', (0, 15, 0), cajas=[BC(0, -5, -5, 8, 8.5, 5, pc), BC(0, -5, -.5, 9, 9, 6, pc)])
    cabeza = P('head', (0, 10.5, -5), cajas=[
        BC(0, -4.5, -5, 9, 8.5, 6.5, con_ojos(R, 'dulce', t['ojo'], t['linea'], 3, 5)), BC(-4.6, 0, -3.5, 1, 3.75, 3.25, capa(c['claro'], .15)), BC(4.6, 0, -3.5, 1, 3.75, 3.25, capa(c['claro'], .15)), BC(0, -1.5, -6.25, 2.5, 3.75, 1.75, capa(napia, .03, tipo='liso')), BC(0, 2, -5.5, 4, 1.75, 1, capa(c['blanco'], .06)),
    ], hijos=orejas(4.2, -3, -1.2, lambda l: [BC(l * .8, -3.25, -.75, 4.5, 4.75, 1.5, O)], 28))
    del_ = lambda n, x: P(n, (x, 15, -3), cajas=[BC(0, -1.5, -1.75, 3, 5.5, 3.5, pc), BC(0, 4, -1.5, 2.75, 3.5, 2.75, pp), pie(9, 3, 3.5, -2, 1.5, c['pata'], c['garra'], 3, c['garra'])])
    tras = lambda n, x: P(n, (x, 17, 3), cajas=[BC(0, -2, -2.25, 3.5, 5, 4.5, pc), BC(0, 3, -1.25, 2.75, 2.75, 2.75, pp), pie(7, 3, 4, -2.25, 1.5, c['pata'], c['garra'], 3, c['garra'])])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 3, 2.8))
