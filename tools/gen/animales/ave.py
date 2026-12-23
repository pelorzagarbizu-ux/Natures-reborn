"""Piezas comunes de las aves: alas que se despliegan en dos tramos, patas finas de tres piezas y plumaje."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401


def alas(x, y, z, largo, alto, mat, punta=.9, grueso=.75, rot=(0, 0, 0), con_punta=True, cuerda=1.0):
    """Las dos alas, plegadas contra el cuerpo. El segundo tramo va escondido por dentro y sale al abrirlas."""
    out = []
    for n, s in (('right', -1), ('left', 1)):
        tip = []
        if con_punta:
            tip = [P(n + '_wing_tip', (0, alto - .1, 0), (0, 0, s * 178), cajas=[P_caja(s, .45, 0, .3, alto * punta, (largo - .5) * cuerda, mat)])]
        out.append(P(n + '_wing', (s * x, y, z), (rot[0], s * rot[1], s * -rot[2]), cajas=[P_caja(s, grueso, 0, 0, alto, largo, mat)], hijos=tip))
    return out


def P_caja(s, g, y, z, h, d, mat):
    return B((0 if s > 0 else -g, y, z), (g, h, d), mat)


def patas_ave(x, y, z, muslo, cana, pie_, mat_muslo, mat_pata, una=None):
    """muslo=(ancho, alto, fondo), cana=(ancho, fondo), pie_=(ancho, largo, alto). Dos patas articuladas en rodilla y tobillo."""
    H = 24 - y; w, h, d = muslo; a, f = cana; pa, pl, ph = pie_

    def dedos(q):
        r = mat_pata(q) if callable(mat_pata) else np.broadcast_to(mat_pata, q.X.shape + (3,)).astype(float)
        if una is not None:
            r = mez(r, una, ((q.cara == 'frente') | ((q.cara == 'arriba') & (q.c < -.75))) * (q.i % 2 == 0) * .9)
        return mez(r, r * .7, ((q.cara == 'arriba') & (q.i % 2 == 1) & (q.c < .3)) * .6)

    def una_(n, x):
        return P(n, (x, y, z), cajas=[BC(0, -.5, -d / 2.0, w, h + .5, d, mat_muslo), BC(0, h, -f / 2.0, a, H - h - ph, f, capa(mat_pata, .04, tipo='liso')), BC(0, H - ph, -pl + f / 2.0 + .6, pa, ph, pl, capa(dedos, .03, tipo='liso'))])
    return [articular(una_('right_hind_leg', -x)), articular(una_('left_hind_leg', x))]


def plumas(q, r, os_, cl, tam=2, f=.35):
    """Plumitas en escama: filo claro y sombra debajo."""
    fila = q.j // tam; i = q.i + (fila % 2) * (tam // 2); o = 0 * q.i
    r = mez(r, os_, ((q.j % tam == 0) & (_h(i // tam, fila, o, 4) > .35)) * f); return mez(r, cl, ((q.j % tam == tam - 1) & (_h(i // tam, fila, o, 9) > .6)) * f * 1.2)


def remeras(q, r, os_, cl):
    """Plumas largas del ala: rayas que siguen el largo del ala."""
    if q.cara in ('lado_a', 'lado_b', 'detras'):
        r = mez(r, os_, (q.j % 2 == 1) * .45); return mez(r, cl, ((q.j % 2 == 0) & (_h(q.i // 3, q.j, 0 * q.i, 6) > .6)) * .4)
    return r
