"""Coatí: trompa respingona, antifaz, cola larguísima en alto y anillada."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='7a5030', lomo='5a3822', claro='a47a4c', vientre='c8a878', hocico='d8c098', antifaz='2a1c12', nariz='1a1210', ojo='6a4020', linea='100a08', pata='2e2018', cola='8a5c34', anillo='3a2616', garra='cdbb9a')
TIPOS = [{}, dict(piel='b0622e', lomo='8a4822', claro='c88450', vientre='e0b888', hocico='ecd0a8', antifaz='4a2818', pata='4a2c1c', cola='b8703c', anillo='6a3418'),
         dict(piel='766e60', lomo='56504a', claro='98907e', vientre='bcb4a0', hocico='cfc7b2', antifaz='2e2a26', pata='36322c', cola='8a8272', anillo='3a3630'),
         dict(piel='40332a', lomo='2a211a', claro='5a4a3c', vientre='6a5a48', hocico='8a7a68', antifaz='140e0a', pata='1a1410', cola='4c3e32', anillo='1a120c')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V, 13.5, 16)); r = mez(r, c['claro'], (_h(q.i, (q.j + 2 * (q.i % 3)) // 4, S * 0, 6) > .78) * .55)
        r = mez(r, c['claro'], ((L < -2) & (V > 14)) * .5)
        return mez(r, c['vientre'], ((V > 18.4) & (q.pieza == 'body')) * .9)
    pierna = lambda q: mez(c['piel'], c['pata'], suave(q.Y, 17.5, 20))

    def rostro(q):
        r = mez(c['lomo'], c['piel'], suave(q.y, -2.5, -1)); x = np.abs(q.x)
        if q.cara == 'frente':
            r = mez(r, c['antifaz'], ((x > .4) & (q.y > -1.6) & (q.y < .6)) * .85); return mez(r, c['hocico'], (((x > .6) & (x < 1.6) & (q.y < -1.6)) | (q.y > .9)) * .9)
        return mez(r, c['hocico'], ((q.y > .6) & (q.cara != 'arriba')) * .8)
    cola = lambda q: mez(c['cola'], c['anillo'], ((np.floor((q.z + 100) / 1.2) % 2 == 0) | ((q.pieza == 'tail_tip') & (q.z > 3.6))) * .9)
    pc, pp, R, T = capa(pelaje, .13, dientes=.5), capa(pierna, .06), capa(rostro, .06), capa(cola, .13, dientes=.3)
    cuerpo = P('body', (0, 16, 0), (3, 0, 0), cajas=[BC(0, -2.6, -5, 4.75, 5, 5.25, pc), BC(0, -2.9, 0, 5.25, 5.5, 5, pc)], hijos=[
        P('tail', (0, -1.75, 4.5), (58, 0, 0), cajas=[BC(0, -1.1, -.25, 2.25, 2.25, 5, T)], hijos=[P('tail_mid', (0, 0, 4.5), (16, 0, 0), cajas=[BC(0, -1, -.25, 2, 2, 5, T)], hijos=[P('tail_tip', (0, 0, 4.5), (-34, 0, 0), cajas=[BC(0, -.8, -.25, 1.6, 1.6, 4.75, T)])])])])
    ore = oreja(c['lomo'], c['hocico'], c['hocico'], .5, -.3)
    cabeza = P('head', (0, 14.5, -5), (4, 0, 0), cajas=[BC(0, -2.6, -3.5, 4.75, 4.25, 4, con_ojos(R, 'chico', t['ojo'], t['linea'], 1, 2)), BC(0, -.4, -5.5, 2.4, 2, 2.5, capa(c['hocico'], .05)),
                                                       BC(0, -.75, -7.5, 1.6, 1.6, 2.5, hocico(lambda q: mez(c['hocico'], c['antifaz'], (q.cara == 'arriba') * .4), c['nariz'], c['linea'], .8, 1, False))],
               hijos=orejas(1.9, -2.1, -.9, lambda l: [BC(0, -1.4, -.5, 1.5, 1.6, 1, ore)], 26))
    del_ = lambda n, x: P(n, (x, 17.25, -3.5), cajas=[BC(0, -1.5, -1.1, 2.1, 4, 2.4, pc), BC(0, 2.25, -.8, 1.6, 3.5, 1.6, pp), pie(6.75, 2, 2.75, -1.6, 1.1, c['pata'], c['pata'] * .5, 3, c['garra'])])
    tras = lambda n, x: P(n, (x, 17, 3.25), cajas=[BC(0, -1.75, -1.6, 2.4, 4.5, 3.5, pc), BC(0, 2.5, -.6, 1.6, 3.5, 1.6, pp), pie(7, 2, 3, -1.4, 1.1, c['pata'], c['pata'] * .5, 3, c['garra'])])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 1.6, 1.7))
