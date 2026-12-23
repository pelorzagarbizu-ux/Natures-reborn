"""Tejón: bajo y ancho, cara blanca con dos bandas negras, lomo plateado y uñas de cavador."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='94908a', lomo='78746e', claro='bab6ae', negro='232122', blanco='f2f0ea', nariz='121112', ojo='1c1412', linea='0c0a0a', garra='d8cfba')
TIPOS = [{}, dict(piel='b09876', lomo='947c5a', claro='d0b890', negro='44321f', blanco='f0e8d8', nariz='1c1410'), dict(piel='a28c78', lomo='846e5a', claro='c2ac94', negro='463630', blanco='e8e0d0', nariz='201814'), dict(piel='ba8462', lomo='9a6442', claro='d6a884', negro='48332a', blanco='eedecb', nariz='2a1812', garra='e0cdb0')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V + ruido(q.X * .7, 0, q.Z * .7, 3), 14, 16.5)); r = mez(r, c['claro'], ((_h(q.i, (q.j + 2 * (q.i % 3)) // 4, S * 0, 6) > .74)) * .65)
        return mez(r, c['negro'], ((V > 21) & (q.pieza == 'body')) * .95)

    def rostro(q):
        x = np.abs(q.x)
        if q.cara == 'abajo':
            return c['blanco']
        banda = ((x > .75) & (x < 2.1)) if q.cara in ('frente', 'arriba', 'detras') else ((q.y < -.1) & (q.y > -1.6))
        return mez(c['blanco'], c['negro'], banda * 1.0)
    morro = lambda q: mez(c['blanco'], c['negro'], ((q.cara in ('lado_a', 'lado_b')) & (q.b < -.2) & (q.c > -.3)) * .9)
    pc, R, N = capa(pelaje, .17, dientes=.7), capa(rostro, .04), capa(c['negro'], .1)
    cuerpo = P('body', (0, 19.5, 0), cajas=[BC(0, -3.25, -7.5, 7, 6, 7.5, pc), BC(0, -3.75, -.5, 8, 6.75, 8, pc), BC(0, -4.25, .5, 5.5, .75, 5, pc)], hijos=[
        P('tail', (0, -2, 7.5), (14, 0, 0), cajas=[BC(0, -.75, -.5, 2.5, 2.25, 3.5, pc)], hijos=[P('tail_tip', (0, 0, 3), (-6, 0, 0), cajas=[BC(0, -.75, -.25, 2, 1.75, 2, capa(c['blanco'], .16))])])])
    ore = oreja(c['negro'], c['blanco'], c['negro'])
    cabeza = P('head', (0, 19, -7.5), cajas=[BC(0, -2.75, -4.5, 5.75, 5, 5, con_ojos(R, 'chico', t['ojo'], t['linea'], 1, 3)), BC(0, -.75, -7.25, 3, 2.75, 3, hocico(morro, c['nariz'], c['linea'], 1, 1))],
               hijos=orejas(2.3, -2.3, -.8, lambda l: [BC(0, -1.25, -.5, 1.5, 1.5, 1, ore)], 20))
    del_ = lambda n, x: P(n, (x, 20.5, -5), cajas=[BC(0, -2, -1.25, 2.75, 3.25, 2.75, N), BC(0, 1.25, -1, 2.25, 1.5, 2.25, N), pie(3.5, 2.75, 3.25, -2, 1.25, c['negro'], c['negro'] * .5, 3, c['garra'])])
    tras = lambda n, x: P(n, (x, 20.5, 5), cajas=[BC(0, -2, -1.75, 3, 3.5, 3.75, N), BC(0, 1.25, -1, 2.25, 1.5, 2.25, N), pie(3.5, 2.75, 3.5, -1.75, 1.25, c['negro'], c['negro'] * .5, 3, c['garra'])])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 2.4, 2.6))
