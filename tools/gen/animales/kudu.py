"""Kudú: gris humo, rayas de tiza y dos sacacorchos en la cabeza."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='9c8a78', lomo='7c6a5a', claro='b8a896', blanco='f2ece0', crin='4a3a30', barba='d8ccb8', pata='c0a486', casco='241c18', nariz='2a1e1a', cuerno='5a4636', cuerno_os='3a2c22', punta='e8dcc4', ojo='1e120c', linea='140c08', ore='e0b8a4')
TIPOS = [{}, dict(piel='b07e54', lomo='8e6040', claro='c89c74', crin='5a3a26', pata='cca47c'), dict(piel='6a5e56', lomo='504640', claro='867a70', crin='2a2220', pata='9a8874', barba='a89c8c'), dict(piel='e6dccc', lomo='d2c6b2', claro='f4eee2', crin='b8a88e', barba='fffaf0', pata='f0e4d0', cuerno='a08a70', cuerno_os='7e6a54', blanco='ffffff', nariz='b88a7e', linea='6a5444')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):        # rayas finas de tiza que bajan por el costado
        V, L, S = desplegar(q); r = mez(c['lomo'], c['piel'], suave(V + 1.2 * ruido(q.X * .5, 0, q.Z * .5, 3), 3, 7)); r = mez(r, c['claro'], (_h(q.i, q.j // 4, 0 * q.i, 6) > .8) * .4 + suave(V, 11, 13) * .4)
        raya = (np.abs(((L + 20 + .5 * np.sin(V * .9)) % 2.5) - 1.25) < .27) & (V > 3.2) & (V < 9.5 + 2 * np.sin(np.floor((L + 20) / 2.5) * 2.1)) & (L > -5); return mez(r, c['blanco'], raya * .9)
    pierna = lambda q: mez(mez(c['piel'], c['pata'], suave(q.Y, 11, 15)), c['blanco'], ((q.Y > 21) & (q.Y < 22.2)) * .8)

    def rostro(q):
        x = np.abs(q.x); r = mez(c['lomo'], c['piel'], suave(q.y, -2.6, -1)); r = mez(r, c['blanco'], ((q.cara == 'frente') & (x > .3) & (x < 1.75) & (np.abs(q.y + 1.9 - .4 * x) < .36)) * 1.0); return mez(r, c['claro'], (q.y > 1) * .6)
    cuellin = lambda q: mez(mez(c['lomo'], c['piel'], suave(q.b, -1, -.3)), c['claro'], (_h(q.i, q.j // 4, 0 * q.i, 6) > .78) * .4)
    moro = lambda q: mez(c['piel'], c['blanco'], ((q.b > .2) | (q.cara == 'abajo')) * .85)
    pc, pp, R, Cu = capa(pelaje, .06), capa(pierna, .05), capa(rostro, .05), capa(cuellin, .06); Cr = capa(c['crin'], .14, dientes=1); Ba = capa(lambda q: mez(c['barba'], c['crin'], (q.i % 3 == 0) * .5), .2, dientes=1.4); As = capa(lambda q: mez(c['cuerno'], c['cuerno_os'], ((q.j + q.i) % 3 == 0) * .85), .03, tipo='liso'); Pu = capa(lambda q: mez(c['punta'], c['cuerno'], suave(q.b, -.4, .7)), .03, tipo='liso')

    def cuerno(n, s):     # helice: cada tramo tuerce hacia un lado
        g = P(n + '_tip', (0, -3.2, 0), (-10, 0, s * 44), cajas=[BC(0, -3.1, -.35, .7, 3.4, .7, Pu)])
        d = P(n + '_3', (0, -3.4, 0), (34, 0, -s * 8), cajas=[BC(0, -3.4, -.45, .95, 3.7, .95, As)], hijos=[g])
        m = P(n + '_2', (0, -3.4, 0), (22, 0, -s * 58), cajas=[BC(0, -3.6, -.55, 1.15, 3.9, 1.15, As)], hijos=[d])
        return P(n, (s * 1.1, -2.7, -.2), (-34, 0, s * 38), cajas=[BC(0, -3.6, -.65, 1.4, 4, 1.4, As)], hijos=[m])
    cuerpo = P('body', (0, 7.5, 0), cajas=[BC(0, -5, -7.5, 6.5, 8.75, 7.75, pc), BC(0, -4, -.25, 6.25, 7.75, 7.25, pc), BC(0, -6, -6.9, 1, 1.4, 13, Cr)], hijos=[P('tail', (0, -2.6, 6.75), (12, 0, 0), cajas=[BC(0, 0, -.4, 1.2, 5, .8, pc), BC(0, 4.6, -.5, 1.5, 1.75, 1.1, Cr)])])
    ore = oreja(c['piel'], c['ore'], c['lomo'])
    cabeza = P('head', (0, -7.4, -.3), (-8, 0, 0), cajas=[BC(0, -2.9, -3.75, 4, 4.4, 4.75, con_ojos(R, 'chico', t['ojo'], t['linea'], 1, 2)), BC(0, -1, -7, 2.75, 2.75, 3.6, hocico(moro, c['nariz'], c['linea'], 1, .75))], hijos=[P('jaw', (0, 1.4, -3), cajas=[BC(0, .1, -3.5, 2.1, .9, 3.9, boca(c['blanco'])), BC(0, .9, -3, .9, 1.4, 1.5, Ba)]), cuerno('right_horn', -1), cuerno('left_horn', 1)] + orejas(1.9, -1.9, .3, lambda l: [BC(0, -3.4, -.5, 2.25, 3.6, 1, ore)], 58, 14))
    nuca = P('neck', (0, 4.75, -6.4), (28, 0, 0), cajas=[BC(0, -8, -1.75, 3.1, 9.75, 3.9, Cu), BC(0, -8, 1.9, .9, 9, 1, Cr), BC(0, -5.5, -2.5, .9, 7.5, 1, Ba)], hijos=[cabeza])
    cas = capa(lambda q: mez(c['casco'], c['casco'] * .4, ((q.cara == 'frente') & (np.abs(q.a) < .3)) * 1.0), .04)
    del_ = lambda n, x: P(n, (x, 10.5, -5.5), cajas=[BC(0, -3, -1.6, 2.5, 7, 3.25, pc), BC(0, 3.75, -.8, 1.6, 8.5, 1.7, pp), BC(0, 12, -1.3, 2.1, 1.5, 2.4, cas)])
    tras = lambda n, x: P(n, (x, 10.5, 5.1), cajas=[BC(0, -3.4, -2, 2.75, 7.25, 4.4, pc), BC(0, 3.5, -.3, 1.6, 8.75, 1.7, pp), BC(0, 12, -.8, 2.1, 1.5, 2.4, cas)])
    return P('root', hijos=[cuerpo, nuca] + cuatro(del_, tras, 1.9, 1.75))
