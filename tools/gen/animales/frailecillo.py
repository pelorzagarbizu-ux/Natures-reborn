"""Frailecillo: esmoquin, cara de payaso triste y un pico pintado a rayas."""
from animales.ave import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(negro='26242a', cl='403c44', os='141218', blanco='faf8f4', blanco_os='d8d6d2', cara='eceae6', cara_os='c4c2c0', gris='6a7a8a', amar='f4d058', rojo='ee5a24', rojo_os='c03a14', pata='f47c28', pata_os='cc541a', ojo='4a2a1c', aro='d8432a', ceja='26242a', vientre='faf8f4')
TIPOS = [{}, dict(cara='fbfaf6', cara_os='dcdad6', gris='e8b838', amar='f0c84a', rojo='d83a28', rojo_os='a82a1c', ceja='3a3438'),
         dict(cara='f4f2ee', cara_os='dedcd8', negro='242226', cl='3a3638', vientre='2c2a2c', gris='d8782a', amar='f2a83c', rojo='ec4a1e', ceja='f6dc50', pata='f05a20', pata_os='c03c14', aro='e8501a'),
         dict(cara='9c9c9a', cara_os='7a7a7a', gris='4e5660', amar='8a8670', rojo='7e6a5c', rojo_os='5e4e44', pata='cc9c7c', pata_os='a07454', aro='5a5a5a')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])
    dorso = lambda q: plumas(q, mez(c['negro'], c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 6) > .65) * .5), c['os'], c['cl'], 2, .4)

    def pecho(q):
        r = dorso(q); b = (q.cara == 'abajo') | ((q.cara in ('lado_a', 'lado_b')) & (q.b > .15)) | ((q.cara == 'frente') & (q.b > -.35)); w = mez(c['vientre'], c['blanco_os'] if SEMILLA[0] // 13 != 2 else c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 3) > .72) * .5); return mez(r, w, b * 1.0)

    def rostro(q):
        r = dorso(q); lado = q.cara in ('lado_a', 'lado_b'); m = ((q.cara == 'frente') & (q.j > 0)) | (lado & (q.c < .5) & (q.j > 0) & (q.b < .75)); r = mez(r, c['cara'], m * 1.0); r = mez(r, c['cara_os'], (m & (q.b > .4)) * .7); return mez(r, c['ceja'], (lado & (q.j == 1) & (q.c > -.5)) * .9)

    def pico(q):
        u = q.c; z = np.floor((q.z + 8) * 2) % 5; r = mez(c['rojo'], c['rojo_os'], (q.cara == 'abajo') * .6); r = mez(r, c['gris'], (q.z > -3.4) * 1.0); r = mez(r, c['amar'], ((q.z > -3.9) & (q.z <= -3.4)) * 1.0); return mez(r, c['amar'], ((q.z < -4.4) & (q.z > -4.9) & (q.cara != 'frente')) * .8)
    ala = lambda q: mez(dorso(q), remeras(q, c['negro'] + 0 * q.X[..., None], c['os'], c['cl']), ((q.b > .2) | ('tip' in q.pieza)) * 1.0)
    zanca = lambda q: mez(c['pata'], c['pata_os'], (q.j % 2 == 1) * .45)
    M, A, X = capa(pecho, .05), capa(ala, .03, tipo='liso'), capa(pico, .02, tipo='liso')
    cuerpo = P('body', (0, 18.25, 0), (-50, 0, 0), cajas=[BC(0, -2.4, -3.25, 4.5, 4.9, 3, M), BC(0, -2.6, -.75, 5, 5.25, 4, M), BC(0, -1.75, 2.75, 3.75, 3.5, 1.5, M)], hijos=[P('tail', (0, -1, 3.75), (12, 0, 0), cajas=[BC(0, -.5, -.25, 2.75, 1, 1.75, capa(dorso, .05))])] + alas(2.5, -2.5, -2.5, 6.25, 3.75, A, cuerda=.82, grueso=.75))
    ceja = P('crest', (0, -3, .4), (-10, 0, 0), cajas=[BC(-1.75, 0, 0, .75, .75, 3.25, capa(c['ceja'], .1)), BC(1.75, 0, 0, .75, .75, 3.25, capa(c['ceja'], .1))])
    if SEMILLA[0] // 13 != 2:
        for b in ceja.cajas:
            b.mat = lambda q: (np.zeros(q.X.shape + (3,)), np.zeros(q.X.shape))
    cabeza = P('head', (0, 15, -1), cajas=[BC(0, -3.75, -2.25, 4, 4.25, 4.25, con_ojos(capa(rostro, .04), 'ave', t['ojo'], t['aro'], 1, 2)), BC(0, .2, -1.6, 4, 1.4, 3.5, capa(dorso, .05)), BC(0, -2.6, -4.6, 1.4, 1.75, 2.6, X), BC(0, -2.1, -5.4, 1.1, 1.5, 1, X)], hijos=[ceja, P('jaw', (0, -.75, -2), cajas=[BC(0, -.1, -3, 1.2, 1, 3, boca(c['rojo_os']))])])
    return P('root', hijos=[cuerpo, cabeza] + patas_ave(1.25, 20.75, .4, (1.9, 1.25, 2.1), (1, 1), (2.4, 2.75, .6), M, zanca))
