"""Tuátara: el abuelo de todos los lagartos, y tiene toda la prisa que tiene un abuelo."""
from animales.reptil import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='7a8060', cl='a4a884', os='525840', vientre='c8c4a0', mota='e0dcb4', espina='f0ecd4', espina_os='b8b08a', garra='3a3828', ojo='8a4a1e', linea='16140c')
TIPOS = [{}, dict(piel='8a6e50', cl='b89a76', os='5e4830', vientre='d8c4a0', mota='f0dcb4', espina='fcecd0', espina_os='c8a878'), dict(piel='5a6a6e', cl='86989c', os='3a464a', vientre='a8b4b0', mota='c8d8d4', espina='e0ecec', espina_os='98acac', ojo='c88a2a'), dict(piel='ece4c8', cl='fffaec', os='c8bc98', vientre='fffcf0', mota='ffffff', espina='ffffff', espina_os='dccfb0', garra='b8a888', ojo='c0405a', linea='7a6a50')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def piel(q):
        V, L, S = desplegar(q); r = mez(c['piel'], c['cl'], suave(ruido(q.X * .4, q.Y * .4, q.Z * .4, 5), .45, .7) * .7); r = esc(q, r, c['os'], c['cl'], 2, .35); r = mez(r, c['mota'], (_h(q.i, q.j, 0 * q.i, 14) > .92) * (V < 21.5) * .8); return mez(r, c['vientre'], suave(V, 21.6, 22.6) * ('leg' not in q.pieza and q.pieza not in ('shin', 'foot')) * .85)

    def rostro(q):
        r = piel(q); r = mez(r, c['cl'], ((q.cara == 'arriba') & (np.abs(q.a) > .6)) * .6); return mez(r, c['linea'], ((q.cara not in ('arriba', 'abajo')) & (q.j == q.h - 1)) * .55)

    def morro(q):
        r = mez(piel(q), c['cl'], .35); x = np.abs(q.x); return mez(r, c['linea'], ((q.cara == 'frente') & (np.abs(x - .75) < .26) & (q.j == 1)) * .85)
    M, R, H = capa(piel, .04, tipo='cuero'), capa(rostro, .04, tipo='cuero'), capa(morro, .04, tipo='cuero'); E_ = capa(lambda q: mez(c['espina'], c['espina_os'], suave(q.b, -.2, 1) * .8), .03, tipo='liso')
    esp = lambda y, z0, n, h, paso=1.3: [BC(0, y - h * (1 if i % 2 else .75), z0 + i * paso, .6, h + .5, .7, E_) for i in range(n)]
    tercer = BC(0, -2.35, -1.6, .5, .3, .5, capa(c['mota'], .02, tipo='liso'))
    papada = BC(0, 1.2, -1.75, 3.25, 1.5, 2.25, M)
    cuerpo = P('body', (0, 19.75, 0), cajas=[BC(0, -1.9, -4.75, 4.75, 4.3, 4.25, M), BC(0, -2.1, -.75, 5.5, 4.75, 4, M), BC(0, -1.7, 3, 4.5, 4, 2.4, M)] + esp(-2, -4.2, 7, 1.4), hijos=[
        P('tail', (0, .1, 5), (-6, 0, 0), cajas=[BC(0, -1.6, -.4, 3.4, 3.4, 4, M)] + esp(-1.5, .3, 3, .9), hijos=[P('tail_mid', (0, .2, 3.4), cajas=[BC(0, -1.25, -.25, 2.5, 2.6, 4, M)] + esp(-1.2, .3, 3, .75), hijos=[P('tail_tip', (0, .2, 3.6), cajas=[BC(0, -.9, -.25, 1.5, 1.75, 4.25, M)])])])])
    cabeza = P('head', (0, 18.75, -4.5), (4, 0, 0), cajas=[BC(0, -2.1, -3.25, 4.75, 3.6, 3.75, con_ojos(R, 'chico', t['ojo'], t['linea'], 1, 1)), BC(0, -.5, -4.75, 3.5, 1.9, 1.75, H), tercer, papada] + esp(-2, -.9, 2, 1.0), hijos=[P('jaw', (0, 1.25, -.5), cajas=[BC(0, 0, -4, 3.4, .9, 4, boca(c['vientre']))])])
    D, T = pata(piel, c['os'], c['garra'], 1.6, 1.2, 2.4, 2.25), pata(piel, c['os'], c['garra'], 1.75, 1.2, 2.6, 2.4)
    return P('root', hijos=[cuerpo, cabeza] + patas((D, 2, 20, -3), (T, 2.1, 20, 3.4)))
