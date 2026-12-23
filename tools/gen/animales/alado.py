"""Alas de insecto: laminas finas pintadas por arriba y por abajo, recortadas con transparencia."""
from animales.artropodo import *  # noqa: F401,F403


def ovalo(q, s, cx, cz, a, b, giro):
    """Distancia al borde (1 = borde) y angulo dentro de un ovalo girado; s: lado del ala."""
    x, z = s * q.x - cx, q.z - cz; g = math.radians(giro); u, v = x * math.cos(g) + z * math.sin(g), -x * math.sin(g) + z * math.cos(g)
    return np.sqrt((u / a) ** 2 + (v / b) ** 2), np.arctan2(v / b, u / a), u, v


def lamina(pinta):
    """pinta(q) -> (color, dentro). Los cantos no se dibujan."""
    def f(q):
        if q.cara not in ('arriba', 'abajo'):
            return np.zeros(q.X.shape + (3,)), np.zeros(q.X.shape)
        r, d = pinta(q); return (r * .9 if q.cara == 'abajo' else r), d * 1.0
    return f


def ala(n, s, x, y, z, rot, w, z0, d, pinta, alto=.2):
    """s: -1 derecha. La lamina va de la bisagra (x) hacia fuera."""
    return P(n, (s * x, y, z), (rot[0], s * rot[1], s * rot[2]), cajas=[B((0 if s > 0 else -w, -alto / 2.0, z0), (w, alto, d), lamina(pinta))])
