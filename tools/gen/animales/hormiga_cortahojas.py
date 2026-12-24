"""Hormiga cortahojas: jardinera a tiempo completo."""
from animales.artropodo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(base='a8482a', cl='d87a4e', os='6e2a16', cab='b85030', pinza='4a1c10', pata='8e3a20', pua='e8a070', ojo='100606', linea='1a0a06', hoja='5aa83a', hoja_cl='8ad45a', nervio='c8f09a')
TIPOS = [{}, dict(base='3a2a24', cl='664c40', os='1e1410', cab='42302a', pinza='140c0a', pata='30221c', pua='9a7a68'), dict(base='d89a4a', cl='f4c47e', os='9a6424', cab='e0a454', pinza='6a3c14', pata='c0843a', pua='fce0b0', hoja='e87aa0', hoja_cl='f8a8c4', nervio='ffdce8'), dict(base='f0dcd0', cl='ffffff', os='ccb0a0', cab='f6e6dc', pinza='b07a68', pata='e4cabc', pua='ffffff', ojo='8a2030', linea='7a5048', hoja='f0c83a', hoja_cl='fce48a', nervio='fff8d0')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0]); Q = quitina(c, 'base', 'cl', 'os', .7); M = capa(Q, .03, tipo='liso'); H = capa(quitina(c, 'cab', 'cl', 'os', .7), .03, tipo='liso'); Z = capa(quitina(c, 'pata', 'cl', 'os', .5), .03, tipo='liso'); K_ = capa(c['pinza'], .02, tipo='liso'); U = capa(c['pua'], .02, tipo='liso')

    def hoja(q):          # media hoja recortada a mordiscos
        if q.cara not in ('lado_a', 'lado_b'):
            return np.zeros(q.X.shape + (3,)), np.zeros(q.X.shape)
        r = mez(c['hoja'], c['hoja_cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 5) > .6) * .7); r = mez(r, c['nervio'], ((np.abs(q.b - .1) < .1) | ((np.abs(((q.c * 3 + np.abs(q.b - .1) * 2.4) + 9) % 1 - .5) < .14))) * .75); d = np.hypot(q.c * .98, q.b * .98); return r, ((d < 1) & ~((q.b < -.35) & (np.hypot(q.c - .6, q.b + .9) < .42))) * 1.0
    man = lambda l, s: P(l + '_mandible', (s * .7, .6, -2.4), (0, s * 18, 0), cajas=[BC(0, -.35, -1.6, .7, .7, 1.75, K_), BC(-s * .35, -.3, -1.75, .7, .5, .5, K_)])
    ant = lambda l, s: P(l + '_antenna', (s * .7, -1.1, -2), (-44, -s * 34, 0), cajas=[BC(0, -.18, -2.4, .4, .4, 2.5, Z)], hijos=[P(l + '_antenna_tip', (0, 0, -2.3), (66, 0, 0), cajas=[BC(0, -.18, -2.2, .4, .4, 2.3, Z)])])
    carga = P('leaf', (0, -1.2, -3.0), (4, 0, 6), cajas=[B((-.15, -8, -4.5), (.3, 8, 9), hoja)])
    cab = P('head', (0, -.4, -2.3), cajas=[BC(0, -1.75, -2.5, 3.75, 3.1, 2.75, con_ojos(H, 'cuenta', t['ojo'], t['linea'], 2, 1)), BC(-1.1, -2.2, -1.1, 1.4, .75, 1.4, H), BC(1.1, -2.2, -1.1, 1.4, .75, 1.4, H)], hijos=[man('right', -1), man('left', 1), ant('right', -1), ant('left', 1), carga])
    abd = P('tail', (0, -.4, 3), (14, 0, 0), cajas=[BC(0, -1.75, .4, 3.4, 3.1, 3.5, M), BC(0, -1.3, 3.7, 2.4, 2.25, .9, M), BC(0, -.6, -1, 1.1, 1.25, 1.6, M)])
    puas = [BC(s * .6, -2.1, z, .4, .9, .4, U) for s in (-1, 1) for z in (-1.4, .4)]
    y0 = 19.5
    cuerpo = P('body', (0, y0, 0), cajas=[BC(0, -1.3, -2.1, 2.1, 2.25, 4.25, M)] + puas, hijos=[cab, abd] + patas_art(3, .9, .5, -1.3, 1.1, [-40, 2, 42], [3, 3.1, 3.4], 40, 68, (.55, .42), Z, None, y0))
    return P('root', hijos=[cuerpo])
