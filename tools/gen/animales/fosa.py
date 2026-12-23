"""Fosa: puma en miniatura con cola de cuerda y morro de perro."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='8a4e2c', lomo='6c3a1e', claro='ac7044', crema='d8a878', negro='241610', nariz='2a1a16', ore='c88a6a', cola='7a4426', pata='6a3a20', ojo='d8902a', linea='140a06', garra='d8c8b0')
TIPOS = [{}, dict(piel='b07a44', lomo='905e30', claro='cc9c68', crema='ecd0a0', cola='9a6a3a', pata='8a5a30', ojo='c8b03a'), dict(piel='3a2a26', lomo='281c1a', claro='54403a', crema='6e5650', negro='100a08', ore='7a5a50', cola='2c1f1c', pata='221816', ojo='e0a82a'), dict(piel='dcc8a8', lomo='c4ae8a', claro='ece0c8', crema='faf2e2', negro='8a7050', nariz='b88070', ore='eac0ac', cola='d0bc98', pata='bca680', ojo='7ab0c0', linea='6a5438')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q); r = mez(c['lomo'], c['piel'], suave(V + ruido(q.X * .6, 0, q.Z * .6, 3), 11.5, 14)); r = mez(r, c['claro'], (_h(q.i, q.j // 4, 0 * q.i, 6) > .82) * .45 + suave(V, 15.5, 17) * .5); return mez(r, c['crema'], ((V > 17.6) & (q.pieza == 'body')) * .9)

    def rostro(q):
        r = mez(c['lomo'], c['piel'], suave(q.y, -3, -1)); x = np.abs(q.x); return mez(r, c['crema'], ((q.cara == 'frente') & (x > .7) & (x < 1.9) & (q.y < -1.7)) * .7 + ((q.y > .9) & (q.cara != 'arriba')) * .8)
    pierna = lambda q: mez(c['piel'], c['pata'], suave(q.Y, 17.5, 20.5)); cola = lambda q: mez(mez(c['cola'], c['claro'], (_h(q.i, q.j // 3, 0 * q.i, 6) > .75) * .4), c['negro'], ((q.pieza == 'tail_tip') & (q.z > 3.5)) * .7)
    pc, pp, R, T = capa(pelaje, .05), capa(pierna, .05), capa(rostro, .04), capa(cola, .08); moro = lambda q: mez(c['piel'], c['crema'], ((q.b > -.1) & (q.cara != 'arriba')) * .9)
    cuerpo = P('body', (0, 14.5, 0), cajas=[BC(0, -2.75, -7.5, 5, 5.6, 6, pc), BC(0, -2.4, -1.75, 4.4, 4.75, 5.25, pc), BC(0, -2.9, 3, 5, 5.5, 4.5, pc)], hijos=[P('tail', (0, -1.6, 7), (-20, 0, 0), cajas=[BC(0, -.9, -.25, 1.75, 1.75, 6, T)], hijos=[P('tail_mid', (0, 0, 5.5), (10, 0, 0), cajas=[BC(0, -.8, -.25, 1.6, 1.6, 6, T)], hijos=[P('tail_tip', (0, 0, 5.5), (14, 0, 0), cajas=[BC(0, -.75, -.25, 1.5, 1.5, 6, T)])])])])
    ore = oreja(c['piel'], c['ore'], c['lomo'], .5, -.4)
    cabeza = P('head', (0, 12.25, -7.75), cajas=[BC(0, -2.6, -4, 4.4, 4.4, 4.5, con_ojos(R, 'fiera', t['ojo'], t['linea'], 0, 2)), BC(0, -.5, -6, 2.6, 2.1, 2.5, hocico(moro, c['nariz'], c['linea'], .75, .75)), BC(0, -1.6, .25, 3.6, 4, 2, pc)], hijos=[P('jaw', (0, 1.4, -3), cajas=[BC(0, .15, -2.6, 2.1, .9, 3.1, boca(c['crema']))])] + orejas(1.75, -2.2, -1.2, lambda l: [BC(0, -1.6, -.5, 1.75, 1.9, 1, ore)], 26))
    del_ = lambda n, x: P(n, (x, 16, -5.25), cajas=[BC(0, -2.1, -1.25, 2.1, 4.75, 2.75, pc), BC(0, 2.5, -.9, 1.75, 3.9, 1.8, pp), pie(8, 2.25, 2.9, -1.6, 1.25, c['pata'], c['pata'] * .5, 3, c['garra'])])
    tras = lambda n, x: P(n, (x, 15.75, 5), cajas=[BC(0, -2.1, -1.75, 2.25, 5.25, 3.75, pc), BC(0, 3, -.4, 1.75, 3.75, 1.8, pp), pie(8.25, 2.25, 3, -1.25, 1.25, c['pata'], c['pata'] * .5, 3, c['garra'])])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 1.6, 1.6))
