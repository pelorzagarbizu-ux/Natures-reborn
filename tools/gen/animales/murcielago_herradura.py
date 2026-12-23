"""Murcielago de herradura: una herradura de piel por nariz."""
from animales.murcielago import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(pelo='8a7058', pelo_cl='ac9074', pelo_os='624c3a', panza='d8ccb6', panza_os='b2a48c', oreja='8e735c', dentro='cc9a90', memb='54443a', memb_os='362a24', hueso='745c4a', nariz='d8a08c', nariz_os='94604e', ojo='1a120e', linea='140e0a')
TIPOS = [{}, dict(pelo='b06842', pelo_cl='d08a5e', pelo_os='7c4428', panza='e4c49c', panza_os='c09a70', oreja='ac6844', memb='643f2e', memb_os='42281c', hueso='8a5a40'),
         dict(pelo='9c9c9a', pelo_cl='c0c0be', pelo_os='727270', panza='e4e4e0', panza_os='bebeba', oreja='9e9c9a', memb='5a5856', memb_os='3a3836', hueso='7e7a78'),
         dict(pelo='e8dcc8', pelo_cl='faf2e4', pelo_os='c0b098', panza='fffaf0', panza_os='e4dac8', oreja='ecd0c0', dentro='f0b4a8', memb='c0a090', memb_os='98786a', hueso='dcbcaa', nariz='f0b4a4', nariz_os='c0786a', ojo='a82a30')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])
    ore = lambda s, m: [BC(0, -2, -.4, 2.25, 2.25, .75, m), BC(s * .45, -3.1, -.3, 1.25, 1.3, .6, m)]
    herr = capa(lambda q: mez(c['nariz'], c['nariz_os'], ((q.cara == 'frente') & (((np.abs(q.a) < .35) & (np.abs(q.b - .1) < .4)))) * .9), .03, tipo='cuero')
    hoc = lambda c, R: [BC(0, -1.4, -2.4, 2, 1.4, 1, R), BC(0, -1.6, -2.75, 1.75, 1.6, .5, herr), BC(0, -2.5, -2.5, .9, 1.2, .5, capa(c['nariz'], .03, tipo='cuero'))]
    return murcielago(c, t, .95, ore, hoc)
