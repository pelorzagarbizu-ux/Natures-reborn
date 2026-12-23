"""Búfalo cafre: mole parda, casco de cuernos que une la frente, orejas caídas y morro húmedo."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401

HD = True
SEMILLA = [0]
REDONDEAR = False
BASE = dict(piel='3e3531', lomo='2c2522', claro='544842', barro='7c6650', pata='2a2320', casco='14110f', morro='1c1816', nariz='0c0a0a', ojo='3a2416', linea='0c0a09', cuerno='544c44', cuerno_cl='a89e8e')
TIPOS = [{}, dict(piel='9a502c', lomo='733820', claro='b46c42', barro='8a6a4c', pata='4a2618', morro='3a221a', cuerno='463a30', cuerno_cl='8a7860'), dict(piel='6a4d3a', lomo='4c3628', claro='846450', barro='92765a', pata='38281e', morro='2a1e18', cuerno='4e4338', cuerno_cl='9a8c78')]


def modelo():
    t, c = paleta(BASE, TIPOS, SEMILLA[0])

    def cuero(q):
        V, L, S = desplegar(q)
        r = mez(c['lomo'], c['piel'], suave(V + 1.5 * ruido(q.X * .4, 0, q.Z * .4, 3), 4, 9)); r = mez(r, c['claro'], ((_h(q.i, (q.j + 2 * (q.i % 3)) // 4, S * 0, 6) > .86)) * .5)
        return mez(r, c['barro'], ((ruido(q.X * .45, q.Y * .6, q.Z * .45, 9) > .64) & (V > 10)) * .4)
    pierna = lambda q: mez(c['piel'], c['pata'], suave(q.Y, 15, 19))
    rostro = lambda q: mez(c['lomo'], c['piel'], suave(q.y, -4, -1))

    def bezo(q):
        r = mez(c['morro'], c['piel'], suave(q.c, 0, 1) * .7); x = np.abs(q.x)
        return mez(r, c['nariz'], ((q.cara == 'frente') & ((np.abs(x - 1.6) < .7) & (q.b < -.1))) * 1.0 + ((q.cara == 'frente') & (q.b < -.6)) * .6)
    pc, pp, R, M = capa(cuero, .1), capa(pierna, .06), capa(rostro, .08), capa(bezo, .05)

    def boss(q):
        r = mez(c['cuerno'], c['cuerno_cl'], (ruido(q.X * 1.2, q.Y, q.Z * 1.2, 4) > .55) * .35)
        return mez(r, c['cuerno'] * .55, (np.abs(q.x) < .3) * .8)
    B1 = capa(boss, .06, tipo='cuero'); asta = capa(c['cuerno'], .05, tipo='liso'); punta = capa(lambda q: mez(c['cuerno_cl'], c['cuerno'], suave(q.b, -.7, .7)), .04, tipo='liso')

    def cuerno(n, s):       # baja junto a la oreja y se riza hacia arriba
        return P(n, (s * 3.6, -4.6, -2.5), (0, 0, s * 112), cajas=[BC(0, -5, -1.25, 2.5, 5.5, 2.5, asta)], hijos=[P(n + '_mid', (0, -4.6, 0), (0, 0, -s * 78), cajas=[BC(0, -4, -.9, 1.75, 4.5, 1.75, asta)], hijos=[P(n + '_tip', (0, -3.7, 0), (0, 0, -s * 52), cajas=[BC(0, -3, -.5, 1, 3.25, 1, punta)])])])
    ga, gr = capa('f4f2ec', .1), capa('8a7a5c', .05, tipo='liso')
    ga, gr = capa(hx('f4f2ec'), .1), capa(hx('d89a3c'), .04, tipo='liso')
    garza = P('bird', (1.5, -8, -3), cajas=[BC(0, -4, -2, 2.5, 2.5, 4, ga), BC(0, -3.75, 1.75, 1.75, 1.25, 1.5, ga), BC(0, -6.5, -2.5, 1.25, 3.25, 1.25, ga), BC(0, -8, -3, 1.75, 1.75, 2, ga), BC(0, -7.5, -5, .75, .75, 2.25, gr), BC(-.6, -1.75, -.25, .5, 2, .5, gr), BC(.6, -1.75, -.25, .5, 2, .5, gr)])
    cuerpo = P('body', (0, 10, 0), cajas=[BC(0, -6.5, -9.5, 13, 13.5, 9.5, pc), BC(0, -5.75, 0, 12.25, 12.5, 12, pc), BC(0, -8, -8, 8, 1.75, 9, pc)], hijos=[
        P('tail', (0, -4, 12), (14, 0, 0), cajas=[BC(0, 0, -.5, 1.25, 8.5, 1.25, pc), BC(0, 8, -.75, 2, 3.5, 2, capa(c['lomo'] * .6, .16))]), garza])
    ore = oreja(c['lomo'], c['claro'], c['lomo'])
    cabeza = P('head', (0, 9.5, -10.5), (16, 0, 0), cajas=[BC(0, -4.25, -6, 8, 8, 7.5, con_ojos(R, 'chico', t['ojo'], t['linea'], 4, 3)), BC(0, -.75, -11.5, 6.5, 4.75, 6, M), BC(0, -5.75, -6.5, 8.5, 2.5, 5.5, B1)],
               hijos=[P('jaw', (0, 3.5, -4), cajas=[BC(0, 0, -7, 5, 1.25, 7.5, boca(c['morro']))]), cuerno('right_horn', -1), cuerno('left_horn', 1)] + orejas(3.8, -1, 0, lambda l: [BC(0, -4, -.5, 2.75, 4.25, 1, ore)], 108))
    cas = capa(lambda q: mez(c['casco'], c['casco'] * .4, ((q.cara == 'frente') & (np.abs(q.a) < .25)) * 1.0), .04)
    del_ = lambda n, x: P(n, (x, 14, -6), cajas=[BC(0, -4, -2.75, 5, 8.5, 5.5, pc), BC(0, 4.5, -1.75, 3.5, 4, 3.5, pp), BC(0, 8, -2.25, 4, 2, 4.25, cas)])
    tras = lambda n, x: P(n, (x, 14, 8.5), cajas=[BC(0, -4, -3, 5, 8.5, 6, pc), BC(0, 4.5, -1.25, 3.5, 4, 3.5, pp), BC(0, 8, -1.75, 4, 2, 4.25, cas)])
    return P('root', hijos=[cuerpo, cabeza] + cuatro(del_, tras, 4, 3.8))
