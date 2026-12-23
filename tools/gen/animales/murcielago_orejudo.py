"""Murcielago orejudo: las orejas son mas largas que el."""
from animales.murcielago import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(pelo='94846f', pelo_cl='b4a48e', pelo_os='6e604f', panza='ddd4c4', panza_os='b8ae9c', oreja='a48f7a', dentro='dca49a', memb='6a5a50', memb_os='463a34', hueso='8a7462', nariz='c88c84', ojo='1a1210', linea='14100e')
TIPOS = [{}, dict(pelo='9a9a96', pelo_cl='bcbcb8', pelo_os='72726e', panza='e2e2dc', panza_os='bcbcb6', oreja='a4a4a0', memb='62625f', memb_os='42423f', hueso='828280'),
         dict(pelo='b87246', pelo_cl='d8925e', pelo_os='84502e', panza='ecc8a2', panza_os='c89c74', oreja='c48254', memb='6a4634', memb_os='442a1e', hueso='925e40'),
         dict(pelo='4e4440', pelo_cl='6a5e58', pelo_os='342c28', panza='9a8c82', panza_os='74685e', oreja='5a4e48', dentro='b0807a', memb='3a322e', memb_os='241e1c', hueso='5a4e46')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])
    ore = lambda s, m: [BC(0, -5.5, -.4, 2, 5.75, .75, m), BC(0, -6.75, -.3, 1.25, 1.5, .6, m), BC(0, -1.5, -.75, .6, 1.75, .5, capa(c['dentro'], .02, tipo='liso'))]
    hoc = lambda c, R: [BC(0, -1.4, -2.75, 2, 1.4, 1.25, R), BC(0, -1.6, -3, 1, .75, .5, capa(c['nariz'], .02, tipo='liso'))]
    return murcielago(c, t, 1.0, ore, hoc)
