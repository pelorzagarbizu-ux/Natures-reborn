"""Escarabajo hércules: un tanque verde oliva con un cuerno arriba y otro abajo."""
from animales.alado import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(eli='a8a04a', cl='d8d07e', os='6a6426', mancha='1e1a12', negro='1a1614', negro_cl='4a423c', pelo='c87a34', pata='221c18', ala='e0b87a', vena='8a5a2a', ojo='0a0808', linea='000000')
TIPOS = [{}, dict(eli='5a7a9a', cl='9ac0dc', os='2e4862', mancha='14202c', pelo='d8a04a'), dict(eli='4a1e14', cl='8a4230', os='280e0a', mancha='140806', negro='1c0e0a', negro_cl='4a261c', pelo='e08a3a'), dict(eli='e8d8a4', cl='fcf4d4', os='b8a468', mancha='8a6a34', negro='5a3a1c', negro_cl='8a6438', pelo='f0b860', pata='6a4826')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0]); N, Z = capa(quitina(c, 'negro', 'negro_cl', 'linea', .8), .03, tipo='liso'), capa(quitina(c, 'pata', 'negro_cl', 'linea', .4), .03, tipo='liso'); Q = quitina(c, 'eli', 'cl', 'os', .7)
    EL = capa(lambda q: mez(mez(Q(q), c['mancha'], (ruido(q.X * .8, q.Y, q.Z * .8, 7) > .66) * .9), c['os'], ((q.i == (0 if np.mean(q.x) > 0 else q.w - 1)) & (q.cara == 'arriba')) * .8), .03, tipo='liso'); H = capa(lambda q: mez(c['pelo'], c['negro'], (_h(q.i, q.j // 2, 0 * q.i, 4) > .7) * .5), .1)
    cab = P('head', (0, .4, -4.75), cajas=[BC(0, -1.4, -2, 3, 2.4, 2.25, con_ojos(N, 'ave', t['ojo'], t['linea'], 1, 0))], hijos=[P('horn', (0, .1, -1.75), (6, 0, 0), cajas=[BC(0, -.6, -3, 1.2, 1.2, 3.2, N)], hijos=[P('horn_tip', (0, 0, -2.8), (-42, 0, 0), cajas=[BC(0, -.45, -3.4, .85, .9, 3.6, N), BC(0, -1.1, -1.6, .5, .8, .6, N)])]),
          P('right_antenna', (-1.4, .3, -1.6), (10, 50, 0), cajas=[BC(0, -.2, -1.5, .4, .4, 1.5, Z), BC(0, -.4, -2.1, .8, .8, .75, H)]), P('left_antenna', (1.4, .3, -1.6), (10, -50, 0), cajas=[BC(0, -.2, -1.5, .4, .4, 1.5, Z), BC(0, -.4, -2.1, .8, .8, .75, H)])])
    torax = P('thorax', (0, -.5, -1.5), cajas=[BC(0, -2.1, -3.25, 6.1, 4, 3.75, N), BC(0, -2.6, -2.75, 4, .75, 2.75, N)], hijos=[P('thorax_horn', (0, -1.9, -2.6), (-16, 0, 0), cajas=[BC(0, -.9, -3.4, 1.75, 1.75, 3.6, N), BC(0, .6, -3.2, 1.1, .6, 2.75, H), BC(-1, -.1, -3.2, .7, .7, 1, N), BC(1, -.1, -3.2, .7, .7, 1, N)], hijos=[P('thorax_horn_mid', (0, 0, -3.2), (12, 0, 0), cajas=[BC(0, -.75, -3.2, 1.25, 1.3, 3.4, N), BC(0, .4, -3, .8, .5, 2.9, H)], hijos=[P('thorax_horn_tip', (0, 0, -3), (20, 0, 0), cajas=[BC(0, -.6, -3.1, .85, 1, 3.3, N)])])])])
    eli = [P(l + '_elytron', (s * .2, -2.6, -.9), cajas=[BC(s * 1.7, -.2, 0, 3.4, 2.75, 7, EL), BC(s * 1.5, -.75, .75, 2.6, .75, 4.75, EL)]) for l, s in (('right', -1), ('left', 1))]
    al = [ala(l + '_wing', s, .6, -1.9, .4, (0, -82, 0), 6.2, -2, 4.4, (lambda s: lambda q: (lambda o: (mez(c['ala'], c['vena'], (np.abs((o[1] * 3 + 30) % 1 - .5) < .12) * .8), o[0] < 1))(ovalo(q, s, 3.05, .2, 3.1, 2.1, 0)))(s)) for l, s in (('right', -1), ('left', 1))]
    cuerpo = P('body', (0, 20.25, 0), cajas=[BC(0, -1.6, -1.6, 5.75, 2.75, 7.25, N), BC(0, -.75, 5, 4.25, 1.75, 1.25, N)], hijos=[cab, torax] + eli + al + patas_art(3, 2.5, .4, -2.4, 2.1, [-34, 6, 40], [2.6, 2.8, 3], 30, 68, (.95, .7), Z, None, 20.25))
    return P('root', hijos=[cuerpo])
