"""Ciempies gigante: placas brillantes, patas para dar y regalar y muy malas pulgas."""
from animales.ofidio import *  # noqa: F401,F403
from animales.artropodo import pata_art
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(placa='8a3a24', cl='c0603a', os='4e1c12', junta='2a100a', pata='e8a838', pata_os='b06a1c', cabeza='c8502c', antena='e8a04a', tenaza='2a1410', vientre='b8784a', ojo='120806', linea='120806')
TIPOS = [{}, dict(placa='4a5a34', cl='728a4c', os='283218', junta='141a0c', pata='f0c840', pata_os='b88a20', cabeza='e07a2c', antena='f0a040', vientre='96a068'), dict(placa='3c2c44', cl='604a6c', os='20162a', junta='100a16', pata='e0502c', pata_os='9a2c18', cabeza='e0502c', antena='f07a4a', vientre='7a6484'),
         dict(placa='e8dcc4', cl='fffaea', os='c0ae90', junta='a08c6e', pata='f6e4c8', pata_os='d0b48c', cabeza='f0c8a4', antena='f8e4cc', tenaza='9a6a4c', vientre='fff8ea')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def dib(q, l):
        g = q.z / 3.0; r = mez(c['placa'], c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 3) > .7) * .45) + 0 * q.X[..., None]
        z = q.z - q.z.min(); r = mez(r, c['junta'], (z < .5) * 1.0); r = mez(r, c['cl'], ((z >= .5) & (z < 1)) * .75); return mez(r, c['cl'], ((q.cara == 'arriba') & (np.abs(np.abs(q.x) - 1.1) < .3)) * .5)
    zanca = capa(lambda q: mez(c['pata'], c['pata_os'], suave(np.abs(q.x), 1.6, .3) * .8), .03, tipo='liso'); puas = capa(lambda q: mez(c['pata_os'], c['tenaza'], suave(np.abs(q.x), .8, 2.4)), .03, tipo='liso')
    cab = capa(lambda q: mez(c['cabeza'], c['os'], (_h(q.i, q.j, 0 * q.i, 4) > .82) * .5), .03, tipo='liso'); T = capa(c['tenaza'], .03, tipo='liso')

    def ant(n, s):
        A = capa(lambda q: mez(c['antena'], c['pata_os'], (np.floor(q.z * 2) % 2 == 0) * .5), .02, tipo='liso'); return P(n, (s * .9, -.8, -2.4), (-14, -s * 24, 0), cajas=[BC(0, -.3, -3.5, .6, .6, 3.5, A)], hijos=[P(n + '_tip', (0, 0, -3.3), (20, -s * 14, 0), cajas=[BC(0, -.25, -3.75, .5, .5, 3.75, A)])])
    ten = lambda n, s: P(n, (s * 1.5, .4, -1.6), (0, s * 22, 0), cajas=[BC(0, -.4, -2, .9, .9, 2.25, T), BC(-s * .35, -.35, -2.9, .6, .7, 1.1, T)])
    cabeza = P('head', (0, 0, -3.1), cajas=[BC(0, -1.25, -2.6, 3.75, 2, 3, con_ojos(cab, 'ave', t['ojo'], t['linea'], 1, 0))], hijos=[ant('right_antenna', -1), ant('left_antenna', 1), ten('right_fang', -1), ten('left_fang', 1)])
    g = lambda u: 3.25 + 1.1 * np.sin(np.pi * min(1, u * .8 + .2)) - .9 * max(0, u - .8) / .2

    def lados(n, i, zc, an, al):
        giro = (-24, -16, -8, -4, 0, 4, 8, 12, 16, 20, 26, 34, 40, 46, 50)[min(14, i)]; return [pata_art('%s_%s' % (l, n), s, an / 2.0 - .2, .2, zc, giro, 1.9, 24, 58, (.75, .6), zanca, puas, 24 - al / 2.0) for l, s in (('r', -1), ('l', 1))]
    fin = P('rattle', (0, 0, 3), cajas=[BC(0, -.8, 0, 2.25, 1.5, 1.5, cab)], hijos=[P(n, (s * .7, 0, 1.2), (0, s * 16, 0), cajas=[BC(0, -.35, 0, .75, .75, 4.25, puas)]) for n, s in (('right_cercus', -1), ('left_cercus', 1))])
    return ofidio(c, t, 8, 3, g, lambda u: .62 * g(u), dib, cabeza, c['vientre'], fin=fin, lados=lados)
