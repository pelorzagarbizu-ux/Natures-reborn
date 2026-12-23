"""Medusa: una lampara con flecos."""
from animales.artropodo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(camp='b4c2f6', cl='dce4ff', os='8496e4', borde='7a8ce0', anillo='f29ad0', brazo='f4bce0', brazo_os='d888c0', tent='96a8f0', raya='a0b0f0')
TIPOS = [{}, dict(camp='f0b450', cl='ffdc90', os='c87c28', borde='b8682a', anillo='d8602c', brazo='f49a50', brazo_os='c4602c', tent='d8743c', raya='a45220'), dict(camp='c4f0f4', cl='f0ffff', os='8cd4e0', borde='74c8dc', anillo='70bcf0', brazo='c0ecf8', brazo_os='8cd0e8', tent='94dcec', raya='a4e4ee'),
         dict(camp='d8304a', cl='fa6a78', os='8e1a30', borde='7a1428', anillo='ff9aa4', brazo='c0283f', brazo_os='801a2c', tent='94203a', raya='8e1a30')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0]); ray = SEMILLA[0] // 13 == 1

    def campana(q):
        x, z = q.X, q.Z; a = np.arctan2(z, x); d = np.sqrt(x ** 2 + z ** 2); r = mez(c['camp'], c['cl'], suave(ruido(x * .4, q.Y * .4, z * .4, 5), .45, .7) * .7); r = mez(r, c['cl'], suave(q.Y, 8, 5) * .5)
        r = mez(r, c['raya'], ((np.floor((a + 3.2) / (2 * np.pi) * 16) % 2 == 0) & (d > 2.4)) * (.8 if ray else .28)); r = mez(r, c['borde'], ((q.cara not in ('arriba', 'abajo')) & (q.j == q.h - 1)) * .9)
        if q.cara == 'arriba':       # cuatro herraduras que se transparentan
            u, v = np.abs(x) - 1.7, np.abs(z) - 1.7; e = np.sqrt(u ** 2 + v ** 2); r = mez(r, c['anillo'], ((e < 1.6) & (e > .7) & (d < 5)) * .9)
        return r

    def fleco(q):
        r = mez(c['borde'], c['cl'], (q.j == 0) * .5) + 0 * q.X[..., None]
        if q.cara in ('arriba', 'abajo'):
            return r, np.zeros(q.X.shape)
        return r, ((q.j < q.h - 1 - (q.i // 2 % 2) * 1) & True).astype(float)

    def encaje(q):
        r = mez(c['brazo'], c['brazo_os'], ((q.i + q.j) % 3 == 0) * .6 + (q.i % q.w == q.w // 2) * .5) + 0 * q.X[..., None]
        return r, (1.0 - ((((q.i == 0) | (q.i == q.w - 1)) & (q.j % 3 == 1)))) * (1.0 if q.cara in ('frente', 'detras', 'lado_a', 'lado_b') else 0.0)
    M, F, E = capa(campana, .02, tipo='liso'), capa(lambda q: fleco(q)[0], .02), capa(lambda q: mez(c['tent'], c['cl'], (q.j % 4 == 0) * .5), .02, tipo='liso')
    falda = P('skirt', (0, 2.6, 0), cajas=[BC(0, 0, -5.9, 11.8, 1.75, 11.8, fleco)])
    orales = []
    for k in range(4):
        a = 90 * k + 45; r = math.radians(a); x, z = 1.4 * math.sin(r), 1.4 * math.cos(r)
        p = P('oralc%d' % k, (0, 3.9, 0), cajas=[BC(0, 0, -.25, 1.75, 3.75, .5, encaje)]); p = P('oralb%d' % k, (0, 3.9, 0), cajas=[BC(0, 0, -.25, 2.5, 4, .5, encaje)], hijos=[p]); orales.append(P('oral%d' % k, (x, 1.25, z), (0, a, 0), cajas=[BC(0, 0, -.25, 3, 4, .5, encaje), BC(0, 0, -1.4, .5, 4, 2.8, encaje)], hijos=[p]))
    tent = []
    for k in range(12):
        a = 30 * k; r = math.radians(a); x, z = 5.2 * math.sin(r), 5.2 * math.cos(r); tent.append(P('tent%d' % k, (x, 3, z), (0, a, 0), cajas=[BC(0, 0, -.25, .5, 4.75, .5, E)], hijos=[P('tentb%d' % k, (0, 4.75, 0), cajas=[BC(0, 0, -.25, .5, 4.75 + (k % 3), .5, E)])]))
    nucleo = P('head', (0, .75, 0), cajas=[BC(0, -.5, -2.25, 4.5, 2, 4.5, capa(lambda q: mez(c['anillo'], c['brazo'], (_h(q.i, q.j, 0 * q.i, 2) > .5) * .6), .04, tipo='liso'))])
    return P('root', hijos=[P('body', (0, 10.5, 0), cajas=[BC(0, -.5, -6, 12, 3.25, 12, M), BC(0, -2.75, -5, 10, 2.5, 10, M), BC(0, -4.25, -3.5, 7, 1.75, 7, M)], hijos=[falda, nucleo] + orales + tent)])
