"""Lémur: hociquito negro, ojos de fuego, antifaz y una cola anillada más larga que él."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='8a8682', lomo='7a6e64', claro='a4a09a', vientre='f0ece6', cara='f0ece6', antifaz='1a1616', gorro='4a443e', cola='f0ece6', anillo='1a1616', ore='f0ece6', mano='b4b0a8', nariz='100c0c', ojo='e88a1a', linea='120c0c')
TIPOS = [{}, dict(piel='f0ece4', lomo='e0d6c4', claro='fffaf0', vientre='fffaf0', cara='4a3a30', antifaz='2a1e18', gorro='7a4a2c', cola='f4efe6', anillo='f4efe6', ore='4a3a30', mano='e8e2d6', ojo='e0b030'),
         dict(piel='b8421e', lomo='96301a', claro='d0602e', vientre='30201c', cara='241a18', antifaz='100c0c', gorro='b0381c', cola='241816', anillo='241816', ore='b8421e', mano='1e1614', ojo='e0a030'),
         dict(piel='221e1e', lomo='141212', claro='3a3434', vientre='f4f0e8', cara='1c1818', antifaz='0a0808', gorro='141212', cola='201c1c', anillo='201c1c', ore='f4f0e8', mano='1a1616', ojo='e8b030')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0]); v = SEMILLA[0] // 13

    def pelaje(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V, 14.5, 17)); r = mez(r, c['claro'], (_h(q.i, (q.j + 2 * (q.i % 3)) // 4, S * 0, 6) > .78) * .5)
        if v == 3:
            r = mez(r, c['vientre'], ((L > -.5) & (L < 2.2)) * 1.0)
        return mez(r, c['vientre'], ((V > 18.4) & (q.pieza == 'body')) * .9)
    pierna = lambda q: mez(c['piel'], c['claro'], suave(q.Y, 18, 21) * .6)

    def rostro(q):
        x = np.abs(q.x); r = mez(c['cara'], c['gorro'], ((q.y < -2.1) | (q.cara == 'arriba')) * 1.0)
        if q.cara == 'frente':
            r = mez(r, c['antifaz'], ((x > .5) & (x < 2.35) & (q.y > -2) & (q.y < .4)) * 1.0)
        return mez(r, c['vientre'], ((v == 3) & (q.cara in ('lado_a', 'lado_b')) & (q.z > -1.6)) * .95)
    cola = lambda q: mez(c['cola'], c['anillo'], (((q.k_z if False else np.floor((q.z + 100) / 1.35)) % 2 == 0) | ((q.pieza == 'tail_tip') & (q.z > 3.4))) * 1.0)
    pc, pp, R, T = capa(pelaje, .13, dientes=.5), capa(pierna, .08), capa(rostro, .06), capa(cola, .16, dientes=.4)
    cuerpo = P('body', (0, 17, 0), (4, 0, 0), cajas=[BC(0, -2.5, -4.75, 4.25, 4.5, 5, pc), BC(0, -2.75, 0, 4.75, 5, 4.75, pc)], hijos=[
        P('tail', (0, -1.75, 4.25), (52, 0, 0), cajas=[BC(0, -1, -.25, 2, 2, 5.5, T)], hijos=[P('tail_mid', (0, 0, 5), (26, 0, 0), cajas=[BC(0, -1.15, -.25, 2.3, 2.3, 5.5, T)], hijos=[P('tail_tip', (0, 0, 5), (-46, 0, 0), cajas=[BC(0, -1.05, -.25, 2.1, 2.1, 5.25, T)])])])])
    ore = oreja(c['ore'], mez(c['ore'], hx('c08a80'), .45), c['ore'], .5, -.4)
    cabeza = P('head', (0, 14.75, -4.5), cajas=[BC(0, -3, -3.25, 4.75, 4.25, 4, con_ojos(R, 'chico', t['ojo'], t['linea'], 1, 2)), BC(0, -.6, -5.5, 2, 1.75, 2.5, hocico(c['cara'] if v == 0 else c['antifaz'], c['nariz'], c['linea'], .75, .75))],
               hijos=orejas(1.9, -2.6, -.6, lambda l: [BC(0, -2, -.5, 1.75, 2.25, 1, ore)], 28))
    H = lambda y, z: pie(y, 1.75, 2.5, z, 1, c['mano'], c['mano'] * .5, 3)
    del_ = lambda n, x: P(n, (x, 18, -3.25), cajas=[BC(0, -1.5, -1, 1.75, 3.75, 2.25, pc), BC(0, 2, -.75, 1.4, 3.25, 1.5, pp), H(6, -1.5)])
    tras = lambda n, x: P(n, (x, 17.5, 3), cajas=[BC(0, -1.75, -1.5, 2.1, 4.5, 3.25, pc), BC(0, 2.5, -.5, 1.4, 3.25, 1.5, pp), H(6.5, -1.25)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 1.5, 1.6))
