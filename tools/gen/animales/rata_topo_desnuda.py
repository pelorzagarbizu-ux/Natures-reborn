"""Rata topo desnuda: salchicha rosa arrugada con dos paletones."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='e6b0a8', lomo='cc908c', claro='f4ccc4', arruga='b87474', diente='f4e8bc', diente_os='d8c488', ojo='1a1010', linea='6a3a3a', nariz='c87c7c', garra='f0dcd0')
TIPOS = [{}, dict(piel='bca4a4', lomo='9c8484', claro='d4c0c0', arruga='846a6a', nariz='947676'), dict(piel='e0c690', lomo='c0a26c', claro='f0dcb0', arruga='9a8052', nariz='b8945c'), dict(piel='d29490', lomo='b07070', claro='e4b0aa', arruga='905252', diente='e8d490')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def cuero(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V, 17.5, 20.5)); r = mez(r, c['claro'], suave(V, 21, 22.5) * .7)
        o = .4 * np.sin(V * 1.3 + S * 2); return mez(r, c['arruga'], ((np.abs((L + o) % 1.75 - .87) < .27) & (V < 21.5) & (_h(np.floor((L + o) / 1.75), 0 * q.i, 0 * q.i, 3) > .25)) * .5)

    def rostro(q):
        r = mez(c['lomo'], c['piel'], suave(q.y, -2, -.5)); return mez(r, c['arruga'], ((q.cara == 'arriba') & (q.j % 3 == 0)) * .4 + ((q.cara == 'frente') & (np.abs(q.x) < 1) & (q.y < -.9) & (q.j % 2 == 0)) * .35)
    dient = lambda q: mez(c['diente'], c['diente_os'], (q.b > .4) * .6)
    pc, R, D = capa(cuero, .05, tipo='cuero'), capa(rostro, .04, tipo='cuero'), capa(dient, .03, tipo='liso')
    cuerpo = P('body', (0, 20.25, 0), cajas=[BC(0, -1.9, -4.5, 3.75, 4, 4.75, pc), BC(0, -2.1, 0, 4.1, 4.25, 4.5, pc)], hijos=[P('tail', (0, .25, 4.25), (-14, 0, 0), cajas=[BC(0, -.5, -.25, 1, 1, 3, pc)], hijos=[P('tail_tip', (0, 0, 2.6), (10, 0, 0), cajas=[BC(0, -.35, -.25, .7, .7, 2.5, pc)])])])
    cabeza = P('head', (0, 19.75, -4.25), cajas=[BC(0, -2, -3, 3.75, 3.75, 3.5, con_ojos(R, 'chico', t['ojo'], t['linea'], 1, 1)), BC(0, -.4, -4, 2.75, 1.6, 1.25, hocico(c['piel'], c['nariz'], c['linea'], .75, .75, False)), BC(-.4, .75, -4.6, .6, 1.4, .6, D), BC(.4, .75, -4.6, .6, 1.4, .6, D)])
    H = lambda y, z: pie(y, 1.75, 2.1, z, .8, c['claro'], c['arruga'], 3, c['garra'])
    del_ = lambda n, x: P(n, (x, 21.25, -2.9), cajas=[BC(0, -1, -.75, 1.5, 2, 1.6, pc), BC(0, .8, -.6, 1.2, 1.25, 1.25, pc), H(2.75, -1.25)])
    tras = lambda n, x: P(n, (x, 21.25, 2.9), cajas=[BC(0, -1.1, -.9, 1.6, 2.1, 1.9, pc), BC(0, .8, -.6, 1.2, 1.25, 1.25, pc), H(2.75, -1.1)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 1.5, 1.6))
