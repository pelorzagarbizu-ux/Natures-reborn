"""Gavial: un cocodrilo que se ha tragado unas pinzas de cocina."""
from animales.reptil import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='7a7a56', os='525236', cl='9c9c74', vientre='e0dcb8', vientre_l='bcb68c', diente='fbf6e4', ojo='c8d07a', linea='1e1e12', boca='e0a498', banda='4e4e34', bola='5a5640', garra='3a3a28')
TIPOS = [{}, dict(piel='5a5e58', os='3a3e3a', cl='7a7e78', vientre='ccd0c4', vientre_l='a4a89c', banda='34383a', bola='3e403c', ojo='d8c060'), dict(piel='8e6e48', os='624a2e', cl='b08e64', vientre='ecd8ac', vientre_l='c8b080', banda='5a4228', bola='6a4e30'), dict(piel='ece4cc', os='c8bc98', cl='fbf6e6', vientre='fffbf0', vientre_l='e8dcc0', banda='d8c8a0', bola='dcc0a8', ojo='d85a6a', linea='8a7858', garra='c0b090')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def piel(q):
        V, L, S = desplegar(q); r = mez(c['piel'], c['cl'], suave(ruido(q.X * .3, q.Y * .3, q.Z * .3, 5), .42, .7) * .7); r = mez(r, c['banda'], ((np.abs((L + 50) % 4 - 2) < .5 + .3 * np.sin(V * 2)) & (V < 21) & (ruido(L * .9, V * .9, S * 3, 2) > .38)) * .7)
        if q.cara == 'arriba':
            r = mez(r, c['os'], (((q.x + 40) % 2 < .5) | ((q.z + 40) % 2 < .5)) * .5)
        r = esc(q, r, c['os'], c['cl'], 3, .28); return mez(r, mez(c['vientre'], c['vientre_l'], ((q.j % 3 == 2) | (q.i % 4 == 3)) * .5), suave(V, 21.3, 21.9) * (q.pieza not in ('foot', 'shin')))

    def morro(q):        # dientes como una cremallera a lo largo de todo el morro
        r = mez(piel(q), c['piel'], (q.cara != 'abajo') * .5); lado = q.cara in ('lado_a', 'lado_b', 'frente'); r = np.where((lado & (q.j == q.h - 1))[..., None], mez(c['os'], c['diente'], (q.i % 2 == 0) * 1.0), r); return r

    def quij(q):
        if q.cara == 'arriba':
            return mez(c['boca'], c['diente'], ((np.abs(np.abs(q.a) - .85) < .2) & (q.j % 2 == 0)) * 1.0)
        r = mez(c['vientre'], c['vientre_l'], (q.i % 3 == 0) * .4); return mez(r, c['diente'], ((q.j == 0) & (q.i % 2 == 1) & (q.cara != 'abajo')) * 1.0)
    M, H, J = capa(piel, .04, tipo='cuero'), capa(morro, .03, tipo='cuero'), capa(quij, .03, tipo='liso'); U = capa(lambda q: mez(c['os'], c['piel'], suave(q.b, -.2, 1) * .8), .05, tipo='cuero')
    cr = lambda x, y, z0, n, h=.75, paso=2.2: [BC(x, y - h, z0 + i * paso, .75, h + .4, 1.4, U) for i in range(n)]
    cuerpo = P('body', (0, 20, 0), cajas=[BC(0, -1.75, -6.75, 6, 4.25, 4.75, M), BC(0, -2.1, -2.4, 6.9, 4.75, 6, M), BC(0, -1.75, 3, 6, 4.25, 4.5, M)] + cr(-1.9, -1.9, -5.5, 6) + cr(1.9, -1.9, -5.5, 6), hijos=[P('tail', (0, 0, 7), (-3, 0, 0), cajas=[BC(0, -1.5, -.5, 4.1, 3.4, 6.25, M)] + cr(-1.2, -1.4, .2, 3) + cr(1.2, -1.4, .2, 3), hijos=[P('tail_mid', (0, .2, 5.5), cajas=[BC(0, -1.25, -.25, 2.75, 2.75, 6.5, M)] + cr(0, -1.1, .3, 3, 1.3), hijos=[P('tail_tip', (0, .1, 6), cajas=[BC(0, -1.1, -.25, 1.5, 2.4, 6.5, M)] + cr(0, -1, .3, 3, 1.6))])])])
    ojo = ojo_s(t['ojo'], t['linea'], piel, c['os']); bola = capa(lambda q: mez(c['bola'], c['os'], (_h(q.i, q.j, 0 * q.i, 4) > .7) * .5), .05, tipo='cuero')
    cabeza = P('head', (0, 19.75, -6.5), cajas=[BC(0, -1.4, -4, 5, 2.9, 4.5, M), BC(0, -.75, -5.75, 3.25, 2, 2.25, H), BC(0, -.4, -14.5, 1.75, 1.6, 9.25, H), BC(0, -.5, -15.75, 2.4, 1.75, 1.75, H), BC(0, -1.6, -15.5, 1.75, 1.4, 1.6, bola), BC(-1.6, -2.6, -3.6, 1.75, 1.75, 2, ojo), BC(1.6, -2.6, -3.6, 1.75, 1.75, 2, ojo)], hijos=[P('jaw', (0, 1.25, -.75), cajas=[BC(0, -.1, -5, 3, 1.25, 5.25, J), BC(0, 0, -14.5, 1.6, .9, 9.75, J)])])
    D, T = pata(piel, c['os'], c['garra'], 1.75, 1.4, 3.1, 2.75), pata(piel, c['os'], c['garra'], 2.1, 1.4, 3.8, 3.25)
    return P('root', hijos=[cuerpo, cabeza] + patas((D, 2.6, 20.5, -4.25), (T, 2.6, 20.5, 4.75)))
