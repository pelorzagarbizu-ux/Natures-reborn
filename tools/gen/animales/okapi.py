"""Okapi: chocolate aterciopelado, patas de cebra, cara clara, orejones y lengua larga."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='4c281a', lomo='341a11', claro='66382a', blanco='f2ede0', negro='1f130e', cara='d8ccb8', morro='2c211d', casco='18110e', nariz='16100e', ojo='22140e', linea='120b08', lengua='4a4258', cuerno='5a3a28')
TIPOS = [{}, dict(piel='7e4227', lomo='5e2d18', claro='9a583a', negro='34190f', cara='e4d8c4', morro='423028', cuerno='7a4a30')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def rayas(q, base, fuerza):
        V, L, S = desplegar(q)
        return mez(base, c['blanco'], ((np.sin((q.Y + .5 * ruido(L * .5, V * .3, S * 5, 4)) * 2.6) > .05)) * fuerza)

    def pelaje(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V + ruido(q.X * .5, 0, q.Z * .5, 3), 6, 10)); r = mez(r, c['claro'], suave(V, 12, 15) * .4)
        if q.pieza.endswith('hind_leg'):
            return rayas(q, r, (q.Y > 11) * 1.0)
        if q.pieza.endswith('front_leg'):
            return rayas(q, r, (q.Y > 14) * 1.0)
        if q.pieza == 'body':
            r = rayas(q, r, ((L > 7.6 - .55 * np.clip(q.Y - 7, 0, 7)) & (q.Y > 8)) * 1.0)
        return r

    def pierna(q):
        r = rayas(q, c['negro'], ((q.Y > 16) & (q.Y < 18.2)) * 1.0)
        return mez(r, c['blanco'], ((q.Y >= 18) & (q.Y < 21.3)) * 1.0)
    cuello = lambda q: mez(c['piel'], c['lomo'], (q.cara == 'detras') * .8)

    def rostro(q):
        r = mez(c['lomo'], c['cara'], suave(q.y, -2.6, -1.4)); x = np.abs(q.x)
        return mez(r, c['lomo'], ((q.cara == 'frente') & (x < 1)) * .85)
    morro = lambda q: mez(c['morro'], c['cara'], suave(q.c, .5, 1) * .7)
    pc, pp, R, Cu = capa(pelaje, .05), capa(pierna, .04), capa(rostro, .05), capa(cuello, .06)
    cuerpo = P('body', (0, 9, 0), (-4, 0, 0), cajas=[BC(0, -4.75, -8, 7.75, 9.75, 8, pc), BC(0, -4.25, 0, 7.5, 8.5, 8.25, pc), BC(0, -5.5, -7.25, 5, 1, 6, pc)], hijos=[P('tail', (0, -3, 8), (18, 0, 0), cajas=[BC(0, -.25, -.5, 1, 5.5, 1, pc), BC(0, 5, -.75, 1.75, 2.75, 1.5, capa(c['negro'], .14))])])
    ore = oreja(c['lomo'], mez(c['cara'], hx('c89c88'), .3), c['negro'])
    cabeza = P('head', (0, -9.5, 0), (-28, 0, 0), cajas=[BC(0, -3.25, -4, 5.5, 5.25, 5.75, con_ojos(R, 'chico', t['ojo'], t['linea'], 2, 1)), BC(0, -1, -8.75, 3.75, 3, 5.25, hocico(morro, c['nariz'], c['linea'], 1.25, 1))],
               hijos=orejas(2.3, -2.3, .4, lambda l: [BC(0, -4.75, -.5, 2.75, 5, 1, ore)], 46, 10) + [
        P('ossicones', (0, -2.8, -1.5), (-14, 0, 0), cajas=[BC(-1.4, -2.75, -.5, 1, 3, 1, capa(lambda q: mez(c['cuerno'], c['negro'], (q.b < -.4) * .9), .1)), BC(1.4, -2.75, -.5, 1, 3, 1, capa(lambda q: mez(c['cuerno'], c['negro'], (q.b < -.4) * .9), .1))]),
        P('tongue', (0, 1.25, -8), cajas=[BC(0, 0, -3.5, 1, .5, 4, capa(c['lengua'], .03, tipo='liso'))])])
    nuca = P('neck', (0, 8, -6.5), (32, 0, 0), cajas=[BC(0, -10, -2.25, 4, 12.5, 4.75, Cu), BC(0, -5, -2.75, 5, 7.5, 6, Cu)], hijos=[cabeza])
    cas = capa(lambda q: mez(c['casco'], c['casco'] * .4, ((q.cara == 'frente') & (np.abs(q.a) < .25)) * 1.0), .04)
    del_ = lambda n, x: P(n, (x, 12, -6), cajas=[BC(0, -3, -1.75, 3, 7.5, 3.75, pc), BC(0, 4, -1.1, 2.25, 6.25, 2.25, pp), BC(0, 10, -1.6, 2.75, 2, 3.25, cas)])
    tras = lambda n, x: P(n, (x, 12, 6), cajas=[BC(0, -3.5, -2.25, 3.5, 8, 4.75, pc), BC(0, 4, -.5, 2.25, 6.25, 2.25, pp), BC(0, 10, -1, 2.75, 2, 3.25, cas)])
    return P('root', hijos=[cuerpo, nuca] + cuatro(del_, tras, 2.4, 2.35))
