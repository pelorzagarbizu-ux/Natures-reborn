"""Colibri: una joya con pico de aguja."""
from animales.ave import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(verde='2f9a54', cl='5cc878', os='1c6a3a', gola='e8203e', gola_cl='ff7484', vientre='ecefe8', vientre_os='c4ccc0', ala='5e7a68', ala_os='38503f', cola='1f5e3e', pico='242024', pata='3a3436', ojo='1a1212', linea='101010', corona='3aa860')
TIPOS = [{}, dict(verde='4a8a4e', cl='7cb878', os='2c5a34', gola='d8207a', gola_cl='ff78bc', corona='d8207a', vientre='d8dcd0', vientre_os='a8b0a0'),
         dict(verde='2a8f78', cl='4cc4a4', os='185e50', gola='4a4ad8', gola_cl='8a8aff', corona='2a9a84', vientre='3a86a4', vientre_os='286880', ala='4e6e7c', ala_os='2a4450', cola='1f427a'),
         dict(verde='5290b0', cl='84bcd8', os='326480', gola='f03030', gola_cl='ff8a70', corona='ee3030', vientre='e0e4e8', vientre_os='b4bcc4', ala='60707e', ala_os='3a4854', cola='2c4e70')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])
    brillo = lambda q, a, b, o: plumas(q, mez(a, b, (_h(q.i, q.j, 0 * q.i, 6) > .62) * .8), o, b, 2, .6)

    def pecho(q):
        r = brillo(q, c['verde'], c['cl'], c['os']); b = (q.cara == 'abajo') | ((q.cara in ('lado_a', 'lado_b')) & (q.b > .2)) | (q.cara == 'frente'); return mez(r, mez(c['vientre'], c['vientre_os'], (_h(q.i, q.j, 0 * q.i, 2) > .7) * .6), b * 1.0)

    def rostro(q):
        r = brillo(q, c['corona'] if q.cara == 'arriba' else c['verde'], c['cl'] if q.cara != 'arriba' else mez(c['corona'], hx('ffffff'), .3), c['os']); g = ((q.cara in ('frente', 'lado_a', 'lado_b')) & (q.b > .35) & ((q.cara == 'frente') | (q.c < .3))) | (q.cara == 'abajo'); r = mez(r, mez(c['gola'], c['gola_cl'], ((q.i + q.j) % 2 == 0) * .7), g * 1.0)
        return mez(r, hx('ffffff'), ((q.cara in ('lado_a', 'lado_b')) & (q.c > -.2) & (q.c < .25) & (np.abs(q.b + .1) < .25)) * .9)
    ala = lambda q: remeras(q, c['ala'] + 0 * q.X[..., None], c['ala_os'], mez(c['ala'], hx('ffffff'), .3))
    M, A = capa(pecho, .03, tipo='liso'), capa(ala, .02, tipo='liso'); aguja = capa(c['pico'], .02, tipo='liso')
    cuerpo = P('body', (0, 20.25, 0), (-42, 0, 0), cajas=[BC(0, -1.4, -1.75, 2.6, 2.75, 2, M), BC(0, -1.25, 0, 2.25, 2.4, 2.25, M)], hijos=[P('tail', (0, -.4, 2), (4, 0, 0), cajas=[BC(-.6, -.3, -.25, 1, .6, 3, capa(lambda q: mez(c['cola'], c['cl'], (q.i % 2 == 0) * .4), .03, tipo='liso')), BC(.6, -.3, -.25, 1, .6, 3, capa(lambda q: mez(c['cola'], c['cl'], (q.i % 2 == 1) * .4), .03, tipo='liso'))])] + alas(1.35, -1.25, -1.2, 3.25, 2.5, A, cuerda=.82, grueso=.5, punta=1.2))
    cabeza = P('head', (0, 18.4, -1), cajas=[BC(0, -2.6, -1.5, 3, 2.9, 2.75, con_ojos(capa(rostro, .03, tipo='liso'), 'ave', t['ojo'], t['linea'], 1, 1)), BC(0, -1.1, -5.5, .55, .55, 4.25, aguja)], hijos=[P('jaw', (0, -.55, -1.4), cajas=[BC(0, -.05, -3.9, .5, .5, 4, aguja)])])
    return P('root', hijos=[cuerpo, cabeza] + patas_ave(.6, 21.75, .3, (.9, 1, 1), (.5, .5), (1, 1.25, .5), M, c['pata']))
