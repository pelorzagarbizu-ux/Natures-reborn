"""Modelos pintados "en el espacio": cada píxel pregunta su color según el punto del animal que ocupa,
así el dibujo da la vuelta al cuerpo sin cortarse (lo usan la cebra nueva y el búfalo)."""
import numpy as np

from modelo import C, P, _rot
from comun import liso, hx


def tope(v, a=0.0, b=1.0):
    return max(a, min(b, v))


def esquinas(c):
    g = c.inflar
    x0, y0, z0 = (o - g for o in c.origen)
    x1, y1, z1 = (o + t + g for o, t in zip(c.origen, c.tam))
    return {
        'frente': [(x1, y0, z0), (x0, y0, z0), (x0, y1, z0)],
        'detras': [(x0, y0, z1), (x1, y0, z1), (x0, y1, z1)],
        'lado_a': [(x1, y0, z1), (x1, y0, z0), (x1, y1, z1)],
        'lado_b': [(x0, y0, z0), (x0, y0, z1), (x0, y1, z0)],
        'arriba': [(x1, y0, z1), (x0, y0, z1), (x1, y0, z0)],
        'abajo': [(x1, y1, z0), (x0, y1, z0), (x1, y1, z1)],
    }


class Esqueleto:
    def __init__(self, especie):
        self.especie = especie
        self.lista = {}

    def parte(self, nombre, pivote, rot, cajas=(), hijos=()):
        """cajas: (origen, tamaño, color, clave, {solo, inflar})."""
        hechas, info = [], []
        for origen, tam, color, clave, *op in cajas:
            op = op[0] if op else {}
            c = C(origen, tam, liso(hx('000000')), clave=clave, inflar=op.get('inflar', 0.0))
            hechas.append(c)
            info.append((c, color, op.get('solo')))
        self.lista[nombre] = info
        return P(nombre, pivote, rot, cajas=hechas, hijos=hijos)

    def _pintor(self, c, R, T, color, solo):
        def f(p, cara, r):
            if solo and self.especie() not in solo:
                return
            u, v, w, h = r
            a, b, d = (np.array(e, float) for e in esquinas(c)[cara])   # arriba-izq, arriba-der, abajo-izq
            for i in range(w):
                for j in range(h):
                    lp = a + (b - a) * (i + 0.5) / w + (d - a) * (j + 0.5) / h
                    base = color(T + R @ lp, lp, cara)
                    n = p.rng.randrange(-4, 5)
                    p.put(u + i, v + j, tuple(int(tope(k + n, 0, 255)) for k in base[:3]) + (255,))
        if solo:
            f.invisible = lambda: self.especie() not in solo
        return f

    def montar(self, raiz, R=None, T=None):
        """Recorre el modelo en reposo y da a cada caja su pintor según dónde queda."""
        R = np.eye(3) if R is None else R
        T = np.zeros(3) if T is None else T
        R2 = R @ _rot(*raiz.rot)
        T2 = T + R @ np.array(raiz.pivote, float)
        for c, color, solo in self.lista.get(raiz.nombre, ()):
            c.pintar = self._pintor(c, R2, T2, color, solo)
        for h in raiz.hijos:
            self.montar(h, R2, T2)
