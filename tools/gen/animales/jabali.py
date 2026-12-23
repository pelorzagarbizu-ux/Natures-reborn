"""Jabalí: cabeza en cuña, crin erizada en el lomo, jeta chata y colmillos. Los jabatos van a rayas."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
CRIA = [False]
BASE = dict(piel='6e5a48', lomo='463a30', claro='8c7660', crin='2c241e', pata='2e2620', jeta='5c4840', nariz='7c5c56', ojo='4a2c18', linea='1a1410', diente='ece2c8')
TIPOS = [{}, dict(piel='8a7864', lomo='5e5042', claro='a8947c', crin='43382c', pata='3e342a', jeta='6a564a'), dict(piel='3a3028', lomo='221c18', claro='524438', crin='110e0c', pata='1a1512', jeta='3e322c', nariz='5e4844')]


def cria(img, raiz):
    """Textura del jabato: canela con rayas crema de cabeza a cola."""
    import modelo as mo
    CRIA[0] = True; r = modelo(); tam = mo.repartir(r); t = escultor.textura(r, tam); CRIA[0] = False
    return t


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])
    if CRIA[0]:
        c.update(piel=hx('a07448'), lomo=hx('7c5632'), claro=hx('c09a6a'), crin=hx('5c4026'), pata=hx('7a5a3c'))

    def pelaje(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V + 1.4 * ruido(q.X * .6, 0, q.Z * .6, 3), 7, 11)); r = mez(r, c['claro'], ((_h(q.i, (q.j + 2 * (q.i % 3)) // 4, S * 0, 6) > .82) & (V > 6)) * .45)
        if CRIA[0]:
            return mez(r, hx('ecd6a4'), ((V % 3 < 1.1) & (V < 16)) * .9)
        return mez(r, c['pata'], suave(V, 16, 18.5) * .7)
    crin = lambda q: mez(c['crin'], c['claro'], (_h(q.i, q.j // 3, 0 * q.i, 8) > .84) * .4)
    pierna = lambda q: mez(c['piel'], c['pata'], suave(q.Y, 15.5, 19))

    def rostro(q):
        r = mez(c['lomo'], c['piel'], suave(q.y, -4, -1.5)); x = np.abs(q.x)
        return mez(r, c['claro'], (q.y > 1) * (q.cara != 'arriba') * .7)

    def jeta(q):
        if q.cara == 'frente':
            return mez(c['nariz'], c['linea'], ((np.abs(np.abs(q.x) - .9) < .45) & (np.abs(q.b) < .5)) * .9)
        return mez(mez(c['jeta'], c['piel'], suave(q.c, -.4, .9) * .8), c['nariz'], (q.c < -.75) * .9)
    pc, pp, R, C = capa(pelaje, .13, dientes=.8), capa(pierna, .06), capa(rostro, .08), capa(crin, .18, dientes=1.0)
    diente = capa(c['diente'], .03, tipo='liso')
    cuerpo = P('body', (0, 13, 1), cajas=[BC(0, -5, -8.5, 9.5, 10, 8.5, pc), BC(0, -4.5, -.5, 8.5, 9, 7.5, pc)], hijos=[
        P('mane', (0, -4.5, -4), cajas=[BC(0, -2.25, -5, 3, 2.5, 7, C), BC(0, -1, 1.5, 2, 1.5, 6, C)]),
        P('tail', (0, -2.5, 7), (12, 0, 0), cajas=[BC(0, 0, -.25, 1, 4.5, 1, pp), BC(0, 4, -.75, 1.75, 2.25, 1.75, C)])])
    ore = oreja(c['crin'], mez(c['nariz'], c['piel'], .4), c['lomo'])
    cabeza = P('head', (0, 11.5, -7.2), (12, 0, 0), cajas=[
        BC(0, -4, -5.5, 7.5, 7.5, 6.5, con_ojos(R, 'chico', t['ojo'], t['linea'], 2, 3)), BC(0, -1.25, -10.5, 4, 4.25, 5.5, capa(jeta, .05)), BC(0, -1.5, -11, 4.5, 3, 1.25, capa(jeta, .03)), BC(0, -5, -4.5, 2.5, 1.25, 5, C)
    ], hijos=orejas(2.7, -3.6, -1, lambda l: [BC(0, -3, -.5, 2.5, 3.25, 1, ore)], 22) + [
        P('jaw', (0, 3, -5), cajas=[BC(0, -.25, -4.5, 3, 1.25, 5, boca(c['jeta']))]),
        P('right_tusk', (-2.2, 2, -8.5), (-20, 0, -12), cajas=[BC(0, -1.75, -.5, .75, 2.25, .75, diente)]), P('left_tusk', (2.2, 2, -8.5), (-20, 0, 12), cajas=[BC(0, -1.75, -.5, .75, 2.25, .75, diente)])])
    cas = capa(lambda q: mez(c['crin'] * .7, c['crin'] * .3, ((q.cara == 'frente') & (np.abs(q.a) < .25)) * 1.0), .04)
    del_ = lambda n, x: P(n, (x, 17.5, -4.5), cajas=[BC(0, -3, -2, 3.5, 5, 4, pc), BC(0, 2, -1.25, 2.5, 3, 2.5, pp), BC(0, 5, -1.75, 2.75, 1.5, 3, cas)])
    tras = lambda n, x: P(n, (x, 17.5, 5.5), cajas=[BC(0, -3.5, -2.25, 3.5, 5.5, 4.75, pc), BC(0, 2, -.75, 2.5, 3, 2.5, pp), BC(0, 5, -1.25, 2.75, 1.5, 3, cas)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 2.8, 2.6))
