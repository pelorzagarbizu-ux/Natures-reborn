"""Piezas comunes de reptiles y anfibios: escamas, patas abiertas a los lados y ojos saltones."""
from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401


def esc(q, r, os_, cl, tam=2, f=.3):
    """Escamas al tresbolillo sobre el color r: junta oscura y alguna escama clara."""
    fila = q.j // tam; i = q.i + (fila % 2) * (tam // 2); o = 0 * q.i
    r = mez(r, os_, ((q.j % tam == tam - 1) | (i % tam == tam - 1)) * f)
    return mez(r, cl, ((_h(i // tam, fila, o, 7) > .74) & (q.j % tam != tam - 1)) * f * 1.4)


def manchas(q, tam, lim, semilla=3, jit=.8):
    """1 dentro de unas manchas redondas repartidas por el lomo."""
    V, L, S = desplegar(q)
    d, _, z = celdas(S * 5 + .5, V / tam + 40, L / tam + 40, semilla, jit)
    return (d < lim) * 1.0


def ojo_s(iris, linea, piel, parpado=None, pupila='100c0a'):
    """Ojo saltón de lagarto: solo por delante, con la pupila en rendija y el parpado encima."""
    I, K_, N, W = hx(iris), hx(linea), hx(pupila), hx('ffffff')

    def f(q):
        c = np.broadcast_to(piel(q) if callable(piel) else piel, q.X.shape + (3,)).astype(float)
        if q.cara != 'frente':
            return c
        x = (q.i if np.mean(q.X) > 0 else q.w - 1 - q.i)          # 0 junto al centro de la cara
        c = mez(I, I * .72, (q.j >= q.h - 1) * 1.0); c = mez(c, N, (x == q.w // 2) * 1.0 if q.w > 2 else (x == 1) * 1.0)
        c = mez(c, W, ((x == 0) & (q.j == 1)) * .9)
        return mez(c, parpado if parpado is not None else K_, (q.j == 0) * 1.0)
    return capa(f, .02, tipo='liso')


def pata(piel, dedo, garra, g=1.5, fuera=1.0, pie_l=2.6, pie_a=None, alto=.8, dedos=4, z0=0.0):
    """Pata de lagarto: el muslo sale hacia fuera y la cana baja hasta el suelo. Da una funcion (nombre, x, y, z)."""
    M = capa(piel, .05, tipo='cuero')

    def hacer(n, x, y, z):
        s = 1 if x > 0 else -1; H = 24 - y; m = H * .5
        return P(n, (x, y, z), cajas=[BC(s * fuera * .55, -g * .55, z0 - g * .6, g * 1.35 + fuera, m + g * .55 + .3, g * 1.2, M), BC(s * fuera, m - .2, z0 - g * .45, g, H - m - alto + .3, g * .9, M),
                                      pie_en(s * (fuera + .15), H, pie_a or g * 1.5, pie_l, z0 - pie_l + g * .5, alto, piel, dedo, dedos, garra)])
    return hacer


def pie_en(x, y, a, l, z, h, c, dedo, dedos, garra):
    b = pie(y, a, l, z, h, c, dedo, dedos, garra)
    b.origen = (b.origen[0] + x, b.origen[1], b.origen[2])
    return b


def patas(d, t):
    """d y t: (funcion de pata, x, y, z) de las de delante y las de atras."""
    return cuatro(lambda n, x: d[0](n, x, d[2], d[3]), lambda n, x: t[0](n, x, t[2], t[3]), d[1], t[1])


def dientes(r, q, diente, cada=3, fila=-1):
    """Dientes que asoman por el borde de abajo de la cara."""
    j = q.h + fila if fila < 0 else fila
    return mez(r, diente, ((q.cara in ('lado_a', 'lado_b', 'frente')) & (q.j == j) & (q.i % cada == 0)) * 1.0)
