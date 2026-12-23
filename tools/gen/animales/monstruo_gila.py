"""Monstruo de Gila: gordito de abalorios, manto negro y coral y cola de salchicha."""
from animales.reptil import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(lomo='1e1914', lomo2='352b20', vientre='3a2e22', mota='ec8a4c', ojo='6a4a2a', anillo='f0b080', linea='0a0808', garra='0e0c0a', lengua='4a3a5a')
TIPOS = [{}, dict(lomo='2e2116', lomo2='443220', mota='f4ae5e', anillo='f8c88c'), dict(lomo='161212', lomo2='282220', mota='de664e', anillo='ee8a68'), dict(lomo='3e342a', lomo2='544636', vientre='5a4a3a', mota='f4d880', anillo='f8e4a8')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def cuentas(q, r):
        i = q.i + (q.j // 1 % 2); return mez(mez(r, r * .72, ((i + q.j) % 2 == 0) * .55), np.minimum(r * 1.25 + 8, 255), (_h(q.i, q.j, 0 * q.i, 7) > .85) * .5)

    def piel(q):
        V, L, S = desplegar(q)
        n = ruido(q.X * .42 + 9, V * .5, L * .42, 8); r = mez(c['lomo'], c['lomo2'], (_h(q.i, q.j, 0 * q.i, 3) > .7) * .5)
        if 'tail' in q.pieza:
            r = mez(r, c['mota'], ((np.abs((q.z + 40) % 3 - 1.5) < .8) & (n > .3)) * 1.0)
        elif q.pieza in ('body', 'neck'):
            r = mez(r, c['mota'], (np.abs(n - .52) < .11) * 1.0); r = mez(r, c['anillo'], (np.abs(n - .52) < .035) * .8)
        else:
            r = mez(r, c['mota'], (n > .56) * .9 * (q.Y < 22.5))
        return cuentas(q, r)

    def rostro(q):
        r = piel(q); return mez(r, cuentas(q, c['mota'] + 0 * q.X[..., None]), ((q.z > -1.2) & (q.y < .6) & (q.cara != 'frente')) * .9)

    def morro(q):
        return mez(cuentas(q, c['lomo'] + 0 * q.X[..., None]), c['mota'], ((q.cara == 'frente') & (((np.abs(np.abs(q.x) - .75) < .26) & (q.j == 0)))) * .6 + ((q.j == q.h - 1) & (q.cara != 'arriba')) * .45)
    M, R, H = capa(piel, .02, tipo='liso'), capa(rostro, .02, tipo='liso'), capa(morro, .02, tipo='liso')
    cuerpo = P('body', (0, 20, 0), cajas=[BC(0, -1.75, -4.75, 5, 3.9, 4, M), BC(0, -2.1, -1.1, 6.1, 4.6, 4.1, M), BC(0, -1.75, 2.75, 5, 3.9, 2.6, M)], hijos=[
        P('tail', (0, .2, 5), (-5, 0, 0), cajas=[BC(0, -1.5, -.4, 3.75, 3.25, 3.75, M)], hijos=[P('tail_tip', (0, .2, 3.1), cajas=[BC(0, -1.4, -.25, 3.4, 3, 3, M), BC(0, -1, 2.5, 2.25, 2.1, 1.25, M)])])])
    L_ = capa(c['lengua'], .02, tipo='liso')
    cabeza = P('head', (0, 19.5, -4.5), cajas=[BC(0, -1.75, -3.25, 4.75, 3.25, 3.75, con_ojos(R, 'chico', t['ojo'], t['anillo'], 1, 1)), BC(0, .1, -4.6, 3.9, 1.5, 1.75, H)], hijos=[P('jaw', (0, 1.4, -.5), cajas=[BC(0, -.1, -4, 3.75, .9, 4.1, boca(c['lomo']))]), P('tongue', (0, 1.1, -4.5), cajas=[BC(0, 0, -1.25, .5, .25, 1.75, L_)])])
    D, T = pata(piel, c['lomo2'], c['garra'], 1.7, 1.1, 2.5, 2.25), pata(piel, c['lomo2'], c['garra'], 1.8, 1.1, 2.6, 2.4)
    return P('root', hijos=[cuerpo, cabeza] + patas((D, 2.2, 20.75, -3), (T, 2.2, 20.75, 3.25)))
