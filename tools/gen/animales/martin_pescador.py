"""Martin pescador: media bola turquesa detras de un punal."""
from animales.ave import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(dorso='1f94c4', cl='50cdec', os='136a94', ala='1f7cb0', ala_os='125478', mota='a4ecf8', vientre='f08a34', vientre_os='c8601c', cara='1f94c4', mejilla='f08a34', blanco='fbf8f2', pico='1e1a1c', pico_cl='4a4446', pata='e0482c', pata_os='b03018', ojo='3a2014', linea='101a2c', banda='f08a34', cresta='1f94c4')
TIPOS = [{}, dict(dorso='26242a', cl='f6f4f0', os='121014', ala='2a282c', ala_os='141216', mota='f6f4f0', vientre='fbf9f5', vientre_os='d4d2ce', cara='242226', mejilla='f8f6f2', pata='3c3638', pata_os='242022', banda='242226', cresta='242226', linea='0e0c0e'),
         dict(dorso='64829a', cl='90aec4', os='466074', ala='587690', ala_os='344c60', mota='e4ecf2', vientre='f6f6f4', vientre_os='d0d4d8', cara='64829a', mejilla='64829a', pico='3a3c42', pata='504a46', pata_os='343030', banda='64829a', cresta='4e6a80'),
         dict(dorso='2f7ce0', cl='74b4ff', os='1c54a8', ala='2a68c8', ala_os='17376e', mota='8cc0ff', vientre='7e4a30', vientre_os='5a3220', cara='7e4a30', mejilla='8a5236', pico='e2402c', pico_cl='ff7a5c', pata='e2402c', banda='7e4a30', cresta='7e4a30', linea='2a120a')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def dorso(q):
        r = plumas(q, mez(c['dorso'], c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 6) > .75) * .5), c['os'], c['cl'], 2, .5); return mez(r, c['cl'], ((q.cara == 'arriba') & (np.abs(q.x) < 1)) * .75)

    def pecho(q):
        b = (q.cara in ('abajo', 'frente')) | ((q.cara in ('lado_a', 'lado_b')) & (q.b > .1)); r = mez(dorso(q), mez(c['vientre'], c['vientre_os'], (_h(q.i // 2, q.j // 2, 0 * q.i, 3) > .7) * .5), b * 1.0); return mez(r, c['banda'], ((q.cara == 'frente') & (np.abs(q.b + .1) < .3)) * 1.0)

    def rostro(q):
        lado = q.cara in ('lado_a', 'lado_b'); r = mez(c['cara'], c['mota'], ((q.i % 2 == 0) & (q.j % 2 == q.i // 2 % 2) & (q.b < -.1)) * .5) + 0 * q.X[..., None]; r = mez(r, c['mejilla'], ((lado & (np.abs(q.b - .1) < .35) & (q.c < .3)) | ((q.cara == 'frente') & (np.abs(q.b - .0) < .45))) * 1.0); r = mez(r, c['blanco'], (lado & (q.c > .3) & (q.b > -.2) & (q.b < .7)) * 1.0); return mez(r, c['blanco'], (((q.cara == 'frente') & (q.b > .6)) | (q.cara == 'abajo')) * 1.0)

    def ala(q):
        r = mez(c['ala'], c['mota'], ((q.i % 3 == 1) & (q.j % 3 == 1)) * .9) + 0 * q.X[..., None]; return mez(r, remeras(q, c['ala_os'] + 0 * q.X[..., None], c['ala_os'] * .7, c['ala']), ((q.b > .3) | ('tip' in q.pieza)) * 1.0)
    pico = lambda q: mez(c['pico'], c['pico_cl'], ((q.cara == 'arriba') & (np.abs(q.x) < .3)) * .7)
    zanca = lambda q: mez(c['pata'], c['pata_os'], (q.j % 2 == 1) * .5)
    M, A, X = capa(pecho, .04), capa(ala, .02, tipo='liso'), capa(pico, .02, tipo='liso'); C_ = capa(lambda q: mez(c['cresta'], c['mota'], (q.i % 2 == 0) * .4), .08, dientes=.6)
    cuerpo = P('body', (0, 20, .25), (-42, 0, 0), cajas=[BC(0, -1.75, -2.25, 3.5, 3.75, 2.25, M), BC(0, -1.9, -.25, 3.75, 3.75, 2.75, M)], hijos=[P('tail', (0, -.75, 2.4), (14, 0, 0), cajas=[BC(0, -.4, -.25, 1.9, .8, 2.5, capa(lambda q: mez(c['ala'], c['ala_os'], (q.i % 2 == 0) * .6), .03, tipo='liso'))])] + alas(1.9, -1.8, -1.75, 4.6, 3, A, cuerda=.82, grueso=.6))
    cabeza = P('head', (0, 17.75, -.75), cajas=[BC(0, -3.4, -2, 3.75, 3.75, 3.75, con_ojos(capa(rostro, .03), 'ave', t['ojo'], t['linea'], 1, 2)), BC(0, -3, 1.4, 2.5, 2, 1.25, C_), BC(0, -3.9, -.5, 2, .75, 2.5, C_), BC(0, -1.6, -5.25, 1.25, .9, 3.5, X), BC(0, -1.4, -7.25, .75, .6, 2.25, X)], hijos=[P('jaw', (0, -.8, -1.8), cajas=[BC(0, 0, -4.75, 1, .6, 5, boca(c['pico']))])])
    return P('root', hijos=[cuerpo, cabeza] + patas_ave(.9, 21.75, .4, (1.4, 1, 1.5), (.75, .75), (1.5, 1.9, .5), M, zanca))
