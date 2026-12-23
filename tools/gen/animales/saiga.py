"""Saiga: un antílope con una aspiradora por nariz."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='c8a070', lomo='a8824e', claro='dcbc92', blanco='f6eedc', nariz='4a342a', trompa='c49c72', trompa_os='947048', cuerno='e0b070', cuerno_os='b07c3c', punta='6a4a26', pata='d8b88e', casco='2e241c', ojo='2a1810', linea='1a120c', ore='e8c8b0')
TIPOS = [{}, dict(piel='e4dccc', lomo='d0c4ae', claro='f2ecde', blanco='fbf8f0', trompa='dccdb8', trompa_os='b8a68c', pata='e8dece', cuerno='d8b484'), dict(piel='94704e', lomo='745436', claro='b08c66', blanco='e2d2b8', trompa='9a7654', trompa_os='6e5036', pata='a8845e', cuerno='c89a5c'), dict(piel='d8aa8a', lomo='bc8a6a', claro='eac8ae', blanco='fbeee2', trompa='d8a488', trompa_os='b07a5e', pata='e6c2a6', cuerno='f0d0a0', cuerno_os='c89a60')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q); r = mez(c['lomo'], c['piel'], suave(V + 1.2 * ruido(q.X * .5, 0, q.Z * .5, 3), 7, 10.5)); r = mez(r, c['claro'], (_h(q.i, q.j // 4, 0 * q.i, 6) > .76) * .6); r = mez(r, c['blanco'], (V > 14.5) * .95); return mez(r, c['blanco'], ((q.cara == 'detras') & (np.abs(q.X) < 1.6)) * .95)
    pierna = lambda q: mez(c['piel'], c['pata'], suave(q.Y, 14, 18))
    rostro = lambda q: mez(mez(c['lomo'], c['piel'], suave(q.y, -3, -1.4)), c['claro'], ((q.y > .6) | ((q.cara == 'frente') & (np.abs(q.x) > 1.2) & (q.y < -.9))) * .7)

    def trompa(q):       # hinchada, con arrugas de lado a lado
        r = mez(c['trompa'], c['trompa_os'], ((q.j % 3 == 2) & (_h(q.i // 2, q.j, 0 * q.i, 4) > .2)) * .85); return mez(r, c['claro'], ((q.cara == 'arriba') | (q.j == 0)) * .5)

    def boquilla(q):     # los dos agujeros miran hacia abajo y al frente
        r = trompa(q); x = np.abs(q.x)
        if q.cara == 'frente':
            r = mez(r, c['nariz'], ((x > .3) & (x < 1.3) & (q.b > -.25) & (q.b < .85)) * 1.0)
        return mez(r, c['nariz'], ((q.cara == 'abajo') & (x > .3)) * .9)
    pc, pp, R, Cu = capa(pelaje, .14, dientes=.6), capa(pierna, .06), capa(rostro, .07), capa(lambda q: mez(c['piel'], c['blanco'], ((q.cara == 'frente') | (q.b > .7)) * .85), .14, dientes=.7); T, B_ = capa(trompa, .05, tipo='cuero'), capa(boquilla, .04, tipo='cuero')
    asta = capa(lambda q: mez(c['cuerno'], c['cuerno_os'], (q.j % 3 == 0) * .85), .03, tipo='liso'); pun = capa(lambda q: mez(c['punta'], c['cuerno'], suave(q.b, -.2, .9)), .03, tipo='liso')

    def cuerno(n, s):
        return P(n, (s * 1.25, -2.9, -.4), (14, 0, s * 12), cajas=[BC(0, -3.6, -.55, 1.15, 4, 1.15, asta)], hijos=[P(n + '_mid', (0, -3.4, 0), (-20, 0, -s * 16), cajas=[BC(0, -3.1, -.5, 1, 3.4, 1, asta)], hijos=[P(n + '_tip', (0, -2.9, 0), (-22, 0, -s * 8), cajas=[BC(0, -2.1, -.35, .75, 2.4, .75, pun)])])])
    cuerpo = P('body', (0, 11, 0), cajas=[BC(0, -3.9, -6.25, 6.5, 8, 6.5, pc), BC(0, -3.6, 0, 6.25, 7.5, 6.25, pc)], hijos=[P('tail', (0, -2.6, 6), (20, 0, 0), cajas=[BC(0, -.2, -.4, 1.4, 2.75, .9, pc)])])
    ore = oreja(c['piel'], c['ore'], c['lomo'])
    nariz = P('trunk', (0, -1.4, -3.6), (14, 0, 0), cajas=[BC(0, -1.4, -3.75, 3.9, 3.6, 4.25, T)], hijos=[P('trunk_tip', (0, .6, -3.1), (24, 0, 0), cajas=[BC(0, -1.6, -1.75, 3.6, 4.4, 2.6, B_)])])
    cabeza = P('head', (0, -4.6, -.4), (-6, 0, 0), cajas=[BC(0, -3.1, -4, 4.6, 5, 5.25, con_ojos(R, 'manso', t['ojo'], t['linea'], 1, 1))], hijos=[nariz, P('jaw', (0, 1.1, -3), cajas=[BC(0, -.1, -2.6, 2.25, 1, 3, boca(c['blanco']))]), cuerno('right_horn', -1), cuerno('left_horn', 1)] + orejas(2.1, -1.9, .4, lambda l: [BC(0, -2.75, -.5, 1.75, 3, 1, ore)], 64, 8))
    nuca = P('neck', (0, 9.75, -5.4), (30, 0, 0), cajas=[BC(0, -5.25, -1.75, 3.9, 7, 4, Cu)], hijos=[cabeza])
    cas = capa(lambda q: mez(c['casco'], c['casco'] * .4, ((q.cara == 'frente') & (np.abs(q.a) < .3)) * 1.0), .04)
    del_ = lambda n, x: P(n, (x, 14, -4.6), cajas=[BC(0, -2.6, -1.5, 2.4, 5.5, 3.1, pc), BC(0, 2.75, -.8, 1.6, 6, 1.7, pp), BC(0, 8.5, -1.3, 2.1, 1.5, 2.4, cas)])
    tras = lambda n, x: P(n, (x, 14, 4.4), cajas=[BC(0, -3, -1.9, 2.6, 6, 4.2, pc), BC(0, 2.75, -.3, 1.6, 6, 1.7, pp), BC(0, 8.5, -.8, 2.1, 1.5, 2.4, cas)])
    return P('root', hijos=[cuerpo, nuca] + cuatro(del_, tras, 1.9, 1.75))
