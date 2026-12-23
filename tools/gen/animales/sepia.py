"""Sepia: una pantalla de colores con falda."""
from animales.artropodo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='b88a5a', cl='e2bc8a', os='7a5432', raya='5e3e26', vientre='f4e6d0', falda='e8d4b4', falda_os='c8a478', mancha='f8ecd4', ojo='e8c060', linea='1c100a', ventosa='fbf2e4')
TIPOS = [{}, dict(piel='c04a4a', cl='ec8a7a', os='7c2430', raya='5a1824', vientre='fbe0d8', falda='f8c8bc', falda_os='d88a80', mancha='fce4d0', ojo='f0d880'), dict(piel='5a7a8a', cl='94b8c0', os='34505e', raya='243a48', vientre='e4f0f0', falda='c4dce0', falda_os='8cb0b8', mancha='e8f8f4', ojo='f0e08a'), dict(piel='6a4a9a', cl='f0b83c', os='3a2464', raya='f8d85a', vientre='f8e8f4', falda='f0a0c8', falda_os='c85a94', mancha='f6e060', ojo='fbf0b0')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def manto(q):         # rayas de cebra onduladas por arriba
        r = mez(c['piel'], c['cl'], suave(ruido(q.X * .5, q.Y * .5, q.Z * .5, 5), .45, .7) * .6); r = mez(r, c['raya'], ((np.abs(((q.z + 1.1 * np.sin(q.x * 1.1)) * .55 + 20) % 1 - .5) < .17) & (q.cara != 'abajo') & (q.y < .8)) * .85); r = mez(r, c['mancha'], (_h(q.i // 2, q.j // 2, 0 * q.i, 9) > .92) * .8); return mez(r, c['vientre'], ((q.y > 1) | (q.cara == 'abajo')) * .9)
    volante = lambda q: (mez(c['falda'], c['falda_os'], ((q.j // 2) % 2 == 0) * .7), 1.0 * np.ones(q.X.shape))

    def brazo(q):
        r = mez(c['piel'], c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 3) > .55) * .6); r = mez(r, c['raya'], ((np.floor(q.z * 1.0) % 3 == 0) & (q.cara != 'abajo')) * .7); return mez(r, c['ventosa'], ((q.cara == 'abajo') & (np.floor(q.z * 1.5) % 2 == 0)) * 1.0)
    M, Z = capa(manto, .03, tipo='cuero'), capa(brazo, .03, tipo='liso'); O = dibujo(["KKKK", "WKKK", "IKKI", "KIIK"], dict(K=c['linea'], W=hx('ffffff'), I=c['ojo'])); base_ = capa(manto, .03, tipo='cuero')

    def cara(q):
        img, a = base_(q)
        if q.cara == 'frente':
            img = img.copy(); pega(img, O, 0, 0) if q.x.mean() < 0 else pega(img, O, q.w - 4, 0, espejo=True)
        return img, a
    brazos = []
    for k in range(8):
        x = (-1.4, -.5, .5, 1.4)[k % 4]; y = -.5 if k < 4 else .5
        brazos.append(P('arm%d' % k, (x, y, -2.9), (6 if k < 4 else 14, -x * 7, 0), cajas=[BC(0, -.45, -3, .95, .95, 3.4, Z)], hijos=[P('tip%d' % k, (0, 0, -2.8), (12, 0, 0), cajas=[BC(0, -.3, -2.6, .7, .7, 2.9, Z)])]))
    lat = lambda l, s: P(l + '_tentacle', (s * .5, .1, -2.4), cajas=[BC(0, -.25, -2.6, .55, .55, 8, Z)], hijos=[P(l + '_club', (0, 0, -2.4), cajas=[BC(0, -.2, 0, .45, .45, 5.4, Z), BC(0, -.35, -1.6, .9, .7, 1.8, Z)])])
    cabeza = P('head', (0, .1, -4.6), cajas=[BC(0, -1.6, -3, 3.6, 3.2, 3.5, M), BC(-2.3, -1.6, -3.4, 2, 2, 2.6, cara), BC(2.3, -1.6, -3.4, 2, 2, 2.6, cara)], hijos=brazos + [lat('right', -1), lat('left', 1)])
    al = lambda l, s: P(l + '_fin', (s * 2.4, .1, 0), cajas=[B((0 if s > 0 else -1.9, -.1, -4.25), (1.9, .2, 4.5), volante)], hijos=[P(l + '_fin_back', (0, 0, .25), cajas=[B((0 if s > 0 else -1.9, -.1, 0), (1.9, .2, 4.25), volante)])])
    return P('root', hijos=[P('body', (0, 20, 0), cajas=[BC(0, -1.9, -4.75, 5, 3.75, 5.25, M), BC(0, -2.1, .25, 5.4, 4, 3, M), BC(0, -1.5, 3, 3.9, 3, 2.25, M)], hijos=[cabeza, al('right', -1), al('left', 1)])])
