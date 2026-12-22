"""Todos los movimientos de cada animal, hechos con animador.py. Clave: Ak = accion propia k, Ek = animacion especial k,
Gk = gesto comun k, y REPOSO, NADAR, ATAQUE, ACECHO, SENTADO, AGRESIVO. Los tiempos van en ticks (20 por segundo)."""
import math

import numpy as np

from animador import RAD, Anim, Bicho, curva, mezclar, onda, suave, tramo
from modelo import _rot


class Base:
    """Movimientos que comparten todos; cada animal ajusta sus medidas y anade o cambia los suyos."""
    boca = True           # si tiene mandibula
    morro = 23.2          # hasta donde baja el hocico para comer o beber
    calma = 1.0           # cuanto se mueve en reposo
    nuca = -10            # giro del cuello panza arriba

    def __init__(self, raiz):
        self.b = Bicho(raiz)
        self.L = 24 - self.b.patas['rf']['hip'][1]           # altura del hombro
        self.Lt = 24 - self.b.patas['rh']['hip'][1]
        self.q = self.L / 10.0
        cab = self.b.p[self.b.ruta['head']]
        c = min(cab.cajas, key=lambda c: c.origen[2])
        self.pico = np.array([0, c.origen[1] + c.tam[1], c.origen[2]])
        self._sentado = None

    # ---- utilidades
    def P(self, **k):
        return self.b.pose(**k)

    def punto(self, m, clave, local):
        T, R = np.zeros(3), np.eye(3); ruta = []
        for n in clave.split('/'):
            ruta.append(n); p = self.b.p['/'.join(ruta)]; v = m.get('/'.join(ruta), np.zeros(6))
            T = T + R @ (np.array(p.pivote, float) + v[:3]); R = R @ _rot(*(np.array(p.rot) + v[3:]))
        return T + R @ local

    def y_morro(self, m):
        return self.punto(m, self.b.ruta['head'], self.pico)[1]

    def baja(self, k=1.0, meta=None, **otros):
        """Postura con el hocico a ras de suelo (k de 0 a 1). Devuelve los argumentos para P."""
        if not hasattr(self, '_baja') or self._baja[0] != (meta,):
            meta_ = meta or self.morro
            lo, hi = 0.0, 1.0
            for _ in range(22):
                mid = (lo + hi) / 2
                if self.y_morro(self.P(**self._bajar(mid))) < meta_:
                    lo = mid
                else:
                    hi = mid
            self._baja = ((meta,), hi)
        d = self._bajar(self._baja[1] * k)
        for a, v in otros.items():
            if a in d and isinstance(v, tuple):
                d[a] = tuple(p + r for p, r in zip(d[a], v))
            elif a in d and isinstance(v, (int, float)):
                d[a] = d[a] + v
            else:
                d[a] = v
        return d

    def _bajar(self, k):
        q = self.q
        return dict(alza=-9 * k, y=1.5 * q * k, h=(48 * k, 0, 0), hd=(7 * q * k, -1.5 * q * k), rf=dict(z=-1.5 * q * k), lf=dict(z=1.0 * q * k), cola=(6 * k, 0))

    def sentado(self, **o):
        """Sentado: grupa en el suelo y patas de delante rectas debajo de los hombros."""
        if self._sentado is None:
            for alza in range(60, 5, -1):
                m = self.P(alza=alza, suelo=1)
                hom = self.b.patas['rf']['hip'] + m['right_front_leg'][:3]
                m2 = self.P(alza=alza, suelo=1, rf=dict(ang=(0, 0, 0)))
                hom = self.b.patas['rf']['hip'] + m2['right_front_leg'][:3]
                if 24 - hom[1] <= self.L * .98:
                    break
            self._sentado = (alza, m2['right_front_leg'][2])
        alza, dz = self._sentado
        d = dict(alza=alza, suelo=1, rf=dict(z=dz), lf=dict(z=dz), rh=dict(z=-self.Lt * .25, x=.8), lh=dict(z=-self.Lt * .25, x=.8), cola=self.cola_suelo)
        for a, v in o.items():
            d[a] = {**d[a], **v} if isinstance(v, dict) and isinstance(d.get(a), dict) else v
        return self.P(**d)
    cola_suelo = (38, 0)

    def echado(self, t=99, respira=True, **o):
        """Tumbado sobre la barriga. t<26: baja primero el pecho y luego la grupa."""
        E = suave(t, 2, 26); q = self.q
        d = dict(suelo=E, alza=-13 * tramo(t, 0, 9, 11, 24), y=(onda(t, 60) * .22 * q * suave(t, 26, 40) if respira else 0),
                 rf=self.mano(E, t), lf=self.mano(E, t), rh=dict(z=-self.Lt * .42 * E, x=1.3 * E), lh=dict(z=-self.Lt * .42 * E, x=1.3 * E),
                 cola=(self.cola_suelo[0] * .6 * E, 0))
        for a, v in o.items():
            d[a] = {**d[a], **v} if isinstance(v, dict) and isinstance(d.get(a), dict) else v
        return self.P(**d)

    def mano(self, E, t):
        return dict(z=-self.L * .92 * E, x=.3 * E)

    def apoyar(self, m):
        """Sube o baja todo para que el tronco toque el suelo (tras rodar)."""
        fuera = ('antlers', 'mane', 'mane_body', 'right_ear', 'left_ear')
        d = 24 - max(self.b.bajo(m, 'body', ('tail', 'neck')), self.b.bajo(m, 'neck', fuera) if self.b.cuello else 0)
        for k in m:
            if '/' not in k:
                m[k] = m[k].copy(); m[k][1] += d
        if self.b.suelta == 'head':        # el lomo descansa en el suelo y la cabeza se apoya a su lado
            m['head'][1] -= max(0, self.b.bajo(m, 'head', fuera) - 24)
        return m

    # ---- comunes
    def REPOSO(self):
        def f(t):
            q, c = self.q, self.calma
            s = onda(t, 160)
            return self.P(x=.35 * q * s * c, y=(.10 + .10 * onda(t, 53.333)) * q * c, rol=.7 * s * c, h=(1.2 * onda(t, 80, .2) + 1.0 * onda(t, 53.333, .1), 2.5 * onda(t, 160, .3), -.6 * s),
                          n=(1.5 * onda(t, 53.333, .1), 2 * onda(t, 160, .25), 0), cola=(2.5 * onda(t, 80), 7 * onda(t, 80, .1)), cola2=(4 * onda(t, 80, -.15), 11 * onda(t, 80, -.06)),
                          ore=(-12 * tramo(t, 40, 43, 50, 56) - 10 * tramo(t, 118, 120, 123, 126), 14 * tramo(t, 96, 98, 99, 101) + 12 * tramo(t, 102, 104, 105, 108)))
        return Anim(f, 160, 0)

    def NADAR(self):
        """Perrito: cabeza alta y las patas remando por turnos."""
        def f(t):
            u = 2 * math.pi * t / 20.0; L = self.L
            def rema(fase, tras):
                a = u + fase
                return dict(ang=(8 + (-38 if not tras else 26) * math.cos(a), 38 + 34 * math.sin(a), 30 - 20 * math.sin(a)))
            return self.P(alza=9 + 1.5 * math.sin(2 * u), y=.5 * math.sin(2 * u) * self.q, rol=2.5 * math.sin(u), h=(-14 + 2 * math.sin(2 * u + 1), 0, 0), n=(-10, 0, 0), ore=(18, 0),
                          cola=(18, 16 * math.sin(u)), cola2=(0, 22 * math.sin(u - 1)), rf=rema(0, 0), lf=rema(math.pi, 0), rh=rema(math.pi, 1), lh=rema(0, 1))
        return Anim(f, 20, 0)

    def G0(self):      # mira a un lado y a otro, con el cuerpo acompanando
        def f(t):
            g = curva(t, (0, 0), (10, 38), (32, 34), (46, -40), (70, -36), (84, 0))
            return self.P(gui=g * .06, h=(-4 * tramo(t, 0, 10, 70, 84), g * .75, g * .08), n=(-3 * tramo(t, 0, 10, 70, 84), g * .35, 0), ore=(-14 * tramo(t, 4, 12, 66, 80), 0), cola=(0, -g * .25))
        return Anim(f, 84)

    def G1(self):      # olfatea el suelo
        def f(t):
            k = curva(t, (0, 0), (16, 1), (30, .9), (40, 1), (56, .93), (68, 1), (88, 0)); w = tramo(t, 12, 18, 66, 76)
            return self.P(**self.baja(k * .97, h=(3 * onda(t, 7) * w, 14 * onda(t, 44) * w, 0), n=(0, 6 * onda(t, 44) * w, 0), cola=(0, 8 * onda(t, 30) * w)))
        return Anim(f, 88)

    def G2(self):      # ladea la cabeza, curioso
        def f(t):
            g = curva(t, (0, 0), (9, 21), (30, 19), (38, -17), (56, -16), (66, 0)); w = tramo(t, 0, 9, 56, 66)
            return self.P(h=(-6 * w, g * .3, g), n=(0, g * .2, g * .15), ore=(-18 * w, 0), x=g * .012 * self.q)
        return Anim(f, 66)

    def G3(self):      # se sacude de la cabeza a la cola
        def f(t):
            def s(r, am):
                w = tramo(t, 6 + r, 10 + r, 26 + r, 36 + r)
                return am * w * onda(t - r, 7)
            return self.P(y=.7 * self.q * tramo(t, 0, 8, 30, 42), alza=-3 * tramo(t, 0, 8, 30, 42), rol=s(3, 9), gui=s(4, 3), h=(10 * tramo(t, 0, 7, 24, 36), s(0, 10), s(0, 24)), n=(6 * tramo(t, 0, 7, 24, 36), 0, s(1, 10)),
                          ore=(0, s(1, 30)), cola=(8 * tramo(t, 8, 14, 32, 44), s(7, 24)), cola2=(0, s(9, 34)))
        return Anim(f, 46)

    def G4(self):      # bosteza
        def f(t):
            k = curva(t, (0, 0), (10, .15), (24, 1), (40, 1.05), (50, .1), (60, 0))
            return self.P(alza=2 * k, h=(-24 * k + 8 * tramo(t, 44, 50, 52, 60), 4 * k, 5 * k), n=(-7 * k, 0, 0), jaw=52 * k * k, ore=(22 * k, 8 * k), cola=(6 * k, 0))
        return Anim(f, 60)

    def G5(self):      # se rasca con una pata de atras, apoyado en las otras tres
        def f(t):
            w = curva(t, (0, 0), (14, 1), (66, 1), (80, 0)); r = tramo(t, 14, 20, 60, 68)
            return self.rasca(w, r * onda(t, 8))
        return Anim(f, 80)

    def rasca(self, w, r):
        q = self.q
        return self.P(x=-1.0 * q * w, y=1.0 * q * w, rol=7 * w, gui=-5 * w, alza=5 * w, h=(12 * w, 26 * w + r * 2, 20 * w + r * 3), n=(8 * w, 16 * w, 6 * w), ore=(0, 10 * w + 8 * r),
                      lh=dict(ang=((-82 + 13 * r) * w, (72 - 16 * r) * w, (-12 + 10 * r) * w), y=-1.0 * w, ab=-6 * w), cola=(10 * w, -14 * w))

    def G6(self):      # se estira: primero las de delante, luego las de atras
        def f(t):
            q, L = self.q, self.L
            a = tramo(t, 0, 18, 34, 48); c = tramo(t, 40, 54, 66, 80)
            return self.P(y=2.6 * q * a - .4 * q * c, z=1.4 * q * a - 2.2 * q * c, alza=-15 * a + 5 * c, h=(-16 * a - 10 * c, 0, 0), hd=(0, 0), n=(-6 * a + 6 * c, 0, 0), jaw=(16 * a if self.boca else 0), ore=(16 * a, 0),
                          rf=dict(z=-L * .5 * a), lf=dict(z=-L * .5 * a), lh=dict(z=self.Lt * .32 * c, pie=22 * c), rh=dict(z=0), cola=(34 * a + 12 * c, 0), cola2=(14 * a, 0))
        return Anim(f, 82)

    def G7(self):      # mueve la cola
        def f(t):
            w = tramo(t, 0, 10, 58, 72)
            return self.P(rol=1.2 * w * onda(t, 16), cola=(10 * w, 24 * w * onda(t, 16)), cola2=(6 * w, 34 * w * onda(t, 16, -.16)), h=(-3 * w, 6 * w * onda(t, 48), 3 * w * onda(t, 32)), ore=(-10 * w, 0))
        return Anim(f, 72)

    def G8(self):      # se queda alerta, con una pata recogida
        def f(t):
            w = tramo(t, 0, 10, 72, 88); p = tramo(t, 16, 24, 58, 70)
            g = curva(t, (10, 0), (22, 16), (44, 14), (54, -18), (70, -16), (84, 0))
            return self.P(alza=3 * w, y=-.3 * self.q * w, z=-.5 * self.q * w, h=(-9 * w, g, 0), n=(-10 * w, g * .5, 0), ore=(-20 * w, 0), rf=dict(ang=(-24 * p, 48 * p, 10 * p)) if p > .001 else {}, cola=(12 * w, 0))
        return Anim(f, 88)

    def pastar(self, dur):
        """Baja la cabeza, arranca bocados y mastica."""
        def f(t):
            k = tramo(t, 0, 13, dur - 14, dur); w = tramo(t, 12, 16, dur - 18, dur - 12)
            tir = max(0, onda(t, 14)) ** 3
            return self.P(**self.baja(k * (1 - .05 * w * tir), h=(-5 * tir * w, 5 * w * onda(t, 28), 4 * w * tir), n=(0, 9 * w * onda(t, 56), 0), jaw=11 * w * (.5 + .5 * onda(t, 7)), cola=(0, 14 * onda(t, 24) * w), ore=(0, 8 * w * onda(t, 20))))
        return Anim(f, dur)

    def beber(self, periodo, dur, lengua=9):
        def f(t):
            k = suave(t, 0, 18); w = suave(t, 18, 24)
            return self.P(**self.baja(k, h=(1.6 * w * onda(t, periodo / 2.0), 0, 0), jaw=(5 + lengua * (.5 + .5 * onda(t, periodo / 2.0))) * w, cola=(0, 8 * w * onda(t, periodo * 5)), ore=(-8 * w * max(0, onda(t, periodo * 5, .3)), 0)))
        return Anim(f, 24 + periodo * 5, 24)

    def vigila(self, dur=100, extra=None):
        def f(t):
            w = suave(t, 0, 14); p = t - 20
            g = 30 * curva((p % 80), (0, 0), (10, 1), (34, .92), (46, -1), (70, -.95), (80, 0)) if p > 0 else 0
            return self.P(alza=4 * w, y=-.4 * self.q * w, h=(-9 * w + 1.5 * onda(t, 40) * w, g * .7, 0), n=(-9 * w, g * .4, 0), ore=(-18 * w, 0), gui=g * .05, cola=(6 * w, 8 * w * onda(t, 40)), cola2=(0, 16 * w * onda(t, 40, -.15)))
        return Anim(f, 100, 20)

    def revuelca(self, grados=128):
        """Se tumba, se deja caer de lado y se frota el lomo panza arriba."""
        def f(t):
            q = self.q
            E = suave(t, 0, 16)
            g = curva(t, (12, 0), (26, grados), (36, grados + 28), (46, grados - 12), (56, grados + 26), (66, grados - 8), (76, grados + 20), (84, grados), (99, 0)) if t < 99 else 0
            pa = suave(g / float(grados), .3, .9)
            ech = self.echado(t * 1.7, respira=False)
            lib = self.P(suelo=1, h=(-18, 10 * onda(t, 20), 0), n=(self.nuca, 8 * onda(t, 20), 0), jaw=14, ore=(10, 0), cola=(20, 22 * onda(t, 14)), cola2=(0, 26 * onda(t, 14, -.2)),
                         rf=dict(ang=(-34 + 22 * onda(t, 13), 78 + 16 * onda(t, 13, .2), 38)), lf=dict(ang=(-28 + 22 * onda(t, 15, .4), 74 + 16 * onda(t, 15, .6), 38)),
                         rh=dict(ang=(20 + 18 * onda(t, 14, .3), 58 + 14 * onda(t, 14, .5), 26)), lh=dict(ang=(26 + 18 * onda(t, 12, .7), 56 + 14 * onda(t, 12, .9), 26)))
            m = mezclar(ech, lib, pa)
            m = self.b.rodar(m, g)
            return self.apoyar(m) if E >= 1 else m
        return Anim(f, 112)

    def topetazo(self):
        def f(t):
            c = curva(t, (0, 0), (3, 1), (6, 0)); g = curva(t, (2, 0), (6, 1), (8, .9), (14, 0)); q = self.q
            return self.P(z=1.2 * q * c - 3.2 * q * g, y=.6 * q * c, alza=4 * c - 7 * g, h=(-6 * c + 22 * g, 0, 0), n=(-14 * c + 42 * g, 0, 0), hd=(2 * q * g if not self.b.cuello else 0, -1.0 * q * g), ore=(20 * max(c, g), 0),
                          rf=dict(z=-2.4 * q * g), lh=dict(z=1.4 * q * g), cola=(14 * g, 0))
        return Anim(f, 14)

    def ATAQUE(self):   # mordisco: se encoge, lanza la cabeza y sacude
        def f(t):
            c = curva(t, (0, 0), (2.5, 1), (5, 0)); g = curva(t, (2, 0), (5, 1), (9, .85), (14, 0)); q = self.q
            s = tramo(t, 5, 6, 9, 12) * onda(t, 5)
            return self.P(z=1.4 * q * c - 2.8 * q * g, y=1.0 * q * c, alza=-4 * c + 3 * g, h=(-10 * c + 8 * g, 14 * s, 10 * s), hd=(0, -1.4 * q * g), n=(-8 * c + 20 * g, 0, 0), jaw=curva(t, (0, 0), (3, 48), (5, 44), (6.5, 4), (14, 0)),
                          ore=(28 * max(c, g), 0), rf=dict(z=-2.2 * q * g), lh=dict(z=1.2 * q * g), cola=(16 * g, 0))
        return Anim(f, 14)

    def todo(self):
        out = {}
        for n in dir(self):
            if n in ('REPOSO', 'NADAR', 'ATAQUE', 'ACECHO', 'SENTADO', 'AGRESIVO') or (len(n) == 2 and n[0] in 'AEG' and n[1].isdigit()):
                out[n] = getattr(self, n)()
        return out


class Felino(Base):
    cola_suelo = (40, 0)

    def ACECHO(self):   # pecho a ras de suelo, omoplatos altos, la punta de la cola nerviosa
        def f(t):
            q = self.q
            return self.P(y=3.0 * q, alza=-3 + .5 * onda(t, 40), z=-.6 * q, h=(4, 3 * onda(t, 80), 0), hd=(1.4 * q, -1.6 * q), ore=(26, 6), cola=(-14, 0), cola2=(8, 20 * onda(t, 16)), x=.25 * q * onda(t, 20))
        return Anim(f, 80, 0)

    def ATAQUE(self):   # se agazapa, salta y cruza un zarpazo
        def f(t):
            q = self.q
            c = curva(t, (0, 0), (3, 1), (6, 0)); g = curva(t, (2.5, 0), (6, 1), (9, .8), (14, 0)); z = curva(t, (2, 0), (5, 1), (8, 1), (14, 0))
            cruza = curva(t, (4, 0), (6, -1), (9, 1), (14, 0))
            return self.P(z=1.8 * q * c - 3.4 * q * g, y=1.8 * q * c - .6 * q * g, alza=-5 * c + 11 * g, gui=-5 * cruza * g, h=(6 * c - 4 * g, 6 * cruza, 0), hd=(1 * q * c, -.8 * q * g), jaw=46 * g, ore=(30 * max(c, g), 0),
                          rf=dict(ang=((-30 * c - 88 * g) * z, (70 * c + 20 * g) * z, (-20 * c + 22 * g) * z), ab=-14 * cruza * z) if z > .001 else {}, lf=dict(z=-1.6 * q * g), rh=dict(z=1.8 * q * g, pie=16 * g), lh=dict(z=1.0 * q * g, pie=10 * g), cola=(20 * g, 10 * cruza))
        return Anim(f, 14)

    def ruge(self, dur):
        def f(t):
            u = t * 40.0 / dur; q = self.q
            c = curva(u, (0, 0), (7, 1), (13, 0)); g = curva(u, (6, 0), (13, 1), (28, .92), (40, 0)); v = g * onda(t, 5)
            return self.P(z=1.0 * q * c - .8 * q * g, y=.8 * q * c, alza=-4 * c + 5 * g, rol=.6 * v, h=(14 * c - 26 * g + 1.5 * v, 0, 2 * v), hd=(1.2 * q * c, -.8 * q * g), jaw=8 * c + 54 * g + 4 * v, ore=(30 * g, 10 * g),
                          rf=dict(z=-1.6 * q * g), cola=(16 * g, 12 * g * onda(t, 16)), cola2=(10 * g, 18 * g * onda(t, 16, -.2)))
        return Anim(f, dur)

    def lame(self):     # sentado, se lame la pata y se la pasa por la oreja
        def f(t):
            S = suave(t, 0, 20); w = suave(t, 16, 28); p = (t - 28) % 40 if t > 28 else 0
            lava = tramo(p, 20, 25, 34, 39) if t > 28 else 0; l = (1 - lava) * w
            s = self.sentado(h=(30 * l + 16 * lava + 5 * l * onda(p, 10), 16 * l + 10 * lava, -10 * l + 20 * lava), jaw=(9 + 8 * onda(p, 10, .25)) * l,
                             rf=dict(ang=((-72 - 26 * lava + 4 * onda(p, 10) * lava * 2) * w, (78 + 34 * lava + 12 * onda(p, 10) * lava) * w, (18 - 40 * lava) * w), ab=-10 * w - 6 * lava) if w > .001 else {},
                             cola=(self.cola_suelo[0], 16 * onda(p, 40)), cola2=(0, 22 * onda(p, 40, -.15)), ore=(0, 10 * lava))
            return mezclar(self.P(), s, S) if S < 1 else s
        return Anim(f, 68, 28)

    def tumba(self, dormido=0.0):
        def f(t):
            w = suave(t, 26, 44); p = t - 44
            g = 26 * onda(max(0, p), 160) * (1 - dormido)
            return self.echado(t, h=((-4 + 12 * dormido) * w + 2 * onda(max(0, p), 80) * w, g * w + 42 * dormido * w, -6 * dormido * w), hd=((3.4 * self.q * dormido - .5) * w, (.5 * self.q * dormido) * w),
                               jaw=0, cola=((self.cola_suelo[0] * .6) * suave(t, 2, 26), (10 * onda(max(0, p), 80) * (1 - .7 * dormido) + 82 * dormido) * w), cola2=(0, (16 * onda(max(0, p), 80, -.15) * (1 - .8 * dormido) + 52 * dormido) * w),
                               ore=(0, 10 * tramo(p % 80, 50, 52, 53, 56) if p > 0 else 0))
        return Anim(f, 204, 44)


class Leon(Felino):
    def A1(self):
        def f(t):
            k = curva(t, (0, 0), (12, .1), (26, 1), (44, 1.05), (54, .15), (62, 0)); l = tramo(t, 54, 58, 64, 70)
            return self.P(alza=3 * k, z=.4 * self.q * k, h=(-28 * k + 8 * l, 0, 5 * k), jaw=58 * k * k + 14 * l * abs(onda(t, 10)), ore=(26 * k, 8 * k), cola=(8 * k, 6 * onda(t, 35)))
        return Anim(f, 72)
    A2 = Felino.lame

    def A3(self):
        return self.estira()

    def A4(self):
        return self.revuelca()

    def A5(self):
        return self.vigila()

    def A6(self):       # sacude la melena
        def f(t):
            w = tramo(t, 4, 9, 34, 46)
            return self.P(y=.5 * self.q * w, h=(14 * w + 4 * w * onda(t, 16), 26 * w * onda(t, 9), 26 * w * onda(t, 9, .2)), rol=4 * w * onda(t, 9, -.1), gui=2 * w * onda(t, 9), ore=(8 * w, 14 * w * onda(t, 9)), cola=(6 * w, 18 * w * onda(t, 18)), cola2=(0, 24 * w * onda(t, 18, -.2)))
        return Anim(f, 50)

    def estira(self):
        g = self.G6()
        return Anim(lambda t: g.f(t * 82 / 90.0), 90)

    def E0(self):
        return self.ruge(40)

    def E1(self):       # dura 400 ticks en el juego: al final se levanta
        a = self.tumba(); a.total = 400
        return a


class Tigre(Felino):
    def A1(self):
        return self.beber(16, 110)

    def A2(self):       # se alza y se afila las garras contra el tronco
        def f(t):
            K = suave(t, 0, 16); w = suave(t, 14, 22); q = self.q; p = t - 22
            r, l = onda(p, 18), onda(p, 18, .5)
            m = self.P(alza=46 * K, z=2.6 * q * K, y=-.6 * q * K, h=(-14 * K + 3 * r * w, 0, 3 * r * w), jaw=8 * w, rol=1.5 * r * w,
                       rf=dict(ang=((-104 + 17 * r * w) * K, (26 + 16 * r * w) * K, 26 * K)), lf=dict(ang=((-104 + 17 * l * w) * K, (26 + 16 * l * w) * K, 26 * K)),
                       rh=dict(z=-1.5 * q * K), lh=dict(z=.6 * q * K), cola=(10 * K, 10 * w * onda(p, 36)), cola2=(0, 18 * w * onda(p, 36, -.2)))
            return m
        return Anim(f, 58, 22)
    A3 = Felino.lame

    def A4(self):
        return self.tumba()

    def A5(self):
        g = self.G6()
        return Anim(lambda t: g.f(t * 82 / 90.0), 90)

    def A6(self):
        return self.vigila()

    def E0(self):
        return self.ruge(30)


class LeopardoNieves(Felino):
    cola_suelo = (12, 0)

    def A1(self):       # tres saltos en el sitio: se encoge, vuela estirado y amortigua (uno cada 16 ticks)
        def f(t):
            p = t % 16.0; q = self.q
            c = curva(p, (0, .55), (3, 1), (5.5, 0)) + curva(p, (12.5, 0), (15, .6), (16, .55)); v = curva(p, (4.5, 0), (9, 1), (13.5, 0)); a = curva(p, (4, 0), (6.5, 1), (10, -.2), (13, -1), (16, 0))
            alto = 7.5 * q * v
            def pata(tras, s):
                if v < .02:
                    return dict(z=(-.6 if tras else .4) * q * c)
                ang = (34 * v if tras else -50 * v, 30 * v + 25 * v * (1 - v), 26 * v)
                return dict(ang=ang)
            m = self.P(y=2.8 * q * c - alto, alza=15 * a, h=(-8 * v + 6 * c, 0, 0), ore=(16 * v, 0), rf=pata(0, 1), lf=pata(0, -1), rh=pata(1, 1), lh=pata(1, -1), cola=(14 * v - 12 * c, 0), cola2=(-10 * v, 8 * onda(t, 16)))
            return m
        return Anim(f, 48)

    def A2(self):
        return self.tumba(1.0)

    def A3(self):
        return self.vigila()

    def A4(self):
        return self.revuelca()

    def A5(self):
        g = self.G6()
        return Anim(lambda t: g.f(t * 82 / 90.0), 90)
    A6 = Felino.lame


class LoboIberico(Base):
    cola_suelo = (34, 0)

    def A1(self):       # sigue un rastro
        def f(t):
            k = suave(t, 0, 16); p = max(0, t - 16); w = suave(t, 14, 22)
            return self.P(**self.baja(k * (.97 + .03 * onda(p, 14)), h=(3 * onda(p, 7) * w, 20 * onda(p, 56) * w, 0), gui=3 * onda(p, 56) * w, rf=dict(z=-1.8 * self.q * k), cola=(4 * k, 12 * onda(p, 28) * w), ore=(-14 * k, 0)))
        return Anim(f, 72, 16)

    def A2(self):
        return self.vigila()

    def A3(self):       # se sienta y se rasca detras de la oreja
        def f(t):
            S = suave(t, 0, 16); w = suave(t, 12, 20); r = onda(max(0, t - 20), 8) * suave(t, 18, 24)
            s = mezclar(self.sentado(), self.sentado(rol=7, h=(16, 20 + 2 * r, 24 + 4 * r), lh=dict(ang=(-104 + 14 * r, 62 - 18 * r, -6 + 12 * r), ab=-8), ore=(0, 12 + 9 * r), cola=(self.cola_suelo[0], -10)), w)
            return mezclar(self.P(), s, S) if S < 1 else s
        return Anim(f, 52, 20)

    def A4(self):       # se echa y apoya la cabeza en las patas
        def f(t):
            w = suave(t, 26, 46); p = max(0, t - 46)
            return self.echado(t, h=(10 * w, 12 * onda(p, 160) * w, 0), hd=(3.6 * self.q * w, -1.0 * self.q * w), ore=(-10 * tramo(p % 80, 30, 34, 44, 50), 10 * tramo(p % 80, 60, 62, 63, 66)), cola=(self.cola_suelo[0] * .6 * suave(t, 2, 26), (18 + 4 * onda(p, 80)) * w))
        return Anim(f, 206, 46)

    def A5(self):
        g = self.G6()
        return Anim(lambda t: g.f(t * 82 / 110.0), 110)

    def A6(self):
        return self.revuelca(120)

    def E1(self):       # aulla sentado
        def f(t):
            S = tramo(t, 0, 14, 66, 80); a = curva(t, (12, 0), (24, 1), (40, .9), (46, 1.05), (58, .9), (66, 0))
            s = self.sentado(h=(-20 - 40 * a + 1.2 * onda(t, 6) * a, 0, 0), hd=(-.6 * self.q * a, .8 * self.q * a), jaw=(20 + 5 * onda(t, 12)) * a, ore=(26 * a, 6 * a), cola=(self.cola_suelo[0], 0))
            return mezclar(self.P(), s, S)
        return Anim(f, 80)

    def E0(self):
        return self.pastar(60)

    def AGRESIVO(self):
        def f(t):
            q = self.q
            return self.P(y=.9 * q, alza=-3, z=-.4 * q, h=(6 + .8 * onda(t, 5), 0, .8 * onda(t, 5, .3)), hd=(1.6 * q, -1.0 * q), jaw=9 + 3 * onda(t, 40), ore=(30, 14), cola=(26, 0), rf=dict(z=-1.0 * q))
        return Anim(f, 40, 0)

    def SENTADO(self):
        return self.sienta()

    def sienta(self):
        def f(t):
            S = suave(t, 0, 16); p = max(0, t - 16)
            s = self.sentado(h=(3 * onda(p, 80), 18 * onda(p, 160), 0), cola=(self.cola_suelo[0], 12 * onda(p, 32)), ore=(-10 * tramo(p % 80, 20, 24, 40, 46), 0))
            return mezclar(self.P(), s, S) if S < 1 else s
        return Anim(f, 176, 16)


class OsoPardo(Base):
    cola_suelo = (0, 0)

    def pie(self, K, **o):
        """De pie sobre las patas de atras."""
        q = self.q
        d = dict(alza=66 * K, z=3.2 * q * K, y=-3.4 * q * K, rh=dict(z=-.6 * q * K, x=1.0 * K), lh=dict(z=-.6 * q * K, x=1.0 * K), rf=dict(ang=(-34 * K, 40 * K, 26 * K), ab=-8 * K), lf=dict(ang=(-34 * K, 40 * K, 26 * K), ab=-8 * K))
        d.update(o)
        return d

    def A1(self):       # se rasca el lomo contra el tronco
        def f(t):
            K = suave(t, 0, 18); w = suave(t, 16, 24); p = max(0, t - 24)
            r = onda(p, 23); l = onda(p, 23, .25)
            d = self.pie(K, h=(-10 * K + 6 * r * w, 0, 13 * onda(p, 46) * w), jaw=(10 + 6 * r) * w, rol=4 * l * w)
            d['y'] += (1.2 + 1.7 * r) * self.q * w; d['x'] = .7 * self.q * l * w; d['alza'] += 6 * K
            d['rf'] = dict(ang=((-34 + 10 * r * w) * K, (48 + 10 * l * w) * K, 26 * K), ab=-12 * K); d['lf'] = dict(ang=((-34 + 10 * l * w) * K, (48 + 10 * r * w) * K, 26 * K), ab=-12 * K)
            return self.P(**d)
        return Anim(f, 70, 24)

    def A2(self):       # escarba: hocico abajo y las zarpas por turnos
        def f(t):
            k = suave(t, 0, 14); w = suave(t, 12, 18); p = max(0, t - 18); q = self.q
            def cava(f0):
                u = ((p / 14.0) + f0) % 1.0
                return dict(z=curva(u, (0, -4.2), (.55, 1.6), (.8, -1.5), (1, -4.2)) * q * w, y=curva(u, (0, .4), (.1, 0), (.5, 0), (.75, 2.6), (1, .4)) * q * w)
            return self.P(**{**self.baja(k * .93, h=(2 * onda(p, 14) * w, 5 * onda(p, 28) * w, 0), rol=2 * onda(p, 14) * w), 'rf': cava(0), 'lf': cava(.5)})
        return Anim(f, 46, 18)

    def A3(self):       # acecha el agua y suelta el zarpazo (salpica en el tick 32 de cada 40)
        def f(t):
            k = suave(t, 0, 14); p = t % 40.0; q = self.q
            c = curva(p, (20, 0), (27, 1), (30, 0)); g = curva(p, (27, 0), (31, 1), (34, .8), (40, 0)); al = max(c, g)
            d = self.baja(k * (.72 + .05 * onda(p, 20)) * (1 - .25 * g), h=(0, 12 * onda(p, 40) * (1 - al) - 10 * g, 0), jaw=26 * g, rol=(3 * c - 5 * g) * k, x=-.8 * q * al * k)
            if al * k > .001:
                d['rf'] = dict(ang=((-46 * c - 58 * g) * k, (66 * c + 12 * g) * k, (10 * c + 24 * g) * k), ab=(14 * c - 26 * g) * k)
            return self.P(**d)
        return Anim(f, 80, 40)

    def A4(self):       # sentado, se rasca la barriga y bosteza
        def f(t):
            S = suave(t, 0, 20); p = t % 100.0 if t > 20 else 0; w = suave(t, 18, 28)
            bo = curva(p, (4, 0), (12, 1), (22, 1), (30, 0)) * w if t > 100 else 0
            ra = tramo(p, 40, 48, 84, 94) * w; r = onda(p, 9) * ra
            s = self.sentado(alza=52, z=1.0 * self.q, h=(6 - 30 * bo + 10 * ra, 14 * onda(p, 100) * (1 - bo), 5 * r * .4), jaw=48 * bo, ore=(18 * bo, 0),
                             rf=dict(ang=(-26 - 16 * ra + 7 * r, 34 + 56 * ra + 14 * r, 20), ab=4 * ra), lf=dict(ang=(-26, 34, 20)), rh=dict(ang=(-84, 6, 0), y=0, ab=12), lh=dict(ang=(-84, 6, 0), y=0, ab=12))
            return mezclar(self.P(), s, S) if S < 1 else s
        return Anim(f, 200, 100)

    def E0(self):       # se alza rugiendo
        def f(t):
            K = curva(t, (0, 0), (3, -.06), (12, 1), (31, 1), (40, 0)); g = curva(t, (9, 0), (15, 1), (28, .95), (34, 0)); v = onda(t, 5) * g
            d = self.pie(max(0, K), h=(-20 * g + 1.5 * v, 0, 7 * onda(t, 16) * g), jaw=(50 + 4 * v) * g, ore=(22 * g, 0))
            K = max(0, K)
            d['rf'] = dict(ang=((-58 - 12 * onda(t, 16)) * K, 34 * K, 30 * K), ab=-20 * K); d['lf'] = dict(ang=((-58 + 12 * onda(t, 16)) * K, 34 * K, 30 * K), ab=-20 * K)
            return self.P(**d)
        return Anim(f, 40)

    def ATAQUE(self):   # medio alzado, deja caer las dos zarpas
        def f(t):
            K = curva(t, (0, 0), (5, 1), (8, .75), (11, .1), (18, 0)); g = curva(t, (5, 0), (9, 1), (12, .8), (18, 0)); q = self.q
            z = curva(t, (0, 0), (4, 1), (9.5, 1), (12, 0))
            return self.P(alza=38 * K - 4 * g, z=1.6 * q * K - 2.8 * q * g, y=-1.4 * q * K, h=(-12 * K + 14 * g, 0, 0), jaw=44 * max(K, g), ore=(26 * max(K, g), 0),
                          rf=dict(ang=((-112 * (1 - g) - 52 * g) * z, (52 * (1 - g) + 14 * g) * z, 24 * z), ab=-10 * z) if z > .001 else dict(z=-2.0 * q * g), lf=dict(ang=((-104 * (1 - g) - 48 * g) * z, (52 * (1 - g) + 14 * g) * z, 24 * z), ab=-10 * z) if z > .001 else dict(z=-2.0 * q * g))
        return Anim(f, 18)


class Ungulado(Base):
    """Cuello largo que cuelga de la raiz: ciervo y cebra."""
    morro = 23.4
    abre = .9
    nuca = 52

    def _bajar(self, k):
        q = self.q
        return dict(alza=-4 * k, y=.4 * q * k, n=(118 * k, 0, 0), h=(-28 * k, 0, 0), rf=dict(z=-1.8 * q * k * self.abre), lf=dict(z=1.4 * q * k), cola=(4 * k, 0))

    def mano(self, E, t):      # dobla la mano debajo del pecho
        E = suave(t, 0, 17)
        return dict(ang=(-84 * E, 158 * E, 28 * E))


class Ciervo(Ungulado):
    def A1(self):       # berrea: cuello estirado y tres bramidos
        def f(t):
            K = tramo(t, 0, 12, 66, 80); p = t - 12
            g = max(0, math.sin(math.pi * (p / 18.0 % 1))) ** .6 * tramo(t, 12, 14, 62, 66); v = onda(t, 5) * g
            return self.P(alza=3 * K - 2 * g, z=-.8 * self.q * g, n=((8 + 10 * g) * K, 0, 0), h=((-46 - 8 * g) * K + 1.4 * v, 0, 0), ore=(16 * K, 10 * g), rf=dict(z=-1.6 * self.q * K), cola=(24 * K, 0), y=.3 * self.q * g)
        return Anim(f, 80)

    def A2(self):       # frota las astas
        def f(t):
            k = suave(t, 0, 14); w = suave(t, 12, 20); p = max(0, t - 20); r = onda(p, 20); l = onda(p, 20, .25)
            return self.P(z=-.5 * self.q * (k + .6 * r * w), alza=-3 * k, n=((52 + 9 * r * w) * k, 9 * l * w, 6 * l * w), h=((24 + 5 * r * w) * k, 0, 19 * l * w), rol=1.5 * l * w, ore=(16 * k, 0), rf=dict(z=-1.8 * self.q * k), lf=dict(z=-.6 * self.q * k), rh=dict(z=1.4 * self.q * k), lh=dict(z=1.8 * self.q * k), cola=(6 * k, 12 * onda(p, 10) * w))
        return Anim(f, 60, 20)

    def A3(self):       # se arrodilla, se echa y rumia
        return self.rumia()

    def rumia(self):
        def f(t):
            w = suave(t, 26, 40); p = max(0, t - 40)
            return self.echado(t, n=((-10 + 2 * onda(p, 80)) * w + 26 * tramo(t, 0, 10, 14, 28), 14 * onda(p, 160) * w, 0), h=(4 * w + 1.6 * onda(p, 10) * w, 16 * onda(p, 160, -.05) * w, 2.5 * onda(p, 10, .25) * w),
                               ore=(-10 * tramo(p % 80, 20, 24, 40, 46) * w, 16 * tramo(p % 80, 58, 60, 61, 64) * w), cola=(0, 14 * tramo(p % 40, 10, 14, 20, 28) * onda(p, 8)))
        return Anim(f, 200, 40)

    def A4(self):
        g = self.G3()
        return Anim(lambda t: g.f(t * 46 / 38.0), 38)

    def A5(self):
        return self.vigila()

    def A6(self):       # estira una pata de atras
        def f(t):
            a = tramo(t, 4, 24, 48, 70)
            return self.P(x=.9 * self.q * a, z=-1.4 * self.q * a, alza=3 * a, rol=-2 * a, lh=dict(z=self.Lt * .62 * a, y=1.2 * tramo(t, 4, 12, 16, 26) + 1.0 * tramo(t, 50, 56, 62, 72), pie=30 * a), n=(8 * a, 0, 0), h=(-14 * a, 0, 0), cola=(20 * a, 10 * onda(t, 12) * a), ore=(8 * a, 0))
        return Anim(f, 78)

    def E0(self):
        return self.pastar(60)
    E1 = A1

    def E2(self):       # traba las astas y empuja
        def f(t):
            K = tramo(t, 0, 8, 32, 40); r = onda(t, 14); l = onda(t, 20)
            return self.P(z=(-1.6 - .9 * r) * self.q * K, y=.8 * self.q * K, alza=-6 * K, n=((66 + 5 * r) * K, 7 * l * K, 0), h=((40 + 4 * r) * K, 0, 17 * l * K), rf=dict(z=-2.6 * self.q * K), lf=dict(z=-1.0 * self.q * K), rh=dict(z=(2.4 + .5 * r) * self.q * K), lh=dict(z=(1.6 - .5 * r) * self.q * K), ore=(24 * K, 0), cola=(16 * K, 0))
        return Anim(f, 40)

    def ATAQUE(self):
        return self.topetazo()


class Cebra(Ungulado):
    def A1(self):       # bano de polvo panza arriba
        return self.revuelca(150)

    def A2(self):       # mordisquea el lomo de su companera
        def f(t):
            k = suave(t, 0, 14); p = max(0, t - 14); w = suave(t, 12, 18)
            r = max(0, onda(p, 9))
            return self.P(z=-.6 * self.q * k, n=((26 + 6 * onda(p, 54)) * k, 10 * onda(p, 54, .2) * w, 9 * k), h=((-6 + 7 * r * w) * k, 0, 5 * onda(p, 18) * w), ore=((8 + 6 * onda(p, 54)) * k, 0), cola=(8 * k, 16 * onda(p, 27) * w), cola2=(0, 22 * onda(p, 27, -.2) * w), rh=dict(z=.6 * self.q * k))
        return Anim(f, 68, 14)

    def A3(self):       # dormita de pie, con una pata floja; de vez en cuando da una cabezada
        def f(t):
            k = suave(t, 0, 24); p = max(0, t - 24); c = tramo(p % 80, 44, 60, 61, 66)
            return self.P(x=.8 * self.q * k, rol=-2.5 * k, y=.3 * self.q * k, n=((40 + 1.5 * onda(p, 40) + 7 * c) * k, 0, 0), h=((14 + 5 * c) * k, 0, 0), ore=((12 + 4 * onda(p, 40)) * k, 24 * k), lh=dict(z=-1.0 * self.q * k, y=.5 * k, pie=38 * k), cola=(0, 14 * tramo(p % 40, 8, 12, 20, 28) * onda(p, 10)))
        return Anim(f, 104, 24)

    def A4(self):       # se encabrita y patea el aire
        def f(t):
            c = curva(t, (0, 0), (5, 1), (9, 0)); K = curva(t, (5, 0), (14, 1), (30, .96), (39, 0), (44, 0)); d = curva(t, (36, 0), (40, 1), (44, 0)); q = self.q
            r, l = onda(t, 9), onda(t, 9, .5)
            z = suave(K, .02, .3)
            return self.P(alza=-4 * c + 44 * K, z=.8 * q * c + 3.0 * q * K, y=1.0 * q * c - 1.6 * q * K + 1.0 * q * d, n=(10 * c - 26 * K, 0, 0), h=(6 * c + 26 * K, 0, 4 * r * K), ore=(24 * K, 0),
                          rf=dict(ang=((-62 + 20 * r) * K, (74 - 34 * r) * K, 22 * K)) if z > 0 else {}, lf=dict(ang=((-62 + 20 * l) * K, (74 - 34 * l) * K, 22 * K)) if z > 0 else {}, rh=dict(z=-1.0 * q * K), lh=dict(z=.8 * q * K), cola=(24 * K, 14 * onda(t, 14) * K), cola2=(10 * K, 0))
        return Anim(f, 46)

    def E0(self):       # coz: carga el peso delante, encoge y suelta las dos patas atras
        def f(t):
            c = curva(t, (0, 0), (3.5, 1), (6, 0)); g = curva(t, (3, 0), (6.5, 1), (8, .9), (14, 0)); q = self.q
            z = curva(t, (1.5, 0), (4, 1), (9.5, 1), (13, 0))
            pata = lambda s: dict(ang=((-26 * c + (76 + s) * g) * z, (76 * c + 6 * g) * z, (10 * c + 34 * g) * z)) if z > .001 else {}
            return self.P(z=-2.0 * q * max(c, g), y=.6 * q * c - .8 * q * g, alza=-6 * c - 22 * g, n=(24 * c + 34 * g, 0, 0), h=(-10 * g, 0, 0), ore=(28 * max(c, g), 0), rh=pata(0), lh=pata(-7), rf=dict(z=-1.2 * q * g), lf=dict(z=-.5 * q * g), cola=(44 * g, 0))
        return Anim(f, 14)

    def E1(self):
        return self.pastar(60)

    def ATAQUE(self):
        return self.E0()


class Elefante(Base):
    calma = .7
    boca = False

    def tr(self, a, b, c, z=0, y=0):
        return {'trunk': (a, y, z), 'trunk2': (b, 0, z * .9), 'trunk3': (c, 0, z * .8)}

    def _bajar(self, k):
        return dict(h=(16 * k, 0, 0), mas=self.tr(6 * k, 4 * k, -30 * k))

    def baja(self, k=1.0, meta=None, **o):
        d = self._bajar(k)
        for a, v in o.items():
            if a in ('h', 'n'):
                d[a] = tuple(p + r for p, r in zip(d.get(a, (0, 0, 0)), v))
            elif a not in ('jaw',):
                d[a] = v
        return d

    def orejas(self, a, m=None):
        m = dict(m or {}); m['right_ear'] = (0, -a, 0); m['left_ear'] = (0, a, 0); return m

    def REPOSO(self):   # la trompa explora sola y las orejas abanican despacio
        def f(t):
            s = onda(t, 160); q = self.q
            return self.P(x=.3 * q * s, rol=.6 * s, h=(1.5 * onda(t, 80, .2), 3 * onda(t, 160, .3), -.5 * s), cola=(3, 9 * onda(t, 40)), cola2=(0, 14 * onda(t, 40, -.2)),
                          mas=self.orejas(12 + 12 * onda(t, 53.333), self.tr(5 * onda(t, 80), 7 * onda(t, 80, -.12), 12 * onda(t, 80, -.24), 6 * onda(t, 160, .1))))
        return Anim(f, 160, 0)

    def lanza(self):    # llena la trompa abajo y se la echa por el lomo (en cada vuelta de 50, sale del 28 al 44)
        def f(t):
            k = suave(t, 0, 12) if t < 50 else 1; p = t % 50.0
            a = curva(p, (0, 0), (18, 0), (27, 1), (43, 1), (50, 0)); ch = tramo(p, 4, 7, 14, 18); v = onda(t, 5) * tramo(p, 27, 29, 42, 45); L = 1 - a
            return self.P(alza=2 * a, h=((14 * L - 16 * a) * k, 0, 2 * v), cola=(4, 16 * onda(p, 25)), cola2=(0, 20 * onda(p, 25, -.2)),
                          mas=self.orejas((8 + 30 * a) * k, self.tr((8 * L - 112 * a + 3 * v) * k, ((4 + 5 * ch * onda(p, 7)) * L - 48 * a) * k, ((-38 + 10 * ch * onda(p, 7)) * L - 44 * a + 6 * v) * k, 5 * L * ch * onda(p, 14))), rf=dict(z=-1.0 * self.q * k))
        return Anim(f, 100, 50)
    A1 = lanza
    A3 = lanza

    def A2(self):       # arranca hierba con la trompa (tick 28 de cada 60) y se la lleva a la boca (tick 50)
        def f(t):
            k = suave(t, 0, 12) if t < 60 else 1; p = t % 60.0
            a = curva(p, (0, 0), (32, 0), (44, 1), (53, 1), (60, 0)); en = tramo(p, 12, 20, 34, 46); ti = tramo(p, 24, 28, 29, 33); L = 1 - a; m = tramo(p, 0, 3, 12, 20) + tramo(p, 50, 53, 59, 60)
            return self.P(alza=-1.5 * L * k, h=((17 * L - 4 * a - 5 * ti) * k + 1.5 * m * onda(p, 10), 0, 2.5 * m * onda(p, 10, .25)), cola=(4, 14 * onda(p, 30)), cola2=(0, 18 * onda(p, 30, -.2)),
                          mas=self.orejas(10 + 8 * onda(p, 30), self.tr((8 * L - 14 * a - 12 * ti) * k, (3 * L + 62 * a) * k, ((-30 - 26 * en) * L + 72 * a) * k, 9 * ti + 6 * onda(p, 60) * L)), lf=dict(z=-1.2 * self.q * k))
        return Anim(f, 120, 60)

    def A4(self):       # se abanica (una vez cada 18 ticks) y mece la trompa
        def f(t):
            k = suave(t, 0, 12); p = max(0, t - 18)
            a = .5 - .5 * math.cos(2 * math.pi * t / 18.0)
            return self.P(x=.5 * self.q * onda(p, 72) * k, rol=1.2 * onda(p, 72) * k, h=(-3 * k, 0, 3 * onda(p, 72) * k), cola=(4, 18 * onda(p, 24) * k), cola2=(0, 24 * onda(p, 24, -.2) * k),
                          mas=self.orejas(58 * a * k, self.tr(4 * k, 0, -26 * k, 20 * onda(p, 72) * k)), rh=dict(z=-1.2 * self.q * k, pie=20 * k))
        return Anim(f, 90, 18)

    def E1(self):       # barrita
        def f(t):
            c = curva(t, (0, 0), (5, 1), (9, 0)); g = curva(t, (4, 0), (10, 1), (22, .95), (30, 0)); v = onda(t, 5) * g
            return self.P(z=.8 * self.q * c - .5 * self.q * g, alza=-2 * c + 4 * g, h=(10 * c - 20 * g + v, 0, 2 * v), rf=dict(z=-1.2 * self.q * g), cola=(24 * g, 0), mas=self.orejas(62 * g + 8 * c, self.tr(20 * c - 100 * g + 3 * v, 24 * c - 36 * g, -16 * c - 42 * g + 6 * v)))
        return Anim(f, 30)

    def ATAQUE(self):   # embiste con los colmillos
        def f(t):
            c = curva(t, (0, 0), (3, 1), (6, 0)); g = curva(t, (2.5, 0), (6.5, 1), (8, .9), (14, 0)); q = self.q
            return self.P(z=1.4 * q * c - 2.6 * q * g, alza=2 * c - 4 * g, h=(-8 * c + 24 * g - 30 * curva(t, (7, 0), (10, 1), (14, 0)), 0, 0), rf=dict(z=-2.2 * q * g), lh=dict(z=1.0 * q * g), cola=(24 * g, 0), mas=self.orejas(60 * max(c, g), self.tr(30 * g, 58 * g, 50 * g)))
        return Anim(f, 14)

    def _con(self, a, fn):
        """Anade trompa y orejas a un gesto comun."""
        def f(t):
            m = a.f(t)
            for k, v in fn(t).items():
                k = self.b.ruta.get(k, k); m[k] = m.get(k, np.zeros(6)) + np.array([0, 0, 0] + [x * RAD for x in v])
            return m
        return Anim(f, a.dura, a.bucle)

    def G0(self):
        return self._con(Base.G0(self), lambda t: self.orejas(26 * tramo(t, 4, 14, 66, 80), self.tr(0, 0, 0, 10 * onda(t, 42))))

    def G1(self):
        def f(t):
            k = tramo(t, 0, 16, 68, 88)
            return self.P(h=(15 * k, 10 * onda(t, 44) * k, 0), mas=self.orejas(12 * k, self.tr(10 * k, (4 + 5 * onda(t, 12)) * k, (-36 + 14 * onda(t, 9)) * k, 12 * onda(t, 44) * k)))
        return Anim(f, 88)

    def G2(self):
        return self._con(Base.G2(self), lambda t: self.tr(0, -8 * tramo(t, 0, 9, 56, 66), -30 * tramo(t, 0, 9, 56, 66)))

    def G3(self):
        return self._con(Base.G3(self), lambda t: self.orejas(34 * tramo(t, 4, 8, 26, 38) * (.5 + .5 * onda(t, 7)), self.tr(0, 0, 0, 20 * tramo(t, 6, 10, 28, 40) * onda(t, 9))))

    def G4(self):       # se mete la trompa en la boca
        def f(t):
            k = tramo(t, 0, 16, 42, 60)
            return self.P(h=(-6 * k + 2 * onda(t, 10) * k, 0, 0), mas=self.orejas(14 * k, self.tr(-14 * k, 62 * k, (74 + 6 * onda(t, 10)) * k)))
        return Anim(f, 60)

    def G5(self):       # se rasca el costado con la trompa
        def f(t):
            k = tramo(t, 0, 16, 62, 80); r = onda(t, 13) * tramo(t, 16, 20, 58, 66)
            return self.P(h=(4 * k, 20 * k, 4 * k), rol=1.5 * k, mas=self.orejas(20 * k, self.tr((16 + 5 * r) * k, (30 + 6 * r) * k, 28 * k, -20 * k)))
        return Anim(f, 80)

    def G6(self):       # descansa una pata de atras y levanta la trompa
        def f(t):
            k = tramo(t, 0, 20, 62, 82)
            return self.P(h=(-12 * k, 0, 0), alza=2 * k, lh=dict(z=2.2 * self.q * k, pie=20 * k), mas=self.orejas(20 * k, self.tr(-58 * k, -20 * k + 4 * onda(t, 20) * k, -34 * k)))
        return Anim(f, 82)

    def G8(self):       # huele el aire con la trompa en alto
        def f(t):
            k = tramo(t, 0, 14, 70, 88); g = curva(t, (10, 0), (24, 14), (44, 12), (56, -14), (70, -12), (84, 0))
            return self.P(h=(-8 * k, g, 0), mas=self.orejas(48 * k, self.tr(-66 * k, (-26 + 5 * onda(t, 20)) * k, (56 + 9 * onda(t, 11)) * k, g * .4)))
        return Anim(f, 88)


class Jirafa(Base):
    calma = .6
    morro = 23.0

    def _bajar(self, k):
        L = self.L                 # abre las manos y baja el cuello entero
        return dict(alza=-13 * k, y=.6 * k, n=(94 * k, 0, 0), n2=(22 * k, 0, 0), h=(-38 * k, 0, 0), rf=dict(z=-3.0 * k, x=5.2 * k), lf=dict(z=-3.0 * k, x=5.2 * k))

    def A1(self):
        return self.beber(16, 140, 6)

    def A2(self):       # echada, con el cuello curvado y la cabeza sobre la grupa
        def f(t):
            w = suave(t, 24, 50); p = max(0, t - 50)
            return self.echado(t, n=(-46 * w + 16 * tramo(t, 0, 10, 14, 28) + .6 * onda(p, 60) * w, 0, 17 * w), n2=(-(96 + .8 * onda(p, 60)) * w, 0, 0), h=(-52 * w, 0, -8 * w), ore=(10 * w, 16 * w), cola=(10 * w, 0))
        return Anim(f, 170, 50)

    def echado(self, t=99, respira=True, **o):
        E = suave(t, 2, 30)
        d = dict(suelo=E, alza=-6 * tramo(t, 0, 10, 14, 30), y=(onda(t, 60) * .3 * suave(t, 30, 44) if respira else 0), rf=dict(ang=(-82 * E, 162 * E, 24 * E)), lf=dict(ang=(-82 * E, 162 * E, 24 * E)),
                 rh=dict(ang=(-74 * E, 150 * E, 20 * E), ab=-6 * E), lh=dict(ang=(-74 * E, 150 * E, 20 * E), ab=-6 * E))
        d.update(o)
        return self.P(**d)

    def A3(self):       # "necking": lanza el cuello de lado a lado con todo el cuerpo (golpe cada 32 ticks)
        def f(t):
            k = suave(t, 0, 12); q = 1.0; s, s2, s3 = onda(t, 64), onda(t, 64, -.09), onda(t, 64, -.17)
            return self.P(x=-1.2 * s * k, rol=3 * s * k, n=(10 * k, 0, 30 * s * k), n2=(4 * k, 0, 24 * s2 * k), h=(-6 * k, 0, 18 * s3 * k), rf=dict(x=1.5 * k), lf=dict(x=1.5 * k), rh=dict(x=.8 * k), lh=dict(x=.8 * k), cola=(4 * k, -14 * s2 * k))
        return Anim(f, 128, 64)

    def A4(self):       # saca la lengua y se relame
        def f(t):
            k = tramo(t, 4, 16, 62, 78); l = tramo(t, 14, 22, 58, 68)
            return self.P(n=(-3 * k, 0, 0), h=(-16 * k, 6 * onda(t, 40) * k, 5 * onda(t, 40, .2) * k), jaw=(12 + 4 * onda(t, 14)) * k, mas={'tongue': (0, 0, -3.2 * l, (-28 - 30 * onda(t, 22)) * l, 36 * onda(t, 34) * l, 0)}, ore=(0, 10 * onda(t, 22) * k))
        return Anim(f, 80)

    def E0(self):       # ramonea en la copa
        def f(t):
            k = tramo(t, 0, 12, 58, 70); w = tramo(t, 12, 16, 54, 60); ti = max(0, onda(t, 18)) ** 3 * w
            return self.P(alza=2 * k, y=-.3 * k, n=(-16 * k, 5 * onda(t, 54) * w, 0), n2=(-10 * k, 0, 0), h=((-26 + 8 * ti) * k, 9 * onda(t, 36) * w, 4 * onda(t, 18) * w), jaw=(5 + 9 * (.5 + .5 * onda(t, 8))) * w, mas={'tongue': (0, 0, -2.2 * ti, -20 * ti, 0, 0)}, ore=(0, 8 * onda(t, 24) * w), cola=(0, 14 * onda(t, 28) * k))
        return Anim(f, 70)

    def REPOSO(self):   # el cuello se mece como un arbol y rumia
        def f(t):
            s = onda(t, 160)
            return self.P(x=.4 * s, rol=.5 * s, n=(1.5 * onda(t, 80), 3 * onda(t, 160, .1), 1.2 * s), n2=(1.5 * onda(t, 80, -.12), 0, 1.2 * onda(t, 160, -.06)), h=(1.6 * onda(t, 80, -.2), 4 * onda(t, 160, .2), 0), jaw=4 * (.5 + .5 * onda(t, 10)) * tramo(t, 30, 40, 100, 110),
                          cola=(2, 9 * onda(t, 40)), cola2=(0, 0), ore=(0, 14 * tramo(t, 60, 62, 63, 66) + 12 * tramo(t, 130, 132, 133, 136)))
        return Anim(f, 160, 0)

    def G1(self):       # baja medio cuello a curiosear
        def f(t):
            k = tramo(t, 0, 22, 62, 86)
            return self.P(alza=-3 * k, n=(46 * k, 8 * onda(t, 44) * k, 0), n2=(12 * k, 0, 0), h=((-14 + 3 * onda(t, 8)) * k, 8 * onda(t, 44) * k, 0), ore=(-10 * k, 0), rf=dict(z=-1.5 * k))
        return Anim(f, 88)

    def ATAQUE(self):   # cabezazo de lado
        def f(t):
            c = curva(t, (0, 0), (4, 1), (7, 0)); g = curva(t, (3, 0), (7, 1), (9, .85), (14, 0)); v = -c + 1.4 * g
            return self.P(x=-1.0 * v, rol=3 * v, n=(34 * g, 0, 20 * v), n2=(10 * g, 0, 16 * v), h=(-10 * g, 0, 12 * v), rf=dict(x=1.5 * g, z=-2 * g), lf=dict(x=1.5 * g))
        return Anim(f, 14)


class PandaRojo(Base):
    boca = False
    cola_suelo = (14, 0)

    def erguido(self, K, **o):
        """De pie sobre las patas de atras, con la cola de apoyo."""
        q = self.q
        d = dict(alza=64 * K, z=3.4 * q * K, y=-2.6 * q * K, rh=dict(z=-1.0 * q * K, x=.5 * K), lh=dict(z=-1.0 * q * K, x=.5 * K), rf=dict(ang=(-52 * K, 46 * K, 20 * K), ab=-6 * K), lf=dict(ang=(-52 * K, 46 * K, 20 * K), ab=-6 * K), cola=(18 * K, 0))
        d.update(o)
        return d

    def A1(self):       # se yergue a mirar
        def f(t):
            K = suave(t, 0, 14); p = max(0, t - 16); g = 26 * curva(p % 80, (0, 0), (10, 1), (34, .9), (46, -1), (70, -.9), (80, 0))
            return self.P(**self.erguido(K, h=((-4 + 2 * onda(p, 20)) * K, g, 0), x=.3 * self.q * onda(p, 40), rol=1.5 * onda(p, 40), ore=(-14 * K, 0), cola2=(0, 14 * onda(p, 40))))
        return Anim(f, 96, 16)

    def A2(self):       # erguido, se frota la cara con las dos manos
        def f(t):
            K = suave(t, 0, 14); w = suave(t, 12, 20); p = max(0, t - 20); r, l = onda(p, 12), onda(p, 12, .5)
            d = self.erguido(K, h=((16 + 5 * r) * w, 7 * onda(p, 24) * w, 6 * l * w), cola2=(0, 10 * onda(p, 48)))
            d['rf'] = dict(ang=((-52 - 44 * w + 13 * r * w) * K, (46 + 30 * w - 18 * r * w) * K, 10 * K), ab=(-6 + 14 * w) * K); d['lf'] = dict(ang=((-52 - 44 * w + 13 * l * w) * K, (46 + 30 * w - 18 * l * w) * K, 10 * K), ab=(-6 + 14 * w) * K)
            return self.P(**d)
        return Anim(f, 68, 20)

    def A3(self):
        g = self.G1()
        return Anim(g.f, 88)

    def A4(self):
        def f(t):
            S = suave(t, 0, 14); w = suave(t, 10, 18); r = onda(max(0, t - 20), 8) * suave(t, 16, 22)
            s = mezclar(self.sentado(), self.sentado(rol=7, h=(14, 18 + 2 * r, 22 + 4 * r), lh=dict(ang=(-96 + 15 * r, 54 - 18 * r, -6 + 12 * r), ab=-8), ore=(0, 10 + 8 * r)), w)
            return mezclar(self.P(), s, S) if S < 1 else s
        return Anim(f, 60, 20)

    def A5(self):
        g = self.G7()
        return Anim(lambda t: g.f(t * 72 / 88.0), 88)

    def A6(self):
        g = self.G6()
        return Anim(lambda t: g.f(t * 82 / 110.0), 110)

    def E0(self):       # susto: brinca, se pone de pie y levanta los brazos
        def f(t):
            s = curva(t, (0, 0), (3, 1), (6, 0)); K = curva(t, (1, 0), (6, 1), (22, 1), (30, 0)); v = onda(t, 5) * tramo(t, 6, 8, 20, 24)
            d = self.erguido(K, h=(-6 * K, 2 * v, 0), ore=(-10 * K, 0), x=.2 * v)
            d['y'] -= 2.4 * self.q * s; d['rf'] = dict(ang=((-128 + 3 * v) * K, 16 * K, 20 * K), ab=-24 * K); d['lf'] = dict(ang=((-128 - 3 * v) * K, 16 * K, 20 * K), ab=-24 * K)
            return self.P(**d)
        return Anim(f, 30)

    def E1(self):       # sentado, come bambu a dos manos
        def f(t):
            S = tramo(t, 0, 12, 68, 80); r = .5 + .5 * onda(t, 7); lle = .5 + .5 * onda(t, 28)
            s = self.sentado(alza=50, h=(10 + 4 * r, 5 * onda(t, 56), 4 * onda(t, 14)), rf=dict(ang=(-66 - 12 * lle, 58 + 12 * lle, 14), ab=6), lf=dict(ang=(-66 - 12 * lle, 58 + 12 * lle, 14), ab=6), ore=(0, 6 * r))
            return mezclar(self.P(), s, S)
        return Anim(f, 80)

    def SENTADO(self):
        def f(t):
            S = suave(t, 0, 14); p = max(0, t - 16)
            s = self.sentado(alza=44, h=(4 + 2 * onda(p, 80), 14 * onda(p, 160), 0), rf=dict(ang=(-40, 38, 16), ab=2), lf=dict(ang=(-40, 38, 16), ab=2), cola=(self.cola_suelo[0], 14 * onda(p, 80)), cola2=(0, 18 * onda(p, 80, -.15)))
            return mezclar(self.P(), s, S) if S < 1 else s
        return Anim(f, 176, 16)


ANIMALES = {'leon': Leon, 'tigre': Tigre, 'leopardo_nieves': LeopardoNieves, 'lobo_iberico': LoboIberico, 'oso_pardo': OsoPardo, 'ciervo': Ciervo,
            'elefante': Elefante, 'jirafa': Jirafa, 'cebra': Cebra, 'panda_rojo': PandaRojo}
