"""Rata de monte: hociquito inquieto, orejas redondas finas y rabo largo."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='8a7864', lomo='6a5846', claro='a8967e', vientre='e4dac8', nariz='c88a8a', rosa='d8a8a0', ojo='2a1810', linea='120a08', rabo='6a5a4c', rabo_cl='c8b0a0')
TIPOS = [{}, dict(piel='6e665e', lomo='504a44', claro='8c847a', vientre='c4bcb0', rabo='4a443e'), dict(piel='aa8862', lomo='866646', claro='c8a680', vientre='ecdcc0', rabo='8a6a4a'), dict(piel='eae4da', lomo='d4ccc0', claro='faf6f0', vientre='ffffff', ojo='b02830', linea='9a5a58', rabo='d8b4ac', rabo_cl='f0d4cc')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V, 17.5, 20)); r = mez(r, c['claro'], (_h(q.i, (q.j + 2 * (q.i % 3)) // 3, S * 0, 6) > .74) * .6)
        return mez(r, c['vientre'], ((V > 21) & (q.pieza == 'body')) * .95)
    rostro = lambda q: mez(mez(c['lomo'], c['piel'], suave(q.y, -2, -.8)), c['vientre'], ((q.y > .5) & (q.cara != 'arriba')) * .9)
    rabo = lambda q: mez(mez(c['rabo'], c['rabo_cl'], (q.cara == 'abajo') * .8), c['rabo'] * .8, ((q.z * 2).astype(int) % 2 == 0) * .3)
    pc, R, T, N = capa(pelaje, .11, dientes=.4), capa(rostro, .05), capa(rabo, .03, tipo='liso'), capa(c['rosa'], .04)
    cuerpo = P('body', (0, 20, 0), (3, 0, 0), cajas=[BC(0, -1.75, -3.75, 3.25, 3.5, 4, pc), BC(0, -2.25, 0, 3.9, 4.25, 3.75, pc)], hijos=[
        P('tail', (0, 0, 3.5), (-10, 0, 0), cajas=[BC(0, -.5, -.25, 1, 1, 3.75, T)], hijos=[P('tail_mid', (0, 0, 3.25), (12, 0, 0), cajas=[BC(0, -.4, -.25, .8, .8, 3.75, T)], hijos=[P('tail_tip', (0, 0, 3.25), (14, 0, 0), cajas=[BC(0, -.3, -.25, .6, .6, 3.75, T)])])])])
    ore = oreja(c['piel'], c['rosa'], c['piel'], .55, -.45)
    cabeza = P('head', (0, 18.75, -3.5), cajas=[BC(0, -2, -2.75, 4, 3.4, 3.25, con_ojos(R, 'chico', t['ojo'], t['linea'], 1, 1)), BC(0, -.4, -4.25, 1.9, 1.75, 1.75, hocico(lambda q: c['vientre'] if q.cara != 'arriba' else c['piel'], c['nariz'], c['linea'], .5, .5))],
               hijos=orejas(1.7, -1.6, -.5, lambda l: [BC(0, -1.6, -.4, 1.75, 1.75, .7, ore)], 26))
    H = lambda y, z, w=1.4: pie(y, w, 2, z, .8, c['rosa'], c['rosa'] * .6, 3)
    del_ = lambda n, x: P(n, (x, 21.25, -2.4), cajas=[BC(0, -1, -.7, 1.3, 2, 1.5, pc), BC(0, .8, -.5, 1, 1.25, 1.1, N), H(2.75, -1.2)])
    tras = lambda n, x: P(n, (x, 21, 2.1), cajas=[BC(0, -1.4, -1.2, 1.75, 2.75, 2.4, pc), BC(0, 1.1, -.5, 1.1, 1.25, 1.2, N), H(3, -1.3, 1.5)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 1.1, 1.35))
