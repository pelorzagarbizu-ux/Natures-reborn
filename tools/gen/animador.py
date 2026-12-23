"""Taller de animaciones: posturas por cinematica inversa (los pies se quedan clavados donde se diga) y movimientos hechos
de posturas que se van fundiendo. El resultado se muestrea cada 2 ticks y se guarda para que el juego lo reproduzca.

Una postura (Bicho.pose) se describe asi, en pixeles y grados:
  x, y, z       desplaza el tronco (y negativo sube)       suelo  de 0 a 1: baja el tronco hasta apoyar la barriga
  alza          levanta el pecho (positivo) o la grupa (negativo)   rol, gui   ladea y gira el tronco
  h             giro de la cabeza (abajo+, a su izquierda+, ladeo)   hd  desplaza la cabeza (y, z)
  n, n2         lo mismo para el cuello y el tramo alto del cuello   jaw  abre la boca
  cola, cola2   (levantar+, lado) de la raiz y del resto            ore  (echar atras+, abrir+)
  rf lf rh lh   patas: dict(z, y, x, pie) mueve el pie respecto a su sitio;  dict(ang=(muslo, rodilla, pie)) la coloca a mano
  mas           giros sueltos de otras piezas {nombre: (rx, ry, rz)}"""
import math
import os
import sys

import numpy as np

AQUI = os.path.dirname(os.path.abspath(__file__))
sys.path[:0] = [AQUI, os.path.join(AQUI, 'animales')]
from modelo import _rot  # noqa: E402

RAD = math.pi / 180
PATAS = {'rf': 'right_front_leg', 'lf': 'left_front_leg', 'rh': 'right_hind_leg', 'lh': 'left_hind_leg'}


def suave(x, a=0.0, b=1.0):
    t = min(1.0, max(0.0, (x - a) / float(b - a)))
    return t * t * (3 - 2 * t)


def tramo(t, a, b, c, d):
    """Sube de 0 a 1 entre a y b, se mantiene y baja entre c y d."""
    return suave(t, a, b) * (1 - suave(t, c, d))


def curva(t, *claves):
    """Fotogramas clave (t, valor) unidos con curvas suaves (Catmull-Rom sin pasarse)."""
    if t <= claves[0][0]:
        return claves[0][1]
    if t >= claves[-1][0]:
        return claves[-1][1]
    for i in range(len(claves) - 1):
        (t0, v0), (t1, v1) = claves[i], claves[i + 1]
        if t0 <= t <= t1:
            def pend(j):
                if j <= 0 or j >= len(claves) - 1:
                    return 0.0
                (ta, va), (tb, vb), (tc, vc) = claves[j - 1], claves[j], claves[j + 1]
                s1, s2 = (vb - va) / (tb - ta), (vc - vb) / (tc - tb)
                return 0.0 if s1 * s2 <= 0 else 2 * s1 * s2 / (s1 + s2)
            h = float(t1 - t0); u = (t - t0) / h
            return ((2 * u ** 3 - 3 * u ** 2 + 1) * v0 + (u ** 3 - 2 * u ** 2 + u) * h * pend(i)
                    + (-2 * u ** 3 + 3 * u ** 2) * v1 + (u ** 3 - u ** 2) * h * pend(i + 1))


def onda(t, periodo, fase=0.0):
    return math.sin(2 * math.pi * (t / float(periodo) + fase))


def mezclar(a, b, w):
    """Funde dos posturas ya resueltas."""
    out = {}
    for k in set(a) | set(b):
        out[k] = np.asarray(a.get(k, np.zeros(6)), float) * (1 - w) + np.asarray(b.get(k, np.zeros(6)), float) * w
    return out


class Bicho:
    def __init__(self, raiz):
        self.raiz = raiz
        self.p = {}
        self.ruta = {}

        def rec(p, padre, ruta):
            r = ruta + [p.nombre]
            clave = '/'.join(r)
            self.p[clave] = p; self.ruta[p.nombre if p.nombre not in ('shin', 'foot') else clave] = clave
            for h in p.hijos:
                rec(h, p, r)
        for h in raiz.hijos:
            rec(h, None, [])
        self.B = np.array(self.p['body'].pivote, float)
        self.B0 = self.p['body'].rot[0]
        self.cuello = 'neck' if 'neck' in self.p else None
        self.suelta = self.cuello or ('head' if 'head' in self.p else None)
        # hay colas dibujadas a lo largo de y y otras a lo largo de z: el vaiven de los tramos gira en ejes distintos
        self.cola_y = any(h.nombre == 'tail' and h.cajas and h.cajas[0].tam[1] > h.cajas[0].tam[2] for h in self.p['body'].hijos)
        self.patas = {}
        for c, n in PATAS.items():
            if n not in self.p:          # las aves solo tienen las de atras
                continue
            g = self.p[n]; s = g.hijos[0]; f = s.hijos[0]
            self.patas[c] = dict(n=n, hip=np.array(g.pivote, float), k=(s.pivote[1], s.pivote[2]), t=(f.pivote[1], f.pivote[2]))
        esq = [np.array([x, y, z]) for c in self.p['body'].cajas for x in (c.origen[0], c.origen[0] + c.tam[0])
               for y in (c.origen[1], c.origen[1] + c.tam[1]) for z in (c.origen[2], c.origen[2] + c.tam[2])]
        self.esq = np.array(esq)

    def pose(self, x=0, y=0, z=0, suelo=0, alza=0, rol=0, gui=0, h=(0, 0, 0), hd=(0, 0), n=(0, 0, 0), n2=(0, 0, 0), jaw=0, cola=(0, 0), cola2=(0, 0),
             ore=(0, 0), rf=None, lf=None, rh=None, lh=None, mas=None, holgura=0.0):
        out = {}
        rx, ry, rz = -alza * RAD, gui * RAD, rol * RAD
        R = _rot(rx, ry, rz)
        if suelo:
            bajo = (self.esq @ (R @ _rot(self.B0, 0, 0)).T)[:, 1].max()
            y = y + (24.0 - holgura - bajo - self.B[1]) * suelo
        d = np.array([x, y, z], float)
        out['body'] = np.array([x, y, z, rx, ry, rz], float)

        def lleva(clave):
            r = np.array(self.p[clave].pivote, float) - self.B
            return d + R @ r - r
        if self.suelta:
            q = lleva(self.suelta)
            g = n if self.cuello else h
            out[self.suelta] = np.array([q[0], q[1] + hd[0], q[2] + hd[1], g[0] * RAD, g[1] * RAD, g[2] * RAD])
        if self.cuello:
            out[self.ruta['head']] = np.array([0, 0, 0] + [v * RAD for v in h])
        elif 'body/neck' in self.p:
            out['body/neck'] = np.array([0, 0, 0] + [v * RAD for v in n])
            out['body/neck/neck_upper'] = np.array([0, 0, 0] + [v * RAD for v in n2])
            out[self.ruta['head']] = np.array([0, hd[0], hd[1]] + [v * RAD for v in h])
        elif not self.suelta and 'head' in self.ruta:      # cetaceos y serpientes: la cabeza cuelga del cuerpo
            out[self.ruta['head']] = np.array([0, hd[0], hd[1]] + [v * RAD for v in h])
        if jaw and 'jaw' in self.ruta:
            out[self.ruta['jaw']] = np.array([0, 0, 0, jaw * RAD, 0, 0])
        if 'tail' in self.ruta:
            out[self.ruta['tail']] = np.array([0, 0, 0, cola[0] * RAD, cola[1] * RAD, 0])
            for m in ('tail_mid', 'tail_tip'):
                if m in self.ruta:
                    out[self.ruta[m]] = np.array([0, 0, 0, cola2[0] * RAD, 0, -cola2[1] * RAD] if self.cola_y else [0, 0, 0, cola2[0] * RAD, cola2[1] * RAD, 0])
        for lado, s in (('right_ear', -1), ('left_ear', 1)):
            if lado in self.ruta and (ore[0] or ore[1]):
                out[self.ruta[lado]] = np.array([0, 0, 0, ore[0] * RAD, 0, s * ore[1] * RAD])
        for c, esp in (('rf', rf), ('lf', lf), ('rh', rh), ('lh', lh)):
            if c not in self.patas:
                continue
            out.update(self._pata(c, esp or {}, d, R))
        for k, v in (mas or {}).items():
            k = self.ruta.get(k, k)
            v = tuple(v) if len(v) == 6 else (0, 0, 0) + tuple(v)
            out[k] = out.get(k, np.zeros(6)) + np.array(list(v[:3]) + [a * RAD for a in v[3:]])
        self._cola_suelo(out)
        if self.suelta == 'head':              # la cabeza se apoya en el suelo, no lo atraviesa
            pasa = self.bajo(out, 'head', ('mane', 'trunk', 'right_tusk', 'left_tusk')) - 24.0
            if pasa > 0:
                out['head'][1] -= pasa
        return out

    def bajo(self, m, clave, sin=()):
        """Punto mas bajo de una pieza y todo lo que cuelga de ella."""
        T, R = np.zeros(3), np.eye(3); ruta = clave.split('/')
        for i in range(1, len(ruta)):
            c = '/'.join(ruta[:i]); v = m.get(c, np.zeros(6)); p = self.p[c]
            T = T + R @ (np.array(p.pivote, float) + v[:3]); R = R @ _rot(*(np.array(p.rot) + v[3:]))

        def rec(p, ruta, T, R):
            v = m.get('/'.join(ruta), np.zeros(6))
            T = T + R @ (np.array(p.pivote, float) + v[:3]); R = R @ _rot(*(np.array(p.rot) + v[3:]))
            y = -99.0
            for c in p.cajas:
                e = np.array([[c.origen[0] + c.tam[0] * i, c.origen[1] + c.tam[1] * j, c.origen[2] + c.tam[2] * k] for i in (0, 1) for j in (0, 1) for k in (0, 1)])
                y = max(y, T[1] + (e @ R.T)[:, 1].max())
            for h in p.hijos:
                if h.nombre not in sin:
                    y = max(y, rec(h, ruta + [h.nombre], T, R))
            return y
        return rec(self.p[clave], ruta, T, R)

    def _baja_cola(self, m):
        return self.bajo(m, self.ruta['tail'])

    def _cola_suelo(self, m):
        """Si la cola atraviesa el suelo, la levanta lo justo para que descanse encima."""
        if 'tail' not in self.ruta:
            return
        k = self.ruta['tail']
        if self._baja_cola(m) <= 24.0:
            return
        lo, hi = 0.0, 150 * RAD
        base = m[k][3]
        for _ in range(12):
            mid = (lo + hi) / 2
            m[k][3] = base + mid
            if self._baja_cola(m) > 23.9:
                lo = mid
            else:
                hi = mid
        m[k][3] = base + hi

    def _pata(self, c, e, d, R):
        L = self.patas[c]
        r = L['hip'] - self.B
        mueve = d + R @ r - r
        cad = L['hip'] + mueve
        ky, kz = L['k']; ty, tz = L['t']
        a, b = math.hypot(ky, kz), math.hypot(ty, tz)
        a0, b0 = math.atan2(kz, ky), math.atan2(tz, ty)
        rolx = math.atan2(R[1, 0], R[0, 0])
        if 'ang' in e:
            m, k, f = (v * RAD for v in e['ang'])
            base = [mueve[0], mueve[1] + e.get('y', 0), mueve[2] + e.get('z', 0), m, 0, rolx + e.get('ab', 0) * RAD * (1 if c[0] == 'l' else -1)]
            return {L['n']: np.array(base), L['n'] + '/shin': np.array([0, 0, 0, k, 0, 0]), L['n'] + '/shin/foot': np.array([0, 0, 0, f, 0, 0])}
        tob = L['hip'] + np.array([0, ky + ty, kz + tz]) + np.array([e.get('x', 0) * (1 if c[0] == 'l' else -1), -e.get('y', 0), e.get('z', 0)])
        D = tob - cad
        dy, dz = D[1], D[2]
        lat = math.atan2(-D[0], max(3.0, dy)) if dy > 3 else 0.0
        dist = math.hypot(dy, dz)
        extra = np.zeros(3)
        tope = (a + b) * .999
        if dist > tope:                        # no llega: el hombro acompana un poco
            falta = min(dist - tope, 3.5)
            extra[1:] = np.array([dy, dz]) / dist * falta
            dist = tope if dist - tope <= 3.5 else tope
        dist = max(dist, abs(a - b) + .05, .5)
        fi = math.atan2(dz, dy)
        A = math.acos(max(-1, min(1, (a * a + dist * dist - b * b) / (2 * a * dist))))
        Bq = math.acos(max(-1, min(1, (b * b + dist * dist - a * a) / (2 * b * dist))))
        muslo = fi - A - a0
        cana = fi + Bq - b0
        rod = cana - muslo
        pie_ = -cana + e.get('pie', 0) * RAD
        return {L['n']: np.array([mueve[0] + extra[0], mueve[1] + extra[1], mueve[2] + extra[2], muslo, 0, lat]),
                L['n'] + '/shin': np.array([0, 0, 0, rod, 0, 0]), L['n'] + '/shin/foot': np.array([0, 0, 0, pie_, 0, 0])}

    def rodar(self, m, grados, eje=None):
        """Hace rodar todo el animal sobre su lomo alrededor del eje del tronco."""
        a = grados * RAD; ca, sa = math.cos(a), math.sin(a)
        cx, cy = m['body'][0] + self.B[0], m['body'][1] + self.B[1]
        out = {k: v.copy() for k, v in m.items()}
        for k in m:
            if '/' in k:
                continue
            p = np.array(self.p[k].pivote, float)
            if k != 'body':
                dx, dy = p[0] + m[k][0] - cx, p[1] + m[k][1] - cy
                out[k][0] = cx + dx * ca - dy * sa - p[0]; out[k][1] = cy + dx * sa + dy * ca - p[1]
            out[k][5] += a
        return out

    def aplicar(self, raiz, m):
        def rec(p, ruta):
            c = '/'.join(ruta + [p.nombre]); v = m.get(c)
            if v is not None:
                p.pivote = tuple(a + b for a, b in zip(p.pivote, v[:3])); p.rot = tuple(a + b for a, b in zip(p.rot, v[3:]))
            for h in p.hijos:
                rec(h, ruta + [p.nombre])
        for h in raiz.hijos:
            rec(h, [])


class Anim:
    """f(t) da la postura en el tick t. dura: ticks; bucle: desde que tick se repite (None si es de una vez)."""
    def __init__(self, f, dura, bucle=None):
        self.f, self.dura, self.bucle, self.total = f, dura, bucle, None

    def muestras(self, paso=2):
        n = int(math.ceil(self.dura / float(paso)))
        return [self.f(min(self.dura, i * paso)) for i in range(n + 1)]
