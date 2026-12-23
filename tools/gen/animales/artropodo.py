"""Piezas comunes de los bichos con patas de insecto: cada pata son tres piezas encadenadas, cadera (gira a los lados), muslo y
cana, y la cana mide lo justo para que la punta toque el suelo."""
import math

from animales.sencillo import *  # noqa: F401,F403
from escultor import _h  # noqa: F401


def pata_art(clave, s, x, y, z, giro, muslo, sube, baja, grosor, mat, mat2=None, cuerpo_y=0.0, caja=None):
    """s: -1 derecha, 1 izquierda. giro: grados hacia atras (+). sube: grados que se levanta el muslo; baja: grados que cae la cana.
    cuerpo_y: altura del pivote de la pieza de la que cuelga."""
    g1, g2 = grosor if isinstance(grosor, tuple) else (grosor, grosor * .8)
    alto = 24 - cuerpo_y - y + muslo * math.sin(math.radians(sube)); cana = alto / math.sin(math.radians(baja))
    C_ = lambda l, g, m, e=0.0: B((-e if s > 0 else -l, -g / 2.0, -g / 2.0), (l + e, g, g), m)
    tib = P('tib_' + clave, (s * muslo, 0, 0), (0, 0, s * (sube + baja)), cajas=[C_(cana, g2, mat2 or mat, .2)])
    fem = P('fem_' + clave, (0, 0, 0), (0, 0, -s * sube), cajas=caja(s, muslo) if caja else [C_(muslo + g2 * .4, g1, mat)], hijos=[tib])
    return P('leg_' + clave, (s * x, y, z), (0, -s * giro, 0), hijos=[fem])


def patas_art(n, x, y, z0, paso, giros, muslo, sube, baja, grosor, mat, mat2=None, cuerpo_y=0.0):
    """n pares, de delante atras. Los parametros pueden ser listas."""
    f = lambda v, k: v[k] if isinstance(v, (list, tuple)) and not (v is grosor and len(v) == 2 and n != 2) else v
    return [pata_art('%s%d' % (l, k), s, f(x, k), y, z0 + paso * k, f(giros, k), f(muslo, k), f(sube, k), f(baja, k), grosor, mat, mat2, cuerpo_y) for l, s in (('r', -1), ('l', 1)) for k in range(n)]


def quitina(c, base, cl, os_, brillo=.5):
    """Caparazon liso: filo de luz arriba, motas y juntas oscuras."""
    def f(q):
        r = mez(c[base], c[cl], (_h(q.i // 2, q.j // 2, 0 * q.i, 6) > .68) * .5) + 0 * q.X[..., None]; r = mez(r, c[os_], (_h(q.i, q.j, 0 * q.i, 9) > .88) * .6)
        lado = q.cara not in ('arriba', 'abajo'); r = mez(r, c[cl], (lado & (q.j == 0)) * brillo); return mez(r, c[os_], (lado & (q.j == q.h - 1)) * .7 + (q.cara == 'abajo') * .5)
    return f
