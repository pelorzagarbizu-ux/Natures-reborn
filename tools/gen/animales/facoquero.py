"""Facóquero: cara de pala con verrugas, colmillos en media luna, melena desgreñada y la cola siempre tiesa."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='86766a', lomo='6e5e54', claro='a29284', crin='5a3420', crin_cl='8a5630', pata='5e5048', jeta='74645a', nariz='6a4c48', verruga='9c8a7c', ojo='2e1a10', linea='16100c', diente='f2e8d0', barba='e4dccc')
TIPOS = [{}, dict(piel='9a6a4c', lomo='7e5238', claro='b8886a', crin='4a2818', jeta='845a42', verruga='b08262', pata='6a4430'), dict(piel='54483f', lomo='40362f', claro='6c5e52', crin='2a1a12', crin_cl='5a3a22', jeta='463a34', verruga='6e6056', pata='342c26'),
         dict(piel='c8b8a4', lomo='b2a08a', claro='dccfbe', crin='c08a4a', crin_cl='e0b070', jeta='bca894', verruga='d8c8b4', nariz='c08a80', pata='a89682')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def cuero(q):
        V, L, S = desplegar(q); r = mez(c['lomo'], c['piel'], suave(V, 8, 12)); r = mez(r, c['claro'], (_h(q.i, q.j // 4, 0 * q.i, 6) > .86) * .5)
        return mez(r, c['lomo'], ((q.j + (_h(q.i // 4, 0 * q.i, 0 * q.i, 3) * 3).astype(int)) % 6 == 0) * .4)
    pierna = lambda q: mez(c['piel'], c['pata'], suave(q.Y, 15, 19)); crin = lambda q: mez(c['crin'], c['crin_cl'], (_h(q.i, q.j // 4, 0 * q.i, 8) > .6) * .8)

    def melena(q):
        rgb, _ = C_(q); l = q.h * (.55 + .45 * _h(q.i, 0 * q.i, 0 * q.i, 31)); al = (q.j >= q.h - l) if q.cara in ('lado_a', 'lado_b', 'frente', 'detras') else np.zeros(q.X.shape); return rgb, al * 1.0

    def rostro(q):
        r = mez(c['lomo'], c['piel'], suave(q.y, -4, -1.5)); return mez(r, c['barba'], ((q.cara in ('lado_a', 'lado_b')) & (q.y > 1.8) & (_h(q.i, 0 * q.i, 0 * q.i, 4) > .3)) * .8)

    def jeta(q):
        if q.cara == 'frente':
            return mez(c['nariz'], c['linea'], ((np.abs(np.abs(q.x) - 1) < .5) & (np.abs(q.b) < .5)) * .9)
        return mez(c['jeta'], c['claro'], ((q.cara == 'arriba') & (np.abs(q.x) < .8)) * .4)
    pc, pp, R, J, C_ = capa(cuero, .06, tipo='cuero'), capa(pierna, .05), capa(rostro, .06, tipo='cuero'), capa(jeta, .05, tipo='cuero'), capa(crin, .14); D = capa(lambda q: mez(c['diente'], c['diente'] * .75, (q.j % 4 == 3) * .4), .03, tipo='liso'); W = capa(c['verruga'], .05, tipo='cuero')

    def colmillo(n, s):
        return P(n, (s * 2.6, 1.6, -8), (-10, 0, s * 66), cajas=[BC(0, -3.25, -.6, 1.25, 3.5, 1.25, D)], hijos=[P(n + '_mid', (0, -2.9, 0), (0, 0, -s * 48), cajas=[BC(0, -2.6, -.5, 1, 2.9, 1, D)], hijos=[P(n + '_tip', (0, -2.3, 0), (0, 0, -s * 40), cajas=[BC(0, -2, -.35, .7, 2.25, .7, D)])])])
    cuerpo = P('body', (0, 12, 1), cajas=[BC(0, -5, -8, 8.75, 9.5, 8.5, pc), BC(0, -4.25, 0, 8, 8.5, 7.5, pc)], hijos=[
        P('mane', (0, -4.75, -4), cajas=[BC(0, -3.25, -4.5, .5, 3.5, 7.5, melena), BC(-.75, -2.5, -4.25, .5, 2.75, 6.5, melena), BC(.75, -2.5, -4.25, .5, 2.75, 6.5, melena), BC(0, -2, 2.5, .5, 2.25, 6.5, melena)]),
        P('tail', (0, -3, 7.25), (10, 0, 0), cajas=[BC(0, 0, -.35, .75, 5.5, .75, pp)], hijos=[P('tail_tip', (0, 5.25, 0), cajas=[BC(0, -.25, -.75, 1.5, 2.5, 1.5, C_)])])])
    ore = oreja(c['piel'], mez(c['nariz'], c['piel'], .4), c['crin'])
    cabeza = P('head', (0, 10.5, -7), (22, 0, 0), cajas=[BC(0, -4, -5.5, 7, 7.25, 6.5, con_ojos(R, 'chico', t['ojo'], t['linea'], 2, 1)), BC(0, -1.5, -11, 5, 4.5, 6, J), BC(0, -1.75, -11.75, 5.75, 3.5, 1.25, J),
                                                      BC(-3.9, -1, -4.5, 1.25, 2, 2, W), BC(3.9, -1, -4.5, 1.25, 2, 2, W), BC(-2.9, -1.4, -8.5, 1, 1.25, 1.5, W), BC(2.9, -1.4, -8.5, 1, 1.25, 1.5, W)],
               hijos=orejas(2.6, -3.6, -1, lambda l: [BC(0, -3, -.5, 2, 3.25, 1, ore)], 28) + [P('jaw', (0, 3, -5), cajas=[BC(0, -.25, -5, 3.75, 1.25, 5.5, boca(c['jeta']))]), colmillo('right_tusk', -1), colmillo('left_tusk', 1), P('fringe', (0, -4, -2), (-24, 0, 0), cajas=[BC(0, -2.5, 0, 2.5, 2.75, .5, melena)])])
    cas = capa(lambda q: mez(c['linea'], hx('5a4c42'), (q.j == 0) * .6), .04)
    del_ = lambda n, x: P(n, (x, 16, -4.5), cajas=[BC(0, -3, -1.75, 3, 5.75, 3.75, pc), BC(0, 2.5, -1, 1.9, 4.25, 2, pp), BC(0, 6.5, -1.5, 2.25, 1.5, 2.6, cas)])
    tras = lambda n, x: P(n, (x, 16, 5.5), cajas=[BC(0, -3.5, -2, 3.1, 6.25, 4.5, pc), BC(0, 2.5, -.6, 1.9, 4.25, 2, pp), BC(0, 6.5, -1.1, 2.25, 1.5, 2.6, cas)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 2.6, 2.4))
