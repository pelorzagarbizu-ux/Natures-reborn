"""Caballito de mar: tiesísimo, y no suelta el alga ni loco."""
from animales.marino import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='f0b030', cl='fcd870', os='c07c18', anillo='a8661a', aleta='fbe8a8', aleta_os='e0a840', punta='8a4c12', ojo='f8f0d0', linea='3a200a')
TIPOS = [{}, dict(piel='e0606a', cl='f89a98', os='a83444', anillo='8a2838', aleta='fcd0cc', aleta_os='e88a8c', punta='7a1c2c', linea='3a0c14'), dict(piel='4a9ac0', cl='8accdc', os='2c6488', anillo='24547a', aleta='d0f0f4', aleta_os='7ac0d8', punta='183c5c', linea='0c2030'), dict(piel='e8e0d0', cl='fbf8f0', os='b8ac98', anillo='8a7c6a', aleta='fffcf4', aleta_os='dcd0bc', punta='4a4038', linea='2a221c')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def placas(q):        # armadura de anillos
        r = mez(c['piel'], c['cl'], ((q.cara == 'frente') | (_h(q.i // 2, q.j // 2, 0 * q.i, 6) > .72)) * .55); v = q.y if 'tail' not in q.pieza else q.y; r = mez(r, c['anillo'], ((v + 20) % 1.5 < .5) * .6); return mez(r, c['punta'], (((v + 20) % 1.5 < .5) & (_h(q.i, q.j, 0 * q.i, 8) > .8)) * .8)
    liso_ = lambda q: mez(mez(c['piel'], c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 6) > .6) * .5), c['os'], (_h(q.i, q.j, 0 * q.i, 9) > .88) * .7)
    abanico = lambda q: (mez(c['aleta'], c['aleta_os'], (q.j % 2 == 0) * .7), (np.abs(q.b) < 1.02 - .45 * np.clip(q.c, 0, 1) ** 2) * 1.0)
    M, H = capa(placas, .03, tipo='liso'), capa(liso_, .03, tipo='liso'); G = capa(c['punta'], .02, tipo='liso')
    cola = P('tail', (0, 5, .2), (-12, 0, 0), cajas=[BC(0, -.4, -1.1, 2.1, 4, 2.2, M)], hijos=[P('tail_mid', (0, 3.3, 0), (-34, 0, 0), cajas=[BC(0, -.3, -.85, 1.6, 3.4, 1.7, M)], hijos=[P('tail_tip', (0, 2.8, 0), (-58, 0, 0), cajas=[BC(0, -.2, -.65, 1.25, 2.75, 1.3, M)], hijos=[P('tail_end', (0, 2.3, 0), (-76, 0, 0), cajas=[BC(0, -.2, -.5, .95, 2.25, 1, M)])])])])
    aletita = lambda n, s: P(n, (s * 1.25, -.9, .3), (0, -s * 34, 0), cajas=[BC(0, -.9, 0, .15, 1.75, 1.6, abanico)])
    cabeza = P('head', (0, -3.5, -.2), (10, 0, 0), cajas=[BC(0, -3, -1.9, 3, 3, 3.25, con_ojos(H, 'ave', t['ojo'], t['linea'], 1, 1)), BC(0, -1.4, -5.1, 1.1, 1.2, 3.4, H), BC(0, -1.5, -5.6, 1.4, 1.4, .8, H), BC(0, -4.1, -.3, 1.4, 1.4, 1.4, M)] + [BC(x, -4.8, z, .4, .9, .4, G) for x, z in ((-.5, -.2), (.5, -.2), (0, .7))], hijos=[aletita('right_ear', -1), aletita('left_ear', 1)])
    cuerpo = P('body', (0, 12, 0), (6, 0, 0), cajas=[BC(0, -3.75, -1.2, 2.25, 4, 2.4, M), BC(0, 0, -2, 3.1, 3.25, 3.75, M), BC(0, 3, -1.6, 2.6, 2.5, 3.1, M)] + [BC(0, -2.6 + 1.6 * k, 1.2 + (.6 if k > 1 else 0), .4, .5, .6, G) for k in range(4)], hijos=[cabeza, cola, P('dorsal', (0, 1, 1.6), cajas=[BC(0, -1.25, 0, .15, 3.1, 2.25, abanico)]), P('right_fin', (-1.1, -2.4, .4), (0, 30, 0), cajas=[BC(0, -.75, 0, .15, 1.5, 1.5, abanico)]), P('left_fin', (1.1, -2.4, .4), (0, -30, 0), cajas=[BC(0, -.75, 0, .15, 1.5, 1.5, abanico)])])
    return P('root', hijos=[cuerpo])
