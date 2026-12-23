"""Murcielago vampiro: nariz chata, dos colmillos y mala fama."""
from animales.murcielago import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(pelo='5e5254', pelo_cl='7c6e70', pelo_os='3e3436', panza='9c908e', panza_os='766a68', oreja='66585a', dentro='c08c88', memb='443a3c', memb_os='281f21', hueso='6a5a5c', nariz='b8787a', ojo='c0302a', linea='1a0e10')
TIPOS = [{}, dict(pelo='86603f', pelo_cl='a67e58', pelo_os='5c3e28', panza='bc9c80', panza_os='94765c', oreja='8c6446', memb='543a2c', memb_os='34221a', hueso='7a563e'),
         dict(pelo='302a2e', pelo_cl='4a4248', pelo_os='1a1618', panza='5a5056', panza_os='40383c', oreja='3a3236', dentro='8a5c5e', memb='241e22', memb_os='141012', hueso='463c42', nariz='8a5458'),
         dict(pelo='a89c98', pelo_cl='c8beba', pelo_os='7e7470', panza='dcd4d0', panza_os='b8aeaa', oreja='b0a29e', memb='6c5f5e', memb_os='4a3f3f', hueso='8e807e', nariz='d09a98')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])
    ore = lambda s, m: [BC(0, -1.6, -.4, 1.75, 2, .75, m), BC(s * .35, -2.5, -.3, 1, 1.1, .6, m)]
    hoc = lambda c, R: [BC(0, -1.5, -2.4, 2.25, 1.5, 1, capa(lambda q: mez(c['nariz'], c['pelo_os'], ((q.cara == 'frente') & (np.abs(np.abs(q.x) - .5) < .25) & (q.j == 1)) * .9), .03, tipo='cuero')), BC(0, -2, -2.25, 1.25, .75, .75, capa(c['nariz'], .03)), BC(-.5, -.2, -2.3, .5, 1, .5, capa(hx('fffaf0'), .01, tipo='liso')), BC(.5, -.2, -2.3, .5, 1, .5, capa(hx('fffaf0'), .01, tipo='liso'))]
    return murcielago(c, t, 1.0, ore, hoc)
