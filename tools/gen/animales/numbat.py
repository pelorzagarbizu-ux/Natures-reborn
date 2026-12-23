"""Numbat: hocico de aguja, raya en el ojo, barras blancas en el lomo y cola de escobilla."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='a8683c', lomo='6e4024', claro='c08858', grupa='4a2c1a', vientre='e8dabc', barra='f4ead2', raya='1e120c', nariz='140e0c', ojo='3a200e', linea='0e0806', pata='c89a6c', cola='b0703c', punta='ecdcbc', garra='4a3a2c')
TIPOS = [{}, dict(piel='82766a', lomo='564c44', claro='a49888', grupa='342c26', vientre='d8d0c0', pata='a89a86', cola='8a7c6c', punta='dcd4c4'), dict(piel='d0a068', lomo='a4783e', claro='e0bc88', grupa='7a5228', vientre='f4e8cc', raya='4a3018', pata='dcb880', cola='c88c50'),
         dict(piel='623a24', lomo='402416', claro='7e5034', grupa='28160c', vientre='b4a488', barra='d0c0a0', pata='74492c', cola='5c341e', punta='b0a084')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V + ruido(q.X * .6, 0, q.Z * .6, 3), 15.5, 18.5)); r = mez(r, c['claro'], (_h(q.i, (q.j + 2 * (q.i % 3)) // 3, S * 0, 6) > .78) * .5)
        if q.pieza == 'body':
            r = mez(r, c['grupa'], suave(L, -1.5, .5) * (1 - suave(V, 17.5, 19.5))); r = mez(r, c['barra'], ((L > -1.5) & (V < 19) & (((L + 100) % 1.5) < .55)) * 1.0); r = mez(r, c['vientre'], (V > 19.9) * .95)
        return r
    pierna = lambda q: mez(c['piel'], c['pata'], suave(q.Y, 18, 20))

    def rostro(q):
        r = mez(c['lomo'], c['piel'], suave(q.y, -2.5, -1.2)); lado = q.cara in ('lado_a', 'lado_b')
        r = mez(r, c['vientre'], (((q.y > .5) & (q.cara != 'arriba')) | (lado & (q.y < -.7) & (q.y > -1.3))) * .95)
        return mez(r, c['raya'], ((lado | ((q.cara == 'frente') & (np.abs(q.x) > .5))) & (q.y >= -.7) & (q.y < .1)) * .95)
    cola = lambda q: mez(mez(c['cola'], c['claro'], (_h(q.i, q.j // 2, 0 * q.i, 6) > .7) * .7), c['punta'], ((q.pieza == 'tail_tip') * suave(q.z, 2, 4) + (_h(q.i, q.j // 2, 0 * q.i, 8) > .88) * .5))
    pc, pp, R, T = capa(pelaje, .09, dientes=.4), capa(pierna, .05), capa(rostro, .05), capa(cola, .2, dientes=.7)
    cuerpo = P('body', (0, 18, 0), (2, 0, 0), cajas=[BC(0, -2.1, -4.75, 3.9, 4.25, 5, pc), BC(0, -2.4, 0, 4.4, 4.75, 4.75, pc)], hijos=[
        P('tail', (0, -.75, 4.25), (14, 0, 0), cajas=[BC(0, -.9, -.25, 1.9, 1.9, 4, T)], hijos=[P('tail_tip', (0, 0, 3.5), (14, 0, 0), cajas=[BC(0, -1.25, -.25, 2.5, 2.5, 5, T)])])])
    ore = oreja(c['piel'], c['vientre'], c['lomo'], .4, -.3)
    cabeza = P('head', (0, 16.75, -4.75), (6, 0, 0), cajas=[BC(0, -2.1, -3.25, 3.9, 3.6, 3.75, con_ojos(R, 'chico', t['ojo'], t['linea'], 1, 1)), BC(0, -.4, -5, 2.1, 1.75, 2.25, capa(lambda q: mez(c['vientre'], c['piel'], (q.cara == 'arriba') * .8), .04)),
                                                          BC(0, -.2, -6.75, 1.25, 1.25, 2.1, hocico(lambda q: mez(c['vientre'], c['piel'], (q.cara == 'arriba') * .8), c['nariz'], c['linea'], .7, .75, False))],
               hijos=orejas(1.5, -1.75, -.9, lambda l: [BC(0, -2, -.4, 1.4, 2.25, .9, ore)], 16))
    del_ = lambda n, x: P(n, (x, 19.25, -3.4), cajas=[BC(0, -1.25, -.9, 1.7, 3, 2, pc), BC(0, 1.5, -.6, 1.3, 2.5, 1.3, pp), pie(4.75, 1.6, 2.25, -1.4, 1, c['pata'], c['garra'], 3, c['garra'])])
    tras = lambda n, x: P(n, (x, 19, 3.25), cajas=[BC(0, -1.5, -1.4, 2, 3.5, 2.9, pc), BC(0, 1.75, -.5, 1.3, 2.5, 1.3, pp), pie(5, 1.6, 2.4, -1.2, 1, c['pata'], c['garra'], 3, c['garra'])])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 1.3, 1.4))
