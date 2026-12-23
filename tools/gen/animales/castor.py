"""Castor: rechoncho, mofletes, paletas naranjas y cola de pala con escamas."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='784e32', lomo='54331f', claro='9a6e4a', panza='a07c56', pata='32261f', cola='36302b', cola_os='1d1916', nariz='14100e', ojo='1e120c', linea='100a08', diente='e89a34')
TIPOS = [{}, dict(piel='8a684c', lomo='64492f', claro='aa8866', panza='b09a78'), dict(piel='463022', lomo='2c1c13', claro='5e4432', panza='6a5240', pata='1c1512', cola='241e1a', cola_os='100d0b'), dict(piel='c49a5c', lomo='9a7038', claro='deba82', panza='e0c698', pata='54422f', cola='56422f', cola_os='352818')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V + 1.2 * ruido(q.X * .7, 0, q.Z * .7, 3), 13, 16)); r = mez(r, c['claro'], ((_h(q.i, (q.j + 2 * (q.i % 3)) // 4, S * 0, 6) > .82)) * .5)
        return mez(r, c['panza'], (suave(V, 19, 21) if q.pieza == 'body' else 0 * V) * .8)
    rostro = lambda q: mez(mez(c['lomo'], c['piel'], suave(q.y, -3, -1)), c['claro'], (q.y > .8) * .7)

    def escama(q):
        if q.cara in ('arriba', 'abajo'):
            f = np.floor(q.z / .9); return mez(c['cola'], c['cola_os'], (((q.z / .9) % 1 < .5) | (((q.x / 1.0 + .5 * (f % 2)) % 1) < .4)) * .75)
        return mez(c['cola'], c['cola_os'], .4)
    pc, R, N = capa(pelaje, .16, dientes=.8), capa(rostro, .08), capa(lambda q: mez(c['piel'], c['pata'], suave(q.Y, 20.5, 22)), .08)
    T = capa(escama, .03, tipo='liso')
    cuerpo = P('body', (0, 18, 0), cajas=[BC(0, -3.75, -6, 7.75, 7.5, 6, pc), BC(0, -4.75, -.5, 9, 9, 7, pc), BC(0, -5.25, .5, 6, .75, 4.5, pc)], hijos=[
        P('tail', (0, .5, 6), (-6, 0, 0), cajas=[BC(0, -1, -.5, 4, 2.5, 3, pc)], hijos=[P('tail_tip', (0, 0, 2), cajas=[BC(0, -.25, 0, 6.5, 1, 7.5, T), BC(0, -.25, 7.25, 4.5, 1, 1.25, T)])])])
    ore = oreja(c['lomo'], c['claro'], c['lomo'])
    cabeza = P('head', (0, 17, -6), cajas=[
        BC(0, -3.25, -4, 6.75, 6, 5, con_ojos(R, 'dulce', t['ojo'], t['linea'], 1, 3)), BC(-3.4, .25, -3, 1, 2.5, 3, capa(c['claro'], .12)), BC(3.4, .25, -3, 1, 2.5, 3, capa(c['claro'], .12)),
        BC(0, -.5, -5.75, 4, 2.75, 2.25, hocico(c['claro'], c['nariz'], c['linea'], 1, 1)), BC(0, 2, -5.5, 1.5, 1.5, .5, capa(lambda q: mez(hx(t['diente']), c['linea'], ((q.i == q.w // 2) & (q.cara == 'frente')) * .5), .02, tipo='liso')),
    ], hijos=orejas(2.6, -2.9, -1, lambda l: [BC(0, -1.25, -.5, 1.5, 1.75, 1, ore)], 16))
    del_ = lambda n, x: P(n, (x, 20, -4), cajas=[BC(0, -1.5, -1.25, 2.5, 3, 2.5, N), BC(0, 1.5, -1, 2, 1.5, 2, N), pie(4, 2.5, 3, -1.75, 1, c['pata'], c['pata'] * .5, 3)])
    tras = lambda n, x: P(n, (x, 20, 3.5), cajas=[BC(0, -2, -2, 3.25, 3.75, 4, pc), BC(0, 1.5, -1, 2.25, 1.5, 2.25, N), pie(4, 3.5, 4.25, -2.5, 1, c['pata'], c['pata'] * .5, 4)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 2.5, 3.1))
