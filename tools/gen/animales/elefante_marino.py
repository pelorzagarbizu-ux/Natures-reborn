"""Elefante marino: cuatro toneladas de grasa y una nariz que cuelga como un calcetín."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='8a7668', lomo='6c5a4e', arruga='54443a', claro='a89484', panza='b4a08c', trompa='947e70', nariz='3a2c28', aleta='54463c', cicatriz='d0a898', ojo='1c120e', linea='100a08')
TIPOS = [{}, dict(piel='a8805c', lomo='8a6444', arruga='6a4a30', claro='c49e78', panza='d0b08a', trompa='b08a68', aleta='6a4e38'), dict(piel='6a6a6e', lomo='505054', arruga='3a3a40', claro='88888e', panza='9a9a9c', trompa='767678', aleta='3e3e44'), dict(piel='d8ccb8', lomo='c0b29c', arruga='a49680', claro='ece2d2', panza='f0e8da', trompa='e0d2c0', aleta='b0a28c', nariz='8a6a60', cicatriz='e8b8a8')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def cuero(q):
        V, L, S = desplegar(q); r = mez(c['lomo'], c['piel'], suave(V + 2 * ruido(q.X * .3, 0, q.Z * .3, 3), 9, 14)); r = mez(r, c['claro'], suave(ruido(q.X * .3, q.Y * .3, q.Z * .3, 12), .56, .75) * .5)
        g = (L + 1.1 * np.sin(V * .5 + S * 2) + 60) % 3.4; r = mez(r, c['arruga'], ((g < .45) & (_h(np.floor((L + 60) / 3.4), np.floor(V / 2.5), S, 4) > .4)) * .55); r = mez(r, c['panza'], suave(V, 18.5, 21) * .7)
        return mez(r, c['cicatriz'], ((q.cara == 'frente') & (q.pieza == 'body') & (_h(q.i // 3, q.j, 0 * q.i, 7) > .82)) * .8)
    rostro = lambda q: mez(mez(c['lomo'], c['piel'], suave(q.y, -4, -1)), c['arruga'], ((q.cara == 'arriba') & (q.j % 4 == 0)) * .4)

    def napia(q):         # la nariz, con sus pliegues
        r = mez(c['trompa'], c['arruga'], ((q.cara != 'frente') & ((q.i if q.cara in ('lado_a', 'lado_b') else q.j) % 3 == 0)) * .5); return mez(r, c['nariz'], ((q.pieza == 'trunk_tip') & (q.cara == 'frente') & (np.abs(np.abs(q.x) - .8) < .4) & (q.b > -.1)) * 1.0)
    aleta = lambda q: mez(c['aleta'], c['piel'], suave(q.Y, 21, 17) * .7 + ((q.i % 4 == 0) & (q.cara in ('arriba', 'frente'))) * .3)
    pc, R, A, X_ = capa(cuero, .05, tipo='cuero'), capa(rostro, .05, tipo='cuero'), capa(aleta, .05, tipo='cuero'), capa(napia, .04, tipo='cuero')
    cuerpo = P('body', (0, 15.5, 0), cajas=[BC(0, -5.5, -8.5, 11.5, 12.5, 7, pc), BC(0, -6, -2, 13.25, 14, 7.75, pc), BC(0, -3.75, 5.25, 11.25, 11.75, 5, pc), BC(0, -.5, 9.75, 8, 8.25, 4, pc)], hijos=[P('tail', (0, 5.5, 13.25), cajas=[BC(0, -.6, -.5, 2, 1.25, 1.5, pc)])])
    trompa = P('trunk', (0, -2.4, -5.25), (8, 0, 0), cajas=[BC(0, -1, -3.1, 4.25, 3.25, 4.1, X_)], hijos=[P('trunk_tip', (0, .6, -2.5), (14, 0, 0), cajas=[BC(0, -.5, -2, 3.6, 5, 2.75, X_)])])
    cabeza = P('head', (0, 11.5, -7.75), cajas=[BC(0, -3.75, -2.75, 8.5, 8.25, 4.5, pc), BC(0, -4.25, -5.25, 7, 6.75, 5.5, con_ojos(R, 'chico', t['ojo'], t['linea'], 3, 2)), BC(0, -.25, -7, 5.25, 3, 2.5, capa(lambda q: mez(c['claro'], c['arruga'], ((q.i % 3 == 1) & (q.j % 3 == 1)) * .6), .04, tipo='cuero'))],
               hijos=[trompa, P('jaw', (0, 2.6, -1.75), cajas=[BC(0, -.2, -4.75, 4.5, 1.75, 5, boca(c['piel']))])])

    def del_(n, x):
        s = np.sign(x); return P(n, (x, 17, -4.5), cajas=[BC(s * .5, -2.5, -2.25, 2.75, 5.25, 4.5, pc), BC(s * 1.1, 2.25, -1.9, 2.1, 3.75, 3.75, A), BC(s * 2, 5.75, -2.75, 4.25, 1.25, 5, A)])

    def tras(n, x):
        s = np.sign(x); return P(n, (x, 20.5, 11.25), cajas=[BC(s * .2, -2, -2, 2.5, 3.25, 4, pc), BC(s * .4, 1, -.4, 2, 1.6, 3, A), BC(s * .75, 2.4, -.5, 2.75, 1.1, 6, A)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 5, 2.75))
