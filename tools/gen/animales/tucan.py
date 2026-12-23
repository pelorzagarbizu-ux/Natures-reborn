"""Tucan: un pico enorme con un pajaro detras."""
from animales.ave import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(negro='1e1e24', cl='383842', os='101014', babero='f6f3ea', borde='f2c230', rojo='d0302a', piel='f08a2a', aro='3b8fe0', pata='7d8aa3', pata_os='56617a', p1='f6b42a', p2='f08022', p3='1a1a1e', p4='c8501a', vientre='1e1e24', ojo='1a1210', linea='14304a', banda='1e1e24')
TIPOS = [{}, dict(babero='f6dc2c', borde='d0302a', piel='8cc84a', aro='6cb848', pata='4a78cc', pata_os='30549a', p1='74b83a', p2='f0b428', p3='c83024', p4='3aa0d8'),
         dict(negro='2e5a32', cl='4a8048', os='1c3c20', babero='1c1614', borde='f2d23c', piel='c84a3a', aro='6a9a88', pata='6a7a6a', pata_os='4a5a4a', p1='f4eabc', p2='e8d890', p3='2a2624', p4='2a2624', vientre='f0ce40', banda='c8301e', ojo='e8d040'),
         dict(negro='2f9a4a', cl='56c06a', os='1f7034', babero='48b8c0', borde='3ab87a', rojo='a8502c', piel='2f9a4a', aro='4a90d8', pata='6a7a8a', pata_os='4a5868', p1='e8d848', p2='c0d048', p3='26241e', p4='26241e', vientre='5ac068', banda='5ac068', ojo='6a3a1a')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0]); corte = (.8, .72, .86, .1)[SEMILLA[0] // 13]
    dorso = lambda q: plumas(q, mez(c['negro'], c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 6) > .66) * .5), c['os'], c['cl'], 2, .4)

    def pecho(q):
        r = dorso(q); V, L, S = desplegar(q); r = mez(r, c['vientre'], suave(q.y, -.2, .8) * (q.cara != 'arriba')); r = mez(r, c['banda'], ((np.abs(q.y - 1.0) < .55) & (q.cara != 'arriba')) * 1.0)
        return mez(r, c['rojo'], ((q.Z > 3) & (q.y > .3) & (q.cara != 'arriba')) * 1.0)

    def rostro(q):
        r = dorso(q); lado = q.cara in ('lado_a', 'lado_b'); b = ((q.b > .05) & ((q.cara == 'frente') | (lado & (q.c < .2)))) | (q.cara == 'abajo'); r = mez(r, c['babero'], b * 1.0); r = mez(r, c['borde'], ((q.j == q.h - 1) & b & (q.cara != 'abajo')) * 1.0)
        return mez(r, c['piel'], ((q.cara == 'frente') & (q.b < .05)) * .9 + (lado & (q.c < -.45) & (np.abs(q.b + .35) < .4)) * 1.0)

    def gola(q):
        b = (q.cara in ('frente', 'abajo')) | ((q.cara in ('lado_a', 'lado_b')) & (q.c < .1)); r = mez(dorso(q), c['babero'], b * 1.0); r = mez(r, c['borde'], (b & (q.b > .35)) * 1.0); return mez(r, c['rojo'], (b & (q.b > .75)) * 1.0)

    def pico(q):
        z = -q.z; u = (z - 2) / 9.0; r = mez(c['p1'], c['p2'], suave(q.b, -.4, .8) * .9 + (q.cara == 'abajo') * .9); r = mez(r, c['p4'], ((np.floor(z * 2) % 4 == 0) & (q.b > .1) & (q.cara in ('lado_a', 'lado_b'))) * .75); r = mez(r, c['p3'], suave(u, corte, corte + .06)); return mez(r, c['p3'], (u < .07) * 1.0)
    pico_b = lambda q: mez(mez(c['p2'], c['p4'], ((np.floor(-q.z * 2) % 4 == 0)) * .6), c['p3'], suave(-q.z / 8.0, corte, corte + .06))
    ala = lambda q: mez(dorso(q), remeras(q, c['os'] + 0 * q.X[..., None], c['os'] * .7, c['negro']), ((q.b > .2) | ('tip' in q.pieza)) * 1.0)
    rabo = lambda q: mez(mez(c['os'], c['negro'], (q.i % 2) * .8), c['rojo'], ((q.cara == 'abajo') & (q.c < -.3)) * 1.0)
    zanca = lambda q: mez(c['pata'], c['pata_os'], (q.j % 2 == 1) * .5)
    M, A, X, F = capa(pecho, .05), capa(ala, .03, tipo='liso'), capa(pico, .02, tipo='liso'), capa(rabo, .03, tipo='liso')
    cuerpo = P('body', (0, 18, 0), (-28, 0, 0), cajas=[BC(0, -2.25, -3, 4, 4.5, 2.75, M), BC(0, -2.4, -.5, 4.5, 4.75, 3.75, M), BC(0, -1.6, 2.75, 3.25, 3, 1.75, M)], hijos=[P('tail', (0, -.6, 3.75), (6, 0, 0), cajas=[BC(0, -.4, -.25, 2.5, .8, 6, F)])] + alas(2.3, -2.4, -2.4, 7, 4.25, A, cuerda=.82, grueso=.75, punta=1.2))
    cabeza = P('head', (0, 14.9, -1.75), cajas=[BC(0, -3.75, -2.25, 3.75, 4, 4, con_ojos(capa(rostro, .04), 'ave', t['ojo'], t['aro'], 1, 2)), BC(0, .1, -1.75, 3.25, 1.75, 3, capa(gola, .05)), BC(0, -3, -8, 2, 2, 6, X), BC(0, -2.75, -10.25, 1.75, 2, 2.5, X), BC(0, -1.75, -11, 1.5, 1.75, 1, X)],
               hijos=[P('jaw', (0, -1, -2), cajas=[BC(0, -.05, -8, 1.6, 1.1, 8, capa(lambda q: hx('b8443c') if q.cara == 'arriba' else pico_b(q), .02, tipo='liso'))])])
    return P('root', hijos=[cuerpo, cabeza] + patas_ave(1.2, 19.75, .6, (1.75, 1.75, 2), (.9, .9), (2, 2.75, .6), capa(c['vientre'], .1), zanca, c['pata_os'] * .6))
