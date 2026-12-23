"""Cocodrilo: tronco con dientes; crestas en el lomo, ojos en periscopio y sonrisa torcida."""
from animales.reptil import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='56603a', os='343c22', cl='76804e', vientre='c8c49a', vientre_l='9a966e', diente='f0ead4', ojo='d8b030', linea='14160c', boca='c87a72', banda='56603a', garra='2a2a1c')
TIPOS = [{}, dict(piel='786c4a', os='4a402a', cl='9a8c62', vientre='e4dcb0', vientre_l='b8b088', ojo='d8b848', banda='786c4a'), dict(piel='2a2e26', os='14160f', cl='444a3a', vientre='8a8a74', vientre_l='666650', ojo='d0b440', banda='cfc68a'),
         dict(piel='e8dcc0', os='c0ae8c', cl='f8f0e0', vientre='f8f0e0', vientre_l='e0d0b8', ojo='e06070', diente='fffaf0', boca='e8a0a0', linea='8a5a50', banda='e8dcc0', garra='c8b8a0')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0]); v = SEMILLA[0] // 13

    def piel(q):
        V, L, S = desplegar(q)
        r = mez(c['piel'], c['cl'], suave(ruido(q.X * .3, q.Y * .3, q.Z * .3, 5), .42, .7) * .7); r = mez(r, c['os'], manchas(q, 2.8, .36) * .5)
        if v == 2:
            r = mez(r, c['banda'], ((np.abs((L + 50) % 4.5 - 2) < .4) & (V < 21) & (ruido(L * .9, V * .9, S * 3, 2) > .42)) * .85)
        if q.cara == 'arriba':
            r = mez(r, c['os'], (((q.x + 40) % 2 < .5) | ((q.z + 40) % 2 < .5)) * .5)
        r = esc(q, r, c['os'], c['cl'], 3, .28)
        bajo = suave(V, 21.6, 22.2) * (q.pieza not in ('foot', 'shin')); return mez(r, mez(c['vientre'], c['vientre_l'], ((q.j % 3 == 2) | (q.i % 4 == 3)) * .6), bajo)

    def morro(q):
        r = piel(q); r = mez(r, c['piel'], (q.cara != 'abajo') * .5); x = np.abs(q.x)
        if q.cara == 'frente':
            r = mez(r, c['linea'], ((np.abs(x - .75) < .26) & (q.j == 0)) * .9)
        if q.cara in ('lado_a', 'lado_b', 'frente'):
            r = mez(r, c['os'], (q.j == q.h - 2) * .5); r = np.where(((q.j == q.h - 1))[..., None], mez(c['os'] * .8, c['diente'], (q.i % 3 != 1) * 1.0), r)
        return r

    def quij(q):
        if q.cara == 'arriba':
            return mez(c['boca'], c['diente'], ((np.abs(np.abs(q.a) - .92) < .1) & (q.j % 2 == 0)) * 1.0)
        r = mez(c['vientre'], c['vientre_l'], (q.i % 3 == 0) * .4); return mez(r, c['diente'], ((q.j == 0) & (q.i % 3 == 1) & (q.cara != 'abajo')) * 1.0)
    M, H, J = capa(piel, .04, tipo='cuero'), capa(morro, .03, tipo='cuero'), capa(quij, .03, tipo='liso'); U = capa(lambda q: mez(c['os'], c['piel'], suave(q.b, -.2, 1) * .8), .05, tipo='cuero')
    cr = lambda x, y, z0, n, h=1.0, paso=2.2: [BC(x, y - h, z0 + i * paso, .75, h + .4, 1.4, U) for i in range(n)]
    cuerpo = P('body', (0, 20, 0), cajas=[BC(0, -2, -7, 7.25, 4.75, 5, M), BC(0, -2.5, -2.5, 8.25, 5.5, 6, M), BC(0, -2, 3, 7.25, 4.75, 4.5, M)] + cr(-2.25, -2.3, -5.75, 6) + cr(2.25, -2.3, -5.75, 6) + cr(0, -2.4, -4.7, 5, .8), hijos=[
        P('tail', (0, 0, 7), (-3, 0, 0), cajas=[BC(0, -1.6, -.5, 5, 3.75, 6.25, M)] + cr(-1.5, -1.5, .2, 3) + cr(1.5, -1.5, .2, 3), hijos=[
            P('tail_mid', (0, .2, 5.5), (0, 0, 0), cajas=[BC(0, -1.4, -.25, 3.4, 3, 6.25, M)] + cr(-.75, -1.3, .3, 3, 1.1) + cr(.75, -1.3, .3, 3, 1.1), hijos=[P('tail_tip', (0, .1, 5.75), (0, 0, 0), cajas=[BC(0, -1.2, -.25, 1.75, 2.5, 6, M)] + cr(0, -1.1, .3, 3, 1.4))])])])
    cabeza = P('head', (0, 19.75, -6.75), cajas=[BC(0, -1.5, -4, 5.75, 3, 4.5, M), BC(0, -.75, -8, 4.25, 2.25, 4.25, H), BC(0, -.5, -11, 3.4, 2, 3.5, H), BC(0, -1, -11.1, 2.25, .75, 1.75, capa(lambda q: mez(c['piel'], c['linea'], ((q.cara == 'arriba') & (np.abs(np.abs(q.x) - .6) < .3) & (np.abs(q.c) < .5)) * .9), .03, tipo='cuero')),
        BC(-1.75, -2.75, -3.6, 1.9, 1.9, 2.25, ojo_s(t['ojo'], t['linea'], piel, c['os'])), BC(1.75, -2.75, -3.6, 1.9, 1.9, 2.25, ojo_s(t['ojo'], t['linea'], piel, c['os']))],
        hijos=[P('jaw', (0, 1.5, -.75), cajas=[BC(0, -.1, -6.75, 4, 1.4, 7, J), BC(0, 0, -10, 3.1, 1.1, 3.5, J)])])
    D, T = pata(piel, c['os'], c['garra'], 2.1, 1.6, 3.5, 3), pata(piel, c['os'], c['garra'], 2.4, 1.6, 3.8, 3.25)
    return P('root', hijos=[cuerpo, cabeza] + patas((D, 3, 20.5, -4.25), (T, 3, 20.5, 4.75)))
