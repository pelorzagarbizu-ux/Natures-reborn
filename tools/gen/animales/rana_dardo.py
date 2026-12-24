"""Rana dardo: cuanto más bonita, menos se toca."""
from animales.reptil import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='1e6af0', cl='5aa4ff', os='123e9a', mota='0c1020', pata_='1450c8', vientre='3a86f4', ojo='0c0a0a', linea='060810', papo_='7ab8ff')
TIPOS = [{}, dict(piel='f8c81e', cl='ffe86a', os='b8860e', mota='141008', pata_='1a1410', vientre='f0b818', linea='100a04', papo_='fff0a0'), dict(piel='e8301e', cl='ff6e4a', os='9a1610', mota='7a1410', pata_='1e3a9a', vientre='f0503a', linea='1a0606', papo_='ff9a80'), dict(piel='7af0b8', cl='c4ffe0', os='3ab07a', mota='1a3a2c', pata_='48c890', vientre='a8f8d0', linea='0c2018', papo_='e0fff0')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def piel(q):          # brillante, con manchas negras de tinta
        V, L, S = desplegar(q); pt = '_leg' in q.pieza or q.pieza in ('shin', 'foot'); base = c['pata_'] if pt else c['piel']; r = mez(base, c['cl'], suave(ruido(q.X * .5, q.Y * .5, q.Z * .5, 5), .5, .7) * (.35 if pt else .6)); r = mez(r, c['cl'], ((q.cara not in ('arriba', 'abajo')) & (q.j == 0)) * .5)
        r = mez(r, c['mota'], manchas(q, 2.1, .36, 5, .95) * (V < 21.8) * ~((q.pieza == 'head') & np.array(q.cara == 'frente')) * (.95 if not pt else .7)); return mez(r, c['vientre'], suave(V, 21.6, 22.4) * (q.pieza in ('body', 'head')) * .8)

    def rostro(q):
        x = np.abs(q.x); r = piel(q); r = mez(r, c['linea'], ((q.cara not in ('arriba', 'abajo')) & (np.abs(q.y - .75) < .26)) * .7); return mez(r, c['linea'], ((q.cara == 'frente') & (np.abs(x - .75) < .26) & (np.abs(q.y + .5) < .26)) * .8)
    M_, R = capa(piel, .03, tipo='liso'), capa(rostro, .03, tipo='liso')

    def ojo(q):           # canica negra con un brillo
        r = np.broadcast_to(c['mota'], q.X.shape + (3,)).astype(float); r = mez(r, c['cl'], (q.cara == 'arriba') * .85) if q.cara == 'arriba' else r; return mez(r, hx('ffffff'), ((q.cara == 'frente') & (q.i == (1 if np.mean(q.X) > 0 else q.w - 2)) & (q.j == 1)) * 1.0) if q.cara == 'frente' else r
    O = capa(ojo, .02, tipo='liso')
    cuerpo = P('body', (0, 20.25, 0), (-14, 0, 0), cajas=[BC(0, -1.9, -2.6, 4.5, 4, 3.4, M_), BC(0, -1.75, .4, 3.75, 3.6, 3, M_), BC(0, -2.4, -1.6, 2.5, .75, 3.5, M_)])
    cabeza = P('head', (0, 19, -2.1), cajas=[BC(0, -1.6, -3, 4.75, 3, 3.6, R), BC(-1.75, -2.6, -2.4, 1.9, 2, 2, O), BC(1.75, -2.6, -2.4, 1.9, 2, 2, O)], hijos=[P('jaw', (0, 1.2, -.25), cajas=[BC(0, -.05, -2.5, 4.4, 1, 2.75, boca(c['vientre']))]), P('throat', (0, 1.3, -1), cajas=[BC(0, -.75, -1.5, 3, 1.6, 2.25, capa(c['papo_'], .03, tipo='liso'))])])

    def del_(n, x):
        s = np.sign(x)
        return P(n, (x, 20.75, -1.75), cajas=[BC(s * .3, -.75, -.75, 1.2, 1.75, 1.5, M_), BC(s * .6, .75, -.55, .9, 1.75, 1.1, M_), pie_en(s * .8, 3.25, 1.9, 1.9, -1.4, .6, piel, c['pata_'], 4, c['cl'])])

    def tras(n, x):
        s = np.sign(x)
        return P(n, (x, 20.5, 2), cajas=[BC(s * .5, -1.1, -2.6, 1.7, 2.3, 3.9, M_), BC(s * .9, 1, -1.75, 1.6, 1.9, 2.75, M_), pie_en(s * 1.25, 3.5, 2.1, 3.9, -3.2, .7, piel, c['pata_'], 5, c['cl'])])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 1.8, 1.8))
