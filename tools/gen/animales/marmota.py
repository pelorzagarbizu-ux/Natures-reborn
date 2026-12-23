"""Marmota: gordita, morro claro, paletas naranjas y cola corta y oscura."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='8a6e50', lomo='6a5440', claro='a88c6c', vientre='c49a70', hocico='d8ccb8', frente='4a3a2c', nariz='2a201a', ojo='3a2a1c', linea='0a0806', pata='5a4634', garra='2a2018', cola='3a2e24', diente='e0902a')
TIPOS = [{}, dict(piel='8a6a44', lomo='6a4a30', claro='a88a58', vientre='d8a840', hocico='e4d4a8', frente='3a281a', cola='5a4228', pata='6a5238'),
         dict(piel='b49a6a', lomo='9a7e50', claro='c8b080', vientre='dcc498', hocico='e8dcc0', frente='7a6038', cola='8a6e44', pata='8a7048', diente='e8a038'),
         dict(piel='4e3e30', lomo='34281e', claro='6a5644', vientre='7e6650', hocico='9a8670', frente='20160e', cola='24190f', pata='3a2c20', garra='140e08')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V + ruido(q.X * .6, 0, q.Z * .6, 3), 13.5, 17)); r = mez(r, c['claro'], (_h(q.i, (q.j + 2 * (q.i % 3)) // 4, S * 0, 6) > .72) * .6)
        return mez(r, c['vientre'], (((V > 20.3) | ((q.cara == 'frente') & (np.abs(q.X) < 2.2))) & (q.pieza == 'body')) * .85)

    def rostro(q):
        x = np.abs(q.x); r = mez(c['frente'], c['piel'], suave(q.y, -2, -.4) * (q.cara != 'arriba'))
        return mez(r, c['hocico'], (((q.y > .9) & (q.cara != 'arriba')) | ((q.cara == 'frente') & (x > 1.6) & (q.y > .2))) * .8)
    pc, R, N = capa(pelaje, .15, dientes=.7), capa(rostro, .07), capa(c['pata'], .07)
    cuerpo = P('body', (0, 17.75, 0), cajas=[BC(0, -3.25, -5, 6.25, 6.5, 5.25, pc), BC(0, -3.75, 0, 7, 7.25, 5.5, pc)], hijos=[
        P('tail', (0, -.5, 5), (-22, 0, 0), cajas=[BC(0, -1.1, -.25, 2.25, 2, 3, capa(lambda q: mez(c['piel'], c['cola'], .6), .15, dientes=.4))], hijos=[P('tail_tip', (0, 0, 2.5), (6, 0, 0), cajas=[BC(0, -1.25, -.25, 2.5, 2.25, 3, capa(c['cola'], .18, dientes=.6))])])])
    ore = oreja(c['piel'], c['hocico'], c['lomo'], .4, -.2); di = capa(c['diente'], .04, tipo='liso')
    cabeza = P('head', (0, 16, -4.5), cajas=[BC(0, -3, -4, 5.25, 5, 4.75, con_ojos(R, 'chico', t['ojo'], t['linea'], 1, 3)), BC(0, -.3, -5.75, 3, 2.2, 2.25, hocico(c['hocico'], c['nariz'], c['linea'], .75, .75)), BC(0, 1.5, -5.85, 1, .65, .3, di)],
               hijos=orejas(2.1, -2.5, -.9, lambda l: [BC(0, -1.1, -.5, 1.4, 1.4, .9, ore)], 24))
    del_ = lambda n, x: P(n, (x, 19.75, -3.25), cajas=[BC(0, -1.6, -1.1, 2.1, 3.25, 2.4, pc), BC(0, 1.5, -.8, 1.7, 1.75, 1.7, N), pie(4.25, 2, 2.6, -1.6, 1, c['pata'], c['pata'] * .6, 3, c['garra'])])
    tras = lambda n, x: P(n, (x, 19.75, 3.25), cajas=[BC(0, -2, -1.75, 2.6, 3.75, 3.5, pc), BC(0, 1.5, -.8, 1.8, 1.75, 1.8, N), pie(4.25, 2.1, 3, -1.6, 1, c['pata'], c['pata'] * .6, 3, c['garra'])])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 1.9, 2.2))
