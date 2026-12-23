"""Tejón de la miel: negro por abajo, manto plateado por arriba y uñas de excavadora."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(negro='1e1b1b', negro_cl='302c2c', manto='cac6be', manto_os='a29e96', borde='f2f0ea', nariz='0c0a0a', ojo='8a5a2a', linea='060404', garra='d0c8b6')
TIPOS = [{}, dict(manto='ece8e0', manto_os='cfcabf', borde='ffffff'), dict(manto='c8b48a', manto_os='a08c62', borde='e8dcb8', negro='2c2320', negro_cl='403530'),
         dict(manto='3a3533', manto_os='2a2625', borde='4a4441', negro='171414', negro_cl='242020', garra='a89c88')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q); lim = 17.2 + .7 * ruido(L * .7, S * 3, 0 * V, 3)
        r = mez(c['negro'], c['negro_cl'], (_h(q.i, (q.j + 2 * (q.i % 3)) // 4, S * 0, 6) > .78) * .7)
        m = mez(c['manto_os'], c['manto'], (_h(q.i, (q.j + 2 * (q.i % 3)) // 4, S * 0, 9) > .4) * .8)
        if q.pieza != 'body':
            return r
        r = mez(r, m, (V < lim) * 1.0)
        return mez(r, c['borde'], ((V >= lim - .5) & (V < lim + .1)) * .9)

    def rostro(q):
        r = mez(c['negro'], c['negro_cl'], (_h(q.i, q.j // 3, 0 * q.i, 6) > .8) * .6)
        r = mez(r, c['manto'], ((q.cara == 'arriba') | (q.y < -1.7)) * 1.0)
        return mez(r, c['borde'], ((q.cara != 'arriba') & (q.y >= -1.7) & (q.y < -1.2)) * .9)
    pc, R, N = capa(pelaje, .11, dientes=.3), capa(rostro, .05), capa(lambda q: mez(c['negro'], c['negro_cl'], (_h(q.i, q.j // 3, 0 * q.i, 6) > .78) * .7), .09)
    cuerpo = P('body', (0, 18, 0), cajas=[BC(0, -3, -6.5, 6.25, 5.75, 6.75, pc), BC(0, -3.25, 0, 6.75, 6.25, 7, pc)], hijos=[
        P('tail', (0, -2, 6.75), (38, 0, 0), cajas=[BC(0, -1, -.25, 2.1, 2.1, 3, capa(c['manto_os'], .13, dientes=.4))], hijos=[P('tail_tip', (0, 0, 2.5), (8, 0, 0), cajas=[BC(0, -.9, -.25, 1.9, 1.9, 3, capa(c['negro'], .16, dientes=.4))])])])
    cabeza = P('head', (0, 17, -6), cajas=[BC(0, -2.6, -4, 5.25, 4.75, 4.5, con_ojos(R, 'chico', t['ojo'], t['linea'], 1, 3)), BC(0, -.4, -6, 3.25, 2.5, 2.5, hocico(c['negro_cl'], c['nariz'], c['linea'], 1, .75, False)),
                                           BC(-2.8, -.75, -1.75, .5, 1.25, 1.25, N), BC(2.8, -.75, -1.75, .5, 1.25, 1.25, N)],
               hijos=[P('jaw', (0, 1.75, -3.25), cajas=[BC(0, .4, -2.4, 2.75, 1, 3, boca(c['negro']))])])
    del_ = lambda n, x: P(n, (x, 19.5, -4), cajas=[BC(0, -1.75, -1.25, 2.6, 3.5, 2.75, N), BC(0, 1.5, -1, 2.1, 2, 2.1, N), pie(4.5, 2.6, 3.4, -2.25, 1.25, c['negro'], c['negro'] * .5, 3, c['garra'])])
    tras = lambda n, x: P(n, (x, 19.5, 4.5), cajas=[BC(0, -2, -1.75, 2.8, 3.9, 3.5, N), BC(0, 1.5, -.9, 2.1, 2, 2.1, N), pie(4.5, 2.4, 3.25, -1.75, 1.25, c['negro'], c['negro'] * .5, 3, c['garra'])])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 2.3, 2.3))
