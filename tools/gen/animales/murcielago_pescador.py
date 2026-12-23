"""Murcielago pescador: naranja, morro de bulldog y patas de gancho."""
from animales.murcielago import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(pelo='e09a4a', pelo_cl='f6bc70', pelo_os='b06e2a', panza='f6e2bc', panza_os='dcb982', oreja='cc8a46', dentro='e0a08c', memb='6a4a38', memb_os='462e22', hueso='966442', nariz='c4806a', ojo='1a100a', linea='140c08')
TIPOS = [{}, dict(pelo='949084', pelo_cl='b6b2a4', pelo_os='6c685e', panza='d8d2c2', panza_os='b0aa9a', oreja='948c80', memb='54504a', memb_os='36332e', hueso='767066', nariz='9a766a'),
         dict(pelo='c4703c', pelo_cl='e29056', pelo_os='8c4a24', panza='f0c8a0', panza_os='cc9a6c', oreja='b8683a', memb='5c3828', memb_os='3c2218', hueso='8a5236'),
         dict(pelo='eedcb0', pelo_cl='fcf2d4', pelo_os='c8b080', panza='fffaea', panza_os='e4d8bc', oreja='e8ca9c', memb='9a7a64', memb_os='745844', hueso='c09c7e', nariz='e0a08c')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])
    ore = lambda s, m: [BC(0, -1.75, -.4, 1.5, 2, .75, m), BC(s * .3, -2.6, -.3, .75, 1.1, .6, m)]
    hoc = lambda c, R: [BC(-.8, -1.6, -2.75, 1.5, 1.75, 1.25, R), BC(.8, -1.6, -2.75, 1.5, 1.75, 1.25, R), BC(0, -1.9, -3, 1.1, .9, .6, capa(c['nariz'], .02, tipo='liso'))]
    r = murcielago(c, t, 1.08, ore, hoc, ancho=7, alto=6)
    for p in r.hijos[2:]:      # patazas con garras para rascar peces del agua
        f = p.hijos[0].hijos[0]; b = f.cajas[0]; f.cajas = [B((b.origen[0] - .25, b.origen[1], b.origen[2] - 1), (1.75, .6, 2.5), capa(lambda q: mez(c['hueso'], hx('241a14'), (q.i % 2 == 0) * ((q.c < -.2) | (q.cara == 'frente')) * .9), .02, tipo='liso'))]
    return r
