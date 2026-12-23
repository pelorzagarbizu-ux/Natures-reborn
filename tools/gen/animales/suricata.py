"""Suricata: palillo con patas, antifaz oscuro, rayas suaves en la grupa y rabo de punta negra."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='bea47c', lomo='a0865e', claro='d8c49e', crema='eee0c4', raya='786044', negro='2a211a', nariz='2a1e18', ojo='140e0a', linea='120c0a', garra='5e4c3a')
TIPOS = [{}, dict(piel='c48856', lomo='a46a3c', claro='dca87c', crema='f0d8b8', raya='6e4424'), dict(piel='a8a69c', lomo='8c8a80', claro='c6c4b8', crema='e6e4da', raya='5e5c54'), dict(piel='e6d9bc', lomo='d0c0a0', claro='f2e9d6', crema='fbf6ea', raya='bea888', negro='7a6654', nariz='d89a94', ojo='5a1a1a', linea='5a4a3e')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V, 18.5, 20.5)); r = mez(r, c['raya'], ((L % 1.75 < .6) & (L > .4) & (V < 21) & (V > 16.5)) * .8)
        return mez(r, c['crema'], ((V > 21.6) & (q.pieza == 'body')) * .9)

    def rostro(q):
        r = mez(c['piel'], c['claro'], suave(q.y, -2, -.5)); x = np.abs(q.x)
        if q.cara == 'frente':
            return mez(mez(r, c['negro'], ((x > .4) & (q.y > -1.6) & (q.y < .2)) * .95), c['crema'], (q.y > .4) * .8)
        return mez(r, c['crema'], (q.y > .8) * .7)
    cola = lambda q: mez(c['piel'], c['negro'], ((q.pieza == 'tail_tip') & (q.z > 3.4)) * 1.0)
    pc, R, T, N = capa(pelaje, .06), capa(rostro, .04), capa(cola, .05), capa(lambda q: mez(c['piel'], c['claro'], .4), .05)
    cuerpo = P('body', (0, 20.5, 0), cajas=[BC(0, -1.75, -4.5, 3, 3.5, 5, pc), BC(0, -2, .25, 3.5, 4, 4.5, pc)], hijos=[
        P('tail', (0, -.75, 4.5), (-25, 0, 0), cajas=[BC(0, -.6, -.25, 1.25, 1.25, 3.5, T)], hijos=[P('tail_tip', (0, 0, 3), (10, 0, 0), cajas=[BC(0, -.5, -.25, 1, 1, 5.25, T)])])])

    def ore(q):
        return c['negro']
    cabeza = P('head', (0, 19.5, -4.5), cajas=[BC(0, -2.25, -2.75, 3.75, 3.5, 3.25, con_ojos(R, 'chico', t['ojo'], t['linea'], 0, 1)), BC(0, -.25, -4.25, 1.75, 1.5, 1.75, hocico(c['crema'], c['nariz'], c['linea'], .5, .5))],
               hijos=orejas(1.8, -1, -.6, lambda l: [BC(0, -.75, -.5, .75, 1.25, 1, capa(ore, .03))], 4))
    del_ = lambda n, x: P(n, (x, 21, -3.5), cajas=[BC(0, -1, -.75, 1.25, 2.25, 1.5, N), BC(0, 1, -.5, 1, 1.5, 1, N), pie(3, 1.25, 1.75, -1.25, .75, c['claro'], c['garra'], 2, c['garra'])])
    tras = lambda n, x: P(n, (x, 21, 3), cajas=[BC(0, -1.5, -1, 1.75, 2.75, 2.5, pc), BC(0, 1, -.4, 1.1, 1.5, 1.1, N), pie(3, 1.25, 2.25, -1.25, .75, c['claro'], c['garra'], 2, c['garra'])])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 1.1, 1.3))
