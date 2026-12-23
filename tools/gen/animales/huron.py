"""Hurón: una manguera de pelo con antifaz de ladrón y patitas cortas."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='8a7254', lomo='3e3024', claro='c8b494', vientre='d8c8a4', cara='e8dcc0', antifaz='2a1e16', nariz='7a4a44', ojo='4a2814', linea='120a06', pata='2a2018', cola='32261c', oreja='e0c8b0', garra='c8b898')
TIPOS = [{}, dict(piel='f4eee0', lomo='e4dac4', claro='fdf9f0', vientre='ffffff', cara='faf4e8', antifaz='f0e4d0', nariz='e89aa0', ojo='b8202c', linea='7a2028', pata='f0e8d8', cola='ece2ce', oreja='f2b8b4'),
         dict(piel='c89a62', lomo='9a6c3a', claro='e0be8c', vientre='ecd8b0', cara='f0e0c0', antifaz='6a4224', nariz='8a5448', pata='6a4424', cola='7a5028'),
         dict(piel='a4a4ac', lomo='62626c', claro='ccccd4', vientre='e4e4e8', cara='ececf0', antifaz='3a3a42', nariz='6a5a60', pata='44444c', cola='4a4a54', oreja='d8c0c4')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V + ruido(L * .5, S * 4, 0 * V, 3), 17.5, 20)); r = mez(r, c['claro'], (_h(q.i, (q.j + 2 * (q.i % 3)) // 3, S * 0, 6) > .72) * .55)
        return mez(r, c['vientre'], ((V > 21) & (q.pieza == 'body')) * .8)

    def rostro(q):
        x = np.abs(q.x); r = mez(c['cara'], c['lomo'], ((q.y < -1.4) & (q.cara == 'arriba')) * .55 + 0 * q.y)
        if q.cara == 'frente':
            return mez(r, c['antifaz'], ((q.y > -1.3) & (q.y < .4)) * 1.0)
        return mez(r, c['antifaz'], ((q.cara in ('lado_a', 'lado_b')) & (q.y > -1.3) & (q.y < .4) & (q.z < -1.2)) * 1.0)
    cola = lambda q: mez(c['cola'], c['piel'], (q.pieza == 'tail') * suave(q.z, 2.5, 0) * .7)
    pc, R, T, N = capa(pelaje, .1, dientes=.4), capa(rostro, .05), capa(cola, .13, dientes=.5), capa(c['pata'], .06)
    cuerpo = P('body', (0, 19.75, 0), cajas=[BC(0, -1.9, -6, 3.75, 3.9, 4.5, pc), BC(0, -2.1, -1.75, 4, 4.1, 4, pc), BC(0, -2.35, 2, 4.4, 4.4, 4, pc)], hijos=[
        P('tail', (0, -1, 5.75), (-10, 0, 0), cajas=[BC(0, -.9, -.25, 1.9, 1.9, 3.75, T)], hijos=[P('tail_tip', (0, 0, 3.25), (12, 0, 0), cajas=[BC(0, -1, -.25, 2.1, 2.1, 4, T)])])])
    ore = oreja(c['cara'], c['oreja'], c['cara'], .4, -.2)
    cabeza = P('head', (0, 18.75, -5.75), cajas=[BC(0, -2.1, -3.25, 4.1, 3.6, 3.75, con_ojos(R, 'chico', t['ojo'], t['linea'], 1, 1)), BC(0, -.2, -4.75, 2, 1.6, 1.75, hocico(c['cara'], c['nariz'], c['linea'], .5, .5))],
               hijos=orejas(1.7, -1.6, -1, lambda l: [BC(0, -1.1, -.5, 1.4, 1.4, .9, ore)], 24))
    del_ = lambda n, x: P(n, (x, 21, -4), cajas=[BC(0, -1.25, -.9, 1.7, 2.5, 1.9, N), BC(0, 1, -.7, 1.4, 1.25, 1.4, N), pie(3, 1.7, 2.1, -1.35, .9, c['pata'], c['pata'] * .6, 3, c['garra'])])
    tras = lambda n, x: P(n, (x, 21, 4), cajas=[BC(0, -1.6, -1.4, 2, 3, 2.8, pc), BC(0, 1, -.6, 1.4, 1.25, 1.4, N), pie(3, 1.7, 2.4, -1.3, .9, c['pata'], c['pata'] * .6, 3, c['garra'])])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 1.3, 1.45))
