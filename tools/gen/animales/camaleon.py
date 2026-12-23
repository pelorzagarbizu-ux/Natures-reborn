"""Camaleón: casco de vela, ojos torreta, manos de pinza y cola en caracol."""
from animales.reptil import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(verde='5aa83a', cl='86c858', os='35701f', turq='2fa09a', amar='e8c83a', naranja='e07a2a', vientre='c8d890', iris='d8982a', linea='14200c')
TIPOS = [{}, dict(verde='3a9ab0', cl='6ac8d0', os='1f6a80', turq='2fb8c8', amar='d84830', naranja='f08a30', vientre='a8d8c0', iris='e8a030'), dict(verde='8a9a4a', cl='b0b86a', os='5a6a30', turq='d0c898', amar='d8d098', naranja='b07a3a', vientre='d8d4a0', iris='c8a030'),
         dict(verde='8a6a3a', cl='b08a50', os='5a4224', turq='a88a5a', amar='c8a868', naranja='a85a2a', vientre='c8b080', iris='d8c040')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def piel(q):
        V, L, S = desplegar(q)
        r = mez(c['verde'], c['cl'], suave(ruido(q.X * .5, q.Y * .5, q.Z * .5, 5), .4, .65) * .7)
        if q.pieza == 'body':
            b = np.abs((L + 40 + .3 * (V - 16)) % 2.75 - 1.4); r = mez(r, c['amar'], ((b < .55) & (V > 13) & (V < 18.4)) * .9); r = mez(r, c['naranja'], ((b < .3) & (V > 14) & (V < 16.5)) * .9)
            r = mez(r, c['turq'], ((np.abs(V - 16.75) < .55) & (b > .8)) * .9); r = mez(r, c['vientre'], (V > 19) * .8)
        elif 'tail' in q.pieza:
            r = mez(r, c['os'], ((q.z + 40) % 1.6 < .55) * .6)
        else:
            r = mez(r, c['os'], ((q.Y + 40) % 1.75 < .5) * .5 * (q.pieza != 'head'))
        return esc(q, r, c['os'], c['cl'], 2, .2)

    def rostro(q):
        r = piel(q); r = mez(r, c['os'], ((q.cara in ('lado_a', 'lado_b')) & (np.abs(q.y - .9) < .25) & (q.z < -.5)) * .8)
        r = mez(r, c['turq'], ((q.y > .2) & (q.y < .7) & (q.cara != 'arriba')) * .5); return mez(r, c['linea'], ((q.cara == 'frente') & (((np.abs(q.y - 1) < .25) & (np.abs(q.x) < 1.5)) | ((np.abs(np.abs(q.x) - .5) < .25) & (np.abs(q.y + .25) < .25)))) * .75)

    def casco(q):
        return mez(piel(q), c['amar'], ((q.j < 1) | (q.c > .8)) * .8 + ((q.cara in ('lado_a', 'lado_b')) & ((q.i + q.j) % 4 == 0)) * .4)

    def torreta(q):
        if q.cara == 'frente':
            m = np.maximum(np.abs(q.a), np.abs(q.b)); return mez(mez(c['verde'], c['iris'], (m < .8) * 1.0), hx('0c0a08'), (m < .4) * 1.0) if q.w > 3 else c['iris']
        return mez(c['cl'], c['os'], ((q.c + 1) % .8 < .4) * .4)
    M, R = capa(piel, .03, tipo='cuero'), capa(rostro, .03, tipo='cuero')
    cresta = [BC(0, -4.6 + .28 * abs(i - 2), -3.4 + i * 1.45, .6, 1, .9, capa(mez(c['cl'], c['amar'], .6), .03)) for i in range(5)]
    cuerpo = P('body', (0, 16.5, 0), cajas=[BC(0, -3, -3.75, 3.25, 5.5, 3, M), BC(0, -3.9, -1.25, 3.75, 6.75, 3.5, M), BC(0, -3, 1.75, 3.1, 5.25, 2.25, M)] + cresta, hijos=[
        P('tail', (0, -.75, 3.5), (-24, 0, 0), cajas=[BC(0, -1, -.25, 1.75, 2, 3, M)], hijos=[P('tail_mid', (0, 0, 2.6), (-52, 0, 0), cajas=[BC(0, -.75, -.25, 1.4, 1.6, 2.75, M)], hijos=[
            P('tail_tip', (0, 0, 2.3), (-64, 0, 0), cajas=[BC(0, -.6, -.2, 1.1, 1.25, 2.1, M)], hijos=[P('tail_end', (0, 0, 1.8), (-78, 0, 0), cajas=[BC(0, -.5, -.2, .9, 1, 1.5, M), BC(0, -1.1, .5, .8, .9, .8, M)])])])])])
    torre = lambda n, s: P(n, (s * 1.7, -.9, -1.7), cajas=[BC(0, -1.1, -1.5, 2, 2, 2, capa(torreta, .02, tipo='liso'))])
    cabeza = P('head', (0, 14.75, -3.5), cajas=[BC(0, -2, -3, 3.6, 4, 3.5, R), BC(0, -.75, -4.25, 2.75, 2.6, 1.5, R), BC(0, -3.6, -1.75, 1.75, 2, 3, capa(casco, .03, tipo='cuero')), BC(0, -4.75, -.25, 1.1, 1.75, 2.1, capa(casco, .03, tipo='cuero'))],
               hijos=[torre('right_eye', -1), torre('left_eye', 1), P('jaw', (0, 1.6, -.75), cajas=[BC(0, 0, -3.25, 2.6, .9, 3.5, boca(c['vientre']))]), P('tongue', (0, 1.4, -3.75), cajas=[BC(0, -.35, -1.25, .75, .6, 1.25, capa(hx('d86a74'), .03, tipo='liso'))])])

    def mano(q):
        return mez(c['verde'], c['os'], ((q.cara in ('frente', 'arriba')) & (np.abs(q.x) < .3)) * .9)
    leg = lambda y0, z0: (lambda n, x: P(n, (x, y0, z0), cajas=[BC(np.sign(x) * .4, -.75, -.75, 1.4, 3.1, 1.6, M), BC(np.sign(x) * .6, 2, -.6, 1.1, 24 - y0 - 3, 1.25, M), BC(np.sign(x) * .6, 24 - y0 - 1.25, -1.25, 1.9, 1.25, 2.25, capa(mano, .03, tipo='cuero'))]))
    return P('root', hijos=[cuerpo, cabeza] + cuatro(leg(18.25, -2.75), leg(18.25, 2.5), 1.5, 1.5))
