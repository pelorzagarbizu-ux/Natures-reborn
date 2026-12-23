"""Perezoso: antifaz triste, sonrisa boba, brazos largos con garfios y musgo en el pelo."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='8b7d68', lomo='6a5e4c', claro='a89a80', musgo='7d8a5e', cara='e5dcc6', antifaz='4a382a', garra='d9cfb4', garra_os='8e8164', nariz='2a201a', ojo='3a2010', linea='140c08', melena='8b7d68')
TIPOS = [{}, dict(piel='a89a7c', lomo='86785c', claro='c4b698', musgo='a2a688', cara='efe4c8', antifaz='8a6e56', nariz='5a4636', melena='a89a7c'),
         dict(piel='7b7b60', lomo='56563f', claro='969676', musgo='5f8a48', cara='d6d6b8', antifaz='3a3424', melena='6a7a50'), dict(piel='6e5e4a', lomo='4a3e30', claro='8a7860', musgo='6a705a', cara='cbbf9f', antifaz='2a2018', melena='2a2018')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def pelaje(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(ruido(q.X * .5, q.Y * .2, q.Z * .5, 3), .25, .6)); r = mez(r, c['claro'], (_h(q.i, (q.j + 2 * (q.i % 3)) // 6, S * 0, 6) > .74) * .6)
        r = mez(r, c['musgo'], ((ruido(q.X * .35, q.Y * .35, q.Z * .35, 9) > .56) & (V < 17)) * .55)
        return mez(r, c['melena'], ((q.pieza == 'body') & (L < -2.5) & (V < 15)) * .8)

    def rostro(q):
        x = np.abs(q.x); r = mez(c['lomo'], c['piel'], .5)
        if q.cara == 'frente':
            r = mez(r, c['cara'], ((q.y > -2.3) & (x < 3)) * 1.0); r = mez(r, c['antifaz'], ((x > .7) & (x < 3) & (q.y > -1.6 + x * .1) & (q.y < .1 + .5 * (x > 1.6))) * 1.0)
        return mez(r, c['cara'], ((q.cara in ('lado_a', 'lado_b')) & (q.z < -2.8) & (q.y > -1.8)) * .8)

    def jeta(q):
        r = c['cara']; x = np.abs(q.x)
        if q.cara == 'frente':
            r = mez(r, c['nariz'], ((x < .8) & (q.b < -.1)) * 1.0); r = mez(r, c['linea'], (((np.abs(q.b - .55) < .2) & (x < 1)) | ((np.abs(q.b - .15) < .25) & (x > 1))) * .75)
        return r

    def mano(q):
        u = (q.cara in ('frente', 'arriba')) & (q.i % 2 == 0)
        return mez(c['garra'], c['garra_os'], u * .8)
    pc, R, G = capa(pelaje, .2, dientes=1.0), capa(rostro, .07), capa(mano, .03, tipo='liso')
    cuerpo = P('body', (0, 15.5, 0), cajas=[BC(0, -4, -6.75, 8, 8, 7, pc), BC(0, -4.25, 0, 8.5, 8.5, 6.5, pc)], hijos=[P('tail', (0, -1, 6.5), (-20, 0, 0), cajas=[BC(0, -.75, -.25, 2, 1.75, 1.5, pc)])])
    cabeza = P('head', (0, 13.5, -6.5), cajas=[BC(0, -3.5, -3.75, 6.5, 6.25, 4.75, con_ojos(R, 'chico', t['ojo'], t['linea'], 1, 3)), BC(0, 0, -4.75, 3.25, 2.25, 1.5, capa(jeta, .03)), BC(0, -4.25, -2.75, 5, 1, 3.5, pc)])
    del_ = lambda n, x: P(n, (x, 13.5, -4.25), cajas=[BC(0, -1.75, -1.75, 3.5, 6.25, 3.5, pc), BC(0, 4, -1.4, 3, 4.75, 3, pc), BC(0, 8.5, -2.75, 2.75, 2, 4, G)])
    tras = lambda n, x: P(n, (x, 15.5, 4.5), cajas=[BC(0, -2, -2, 3.5, 5.75, 4, pc), BC(0, 3.25, -1.4, 3, 3.5, 3, pc), BC(0, 6.5, -2.75, 2.75, 2, 4, G)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 4, 3.25))
