"""Manati: una patata feliz con bigotes y cola de raqueta."""
from animales.marino import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='969088', cl='b4aea2', os='726c66', panza='bcb6aa', morro='a89e94', cerda='4a443e', una='e4dcca', ojo='1e1814', linea='3a342e', alga='6a8a54', nariz='4e4842')
TIPOS = [{}, dict(piel='86725e', cl='a89078', os='62523f', panza='ecdcc8', morro='947e68', una='d8ccb4', alga='86725e'), dict(piel='78886a', cl='94a684', os='566448', panza='a4b094', morro='86967a', alga='4e8246'),
         dict(piel='eadcd0', cl='faf0e6', os='ccbcae', panza='fff8f0', morro='f0d8cc', cerda='a89a8e', ojo='b03c44', linea='c0a49c', alga='eadcd0', nariz='c89c94')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def piel(q):
        V, L, S = desplegar(q); r = mez(c['piel'], c['cl'], suave(ruido(q.X * .25, q.Y * .25, q.Z * .25, 5), .5, .75) * .7); r = mez(r, c['alga'], suave(ruido(q.X * .35, q.Y * .3, q.Z * .35, 9), .56, .66) * suave(V, 14, 10) * .75)
        g = (L + .8 * np.sin(V * .7) + 60) % 4.0; r = mez(r, c['os'], ((g < .5) & (_h(np.floor((L + 60) / 4), np.floor(V / 3), S, 4) > .4)) * .55); return mez(r, c['panza'], suave(V, 18, 21) * .9)

    def hocico_(q):
        r = mez(c['morro'], c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 2) > .6) * .5); r = mez(r, c['cerda'], ((q.cara in ('frente', 'lado_a', 'lado_b')) & (q.b > -.1) & (q.i % 3 == 1) & (q.j % 3 == 1)) * .9)
        r = mez(r, c['nariz'], ((q.cara == 'frente') & (np.abs(np.abs(q.x) - 1.1) < .55) & (q.j == 1)) * 1.0); return mez(r, c['os'], ((q.cara == 'frente') & (np.abs(q.x) < .3) & (q.b > .2)) * .7)
    aleta = lambda q: mez(mez(c['piel'], c['os'], suave(np.abs(q.a), .4, 1) * .4), c['una'], (('fin' in q.pieza) & ('tail' not in q.pieza) & (np.abs(q.a) > .8) & (q.i % 3 == 1) & (q.cara != 'abajo')) * .0)
    M, F, H = capa(piel, .06, tipo='cuero'), capa(aleta, .05, tipo='cuero'), capa(hocico_, .05, tipo='cuero'); U = capa(c['una'], .03, tipo='liso')
    cabeza = P('head', (0, .5, -6.5), cajas=[BC(0, -4, -4.25, 8.75, 8, 5.25, ojos_l(M, t['ojo'], t['linea'], 3, 6)), BC(0, -1.75, -7.25, 7, 4.75, 3.75, H), BC(-1.9, 1.5, -7.75, 3.1, 2.5, 3, H), BC(1.9, 1.5, -7.75, 3.1, 2.5, 3, H)], hijos=[P('jaw', (0, 2.9, -2.5), cajas=[BC(0, 0, -3.75, 5, 1.5, 4, boca(c['panza']))])])
    fin = aletas(5.75, 3, -4.5, 5.5, 3.75, 1.75, F, 42, 10, punta=(2.25, 3.25))
    for p in fin:
        s = -1 if p.nombre[0] == 'r' else 1; h = p.hijos[0]; h.cajas += [B((s * 2.1 - .5, -.95, .3 + k * 1.05), (1, .6, .75), U) for k in range(3)]
    raqueta = P('tail_fin', (0, 0, 4), cajas=[BC(0, -.9, -.5, 8.5, 1.8, 2.5, F), BC(0, -.8, 1.75, 10.5, 1.6, 4.5, F), BC(0, -.7, 6, 7.5, 1.4, 1.75, F)])
    rabo = P('tail', (0, .25, 8), cajas=[BC(0, -3.75, -1, 9, 7.5, 5.5, M)], hijos=[P('tail_mid', (0, .25, 4), cajas=[BC(0, -2, -.5, 6.5, 4, 4.75, M)], hijos=[raqueta])])
    return P('root', hijos=[P('body', (0, 16.75, 0), cajas=[BC(0, -6, -7, 13, 12.25, 8.75, M), BC(0, -5.5, 1.5, 12, 11.5, 7, M)], hijos=[cabeza, rabo] + fin)])
