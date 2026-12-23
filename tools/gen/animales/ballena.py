"""Ballena jorobada: brazos larguisimos, papada a rayas y verrugas en la cara."""
from animales.marino import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(lomo='38424e', cl='50606e', os='262e38', panza='eceae4', surco='b0b4b4', aleta='38424e', aleta_b='f2f0ea', bulto='5e6c78', barba='d8c89c', barba_os='a08c60', boca='a86a70', percebe='c8c8bc', ojo='1a1412', linea='12161c', mota='5a6874')
TIPOS = [{}, dict(lomo='3e4a58', cl='586a7a', aleta='f2f4f4', panza='f6f6f2', bulto='6a7a88'),
         dict(lomo='848c94', cl='a0a8ae', os='666e76', panza='b8bec2', surco='8a9298', aleta='767e86', aleta_b='b4babe', bulto='b0b4ae', mota='dcdcd4', percebe='f0ece0'),
         dict(lomo='eeece8', cl='fdfcfa', os='d0ccc6', panza='fffefa', surco='dcd8d2', aleta='f4f2ee', aleta_b='ffffff', bulto='dcd8d4', mota='dcd6d0', percebe='e4ddd0', ojo='7a3a40', linea='a8a09c')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def piel(q):
        V, L, S = desplegar(q); r = mez(c['lomo'], c['cl'], suave(ruido(q.X * .2, q.Y * .2, q.Z * .2, 5), .5, .75) * .7); r = mez(r, c['os'], suave(V, 6, 3) * .4); r = mez(r, c['mota'], (_h(q.i // 3, q.j // 3, 0 * q.i, 7) > .95) * .8)
        b = suave(V + 1.4 * np.sin(L * .4), 19, 20.5); g = (np.floor(np.where(q.cara == 'abajo', q.X * 2, V * 2)) % 3 == 0) & (L < 7); r = mez(r, c['panza'], b); return mez(r, c['surco'], b * g * .9)

    def rostro(q):
        r = mez(c['lomo'], c['cl'], suave(ruido(q.X * .25, q.Y * .25, q.Z * .25, 6), .5, .75) * .6); return mez(r, c['os'], ((q.cara != 'arriba') & (q.j >= q.h - 2)) * .55)

    def papada(q):
        if q.cara == 'arriba':
            return c['boca'] + 0 * q.X[..., None]
        k = np.floor(q.x * 2) if q.cara in ('abajo', 'frente') else q.j; r = mez(c['panza'], c['surco'], (k % 3 == 0) * .95); return mez(r, c['lomo'], suave(q.b, -.7, -1) * (q.cara != 'abajo') * .9)
    barbas = lambda q: mez(c['barba'], c['barba_os'], (q.i % 2 == 0) * .8)
    aleta = lambda q: mez(mez(c['aleta'], c['aleta_b'], (q.cara == 'abajo') * 1.0 + ((q.cara == 'frente') & ('fin' in q.pieza)) * .5), c['os'], (_h(q.i // 2, q.j // 2, 0 * q.i, 3) > .9) * .35)
    verruga = capa(c['bulto'], .1, tipo='cuero'); perc = capa(lambda q: mez(c['percebe'], c['os'], ((q.i + q.j) % 3 == 0) * .4), .08)
    M, R, F, J = capa(piel, .04, tipo='cuero'), capa(rostro, .04, tipo='cuero'), capa(aleta, .04, tipo='cuero'), capa(papada, .02, tipo='liso')
    nudos = [BC(x, -6.6, z, 1.5, 1, 1.5, verruga) for x, z in ((-5, -4), (5, -4.5), (-3, -8), (3, -8.5), (0, -6), (-6, -8.5), (6, -9), (0, -10.5))] + [BC(x, -5.4, z, 1.25, 1, 1.25, verruga) for x, z in ((-3, -13.5), (3, -13), (0, -14.8))]
    jaw = P('jaw', (0, 2, -.5), cajas=[BC(0, -.25, -12.5, 17.25, 7, 13, J), BC(0, 0, -16, 13, 5.25, 4, J), BC(-3, 4.4, -16.5, 1.5, 1.5, 1.5, perc), BC(3.4, 3.4, -16.5, 1.25, 1.25, 1.25, perc)])
    cabeza = P('head', (0, 0, -11.5), cajas=[BC(0, -5.75, -11.5, 16, 7.5, 12.25, ojos_l(R, t['ojo'], t['linea'], 9, 12)), BC(0, -4.6, -15.5, 11.5, 5.75, 4.5, R), BC(0, 1, -14, 12.5, 2.25, 12.5, capa(barbas, .02, tipo='liso'))] + nudos, hijos=[jaw])
    dorsal = P('dorsal', (0, -6.25, 9), (-12, 0, 0), cajas=[BC(0, -1.75, -2, 2.5, 2.5, 5, M), BC(0, -2.75, 0, 1.75, 1.5, 3, F)])
    return P('root', hijos=[P('body', (0, 14, 0), cajas=[BC(0, -7.5, -12, 19, 16.75, 13.5, M), BC(0, -6.75, 1.25, 16, 14, 10.5, M)], hijos=[cabeza, dorsal, cola(-.75, 11.5, (11.5, 10, 11), (6.5, 6.75, 10), (13, 6, 1.5), M, F, 22)] + aletas(8.75, 5, -9.5, 11, 7, 1.75, F, 24, 26, punta=(10, 5.5)))])
