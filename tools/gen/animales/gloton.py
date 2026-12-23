"""Glotón: medio oso, medio marta; banda clara por el costado, garras de raqueta y cola peluda."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='3c281c', lomo='2c1c13', claro='563c2a', banda='c09a66', pata='1c1310', frente='a88a66', nariz='0e0a0a', ojo='2a160c', linea='0a0706', garra='e4d8c0', pecho='e8d4a8')
TIPOS = [{}, dict(piel='6a4a30', lomo='523722', claro='86623f', banda='dcbc88', pata='34231a', frente='c8a880'), dict(piel='241b18', lomo='181210', claro='362a26', banda='7a5c3e', pata='100c0b', frente='6a543e'), dict(piel='c0a684', lomo='a88c68', claro='d8c2a2', banda='f2e4c6', pata='7a6046', frente='ecdcc0', ojo='5a3420')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q); r = mez(c['lomo'], c['piel'], (_h(q.i, q.j // 4, 0 * q.i, 6) > .4) * .8); r = mez(r, c['claro'], (_h(q.i, q.j // 4, 0 * q.i, 9) > .84) * .7)
        b = 14.4 + .8 * ruido(L * .5, S * 3, 0 * V, 3) - .22 * L; r = mez(r, c['banda'], ((np.abs(V - b) < 1.5) & (q.pieza in ('body', 'tail'))) * .88)
        return mez(r, c['pecho'], ((q.cara == 'frente') & (np.abs(q.x) < 1.4) & (q.Y > 16.5) & (q.pieza == 'body')) * .8)

    def rostro(q):
        r = mez(c['piel'], c['lomo'], (_h(q.i, q.j // 3, 0 * q.i, 6) > .6) * .6); x = np.abs(q.x)
        return mez(r, c['frente'], (((q.y < -1.6) & (x > .6) & (q.cara == 'frente')) | ((q.cara in ('lado_a', 'lado_b')) & (q.y < -.4) & (q.y > -2.2))) * .85)
    pc, R, N = capa(pelaje, .2, dientes=.9), capa(rostro, .1), capa(lambda q: mez(c['piel'], c['pata'], suave(q.Y, 18.5, 20.5)), .12)
    cuerpo = P('body', (0, 16, 0), cajas=[BC(0, -3.75, -7.5, 8, 7.5, 7.75, pc), BC(0, -4.25, 0, 8.5, 8, 7.5, pc)], hijos=[
        P('tail', (0, -2, 7.25), (26, 0, 0), cajas=[BC(0, -1.5, -.25, 3.25, 3, 4.5, pc)], hijos=[P('tail_tip', (0, 0, 4), (8, 0, 0), cajas=[BC(0, -1.75, -.25, 3.75, 3.5, 5, capa(lambda q: mez(c['piel'], c['pata'], suave(q.z, 1, 3)), .24, dientes=1))])])])
    ore = oreja(c['pata'], c['frente'], c['frente'])
    cabeza = P('head', (0, 14.5, -7), cajas=[BC(0, -3, -4.75, 6.75, 5.75, 5.5, con_ojos(R, 'chico', t['ojo'], t['linea'], 2, 3)), BC(0, -.25, -7.25, 3.5, 2.75, 3, hocico(c['pata'], c['nariz'], c['linea'], 1.1, .9))],
               hijos=orejas(2.7, -2.5, -1.4, lambda l: [BC(0, -1.4, -.5, 1.9, 1.7, 1, ore)], 26) + [P('jaw', (0, 2.1, -3.75), cajas=[BC(0, .3, -2.9, 2.9, 1, 3.5, boca(c['pata']))])])
    del_ = lambda n, x: P(n, (x, 18, -4.5), cajas=[BC(0, -2, -1.75, 3.25, 4.25, 3.75, N), BC(0, 2, -1.25, 2.75, 2.75, 2.75, N), pie(6, 3.75, 4.5, -2.75, 1.5, c['pata'], c['pata'] * .5, 3, c['garra'])])
    tras = lambda n, x: P(n, (x, 18, 5), cajas=[BC(0, -2.5, -2.25, 3.5, 5, 4.75, N), BC(0, 2, -1, 2.75, 2.75, 2.75, N), pie(6, 3.75, 4.5, -2.25, 1.5, c['pata'], c['pata'] * .5, 3, c['garra'])])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 2.7, 2.8))
