"""Pangolín: alcachofa con patas; escamas en tejado, cara rosada y cola acorazada."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(esc='8a7048', esc_os='4a3a26', esc_cl='b09a68', piel='c8b0a0', piel_os='a48876', nariz='3a2a24', garra='3a302a', ojo='3a2010', linea='140c0a')
TIPOS = [{}, dict(esc='9a6440', esc_os='56341e', esc_cl='c08c5e', piel='d4b4a0', piel_os='b08a74'), dict(esc='74746c', esc_os='3e3e3a', esc_cl='9a9a90', piel='b8a8a0', piel_os='8e7e78', garra='2a2624'),
         dict(esc='e4d2ba', esc_os='b49e82', esc_cl='faf0e0', piel='f0c8c0', piel_os='d4a09a', nariz='c07878', garra='c8b8a8', ojo='9a1c24', linea='7a4a44')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def escamas(q, ej=None):
        V, L, S = desplegar(q)
        if q.pieza in ('tail', 'tail_mid', 'tail_tip'):
            u, v = (q.x if q.cara in ('arriba', 'abajo') else q.y), q.z
        elif q.pieza == 'head':
            u, v = (q.x if q.cara in ('arriba',) else q.y), q.z
        else:
            u, v = V, L
        fila = np.floor((v + 60) / 1.5); a = (u + 60 + (fila % 2) * 1.0) % 2.0 - 1.0; b = ((v + 60) / 1.5) % 1.0
        punta = b - (1 - np.abs(a) * .9) * .35
        r = mez(c['esc'], c['esc_cl'], ((b > .3) & (np.abs(a) < .55)) * .75); r = mez(r, c['esc_os'], ((b < .22) | (np.abs(a) > .82)) * .85)
        return mez(r, c['esc_os'], (_h(fila, np.floor((u + 60 + (fila % 2)) / 2), 0 * u, 5) > .7) * .3)

    def tronco(q):
        r = escamas(q)
        V, L, S = desplegar(q)
        return mez(r, c['piel'], ((q.cara == 'abajo') | ((q.cara == 'frente') & (q.b > .1))) * 1.0)

    def rostro(q):
        r = mez(c['piel'], c['piel_os'], (_h(q.i, q.j, 0 * q.i, 5) > .85) * .4)
        return mez(r, escamas(q), ((q.cara == 'arriba') | (q.cara == 'detras') | ((q.y < -.9) & (q.cara != 'abajo'))) * 1.0)
    morro = lambda q: mez(c['piel'], c['piel_os'], (q.cara == 'arriba') * .5)
    pata = lambda q: mez(c['piel'], escamas(q), ((q.Y < 20.5) & (q.cara != 'detras')) * 1.0)
    E_, R, Pt = capa(tronco, .06, tipo='liso'), capa(rostro, .04, tipo='cuero'), capa(pata, .04, tipo='cuero'); T = capa(escamas, .06, tipo='liso')
    cuerpo = P('body', (0, 17.5, 0), cajas=[BC(0, -2.5, -5, 5, 4.75, 4, E_), BC(0, -3.5, -1.5, 6, 6, 4.25, E_), BC(0, -3, 2.25, 5.5, 5.5, 3.75, E_)], hijos=[
        P('tail', (0, -.75, 5.5), (-14, 0, 0), cajas=[BC(0, -1.6, -.25, 4.75, 3.25, 4.5, T)], hijos=[P('tail_mid', (0, 0, 4), (-4, 0, 0), cajas=[BC(0, -1.3, -.25, 4, 2.6, 4.5, T)], hijos=[P('tail_tip', (0, 0, 4), (4, 0, 0), cajas=[BC(0, -1, -.25, 3, 2, 4, T), BC(0, -.7, 3.5, 1.75, 1.4, 1.75, T)])])])])
    ore = capa(c['piel_os'], .04)
    cabeza = P('head', (0, 16.75, -4.75), (10, 0, 0), cajas=[BC(0, -1.75, -3, 3.75, 3.5, 3.75, con_ojos(R, 'chico', t['ojo'], t['linea'], 1, 1)), BC(0, -.4, -5.25, 2.25, 2, 2.75, hocico(morro, c['nariz'], c['linea'], .5, .75, False))],
               hijos=orejas(1.9, -.4, -.4, lambda l: [BC(0, -.6, -.4, .5, 1.25, .9, ore)], 0))
    del_ = lambda n, x: P(n, (x, 19.5, -3.25), cajas=[BC(0, -1.5, -1.1, 2.25, 3.25, 2.4, Pt), BC(0, 1.25, -.9, 1.8, 2, 1.9, Pt), pie(4.5, 2.1, 3, -1.9, 1.4, c['piel_os'], c['garra'], 3, c['garra'])])
    tras = lambda n, x: P(n, (x, 19.25, 3.25), cajas=[BC(0, -1.75, -1.4, 2.5, 3.75, 3, Pt), BC(0, 1.5, -.9, 2, 2, 2, Pt), pie(4.75, 2.2, 2.9, -1.5, 1.25, c['piel_os'], c['garra'], 3, c['garra'])])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 1.9, 2.1))
