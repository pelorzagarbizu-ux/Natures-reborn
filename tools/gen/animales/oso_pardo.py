"""Oso pardo: joroba sobre los hombros, cabezón con morro claro y zarpas con garras largas."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='6e4a2e', lomo='54361f', claro='8a6242', pata='412a1a', morro='b08c64', nariz='1c1412', ojo='6a4420', linea='24160e', garra='d8c8a8')
TIPOS = [{}, dict(piel='6e5a46', lomo='9c8a72', claro='8c765e', pata='3a2a1e', morro='a8906e'),
         dict(piel='bc9460', lomo='a67e4c', claro='d2ae7c', pata='8a6840', morro='e4cca4')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V + 2 * ruido(q.X * .5, 0, q.Z * .5, 3), 3.5, 7))
        r = mez(r, c['claro'], ((_h(q.i, (q.j + 2 * (q.i % 3)) // 4, S * 0, 6) > .84) & (V < 9)) * .5)     # puntas claras en el lomo
        return mez(r, c['pata'], suave(V, 13, 16) * .6)
    pierna = lambda q: mez(c['piel'], c['pata'], suave(q.Y, 13.5, 18))
    rostro = lambda q: mez(mez(mez(c['piel'], c['claro'], suave(q.y, -4, -1) * .8), c['lomo'], ((q.cara == 'frente') & (np.abs(q.x) < 1) & (q.y < -.5)) * .45), c['piel'], (q.cara == 'detras') * 1.0)
    pc, pp, R = capa(pelaje, .16, dientes=1.3), capa(pierna, .14, dientes=1.0), capa(rostro, .08)
    cuerpo = P('body', (0, 9.5, 0), (3, 0, 0), cajas=[BC(0, -5.5, -9, 12, 11.5, 10, pc), BC(0, -5, 1, 11.5, 11.5, 7.5, pc), BC(0, -7, -8, 8, 2, 7, pc)], hijos=[
        P('tail', (0, -4, 8), (-25, 0, 0), cajas=[BC(0, -1, 0, 2, 2, 1.5, pc)])])
    ore = oreja(c['lomo'] if SEMILLA[0] != 13 else c['piel'], c['pata'], c['piel'])
    cabeza = P('head', (0, 7.5, -8.5), cajas=[
        BC(0, -4, -6, 9, 8, 7, con_ojos(R, 'chico', t['ojo'], t['linea'], 2, 5)),
        BC(0, 0, -9.5, 4.5, 3.5, 4, hocico(lambda q: mez(c['morro'], c['claro'], (q.cara == 'arriba') * .5 + (q.c > .3) * .2), c['nariz'], c['linea'], 1.25, 1.25)),
    ], hijos=[P('jaw', (0, 3.5, -5), cajas=[BC(0, -.25, -3.5, 3.5, 1.25, 4, boca(c['morro'] * .92))])] + orejas(3.4, -3.8, -2.5, lambda l: [BC(0, -2, -.5, 3, 2.5, 1.5, ore)], 14))
    del_ = lambda n, x: P(n, (x, 14, -5), cajas=[BC(0, -3, -2.75, 5.5, 6, 5.5, pc), BC(0, 3, -2.25, 4.5, 5.5, 4.5, pp), pie(10, 5, 6, -3.25, 2, c['pata'], c['lomo'] * .6, 4, c['garra'])])
    tras = lambda n, x: P(n, (x, 14, 5), cajas=[BC(0, -3, -3, 5.5, 7, 6, pc), BC(0, 4, -2, 4.5, 4.5, 4.5, pp), pie(10, 5, 6, -3, 2, c['pata'], c['lomo'] * .6, 4, c['garra'])])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 3.5, 3.4))
