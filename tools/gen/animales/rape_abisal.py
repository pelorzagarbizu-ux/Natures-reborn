"""Rape abisal: una boca con linterna."""
from animales.marino import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
PIEZAS_LUZ = ('bulb',)
BASE = dict(piel='3a2c2e', cl='58444a', os='221a1c', verruga='6e565c', panza='4a3a3e', boca='7a2c34', diente='e8f0e8', aleta='4a383c', aleta_cl='7a6064', cana='5a464a', luz='8af8e8', luz_cl='f0fffc', ojo='c8e8e0', linea='0c080a')
TIPOS = [{}, dict(piel='22303a', cl='3a4e5c', os='141c24', verruga='506a7a', panza='2c3e4a', boca='5a3050', aleta='30424e', aleta_cl='5a7484', cana='3c505e'), dict(piel='5a2a22', cl='7e4234', os='381812', verruga='98584a', panza='6e3a2e', boca='a03a34', aleta='6a3428', aleta_cl='a06450', cana='74402f'), dict(piel='dcd4d6', cl='f4eef0', os='b8acb0', verruga='ffffff', panza='ece4e6', boca='d88a94', diente='ffffff', aleta='e4d8dc', aleta_cl='ffffff', cana='ccbec4', ojo='e86a80', linea='7a6a70')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def piel(q):          # negra, blanda y llena de verrugas
        r = mez(c['piel'], c['cl'], suave(ruido(q.X * .45, q.Y * .45, q.Z * .45, 5), .48, .72) * .8); r = mez(r, c['os'], (_h(q.i // 2, q.j // 2, 0 * q.i, 9) > .82) * .6); r = mez(r, c['verruga'], (_h(q.i, q.j, 0 * q.i, 13) > .95) * .9); return mez(r, c['panza'], (q.cara == 'abajo') * .7)

    def velo(q):          # radios con la tela comida entre medias
        r = mez(c['aleta'], c['aleta_cl'], (q.i % 2 == 0) * .7); return r, ((q.b > .1) | (q.i % 2 == 0)) * 1.0
    pala = lambda q: (mez(c['aleta'], c['aleta_cl'], (q.j % 2 == 0) * .7), ((np.abs(q.c) < .5) | (q.j % 2 == 0)) * 1.0)
    dentro = lambda q: mez(c['boca'], c['os'], (q.cara != 'arriba') * .7)
    M, D, V_ = capa(piel, .05, tipo='cuero'), capa(c['diente'], .02, tipo='liso'), capa(dentro, .02, tipo='liso'); Cn = capa(c['cana'], .03, tipo='liso')
    bulbo = lambda q: (mez(c['luz'], c['luz_cl'], ((np.abs(q.a) < .5) & (np.abs(q.b) < .5)) * 1.0) + 0 * q.X[..., None], None)
    abajo = [BC(x, -h, z, .4, h + .3, .4, D) for x, z, h in ((-3, -4.6, 2.4), (-2.1, -5.1, 1.6), (-1.1, -5.3, 2.9), (0, -5.4, 1.7), (1.1, -5.3, 2.6), (2.1, -5.1, 1.5), (3, -4.6, 2.5), (-3.3, -3, 1.6), (3.3, -3, 1.6))]
    arriba = [BC(x, .1, z, .4, h, .4, D) for x, z, h in ((-2.6, -4.3, 1.6), (-1.6, -4.6, 2.1), (-.5, -4.7, 1.4), (.6, -4.7, 2.0), (1.6, -4.6, 1.4), (2.6, -4.3, 1.9))]
    cana = P('lure', (0, -3.4, -2.2), (-24, 0, 0), cajas=[BC(0, -4, -.25, .5, 4.25, .5, Cn)], hijos=[P('lure_tip', (0, -3.75, 0), (74, 0, 0), cajas=[BC(0, -4, -.2, .4, 4.2, .4, Cn)], hijos=[P('bulb', (0, -4, 0), cajas=[BC(0, -1.2, -.7, 1.4, 1.4, 1.4, bulbo)])])])
    cabeza = P('head', (0, -.4, -1.6), cajas=[BC(0, -3.75, -3, 7.25, 3.9, 4, con_ojos(M, 'dulce', t['ojo'], t['linea'], 2, 1)), BC(0, -1.4, -4.75, 6, 1.5, 2, M), BC(0, .1, -2.5, 6.4, .3, 3, V_)] + arriba, hijos=[cana, P('jaw', (0, .5, .2), (10, 0, 0), cajas=[BC(0, .2, -5.6, 7.5, 2.5, 6.4, M), BC(0, .1, -5.1, 6.6, .3, 5.5, V_)] + abajo)])
    rabo = P('tail', (0, .1, 3.75), cajas=[BC(0, -2.1, -.75, 3.4, 4.1, 3, M)], hijos=[P('tail_mid', (0, 0, 2), cajas=[BC(0, -1.25, -.5, 2, 2.5, 2, M)], hijos=[P('tail_fin', (0, 0, 1.25), cajas=[BC(0, -2.6, 0, .2, 5.2, 3.75, pala)])])])
    dorsal = P('dorsal', (0, -3.6, 2.2), (-20, 0, 0), cajas=[BC(0, -2, -.5, .2, 2.4, 3.5, velo)])
    al = lambda n, s: P(n + '_fin', (s * 3.25, 1, .5), (0, -s * 34, s * 10), cajas=[B((0 if s > 0 else -2.75, -1.1, 0), (2.75, 2.4, .2), lambda q: (mez(c['aleta'], c['aleta_cl'], (q.j % 2 == 0) * .7), ((np.abs(q.a) < .5) | (q.j % 2 == 0)) * 1.0))])
    return P('root', hijos=[P('body', (0, 18.5, 0), cajas=[BC(0, -4, -1.75, 7, 7.75, 4.5, M), BC(0, -3.25, 2.5, 5.25, 6.25, 1.75, M)], hijos=[cabeza, rabo, dorsal, al('right', -1), al('left', 1)])])
