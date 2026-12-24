"""Zorro volador: cara de zorro, capa de vampiro y dieta de frutero."""
from animales.murcielago import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(pelo='4a342a', pelo_cl='6a4c3c', pelo_os='30221c', panza='5a4034', panza_os='3e2c24', gola='e09a3c', gola_cl='f8c46a', oreja='241a18', dentro='7a5248', memb='3a2c2a', memb_os='241a1a', hueso='5a443c', nariz='120c0c', ojo='a85a24', linea='0c0606')
TIPOS = [{}, dict(pelo='7a7270', pelo_cl='9e9692', pelo_os='58504e', panza='8a8280', panza_os='6a6260', gola='c8682c', gola_cl='e89454', memb='46403e', memb_os='2e2a2a', hueso='6a605c'), dict(pelo='8a5228', pelo_cl='ae7240', pelo_os='643818', panza='9a6236', panza_os='744624', gola='f0d8a4', gola_cl='fff2cc', oreja='4a2c1c', memb='5a3a28', memb_os='3e2618', hueso='7a5238', ojo='d8a030'),
         dict(pelo='ece4d8', pelo_cl='fffaf0', pelo_os='d4c8b6', panza='f8f0e2', panza_os='dccfbc', gola='f4d08c', gola_cl='fce8b8', oreja='c89c8c', dentro='f0b8a8', memb='d8b4a4', memb_os='b88e80', hueso='ecd0c2', nariz='c87c74', ojo='b03a3a', linea='7a5a4a')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0]); ore = lambda s, m: [BC(0, -1.3, -.4, 1.4, 1.6, .8, m), BC(0, -1.8, -.3, .8, .7, .6, m)]; G = capa(lambda q: mez(c['gola'], c['gola_cl'], (_h(q.i, q.j // 2, 0 * q.i, 6) > .55) * .7), .16, dientes=.6)
    hoc = lambda c, R: [BC(0, -1.6, -3.9, 2, 1.75, 2.25, R), BC(0, -1.75, -4.2, 1.1, .8, .6, capa(c['nariz'], .02, tipo='liso')), BC(0, -.3, -2.1, 4.6, 2.4, 4, G)]
    return murcielago(c, t, 1.0, ore, hoc, ancho=7, alto=6, cabezon=.95)
