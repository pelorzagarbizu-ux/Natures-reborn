"""Tiburón ballena: el pez más grande del mundo, con el cielo estrellado en la espalda."""
from animales.marino import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(lomo='3e5a72', cl='54748c', os='2a4054', punto='eef6f4', raya='7a9cb0', panza='f4f4ee', panza_os='d4dcdc', labio='e4e8e2', boca='4a2a34', branq='22323f', ojo='141414', linea='0e161c')
TIPOS = [{}, dict(lomo='4e5648', cl='6a7462', os='363c30', punto='f4f0dc', raya='98a288', panza='f6f2e2', panza_os='dcd6c0', branq='2c3228'), dict(lomo='28304e', cl='3c476c', os='1a2038', punto='c8e8fa', raya='6a7cae', panza='e4eaf4', panza_os='c0c8da', branq='141a2e'), dict(lomo='c8d4dc', cl='e0e8ee', os='a8b6c0', punto='ffffff', raya='f0f6fa', panza='ffffff', panza_os='e8eef0', labio='ffffff', boca='b88a94', branq='98a6b0', ojo='7a3a44', linea='8a969e')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def cielo(q):         # cuadricula de lunares y barras palidas, como un tablero de estrellas
        V, L, S = desplegar(q); r = mez(c['lomo'], c['cl'], suave(ruido(q.X * .2, q.Y * .2, q.Z * .2, 5), .5, .75) * .6); u = q.X if q.cara in ('arriba', 'abajo', 'frente', 'detras') else q.Y; w = q.Z if q.cara not in ('frente', 'detras') else q.Y
        r = mez(r, c['raya'], ((np.floor(w * 2) % 7 == 0)) * .5); d = (np.floor(w * 2) % 7 >= 3) & (np.floor(w * 2) % 7 <= 4) & (np.floor(u * 2 + (np.floor(w * 2) // 7) * 2) % 5 < 2); r = mez(r, c['punto'], (d & (_h(np.floor(w * 2).astype(int) // 7, np.floor(u * 2).astype(int) // 5, 0 * q.i, 4) > .12)) * .95)
        p = suave(V + .5 * np.sin(L * .5), 19.4, 20); r = mez(r, mez(c['panza'], c['panza_os'], (_h(q.i // 3, q.j // 2, 0 * q.i, 8) > .85) * .5), p); return mez(r, c['branq'], ((q.pieza == 'body') & (q.cara in ('lado_a', 'lado_b')) & (q.Z < -5) & (q.Z > -10) & (np.floor(q.Z * 2) % 2 == 0) & (np.abs(q.Y - 17) < 2)) * .9)
    morro = lambda q: mez(cielo(q), c['labio'], ((q.cara != 'arriba') & (q.j >= q.h - 2)) * 1.0)

    def quij(q):
        if q.cara == 'arriba':
            return mez(c['boca'], c['labio'], ((q.j < 2) | (q.i < 2) | (q.i > q.w - 3)) * 1.0)
        return mez(c['panza'], c['labio'], (q.j < 2) * 1.0)
    aleta = lambda q: mez(cielo(q), c['os'], ((q.pieza in ('dorsal', 'lobe_up', 'lobe_down')) & (q.b < -.7)) * .4)
    M, F, H, J = capa(cielo, .03, tipo='liso'), capa(aleta, .03, tipo='liso'), capa(morro, .03, tipo='liso'), capa(quij, .02, tipo='liso'); garganta = capa(c['boca'], .02, tipo='liso')
    cabeza = P('head', (0, -.5, -9.5), cajas=[BC(0, -4.25, -5, 14, 7, 6, M), BC(0, -3.5, -10, 13, 4.5, 5.5, ojos_l(H, t['ojo'], t['linea'], 2, 9)), BC(0, .75, -8.5, 11, .5, 5, garganta)], hijos=[P('jaw', (0, 1.25, -3.5), cajas=[BC(0, -.1, -6, 12.5, 2.25, 6.75, J)])])
    dorsal = P('dorsal', (0, -5.25, 2), (-26, 0, 0), cajas=[BC(0, -4.5, -1.5, 1.25, 5.5, 5, F), BC(0, -6.75, .5, 1, 2.75, 3, F)])
    crestas = [BC(s * x, y, z, .75, .75, d, F) for s in (-1, 1) for x, y, z, d in ((3.5, -5.9, -9, 16), (7.1, -2.5, -8, 15))]
    caudal = P('tail_fin', (0, 0, 6.5), cajas=[], hijos=[P('lobe_up', (0, -.5, 0), (-34, 0, 0), cajas=[BC(0, -10.5, -1, 1.1, 11, 3.5, F)]), P('lobe_down', (0, .5, 0), (40, 0, 0), cajas=[BC(0, -.5, -1, 1.1, 6.75, 3, F)])])
    rabo = P('tail', (0, -.4, 10), cajas=[BC(0, -3.5, -1.5, 7.5, 6.5, 9, M), BC(0, -5, 3, 1, 2, 2.75, F)], hijos=[P('tail_mid', (0, -.25, 6.75), cajas=[BC(0, -2, -.75, 4.25, 4, 7.75, M)], hijos=[caudal])])
    return P('root', hijos=[P('body', (0, 16.5, 0), cajas=[BC(0, -4.9, -10, 14.5, 9.5, 8, M), BC(0, -5.4, -2.25, 14, 10.25, 6.5, M), BC(0, -4.6, 4, 11, 9, 6.5, M)] + crestas, hijos=[cabeza, dorsal, rabo] + aletas(6.75, 2.25, -6, 8, 5, 1.4, F, 22, 24, punta=(3.5, 3.5)))])
