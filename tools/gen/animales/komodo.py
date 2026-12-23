"""Dragón de Komodo: cota de malla gris, papada floja, lengua amarilla y cola de látigo."""
from animales.reptil import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='5e5a48', cl='8a8468', os='3c3a2e', vientre='8c8468', mancha='46432f', ojo='d0902a', linea='16120c', garra='1e1a14', lengua='e8c04a')
TIPOS = [{}, dict(piel='7a5a3c', cl='98744e', os='523c26', vientre='b09470', mancha='684a30', ojo='d8801c'), dict(piel='2e3128', cl='45493a', os='1a1c15', vientre='7a7456', mancha='d8c35a', ojo='caa42a', lengua='6a5a8a'),
         dict(piel='3f9a4a', cl='62bc66', os='26683a', vientre='9ccf8a', mancha='26683a', ojo='e8b020', garra='6a5a3a', lengua='d87a8a')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0]); v = SEMILLA[0] // 13

    def piel(q):
        V, L, S = desplegar(q)
        r = mez(c['piel'], c['cl'], suave(ruido(q.X * .3, q.Y * .3, q.Z * .3, 5), .4, .7) * .7); r = mez(r, c['vientre'], suave(V, 21.2, 22.6) * .9 * (q.pieza != 'foot'))
        if v == 2:
            r = mez(r, c['mancha'], manchas(q, 1.9, .3, 4, .4) * (V < 21.5))
        elif v == 3:
            r = mez(r, c['mancha'], ((np.abs((L + 50) % 3.5 - 1.75) < .5) & (V < 21.5)) * .8)
        else:
            r = mez(r, c['mancha'], manchas(q, 3, .42) * .6)
        return esc(q, r, c['os'], c['cl'])

    def rostro(q):
        r = piel(q); return mez(r, c['cl'], ((q.y > -.2) & (q.cara in ('frente', 'lado_a', 'lado_b'))) * .5)

    def morro(q):
        r = mez(piel(q), c['cl'], .35); x = np.abs(q.x); r = mez(r, c['linea'], ((q.cara == 'frente') & (np.abs(x - .75) < .26) & (q.j == 1)) * .9)
        return mez(r, c['os'], ((q.j == q.h - 1) & (q.cara in ('lado_a', 'lado_b', 'frente'))) * .8)
    M, R, H = capa(piel, .04, tipo='cuero'), capa(rostro, .04, tipo='cuero'), capa(morro, .03, tipo='cuero')
    papada = capa(lambda q: mez(c['vientre'], c['os'], (q.i % 3 == 0) * .4), .05, tipo='cuero')
    cuerpo = P('body', (0, 19.5, 0), cajas=[BC(0, -2, -6.5, 6, 4.5, 5, M), BC(0, -2.5, -2, 7, 5.25, 5.5, M), BC(0, -2, 3, 6, 4.5, 4, M)], hijos=[
        P('tail', (0, -.25, 6.5), (-4, 0, 0), cajas=[BC(0, -1.6, -.5, 4, 3.5, 6, M)], hijos=[P('tail_mid', (0, 0, 5), (0, 0, 0), cajas=[BC(0, -1.25, -.25, 2.75, 2.75, 6.25, M)], hijos=[P('tail_tip', (0, .1, 5.75), (0, 0, 0), cajas=[BC(0, -.9, -.25, 1.75, 2, 6, M)])])])])
    lengua = P('tongue', (0, 1.0, -7), cajas=[BC(0, 0, -2.5, .5, .25, 3, capa(c['lengua'], .02, tipo='liso')), BC(-.35, 0, -3.25, .3, .25, 1, capa(c['lengua'], .02, tipo='liso')), BC(.35, 0, -3.25, .3, .25, 1, capa(c['lengua'], .02, tipo='liso'))])
    cabeza = P('head', (0, 0, -3.75), (8, 0, 0), cajas=[BC(0, -1.75, -3.5, 4.75, 2.9, 4, R), BC(0, -1, -7, 3.6, 2.1, 4, H),
        BC(-1.75, -2.3, -3.6, 1.75, 1.75, 2, ojo_s(t['ojo'], t['linea'], piel, c['os'])), BC(1.75, -2.3, -3.6, 1.75, 1.75, 2, ojo_s(t['ojo'], t['linea'], piel, c['os']))],
        hijos=[P('jaw', (0, 1.1, -.5), cajas=[BC(0, -.1, -6, 3.4, 1, 6.25, boca(c['vientre']))]), lengua])
    cuello = P('neck', (0, 18.5, -6), (-6, 0, 0), cajas=[BC(0, -1.5, -4, 4.25, 3.5, 4.75, M), BC(0, 1.25, -3.75, 3, 1.4, 4, papada)], hijos=[cabeza])
    D, T = pata(piel, c['os'], c['garra'], 2, 1.4, 3.4, 2.75), pata(piel, c['os'], c['garra'], 2.3, 1.4, 3.6, 2.9)
    return P('root', hijos=[cuerpo, cuello] + patas((D, 2.6, 19.75, -4), (T, 2.5, 19.75, 4.5)))
