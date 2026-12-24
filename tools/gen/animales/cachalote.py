"""Cachalote: una cabeza que ocupa un tercio del animal y una sierra por mandíbula."""
from animales.marino import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(lomo='5a5854', cl='77746e', os='3e3c3a', arruga='4a4844', panza='8e8a84', blanco='d8d4cc', labio='f0ece2', diente='fbf6e6', boca='c89090', aleta='4c4a46', aleta_os='34322f', cicatriz='a8a49c', ojo='1a1412', linea='141210')
TIPOS = [{}, dict(lomo='3e444c', cl='585f68', os='282c32', arruga='30353c', panza='727a82', aleta='343a42', aleta_os='20242a', cicatriz='8e969e'), dict(lomo='6e5a4a', cl='8c7662', os='4c3c30', arruga='5a483a', panza='a48e7a', aleta='5c4a3c', aleta_os='3e3026', cicatriz='c0aa96'), dict(lomo='eceae4', cl='fcfbf8', os='ccc8c0', arruga='d4d0c8', panza='ffffff', blanco='ffffff', aleta='e0dcd4', aleta_os='c4c0b8', cicatriz='c8a8a0', boca='e8b0b0', ojo='8a2a34', linea='9a9088')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def piel(q):          # arrugada como una ciruela pasa, menos la cabeza
        V, L, S = desplegar(q); r = mez(c['lomo'], c['cl'], suave(ruido(q.X * .2, q.Y * .2, q.Z * .2, 5), .5, .75) * .6); on = np.sin(q.Y * 1.6 + 2.2 * np.sin(q.Z * .45) + q.X * .3)
        r = mez(r, c['arruga'], ((on > .72) & (q.pieza != 'head')) * .75); r = mez(r, c['cl'], ((on < -.86) & (q.pieza != 'head')) * .5); r = mez(r, c['panza'], suave(V, 20, 23) * .8); return mez(r, c['blanco'], ((_h(q.i // 3, q.j // 3, 0 * q.i, 7) > .93) & (V > 17)) * .7)

    def frente_(q):       # cicatrices de ventosas y aranazos de calamar
        r = piel(q); an = (np.abs(np.hypot((q.i % 13) - 6 + 2 * np.sin(q.j // 13), (q.j % 13) - 6) - 2.4) < .6) & (_h(q.i // 13, q.j // 13, 0 * q.i, 21) > .72); r = mez(r, c['cicatriz'], (an & (q.cara != 'arriba')) * .6)
        ra = (np.abs((q.j - q.i * .6 + 90) % 23 - 1) < .6) & (_h((q.i + q.j) // 12, 0 * q.i, 0 * q.i, 5) > .6); r = mez(r, c['cicatriz'], ra * .5); return mez(r, c['labio'], ((q.b > .86) & (q.cara != 'arriba')) * .75)

    def quij(q):
        if q.cara == 'arriba':
            return mez(c['boca'], c['diente'], ((np.abs(q.a) > .55) & (q.j % 3 == 0)) * 1.0)
        return mez(mez(c['labio'], c['panza'], suave(q.b, -.4, .6)), c['diente'], ((q.j == 0) & (q.i % 3 == 0) & (q.cara != 'abajo')) * 1.0)
    aleta = lambda q: mez(mez(c['aleta'], c['aleta_os'], (_h(q.i // 2, q.j // 2, 0 * q.i, 3) > .78) * .6), c['cl'], ((np.abs(q.a) > .9) | (np.abs(q.b) > .9)) * .4)
    M, H, F, J = capa(piel, .04, tipo='cuero'), capa(frente_, .03, tipo='cuero'), capa(aleta, .04, tipo='cuero'), capa(quij, .02, tipo='liso'); D = capa(c['diente'], .02, tipo='liso')
    dientes = [BC(s * 1.1, -1, -14 + 2 * k, .6, 1.2, .6, D) for s in (-1, 1) for k in range(6)]
    jaw = P('jaw', (0, 5.75, -1.5), cajas=[BC(0, -.1, -5, 6, 2.6, 5.5, J), BC(0, 0, -15, 3.4, 2, 10.5, J)] + dientes)
    cabeza = P('head', (0, -.75, -10.5), cajas=[BC(0, -8, -16, 14, 13.75, 17, H), BC(0, -7.25, -18.5, 12.25, 11.75, 3, ojos_l(H, t['ojo'], t['linea'], 14, 8)), BC(-2.5, -8.75, -16.5, 2.5, 1.25, 2.75, H)], hijos=[jaw])
    nudos = [BC(0, -6.6 + .35 * k, 4.5 + 2.4 * k, 1.6, 1.75, 1.75, F) for k in range(3)]
    dorsal = P('dorsal', (0, -6.75, 2), (-8, 0, 0), cajas=[BC(0, -2.25, -2, 2.25, 3, 5, F), BC(0, -3, 0, 1.6, 1.25, 2.5, F)])
    return P('root', hijos=[P('body', (0, 14, 0), cajas=[BC(0, -8, -11, 14.5, 15.5, 11.5, M), BC(0, -7, .25, 12.5, 13.5, 9.5, M)] + nudos, hijos=[cabeza, dorsal, cola(-.25, 9.5, (9, 9, 10), (5.5, 6, 8.5), (11, 6, 1.5), M, F, 26)] + aletas(6.75, 4.75, -7.5, 6.5, 5, 1.6, F, 28, 22))])
