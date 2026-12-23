"""Salangana: alas de guadana, boca de rana y casi nada de pico."""
from animales.ave import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(dorso='4a3d38', cl='6a5a52', os='2e2522', vientre='9a8c7e', vientre_os='786a5e', gola='b8aa9a', rabadilla='6a5a50', ala='352b28', ala_os='1e1816', pico='1a1614', pata='6a5048', ojo='2a1a14', linea='140e0c')
TIPOS = [{}, dict(dorso='64503e', cl='86705a', os='42342a', vientre='b4a490', vientre_os='908070', gola='cabfae', rabadilla='e0d8ca', ala='4a3a2e', ala_os='2c221a'),
         dict(dorso='35302f', cl='4a5852', os='1c1918', vientre='716860', vientre_os='544c46', gola='827a72', rabadilla='4e4844', ala='242020', ala_os='121010'),
         dict(dorso='76706c', cl='969490', os='524c48', vientre='cac2b6', vientre_os='a69e92', gola='e4dcd0', rabadilla='c4bcb0', ala='56504c', ala_os='343030')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])
    dorso = lambda q: plumas(q, mez(c['dorso'], c['cl'], (_h(q.i // 2, q.j // 2, 0 * q.i, 6) > .65) * .6), c['os'], c['cl'], 2, .5)
    pecho = lambda q: mez(mez(dorso(q), mez(c['vientre'], c['vientre_os'], (_h(q.i, q.j // 2, 0 * q.i, 3) > .7) * .7), ((q.cara in ('abajo', 'frente')) | ((q.cara in ('lado_a', 'lado_b')) & (q.b > .2))) * 1.0), c['rabadilla'], ((q.cara == 'arriba') & (q.Z > 1.5)) * 1.0)
    rostro = lambda q: mez(dorso(q), c['gola'], (((q.cara in ('frente', 'lado_a', 'lado_b')) & (q.b > .35)) | (q.cara == 'abajo')) * 1.0)
    ala = lambda q: mez(dorso(q), remeras(q, c['ala'] + 0 * q.X[..., None], c['ala_os'], c['dorso']), ((q.b > .1) | ('tip' in q.pieza) | (q.c > .2)) * 1.0)
    M, A, F = capa(pecho, .05), capa(ala, .02, tipo='liso'), capa(lambda q: mez(c['ala'], c['ala_os'], (q.i % 2 == 0) * .6), .03, tipo='liso')
    cuerpo = P('body', (0, 20.4, 0), (-30, 0, 0), cajas=[BC(0, -1.6, -2.5, 3.25, 3.4, 2.5, M), BC(0, -1.6, -.25, 3.4, 3.4, 2.75, M), BC(0, -1.1, 2.25, 2.5, 2.4, 1.25, M)], hijos=[P('tail', (0, -.4, 3.1), (6, 0, 0), cajas=[BC(-.9, -.3, -.25, 1.25, .6, 3, F), BC(.9, -.3, -.25, 1.25, .6, 3, F)])] + alas(1.75, -1.5, -1.75, 7.25, 2.75, A, cuerda=.82, grueso=.6, punta=1.35))
    cabeza = P('head', (0, 18.4, -1.6), cajas=[BC(0, -2.75, -2, 3.5, 3.1, 3.25, con_ojos(capa(rostro, .04), 'ave', t['ojo'], t['linea'], 1, 1)), BC(0, -.75, -2.6, 1, .5, .75, capa(c['pico'], .02, tipo='liso'))], hijos=[P('jaw', (0, -.2, -1.6), cajas=[BC(0, -.05, -.75, 2.4, .5, 1.75, boca(c['gola']))])])
    return P('root', hijos=[cuerpo, cabeza] + patas_ave(.8, 21.9, .6, (1.25, 1, 1.25), (.6, .6), (1.25, 1.5, .5), M, c['pata']))
