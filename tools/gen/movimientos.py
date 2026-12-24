"""Todos los movimientos de cada animal, hechos con animador.py. Clave: Ak = accion propia k, Ek = animacion especial k,
Gk = gesto comun k, Vk = estado propio k (valor[k]), y REPOSO, NADAR, ATAQUE, ACECHO, SENTADO, AGRESIVO. Los tiempos van en ticks (20 por segundo)."""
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
        if self.b.patas:
            self.L = 24 - self.b.patas['rf' if 'rf' in self.b.patas else 'rh']['hip'][1]           # altura del hombro
            self.Lt = 24 - self.b.patas['rh']['hip'][1]
        else:                                   # cetaceos y serpientes
            self.L = self.Lt = 10.0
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
            if n in ('REPOSO', 'NADAR', 'VOLAR', 'PLANEAR', 'PICADO', 'ATAQUE', 'ATAQUE1', 'ACECHO', 'SENTADO', 'AGRESIVO') or (len(n) == 2 and n[0] in 'AEGV' and n[1].isdigit()):
                if getattr(self, n) is not None:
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


# ---- grupo 2
def _a(g, dura, base=82):
    """Un gesto comun estirado o encogido a la duracion de la accion."""
    return Anim(lambda t: g.f(t * base / float(dura)), dura)


class Guepardo(Felino):
    def A1(self):       # se sienta erguido a vigilar la sabana
        def f(t):
            S = suave(t, 0, 18); p = max(0, t - 18); g = 26 * curva(p % 80, (0, 0), (12, 1), (34, .9), (48, -1), (70, -.9), (80, 0))
            s = self.sentado(h=(-7 + 1.5 * onda(p, 40), g, 0), ore=(-14 * tramo(p % 80, 8, 12, 60, 68), 8 * tramo(p % 40, 20, 22, 23, 26)), cola=(self.cola_suelo[0], 14 * onda(p, 80)), cola2=(0, 20 * onda(p, 80, -.15)))
            return mezclar(self.P(), s, S) if S < 1 else s
        return Anim(f, 98, 18)

    def A2(self):       # llama como un pajaro: un pio cada 10 ticks (suena en el 6)
        def f(t):
            w = tramo(t, 0, 5, 58, 70); u = t % 10.0; c = curva(u, (2, 0), (5.5, 1), (7.5, .6), (10, 0)) * w; q = self.q
            return self.P(alza=2 * w, z=-.4 * q * c, h=(-8 * w - 7 * c, 12 * onda(t, 60) * w, 4 * c), hd=(0, -.7 * q * c), jaw=24 * c, ore=(-10 * w + 14 * c, 0), rf=dict(z=-.9 * q * w), cola=(8 * w, 10 * onda(t, 20) * w), cola2=(6 * w, 18 * onda(t, 20, -.2) * w))
        return Anim(f, 70)

    def A3(self):
        return self.tumba()

    def A4(self):
        return self.revuelca()

    def A5(self):
        return _a(self.G6(), 90)
    A6 = Felino.lame

    def V1(self):       # agotado tras la carrera: tumbado y jadeando
        def f(t):
            j = onda(t, 8); m = self.echado(99, respira=False, y=.35 * self.q * (.5 + .5 * j), h=(6 + 2.5 * j, 6 * onda(t, 80), 0), hd=(.6 * self.q, -.5 * self.q), jaw=26 + 6 * j, ore=(14, 10), cola2=(0, 10 * onda(t, 80)))
            return m
        return Anim(f, 80, 0)


class Jaguar(Felino):
    def A1(self):       # al borde del agua: tantea y suelta zarpazos (salpica en el 6 de cada 14)
        def f(t):
            k = suave(t, 0, 5) if t < 14 else 1; p = t % 14.0; q = self.q
            c = curva(p, (0, .9), (2, 1), (5, 0), (9, 0), (14, .9)); g = curva(p, (2, 0), (6, 1), (8, .8), (12, 0)); z = k
            d = self.baja(k * .55, h=(-6 + 5 * g, -6 * c + 9 * g, 0), rol=(2.5 * c - 4 * g) * k, x=-.7 * q * k, ore=(-16 * k, 0), cola=(0, 18 * onda(t, 28)), cola2=(0, 26 * onda(t, 28, -.18)), jaw=0)
            d['rf'] = dict(ang=((-34 - 40 * c - 36 * g) * z, (40 + 40 * c - 26 * g) * z, (10 + 12 * g) * z), ab=(10 * c - 18 * g) * z)
            return self.P(**d)
        return Anim(f, 28, 14)

    def A2(self):
        return self.rastrea(18)

    def rastrea(self, periodo, hoci=.97):
        """Hocico pegado al suelo, siguiendo un olor de lado a lado; aspira al compas del sonido."""
        def f(t):
            k = suave(t, 0, 14); p = max(0, t - periodo); w = suave(t, 12, 20); B = periodo * 4
            return self.P(**self.baja(k * (hoci + .03 * onda(p, periodo)), h=(2.5 * onda(p, periodo / 2.0) * w, 17 * onda(p, B) * w, 0), gui=3 * onda(p, B) * w, n=(0, 10 * onda(p, B) * w, 0),
                                      rf=dict(z=-1.6 * self.q * k), cola=(4 * k, 12 * onda(p, B / 2.0) * w), cola2=(0, 16 * onda(p, B / 2.0, -.15) * w), ore=(-12 * k, 0)))
        return Anim(f, periodo * 5, periodo)

    def A3(self):
        return _a(self.G6(), 90)

    def A4(self):
        return self.tumba(.55)
    A5 = Felino.lame

    def A6(self):
        return self.vigila()

    def ATAQUE(self):   # el mordisco del jaguar: salta, agarra con las dos zarpas y muerde ladeado
        def f(t):
            q = self.q; c = curva(t, (0, 0), (3, 1), (6, 0)); g = curva(t, (2.5, 0), (6, 1), (10, .85), (14, 0)); z = curva(t, (2, 0), (5, 1), (9, 1), (14, 0)); s = tramo(t, 6, 7, 10, 13) * onda(t, 4)
            pata = lambda a: dict(ang=((-30 * c - 78 * g + a) * z, (66 * c + 22 * g) * z, 18 * g * z), ab=-12 * z) if z > .001 else {}
            return self.P(z=1.8 * q * c - 3.4 * q * g, y=1.8 * q * c - .8 * q * g, alza=-5 * c + 16 * g, h=(6 * c + 6 * g, 8 * s, 18 * g + 6 * s), hd=(1 * q * c, -1.0 * q * g), jaw=curva(t, (0, 0), (4, 54), (6.5, 50), (8, 6), (14, 0)), ore=(30 * max(c, g), 0),
                          rf=pata(0), lf=pata(6), rh=dict(z=1.6 * q * g, pie=14 * g), lh=dict(z=1.0 * q * g, pie=10 * g), cola=(20 * g, 0))
        return Anim(f, 14)


class Lince(Felino):
    cola_suelo = (0, 0)

    def A1(self):       # salto de ratonero: se encoge, sube en arco y cae de morros con las manos juntas (cada 16 ticks)
        def f(t):
            p = t % 16.0; q = self.q
            c = curva(p, (0, .4), (4, 1), (6.5, 0)) + curva(p, (13, 0), (15.5, .45), (16, .4)); v = curva(p, (5.5, 0), (10, 1), (14, 0)); a = curva(p, (5, 0), (7.5, 1), (10.5, 0), (13.5, -1), (16, 0))
            w = 1.0 if t < 46 else 1 - suave(t, 46, 50)
            if v < .02:
                return self.P(y=2.6 * q * c * w, alza=8 * a * w, h=(12 * c * w, 0, 0), hd=(1.2 * q * c * w, -.6 * q * c * w), ore=(-16 * w, 0))
            return self.P(y=2.6 * q * c - 9 * q * v, alza=24 * a, h=(10 - 16 * a, 0, 0), ore=(-10 + 20 * v, 0), rf=dict(ang=(-58 * v - 14 * a, 40 * v, 30 * v), ab=6 * v), lf=dict(ang=(-54 * v - 14 * a, 40 * v, 30 * v), ab=6 * v),
                          rh=dict(ang=(40 * v, 26 * v, 24 * v)), lh=dict(ang=(46 * v, 26 * v, 24 * v)), cola=(16 * v, 0))
        return Anim(f, 50)

    def A2(self):       # escucha: quieto, orejas adelante, ladea la cabeza hacia el ruido
        def f(t):
            w = suave(t, 0, 12); p = max(0, t - 12) % 80
            g = curva(p, (0, 0), (6, 18), (26, 17), (32, -20), (56, -19), (64, 8), (74, 6), (80, 0)); r = curva(p, (0, 0), (8, 12), (26, 11), (34, -13), (56, -12), (66, 0))
            return self.P(alza=3 * w, y=.4 * self.q * w, h=(4 * w, g * w, r * w), hd=(0, -.6 * self.q * w), ore=((-20 - 6 * tramo(p, 40, 42, 44, 47)) * w, 10 * w * (tramo(p, 14, 16, 17, 20) + tramo(p, 46, 48, 49, 52))), rf=dict(ang=(-22 * w, 46 * w, 8 * w)), cola=(8 * w, 14 * onda(p, 10) * tramo(p, 20, 24, 30, 36)))
        return Anim(f, 92, 12)

    def A3(self):
        return self.tumba(.5)

    def A4(self):       # mete el morro en la nieve
        return Jaguar.rastrea(self, 18, 1.0)

    def A5(self):
        return _a(self.G6(), 90)
    A6 = Felino.lame

    def E0(self):       # se acicala (50 ticks): sentado, lame la zarpa
        a = self.lame()

        def f(t):
            K = 1 - suave(t, 38, 50)
            return mezclar(self.P(), a.f(min(t * 1.35, 67)), K)
        return Anim(f, 50)

    def V1(self):       # en el aire tras saltar sobre la presa
        def f(t):
            return self.P(alza=10, h=(-4, 0, 0), jaw=24, ore=(14, 0), rf=dict(ang=(-70, 24, 26), ab=-6), lf=dict(ang=(-64, 24, 26), ab=-6), rh=dict(ang=(52, 16, 26)), lh=dict(ang=(58, 16, 26)), cola=(12, 0))
        return Anim(f, 8, 0)


class OsoPolar(OsoPardo):
    def A1(self):       # tumbado junto al agujero, inmovil; zarpazo en el 90 de cada 100
        def f(t):
            E = suave(t, 2, 26); p = t % 100.0; q = self.q; w = suave(t, 22, 40)
            c = curva(p, (76, 0), (86, 1), (89, 0)); g = curva(p, (86, 0), (90, 1), (93, .8), (100, 0)); al = max(c, g)
            d = dict(h=((4 + 1.5 * onda(p, 50)) * w, 6 * onda(p, 100) * w * (1 - al), 0), hd=((2.2 - 1.2 * al) * q * w, -.8 * q * w), jaw=22 * g, ore=(-10 * w + 26 * al, 0), alza=8 * al * w)
            if al > .001:
                d['rf'] = dict(ang=(-84 + 10 * c * -3 - 20 * g, 10 + 60 * c, 10 + 20 * g), ab=8 * c - 16 * g, z=0)
            m = self.echado(t, **d)
            return m
        return Anim(f, 200, 100)

    def A2(self):       # rompe el hielo: se alza y cae con las dos manos (golpe en el 24 de cada 30)
        def f(t):
            p = t % 30.0; q = self.q
            K = curva(p, (0, 0), (4, -.06), (14, 1), (19, 1), (24, 0), (30, 0)); g = curva(p, (20, 0), (24, 1), (26, .7), (30, 0)); K = max(0, K)
            z = suave(K, .02, .25)
            return self.P(alza=44 * K - 7 * g, y=-2.0 * q * K + 1.0 * q * g, z=2.0 * q * K - .8 * q * g, h=(-8 * K + 16 * g, 0, 0), jaw=14 * K, ore=(14 * max(K, g), 0),
                          rf=dict(ang=((-96 * K) * z, 30 * K * z, 24 * K * z), ab=6 * z) if z > .001 else dict(z=-1.4 * q * g), lf=dict(ang=((-96 * K) * z, 30 * K * z, 24 * K * z), ab=6 * z) if z > .001 else dict(z=-1.4 * q * g), rh=dict(z=-.6 * q * K), lh=dict(z=-.6 * q * K))
        return Anim(f, 30, 0)

    def A3(self):
        return self.revuelca(150)

    def A4(self):       # olfatea el viento, hocico en alto (aspira en el 10 de cada 25)
        def f(t):
            w = tramo(t, 0, 10, 68, 80); s = max(0, onda(t - 4, 25)) ** 2
            return self.P(alza=4 * w, z=-.4 * self.q * w, h=((-24 - 6 * s) * w, 16 * onda(t, 80) * w, 0), hd=(0, -.5 * self.q * s * w), jaw=3 * s * w, ore=(-10 * w, 0), rf=dict(z=-1.6 * self.q * w), rol=1.5 * onda(t, 80) * w)
        return Anim(f, 80)

    def V1(self):       # erguido, plantando cara
        def f(t):
            v = onda(t, 40)
            d = self.pie(1, h=(-6 + 2 * v, 10 * onda(t, 80), 0), jaw=26 + 5 * onda(t, 10), ore=(14, 0), rol=1.5 * v)
            d['rf'] = dict(ang=(-40 + 6 * v, 42, 26), ab=-10); d['lf'] = dict(ang=(-40 - 6 * v, 42, 26), ab=-10)
            return self.P(**d)
        return Anim(f, 80, 0)


class LoboArtico(LoboIberico):
    def A1(self):
        return Jaguar.rastrea(self, 18, 1.0)

    def A2(self):       # cava con las dos manos, una zarpada cada 7 ticks
        def f(t):
            k = suave(t, 0, 7); w = suave(t, 3, 7); q = self.q
            def cava(f0):
                u = (t / 14.0 + f0) % 1.0
                return dict(z=curva(u, (0, -4.6), (.45, 2.2), (.7, -1), (1, -4.6)) * q * w, y=curva(u, (0, .4), (.08, 0), (.45, 0), (.7, 2.6), (1, .4)) * q * w)
            return self.P(**{**self.baja(k * .9, h=(3 * onda(t, 7) * w, 7 * onda(t, 28) * w, 0), y=.5 * q * k, rol=2.5 * onda(t, 14) * w, ore=(12 * k, 0), cola=(20 * k, 16 * onda(t, 14) * w)), 'rf': cava(.07), 'lf': cava(.57), 'rh': dict(z=.8 * q * k), 'lh': dict(z=-.4 * q * k)})
        return Anim(f, 36, 8)

    def A3(self):       # se enrosca con la cola sobre el morro
        def f(t):
            w = suave(t, 24, 48); p = max(0, t - 48)
            return self.echado(t, h=(8 * w, (52 + 1.5 * onda(p, 80)) * w, 6 * w), hd=(3.8 * self.q * w, .4 * self.q * w), ore=(10 * w - 14 * tramo(p % 80, 50, 53, 58, 62), 0), cola=(self.cola_suelo[0] * .6 * suave(t, 2, 26), -78 * w))
        return Anim(f, 208, 48)

    def A4(self):
        return self.revuelca(130)

    def A5(self):       # aulla de pie (suena en el 6 y en el 56)
        def f(t):
            p = t % 50.0; w = tramo(t, 0, 5, 98, 110)
            a = curva(p, (0, .25), (7, 1), (30, .92), (36, 1.03), (44, .3), (50, .25)) * w; q = self.q
            return self.P(alza=3 * w, h=(-52 * a + 1.2 * onda(t, 6) * a, 0, 0), hd=(-.4 * q * a, .7 * q * a), jaw=(19 + 4 * onda(t, 11)) * suave(a, .3, .8), ore=(26 * a, 4 * a), rf=dict(z=-.8 * q * w), cola=(-4 * w, 0))
        return Anim(f, 110)

    def A6(self):
        return _a(self.G6(), 90)

    def E0(self):       # aullido corto de noche
        a = LoboIberico.E1(self)
        return Anim(lambda t: a.f(t * 80 / 60.0), 60)

    def E1(self):
        return self.pastar(60)


class Reno(Ciervo):
    def A1(self):
        return self.rumia()

    def A2(self):
        return _a(self.G3(), 40, 46)

    def A3(self):       # retoza: brinca con las cuatro patas (salto en el 6 de cada 20) y cabecea
        def f(t):
            p = t % 20.0; q = self.q; s = 1 if int(t // 20) % 2 == 0 else -1
            c = curva(p, (0, 0), (4, 1), (6.5, 0)) + curva(p, (14, 0), (16.5, .8), (20, 0)); v = curva(p, (5.5, 0), (10, 1), (15, 0)); a = curva(p, (4, 0), (7.5, 1), (10, 0), (13, -1), (17, 0))
            if v < .02:
                return self.P(y=1.6 * q * c, alza=6 * a, n=(14 * c, 0, 0), h=(8 * c, 0, 0), ore=(10 * c, 0))
            return self.P(y=1.6 * q * c - 4.6 * q * v, alza=17 * a, gui=9 * s * v, rol=5 * s * v, n=(-12 * a, 8 * s * v, 0), h=(6 * a, 0, 12 * s * v), ore=(16 * v, 8 * v), cola=(40 * v, 0),
                          rf=dict(ang=(-26 * v, 66 * v, 20 * v)), lf=dict(ang=(-34 * v, 70 * v, 20 * v)), rh=dict(ang=(24 * v, 34 * v, 26 * v)), lh=dict(ang=(32 * v, 30 * v, 26 * v)))
        return Anim(f, 60)

    def A4(self):       # se rasca con la pezuna de atras
        return _a(self.G5(), 80, 80)

    def A5(self):
        a = Ciervo.A6(self)
        return Anim(lambda t: a.f(t * 78 / 90.0), 90)

    def A6(self):       # alza la cabeza y las astas, atento
        return self.vigila()

    def E0(self):       # escarba la nieve con la pezuna y mete el morro
        def f(t):
            k = tramo(t, 0, 12, 48, 60); w = tramo(t, 10, 14, 44, 50); u = (max(0, t - 10) / 9.0) % 1.0; q = self.q
            d = self.baja(k * .82, h=(0, 7 * onda(t, 30) * w, 0), cola=(0, 14 * onda(t, 12) * w))
            d['rf'] = dict(z=curva(u, (0, -3.4), (.5, 1.2), (.75, -1.4), (1, -3.4)) * q * w - 1.2 * q * k * (1 - w), y=curva(u, (0, .5), (.1, 0), (.5, 0), (.75, 3), (1, .5)) * q * w)
            return self.P(**d)
        return Anim(f, 60)
    E1 = E0
    E2 = E0


class Alce(Ungulado):
    calma = .8
    morro = 22.6

    def _bajar(self, k):    # cuello corto: abre las manos, hinca el pecho y estira el morro hacia el suelo
        q = self.q
        return dict(alza=-13 * k, y=1.2 * q * k, n=(44 * k, 0, 0), h=(12 * k, 0, 0), rf=dict(z=-2.0 * q * k, x=1.6 * q * k), lf=dict(z=-1.2 * q * k, x=1.6 * q * k), cola=(4 * k, 0))

    def A1(self):       # hunde la cabeza en el agua y la saca masticando (cada 40 ticks, entra en el 10)
        def f(t):
            p = t % 40.0; k = curva(p, (0, 0), (10, 1), (22, 1), (30, 0), (40, 0)); m = tramo(p, 28, 31, 36, 40)
            return self.P(**self.baja(k * .86, h=(4 * onda(p, 10) * k, 7 * onda(p, 14) * k, 9 * onda(p, 8) * tramo(p, 27, 29, 32, 36) + 3 * onda(p, 6) * m), n=(-4 * m, 0, 0), ore=(18 * k, 16 * onda(p, 6) * m), cola=(0, 12 * onda(t, 20))))
        return Anim(f, 40, 0)

    def A2(self):       # frota las astas: barrido entero cada 20 ticks (golpea la madera en el 5 y en el 15)
        def f(t):
            k = suave(t, 0, 10); w = suave(t, 0, 10); l = onda(t, 20); r = onda(t, 20, .25); q = self.q
            return self.P(z=-.5 * q * k, alza=-2 * k, n=((26 + 5 * r * w) * k, 8 * l * w, 5 * l * w), h=((20 + 4 * r * w) * k, 0, 18 * l * w), rol=1.4 * l * w, ore=(18 * k, 0), rf=dict(z=-1.4 * q * k), rh=dict(z=1.2 * q * k), cola=(4 * k, 12 * onda(t, 10) * w))
        return Anim(f, 30, 10)
    A3 = Ciervo.rumia

    def A4(self):
        return _a(self.G3(), 40, 46)

    def E0(self):       # brama: cuello estirado y belfo hacia arriba
        def f(t):
            K = tramo(t, 0, 10, 38, 50); g = curva(t, (8, 0), (15, 1), (34, .9), (42, 0)); v = onda(t, 5) * g; q = self.q
            return self.P(alza=3 * K, z=-.6 * q * g, n=((-14 - 6 * g) * K, 0, 0), h=((-20 - 8 * g) * K + 1.3 * v, 0, 1.5 * v), ore=(18 * K, 10 * g), rf=dict(z=-1.4 * q * K), cola=(24 * K, 0))
        return Anim(f, 50)

    def AGRESIVO(self):  # carga con las palas por delante
        def f(t):
            q = self.q
            return self.P(alza=-3, n=(16 + onda(t, 20), 0, 0), h=(14, 4 * onda(t, 40), 0), ore=(30, 0), cola=(18, 0))
        return Anim(f, 40, 0)

    def ATAQUE(self):    # baja las palas y las levanta de golpe
        def f(t):
            c = curva(t, (0, 0), (3, 1), (6, 0)); g = curva(t, (2, 0), (6, 1), (8, .9), (14, 0)); q = self.q
            return self.P(z=1.2 * q * c - 2.8 * q * g, y=.6 * q * c, alza=4 * c - 8 * g, n=(-10 * c + 20 * g, 0, 5 * g), h=(-6 * c + 20 * g, 0, 6 * g), ore=(20 * max(c, g), 0), rf=dict(z=-2.2 * q * g), lh=dict(z=1.4 * q * g), cola=(14 * g, 0))
        return Anim(f, 14)


class Rinoceronte(Base):
    calma = .6
    boca = False
    morro = 23.3

    def _bajar(self, k):
        q = self.q
        return dict(alza=-3 * k, y=.4 * q * k, h=(14 * k, 0, 0), hd=(5.5 * q * k, -.4 * q * k), rf=dict(z=-1.0 * q * k), lf=dict(z=.8 * q * k))

    def siega(self, sonido=15, periodo=30):
        """Pasta segando de lado a lado; el tiron fuerte cae en el sonido."""
        def f(t):
            k = suave(t, 0, 14) if t < periodo * 2 else 1; ti = curva(t % periodo, (sonido - 5, 0), (sonido, 1), (sonido + 5, 0))
            return self.P(**self.baja(k * (1 - .10 * ti), h=(-5 * ti * k + 1.5 * onda(t, 10) * k, 13 * onda(t, periodo * 2) * k, 3 * onda(t, 10) * k), gui=2 * onda(t, periodo * 2) * k, ore=(0, 14 * onda(t, 20) * k), cola=(4 * k, 20 * onda(t, 20) * k), cola2=(0, 24 * onda(t, 20, -.2) * k)))
        return Anim(f, periodo * 4, periodo * 2)

    def A1(self):
        return self.siega()

    def echado(self, t=99, respira=True, **o):
        return Base.echado(self, t, respira, **o)

    def A2(self):       # se revuelca en el barro: echado, rueda de un costado al otro sin darse la vuelta
        def f(t):
            E = suave(t, 0, 22); p = max(0, t - 22); w = suave(t, 20, 34); r = onda(p, 64)
            m = self.echado(t * 1.2, respira=False, h=(4 * onda(p, 32) * w, 10 * r * w, 8 * r * w), ore=(0, 16 * onda(p, 16) * w), cola=(8 * w, 26 * onda(p, 16) * w), rh=dict(z=-self.Lt * .42 * E, x=1.3 * E), lh=dict(z=-self.Lt * .42 * E, x=1.3 * E))
            if w > 0:
                m = self.apoyar(self.b.rodar(m, 24 * r * w))
            return m
        return Anim(f, 98, 34)

    def A3(self):       # restriega el cuerno contra el suelo (golpe cada 14)
        def f(t):
            k = suave(t, 0, 8); l = -onda(t, 28); q = self.q
            return self.P(**self.baja(k * .92, h=(4 * abs(l) * k, 18 * l * k, 9 * l * k), x=-.6 * q * l * k, rol=1.8 * l * k, ore=(16 * k, 0), cola=(20 * k, 14 * onda(t, 14) * k), rh=dict(z=1.0 * q * k)))
        return Anim(f, 42, 14)

    def A4(self):       # siesta con la barbilla en el suelo
        return self.siesta()

    def siesta(self):
        def f(t):
            w = suave(t, 26, 48); p = max(0, t - 48)
            return self.echado(t, h=((8 + 1.2 * onda(p, 80)) * w, 7 * w, 5 * w), hd=(5 * self.q * w, -.3 * self.q * w), ore=(12 * w, (8 + 22 * tramo(p % 80, 34, 36, 38, 41) + 20 * tramo(p % 80, 44, 46, 48, 51)) * w), cola=(0, 20 * tramo(p % 80, 12, 18, 30, 38) * onda(p, 10)))
        return Anim(f, 208, 48)

    def E0(self):       # escarba con la mano antes de embestir
        def f(t):
            w = tramo(t, 0, 3, 16, 20); u = (t / 9.0) % 1.0; q = self.q
            return self.P(**{**self.baja(.45 * w, h=(3 * onda(t, 9) * w, 0, 0), alza=-1.5 * w, z=.8 * q * w, ore=(26 * w, 0), cola=(46 * w, 10 * onda(t, 9) * w)), 'rf': dict(z=curva(u, (0, -3), (.55, 2.2), (.8, -1), (1, -3)) * q * w, y=curva(u, (0, .4), (.1, 0), (.55, 0), (.8, 2), (1, .4)) * q * w)})
        return Anim(f, 20)

    def V1(self):       # embiste: cabeza baja, cuerno por delante y cola tiesa
        def f(t):
            d = self.baja(.5, h=(4 + onda(t, 20), 0, 0), ore=(26, 0), cola=(44, 6 * onda(t, 20))); d.pop('rf'); d.pop('lf')
            return self.P(**d)
        return Anim(f, 20, 0)

    def ATAQUE(self):   # cornada de abajo arriba
        def f(t):
            c = curva(t, (0, 0), (3.5, 1), (6, 0)); g = curva(t, (3, 0), (7, 1), (9, .9), (14, 0)); q = self.q
            return self.P(z=1.0 * q * c - 2.6 * q * g, y=.6 * q * c, alza=-5 * c + 7 * g, h=(22 * c - 34 * g, 0, 6 * g), hd=(3.4 * q * c - .6 * q * g, -.8 * q * g), ore=(28 * max(c, g), 0), rf=dict(z=-2.2 * q * g), lh=dict(z=1.4 * q * g), cola=(36 * max(c, g), 0))
        return Anim(f, 14)


class Hipopotamo(Rinoceronte):
    boca = True
    morro = 23.4

    def _bajar(self, k):
        q = self.q
        return dict(alza=-4 * k, y=.5 * q * k, h=(12 * k, 0, 0), hd=(6 * q * k, -.4 * q * k), rf=dict(z=-1.0 * q * k), lf=dict(z=.8 * q * k))

    def A1(self):
        a = self.siega()

        def f(t):
            m = a.f(t); m[self.b.ruta['jaw']] = np.array([0, 0, 0, (4 + 5 * onda(t, 10)) * suave(t, 6, 14) * RAD, 0, 0]); return m
        return Anim(f, a.dura, a.bucle)

    def A2(self):       # la cola gira como un ventilador
        def f(t):
            w = tramo(t, 0, 6, 50, 60)
            return self.P(alza=-3 * w, y=.4 * self.q * w, rol=1.2 * onda(t, 5) * w, h=(-4 * w, 8 * onda(t, 60) * w, 0), ore=(0, 10 * w), cola=((44 + 14 * onda(t, 5, .25)) * w, 52 * onda(t, 5) * w), rh=dict(x=.8 * w), lh=dict(x=.8 * w))
        return Anim(f, 60)

    def A3(self):
        return self.siesta()

    def A4(self):       # chapotea: sacude la cabeza y hace molinillo con las orejas
        def f(t):
            w = tramo(t, 0, 6, 58, 70); s = curva(t % 20.0, (0, 1), (6, 0), (15, -.2), (20, 1)); q = self.q
            return self.P(y=(.6 + .8 * s) * q * w, alza=-4 * s * w, h=((8 * s - 6) * w, 20 * onda(t, 10) * w, 9 * onda(t, 10, .2) * w), jaw=(8 + 8 * s) * w, ore=(0, 40 * onda(t, 5) * w), rol=2.5 * onda(t, 10, -.1) * w, cola=(20 * w, 40 * onda(t, 6) * w))
        return Anim(f, 70)

    def E0(self):       # el gran bostezo amenazador
        def f(t):
            k = curva(t, (0, 0), (5, .12), (14, 1), (28, 1.04), (35, .15), (40, 0)); v = onda(t, 6) * tramo(t, 12, 15, 26, 30); q = self.q
            return self.P(alza=5 * k, z=.5 * q * k, h=(-30 * k + 6 * tramo(t, 33, 35, 37, 40), 3 * onda(t, 40) * k, 1.2 * v), jaw=(74 + 2 * v) * k, ore=(24 * k, 12 * k), rf=dict(z=-.8 * q * k), cola=(10 * k, 0))
        return Anim(f, 40)

    def ATAQUE(self):   # abre la boca entera y cierra de golpe
        def f(t):
            c = curva(t, (0, 0), (3.5, 1), (6, 0)); g = curva(t, (3, 0), (6.5, 1), (9, .85), (14, 0)); q = self.q
            return self.P(z=1.0 * q * c - 2.6 * q * g, alza=2 * c + 3 * g, h=(-20 * c - 4 * g, 0, 5 * g), hd=(0, -1.0 * q * g), jaw=curva(t, (0, 0), (4.5, 66), (6, 60), (7.5, 4), (14, 0)), ore=(28 * max(c, g), 0), rf=dict(z=-2.0 * q * g), lh=dict(z=1.2 * q * g), cola=(20 * g, 0))
        return Anim(f, 14)
    V1 = None


class Mapache(PandaRojo):
    cola_suelo = (18, 0)

    def A1(self):
        a = PandaRojo.A1(self)
        return a

    def A2(self):       # erguido, se mira las manos y se las frota
        def f(t):
            K = suave(t, 0, 14); w = suave(t, 12, 20); p = max(0, t - 20); r = onda(p, 12); g = onda(p, 72)
            d = self.erguido(K, h=((24 + 2 * r) * w, 8 * g * w, 10 * g * w), ore=(-8 * w, 0), cola2=(0, 12 * onda(p, 72)))
            for lado, s in (('rf', 1), ('lf', -1)):
                d[lado] = dict(ang=((-52 - 30 * w + 5 * s * r * w) * K, (46 + 34 * w + 6 * s * r * w) * K, (20 - 10 * w) * K), ab=(-6 + 17 * w + 3 * s * r * w) * K)
            return self.P(**d)
        return Anim(f, 92, 20)

    def A3(self):
        return _a(self.G1(), 90, 88)

    def A4(self):
        return PandaRojo.A4(self)

    def A5(self):
        return _a(self.G7(), 90, 72)

    def A6(self):
        return _a(self.G6(), 110)

    def lava(self, dentro=True):
        """Sentado, frota la comida con las dos manitas."""
        def f(t):
            S = tramo(t, 0, 12, 68, 80) if dentro else 1; r = onda(t, 8)
            s = self.sentado(alza=50, h=(20 + 2 * onda(t, 16), 4 * onda(t, 80), 3 * onda(t, 40)), rf=dict(ang=(-62 + 9 * r, 54 - 8 * r, 6), ab=9), lf=dict(ang=(-62 - 9 * r, 54 + 8 * r, 6), ab=9), ore=(-8, 0), cola2=(0, 12 * onda(t, 80)))
            return mezclar(self.P(), s, S) if S < 1 else s
        return Anim(f, 80, None if dentro else 0)

    def E0(self):
        return self.lava()

    def E1(self):
        return self.lava()

    def V1(self):       # con algo en la boca: sentado, dandole vueltas
        return self.lava(False)


# ---- grupo 3
def _rastrea(self, periodo, hoci=.97):
    return Jaguar.rastrea(self, periodo, hoci)


def _orejas(self, dur):
    """Quieto, sacude una oreja, luego la otra y al final las dos."""
    def f(t):
        w = tramo(t, 0, 8, dur - 12, dur); a = tramo(t, 10, 13, 20, 24) + tramo(t, dur - 32, dur - 29, dur - 18, dur - 14); b = tramo(t, 28, 31, 38, 42) + tramo(t, dur - 32, dur - 29, dur - 18, dur - 14)
        m = self.P(h=(4 * w, 6 * onda(t, 50) * w, 3 * onda(t, 50, .2) * w), y=.2 * self.q * w)
        m[self.b.ruta['right_ear']] = np.array([0, 0, 0, -8 * w * RAD, 0, -34 * a * abs(onda(t, 7)) * RAD]); m[self.b.ruta['left_ear']] = np.array([0, 0, 0, -8 * w * RAD, 0, 34 * b * abs(onda(t, 7)) * RAD])
        return m
    return Anim(f, dur)


class Jabali(Rinoceronte):
    boca = True
    calma = .8
    morro = 23.5
    cola_suelo = (20, 0)
    V1 = None

    def _bajar(self, k):
        q = self.q
        return dict(alza=-7 * k, y=.9 * q * k, h=(26 * k, 0, 0), hd=(4.6 * q * k, -.6 * q * k), rf=dict(z=-1.4 * q * k), lf=dict(z=1.0 * q * k))

    def A1(self):       # bano de barro
        return self.revuelca(120)

    def A2(self):
        return self.siesta()

    def A3(self):       # se roza el costado contra el tronco (roce en el 6 de cada 14)
        def f(t):
            k = suave(t, 0, 6); r = math.cos(2 * math.pi * (t - 6) / 14.0); q = self.q
            return self.P(x=(.8 + .5 * r) * q * k, y=(.3 + .7 * onda(t, 14)) * q * k, rol=(5 + 3 * r) * k, gui=-3 * k, alza=2.5 * onda(t, 14) * k, h=(-6 * k, -8 * k, (8 + 5 * r) * k), jaw=(5 + 3 * r) * k, ore=(12 * k, 6 * k), cola=(8 * k, 20 * onda(t, 14) * k),
                          rf=dict(x=.6 * k), lf=dict(x=.8 * k), rh=dict(x=.6 * k), lh=dict(x=.8 * k))
        return Anim(f, 42, 14)

    def A4(self):
        return _rastrea(self, 18)

    def A5(self):
        return _a(self.G6(), 90)

    def A6(self):
        a = Ciervo.A6(self)
        return _a(a, 80, 78)

    def E0(self):       # hoza: empuja la tierra con la jeta, de abajo arriba
        def f(t):
            k = tramo(t, 0, 10, 40, 50); p = max(0, onda(t, 9)); w = tramo(t, 8, 12, 38, 42)
            return self.P(**self.baja(k * (1 - .12 * p * w), h=((5 - 16 * p) * w, 14 * onda(t, 36) * w, 4 * onda(t, 18) * w), z=-.5 * self.q * p * w, jaw=8 * p * w, ore=(10 * k, 0), cola=(0, 24 * onda(t, 10) * w)))
        return Anim(f, 50)

    def AGRESIVO(self):
        def f(t):
            d = self.baja(.42, h=(5 + onda(t, 12), 0, onda(t, 6)), jaw=7 + 3 * onda(t, 12), ore=(28, 0), cola=(30, 8 * onda(t, 8))); d.pop('rf'); d.pop('lf')
            return self.P(**d)
        return Anim(f, 48, 0)


class Bisonte(Rinoceronte):
    boca = True
    calma = .6
    morro = 23.2
    V1 = None

    def _bajar(self, k):
        q = self.q
        return dict(alza=-7 * k, y=.7 * q * k, h=(22 * k, 0, 0), hd=(6.2 * q * k, .4 * q * k), rf=dict(z=-1.4 * q * k, x=.5 * k), lf=dict(z=.6 * q * k, x=.5 * k))

    def A1(self):       # bano de polvo: la joroba no le deja dar la vuelta entera
        def f(t):
            q = self.q; g = curva(t, (18, 0), (32, 62), (40, 76), (48, 58), (56, 78), (64, 60), (72, 74), (86, 0)); pa = suave(g / 62.0, .3, .9)
            ech = self.echado(t * 1.5, respira=False)
            lib = self.P(suelo=1, h=(-10, 10 * onda(t, 16), 0), jaw=10, cola=(24, 24 * onda(t, 12)), rf=dict(ang=(-40 + 20 * onda(t, 12), 60 + 16 * onda(t, 12, .2), 30)), lf=dict(ang=(-30 + 20 * onda(t, 14, .4), 56 + 16 * onda(t, 14, .6), 30)),
                         rh=dict(ang=(20 + 16 * onda(t, 13, .3), 40, 26)), lh=dict(ang=(28 + 16 * onda(t, 11, .7), 40, 26)))
            m = self.b.rodar(mezclar(ech, lib, pa), g)
            return self.apoyar(m) if t > 16 else m
        return Anim(f, 100)

    def A2(self):       # aparta la nieve barriendo con la cabezota
        def f(t):
            k = suave(t, 0, 12); l = onda(t, 32); w = suave(t, 8, 16)
            return self.P(**self.baja(k * .95, h=(4 * abs(l) * w, 30 * l * w, 10 * l * w), x=-.5 * self.q * l * w, gui=3 * l * w, rol=1.2 * l * w, ore=(0, 10 * w), cola=(4, 16 * onda(t, 16) * w)))
        return Anim(f, 64, 32)

    def A3(self):       # brama: coge aire, estira el cuello y ruge en el 10
        def f(t):
            c = curva(t, (0, 0), (6, 1), (10, 0)); g = curva(t, (6, 0), (11, 1), (34, .92), (50, 0)); v = onda(t, 5) * g; q = self.q
            return self.P(z=.6 * q * c - .8 * q * g, alza=-2 * c + 4 * g, h=(10 * c - 24 * g + v, 0, 1.5 * v), hd=(.8 * q * c, -1.0 * q * g), jaw=(30 + 3 * v) * g, ore=(16 * g, 8 * g), rf=dict(z=-1.4 * q * g), cola=(44 * g, 10 * onda(t, 12) * g))
        return Anim(f, 50)

    def A4(self):       # topetazos al suelo o a otro (golpe en el 20 de cada 26)
        def f(t):
            p = t % 26.0; q = self.q
            c = curva(p, (6, 0), (15, 1), (18, 0)); g = curva(p, (15, 0), (20, 1), (22, .85), (26, 0)); w = .4
            return self.P(z=(1.8 * c - 2.6 * g) * q, alza=4 * c - 6 * g, y=.5 * q * c, h=(8 - 10 * c + 26 * g, 0, 6 * onda(t, 26) * w), hd=((1 - 1.5 * c + 3 * g) * q, -1.0 * q * g), ore=(20 * max(c, g), 0), rf=dict(z=-1.8 * q * g), lf=dict(z=-.6 * q * g), rh=dict(z=1.0 * q * g), lh=dict(z=1.6 * q * g), cola=(36 * max(c, g), 0))
        return Anim(f, 52, 0)

    def E0(self):
        return self.pastar(40)

    def AGRESIVO(self):
        def f(t):
            d = self.baja(.4, h=(10 + onda(t, 20), 0, 0), ore=(20, 0), cola=(58, 8 * onda(t, 10))); d.pop('rf'); d.pop('lf')
            return self.P(**d)
        return Anim(f, 20, 0)


class Hiena(LoboIberico):
    cola_suelo = (16, 0)

    def A1(self):
        return _rastrea(self, 22)

    def A2(self):
        return self.vigila()

    def A3(self):
        return LoboIberico.A4(self)

    def A4(self):
        return self.revuelca(130)

    def rie(self, dur, periodo=20.0):
        """La risa: cabeza arriba y sacudidas de todo el cuerpo."""
        def f(t):
            w = tramo(t, 0, 5, dur - 10, dur); u = t % periodo; a = curva(u, (0, .45), (6, 1), (14, .8), (periodo, .45)) * w; v = onda(t, 4) * a; q = self.q
            return self.P(y=.35 * q * abs(v), alza=4 * w + v, h=(-26 * a + 5 * v, 10 * onda(t, 40) * w, 5 * onda(t, 20) * w), hd=(0, -.5 * q * a), jaw=(24 + 12 * v) * a, ore=(18 * w, 8 * w), cola=(34 * w, 12 * onda(t, 10) * w), rf=dict(z=-.8 * q * w))
        return Anim(f, dur)

    def A5(self):
        return self.rie(70)

    def A6(self):
        return _a(self.G6(), 90)

    def E0(self):
        return self.rie(40)
    E1 = E0

    def AGRESIVO(self):
        def f(t):
            q = self.q
            return self.P(y=.5 * q, alza=2, h=(6 + onda(t, 6), 0, onda(t, 6, .3)), hd=(1.4 * q, -.8 * q), jaw=11 + 3 * onda(t, 30), ore=(20, 12), cola=(62, 8 * onda(t, 12)), rf=dict(z=-1.0 * q))
        return Anim(f, 60, 0)


class Leopardo(Felino):
    def A1(self):
        return _rastrea(self, 20)

    def A2(self):
        return LoboIberico.A3(self)

    def A3(self):
        return _a(self.G3(), 70, 46)

    def A4(self):
        return _a(self.G6(), 110)

    def A5(self):
        return self.vigila()

    def A6(self):
        return self.tumba(.7)


class Puma(Felino):
    cola_suelo = (6, 0)

    def A1(self):
        return Lince.A2(self)

    def A2(self):
        return _rastrea(self, 22)

    def A3(self):
        return Tigre.A2(self)

    def A4(self):
        return _a(self.G6(), 120)

    def A5(self):       # se sienta y bosteza a gusto dos veces (en el 6 de cada 30)
        def f(t):
            S = suave(t, 0, 14); p = t % 45.0; k = curva(p, (4, 0), (14, 1), (26, 1.04), (34, .1), (40, 0)) * (1 if t < 90 else 0)
            s = self.sentado(h=(-26 * k + 6 * tramo(p, 34, 37, 39, 43), 8 * onda(t, 90), 5 * k), jaw=56 * k * k, ore=(24 * k, 8 * k), cola=(self.cola_suelo[0], 10 * onda(t, 45)), cola2=(0, 16 * onda(t, 45, -.15)))
            return mezclar(self.P(), s, S * (1 - suave(t, 78, 90)))
        return Anim(f, 90)

    def A6(self):
        return self.tumba()
    E0 = Lince.E0
    E1 = Lince.E0
    V1 = Lince.V1


class OsoNegro(OsoPardo):
    def A1(self):
        return _rastrea(self, 20, .95)

    def A2(self):       # de pie, se rasca el lomo en un tronco
        return OsoPardo.A1(self)

    def A3(self):
        return _a(self.G3(), 70, 46)

    def A4(self):
        return _a(self.G6(), 110)

    def A5(self):       # se pone de pie para ver mas lejos
        def f(t):
            K = suave(t, 0, 16); p = max(0, t - 18); g = 26 * curva(p % 80, (0, 0), (10, 1), (34, .9), (46, -1), (70, -.9), (80, 0))
            return self.P(**self.pie(K, h=((-4 + 2 * onda(p, 20)) * K, g, 0), x=.3 * self.q * onda(p, 80), rol=1.5 * onda(p, 80), ore=(-12 * K, 0)))
        return Anim(f, 98, 18)

    def A6(self):       # descansa sentado
        a = OsoPardo.A4(self)
        return a


class Capibara(Base):
    boca = False
    calma = .6
    morro = 23.5

    def _bajar(self, k):
        q = self.q
        return dict(alza=-6 * k, y=1.0 * q * k, h=(20 * k, 0, 0), hd=(8 * q * k, -.8 * q * k), rf=dict(z=-1.6 * q * k), lf=dict(z=1.0 * q * k))

    def A1(self):
        return _rastrea(self, 20)

    def A2(self):
        return self.pastar(120)

    def A3(self):
        return _orejas(self, 80)

    def A4(self):
        return Leopardo.A2(self)

    def A5(self):
        return _a(self.G3(), 60, 46)

    def A6(self):
        return _a(self.G6(), 110)

    def REPOSO(self):   # la calma en persona: apenas respira y rumia
        def f(t):
            s = onda(t, 160)
            return self.P(y=.12 * self.q * onda(t, 53.333), rol=.3 * s, h=(1.2 * onda(t, 80, .2) + 1.4 * onda(t, 10) * tramo(t, 30, 40, 90, 100), 2 * onda(t, 160, .3), .8 * onda(t, 20) * tramo(t, 30, 40, 90, 100)), ore=(0, 16 * tramo(t, 110, 112, 113, 116) + 14 * tramo(t, 118, 120, 121, 124)))
        return Anim(f, 160, 0)

    def SENTADO(self):  # sentada como una estatua
        def f(t):
            S = suave(t, 0, 16); p = max(0, t - 16)
            s = self.sentado(h=(1.5 * onda(p, 80), 5 * onda(p, 160), 0), ore=(0, 16 * tramo(p % 80, 30, 32, 33, 36)))
            return mezclar(self.P(), s, S) if S < 1 else s
        return Anim(f, 176, 16)


class Castor(PandaRojo):
    cola_suelo = (4, 0)

    def erguido(self, K, **o):
        d = dict(alza=60 * K, z=2.0 * K, y=-3.0 * K, rh=dict(z=-.4 * K, x=.4 * K), lh=dict(z=-.4 * K, x=.4 * K), rf=dict(ang=(-48 * K, 44 * K, 20 * K), ab=-4 * K), lf=dict(ang=(-48 * K, 44 * K, 20 * K), ab=-4 * K), cola=(48 * K, 0))
        d.update(o)
        return d

    def A1(self):
        return PandaRojo.A1(self)

    def A2(self):
        return PandaRojo.A2(self)

    def A3(self):       # sentado, roe un palito sujeto con las manos
        def f(t):
            S = tramo(t, 0, 12, 88, 100); r = onda(t, 6); g = onda(t, 50)
            s = self.sentado(alza=48, h=(14 + 3 * r, 8 * g, 6 * g), rf=dict(ang=(-70 + 3 * r, 60, 12), ab=8), lf=dict(ang=(-70 - 3 * r, 60, 12), ab=8), ore=(0, 5 * r))
            return mezclar(self.P(), s, S)
        return Anim(f, 100)

    def A4(self):
        return _a(self.G1(), 90, 88)

    def A5(self):
        return PandaRojo.A4(self)

    def A6(self):
        return _a(self.G3(), 60, 46)

    def E0(self):       # coletazo de aviso
        def f(t):
            c = curva(t, (0, 0), (7, 1), (11, 0)); g = curva(t, (8, 0), (11, 1), (14, .5), (20, 0)); q = self.q
            return self.P(y=.4 * q * c - .5 * q * g, alza=-4 * c + 3 * g, h=(-8 * c + 6 * g, 0, 0), cola=(62 * c - 30 * g, 0), cola2=(26 * c - 14 * g, 0))
        return Anim(f, 20)

    def E1(self):       # roe el tronco
        def f(t):
            w = tramo(t, 0, 2, 9, 12); r = onda(t, 4)
            return self.P(z=-.5 * self.q * w, h=((10 + 9 * r) * w, 0, 16 * onda(t, 12) * w), hd=(0, -.6 * self.q * (.5 + .5 * r) * w))
        return Anim(f, 12)

    def V1(self):       # dormido hecho una bola, con la cola por encima
        def f(t):
            s = onda(t, 80)
            return self.echado(99, respira=False, y=.25 * self.q * s, h=(26 + 1.5 * s, 34, 10), hd=(1.0 * self.q, 2.0 * self.q), cola=(0, 66), cola2=(0, 40), ore=(10, 0))
        return Anim(f, 80, 0)

    def NADAR(self):    # rema con las patas de atras; las manos pegadas y la cola de timon
        def f(t):
            u = 2 * math.pi * t / 20.0
            tras = lambda a: dict(ang=(30 + 30 * math.cos(a), 24 + 26 * math.sin(a), 30 - 24 * math.sin(a)))
            return self.P(alza=5 + math.sin(2 * u), y=.4 * self.q * math.sin(2 * u), rol=2 * math.sin(u), h=(-10, 0, 0), rf=dict(ang=(46, 20, 30)), lf=dict(ang=(46, 20, 30)), rh=tras(u), lh=tras(u + math.pi), cola=(6 + 14 * math.sin(2 * u), 8 * math.sin(u)), cola2=(16 * math.sin(2 * u - 1), 0))
        return Anim(f, 20, 0)


class Nutria(PandaRojo):
    cola_suelo = (4, 0)
    morro = 23.6

    def _bajar(self, k):
        q = self.q
        return dict(alza=-5 * k, y=.8 * q * k, h=(18 * k, 0, 0), hd=(6 * q * k, -1 * q * k), rf=dict(z=-1.6 * q * k), lf=dict(z=.6 * q * k))

    def erguido(self, K, **o):
        q = self.q
        d = dict(alza=60 * K, z=2.4 * K, y=-4.2 * K, rh=dict(z=.6 * K, x=.4 * K), lh=dict(z=.6 * K, x=.4 * K), rf=dict(ang=(-46 * K, 44 * K, 20 * K), ab=-4 * K), lf=dict(ang=(-46 * K, 44 * K, 20 * K), ab=-4 * K), cola=(56 * K, 0))
        d.update(o)
        return d

    def A1(self):
        return PandaRojo.A1(self)

    def A2(self):
        return PandaRojo.A2(self)

    def A3(self):
        return PandaRojo.A4(self)

    def A4(self):
        return self.revuelca(170)

    def A5(self):
        return _rastrea(self, 20)

    def A6(self):       # saltitos arqueando el lomo (uno cada 15)
        def f(t):
            p = t % 15.0; q = self.q; w = 1 - suave(t, 84, 90)
            c = curva(p, (0, 0), (3, 1), (5, 0)) + curva(p, (11, 0), (13, .7), (15, 0)); v = curva(p, (4.5, 0), (8, 1), (11.5, 0)); a = curva(p, (3, 0), (6, 1), (8.5, 0), (11, -1), (15, 0))
            if v < .02:
                return self.P(y=.8 * q * c * w, alza=6 * a * w, h=(6 * c * w, 0, 0))
            return self.P(y=.8 * q * c - 4.6 * q * v, alza=20 * a, gui=6 * onda(t, 30) * v, h=(-10 * a, 0, 5 * onda(t, 30) * v), rf=dict(ang=(-40 * v, 40 * v, 20 * v)), lf=dict(ang=(-44 * v, 40 * v, 20 * v)), rh=dict(ang=(30 * v, 20 * v, 20 * v)), lh=dict(ang=(34 * v, 20 * v, 20 * v)), cola=(16 * v - 12 * a, 0), cola2=(10 * v, 0))
        return Anim(f, 90)

    def A0_come(self, dentro):
        def f(t):
            S = tramo(t, 0, 10, 40, 50) if dentro else 1; r = onda(t, 7)
            s = self.sentado(alza=40, h=(26 + 5 * r, 5 * onda(t, 50), 5 * onda(t, 14)), rf=dict(ang=(-66 + 4 * r, 52, 10), ab=8), lf=dict(ang=(-66 - 4 * r, 52, 10), ab=8), cola2=(0, 8 * onda(t, 50)))
            return mezclar(self.P(), s, S) if S < 1 else s
        return Anim(f, 50)

    def E0(self):
        return self.A0_come(True)
    E1 = E0

    def V1(self):       # flota boca arriba con las manitas en el pecho
        def f(t):
            u = onda(t, 80); q = self.q
            m = self.P(y=.4 * q * onda(t, 40), h=(-16, 10 * u, 0), rf=dict(ang=(-52 + 5 * onda(t, 40), 74, 20), ab=8), lf=dict(ang=(-52 - 5 * onda(t, 40), 74, 20), ab=8), rh=dict(ang=(22 + 8 * onda(t, 40, .2), 20, 40)), lh=dict(ang=(22 - 8 * onda(t, 40, .2), 20, 40)), cola=(4, 14 * u), cola2=(0, 18 * onda(t, 80, -.15)))
            return self.b.rodar(m, 180)
        return Anim(f, 80, 0)

    def NADAR(self):    # todo el cuerpo ondula como una ola
        def f(t):
            u = 2 * math.pi * t / 20.0; q = self.q
            return self.P(y=.6 * q * math.sin(u), alza=7 * math.sin(u + 1.2), rol=2 * math.sin(u * .0), h=(-9 * math.sin(u + .6), 0, 0), rf=dict(ang=(42 + 12 * math.sin(u), 20, 30)), lf=dict(ang=(42 + 12 * math.sin(u), 20, 30)), rh=dict(ang=(56 + 18 * math.sin(u - 1.2), 14, 30)), lh=dict(ang=(56 + 18 * math.sin(u - 1.2), 14, 30)),
                          cola=(8 + 15 * math.sin(u - 1.2), 0), cola2=(17 * math.sin(u - 2.3), 0))
        return Anim(f, 20, 0)


class Koala(PandaRojo):
    calma = .6

    def come(self, dur):
        def f(t):
            S = tramo(t, 0, 14, dur - 14, dur); r = onda(t, 8); g = onda(t, 60)
            s = self.sentado(alza=46, h=(6 + 3 * r, 5 * g, 4 * onda(t, 16)), rf=dict(ang=(-68 - 8 * g, 64 + 6 * g, 14), ab=6), lf=dict(ang=(-44, 40, 16), ab=2), ore=(0, 5 * r))
            return mezclar(self.P(), s, S)
        return Anim(f, dur)

    def A1(self):
        return self.come(120)

    def A2(self):
        return _rastrea(self, 20, .9)

    def A3(self):
        return PandaRojo.A4(self)

    def A4(self):
        return _orejas(self, 80)

    def A5(self):       # bostezo largo y lento
        return _a(self.G4(), 110, 60)

    def A6(self):
        return _a(self.G6(), 120)

    def E0(self):
        return self.come(80)
    E1 = E0

    def abraza(self, dormido=0.0):
        def f(t):
            r = onda(t, 80); q = self.q
            pata = lambda a, b, s: dict(ang=(a, b, 20), ab=s)
            return self.P(alza=80, y=-3.4, z=1.2, h=(-8 + 3 * r + 34 * dormido, (10 * onda(t, 160)) * (1 - dormido) + 14 * dormido, 8 * dormido), rol=.8 * r, ore=(0, 8 * dormido), rf=pata(-98 + 2 * r, 18, 16), lf=pata(-98 + 2 * r, 18, 16), rh=pata(-70, 30, 12), lh=pata(-70, 30, 12))
        return Anim(f, 160, 0)

    def V2(self):       # abrazado al tronco
        return self.abraza()

    def V1(self):       # duerme en el suelo hecho un ovillo, sentado y con la cabeza caida
        def f(t):
            r = onda(t, 80)
            return self.sentado(alza=30, y=.2 * self.q * r, h=(38 + 2 * r, 14, 8), hd=(1.2 * self.q, 0), rf=dict(ang=(-40, 60, 20), ab=8), lf=dict(ang=(-40, 60, 20), ab=8), ore=(0, 10))
        return Anim(f, 80, 0)
    SENTADO = V1


# ---- grupo 4
def _cava(self, dur, periodo=9.0, hoci=.9):
    """Escarba a toda velocidad con las dos manos por turnos."""
    def f(t):
        k = tramo(t, 0, 7, dur - 9, dur); w = tramo(t, 3, 8, dur - 12, dur - 6); q = max(.55, self.q)
        def mano(f0):
            u = (t / periodo + f0) % 1.0
            return dict(z=curva(u, (0, -3.2), (.5, 1.6), (.75, -1), (1, -3.2)) * q * w, y=curva(u, (0, .4), (.1, 0), (.5, 0), (.75, 2), (1, .4)) * q * w)
        return self.P(**{**self.baja(k * hoci, h=(3 * onda(t, periodo / 2) * w, 6 * onda(t, periodo * 3) * w, 0), rol=2.5 * onda(t, periodo) * w, ore=(12 * k, 0), cola=(0, 14 * onda(t, periodo) * w)), 'rf': mano(0), 'lf': mano(.5), 'rh': dict(z=.8 * q * k), 'lh': dict(z=-.3 * q * k)})
    return Anim(f, dur)


class Tejon(PandaRojo):
    cola_suelo = (4, 0)
    morro = 23.6

    def _bajar(self, k):
        q = self.q
        return dict(alza=-6 * k, y=.8 * q * k, h=(20 * k, 0, 0), hd=(5 * q * k, -1 * q * k), rf=dict(z=-1.6 * q * k), lf=dict(z=.6 * q * k))

    def erguido(self, K, **o):
        d = dict(alza=60 * K, z=2.2 * K, y=-5.0 * K, rh=dict(z=.2 * K, x=.4 * K), lh=dict(z=.2 * K, x=.4 * K), rf=dict(ang=(-48 * K, 44 * K, 20 * K), ab=-4 * K), lf=dict(ang=(-48 * K, 44 * K, 20 * K), ab=-4 * K), cola=(40 * K, 0))
        d.update(o)
        return d

    def A2(self):
        return _rastrea(self, 20)

    def A3(self):
        return PandaRojo.A4(self)

    def A4(self):
        return _a(self.G6(), 110)

    def A5(self):
        return _a(self.G3(), 60, 46)

    def A6(self):
        return self.vigila()

    def E0(self):
        return _cava(self, 50)

    def E1(self):       # se hincha y bufa
        def f(t):
            k = curva(t, (0, 0), (6, 1), (22, .95), (30, 0)); v = onda(t, 4) * k; p = curva(t, (6, 0), (9, 1), (14, 0))
            m = self.P(y=-1.0 * k, alza=-5 * k, z=.8 * k - 1.0 * p, h=(4 * k + 2 * v, 0, 2 * v), hd=(.8 * k, -.8 * k - .8 * p), ore=(20 * k, 0), cola=(46 * k, 8 * v), rol=1.2 * v)
            return m
        return Anim(f, 30)


class LoboCrin(LoboIberico):
    def A1(self):
        return self.vigila()

    def A2(self):
        return _rastrea(self, 20)

    def A3(self):       # con esas patas se rasca de pie
        return _a(self.G5(), 90, 80)

    def A4(self):
        return _a(self.G3(), 70, 46)

    def A5(self):
        return _a(self.G6(), 110)

    def A6(self):       # su ladrido ronco y espaciado (uno cada 40, suena en el 6)
        def f(t):
            u = t % 40.0; w = tramo(t, 0, 5, 108, 120); c = curva(u, (1, 0), (4, 1), (6, 0)); g = curva(u, (4, 0), (7, 1), (15, .7), (24, 0)); q = self.q
            return self.P(alza=(3 * g - 2 * c) * w, z=(.6 * c - .5 * g) * q * w, h=((-10 + 8 * c - 26 * g) * w, 0, 1.5 * onda(t, 5) * g * w), jaw=(34 * g) * w, ore=((22 * g) * w, 0), rf=dict(z=-.8 * q * w), cola=(8 * w, 6 * onda(t, 40) * w))
        return Anim(f, 120)

    def A7(self):
        return LoboIberico.A4(self)


class Nu(Ciervo):
    calma = .8
    morro = 23.0
    nuca = 20

    def _bajar(self, k):
        q = self.q
        return dict(alza=-7 * k, y=.8 * q * k, n=(66 * k, 0, 0), h=(6 * k, 0, 0), rf=dict(z=-1.8 * q * k), lf=dict(z=1.0 * q * k), cola=(4 * k, 0))

    def A1(self):
        return Reno.A3(self)

    def A2(self):
        return self.beber(24, 120, 0)

    def A3(self):       # se arrodilla y cornea el suelo (golpe en el 6 de cada 30)
        def f(t):
            K = tramo(t, 0, 5, 76, 90); u = t % 30.0; g = curva(u, (0, .3), (6, 1), (10, .8), (20, -.3), (30, .3)); l = onda(t, 30); q = self.q
            rod = dict(ang=(-30 * K, 118 * K, 40 * K), z=0)
            return self.P(alza=-17 * K, y=2.4 * q * K, n=((38 + 8 * g) * K, 8 * l * K, 0), h=((26 + 8 * g) * K, 0, 16 * l * K), rf=rod, lf=rod, rh=dict(z=.6 * q * K), lh=dict(z=1.0 * q * K), ore=(16 * K, 0), cola=(20 * K, 20 * onda(t, 15) * K))
        return Anim(f, 90)

    def A4(self):
        return self.revuelca(125)

    def A5(self):
        return _a(self.G6(), 90)

    def sacude(self, dur):
        def f(t):
            w = tramo(t, 1, dur * .2, dur * .6, dur * .95)
            return self.P(y=.3 * self.q * w, n=(10 * w, 8 * onda(t, 10, -.1) * w, 0), h=(6 * w, 0, 26 * onda(t, 10) * w), ore=(0, 24 * onda(t, 10, .1) * w), rol=2 * onda(t, 10, -.2) * w, cola=(8 * w, 20 * onda(t, 12) * w))
        return Anim(f, dur)

    def A6(self):
        return self.sacude(50)

    def E1(self):
        return self.sacude(20)
    E2 = None

    def ATAQUE(self):
        return Alce.ATAQUE(self)


class Bufalo(Rinoceronte):
    boca = True
    morro = 23.2

    def _bajar(self, k):
        q = self.q
        return dict(alza=-6 * k, y=.7 * q * k, h=(16 * k, 0, 0), hd=(5.4 * q * k, 0), rf=dict(z=-1.4 * q * k), lf=dict(z=.8 * q * k))

    def A1(self):
        return Rinoceronte.A2(self)

    def A2(self):       # rumia echado, moviendo la quijada de lado
        def f(t):
            w = suave(t, 26, 44); p = max(0, t - 44)
            return self.echado(t, h=((3 + 1.5 * onda(p, 12)) * w, 12 * onda(p, 160) * w, 3.5 * onda(p, 12, .25) * w), jaw=(5 + 4 * onda(p, 12)) * w, ore=(0, 18 * tramo(p % 80, 24, 26, 28, 31) * w), cola=(0, 24 * tramo(p % 40, 8, 12, 22, 30) * onda(p, 9)))
        return Anim(f, 204, 44)

    def A3(self):       # descansa de pie: solo orejas y cola
        def f(t):
            w = suave(t, 0, 12); p = max(0, t - 12)
            return self.P(rol=.8 * onda(p, 74) * w, h=(3 * w, 7 * onda(p, 148) * w, 0), ore=(0, (16 * tramo(p % 37, 6, 8, 9, 12) + 14 * tramo(p % 37, 14, 16, 17, 20)) * w), cola=(4 * w, 26 * tramo(p % 74, 20, 26, 40, 50) * onda(p, 11) * w), rh=dict(z=-1.0 * self.q * w, pie=18 * w))
        return Anim(f, 160, 12)

    def A4(self):       # amenaza: resopla en el 4 y en el 40 y escarba con la mano
        def f(t):
            K = tramo(t, 0, 4, 52, 60); r = curva(t % 36, (0, .3), (5, 1), (14, .2), (36, .3)); q = self.q; u = (t / 12.0) % 1.0; e = tramo(t, 8, 12, 34, 38) + tramo(t, 44, 47, 52, 56)
            d = self.baja(.35 * K, h=((8 - 24 * r) * K, 0, 6 * onda(t, 24) * K), jaw=16 * r * K, ore=(20 * K, 0), cola=(46 * K, 10 * onda(t, 12) * K))
            d['rf'] = dict(z=curva(u, (0, -2.6), (.5, 2.0), (.75, -1), (1, -2.6)) * q * e, y=curva(u, (0, .4), (.1, 0), (.5, 0), (.75, 2), (1, .4)) * q * e)
            return self.P(**d)
        return Anim(f, 60)

    def E0(self):
        return self.pastar(60)


class Gacela(Ciervo):
    morro = 23.2

    def bota(self, t, periodo):
        """Bote con las cuatro patas tiesas: despega en el 6."""
        p = t % periodo; q = self.q
        c = curva(p, (0, .2), (3.5, 1), (6, 0)) + curva(p, (periodo - 3, 0), (periodo - 1, .7), (periodo, .2)); v = curva(p, (5, 0), (5 + (periodo - 8) / 2.0, 1), (periodo - 3, 0))
        return c, v

    def A1(self):
        def f(t):
            c, v = self.bota(t, 16.0); w = 1 - suave(t, 46, 50); q = self.q
            if v < .02:
                return self.P(y=1.6 * q * c * w, n=(8 * c * w, 0, 0), h=(4 * c * w, 0, 0))
            tie = dict(ang=(0, 4 * v, 34 * v))
            return self.P(y=-9.5 * q * v, alza=2 * v, n=(12 * v, 0, 0), h=(18 * v, 0, 0), ore=(-8 * v, 0), rf=tie, lf=tie, rh=tie, lh=tie, cola=(60 * v, 0))
        return Anim(f, 50)

    def A2(self):
        return self.vigila()

    def A3(self):
        return self.rumia()

    def A4(self):
        return _a(self.G5(), 80, 80)

    def A5(self):
        return _a(self.G6(), 90)

    def A6(self):
        a = Ciervo.A6(self)
        return _a(a, 80, 78)
    E1 = None
    E2 = None

    def V1(self):
        def f(t):
            tie = dict(ang=(0, 4, 34))
            return self.P(alza=2, n=(10, 0, 0), h=(14, 0, 0), ore=(-8, 0), rf=tie, lf=tie, rh=tie, lh=tie, cola=(60, 6 * onda(t, 4)))
        return Anim(f, 8, 0)


class Tapir(Rinoceronte):
    calma = .8
    V1 = None

    def tr(self, a, b=0):
        return {'trunk': (a, b, 0)}

    def _con(self, a, fn):
        return Elefante._con(self, a, fn)

    def _bajar(self, k):
        q = self.q
        return dict(alza=-7 * k, y=.9 * q * k, h=(22 * k, 0, 0), hd=(5.6 * q * k, -.6 * q * k), rf=dict(z=-1.6 * q * k), lf=dict(z=1.0 * q * k))

    def REPOSO(self):   # la trompita no para quieta
        return self._con(Base.REPOSO(self), lambda t: self.tr(14 * onda(t, 53.333), 16 * onda(t, 80)))

    def A1(self):
        return self.revuelca(130)

    def A2(self):
        return self.siesta()

    def A3(self):       # ramonea: estira la trompa, agarra y tira (en el 6 de cada 24)
        def f(t):
            K = tramo(t, 0, 6, 108, 120); u = t % 24.0; g = curva(u, (0, .2), (4, 1), (8, .9), (13, -.6), (24, .2)); q = self.q
            return self.P(alza=6 * K, z=-.4 * q * K, y=-.4 * q * K, h=((-26 + 9 * curva(u, (4, 0), (7, 1), (12, 0))) * K, 8 * onda(t, 48) * K, 2 * onda(t, 8) * K), ore=(-10 * K, 8 * onda(t, 24) * K), rf=dict(z=-1.0 * q * K), mas=self.tr(-52 * g * K, 10 * onda(t, 24) * K), cola=(0, 14 * onda(t, 16) * K))
        return Anim(f, 120)

    def huele(self, dur, periodo=20.0):
        def f(t):
            K = tramo(t, 0, 6, dur - 12, dur); s = onda(t - 1, periodo / 2.0)
            return self.P(alza=4 * K, h=((-24 + 2 * s) * K, 14 * onda(t, dur) * K, 0), ore=(-12 * K, 0), mas=self.tr((-46 + 18 * s) * K, 18 * onda(t, periodo * 1.5) * K), rf=dict(z=-1.0 * self.q * K))
        return Anim(f, dur)

    def A4(self):
        return self.huele(90)

    def A5(self):
        return _a(self.G6(), 90)

    def A6(self):
        def f(t):
            w = tramo(t, 2, 8, 32, 46)
            return self.P(y=.3 * self.q * w, h=(8 * w, 6 * onda(t, 9, -.1) * w, 24 * onda(t, 9) * w), ore=(0, 26 * onda(t, 9, .1) * w), rol=2.5 * onda(t, 9, -.2) * w, mas=self.tr(10 * w, 34 * onda(t, 9, -.15) * w), cola=(0, 20 * onda(t, 9) * w))
        return Anim(f, 50)

    def E0(self):
        return self._con(self.pastar(60), lambda t: self.tr(18 * onda(t, 14) * tramo(t, 12, 16, 42, 48), 0))

    def E1(self):
        return self.huele(40)

    def G1(self):
        return self._con(Base.G1(self), lambda t: self.tr(20 * onda(t, 8) * tramo(t, 12, 18, 66, 76), 16 * onda(t, 22) * tramo(t, 12, 18, 66, 76)))

    def ATAQUE(self):
        return Base.ATAQUE(self)


class Okapi(Ungulado):
    morro = 23.0
    lengua = 'tongue'

    def len(self, z, a, b=0):
        return {'tongue': (0, 0, z, a, b, 0)}

    def A1(self):       # ramonea con la lengua (bocado en el 6 de cada 20)
        def f(t):
            K = tramo(t, 0, 5, 108, 120); u = t % 20.0; g = curva(u, (0, .1), (5, 1), (8, .8), (13, 0), (20, .1)); ti = curva(u, (5, 0), (8, 1), (13, 0)); q = self.q
            return self.P(alza=3 * K, n=((-14 + 5 * ti) * K, 6 * onda(t, 40) * K, 0), h=((-20 + 8 * ti) * K, 0, 5 * onda(t, 40) * K), ore=(0, 10 * onda(t, 20) * K), rf=dict(z=-1.0 * q * K), mas=self.len((2.6 - 3.4 * g) * K, (-46 * g) * K, 16 * onda(t, 20) * K), cola=(0, 14 * onda(t, 14) * K))
        return Anim(f, 120)

    def A2(self):
        return _orejas(self, 80)

    def A3(self):       # duerme echado con la cabeza vuelta sobre el lomo
        def f(t):
            w = suave(t, 26, 52); p = max(0, t - 52)
            return self.echado(t, n=((-16 + 1 * onda(p, 80)) * w + 24 * tramo(t, 0, 10, 14, 28), 118 * w, 0), h=((44 + 1 * onda(p, 80)) * w, 16 * w, 0), ore=(16 * w, 14 * w + 14 * tramo(p % 80, 40, 42, 43, 46)), cola=(0, 0))
        return Anim(f, 212, 52)

    def A4(self):       # se vuelve y se lame el costado (en el 6 de cada 30)
        def f(t):
            K = tramo(t, 0, 5, 86, 100); g = .5 + .5 * onda(t - 1.5, 15)
            return self.P(gui=5 * K, n=(12 * K, 66 * K, 0), h=((10 + 7 * g) * K, 44 * K, 0), ore=(10 * K, 0), mas=self.len((1 - 1.8 * g) * K, (-10 - 20 * g) * K), cola=(0, 12 * onda(t, 20) * K))
        return Anim(f, 100)

    def A5(self):
        return _a(self.G6(), 90)

    def A6(self):
        a = Ciervo.A6(self)
        return _a(a, 80, 78)

    def E0(self):
        return self.pastar(60)

    def E1(self):       # se lame la oreja con esa lengua larguisima
        def f(t):
            K = tramo(t, 0, 9, 40, 50); g = onda(t, 16)
            return self.P(n=(-3 * K, 10 * K, 0), h=(6 * K, 16 * K, 22 * K + 3 * g * K), ore=(0, 14 * K + 8 * g * K), mas=self.len(-.8 * K, (-74 + 16 * g) * K, 24 * K))
        return Anim(f, 50)

    def ATAQUE(self):
        return self.topetazo()


class Mofeta(PandaRojo):
    cola_suelo = (0, 0)
    morro = 23.6

    def _bajar(self, k):
        return Tejon._bajar(self, k)

    def erguido(self, K, **o):
        d = dict(alza=58 * K, z=1.4 * K, y=-1.6 * K, rh=dict(z=-.2 * K, x=.3 * K), lh=dict(z=-.2 * K, x=.3 * K), rf=dict(ang=(-50 * K, 44 * K, 20 * K), ab=-4 * K), lf=dict(ang=(-50 * K, 44 * K, 20 * K), ab=-4 * K), cola=(26 * K, 0), cola2=(-20 * K, 0))
        d.update(o)
        return d

    def A2(self):
        return _rastrea(self, 20)

    def A3(self):
        return _cava(self, 100)

    def A4(self):
        return PandaRojo.A4(self)

    def A5(self):       # se abanica con el plumero
        def f(t):
            w = tramo(t, 0, 10, 86, 100)
            return self.P(rol=1.5 * onda(t, 25) * w, h=(-4 * w, 8 * onda(t, 50) * w, 0), cola=(18 * w, 30 * onda(t, 25) * w), cola2=(-14 * w, 24 * onda(t, 25, -.18) * w))
        return Anim(f, 100)

    def A6(self):
        return _a(self.G6(), 110)

    def E0(self):       # aviso: plumero tieso y pisotones con las dos manos
        def f(t):
            w = tramo(t, 0, 6, 42, 50); p = max(0, onda(t, 10)) * w
            pata = dict(ang=(-26 * p, 40 * p, 0)) if p > .02 else {}
            return self.P(alza=(3 + 9 * p) * w, y=-.7 * p, h=(4 * w - 4 * p, 0, 0), hd=(0, -.4 * w), ore=(14 * w, 0), rf=pata, lf=pata, cola=(40 * w, 4 * onda(t, 5) * w), cola2=(-30 * w, 0))
        return Anim(f, 50)

    def E1(self):       # pino sobre las manos con la cola por delante
        def f(t):
            K = curva(t, (0, 0), (8, 1), (22, 1), (30, 0)); v = onda(t, 6) * K
            z = suave(K, .02, .3)
            return self.P(alza=(-62 + 2 * v) * K, y=-3.6 * K, z=-2.6 * K, h=(24 * K, 0, 0), rf=dict(z=0), lf=dict(z=0), rh=dict(ang=((-10 + 6 * v) * z, 40 * z, 20 * z), ab=6 * K), lh=dict(ang=((-4 - 6 * v) * z, 40 * z, 20 * z), ab=6 * K), cola=(40 * K, 5 * v), cola2=(10 * K, 0))
        return Anim(f, 30)


class Suricata(PandaRojo):
    cola_suelo = (24, 0)
    morro = 23.6
    SENTADO = None

    def _bajar(self, k):
        return Tejon._bajar(self, k)

    def erguido(self, K, **o):
        """Tiesa como un palo, apoyada en el rabo."""
        d = dict(alza=80 * K, z=1.6 * K, y=-2.2 * K, rh=dict(z=-1.0 * K, x=.2 * K), lh=dict(z=-1.0 * K, x=.2 * K), rf=dict(ang=(-16 * K, 0, 40 * K), ab=2 * K), lf=dict(ang=(-16 * K, 0, 40 * K), ab=2 * K), cola=(62 * K, 0))
        d.update(o)
        return d

    def otea(self, dentro):
        def f(t):
            K = suave(t, 0, 12) if dentro else 1; p = max(0, t - 14) if dentro else t; g = 44 * curva(p % 80, (0, 0), (7, 1), (26, .95), (33, -1), (52, -.95), (58, .3), (72, .25), (80, 0))
            return self.P(**self.erguido(K, h=((-4 + 2 * onda(p, 20)) * K, g, 0), rol=1.5 * onda(p, 40)))
        return Anim(f, 94 if dentro else 80, 14 if dentro else 0)

    def A1(self):
        return self.otea(True)

    def V1(self):       # centinela
        return self.otea(False)

    def A2(self):
        return _cava(self, 100, 8.0)

    def A3(self):
        return PandaRojo.A2(self)

    def A4(self):
        return _rastrea(self, 18)

    def A5(self):
        return PandaRojo.A4(self)

    def A6(self):       # toma el sol sentada, panza arriba y brazos abiertos
        def f(t):
            K = suave(t, 0, 16); p = max(0, t - 18)
            return self.P(**self.erguido(K, y=.6 * K, alza=(96 + 2 * onda(p, 60)) * K, h=((-16 + 2 * onda(p, 60)) * K, 8 * onda(p, 120) * K, 5 * onda(p, 60) * K), rf=dict(ang=(-14 * K, -14 * K, 20 * K), ab=-34 * K), lf=dict(ang=(-14 * K, -14 * K, 20 * K), ab=-34 * K), rh=dict(ang=(-82 * K, 6 * K, 0), ab=-14 * K), lh=dict(ang=(-82 * K, 6 * K, 0), ab=-14 * K)))
        return Anim(f, 138, 18)
    E1 = None


class Gorila(OsoPardo):
    """Los brazos son las patas de delante: el codo dobla al reves que una rodilla (angulo negativo)."""
    boca = False
    calma = .6

    def __init__(self, raiz):
        OsoPardo.__init__(self, raiz)
        self.q = 1.0

    def _bajar(self, k):
        return dict(alza=-10 * k, y=2.5 * k, h=(34 * k, 0, 0), hd=(3 * k, -2 * k), rf=dict(z=-4 * k), lf=dict(z=-2 * k))

    def baja(self, k=1.0, meta=None, **o):      # no llega con la cara al suelo: solo se inclina
        self._baja = ((meta,), 1.0)
        return Base.baja(self, k, meta, **o)

    def sienta(self, K, **o):
        """Sentado sobre el culo, espalda casi recta y piernas dobladas delante."""
        d = dict(alza=40 * K, y=4.6 * K, z=1.5 * K, h=(4 * K, 0, 0), rh=dict(ang=(-88 * K, 46 * K, 34 * K), ab=-14 * K, y=0), lh=dict(ang=(-88 * K, 46 * K, 34 * K), ab=-14 * K, y=0), rf=dict(ang=(-12 * K, -34 * K, 20 * K), ab=-4 * K), lf=dict(ang=(-12 * K, -34 * K, 20 * K), ab=-4 * K))
        d.update(o)
        return d

    def pie(self, K, **o):
        d = dict(alza=54 * K, y=-6.5 * K, z=2.5 * K, rh=dict(z=-1.5 * K, x=.8 * K), lh=dict(z=-1.5 * K, x=.8 * K), rf=dict(ang=(-6 * K, -22 * K, 10 * K), ab=-8 * K), lf=dict(ang=(-6 * K, -22 * K, 10 * K), ab=-8 * K))
        d.update(o)
        return d

    def A1(self):       # sentado, se busca bichos en el brazo con la otra mano
        def f(t):
            K = suave(t, 0, 18); w = suave(t, 14, 26); p = max(0, t - 26); r = onda(p, 11) * w; g = onda(p, 134)
            return self.P(**self.sienta(K, h=((14 + 2 * r) * w + 4 * K, 16 * w + 4 * g * w, 5 * w), rf=dict(ang=((-46 + 4 * r) * K, (-70 + 6 * r) * K, 10 * K), ab=22 * K), lf=dict(ang=((-48 + 3 * g) * K, -30 * K, 10 * K), ab=8 * K)))
        return Anim(f, 160, 26)

    def A2(self):       # recoge ramas a un lado y a otro y las aplasta (golpe en el 6 de cada 12)
        def f(t):
            K = suave(t, 0, 6); u = t % 24.0; a = curva(u, (0, .5), (6, 0), (12, .5), (15, 1), (18, .5), (24, .5)); s = onda(t - 6, 24, .25)
            der = curva(u, (0, .8), (6, 0), (14, 0), (20, 1), (24, .8)); izq = curva(u, (2, 0), (8, 1), (12, .8), (18, 0), (24, 0))
            m = lambda v: dict(ang=((-44 - 46 * v) * K, (-20 - 30 * v) * K, 14 * K), ab=-6 * K)
            return self.P(**self.sienta(K, alza=22 * K, h=((24 + 3 * onda(t, 12)) * K, 16 * s * K, 0), rol=2.5 * s * K, rf=m(der), lf=m(izq)))
        return Anim(f, 120, 24)

    def A3(self):       # siesta: sentado, brazos cruzados y la barbilla en el pecho
        def f(t):
            K = suave(t, 0, 26); w = suave(t, 18, 34); p = max(0, t - 34); r = onda(p, 80)
            c = curva(p % 160, (90, 0), (120, 9), (124, -3), (134, 0))
            return self.P(**self.sienta(K, alza=(34 + 1.2 * r) * K, h=((8 * K + 20 * w) + 1.5 * r + c * .6, 0, 5 * w), rf=dict(ang=((-4 + 1.5 * r) * K, -84 * K, 0), ab=24 * K), lf=dict(ang=((-14 + 1.5 * r) * K, -84 * K, 0), ab=24 * K)))
        return Anim(f, 194, 34)

    def A4(self):       # se pone de pie y mira a lo lejos
        def f(t):
            K = suave(t, 0, 14); p = max(0, t - 16); g = 28 * curva(p % 84, (0, 0), (12, 1), (36, .9), (48, -1), (72, -.9), (84, 0))
            return self.P(**self.pie(K, h=((6 + 1.5 * onda(p, 28)) * K, g, 0), rol=1.2 * onda(p, 42) * K))
        return Anim(f, 100, 16)

    def E0(self):       # se golpea el pecho con los punos por turnos
        def f(t):
            K = tramo(t, 0, 7, 32, 40); w = tramo(t, 5, 9, 29, 33); a, b = max(0, onda(t, 5)), max(0, onda(t, 5, .5)); v = onda(t, 2.5) * w
            m = lambda x: dict(ang=((26 - 22 * x * w) * K, (-134 + 30 * x * w) * K, 0), ab=(16 - 20 * x * w) * K)
            return self.P(**self.pie(K, h=((-10 + v) * K, 0, 5 * onda(t, 20) * w), rol=2 * onda(t, 5) * w, rf=m(a), lf=m(b)))
        return Anim(f, 40)

    def E1(self):       # sentado, se lleva hojas a la boca
        def f(t):
            K = tramo(t, 0, 14, 66, 80); g = .5 - .5 * math.cos(2 * math.pi * t / 26.0); r = onda(t, 7)
            return self.P(**self.sienta(K, h=((8 + 2 * r) * K, 5 * onda(t, 52) * K, 2 * onda(t, 14) * K), rf=dict(ang=(-30 * K, (-46 - 80 * g) * K, 10 * K), ab=(6 + 18 * g) * K), lf=dict(ang=(-26 * K, -46 * K, 10 * K), ab=2 * K)))
        return Anim(f, 80)

    def ATAQUE(self):   # alza los dos brazos y los descarga
        def f(t):
            K = curva(t, (0, 0), (6, 1), (9, .6), (12, .1), (18, 0)); g = curva(t, (6, 0), (10, 1), (13, .8), (18, 0)); z = curva(t, (0, 0), (5, 1), (11, 1), (15, 0))
            m = dict(ang=((-150 * (1 - g) - 62 * g) * z, (-30 * (1 - g)) * z, 10 * z), ab=-4 * z) if z > .001 else {}
            return self.P(alza=30 * K - 8 * g, y=-3.5 * K + 1.5 * g, z=2 * K - 4 * g, h=(-8 * K + 12 * g, 0, 0), rf=m, lf=m, rh=dict(z=1.2 * g))
        return Anim(f, 18)

    def NADAR(self):    # braceando con los dos brazos por turnos
        def f(t):
            u = 2 * math.pi * t / 20.0
            br = lambda a: dict(ang=(-46 + 34 * math.cos(a), -34 - 26 * math.sin(a), 14))
            tr = lambda a: dict(ang=(6 + 24 * math.cos(a), 34 + 26 * math.sin(a), 24))
            return self.P(alza=10 + 1.5 * math.sin(2 * u), y=.5 * math.sin(2 * u), rol=2.5 * math.sin(u), h=(-12 + 2 * math.sin(2 * u + 1), 0, 0), rf=br(u), lf=br(u + math.pi), rh=tr(u + math.pi), lh=tr(u))
        return Anim(f, 20, 0)

    def G5(self):       # se rasca el pecho
        def f(t):
            w = tramo(t, 0, 14, 64, 80); r = onda(t, 9) * tramo(t, 14, 20, 58, 66)
            return self.P(alza=6 * w, x=.8 * w, h=(10 * w, 10 * w, 6 * w), rf=dict(ang=((-30 + 4 * r) * w, (-92 + 10 * r) * w, 0), ab=14 * w))
        return Anim(f, 80)

    def G6(self):       # se despereza echando el cuerpo atras
        def f(t):
            a = tramo(t, 0, 20, 44, 70)
            return self.P(z=3 * a, y=1.6 * a, alza=-8 * a, h=(-16 * a, 0, 0), rf=dict(z=-4 * a), lf=dict(z=-4 * a))
        return Anim(f, 82)

    def G8(self):
        return self.vigila()

    def AGRESIVO(self):
        def f(t):
            return self.P(y=.8, z=-1, h=(10 + onda(t, 8), 0, onda(t, 8, .3)), hd=(1, -1), rf=dict(z=-1.5, x=.8), lf=dict(z=-1.5, x=.8))
        return Anim(f, 24, 0)


# ---- grupo 5
class Simio(Gorila):
    """Monos de brazos largos: las posturas del gorila ajustadas a su talla y a lo erguidos que van."""
    def __init__(self, raiz):
        Gorila.__init__(self, raiz)
        self.e = self.L / 19.0; self.et = self.Lt / 9.0
        self.rec = -self.b.p['body'].rot[0] * (180 / math.pi if abs(self.b.p['body'].rot[0]) < 1.6 else 1) - 18

    def _bajar(self, k):
        e = self.e
        return dict(alza=-8 * k, y=2.5 * e * k, h=(34 * k, 0, 0), hd=(3 * e * k, -2 * e * k), rf=dict(z=-4 * e * k), lf=dict(z=-2 * e * k))

    def _ajusta(self, d, K, o):
        d['alza'] -= self.rec * K; d['y'] *= self.et; d['z'] *= self.e
        o = dict(o)
        if 'alza' in o:
            o['alza'] -= self.rec * K
        d.update(o)
        return d

    def sienta(self, K, **o):
        return self._ajusta(Gorila.sienta(self, K), K, o)

    def pie(self, K, **o):
        d = Gorila.pie(self, K); d['y'] *= self.alto
        return self._ajusta(d, K, o)
    alto = 1.0
    MANO = dict(ang=(-12, -34, 20), ab=-4)

    def sentado_(self, dura, f):
        """Sentado: f(t, K) da lo que hacen la cabeza y los brazos."""
        def g(t):
            K = tramo(t, 0, 14, dura - 14, dura)
            return self.P(**self.sienta(K, **f(t, K)))
        return Anim(g, dura)

    def brazo(self, K, a, b, ab=0, g=10):
        return dict(ang=(a * K, b * K, g * K), ab=ab * K)

    def espulga(self, dura):
        """Se busca bichos en un brazo y se los lleva a la boca."""
        def f(t, K):
            r = onda(t, 11) * tramo(t, 16, 22, dura - 24, dura - 16); c = curva(t % 44, (26, 0), (32, 1), (38, 1), (44, 0)) * tramo(t, 16, 22, dura - 24, dura - 16)
            return dict(h=((18 + 2 * r - 12 * c) * K, (16 - 10 * c) * K, 5 * K), rf=self.brazo(K, -46 + 4 * r + 14 * c, -70 + 6 * r - 52 * c, 22), lf=self.brazo(K, -48 + 3 * onda(t, 60), -30, 8))
        return self.sentado_(dura, f)

    def come(self, dura, vuelta=26.0):
        def f(t, K):
            g = .5 - .5 * math.cos(2 * math.pi * t / vuelta); r = onda(t, 7)
            return dict(h=((8 + 2 * r) * K, 5 * onda(t, 52) * K, 2 * onda(t, 14) * K), rf=self.brazo(K, -30, -46 - 80 * g, 6 + 18 * g), lf=self.brazo(K, -26, -46, 2))
        return self.sentado_(dura, f)

    def bosteza(self, dura):
        """Bosteza echando la cabeza atras y tapandose con el dorso de la mano."""
        def f(t, K):
            k = curva(t, (14, 0), (36, 1), (64, 1), (82, 0)); v = onda(t, 9) * k
            return dict(h=(-26 * k + 6 * tramo(t, 82, 88, 92, 98) + v, 6 * k, 8 * k), y=(4.6 * self.et - .6 * k) * K, rf=self.brazo(K, -30 - 6 * k, -46 - 84 * k, 6 + 14 * k))
        return self.sentado_(dura, f)

    def desperezo(self, dura):
        """Estira los dos brazos por encima de la cabeza."""
        def f(t, K):
            k = curva(t, (12, 0), (36, 1), (72, 1), (92, 0)); v = onda(t, 24) * k
            return dict(h=(-18 * k, 6 * v, 0), rol=4 * v, rf=self.brazo(K, -12 - 142 * k, -34 + 22 * k + 8 * v, -4 - 8 * k), lf=self.brazo(K, -12 - 142 * k, -34 + 22 * k - 8 * v, -4 - 8 * k))
        return self.sentado_(dura, f)

    def rasca_barriga(self, dura):
        def f(t, K):
            r = onda(t, 8) * tramo(t, 14, 20, dura - 26, dura - 18)
            return dict(alza=34 * K, h=((-6 + 2 * r) * K, 10 * onda(t, dura) * K, 5 * K), rf=self.brazo(K, 4 + 5 * r, -88 + 9 * r, 24))
        return self.sentado_(dura, f)

    def G5(self):
        return self.rasca_barriga(80)

    def G6(self):
        return _a(Gorila.G6(self), 82)

    def trepa(self):
        """Subiendo por un tronco: abrazado, mano sobre mano."""
        def f(t):
            u = 2 * math.pi * t / 24.0; e = self.e
            m = lambda a: dict(ang=(-128 + 26 * math.sin(a), -26 + 18 * math.cos(a), 10), ab=8)
            p = lambda a: dict(ang=(-52 + 20 * math.sin(a), 58 - 16 * math.sin(a), 20), ab=6)
            return self.P(alza=70 - self.rec, y=(-3 + .5 * math.sin(2 * u)) * e, z=1.5 * e, rol=3 * math.sin(u), h=(-10, 5 * math.sin(u), 0), rf=m(u), lf=m(u + math.pi), rh=p(u + math.pi), lh=p(u))
        return Anim(f, 24, 0)


class Orangutan(Simio):
    calma = .6

    def A1(self):       # se huele los dedos
        def f(t, K):
            k = tramo(t, 16, 28, 82, 94); r = onda(t, 9) * k
            return dict(h=((6 + 2 * r) * K, -6 * k, 6 * k), rf=self.brazo(K, -30, -46 - 82 * k + 3 * r, 6 + 18 * k))
        return self.sentado_(110, f)

    def A2(self):       # se peina la melena con la mano
        def f(t, K):
            k = tramo(t, 14, 26, 84, 96); r = onda(t, 22)
            return dict(h=((10 + 3 * r) * k, 10 * k, (12 + 5 * r) * k), rf=self.brazo(K, -12 - (112 + 12 * r) * k, -34 - (92 - 14 * r) * k, -4 + 24 * k))
        return self.sentado_(110, f)

    def A3(self):
        return self.rasca_barriga(100)

    def A4(self):       # mira las copas
        def f(t, K):
            k = tramo(t, 12, 28, 116, 128)
            return dict(h=(-32 * k, 26 * curva(t, (20, 0), (40, 1), (66, .9), (86, -1), (110, -.9), (128, 0)), 4 * k))
        return self.sentado_(140, f)

    def A5(self):
        return self.bosteza(110)

    def A6(self):
        return self.desperezo(120)

    def E0(self):       # se rasca la cabeza
        def f(t):
            w = tramo(t, 0, 10, 40, 50); r = onda(t, 8) * w; e = self.e
            return self.P(x=.8 * e * w, alza=5 * w, h=((8 + 2 * r) * w, 8 * w, 16 * w), rf=dict(ang=((-122 + 5 * r) * w, (-124 + 12 * r) * w, 0), ab=20 * w), lf=dict(x=-1 * w))
        return Anim(f, 50)
    E1 = None

    def V1(self):       # llueve: se tapa la cabeza con las dos manos
        def f(t):
            r = onda(t, 40)
            m = dict(ang=(-118 + 2 * r, -128 + 2 * r, 0), ab=20)
            return self.P(**self.sienta(1, h=(16 + 2 * r, 6 * onda(t, 80), 0), rf=m, lf=m))
        return Anim(f, 80, 0)

    def V2(self):
        return self.trepa()


class Chimpance(Simio):
    calma = .9

    def A1(self):
        return self.espulga(130)

    def A2(self):
        g = Gorila.E0(self)
        return Anim(lambda t: g.f(t if t < 10 else 10 + (t - 10) % 20 if t < 70 else 20 + (t - 70)), 90)

    def A3(self):
        return _orejas(self, 80)

    def A4(self):
        return self.come(110)

    def A5(self):
        return self.bosteza(110)

    def A6(self):       # sentado, se balancea abrazandose las rodillas
        def f(t, K):
            r = onda(t, 30) * tramo(t, 12, 20, 100, 108)
            return dict(alza=(38 + 7 * r) * K, h=((10 - 6 * r) * K, 0, 0), rf=self.brazo(K, -30, -36, 16), lf=self.brazo(K, -30, -36, 16))
        return self.sentado_(120, f)

    def E0(self):
        return Orangutan.E0(self)

    def E1(self):       # lanza una piedra por encima del hombro
        def f(t):
            c = curva(t, (0, 0), (6, 1), (9, 0)); g = curva(t, (6, 0), (10, 1), (16, 0)); K = tramo(t, 0, 4, 11, 16); e = self.e
            return self.P(alza=(24 * c + 6 * g), y=-2.5 * e * c, z=(2 * c - 2 * g) * e, gui=-10 * c + 12 * g, h=(-6 * c + 8 * g, 0, 0), rf=dict(ang=((-176 * c - 74 * g) * K, (-60 * c - 6 * g) * K, 0), ab=-6 * K) if K > .001 else {})
        return Anim(f, 16)

    def E2(self):       # sentado, mete el dedo en el termitero y se lo lleva a la boca
        def f(t, K):
            u = t % 26.0; g = curva(u, (0, 0), (6, 1), (12, 1), (18, 0), (26, 0)); r = onda(t, 6) * (1 - g)
            return dict(alza=30 * K, h=((22 - 12 * g + r) * K, 0, 4 * K), rf=self.brazo(K, -44 + 12 * g, -8 - 118 * g, 6 + 16 * g), lf=self.brazo(K, -40, -18, 0))
        return self.sentado_(120, f)


class Gibon(Simio):
    calma = 1.1
    alto = .6

    def A1(self):       # canta de pie, cada vez mas alto (nota en el 6 de cada 22)
        def f(t):
            K = tramo(t, 0, 12, 116, 130); u = t % 22.0; g = curva(u, (1, 0), (6, 1), (14, .8), (20, 0)) * K; v = onda(t, 4) * g
            m = lambda s: dict(ang=((-10 - 26 * g) * K, (-22 - 20 * g) * K, 10 * K), ab=(-10 - 16 * g) * K)
            return self.P(**self.pie(K, h=((4 - 30 * g + v) * K, 6 * onda(t, 65) * K, 0), rol=1.5 * onda(t, 44) * K, rf=m(0), lf=m(1)))
        return Anim(f, 130)

    def A2(self):
        return self.espulga(130)

    def A3(self):       # sin orejas a la vista: gira la cabeza a cada ruido
        def f(t, K):
            g = curva(t % 60, (0, 0), (5, 1), (22, 1), (27, -1), (46, -1), (52, 0))
            return dict(h=(-6 * K, 46 * g * K, 12 * g * K))
        return self.sentado_(90, f)

    def A4(self):
        return self.come(120, 24.0)

    def A5(self):
        return self.rasca_barriga(90)

    def A6(self):
        return self.desperezo(110)

    def A7(self):       # de puntillas, brazos en alto, se mece como colgado de una rama
        def f(t):
            K = tramo(t, 0, 14, 104, 120); r = onda(t, 40) * K
            b = lambda s: dict(ang=((-172 + 5 * r) * K, -10 * K, 0), ab=(-10 + 7 * s * r) * K)
            return self.P(**self.pie(K, alza=54 * K, h=(-10 * K, 14 * r, 6 * r), rol=9 * r, x=1.2 * r, rf=b(1), lf=b(-1), rh=dict(z=(-1.2 + .8 * r) * K, pie=24 * K), lh=dict(z=(-1.2 - .8 * r) * K, pie=24 * K)))
        return Anim(f, 120)
    E0 = None
    E1 = None


class Mandril(PandaRojo):
    boca = True
    morro = 23.0
    cola_suelo = (20, 0)

    def manos(self, dura, f):
        """Sentado y con las manos libres."""
        def g(t):
            S = tramo(t, 0, 14, dura - 14, dura)
            return mezclar(self.P(), self.sentado(alza=48, **f(t)), S)
        return Anim(g, dura)

    def A1(self):
        def f(t):
            r = onda(t, 10); c = curva(t % 44, (26, 0), (32, 1), (38, 1), (44, 0))
            return dict(h=(22 + 2 * r - 10 * c, 14 - 10 * c, 6), rf=dict(ang=(-62 + 4 * r - 22 * c, 44 + 8 * r + 40 * c, 14), ab=14), lf=dict(ang=(-52, 26 + 3 * onda(t, 60), 14), ab=6), jaw=6 * c * abs(onda(t, 6)))
        return self.manos(130, f)

    def A2(self):
        return _orejas(self, 90)

    def A3(self):
        def f(t):
            l = .5 + .5 * onda(t, 30); r = onda(t, 7)
            return dict(h=(8 + 2 * r, 6 * onda(t, 60), 2 * onda(t, 14)), jaw=5 + 5 * r, rf=dict(ang=(-52 - 30 * l, 44 + 48 * l, 14), ab=6 + 8 * l), lf=dict(ang=(-44, 40, 16), ab=2))
        return self.manos(120, f)

    def A4(self):       # bosteza de amenaza: ensena los colmillos y pasea la cabeza
        def f(t):
            k = curva(t, (0, 0), (16, .3), (30, 1), (62, 1), (76, .1), (90, 0)); q = self.q
            return self.P(alza=6 * k, z=-.6 * q * k, h=(-26 * k, 18 * onda(t - 30, 40) * tramo(t, 28, 34, 58, 66), 4 * k), jaw=52 * k, ore=(16 * k, 0), rf=dict(z=-1.2 * q * k), cola=(24 * k, 0))
        return Anim(f, 90)

    def A5(self):
        return _a(self.G5(), 90, 80)

    def A6(self):
        return _a(self.G6(), 110)
    E0 = None
    E1 = None
    SENTADO = None


class Lemur(PandaRojo):
    cola_suelo = (0, 0)
    morro = 23.4

    def A1(self):
        return PandaRojo.A2(self)

    def A2(self):       # agita la cola anillada por encima de la cabeza
        def f(t):
            w = tramo(t, 0, 10, 86, 100)
            return self.P(rol=1.5 * onda(t, 25) * w, alza=-3 * w, h=(-4 * w, 8 * onda(t, 50) * w, 0), cola=(16 * w, 24 * onda(t, 25) * w), cola2=(8 * w, 26 * onda(t, 25, -.18) * w))
        return Anim(f, 100)

    def A3(self):
        return _rastrea(self, 20)

    def A4(self):
        return _orejas(self, 80)

    def A5(self):
        return _a(self.G6(), 120)

    def A6(self):
        return PandaRojo.A1(self)

    def E0(self):
        return _a(self.G5(), 50, 80)

    def E1(self):       # toma el sol sentado, brazos abiertos y panza al aire
        def f(t):
            S = tramo(t, 0, 18, 142, 160); r = onda(t, 60)
            s = self.sentado(alza=66, h=(-14 + 2 * r, 10 * onda(t, 150), 4 * r), rf=dict(ang=(-22, 12, 20), ab=-58 + 2 * r), lf=dict(ang=(-22, 12, 20), ab=-58 + 2 * r), rh=dict(ang=(-74, 16, 10), ab=-22, z=0), lh=dict(ang=(-74, 16, 10), ab=-22, z=0), cola=(-40, 0), cola2=(-20, 0))
            return mezclar(self.P(), s, S)
        return Anim(f, 160)

    def V1(self):       # saltitos de lado, de pie y con los brazos en alto (sifaka)
        def f(t):
            b = abs(math.sin(math.pi * t / 10.0)); l = onda(t, 20)
            return self.P(**self.erguido(1, y=-2.6 * self.q - 2.6 * self.q * b, rol=5 * l, h=(-4, 0, -4 * l), rf=dict(ang=(-118 + 10 * b, 24, 10), ab=-26), lf=dict(ang=(-118 + 10 * b, 24, 10), ab=-26),
                          rh=dict(ang=(-14 * b, 30 * b, 16 * b)), lh=dict(ang=(-14 * b, 30 * b, 16 * b)), cola=(10 + 8 * b, 10 * l), cola2=(0, 14 * l)))
        return Anim(f, 20, 0)


class CabraMontes(Ciervo):
    morro = 23.2

    def A1(self):       # ramonea de pie sobre las patas de atras (bocado en el 6 de cada 20)
        def f(t):
            K = tramo(t, 0, 14, 104, 120); u = t % 20.0; g = curva(u, (0, 0), (6, 1), (10, .3), (20, 0)) * K; q = self.q
            return self.P(alza=52 * K, z=2.6 * q * K, y=-1.4 * q * K, n=((-30 + 8 * g) * K, 5 * onda(t, 40) * K, 0), h=((-4 - 12 * g) * K, 0, 4 * onda(t, 20) * K), ore=(0, 8 * onda(t, 20) * K), rh=dict(z=-1.0 * q * K, x=.4 * K), lh=dict(z=-1.4 * q * K, x=.4 * K),
                          rf=dict(ang=((-64 + 5 * onda(t, 40)) * K, 62 * K, 30 * K), ab=4 * K), lf=dict(ang=((-54 - 5 * onda(t, 40)) * K, 66 * K, 30 * K), ab=4 * K), cola=(20 * K, 0))
        return Anim(f, 120)

    def A2(self):
        return self.vigila()

    def A3(self):
        return self.rumia()

    def A4(self):       # se rasca el lomo con la punta de los cuernos (en el 6 de cada 40)
        def f(t):
            K = tramo(t, 0, 5, 76, 90); r = onda(t, 13.333)
            return self.P(gui=6 * K, rol=3 * r * K, n=((-26 + 6 * r) * K, 26 * K, 0), h=((-34 + 9 * r) * K, 20 * K, 12 * K), ore=(14 * K, 0), cola=(20 * K, 16 * onda(t, 13.333) * K))
        return Anim(f, 90)

    def A5(self):
        return _a(self.G6(), 90)

    def A6(self):
        return Nu.sacude(self, 50)

    def V1(self):       # trepa por la pared, brazada a brazada
        def f(t):
            u = 2 * math.pi * t / 16.0; q = self.q
            m = lambda a: dict(ang=(-62 + 26 * math.sin(a), 40 - 24 * math.cos(a), 10))
            p = lambda a: dict(ang=(6 + 22 * math.sin(a), 24 - 18 * math.cos(a), 10))
            return self.P(alza=46, z=1.5 * q, y=(-1.6 + .4 * math.sin(2 * u)) * q, n=(-12, 0, 0), h=(10, 4 * math.sin(u), 0), ore=(12, 0), rf=m(u), lf=m(u + math.pi), rh=p(u + math.pi), lh=p(u), cola=(30, 0))
        return Anim(f, 16, 0)
    E1 = None
    E2 = None

    def ATAQUE(self):
        return self.topetazo()


class Yak(Bisonte):
    V1 = None
    V2 = None

    def A1(self):
        return Bufalo.A2(self)

    def SENTADO(self):
        return Bufalo.A2(self)

    def A2(self):
        return _a(Bisonte.A1(self), 120, 100)

    def A3(self):       # gruñe hondo (en el 6 de cada 22)
        def f(t):
            K = tramo(t, 0, 4, 40, 50); g = curva(t % 22, (2, 0), (6, 1), (14, .7), (21, 0)) * K; v = onda(t, 4) * g; q = self.q
            return self.P(alza=2 * K, z=-.4 * q * g, h=((4 - 16 * g + v) * K, 0, 1.5 * v), hd=(0, -.8 * q * g), ore=(12 * g, 6 * g), rf=dict(z=-1.0 * q * K), cola=(10 * g, 8 * onda(t, 12) * K))
        return Anim(f, 50)

    def A4(self):       # barre la nieve con el morro (golpe en el 6 de cada 14)
        def f(t):
            K = tramo(t, 0, 5, 98, 110); l = math.cos(2 * math.pi * (t - 6) / 28.0)
            return self.P(**self.baja(K * .95, h=(4 * abs(l) * K, 24 * l * K, 9 * l * K), x=-.4 * self.q * l * K, gui=2.5 * l * K, ore=(0, 10 * K), cola=(4 * K, 16 * onda(t, 16) * K)))
        return Anim(f, 110)

    def A5(self):
        return _a(self.G6(), 90)

    def sacude(self, dur):
        def f(t):
            w = tramo(t, 1, dur * .2, dur * .6, dur * .95)
            return self.P(y=.4 * self.q * w, h=(9 * w, 5 * onda(t, 9, -.1) * w, 20 * onda(t, 9) * w), ore=(0, 24 * onda(t, 9, .1) * w), rol=5 * onda(t, 9, -.2) * w, cola=(10 * w, 30 * onda(t, 9, -.3) * w))
        return Anim(f, dur)

    def A6(self):
        return self.sacude(50)

    def E1(self):       # se quita la nieve de encima
        return self.sacude(24)

    def E2(self):       # resopla
        def f(t):
            c = curva(t, (0, 0), (6, 1), (11, 0)); g = curva(t, (8, 0), (13, 1), (30, 0)); v = onda(t, 3) * g
            return self.P(alza=2 * c - 2 * g, h=(-12 * c + 12 * g + v, 0, 1.5 * v), hd=(0, -.6 * self.q * g), ore=(14 * g, 0))
        return Anim(f, 30)


class Caracal(Felino):
    def A1(self):
        return _orejas(self, 110)

    def A2(self):
        return _rastrea(self, 22)

    def A3(self):
        return self.lame()

    def A4(self):
        return _a(self.G6(), 120)

    def A5(self):
        return _a(self.G4(), 90, 60)

    def A6(self):
        return self.tumba(.25)

    def V1(self):       # en lo alto del salto, manotea a los pajaros
        def f(t):
            a, b = onda(t, 10), onda(t, 10, .5)
            return self.P(alza=62, y=-3, h=(-34, 0, 0), jaw=24, ore=(22, 0), rf=dict(ang=(-112 + 34 * a, 26 - 14 * a, 24), ab=6), lf=dict(ang=(-112 + 34 * b, 26 - 14 * b, 24), ab=6), rh=dict(ang=(18, 20, 40)), lh=dict(ang=(26, 26, 40)), cola=(-16, 14 * a), cola2=(20, 0))
        return Anim(f, 10, 0)


class Serval(Felino):
    def A1(self):       # escucha, se encoge y cae en picado sobre la presa, dos veces
        def f(t):
            p = t % 40.0; q = self.q
            c = curva(p, (4, 0), (16, 1), (19, 0)) + curva(p, (29, 0), (31, .7), (38, 0)); v = curva(p, (18, 0), (24, 1), (30, 0)); a = curva(p, (17, 0), (20, 1), (24, 0), (28, -1), (33, 0))
            if v < .02:
                return self.P(y=2.8 * q * c, alza=4 * a, h=(10 * c, 0, 6 * onda(t, 16) * c), hd=(1.2 * q * c, -.6 * q * c), ore=(-14 * c, 0), cola=(0, 14 * onda(t, 12) * c))
            return self.P(y=2.8 * q * c - 9 * q * v, alza=28 * a, h=(12 - 18 * a, 0, 0), ore=(-8 + 18 * v, 0), rf=dict(ang=(-64 * v - 12 * a, 40 * v, 30 * v), ab=6 * v), lf=dict(ang=(-58 * v - 12 * a, 40 * v, 30 * v), ab=6 * v),
                          rh=dict(ang=(42 * v, 26 * v, 24 * v)), lh=dict(ang=(48 * v, 26 * v, 24 * v)), cola=(18 * v, 0))
        return Anim(f, 80)

    def A2(self):
        return self.vigila()

    def A3(self):
        return _a(self.G5(), 90, 80)

    def A4(self):
        return _a(self.G3(), 70, 46)

    def A5(self):
        return _a(self.G6(), 110)

    def A6(self):
        return self.lame()

    def A7(self):
        return self.tumba(.2)


class Fenec(LoboCrin):
    boca = False
    morro = 23.5
    A7 = None
    E0 = None

    def A1(self):       # orejas como radares, cada una a su aire
        def f(t):
            w = tramo(t, 0, 8, 98, 110); a, b = curva(t % 54, (0, 0), (8, 1), (24, 1), (32, -1), (48, -1), (54, 0)), curva((t + 20) % 54, (0, 0), (8, -1), (24, -1), (32, 1), (48, 1), (54, 0)); q = self.q
            m = self.P(h=(-6 * w, 14 * a * w, 8 * b * w), y=-.2 * q * w, cola=(8 * w, 8 * onda(t, 27) * w))
            m[self.b.ruta['right_ear']] = np.array([0, 0, 0, -6 * w * RAD, 34 * a * w * RAD, 0]); m[self.b.ruta['left_ear']] = np.array([0, 0, 0, -6 * w * RAD, 34 * b * w * RAD, 0])
            return m
        return Anim(f, 110)

    def A2(self):
        return _rastrea(self, 22)

    def A3(self):
        return _a(self.G5(), 90, 80)

    def A4(self):
        return _a(self.G3(), 60, 46)

    def A5(self):
        return _a(self.G6(), 120)

    def A6(self):       # hecho una rosca, con la cola de manta
        return ovillo(self, 204)

    def E1(self):
        return _cava(self, 60, 8.0)


def ovillo(self, dura, guarda=0):
    """Se echa y se enrosca: la cabeza hacia la cola y la cola tapando el hocico."""
    fin = guarda or dura
    def f(t):
        w = suave(t, 26, 46) * (1 if not guarda else 1 - suave(t, guarda - 24, guarda - 8)); p = max(0, t - 46); r = onda(p, 80); q = self.q
        E = 99 if not guarda or t < guarda - 40 else max(0, (guarda - t) * .8)
        return self.echado(min(t, E), y=.25 * q * r * w, gui=10 * w, h=((16 + r) * w, 62 * w, -14 * w), hd=(2.6 * q * w, .8 * q * w), n=(20 * w, 40 * w, 0), ore=(10 * w, 10 * tramo(p % 80, 50, 52, 53, 56)), cola=(-4 * w, -74 * w), cola2=(0, -58 * w))
    return Anim(f, 206 if not guarda else guarda, *(() if guarda else (46,)))


# ---- grupo 6
class PerroSalvaje(LoboCrin):
    E0 = None

    def A1(self):
        return _rastrea(self, 20)

    def A2(self):
        return self.vigila()

    def A4(self):
        return _a(self.G3(), 70, 46)

    def A3(self):
        return _a(self.G5(), 90, 80)


class Coati(PandaRojo):
    cola_suelo = (0, 0)
    morro = 23.6

    def _bajar(self, k):
        return Tejon._bajar(self, k)

    def A1(self):       # hurga con el hocico y las unas
        return _cava(self, 110, 14.0)

    def A2(self):
        return _a(self.G5(), 90, 80)

    def A3(self):
        return _a(self.G3(), 70, 46)

    def A4(self):
        return _a(self.G6(), 110)

    def A5(self):
        return self.vigila()

    def A6(self):
        return PandaRojo.A1(self)

    def A7(self):
        return PandaRojo.A2(self)
    E0 = None
    E1 = None


class Huron(PandaRojo):
    cola_suelo = (0, 0)
    morro = 23.6

    def _bajar(self, k):
        return Tejon._bajar(self, k)

    def erguido(self, K, **o):
        d = dict(alza=74 * K, z=2.6 * K, y=-3.0 * K, rh=dict(z=-.2 * K, x=.3 * K), lh=dict(z=-.2 * K, x=.3 * K), rf=dict(ang=(-46 * K, 40 * K, 20 * K), ab=-2 * K), lf=dict(ang=(-46 * K, 40 * K, 20 * K), ab=-2 * K), cola=(66 * K, 0), cola2=(0, 0))
        d.update(o)
        return d

    def A1(self):
        return _rastrea(self, 20)

    def A2(self):       # baile de guerra: botes de lado con el lomo arqueado y la cola de escobilla
        def f(t):
            w = tramo(t, 0, 6, 80, 90); u = t % 12.0; b = curva(u, (0, 0), (5, 1), (10, 0)) * w; s = 1 if int(t // 12) % 2 == 0 else -1; g = onda(t, 24)
            pata = dict(ang=(-10 * b, 34 * b, 20 * b)) if b > .02 else {}
            return self.P(y=(-3.4 * b - .5 * w), x=1.6 * g * w, gui=22 * g * w, rol=9 * s * b, alza=-6 * w + 10 * onda(t, 12, .2) * w, h=(-12 * w, -18 * g * w, 14 * s * b), rf=pata, lf=pata, rh=pata, lh=pata, cola=(34 * w, 26 * onda(t, 12) * w), cola2=(6 * w, 20 * onda(t, 12, -.2) * w))
        return Anim(f, 90)

    def A3(self):
        return _a(self.G5(), 90, 80)

    def A4(self):
        return _a(self.G3(), 70, 46)

    def A5(self):
        return _a(self.G6(), 120)

    def A6(self):
        return PandaRojo.A1(self)

    def A7(self):
        return ovillo(self, 170, 170)
    E0 = None
    E1 = None


class TejonMiel(Tejon):
    boca = True

    def erguido(self, K, **o):
        d = Tejon.erguido(self, K); d['y'] = -4.0 * K; d['z'] = 2.6 * K; d['cola'] = (20 * K, 0)
        d.update(o)
        return d

    def A1(self):
        return _rastrea(self, 22)

    def A2(self):
        return _cava(self, 110)

    def grune(self, dura, periodo):
        """Gruñe a bocajarro: cabeza baja, boca abierta y sacudidas (en el 6 de cada periodo)."""
        def f(t):
            K = tramo(t, 0, 4, dura - 12, dura); g = curva(t % periodo, (2, 0), (6, 1), (11, .5), (periodo, 0)) * K; v = onda(t, 4) * g; q = self.q
            return self.P(alza=-5 * K, y=.6 * q * K, z=(.4 * K - .8 * g) * q, h=((8 - 12 * g + v) * K, 0, 3 * v), hd=(1.0 * q * K, -1.0 * q * g), jaw=(10 + 26 * g) * K, ore=(24 * K, 0), rf=dict(z=-1.0 * q * K, x=.4 * K), lf=dict(x=.4 * K), cola=(24 * K, 10 * onda(t, 10) * K))
        return Anim(f, dura)

    def A3(self):
        return self.grune(80, 16)

    def A4(self):
        return _a(self.G5(), 90, 80)

    def A5(self):
        return self.vigila()

    def A6(self):
        return ovillo(self, 204)
    E0 = None

    def E1(self):       # de pie, asalta la colmena a zarpazos
        def f(t):
            K = tramo(t, 0, 9, 50, 60); a, b = onda(t, 9) * K, onda(t, 9, .5) * K
            m = lambda r: dict(ang=((-92 + 32 * r) * K, (40 - 22 * r) * K, 14 * K), ab=6 * K)
            return self.P(**self.erguido(K, h=((-8 + 5 * a) * K, 6 * onda(t, 18) * K, 0), rol=3 * a, rf=m(a), lf=m(b), jaw=(8 + 8 * onda(t, 6)) * K))
        return Anim(f, 60)


class DemonioTasmania(TejonMiel):
    def A2(self):
        return self.grune(80, 16)

    def A3(self):
        return _orejas(self, 90)

    def A5(self):
        return _a(self.G6(), 110)

    def E1(self):       # chillido con la boca de par en par
        def f(t):
            c = curva(t, (0, 0), (4, 1), (7, 0)); g = curva(t, (4, 0), (8, 1), (22, .95), (30, 0)); v = onda(t, 4) * g; q = self.q
            return self.P(alza=-3 * c + 5 * g, z=(1.0 * c - .8 * g) * q, y=.6 * q * c, h=(10 * c - 26 * g + 2 * v, 4 * v, 6 * v), hd=(0, -.6 * q * g), jaw=62 * g + 4 * v, ore=(-20 * g, 0), rf=dict(z=-1.2 * q * g), cola=(22 * g, 10 * v))
        return Anim(f, 30)


class Wombat(Capibara):
    SENTADO = None
    REPOSO = Base.REPOSO
    boca = False

    def _bajar(self, k):
        q = self.q
        return dict(alza=-6 * k, y=.9 * q * k, h=(22 * k, 0, 0), hd=(5 * q * k, -.6 * q * k), rf=dict(z=-1.2 * q * k), lf=dict(z=.6 * q * k))

    def A1(self):
        return _rastrea(self, 22)

    def A2(self):
        return _cava(self, 100)

    def roe(self, dura, periodo=8.0):
        """Sentado, roe algo sujeto entre las dos manos."""
        def f(t):
            S = tramo(t, 0, 12, dura - 12, dura); r = onda(t, periodo)
            s = self.sentado(alza=36, h=(16 + 3 * r, 6 * onda(t, dura / 2.0), 2 * onda(t, periodo * 2)), rf=dict(ang=(-70 + 3 * r, 62, 14), ab=10), lf=dict(ang=(-70 - 3 * r, 62, 14), ab=10), ore=(0, 6 * r))
            return mezclar(self.P(), s, S)
        return Anim(f, dura)

    def A3(self):
        return self.roe(110)

    def A4(self):
        return _a(self.G5(), 90, 80)

    def A5(self):
        return _orejas(self, 90)

    def A6(self):
        def f(t):
            w = suave(t, 26, 46); p = max(0, t - 46)
            return self.echado(t, h=((14 + 1.5 * onda(p, 80)) * w, 12 * w, -6 * w), hd=(1.6 * self.q * w, 0), ore=(0, 12 * tramo(p % 80, 50, 52, 53, 56)))
        return Anim(f, 206, 46)

    def E0(self):
        return self.pastar(60)

    def E1(self):
        return _cava(self, 70)


class Marmota(PandaRojo):
    morro = 23.5
    cola_suelo = (30, 0)

    def _bajar(self, k):
        return Tejon._bajar(self, k)

    def erguido(self, K, **o):
        d = dict(alza=72 * K, z=2.2 * K, y=-2.6 * K, rh=dict(z=-.4 * K, x=.4 * K), lh=dict(z=-.4 * K, x=.4 * K), rf=dict(ang=(-44 * K, 46 * K, 20 * K), ab=2 * K), lf=dict(ang=(-44 * K, 46 * K, 20 * K), ab=2 * K), cola=(66 * K, 0))
        d.update(o)
        return d

    def A1(self):
        return _rastrea(self, 22)

    def A2(self):
        return Wombat.roe(self, 110)

    def A3(self):
        return PandaRojo.A2(self)

    def A4(self):
        return _a(self.G5(), 90, 80)

    def A5(self):
        return _a(self.G7(), 70, 72)

    def A6(self):
        return ovillo(self, 204)

    def E0(self):
        return self.pastar(60)

    def E1(self):       # silba: estirón y boca al cielo
        def f(t):
            g = curva(t, (0, 0), (4, 1), (13, .9), (20, 0)); v = onda(t, 3) * g
            return self.P(alza=8 * g, y=-.6 * g, h=(-26 * g + 2 * v, 0, 0), ore=(16 * g, 0), cola=(16 * g, 0))
        return Anim(f, 20)

    def V1(self):
        def f(t):
            g = 40 * curva(t % 80, (0, 0), (6, 1), (26, .95), (33, -1), (52, -.95), (58, .3), (72, .25), (80, 0))
            return self.P(**self.erguido(1, h=(-4 + 2 * onda(t, 20), g, 0), rol=1.2 * onda(t, 40)))
        return Anim(f, 80, 0)
    SENTADO = None


class LiebreArtica(PandaRojo):
    cola_suelo = (0, 0)
    morro = 23.4

    def _bajar(self, k):
        return Base._bajar(self, k * .8)

    def A1(self):
        return _rastrea(self, 22)

    def A2(self):       # se pone de pie y gira las orejas
        def f(t):
            K = tramo(t, 0, 12, 88, 100); a = curva(t % 50, (0, 0), (8, 1), (22, 1), (30, -1), (44, -1), (50, 0))
            m = self.P(**self.erguido(K, y=-1.6 * self.q * K, h=((-6 + 2 * onda(t, 25)) * K, 18 * a * K, 0)))
            m[self.b.ruta['right_ear']] = np.array([0, 0, 0, (8 - 16 * max(0, a)) * K * RAD, 40 * a * K * RAD, 0]); m[self.b.ruta['left_ear']] = np.array([0, 0, 0, (8 - 16 * max(0, -a)) * K * RAD, 40 * a * K * RAD, 0])
            return m
        return Anim(f, 100)

    def A3(self):
        return PandaRojo.A2(self)

    def A4(self):
        return Wombat.roe(self, 110, 6.0)

    def A5(self):
        return _a(self.G5(), 90, 80)

    def A6(self):
        return _a(self.G6(), 110)

    def V1(self):       # en pleno salto: estirada como una flecha
        def f(t):
            v = onda(t, 6)
            return self.P(alza=6, h=(-8, 0, 0), ore=(42, 0), rf=dict(ang=(-62 + 3 * v, 12, 20)), lf=dict(ang=(-56 + 3 * v, 12, 20)), rh=dict(ang=(58 + 3 * v, 14, 40)), lh=dict(ang=(64 + 3 * v, 14, 40)))
        return Anim(f, 6, 0)
    E0 = None
    E1 = None
    SENTADO = None


class Ardilla(PandaRojo):
    cola_suelo = (0, 0)
    morro = 23.6
    calma = 1.3

    def _bajar(self, k):
        return Tejon._bajar(self, k)

    def erguido(self, K, **o):
        d = dict(alza=62 * K, z=1.4 * K, y=-1.4 * K, rh=dict(z=-.3 * K, x=.3 * K), lh=dict(z=-.3 * K, x=.3 * K), rf=dict(ang=(-50 * K, 46 * K, 20 * K), ab=2 * K), lf=dict(ang=(-50 * K, 46 * K, 20 * K), ab=2 * K), cola=(24 * K, 0), cola2=(-10 * K, 0))
        d.update(o)
        return d

    def A3(self):       # latigazos de cola, nerviosa
        def f(t):
            w = tramo(t, 0, 5, 80, 90); r = onda(t, 9)
            return self.P(alza=2 * w, rol=1.5 * r * w, h=(-5 * w, 16 * onda(t, 45) * w, 0), ore=(-10 * w, 0), cola=((8 + 12 * onda(t, 9, .25)) * w, 16 * r * w), cola2=(12 * onda(t, 9) * w, 22 * onda(t, 9, -.2) * w))
        return Anim(f, 90)

    def A4(self):
        return _rastrea(self, 18)

    def A5(self):
        return _a(self.G5(), 100, 80)

    def A6(self):       # sentada, se arropa con la cola
        def f(t):
            S = tramo(t, 0, 16, 92, 110); r = onda(t, 40)
            s = self.sentado(alza=30, h=(18 + 2 * r, 12, 6), hd=(.6 * self.q, 0), rf=dict(ang=(-40, 46, 16), ab=8), lf=dict(ang=(-40, 46, 16), ab=8), cola=(52 + 2 * r, 8), cola2=(16 + 2 * r, 10))
            return mezclar(self.P(), s, S)
        return Anim(f, 110)

    def E0(self):       # roe la bellota a dos manos
        a = Wombat.roe(self, 60, 5.0)
        return a
    E1 = None
    SENTADO = None


class Numbat(Coati):
    def A1(self):
        return _cava(self, 110, 12.0)

    def A2(self):
        return _rastrea(self, 20)

    def A3(self):
        return _a(self.G5(), 90, 80)

    def A4(self):
        return _a(self.G3(), 70, 46)

    def A5(self):
        return _a(self.G6(), 110)

    def A6(self):
        return PandaRojo.A1(self)

    def A7(self):       # sentado al sol, mirando alrededor
        def f(t):
            S = tramo(t, 0, 14, 124, 140)
            s = self.sentado(h=(-6 + 2 * onda(t, 40), 30 * curva(t, (14, 0), (26, 1), (54, .9), (68, -1), (104, -.9), (120, 0)), 0), cola=(4, 12 * onda(t, 60)), cola2=(0, 14 * onda(t, 60, -.15)))
            return mezclar(self.P(), s, S)
        return Anim(f, 140)


# ---- grupo 7
class Perezoso(PandaRojo):
    calma = .7
    morro = 23.4
    SENTADO = None
    E0 = None
    E1 = None

    def _bajar(self, k):
        return Tejon._bajar(self, k)

    def erguido(self, K, **o):
        d = dict(alza=66 * K, z=1.5 * K, y=-1.4 * K, rh=dict(z=-1.6 * K, x=1.2 * K), lh=dict(z=-1.6 * K, x=1.2 * K), rf=dict(ang=(-52 * K, 30 * K, 24 * K), ab=6 * K), lf=dict(ang=(-52 * K, 30 * K, 24 * K), ab=6 * K))
        d.update(o)
        return d

    def A1(self):       # muy despacio, levanta la cara y mira arriba con una sonrisa
        def f(t):
            K = tramo(t, 0, 34, 106, 140); g = onda(t, 110)
            return self.P(alza=6 * K, y=.4 * K, h=(-36 * K, 16 * g * K, 8 * g * K), hd=(-.6 * K, 0), rol=2 * g * K)
        return Anim(f, 140)

    def A2(self):       # estira un brazo hacia una rama que no llega
        def f(t):
            K = tramo(t, 0, 24, 132, 160); a = curva(t, (18, 0), (62, 1), (96, 1), (134, 0)); g = onda(t, 26) * a
            return self.P(**self.erguido(K, h=((6 - 26 * a) * K, -10 * a, 6 * a), rol=-7 * a, rf=dict(ang=((-52 - 96 * a) * K, (30 - 26 * a) * K, (24 + 14 * g + 10 * a) * K), ab=(6 - 4 * a) * K)))
        return Anim(f, 160)

    def A3(self):       # sentado, se rasca el pecho a camara lenta
        def f(t):
            K = tramo(t, 0, 20, 108, 130); r = onda(t, 22)
            return self.P(**self.erguido(K, h=((10 + 3 * r) * K, 8 * K, 8 * K), rol=3 * K, rf=dict(ang=((-40 + 14 * r) * K, (92 - 16 * r) * K, 30 * K), ab=26 * K), lf=dict(ang=(-34 * K, 26 * K, 20 * K), ab=2 * K)))
        return Anim(f, 130)

    def A4(self):
        return _a(self.G4(), 120, 60)

    def A5(self):
        return _a(self.G1(), 120, 88)

    def A6(self):       # sacude la cabeza, como si se acabara de despertar
        def f(t):
            w = tramo(t, 8, 18, 46, 62)
            return self.P(y=.3 * w, h=(8 * tramo(t, 0, 10, 52, 70), 12 * w * onda(t, 12), 20 * w * onda(t, 12, .1)), rol=2 * w * onda(t, 12, .2))
        return Anim(f, 70)

    def V1(self):       # colgado boca abajo de las ramas, meciendose
        def f(t):
            u = onda(t, 160); g = curva(t, (0, 0), (40, 1), (96, 1), (130, 0), (160, 0)); alt = lambda s: dict(ang=(s * 7 + 2 * u, -s * 9, s * 2), ab=3)
            m = self.P(h=(-20 - 6 * onda(t, 80), 34 * g, 10 * u), hd=(.8, 0), rf=alt(-1), lf=alt(-1), rh=alt(1), lh=alt(1))
            m = self.b.rodar(m, 180)
            d = 20.6 - (15.5 + m['body'][1])
            for k in m:
                if '/' not in k:
                    m[k][1] += d + .15 * onda(t, 80)
            return self.b.rodar(m, 3 * u)
        return Anim(f, 160, 0)

    def ATAQUE(self):   # manotazo torpe con los garfios
        def f(t):
            c = curva(t, (0, 0), (3, 1), (6, 0)); g = curva(t, (3, 0), (6, 1), (9, .8), (14, 0))
            return self.P(alza=12 * max(c, g), y=.5 * c, z=-1.6 * g, rol=8 * c - 10 * g, h=(-6 * c + 6 * g, -10 * g, 0), rf=dict(ang=(-70 * c - 62 * g, 40 * c + 6 * g, 30 * c - 10 * g), ab=-10 * c + 14 * g))
        return Anim(f, 14)


class OsoHormiguero(Base):
    boca = False
    morro = 23.7
    cola_suelo = (12, 0)

    def _bajar(self, k):
        return dict(alza=-7 * k, y=1.4 * k, h=(26 * k, 0, 0), hd=(3.6 * k, -.8 * k), rf=dict(z=-1.6 * k), lf=dict(z=1.0 * k), cola=(4 * k, 0))

    def erguido(self, K, **o):
        d = dict(alza=58 * K, z=4.0 * K, y=-3.2 * K, rh=dict(z=-1.0 * K, x=.8 * K), lh=dict(z=-1.0 * K, x=.8 * K), rf=dict(ang=(-50 * K, 44 * K, 20 * K), ab=0), lf=dict(ang=(-50 * K, 44 * K, 20 * K), ab=0), cola=(40 * K, 0), cola2=(10 * K, 0))
        d.update(o)
        return d

    def A1(self):
        return _cava(self, 120, 12.0)

    def A2(self):       # dormido, tapado con su propia cola como con una manta
        def f(t):
            w = suave(t, 26, 50); p = max(0, t - 46); r = onda(p, 80)
            return self.echado(min(t, 99), y=.2 * r * w, gui=12 * w, h=((8 + r) * w, 58 * w, -8 * w), hd=(3.4 * w, 1.2 * w), cola=(4 * w, -80 * w), cola2=(0, -62 * w))
        return Anim(f, 206, 46)

    def A3(self):
        return self.vigila()

    def A4(self):
        return _a(self.G5(), 90, 80)

    def A5(self):
        return _a(self.G6(), 90, 82)

    def A6(self):       # estira hacia atras una pata y luego la otra
        def f(t):
            a = tramo(t, 2, 14, 28, 38); c = tramo(t, 40, 52, 66, 78)
            return self.P(alza=-3 * (a + c), z=-1.4 * (a + c), h=(-14 * (a + c), 0, 0), rh=dict(z=3.6 * a, y=1.6 * a, pie=30 * a), lh=dict(z=3.6 * c, y=1.6 * c, pie=30 * c), cola=(12 * (a + c), 0))
        return Anim(f, 80)

    def E0(self):       # mete la lengua en el hormiguero, dentro y fuera
        def f(t):
            k = tramo(t, 0, 10, 50, 60); w = tramo(t, 8, 12, 46, 52); l = .5 + .5 * onda(t, 8)
            return self.P(**self.baja(k * .93, h=(2 * onda(t, 8) * w, 5 * onda(t, 24) * w, 0), cola=(0, 8 * onda(t, 30) * w), mas={'tongue': (0, 0, 3.4 * (1 - l * w), 6 * onda(t, 8, .2), 0, 0)}))
        return Anim(f, 60)

    def V1(self):       # de pie, brazos abiertos: "ni un paso mas"
        def f(t):
            u, v = onda(t, 40), onda(t, 20)
            b = lambda s: dict(ang=(-62 + 6 * v * s, 16 - 6 * v * s, 10), ab=-46 + 7 * u)
            return self.P(**self.erguido(1, x=.6 * u, rol=2.4 * u, h=(-2 + 3 * v, 6 * u, 0), rf=b(1), lf=b(-1), cola2=(10, 10 * u)))
        return Anim(f, 40, 0)

    def ATAQUE(self):   # abrazo de zarpas
        def f(t):
            c = curva(t, (0, 0), (3, 1), (6, 0)); g = curva(t, (3, 0), (6, 1), (9, .9), (14, 0)); K = max(c, g)
            b = dict(ang=(-70 * K, 10 * c + 34 * g, 10 * K), ab=-52 * c + 20 * g)
            return self.P(**self.erguido(K * .8, z=3 * K - 4 * g, h=(-8 * c + 12 * g, 0, 0), rf=b, lf=b))
        return Anim(f, 14)


class Pangolin(PandaRojo):
    morro = 23.6
    cola_suelo = (12, 0)
    SENTADO = None
    E0 = None
    E1 = None

    def _bajar(self, k):
        return Tejon._bajar(self, k)

    def erguido(self, K, **o):
        d = dict(alza=46 * K, z=1.6 * K, y=-1.6 * K, rh=dict(z=-.4 * K, x=.4 * K), lh=dict(z=-.4 * K, x=.4 * K), rf=dict(ang=(-36 * K, 58 * K, 40 * K), ab=8 * K), lf=dict(ang=(-36 * K, 58 * K, 40 * K), ab=8 * K), cola=(44 * K, 0), h=(8 * K, 0, 0))
        d.update(o)
        return d

    def A1(self):
        return _rastrea(self, 22)

    def A2(self):
        return _cava(self, 110, 7.0)

    def A3(self):       # de pie, con las manitas juntas como si pidiera perdon
        def f(t):
            K = tramo(t, 0, 16, 112, 130); r = onda(t, 14)
            return self.P(**self.erguido(K, h=((6 + 3 * onda(t, 28)) * K, 18 * onda(t, 80) * K, 0), rf=dict(ang=((-36 + 6 * r) * K, (58 - 8 * r) * K, 40 * K), ab=12 * K), lf=dict(ang=((-36 - 6 * r) * K, (58 + 8 * r) * K, 40 * K), ab=12 * K), cola2=(0, 8 * onda(t, 60) * K)))
        return Anim(f, 130)

    def A4(self):
        return _a(self.G3(), 60, 46)

    def A5(self):
        return _a(self.G5(), 90, 80)

    def A6(self):
        return self.vigila()

    def V1(self):       # hecho una bola: cabeza al pecho y la cola por encima
        def f(t):
            r = onda(t, 80); pl = dict(ang=(-30, 96, 40), ab=6); pt = dict(ang=(24, -80 + 150, 40), ab=6)
            m = self.P(h=(104 + r, 0, 0), hd=(1.2, 1.6), rf=pl, lf=pl, rh=dict(ang=(-64, 96, 30), ab=6), lh=dict(ang=(-64, 96, 30), ab=6))
            m[self.b.ruta['tail']] = np.array([0, .6, -.8, (-88 - r) * RAD, 0, 0]); m[self.b.ruta['tail_mid']] = np.array([0, 0, 0, -58 * RAD, 0, 0]); m[self.b.ruta['tail_tip']] = np.array([0, 0, 0, -52 * RAD, 0, 0])
            m = self.b.rodar(m, 90)
            d = 24 - self.b.bajo(m, 'body')
            for k in m:
                if '/' not in k:
                    m[k][1] += d
            return m
        return Anim(f, 80, 0)


class Puercoespin(PandaRojo):
    morro = 23.4
    SENTADO = None
    E0 = None
    E1 = None
    PUAS = ('quills', 'rear_quills')

    def _bajar(self, k):
        return Tejon._bajar(self, k)

    def puas(self, k, v=0.0, abre=16):
        d = {n: (14 * k + 3 * v * (1 if i % 2 else -1), 0, 3 * v) for i, n in enumerate(self.PUAS)}
        d['right_quills'] = (6 * k + 2 * v, -abre * k + 2 * v, 0); d['left_quills'] = (6 * k - 2 * v, abre * k + 2 * v, 0)
        return d

    def REPOSO(self):
        g = Base.REPOSO(self)
        def f(t):
            m = g.f(t)
            for n in self.PUAS:
                m[self.b.ruta[n]] = np.array([0, 0, 0, 2.5 * onda(t, 80, .1) * RAD, 0, 0])
            return m
        return Anim(f, 160, 0)

    def A1(self):
        return _rastrea(self, 22)

    def A2(self):
        return Wombat.roe(self, 110)

    def A3(self):       # hace sonar las puas
        def f(t):
            w = tramo(t, 0, 8, 58, 70); s = tramo(t, 6, 10, 54, 62); v = onda(t, 5) * s
            m = self.P(y=-.4 * w, rol=2.2 * v, h=(10 * w, 0, 2 * v), cola=(20 * w, 16 * onda(t, 5) * s), mas=self.puas(.8 * w, 2 * v))
            return m
        return Anim(f, 70)

    def A4(self):
        return _a(self.G5(), 90, 80)

    def A5(self):
        return self.vigila()

    def A6(self):
        return Wombat.A6(self)

    def V1(self):       # erizado: el doble de grande y vibrando de rabia
        def f(t):
            u, v = onda(t, 40), onda(t, 4)
            return self.P(y=-.5, rol=1.2 * v, x=.2 * u, h=(14 + 2 * u, 0, 1.5 * v), hd=(.4, .4), rf=dict(x=.4), lf=dict(x=.4), rh=dict(x=.4), lh=dict(x=.4), cola=(26, 14 * v), mas=dict(self.puas(1.6, 1.2 * v, 18), **({'crest': (16 + 2 * v, 0, 0)} if 'crest' in self.b.ruta else {})))
        return Anim(f, 40, 0)

    def ATAQUE(self):   # se da la vuelta de golpe y embiste de espaldas con las puas
        def f(t):
            c = curva(t, (0, 0), (3, 1), (6, 0)); g = curva(t, (2, 0), (6, 1), (9, .85), (14, 0))
            return self.P(z=.8 * c - 2.4 * g, y=.6 * c, alza=-6 * g, gui=16 * g, h=(-6 * c + 18 * g, -10 * g, 0), mas=self.puas(1.5 * max(c, g)), rf=dict(z=-1.6 * g))
        return Anim(f, 14)


class Equidna(Puercoespin):
    PUAS = ('quills0', 'quills1', 'quills2', 'quills3')
    morro = 23.7

    def puas(self, k, v=0.0, abre=14):
        d = Puercoespin.puas(self, k, v, abre); d['right_quills2'] = d['right_quills']; d['left_quills2'] = d['left_quills']
        return d

    def A2(self):       # mete el pico en la tierra y escarba
        def f(t):
            k = tramo(t, 0, 10, 98, 110); w = tramo(t, 8, 14, 92, 100); g = curva(t % 10.0, (0, 0), (6, 1), (10, 0)) * w
            m = lambda s: dict(z=(-1.4 + 1.8 * g) if s else -.4, y=.8 * (1 - g) * w if s else 0)
            i = int(t // 10) % 2
            return self.P(**{**self.baja(k * (.9 + .1 * g), h=(5 * g, 10 * onda(t, 40) * w, 0)), 'rf': m(i), 'lf': m(1 - i)})
        return Anim(f, 110)

    def A3(self):
        return _a(self.G5(), 90, 80)

    def A4(self):
        return self.vigila()

    def A5(self):
        return Wombat.A6(self)
    A6 = None

    def E1(self):       # la lengua, a latigazos
        def f(t):
            k = tramo(t, 0, 9, 41, 50); w = tramo(t, 7, 10, 38, 42); l = .5 + .5 * onda(t, 7)
            return self.P(**self.baja(k * .9, h=(2 * onda(t, 7) * w, 5 * onda(t, 20) * w, 0), mas={'tongue': (0, 0, 2.6 * (1 - l * w), 5 * onda(t, 7, .2), 0, 0)}))
        return Anim(f, 50)

    def V1(self):       # se hunde en la tierra hasta que solo quedan puas
        def f(t):
            u, v = onda(t, 60), onda(t, 6)
            m = self.P(y=3.4 + .15 * u, rol=.8 * v, mas=self.puas(1.0, .5 * v, 10), **{p: dict(ang=(0, 0, 0), y=-1.0) for p in ('rf', 'lf', 'rh', 'lh')})
            m['head'] = np.array([0, 4.0 + .15 * u, 3.0, 30 * RAD, 0, 0])
            return m
        return Anim(f, 60, 0)


class Ornitorrinco(PandaRojo):
    morro = 23.7
    boca = True
    V1 = None
    SENTADO = None
    E0 = None
    E1 = None

    def _bajar(self, k):
        return dict(alza=-5 * k, y=.4 * k, h=(20 * k, 0, 0), hd=(1.6 * k, -.4 * k), rf=dict(z=-.6 * k))

    def NADAR(self):    # rema con las manos palmeadas y timonea con la cola
        def f(t):
            u = 2 * math.pi * t / 20.0
            m = lambda a: dict(ang=(-10 + 48 * math.cos(a), 10 + 12 * math.sin(a), 20 - 40 * math.sin(a)), ab=-34 - 12 * math.sin(a))
            return self.P(y=.35 * math.sin(2 * u), alza=3 + 3 * math.sin(u), rol=6 * math.sin(u), h=(-4 - 3 * math.sin(u + .6), 7 * math.sin(u), 0), rf=m(u), lf=m(u + math.pi), rh=dict(ang=(64 + 8 * math.sin(u), 10, 40)), lh=dict(ang=(64 - 8 * math.sin(u), 10, 40)), cola=(4 + 14 * math.sin(u - 1), 6 * math.sin(u)), cola2=(14 * math.sin(u - 2), 0))
        return Anim(f, 20, 0)

    def A1(self):       # barre el fondo con el pico, de lado a lado
        def f(t):
            k = tramo(t, 0, 10, 98, 110); w = tramo(t, 6, 14, 92, 102)
            return self.P(**self.baja(k * .97, h=(2 * onda(t, 6) * w, 26 * onda(t, 24) * w, 5 * onda(t, 24, .1) * w), gui=5 * onda(t, 24, -.1) * w, jaw=(6 + 6 * onda(t, 6)) * w, cola=(0, 10 * onda(t, 24, -.2) * w)))
        return Anim(f, 110)

    def A2(self):       # se peina el costado con una pata de atras
        return _a(self.G5(), 100, 80)

    def A3(self):       # golpea el suelo con la cola
        def f(t):
            w = tramo(t, 0, 8, 70, 80); g = curva((t - 6) % 16.0, (0, 0), (9, 1), (12, 0), (16, 0)) * tramo(t, 6, 8, 70, 72)
            return self.P(alza=-2 * g, h=(-6 * w, 12 * onda(t, 40) * w, 0), y=.2 * g, cola=(46 * g, 0), cola2=(16 * g, 0))
        return Anim(f, 80)

    def A4(self):
        return _a(self.G6(), 110)

    def A5(self):
        return _rastrea(self, 20)

    def A6(self):
        return _a(self.G3(), 70, 46)


class CerdoHormiguero(Rinoceronte):
    boca = False
    morro = 23.6
    cola_suelo = (30, 0)
    REPOSO = Base.REPOSO
    ATAQUE = Base.topetazo
    E0 = None
    E1 = None
    V1 = None
    V2 = None

    def _bajar(self, k):
        return dict(alza=-10 * k, y=2.2 * k, h=(30 * k, 0, 0), hd=(4.6 * k, -1.6 * k), rf=dict(z=-1.8 * k), lf=dict(z=1.0 * k), cola=(6 * k, 0))

    def A1(self):
        return _rastrea(self, 22)

    def A2(self):
        return _cava(self, 100, 8.0)

    def A3(self):
        return _a(self.G3(), 70, 46)

    def A4(self):
        return _a(self.G6(), 110)

    def A5(self):       # se planta y gira las orejas como dos antenas
        def f(t):
            w = tramo(t, 0, 12, 96, 110); g = 20 * curva(t, (0, 0), (18, 1), (44, .9), (60, -1), (90, -.9), (110, 0))
            m = self.P(alza=4 * w, h=(-10 * w, g, 0))
            for n, s, a in (('right_ear', -1, onda(t, 36)), ('left_ear', 1, onda(t, 36, .4))):
                m[self.b.ruta[n]] = np.array([0, 0, 0, (-6 + 14 * a) * w * RAD, 26 * a * w * RAD, s * 6 * w * RAD])
            return m
        return Anim(f, 110)

    def A6(self):       # se echa a descansar
        return Wombat.A6(self)

    def SENTADO(self):
        return Base.SENTADO(self) if hasattr(Base, 'SENTADO') else PandaRojo.SENTADO(self)


class RataMonte(PandaRojo):
    morro = 23.7
    cola_suelo = (0, 0)
    SENTADO = None
    E0 = None
    E1 = None

    def _bajar(self, k):
        return Tejon._bajar(self, k)

    def erguido(self, K, **o):
        d = dict(alza=62 * K, z=1.6 * K, y=-1.7 * K, rh=dict(z=-.4 * K, x=.3 * K), lh=dict(z=-.4 * K, x=.3 * K), rf=dict(ang=(-52 * K, 54 * K, 20 * K), ab=6 * K), lf=dict(ang=(-52 * K, 54 * K, 20 * K), ab=6 * K), cola=(58 * K, 0))
        d.update(o)
        return d

    def A1(self):
        return _rastrea(self, 14)

    def A2(self):
        return _a(self.G5(), 90, 80)

    def A3(self):
        return _a(self.G3(), 70, 46)

    def A4(self):
        return _a(self.G6(), 110)

    def A5(self):
        return PandaRojo.A1(self)

    def A6(self):
        return ovillo(self, 150)


class RataTopoDesnuda(RataMonte):
    cola_suelo = (6, 0)

    def A1(self):
        return Wombat.roe(self, 100, 6.0)

    def A2(self):
        return _cava(self, 110, 6.0)

    def A3(self):
        g = PandaRojo.A2(self)
        return g

    def A4(self):
        return _a(self.G6(), 110)

    def A5(self):
        return _rastrea(self, 14)

    def A6(self):       # se apretuja panza abajo contra las demas, meneandose
        def f(t):
            w = suave(t, 20, 34); p = max(0, t - 40)
            return self.echado(t, x=.35 * onda(p, 20) * w, gui=4 * onda(p, 40) * w, rol=4 * onda(p, 20, .2) * w, h=(6 * w, 16 * onda(p, 80) * w, 4 * w), cola=(0, 14 * onda(p, 40) * w))
        return Anim(f, 200, 40)


class TopoNariz(RataMonte):
    morro = 23.6
    cola_suelo = (6, 0)

    def _bajar(self, k):
        return dict(alza=-5 * k, y=.4 * k, h=(20 * k, 0, 0), hd=(1.4 * k, -.4 * k), rf=dict(z=-.6 * k))

    def A1(self):
        return _cava(self, 110, 6.0)

    def A2(self):       # levanta la estrella y huele el aire
        def f(t):
            w = tramo(t, 0, 12, 86, 100)
            return self.P(alza=10 * w, y=-.2 * w, h=((-20 + 3 * onda(t, 6)) * w, 20 * onda(t, 50) * w, 6 * onda(t, 50, .2) * w), rf=dict(ang=(-26 * w, 40 * w, 20 * w)) if w > .01 else {})
        return Anim(f, 100)

    def A3(self):       # palpa el suelo con la estrella a golpecitos
        def f(t):
            k = tramo(t, 0, 10, 88, 100); w = tramo(t, 6, 12, 82, 92); g = curva(t % 5.0, (0, 0), (2, 1), (5, 0)) * w
            return self.P(**self.baja(k * (.7 + .27 * g), h=(0, 18 * onda(t, 40) * w, 4 * onda(t, 20) * w)))
        return Anim(f, 100)

    def A4(self):       # se frota las manazas
        def f(t):
            S = tramo(t, 0, 12, 98, 110); r = onda(t, 9)
            s = self.sentado(alza=34, h=(14 + 2 * r, 0, 3 * r), rf=dict(ang=(-62 + 8 * r, 50, 10), ab=12), lf=dict(ang=(-62 - 8 * r, 50, 10), ab=12))
            return mezclar(self.P(), s, S)
        return Anim(f, 110)

    def A5(self):
        return _a(self.G6(), 110)

    def A6(self):       # inmovil, escucha pasos
        return self.vigila()


# ---- grupo 8
class Reptil(Base):
    """Lagartos: cuerpo pegado al suelo, cola que ondula por tramos y patas abiertas."""
    boca = True
    morro = 23.7
    calma = .8
    cola_suelo = (4, 0)
    empina = 1.0          # cuanto levanta el pecho (los muy bajos, poco)

    def __init__(self, raiz):
        Base.__init__(self, raiz)
        self.q = max(.45, self.q)

    def ola(self, t, am, per, x=0.0, **o):
        """La onda recorre la cola de la base a la punta. x: cuanto la levanta."""
        d = dict(cola=(x, am * onda(t, per)), cola2=(x * .4, am * 1.3 * onda(t, per, -.18)))
        if 'tail_mid' in self.b.ruta and 'tail_tip' in self.b.ruta:
            d['mas'] = {'tail_tip': (0, am * (1.4 * onda(t, per, -.36) - 1.3 * onda(t, per, -.18)), 0)}
        d.update(o)
        return d

    def cuello(self, x, y=0.0, z=0.0):
        return dict(n=(x * .6, y * .5, 0), h=(x * .4, y * .5, z)) if self.b.cuello else dict(h=(x, y, z))

    def _bajar(self, k):
        d = dict(alza=-4 * k, y=.5 * self.q * k, rf=dict(z=-.6 * k))
        if self.b.cuello:
            d.update(n=(26 * k, 0, 0), h=(-4 * k, 0, 0), hd=(1.2 * self.q * k, 0))
        else:
            d.update(h=(18 * k, 0, 0), hd=(2.2 * self.q * k, -.4 * k))
        return d

    def pecho(self, K, **o):
        """Apoyado en las manos estiradas, con la cabeza alta."""
        d = dict(alza=13 * self.empina * K, y=-.6 * self.q * K, cola=(-10 * self.empina * K, 0)); d.update(self.cuello(-14 * K)); d.update(o)
        return d

    def tripode(self, K, **o):
        """De pie sobre las patas de atras y la cola."""
        q = self.q
        d = dict(alza=56 * K, z=2.2 * q * K, y=-3.4 * q * K, rh=dict(z=-1.0 * q * K), lh=dict(z=-1.0 * q * K), rf=dict(ang=(-26 * K, 30 * K, 30 * K)), lf=dict(ang=(-26 * K, 30 * K, 30 * K)), cola=(52 * K, 0), cola2=(2 * K, 0))
        d.update(self.cuello(20 * K)); d.update(o)
        return d

    def REPOSO(self):   # respira por los costados, mira de golpe y la punta de la cola juega
        def f(t):
            g = 16 * curva(t, (0, 0), (30, 0), (34, 1), (70, 1), (74, -.6), (118, -.6), (122, 0), (160, 0)) * self.calma
            d = self.ola(t, 6, 80); d.update(self.cuello(-2 + 1.5 * onda(t, 53.333), g, 0))
            return self.P(y=.14 * self.q * onda(t, 32), alza=.8 * onda(t, 32), **d)
        return Anim(f, 160, 0)

    def NADAR(self):    # patas pegadas al cuerpo y toda la fuerza en la cola
        def f(t):
            s = lambda a: onda(t, 20, a)
            d = self.ola(t, 24, 20); d.update(self.cuello(-4, 9 * s(.32)))
            return self.P(gui=7 * s(.15), rol=3 * s(.1), alza=2, rf=dict(ang=(58 + 5 * s(0), 16, 30), ab=8), lf=dict(ang=(58 - 5 * s(0), 16, 30), ab=8), rh=dict(ang=(64 + 5 * s(.3), 12, 30), ab=8), lh=dict(ang=(64 - 5 * s(.3), 12, 30), ab=8), **d)
        return Anim(f, 20, 0)

    def ATAQUE(self):   # latigazo de cuello con la boca abierta
        def f(t):
            c = curva(t, (0, 0), (3, 1), (5, 0)); g = curva(t, (2, 0), (5, 1), (9, .8), (14, 0)); s = tramo(t, 5, 6, 9, 13) * onda(t, 5); q = self.q
            return self.P(z=(1.0 * c - 2.6 * g) * q, y=.4 * q * c, alza=-3 * c + 5 * g, hd=(0, -1.4 * q * g), jaw=curva(t, (0, 0), (3, 46), (5, 42), (6.5, 3), (14, 0)), cola=(8 * g, 16 * s), cola2=(0, -14 * s), rf=dict(z=-1.2 * q * g), **self.cuello(-10 * c + 8 * g, 16 * s, 8 * s))
        return Anim(f, 14)

    # ---- acciones sueltas que se reparten entre ellos
    def cola_viva(self, dur=100):
        def f(t):
            w = tramo(t, 0, 10, dur - 14, dur); d = self.ola(t, 26 * w, 25, 12 * w); d.update(self.cuello(-4 * w, 10 * w * onda(t, 50)))
            return self.P(rol=1.5 * w * onda(t, 25), gui=3 * w * onda(t, 25, .1), **d)
        return Anim(f, dur)

    def cabecea(self, dur=100, periodo=14.0):
        """Flexiones y cabezadas: el saludo de los lagartos."""
        def f(t):
            w = tramo(t, 0, 10, dur - 12, dur); s = .5 - .5 * math.cos(2 * math.pi * (t - 10) / periodo) if 10 < t < dur - 12 else 0
            return self.P(**self.pecho(w * (.35 + .65 * s), h=((-6 - 12 * s) * w, 0, 0), cola2=(0, 6 * onda(t, 50) * w)))
        return Anim(f, dur)

    def otea(self, dur=110):
        def f(t):
            w = tramo(t, 0, 10, dur - 12, dur); g = 34 * curva(t, (8, 0), (14, 1), (40, 1), (46, -.9), (78, -.9), (84, .3), (dur - 10, 0))
            d = self.pecho(w); d.update(self.cuello(-14 * w, g, g * .12)); d['cola2'] = (0, 10 * onda(t, 55) * w)
            return self.P(**d)
        return Anim(f, dur)

    def olisca(self, dur):
        """Cabeza baja de lado a lado, probando el aire con la lengua."""
        def f(t):
            k = tramo(t, 0, 12, dur - 14, dur); w = tramo(t, 8, 16, dur - 20, dur - 10)
            d = self.baja(k * .9); e = self.cuello(2 * onda(t, 12) * w, 34 * onda(t, 50) * w)
            for a, v in e.items():
                d[a] = tuple(p + r for p, r in zip(d.get(a, (0, 0, 0)), v))
            d['cola'] = (0, -8 * onda(t, 50) * w); d['jaw'] = 3 * w
            return self.P(**d)
        return Anim(f, dur)

    def tumba(self, dur, sol=False):
        """Se aplasta contra el suelo; al sol levanta la barbilla."""
        def f(t):
            w = suave(t, 6, 34); p = max(0, t - 40); r = onda(p, 40); q = self.q
            m = self.echado(min(t * 1.2, 99), respira=False, holgura=.35, y=.16 * q * r * w, cola=(2 * w, 16 * w), cola2=(0, 14 * w + 2 * onda(p, 160)), rf=dict(z=-1.0 * q * w, x=.9 * q * w), lf=dict(z=-.4 * q * w, x=.9 * q * w), rh=dict(z=1.4 * q * w, x=.8 * q * w), lh=dict(z=1.0 * q * w, x=.8 * q * w), **self.cuello(((-16 if sol else 6) + r) * w, 14 * w * onda(p, 160), 0))
            return m
        return Anim(f, 200, 40)

    def limpia(self, dur=100):
        """Se frota un ojo con la mano."""
        def f(t):
            K = tramo(t, 0, 12, dur - 14, dur); r = onda(t, 11) * tramo(t, 12, 18, dur - 22, dur - 14)
            d = dict(alza=9 * self.empina * K, rol=-7 * K, rf=dict(ang=((-104 + 12 * r) * K, (66 - 12 * r) * K, 30 * K), ab=(-20 + 6 * r) * K), cola=(-6 * self.empina * K, 10 * K)); d.update(self.cuello((10 + 4 * r) * K, 16 * K, (-16 + 5 * r) * K))
            return self.P(**d)
        return Anim(f, dur)

    def bosteza(self, dur=70):
        def f(t):
            s = t * 70.0 / dur; k = curva(s, (0, 0), (10, .2), (26, 1), (46, 1), (56, .1), (70, 0)); d = self.pecho(k); d.update(self.cuello(-26 * k, 4 * k, 5 * k)); d['jaw'] = 58 * k * k
            return self.P(**d)
        return Anim(f, dur)

    def estira(self, dur=110):
        """Alarga una mano y la pata contraria hasta temblar, y luego cambia."""
        def f(t):
            s = t * 110.0 / dur; a, b = tramo(s, 4, 20, 40, 50), tramo(s, 54, 70, 90, 104); v = .1 * onda(t, 5) * (a + b); q = self.q
            return self.P(alza=-2 * (a + b), y=.8 * q * (a + b), rol=4 * (a - b), rf=dict(z=(-2.2 * a + v) * q, x=.6 * a), lh=dict(z=(2.4 * a + v) * q, x=.6 * a, pie=24 * a), lf=dict(z=(-2.2 * b + v) * q, x=.6 * b), rh=dict(z=(2.4 * b + v) * q, x=.6 * b, pie=24 * b), cola=(10 * (a + b), 10 * (a - b)), jaw=10 * (a + b), **self.cuello(-10 * (a + b), 8 * (b - a)))
        return Anim(f, dur)

    def G6(self):
        return self.estira(84)

    def G7(self):
        return self.cola_viva(72)

    def SENTADO(self):
        def f(t):
            w = suave(t, 0, 16); p = max(0, t - 16); d = self.ola(p, 5 * w, 80); d['cola'] = (2 * w, 24 * w + 5 * onda(p, 80) * w); d['cola2'] = (0, 22 * w); d.update(self.cuello((-14 + 1.5 * onda(p, 40)) * w, 16 * onda(p, 160) * w))
            return self.P(suelo=w * .9, holgura=.3, alza=8 * self.empina * w, **d)
        return Anim(f, 176, 16)
    SENTADO_ = SENTADO


class TortugaGigante(Reptil):
    calma = .5
    SENTADO = None

    def _bajar(self, k):
        return dict(n=(46 * k, 0, 0), h=(-18 * k, 0, 0), hd=(1.2 * k, -.6 * k), alza=-3 * k, y=.5 * k)

    def REPOSO(self):   # el cuello sale y entra despacio
        def f(t):
            s = onda(t, 160); return self.P(y=.12 * onda(t, 80), n=(2 * onda(t, 80, .1), 10 * s, 0), h=(-2 * onda(t, 80), 8 * onda(t, 160, .1), 0), hd=(0, .5 * onda(t, 80, .3)), jaw=5 * max(0, onda(t, 20)) * tramo(t, 90, 96, 126, 132), cola=(0, 14 * onda(t, 40)))
        return Anim(f, 160, 0)

    def NADAR(self):
        return Base.NADAR(self)

    def A1(self):       # estira el cuello todo lo que da
        def f(t):
            K = tramo(t, 0, 34, 88, 120); g = 26 * curva(t, (30, 0), (46, 1), (62, .9), (78, -.9), (100, 0))
            return self.P(alza=5 * K, y=-.4 * K, n=(-34 * K, g * .5, 0), h=(26 * K, g * .5, 0), hd=(-.8 * K, -1.6 * K))
        return Anim(f, 120)

    def A2(self):
        return self.pastar(140)

    def A3(self):       # al sol: se deja caer y estira cuello y patas
        def f(t):
            w = suave(t, 4, 40); p = max(0, t - 46); r = onda(p, 80)
            return self.P(y=(5.4 + .12 * r) * w, n=((20 + r) * w, 6 * w, 0), h=(-14 * w, 10 * w * onda(p, 160), 0), hd=(1.0 * w, -1.2 * w), rf=dict(ang=(-40 * w, 4 * w, 36 * w), y=-2.6 * w, ab=14 * w), lf=dict(ang=(-34 * w, 4 * w, 30 * w), y=-2.6 * w, ab=14 * w), rh=dict(ang=(44 * w, 0, -30 * w), y=-2.9 * w, ab=10 * w), lh=dict(ang=(38 * w, 0, -26 * w), y=-2.9 * w, ab=10 * w))
        return Anim(f, 206, 46)

    def A4(self):
        def f(t):
            k = curva(t, (0, 0), (16, .2), (34, 1), (52, 1), (64, .1), (80, 0))
            return self.P(n=(-20 * k, 0, 0), h=(-10 * k, 5 * k, 5 * k), hd=(0, -.8 * k), jaw=48 * k * k)
        return Anim(f, 80)

    def A5(self):       # se rasca el cuello con una mano pesada
        def f(t):
            K = tramo(t, 0, 16, 74, 90); r = onda(t, 14) * tramo(t, 14, 20, 66, 74)
            return self.P(rol=4 * K, x=.6 * K, n=(20 * K, 26 * K, 0), h=(4 * r, 18 * K, 10 * K), lf=dict(ang=((-52 + 10 * r) * K, (34 - 10 * r) * K, 30 * K), ab=-12 * K))
        return Anim(f, 90)

    def V1(self):       # escondida en el caparazon
        def f(t):
            r = .06 * onda(t, 80); q = lambda: dict(ang=(0, 0, 0), y=-5.4 - r)
            return self.P(y=5.4 + r, n=(14, 0, 0), h=(2, 0, 0), hd=(.4, 8.8), cola=(-20, 70), rf=q(), lf=q(), rh=q(), lh=q())
        return Anim(f, 80, 0)

    def ATAQUE(self):
        def f(t):
            c = curva(t, (0, 0), (3, 1), (6, 0)); g = curva(t, (3, 0), (6, 1), (9, .8), (14, 0))
            return self.P(n=(-14 * c + 12 * g, 0, 0), h=(-6 * c, 0, 0), hd=(0, 2.0 * c - 2.4 * g), z=-.8 * g, jaw=curva(t, (0, 0), (4, 40), (6, 36), (7, 0), (14, 0)))
        return Anim(f, 14)


class Komodo(Reptil):
    SENTADO = None

    def tripode(self, K, **o):
        d = Reptil.tripode(self, K); d.update(alza=42 * K, y=-3.4 * K, z=1.0 * K, cola=(40 * K, 0), cola2=(1 * K, 0)); d.update(o)
        return d

    def A1(self):
        return self.olisca(130)

    def A2(self):
        return self.tumba(200, True)

    def A3(self):       # resopla con la boca abierta (cada 20)
        def f(t):
            K = tramo(t, 0, 6, 58, 70); g = curva(t % 20.0, (0, .3), (6, 1), (12, .6), (20, .3)) * K; v = onda(t, 4) * g
            d = self.pecho(K * .6); d.update(self.cuello(-20 * g + v, 0, 2 * v)); d['jaw'] = 46 * g; d['cola'] = (6 * K, 12 * onda(t, 20) * K)
            return self.P(**d)
        return Anim(f, 70)

    def A4(self):       # de pie, apoyado en la cola
        def f(t):
            K = tramo(t, 0, 18, 80, 100); return self.P(**self.tripode(K, x=.3 * onda(t, 40) * K, **{'h': (10 * K, 26 * onda(t, 60) * K, 0)}))
        return Anim(f, 100)

    def A5(self):       # zarandea una presa imaginaria
        def f(t):
            w = tramo(t, 0, 8, 48, 60); s = onda(t, 9) * w; d = self.cuello(4 * w, 44 * s, 22 * onda(t, 9, .15) * w)
            return self.P(y=.4 * w, gui=6 * s, rol=-5 * s, jaw=12 * w, cola=(6 * w, -18 * s), cola2=(0, -14 * onda(t, 9, -.2) * w), rf=dict(x=.8 * w), lf=dict(x=.8 * w), **d)
        return Anim(f, 60)

    def A6(self):       # barre el suelo con la cola a un lado y a otro
        def f(t):
            w = tramo(t, 0, 10, 78, 90); c = curva((t + 10) % 40.0, (0, -1), (12, -.9), (18, 1), (32, .9), (38, -1), (40, -1)) * w; e = curva((t + 7) % 40.0, (0, -1), (12, -.9), (18, 1), (32, .9), (38, -1), (40, -1)) * w
            return self.P(gui=-9 * c, rol=3 * c, cola=(6 * w, 46 * c), cola2=(0, 34 * e), **self.cuello(-6 * w, 24 * c))
        return Anim(f, 90)


class Cocodrilo(Reptil):
    SENTADO = None
    calma = .5

    def A1(self):       # boca abierta de par en par, para refrescarse
        def f(t):
            K = tramo(t, 0, 24, 164, 180); r = onda(t, 45)
            return self.P(suelo=.8 * K, alza=3 * K, h=((-26 + r) * K, 0, 0), jaw=(52 + 2 * r) * K, cola=(2 * K, 14 * K), cola2=(0, 12 * K))
        return Anim(f, 180)

    def A2(self):       # chasquea las mandibulas
        def f(t):
            w = tramo(t, 0, 3, 44, 50); g = curva(t % 14.0, (0, 0), (4, 1), (6, 0), (14, 0)) * w
            return self.P(z=-.8 * (w - g), h=(-14 * g, 8 * onda(t, 28) * w, 0), jaw=46 * g, cola=(4 * w, 8 * onda(t, 14) * w))
        return Anim(f, 50)

    def A3(self):
        return self.olisca(120)

    def A4(self):
        return Komodo.A6(self)

    def A5(self):       # se alza sobre las cuatro patas y vigila
        return self.otea(100)

    def E0(self):       # el giro de la muerte
        def f(t):
            g = 360 * curva(t, (0, 0), (20, 1)); w = tramo(t, 0, 3, 16, 20); pl = dict(ang=(56 * w, 10 * w, 20 * w))
            m = self.P(y=-1.4 * w, jaw=20 * w, cola=(0, 20 * onda(t, 10) * w), cola2=(0, 24 * onda(t, 10, -.2) * w), rf=pl, lf=pl, rh=pl, lh=pl)
            m[self.b.ruta['tail']][3] = 0
            return self.b.rodar(m, g if t < 20 else 0)
        return Anim(f, 20)

    def V1(self):       # al acecho bajo el agua: solo asoman ojos y lomo
        def f(t):
            u = onda(t, 80); pl = dict(ang=(40, 10, 30), ab=20)
            m = self.P(y=1.6 + .25 * u, alza=3, h=(-3, 6 * onda(t, 160), 0), cola=(-3, 9 * u), cola2=(-2, 12 * onda(t, 80, -.15)), rf=pl, lf=pl, rh=pl, lh=pl)
            m[self.b.ruta['tail']][3] = -3 * RAD
            return m
        return Anim(f, 160, 0)

    def V2(self):       # a por ello: boca abierta
        def f(t):
            u = onda(t, 20); return self.P(h=(-20 + 1.5 * u, 0, 0), alza=2, jaw=40 + 3 * u, cola=(6, 10 * u), cola2=(0, 12 * onda(t, 20, -.2)))
        return Anim(f, 20, 0)


class Camaleon(Reptil):
    ola_x = 0

    def REPOSO(self):   # se mece como una hoja
        def f(t):
            b = onda(t, 40); return self.P(z=.35 * b, alza=1.5 * b, rol=1.0 * onda(t, 80), h=(-2 * b, 8 * onda(t, 160), 0), cola=(3 * onda(t, 80), 0), cola2=(4 * onda(t, 80, -.1), 0))
        return Anim(f, 160, 0)

    def A1(self):       # desenrolla la cola entera y la vuelve a enrollar
        def f(t):
            k = curva(t, (0, 0), (30, 1), (62, 1), (104, 0), (120, 0)); e = curva(t, (62, 0), (100, 1), (112, 1), (120, 0))
            return self.P(alza=-3 * k, h=(0, 24 * k, 0), cola=(20 * k - 6 * e, 0), mas={'tail_mid': (44 * k - 8 * e, 0, 0), 'tail_tip': (54 * k - 10 * e, 0, 0), 'tail_end': (66 * k - 14 * e, 0, 0)})
        return Anim(f, 120)

    def A2(self):       # balanceo de hoja al viento, adelante y atras sin decidirse
        def f(t):
            w = tramo(t, 0, 14, 134, 150); b = onda(t, 18) * (.7 + .3 * onda(t, 90)) * w
            return self.P(z=1.0 * b, alza=5 * b, y=.2 * abs(b), rol=3 * onda(t, 36) * w, h=(-4 * b, 0, 2 * b), cola=(8 * b, 0), rf=dict(ang=(-22 * w + 16 * b, 40 * w, 8 * w)))
        return Anim(f, 150)

    def A3(self):       # avanza el cuerpo a camara lenta, con los ojos clavados
        def f(t):
            k = curva(t, (0, 0), (50, 1), (76, 1), (100, 0)); return self.P(z=-1.5 * k, y=.7 * k, alza=-6 * k, h=(5 * k, 0, 0), hd=(0, -.6 * k), jaw=12 * tramo(t, 50, 58, 70, 78), cola=(-10 * k, 0))
        return Anim(f, 100)

    def A4(self):       # se infla y se planta de lado
        def f(t):
            k = tramo(t, 0, 14, 74, 90); v = onda(t, 6) * k; return self.P(y=-.7 * k, alza=6 * k, rol=7 * k + v, gui=14 * k, h=(-10 * k, -14 * k, 0), jaw=(24 + 4 * v) * k, cola=(16 * k, 0), cola2=(-12 * k, 0))
        return Anim(f, 90)

    def A5(self):       # casi quieto: solo trabajan los ojos
        def f(t):
            w = tramo(t, 0, 14, 116, 130); return self.P(alza=5 * w, h=(-8 * w, 18 * onda(t, 100) * w, 5 * onda(t, 50) * w))
        return Anim(f, 130)

    def E0(self):       # lenguetazo
        def f(t):
            g = curva(t, (0, 0), (3, 1), (8, 1), (12, 0)); return self.P(z=-.5 * g, alza=-2 * g, h=(-4 * g, 0, 0), jaw=26 * g)
        return Anim(f, 12)

    def SENTADO(self):
        def f(t):
            w = suave(t, 0, 16); p = max(0, t - 16); return self.P(y=2.2 * w, alza=6 * w, h=((-4 + 2 * onda(p, 80)) * w, 14 * onda(p, 160) * w, 0), cola=(8 * w, 0), cola2=(-10 * w + 3 * onda(p, 80) * w, 0), rf=dict(z=-.8 * w), lf=dict(z=-.8 * w), rh=dict(z=-.8 * w), lh=dict(z=-.8 * w))
        return Anim(f, 176, 16)


class IguanaMarina(Reptil):
    SENTADO = None

    def A1(self):
        return self.cabecea(110, 12.0)

    def A2(self):
        return self.otea(120)

    def A3(self):
        return self.bosteza(70)

    def A4(self):
        return _a(self.G5(), 90, 80)

    def A5(self):
        return self.cola_viva(100)

    def E1(self):       # tomando el sol, espatarrada
        a = self.tumba(200, True); a.total = 200
        return a

    def E2(self):       # estornuda la sal
        def f(t):
            c = curva(t, (0, 0), (5, 1), (7, 0)); g = curva(t, (5, 0), (7, 1), (14, 0)); return self.P(alza=5 * c - 4 * g, y=.4 * g, h=(-24 * c + 18 * g, 0, 0), hd=(0, .4 * c - .8 * g), jaw=8 * c + 26 * g, cola=(10 * g, 0))
        return Anim(f, 14)


class Lagarto(Reptil):
    SENTADO = None

    def A1(self):
        return self.cola_viva()

    def A2(self):
        return self.cabecea()

    def A3(self):
        return self.otea()

    def A4(self):
        return self.olisca(100)

    def A5(self):
        return self.estira()

    def A6(self):
        return self.tumba(140)


class VaranoRoca(Lagarto):
    def A3(self):       # de pie como un vigia
        def f(t):
            K = tramo(t, 0, 16, 92, 110); g = curva(t, (16, 0), (26, 1), (48, 1), (58, -1), (84, -1), (96, 0)); return self.P(**self.tripode(K, h=(8 * K, 34 * g * K, 0)))
        return Anim(f, 110)


class Chuckwalla(Lagarto):
    def A4(self):       # se hincha como un globo para atascarse en la grieta
        def f(t):
            k = curva(t, (0, 0), (12, .5), (18, .4), (30, .8), (36, .7), (48, 1), (84, 1), (100, 0)); v = onda(t, 5) * k
            return self.P(y=-.8 * k, alza=4 * k, rol=.8 * v, h=(8 * k, 0, 0), hd=(.3 * k, .8 * k), jaw=8 * k, rf=dict(x=.7 * k), lf=dict(x=.7 * k), rh=dict(x=.7 * k), lh=dict(x=.7 * k), cola=(12 * k, 5 * v))
        return Anim(f, 100)

    def A6(self):
        return self.tumba(150, True)


class GecoLeopardo(Lagarto):
    SENTADO = Reptil.SENTADO_

    def A1(self):       # agita la cola gorda cuando va de caza
        def f(t):
            w = tramo(t, 0, 10, 86, 100); return self.P(y=.5 * w, alza=-5 * w, cola=(22 * w, 30 * onda(t, 12) * w), cola2=(6 * w, 36 * onda(t, 12, -.2) * w), h=(4 * w, 0, 0), hd=(0, -.5 * w))
        return Anim(f, 100)

    def A4(self):
        return self.limpia()


class GecoTokay(Lagarto):
    def A1(self):       # to-kay! con la garganta hinchada
        def f(t):
            K = tramo(t, 0, 8, 78, 90); g = curva((t - 6) % 22.0, (0, 0), (3, 1), (8, .5), (11, 1), (18, .1), (22, 0)) * tramo(t, 6, 8, 74, 80)
            d = self.pecho(K); d.update(h=((-14 - 10 * g) * K, 0, 0)); d['jaw'] = 40 * g; d['cola2'] = (0, 10 * onda(t, 22) * K)
            return self.P(**d)
        return Anim(f, 90)

    def A4(self):
        return self.limpia()


# ---- grupo 9
class GecoCueva(Lagarto):
    def A4(self):
        return self.limpia()


class SalamandraChina(GecoCueva):
    empina = .35
    calma = .5

    def A2(self):       # cabeceos lentos bajo el agua, como si masticara
        def f(t):
            w = tramo(t, 0, 12, 86, 100); s = onda(t, 30); return self.P(h=((-7 + 7 * s) * w, 6 * onda(t, 60) * w, 0), jaw=(14 + 12 * onda(t, 30, .25)) * w, cola=(0, 12 * onda(t, 50) * w), cola2=(0, 12 * onda(t, 50, -.15) * w))
        return Anim(f, 100)


class Olm(GecoCueva):
    empina = .4
    SENTADO = Reptil.SENTADO_

    def A2(self):       # busca a ciegas moviendo el hocico
        return self.olisca(100)


class Rana(Reptil):
    SENTADO = None
    calma = .7

    def G6(self):
        return self.estira_patas(84)

    def G7(self):
        return self.croa(72, 20.0)

    def papo(self, g):
        return {'throat': (0, 1.1 * g, -.9 * g, -6 * g, 0, 0)}

    def REPOSO(self):   # la garganta late todo el rato
        def f(t):
            g = 12 * curva(t, (0, 0), (60, 0), (64, 1), (100, 1), (104, -.7), (140, -.7), (145, 0), (160, 0))
            return self.P(y=.12 * onda(t, 40), alza=1.2 * onda(t, 80), h=(1.5 * onda(t, 80, .2), g, 0), mas=self.papo(.16 + .16 * onda(t, 8)))
        return Anim(f, 160, 0)

    def NADAR(self):    # brazada de rana: encoge y dispara las patas
        def f(t):
            k = curva(t, (0, 0), (9, 1), (14, 1), (20, 0)); pt = lambda: dict(ang=(-20 + 78 * k, 40 - 34 * k, 10 + 82 * k), ab=16 - 10 * k)
            return self.P(alza=4 + 6 * k, y=.5 - .7 * k, z=-.6 * k, h=(-8 - 4 * k, 0, 0), rf=dict(ang=(20 + 46 * k, 10, 20), ab=10), lf=dict(ang=(20 + 46 * k, 10, 20), ab=10), rh=pt(), lh=pt())
        return Anim(f, 20, 0)

    def croa(self, dur, periodo, largo=.5):
        def f(t):
            K = tramo(t, 0, 10, dur - 12, dur); g = curva((t % periodo) / periodo, (0, .1), (.2, 1), (largo, .95), (largo + .22, .15), (1, .1)) * tramo(t, 8, 12, dur - 18, dur - 10); v = onda(t, 3) * g
            return self.P(alza=9 * K, y=-.4 * K + .15 * v, h=((-6 - 4 * g) * K, 0, 0), jaw=4 * g, mas=self.papo(1.25 * g + .05 * v))
        return Anim(f, dur)

    def hincha(self, dur=110):  # se hincha y se alza sobre las cuatro patas
        def f(t):
            k = curva(t * 110.0 / dur, (0, 0), (10, .4), (16, .35), (28, .8), (34, .75), (46, 1), (92, 1), (110, 0)); v = onda(t, 6) * k
            return self.P(y=-1.3 * k, alza=-5 * k, rol=3 * onda(t, 36) * k, h=(10 * k + v, 0, 0), hd=(.4 * k, .4 * k), rf=dict(x=.5 * k), lf=dict(x=.5 * k), rh=dict(x=.5 * k), lh=dict(x=.5 * k), mas=self.papo(.9 * k + .06 * v))
        return Anim(f, dur)

    def estira_patas(self, dur=110):  # alarga hacia atras una pata y luego la otra
        def f(t):
            s = t * 110.0 / dur; a, b = tramo(s, 4, 20, 40, 52), tramo(s, 56, 72, 92, 106); v = 2 * onda(t, 5); e = lambda k: dict(ang=((76 + v) * k, 6 * k, 88 * k), y=.4 * k - 9 * k * (1 - k))
            d = {}
            if a > .001: d['rh'] = e(a)
            if b > .001: d['lh'] = e(b)
            return self.P(alza=5 * (a + b), y=.6 * (a + b), rol=5 * (b - a), h=(-6 * (a + b), 10 * (b - a), 0), **d)
        return Anim(f, dur)

    def descansa(self, dur=140):  # se chafa como una tortita
        def f(t):
            w = suave(t, 4, 26); p = max(0, t - 40); r = onda(p, 40)
            return self.P(suelo=w, alza=(-6 + r) * w, h=((6 + r) * w, 8 * onda(p, 160) * w, 0), hd=(.6 * w, 0), rf=dict(z=-.6 * w, x=.7 * w), lf=dict(z=-.4 * w, x=.7 * w), rh=dict(x=.6 * w), lh=dict(x=.6 * w), mas=self.papo(.2 + .15 * onda(p, 10)))
        return Anim(f, 200, 40)

    def ATAQUE(self):
        def f(t):
            c = curva(t, (0, 0), (3, 1), (5, 0)); g = curva(t, (3, 0), (6, 1), (14, 0)); return self.P(z=.8 * c - 2 * g, y=.6 * c - 1.2 * g, alza=-4 * c + 14 * g, h=(-10 * g, 0, 0), jaw=36 * g)
        return Anim(f, 14)


class SapoPartero(Rana):
    def A1(self):       # pitido corto, uno detras de otro
        return self.croa(100, 20.0, .3)

    def A2(self):
        return self.hincha()

    def A3(self):
        return self.otea()

    def A4(self):       # gira a mirarse las patas de atras y las frota
        def f(t):
            K = tramo(t, 0, 14, 96, 110); s = 1 if t < 55 else -1; g = 1 - tramo(t, 46, 53, 57, 64); r = onda(t, 9) * g * K
            d = dict(z=-.5 * r * s, y=.5 * g * K)
            return self.P(alza=6 * K, gui=10 * s * g * K, rol=4 * s * g * K, h=(14 * K, 46 * s * g * K, 6 * s * g * K), **{('rh' if s > 0 else 'lh'): d})
        return Anim(f, 110)

    def A5(self):
        return self.estira_patas()

    def A6(self):
        return self.descansa()

    def SENTADO(self):
        a = self.descansa(); return Anim(lambda t: a.f(t), 200, 40)


class RanaCueva(Rana):
    def A1(self):
        return self.croa(100, 25.0)

    def A2(self):
        return self.otea()

    def A3(self):
        return self.limpia()

    def A4(self):
        return self.estira_patas()

    def A5(self):
        return self.hincha()

    def A6(self):
        return self.descansa()


class Foca(Base):
    """Foca: en tierra es un saco; el cuerpo se arquea y la parte de atras va en la cola."""
    morro = 23.4
    SENTADO = None
    V2 = None
    calma = .7
    fl = (0, 0, 0)

    def _bajar(self, k):
        return dict(alza=-3 * k, h=(22 * k, 0, 0), hd=(2.2 * k, -.6 * k))

    def alto(self, K, **o):
        """Pecho arriba, apoyada en las aletas y con el trasero en el suelo."""
        d = dict(alza=20 * K, y=-.7 * K, cola=(17 * K, 0), cola2=(3 * K, 0), h=(-4 * K, 0, 0), rf=dict(z=-.4 * K), lf=dict(z=-.4 * K)); d.update(o)
        return d

    def REPOSO(self):
        def f(t):
            g = 14 * curva(t, (0, 0), (24, 0), (32, 1), (66, 1), (76, -.8), (124, -.8), (134, 0), (160, 0)); return self.P(y=-.12 * onda(t, 53.333), h=(-2 + 1.6 * onda(t, 53.333, .2), g, g * .2), cola=(2 + 2 * onda(t, 80), 3 * onda(t, 160)), cola2=(3 * onda(t, 80, -.15) + 8 * tramo(t, 90, 96, 100, 108), 5 * onda(t, 160, -.1)))
        return Anim(f, 160, 0)

    def NADAR(self):    # torpedo: aletas pegadas y golpes de cola a los lados
        def f(t):
            s = lambda a: onda(t, 20, a); pl = lambda k: dict(ang=(62 + 6 * k, 6, 10), ab=-12)
            return self.P(gui=5 * s(.15), rol=5 * s(0), h=(-6, 5 * s(.35), 0), hd=(1.2, -.8), rf=pl(s(0)), lf=pl(-s(0)), cola=(0, 22 * s(0)), cola2=(0, 32 * s(-.18)))
        return Anim(f, 20, 0)

    def G5(self):       # se rasca la panza con una aleta
        def f(t):
            w = curva(t, (0, 0), (14, 1), (66, 1), (80, 0)); r = onda(t, 9) * tramo(t, 14, 20, 60, 68)
            return self.P(rol=20 * w, x=.4 * w, y=-.6 * w, h=(4 * w, 14 * w, 10 * w), lf=dict(ang=((-34 + 26 * r) * w, 14 * w, 10 * w), ab=(26 + 8 * r) * w, y=.8 * w), cola=(4 * w, 6 * w), cola2=(8 * w, 0))
        return Anim(f, 80)

    def G6(self):       # postura de platano: cabeza y cola arriba
        def f(t):
            k = curva(t, (0, 0), (20, 1), (58, 1.06), (82, 0)); return self.P(y=.2 * k, h=(-34 * k, 0, 0), hd=(-1.0 * k, .8 * k), jaw=12 * k, cola=(26 * k, 0), cola2=(30 * k, 0), rf=dict(ang=(24 * k, 0, 0), ab=-20 * k, y=.8 * k), lf=dict(ang=(24 * k, 0, 0), ab=-20 * k, y=.8 * k))
        return Anim(f, 82)

    def G7(self):
        def f(t):
            w = tramo(t, 0, 10, 58, 72); return self.P(h=(-4 * w, 5 * onda(t, 36) * w, 0), cola=(10 * w, 8 * onda(t, 18) * w), cola2=((20 + 16 * onda(t, 9)) * w, 12 * onda(t, 18, -.2) * w))
        return Anim(f, 72)

    def G8(self):
        def f(t):
            w = tramo(t, 0, 12, 74, 88); return self.P(**self.alto(.7 * w, h=(-8 * w, 24 * onda(t, 60) * w, 0)))
        return Anim(f, 88)

    def ladra(self, dur, periodo):
        def f(t):
            K = tramo(t, 0, 5, dur - 12, dur); g = curva(t % periodo, (1, 0), (5, 1), (9, .7), (13, 0)) * K; v = onda(t, 4) * g
            return self.P(**self.alto(K * (.6 + .4 * g), h=((-10 - 16 * g + v) * K, 0, 2 * v), hd=(-.4 * g, -.6 * g), jaw=44 * g))
        return Anim(f, dur)

    def A1(self):
        return self.ladra(70, 16.0)

    def A2(self):
        return _a(self.G5(), 100, 80)

    def A3(self):
        def f(t):
            K = tramo(t, 0, 14, 96, 110); return self.P(h=((-10 + 6 * onda(t, 7)) * K, 26 * onda(t, 60) * K, 6 * onda(t, 60, .2) * K), hd=(-.6 * K, -.8 * K), cola2=(8 * K, 0))
        return Anim(f, 110)

    def A4(self):       # rueda panza arriba y se frota el lomo
        def f(t):
            g = curva(t, (4, 0), (24, 150), (34, 196), (46, 164), (58, 200), (70, 162), (80, 180), (104, 0)); pa = suave(g / 180.0, .2, .9)
            pl = lambda k: dict(ang=((-20 + 26 * onda(t, 14, k)) * pa, 10 * pa, 10 * pa), ab=-18 * pa)
            m = self.P(h=(-8 * pa, 10 * onda(t, 22) * pa, 0), jaw=12 * pa, cola=(10 * pa, 10 * onda(t, 20) * pa), cola2=(16 * pa, 14 * onda(t, 20, -.2) * pa), rf=pl(0), lf=pl(.5))
            return self.asienta(self.b.rodar(m, g), pa)
        return Anim(f, 110)

    def asienta(self, m, w=1.0):
        """Tras rodar, apoya el cuerpo en el suelo (todo lo suelto va con el)."""
        d = (24 - self.b.bajo(m, 'body', ('tail',))) * w
        for k in m:
            if '/' not in k:
                m[k] = m[k].copy(); m[k][1] += d
        s = self.b.bajo(m, self.b.suelta, ('right_tusk', 'left_tusk')) - 24
        if s > 0:
            m[self.b.suelta][1] -= s
        return m

    def A5(self):
        return _a(self.G7(), 90, 72)

    def A6(self):
        return _a(self.G6(), 110, 82)

    def E0(self):       # se levanta y aplaude con las aletas
        def f(t):
            K = tramo(t, 0, 7, 32, 40); p = onda(t, 5.5) * tramo(t, 5, 8, 30, 34); b = dict(ang=(-70 * K, -6 * K, -10 * K), ab=(16 + 14 * p) * K)
            return self.P(**self.alto(K, alza=30 * K, y=-2.4 * K, cola=(26 * K, 0), h=((-10 + 5 * p) * K, 0, 0), jaw=(12 + 8 * p) * K, rf=b, lf=b))
        return Anim(f, 40)

    def de_lado(self, r, g=74):
        """Tumbada de lado, con la aleta de arriba relajada."""
        m = self.P(h=(6 + 1.5 * r, 0, 0), cola=(-6, 0), cola2=(-14 + 4 * r, 0), rf=dict(ang=(20, 0, 0), ab=-10, y=.6), lf=dict(ang=(-8 + 5 * r, 0, 10), ab=-34))
        return self.asienta(self.b.rodar(m, g))

    def V1(self):
        return Anim(lambda t: self.de_lado(onda(t, 80)), 80, 0)


class LeonMarino(Foca):
    V1 = None
    E0 = None
    G5 = Base.G5
    G6 = Base.G6
    G7 = Base.G7
    G8 = Base.G8

    def _bajar(self, k):
        return dict(alza=-9 * k, y=1.4 * k, n=(62 * k, 0, 0), h=(-16 * k, 0, 0), hd=(2.4 * k, 0), rf=dict(z=-1.2 * k))

    def REPOSO(self):   # el cuello se mece como un periscopio
        def f(t):
            s = onda(t, 160); return self.P(y=.12 * onda(t, 53.333), rol=.8 * s, n=(3 * onda(t, 80), 8 * s, 4 * onda(t, 160, .2)), h=(-3 * onda(t, 80, .1), 10 * onda(t, 160, .1), -3 * onda(t, 160, .2)), cola=(3 * onda(t, 40), 0))
        return Anim(f, 160, 0)

    def NADAR(self):    # vuela bajo el agua con las aletas de delante
        def f(t):
            u = 2 * math.pi * t / 20.0; al = lambda: dict(ang=(34 + 18 * math.cos(u), 4, 10), ab=-58 - 34 * math.sin(u))
            return self.P(y=.8 * math.sin(u), alza=4 * math.sin(u + 1), n=(34 - 6 * math.sin(u + .6), 0, 0), h=(-22, 0, 0), rf=al(), lf=al(), rh=dict(ang=(72 + 10 * math.sin(u - 1), 6, 20)), lh=dict(ang=(72 + 10 * math.sin(u - 1), 6, 20)), cola=(8 * math.sin(u - 1), 0))
        return Anim(f, 20, 0)

    def A1(self):       # ladrido ronco con el cuello estirado (cada 20)
        def f(t):
            K = tramo(t, 0, 5, 98, 110); g = curva(t % 20.0, (1, 0), (5, 1), (10, .8), (15, 0)) * K; v = onda(t, 4) * g
            return self.P(alza=6 * K, y=-.4 * K, n=((-6 + 12 * g) * K, 8 * onda(t, 40) * K, 0), h=((-20 - 10 * g + v), 0, 2 * v), jaw=42 * g, z=-.6 * g)
        return Anim(f, 110)

    def A2(self):       # posado de circo: pecho fuera y nariz al cielo
        def f(t):
            K = tramo(t, 0, 20, 90, 110); return self.P(alza=20 * K, y=-1.2 * K, z=.6 * K, n=(-10 * K, 8 * onda(t, 50) * K, 0), h=(-38 * K, 0, 6 * onda(t, 50) * K), cola=(18 * K, 0))
        return Anim(f, 110)

    def A3(self):
        return _a(self.G5(), 90, 80)

    def A4(self):
        return _a(self.G3(), 70, 46)

    def A5(self):
        return _a(self.G6(), 110)

    def A6(self):       # se echa y apoya la barbilla
        def f(t):
            w = suave(t, 4, 34); p = max(0, t - 40); r = onda(p, 80); e = lambda: dict(ang=(-30 * w, 4 * w, 26 * w), ab=-26 * w, y=-1.0 * w); h = lambda: dict(ang=(50 * w, 0, 10 * w), y=-1.2 * w)
            return self.P(suelo=w, y=.15 * r * w, alza=-4 * w, n=((58 + r) * w, 10 * w, 0), h=((-34 - r) * w, 12 * w, 0), hd=(1.2 * w, 0), rf=e(), lf=e(), rh=h(), lh=h())
        return Anim(f, 200, 40)

    def ATAQUE(self):
        def f(t):
            c = curva(t, (0, 0), (3, 1), (5, 0)); g = curva(t, (2, 0), (5, 1), (9, .8), (14, 0)); return self.P(z=1.2 * c - 2 * g, alza=6 * c - 6 * g, n=(-16 * c + 44 * g, 0, 0), h=(-6 * c - 26 * g, 10 * onda(t, 5) * g, 0), jaw=curva(t, (0, 0), (3, 48), (5, 44), (6.5, 4), (14, 0)))
        return Anim(f, 14)


class Morsa(Foca):
    V1 = None
    G6 = Base.G6
    G8 = Base.G8
    calma = .5

    def _bajar(self, k):
        return dict(alza=-5 * k, y=.8 * k, h=(20 * k, 0, 0), hd=(3 * k, -1 * k))

    def REPOSO(self):
        def f(t):
            s = onda(t, 160); return self.P(y=-.3 * onda(t, 53.333), rol=1.0 * s, alza=.8 * onda(t, 53.333), h=(2 * onda(t, 53.333, .2), 9 * onda(t, 160, .2), -2 * s))
        return Anim(f, 160, 0)

    def NADAR(self):
        def f(t):
            u = 2 * math.pi * t / 20.0; al = lambda k: dict(ang=(40 + 16 * math.cos(u + k), 4, 10), ab=-40 - 14 * math.sin(u + k)); tr = lambda k: dict(ang=(66 + 20 * math.sin(u + k), 8, 20))
            return self.P(y=.8 * math.sin(u), alza=3 * math.sin(u + 1), rol=3 * math.sin(u), h=(-8 - 3 * math.sin(u + .6), 0, 0), rf=al(0), lf=al(math.pi), rh=tr(0), lh=tr(1.2))
        return Anim(f, 20, 0)

    def A1(self):       # bramido con los colmillos por delante (cada 18)
        def f(t):
            K = tramo(t, 0, 5, 68, 80); g = curva(t % 18.0, (1, 0), (5, 1), (11, .8), (16, 0)) * K; v = onda(t, 4) * g
            return self.P(alza=7 * K, y=-.6 * K, h=((-14 - 14 * g + v) * K, 0, 2 * v), hd=(-.8 * g, -1.0 * g), jaw=40 * g)
        return Anim(f, 80)

    def _aleta(self, dur, muslo, codo, ab, vaiven, per, cab):
        def f(t):
            K = tramo(t, 0, 14, dur - 16, dur); r = onda(t, per) * tramo(t, 12, 18, dur - 22, dur - 14)
            return self.P(rol=-6 * K, x=-.6 * K, alza=6 * K, h=(cab[0] * K + 2 * r, cab[1] * K, cab[2] * K), lf=dict(ang=((muslo + vaiven * r) * K, (codo - vaiven * .6 * r) * K, 20 * K), ab=ab * K))
        return Anim(f, dur)

    def A2(self):       # se rasca el pecho
        return self._aleta(100, -34, 34, 14, 12, 12, (6, -14, 8))

    def A3(self):
        def f(t):
            w = tramo(t, 4, 12, 46, 62); return self.P(y=.3 * w, h=(8 * w, 14 * w * onda(t, 10), 26 * w * onda(t, 10, .1)), rol=3 * w * onda(t, 10, .2))
        return Anim(f, 70)

    def A4(self):       # se limpia el bigote con la aleta
        return self._aleta(100, -78, 46, 20, 14, 14, (14, 20, 12))

    def A5(self):
        return _a(self.G4(), 90, 60)

    def A6(self):       # se abanica
        return self._aleta(100, -20, 6, -46, 20, 10, (-6, 10, 0))

    def E0(self):       # siesta de lado
        a = Anim(lambda t: mezclar(self.P(), self.de_lado(onda(max(0, t - 40), 80), 70), suave(t, 2, 38)), 200, 40); a.total = 600
        return a

    def ATAQUE(self):   # colmillazo de arriba abajo
        def f(t):
            c = curva(t, (0, 0), (4, 1), (6, 0)); g = curva(t, (4, 0), (7, 1), (10, .7), (14, 0)); return self.P(alza=12 * c - 8 * g, y=-1.0 * c + .6 * g, z=-1.6 * g, h=(-34 * c + 32 * g, 0, 0), hd=(1.0 * g, -1.4 * g))
        return Anim(f, 14)


# ---- grupo 10: aves
class Ave(Base):
    """Aves: dos patas, cuello en dos tramos (neck y neck_up) y alas que se despliegan (ala=dict(a=apertura, p=punta, y=adelante, x=giro))."""
    morro = 23.6
    calma = .9
    cola_suelo = (0, 0)
    abajo = dict(alza=-24, n=70, u=50, h=-30)      # postura con el pico en el suelo
    peina = dict(n=(-16, 40, 0), u=(30, 60, 20), h=(52, 40, 20))        # se atusa el costado
    alta = dict(alza=6, n=(-14, 0, 0), u=(8, 0, 0), h=(4, 0, 0))        # estirada y atenta

    def __init__(self, raiz):
        Base.__init__(self, raiz)
        self.q = max(.5, min(1.0, self.q)); self.cu = 'neck_up' in self.b.ruta; self.al = 'right_wing' in self.b.ruta; self.pt = 'right_wing_tip' in self.b.ruta

    def P(self, u=None, ala=None, **k):
        mas = dict(k.pop('mas', None) or {})
        if u is not None:
            if self.cu:
                mas['neck_up'] = tuple(u)
            else:
                k['h'] = tuple(p + r for p, r in zip(k.get('h', (0, 0, 0)), u))
        if not self.b.cuello and 'n' in k:       # sin cuello: lo hace todo la cabeza
            n = k.pop('n'); k['h'] = tuple(p + r for p, r in zip(k.get('h', (0, 0, 0)), n))
        if ala and self.al:
            par = lambda v: v if isinstance(v, tuple) else (v, v)
            (ar, al_), (pr, pl), (yr, yl), (xr, xl) = (par(ala.get(c, 0)) for c in 'apyx')
            mas['right_wing'] = (xr, yr, ar); mas['left_wing'] = (xl, -yl, -al_)
            if self.pt:
                mas['right_wing_tip'] = (0, 0, 178 * pr); mas['left_wing_tip'] = (0, 0, -178 * pl)
        return self.b.pose(mas=mas, **k)

    def _bajar(self, k):
        a = self.abajo
        return dict(alza=a['alza'] * k, y=a.get('y', 0) * k, z=a.get('z', 0) * k, n=(a['n'] * k, 0, 0), u=(a['u'] * k, 0, 0), h=(a['h'] * k, 0, 0), cola=(8 * k, 0))

    def mira(self, k, g, t):
        """Atenta (k) y mirando a un lado (g en grados)."""
        a = self.alta
        return dict(alza=a['alza'] * k, n=(a['n'][0] * k, g * .3, 0), u=(a['u'][0] * k, g * .3, 0), h=(a['h'][0] * k, g * .4, g * .06))

    def REPOSO(self):   # respira, y la cabeza salta de un sitio a otro como hacen los pajaros
        def f(t):
            s = onda(t, 80); g = 24 * self.calma * curva(t, (0, 0), (18, 0), (21, 1), (52, 1), (55, .3), (80, .3), (83, -1), (124, -1), (127, 0), (160, 0)); l = 9 * tramo(t, 56, 58, 76, 78) - 7 * tramo(t, 90, 92, 116, 118)
            return self.P(y=.12 * self.q * s, alza=.8 * s, n=(1.5 * s, g * .3, 0), u=(-1.2 * s, g * .3, 0), h=(-.8 * s, g * .4, l), cola=(1.5 * onda(t, 40), 6 * tramo(t, 130, 132, 134, 136) - 6 * tramo(t, 135, 137, 139, 142)), ala=dict(a=1.5 + 1.5 * s + 9 * tramo(t, 100, 102, 104, 108)))
        return Anim(f, 160, 0)

    def NADAR(self):    # flota como un corcho y rema con las patas
        def f(t):
            u = 2 * math.pi * t / 40.0; r = lambda a: dict(ang=(16 + 34 * math.cos(a), 24 + 20 * math.sin(a), 24 - 30 * math.sin(a)))
            return self.P(y=.25 * math.sin(2 * u), alza=2 + 1.2 * math.sin(2 * u + 1), rol=1.6 * math.sin(u), n=(2 * math.sin(2 * u), 0, 0), h=(-2 * math.sin(2 * u), 0, 0), cola=(4, 9 * math.sin(2 * u)), rh=r(2 * u), lh=r(2 * u + math.pi))
        return Anim(f, 40, 0)

    def ATAQUE(self):   # picotazo
        def f(t):
            c = curva(t, (0, 0), (3, 1), (5, 0)); g = curva(t, (3, 0), (6, 1), (9, .6), (14, 0)); q = self.q
            return self.P(z=(.8 * c - 1.6 * g) * q, alza=5 * c - 14 * g, n=(-26 * c + 48 * g, 0, 0), u=(18 * c + 10 * g, 0, 0), h=(10 * c - 26 * g, 0, 0), jaw=curva(t, (2, 0), (5, 28), (7, 0)), ala=dict(a=16 * max(c, g)), cola=(10 * g, 0))
        return Anim(f, 14)

    # ---- acciones que se reparten
    def picotea(self, dur, periodo=10.0, fase=0.0):
        """Picotea el suelo (el golpe cae en `fase` de cada periodo)."""
        def f(t):
            k = tramo(t, 0, 12, dur - 12, dur); w = tramo(t, 8, 14, dur - 18, dur - 10); g = curva((t - fase) % periodo / periodo, (0, 1), (.2, .3), (.75, .2), (1, 1)) * w; s = 14 * onda(t, dur / 1.5)
            return self.P(**self.baja(k * (.74 * (1 - w) + w * (.84 + .16 * g)), n=(0, s * .5 * w, 0), h=(0, s * .5 * w, 0), jaw=8 * (1 - g) * w, cola=(0, 5 * onda(t, 20) * w)))
        return Anim(f, dur)

    def atusa(self, dur):
        """Se peina las plumas de un costado, repasa y cambia al otro."""
        def f(t):
            a = self.peina; K = tramo(t, 0, 14, dur - 14, dur); m = dur / 2.0; s = curva(t, (0, 1), (m - 7, 1), (m + 7, -1), (dur, -1)); r = onda(t, 7) * tramo(t, 12, 18, dur - 22, dur - 14) * abs(s); v = 1 - abs(s)
            q = lambda e, i: (e[0] * K * (1 - .5 * v) + (6 * r if i else 0), e[1] * s * K, e[2] * s * K)
            ab = 16 * K; return self.P(rol=-3 * s * K, n=q(a['n'], 0), u=q(a['u'], 0), h=q(a['h'], 1), jaw=(7 + 7 * r) * K, ala=dict(a=(ab * max(0, s), ab * max(0, -s)), x=(-6 * K * max(0, s), -6 * K * max(0, -s))), cola=(4 * K, 0))
        return Anim(f, dur)

    def sacude(self, dur, periodo=8.0):
        """Se ahueca y se sacude de la cabeza a la cola."""
        def f(t):
            w = tramo(t, 0, 6, dur - 10, dur); s = tramo(t, 4, 8, dur - 14, dur - 7); o = lambda d: onda(t - d, periodo) * s
            return self.P(y=-.3 * self.q * w, rol=5 * o(1), n=(-4 * w, 6 * o(0), 0), u=(4 * w, 0, 6 * o(0)), h=(4 * w, 0, 18 * o(0)), ala=dict(a=(13 * w + 9 * o(1), 13 * w - 9 * o(1))), cola=(8 * w, 20 * o(2)))
        return Anim(f, dur)

    def otea(self, dur):
        def f(t):
            K = tramo(t, 0, 10, dur - 12, dur); g = 42 * curva(t, (8, 0), (11, 1), (dur * .38, 1), (dur * .38 + 3, -.9), (dur * .7, -.9), (dur * .7 + 3, .4), (dur - 10, 0))
            return self.P(**self.mira(K, g, t))
        return Anim(f, dur)

    def aletea(self, dur, periodo=6.0, fase=5.0, abre=88, alza=16):
        """Bien estirada, bate las alas abiertas (abajo del todo en `fase`)."""
        def f(t):
            K = tramo(t, 0, 10, dur - 12, dur); b = math.cos(2 * math.pi * (t - fase) / periodo) * tramo(t, 6, 12, dur - 16, dur - 8)
            return self.P(alza=alza * K, y=(-.6 * K - .5 * b) * self.q, n=(-12 * K, 0, 0), u=(4 * K, 0, 0), h=(-alza * .3 * K, 0, 0), ala=dict(a=(abre - 34 * b) * K, p=(1 - .16 * max(0, -b)) * K, y=-10 * K * b), cola=(-6 * K + 6 * b, 0))
        return Anim(f, dur)

    def estira_ala(self, dur):
        """Estira hacia atras un ala y la pata del mismo lado; luego, las otras."""
        def f(t):
            s = t * 80.0 / dur; a, b = tramo(s, 2, 14, 28, 38), tramo(s, 40, 52, 66, 78); e = lambda k: dict(z=2.4 * self.q * k, y=1.2 * k, pie=34 * k)
            return self.P(rol=5 * (a - b), alza=-5 * (a + b), n=(10 * (a + b), 0, 0), h=(-6 * (a + b), 0, 0), ala=dict(a=(74 * a, 74 * b), p=(a, b), y=(-30 * a, -30 * b)), rh=e(a), lh=e(b), cola=(4 * (a + b), 16 * (a - b)))
        return Anim(f, dur)

    def estira_alas(self, dur):
        """Las dos alas por encima del lomo, a la vez."""
        def f(t):
            K = curva(t * 100.0 / dur, (0, 0), (22, 1), (62, 1.04), (80, .4), (100, 0)); v = onda(t, 5) * .02 * K
            return self.P(alza=-9 * K, y=-.4 * self.q * K, n=(22 * K, 0, 0), u=(-6 * K, 0, 0), h=(-8 * K, 0, 0), ala=dict(a=(132 + 100 * v) * K, p=.92 * K, y=-8 * K), cola=(8 * K, 0))
        return Anim(f, dur)

    def rasca_(self, dur):
        """A la pata coja, se rasca la cabeza con la otra."""
        def f(t):
            K = tramo(t, 0, 14, dur - 14, dur); r = onda(t, 7) * tramo(t, 13, 18, dur - 22, dur - 15)
            d = self._bajar(.5 * K); d.update(rol=7 * K, x=-.8 * self.q * K, h=(d['h'][0] + 3 * r, 16 * K, 16 * K + 3 * r), lh=dict(ang=((-88 + 7 * r) * K, (58 - 14 * r) * K, (40 + 10 * r) * K), ab=-10 * K), ala=dict(a=(18 * K, 4 * K)))
            return self.P(**d)
        return Anim(f, dur)

    def grazna(self, dur, periodo, alto=1.0):
        """Llama con la cabeza alta (pico abierto en el 6 de cada periodo)."""
        def f(t):
            K = tramo(t, 0, 5, dur - 10, dur); g = curva(t % periodo, (2, 0), (6, 1), (9, .6), (periodo, 0)) * K
            return self.P(alza=(8 + 4 * g) * alto * K, n=((-16 + 14 * g) * K, 0, 0), u=((6 + 4 * g) * K, 0, 0), h=((-12 - 10 * g) * alto * K, 0, 0), jaw=34 * g, ala=dict(a=10 * K + 8 * g), cola=(8 * g, 0))
        return Anim(f, dur)

    def pliega(self):
        return dict(ang=(-86, 172, -86))

    def echada(self, w, **o):
        """Sentada sobre las patas dobladas."""
        d = dict(suelo=w, rh=dict(ang=(-86 * w, 172 * w, -86 * w)), lh=dict(ang=(-86 * w, 172 * w, -86 * w)), alza=3 * w, cola=(6 * w, 0)); d.update(o)
        return self.P(**d)

    def SENTADO(self):
        def f(t):
            w = suave(t, 0, 16); p = max(0, t - 16); s = onda(p, 80); g = 16 * onda(p, 160)
            return self.echada(w, y=.1 * s * w, n=((-14 + 1.5 * s) * w, g * .3 * w, 0), u=((22 - 1.5 * s) * w, g * .3 * w, 0), h=(-6 * w, g * .4 * w, 0))
        return Anim(f, 176, 16)

    def G0(self):
        return self.otea(84)

    def G1(self):
        return self.picotea(88, 14.0)

    def G3(self):
        return self.sacude(46, 7.0)

    def G4(self):       # abre el pico y lo mueve, como si bostezara
        def f(t):
            k = curva(t, (0, 0), (12, .3), (24, 1), (36, 1), (46, .1), (60, 0)); return self.P(n=(-8 * k, 0, 0), h=(-16 * k, 0, 6 * k), jaw=36 * k)
        return Anim(f, 60)

    def G5(self):
        return self.rasca_(80)

    def G6(self):
        return self.estira_ala(82)

    def G8(self):
        return self.atusa(88)


class Zancuda(Ave):
    """Flamenco y cigueña: patas largas que se recogen."""
    SENTADO = None

    def coja(self, w, **o):
        d = dict(x=-.9 * w, rol=2 * w, y=.3 * w, lh=dict(ang=(-52 * w, 138 * w, 26 * w), y=-.6 * w)); d.update(o)
        return self.P(**d)


class Flamenco(Zancuda):
    abajo = dict(alza=-50, n=124, u=30, h=-52, y=3.4)
    peina = dict(n=(10, 50, 0), u=(56, 66, 10), h=(48, 40, 20))

    def A1(self):
        return self.atusa(120)

    def A2(self):
        return self.estira_ala(80)

    def A3(self):
        return self.sacude(40)

    def A4(self):       # la danza: cuello tieso y cabeza de un lado a otro como un metronomo
        def f(t):
            K = tramo(t, 0, 12, 88, 100); g = curva(t % 16.0, (0, -1), (5, -1), (8, 1), (13, 1), (16, -1)) * tramo(t, 10, 14, 84, 92)
            return self.P(alza=10 * K, y=-.4 * K, n=(-24 * K, 0, 0), u=(26 * K, 0, 0), h=(-10 * K, 62 * g, 0), ala=dict(a=8 * K), cola=(6 * K, 0))
        return Anim(f, 100)

    def A5(self):
        return self.grazna(60, 12.0)

    def E0(self):       # filtra con la cabeza del reves, barriendo el agua
        def f(t):
            k = tramo(t, 0, 10, 50, 60); w = tramo(t, 8, 12, 46, 52); s = onda(t, 20) * w
            return self.P(**self.baja(k * .96, n=(0, 14 * s, 0), h=(62 * k, 16 * s, 0), jaw=(6 + 5 * onda(t, 5)) * w, cola=(0, 8 * onda(t, 10) * w)))
        return Anim(f, 60)

    def V1(self):       # descansa a la pata coja, con el cuello recogido
        def f(t):
            s = onda(t, 80); g = 10 * onda(t, 160)
            return self.coja(1, y=.3 + .1 * s, rol=2 + .6 * onda(t, 160), n=(-34 + s, 0, 0), u=(62 - s, 0, 0), h=(-24, g, 0))
        return Anim(f, 160, 0)


class Ciguena(Zancuda):
    abajo = dict(alza=-50, n=100, u=22, h=-22, y=3.0)
    peina = dict(n=(-6, 40, 0), u=(26, 60, 10), h=(64, 40, 20))

    def A1(self):
        return self.atusa(120)

    def A2(self):
        return self.estira_alas(110)

    def A3(self):
        return self.sacude(70)

    def A4(self):       # a la pata coja
        def f(t):
            w = suave(t, 0, 16); p = max(0, t - 20); s = onda(p, 80); return self.coja(w, y=(.3 + .1 * s) * w, n=((-20 + s) * w, 0, 0), u=((42 - s) * w, 0, 0), h=((-16) * w, 12 * onda(p, 160) * w, 0))
        return Anim(f, 180, 20)

    def A5(self):
        return self.otea(120)

    def A6(self):
        return self.rasca_(100)

    def E0(self):
        return self.picotea(30, 10.0)

    def E1(self):
        return self.atusa(40)

    def E2(self):       # crotora: echa la cabeza sobre la espalda y castañetea
        def f(t):
            K = tramo(t, 0, 9, 40, 50); c = tramo(t, 6, 10, 38, 42); v = .5 + .5 * onda(t, 3)
            b = curva(t, (0, 0), (10, 1), (20, 1), (34, .15), (42, 0), (50, 0))
            return self.P(alza=(4 + 6 * b) * K, n=((-10 - 46 * b) * K, 0, 0), u=((6 - 62 * b) * K, 0, 0), h=((-10 - 46 * b) * K, 0, 0), jaw=(3 + 15 * v) * c, ala=dict(a=(14 + 4 * v) * K), cola=(14 * K, 0))
        return Anim(f, 50)


class Corredora(Ave):
    """Avestruz y casuario: pelean a patadas."""
    def ATAQUE(self):
        def f(t):
            c = curva(t, (0, 0), (4, 1), (6, 0)); g = curva(t, (4, 0), (6, 1), (8, .8), (14, 0)); q = self.q; m = max(c, g)
            return self.P(alza=6 * c + 13 * g, y=.6 * q * c - .8 * q * g, z=(.6 * c - .8 * g) * q, n=(-18 * m, 0, 0), u=(12 * m, 0, 0), rh=dict(ang=(-58 * c - 74 * g, 88 * c + 8 * g, 14 * c - 34 * g)), ala=dict(a=44 * m, p=.6 * m), jaw=22 * g, cola=(12 * m, 0))
        return Anim(f, 14)


class Avestruz(Corredora):
    abajo = dict(alza=-34, n=134, u=20, h=-62, y=4.0)
    peina = dict(n=(-4, 40, 0), u=(40, 64, 10), h=(56, 40, 20))

    def A1(self):
        return self.picotea(110, 10.0)

    def A2(self):
        return self.aletea(60, 6.0, 5.0, 78, 8)

    def A3(self):       # se arrodilla y se balancea con las alas abiertas, a un lado y al otro
        def f(t):
            w = tramo(t, 0, 18, 122, 140); s = onda(t, 40) * tramo(t, 14, 22, 112, 122)
            m = self.echada(w, rol=9 * s, n=(-12 * w, 26 * s, 10 * s), u=(-6 * w, 20 * s, 0), h=(-4 * w, -20 * s, 12 * s), ala=dict(a=((74 + 34 * s) * w, (74 - 34 * s) * w), p=w, y=-12 * w), cola=(16 * w, 0))
            return m
        return Anim(f, 140)

    def A4(self):
        return self.estira_ala(80)

    def A5(self):
        return self.sacude(40)

    def E0(self):
        return self.picotea(30, 10.0)

    def V1(self):       # a la carrera: cuello adelantado y alas de alerones
        def f(t):
            s = onda(t, 10); return self.P(alza=-5, n=(24 + 2 * s, 0, 0), u=(-10, 0, 0), h=(-10 - 2 * s, 0, 0), ala=dict(a=46 + 5 * s, p=.7, y=-16), cola=(14, 0))
        return Anim(f, 10, 0)

    def V2(self):       # con jinete: mas tiesa
        def f(t):
            return self.P(n=(6 + onda(t, 40), 0, 0), u=(-4, 0, 0), ala=dict(a=9))
        return Anim(f, 40, 0)


class Casuario(Corredora):
    SENTADO = None
    abajo = dict(alza=-50, n=122, u=22, h=-52, y=4.0)
    peina = dict(n=(2, 44, 0), u=(40, 60, 10), h=(50, 40, 20))

    def A1(self):
        return self.picotea(110, 16.0)

    def A2(self):
        return self.otea(110)

    def A3(self):
        return self.sacude(70)

    def A4(self):
        return self.rasca_(100)

    def A5(self):
        return self.atusa(110)

    def A6(self):
        return self.otea(120)

    def E0(self):
        return self.picotea(30, 10.0)

    def E2(self):       # retumba: cabeza baja y todo el cuerpo vibrando
        def f(t):
            K = tramo(t, 0, 10, 30, 40); v = onda(t, 3) * K; return self.P(alza=-16 * K + v, y=(1.0 + .15 * v) * K, n=(52 * K, 0, 2 * v), u=(34 * K, 0, 0), h=(-20 * K, 0, 0), jaw=8 * K, ala=dict(a=(14 + 3 * v) * K), mas={'wattle': (-30 * K + 8 * v, 0, 5 * v)})
        return Anim(f, 40)


class PavoReal(Ave):
    abajo = dict(alza=-46, n=116, u=0, h=-34, y=2.8)
    peina = dict(n=(-10, 50, 0), u=(0, 0, 0), h=(84, 80, 30))

    def tren(self, k, v=0.0, t=0.0):
        """Abanico: k de 0 (cerrado) a 1 (de pie y abierto)."""
        d = {'train': (112 * k, 0, 0), 'tail': (54 * k, 0, 0)}
        for i in range(11):
            d['feather_%d' % i] = (1.4 * v * onda(t, 4, i * .13), (i - 5) * 14.5 * k, 0)
        return d

    def A1(self):
        return self.picotea(100, 8.0)

    def A2(self):
        return self.atusa(110)

    def A3(self):
        return self.estira_ala(70)

    def A4(self):
        return self.sacude(40)

    def A5(self):
        return self.grazna(60, 12.0, 1.3)

    def V1(self):       # el abanico abierto y temblando, girandose para que lo vean bien
        def f(t):
            v = tramo(t % 80, 20, 26, 60, 68); g = onda(t, 160)
            return self.P(alza=8, gui=9 * g, y=-.2 + .1 * onda(t, 4) * v, n=(-14, 0, 0), h=(6, 10 * g, 0), ala=dict(a=22 + 5 * onda(t, 4) * v, p=.12, y=-16), mas=self.tren(1, 1.0 + 1.6 * v, t))
        return Anim(f, 160, 0)


class Kiwi(Ave):
    abajo = dict(alza=-20, n=30, u=0, h=0, y=.4)
    peina = dict(n=(26, 78, 0), u=(0, 0, 0), h=(0, 0, 16))
    alta = dict(alza=12, n=(-6, 0, 0), u=(0, 0, 0), h=(0, 0, 0))

    def A1(self):       # clava el pico entero en la tierra y hurga
        def f(t):
            k = tramo(t, 0, 12, 108, 120); g = curva(t % 24.0, (0, 0), (5, 1), (17, .9), (24, 0)) * tramo(t, 8, 12, 100, 110); r = onda(t, 6) * g
            d = self.baja(k); d['y'] += 1.3 * g; d['alza'] -= 8 * g; d['h'] = (0, 0, 0); d['n'] = (d['n'][0] + 9 * g, 6 * r, 7 * r)
            return self.P(**d)
        return Anim(f, 120)

    def A2(self):       # olisquea con la punta del pico, de lado a lado
        def f(t):
            k = tramo(t, 0, 10, 88, 100); w = tramo(t, 6, 12, 82, 92); return self.P(**self.baja(k * (.9 + .06 * onda(t, 11)), n=(0, 22 * onda(t, 44) * w, 0), x=.3 * onda(t, 44) * w))
        return Anim(f, 100)

    def A3(self):
        return self.atusa(110)

    def A4(self):
        return self.rasca_(90)

    def A5(self):
        return self.otea(100)

    def A6(self):
        return self.sacude(70)

    def E0(self):
        return self.picotea(30, 10.0)

    def E1(self):
        return self.atusa(40)

    def V2(self):       # dormido: una bola con el pico escondido
        def f(t):
            s = onda(t, 80); return self.echada(1, y=.12 * s, h=(18 + s, 64, 0), hd=(1.6, 1.8))
        return Anim(f, 80, 0)


class Cisne(Ave):
    abajo = dict(alza=-14, n=92, u=60, h=-50, y=.4)
    peina = dict(n=(-14, 34, 0), u=(56, 76, 10), h=(46, 40, 20))
    SENTADO = None

    def A1(self):       # mete la cabeza y rebusca en el fondo
        def f(t):
            k = curva(t, (0, 0), (18, 1), (54, 1), (66, .15), (78, .15), (92, 1), (118, 1), (140, 0)); s = onda(t, 18) * k; return self.P(**self.baja(k, n=(4 * s, 10 * onda(t, 40) * k, 0), jaw=8 * k * (.5 + .5 * onda(t, 6)), cola=(6 * k, 10 * onda(t, 9) * k)))
        return Anim(f, 140)

    def A2(self):
        return self.atusa(120)

    def A3(self):
        return self.sacude(70)

    def A4(self):
        return self.aletea(90, 9.0, 5.0, 92, 26)

    def A5(self):       # pose de lago de los cisnes: cuello en S y alas en vela
        def f(t):
            K = tramo(t, 0, 26, 114, 140); s = onda(t, 60) * K; return self.P(n=((-34 + 2 * s) * K, 6 * s, 0), u=((66 - 3 * s) * K, 0, 0), h=((-16 + 2 * s) * K, 10 * s, 0), ala=dict(a=(28 + 3 * s) * K, x=16 * K, y=-6 * K), cola=(12 * K, 0))
        return Anim(f, 140)

    def A6(self):
        return self.otea(120)

    def E0(self):
        return self.picotea(30, 10.0)

    def E1(self):
        return self.atusa(40)

    def AGRESIVO(self): # alas de vela y cuello de serpiente
        def f(t):
            s = onda(t, 20); return self.P(alza=4, n=(-30 + 2 * s, 0, 0), u=(74 - 3 * s, 0, 0), h=(-34, 0, 0), jaw=12 + 6 * s, ala=dict(a=48 + 4 * s, p=.1, x=18, y=-10), cola=(12, 0))
        return Anim(f, 40, 0)
    V2 = None


class Pelicano(Ave):
    abajo = dict(alza=-26, n=80, u=30, h=-24, y=1.0)
    peina = dict(n=(-14, 44, 0), u=(30, 60, 10), h=(66, 34, 16))
    SENTADO = None

    def A1(self):
        return self.atusa(120)

    def A2(self):
        return self.estira_alas(110)

    def A3(self):
        return self.sacude(70)

    def A4(self):       # apoya el pico en el pecho y se queda traspuesto
        def f(t):
            K = suave(t, 0, 22) * (1 - suave(t, 158, 180)); s = onda(t, 60) * K; return self.P(y=.12 * s, n=((-26 + s) * K, 0, 0), u=((46 - s) * K, 0, 0), h=((34 + s) * K, 0, 0), cola=(2 * K, 0))
        return Anim(f, 180)

    def A5(self):
        return self.otea(120)

    def A6(self):
        return self.rasca_(100)

    def E0(self):
        return self.picotea(30, 10.0)

    def E1(self):
        return self.atusa(40)

    def E2(self):       # cucharada: hunde el pico, saca la bolsa llena y traga mirando arriba
        def f(t):
            k = curva(t, (0, 0), (7, 1), (14, .95), (21, 0), (40, 0)); g = curva(t, (16, 0), (24, 1), (32, 1), (40, 0)); b = curva(t, (6, 0), (12, 1), (26, 1), (34, 0))
            d = self.baja(k); d['h'] = (d['h'][0] - 44 * g, 0, 0); d['n'] = (d['n'][0] - 18 * g, 0, 0); d['jaw'] = 26 * tramo(t, 3, 6, 12, 16) + 5 * g * (.5 + .5 * onda(t, 4)); d['mas'] = {'pouch': (0, 1.5 * b, 0, 6 * b, 0, 3 * onda(t, 5) * b)}
            return self.P(**d)
        return Anim(f, 40)


class Pinguino(Ave):
    """De pie como un señor; en el agua se tumba y vuela con las aletas."""
    abajo = dict(alza=-20, n=58, u=0, h=0, y=.2)
    peina = dict(n=(44, 50, 0), u=(0, 0, 0), h=(0, 0, 14))
    alta = dict(alza=3, n=(-12, 0, 0), u=(0, 0, 0), h=(0, 0, 0))
    SENTADO = None
    V2 = None

    def tumbado(self, t, ala, **o):
        d = dict(alza=-84, rh=dict(ang=(78, 0, 30)), lh=dict(ang=(78, 0, 30)), cola=(20, 0), ala=ala); d.update(o)
        return self.P(**d)

    def REPOSO(self):
        def f(t):
            s = onda(t, 80); g = 26 * curva(t, (0, 0), (18, 0), (22, 1), (56, 1), (62, -.8), (118, -.8), (126, 0), (160, 0)); return self.P(y=-.06 * s, rol=1.6 * onda(t, 160), h=(2 * onda(t, 80, .2), g, g * .15), ala=dict(a=2 + 2 * s + 8 * tramo(t, 96, 99, 102, 108)), cola=(0, 8 * tramo(t, 130, 132, 140, 144) * onda(t, 5)))
        return Anim(f, 160, 0)

    def NADAR(self):    # vuela bajo el agua
        def f(t):
            u = 2 * math.pi * t / 20.0; b = math.sin(u)
            return self.tumbado(t, dict(a=66 + 40 * b, x=14 * math.cos(u)), y=.7 * math.cos(u), alza=-84 + 4 * math.sin(u + 1), h=(-4 * math.sin(u + 1), 0, 0), rh=dict(ang=(80 + 6 * b, 0, 30)), lh=dict(ang=(80 - 6 * b, 0, 30)), cola=(20 + 6 * b, 0))
        return Anim(f, 20, 0)

    def rasca_(self, dur):      # con la pata no llega: se rasca con la aleta
        def f(t):
            K = tramo(t, 0, 14, dur - 14, dur); r = onda(t, 7) * tramo(t, 13, 18, dur - 22, dur - 15); return self.P(rol=5 * K, h=(12 * K + 3 * r, 24 * K, 16 * K), ala=dict(a=(6 * K, (22 + 6 * r) * K), x=(0, (-34 - 10 * r) * K)))
        return Anim(f, dur)

    def estira_ala(self, dur):  # aletas atras y arriba, pecho fuera
        def f(t):
            K = curva(t * 82.0 / dur, (0, 0), (20, 1), (54, 1.04), (70, .3), (82, 0)); v = onda(t, 5) * K; return self.P(alza=6 * K, y=-.5 * K, h=(-22 * K, 0, 0), ala=dict(a=(72 + 2 * v) * K, x=22 * K), cola=(10 * K, 0))
        return Anim(f, dur)

    def panzazo(self):          # tobogan sobre la barriga
        def f(t):
            u = onda(t, 20); m = self.tumbado(t, dict(a=(34 + 10 * u, 34 - 10 * u), x=20), suelo=1, rol=3 * onda(t, 40), h=(-6, 5 * onda(t, 40), 0), rh=dict(ang=(72 + 14 * u, 0, 20)), lh=dict(ang=(72 - 14 * u, 0, 20)))
            return m
        return Anim(f, 40, 0)

    def V1(self):
        return self.panzazo()

    def A1(self):
        return self.atusa(110)

    def A2(self):
        return self.estira_ala(80)

    def A3(self):       # trompetea al cielo
        def f(t):
            K = tramo(t, 0, 6, 58, 70); g = curva(t % 14.0, (2, 0), (6, 1), (10, .6), (14, 0)) * K; return self.P(alza=5 * K, y=-.5 * K, h=((-34 - 8 * g) * K, 0, 0), jaw=30 * g, ala=dict(a=(16 + 12 * g) * K, x=10 * K), cola=(8 * K, 0))
        return Anim(f, 70)

    def A4(self):
        return self.sacude(40)

    def A5(self):       # gran reverencia
        def f(t):
            K = curva(t, (0, 0), (18, 1), (44, 1), (60, 0), (90, 0)); b = curva(t, (56, 0), (68, 1), (78, 1), (90, 0)); return self.P(alza=-24 * K + 4 * b, y=.2 * K - .4 * b, h=(56 * K - 26 * b, 0, 0), ala=dict(a=20 * K + 34 * b, x=16 * K), cola=(14 * K, 0))
        return Anim(f, 90)

    def ATAQUE(self):
        def f(t):
            c = curva(t, (0, 0), (3, 1), (5, 0)); g = curva(t, (3, 0), (6, 1), (9, .6), (14, 0)); return self.P(alza=6 * c - 16 * g, z=-.8 * g, h=(-16 * c + 22 * g, 0, 0), jaw=26 * tramo(t, 2, 5, 6, 7), ala=dict(a=(20 * c + 54 * g), x=-30 * g))
        return Anim(f, 14)


class PinguinoMacaroni(Pinguino):
    V1 = None

    def A1(self):
        return self.atusa(110)

    def A2(self):       # sacude las aletas a toda velocidad
        def f(t):
            K = tramo(t, 0, 8, 58, 70); v = onda(t, 5) * tramo(t, 6, 10, 54, 62); return self.P(alza=5 * K, y=-.4 * K, h=(-14 * K, 0, 8 * onda(t, 10) * K), ala=dict(a=(46 + 24 * v) * K, x=8 * K), cola=(8 * K, 10 * v))
        return Anim(f, 70)

    def A3(self):
        return self.otea(120)

    def A4(self):
        return self.rasca_(100)

    def A5(self):
        return self.estira_ala(110)

    def penachos(self, dur, alza):
        def f(t):
            K = tramo(t, 0, 8, dur - 10, dur); s = onda(t, 8) * tramo(t, 6, 10, dur - 14, dur - 6); return self.P(alza=alza * K, y=-.4 * K, h=(-24 * K, 8 * s, 24 * s), jaw=14 * K * (.5 + .5 * onda(t, 8)), ala=dict(a=(26 + 8 * s) * K, x=10 * K), mas={'right_crest': (10 * s, -14 * abs(s), 0), 'left_crest': (-10 * s, 14 * abs(s), 0)})
        return Anim(f, dur)

    def A6(self):
        return self.penachos(80, 4)

    def E0(self):
        return self.penachos(40, 8)

    def SENTADO(self):  # tumbado sobre la panza, descansando
        def f(t):
            w = suave(t, 0, 18); p = max(0, t - 18); s = onda(p, 80)
            return self.P(y=1.2 * w + .05 * s * w, alza=-6 * w, h=((4 + 2 * s) * w, 18 * onda(p, 160) * w, 0), ala=dict(a=8 * w), rh=dict(ang=(0, 0, 0), y=-1.2 * w), lh=dict(ang=(0, 0, 0), y=-1.2 * w), cola=(16 * w, 0))
        return Anim(f, 178, 18)


# ---- grupo 11: aves que vuelan y murcielagos
class Voladora(Ave):
    """VOLAR es un aletazo de 40 ticks (el juego lo reproduce a la velocidad de cada especie) y PLANEAR las alas quietas."""
    tumba = 20         # cuanto baja el pecho al volar (grados)
    bate = 46          # amplitud del aletazo
    arriba = 8         # cuanto se cargan las alas hacia arriba
    recoge_ = 34       # lo que se dobla la punta al subir
    cuello_v = 0       # el cuello, estirado al frente
    pata_v = (62, 18, 30)
    alza_v = 0
    vuelo_y = -1.0
    SENTADO = Ave.SENTADO

    def __init__(self, raiz):
        self.abajo = dict(dict(u=0), **self.abajo); self.peina = dict(dict(u=(0, 0, 0)), **self.peina); Ave.__init__(self, raiz)

    def vuela_(self, ala, y=0.0, alza=0.0, **k):
        T = self.tumba; p = self.pata_v; d = dict(ang=p, y=k.pop('py', 0), z=k.pop('pz', 0)); h = k.pop('h', (0, 0, 0)); q = self.q
        return self.P(y=(self.vuelo_y + y) * q, alza=-T + alza, n=(self.cuello_v - alza * .5, 0, 0), h=(-self.cuello_v * .8 - alza * .4 + h[0], h[1], h[2]), ala=ala, cola=(k.pop('cola', 6), 0), rh=dict(d), lh=dict(d), **k)

    def VOLAR(self):
        def f(t):
            u = 2 * math.pi * t / 40.0; w = u + .35 * math.sin(u)           # la bajada es mas rapida que la subida
            b = math.cos(w); sube = max(0.0, -math.sin(w)); mano = math.cos(w - .9)
            return self.vuela_(dict(a=90 + self.arriba + self.bate * b, p=1 + (self.recoge_ * .6 * mano - self.recoge_ * .5 * sube) / 178.0, y=-10 * math.sin(w) - 8 * sube), y=.75 * math.cos(w + 2.6), alza=3 * math.cos(w + 2.2), cola=6 + 5 * math.cos(w + 1.2))
        return Anim(f, 40, 0)

    def PLANEAR(self):
        def f(t):
            s = onda(t, 80); v = onda(t, 26.6667)
            return self.vuela_(dict(a=(96 + 3 * s + .8 * v, 96 + 2 * s - .8 * v), p=1.05 + .012 * s, y=-4), y=.15 * s, alza=1.5 * s, h=(2, 12 * curva(t, (0, 0), (20, 0), (26, 1), (48, 1), (54, -.6), (72, -.6), (80, 0)), 0), cola=2 + 2 * s)
        return Anim(f, 80, 0)

    def cuclillas(self, k):
        return dict(ang=(-34 * k, 66 * k, -32 * k))

    def acurruca(self, w, p, **o):
        """Ahuecada, con la cabeza hundida entre los hombros."""
        s = onda(p, 80); d = dict(y=(.9 + .12 * s) * self.q * w, h=(8 * w, 0, 0), hd=(1.0 * self.q * w, .2 * w), ala=dict(a=(5 + 1.5 * s) * w), cola=(4 * w, 0)); d.update(o); return self.P(**d)


class Aguila(Voladora):
    tumba = 24
    cuello_v = 26
    bate = 40
    abajo = dict(alza=-30, n=92, h=-22, y=2.0)
    peina = dict(n=(4, 40, 0), h=(64, 60, 20))
    pata_v = (66, 20, 30)

    def A1(self):
        return self.atusa(120)

    def A2(self):
        return self.estira_alas(80)

    def A3(self):       # vigila: la cabeza salta de un punto a otro y a veces se ladea para medir
        def f(t):
            K = tramo(t, 0, 10, 98, 110); g = curva(t, (8, 0), (11, 1), (30, 1), (33, -.8), (52, -.8), (55, .3), (74, .3), (77, -1), (94, -1), (100, 0)); l = tramo(t, 36, 39, 48, 51) - tramo(t, 58, 61, 70, 73)
            return self.P(alza=6 * K, n=(-16 * K, 20 * g, 0), h=(8 * K, 34 * g, 24 * l), hd=(0, -.5 * tramo(t, 58, 61, 70, 73)), ala=dict(a=5 * K))
        return Anim(f, 110)

    def A4(self):       # duerme con el pico metido en la espalda y una pata recogida
        def f(t):
            w = suave(t, 0, 26); p = max(0, t - 30); return self.acurruca(w, p, n=((-6) * w, 58 * w, 0), h=(20 * w, 96 * w, 0), hd=(0, 0), lh=dict(ang=(-46 * w, 118 * w, 18 * w), y=-.8 * w), x=-.7 * w)
        return Anim(f, 190, 30)

    def ATAQUE(self):   # garras por delante
        def f(t):
            c = curva(t, (0, 0), (3, 1), (5, 0)); g = curva(t, (3, 0), (6, 1), (9, .8), (14, 0)); m = max(c, g); g_ = dict(ang=(-96 * g + 20 * c, 26 * g, -40 * g))
            return self.P(alza=10 * c + 34 * g, y=-1.8 * g, z=(1.0 * c - 2.0 * g), n=(-20 * m, 0, 0), h=(4 * m, 0, 0), jaw=34 * g, ala=dict(a=112 * m, p=.95 * m, y=-14 * g), rh=g_, lh=dict(g_), cola=(-16 * g, 0))
        return Anim(f, 14)

    def PICADO(self):   # alas pegadas en punta de flecha y garras listas
        def f(t):
            v = onda(t, 4); g = dict(ang=(-38, 40, -30)); return self.P(y=-1, alza=-54, n=(24, 0, 0), h=(4, 0, 0), jaw=8, ala=dict(a=40 + 1.2 * v, p=.04, y=-30, x=-8), rh=g, lh=dict(g), cola=(8 + v, 0))
        return Anim(f, 40, 0)


class Condor(Voladora):
    tumba = 22
    bate = 32
    arriba = 14
    recoge_ = 26
    cuello_v = 14
    abajo = dict(alza=-34, n=80, h=6, y=3.0)
    peina = dict(n=(6, 46, 0), h=(76, 66, 20))
    SENTADO = None

    def PLANEAR(self):  # alas en V suave, dedos arriba
        def f(t):
            s = onda(t, 80); v = onda(t, 16); return self.vuela_(dict(a=(102 + 3 * s + v, 102 + 3 * s - v), p=1.09 + .015 * s, y=-6), y=.2 * s, alza=1.5 * s, h=(10, 20 * onda(t, 80, .2), 0), cola=3)
        return Anim(f, 80, 0)

    def A1(self):       # se seca al sol: alas abiertas de par en par
        def f(t):
            K = tramo(t, 0, 24, 156, 180); s = onda(t, 60); g = 24 * curva(t, (30, 0), (38, 1), (84, 1), (94, -1), (140, -1), (150, 0))
            return self.P(alza=12 * K, y=-.4 * K, n=(-14 * K, .3 * g * K, 0), h=(-6 * K, .7 * g * K, 0), ala=dict(a=(92 + 3 * s) * K, p=(1.02 + .01 * s) * K, y=8 * K), cola=(8 * K, 0))
        return Anim(f, 180)

    def A2(self):
        return self.atusa(120)

    def A3(self):
        return self.sacude(70)

    def A4(self):
        return self.otea(120)

    def A5(self):       # olisquea el suelo de un lado a otro
        def f(t):
            K = tramo(t, 0, 16, 114, 130); s = onda(t, 50) * tramo(t, 14, 22, 104, 114); return self.P(**self.baja(K * (.9 + .06 * onda(t, 9)), n=(0, 16 * s, 0), h=(0, 14 * s, 8 * s), jaw=6 * max(0, onda(t, 9)) * K))
        return Anim(f, 130)

    def A6(self):
        return self.rasca_(100)

    def E0(self):
        return self.picotea(30, 10.0)


class Tucan(Voladora):
    tumba = 12
    bate = 54
    abajo = dict(alza=-30, n=44, h=0, y=1.4)
    peina = dict(n=(0, 0, 0), h=(40, 96, 10))

    def _atras(self, w, **o):
        d = dict(h=(6 * w, 168 * w, 0), hd=(.8 * w, .4 * w)); d.update(o); return d

    def A1(self):
        return self.picotea(90, 10.0)

    def A2(self):
        return self.atusa(110)

    def A3(self):       # echa la cabeza atras de un tiron, como quien lanza y caza una baya
        def f(t):
            K = tramo(t, 0, 6, 50, 60); a = curva(t, (0, 0), (8, 1), (14, .9), (19, 0), (60, 0)); b = curva(t, (15, 0), (20, 1), (30, .9), (40, .2), (60, 0)); m = curva(t, (0, 0), (6, 14), (13, 4), (17, 30), (25, 26), (28, 0), (33, 18), (36, 0), (41, 14), (44, 0))
            return self.P(alza=-10 * a + 12 * b, y=(.6 * a - .5 * b) * self.q, h=(34 * a - 52 * b, 0, 0), jaw=m, ala=dict(a=6 * K + 10 * b), cola=(-10 * b, 0))
        return Anim(f, 60)

    def A4(self):
        return self.estira_ala(70)

    def A5(self):       # duerme: pico sobre la espalda y cola doblada encima
        def f(t):
            w = suave(t, 0, 24); p = max(0, t - 28); s = onda(p, 80); d = self._atras(w, h=(-2 * w, 172 * w, 0)); return self.P(y=(1.3 + .12 * s) * w, alza=-10 * w, rh=self.cuclillas(w), lh=self.cuclillas(w), ala=dict(a=(6 + 1.5 * s) * w), cola=(56 * w, 0), **d)
        return Anim(f, 188, 28)

    def ATAQUE(self):
        def f(t):
            c = curva(t, (0, 0), (3, 1), (5, 0)); g = curva(t, (3, 0), (6, 1), (9, .6), (14, 0)); return self.P(z=.6 * c - 1.6 * g, alza=6 * c - 18 * g, h=(-20 * c + 14 * g, 16 * onda(t, 6) * g, 0), jaw=curva(t, (1, 0), (5, 28), (7, 0), (9, 18), (11, 0)), ala=dict(a=24 * max(c, g)), cola=(12 * g, 0))
        return Anim(f, 14)


class Buho(Voladora):
    tumba = 52
    bate = 44
    arriba = 6
    vuelo_y = -2.0
    pata_v = (70, 0, 40)
    abajo = dict(alza=-24, n=40, h=20, y=1.5)
    peina = dict(n=(0, 0, 0), h=(46, 78, 10))
    calma = .8

    def REPOSO(self):   # quieto como un mueble; de pronto la cabeza gira o se ladea
        def f(t):
            s = onda(t, 80); g = 50 * curva(t, (0, 0), (30, 0), (38, 1), (70, 1), (80, -.7), (118, -.7), (128, 0), (160, 0)); l = 18 * tramo(t, 48, 53, 62, 67) - 18 * tramo(t, 96, 101, 110, 115)
            return self.P(y=.12 * s, h=(1.2 * s, g, l), ala=dict(a=1 + 1.2 * s), cola=(s, 0))
        return Anim(f, 160, 0)

    def A1(self):       # vuelta casi completa, para, y desanda el camino
        def f(t):
            g = curva(t, (0, 0), (12, -30), (46, 150), (66, 165), (74, 165), (92, 0), (104, -120), (116, -120), (130, 0)); return self.P(y=.1 * onda(t, 40), h=(4 * tramo(t, 6, 14, 116, 128), g, 10 * onda(t, 65) * tramo(t, 6, 14, 116, 128)))
        return Anim(f, 130)

    def A2(self):
        return self.atusa(120)

    def A3(self):
        return self.estira_alas(80)

    def A4(self):
        return self.sacude(40)

    def A5(self):       # arcadas, estira el cuello y suelta la egagropila (solo el gesto)
        def f(t):
            K = tramo(t, 0, 8, 58, 70); a = tramo(t, 6, 12, 40, 46) * (.5 + .5 * onda(t, 10)); g = curva(t, (40, 0), (46, 1), (52, .8), (60, 0)); return self.P(alza=(-4 - 7 * a - 14 * g) * K, y=(.4 * a + .4 * g) * K, h=((-8 + 20 * a + 26 * g) * K, 0, 8 * onda(t, 6) * tramo(t, 52, 54, 60, 64)), hd=(0, -.5 * g), jaw=16 * a + 36 * g, ala=dict(a=8 * K))
        return Anim(f, 70)

    def V2(self):       # dormido: bola de plumas
        def f(t):
            s = onda(t, 80); return self.acurruca(1, t, h=(16 + 1.5 * s, 0, 8 * onda(t, 160)), ala=dict(a=7 + 1.5 * s), mas=dict(lids=(0, 0, -.55, 0, 0, 0)))
        return Anim(f, 160, 0)

    def AGRESIVO(self): # se hincha, abre las alas en abanico y se balancea
        def f(t):
            s = onda(t, 40); v = onda(t, 5); return self.P(alza=-20, y=.8, rol=6 * s, h=(22, 8 * s, -8 * s), jaw=6 + 4 * v, ala=dict(a=78 + 3 * v, p=.7, y=-28, x=-16), cola=(20, 0))
        return Anim(f, 80, 0)

    def ATAQUE(self):
        return Aguila.ATAQUE(self)


class Frailecillo(Voladora):
    tumba = 38
    bate = 52
    vuelo_y = -1.5
    pata_v = (74, 0, 10)
    abajo = dict(alza=-34, n=40, h=6, y=1.2)
    peina = dict(n=(0, 0, 0), h=(48, 74, 10))
    SENTADO = None

    def NADAR(self):    # flota tumbado, como un corcho con pico
        def f(t):
            u = 2 * math.pi * t / 40.0; r = lambda a: dict(ang=(40 + 34 * math.cos(a), 24 + 20 * math.sin(a), 24 - 30 * math.sin(a))); return self.P(y=.5 + .25 * math.sin(2 * u), alza=-32 + 1.2 * math.sin(2 * u + 1), rol=1.6 * math.sin(u), h=(-2 * math.sin(2 * u), 0, 0), cola=(4, 9 * math.sin(2 * u)), rh=r(2 * u), lh=r(2 * u + math.pi))
        return Anim(f, 40, 0)

    def A1(self):
        return self.aletea(70, 5.0, 4.0, 82, 12)

    def A2(self):       # se saluda a cabezazos: arriba y abajo muy deprisa, y sacudida
        def f(t):
            K = tramo(t, 0, 5, 52, 60); a = onda(t, 7) * tramo(t, 4, 8, 32, 36); b = onda(t, 5) * tramo(t, 36, 39, 50, 54); return self.P(alza=5 * K, y=-.2 * K, h=((-6 + 20 * a) * K, 26 * b, 18 * b), hd=(-.3 * a, 0), ala=dict(a=8 * K + 5 * abs(b)), cola=(0, 14 * b))
        return Anim(f, 60)

    def A3(self):
        return self.atusa(120)

    def A4(self):
        return self.otea(120)

    def A5(self):
        return self.rasca_(100)

    def A6(self):       # marcha de gala: tieso, pecho fuera y pasitos en el sitio
        def f(t):
            K = tramo(t, 0, 12, 96, 110); p = onda(t, 24) * tramo(t, 10, 16, 90, 98); a, b = max(0, p), max(0, -p); return self.P(alza=14 * K, y=-.7 * K, rol=5 * p, h=(-10 * K, 14 * onda(t, 48) * K, -4 * p), rh=dict(ang=(-54 * a, 66 * a, -12 * a), y=-.5 * a), lh=dict(ang=(-54 * b, 66 * b, -12 * b), y=-.5 * b), ala=dict(a=7 * K), cola=(8 * K, 6 * p))
        return Anim(f, 110)

    def E0(self):
        return self.picotea(30, 10.0)

    def E1(self):
        return self.atusa(40)


class Colibri(Voladora):
    """Vuela casi de pie: el aletazo va hacia delante y hacia atras."""
    tumba = -14
    abajo = dict(alza=-24, n=40, h=0, y=.6)
    peina = dict(n=(0, 0, 0), h=(30, 84, 10))
    calma = 1.2
    PLANEAR = None

    def VOLAR(self):
        def f(t):
            u = 2 * math.pi * t / 40.0; b = math.cos(u); s = math.sin(u); return self.vuela_(dict(a=92 + 10 * math.cos(2 * u), p=1 + .1 * s, y=48 * b, x=26 * s), alza=-2, cola=-8, h=(-10, 0, 0))
        return Anim(f, 40, 0)

    def A1(self):
        def f(t):
            K = tramo(t, 0, 5, 62, 70); n = int(t // 7); g = (0, 1, -1, .6, 1, -.7, .2, -1, .4, 0, 0)[n]; h = (0, 1, -1, .6, 1, -.7, .2, -1, .4, 0, 0)[min(10, n + 1)]; m = g + (h - g) * suave(t % 7, 4.5, 7); return self.P(alza=4 * K, h=(-4 * K, 52 * m * K, 12 * m * K), cola=(6 * K, 8 * m))
        return Anim(f, 70)

    def A2(self):
        return self.atusa(110)

    def A3(self):
        return self.sacude(60, 5.0)

    def A4(self):
        return self.estira_ala(90)

    def A5(self):       # limpia el pico contra la rama, un lado y el otro
        def f(t):
            K = tramo(t, 0, 10, 78, 90); s = onda(t, 14) * tramo(t, 8, 14, 74, 80); return self.P(alza=-26 * K, y=.5 * K, rh=self.cuclillas(.6 * K), lh=self.cuclillas(.6 * K), h=((34 + 6 * abs(s)) * K, 34 * s, 30 * s), cola=(12 * K, -10 * s))
        return Anim(f, 90)

    def A6(self):
        return self.rasca_(90)


class MartinPescador(Voladora):
    tumba = 32
    bate = 56
    abajo = dict(alza=-24, n=40, h=6, y=.7)
    peina = dict(n=(0, 0, 0), h=(44, 80, 10))

    def A1(self):       # cabecea para calcular la distancia
        def f(t):
            K = tramo(t, 0, 6, 80, 90); n = t % 22; b = curva(n, (0, 0), (4, 1), (8, 0), (12, .8), (16, 0), (22, 0)) * K; return self.P(y=.6 * b, alza=-6 * b, rh=self.cuclillas(.5 * b), lh=self.cuclillas(.5 * b), h=((6 + 14 * b) * K, 14 * onda(t, 88) * K, 0), hd=(.8 * b, -.3 * b), cola=(22 * b, 0))
        return Anim(f, 90)

    def A2(self):       # clavado mirando el agua: cuerpo echado adelante, pico abajo
        def f(t):
            K = tramo(t, 0, 16, 124, 140); g = curva(t, (20, 0), (24, 1), (56, 1), (60, -1), (96, -1), (100, 0)); v = curva(t, (62, 0), (70, 1), (76, .2), (84, 1), (92, 0)); return self.P(alza=(-26 - 6 * v) * K, y=(.3 + .3 * v) * K, h=((30 + 6 * v) * K, 18 * g * K, 14 * g * K), hd=(.4 * v, -.2 * K), rh=self.cuclillas(.4 * K), lh=self.cuclillas(.4 * K), ala=dict(a=6 * v), cola=(8 * K + 12 * v, 0))
        return Anim(f, 140)

    def A3(self):
        return self.atusa(110)

    def A4(self):
        return self.sacude(60, 6.0)

    def A5(self):
        return self.estira_ala(90)

    def A6(self):
        return self.rasca_(90)

    def PICADO(self):   # flecha
        def f(t):
            g = dict(ang=(84, 0, 20)); return self.P(y=-1, alza=-76, h=(52, 0, 0), hd=(0, -.2), ala=dict(a=24 + onda(t, 4), p=.1, y=-30), rh=g, lh=dict(g), cola=(-6, 0))
        return Anim(f, 40, 0)


class DeCueva(Voladora):
    """Salangana y guacharo."""
    abajo = dict(alza=-22, n=40, h=4, y=.8)
    peina = dict(n=(0, 0, 0), h=(44, 78, 10))
    SENTADO = None

    def clic(self, dur, per, abre=20, sube=8):
        """Chasquidos seguidos mientras barre con la cabeza."""
        def f(t):
            K = tramo(t, 0, 8, dur - 10, dur); c = (.5 + .5 * onda(t, per)) * tramo(t, 6, 10, dur - 14, dur - 8); return self.P(alza=sube * K, h=((-10 - 4 * c) * K, 40 * onda(t, dur * .9) * K, 0), jaw=abre * c, ala=dict(a=(6 + 3 * c) * K), cola=(4 * c, 0))
        return Anim(f, dur)

    def A3(self):
        return self.estira_alas(100)

    def A4(self):
        return self.atusa(110)

    def A5(self):
        return self.sacude(60, 7.0)

    def A6(self):       # hecha una bola
        def f(t):
            w = tramo(t, 0, 20, 142, 160); s = onda(t, 40); return self.acurruca(w, t, rh=self.cuclillas(w), lh=self.cuclillas(w), y=(1.2 + .1 * s) * self.q * w, h=(12 * w, 14 * onda(t, 160) * w, 0))
        return Anim(f, 160)


class Salangana(DeCueva):
    tumba = 24
    bate = 50
    arriba = 4

    def PLANEAR(self):  # guadana: alas algo caidas y hacia atras
        def f(t):
            s = onda(t, 80); return self.vuela_(dict(a=(86 + 3 * s, 86 - 3 * s), p=.97, y=-16), y=.1 * s, rol=6 * onda(t, 80), cola=2)
        return Anim(f, 80, 0)

    def A1(self):
        return self.clic(90, 5.0)

    def A2(self):
        return self.grazna(70, 10.0, .8)


class Guacharo(DeCueva):
    tumba = 22
    bate = 46

    def A1(self):       # chillido largo con las alas temblando
        def f(t):
            K = tramo(t, 0, 8, 68, 80); g = tramo(t, 6, 12, 60, 68); v = onda(t, 4) * g; return self.P(alza=10 * K, h=((-20 + 2 * v) * K, 10 * onda(t, 40) * K, 0), jaw=(30 + 5 * v) * g, ala=dict(a=(26 + 5 * v) * K, y=-10 * K), cola=((12 + 4 * v) * K, 0))
        return Anim(f, 80)

    def A2(self):
        return self.clic(110, 6.0, 18)


class Murcielago(Voladora):
    """Murcielagos: aletazo hondo con la mano doblada al subir; colgados, el juego los pone boca abajo."""
    tumba = 44
    bate = 52
    arriba = 2
    recoge_ = 70
    vuelo_y = -1.5
    pata_v = (76, 0, 0)
    abajo = dict(alza=-20, n=40, h=6, y=.6)
    peina = dict(n=(0, 0, 0), h=(48, 70, 10))
    SENTADO = None
    PLANEAR = None
    oye = 1.0

    def oido(self, t, k=1.0):
        a = 14 * onda(t, 13) * k * self.oye; return dict(right_ear=(a, 26 * onda(t, 31) * k, 0), left_ear=(-a, 26 * onda(t, 23) * k, 0))

    def REPOSO(self):
        def f(t):
            s = onda(t, 53.3333); g = 22 * curva(t, (0, 0), (18, 0), (24, 1), (60, 1), (68, -.9), (120, -.9), (128, 0), (160, 0)); k = tramo(t, 30, 34, 50, 56) + tramo(t, 84, 88, 104, 110)
            return self.P(y=.12 * s, h=(2 * s, g, .2 * g), ala=dict(a=1.5 + 1.5 * s), mas=self.oido(t, k))
        return Anim(f, 160, 0)

    def VOLAR(self):
        def f(t):
            u = 2 * math.pi * t / 40.0; w = u + .3 * math.sin(u); b = math.cos(w); sube = max(0.0, -math.sin(w))
            return self.vuela_(dict(a=90 + self.arriba + self.bate * b, p=1 - self.recoge_ * sube / 178.0 + .06 * math.cos(w - .7), y=-14 * math.sin(w)), y=1.0 * math.cos(w + 2.6), alza=5 * math.cos(w + 2.0), h=(-18, 0, 0), cola=10 + 14 * math.cos(w + 1.4))
        return Anim(f, 40, 0)

    def A1(self):       # apunta las orejas a cada ruido, cada una por su lado
        def f(t):
            K = tramo(t, 0, 8, 80, 90); g = curva(t, (8, 0), (12, 1), (36, 1), (41, -1), (70, -1), (78, 0)); return self.P(alza=6 * K, h=(-6 * K, 30 * g, 10 * g), mas=self.oido(t * 1.4, 1.3 * K))
        return Anim(f, 90)

    def A2(self):       # olisquea pegado al suelo
        def f(t):
            K = tramo(t, 0, 12, 86, 100); n = onda(t, 6); s = onda(t, 44) * K; return self.P(**self.baja(K * (.8 + .06 * n), h=(0, 26 * s, 0), mas=self.oido(t, .5 * K)))
        return Anim(f, 100)

    def capa_(self, w, v=0.0):
        """Envuelto en las alas como en una capa."""
        return dict(a=(-4 + v) * w, y=46 * w, x=-10 * w)

    def A3(self):
        def f(t):
            w = tramo(t, 0, 18, 132, 150); s = onda(t, 50); p = tramo(t, 64, 70, 84, 92); return self.P(alza=22 * w, y=(-.2 + .1 * s) * w, h=((14 - 12 * p) * w, 34 * p * onda(t, 24) * w, 0), hd=(.5 * w, 0), ala=self.capa_(w, 1.5 * s), mas=self.oido(t, .5 * p))
        return Anim(f, 150)

    def A4(self):
        return self.estira_ala(100)

    def A5(self):       # se lame un ala desplegada y luego la otra
        def f(t):
            a, b = tramo(t, 2, 14, 42, 52), tramo(t, 48, 60, 88, 98); l = onda(t, 7); return self.P(alza=6 * (a + b), rol=6 * (a - b), h=((26 + 10 * l) * (a + b), 52 * (a - b), 0), jaw=6 * (1 + l) * (a + b), ala=dict(a=(66 * a, 66 * b), p=(.55 * a, .55 * b), y=(26 * a, 26 * b)))
        return Anim(f, 100)

    def A6(self):       # chillidos de ultrasonido
        def f(t):
            K = tramo(t, 0, 6, 60, 70); c = curva(t % 12, (0, 0), (3, 1), (6, .8), (9, 0), (12, 0)) * K; return self.P(alza=10 * K, y=-.2 * c, h=(-16 * K - 6 * c, 18 * onda(t, 70) * K, 0), jaw=34 * c, ala=dict(a=(14 + 8 * c) * K), mas=self.oido(t, .6 * K))
        return Anim(f, 70)

    def V2(self):       # colgado y envuelto: respira, y de vez en cuando se asoma
        def f(t):
            s = onda(t, 80); p = tramo(t, 88, 96, 124, 132); return self.P(alza=30, y=-.3 + .1 * s, h=(16 - 14 * p, 40 * p * onda(t, 40), 0), hd=(.3, 0), ala=self.capa_(1, 1.5 * s), mas=self.oido(t, p), rh=dict(ang=(0, 0, 0)), lh=dict(ang=(0, 0, 0)))
        return Anim(f, 160, 0)

    def ATAQUE(self):
        def f(t):
            c = curva(t, (0, 0), (3, 1), (5, 0)); g = curva(t, (3, 0), (6, 1), (9, .6), (14, 0)); m = max(c, g); return self.P(alza=12 * c - 10 * g, y=-.6 * g, z=-1.2 * g, h=(-16 * c + 10 * g, 0, 0), jaw=40 * g, ala=dict(a=80 * m, p=.6 * m, y=20 * g))
        return Anim(f, 14)


# ---- grupo 12: mamiferos marinos y serpientes
class Cetaceo(Base):
    """Nada ondulando de arriba abajo; la cola va con retraso. Las aletas: ale=(derecha, izquierda) con (subir, adelantar, girar)."""
    SENTADO = G0 = G1 = G2 = G3 = G4 = G5 = G6 = G7 = G8 = None
    golpe = 1.0

    def P(self, ale=None, fin=0, **k):
        mas = dict(k.pop('mas', None) or {})
        if ale:
            for n, s, a in (('right', 1, ale[0]), ('left', -1, ale[1])):
                a = tuple(a) + (0, 0, 0); mas[n + '_fin'] = (a[2], s * a[1], s * a[0])
                if n + '_fin_tip' in self.b.ruta:
                    mas[n + '_fin_tip'] = (0, s * a[1] * .5, s * a[0] * .5)
        if 'tail_fin' in self.b.ruta:
            mas['tail_fin'] = (fin, 0, 0)
        return self.b.pose(mas=mas, **k)

    def REPOSO(self):   # flota
        def f(t):
            s = onda(t, 80); return self.P(y=.5 * s, alza=1.5 * onda(t, 80, .2), cola=(3 * s, 0), cola2=(4 * onda(t, 80, -.12), 0), fin=6 * onda(t, 80, -.25), ale=((5 * s, 0), (5 * s, 0)))
        return Anim(f, 160, 0)

    def NADAR(self):
        def f(t):
            g = self.golpe; s = lambda a: onda(t, 40, a); return self.P(y=-.9 * g * s(.1), alza=3.5 * g * s(.32), h=(4 * g * s(.32), 0, 0), cola=(13 * g * s(0), 0), cola2=(17 * g * s(-.14), 0), fin=26 * g * s(-.3), ale=((6 * s(.1), 4 * s(0)), (6 * s(.1), 4 * s(0))))
        return Anim(f, 40, 0)

    def ATAQUE(self):
        def f(t):
            c = curva(t, (0, 0), (3, 1), (5, 0)); g = curva(t, (3, 0), (7, 1), (9, .8), (14, 0)); return self.P(z=1.5 * c - 4 * g, alza=-5 * c + 6 * g, h=(8 * c - 10 * g, 12 * onda(t, 7) * g, 0), jaw=curva(t, (1, 0), (5, 34), (8, 4), (10, 14), (13, 0)), cola=(14 * c - 12 * g, 0), cola2=(16 * c - 14 * g, 0), fin=-20 * g, ale=((14 * g, -14 * g), (14 * g, -14 * g)))
        return Anim(f, 14)

    # ---- acciones que se reparten
    def planea(self, dur, abre=24):
        """Se deja llevar con las aletas abiertas, meciendose."""
        def f(t):
            K = tramo(t, 0, 24, dur - 24, dur); s = onda(t, dur / 2.0); return self.P(rol=9 * s * K, gui=4 * onda(t, dur / 2.0, .1) * K, alza=4 * K, ale=((abre * K, 10 * K, 6 * s * K), (abre * K, 10 * K, 6 * s * K)), cola=(4 * K, 5 * s * K), cola2=(4 * K, 6 * s * K))
        return Anim(f, dur)

    def eco(self, dur, per=5.0):
        """Chasquidos: barre con la cabeza y le vibra la frente."""
        def f(t):
            K = tramo(t, 0, 12, dur - 14, dur); v = onda(t, per) * tramo(t, 8, 12, dur - 18, dur - 12); return self.P(gui=7 * onda(t, dur * .8) * K, h=((3 + 1.6 * v) * K, 20 * onda(t, dur * .8, -.06) * K, 0), jaw=5 * K + 3 * v, ale=((8 * K, 8 * K), (8 * K, 8 * K)))
        return Anim(f, dur)

    def estira(self, dur):
        """Se arquea entera, bosteza y se afloja."""
        def f(t):
            K = curva(t, (0, 0), (dur * .3, 1), (dur * .62, 1.05), (dur, 0)); m = tramo(t, dur * .2, dur * .36, dur * .56, dur * .7); return self.P(y=-.6 * K, alza=13 * K, h=(-13 * K, 0, 0), jaw=30 * m, cola=(16 * K, 0), cola2=(18 * K, 0), fin=22 * K, ale=((-14 * K, -24 * K), (-14 * K, -24 * K)))
        return Anim(f, dur)

    def balancea(self, dur, g=30):
        def f(t):
            K = tramo(t, 0, 20, dur - 20, dur); s = onda(t, dur / 2.0); return self.P(rol=g * s * K, h=(0, 0, -.3 * g * s * K), ale=((14 * K + 12 * s * K, 0), (14 * K - 12 * s * K, 0)), cola=(0, 8 * s * K), cola2=(0, 8 * onda(t, dur / 2.0, -.1) * K))
        return Anim(f, dur)

    def aletazo(self, dur, per):
        """De lado, levanta una aleta y la deja caer contra el agua una y otra vez."""
        def f(t):
            K = tramo(t, 0, 18, dur - 18, dur); g = curva(t % per / per, (0, 0), (.5, 1), (.68, -.25), (1, 0)) * tramo(t, 14, 20, dur - 24, dur - 16); return self.P(rol=-58 * K, y=-1.0 * K, h=(0, 10 * K, 12 * K), ale=((8 * K, 0), ((20 + 66 * g) * K, 8 * K)), cola=(6 * K, 0))
        return Anim(f, dur)

    def cabecea(self, dur):
        def f(t):
            K = tramo(t, 0, 10, dur - 14, dur); s = onda(t, dur / 4.0); return self.P(alza=6 * s * K, h=(-11 * onda(t, dur / 4.0, .1) * K, 0, 0), cola=(-7 * s * K, 0), cola2=(-8 * onda(t, dur / 4.0, -.12) * K, 0), fin=-10 * s * K, jaw=6 * K)
        return Anim(f, dur)

    def salto(self, dur, giro=70):
        """Fuera del agua: arco, se tuerce en el aire y cae de lado."""
        def f(t):
            u = t / float(dur); K = tramo(t, 0, 5, dur - 7, dur); p = curva(u, (0, 0), (.18, 44), (.5, 4), (.85, -36), (1, 0)); return self.P(alza=p, rol=giro * suave(u, .25, .75) * K, h=(-10 * math.cos(math.pi * u) * K, 0, 0), cola=(-16 * K + 26 * suave(u, .4, .9) * K, 0), cola2=(-18 * K + 30 * suave(u, .4, .9) * K, 0), fin=-14 * K, ale=((40 * K, 16 * K), (40 * K, 16 * K)))
        return Anim(f, dur)

    def coletazo(self, dur, veces=1):
        """Cabeza abajo, cola en alto y zas."""
        def f(t):
            K = tramo(t, 0, dur * .25, dur * .8, dur); p = dur * .75 / veces; g = curva((t - dur * .12) % p / p, (0, 0), (.45, 1), (.62, -.5), (1, 0)) * tramo(t, dur * .12, dur * .2, dur * .78, dur * .88); return self.P(alza=-30 * K, y=1.5 * K, h=(12 * K, 0, 0), cola=((10 + 22 * g) * K, 0), cola2=((8 + 34 * g) * K, 0), fin=34 * g, ale=((20 * K, -10 * K), (20 * K, -10 * K)))
        return Anim(f, dur)


class Orca(Cetaceo):
    def A1(self):
        return self.planea(160)

    def A2(self):       # barre el fondo con la cabeza de lado a lado
        def f(t):
            K = tramo(t, 0, 14, 104, 120); s = onda(t, 60) * K; return self.P(alza=-10 * K, gui=9 * s, h=(8 * K, 24 * onda(t, 60, -.05) * K, 6 * s), jaw=5 * K, cola=(6 * K, -10 * s), cola2=(0, -13 * onda(t, 60, -.12) * K), ale=((10 * K, 12 * s), (10 * K, -12 * s)))
        return Anim(f, 120)

    def A3(self):
        return self.eco(100)

    def A4(self):
        return self.aletazo(90, 18.0)

    def A5(self):
        return self.balancea(140, 40)

    def A6(self):
        return self.estira(110)

    def E0(self):
        return self.salto(40)

    def E1(self):       # se pone de pie en el agua y mira alrededor
        def f(t):
            K = tramo(t, 0, 14, 46, 60); g = onda(t, 46) * tramo(t, 12, 18, 42, 50); return self.P(alza=76 * K, y=-3 * K, gui=16 * g, h=(28 * K, 14 * g, 0), jaw=5 * K, ale=((26 * K + 8 * onda(t, 12) * K, 10 * K), (26 * K - 8 * onda(t, 12) * K, 10 * K)), cola=(-8 * K + 8 * onda(t, 10) * K, 0), cola2=(10 * onda(t, 10, -.15) * K, 0), fin=16 * onda(t, 10, -.3) * K)
        return Anim(f, 60)

    def E2(self):
        return self.coletazo(30)


class Ballena(Cetaceo):
    golpe = .8

    def A1(self):
        return self.planea(170, 20)

    def A2(self):
        return self.aletazo(120, 28.0)

    def A3(self):       # vuelta entera, despacio
        def f(t):
            g = 360 * suave(t, 6, 154); K = tramo(t, 0, 20, 140, 160); return self.P(rol=g, ale=((24 * K, 0), (24 * K, 0)), cola=(5 * K, 0))
        return Anim(f, 160)

    def A4(self):
        return self.estira(130)

    def A5(self):
        return self.cabecea(110)

    def A6(self):       # bocanada: abre la papada, se hincha y filtra
        def f(t):
            K = tramo(t, 0, 10, 84, 100); m = curva(t, (0, 0), (16, 30), (40, 32), (54, 6), (84, 4), (100, 0)); p = tramo(t, 40, 54, 76, 96); return self.P(alza=7 * tramo(t, 4, 20, 44, 60), h=(-9 * tramo(t, 4, 20, 44, 58), 0, 0), jaw=m + 1.5 * onda(t, 8) * p, ale=((14 * K, 12 * K), (14 * K, 12 * K)), cola=(-6 * K, 0))
        return Anim(f, 100)

    def E0(self):
        return self.salto(40, 95)

    def E1(self):       # canta colgada cabeza abajo
        def f(t):
            K = tramo(t, 0, 20, 80, 100); s = onda(t, 25); return self.P(alza=-24 * K, h=((10 + 2 * s) * K, 0, 0), jaw=(3 + 2 * s) * K, ale=(((18 + 6 * s) * K, 8 * K), ((18 + 6 * s) * K, 8 * K)), cola=(8 * K, 5 * onda(t, 50) * K), cola2=(8 * K, 5 * onda(t, 50, -.1) * K))
        return Anim(f, 100)

    def E2(self):
        return self.coletazo(60, 2)


class Narval(Cetaceo):
    def A1(self):
        return self.planea(150)

    def A2(self):       # esgrima con el aire
        def f(t):
            K = tramo(t, 0, 10, 96, 110); a = onda(t, 18) * K; b = curva(t % 36, (0, 0), (10, -.6), (15, 1), (20, .7), (30, 0), (36, 0)) * K; return self.P(z=-2.2 * b, alza=6 * K, gui=5 * a, h=(-10 * K + 14 * abs(a), 20 * a, 12 * a), ale=((12 * K + 8 * a, 0), (12 * K - 8 * a, 0)), cola=(0, -9 * a), cola2=(0, -11 * onda(t, 18, -.12) * K))
        return Anim(f, 110)

    def A3(self):
        return self.eco(100)

    def A4(self):
        return self.estira(110)

    def A5(self):
        return self.balancea(140, 45)

    def A6(self):
        return self.cabecea(100)

    def E0(self):
        return self.salto(40)

    def E1(self):       # voltereta sobre si mismo
        def f(t):
            K = tramo(t, 0, 8, 40, 50); return self.P(rol=360 * suave(t, 3, 47), ale=((20 * K, 0), (20 * K, 0)))
        return Anim(f, 50)

    def E2(self):       # cruza el colmillo con otro
        def f(t):
            K = tramo(t, 0, 9, 40, 50); a = onda(t, 12) * K; return self.P(alza=16 * K, z=-1.5 * abs(a), h=(-14 * K, 16 * a, 9 * a), ale=((18 * K, 8 * a), (18 * K, -8 * a)), cola=(-8 * K, -6 * a))
        return Anim(f, 50)

    def ATAQUE(self):   # estocada
        def f(t):
            c = curva(t, (0, 0), (3, 1), (5, 0)); g = curva(t, (3, 0), (6, 1), (9, .8), (14, 0)); return self.P(z=2.5 * c - 5.5 * g, alza=-6 * c + 8 * g, h=(10 * c - 8 * g, 0, 0), cola=(16 * c - 12 * g, 0), cola2=(16 * c - 12 * g, 0), ale=((16 * g, -20 * g), (16 * g, -20 * g)))
        return Anim(f, 14)


class Manati(Cetaceo):
    golpe = .75

    def A1(self):       # pasta: mastica y se lleva la comida a la boca con las aletas
        def f(t):
            K = tramo(t, 0, 20, 130, 150); m = max(0, onda(t, 9)) * K; a = onda(t, 36) * K; return self.P(alza=-14 * K, y=1.0 * K, h=((16 + 3 * m) * K, 9 * onda(t, 75) * K, 0), jaw=13 * m, ale=((-6 * K + 10 * a, -46 * K - 10 * a), (-6 * K - 10 * a, -46 * K + 10 * a)), cola=(8 * K, 0))
        return Anim(f, 150)

    def A2(self):       # sube el morro a respirar
        def f(t):
            K = tramo(t, 0, 24, 92, 120); b = tramo(t, 36, 46, 62, 74); return self.P(alza=26 * K, y=-2.2 * K, h=((-14 - 8 * b) * K, 0, 0), jaw=8 * b, ale=((22 * K, 6 * K), (22 * K, 6 * K)), cola=(-10 * K + 5 * onda(t, 24) * K, 0), fin=9 * onda(t, 24, -.2) * K)
        return Anim(f, 120)

    def A3(self):
        return self.estira(110)

    def A4(self):       # rueda entera
        def f(t):
            K = tramo(t, 0, 16, 114, 130); return self.P(rol=360 * suave(t, 6, 124), ale=((16 * K, 0), (16 * K, 0)), h=(-5 * K, 0, 0))
        return Anim(f, 130)

    def A5(self):       # siesta: se deja caer con la barriga abajo y la cola colgando
        def f(t):
            K = tramo(t, 0, 26, 134, 160); s = onda(t, 54); return self.P(y=(1.5 + .3 * s) * K, alza=(-5 + 1.2 * s) * K, h=(10 * K, 0, 0), ale=((-14 * K, -8 * K), (-14 * K, -8 * K)), cola=(-9 * K + 1.5 * s * K, 0), cola2=(-9 * K, 0))
        return Anim(f, 160)

    def A6(self):       # se rasca la barriga con una aleta
        def f(t):
            K = tramo(t, 0, 14, 84, 100); r = onda(t, 9) * tramo(t, 12, 18, 80, 88); return self.P(rol=24 * K, h=(5 * K, 14 * K, 8 * K), ale=((14 * K, 0), ((-34 + 14 * r) * K, (-34 + 12 * r) * K)), cola=(4 * K, 6 * K))
        return Anim(f, 100)

    ATAQUE = None


class Ofidio(Base):
    """Serpientes: cadena n3-n2-n1-body-s1..sN. El juego pone la onda al reptar; aqui van las posturas."""
    SENTADO = G0 = G1 = G2 = G3 = G4 = G5 = G6 = G7 = G8 = None
    largo = 3.5
    ancho = 4.2

    def __init__(self, raiz):
        Base.__init__(self, raiz); self.N = sum(1 for n in self.b.ruta if n[0] == 's' and n[1:].isdigit())

    def S(self, fr=None, at=None, sube=None, capucha=0, **k):
        """fr: [(levantar, girar, ladear)] de n1, n2, n3 y cabeza; at: giros de s1..sN; sube: {n: grados} que levanta un tramo de la cola."""
        mas = dict(k.pop('mas', None) or {})
        for n, v in zip(('n1', 'n2', 'n3'), fr or ()):
            v = tuple(v) + (0, 0, 0); mas[n] = (-v[0], v[1], v[2])
        if fr and len(fr) > 3:
            v = tuple(fr[3]) + (0, 0, 0); k['h'] = (-v[0], v[1], v[2])
        for i, g in enumerate(at or ()):
            mas['s%d' % (i + 1)] = (0, g, 0)
        for i, g in (sube or {}).items():
            i = i if i > 0 else self.N + 1 + i; a = mas.get('s%d' % i, (0, 0, 0)); mas['s%d' % i] = (a[0] + g, a[1], a[2])
        if capucha:
            for q in ('2', '3'):
                if 'right_hood' + q in self.b.ruta:
                    mas['right_hood' + q] = (0, 0, 78 * capucha); mas['left_hood' + q] = (0, 0, -78 * capucha)
        return self.b.pose(mas=mas, **k)

    def olas(self, A, fase, k=.8, cab=.3):
        """Curva en S: devuelve (giro del cuerpo, giros de delante, giros de la cola)."""
        th = [A * min(1.0, .45 + .18 * j) * math.sin(fase - k * j) for j in range(self.N + 5)]
        return th[4], [th[3] - th[4], th[2] - th[3], th[1] - th[2], cab * th[0] - th[1]], [th[j] - th[j - 1] for j in range(5, self.N + 5)]

    def junta(self, w, a, b):
        return [x + (y - x) * w for x, y in zip(a, b)]

    def espiral(self, r0=None, paso=None, sentido=1):
        """Giros de s1..sN para enroscarse de dentro afuera."""
        r0 = r0 or self.ancho * .95; paso = paso or self.ancho * 1.18; g, out = 0.0, []
        for i in range(self.N):
            r = r0 + paso * g / (2 * math.pi); d = 2 * math.asin(min(.95, self.largo / (2 * r))); g += d; out.append(sentido * d / RAD)
        return out

    def REPOSO(self):   # curvada en S; la cabeza prueba el aire
        def f(t):
            g, a, s = self.olas(34 + 2 * onda(t, 160), .5 + .18 * onda(t, 160)); u = 3 + 5 * tramo(t, 60, 74, 110, 126); return self.S([(u, a[0]), (0, a[1]), (-u * .3, a[2]), (-u * .6, a[3] + 16 * onda(t, 160) * tramo(t, 56, 70, 114, 130))], s, gui=g)
        return Anim(f, 160, 0)

    def alto(self, K, g=0.0, l=0.0, c=0.0):
        """Tercio delantero levantado: K cuanto, g mira a un lado, l ladea, c capucha."""
        return [(42 * K, g * .3), (34 * K, g * .3), (-14 * K, g * .2), (-58 * K, g * .4, l)]

    def erguida(self, dur, K0=1.0):
        def f(t):
            K = tramo(t, 0, 18, dur - 18, dur); g, a, s = self.olas(34, .5); m = 34 * curva(t, (18, 0), (28, 1), (dur * .42, 1), (dur * .52, -1), (dur * .8, -1), (dur * .9, 0)); q = self.alto(K * K0, m * K)
            return self.S([(u[0], u[1] + b * (1 - K)) + tuple(u[2:]) for u, b in zip(q, a)], s, gui=g)
        return Anim(f, dur)

    def otear(self, dur):
        def f(t):
            K = tramo(t, 0, 12, dur - 14, dur); g, a, s = self.olas(34, .5); m = 30 * onda(t, dur * .62) * K; return self.S([(20 * K, a[0] + m * .4), (6 * K, a[1] + m * .3), (-8 * K, a[2] + m * .3), (-16 * K, a[3] + m * .5)], s, gui=g)
        return Anim(f, dur)

    def bosteza(self, dur):
        def f(t):
            K = tramo(t, 0, 10, dur - 10, dur); g, a, s = self.olas(34, .5); m = curva(t, (4, 0), (dur * .4, 1), (dur * .62, 1), (dur * .74, 0)); z = onda(t, 6) * tramo(t, dur * .72, dur * .76, dur * .88, dur * .94); return self.S([(18 * K, a[0]), (4 * K, a[1]), (-4 * K, a[2]), ((-12 + 26 * m) * K, a[3] * (1 - K) + 10 * z, 8 * z)], s, gui=g, jaw=62 * m + 8 * abs(z))
        return Anim(f, dur)

    def ondula(self, dur):
        def f(t):
            K = tramo(t, 0, 14, dur - 14, dur); g, a, s = self.olas(34 + 16 * K, .5 + 2 * math.pi * 2 * suave(t, 0, dur)); return self.S([(0, v) for v in a], s, gui=g)
        return Anim(f, dur)

    def ATAQUE(self):   # se encoge en zigzag y sale disparada
        def f(t):
            c = curva(t, (0, 0), (4, 1), (6, 0)); g = curva(t, (4, 0), (6.5, 1), (9, .85), (14, 0)); q = self.largo
            return self.S([(14 * c + 10 * g, 34 * c), (10 * c - 4 * g, -66 * c), (-6 * c - 2 * g, 62 * c), (-12 * c + 16 * g, -30 * c)], [0] * self.N, z=(.6 * c - 1.7 * g) * q, jaw=74 * curva(t, (3, 0), (6, 1), (8, .9), (10, .1), (14, 0)))
        return Anim(f, 14)

    def rollo(self, dur=None, alto_=1.0, bucle=None):
        """Enroscada, con la cabeza en el centro."""
        esp = self.espiral()

        def f(t):
            K = suave(t, 0, 26) if bucle is not None else tramo(t, 0, 30, dur - 30, dur); p = max(0, t - 30); g, a, s = self.olas(34, .5); m = 14 * onda(p, 80) * K; q = [(36 * alto_ * K, 24 * K), (14 * alto_ * K, 34 * K), (-26 * alto_ * K, 34 * K + m * .4), (-24 * alto_ * K, 10 * K + m)]
            return self.S([(u[0] + .8 * onda(p, 40) * K, u[1] + b * (1 - K)) for u, b in zip(q, a)], self.junta(K, s, esp), gui=g * (1 - K))
        return Anim(f, dur, bucle)


class Serpiente(Ofidio):
    def V1(self):       # enroscada, cuello en S y maraca a todo trapo
        esp = self.espiral()

        def f(t):
            v = onda(t, 2.5); s = onda(t, 20); return self.S([(56, 34 + 3 * s), (28, -52), (-28, 36 + 2 * s), (-48 + 2 * s, -18)], esp, sube={-1: 40, 0: 34}, jaw=9 + 2 * s, mas=dict(rattle=(26, 24 * v, 0)))
        return Anim(f, 20, 0)

    def A1(self):
        return self.erguida(130, .85)

    def A2(self):       # avisa: cola en alto y cascabel
        def f(t):
            K = tramo(t, 0, 10, 58, 70); v = onda(t, 2.6) * K; g, a, s = self.olas(34, .5); return self.S([(26 * K, a[0]), (10 * K, a[1]), (-12 * K, a[2]), (-20 * K, a[3])], s, sube={-2: 14 * K, -1: 34 * K, 0: 30 * K}, gui=g, mas=dict(rattle=(16 * K, 26 * v, 0)))
        return Anim(f, 70)

    def A3(self):
        return self.otear(110)

    def A4(self):
        return self.bosteza(60)

    def A5(self):
        return self.ondula(100)


class Anaconda(Ofidio):
    largo = 5.25
    ancho = 7.4

    def V1(self):       # estruja: el rollo aprieta y afloja
        def f(t):
            s = onda(t, 40); e = self.espiral(self.ancho * (.92 - .07 * s), self.ancho * (1.12 - .06 * s)); return self.S([(32, 30), (14, -44), (-20, 30 + 3 * s), (-22 + 3 * s, -16)], e, jaw=12 + 3 * s)
        return Anim(f, 40, 0)

    def NADAR(self):    # cabeza fuera del agua
        def f(t):
            s = onda(t, 40); return self.S([(9 + s, 0), (3, 0), (-2, 0), (-8 - s, 4 * s)], [0] * self.N, y=.4 * s, sube={2: -2, 6: 2})
        return Anim(f, 40, 0)

    def A1(self):
        return self.erguida(140, .7)

    def A2(self):
        return self.otear(120)

    def A3(self):
        return self.bosteza(70)

    def A4(self):
        return self.ondula(120)

    def A5(self):
        return self.rollo(160, .7)


class Cobra(Ofidio):
    largo = 4.0
    ancho = 3.7

    def alza_(self, K, g, l, s, a, **k):
        q = [(48 * K, g * .3, l * .3), (40 * K, g * .3, l * .3), (-8 * K, g * .2, l * .2), (-78 * K, g * .3, -l * .5)]; return self.S([(u[0], u[1] + b * (1 - K), u[2]) for u, b in zip(q, a)], s, capucha=K, **k)

    def V1(self):       # alzada, capucha abierta, meciendose
        def f(t):
            s = onda(t, 80); g, a, c = self.olas(34, .5); return self.alza_(1, 14 * s, 9 * s, c, a, gui=g * .4, jaw=4 + 3 * onda(t, 40))
        return Anim(f, 80, 0)

    def A1(self):
        def f(t):
            K = tramo(t, 0, 20, 128, 150); g, a, c = self.olas(34, .5); return self.alza_(K, 20 * onda(t, 75) * K, 0, c, a, gui=g)
        return Anim(f, 150)

    def A2(self):       # el baile: se mece a los lados y hace un ocho con la cabeza
        def f(t):
            K = tramo(t, 0, 20, 148, 170); s, d = onda(t, 42.5), onda(t, 21.25); g, a, c = self.olas(34, .5 + .25 * s * K); return self.alza_(K, 26 * s * K, 24 * s * K, c, a, gui=g, y=.4 * abs(d) * K)
        return Anim(f, 170)

    def A3(self):
        return self.otear(110)

    def A4(self):
        return self.bosteza(60)

    def A5(self):
        return self.ondula(100)

    def ATAQUE1(self):  # desde lo alto, cae hacia delante como un latigo
        def f(t):
            c = curva(t, (0, 0), (4, 1), (6, 0)); g = curva(t, (4, 0), (6.5, 1), (9, .8), (14, 0)); return self.S([(14 * c - 30 * g, 0), (12 * c - 24 * g, 0), (4 * c - 10 * g, 0), (-22 * c + 62 * g, 0)], None, z=-3 * g, jaw=70 * curva(t, (3, 0), (6, 1), (8, .9), (10, .1), (14, 0)))
        return Anim(f, 14)


# ---- grupo 13: erizo, bichos de cueva y playa, cefalopodos y medusa
class Erizo(Base):
    """V1 hecho bola y V2 dormido: el juego cambia el cuerpo por la pieza 'ball'."""
    morro = 23.5
    calma = .9
    cola_suelo = (0, 0)
    ATAQUE = G7 = None

    def SENTADO(self):
        def f(t):
            return self.echado(min(t, 26), respira=t > 26, h=(-6 * suave(t, 10, 30), 10 * onda(max(0, t - 30), 150) * suave(t, 26, 40), 0))
        return Anim(f, 180, 30)

    def A1(self):       # olfatea: el hocico barre el suelo a sacudidas
        def f(t):
            k = tramo(t, 0, 9, 39, 48); w = tramo(t, 7, 11, 36, 41); return self.P(**self.baja(k * (.9 + .07 * onda(t, 5) * w), h=(0, 22 * onda(t, 24) * w, 0), x=.3 * onda(t, 24) * w))
        return Anim(f, 48)

    def A2(self):       # escarba con las dos manos, el culo en pompa
        def f(t):
            K = tramo(t, 0, 10, 58, 70); u = 2 * math.pi * t / 6.0; w = tramo(t, 7, 11, 56, 60); m = lambda a: dict(ang=((-34 + 30 * math.cos(a)) * w, (30 + 30 * math.sin(a)) * w, 10 * w), y=.4 * w) if w > .01 else {}
            return self.P(alza=-15 * K, y=.7 * K, rol=2.5 * math.sin(u) * w, h=((18 + 3 * math.sin(2 * u)) * K, 9 * onda(t, 34) * w, 0), rf=m(u), lf=m(u + math.pi))
        return Anim(f, 70)

    def A3(self):       # se unta las puas de saliva, retorciendose hacia un lado y el otro
        def f(t):
            K = tramo(t, 0, 12, 88, 100); s = curva(t, (0, 1), (42, 1), (54, -1), (100, -1)); r = onda(t, 7) * tramo(t, 12, 16, 84, 90) * abs(s); return self.P(gui=16 * s * K, rol=9 * s * K, y=.3 * K, h=((-14 + 13 * r) * K, 62 * s * K, -16 * s * K), jaw=(12 + 10 * r) * K, hd=(-.4 * K, .3 * K))
        return Anim(f, 100)

    def A4(self):       # resopla: se encoge, baja la frente de puas y pega saltitos
        def f(t):
            K = tramo(t, 0, 4, 30, 40); b = max(0, onda(t, 8)) * tramo(t, 3, 6, 28, 32); return self.P(y=(.9 - 1.3 * b) * K, alza=-7 * K, h=((30 - 6 * b) * K, 0, 0), hd=(.6 * K, 1.0 * K), rol=1.5 * onda(t, 4) * K, jaw=9 * b)
        return Anim(f, 40)

    def V1(self):       # bola: tiembla
        def f(t):
            m = self.P(suelo=.8, h=(66, 0, 0), hd=(1.5, 1.5)); m['ball'] = np.array([.08 * onda(t, 4), 0, 0, 1.2 * onda(t, 40) * RAD, 0, 1.6 * onda(t, 4) * RAD]); return m
        return Anim(f, 40, 0)

    def V2(self):       # dormido: la bola respira y a veces el hocico olfatea en suenos
        def f(t):
            s = onda(t, 80); n = onda(t, 6) * tramo(t, 100, 106, 128, 134); m = self.P(suelo=.8, h=(66, 0, 0), hd=(1.5, 1.5)); m['ball'] = np.array([0, -.12 * s, 0, 3 * s * RAD, 0, 2 * onda(t, 160) * RAD]); m['ball/snout'] = np.array([0, .1 * n, 0, 8 * n * RAD, 0, 0]); return m
        return Anim(f, 160, 0)


class Cecilia(Ofidio):
    largo = 2.6
    ancho = 3.3

    def A1(self):       # la punta de la cola tiembla en alto
        def f(t):
            K = tramo(t, 0, 12, 86, 100); g, a, s = self.olas(34, .5); v = onda(t, 5) * K; s[-1] += 24 * v; s[-2] += 14 * v; return self.S([(0, u) for u in a], s, sube={-2: 10 * K, -1: 18 * K, 0: 16 * K}, gui=g)
        return Anim(f, 100)

    def A2(self):       # cabecea
        def f(t):
            K = tramo(t, 0, 10, 88, 100); g, a, s = self.olas(34, .5); b = .5 - .5 * math.cos(2 * math.pi * t / 25.0); return self.S([(16 * b * K, a[0]), (10 * b * K, a[1]), (-6 * b * K, a[2]), (-14 * b * K, a[3])], s, gui=g)
        return Anim(f, 100)

    def A3(self):
        return self.otear(110)

    def A4(self):       # se frota la cara contra el costado
        def f(t):
            K = tramo(t, 0, 18, 82, 100); g, a, s = self.olas(34, .5); r = onda(t, 12) * tramo(t, 16, 22, 76, 82); return self.S([(4 * K, a[0] * (1 - K) + 52 * K), (0, a[1] * (1 - K) + 56 * K), (0, a[2] * (1 - K) + (46 + 6 * r) * K), (-4 * K, a[3] * (1 - K) + (20 + 10 * r) * K, 22 * r)], s, gui=g)
        return Anim(f, 100)

    def A5(self):       # se estira como una vara y bosteza
        def f(t):
            K = curva(t, (0, 0), (30, 1), (74, 1), (110, 0)); m = tramo(t, 34, 46, 62, 74); g, a, s = self.olas(34 * (1 - K), .5); return self.S([(5 * K, a[0]), (0, a[1]), (0, a[2]), (14 * m, a[3])], s, gui=g, jaw=44 * m, z=-.4 * K)
        return Anim(f, 110)

    def A6(self):
        return self.rollo(140, .35)


class CulebraCuevas(Cecilia):
    largo = 3.2
    ancho = 3.0


class CiempiesGigante(Ofidio):
    largo = 3.0
    ancho = 6.2

    def REPOSO(self):
        def f(t):
            g, a, s = self.olas(20 + 2 * onda(t, 160), .5 + .2 * onda(t, 160)); return self.S([(0, u) for u in a[:3]] + [(0, a[3] + 14 * onda(t, 80) * tramo(t, 40, 50, 100, 112))], s, gui=g)
        return Anim(f, 160, 0)

    def A1(self):       # explora con las antenas
        def f(t):
            K = tramo(t, 0, 10, 88, 100); g, a, s = self.olas(20, .5); q = lambda p, d: ((-18 + 26 * onda(t, p)) * K, d * (14 + 24 * onda(t, p, .25)) * K, 0)
            return self.S([(9 * K, a[0]), (4 * K, a[1]), (-3 * K, a[2]), (-6 * K, a[3] + 18 * onda(t, 60) * K)], s, gui=g, mas=dict(right_antenna=q(17, 1), left_antenna=q(21, -1), right_antenna_tip=(16 * onda(t, 17, -.2) * K, 0, 0), left_antenna_tip=(16 * onda(t, 21, -.2) * K, 0, 0)))
        return Anim(f, 100)

    def A2(self):
        return self.ondula(110)

    def A3(self):
        return self.rollo(120, .5)

    def A4(self):       # se pasa las patas por la boca, una a una
        def f(t):
            K = tramo(t, 0, 16, 84, 100); g, a, s = self.olas(20, .5); r = onda(t, 9) * tramo(t, 14, 20, 78, 84); mas = {}
            for n, d in (('leg_l_n1', 1), ('leg_l_n2', .7)):
                mas[n] = (0, 40 * d * K, 0); mas['fem_' + n[4:]] = (0, 0, (-34 + 12 * r) * d * K); mas['tib_' + n[4:]] = (0, 0, (26 + 18 * r) * d * K)
            return self.S([(5 * K, a[0] - 16 * K), (2 * K, a[1] - 26 * K), (0, a[2] - 34 * K), (-10 * K, a[3] - (34 + 6 * r) * K, 14 * K)], s, gui=g, mas=mas)
        return Anim(f, 100)

    def A5(self):       # se alza con las patas de delante al aire
        def f(t):
            K = tramo(t, 0, 14, 94, 110); g, a, s = self.olas(20, .5); m = 30 * onda(t, 70) * K; mas = {}
            for k, n in enumerate(('n1', 'n2', 'n3')):
                for l, d in (('r', 1), ('l', -1)):
                    v = onda(t, 14, .15 * k + (.5 if l == 'l' else 0)); mas['fem_%s_%s' % (l, n)] = (0, 0, d * (16 + 12 * v) * K); mas['tib_%s_%s' % (l, n)] = (0, 0, d * -14 * K)
            return self.S([(34 * K, a[0] + m * .2), (26 * K, a[1] + m * .3), (-18 * K, a[2] + m * .2), (-34 * K, a[3] + m * .4)], s, gui=g, mas=mas)
        return Anim(f, 110)

    def A6(self):       # se aplasta contra el suelo, patas abiertas
        def f(t):
            K = tramo(t, 0, 20, 120, 140); g, a, s = self.olas(20 + 10 * K, .5); mas = {}
            for n in ['n1', 'n2', 'n3', 'body'] + ['s%d' % (i + 1) for i in range(self.N)]:
                for l, d in (('r', 1), ('l', -1)):
                    mas['fem_%s_%s' % (l, n)] = (0, 0, -d * 14 * K); mas['tib_%s_%s' % (l, n)] = (0, 0, d * 22 * K)
            mas['right_antenna'] = (26 * K, 0, 0); mas['left_antenna'] = (26 * K, 0, 0); return self.S([(0, u) for u in a], s, gui=g, y=(.55 + .05 * onda(t, 60)) * K, mas=mas)
        return Anim(f, 140)

    def ATAQUE(self):
        def f(t):
            c = curva(t, (0, 0), (4, 1), (6, 0)); g = curva(t, (4, 0), (6.5, 1), (9, .85), (14, 0)); q = 30 * curva(t, (2, 0), (5, 1), (7, -.3), (10, .4), (14, 0)); return self.S([(18 * c + 8 * g, 0), (18 * c - 2 * g, 0), (-8 * c - 4 * g, 0), (-18 * c + 8 * g, 0)], [0] * self.N, z=1.0 * c - 4.0 * g, mas=dict(right_fang=(0, q, 0), left_fang=(0, -q, 0)))
        return Anim(f, 14)


class Artropodo(Base):
    """Bichos con patas de tres piezas (leg_, fem_, tib_ + lado + numero). Los pies se quedan clavados aunque el cuerpo se mueva.
    pies: {'l0': (dx, dy, dz)} mueve la punta respecto a su sitio (dy negativo la levanta); con ('ang', a, b, c) suma giros a mano."""
    SENTADO = G2 = G4 = G5 = G6 = G7 = G8 = None
    mano_ = 0

    def __init__(self, raiz):
        Base.__init__(self, raiz); b = self.b; self.zancas = {}
        for n in b.ruta:
            if n.startswith('leg_') and n[4] in 'rl' and n[5:].isdigit():
                k = n[4:]; s = 1 if k[0] == 'l' else -1; leg, fem, tib = (b.p[b.ruta[p + k]] for p in ('leg_', 'fem_', 'tib_')); L = lambda c: c.tam[0]
                giro, sube = -s * leg.rot[1], -s * fem.rot[2]; baja = s * tib.rot[2] - sube; a = abs(tib.pivote[0]); c = max(tib.cajas, key=lambda c: c.tam[0]); d = max(abs(c.origen[0]), abs(c.origen[0] + c.tam[0]))
                rho = a * math.cos(sube) + d * math.cos(baja); y = -a * math.sin(sube) + d * math.sin(baja); h = np.array(leg.pivote, float)
                self.zancas[k] = dict(s=s, giro=giro, sube=sube, baja=baja, a=a, d=d, h=h, f=h + np.array([s * rho * math.cos(giro), y, rho * math.sin(giro)]))
        self.pares = max(int(k[1:]) for k in self.zancas) + 1

    def P(self, pies=None, **k):
        mas = dict(k.pop('mas', None) or {}); pies = pies or {}; d = np.array([k.get('x', 0), k.get('y', 0), k.get('z', 0)], float); R = _rot(-k.get('alza', 0) * RAD, k.get('gui', 0) * RAD, k.get('rol', 0) * RAD)
        for n, z in self.zancas.items():
            p = pies.get(n, (0, 0, 0)); s = z['s']
            if p[0] == 'ang':
                mas['leg_' + n] = (0, -s * p[1], 0); mas['fem_' + n] = (0, 0, -s * p[2]); mas['tib_' + n] = (0, 0, s * (p[2] + p[3])); continue
            v = R.T @ (z['f'] + np.array([s * p[0], p[1], p[2]]) - d) - z['h']; rho = max(.2, math.hypot(v[0], v[2])); g = math.atan2(v[2], s * v[0]); D = math.hypot(rho, v[1]); tope = (z['a'] + z['d']) * .999
            if D > tope:
                rho *= tope / D; v = v * tope / D; D = tope
            A = math.acos(max(-1, min(1, (z['a'] ** 2 + D * D - z['d'] ** 2) / (2 * z['a'] * D)))); al = A - math.atan2(v[1], rho); be = math.atan2(v[1] + z['a'] * math.sin(al), rho - z['a'] * math.cos(al))
            if be < -math.pi / 2:
                be += 2 * math.pi
            mas['leg_' + n] = (0, -s * (g - z['giro']) / RAD, 0); mas['fem_' + n] = (0, 0, -s * (al - z['sube']) / RAD); mas['tib_' + n] = (0, 0, s * (al + be - z['sube'] - z['baja']) / RAD)
        return self.b.pose(mas=mas, **k)

    def brazos(self, d=None, i=None, sube_pinza=False):
        """Pinzas: cada una (abrir brazo, levantar, girar mano, abrir pinza)."""
        m = {}
        for l, s, a in (('right', 1, d), ('left', -1, i)):
            if a:
                a = tuple(a) + (0,) * (4 - len(a)); m[l + '_claw'] = (-a[1], s * a[0], 0); m[l + '_hand'] = (0, s * a[2], 0); m[l + '_pincer'] = (-a[3], 0, 0) if sube_pinza else (0, s * a[3], 0)
        return m

    def adorno(self, t, k=1.0):
        """Lo que se mueve solo en reposo (cola, antenas...)."""
        return {}

    def REPOSO(self):
        def f(t):
            s = onda(t, 80); return self.P(y=.12 * s, x=.2 * onda(t, 160), rol=.8 * onda(t, 160), mas=self.adorno(t))
        return Anim(f, 160, 0)

    def NADAR(self):    # patalea
        def f(t):
            u = 2 * math.pi * t / 20.0; pies = {n: ('ang', 16 * math.sin(u + 1.6 * int(n[1:]) + (math.pi if n[0] == 'l' else 0)), 10 + 14 * math.cos(u + 1.6 * int(n[1:]) + (math.pi if n[0] == 'l' else 0)), -26) for n in self.zancas}; return self.P(pies=pies, y=.4 * math.sin(u), rol=3 * math.sin(u), alza=4, mas=self.adorno(t * 2))
        return Anim(f, 20, 0)

    def G0(self):       # se agacha, mide y se levanta mas de la cuenta
        def f(t):
            k = curva(t, (0, 0), (14, 1), (34, 1), (46, -.8), (66, -.7), (84, 0)); return self.P(y=.7 * k, gui=9 * onda(t, 42) * tramo(t, 6, 14, 66, 80), mas=self.adorno(t))
        return Anim(f, 84)

    def G1(self):       # cambia el peso de unas patas a otras
        def f(t):
            K = tramo(t, 0, 8, 60, 72); s = onda(t, 24) * K; q = max(0, s), max(0, -s); return self.P(x=.5 * s, rol=3 * s, pies={'l1': (0, -1.1 * q[0], 0), 'r1': (0, -1.1 * q[1], 0)}, mas=self.adorno(t))
        return Anim(f, 72)

    def G3(self):       # escalofrio
        def f(t):
            w = tramo(t, 2, 6, 28, 38); return self.P(y=.3 * w, rol=4 * onda(t, 5) * w, gui=3 * onda(t, 5, .2) * w, mas=self.adorno(t, 1 + w))
        return Anim(f, 40)

    def frente(self, dur, per=16.0):
        """Tantea el aire con las dos patas de delante, por turnos."""
        def f(t):
            K = tramo(t, 0, 12, dur - 14, dur); a, b = onda(t, per) * K, onda(t, per, .5) * K; return self.P(alza=7 * K, z=.6 * K, pies={'r0': (1.2 * K, (-3.6 - 2.4 * a) * K, (-2.2 - 1.0 * a) * K), 'l0': (1.2 * K, (-3.6 - 2.4 * b) * K, (-2.2 - 1.0 * b) * K)}, mas=self.adorno(t))
        return Anim(f, dur)

    def lame(self, dur, pata='l0', per=9.0):
        """Se lleva una pata a la boca y la repasa."""
        def f(t):
            K = tramo(t, 0, 14, dur - 14, dur); r = onda(t, per) * tramo(t, 12, 18, dur - 22, dur - 14); z = self.zancas[pata]; dx = -(abs(z['f'][0]) - .9); dz = self.boca_z - z['f'][2]
            return self.P(alza=3 * K, rol=(4 if pata[0] == 'r' else -4) * K, h=((8 + 5 * r) * K, (8 if pata[0] == 'r' else -8) * K, 0), pies={pata: ((dx + 1.2 * r) * K, (-3.4 - .8 * r) * K, dz * K)}, mas=self.adorno(t))
        return Anim(f, dur)
    boca_z = -5.0

    def encoge(self, dur, bajo, junta=.4, ritmo=60, **o):
        """Se pega al suelo y recoge las patas."""
        def f(t):
            K = tramo(t, 0, 16, dur - 18, dur); p = {n: (-junta * (abs(z['f'][0]) - abs(z['h'][0])) * K, 0, -junta * .6 * z['f'][2] * K) for n, z in self.zancas.items()}; return self.P(y=(bajo + .08 * onda(t, ritmo)) * K, pies=p, mas=self.reposa(K, t))
        return Anim(f, dur)

    def reposa(self, K, t):
        return self.adorno(t, 1 - K)


class Escorpion(Artropodo):
    def rabo(self, r=0, l=0, punta=0):
        """r: enrosca (+) o estira (-) toda la cola; l: la ladea."""
        return {'tail': (r, l, 0), 'tail2': (r, l * .8, 0), 'tail3': (r, l * .6, 0), 'tail4': (r, l * .4, 0), 'stinger': (punta, 0, 0)}

    def adorno(self, t, k=1.0):
        m = self.rabo(1.6 * onda(t, 80) * k, 4 * onda(t, 160) * k, 6 * onda(t, 53.333) * k); a = 18 * tramo(t % 160, 30, 34, 40, 46) * k; b = 18 * tramo(t % 160, 90, 94, 104, 110) * k; m.update(self.brazos((2 * onda(t, 80), 0, 0, a), (2 * onda(t, 80, .5), 0, 0, b))); return m

    def A1(self):       # tantea con las pinzas
        def f(t):
            K = tramo(t, 0, 10, 88, 100); a, b = onda(t, 20), onda(t, 20, .5); m = self.rabo(3 * K, 5 * onda(t, 50) * K); m.update(self.brazos((-10 * K, (6 + 10 * a) * K, (26 + 8 * a) * K, 12 * max(0, a) * K), (-10 * K, (6 + 10 * b) * K, (26 + 8 * b) * K, 12 * max(0, b) * K))); return self.P(alza=3 * K, gui=6 * onda(t, 50) * K, mas=m)
        return Anim(f, 100)

    def A2(self):       # se lleva una pinza a la boca y luego la otra
        def f(t):
            a, b = tramo(t, 2, 14, 42, 52), tramo(t, 48, 60, 88, 98); r = onda(t, 8); q = lambda k: ((-26 + 3 * r) * k, 8 * k, (-24 + 6 * r) * k, (14 + 10 * r) * k); m = self.rabo(0, 5 * (a - b)); m.update(self.brazos(q(a), q(b))); return self.P(alza=-3 * (a + b), h=(8 * r * (a + b), 0, 0), mas=m)
        return Anim(f, 100)

    def A3(self):       # latiguea la cola a los lados
        def f(t):
            K = tramo(t, 0, 8, 78, 90); m = self.rabo(-3 * K, 20 * onda(t, 18) * K, 14 * onda(t, 9) * K); m.update(self.brazos((6 * K, 0, 0, 8 * K), (6 * K, 0, 0, 8 * K))); return self.P(gui=-5 * onda(t, 18, .1) * K, mas=m)
        return Anim(f, 90)

    def A4(self):       # se empina con la cola bien alta y la aguja temblando
        def f(t):
            K = tramo(t, 0, 14, 96, 110); m = self.rabo((-9 + 2 * onda(t, 40)) * K, 6 * onda(t, 60) * K, (18 + 6 * onda(t, 5)) * K); m.update(self.brazos((16 * K, 20 * K, 0, 26 * K), (16 * K, 20 * K, 0, 26 * K))); return self.P(y=-1.1 * K, alza=9 * K, mas=m)
        return Anim(f, 110)

    def A5(self):       # escucha el suelo con las patas: quieto, bajo y abierto
        def f(t):
            K = tramo(t, 0, 14, 106, 120); g = curva(t, (30, 0), (34, 1), (62, 1), (66, -1), (96, -1), (102, 0)); m = self.rabo(5 * K, 0); m.update(self.brazos((22 * K, -5 * K, 20 * K), (22 * K, -5 * K, 20 * K))); return self.P(y=1.1 * K, gui=10 * g * K, pies={n: (.7 * K, 0, 0) for n in self.zancas}, mas=m)
        return Anim(f, 120)

    def A6(self):       # se encorva: pinzas delante de la cara y cola recogida a un lado
        def f(t):
            K = tramo(t, 0, 14, 86, 100); m = self.rabo((9 + 1.5 * onda(t, 40)) * K, 16 * K, 10 * K); m.update(self.brazos((-20 * K, 4 * K, -8 * K), (-20 * K, 4 * K, -8 * K))); return self.P(y=(.8 + .1 * onda(t, 40)) * K, alza=-6 * K, pies={n: (-.9 * K, 0, 0) for n in self.zancas}, mas=m)
        return Anim(f, 100)

    def V1(self):       # enterrado: solo asoman el lomo y la aguja
        def f(t):
            m = self.rabo(2 + onda(t, 80), 2 * onda(t, 160)); m.update(self.brazos((-14, 0, 0), (-14, 0, 0))); r = self.P(y=4.7, pies={n: (-.6, 3.0, 0) for n in self.zancas}, mas=m); r[self.b.ruta['tail']][3] = (-8 + 2 * onda(t, 80)) * RAD; return r   # sin la ayuda que levanta la cola del suelo
        return Anim(f, 160, 0)

    def V2(self):       # amenaza
        def f(t):
            s = onda(t, 40); m = self.rabo(-5 + 2 * s, 5 * onda(t, 80), 14 + 4 * onda(t, 5)); m.update(self.brazos((14 + 4 * s, 24, 4, 24 + 8 * s), (14 - 4 * s, 24, 4, 24 - 8 * s))); return self.P(y=-.6, alza=7, mas=m)
        return Anim(f, 80, 0)

    def ATAQUE(self):   # agarra con las pinzas y clava la aguja por encima de la cabeza
        def f(t):
            c = curva(t, (0, 0), (3, 1), (5, 0)); g = curva(t, (3, 0), (6, 1), (8, .9), (14, 0)); m = {'tail': (-10 * c + 58 * g, 0, 0), 'tail2': (-8 * c + 14 * g, 0, 0), 'tail3': (-6 * c - 14 * g, 0, 0), 'tail4': (-6 * c - 30 * g, 0, 0), 'stinger': (14 * c - 26 * g, 0, 0)}; m.update(self.brazos((20 * c - 16 * g, 12 * g, 14 * g, 30 * c), (20 * c - 16 * g, 12 * g, 14 * g, 30 * c))); return self.P(z=1.0 * c - 2.0 * g, y=.5 * c - .7 * g, alza=-3 * c - 8 * g, mas=m)
        return Anim(f, 14)


class Cangrejo(Artropodo):
    def ojos(self, d=(0, 0), i=(0, 0)):
        return {'right_eye': (d[0], 0, -d[1]), 'left_eye': (i[0], 0, i[1])}

    def adorno(self, t, k=1.0):
        u = t % 160; m = self.ojos((10 * tramo(u, 20, 23, 50, 54) * k - 14 * tramo(u, 96, 99, 120, 124) * k, 0), (-12 * tramo(u, 34, 37, 60, 64) * k, 8 * tramo(u, 90, 93, 116, 120) * k)); a = 22 * tramo(u, 60, 63, 66, 70) * k; b = 22 * tramo(u, 128, 131, 134, 138) * k
        m.update(self.brazos((2 * onda(t, 80), 2 * onda(t, 80), 0, a), (2 * onda(t, 80, .4), 2 * onda(t, 80, .4), 0, b), True)); return m

    def amenaza(self, K, t):
        s = onda(t, 24); m = self.ojos((0, 6 * K), (0, 6 * K)); m.update(self.brazos((24 * K, (52 + 6 * s) * K, 14 * K, (20 + 18 * onda(t, 8)) * K), (24 * K, (52 - 6 * s) * K, 14 * K, (20 - 18 * onda(t, 8)) * K), True)); return dict(y=-1.0 * K, alza=11 * K, rol=2.5 * s * K, mas=m)

    def A1(self):
        def f(t):
            return self.P(**self.amenaza(tramo(t, 0, 12, 96, 110), t))
        return Anim(f, 110)

    def A2(self):       # gira cada ojo por su cuenta
        def f(t):
            K = tramo(t, 0, 6, 90, 100); return self.P(y=.2 * onda(t, 50) * K, mas=dict(self.ojos((26 * onda(t, 33) * K, 20 * onda(t, 47) * K), (26 * onda(t, 41, .3) * K, 20 * onda(t, 29) * K)), **self.brazos((3 * K, 0, 0), (3 * K, 0, 0), True)))
        return Anim(f, 100)

    def A3(self):       # se limpia una pinza contra la boca
        def f(t):
            K = tramo(t, 0, 14, 96, 110); r = onda(t, 9) * tramo(t, 12, 18, 88, 96); m = self.ojos((14 * K, 0), (14 * K, 0)); m.update(self.brazos((3 * K, 0, 0), ((-22 + 4 * r) * K, (6 + 6 * r) * K, (-22 + 5 * r) * K, (12 + 10 * r) * K), True)); return self.P(alza=3 * K, rol=-3 * K, mas=m)
        return Anim(f, 110)

    def A4(self):       # tamborilea con las patas, en ola
        def f(t):
            K = tramo(t, 0, 8, 88, 100); p = {n: (0, -1.7 * max(0, math.sin(2 * math.pi * (t / 16.0 - int(n[1:]) * .22 - (.5 if n[0] == 'r' else 0)))) * K, 0) for n in self.zancas}; return self.P(y=-.3 * K, rol=2 * onda(t, 16) * K, pies=p, mas=self.adorno(t))
        return Anim(f, 100)

    def reposa(self, K, t):
        m = self.ojos((56 * K, 0), (56 * K, 0)); m.update(self.brazos((-16 * K, -4 * K, -10 * K), (-16 * K, -4 * K, -10 * K), True)); return m

    def A5(self):       # se encoge dentro de si mismo
        return self.encoge(110, 1.6, .45)

    def A6(self):       # saluda con la pinza grande, como los violinistas
        def f(t):
            K = tramo(t, 0, 10, 98, 110); u = t % 24.0; g = curva(u, (0, 0), (9, 1), (13, 1), (20, 0), (24, 0)) * K; m = self.ojos((0, 8 * K), (0, 8 * K)); m.update(self.brazos((44 * g, 66 * g, 34 * g, 20 * g), (-6 * K, 0, 0), True)); return self.P(y=-.6 * g, alza=5 * g, rol=5 * g, mas=m)
        return Anim(f, 110)

    def E0(self):
        def f(t):
            return self.P(**self.amenaza(tramo(t, 0, 5, 23, 30), t))
        return Anim(f, 30)

    def ATAQUE(self):
        def f(t):
            c = curva(t, (0, 0), (3, 1), (5, 0)); g = curva(t, (3, 0), (6, 1), (9, .8), (14, 0)); o = 46 * curva(t, (1, 0), (4, 1), (6.5, 0)); return self.P(z=.8 * c - 1.8 * g, alza=6 * c, mas=self.brazos((18 * c - 18 * g, 16 * c + 14 * g, 26 * g, o), (18 * c - 18 * g, 16 * c + 14 * g, 26 * g, o), True))
        return Anim(f, 14)


class GrilloCueva(Artropodo):
    boca_z = -5.6

    def ant(self, d=(0, 0, 0), i=(0, 0, 0)):
        m = {}
        for l, s, a in (('right', 1, d), ('left', -1, i)):
            m[l + '_antenna'] = (a[0], s * a[1], 0); m[l + '_antenna_mid'] = (a[2] * .6, 0, 0); m[l + '_antenna_tip'] = (a[2], 0, 0)
        return m

    def adorno(self, t, k=1.0):
        m = self.ant((7 * onda(t, 53.333) * k, 9 * onda(t, 80) * k, 9 * onda(t, 53.333, -.15) * k), (7 * onda(t, 40) * k, 9 * onda(t, 160) * k, 9 * onda(t, 40, -.15) * k)); v = 8 * onda(t, 10) * tramo(t % 160, 60, 66, 96, 102) * k; m.update(right_palp=(v, 0, 0), left_palp=(-v, 0, 0)); return m

    def A1(self):       # barre el aire con las antenas
        def f(t):
            K = tramo(t, 0, 8, 90, 100); return self.P(alza=5 * K, mas=self.ant((20 * onda(t, 22) * K, (12 + 26 * onda(t, 31)) * K, 18 * onda(t, 22, -.2) * K), (20 * onda(t, 27) * K, (12 + 26 * onda(t, 19)) * K, 18 * onda(t, 27, -.2) * K)))
        return Anim(f, 100)

    def A2(self):       # engancha una antena con la pata y la hace pasar por la boca
        def f(t):
            K = tramo(t, 0, 14, 96, 110); u = curva((t - 14) % 28.0, (0, 0), (18, 1), (28, 0)) * tramo(t, 13, 16, 90, 96); m = self.ant((0, 6 * K, 0), ((18 + 10 * u) * K, 16 * K, (10 - 34 * u) * K)); m.update(left_palp=(-14 * onda(t, 7) * K, 0, 0), right_palp=(14 * onda(t, 7) * K, 0, 0)); return self.P(alza=-3 * K, h=(12 * K, -8 * K, 10 * K), pies={'l0': (-1.8 * K, (-3.2 + 1.2 * u) * K, (-3.6 - 2.2 * u) * K)}, mas=m)
        return Anim(f, 110)

    def salta(self, t0, t):
        """Un brinco que empieza en t0: se agacha, estira las zancas y cae."""
        u = t - t0; c = curva(u, (0, 0), (8, 1), (10.5, 0), (20, 0), (22, .8), (28, 0)); v = max(0.0, 1 - ((u - 15) / 5.0) ** 2); return c, v

    def A3(self):       # dos saltitos
        def f(t):
            c, v = 0.0, 0.0
            for t0 in (4, 44):
                a, b = self.salta(t0, t); c += a; v += b
            p = {n: (.3 * v, -6.5 * v * (.55 if n[1] == '2' else .85), (2.5 if n[1] == '2' else .4) * v) for n in self.zancas}; return self.P(y=1.3 * c - 7 * v, alza=5 * c + 10 * v * (1 if t % 40 < 20 else .4), pies=p, mas=self.ant((-14 * c + 26 * v, 0, 14 * v), (-14 * c + 26 * v, 0, 14 * v)))
        return Anim(f, 100)

    def A4(self):       # estira hacia atras una zanca y luego la otra
        def f(t):
            a, b = tramo(t, 4, 18, 40, 52), tramo(t, 56, 70, 92, 104); return self.P(alza=-6 * (a + b), rol=4 * (a - b), pies={'r2': (.5 * a, -1.6 * a, 3.4 * a), 'l2': (.5 * b, -1.6 * b, 3.4 * b)}, mas=self.adorno(t, 1.4))
        return Anim(f, 110)

    def A5(self):
        return self.lame(100, 'r0', 8.0)

    def reposa(self, K, t):
        return self.ant((13 * K, 14 * K, 2 * K + 4 * onda(t, 50) * K), (13 * K, 14 * K, 2 * K + 4 * onda(t, 60) * K))

    def A6(self):
        return self.encoge(140, 1.5, .22)

    def ATAQUE(self):
        def f(t):
            c = curva(t, (0, 0), (3, 1), (5, 0)); g = curva(t, (3, 0), (6, 1), (9, .7), (14, 0)); return self.P(z=.8 * c - 1.6 * g, y=.6 * c, alza=-7 * g, h=(-10 * c + 14 * g, 0, 0), mas=self.ant((30 * g, 0, 0), (30 * g, 0, 0)))
        return Anim(f, 14)


class AranaCiega(Artropodo):
    boca_z = -5.0

    def adorno(self, t, k=1.0):
        a, b = 6 * onda(t, 40) * k, 6 * onda(t, 53.333) * k; return dict(right_palp=(a, 0, 0), left_palp=(b, 0, 0), right_palp_tip=(-a, 0, 0), left_palp_tip=(-b, 0, 0), tail=(1.5 * onda(t, 80) * k, 0, 0), right_fang=(2 * onda(t, 80) * k, 0, 0), left_fang=(-2 * onda(t, 80) * k, 0, 0))

    def A1(self):
        return self.frente(100, 18.0)

    def A2(self):
        return self.lame(110, 'l0', 9.0)

    def A3(self):       # rebota sobre las patas como en una hamaca
        def f(t):
            K = tramo(t, 0, 8, 88, 100); s = onda(t, 12.5) * K; return self.P(y=(.4 + 1.0 * onda(t, 12.5)) * K, z=.5 * onda(t, 25) * K, alza=4 * onda(t, 25) * K, mas=dict(self.adorno(t), tail=(5 * s, 0, 0)))
        return Anim(f, 100)

    def A4(self):       # se frota los palpos
        def f(t):
            K = tramo(t, 0, 10, 88, 100); a = onda(t, 7) * K; return self.P(alza=4 * K, mas=dict(right_palp=((10 + 16 * a), -16 * K, 0), left_palp=((10 - 16 * a), 16 * K, 0), right_palp_tip=(20 * K, 0, 0), left_palp_tip=(20 * K, 0, 0), right_fang=(-10 * max(0, a), 0, 0), left_fang=(-10 * max(0, -a), 0, 0)))
        return Anim(f, 100)

    def A5(self):       # patas apretadas contra el cuerpo
        return self.encoge(120, 1.4, .55, 40)

    def A6(self):       # descansa: baja del todo y con las patas largas
        return self.encoge(140, 2.9, -.12)

    def ATAQUE(self):   # se empina y cae con los colmillos
        def f(t):
            c = curva(t, (0, 0), (4, 1), (6, 0)); g = curva(t, (4, 0), (7, 1), (9, .8), (14, 0)); m = dict(right_fang=(-46 * c + 14 * g, 0, 0), left_fang=(-46 * c + 14 * g, 0, 0), right_palp=(-30 * c, 0, 0), left_palp=(-30 * c, 0, 0)); return self.P(alza=20 * c - 9 * g, y=-.8 * c + .8 * g, z=1.0 * c - 2.4 * g, pies={'r0': (.6 * c, -7 * c, -2 * c), 'l0': (.6 * c, -7 * c, -2 * c)}, mas=m)
        return Anim(f, 14)


class Blando(Base):
    """Cefalopodos y medusa: nada de patas; cada brazo es una cadena que ondea con retraso."""
    SENTADO = G0 = G1 = G2 = G3 = G4 = G5 = G6 = G7 = G8 = None


class CalamarGigante(Blando):
    def P(self, abre=0, ola=0, t=0, per=40, fin=0, ten=None, **k):
        """abre: separa los brazos (grados); ola: amplitud de la onda que los recorre; fin: onda de las aletas."""
        mas = dict(k.pop('mas', None) or {}); f = abre if callable(abre) else (lambda i: abre)
        for i in range(8):
            w = lambda r: ola * onda(t, per, i * .13 - r); a = f(i); mas['arm%d' % i] = (-a + w(0), .6 * ola * onda(t, per * 1.5, i * .21), 0); mas['tip%d' % i] = (.35 * a + 1.4 * w(.14), 0, 0); mas['end%d' % i] = (.5 * a + 1.8 * w(.28), 0, 0)
        for l, s in (('right', 1), ('left', -1)):
            mas[l + '_fin'] = (3 * fin * onda(t, per, .2) / 20.0, 0, s * fin * onda(t, per)); d = (ten or {}).get(l, (0, 0, 0, 0)); q = 4 * onda(t, 80, .25 * s); mas[l + '_tentacle'] = (0, 0, -d[2], d[0] + q, d[1], 0); mas[l + '_tentacle_mid'] = (0, 0, 0, d[3] + q, d[1] * .5, 0); mas[l + '_club'] = (d[3] * .7 - 2 * q, 0, 0)
        return self.b.pose(mas=mas, **k)

    def REPOSO(self):
        def f(t):
            return self.P(abre=6 + 3 * onda(t, 80), ola=5, t=t, per=80, fin=16, y=.5 * onda(t, 80))
        return Anim(f, 160, 0)

    def NADAR(self):    # a chorro: se abren despacio y se cierran de golpe
        def f(t):
            c = curva(t, (0, 0), (22, 1), (30, 0), (40, 0)); g = curva(t, (20, 0), (28, 1), (40, 0)); return self.P(abre=3 + 20 * c, ola=4, t=t, per=40, fin=24, z=-1.4 * g + .4 * c, y=.3 * onda(t, 40))
        return Anim(f, 40, 0)

    def A1(self):       # ondea las aletas, mecido
        def f(t):
            K = tramo(t, 0, 14, 116, 130); return self.P(abre=5 * K, ola=5 * K, t=t, per=26, fin=38 * K, y=-.8 * onda(t, 65) * K, rol=6 * onda(t, 65) * K)
        return Anim(f, 130)

    def A2(self):       # se abre como una flor
        def f(t):
            K = curva(t, (0, 0), (34, 1), (76, 1.04), (110, 0)); return self.P(abre=52 * K, ola=5 * K, t=t, per=30, fin=14 * K, alza=6 * K, ten=dict(right=(0, 16 * K, 0, 0), left=(0, -16 * K, 0, 0)))
        return Anim(f, 110)

    def A3(self):       # chorro: se hincha, se cierra y sale disparado
        def f(t):
            c = curva(t, (0, 0), (20, 1), (26, 0), (70, 0)); g = curva(t, (20, 0), (28, 1), (40, .8), (70, 0)); return self.P(abre=30 * c - 3 * g, ola=2, t=t, per=14, fin=-10 * g, z=1.5 * c - 6 * g, alza=4 * g, mas=dict(siphon=(26 * c - 20 * g, 0, 0)))
        return Anim(f, 70)

    def A4(self):       # barre con los dos latigos
        def f(t):
            K = tramo(t, 0, 16, 104, 120); s = onda(t, 44) * K; return self.P(abre=10 * K, ola=5 * K, t=t, per=40, fin=16 * K, gui=-6 * s, ten=dict(right=(8 * K, 26 * s, 1.5 * K, 12 * onda(t, 44, -.2) * K), left=(8 * K, 26 * onda(t, 44, -.1) * K, 1.5 * K, 12 * onda(t, 44, -.3) * K)))
        return Anim(f, 120)

    def A5(self):       # se asoma a mirar: cabeza ladeada y brazos recogidos
        def f(t):
            K = tramo(t, 0, 14, 116, 130); g = curva(t, (12, 0), (24, 1), (56, 1), (70, -1), (102, -1), (114, 0)); return self.P(abre=-2 * K, ola=3 * K, t=t, per=50, fin=16, gui=24 * g, rol=10 * g, h=(0, 8 * g, 0))
        return Anim(f, 130)

    def ATAQUE(self):   # los latigos salen como arpones
        def f(t):
            c = curva(t, (0, 0), (3, 1), (5, 0)); g = curva(t, (3, 0), (6, 1), (8, .9), (14, 0)); return self.P(abre=24 * c + 34 * g, ola=0, t=t, z=2.0 * c - 3.0 * g, fin=10, ten=dict(right=(0, -3 * g, -2 * c + 4.5 * g, 0), left=(0, 3 * g, -2 * c + 4.5 * g, 0)))
        return Anim(f, 14)


class Pulpo(Blando):
    def P(self, sube=0, riza=0, ola=0, t=0, per=60, sueltos=None, **k):
        """sube: levanta los brazos; riza: enrosca las puntas; ola: onda; sueltos: {k: (sube, gira, riza1, riza2)}."""
        mas = dict(k.pop('mas', None) or {}); f = lambda v, i: v(i) if callable(v) else v
        for i in range(8):
            w = lambda r: ola * onda(t, per, i * .19 - r); d = (sueltos or {}).get(i, (0, 0, 0, 0)); a, z = f(sube, i), f(riza, i); mas['arm%d' % i] = (a + w(0) + d[0], .7 * ola * onda(t, per * 1.3, i * .31) + d[1], 0); mas['armb%d' % i] = (z * .6 + 1.3 * w(.13) + d[2], 0, 0); mas['armc%d' % i] = (z + 1.7 * w(.26) + d[3], 0, 0)
        m = mas.pop('mantle', (0, 0, 0)); mas['mantle'] = tuple(p + q for p, q in zip(m, (2 * onda(t, per), 0, 1.5 * onda(t, per * 1.5)))); return self.b.pose(mas=mas, **k)

    def REPOSO(self):   # en el fondo: respira y las puntas van por libre
        def f(t):
            return self.P(ola=5, t=t, per=80, riza=8 + 6 * onda(t, 160), y=-.2 + .2 * onda(t, 40), h=(0, 16 * curva(t, (0, 0), (30, 0), (42, 1), (76, 1), (90, -.8), (130, -.8), (144, 0), (160, 0)), 0))
        return Anim(f, 160, 0)

    def NADAR(self):    # a chorro, con la cabeza por delante y los brazos detras
        def f(t):
            c = curva(t, (0, 0), (20, 1), (27, 0), (40, 0)); g = curva(t, (20, 0), (27, 1), (40, 0)); return self.P(sube=-46 + 30 * c, riza=-32 + 22 * c, ola=3, t=t, per=40, alza=-68 + 4 * g, y=-2.5 - .8 * g, h=(-58, 0, 0), mas=dict(mantle=(34, 0, 0)))
        return Anim(f, 40, 0)

    def A1(self):       # ondea los ocho brazos en rueda
        def f(t):
            K = tramo(t, 0, 16, 124, 140); return self.P(sube=lambda i: (12 + 22 * onda(t, 36, -i / 8.0)) * K, riza=12 * K, ola=6 * K, t=t, per=36, y=-.6 * K, gui=10 * onda(t, 70) * K)
        return Anim(f, 140)

    def A2(self):       # enrolla las puntas y las suelta
        def f(t):
            K = curva(t, (0, 0), (36, 1), (70, 1.05), (110, 0)); return self.P(sube=8 * K, riza=lambda i: 82 * curva(t - 2.0 * i, (0, 0), (34, 1), (70, 1), (94, 0)), t=t, y=.3 * K)
        return Anim(f, 110)

    def A3(self):       # impulso a chorro
        def f(t):
            c = curva(t, (0, 0), (18, 1), (25, 0), (70, 0)); g = curva(t, (18, 0), (27, 1), (42, .85), (70, 0)); return self.P(sube=36 * c - 46 * g, riza=20 * c - 16 * g, t=t, y=1.0 * c - 4 * g, alza=6 * c - 22 * g, h=(-14 * g, 0, 0), mas=dict(mantle=(-10 * c + 6 * g, 0, 0), siphon=(0, -20 * c, 0)))
        return Anim(f, 70)

    def A4(self):       # palpa con los dos brazos de delante
        def f(t):
            K = tramo(t, 0, 14, 106, 120); a, b = onda(t, 22) * K, onda(t, 22, .4) * K; return self.P(ola=3, t=t, h=(8 * K, 10 * onda(t, 60) * K, 0), sueltos={3: ((22 + 16 * a), 12 * onda(t, 40) * K, -18 * K - 10 * a, 30 * max(0, a)), 4: ((22 + 16 * b), -12 * onda(t, 34) * K, -18 * K - 10 * b, 30 * max(0, b))}, alza=-5 * K)
        return Anim(f, 120)

    def A5(self):       # se estira sobre los brazos y mira alrededor
        def f(t):
            K = tramo(t, 0, 16, 114, 130); g = curva(t, (16, 0), (26, 1), (56, 1), (68, -1), (102, -1), (112, 0)); return self.P(sube=-20 * K, riza=14 * K, ola=2, t=t, y=-2.0 * K, h=(-6 * K, 44 * g, 10 * g), mas=dict(mantle=(8 * K, 0, 8 * g)))
        return Anim(f, 130)

    def ATAQUE(self):   # se abalanza con los brazos abiertos
        def f(t):
            c = curva(t, (0, 0), (3, 1), (5, 0)); g = curva(t, (3, 0), (6, 1), (9, .8), (14, 0)); return self.P(sube=lambda i: (50 * g if i in (2, 3, 4, 5) else -8 * g) + 10 * c, riza=lambda i: 30 * c - 34 * g if i in (2, 3, 4, 5) else 0, t=t, z=1.2 * c - 2.6 * g, y=.8 * c - 1.2 * g, alza=-4 * c + 16 * g)
        return Anim(f, 14)


class Medusa(Blando):
    """El latido (la campana que se encoge) lo pone el juego, al compas de NADAR."""
    ATAQUE = None

    def P(self, abre=0, ola=0, t=0, per=40, bra=0, bola=0, **k):
        """abre: separa los tentaculos; bra: los brazos de encaje; ola, bola: cuanto ondea cada cosa."""
        mas = dict(k.pop('mas', None) or {}); f = lambda v, i: v(i) if callable(v) else v
        for i in range(12):
            w = lambda r: ola * onda(t, per, i * .08 - r); a = f(abre, i); mas['tent%d' % i] = (a + w(0), 0, .6 * ola * onda(t, per * 2, i * .17)); mas['tentb%d' % i] = (-.4 * a + 1.5 * w(.17), 0, .8 * ola * onda(t, per * 2, i * .17 - .1))
        for i in range(4):
            w = lambda r: bola * onda(t, per, i * .25 - r); mas['oral%d' % i] = (bra + w(0), 0, .5 * w(.3)); mas['oralb%d' % i] = (-.3 * bra + 1.3 * w(.15), 0, 0); mas['oralc%d' % i] = (1.6 * w(.3), 0, 0)
        return self.b.pose(mas=mas, **k)

    def NADAR(self):
        def f(t):
            l = curva(t, (0, 0), (10, 1), (40, 0)); return self.P(abre=-7 * l + 9 * curva(t, (0, 0), (14, 0), (26, 1), (40, 0)), ola=4, t=t, bola=5, y=-1.3 * curva(t, (0, 0), (14, 1), (40, 0)), rol=1.5 * onda(t, 40))
        return Anim(f, 40, 0)

    def REPOSO(self):
        def f(t):
            return self.P(ola=3, bola=3, t=t, per=80, y=.8, rol=2 * onda(t, 160))
        return Anim(f, 160, 0)

    def A1(self):       # tres latidos fuertes
        def f(t):
            K = tramo(t, 0, 4, 80, 90); u = t % 28.0; c = curva(u, (0, 0), (7, 1), (28, 0)) * K; g = curva(u, (6, 0), (14, 1), (28, 0)) * K; return self.P(abre=-13 * c + 24 * g, ola=2, t=t, bola=4, bra=8 * g, y=1.0 * c - 3.2 * g, mas=dict(skirt=(0, .5 * g, 0, 0, 0, 0)))
        return Anim(f, 90)

    def A2(self):       # los tentaculos hacen la ola
        def f(t):
            K = tramo(t, 0, 16, 114, 130); return self.P(abre=lambda i: (10 + 20 * onda(t, 32, -i / 12.0)) * K, ola=6 * K, t=t, per=32, bola=8 * K)
        return Anim(f, 130)

    def A3(self):       # abre los brazos de encaje
        def f(t):
            K = curva(t, (0, 0), (32, 1), (76, 1.04), (110, 0)); return self.P(abre=16 * K, bra=46 * K, bola=9 * K, ola=3 * K, t=t, per=36, y=-.8 * K)
        return Anim(f, 110)

    def A4(self):       # gira y los flecos se abren con la vuelta
        def f(t):
            K = tramo(t, 0, 24, 100, 130); return self.P(gui=720 * suave(t, 4, 126), abre=38 * K, bra=20 * K, ola=3, t=t)
        return Anim(f, 130)

    def A5(self):       # se recoge entera
        def f(t):
            K = tramo(t, 0, 14, 82, 100); return self.P(abre=-22 * K, bra=-8 * K, ola=2 * K, bola=2 * K, t=t, per=20, y=1.5 * K, mas=dict(skirt=(0, -.9 * K, 0, 0, 0, 0)))
        return Anim(f, 100)

    def A6(self):       # se inclina y deriva de lado
        def f(t):
            K = tramo(t, 0, 24, 96, 120); return self.P(rol=34 * K * onda(t, 240, .0) if False else 34 * K, alza=-10 * K, abre=lambda i: 14 * K * math.cos(math.radians(30 * i - 90)), ola=4, bola=5, t=t, x=2 * K)
        return Anim(f, 120)


# ---- grupo 14: tierra, tanda nueva
class BueyAlmizclero(Bufalo):
    def A1(self):       # escarba la nieve con una mano (golpe en el 9 de cada 18) y husmea lo que sale
        def f(t):
            K = tramo(t, 0, 12, 100, 114); u = (t / 18.0) % 1.0; e = tramo(t, 12, 16, 62, 66); b = suave(t, 66, 74); q = self.q
            d = self.baja((.55 + .4 * b) * K, h=(6 * b * K, 10 * onda(t, 60) * K, 3 * onda(t, 14) * b * K), jaw=(6 + 5 * onda(t, 12)) * b * K, ore=(0, 12 * onda(t, 40) * K), cola=(0, 14 * onda(t, 30) * K))
            d['rf'] = dict(z=curva(u, (0, -2.6), (.5, 2.0), (.75, -1), (1, -2.6)) * q * e, y=curva(u, (0, .4), (.1, 0), (.5, 0), (.75, 2), (1, .4)) * q * e)
            return self.P(**d)
        return Anim(f, 114)

    def A5(self):       # se sacude la manta de arriba abajo
        def f(t):
            K = tramo(t, 6, 12, 40, 54); v = onda(t, 6) * K
            return self.P(rol=7 * v, y=.4 * K, h=(6 * K, 5 * onda(t, 6, .2) * K, 13 * onda(t, 6, .25) * K), ore=(0, 20 * v), cola=(0, 20 * v), mas={'falda': (0, 0, 7 * onda(t, 6, .3) * K)})
        return Anim(f, 56)

    def A6(self):
        return self.siesta()
    E0 = None

    def V1(self):       # en el circulo: patas abiertas, testuz por delante, resoplando
        def f(t):
            r = onda(t, 24); d = self.baja(.3, h=(6 + 3 * r, 7 * onda(t, 96), 0), jaw=4 * max(0, r), ore=(18, 0), cola=(10, 8 * onda(t, 16))); d['rf'] = dict(z=-1.2 * self.q, x=.6); d['lf'] = dict(z=.6 * self.q, x=.6)
            return self.P(**d)
        return Anim(f, 96, 0)


class Facoquero(Jabali):
    def _rodillas(self, K, **o):
        q = self.q; d = dict(alza=-14 * K, y=1.5 * q * K, z=.6 * q * K, rf=dict(ang=(52 * K, 4 * K, -96 * K)), lf=dict(ang=(52 * K, 4 * K, -96 * K)), rh=dict(z=.6 * K), lh=dict(z=-.4 * K)); d.update(o)
        return d

    def A2(self):       # come de rodillas, avanzando el morro
        def f(t):
            K = tramo(t, 0, 16, 126, 140); p = max(0, t - 18); w = suave(t, 16, 26) * (1 - suave(t, 116, 126)); m = onda(p, 10)
            return self.P(**self._rodillas(K, h=((28 + 5 * m * w) * K, 20 * onda(p, 100) * w, 3 * onda(p, 20) * w), hd=(1.0 * K, -.5 * max(0, m) * w), jaw=(7 + 6 * m) * w, ore=(0, 16 * tramo(p % 50, 20, 22, 24, 28) * w), cola=(0, 22 * onda(p, 12) * tramo(p % 50, 4, 8, 20, 28) * w)))
        return Anim(f, 140)

    def E0(self):       # hoza de rodillas y arranca una raiz (tiron en el 32)
        def f(t):
            K = tramo(t, 0, 8, 40, 50); s = curva(t, (28, 0), (32, 1), (42, 0)); m = onda(t, 7)
            return self.P(**self._rodillas(K, h=((30 + 5 * m - 26 * s) * K, 6 * m * K, 0), jaw=(6 + 14 * s) * K, cola=(30 * s, 0)))
        return Anim(f, 50)

    def V1(self):       # corre con la cola tiesa como una antena
        def f(t):
            return self.P(h=(-6, 0, 0), ore=(16, 0), cola=(158, 5 * onda(t, 6)), cola2=(12, 14 * onda(t, 6, -.2)))
        return Anim(f, 12, 0)

    def ATAQUE(self):   # cuchillada de colmillos hacia arriba
        def f(t):
            q = self.q; c = curva(t, (0, 0), (3, 1), (6, 0)); g = curva(t, (3, 0), (6, 1), (9, .7), (14, 0)); l = curva(t, (3, 0), (6, 1), (9, -.5), (14, 0))
            return self.P(z=(1.4 * c - 3 * g) * q, y=1.0 * q * c, alza=-6 * c + 7 * g, h=(16 * c - 30 * g, 12 * l, 22 * l), jaw=16 * g, ore=(26 * max(c, g), 0), cola=(100 * max(c, g), 0), rf=dict(z=-1.2 * q * g))
        return Anim(f, 14)


class Gloton(TejonMiel):
    def A3(self):
        return self.grune(80, 16)

    def E1(self):       # planta cara: se alza, ruge y da un pisoton (en el 24)
        def f(t):
            K = curva(t, (0, 0), (10, 1), (18, 1), (24, 0)); g = tramo(t, 4, 10, 34, 46); v = onda(t, 4) * g; p = curva(t, (22, 0), (25, 1), (34, 0)); q = self.q
            d = self.erguido(K) if K > .01 else {}
            d.update(h=((-20 * K + 8 * p) + 2 * v, 0, 3 * v), jaw=36 * g, ore=(24 * g, 0), cola=(28 * g, 10 * v))
            if K <= .01:
                d.update(y=1.4 * q * p, alza=-5 * p)
            return self.P(**d)
        return Anim(f, 50)

    def E0(self):       # roe un hueso sujeto entre las manos
        def f(t):
            K = tramo(t, 0, 14, 86, 100); w = tramo(t, 12, 20, 78, 88); m = onda(t, 9)
            return mezclar(self.P(), self.echado(60, h=((22 + 7 * m) * w, 8 * onda(t, 45) * w, 16 * onda(t, 45, .2) * w), jaw=(12 + 10 * m) * w, cola=(0, 10 * onda(t, 50) * w)), K)
        return Anim(f, 100)


class Manul(Lince):
    def V1(self):       # aplastado como una tortilla: solo se mueven los ojos y la punta de la cola
        def f(t):
            q = self.q; a = lambda s: dict(ang=(-50, 10, 40), x=.9 * q, y=-2.0 * q)
            return self.P(y=2.9, alza=-1.5, h=(5, 5 * onda(t, 160), 0), hd=(1.4 * q, -.4 * q), ore=(10, 42), rf=dict(z=-1.6 * q, x=.8 * q), lf=dict(z=-1.6 * q, x=.8 * q), rh=dict(z=.8 * q, x=.9 * q), lh=dict(z=.8 * q, x=.9 * q), cola=(16, 26), cola2=(4, 24 + 8 * onda(t, 40)))
        return Anim(f, 160, 0)

    def E1(self):       # bufido: se infla, encoge el cuello y ensena los dientes (en el 6)
        def f(t):
            k = curva(t, (0, 0), (6, 1), (22, .85), (34, 0)); v = onda(t, 4) * k; q = self.q
            return self.P(y=.8 * q * k, z=1.4 * q * k, alza=3 * k, h=(-6 * k + v, 0, 2 * v), hd=(0, 1.0 * q * k), jaw=34 * k, ore=(26 * k, 24 * k), cola=(24 * k, 14 * onda(t, 10) * k), rf=dict(z=-.6 * q * k))
        return Anim(f, 34)

    def A3(self):       # hogaza: se sienta sobre sus patas y mira fatal
        def f(t):
            w = suave(t, 0, 24); p = max(0, t - 24); q = self.q; pa = lambda: dict(ang=(-10 * w, 60 * w, -50 * w), y=-1.2 * q * w)
            return self.P(y=(4.4 + .1 * onda(p, 40)) * q * w, h=(3 * w, 16 * curva(p % 160, (0, 0), (30, 0), (36, 1), (76, 1), (82, -.8), (120, -.8), (128, 0), (160, 0)) * w, 0), hd=(.6 * q * w, .5 * q * w), ore=(0, 14 * w + 8 * tramo(p % 80, 50, 52, 53, 56)), rf=pa(), lf=pa(), rh=pa(), lh=pa(), cola=(14 * w, 40 * w), cola2=(0, 44 * w))
        return Anim(f, 184, 24)


class Gineta(Serval):
    def A2(self):       # de pie, a ver que pasa
        def f(t):
            K = suave(t, 0, 14); p = max(0, t - 14); g = 26 * curva(p % 80, (0, 0), (10, 1), (34, .9), (46, -1), (70, -.9), (80, 0))
            return self.P(**PandaRojo.erguido(self, K, h=((-4 + 2 * onda(p, 20)) * K, g, 0), ore=(-12 * K, 0), cola2=(0, 14 * onda(p, 40) * K)))
        return Anim(f, 94, 14)

    def A3(self):       # marca haciendo el pino (sube en el 12, baja en el 56)
        def f(t):
            K = tramo(t, 4, 14, 52, 64); v = onda(t, 14) * K; q = self.q
            return self.P(alza=-72 * K, y=-3.4 * q * K, z=-3.2 * q * K, gui=5 * v, h=(-48 * K, 6 * v, 0), hd=(-.6 * q * K, -.8 * q * K), rf=dict(x=.3 * K), lf=dict(x=.3 * K), rh=dict(ang=((30 + 8 * v) * K, 30 * K, 20 * K)), lh=dict(ang=((30 - 8 * v) * K, 30 * K, 20 * K)), cola=(20 * K, 12 * v), cola2=(8 * K, 14 * v))
        return Anim(f, 66)

    def A4(self):
        return _rastrea(self, 18)

    def A6(self):
        return self.lame()
    A7 = None

    def V2(self):       # trepa pegada al tronco
        def f(t):
            a, b = onda(t, 12), onda(t, 12, .5); m = lambda r: dict(ang=(-62 + 24 * r, 30, 26), ab=16); p = lambda r: dict(ang=(-24 + 22 * r, 44, 20), ab=18)
            return self.P(alza=78, y=-2.0 * self.q, gui=4 * a, h=(-22, 0, 0), rf=m(a), lf=m(b), rh=p(b), lh=p(a), cola=(-6, 10 * a), cola2=(4, 12 * b))
        return Anim(f, 12, 0)


class Orix(Gacela):
    def A1(self):       # esgrima: barre el aire con los cuernos, a un lado y a otro
        def f(t):
            K = tramo(t, 0, 10, 66, 80); s = onda(t, 28) * K; q = self.q
            return self.P(alza=-4 * K, y=.6 * q * K, n=(26 * K, 26 * s, 0), h=(34 * K, 10 * s, 16 * s), ore=(18 * K, 0), cola=(24 * K, 16 * onda(t, 14) * K), rf=dict(z=-1.6 * q * K, x=.5 * K), lf=dict(z=.8 * q * K, x=.5 * K))
        return Anim(f, 80)

    def V1(self):       # en guardia: barbilla al pecho y las dos espadas al frente
        def f(t):
            r = onda(t, 24)
            return self.P(alza=-4, y=.6 * self.q, n=(24 + 2 * r, 6 * onda(t, 48), 0), h=(42, 0, 0), ore=(20, 0), cola=(30, 20 * onda(t, 12)), rf=dict(z=-1.4 * self.q, x=.5), lf=dict(x=.5))
        return Anim(f, 48, 0)

    def ATAQUE(self):   # estocada de abajo arriba (toca en el 6)
        def f(t):
            q = self.q; c = curva(t, (0, 0), (3, 1), (5, .8), (7, 0)); g = curva(t, (3, 0), (6, 1), (8, .8), (14, 0))
            return self.P(z=(1.8 * c - 3.6 * g) * q, y=.8 * q * c, alza=-6 * c + 5 * g, n=(30 * c + 24 * g, 0, 0), h=(44 * c + 34 * g - 26 * curva(t, (6, 0), (9, 1), (14, 0)), 0, 0), ore=(24 * max(c, g), 0), cola=(40 * g, 0), rf=dict(z=-1.8 * q * g), rh=dict(z=1.6 * q * g, pie=14 * g))
        return Anim(f, 14)


class Tarsio(Lemur):
    def A1(self):       # gira la cabeza casi del todo, primero a un lado y luego al otro
        def f(t):
            g = 165 * curva(t, (8, 0), (22, 1), (46, 1), (62, -1), (88, -1), (104, 0)); k = tramo(t, 2, 10, 100, 110)
            return self.P(alza=8 * k, h=(-6 * k, g, 0), hd=(-.5 * k, 0), ore=(0, 10 * onda(t, 22) * k), cola=(0, 10 * onda(t, 55) * k))
        return Anim(f, 112)

    def A2(self):       # atrapa un bicho en el aire y se lo come (zarpazo en el 14)
        def f(t):
            S = suave(t, 0, 8) * (1 - suave(t, 68, 78)); z = curva(t, (9, 0), (14, 1), (20, 0)); w = tramo(t, 18, 24, 62, 70); m = onda(t, 6)
            a = lambda: dict(ang=((-52 - 66 * z - 30 * w) * S, (46 - 30 * z + 26 * w) * S, 16 * S), ab=(-6 + 10 * w) * S)
            return self.P(**self.erguido(S, h=((-14 * z + (14 + 4 * m) * w) * S, 0, 5 * onda(t, 24) * w), jaw=(26 * z + (8 + 8 * m) * w), rf=a(), lf=a()))
        return Anim(f, 78)

    def A3(self):
        return PandaRojo.A2(self)

    def A5(self):
        return PandaRojo.A4(self)

    def A6(self):       # duerme hecho una bolita, con la cabeza colgando
        def f(t):
            w = suave(t, 4, 24); p = max(0, t - 24); r = onda(p, 60)
            return mezclar(self.P(), self.sentado(alza=30, h=(40 + 2 * r, 0, 6), ore=(24, 30), rf=dict(ang=(-30, 60, 10)), lf=dict(ang=(-30, 60, 10)), cola=(-10, 40), cola2=(0, 40)), w)
        return Anim(f, 144, 24)
    E0 = E1 = None

    def V1(self):       # agarrado al tronco, de pie contra la corteza
        def f(t):
            r = onda(t, 80); q = self.q
            return self.P(alza=70, y=-1.4 * q, h=(-12 + r, 24 * onda(t, 160), 0), ore=(0, 8 * tramo(t, 50, 52, 54, 58)), rf=dict(ang=(-58, 24, 20), ab=22), lf=dict(ang=(-50, 24, 20), ab=22), rh=dict(ang=(-52, 84, 10), ab=26), lh=dict(ang=(-48, 84, 10), ab=26), cola=(-14, 5 * r), cola2=(-4, 0))
        return Anim(f, 160, 0)

    def V2(self):       # en el aire: patas de atras estiradas y manos por delante
        def f(t):
            return self.P(alza=34, h=(-24, 0, 0), ore=(20, 0), rf=dict(ang=(-86, 14, 10), ab=-22), lf=dict(ang=(-86, 14, 10), ab=-22), rh=dict(ang=(56, 6, 10), ab=-10), lh=dict(ang=(62, 6, 10), ab=-10), cola=(26, 6 * onda(t, 8)), cola2=(-8, 0))
        return Anim(f, 8, 0)


class LagartoGorguera(Lagarto):
    @staticmethod
    def abre(k, v=0.0):
        """Abre la gorguera: 0 recogida contra el cuello, 1 en plato."""
        return {'left_frill': (0, (70 + v) * k, 0), 'right_frill': (0, -(70 + v) * k, 0), 'frill_low': (-(62 + v) * k, 0, 0)}

    def E0(self):       # el susto: se planta, abre el paraguas de golpe (en el 6) y sisea
        def f(t):
            k = curva(t, (2, 0), (6, 1.08), (9, 1), (42, 1), (54, 0)); K = tramo(t, 0, 7, 42, 54); v = onda(t, 5) * K
            d = self.pecho(K); d.update(self.cuello((-8 + v) * K, 0, 2 * v)); d.update(jaw=46 * k, z=-.6 * K, cola=(6 * K, 18 * onda(t, 12) * K), cola2=(0, 22 * onda(t, 12, -.2) * K), mas=self.abre(k, 3 * v))
            return self.P(**d)
        return Anim(f, 54)

    def V1(self):       # huye a dos patas con el paraguas abierto
        def f(t):
            b = onda(t, 8)
            return self.P(**self.tripode(1, rol=5 * b, gui=5 * onda(t, 8, .1), jaw=26, rf=dict(ang=(-10 + 8 * b, 20, 24), ab=-16), lf=dict(ang=(-10 - 8 * b, 20, 24), ab=-16), cola=(44, 14 * b), cola2=(6, 16 * onda(t, 8, -.2)), mas=self.abre(1, 4 * b), **self.cuello(-4, -5 * b)))
        return Anim(f, 8, 0)

    def A4(self):       # abre y cierra la gorguera dos veces para refrescarse
        def f(t):
            k = .8 * (tramo(t, 6, 14, 30, 38) + tramo(t, 46, 54, 70, 80)); d = self.pecho(tramo(t, 0, 8, 78, 90)); d['jaw'] = 10 * k; d['mas'] = self.abre(k)
            return self.P(**d)
        return Anim(f, 90)

    def ATAQUE(self):
        a = Lagarto.ATAQUE(self)

        def f(t):
            m = a.f(t); r = self.P(mas=self.abre(tramo(t, 0, 4, 9, 14)))
            for n in ('left_frill', 'right_frill', 'frill_low'):
                m[self.b.ruta[n]] = r[self.b.ruta[n]]
            return m
        return Anim(f, 14)


class DragonBarbudo(Lagarto):
    def A1(self):       # saluda: levanta una mano y da vueltas despacito
        def f(t):
            K = tramo(t, 0, 12, 82, 94); a = 2 * math.pi * t / 24.0; d = self.pecho(.7 * K)
            d.update(self.cuello(-8 * K, -10 * K, 6 * K)); d['rf'] = dict(ang=((-78 + 24 * math.sin(a)) * K, (34 + 14 * math.cos(a)) * K, 24 * K), ab=(-26 + 14 * math.cos(a)) * K); d['rol'] = 4 * K
            return self.P(**d)
        return Anim(f, 94)

    def A3(self):       # saca la barba e infla el cuello
        def f(t):
            k = tramo(t, 0, 12, 60, 76); v = onda(t, 12) * k; d = self.pecho(k); d.update(self.cuello((-16 + 3 * v) * k)); d['jaw'] = 16 * k; d['mas'] = {'beard': ((26 + 6 * v) * k, 0, 0)}
            return self.P(**d)
        return Anim(f, 76)

    def A6(self):
        return self.tumba(150, True)
    SENTADO = Reptil.SENTADO

    def E0(self):       # caza un grillo de un lametazo (en el 14)
        def f(t):
            k = tramo(t, 0, 8, 12, 18); g = curva(t, (10, 0), (14, 1), (18, .4), (24, 0)); m = tramo(t, 18, 22, 40, 46) * onda(t, 6)
            d = self.baja(.6 * k + .8 * g); d['z'] = (.8 * k - 2.4 * g) * self.q; d['jaw'] = 38 * curva(t, (9, 0), (13, 1), (16, 0)) + 6 + 6 * m if t < 46 else 0; d['jaw'] *= tramo(t, 0, 4, 42, 48)
            return self.P(**d)
        return Anim(f, 48)


class TortugaCaiman(TortugaGigante):
    def _bajar(self, k):
        return dict(n=(16 * k, 0, 0), h=(6 * k, 0, 0), hd=(1.0 * k, -.6 * k), alza=-3 * k, y=.6 * k)

    def NADAR(self):    # camina por el fondo, a manotazos lentos
        def f(t):
            a = lambda s: dict(ang=(-10 + 34 * onda(t, 32, s), 14, 20 + 10 * onda(t, 32, s + .25)), ab=8)
            return self.P(rol=3 * onda(t, 32), y=.3 * onda(t, 16), n=(-6, 6 * onda(t, 32, .2), 0), rf=a(0), lf=a(.5), rh=a(.5), lh=a(0), cola=(6, 16 * onda(t, 32, .1)), cola2=(0, 20 * onda(t, 32, -.1)))
        return Anim(f, 32, 0)

    def V1(self):       # pesca: boca de par en par, inmovil, y el gusanito bailando en la lengua
        def f(t):
            g = 34 * onda(t, 10) * tramo(t, 6, 14, 60, 70) + 20 * onda(t, 14) * tramo(t, 86, 92, 140, 150)
            return self.P(y=2.4, n=(2, 0, 0), h=(-34, 0, 0), jaw=48, mas={'lure': (10 * onda(t, 20), g, .6 * g)}, rf=dict(x=.8, z=-.8, y=-1.9), lf=dict(x=.8, z=-.4, y=-1.9), rh=dict(x=.8, z=.4, y=-1.9), lh=dict(x=.8, z=.8, y=-1.9), cola=(-6, 10))
        return Anim(f, 160, 0)

    def ATAQUE(self):   # cepo: estira el cuello de golpe y cierra (en el 6)
        def f(t):
            c = curva(t, (0, 0), (3, 1), (5, 0)); g = curva(t, (3, 0), (5.5, 1), (9, .8), (14, 0))
            return self.P(n=(-6 * c, 0, 0), h=(-16 * c - 6 * g, 0, 0), hd=(-.3 * g, 1.6 * c - 4.2 * g), z=.6 * c - 1.6 * g, alza=2 * g, jaw=curva(t, (0, 0), (4, 56), (5.5, 50), (6.5, 0), (14, 0)), cola=(8 * g, 0))
        return Anim(f, 14)

    def A3(self):       # al sol: se deja caer sobre la panza y estira cuello y patas
        def f(t):
            w = suave(t, 4, 40); p = max(0, t - 46); r = onda(p, 80); a = lambda x: dict(ang=(x * w, 4 * w, 26 * w), y=-1.6 * w, x=.5 * w)
            return self.P(y=(2.4 + .1 * r) * w, n=((8 + r) * w, 5 * w, 0), h=(-6 * w, 12 * w * onda(p, 160), 0), hd=(.8 * w, -1.0 * w), rf=a(-34), lf=a(-28), rh=a(36), lh=a(30), cola=(-4 * w, 14 * w + 4 * onda(p, 80) * w))
        return Anim(f, 206, 46)

    def A5(self):       # sacude la cabeza con la boca cerrada, como partiendo una rama
        def f(t):
            K = tramo(t, 0, 10, 56, 70); s = onda(t, 12) * tramo(t, 10, 14, 44, 54)
            return self.P(n=(6 * K, 16 * s, 0), h=(-8 * K, 12 * s, 14 * s), jaw=16 * curva(t % 24, (0, 1), (8, 0), (16, 0), (24, 1)) * K, rol=2 * s, cola=(4 * K, -14 * s))
        return Anim(f, 70)


# ---- grupo 15: aves y mar, tanda nueva
class Picozapato(Zancuda):
    abajo = dict(alza=-40, n=84, u=0, h=-10, y=2.4)
    peina = dict(n=(2, 44, 0), u=(0, 0, 0), h=(60, 66, 20))
    calma = .4

    def REPOSO(self):   # apenas respira; de vez en cuando, un giro de cabeza de robot
        def f(t):
            s = onda(t, 160); g = 30 * curva(t, (0, 0), (60, 0), (68, 1), (118, 1), (126, 0), (160, 0)); return self.P(y=.1 * s, n=(s, g * .2, 0), h=(2 - s, g * .8, 0), ala=dict(a=1 + s))
        return Anim(f, 160, 0)

    def A1(self):
        return self.atusa(120)

    def A2(self):       # estatua: ni pestanea
        def f(t):
            w = suave(t, 0, 20); s = onda(max(0, t - 20), 160); return self.P(alza=3 * w, n=((6 + .4 * s) * w, 0, 0), h=((14 - .4 * s) * w, 0, 0))
        return Anim(f, 340, 20)

    def reverencia(self, dur):
        def f(t):
            k = curva(t, (0, 0), (14, 1), (dur - 18, 1), (dur, 0)); c = tramo(t, 12, 16, dur - 24, dur - 18); v = onda(t, 5) * c
            return self.P(alza=-20 * k, y=1.0 * k, n=((54 + 2 * v) * k, 0, 0), h=(20 * k, 0, 9 * onda(t, 10) * c), jaw=(3 + 9 * max(0, v)) * k, ala=dict(a=18 * k, p=.1 * k), cola=(-12 * k, 10 * onda(t, 10) * c))
        return Anim(f, dur)

    def A3(self):
        return self.reverencia(80)

    def E0(self):
        return self.reverencia(60)

    def A4(self):
        return self.estira_alas(110)

    def A5(self):
        def f(t):
            w = suave(t, 0, 16); p = max(0, t - 20); s = onda(p, 80); return self.coja(w, y=(.3 + .1 * s) * w, n=((-10 + s) * w, 0, 0), h=(24 * w, 16 * onda(p, 160) * w, 0))
        return Anim(f, 180, 20)

    def A6(self):
        return self.sacude(70)

    def V1(self):       # de pesca: pico apuntando al agua, sin mover una pluma
        def f(t):
            s = onda(t, 160); return self.P(alza=-10, n=(34 + .5 * s, 0, 0), h=(-6 + .8 * s, 4 * onda(t, 160, .3), 0), jaw=2)
        return Anim(f, 160, 0)

    def ATAQUE(self):   # se deja caer entero, pico por delante (toca en el 6)
        def f(t):
            c = curva(t, (0, 0), (3, 1), (4, .8), (6, 0)); g = curva(t, (3, 0), (6, 1), (9, .9), (14, 0))
            return self.P(alza=6 * c - 44 * g, y=2.4 * g, z=1.0 * c - 2.6 * g, n=(-20 * c + 64 * g, 0, 0), h=(-10 * c - 20 * g, 0, 0), jaw=curva(t, (1, 0), (5, 34), (7, 0)), ala=dict(a=70 * g, p=.6 * g), cola=(-20 * g, 0))
        return Anim(f, 14)


class Secretario(Corredora):
    abajo = dict(alza=-46, n=110, u=0, h=-10, y=3.0)
    peina = dict(n=(2, 44, 0), u=(0, 0, 0), h=(64, 60, 20))
    SENTADO = None

    def P(self, pluma=0.0, **k):
        """pluma: cuanto abre el penacho (0..1)."""
        if pluma:
            m = dict(k.pop('mas', None) or {}); a = pluma
            m.update({'quill_0': (22 * a, -24 * a, 0), 'quill_1': (22 * a, 24 * a, 0), 'quill_2': (28 * a, 0, 0), 'quill_3': (18 * a, -30 * a, 0), 'quill_4': (18 * a, 30 * a, 0)}); k['mas'] = m
        return Corredora.P(self, **k)

    def A1(self):
        return self.picotea(110, 16.0)

    def A2(self):       # otea con el penacho en abanico
        a = self.otea(110)

        def f(t):
            m = a.f(t); r = self.P(pluma=tramo(t, 4, 12, 92, 106))
            for n in ('quill_0', 'quill_1', 'quill_2', 'quill_3', 'quill_4'):
                if self.b.ruta[n] in r:
                    m[self.b.ruta[n]] = r[self.b.ruta[n]]
            return m
        return Anim(f, 110)

    def A3(self):
        return self.atusa(110)

    def A4(self):
        return self.sacude(70)

    def A5(self):
        return self.estira_alas(100)

    def A6(self):
        return self.rasca_(100)

    def E0(self):       # pisotones: uno en el 8, otro en el 18 y otro en el 28
        def f(t):
            K = tramo(t, 0, 4, 32, 40); p = (t - 3) % 10.0 if 3 <= t < 33 else 0; u = curva(p, (0, 0), (3, 1), (5, 0), (10, 0)); d = int((t - 3) // 10) % 2 if t >= 3 else 0
            pa = dict(ang=(-60 * u, 74 * u, -8 * u), y=-1.6 * u); return self.P(pluma=K, alza=(8 + 6 * u) * K, y=(-.6 * u) * K, n=(20 * K, 0, 0), h=(26 * K, 6 * onda(t, 20) * K, 0), ala=dict(a=(56 + 20 * u) * K, p=.5 * K), cola=(10 * K, 0), **{('rh', 'lh')[d]: pa})
        return Anim(f, 40)

    def AGRESIVO(self):
        def f(t):
            return self.P(pluma=1, alza=6, n=(10 + 2 * onda(t, 24), 0, 0), h=(6, 10 * onda(t, 48), 0), ala=dict(a=20 + 4 * onda(t, 24)), jaw=6)
        return Anim(f, 48, 0)


class Correcaminos(Corredora):
    abajo = dict(alza=-22, n=74, u=0, h=-20, y=.8)
    peina = dict(n=(-4, 40, 0), u=(0, 0, 0), h=(60, 60, 20))
    SENTADO = Ave.SENTADO

    def A1(self):
        return self.otea(100)

    def A2(self):       # sube la cola de golpe, la baja despacio, y la cresta con ella
        def f(t):
            K = tramo(t, 0, 6, 82, 92); g = curva(t % 30, (0, 0), (4, 1), (10, .9), (30, 0)) * K; return self.P(alza=-4 * g, n=(-8 * g, 0, 0), h=(4 * g, 14 * onda(t, 60) * K, 0), cola=(58 * g, 0), cola2=(10 * g, 0), mas={'crest': (-40 * g, 0, 0)})
        return Anim(f, 92)

    def A3(self):
        return self.picotea(90, 10.0)

    def A4(self):       # de espaldas al sol, con las plumas levantadas
        def f(t):
            K = tramo(t, 0, 20, 136, 156); s = onda(t, 60); return self.P(alza=(-6) * K, y=.5 * K, n=(10 * K, 0, 0), h=((-10 + 2 * s) * K, 18 * onda(t, 120) * K, 0), ala=dict(a=(34 + 2 * s) * K, p=.12 * K, y=-6 * K), cola=(-16 * K, 0), mas={'crest': (20 * K, 0, 0)})
        return Anim(f, 156)

    def A5(self):
        return self.atusa(100)

    def A6(self):
        return self.sacude(60)

    def V1(self):       # a toda pastilla: todo en linea recta
        def f(t):
            return self.P(alza=-6, y=.7, n=(44, 0, 0), h=(-32, 0, 0), cola=(-8, 5 * onda(t, 8)), cola2=(-4, 0), ala=dict(a=12 + 3 * onda(t, 4)), mas={'crest': (22, 0, 0)})
        return Anim(f, 8, 0)
    ATAQUE = Ave.ATAQUE

    def E0(self):       # sacude a la presa contra el suelo (golpes en el 6, 14 y 22)
        def f(t):
            K = tramo(t, 0, 3, 26, 34); g = curva((t - 2) % 8.0, (0, 0), (4, 1), (8, 0)) * tramo(t, 1, 2, 24, 26); return self.P(**self.baja(K * (.35 + .6 * g), jaw=6 * K, cola=(30 * (1 - g) * K, 0), mas={'crest': (-30 * K, 0, 0)}))
        return Anim(f, 34)


class PajaroCarpintero(Voladora):
    tumba = 6
    bate = 58
    abajo = dict(alza=-18, n=40, h=10, y=1.0)
    peina = dict(n=(0, 0, 0), h=(36, 100, 14))

    def A1(self):
        return self.atusa(100)

    def A2(self):       # cresta arriba y chillido (en el 6 de cada 20)
        def f(t):
            K = tramo(t, 0, 5, 58, 66); g = curva(t % 20.0, (2, 0), (6, 1), (12, .5), (20, 0)) * K; return self.P(alza=(8 + 4 * g) * K, h=((-10 - 12 * g) * K, 0, 0), jaw=30 * g, ala=dict(a=8 * K + 10 * g), mas={'crest': (-34 * K, 0, 0)})
        return Anim(f, 66)

    def A3(self):
        return self.picotea(80, 8.0)

    def A4(self):
        return self.estira_ala(70)

    def A5(self):       # a saltitos en el sitio
        def f(t):
            K = tramo(t, 0, 4, 56, 62); u = t % 10.0; v = max(0, math.sin(math.pi * u / 10.0)) * K; return self.P(y=-2.4 * v, alza=6 * v, h=(0, 26 * onda(t, 40) * K, 0), ala=dict(a=12 * v), cola=(-10 * v, 0))
        return Anim(f, 62)

    def _tronco(self, **o):
        d = dict(alza=38, y=.4, z=-.4, rh=dict(ang=(-74, 40, 0), y=-1.4, z=-.6), lh=dict(ang=(-66, 40, 0), y=-1.4, z=-.6), cola=(-20, 0)); d.update(o); return self.P(**d)

    def V2(self):       # agarrado al tronco: taladra dos rafagas (del 10 al 34 y del 70 al 94) y escucha
        def f(t):
            k = tramo(t, 8, 10, 34, 36) + tramo(t, 72, 74, 98, 100); g = (.5 - .5 * math.cos(math.pi * t)) * k; e = tramo(t, 42, 46, 58, 62) + tramo(t, 104, 108, 120, 126)
            return self._tronco(alza=38 + 6 * g, h=((2 - 14 * g) * k + 2, 34 * e, 22 * e), hd=(0, (1.8 * g - .8) * k), z=-.4 + .5 * g, mas={'crest': (-14 * k, 0, 0)})
        return Anim(f, 128, 0)


class Gaviota(Voladora):
    tumba = 10
    bate = 40
    arriba = 10
    cuello_v = 30
    abajo = dict(alza=-22, n=74, h=-14, y=1.0)
    peina = dict(n=(-8, 44, 0), h=(64, 56, 20))

    def A1(self):
        return self.atusa(110)

    def A2(self):
        return self.picotea(90, 12.0)

    def A3(self):       # la gran carcajada: cabeza abajo, y de golpe al cielo
        def f(t):
            K = tramo(t, 0, 6, 86, 96); b = curva(t, (0, 0), (10, 1), (20, 1), (28, 0), (96, 0)); a = curva(t, (20, 0), (30, 1), (76, 1), (90, 0)); g = curva(t % 8.0, (0, 0), (3, 1), (8, 0)) * K
            return self.P(alza=(-8 * b + 6 * a), n=(46 * b - 18 * a - 3 * g * a, 0, 0), h=(-6 * b - 44 * a, 0, 0), jaw=(10 + 26 * g) * (a + .5 * b), ala=dict(a=12 * a + 3 * g), cola=(6 * a, 0))
        return Anim(f, 96)

    def A4(self):       # baile de la lluvia: pataleo para que salgan las lombrices
        def f(t):
            K = tramo(t, 0, 8, 86, 96); a, b = max(0, onda(t, 6)) * K, max(0, onda(t, 6, .5)) * K; return self.P(y=-.2 * K, rol=2.5 * onda(t, 6) * K, n=(20 * K, 0, 0), h=(24 * K, 16 * onda(t, 48) * K, 0), rh=dict(ang=(-24 * a, 40 * a, -16 * a), y=-.8 * a), lh=dict(ang=(-24 * b, 40 * b, -16 * b), y=-.8 * b))
        return Anim(f, 96)

    def A5(self):
        return self.sacude(60)

    def A6(self):       # duerme con el pico en la espalda
        def f(t):
            w = suave(t, 0, 24); p = max(0, t - 28); return self.acurruca(w, p, n=(-6 * w, 60 * w, 0), h=(16 * w, 104 * w, 0), hd=(0, 0), lh=dict(ang=(-46 * w, 118 * w, 18 * w), y=-.6 * w), x=-.5 * w)
        return Anim(f, 188, 28)

    def V2(self):       # con la comida robada: cuello encogido y a tragar
        def f(t):
            g = curva(t % 24.0, (0, 0), (5, 1), (10, 0), (24, 0)); return self.P(n=(-10 * g, 0, 0), h=(-34 * g, 0, 0), jaw=18 + 12 * g)
        return Anim(f, 24, 0)


class Cuervo(Voladora):
    tumba = 16
    bate = 44
    cuello_v = 24
    abajo = dict(alza=-22, n=74, h=-14, y=1.0)
    peina = dict(n=(-4, 44, 0), h=(62, 58, 20))

    def A1(self):
        return self.atusa(110)

    def A2(self):       # grazna inclinandose (en el 6 de cada 18)
        def f(t):
            K = tramo(t, 0, 5, 64, 74); g = curva(t % 18.0, (1, 0), (6, 1), (11, .6), (18, 0)) * K; return self.P(alza=-10 * g, n=(8 * K + 22 * g, 0, 0), h=(-20 * g, 0, 0), jaw=36 * g, ala=dict(a=6 * K + 14 * g), cola=(16 * g, 0))
        return Anim(f, 74)

    def A3(self):       # ladea la cabeza: ¿y eso que brilla?
        def f(t):
            K = tramo(t, 0, 6, 92, 102); l = curva(t, (6, 0), (10, 1), (34, 1), (38, -1), (62, -1), (66, .6), (90, .6), (100, 0)); return self.P(alza=-4 * K, n=(14 * K, 18 * l, 0), h=(6 * K, 16 * l, 34 * l), hd=(0, -.6 * abs(l)))
        return Anim(f, 102)

    def A4(self):       # brincos de lado
        def f(t):
            K = tramo(t, 0, 4, 64, 70); u = t % 12.0; v = max(0, math.sin(math.pi * u / 12.0)) * K; x = 2.2 * math.sin(math.pi * t / 24.0) * K; return self.P(x=x, y=-2.6 * v, rol=8 * onda(t, 24) * v, alza=6 * v, ala=dict(a=26 * v, p=.2 * v), cola=(-8 * v, 0))
        return Anim(f, 72)

    def A5(self):
        return self.sacude(60)

    def A6(self):
        return self.picotea(90, 12.0)

    def E0(self):       # deja el regalo en el suelo y saluda (suelta en el 14)
        def f(t):
            k = curva(t, (0, 0), (10, 1), (18, 1), (30, 0), (50, 0)); b = curva(t, (28, 0), (34, 1), (40, 1), (50, 0)); d = self.baja(k); d['jaw'] = 24 * curva(t, (10, 0), (14, 1), (22, 0)); d['ala'] = dict(a=40 * b, p=.2 * b); d['h'] = (d['h'][0] - 14 * b, 0, 10 * b); return self.P(**d)
        return Anim(f, 50)


class ElefanteMarino(Morsa):
    def _t(self, a=0.0, b=0.0, l=0.0):
        """La trompa: a levanta, b la punta, l de lado."""
        return {'trunk': (-a, l, 0), 'trunk_tip': (-b, l * .7, 0)}

    def REPOSO(self):
        def f(t):
            s = onda(t, 160); r = onda(t, 53.333); return self.P(y=-.3 * r, rol=1.0 * s, alza=.8 * r, h=(2 * onda(t, 53.333, .2), 9 * onda(t, 160, .2), -2 * s), mas=self._t(3 * r + 14 * tramo(t, 96, 100, 104, 110), 4 * onda(t, 53.333, -.15) + 24 * tramo(t, 97, 101, 105, 112), 5 * s))
        return Anim(f, 160, 0)

    def alza_(self, K, **o):
        """Pecho en alto como una torre, apoyado en las aletas."""
        d = dict(alza=26 * K, y=-3.7 * K, z=1.6 * K, h=(-14 * K, 0, 0), rf=dict(z=.6 * K, x=.5 * K), lf=dict(z=.6 * K, x=.5 * K)); d.update(o); return d

    def A1(self):       # bramido con la trompa inflada (cada 18)
        def f(t):
            K = tramo(t, 0, 6, 68, 80); g = curva(t % 18.0, (1, 0), (5, 1), (11, .8), (16, 0)) * K; v = onda(t, 3) * g
            return self.P(**self.alza_(.6 * K, h=((-18 - 14 * g + v) * K, 0, 2 * v), jaw=40 * g, mas=self._t(28 * g + 3 * v, 20 * g + 5 * v)))
        return Anim(f, 80)

    def A4(self):       # se echa arena por encima con una aleta (en el 12 de cada 24)
        def f(t):
            K = tramo(t, 0, 10, 98, 112); g = curva(t % 24.0, (4, 0), (9, -.3), (12, 1), (18, .3), (24, 0)) * K; return self.P(rol=-5 * K, h=(4 * K, 12 * K, 6 * K), lf=dict(ang=((20 + 50 * g) * K, 0, 20 * K), ab=(-20 - 50 * g) * K, y=-2.0 * max(0, g)), mas=self._t(6 * K, 0))
        return Anim(f, 112)

    def E0(self):       # siesta en la playa: se desparrama y ronca por la trompa
        def f(t):
            w = suave(t, 0, 30); p = max(0, t - 40); r = onda(p, 80); return self.P(y=(.5 - .5 * r) * w, rol=4 * w, h=((9 + 1.2 * r) * w, 12 * w, 8 * w), hd=(2.4 * w, -.4 * w), mas=self._t((-6 + 6 * r) * w, 10 * max(0, r) * w, 0))
        a = Anim(f, 200, 40); a.total = 600; return a

    def E1(self):       # pelea: se yergue y se deja caer de pecho (golpes en el 14 y en el 34)
        def f(t):
            K = tramo(t, 0, 5, 40, 50); u = (t - 2) % 20.0 if 2 <= t < 42 else 0; a = curva(u, (0, .2), (7, 1), (12, -.5), (16, 0), (20, .2)) * K; l = 14 * (1 if (t - 2) // 20 % 2 == 0 else -1) * tramo(u, 6, 10, 13, 18) * K
            return self.P(**self.alza_(max(0, a) + .25 * K, z=2.4 * max(0, a) + 4 * min(0, a) * 1.6, h=((-24 * max(0, a) - 34 * min(0, a)) * K, l, l * .8), jaw=34 * K * (.5 + .5 * max(0, a)), mas=self._t(24 * K, 16 * K, l)))
        return Anim(f, 50)

    def ATAQUE(self):
        def f(t):
            c = curva(t, (0, 0), (4, 1), (6, 0)); g = curva(t, (4, 0), (7, 1), (10, .7), (14, 0)); return self.P(**self.alza_(.9 * c, z=2 * c - 3 * g, h=(-24 * c + 22 * g, 0, 0), jaw=34 * c, mas=self._t(20 * c, 10 * c)))
        return Anim(f, 14)


class Beluga(Cetaceo):
    golpe = .8

    def P(self, m=0.0, **k):
        """m: cuanto se deforma la frente."""
        r = Cetaceo.P(self, **k)
        if m:
            r[self.b.ruta['melon']] = np.array([0, -.5 * m, -.7 * m, -10 * m * RAD, 0, 0])
        return r

    def A1(self):
        return self.planea(150)

    def A2(self):       # canta: la frente bota como un flan
        def f(t):
            K = tramo(t, 0, 12, 96, 110); v = onda(t, 6) * K; return self.P(m=v, gui=6 * onda(t, 88) * K, h=(4 * K, 18 * onda(t, 88, -.06) * K, 0), jaw=(8 + 7 * onda(t, 11)) * K, ale=((10 * K, 6 * K), (10 * K, 6 * K)))
        return Anim(f, 110)

    def A3(self):       # dice que si y dice que no: es la unica que puede
        def f(t):
            K = tramo(t, 0, 8, 88, 100); s = tramo(t, 6, 10, 40, 46); n = tramo(t, 48, 52, 84, 90); return self.P(h=(16 * onda(t, 14) * s, 30 * onda(t, 16) * n, 0), jaw=5 * K, ale=((8 * K, 0), (8 * K, 0)))
        return Anim(f, 100)

    def A4(self):
        return self.estira(110)

    def A5(self):
        return self.balancea(140, 40)

    def anillo(self, dur):   # frunce la boca y sopla un aro (en el 16)
        def f(t):
            c = curva(t, (0, 0), (10, 1), (15, 1), (18, -.8), (30, 0)); K = tramo(t, 0, 8, dur - 14, dur); return self.P(m=c, alza=(6 + 3 * c) * K, z=(1.0 * c) * K, h=(-8 * c, 0, 0), jaw=curva(t, (12, 0), (16, 20), (22, 4), (30, 0)), ale=((16 * K, -10 * K), (16 * K, -10 * K)), cola=(4 * K, 0))
        return Anim(f, dur)

    def A6(self):
        return self.anillo(60)

    def E0(self):
        return self.salto(40, 40)


class TiburonMartillo(Cetaceo):
    def P(self, fl=0.0, **k):
        """fl: giro lateral de la aleta de la cola."""
        m = dict(k.pop('mas', None) or {}); r = Cetaceo.P(self, mas=m, **k); r[self.b.ruta['tail_fin']] = np.array([0, 0, 0, 0, fl * RAD, 0]); return r

    def _onda(self, t, per, g, K=1.0):
        s = lambda a: onda(t, per, a) * K; return dict(gui=4 * g * s(.3), h=(0, -6 * g * s(.42), 0), cola=(0, 11 * g * s(0)), cola2=(0, 15 * g * s(-.15)), fl=20 * g * s(-.3))

    def REPOSO(self):
        def f(t):
            return self.P(y=.3 * onda(t, 80), ale=((4 * onda(t, 80), 0), (4 * onda(t, 80), 0)), **self._onda(t, 80, .7))
        return Anim(f, 160, 0)

    def NADAR(self):
        def f(t):
            return self.P(rol=2 * onda(t, 40, .2), ale=((3 * onda(t, 40), 0), (-3 * onda(t, 40), 0)), **self._onda(t, 40, 1.2))
        return Anim(f, 40, 0)

    def ATAQUE(self):
        def f(t):
            c = curva(t, (0, 0), (3, 1), (5, 0)); g = curva(t, (3, 0), (6, 1), (9, .8), (14, 0)); s = onda(t, 5) * tramo(t, 5, 6, 10, 13); return self.P(z=1.5 * c - 4 * g, alza=4 * c - 5 * g, gui=6 * s, h=(-14 * c, 26 * s, 0), jaw=curva(t, (1, 0), (4, 44), (6, 6), (10, 12), (14, 0)), cola=(0, -14 * s), cola2=(0, -18 * s), fl=-20 * s, ale=((16 * g, -12 * g), (16 * g, -12 * g)))
        return Anim(f, 14)

    def A1(self):
        return self.planea(150)

    def A2(self):       # detector de metales: barre el fondo con el martillo
        def f(t):
            K = tramo(t, 0, 16, 134, 150); s = onda(t, 36) * K; return self.P(alza=-12 * K, y=1.0 * K, gui=6 * s, h=(10 * K, 30 * s, 6 * s), cola=(8 * K, -10 * s), cola2=(4 * K, -12 * s), fl=-14 * onda(t, 36, -.2) * K, ale=((14 * K, 0), (14 * K, 0)))
        return Anim(f, 150)

    def A3(self):       # nada de lado, como hacen de verdad
        def f(t):
            K = tramo(t, 0, 24, 116, 140); return self.P(rol=64 * K, ale=((20 * K, 0), (-10 * K, 0)), **self._onda(t, 40, 1.0))
        return Anim(f, 140)

    def A4(self):
        def f(t):
            k = curva(t, (0, 0), (16, .6), (30, 1), (46, 1), (56, .1), (66, 0)); return self.P(h=(-16 * k, 0, 0), jaw=46 * k, alza=5 * k, ale=((-10 * k, -14 * k), (-10 * k, -14 * k)), **{a: v for a, v in self._onda(t, 66, .6).items() if a != 'h'})
        return Anim(f, 66)

    def A5(self):
        return self.balancea(140, 26)


class CangrejoErmitano(Cangrejo):
    def adorno(self, t, k=1.0):
        m = Cangrejo.adorno(self, t, k); m.update({'right_antenna': (8 * onda(t, 40), 8 * onda(t, 53.333), 0), 'left_antenna': (8 * onda(t, 40, .4), -8 * onda(t, 53.333, .3), 0)}); return m

    def dentro(self, K, t=0.0):
        """K=1: metido en casa, con la pinza grande de puerta."""
        p = {n: ('ang', 0, 0, 0) for n in ()}; p = {n: (-.62 * (abs(z['f'][0]) - abs(z['h'][0])) * K, -1.2 * K, -.75 * z['f'][2] * K) for n, z in self.zancas.items()}
        m = {'right_eye': (0, 2.6 * K, 1.4 * K, 40 * K, 0, 0), 'left_eye': (0, 2.6 * K, 1.4 * K, 40 * K, 0, 0), 'right_antenna': (0, .6 * K, 1.6 * K, 30 * K, 0, 0), 'left_antenna': (0, .6 * K, 1.6 * K, 30 * K, 0, 0)}
        b = self.brazos((-30 * K, -6 * K, 24 * K), (-34 * K, -10 * K, 22 * K), True); b['right_claw'] = (.9 * K, .2 * K, 2.6 * K) + b['right_claw']; b['left_claw'] = (-.9 * K, -1.2 * K, 2.2 * K) + b['left_claw']; m.update(b); m['shell'] = (0, .9 * K, -2.4 * K, -8 * K, 0, 0); return dict(y=1.1 * K, pies=p, mas=m)

    def V1(self):
        def f(t):
            d = self.dentro(1); a = .9 * tramo(t % 160, 90, 96, 116, 122); d['mas']['right_eye'] = (0, 2.6 - 1.6 * a, 1.4 - .8 * a, 40 - 34 * a, 0, 0); return self.P(**d)
        return Anim(f, 160, 0)

    def A5(self):       # se mete en casa un momento y se asoma
        def f(t):
            return self.P(**self.dentro(curva(t, (0, 0), (8, 1), (62, 1), (78, .35), (92, .35), (108, 0)), t))
        return Anim(f, 110)

    def E0(self):       # mudanza: suelta la concha, se escurre fuera y se mete en la otra (cambio en el 30)
        def f(t):
            K = curva(t, (0, 0), (14, 1), (26, 1), (30, 1), (46, 0), (60, 0)); w = onda(t, 6) * tramo(t, 4, 8, 48, 56); m = self.adorno(t); m['shell'] = (0, 1.5 * K, 6.5 * K, -12 * K, 8 * w, 0); return self.P(z=-1.2 * K, rol=4 * w, gui=8 * w, mas=m)
        return Anim(f, 60)


# ---- grupo 17: bichos y pequenos
class Insecto(Artropodo):
    """Con alas de lamina: 'right_wing' delante y 'right_wing_low' detras."""
    boca_z = -3.0

    def hay(self, m):
        return {k: v for k, v in m.items() if k in self.b.ruta}

    def ant(self, d=(0, 0, 0), i=(0, 0, 0)):
        return self.hay(dict(right_antenna=(d[0], d[1], d[2]), left_antenna=(i[0], -i[1], -i[2])))

    def alas(self, sube, gira=0, sube2=None, gira2=None):
        m = {}
        for l, s in (('right', -1), ('left', 1)):
            m[l + '_wing'] = (0, s * gira, -s * sube); m[l + '_wing_low'] = (0, s * (gira if gira2 is None else gira2), -s * (sube if sube2 is None else sube2))
        return self.hay(m)

    def adorno(self, t, k=1.0):
        return self.ant((6 * onda(t, 53.333) * k, 8 * onda(t, 80) * k, 0), (6 * onda(t, 40) * k, 8 * onda(t, 160) * k, 0))

    def recogidas(self, k=1.0):
        """Las patas colgando y plegadas para volar."""
        return {n: ('ang', (-12 if n[1] == '0' else 14 if n[1] == '2' else 0) * k, 30 * k, 34 * k) for n in self.zancas}

    def ATAQUE(self):
        def f(t):
            c = curva(t, (0, 0), (3, 1), (5, 0)); g = curva(t, (3, 0), (6, 1), (9, .7), (14, 0)); return self.P(z=.6 * c - 1.4 * g, alza=5 * c - 7 * g, h=(-8 * c + 14 * g, 0, 0), mas=self.ant((24 * g, 0, 0), (24 * g, 0, 0)))
        return Anim(f, 14)

    def limpia_antena(self, dur):
        """Se pasa una antena por la pata de delante."""
        def f(t):
            K = tramo(t, 0, 12, dur - 12, dur); u = curva((t - 12) % 26.0, (0, 0), (16, 1), (26, 0)) * tramo(t, 11, 14, dur - 20, dur - 12); m = self.adorno(t, 1 - K); m.update(self.ant((0, 6 * K, 0), ((26 + 22 * u) * K, 10 * K, 0)))
            z = self.zancas['l0']; return self.P(alza=3 * K, h=(8 * K, -6 * K, 10 * K), pies={'l0': (-(abs(z['f'][0]) - 1.1) * K, (-2.6 + 1.1 * u) * K, (self.boca_z - z['f'][2] - .8 * u) * K)}, mas=m)
        return Anim(f, dur)


class Mariposa(Insecto):
    boca_z = -2.4

    def reposo_alas(self, t):
        return self.alas(10 + 16 * onda(t, 80), 0, 10 + 14 * onda(t, 80, -.06))

    def adorno(self, t, k=1.0):
        m = Insecto.adorno(self, t, k); m.update(self.reposo_alas(t)); return m

    def con(self, t, ala, k=1.0, **o):
        m = Insecto.adorno(self, t, k); m.update(ala); m.update(o); return m

    def VOLAR(self):
        def f(t):
            u = 2 * math.pi * t / 40.0; a = 4 + 48 * math.cos(u); b = 4 + 44 * math.cos(u - .5); m = self.alas(a, -8 * math.sin(u), b, -4 * math.sin(u - .5)); m.update(self.ant((-10 + 4 * math.sin(u), 0, 0), (-10 + 4 * math.sin(u), 0, 0))); m['tail'] = (8 + 8 * math.sin(u), 0, 0)
            return self.P(y=1.3 * math.sin(u), alza=16 + 5 * math.cos(u), pies=self.recogidas(), mas=m)
        return Anim(f, 40, 0)

    def PLANEAR(self):
        def f(t):
            m = self.alas(-20 + 3 * onda(t, 20), -6, -18 + 3 * onda(t, 20, -.1), 0); m['tail'] = (6, 0, 0); return self.P(alza=8, rol=4 * onda(t, 40), pies=self.recogidas(), mas=m)
        return Anim(f, 40, 0)

    def A1(self):       # abre y cierra las alas muy despacio, luciendolas
        def f(t):
            K = tramo(t, 0, 10, 110, 120); a = curva(t % 40.0, (0, 0), (18, 1), (26, 1), (40, 0)); return self.P(rol=2 * onda(t, 60) * K, mas=self.con(t, self.alas(10 + (36 - 78 * a) * K, 0, 10 + (36 - 74 * a) * K)))
        return Anim(f, 120)

    def A2(self):       # desenrolla la trompa y bebe
        def f(t):
            K = tramo(t, 0, 14, 96, 110); v = onda(t, 9) * K; return self.P(alza=-10 * K, y=.4 * K, h=(18 * K, 0, 0), mas=self.con(t, self.alas(10 + (26 + 6 * onda(t, 36)) * K), 1, trompa=((-14 + 6 * v) * K, 0, 0)))
        return Anim(f, 110)

    def A3(self):
        return self.limpia_antena(100)

    def A4(self):       # toma el sol con las alas planas
        def f(t):
            K = tramo(t, 0, 24, 140, 160); return self.P(y=.5 * K, alza=4 * K, mas=self.con(t, self.alas(10 + (-44 + 3 * onda(t, 50)) * K, -4 * K, 10 + (-40 + 3 * onda(t, 50)) * K)))
        return Anim(f, 160)

    def A5(self):       # tirita para calentar motores
        def f(t):
            K = tramo(t, 0, 8, 54, 64); return self.P(y=.1 * onda(t, 2.6667) * K, mas=self.con(t, self.alas(10 + (2 + 13 * onda(t, 2.6667)) * K, 0, 10 + (2 + 11 * onda(t, 2.6667, -.1)) * K)))
        return Anim(f, 64)

    def A6(self):       # duerme con las alas juntas
        def f(t):
            K = tramo(t, 0, 24, 150, 170); return self.P(y=.7 * K, mas=self.con(t, self.alas(10 + (38 + 1.5 * onda(t, 70)) * K, 0, 10 + (42 + 1.5 * onda(t, 70)) * K), 1 - .8 * K, tail=(6 * K, 0, 0)))
        return Anim(f, 170)


class Libelula(Insecto):
    boca_z = -3.0

    def adorno(self, t, k=1.0):
        c = 5 * onda(t, 80) * k; g = 14 * curva(t % 80.0, (0, 0), (30, 0), (34, 1), (48, 1), (52, -1), (66, -1), (70, 0), (80, 0)) * k; m = self.alas(1.5 * onda(t, 40), 0); m.update(tail=(c, 0, 0), tail2=(c * .5, 0, 0), head=(0, 0, g)); return m

    def VOLAR(self):
        def f(t):
            u = 2 * math.pi * t / 40.0; m = self.alas(6 + 34 * math.cos(u), -6 * math.sin(u), 6 + 34 * math.cos(u + 2.4), -6 * math.sin(u + 2.4)); m.update(tail=(2 * math.sin(u), 0, 0)); return self.P(y=.25 * math.sin(u), alza=3, pies=self.recogidas(1.15), mas=m)
        return Anim(f, 40, 0)
    PLANEAR = None

    def A1(self):       # mira en redondo: solo gira la cabeza
        def f(t):
            K = tramo(t, 0, 5, 84, 92); n = min(8, int(t // 10)); s = (0, 1, .2, -1, -1, .6, 1, -.4, 0, 0); g = s[n] + (s[n + 1] - s[n]) * suave(t % 10, 6, 10); m = self.adorno(t, 1 - K); m['head'] = (6 * K, 26 * g * K, 46 * g * K); return self.P(mas=m)
        return Anim(f, 92)

    def A2(self):       # se limpia los ojos con las dos patas de delante
        def f(t):
            K = tramo(t, 0, 12, 90, 102); r = onda(t, 9) * tramo(t, 10, 16, 84, 90); m = self.adorno(t, 1 - K); m['head'] = ((16 + 9 * r) * K, 0, 8 * onda(t, 36) * K); z = self.zancas['l0']; p = (-(abs(z['f'][0]) - 1.6) * K, (-3.0 - .7 * r) * K, (-3.4 - z['f'][2]) * K); return self.P(alza=5 * K, pies={'l0': p, 'r0': p}, mas=m)
        return Anim(f, 102)

    def A3(self):       # el obelisco: apunta la cola al sol para no achicharrarse
        def f(t):
            K = tramo(t, 0, 24, 130, 150); r = onda(t, 60); m = self.alas((-14 + 2 * r) * K, -12 * K); m.update(tail=((62 + 2 * r) * K, 0, 0), tail2=(8 * K, 0, 0), tail3=(6 * K, 0, 0), head=(-14 * K, 0, 0)); return self.P(alza=-16 * K, y=-.4 * K, mas=m)
        return Anim(f, 150)

    def A4(self):       # zumba con las alas para entrar en calor
        def f(t):
            K = tramo(t, 0, 6, 60, 70); v = onda(t, 2.5); m = self.alas(12 * v * K, 0, -12 * v * K); m['tail'] = (6 * onda(t, 20) * K, 0, 0); return self.P(y=.08 * v * K, mas=m)
        return Anim(f, 70)

    def A5(self):       # baja las alas hacia delante, a golpecitos
        def f(t):
            a = curva(t, (0, 0), (8, .35), (18, .35), (26, .7), (36, .7), (44, 1), (74, 1), (90, 0)); m = self.alas(-24 * a, -20 * a, -24 * a, -26 * a); m['head'] = (8 * a, 0, 14 * onda(t, 45) * a); return self.P(alza=-3 * a, mas=m)
        return Anim(f, 90)

    def A6(self):
        return self.encoge(160, 1.0, .16)


class Mantis(Insecto):
    boca_z = -5.6

    def garras(self, c=(0, 0, 0), h=0, p=0, i=None):
        """c: giro de la coxa (adelante negativo, abrir, ladear); h: muslo (negativo sube); p: abrir la navaja (0 plegada, 150 recta)."""
        i = i or (c, h, p); m = {}
        for l, s, (c_, h_, p_) in (('right', -1, (c, h, p)), ('left', 1, i)):
            m[l + '_claw'] = (c_[0], -s * c_[1], -s * c_[2]); m[l + '_hand'] = (h_, 0, 0); m[l + '_pincer'] = (-p_, 0, 0)
        return m

    def adorno(self, t, k=1.0):
        m = Insecto.adorno(self, t, k); r = 3 * onda(t, 80) * k; m.update(self.garras((r, 0, 0), -r)); g = curva(t % 160.0, (0, 0), (30, 0), (36, 1), (70, 1), (76, -1), (118, -1), (124, 0), (160, 0)) * k; m['head'] = (0, 34 * g, 12 * g); m['tail'] = (1.5 * onda(t, 80) * k, 0, 0); return m

    def con(self, t, k, **o):
        m = self.adorno(t, k); m.update(o); return m

    def V1(self):       # se balancea como una hoja con el viento
        def f(t):
            a = onda(t, 26.667) + .35 * onda(t, 80); m = self.garras((-4, -4, 0), -8); m['head'] = (0, -4 * a, -5 * a); m.update(self.ant((8, 0, 0), (8, 0, 0))); return self.P(x=1.5 * a, rol=6 * a, y=.3 + .25 * onda(t, 40), mas=m)
        return Anim(f, 80, 0)

    def V2(self):       # cae con las alas abiertas
        def f(t):
            v = onda(t, 4); m = self.garras((-24, 0, 0), 10, 20); m.update(self.abre_alas(1, 20 * v)); return self.P(alza=14, pies=self.recogidas(.7), mas=m)
        return Anim(f, 4, 0)

    def abre_alas(self, k, sube=0):
        m = self.alas((26 + sube) * k, 92 * k); m.update(right_elytron=(16 * k, -62 * k, 0), left_elytron=(16 * k, 62 * k, 0)); return m

    def A1(self):
        def f(t):
            K = tramo(t, 0, 10, 126, 140); a = (onda(t, 28) + .3 * onda(t, 70)) * K; m = self.garras((-4 * K, -4 * K, 0), -8 * K); m['head'] = (0, -4 * a, -5 * a); return self.P(x=1.6 * a, rol=6 * a, mas=m)
        return Anim(f, 140)

    def A2(self):       # se repasa una navaja con la boca
        def f(t):
            K = tramo(t, 0, 14, 96, 110); r = onda(t, 10) * tramo(t, 12, 18, 90, 96); m = self.con(t, 1 - K); m.update(self.garras((0, 0, 0), 0, 0, ((-22 * K, -14 * K, 0), (-38 + 9 * r) * K, 26 * K))); m['head'] = ((26 + 6 * r) * K, -18 * K, 8 * K); return self.P(alza=3 * K, mas=m)
        return Anim(f, 110)

    def A3(self):       # zarpazos al aire: uno, otro y los dos
        def f(t):
            g = lambda t0: curva(t, (t0, 0), (t0 + 6, -.35), (t0 + 9, 1), (t0 + 13, .8), (t0 + 20, 0)); a, b, c = g(8), g(28), g(50); d, i = a + c, b + c; J = lambda k: ((-58 * k, 0, 0), 24 * k, 118 * max(0, k)); D = J(d); m = self.con(t, .3); m.update(self.garras(D[0], D[1], D[2], J(i))); m['head'] = (10 * (d + i) * .5, 14 * (b - a), 0); return self.P(z=-.9 * (d + i) * .5, alza=-4 * c, mas=m)
        return Anim(f, 78)

    def A4(self):       # ladea la cabeza hasta lo imposible
        def f(t):
            g = curva(t, (0, 0), (10, 1), (38, 1), (48, -1), (78, -1), (90, 0)); q = 6 * onda(t, 18) * abs(g); return self.P(rol=2 * g, mas=self.con(t, 1 - abs(g), head=(-6 * abs(g) + q * .3, 48 * g, (34 + q) * g)))
        return Anim(f, 92)

    def A5(self):       # se estira y ventila las alas
        def f(t):
            K = tramo(t, 0, 16, 70, 90); m = self.con(t, 1 - K); m.update(self.garras((-34 * K, -10 * K, 0), -10 * K, 60 * K)); m.update(self.abre_alas(.75 * K, 6 * onda(t, 6))); return self.P(alza=10 * K, y=-.6 * K, h=(-8 * K, 0, 0), mas=m)
        return Anim(f, 90)

    def A6(self):       # se peina una antena con la navaja
        def f(t):
            K = tramo(t, 0, 14, 90, 104); u = curva((t - 14) % 25.0, (0, 0), (17, 1), (25, 0)) * tramo(t, 13, 16, 86, 92); m = self.con(t, 1 - K); m.update(self.garras((0, 0, 0), 0, 0, ((-34 * K, 0, 0), (-46 + 22 * u) * K, 34 * K))); m.update(self.ant((0, 0, 0), ((40 + 26 * u) * K, 6 * K, 0))); m['head'] = (12 * K, -10 * K, 14 * K); return self.P(mas=m)
        return Anim(f, 104)

    def E0(self):       # amenaza: se alza, abre los brazos y las alas
        def f(t):
            K = curva(t, (0, 0), (6, 1.12), (10, 1), (46, 1), (60, 0)); v = onda(t, 14) * tramo(t, 8, 14, 42, 50); m = self.garras(((-52 + 3 * v) * K, -34 * K, 26 * K), -34 * K, 40 * K); m.update(self.abre_alas(K, 14 + 5 * onda(t, 4))); m['head'] = (6 * K, 0, 0); m['tail'] = (16 * K, 0, 0); return self.P(alza=26 * K, y=-.8 * K, x=.8 * v, rol=5 * v, mas=m)
        return Anim(f, 60)

    def AGRESIVO(self):
        def f(t):
            a = onda(t, 20); m = self.garras((-16 + 2 * a, -6, 0), -6, 14); m['head'] = (4, 0, 3 * a); return self.P(alza=5, x=.5 * a, rol=2 * a, mas=m)
        return Anim(f, 40, 0)

    def ATAQUE(self):
        def f(t):
            c = curva(t, (0, 0), (3, 1), (4.5, 0)); g = curva(t, (3, 0), (5, 1), (8, .9), (14, 0)); m = self.garras((14 * c - 66 * g, 0, 0), -14 * c + 26 * g, 126 * g); m['head'] = (12 * g, 0, 0); return self.P(z=1.0 * c - 2.6 * g, alza=4 * c - 9 * g, mas=m)
        return Anim(f, 14)


class EscarabajoHercules(Insecto):
    boca_z = -7.0

    def pinza(self, k, ab=0):
        """Cierra (k>0) o abre los dos cuernos."""
        return dict(thorax_horn=(10 * k - ab, 0, 0), horn=(-12 * k + ab, 0, 0))

    def adorno(self, t, k=1.0):
        m = Insecto.adorno(self, t, k); m.update(self.pinza(.35 * onda(t, 80) * k)); return m

    def abre(self, k, v=0):
        m = self.alas((14 + v) * k, 92 * k); m.update(right_elytron=(18 * k, 40 * k, 22 * k), left_elytron=(18 * k, -40 * k, -22 * k)); return m

    def A1(self):       # levanta el cuerno y lo ensena
        def f(t):
            K = tramo(t, 0, 12, 68, 80); v = onda(t, 28) * K; m = self.adorno(t, 1 - K); m.update(self.pinza(1.2 * onda(t, 14) * K, 8 * K)); return self.P(alza=(13 + 2 * v) * K, gui=9 * v, mas=m)
        return Anim(f, 80)

    def A2(self):
        return self.limpia_antena(100)

    def A3(self):       # abre los elitros y zumba
        def f(t):
            K = tramo(t, 4, 16, 74, 90); w = tramo(t, 16, 22, 66, 74); v = onda(t, 2.5) * w; m = self.adorno(t, 1 - K); m.update(self.abre(K, 26 * v)); return self.P(alza=5 * K, y=(-.5 + .1 * v) * K, mas=m)
        return Anim(f, 90)

    def A4(self):       # come fruta blanda, sin prisa
        def f(t):
            K = tramo(t, 0, 14, 96, 110); r = onda(t, 9) * K; m = self.adorno(t, 1); m.update(self.pinza(.4 * r, 6 * K)); return self.P(alza=-7 * K, y=.5 * K, z=.25 * r, h=((5 + 3 * r) * K, 0, 0), mas=m)
        return Anim(f, 110)

    def A5(self):       # estira una pata de atras y luego la otra
        def f(t):
            a, b = tramo(t, 4, 18, 40, 52), tramo(t, 56, 70, 92, 104); return self.P(alza=-3 * (a + b), rol=4 * (a - b), pies={'r2': (.8 * a, -1.6 * a, 2.4 * a), 'l2': (.8 * b, -1.6 * b, 2.4 * b)}, mas=self.adorno(t, 1.4))
        return Anim(f, 110)

    def A6(self):
        return self.encoge(170, 1.4, .3)

    def E0(self):       # el que gana: mete el cuerno por debajo, cierra y levanta (arriba del 16 al 30)
        def f(t):
            c = curva(t, (0, 0), (8, 1), (12, 1), (16, 0)); g = curva(t, (10, 0), (17, 1), (30, 1), (40, 0)); m = self.adorno(t, .3); m.update(self.pinza(1.5 * g, 10 * c)); return self.P(alza=-10 * c + 30 * g, z=1.2 * c - 1.8 * g, y=.5 * c - .3 * g, rol=3 * onda(t, 5) * g, mas=m)
        return Anim(f, 44)

    def E1(self):       # el que pierde: patalea en el aire
        def f(t):
            K = tramo(t, 12, 17, 32, 42); u = 2 * math.pi * t / 7.0; p = {n: ('ang', 22 * math.sin(u + 1.9 * int(n[1:]) + (2 if n[0] == 'l' else 0)) * K, (12 + 18 * math.cos(u + 1.9 * int(n[1:]) + (2 if n[0] == 'l' else 0))) * K, -14 * K) for n in self.zancas}; return self.P(alza=24 * K, rol=16 * onda(t, 14) * K, y=-1.5 * K, pies=p if K > .02 else None, mas=self.adorno(t))
        return Anim(f, 46)

    def ATAQUE(self):
        def f(t):
            c = curva(t, (0, 0), (4, 1), (6, 0)); g = curva(t, (4, 0), (7, 1), (10, .8), (16, 0)); m = self.pinza(1.4 * g, 10 * c); return self.P(z=.9 * c - 2.2 * g, alza=-9 * c + 20 * g, mas=m)
        return Anim(f, 16)


class CaracolGigante(Base):
    boca = False
    SENTADO = G0 = G1 = G2 = G3 = G4 = G5 = G6 = G7 = G8 = None

    def ojos(self, d=(0, 0, 0), i=(0, 0, 0), rd=0, ri=0):
        """(cabeceo, abrir, ladeo) de cada cuerno; r: metido hacia dentro (0..1)."""
        return {'right_eye': (0, 3.6 * rd, 2.4 * rd, d[0], -d[1], -d[2]), 'left_eye': (0, 3.6 * ri, 2.4 * ri, i[0], i[1], i[2])}

    def cuernos(self, t, k=1.0):
        m = self.ojos((8 * onda(t, 80) * k, 10 * onda(t, 53.333) * k, 5 * onda(t, 160) * k), (8 * onda(t, 53.333) * k, 10 * onda(t, 80) * k, 5 * onda(t, 80, .3) * k)); v = 14 * onda(t, 20) * k; m.update(right_palp=(v, 0, 0), left_palp=(-v, 0, 0)); return m

    def REPOSO(self):
        def f(t):
            m = self.cuernos(t); m['shell'] = (1.2 * onda(t, 80), 0, 1.5 * onda(t, 160)); return self.P(h=(3 * onda(t, 80), 8 * onda(t, 160), 0), hd=(0, -.3 * onda(t, 80)), mas=m)
        return Anim(f, 160, 0)

    def dentro(self, K, a=0.0, t=0.0):
        """K=1: metido del todo; a: asoma los cuernos."""
        J = K * (1 - a); m = self.ojos((30 * J, 0, 0), (30 * J, 0, 0), J, J); m.update(right_palp=(0, -.6 * J, 3.0 * J, 40 * J, 0, 0), left_palp=(0, -.6 * J, 3.0 * J, 40 * J, 0, 0)); m['head'] = (0, -2.3 * J, 6.8 * J + 1.2 * a * K, 0, 0, 0); m['tail'] = (0, -3.7 * K, -4.4 * K, 0, 0, 0); m['tail_tip'] = (0, 0, -2.6 * K, 0, 0, 0); m['shell'] = (0, -.15 * K, -.6 * K, 0, 0, 1.2 * onda(t, 40) * K * a); return dict(y=3.0 * K, mas=m)

    def V1(self):
        def f(t):
            return self.P(**self.dentro(1, .45 * tramo(t % 200, 110, 122, 150, 156), t))
        return Anim(f, 200, 0)

    def V2(self):       # pegado a la pared, cabeza arriba
        def f(t):
            m = self.cuernos(t); r = onda(t, 40); m['shell'] = (-3, 0, 2 * r); m['tail'] = (3 * r, 0, 0); return self.P(alza=90, y=-7.0, z=-2.6, h=(8 + 3 * r, 6 * onda(t, 80), 0), mas=m)
        return Anim(f, 80, 0)

    def A1(self):       # estira el cuello y mira alrededor
        def f(t):
            K = tramo(t, 0, 20, 104, 120); g = curva(t, (18, 0), (36, 1), (54, 1), (74, -1), (92, -1), (106, 0)); m = self.cuernos(t, 1 + .4 * K); return self.P(h=(-16 * K, 34 * g, 0), hd=(-1.0 * K, -1.4 * K), mas=m)
        return Anim(f, 120)

    def A2(self):       # raspa el suelo con la lengua
        def f(t):
            K = tramo(t, 0, 16, 96, 112); r = onda(t, 14) * K; m = self.cuernos(t); m.update(right_palp=(-24 * K + 16 * r, 0, 0), left_palp=(-24 * K - 16 * r, 0, 0)); return self.P(h=((9 + 4 * r) * K, 12 * onda(t, 56) * K, 0), hd=(.35 * K, -.4 * r), mas=m)
        return Anim(f, 112)

    def A3(self):       # esconde un cuerno, luego el otro
        def f(t):
            a, b = curva(t, (4, 0), (12, 1), (30, 1), (46, 0)), curva(t, (40, 0), (48, 1), (66, 1), (84, 0)); m = self.cuernos(t); m.update(self.ojos((18 * a, 0, 0), (18 * b, 0, 0), a, b)); return self.P(h=(5 * (a + b), 10 * (a - b), 0), mas=m)
        return Anim(f, 90)

    def A4(self):       # se mete en casa y se asoma
        def f(t):
            K = curva(t, (0, 0), (16, 1), (100, 1), (126, 0)); a = curva(t, (44, 0), (62, .6), (76, .6), (82, 0), (90, 0)); return self.P(**self.dentro(K, a, t))
        return Anim(f, 130)

    def A5(self):       # recoloca la casa
        def f(t):
            K = tramo(t, 0, 12, 86, 100); v = onda(t, 25) * K; m = self.cuernos(t); m['shell'] = (4 * onda(t, 50) * K, 8 * onda(t, 50) * K, 11 * v); return self.P(rol=-3 * v, h=(-4 * K, -6 * v, 0), mas=m)
        return Anim(f, 100)

    def A6(self):       # siesta dentro
        def f(t):
            K = curva(t, (0, 0), (22, 1), (176, 1), (200, 0)); d = self.dentro(K, 0, t); d['mas']['shell'] = (0, -.15 * K, -.6 * K, 1.2 * onda(t, 60) * K, 0, 0); return self.P(**d)
        return Anim(f, 200)

    def NADAR(self):
        def f(t):
            r = onda(t, 40); m = self.cuernos(t); m['tail'] = (12 * r, 0, 0); m['tail_tip'] = (14 * onda(t, 40, -.15), 0, 0); return self.P(y=.3 * r, h=(-6 - 6 * r, 0, 0), mas=m)
        return Anim(f, 40, 0)

    def ATAQUE(self):
        def f(t):
            c = curva(t, (0, 0), (5, 1), (8, 0)); g = curva(t, (5, 0), (9, 1), (18, 0)); return self.P(h=(-10 * c + 8 * g, 0, 0), hd=(0, 1.0 * c - 1.6 * g), mas=self.cuernos(t))
        return Anim(f, 18)


class Quokka(Marmota):
    cola_suelo = (4, 0)
    morro = 23.4

    def erguido(self, K, **o):
        q = self.q; d = dict(alza=34 * K, z=1.4 * q * K, y=-1.4 * q * K, rf=dict(ang=(-46 * K, 50 * K, 20 * K), ab=2 * K), lf=dict(ang=(-46 * K, 50 * K, 20 * K), ab=2 * K), cola=(24 * K, 0)); d.update(o); return d

    def A1(self):
        return PandaRojo.A1(self)

    def A2(self):       # roe una hoja a dos manos
        def f(t):
            K = tramo(t, 0, 12, 98, 110); r = onda(t, 8) * tramo(t, 12, 16, 92, 98); a = lambda v: dict(ang=((-66 + 4 * v) * K, -50 * K, 14 * K), ab=12 * K); return self.P(**self.erguido(K, h=((12 + 4 * r) * K, 6 * onda(t, 55) * K, 0), jaw=(5 + 5 * r) * K, rf=a(r), lf=a(-r), ore=(0, 6 * r)))
        return Anim(f, 110)

    def A3(self):       # se lava la cara a dos manos
        def f(t):
            K = tramo(t, 0, 12, 76, 88); w = tramo(t, 10, 16, 70, 76); r, l = onda(t, 12), onda(t, 12, .5); a = lambda v: dict(ang=((-112 + 12 * v * w) * K, (-82 + 14 * v * w) * K, 10 * K), ab=12 * K); return self.P(**self.erguido(K, h=((18 + 5 * r * w) * K, 7 * onda(t, 24) * w, 6 * l * w), ore=(8 * r * w, 0), rf=a(r), lf=a(l)))
        return Anim(f, 88)

    def A5(self):       # cabezadita: se le cierran los ojos y se sobresalta
        def f(t):
            K = curva(t, (0, 0), (20, .3), (34, .2), (56, .9), (66, 1), (69, -.4), (76, -.3), (90, 0)); return self.P(alza=-4 * max(0, K), y=.7 * self.q * max(0, K), h=(26 * K, 0, 7 * max(0, K)), ore=(14 * K, 8 * max(0, K)))
        return Anim(f, 90)

    def E0(self):       # posa para la foto: de pie, cabeza ladeada y boca abierta
        def f(t):
            K = curva(t, (0, 0), (9, 1.08), (13, 1), (84, 1), (98, 0)); g = curva(t, (14, 0), (22, 1), (46, 1), (56, -1), (78, -1), (88, 0)); b = abs(onda(t, 16)) * tramo(t, 12, 18, 76, 84)
            return self.P(**self.erguido(K, y=(-1.4 - .5 * b) * self.q * K, h=(-10 * K, 6 * g, 15 * g), jaw=15 * K, ore=(-6 * K, 8 * K), rf=dict(ang=((-52 - 12 * b) * K, -34 * K, 10 * K), ab=(-12 - 6 * b) * K), lf=dict(ang=((-52 - 12 * b) * K, -34 * K, 10 * K), ab=(-12 - 6 * b) * K), cola2=(0, 10 * onda(t, 32) * K)))
        return Anim(f, 98)
    E1 = V1 = None

    def SENTADO(self):
        def f(t):
            S = suave(t, 0, 12); p = max(0, t - 16); return self.P(**self.erguido(S, alza=(26 + onda(p, 80)) * S, y=.2 * S, h=((-4 + 2 * onda(p, 80)) * S, 14 * onda(p, 160) * S, 0), ore=(0, 6 * tramo(p % 80, 50, 52, 54, 58))))
        return Anim(f, 176, 16)


class Chinchilla(Ardilla):
    cola_suelo = (0, 0)
    morro = 23.5

    def erguido(self, K, **o):
        d = Ardilla.erguido(self, K); d.update(alza=50 * K, cola=(16 * K, 0), cola2=(-6 * K, 0)); d.update(o); return d

    def A1(self):       # bano de polvo: se tumba y rueda de un lado a otro
        def f(t):
            K = tramo(t, 0, 10, 84, 96); g = curva(t, (0, 0), (10, 1), (24, 1), (34, -1), (48, -1), (58, 1), (70, 1), (84, .0)); v = onda(t, 5) * K * abs(g)
            m = self.P(rol=(118 + 8 * v) * g, h=(14 * K, 0, 10 * v), ore=(24 * K, 10 * K), rf=dict(ang=((-26 + 16 * v) * K, 40 * K, 20 * K)), lf=dict(ang=((-26 - 16 * v) * K, 40 * K, 20 * K)), rh=dict(ang=((-10 + 18 * v) * K, 20 * K, 20 * K)), lh=dict(ang=((-10 - 18 * v) * K, 20 * K, 20 * K)), cola=(10 * K, 20 * v)); return self.apoyar(m) or m
        return Anim(f, 96)

    def A2(self):
        return PandaRojo.A2(self)

    def A3(self):
        return Wombat.roe(self, 100, 5.0)

    def A5(self):
        return PandaRojo.A1(self)

    def A6(self):
        return ovillo(self, 200)
    E0 = None

    def V1(self):       # en pleno salto
        def f(t):
            v = onda(t, 6); return self.P(alza=10, h=(-10, 0, 0), ore=(34, 6), rf=dict(ang=(-62 + 3 * v, 14, 20)), lf=dict(ang=(-56 + 3 * v, 14, 20)), rh=dict(ang=(56 + 3 * v, 14, 36)), lh=dict(ang=(62 + 3 * v, 14, 36)), cola=(-26, 0), cola2=(-16, 0))
        return Anim(f, 6, 0)

    def SENTADO(self):
        return PandaRojo.SENTADO(self)


class Jerbo(Ardilla):
    cola_suelo = (0, 0)
    morro = 23.4

    def erguido(self, K, **o):
        d = dict(alza=22 * K, z=.6 * K, y=-.9 * K, rf=dict(ang=(-34 * K, 40 * K, 20 * K)), lf=dict(ang=(-34 * K, 40 * K, 20 * K)), cola=(18 * K, 0)); d.update(o); return d

    def A1(self):       # gira cada oreja por su cuenta, como dos radares
        def f(t):
            K = suave(t, 0, 12) * (1 - suave(t, 88, 100)); a = curva(t % 44.0, (0, 0), (8, 1), (20, 1), (28, -1), (38, -1), (44, 0)) * K; m = self.P(**self.erguido(K, h=(-6 * K, 16 * a, 0)))
            m[self.b.ruta['right_ear']] = np.array([0, 0, 0, 10 * K * RAD, 52 * max(0, a) * RAD - 14 * max(0, -a) * RAD, -8 * a * RAD]); m[self.b.ruta['left_ear']] = np.array([0, 0, 0, 10 * K * RAD, -52 * max(0, -a) * RAD + 14 * max(0, a) * RAD, -8 * a * RAD]); return m
        return Anim(f, 100)

    def A2(self):       # escarba con las manitas y lanza la arena hacia atras con los pies
        def f(t):
            K = tramo(t, 0, 12, 92, 104); r, l = onda(t, 6), onda(t, 6, .5); c = curva(t % 34.0, (24, 0), (27, 1), (31, 0), (34, 0)) * K
            return self.P(alza=-34 * K, y=2.2 * K, z=-1.0 * K, h=((22 + 4 * r) * K, 0, 4 * onda(t, 12) * K), rf=dict(ang=((-10 + 34 * r) * K, 24 * K, 10 * K)), lf=dict(ang=((-10 + 34 * l) * K, 24 * K, 10 * K)), rh=dict(z=1.8 * c, y=-.5 * c), cola=(26 * K, 8 * onda(t, 24) * K), ore=(24 * K, 0))
        return Anim(f, 104)

    def A3(self):       # se lava la cara y se estira una oreja
        def f(t):
            K = tramo(t, 0, 12, 90, 102); r, l = onda(t, 9), onda(t, 9, .5); w = tramo(t, 46, 54, 78, 86); u = onda(t, 14) * w
            return self.P(**self.erguido(K, h=((18 + 6 * r * (1 - w)) * K, 8 * w, (16 + 5 * u) * w), rf=dict(ang=((-84 + 14 * r) * K, (64 - 16 * r) * K, 10 * K), ab=12 * K), lf=dict(ang=((-84 + 14 * l - 14 * w) * K, (64 - 16 * l) * K, 10 * K), ab=(12 - 10 * w) * K), ore=((30 + 14 * u) * w, -8 * w)))
        return Anim(f, 102)

    def A4(self):       # brinca en el sitio, de puro nervio
        def f(t):
            v = c = 0.0
            for t0, h in ((4, .6), (22, .8), (42, 1.2)):
                u = t - t0; c += curva(u, (0, 0), (5, 1), (7, 0), (15, 0), (17, .8), (20, 0)); v += h * max(0.0, 1 - ((u - 11) / 4.5) ** 2)
            g = 12 * onda(t, 36) * min(1, v); return self.P(y=1.8 * c - 9 * v, alza=-4 * c + 8 * v, gui=g, h=(-6 * v, 0, 0), ore=(20 * v - 8 * c, 0), rh=dict(ang=(26 * v, 10 * v, 40 * v)) if v > .02 else {}, lh=dict(ang=(26 * v, 10 * v, 40 * v)) if v > .02 else {}, cola=(-16 * v, 0), cola2=(-14 * v, 0))
        return Anim(f, 66)

    def A5(self):       # roe una semilla
        def f(t):
            K = tramo(t, 0, 10, 90, 100); r = onda(t, 5) * tramo(t, 10, 14, 86, 90); lle = curva(t % 40, (0, 1), (24, 1), (29, .4), (34, 1), (40, 1)); return self.P(**self.erguido(K, alza=12 * K, h=((12 + 5 * r) * K, 6 * onda(t, 50) * K, 0), rf=dict(ang=((-46 - 30 * lle) * K, (40 + 26 * lle) * K, 10 * K), ab=10 * K), lf=dict(ang=((-46 - 30 * lle) * K, (40 + 26 * lle) * K, 10 * K), ab=10 * K), ore=(4 * r, 0)))
        return Anim(f, 100)

    def A6(self):       # dormita sentado sobre los talones
        def f(t):
            K = tramo(t, 0, 22, 146, 168); r = onda(t, 56); return self.P(y=(2.2 + .15 * r) * K, alza=-6 * K, h=((38 + 2 * r) * K, 0, 6 * K), hd=(1.2 * K, .6 * K), ore=(46 * K, 6 * K), rf=dict(ang=(-30 * K, 60 * K, 10 * K)), lf=dict(ang=(-30 * K, 60 * K, 10 * K)), cola=(-4 * K, 24 * K), cola2=(0, 36 * K))
        return Anim(f, 168)
    E0 = None

    def V1(self):       # en el aire
        def f(t):
            v = onda(t, 6); return self.P(alza=8, h=(-8, 0, 0), ore=(36, 0), rf=dict(ang=(-30, 40, 20)), lf=dict(ang=(-30, 40, 20)), rh=dict(ang=(34 + 3 * v, 6, 50)), lh=dict(ang=(40 + 3 * v, 6, 50)), cola=(-14, 4 * v), cola2=(-10, 0))
        return Anim(f, 6, 0)


class AyeAye(Lemur):
    def dedo(self, r=0, l=0):
        return dict(right_finger=(r, 0, 0), left_finger=(l, 0, 0))

    def A1(self):       # sentado, tamborilea en el suelo y pega la oreja
        def f(t):
            K = tramo(t, 0, 12, 90, 104); d = onda(t, 4) * tramo(t, 12, 16, 40, 44) + onda(t, 4) * tramo(t, 58, 62, 78, 82); e = tramo(t, 42, 48, 54, 60)
            return self.P(alza=-9 * K, h=((22 - 6 * e) * K, 16 * e, 18 * e), hd=(1.4 * K, 0), ore=((-22 - 6 * e) * K, -10 * K), rf=dict(z=-1.8 * K, y=-.7 * max(0, d)), mas=self.dedo(-16 * K + 20 * d))
        return Anim(f, 104)

    def A2(self):
        return PandaRojo.A2(self)

    def V1(self):       # en el tronco: golpea con el dedo (0-30), escucha y rebusca en el agujero (40-60)
        def f(t):
            q = self.q; d = onda(t, 4) * tramo(t, 2, 5, 28, 31); e = tramo(t, 30, 34, 38, 42); s = tramo(t, 39, 43, 58, 63); g = onda(t, 6) * s
            return self.P(alza=70, y=-1.4 * q, h=(-14 + 10 * s, 14 * e, 16 * e), ore=(-26 - 6 * e, -12), jaw=8 * s, rf=dict(ang=(-62 - 12 * s, 26, 20 + 24 * abs(d)), ab=14), lf=dict(ang=(-46, 26, 20), ab=24), rh=dict(ang=(-52, 84, 10), ab=26), lh=dict(ang=(-48, 84, 10), ab=26), cola=(-14, 5 * onda(t, 64)), cola2=(-4, 0), mas=self.dedo(-24 * abs(d) - 40 * s + 14 * g))
        return Anim(f, 64, 0)
    V2 = E0 = E1 = SENTADO = None


class Fosa(Gineta):
    def A1(self):
        return _rastrea(self, 18)

    def A3(self):
        return self.lame()

    def A4(self):       # afila las unas, estirada
        def f(t):
            K = tramo(t, 0, 14, 76, 92); r, l = onda(t, 13), onda(t, 13, .5); q = self.q; return self.P(alza=-20 * K, y=1.6 * q * K, z=1.4 * q * K, h=(-14 * K, 0, 0), jaw=4 * K, ore=(10 * K, 0), rf=dict(z=(-3.6 + 1.1 * r) * q * K), lf=dict(z=(-3.6 + 1.1 * l) * q * K), cola=(26 * K, 8 * onda(t, 26) * K), cola2=(8 * K, 10 * onda(t, 26, -.2) * K))
        return Anim(f, 92)

    def A5(self):
        return self.tumba(.2)

    def A6(self):
        return _a(self.G5(), 90, 80)
    A7 = None

    def V3(self):       # baja del arbol cabeza abajo
        def f(t):
            a, b = onda(t, 14), onda(t, 14, .5); m = lambda r: dict(ang=(-40 + 22 * r, 20, 20), ab=16); p = lambda r: dict(ang=(38 + 20 * r, 24, -20), ab=18); return self.P(alza=-80, y=-3.4 * self.q, gui=4 * a, h=(-46, 0, 0), hd=(0, -.4), rf=m(a), lf=m(b), rh=p(b), lh=p(a), cola=(-8, 12 * a), cola2=(-6, 14 * b))
        return Anim(f, 14, 0)


# ---- grupo 18: raros de tierra, aves y mar
class Saiga(Gacela):
    def trompa(self, a=0, b=0, c=0):
        """a: levanta la nariz; b: dobla la punta; c: la menea a los lados."""
        return dict(trunk=(-a, c * .6, c * .4), trunk_tip=(-b, c, 0))

    def A1(self):       # hincha la nariz y olfatea el aire
        def f(t):
            K = tramo(t, 0, 12, 88, 102); r = onda(t, 9) * tramo(t, 10, 16, 82, 90); return self.P(n=(-10 * K, 14 * onda(t, 68) * K, 0), h=((-16 + 2 * r) * K, 8 * onda(t, 68) * K, 0), ore=(6 * K, 10 * K), mas=self.trompa((20 + 7 * r) * K, (18 + 14 * r) * K, 9 * onda(t, 18) * K))
        return Anim(f, 102)

    def A5(self):       # patea el suelo y levanta polvo (golpes cada 12)
        def f(t):
            K = tramo(t, 0, 8, 76, 88); p = curva(t % 12.0, (0, 0), (5, 1), (8, -.4), (12, 0)) * tramo(t, 6, 8, 74, 78); return self.P(alza=-3 * K, n=(14 * K, 0, 0), h=(6 * K, 0, 0), rf=dict(ang=((-34 * p + 6) * K, (44 * max(0, p)) * K, 10 * K)) if K > .02 else {}, cola=(30 * K, 10 * onda(t, 12)), mas=self.trompa(6 * p, 8 * p))
        return Anim(f, 88)

    def E0(self):       # estornudo (sale en el 18)
        def f(t):
            a = curva(t, (0, 0), (8, .5), (14, 1), (17, 1), (20, 0)); g = curva(t, (16, 0), (19, 1), (24, .5), (34, 0)); v = onda(t, 4) * tramo(t, 20, 22, 28, 34); return self.P(n=(-16 * a + 24 * g, 0, 0), h=(-18 * a + 22 * g, 0, 14 * v), ore=(24 * g, 20 * v), mas=self.trompa(26 * a - 10 * g, 26 * a - 20 * g, 24 * v))
        return Anim(f, 36)

    def V1(self):       # corre con la cabeza gacha y la nariz bamboleando
        def f(t):
            return self.P(alza=-2, n=(26, 0, 0), h=(-14, 0, 0), ore=(24, 0), cola=(26, 0), mas=self.trompa(4 + 5 * onda(t, 6), 8 * onda(t, 6, -.2), 5 * onda(t, 12)))
        return Anim(f, 12, 0)


class Binturong(PandaRojo):
    boca = True
    cola_suelo = (0, 0)
    morro = 23.5
    SENTADO = E0 = E1 = None

    def _bajar(self, k):
        return Tejon._bajar(self, k)

    def erguido(self, K, **o):
        d = dict(alza=62 * K, z=2.6 * K, y=-3.2 * K, rh=dict(z=-.6 * K, x=.5 * K), lh=dict(z=-.6 * K, x=.5 * K), rf=dict(ang=(-52 * K, 40 * K, 20 * K), ab=-6 * K), lf=dict(ang=(-52 * K, 40 * K, 20 * K), ab=-6 * K), cola=(44 * K, 0), cola2=(-6 * K, 0)); d.update(o); return d

    def A3(self):       # marca: pega el trasero al suelo y barre con la cola
        def f(t):
            K = tramo(t, 0, 12, 84, 98); s = onda(t, 24) * K; q = self.q; return self.P(alza=12 * K, y=1.6 * q * K, z=1.0 * s, gui=6 * s, rh=dict(z=-1.6 * K, x=1.0 * K), lh=dict(z=-1.6 * K, x=1.0 * K), h=(-6 * K, -16 * s, 0), cola=(4 * K, 40 * s), cola2=(0, 40 * onda(t, 24, -.15) * K))
        return Anim(f, 98)

    def A4(self):
        return Wombat.roe(self, 110, 7.0)

    def A5(self):
        return _a(self.G5(), 90, 80)

    def A6(self):
        return ovillo(self, 206)

    def V1(self):       # colgado de la cola, cabeza abajo, meciendose
        def f(t):
            s = onda(t, 80); a = lambda d: dict(ang=(-150 + 8 * onda(t, 80, d), 18, 20), ab=6); b = lambda d: dict(ang=(24 + 6 * onda(t, 80, d), 40, 10), ab=8)
            return self.P(alza=-86, gui=4 * s, h=(-34 + 6 * onda(t, 160), 24 * curva(t, (0, 0), (30, 1), (70, 1), (90, -1), (130, -1), (160, 0)), 0), rf=a(0), lf=a(.2), rh=b(.1), lh=b(.35), cola=(14, 3 * s), cola2=(-12, 4 * s), mas=dict(tail_tip=(-66, 0, 0)))
        return Anim(f, 160, 0)

    def V2(self):
        return Gineta.V2(self)


class Babirusa(Jabali):
    cola_suelo = (10, 0)

    def E1(self):       # boxeo: de pie, a manotazos (de pie del 10 al 70)
        def f(t):
            K = tramo(t, 0, 10, 72, 86); v = onda(t, 10) * tramo(t, 8, 12, 66, 72); q = self.q; m = lambda r: dict(ang=((-64 + 34 * r) * K, (34 - 22 * r) * K, 10 * K), ab=6 * K)
            return self.P(alza=58 * K, z=3.4 * q * K, y=-2.6 * q * K, rh=dict(z=-1.2 * q * K, x=.6 * K), lh=dict(z=-1.2 * q * K, x=.6 * K), rf=m(v), lf=m(-v), h=((-26 + 6 * v) * K, 8 * v, 5 * v), jaw=(12 + 8 * v) * K, ore=(20 * K, 0), gui=3 * v, cola=(20 * K, 20 * v))
        return Anim(f, 86)


class Lechuza(Buho):
    def A6(self):       # mide distancias: mueve la cabeza en circulos sin girar la cara
        def f(t):
            K = tramo(t, 0, 8, 80, 90); a, b = onda(t, 40) * K, onda(t, 20) * K; return self.P(rol=5 * a, h=(3 * b, 0, -14 * a), hd=(.5 * b, -.4 * abs(b)), x=.8 * a)
        return Anim(f, 90)

    def E0(self):       # bufa: agacha la cabeza, abre las alas a ras de suelo y se balancea
        def f(t):
            K = tramo(t, 0, 7, 46, 58); s = onda(t, 26) * K; v = onda(t, 4) * K; return self.P(alza=-26 * K, y=1.0 * K, rol=7 * s, h=((24 + 2 * v) * K, 10 * s, 10 * s), hd=(1.0 * K, 0), jaw=(16 + 6 * v) * K, ala=dict(a=(70 + 3 * v) * K, p=.75 * K, y=-30 * K, x=-20 * K), cola=(24 * K, 0))
        return Anim(f, 58)


class Abubilla(Voladora):
    abajo = dict(alza=-30, n=40, h=0, y=1.2)
    peina = dict(n=(0, 0, 0), h=(36, 88, 10))
    calma = 1.2

    def cresta(self, k):
        return {'crest%d' % i: ((84 - 17 * i) * k, 0, 0) for i in range(5)}

    def A1(self):       # abre el abanico, lo cierra a medias y lo vuelve a abrir
        def f(t):
            k = curva(t, (0, 0), (5, 1.08), (9, 1), (34, 1), (42, .3), (47, 1.05), (74, 1), (90, 0)); g = curva(t, (8, 0), (12, 1), (36, 1), (44, -1), (70, -1), (80, 0)); return self.P(alza=6 * min(1, k), h=(-6 * k, 26 * g, 0), cola=(10 * k, 0), mas=self.cresta(k))
        return Anim(f, 90)

    def A2(self):       # clava el pico hasta el fondo, hurga y tira del gusano (tiron en el 60)
        def f(t):
            K = tramo(t, 0, 10, 72, 86); g = curva(t, (8, .4), (14, 1), (20, .7), (28, 1), (56, 1), (62, .1), (72, 0)); w = onda(t, 6) * tramo(t, 28, 32, 52, 56); s = curva(t, (56, 0), (61, 1), (76, 0)); d = self.baja(K * (.55 + .45 * g), h=(4 * w, 9 * w, 5 * w), cola=(0, 6 * w), jaw=6 * abs(w) + 14 * s); d['mas'] = self.cresta(.7 * s); return self.P(**d)
        return Anim(f, 86)

    def A3(self):
        return self.atusa(110)

    def A4(self):
        return self.sacude(60)

    def A5(self):       # toma el sol tumbada, con las alas como una alfombra
        def f(t):
            K = tramo(t, 0, 22, 140, 162); s = onda(t, 60); return self.P(alza=18 * K, y=2.4 * K, rh=self.cuclillas(1.4 * K), lh=self.cuclillas(1.4 * K), h=((-22 + 2 * s) * K, 16 * onda(t, 160) * K, 0), jaw=8 * K, ala=dict(a=(92 + 2 * s) * K, p=.95 * K, y=-6 * K), cola=(-16 * K, 0), mas=self.cresta(.15 * K))
        return Anim(f, 162)

    def A6(self):       # up-up-up: tres notas, tres reverencias
        def f(t):
            K = tramo(t, 0, 6, 74, 86); g = curva((t - 8) % 9.0, (0, 0), (3, 1), (9, 0)) * tramo(t, 8, 9, 34, 36) + curva((t - 46) % 9.0, (0, 0), (3, 1), (9, 0)) * tramo(t, 46, 47, 72, 74); return self.P(alza=(-6 - 8 * g) * K, h=((22 + 10 * g) * K, 0, 0), jaw=16 * g, ala=dict(a=5 * g), cola=(8 * g, 0), mas=self.cresta(.25 * K))
        return Anim(f, 86)

    def V2(self):       # recien posada: la cresta en alto un momento
        def f(t):
            return self.P(alza=3 + onda(t, 40), h=(-4, 18 * curva(t, (0, 0), (20, 0), (24, 1), (50, 1), (54, -1), (78, 0), (80, 0)), 0), cola=(6 + 4 * onda(t, 20), 0), mas=self.cresta(1 + .03 * onda(t, 20)))
        return Anim(f, 80, 0)


class GrullaCoronada(Ciguena):
    abajo = dict(alza=-46, n=98, u=24, h=-22, y=2.8)
    E1 = E2 = None

    def A3(self):
        return Ciguena.A4(self)

    def A4(self):
        return self.picotea(110, 11.0)

    def A5(self):       # trompetea con el cuello estirado
        return self.grazna(90, 30.0)

    def A6(self):
        return self.sacude(70)

    def E0(self):       # el baile: reverencia, brinco con las alas abiertas, vuelta y repetir (brincos en el 34 y el 96)
        def f(t):
            K = tramo(t, 0, 8, 146, 160); p = t % 62.0 if t < 124 else 62.0; q = self.q
            r = curva(p, (2, 0), (12, 1), (20, 1), (26, 0)); c = curva(p, (24, 0), (29, 1), (32, 0)); v = max(0.0, 1 - ((p - 39) / 7.5) ** 2); a = curva(p, (20, 0), (32, 1), (48, 1), (60, .25), (62, 0)); g = 26 * onda(t, 124) * K; b = onda(p, 6) * a
            pat = dict(ang=(-26 * v, 60 * v, 20 * v)) if v > .02 else {}
            return self.P(y=(1.6 * c + 1.4 * r) * K - 8.5 * v * K, alza=(-22 * r + 14 * a) * K, gui=g, n=((40 * r - 20 * a) * K, 0, 0), u=((10 * r + 6 * a) * K, 0, 0), h=((-10 * r - 6 * a) * K, 8 * onda(t, 31) * K, 0), ala=dict(a=(30 * r + 104 * a + 8 * b) * K, p=(.3 * r + .95 * a) * K, y=-10 * a * K), rh=dict(pat), lh=dict(pat), cola=(14 * a * K, 0), jaw=10 * v * K)
        return Anim(f, 160)


class Quetzal(Tucan):
    abajo = dict(alza=-30, n=44, h=0, y=1.4)
    E0 = E1 = None

    def larga(self, m, a, b, c, l=(0, 0, 0)):
        """Dobla los tramos de la cola: arriba/abajo (a, b, c) y a los lados (l)."""
        for n, x, y in (('tail_mid', a, l[0]), ('tail_tip', b, l[1]), ('tail_end', c, l[2])):
            k = self.b.ruta[n]; v = np.array(m[k], float) if k in m else np.zeros(6); v[3] += x * RAD; v[4] += y * RAD; m[k] = v
        return m

    def REPOSO(self):
        g = Tucan.REPOSO(self); return Anim(lambda t: self.larga(g.f(t), .8 * onda(t, 80), 1.2 * onda(t, 80, -.1), 1.6 * onda(t, 80, -.2), (3 * onda(t, 160), 4 * onda(t, 160, -.1), 5 * onda(t, 160, -.2))), 160, 0)

    def VOLAR(self):    # la cola ondea como una cinta
        g = Tucan.VOLAR(self); return Anim(lambda t: self.larga(g.f(t), -12 + 9 * onda(t, 40, -.1), 11 * onda(t, 40, -.3), 13 * onda(t, 40, -.5)), 40, 0)

    def PLANEAR(self):
        g = Tucan.PLANEAR(self); return Anim(lambda t: self.larga(g.f(t), -8 + 5 * onda(t, 80), 7 * onda(t, 80, -.2), 9 * onda(t, 80, -.4), (3 * onda(t, 40), 5 * onda(t, 40, -.2), 7 * onda(t, 40, -.4))), 80, 0)

    def A5(self):       # duerme hecho una bola
        def f(t):
            w = suave(t, 0, 24); return self.acurruca(w, max(0, t - 28), h=(26 * w, 0, 8 * w))
        return Anim(f, 188, 28)

    def A6(self):       # luce la cola: la levanta y la hace ondear
        def f(t):
            K = tramo(t, 0, 16, 104, 122); return self.larga(self.P(alza=-8 * K, h=(4 * K, 20 * onda(t, 60) * K, 0), cola=(24 * K, 0), ala=dict(a=8 * K)), (10 + 12 * onda(t, 26)) * K, 16 * onda(t, 26, -.2) * K, 18 * onda(t, 26, -.4) * K, (10 * onda(t, 52) * K, 12 * onda(t, 52, -.15) * K, 14 * onda(t, 52, -.3) * K))
        return Anim(f, 122)


class CaballitoMar(Blando):
    def P(self, t=0, vib=1.0, riza=(0, 0, 0, 0), **k):
        """vib: zumbido de las aletas; riza: cuanto se enrosca (+) o estira (-) cada tramo de la cola."""
        mas = dict(k.pop('mas', None) or {}); v = 24 * onda(t, 5) * vib; mas.setdefault('dorsal', (0, v, 0)); mas.setdefault('right_fin', (0, 16 * onda(t, 4) * vib, 0)); mas.setdefault('left_fin', (0, -16 * onda(t, 4) * vib, 0))
        for n, r in zip(('tail', 'tail_mid', 'tail_tip', 'tail_end'), riza):
            mas[n] = (-r, 0, 0)
        return self.b.pose(mas=mas, **k)

    def REPOSO(self):
        def f(t):
            s = onda(t, 80); return self.P(t=t, vib=.5, h=(3 * s, 12 * onda(t, 160), 0), riza=(2 * s, 3 * s, 4 * s, 4 * s))
        return Anim(f, 160, 0)

    def NADAR(self):    # de pie, subiendo y bajando, con la aleta de la espalda zumbando
        def f(t):
            s = onda(t, 40); return self.P(t=t, y=.5 * s, alza=-7 + 2 * s, h=(4 - 2 * s, 0, 0), riza=(4 * onda(t, 40, -.1), 5 * onda(t, 40, -.2), 6 * onda(t, 40, -.3), 0))
        return Anim(f, 40, 0)

    def V1(self):       # agarrado al alga: cola bien enroscada y a merced de la corriente
        def f(t):
            s, l = onda(t, 80), onda(t, 160); return self.P(t=t, vib=.35, alza=9 * s, rol=7 * l, y=.3 * s, h=(-5 * s, 16 * onda(t, 160, .3), 0), riza=(20 - 6 * s, 26, 30, 30))
        return Anim(f, 160, 0)

    def A1(self):       # saluda: dos reverencias
        def f(t):
            g = curva(t, (0, 0), (10, 1), (18, 1), (28, 0), (38, 1), (46, 1), (60, 0)); return self.P(t=t, alza=-10 * g, h=(30 * g, 0, 0), riza=(10 * g, 10 * g, 0, 0))
        return Anim(f, 60)

    def A2(self):       # baile: gira sobre si mismo
        def f(t):
            K = tramo(t, 0, 14, 106, 120); return self.P(t=t, vib=1 + .3 * K, gui=360 * suave(t, 8, 110), rol=9 * onda(t, 40) * K, y=-1.4 * onda(t, 40, .2) * K, h=(-12 * K, 0, 8 * onda(t, 40) * K), riza=(14 * K, 14 * K, 10 * K, 0))
        return Anim(f, 120)

    def A3(self):       # aspira un bichito de un latigazo (en el 22 y el 52)
        def f(t):
            c = curva(t, (0, 0), (18, 1), (21, 1), (23, 0), (30, 0), (48, 1), (51, 1), (53, 0)); g = curva(t, (20, 0), (23, 1), (30, 0), (50, 0), (53, 1), (62, 0)); return self.P(t=t, alza=-5 * c, h=(24 * c - 26 * g, 0, 0), riza=(6 * c, 0, 0, 0))
        return Anim(f, 70)

    def A4(self):       # estira la cola del todo y la vuelve a enrollar
        def f(t):
            K = curva(t, (0, 0), (30, 1), (56, 1), (90, 0)); return self.P(t=t, y=-4.5 * K, alza=6 * K, h=(-14 * K, 0, 0), riza=(-10 * K, -30 * K, -52 * K, -68 * K))
        return Anim(f, 90)

    def A5(self):       # mira a un lado y a otro, tieso
        def f(t):
            K = tramo(t, 0, 8, 88, 98); g = curva(t, (6, 0), (12, 1), (44, 1), (52, -1), (84, -1), (92, 0)); return self.P(t=t, gui=14 * g, h=(-4 * K, 46 * g, 6 * g))
        return Anim(f, 98)

    def ATAQUE(self):
        def f(t):
            c = curva(t, (0, 0), (4, 1), (6, 0)); g = curva(t, (4, 0), (7, 1), (14, 0)); return self.P(t=t, h=(18 * c - 22 * g, 0, 0), z=-.8 * g)
        return Anim(f, 14)


class Sepia(Blando):
    def P(self, t=0, falda=22, per=20, abre=0, sube=0, ola=4, tira=0, **k):
        """falda: amplitud de la onda del volante; abre/sube: brazos; tira: pixeles que salen disparados los dos tentaculos."""
        mas = dict(k.pop('mas', None) or {})
        for l, s in (('right', 1), ('left', -1)):
            mas[l + '_fin'] = (0, 0, s * falda * onda(t, per)); mas[l + '_fin_back'] = (7 * falda / 22.0 * onda(t, per, -.1), 0, s * falda * .7 * (onda(t, per, -.3) - onda(t, per) * .3)); mas[l + '_tentacle'] = (0, 0, -tira, 0, 0, 0); mas[l + '_club'] = (0, 0, -tira * .9, 0, 0, 0)
        f = (lambda v, i: v(i) if callable(v) else v)
        for i in range(8):
            x = (-1.4, -.5, .5, 1.4)[i % 4]; w = lambda r: ola * onda(t, 50, i * .17 - r); mas['arm%d' % i] = (-f(sube, i) + w(0), -x * f(abre, i), 0); mas['tip%d' % i] = (-.5 * f(sube, i) + 1.5 * w(.2), x * .4 * f(abre, i), 0)
        return self.b.pose(mas=mas, **k)

    def REPOSO(self):
        def f(t):
            return self.P(t=t, falda=8, per=40, y=.15 * onda(t, 80), h=(0, 10 * curva(t, (0, 0), (40, 0), (50, 1), (90, 1), (100, -1), (140, -1), (150, 0), (160, 0)), 0))
        return Anim(f, 160, 0)

    def NADAR(self):
        def f(t):
            return self.P(t=t, y=.35 * onda(t, 40), alza=2 * onda(t, 40, .2))
        return Anim(f, 40, 0)

    def A1(self):       # hipnotiza: dos brazos en alto y el resto en abanico
        def f(t):
            K = tramo(t, 0, 16, 124, 140); s = onda(t, 28); return self.P(t=t, falda=16, abre=lambda i: (14 if i >= 4 else 8) * K, sube=lambda i: ((62 + 8 * s) if i in (1, 2) else (34 + 6 * onda(t, 28, .3)) if i in (0, 3) else -6) * K, alza=5 * K, rol=5 * onda(t, 56) * K)
        return Anim(f, 140)

    def A2(self):       # luce el volante, mecida
        def f(t):
            K = tramo(t, 0, 12, 98, 110); return self.P(t=t, falda=22 + 20 * K, per=20, y=-.8 * onda(t, 55) * K, rol=9 * onda(t, 55, .2) * K, abre=5 * K)
        return Anim(f, 110)

    def A3(self):       # dispara los tentaculos (en el 26)
        def f(t):
            c = curva(t, (0, 0), (20, 1), (25, 1), (28, 0)); g = curva(t, (24, 0), (27, 1), (32, .9), (44, 0)); return self.P(t=t, abre=lambda i: 9 * c + 11 * g, sube=6 * c, tira=1.0 * -c + 5.0 * g, z=1.2 * c - 1.0 * g)
        return Anim(f, 60)

    def A4(self):       # se hace la alga: brazos hacia arriba, bamboleando
        def f(t):
            K = tramo(t, 0, 20, 124, 144); return self.P(t=t, falda=22 - 12 * K, sube=lambda i: (54 + 14 * onda(t, 48, i * .2)) * K, abre=lambda i: (6 + 5 * onda(t, 60, i * .3)) * K, alza=8 * K, y=.6 * K)
        return Anim(f, 144)

    def A5(self):
        def f(t):
            K = tramo(t, 0, 10, 98, 110); g = curva(t, (8, 0), (18, 1), (46, 1), (60, -1), (90, -1), (100, 0)); return self.P(t=t, gui=26 * g, rol=8 * g, h=(0, 8 * g, 0), abre=-1 * K)
        return Anim(f, 110)

    def ATAQUE(self):
        def f(t):
            c = curva(t, (0, 0), (3, 1), (5, 0)); g = curva(t, (3, 0), (6, 1), (8, .9), (14, 0)); return self.P(t=t, abre=16 * g + 6 * c, tira=-.8 * c + 5.4 * g, z=1.0 * c - 1.6 * g)
        return Anim(f, 14)


class Bogavante(Artropodo):
    boca_z = -6.4
    ant = GrilloCueva.ant

    def rabo(self, r=0, l=0, abre=0):
        """r: mete la cola por debajo (+); abre: abanico."""
        m = {n: (-r, l, 0) for n in ('tail', 'tail_a', 'tail_b', 'tail_c')}; m.update(fan1=(0, -abre * .5, 0), fan2=(0, abre * .5, 0), fan3=(0, -abre, 0), fan4=(0, abre, 0)); return m

    def ojos(self, d=(0, 0), i=(0, 0)):
        return {'right_eye': (d[0], 0, -d[1]), 'left_eye': (i[0], 0, i[1])}

    def adorno(self, t, k=1.0):
        m = self.ant((6 * onda(t, 53.333) * k, 10 * onda(t, 80) * k, 6 * onda(t, 53.333, -.15) * k), (6 * onda(t, 40) * k, 10 * onda(t, 160) * k, 6 * onda(t, 40, -.15) * k)); m.update(self.rabo(2 * onda(t, 80) * k, 0, 4 * onda(t, 80) * k)); m.update(self.ojos((10 * onda(t, 80) * k, 0), (10 * onda(t, 53.333) * k, 0)))
        a = -14 * tramo(t % 160, 40, 44, 50, 54) * k; b = -14 * tramo(t % 160, 110, 114, 122, 126) * k; m.update(self.brazos((2 * onda(t, 80) * k, 0, 0, a), (2 * onda(t, 80, .5) * k, 0, 0, b))); return m

    def con(self, t, k, *d):
        m = self.adorno(t, k)
        for e in d:
            m.update(e)
        return m

    def A1(self):
        def f(t):
            K = tramo(t, 0, 8, 90, 100); return self.P(alza=5 * K, mas=self.con(t, 1 - K, self.ant((20 * onda(t, 22) * K, (10 + 30 * onda(t, 31)) * K, 16 * onda(t, 22, -.2) * K), (20 * onda(t, 27) * K, (10 + 30 * onda(t, 19)) * K, 16 * onda(t, 27, -.2) * K))))
        return Anim(f, 100)

    def A2(self):       # chasca las pinzas: una, otra y las dos (en el 16, 34 y 56)
        def f(t):
            K = tramo(t, 0, 10, 70, 82); g = lambda t0: curva(t, (t0 - 10, 0), (t0 - 2, 1), (t0, 0)); a, b = g(16) + g(56), g(34) + g(56); return self.P(alza=6 * K, mas=self.con(t, 1 - K, self.brazos((14 * K, (14 + 8 * a) * K, 0, -34 * a), (14 * K, (14 + 8 * b) * K, 0, -34 * b))))
        return Anim(f, 82)

    def A3(self):       # escarba con las pinzas por turnos
        def f(t):
            K = tramo(t, 0, 10, 88, 100); a, b = onda(t, 18) * K, onda(t, 18, .5) * K; return self.P(alza=-5 * K, z=.3 * a, mas=self.con(t, .5, self.brazos((14 * a - 8 * K, -4 * K + 5 * max(0, a), 14 * a), (14 * b - 8 * K, -4 * K + 5 * max(0, b), 14 * b))))
        return Anim(f, 100)

    def A4(self):       # abre el abanico y ventila con la cola
        def f(t):
            K = tramo(t, 0, 12, 94, 108); return self.P(alza=-6 * K, y=-.4 * K, mas=self.con(t, 1 - K, self.rabo((-6 + 9 * onda(t, 18)) * K, 5 * onda(t, 54) * K, 14 * K)))
        return Anim(f, 108)

    def A5(self):       # se lleva la pinza pequena a la boca y rebana
        def f(t):
            K = tramo(t, 0, 14, 96, 110); r = onda(t, 9) * tramo(t, 12, 18, 88, 96); return self.P(alza=3 * K, rol=-2 * K, mas=self.con(t, 1 - K, self.brazos((2 * K, 0, 0), ((-26 + 4 * r) * K, (8 + 6 * r) * K, (-26 + 5 * r) * K, (-10 - 9 * r) * K))))
        return Anim(f, 110)

    def A6(self):
        return self.encoge(140, .9, .25)

    def reposa(self, K, t):
        return self.con(t, 1 - K, self.rabo(14 * K), self.ojos((40 * K, 0), (40 * K, 0)), self.brazos((-14 * K, -3 * K, -8 * K), (-14 * K, -3 * K, -8 * K)))

    def E0(self):       # coletazos: huye hacia atras (golpes en el 4, 12 y 20)
        def f(t):
            K = tramo(t, 0, 2, 24, 34); g = curva((t - 1) % 8.0, (0, 0), (3, 1), (8, .1)) * tramo(t, 0, 1, 22, 26); return self.P(y=-1.2 * K, alza=(-10 * g + 5) * K, mas=self.con(t, .3, self.rabo(36 * g, 0, 12 * K), self.brazos((-24 * K, 6 * K, -16 * K), (-24 * K, 6 * K, -16 * K)), self.ant((-20 * K, 0, 0), (-20 * K, 0, 0))), pies={n: (-.5 * K, -.8 * K, -1.2 * K) for n in self.zancas})
        return Anim(f, 34)

    def E1(self):       # parte una concha con la pinza gorda (crujido en el 26)
        def f(t):
            K = tramo(t, 0, 10, 40, 52); a = curva(t, (0, 0), (12, 1), (18, 1), (26, .1), (40, .1)); v = onda(t, 3) * tramo(t, 20, 23, 26, 30); return self.P(alza=-3 * K, rol=v, mas=self.con(t, 1 - K, self.brazos(((-24 + v) * K, 2 * K, (-18 + 2 * v) * K, -32 * a), (-20 * K, 2 * K, -20 * K, -8 * K))))
        return Anim(f, 52)

    def AGRESIVO(self):
        def f(t):
            s = onda(t, 24); return self.P(alza=9, y=-.4, rol=2 * s, mas=self.con(t, .5, self.brazos((22, 28 + 5 * s, 0, -24 + 12 * onda(t, 12)), (22, 28 - 5 * s, 0, -24 - 12 * onda(t, 12)))))
        return Anim(f, 48, 0)

    def ATAQUE(self):
        def f(t):
            c = curva(t, (0, 0), (3, 1), (5, 0)); g = curva(t, (3, 0), (6, 1), (9, .8), (14, 0)); o = curva(t, (0, 0), (4, 1), (6.5, 0)); return self.P(z=.8 * c - 1.6 * g, alza=4 * c - 3 * g, mas=self.brazos((20 * c - 16 * g, 12 * c + 6 * g, 12 * c - 10 * g, -34 * o), (20 * c - 16 * g, 12 * c + 6 * g, 12 * c - 10 * g, -34 * o)))
        return Anim(f, 14)


# ---- grupo 19: tierra y arboles
class Kudu(Gacela):
    def A1(self):       # ramonea: estira el cuello hacia arriba y arranca hojas
        def f(t):
            K = tramo(t, 0, 16, 112, 128); m = onda(t, 12) * tramo(t, 16, 22, 104, 112); r = curva(t % 48.0, (16, 0), (24, 1), (28, -.3), (34, 0)) * K; return self.P(alza=3 * K, n=(-26 * K, 10 * onda(t, 96) * K, 0), h=((-16 - 7 * r) * K, 6 * onda(t, 96, .2) * K, 5 * r), jaw=(4 + 4 * m) * K, ore=(6 * K, 8 * K), cola=(0, 12 * onda(t, 32) * K))
        return Anim(f, 128)

    def E0(self):       # se luce: de lado, cuello bajo y cuernos por delante
        def f(t):
            K = tramo(t, 0, 10, 58, 72); s = onda(t, 24) * K; return self.P(alza=-3 * K, n=(34 * K, 0, 0), h=(24 * K, 9 * s, 9 * s), rol=1.5 * s, ore=(20 * K, 0), cola=(24 * K, 8 * s))
        return Anim(f, 72)

    def V1(self):       # en pleno salto: manos recogidas, patas estiradas
        def f(t):
            v = onda(t, 6); return self.P(alza=9, n=(14, 0, 0), h=(-6, 0, 0), ore=(20, 0), rf=dict(ang=(-58 + 2 * v, 92, 30)), lf=dict(ang=(-50 + 2 * v, 88, 30)), rh=dict(ang=(46 + 2 * v, 12, 30)), lh=dict(ang=(52 + 2 * v, 12, 30)), cola=(46, 0))
        return Anim(f, 6, 0)


class DikDik(Gacela):
    def A1(self):       # zik-zik: avisa con la nariz (notas en el 10, 18, 40 y 48)
        def f(t):
            K = tramo(t, 0, 6, 60, 70); g = sum(curva(t, (a - 3, 0), (a, 1), (a + 5, 0)) for a in (10, 18, 40, 48)); return self.P(y=-.3 * g, n=((-10 - 5 * g) * K, 16 * curva(t, (22, 0), (28, 1), (52, 1), (60, 0)), 0), h=((-6 - 9 * g) * K, 0, 0), ore=(-8 * K, 12 * g), cola=(20 * g, 0))
        return Anim(f, 70)

    def A5(self):       # marca una ramita con la glandula del ojo
        def f(t):
            K = tramo(t, 0, 12, 72, 86); s = onda(t, 22) * tramo(t, 12, 18, 66, 72); return self.P(alza=-2 * K, n=(18 * K, 14 * s, 0), h=((-4 + 5 * s) * K, 16 * s, 22 * s), ore=(12 * K, 0))
        return Anim(f, 86)
    E0 = None


class CiervoAlmizclero(Gacela):
    def A1(self):       # aparta la nieve o el musgo con la mano (golpes cada 12)
        def f(t):
            K = tramo(t, 0, 10, 84, 98); p = curva(t % 12.0, (0, 0), (5, 1), (8, -.5), (12, 0)) * tramo(t, 8, 10, 80, 84); return self.P(**self.baja(K * .82, h=((-24 + 3 * p) * K, 0, 0), rf=dict(ang=((-34 * p + 4) * K, (40 * max(0, p)) * K, 10 * K), ab=6 * K), ore=(10 * K, 6 * p), cola=(10 * K, 0)))
        return Anim(f, 98)

    def A5(self):       # deja su olor: agacha la grupa y restriega
        def f(t):
            K = tramo(t, 0, 12, 68, 80); s = onda(t, 14) * K; q = self.q; return self.P(alza=12 * K, y=1.8 * q * K, z=.6 * s, gui=3 * s, n=(-10 * K, 0, 0), h=(8 * K, 10 * onda(t, 56) * K, 0), rh=dict(x=.8 * K, z=-.8 * K), lh=dict(x=.8 * K, z=-.8 * K), cola=(34 * K, 18 * s))
        return Anim(f, 80)

    def E0(self):       # ensena los colmillos: cabeza arriba, boca abierta
        def f(t):
            K = curva(t, (0, 0), (6, 1.1), (10, 1), (40, 1), (52, 0)); s = onda(t, 5) * tramo(t, 8, 12, 36, 42); return self.P(alza=3 * K, z=.8 * K, n=(-14 * K, 0, 0), h=(-18 * K, 5 * s, 3 * s), jaw=26 * K, ore=(34 * K, 0), cola=(30 * K, 0))
        return Anim(f, 52)

    def V1(self):
        return Kudu.V1(self)


class DeArbol(PandaRojo):
    """Pequenos trepadores: V1 en el aire, V2 subiendo, V3 bajando cabeza abajo."""
    boca = True
    cola_suelo = (0, 0)
    morro = 23.5
    E0 = E1 = None

    def _bajar(self, k):
        return Tejon._bajar(self, k)

    def V1(self):       # salto abierto de brazos
        def f(t):
            v = onda(t, 8); return self.P(alza=12, h=(-14, 0, 0), ore=(24, 0), rf=dict(ang=(-88 + 5 * v, 18, 20), ab=-34), lf=dict(ang=(-88 - 5 * v, 18, 20), ab=-34), rh=dict(ang=(52 + 5 * v, 18, 30), ab=-20), lh=dict(ang=(52 - 5 * v, 18, 30), ab=-20), cola=(-14, 10 * v), cola2=(-8, 12 * v))
        return Anim(f, 8, 0)

    def V2(self):
        return Gineta.V2(self)

    def V3(self):
        return Fosa.V3(self)

    def A5(self):
        return _a(self.G5(), 90, 80)

    def A6(self):
        return ovillo(self, 206)


class MonoNarigudo(DeArbol):
    def nariz(self, a=0, b=0, c=0):
        """a: la levanta; b: la punta; c: a los lados."""
        return dict(nose=(-a, c * .4, 0), nose_tip=(-b, c, c * .6))

    def A1(self):       # bocinazo: la nariz se le pone de punta (en el 14, 40 y 66)
        def f(t):
            K = tramo(t, 0, 8, 84, 96); g = sum(curva(t, (a - 5, 0), (a, 1), (a + 12, .7), (a + 18, 0)) for a in (14, 40, 66)); v = onda(t, 4) * g; return self.P(alza=5 * K, h=((-10 - 8 * g) * K, 0, 0), jaw=(4 + 16 * g) * K, mas=self.nariz(20 * g, 34 * g + 6 * v, 8 * v))
        return Anim(f, 96)

    def A2(self):       # sentado, come hojas y aparta la nariz
        def f(t):
            S = tramo(t, 0, 14, 116, 132); r = .5 + .5 * onda(t, 9); l = curva(t % 44.0, (0, 0), (14, 1), (30, 1), (40, 0)); s = self.sentado(alza=46, h=(10 + 5 * r, 8 * onda(t, 88), 0), jaw=6 * r, rf=dict(ang=(-60 - 40 * l, 54 + 16 * l, 14), ab=8), lf=dict(ang=(-54, 50, 14), ab=6), mas=self.nariz(12 * l, 22 * l, 5 * onda(t, 9)))
            return mezclar(self.P(), s, S)
        return Anim(f, 132)

    def A3(self):       # se rasca la barriga, satisfecho
        def f(t):
            S = tramo(t, 0, 14, 94, 108); r = onda(t, 12); s = self.sentado(alza=58, h=(-6, 10 * onda(t, 108), 0), rf=dict(ang=(-34 + 9 * r, 58 - 8 * r, 14), ab=14), lf=dict(ang=(-18, 24, 14), ab=-8), mas=self.nariz(0, 4 * r, 6 * r)); return mezclar(self.P(), s, S)
        return Anim(f, 108)

    def A4(self):
        return PandaRojo.A2(self)


class TitiEmperador(DeArbol):
    def bigote(self, d=(0, 0), i=(0, 0)):
        return dict(right_whisker=(d[0], 0, -d[1]), left_whisker=(i[0], 0, i[1]))

    def A1(self):       # se atusa el bigote, primero un lado y luego el otro
        def f(t):
            K = tramo(t, 0, 12, 84, 96); a, b = tramo(t, 12, 18, 40, 46), tramo(t, 48, 54, 76, 82); u = curva((t - 12) % 12.0, (0, 0), (8, 1), (12, 0))
            m = lambda w: dict(ang=((-52 - 52 * w + 14 * u * w) * K, (46 + 24 * w - 22 * u * w) * K, 10 * K), ab=(-6 + 12 * w - 14 * u * w) * K)
            return self.P(**self.erguido(K, h=(8 * K, 12 * (b - a), 10 * (a - b)), rf=m(a), lf=m(b), mas=self.bigote((8 * u * a, 16 * u * a), (8 * u * b, 16 * u * b))))
        return Anim(f, 96)

    def A2(self):
        return Lemur.A2(self)

    def A3(self):
        return _rastrea(self, 18)

    def A4(self):       # saca la lengua muchas veces, que es su forma de discutir
        def f(t):
            K = tramo(t, 0, 5, 54, 62); v = onda(t, 5) * K; return self.P(alza=3 * K, z=-.4 * K, h=(-5 * K, 9 * onda(t, 31) * K, 3 * v), jaw=(7 + 7 * v) * K, ore=(16 * K, 0), cola=(20 * K, 14 * onda(t, 16) * K), mas=self.bigote((10 * v, -8 * K), (10 * v, -8 * K)))
        return Anim(f, 62)

    def SENTADO(self):
        return PandaRojo.SENTADO(self)


class Tamandua(OsoHormiguero):
    cola_suelo = (0, 0)
    morro = 23.6

    def A2(self):       # dormida boca abajo, con la trompa entre las garras
        def f(t):
            w = suave(t, 26, 50); p = max(0, t - 46); r = onda(p, 80)
            return self.echado(min(t, 99), y=.2 * r * w, h=((-6 + r) * w, 16 * w, 0), hd=(2.4 * w, .4 * w), ore=(12 * w, 0), cola=(4 * w, -34 * w), cola2=(0, -40 * w))
        return Anim(f, 206, 46)

    def A5(self):       # husmea el aire con la trompa en alto
        def f(t):
            K = tramo(t, 0, 12, 80, 92); s = onda(t, 40) * K; return self.P(alza=4 * K, h=((-34 + 4 * onda(t, 8)) * K, 24 * s, 0), ore=(8 * K, 10 * K), cola=(0, 14 * s))
        return Anim(f, 92)

    def V2(self):
        return Gineta.V2(self)


class ArdillaRoja(Ardilla):

    def V1(self):
        return DeArbol.V1(self)

    def V2(self):
        return Gineta.V2(self)

    def V3(self):
        return Fosa.V3(self)


class Marta(Huron):
    boca = True
    cola_suelo = (0, 0)

    def V1(self):
        return DeArbol.V1(self)

    def A4(self):       # olfatea, se estira y afila las unas
        return Fosa.A4(self)

    def A5(self):
        return PandaRojo.A2(self)

    def A6(self):
        return ovillo(self, 206)
    A7 = None

    def V2(self):
        return Gineta.V2(self)

    def V3(self):
        return Fosa.V3(self)


class Liron(Ardilla):
    morro = 23.5

    def A1(self):
        return PandaRojo.A1(self)

    def A2(self):
        return PandaRojo.A2(self)

    def A4(self):
        return Wombat.roe(self, 100, 5.0)

    def A6(self):       # bostezo enorme con estiron
        def f(t):
            K = tramo(t, 0, 14, 44, 62); v = onda(t, 5) * tramo(t, 18, 22, 34, 40); return self.P(alza=-16 * K, y=.9 * K, z=.8 * K, h=(-22 * K, 0, 3 * v), rf=dict(z=-1.9 * K), lf=dict(z=-1.6 * K), ore=(24 * K, 0), cola=(14 * K, 6 * v))
        return Anim(f, 62)
    E0 = None

    def V1(self):       # frito: hecho una bola, y se hincha al roncar
        g = ovillo(self, 206)

        def f(t):
            m = g.f(60.0 + t % 80); r = curva(t % 80.0, (0, 0), (34, 1), (44, 1), (74, 0)); k = self.b.ruta['body']; v = np.array(m[k], float) if k in m else np.zeros(6); v[1] -= .5 * r; m[k] = v; m[self.b.ruta['lids']] = np.array([0, 0, -.7, 0, 0, 0.]); return m
        return Anim(f, 80, 0)

    def SENTADO(self):
        return PandaRojo.SENTADO(self)


class MusaranaElefante(Ardilla):
    morro = 23.2

    def trompa(self, a=0, b=0, c=0):
        return dict(trunk=(-a, b, 0), trunk_mid=(-a, b * 1.3, 0), trunk_tip=(-c, b * 1.5, 0))

    def erguido(self, K, **o):
        d = dict(alza=40 * K, z=1.0 * K, y=-1.6 * K, rf=dict(ang=(-40 * K, 50 * K, 20 * K)), lf=dict(ang=(-40 * K, 50 * K, 20 * K)), cola=(18 * K, 0)); d.update(o); return d

    def REPOSO(self):
        g = Ardilla.REPOSO(self)

        def f(t):
            m = g.f(t); a, b = 7 * onda(t, 16), 12 * onda(t, 53.3333)
            for n, (x, y, z) in self.trompa(a, b, 1.5 * a).items():
                m[self.b.ruta[n]] = np.array([0, 0, 0, x * RAD, y * RAD, z * RAD])
            return m
        return Anim(f, 160, 0)

    def A1(self):       # la trompa va por libre: busca, tantea y rebusca
        def f(t):
            K = tramo(t, 0, 10, 88, 100); u = onda(t, 17); return self.P(alza=-7 * K, h=((16 + 3 * u) * K, 20 * onda(t, 50) * K, 0), hd=(.5 * K, 0), ore=(6 * K, 6 * K), mas=self.trompa((10 + 14 * onda(t, 11)) * K, 26 * onda(t, 23) * K, 20 * onda(t, 9) * K))
        return Anim(f, 100)

    def A2(self):
        return PandaRojo.A2(self)

    def A3(self):       # tamborilea con una pata de atras: peligro
        def f(t):
            K = tramo(t, 0, 5, 58, 66); g = tramo(t, 6, 8, 24, 26) + tramo(t, 34, 36, 52, 54); p = max(0, onda(t, 4)) * g; return self.P(alza=5 * K, h=(-10 * K, 0, 0), ore=(-10 * K, 12 * K), rh=dict(y=1.5 * p, pie=14 * p), cola=(18 * K, 8 * onda(t, 8) * g), mas=self.trompa(24 * K, 0, 10 * K))
        return Anim(f, 66)

    def A4(self):       # barre su senda con las manos, a un lado y a otro
        def f(t):
            K = tramo(t, 0, 6, 80, 90); r, l = onda(t, 10), onda(t, 10, .5); s = onda(t, 40); return self.P(alza=-8 * K, gui=9 * s * K, h=(14 * K, 10 * s * K, 0), rf=dict(x=max(0, r) * 1.6 * K, y=max(0, -r) * .8 * K), lf=dict(x=max(0, l) * 1.6 * K, y=max(0, -l) * .8 * K), mas=self.trompa(14 * K, 14 * s * K, 0))
        return Anim(f, 90)

    def A6(self):       # se queda clavada, con la trompa en alto
        def f(t):
            K = tramo(t, 0, 4, 66, 74); return self.P(alza=6 * K, y=-.4 * K, h=(-8 * K, 22 * curva(t, (0, 0), (14, 0), (17, 1), (38, 1), (41, -1), (60, -1), (64, 0)), 0), ore=(-12 * K, 8 * K), cola=(10 * K, 0), mas=self.trompa((22 + 5 * onda(t, 6)) * K, 0, 14 * K))
        return Anim(f, 74)
    E0 = None

    def V1(self):
        return Chinchilla.V1(self)


class ZorroVolador(Murcielago):
    tumba = 50
    bate = 48

    def A2(self):       # chupa fruta: sujeta con los pulgares y lame
        def f(t):
            K = tramo(t, 0, 12, 96, 110); l = onda(t, 9) * K; return self.P(alza=16 * K, y=-.2 * K, h=((30 + 7 * l) * K, 10 * onda(t, 55) * K, 6 * onda(t, 36) * K), jaw=(7 + 7 * l) * K, ala=dict(a=(16 + 2 * l) * K, y=34 * K, p=.08 * K), mas=self.oido(t, .5 * K))
        return Anim(f, 110)


# ---- grupo 20: aves y reptiles
class Emu(Corredora):
    abajo = dict(alza=-34, n=128, u=20, h=-58, y=3.6)
    peina = dict(n=(-4, 40, 0), u=(40, 64, 10), h=(56, 40, 20))

    def A1(self):
        return self.picotea(110, 11.0)

    def A2(self):       # curiosea: estira el cuello, ladea la cabeza y mira con un ojo y con el otro
        def f(t):
            K = tramo(t, 0, 12, 98, 112); l = curva(t, (10, 0), (16, 1), (40, 1), (46, -1), (72, -1), (78, .5), (96, .5), (106, 0)); return self.P(alza=-6 * K, n=((26 + 2 * onda(t, 28)) * K, 10 * l, 0), u=(-10 * K, 12 * l, 0), h=(-12 * K, 30 * l, 26 * l), hd=(0, -.6 * abs(l)), cola=(6 * K, 0))
        return Anim(f, 112)

    def A3(self):
        return self.sacude(60)

    def A4(self):
        return self.atusa(110)

    def A5(self):       # retumba: infla el cuello y hace «bum» con la boca cerrada (en el 12, 32 y 52)
        def f(t):
            K = tramo(t, 0, 8, 62, 74); g = sum(curva(t, (a - 6, 0), (a, 1), (a + 9, 0)) for a in (12, 32, 52)); return self.P(alza=(3 - 5 * g) * K, y=(-.3 + .7 * g) * K, n=((-14 + 16 * g) * K, 0, 0), u=((18 - 8 * g) * K, 0, 0), h=((-4 + 12 * g) * K, 0, 0), ala=dict(a=(6 + 12 * g) * K))
        return Anim(f, 74)

    def A6(self):       # se tumba, se revuelca y patalea de gusto
        def f(t):
            w = tramo(t, 0, 18, 122, 140); s = onda(t, 26) * tramo(t, 16, 24, 108, 120); return self.echada(w, rol=13 * s, n=(30 * w, 24 * s, 0), u=(10 * w, 16 * s, 0), h=(-30 * w, 0, 14 * s), ala=dict(a=(10 + 18 * abs(s)) * w), cola=(8 * w, 0))
        return Anim(f, 140)

    def V1(self):
        return Avestruz.V1(self)


class Calao(Tucan):
    tumba = 14
    bate = 48
    abajo = dict(alza=-30, n=50, h=0, y=1.2)
    peina = dict(n=(4, 40, 0), h=(44, 70, 10))

    def A3(self):       # lanza la fruta al aire y la caza al vuelo (lanza en el 10, traga en el 26)
        def f(t):
            K = tramo(t, 0, 6, 50, 60); a = curva(t, (0, 0), (7, 1), (10, -.2), (60, 0)); b = curva(t, (8, 0), (12, 1), (30, .9), (40, .2), (60, 0)); m = curva(t, (0, 10), (7, 10), (10, 34), (24, 32), (27, 2), (32, 16), (35, 0), (40, 12), (43, 0)); u = min(1.0, max(0.0, (t - 9) / 17.0)); q = self.q
            return self.P(alza=-10 * a + 12 * b, y=(.6 * a - .5 * b) * q, n=(10 * a - 14 * b, 0, 0), h=(20 * a - 34 * b, 0, 0), jaw=m, ala=dict(a=6 * K + 10 * b), cola=(-10 * b, 0), mas={'fruit': (0, -13 * math.sin(math.pi * u) * (t < 27), 5.5 * u, 0, 0, 0)})
        return Anim(f, 60)

    def A6(self):       # tamborilea con el pico en el suelo o en la rama
        return self.picotea(74, 7.0)


class Urraca(Cuervo):
    abajo = dict(alza=-22, n=74, h=-10, y=.8)

    def A4(self):
        return Cuervo.A4(self)

    def V2(self):       # con el botin en el pico, tan contenta
        def f(t):
            s = onda(t, 20); return self.P(alza=6 + s, n=(-8 + s, 0, 0), h=(-10, 10 * onda(t, 80), 5 * onda(t, 40)), jaw=10, cola=(-14 + 8 * onda(t, 10), 0), ala=dict(a=4 + 2 * s))
        return Anim(f, 80, 0)


class AveParaiso(Tucan):
    tumba = 18
    bate = 50
    abajo = dict(alza=-26, n=44, h=4, y=.8)

    def fuego(self, k, v=0.0, t=0.0):
        """Las plumas de los costados: 0 caidas, 1 abiertas en cascada por encima del lomo."""
        d = {'train': ((104 + 5 * v * onda(t, 24)) * k, 0, 0)}
        for i in range(7):
            d['plume_%d' % i] = ((3 * abs(i - 3)) * k + 2.5 * v * onda(t, 5, i * .15), (i - 3) * 9 * k, -(i - 3) * 14 * k)
        return d

    def con_fuego(self, g, k=0.0, per=20.0):
        """Le anade a un movimiento las plumas ondeando."""
        def f(t):
            m = g.f(t)
            for i in range(7):
                m[self.b.ruta['plume_%d' % i]] = np.array([0, 0, 0, 3 * onda(t, per, i * .1) * RAD, 0, 0])
            return m
        return Anim(f, g.dura, *(() if g.bucle is None else (g.bucle,)))

    def REPOSO(self):
        return self.con_fuego(Voladora.REPOSO(self), per=40.0)

    def VOLAR(self):
        return self.con_fuego(Voladora.VOLAR(self))

    def PLANEAR(self):
        return self.con_fuego(Voladora.PLANEAR(self))

    def A6(self):       # se cuelga las plumas al hombro y las repasa
        def f(t):
            K = tramo(t, 0, 14, 82, 96); r = onda(t, 9) * tramo(t, 14, 20, 74, 82); s = curva(t, (0, 1), (44, 1), (54, -1), (96, -1)); return self.P(alza=4 * K, h=(26 * K + 6 * r, 118 * s * K, 0), jaw=(6 + 6 * r) * K, ala=dict(a=(14 * K * max(0, s), 14 * K * max(0, -s))), mas=self.fuego(.3 * K, .6 * K, t))
        return Anim(f, 96)

    def E0(self):       # el baile: se inclina, abre el incendio, tiembla, brinca de lado a lado (llama en el 12 y el 92)
        def f(t):
            K = tramo(t, 0, 16, 144, 160); v = tramo(t, 18, 26, 132, 142); j = tramo(t, 64, 70, 112, 118); u = t % 12.0; b = max(0, math.sin(math.pi * u / 12.0)) * j; x = 2.6 * math.sin(math.pi * t / 24.0) * j
            return self.P(x=x, y=(1.2 * K - 2.2 * b), alza=(-30 + 6 * onda(t, 24) * v) * K, rol=9 * onda(t, 48) * j, h=((26 - 8 * onda(t, 24)) * K, 26 * onda(t, 48) * v, 10 * onda(t, 24) * v), jaw=22 * (tramo(t, 10, 12, 20, 24) + tramo(t, 90, 92, 100, 104)), ala=dict(a=(62 + 7 * onda(t, 4) * v) * K, p=.45 * K, y=-26 * K), cola=(-6 * K, 0), mas=self.fuego(K, v, t))
        return Anim(f, 160)


class AguilaArpia(Aguila):
    def cresta(self, k):
        return {'crest': (34 * k, 0, 0), 'right_crest': (36 * k, 0, -10 * k), 'left_crest': (36 * k, 0, 10 * k)}

    def A5(self):       # despliega el penacho y gira la cabeza despacio
        def f(t):
            K = tramo(t, 0, 8, 86, 100); g = curva(t, (8, 0), (28, 1), (44, 1), (66, -1), (82, -1), (96, 0)); return self.P(alza=5 * K, n=(-10 * K, 16 * g, 0), h=(4 * K, 46 * g, 14 * g), mas=self.cresta((1 + .08 * onda(t, 10)) * K))
        return Anim(f, 100)

    def A6(self):
        return self.estira_alas(90)

    def E0(self):       # aviso: cresta de punta, alas medio abiertas y grito (en el 8)
        def f(t):
            K = tramo(t, 0, 7, 40, 52); g = curva(t, (4, 0), (8, 1), (26, .8), (32, 0)); return self.P(alza=-12 * K, n=(20 * K, 0, 0), h=((-10 - 8 * g) * K, 0, 0), jaw=36 * g, ala=dict(a=(64 + 4 * onda(t, 6)) * K, p=.55 * K, y=-18 * K), cola=(14 * K, 0), mas=self.cresta(1.1 * K))
        return Anim(f, 52)


class Kakapo(Buho):
    abajo = dict(alza=-24, n=0, h=44, y=1.4)
    REPOSO = Ave.REPOSO

    def A1(self):       # mordisquea: baja la cabeza y ronza raices
        return self.picotea(100, 9.0)

    def A2(self):
        return self.atusa(110)

    def A3(self):
        return self.sacude(50)

    def A4(self):       # trota en el sitio, bamboleando el culo
        def f(t):
            K = tramo(t, 0, 5, 58, 66); s = onda(t, 10) * K; return self.P(rol=9 * s, x=.5 * s, y=-.5 * abs(s), h=(-6 * K, 8 * onda(t, 33) * K, -8 * s), ala=dict(a=(18 + 6 * s) * K), cola=(6 * K, 14 * s))
        return Anim(f, 66)

    def A5(self):       # se te queda mirando con la cabeza del reves
        def f(t):
            K = tramo(t, 0, 8, 82, 94); l = curva(t, (6, 0), (16, 1), (40, 1), (50, -1), (76, -1), (88, 0)); return self.P(alza=4 * K, h=(-4 * K, 8 * l, 58 * l), hd=(0, -.5 * abs(l)))
        return Anim(f, 94)

    def A6(self):       # el bum: se hincha como un balon y suelta tres (en el 24, 48 y 72)
        def f(t):
            K = tramo(t, 0, 16, 84, 100); g = sum(curva(t, (a - 9, 0), (a - 1, 1), (a + 1, 1), (a + 9, 0)) for a in (24, 48, 72)); q = self.q; return self.P(alza=(-14 - 6 * g) * K, y=(1.6 - .5 * g) * q * K, z=.5 * g * K, h=((30 - 14 * g) * K, 0, 0), hd=(.8 * q * K, -.4 * g), ala=dict(a=(22 + 26 * g) * K, y=-10 * K), cola=(18 * g * K, 0), rh=self.cuclillas(.6 * K), lh=self.cuclillas(.6 * K))
        return Anim(f, 100)

    def V1(self):       # cae en paracaidas, con cara de susto
        def f(t):
            s = onda(t, 6); return self.P(alza=10, rol=4 * onda(t, 24), h=(-14, 0, 0), jaw=16, ala=dict(a=108 + 9 * s, p=.92, y=-6), cola=(14, 0), rh=dict(ang=(-34 + 8 * s, 40, 10)), lh=dict(ang=(-34 - 8 * s, 40, 10)))
        return Anim(f, 24, 0)

    def V2(self):       # duerme de dia hecho un cojin
        def f(t):
            s = onda(t, 80); return self.acurruca(1, t, y=1.8 + .15 * s, h=(26 + 1.5 * s, 0, 6 * onda(t, 160)), rh=self.cuclillas(1), lh=self.cuclillas(1), mas=dict(lids=(0, 0, -.75, 0, 0, 0)))
        return Anim(f, 160, 0)
    AGRESIVO = E0 = None

    def ATAQUE(self):
        return Ave.ATAQUE(self)


class GarzaReal(Ciguena):
    abajo = dict(alza=-44, n=92, u=40, h=-22, y=2.6)

    def A2(self):
        return self.estira_alas(100)

    def A3(self):
        return self.sacude(60)

    def A5(self):       # toma el sol con las alas de escudo
        def f(t):
            K = tramo(t, 0, 20, 144, 162); s = onda(t, 60); return self.P(alza=24 * K, n=((-16 + s) * K, 8 * onda(t, 120) * K, 0), u=(24 * K, 0, 0), h=(-14 * K, 10 * onda(t, 80) * K, 0), ala=dict(a=(46 + 2 * s) * K, p=.3 * K, y=34 * K, x=-20 * K))
        return Anim(f, 162)

    def A6(self):
        return self.grazna(70, 20.0)
    E1 = E2 = None

    def E0(self):       # se traga el pez: cabeza arriba y nudo que baja
        def f(t):
            K = tramo(t, 0, 8, 46, 58); g = tramo(t, 10, 13, 16, 20) + tramo(t, 24, 27, 30, 34); return self.P(alza=10 * K, n=((-26 + 6 * g) * K, 0, 0), u=((18 - 14 * g) * K, 0, 0), h=((-46 + 12 * g) * K, 0, 8 * onda(t, 8) * g), jaw=20 * tramo(t, 2, 6, 24, 30))
        return Anim(f, 58)

    def V2(self):       # estatua: cuello recogido en S, pico en guardia
        def f(t):
            s = onda(t, 160); return self.P(alza=-14, n=(40 + .8 * s, 0, 0), u=(-52, 5 * s, 0), h=(34, 5 * s, 0), ala=dict(a=2))
        return Anim(f, 160, 0)

    def VOLAR(self):    # vuela con el cuello en gancho y las patas colgando atras
        def f(t):
            u = 2 * math.pi * t / 40.0; w = u + .35 * math.sin(u); b = math.cos(w); sube = max(0.0, -math.sin(w)); p = dict(ang=(74, 4, 40)); return self.P(y=-2 + .9 * math.cos(w + 2.6), alza=-4 + 3 * math.cos(w + 2.2), n=(-22, 0, 0), u=(96, 0, 0), h=(-46, 0, 0), ala=dict(a=96 + 44 * b, p=1 - .16 * sube, y=-10 * math.sin(w)), cola=(4, 0), rh=dict(p), lh=dict(p))
        return Anim(f, 40, 0)

    def PLANEAR(self):
        def f(t):
            s = onda(t, 80); p = dict(ang=(74, 4, 40)); return self.P(y=-2 + .3 * s, alza=-4 + s, n=(-22, 0, 0), u=(96, 0, 0), h=(-46, 0, 0), ala=dict(a=98 + 2 * s, p=1.02, y=-4), cola=(3, 0), rh=dict(p), lh=dict(p))
        return Anim(f, 80, 0)

    def ATAQUE(self):   # el arponazo (toca en el 6)
        def f(t):
            c = curva(t, (0, 0), (3, 1), (5, 0)); g = curva(t, (3, 0), (6, 1), (9, .8), (14, 0)); return self.P(alza=8 * c - 40 * g, y=2.2 * g, n=(-20 * c + 84 * g, 0, 0), u=(40 * c + 20 * g, 0, 0), h=(-10 * c - 30 * g, 0, 0), jaw=curva(t, (2, 0), (5, 26), (7, 2)), ala=dict(a=20 * g))
        return Anim(f, 14)


class Basilisco(LagartoGorguera):
    @staticmethod
    def abre(k, v=0.0):
        return {}

    def A4(self):       # hincha el lomo y sube las velas: el mas guapo del estanque
        return self.cabecea(100, 20.0)

    def V1(self):       # corre sobre el agua: tronco tieso y brazos a los lados
        def f(t):
            b = onda(t, 8); return self.P(**self.tripode(.92, y=-2.4 * self.q, rol=6 * b, gui=6 * onda(t, 8, .1), jaw=10, rf=dict(ang=(4 + 12 * b, 26, 24), ab=-22), lf=dict(ang=(4 - 12 * b, 26, 24), ab=-22), cola=(50, 12 * b), cola2=(-10, 16 * onda(t, 8, -.2)), **self.cuello(-2, -5 * b)))
        return Anim(f, 8, 0)
    ATAQUE = Lagarto.ATAQUE
    E0 = None


class Gavial(Cocodrilo):
    empina = .5

    def A6(self):       # sopla burbujas y zumba con la bola de la nariz
        def f(t):
            K = tramo(t, 0, 10, 60, 72); v = onda(t, 4) * tramo(t, 10, 16, 50, 58); return self.P(alza=5 * K, h=((-16 + v) * K, 0, 1.5 * v), jaw=(4 + 2 * v) * K, cola=(3 * K, 10 * onda(t, 24) * K))
        return Anim(f, 72)

    def E0(self):       # tijeretazo de lado y a tragar (cierra en el 6)
        def f(t):
            c = curva(t, (0, 0), (3, 1), (6, -1), (12, -.6), (18, 0), (44, 0)); b = curva(t, (12, 0), (20, 1), (32, 1), (44, 0)); m = curva(t, (0, 0), (3, 34), (6, 2), (18, 2), (22, 26), (25, 4), (29, 24), (32, 2), (44, 0)); return self.P(gui=6 * c, h=(-26 * b, 38 * c, 0), alza=5 * b, jaw=m, cola=(0, -16 * c), cola2=(0, -12 * c))
        return Anim(f, 44)

    def A1(self):       # boca abierta al fresco, sin clavar la mandibula en el suelo
        def f(t):
            K = tramo(t, 0, 24, 164, 180); r = onda(t, 45); return self.P(suelo=.5 * K, alza=5 * K, h=((-25 + r) * K, 0, 0), jaw=(27 + r) * K, cola=(2 * K, 14 * K), cola2=(0, 12 * K))
        return Anim(f, 180)

    def V2(self):       # a por ello: pinza entreabierta y latigazos de cola
        def f(t):
            u = onda(t, 20); return self.P(h=(-10 + u, 0, 0), alza=2, jaw=15 + 2 * u, cola=(6, 10 * u), cola2=(0, 12 * onda(t, 20, -.2)))
        return Anim(f, 20, 0)


class DragonVolador(Lagarto):
    def velas(self, k, v=0.0):
        """Planos de los costados: 0 plegados, 1 abiertos."""
        a = (92 + v) * k; return {'right_sail': (0, 0, a), 'left_sail': (0, 0, -a), 'right_sail_tip': (0, 0, 176 * k), 'left_sail_tip': (0, 0, -176 * k)}

    def A2(self):       # saca y mete la papada amarilla
        def f(t):
            K = tramo(t, 0, 10, 88, 100); g = curva(t % 26.0, (0, 0), (7, 1), (16, 1), (23, 0)) * tramo(t, 8, 10, 86, 90); return self.P(**self.pecho(K, mas={'dewlap': (-78 * g, 0, 0)}, cola2=(0, 8 * onda(t, 50) * K)))
        return Anim(f, 100)

    def A4(self):       # abre los planos y presume de colores
        def f(t):
            K = tramo(t, 0, 10, 86, 98); k = tramo(t, 6, 16, 38, 46) + tramo(t, 50, 60, 78, 88); return self.P(**self.pecho(.8 * K, mas=dict(self.velas(.96 * k, 4 * onda(t, 8)), dewlap=(-70 * k, 0, 0))))
        return Anim(f, 98)

    def V1(self):       # planea: patas abiertas y cola de timon
        def f(t):
            s, v = onda(t, 24), onda(t, 6); p = lambda a, b: dict(ang=(a, 8, 16), ab=b); return self.P(alza=3 + 2 * s, rol=5 * s, h=(-6, 5 * s, 0), rf=p(-64, -20), lf=p(-64, -20), rh=p(54, -18), lh=p(54, -18), cola=(-4 + 2 * s, 9 * onda(t, 24, -.2)), cola2=(0, 10 * onda(t, 24, -.35)), mas=self.velas(1, 3 * v))
        return Anim(f, 24, 0)

    def V2(self):       # agarrado al tronco, trepa
        def f(t):
            u = 2 * math.pi * t / 12.0; r = lambda a: dict(z=1.4 * math.sin(a), x=.3); m = self.P(gui=5 * math.sin(u), rf=r(u), lh=r(u), lf=r(u + math.pi), rh=r(u + math.pi), h=(-10, -5 * math.sin(u), 0), cola=(0, 9 * onda(t, 12)), cola2=(0, 10 * onda(t, 12, -.2))); return m
        return Anim(f, 12, 0)
    V3 = V2


# ---- grupo 21: el mar
class Cachalote(Ballena):
    golpe = .75

    def A1(self):       # se deja llevar con las aletas abiertas
        return self.planea(170, 16)

    def A2(self):       # chasquidos: barre a oscuras con la cabeza
        return self.eco(130)

    def A3(self):       # cola en alto antes de sumergirse
        def f(t):
            K = curva(t, (0, 0), (30, 1), (80, 1), (120, 0)); s = onda(t, 40) * K; return self.P(alza=-34 * K, y=1.2 * K, h=(6 * K, 0, 0), cola=(20 * K + 4 * s, 0), cola2=(22 * K + 6 * onda(t, 40, -.15) * K, 0), fin=(24 + 10 * onda(t, 40, -.3)) * K, ale=((18 * K, 14 * K), (18 * K, 14 * K)))
        return Anim(f, 120)

    def A4(self):
        return self.estira(130)

    def A5(self):       # se frota de lado
        return self.balancea(150, 34)

    def A6(self):       # abre la mandibula y la cierra a golpes
        def f(t):
            K = tramo(t, 0, 10, 78, 90); m = max(0, onda(t, 18)) * tramo(t, 6, 12, 70, 80); return self.P(alza=6 * K, h=(-8 * K, 6 * onda(t, 45) * K, 0), jaw=6 * K + 30 * m, ale=((10 * K, 8 * K), (10 * K, 8 * K)), cola=(-5 * K, 0))
        return Anim(f, 90)

    def V2(self):       # dormido de pie, como una torre
        def f(t):
            s = onda(t, 160); return self.P(alza=88 + 1.5 * s, y=-3 + .8 * onda(t, 80), rol=0, gui=0, h=(5 + 1.5 * s, 0, 0), cola=(4 + 2 * s, 0), cola2=(5 + 2 * onda(t, 160, -.1), 0), fin=6 + 3 * onda(t, 160, -.2), ale=((-22 + 3 * s, -8), (-22 + 3 * s, -8)))
        return Anim(f, 160, 0)


class TiburonBallena(TiburonMartillo):
    def ATAQUE(self):
        return Cetaceo.ATAQUE(self)

    def A1(self):
        return self.planea(170, 16)

    def A2(self):       # bocanada: se traga media tonelada de agua y la filtra
        def f(t):
            K = tramo(t, 0, 12, 96, 110); m = curva(t, (0, 0), (16, 1), (56, 1.05), (68, .1), (90, .1), (110, 0)); p = onda(t, 7) * tramo(t, 64, 70, 88, 96); return self.P(alza=5 * K, h=(-12 * m, 0, 0), jaw=34 * m + 2 * p, ale=((12 * K, 10 * K), (12 * K, 10 * K)))
        return Anim(f, 110)

    def A3(self):       # vuelta entera, despacio
        def f(t):
            g = 360 * suave(t, 6, 154); K = tramo(t, 0, 20, 140, 160); return self.P(rol=g, ale=((22 * K, 0), (22 * K, 0)), **self._onda(t, 80, .8, K))
        return Anim(f, 160)

    def A4(self):       # come de pie, subiendo y bajando
        def f(t):
            K = curva(t, (0, 0), (40, 1), (120, 1), (160, 0)); s = onda(t, 40) * K; o = self._onda(t, 80, .6, K); o.pop('h'); return self.P(alza=58 * K, y=(-2 + 2 * s), h=(-14 * K, 0, 0), jaw=(20 + 10 * s) * K, ale=(((16 + 8 * s) * K, 0), ((16 + 8 * s) * K, 0)), **o)
        return Anim(f, 160)

    def A5(self):
        return self.balancea(140, 24)

    def A6(self):       # se sacude las remoras
        def f(t):
            K = tramo(t, 0, 8, 52, 64); s = onda(t, 13) * K; return self.P(rol=9 * s, gui=5 * onda(t, 13, .2) * K, h=(0, -8 * s, 0), cola=(0, 14 * s), cola2=(0, 16 * onda(t, 13, -.15) * K), fl=16 * onda(t, 13, -.3) * K, ale=(((8 + 10 * s) * K, 0), ((8 - 10 * s) * K, 0)))
        return Anim(f, 64)

    def V2(self):       # avanza filtrando, con la boca abierta
        def f(t):
            s = onda(t, 80); o = self._onda(t, 40, 1.0); o['h'] = (-10 + s, o['h'][1], 0); return self.P(jaw=27 + 3 * s, alza=2, ale=((6 * s, 0), (6 * s, 0)), **o)
        return Anim(f, 80, 0)


class RapeAbisal(TiburonMartillo):
    def cana(self, a=0, b=0, g=0, punta=0):
        """Farol: a inclina la cana, b dobla la punta, g gira."""
        return dict(lure=(a, g, 0), lure_tip=(b, .6 * g, 0), bulb=(punta, 0, 0))

    def REPOSO(self):   # quieto, meciendo el farol
        def f(t):
            return self.P(y=.4 * onda(t, 80), jaw=2 + 2 * onda(t, 80, .3), ale=((12 * onda(t, 40), 6 * onda(t, 40)), (12 * onda(t, 40, .5), 6 * onda(t, 40, .5))), mas=dict(self.cana(6 * onda(t, 80), 9 * onda(t, 80, -.15), 14 * onda(t, 160), 12 * onda(t, 80, -.3)), dorsal=(5 * onda(t, 80), 0, 0)), **self._onda(t, 80, .8))
        return Anim(f, 160, 0)

    def NADAR(self):
        def f(t):
            return self.P(rol=2 * onda(t, 20, .2), ale=((16 * onda(t, 20), 10 * onda(t, 20)), (16 * onda(t, 20, .5), 10 * onda(t, 20, .5))), mas=self.cana(-10 + 4 * onda(t, 20), 8 * onda(t, 20, -.2), 6 * onda(t, 40)), **self._onda(t, 20, 1.3))
        return Anim(f, 40, 0)

    def A1(self):       # agita el farol como un cebo
        def f(t):
            K = tramo(t, 0, 12, 118, 130); s = onda(t, 13); return self.P(alza=-4 * K, jaw=6 * K, mas=self.cana((22 + 9 * s) * K, (10 + 16 * onda(t, 13, -.2)) * K, 24 * onda(t, 43.3) * K, 20 * onda(t, 13, -.35) * K), ale=((8 * onda(t, 26) * K, 0), (8 * onda(t, 26, .5) * K, 0)))
        return Anim(f, 130)

    def A2(self):       # bostezo enorme
        def f(t):
            k = curva(t, (0, 0), (18, .7), (32, 1), (52, 1), (62, .1), (74, 0)); return self.P(h=(-22 * k, 0, 0), jaw=38 * k, alza=5 * k, ale=((-14 * k, -14 * k), (-14 * k, -14 * k)), mas=self.cana(-16 * k, 0, 0))
        return Anim(f, 74)

    def A3(self):       # castanetea los dientes
        def f(t):
            K = tramo(t, 0, 8, 62, 72); v = abs(onda(t, 7)) * K; return self.P(jaw=12 * v, h=(-3 * v, 4 * onda(t, 36) * K, 0), mas=self.cana(5 * v, 9 * onda(t, 7) * K, 0))
        return Anim(f, 72)

    def A4(self):       # se posa con las aletas como patitas
        def f(t):
            K = tramo(t, 0, 16, 104, 120); a, b = onda(t, 30) * K, onda(t, 30, .5) * K; return self.P(y=1.2 * K, alza=6 * K, rol=4 * a, gui=5 * a, ale=((-24 * K, 22 * a), (-24 * K, 22 * b)), cola=(0, 8 * a), mas=self.cana(8 * K, 6 * a, 10 * a))
        return Anim(f, 120)

    def A5(self):       # gira en el sitio mirando su propia luz
        def f(t):
            K = tramo(t, 0, 14, 86, 100); s = onda(t, 50) * K; return self.P(gui=22 * s, rol=-8 * s, h=(-10 * K, 14 * onda(t, 50, -.1) * K, 0), ale=((16 * s, 0), (-16 * s, 0)), cola=(0, -18 * s), cola2=(0, -14 * s), mas=self.cana(16 * K, 14 * K, 30 * onda(t, 50, -.2) * K))
        return Anim(f, 100)

    def V2(self):       # al acecho: boca abierta, inmovil, y el farol bailando delante
        def f(t):
            s = onda(t, 26); return self.P(y=.2 * onda(t, 80), alza=3, h=(-8, 0, 0), jaw=20 + onda(t, 80), ale=((5 * onda(t, 40), 0), (5 * onda(t, 40, .5), 0)), mas=self.cana(26 + 6 * s, 12 + 12 * onda(t, 26, -.2), 16 * onda(t, 80), 14 * onda(t, 26, -.35)))
        return Anim(f, 80, 0)

    def E0(self):       # aspira y cierra de golpe (en el 6)
        def f(t):
            c = curva(t, (0, 0), (4, 1), (7, 0)); g = curva(t, (3, 0), (6, 1), (14, .8), (30, 0)); m = curva(t, (0, 0), (4, 42), (6, 0), (14, 0), (17, 9), (20, 0), (23, 7), (26, 0)); return self.P(z=1 * c - 4 * g, h=(-16 * c + 4 * g, 0, 0), alza=-3 * c, jaw=m, ale=((20 * g, -20 * g), (20 * g, -20 * g)), cola=(0, 12 * onda(t, 6) * g), mas=self.cana(-34 * g, -10 * g, 0))
        return Anim(f, 30)


class Morena(Base):
    """Una cadena de seis tramos detras del cuerpo: todo ondula de lado con retraso."""
    SENTADO = G0 = G1 = G2 = G3 = G4 = G5 = G6 = G7 = G8 = None

    def P(self, g=0.0, t=0, per=40, curl=None, sube=None, K=1.0, **k):
        """g: amplitud de la onda; curl(k): giro fijo de cada tramo; sube(k): inclinacion de cada tramo."""
        mas = dict(k.pop('mas', None) or {})
        for n in range(1, 7):
            mas['seg%d' % n] = ((sube(n) if sube else 0), (g * (5 + 1.6 * n) * onda(t, per, .3 - .13 * n) + (curl(n) if curl else 0)) * K, 0)
        k['h'] = tuple(p + q for p, q in zip(k.get('h', (0, 0, 0)), (0, -7 * g * onda(t, per, .5) * K, 0))); k['gui'] = k.get('gui', 0) + 5 * g * onda(t, per, .42) * K; return self.b.pose(mas=mas, **k)

    def REPOSO(self):   # respira abriendo y cerrando la boca
        def f(t):
            return self.P(g=.5, t=t, per=80, y=.3 * onda(t, 80), jaw=8 + 6 * onda(t, 40))
        return Anim(f, 160, 0)

    def NADAR(self):
        def f(t):
            return self.P(g=1.35, t=t, per=40, jaw=5 + 3 * onda(t, 40), rol=3 * onda(t, 40))
        return Anim(f, 40, 0)

    def V1(self):       # metida en su agujero, asomando la cabeza
        def f(t):
            u = t % 160; q = curva(u, (0, 0), (24, 1), (70, .85), (84, .1), (104, .2), (124, 1), (150, .3), (160, 0)); m = 22 * curva(u, (24, 0), (36, 1), (60, -.8), (72, 0)) + 12 * curva(u, (118, 0), (128, -1), (146, 0)); return self.P(z=9 - 7 * q, h=(-3 * q, m, 0), jaw=9 + 7 * onda(t, 40), gui=.35 * m, K=0)
        return Anim(f, 160, 0)

    def A1(self):       # bosteza y ensena la dentadura
        def f(t):
            k = curva(t, (0, 0), (16, .7), (28, 1), (46, 1), (56, .1), (66, 0)); return self.P(g=.5, t=t, per=66, h=(-20 * k, 0, 0), jaw=44 * k, alza=5 * k)
        return Anim(f, 66)

    def A2(self):       # se hace un nudo y se lo pasa por la cabeza
        def f(t):
            K = curva(t, (0, 0), (34, 1), (86, 1), (120, 0)); return self.P(g=.25, t=t, per=60, curl=lambda n: 44 * K, sube=lambda n: 7 * K, gui=-26 * K, h=(4 * K, 34 * K, 0), jaw=6 * K)
        return Anim(f, 120)

    def A3(self):       # se empina y mira a un lado y a otro
        def f(t):
            K = tramo(t, 0, 16, 96, 110); g = curva(t, (16, 0), (28, 1), (52, 1), (64, -1), (88, -1), (98, 0)); return self.P(g=.3, t=t, per=55, alza=34 * K, sube=lambda n: (13 if n < 4 else 0) * K, y=-2.6 * K, h=(24 * K, 36 * g, 0), jaw=8 * K)
        return Anim(f, 110)

    def A4(self):       # se frota contra el fondo
        def f(t):
            K = tramo(t, 0, 10, 80, 92); return self.P(g=1.1, t=t, per=23, K=K, rol=46 * onda(t, 46) * K, y=.8 * K, jaw=5 * K)
        return Anim(f, 92)

    def A5(self):       # olfatea el agua con la nariz en alto
        def f(t):
            K = tramo(t, 0, 10, 84, 96); r = onda(t, 8) * K; return self.P(g=.5, t=t, per=48, h=((-12 + 3 * r) * K, 16 * onda(t, 48) * K, 0), jaw=(5 + 4 * r) * K)
        return Anim(f, 96)

    def ATAQUE(self):   # latigazo: encoge el cuello y sale disparada
        def f(t):
            c = curva(t, (0, 0), (3, 1), (5, 0)); g = curva(t, (3, 0), (6, 1), (9, .8), (14, 0)); return self.P(z=2.5 * c - 6 * g, curl=lambda n: (16 if n % 2 else -16) * c, h=(-10 * c + 4 * g, 0, 0), jaw=curva(t, (1, 0), (4, 48), (6, 2), (9, 12), (12, 0)))
        return Anim(f, 14)

    def E0(self):       # susto: se mete en el agujero de un tiron
        def f(t):
            g = curva(t, (0, 0), (4, 1), (22, 1), (40, 0)); return self.P(z=14 * g, h=(0, 0, 0), jaw=4 * g, K=0)
        return Anim(f, 40)


class GambaMantis(Bogavante):
    boca_z = -5.6

    def ant(self, r, l):
        return dict(right_antenna=(r[0], r[1], 0), left_antenna=(l[0], -l[1], 0))

    def brazos(self, d=None, i=None, sube_pinza=False):
        """Mazas: cada una (abrir, levantar, desplegar, girar la punta)."""
        m = {}
        for l, s, a in (('right', 1, d), ('left', -1, i)):
            if a:
                a = tuple(a) + (0,) * (4 - len(a)); m[l + '_claw'] = (-a[1], s * a[0], 0); m[l + '_hand'] = (-a[2], 0, 0); m[l + '_pincer'] = (.5 * a[3], 0, 0)
        return m

    def ojos(self, d=(0, 0), i=(0, 0)):     # cada uno mira por su lado
        return {'right_eye': (d[0], .8 * d[1], -d[1]), 'left_eye': (i[0], -.8 * i[1], i[1])}

    def adorno(self, t, k=1.0):
        m = self.ant((8 * onda(t, 40) * k, 10 * onda(t, 80) * k), (8 * onda(t, 53.333) * k, 10 * onda(t, 160) * k)); m.update(self.rabo(3 * onda(t, 80) * k, 0, 6 * onda(t, 80) * k))
        u = t % 160; m.update(self.ojos((24 * tramo(u, 20, 24, 50, 54) * k - 18 * tramo(u, 90, 94, 130, 134) * k, 22 * tramo(u, 60, 64, 84, 88) * k), (-20 * tramo(u, 34, 38, 70, 74) * k, 24 * tramo(u, 100, 104, 140, 144) * k)))
        m.update(self.brazos((3 * onda(t, 80) * k, 3 * onda(t, 80) * k, 0, 0), (3 * onda(t, 80, .5) * k, 3 * onda(t, 80, .5) * k, 0, 0))); return m

    def punos(self, a, b):
        """a, b: 0 recogido, 1 punetazo a fondo."""
        return self.brazos((-6 * a, 26 * a, 116 * a), (-6 * b, 26 * b, 116 * b))

    def A2(self):       # boxea con su sombra: uno, dos y los dos (en el 18, 32 y 54)
        def f(t):
            K = tramo(t, 0, 10, 70, 82); g = lambda t0: curva(t, (t0 - 2, 0), (t0, 1), (t0 + 3, .7), (t0 + 9, 0)); a, b = min(1, g(18) + g(54)), min(1, g(32) + g(54)); r = g(18) + g(32) + 1.6 * g(54); return self.P(alza=7 * K - 2 * r, z=.5 * r, mas=self.con(t, 1 - K, self.punos(a, b), self.ojos((8 * K, 0), (8 * K, 0))))
        return Anim(f, 82)

    def A3(self):       # cava la madriguera
        def f(t):
            K = tramo(t, 0, 10, 88, 100); a, b = onda(t, 14) * K, onda(t, 14, .5) * K; return self.P(alza=-9 * K, y=.2 * K, z=.3 * a, mas=self.con(t, .5, self.brazos((6 * a, 6 * a, 34 * max(0, a)), (6 * b, 6 * b, 34 * max(0, b))), self.rabo(-7 * K, 0, 8 * K)))
        return Anim(f, 100)

    def A5(self):       # gira los ojos en todas direcciones
        def f(t):
            K = tramo(t, 0, 8, 100, 110); return self.P(alza=4 * K, mas=self.con(t, 1 - K, self.ojos((40 * onda(t, 31) * K, 34 * onda(t, 43) * K), (40 * onda(t, 37, .3) * K, 34 * onda(t, 27) * K))))
        return Anim(f, 110)

    def A7(self):       # ensena el abanico de colores
        def f(t):
            K = tramo(t, 0, 12, 88, 100); s = onda(t, 25) * K; return self.P(alza=-10 * K, y=-.6 * K, gui=7 * s, mas=self.con(t, 1 - K, self.rabo(-13 * K, 4 * s, 20 * K), self.brazos((26 * K, 16 * K, 10 * K), (26 * K, 16 * K, 10 * K))))
        return Anim(f, 100)

    def reposa(self, K, t):
        return self.con(t, 1 - K, self.rabo(12 * K), self.ojos((46 * K, 0), (46 * K, 0)), self.brazos((-4 * K, -10 * K, 0), (-4 * K, -10 * K, 0)))

    def E1(self):       # rompe una concha a punetazos (en el 12, 20 y 28)
        def f(t):
            K = tramo(t, 0, 6, 40, 52); g = lambda t0: curva(t, (t0 - 2, 0), (t0, 1), (t0 + 2, .6), (t0 + 6, 0)); a, b = min(1, g(12) + g(28)), min(1, g(20) + g(28)); r = a + b; return self.P(alza=(3 - 3 * r) * K, z=.4 * r, mas=self.con(t, 1 - K, self.punos(a, b)))
        return Anim(f, 52)

    def AGRESIVO(self):
        def f(t):
            s = onda(t, 16); return self.P(alza=9, y=-.4, rol=2 * s, mas=self.con(t, .5, self.brazos((18, 20 + 5 * s, 16 + 8 * s), (18, 20 - 5 * s, 16 - 8 * s)), self.rabo(-5, 0, 14)))
        return Anim(f, 48, 0)

    def ATAQUE(self):   # el punetazo mas rapido del mar
        def f(t):
            c = curva(t, (0, 0), (3, 1), (4, 0)); g = curva(t, (3.4, 0), (4.6, 1), (7, .8), (14, 0)); return self.P(z=.8 * c - 1.4 * g, alza=5 * c - 3 * g, mas=self.punos(g, g))
        return Anim(f, 14)


class NutriaMarina(Nutria):
    morro = 23.4

    def flota(self, rf, lf, h=(58, 0, 0), y=0.0, pat=0.0, t=0, **o):
        """Tumbada boca arriba en el agua."""
        d = dict(y=y + .4 * self.q * onda(t, 40), h=h, rf=dict(ang=rf, ab=6), lf=dict(ang=lf, ab=6), rh=dict(ang=(26 + 10 * pat, 14, 30)), lh=dict(ang=(26 - 10 * pat, 14, 30)), cola=(4, 0)); d.update(o); return self.b.rodar(self.P(**d), 180)

    def A3(self):
        return Nutria.A3(self)

    def A4(self):       # la almeja contra la piedra del pecho: toc, toc, toc... y a comer
        def f(t):
            K = tramo(t, 0, 8, 126, 136); g = tramo(t, 12, 16, 76, 80); r = abs(onda(t, 16)) * g; e = tramo(t, 82, 90, 124, 132); m = onda(t, 7) * e
            a = (10 - 8 * r - 58 * e, 34 + 26 * e, 8 - 4 * m); return self.flota(a, a, h=(58 - 5 * r + 16 * e, 3 * m, 4 * onda(t, 14) * e), t=t, pat=onda(t, 40), mas=dict(clam=(0, 1.3 * r - .4 * e, -2.6 * e, 14 * m, 0, 0)))
        return Anim(f, 136)

    def A5(self):       # se frota la barriga y la cara con las manos
        def f(t):
            r, l = onda(t, 12), onda(t, 12, .5); w = tramo(t, 40, 52, 92, 104); return self.flota((-52 - 34 * w + 14 * r, 66 + 16 * w, 14), (-52 - 34 * w + 14 * l, 66 + 16 * w, 14), h=(58 + 12 * w + 4 * r * w, 8 * onda(t, 24) * w, 6 * l * w), t=t, pat=onda(t, 30), cola=(4, 12 * onda(t, 60)))
        return Anim(f, 120)

    def A6(self):       # croqueta: da vueltas sobre si misma
        def f(t):
            g = 720 * suave(t, 6, 64); p = -52, 66, 14; m = self.P(h=(50, 0, 0), rf=dict(ang=p, ab=6), lf=dict(ang=p, ab=6), rh=dict(ang=(30, 14, 30)), lh=dict(ang=(30, 14, 30)), cola=(6, 14 * onda(t, 20))); return self.b.rodar(m, 180 + g)
        return Anim(f, 70)

    def V1(self):
        def f(t):
            u = onda(t, 80); a = onda(t, 40); return self.flota((-52 + 5 * a, 66, 14), (-52 - 5 * a, 66, 14), h=(58, 12 * u, 0), t=t, pat=onda(t, 40, .2), cola=(4, 14 * u), cola2=(0, 18 * onda(t, 80, -.15)))
        return Anim(f, 80, 0)


class CangrejoArana(Cangrejo):
    boca_z = -4.0

    def REPOSO(self):   # se mece despacio sobre los zancos
        def f(t):
            s = onda(t, 80); return self.P(y=.5 * s, x=.6 * onda(t, 160), rol=1.2 * onda(t, 160), alza=1.2 * onda(t, 80, .2), mas=self.adorno(t))
        return Anim(f, 160, 0)

    def amenaza(self, K, t):    # abre los brazos de par en par
        s = onda(t, 24); m = self.ojos((0, 6 * K), (0, 6 * K)); m.update(self.brazos((30 * K, (46 + 5 * s) * K, 46 * K, (18 + 14 * onda(t, 8)) * K), (30 * K, (46 - 5 * s) * K, 46 * K, (18 - 14 * onda(t, 8)) * K), True)); return dict(y=-1.8 * K, alza=10 * K, rol=2 * s * K, mas=m)

    def A3(self):       # picotea el fondo y se lo lleva a la boca, por turnos
        def f(t):
            K = tramo(t, 0, 14, 106, 120); s = onda(t, 46); a, b = max(0, s) * K, max(0, -s) * K; m = self.ojos((14 * K, 0), (14 * K, 0)); m.update(self.brazos((-8 * K + 6 * a, -34 * a + 18 * b, 20 * b, 12 * max(0, onda(t, 11)) * K), (-8 * K + 6 * b, -34 * b + 18 * a, 20 * a, 12 * max(0, onda(t, 11, .5)) * K), True)); return self.P(y=2.2 * K, alza=-4 * K, mas=m)
        return Anim(f, 120)

    def A5(self):       # se agacha hasta tocar el fondo
        def f(t):
            K = tramo(t, 0, 24, 116, 140); return self.P(y=(8.6 + .2 * onda(t, 60)) * K, mas=self.reposa(K, t))
        return Anim(f, 140)

    def A6(self):       # se estira todo lo alto que es y gira despacio
        def f(t):
            K = tramo(t, 0, 20, 110, 130); return self.P(y=-3.2 * K, gui=16 * onda(t, 65) * K, rol=2 * onda(t, 32.5) * K, mas=dict(self.ojos((-10 * K, 10 * K), (-10 * K, 10 * K)), **self.brazos((16 * K, 10 * K, 26 * K), (16 * K, 10 * K, 26 * K), True)))
        return Anim(f, 130)


class CangrejoHerradura(Artropodo):
    boca_z = -3.0

    def con(self, t, k=1.0, cola=(0, 0), punta=0):
        return dict(tail=(cola[0] + 3 * onda(t, 80) * k, cola[1] + 6 * onda(t, 160) * k, 0), tail_tip=(punta, .5 * cola[1], 0))

    def adorno(self, t, k=1.0):
        return self.con(t, k)

    def A1(self):       # blande la cola como una espada
        def f(t):
            K = tramo(t, 0, 10, 88, 100); return self.P(alza=-4 * K, y=-.3 * K, mas=self.con(t, 1 - K, ((26 + 12 * onda(t, 25)) * K, 34 * onda(t, 33.333) * K), 8 * K))
        return Anim(f, 100)

    def A2(self):       # se entierra en la arena, a sacudidas
        def f(t):
            K = tramo(t, 0, 30, 130, 150); v = tramo(t, 2, 6, 26, 32) + tramo(t, 126, 130, 142, 148); return self.P(y=1.5 * K, rol=5 * onda(t, 6) * v, gui=6 * onda(t, 12) * v, pies={n: (0, -1.2 * K, 0) for n in self.zancas}, mas=self.con(t, 1 - K, (6 * K, 0)))
        return Anim(f, 150)

    def A3(self):       # escarba buscando gusanos
        def f(t):
            K = tramo(t, 0, 10, 88, 100); p = {n: (0, -.7 * max(0, math.sin(2 * math.pi * (t / 12.0 - int(n[1:]) * .25 - (.5 if n[0] == 'r' else 0)))) * K, .8 * math.cos(2 * math.pi * (t / 12.0 - int(n[1:]) * .25)) * K) for n in self.zancas}; return self.P(alza=-7 * K, gui=6 * onda(t, 50) * K, pies=p, mas=self.con(t, 1 - K, (12 * K, 8 * onda(t, 25) * K)))
        return Anim(f, 100)

    def A4(self):       # se levanta de atras, con la cola de baston
        def f(t):
            K = tramo(t, 0, 16, 74, 90); return self.P(alza=-14 * K, y=-1.4 * K, rol=3 * onda(t, 30) * K, mas=self.con(t, 1 - K, (-22 * K, 0), -10 * K))
        return Anim(f, 90)

    def A5(self):       # gira sobre si mismo como una peonza lenta
        def f(t):
            K = tramo(t, 0, 8, 72, 80); return self.P(gui=360 * suave(t, 4, 76), y=-.3 * K, pies={n: ('ang', 14 * math.sin(2 * math.pi * t / 14.0 + 1.6 * int(n[1:])) * K, 6 * K, -4 * K) for n in self.zancas}, mas=self.con(t, 1 - K, (6 * K, -20 * K)))
        return Anim(f, 80)

    def vuelta(self, t, per=14.0, k=1.0):
        u = 2 * math.pi * t / per; return {n: ('ang', 18 * math.sin(u + 1.5 * int(n[1:]) + (math.pi if n[0] == 'l' else 0)) * k, (8 + 18 * math.cos(u + 1.5 * int(n[1:]))) * k, -30 * k) for n in self.zancas}

    def V1(self):       # patas arriba, pataleando y tanteando con la cola
        def f(t):
            s = onda(t, 40); return self.P(rol=180 + 5 * s, y=-.6, alza=3 * onda(t, 20), pies=self.vuelta(t), mas=self.con(t, 0, (-14 - 10 * max(0, onda(t, 40, .3)), 20 * s), 6 * s))
        return Anim(f, 40 * 1, 0)

    def E0(self):       # clava la cola, hace palanca y zas, del derecho
        def f(t):
            p = curva(t, (0, 0), (14, 1), (24, 1), (32, 0)); g = suave(t, 12, 30); a = curva(t, (28, 0), (33, 1), (40, 0)); q = suave(t, 0, 6); return self.P(rol=180 * q + 180 * g, y=-.6 * q * (1 - g) - 4.6 * math.sin(math.pi * g) + .5 * a, alza=16 * p, pies=self.vuelta(t, 8.0, q * (1 - suave(t, 24, 34))) if t < 34 else None, mas=self.con(t, 0, (-46 * p, 16 * p), -12 * p))
        return Anim(f, 44)

    def ATAQUE(self):
        def f(t):
            c = curva(t, (0, 0), (3, 1), (5, 0)); g = curva(t, (3, 0), (6, 1), (9, .8), (14, 0)); return self.P(z=.6 * c - 1.6 * g, alza=5 * c - 4 * g, mas=self.con(t, 0, (20 * g, 0)))
        return Anim(f, 14)


class PulpoDumbo(Blando):
    def P(self, abre=0, riza=0, ola=0, t=0, per=40, ore=(0, 0), aire=0, **k):
        """abre: extiende la falda de brazos; ore: (derecha, izquierda) lo que suben las orejas; aire: lo que las ladea hacia atras."""
        mas = dict(k.pop('mas', None) or {}); f = lambda v, i: v(i) if callable(v) else v
        for i in range(8):
            w = lambda r: ola * onda(t, per, i * .125 - r); mas['arm%d' % i] = (-f(abre, i) + w(0), 0, 0); mas['armb%d' % i] = (f(riza, i) + 1.3 * w(.15), 0, 0)
        mas['right_ear'] = (aire, 0, ore[0]); mas['left_ear'] = (aire, 0, -ore[1]); return self.b.pose(mas=mas, **k)

    def vuelo(self, t, per, g=1.0, q=0.0):
        """Aletean las dos orejas a la vez; bajan deprisa y suben despacio."""
        u = (t % per) / per; v = curva(u, (0, 1), (.38, -.9), (.5, -.75), (1, 1)); w = curva((u - .1) % 1.0, (0, 1), (.38, -.9), (.5, -.75), (1, 1)); return dict(ore=((q + 36 * v) * g, (q + 36 * v) * g), aire=-14 * w * g)

    def REPOSO(self):   # flota con aleteos perezosos
        def f(t):
            return self.P(abre=6 + 5 * onda(t, 80), riza=6 * onda(t, 80, -.2), ola=3, t=t, per=80, y=-.6 * onda(t, 40, -.2), **self.vuelo(t, 40.0, .75))
        return Anim(f, 160, 0)

    def NADAR(self):
        def f(t):
            u = onda(t, 20, -.2); return self.P(abre=-6 + 7 * u, riza=-6 + 6 * onda(t, 20, -.35), ola=2, t=t, per=40, y=-1.0 * u, alza=-16 + 2 * u, **self.vuelo(t, 20.0, 1.1))
        return Anim(f, 40, 0)

    def A1(self):       # se abre como un paraguas y se deja caer
        def f(t):
            K = curva(t, (0, 0), (24, 1), (76, 1.05), (110, 0)); return self.P(abre=(44 + 3 * onda(t, 36)) * K, riza=-22 * K, ola=3 * K, t=t, per=36, y=(-2.5 + 3 * suave(t, 20, 90)) * K, ore=(30 * K, 30 * K), aire=6 * K)
        return Anim(f, 110)

    def A2(self):       # se tapa la cara con los brazos, vergonzoso
        def f(t):
            K = curva(t, (0, 0), (18, 1), (60, 1), (70, .4), (78, .9), (100, 0)); return self.P(abre=lambda i: (122 if i in (3, 4) else 86 if i in (2, 5) else 6) * K, riza=lambda i: (24 if i in (3, 4) else 10) * K, t=t, ola=2 * K, ore=(-58 * K, -58 * K), aire=-20 * K, y=.6 * K)
        return Anim(f, 100)

    def A3(self):       # vuelta de campana
        def f(t):
            g = 360 * suave(t, 8, 62); K = tramo(t, 0, 8, 60, 72); return self.P(alza=g, abre=-8 * K, riza=-10 * K, y=-2 * math.sin(math.pi * suave(t, 6, 66)), ore=(40 * onda(t, 12) * K, 40 * onda(t, 12) * K))
        return Anim(f, 72)

    def A4(self):       # saluda con una oreja y luego con la otra
        def f(t):
            K = tramo(t, 0, 10, 86, 96); a = tramo(t, 6, 12, 38, 44); b = tramo(t, 48, 54, 80, 86); s = onda(t, 9); return self.P(abre=6 * K, ola=2 * K, t=t, rol=(9 * a - 9 * b), ore=((26 + 30 * s) * a - 20 * b, (26 + 30 * s) * b - 20 * a), y=-.4 * K)
        return Anim(f, 96)

    def A5(self):       # gira como una peonza con la falda abierta
        def f(t):
            K = tramo(t, 0, 16, 74, 90); return self.P(gui=720 * suave(t, 6, 84), abre=36 * K, riza=-14 * K, ore=(24 * K, 24 * K), y=-1.4 * K)
        return Anim(f, 90)

    def ATAQUE(self):
        def f(t):
            c = curva(t, (0, 0), (3, 1), (5, 0)); g = curva(t, (3, 0), (6, 1), (9, .8), (14, 0)); return self.P(abre=lambda i: 60 * g if i in (2, 3, 4, 5) else 0, z=1 * c - 2.4 * g, alza=10 * g, ore=(-40 * g, -40 * g))
        return Anim(f, 14)

    def E0(self):       # susto: se hincha como un globo y sale aleteando
        def f(t):
            K = tramo(t, 0, 4, 30, 40); return self.P(abre=(20 + 14 * onda(t, 8)) * K, riza=34 * K, y=-1.5 * K, rol=5 * onda(t, 6) * K, ore=(60 * onda(t, 6) * K, 60 * onda(t, 6) * K))
        return Anim(f, 40)


class EstrellaMar(Base):
    """Cinco brazos de tres piezas (ray, raya, rayb): se levantan, se rizan y ondulan en rueda."""
    SENTADO = G0 = G1 = G2 = G3 = G4 = G5 = G6 = G7 = G8 = None

    def P(self, sube=0, riza=0, gira=0, **k):
        mas = dict(k.pop('mas', None) or {}); f = lambda v, i: v(i) if callable(v) else v
        for i in range(5):
            a, z, g = f(sube, i), f(riza, i), f(gira, i); mas['ray%d' % i] = (-a, g, 0); mas['raya%d' % i] = (-z, .7 * g, 0); mas['rayb%d' % i] = (-1.3 * z, .7 * g, 0)
        return self.b.pose(mas=mas, **k)

    def REPOSO(self):   # las puntas van por libre, muy despacio
        def f(t):
            return self.P(riza=lambda i: 6 + 6 * onda(t, 80, i * .2), gira=lambda i: 3 * onda(t, 160, i * .37))
        return Anim(f, 160, 0)

    def NADAR(self):    # si se cae, planea con los brazos en alto
        def f(t):
            return self.P(y=-.5, sube=14 + 4 * onda(t, 40), riza=lambda i: 8 + 5 * onda(t, 40, i * .2), rol=4 * onda(t, 40), alza=4 * onda(t, 40, .25))
        return Anim(f, 40, 0)

    def A1(self):       # ola en rueda por los cinco brazos
        def f(t):
            K = tramo(t, 0, 16, 124, 140); return self.P(sube=lambda i: 26 * max(0, onda(t, 36, -i / 5.0)) * K, riza=lambda i: 20 * max(0, onda(t, 36, -i / 5.0 - .08)) * K)
        return Anim(f, 140)

    def A2(self):       # riza las puntas hacia arriba y las suelta
        def f(t):
            return self.P(riza=lambda i: 40 * curva(t - 3.0 * i, (0, 0), (30, 1), (64, 1), (88, 0)))
        return Anim(f, 102)

    def A3(self):       # se arquea de puntillas
        def f(t):
            K = curva(t, (0, 0), (30, 1), (80, 1.05), (110, 0)); return self.P(y=-2.6 * K, sube=-22 * K, riza=8 * K, rol=3 * onda(t, 40) * K)
        return Anim(f, 110)

    def A4(self):       # saluda con un brazo
        def f(t):
            K = tramo(t, 0, 18, 82, 100); s = onda(t, 20) * K; return self.P(sube=lambda i: 48 * K if i == 0 else 0, riza=lambda i: (22 + 14 * s) if i == 0 else 4 * K, gira=lambda i: 12 * s if i == 0 else 0)
        return Anim(f, 100)

    def A5(self):       # se da la vuelta sobre si misma, poquito a poco
        def f(t):
            K = tramo(t, 0, 10, 110, 120); return self.P(gui=72 * suave(t, 6, 114), gira=lambda i: 9 * onda(t, 30, i * .2) * K, riza=lambda i: 8 * max(0, onda(t, 30, i * .2)) * K)
        return Anim(f, 120)

    def E0(self):       # suelta un brazo y encoge los demas
        def f(t):
            K = curva(t, (0, 0), (4, 1), (20, .8), (40, 0)); return self.P(sube=lambda i: 20 * K, riza=lambda i: 24 * K, rol=6 * onda(t, 6) * K)
        return Anim(f, 40)

    def E1(self):       # abraza una concha y la abre (cruje en el 40)
        def f(t):
            K = tramo(t, 0, 16, 60, 76); v = onda(t, 5) * tramo(t, 18, 24, 38, 42); return self.P(y=-3.0 * K, sube=(-30 + v) * K, riza=(-14 + 2 * v) * K)
        return Anim(f, 76)

    def ATAQUE(self):
        def f(t):
            g = curva(t, (0, 0), (5, 1), (9, .8), (14, 0)); return self.P(y=-1.5 * g, z=-1.2 * g, sube=-16 * g)
        return Anim(f, 14)


# ---- grupo 22: bichos y pequenos
class Tarantula(AranaCiega):
    boca_z = -5.5

    def A1(self):       # patas de delante en alto, saludando
        def f(t):
            K = tramo(t, 0, 12, 86, 100); a, b = onda(t, 20) * K, onda(t, 20, .5) * K; return self.P(alza=14 * K, y=-.4 * K, z=.8 * K, pies={'r0': (.8 * K, (-7 - 2 * a) * K, -1.5 * K), 'l0': (.8 * K, (-7 - 2 * b) * K, -1.5 * K), 'r1': (.6 * K, (-1.6 - 1.2 * b) * K, -1.6 * K), 'l1': (.6 * K, (-1.6 - 1.2 * a) * K, -1.6 * K)}, mas=dict(self.adorno(t), right_fang=(-18 * K, 0, 0), left_fang=(-18 * K, 0, 0)))
        return Anim(f, 100)

    def A6(self):
        return self.encoge(140, 2.6, -.1)

    def AGRESIVO(self):
        def f(t):
            s = onda(t, 24); return self.P(alza=17 + s, y=-.7, z=.6, pies={'r0': (.6, -7.5 - .7 * s, -.8), 'l0': (.6, -7.5 + .7 * s, -.8)}, mas=dict(self.adorno(t), right_fang=(-34, 0, 0), left_fang=(-34, 0, 0), right_palp=(-16, 0, 0), left_palp=(-16, 0, 0)))
        return Anim(f, 48, 0)

    def E0(self):       # se frota la barriga con las patas de atras y vuelan los pelos
        def f(t):
            K = tramo(t, 0, 6, 36, 44); a, b = onda(t, 5) * K, onda(t, 5, .5) * K; p = lambda r: (-4.4 * K, (-7.4 + 1.3 * r) * K, (.4 + 1.2 * r) * K); return self.P(alza=-15 * K, y=-.6 * K, pies={'r3': p(a), 'l3': p(b)}, mas=dict(self.adorno(t), tail=((-12 + 3 * a) * K, 5 * a, 0)))
        return Anim(f, 44)

    def E1(self):       # la muda: aprieta, se hincha, tiembla y sale nueva (en el 90)
        def f(t):
            K = tramo(t, 0, 16, 100, 120); v = onda(t, 4) * tramo(t, 20, 60, 84, 92); p = {n: (-.45 * (abs(z['f'][0]) - abs(z['h'][0])) * K, 0, -.25 * z['f'][2] * K) for n, z in self.zancas.items()}; s = curva(t, (84, 0), (92, 1), (100, 1), (116, 0)); return self.P(y=(1.6 * (K - s)) - 1.4 * s, rol=3 * v, gui=2 * v, pies=p, mas=dict(self.adorno(t, 1 - K), tail=(6 * v + 8 * K, 0, 0), right_palp=(20 * K, 0, 0), left_palp=(20 * K, 0, 0)))
        return Anim(f, 120)


class BichoElitros(EscarabajoHercules):
    """Escarabajos sin cuernos que vuelan: abren las tapas y zumban."""
    boca_z = -5.0
    E1 = None

    def pinza(self, k, ab=0):
        return {}

    def VOLAR(self):
        def f(t):
            u = 2 * math.pi * t / 40.0; m = self.adorno(t, .3); m.update(self.abre(1, 34 * math.cos(u) - 6)); return self.P(y=.2 * math.sin(u), alza=15, pies=self.recogidas(), mas=m)
        return Anim(f, 40, 0)
    PLANEAR = None

    def ATAQUE(self):
        return Insecto.ATAQUE(self)

    def muerta(self, dur, y):
        """Se tira de espaldas con las patas encogidas y no mueve ni una antena."""
        def f(t):
            g = curva(t, (0, 0), (7, 1), (dur - 14, 1), (dur - 2, 0)); q = tramo(t, 4, 9, dur - 16, dur - 8); v = onda(t, 5) * tramo(t, dur - 36, dur - 30, dur - 18, dur - 12); p = {n: ('ang', 0, 34 * q + 5 * v, 62 * q) for n in self.zancas}
            return self.P(rol=180 * g, y=y * g - 2.4 * math.sin(math.pi * g), pies=p if g > .02 else None, mas=self.adorno(t, 1 - g))
        return Anim(f, dur)


class Luciernaga(BichoElitros):
    boca_z = -4.6

    def A1(self):       # sube el farol y lo ensena
        def f(t):
            K = tramo(t, 0, 14, 84, 100); v = onda(t, 28) * K; return self.P(alza=(-20 - 3 * v) * K, y=-.6 * K, gui=9 * v, mas=dict(self.adorno(t), tail=(6 * K, 0, 0)))
        return Anim(f, 100)

    def A6(self):
        return self.encoge(170, .8, .3)


class Mariquita(BichoElitros):
    boca_z = -5.4

    def A1(self):       # sube a la punta y otea, meneandose
        def f(t):
            K = tramo(t, 0, 12, 78, 90); v = onda(t, 15) * K; return self.P(alza=16 * K, y=-.4 * K, rol=4 * v, gui=8 * onda(t, 45) * K, mas=self.adorno(t, 1 + K))
        return Anim(f, 90)

    def A6(self):
        return self.encoge(170, .9, .35)

    def E0(self):
        return self.muerta(100, -1.3)


class EscarabajoPelotero(BichoElitros):
    boca_z = -5.8

    def A1(self):       # baila encima de si mismo para orientarse con el sol
        def f(t):
            K = tramo(t, 0, 8, 92, 100); return self.P(gui=360 * suave(t, 6, 94), y=-.4 * K, alza=6 * onda(t, 25) * K, pies={n: ('ang', 14 * math.sin(2 * math.pi * t / 14.0 + 1.6 * int(n[1:])) * K, 5 * K, -4 * K) for n in self.zancas}, mas=self.adorno(t))
        return Anim(f, 100)

    def A6(self):
        return self.encoge(170, 1.1, .3)

    def V2(self):       # del reves: las manos en el suelo y las patas de atras en la bola
        def f(t):
            s = onda(t, 10); p = {}
            for n, z in self.zancas.items():
                x, y, w = z['f']
                p[n] = (-2 * abs(x), 0, -2 * w) if n[1] != '2' else (-2 * abs(x) + 1.4, -7.2 + .5 * (s if n[0] == 'r' else -s), -5.4 - w)
            return self.P(gui=180, alza=-24, y=-.9 + .15 * s, z=.8, rol=2 * onda(t, 20), pies=p, mas=self.adorno(t))
        return Anim(f, 20, 0)

    def E0(self):       # amasa la bola a palmadas
        def f(t):
            K = tramo(t, 0, 8, 70, 80); a, b = onda(t, 10) * K, onda(t, 10, .5) * K; return self.P(alza=12 * K, y=-.5 * K, z=1.2 * K, rol=2 * a, pies={'r0': (-.8 * K, (-5.5 - 1.6 * a) * K, -.8 * K), 'l0': (-.8 * K, (-5.5 - 1.6 * b) * K, -.8 * K)}, h=(6 * a, 0, 0), mas=self.adorno(t))
        return Anim(f, 80)


class HormigaCortahojas(Insecto):
    boca_z = -5.2

    def ant(self, d=(0, 0, 0), i=(0, 0, 0)):
        return dict(right_antenna=(d[0], d[1], d[2]), left_antenna=(i[0], -i[1], -i[2]), right_antenna_tip=(-.7 * d[0], 0, 0), left_antenna_tip=(-.7 * i[0], 0, 0))

    def muerde(self, k):
        return dict(right_mandible=(0, 26 * k, 0), left_mandible=(0, -26 * k, 0))

    def adorno(self, t, k=1.0):
        m = self.ant((9 * onda(t, 26.667) * k, 8 * onda(t, 53.333) * k, 0), (9 * onda(t, 20) * k, 8 * onda(t, 40) * k, 0)); m.update(self.muerde(.15 * onda(t, 80) * k)); m['tail'] = (2 * onda(t, 80) * k, 0, 0); return m

    def con(self, t, k, **o):
        m = self.adorno(t, k); m.update(o); return m

    def A1(self):       # tantea el aire con las antenas
        def f(t):
            K = tramo(t, 0, 10, 80, 90); m = self.ant(((-14 + 20 * onda(t, 11)) * K, 14 * onda(t, 23) * K, 0), ((-14 + 20 * onda(t, 11, .4)) * K, 14 * onda(t, 19) * K, 0)); return self.P(alza=6 * K, h=(-14 * K, 12 * onda(t, 45) * K, 0), mas=m)
        return Anim(f, 90)

    def A2(self):
        return self.limpia_antena(100)

    def A3(self):       # afila las mandibulas
        def f(t):
            K = tramo(t, 0, 8, 62, 72); v = onda(t, 7); return self.P(h=(8 * K, 0, 5 * onda(t, 24) * K), mas=self.con(t, 1 - K, **self.muerde((.5 + .6 * v) * K)))
        return Anim(f, 72)

    def A4(self):       # se empina sobre las patas de atras
        def f(t):
            K = tramo(t, 0, 14, 82, 96); a = onda(t, 16) * K; return self.P(alza=24 * K, y=-1.2 * K, z=1 * K, pies={'r0': (.4 * K, (-5 - 1.4 * a) * K, -.8 * K), 'l0': (.4 * K, (-5 + 1.4 * a) * K, -.8 * K)}, h=(-8 * K, 10 * onda(t, 48) * K, 0), mas=self.adorno(t, 1.5))
        return Anim(f, 96)

    def A5(self):       # tiembla el abdomen: "hay hojas por aqui"
        def f(t):
            K = tramo(t, 0, 10, 70, 80); return self.P(alza=-9 * K, y=-.3 * K, mas=self.con(t, 1, tail=((26 + 7 * onda(t, 6)) * K, 0, 0)))
        return Anim(f, 80)

    def A6(self):
        return self.encoge(150, 2.6, .25)

    def V2(self):       # carga la hoja en alto, como una vela
        def f(t):
            s = onda(t, 20); return self.P(alza=4, mas=self.con(t, .7, head=(-14 + 1.5 * s, 0, 1.5 * onda(t, 40)), leaf=(2 * s, 0, 4 * onda(t, 40, -.1)), **self.muerde(-.3)))
        return Anim(f, 40, 0)

    def E0(self):       # corta la hoja: rasca, rasca y chas (en el 44)
        def f(t):
            K = tramo(t, 0, 8, 46, 56); v = onda(t, 6); return self.P(alza=12 * K, y=-.6 * K, h=((-10 + 5 * v) * K, 9 * onda(t, 28) * K, 0), pies={'r0': (.3 * K, -3.4 * K, -1.2 * K), 'l0': (.3 * K, -3.4 * K, -1.2 * K)}, mas=self.con(t, 1 - K, **self.muerde((.2 + .8 * v) * K)))
        return Anim(f, 56)


class InsectoPalo(Insecto):
    boca_z = -9.6

    def estirado(self, K=1.0):
        """Las patas de delante juntas al frente, como si la rama siguiera."""
        return {n: (-(abs(self.zancas[n]['f'][0]) - .6) * K, -6.0 * K, -6.5 * K) for n in ('r0', 'l0')}

    def V1(self):       # soy una rama, soy una rama...
        def f(t):
            a = onda(t, 40) + .3 * onda(t, 80); return self.P(x=1.0 * a, rol=4 * a, alza=6, y=.4 + .2 * onda(t, 80), pies=self.estirado(), mas=self.ant((8, -6, 0), (8, -6, 0)))
        return Anim(f, 80, 0)

    def A1(self):       # se mece con el viento
        def f(t):
            K = tramo(t, 0, 12, 118, 130); a = (onda(t, 26) + .4 * onda(t, 65)) * K; return self.P(x=1.6 * a, rol=7 * a, mas=self.adorno(t, 1 - K))
        return Anim(f, 130)

    def A2(self):
        return self.lame(110, 'l0', 9.0)

    def A3(self):       # tantea donde pisar, con mucha educacion
        return self.frente(110, 24.0)

    def A4(self):       # arquea la cola como un escorpion de mentira
        def f(t):
            K = tramo(t, 0, 18, 82, 100); s = onda(t, 32) * K; return self.P(alza=-8 * K, mas=dict(self.adorno(t), tail=((34 + 4 * s) * K, 0, 0), tail_tip=((40 + 6 * s) * K, 0, 0)))
        return Anim(f, 100)

    def A5(self):       # sube y baja como un ascensor
        def f(t):
            K = tramo(t, 0, 10, 84, 96); return self.P(y=(1 + 2.2 * onda(t, 24)) * K, alza=3 * onda(t, 48) * K, mas=self.adorno(t))
        return Anim(f, 96)

    def A6(self):
        return self.encoge(150, 4.2, -.1)

    def E0(self):       # se cae tieso: aqui solo hay un palo
        def f(t):
            K = curva(t, (0, 0), (6, 1), (84, 1), (100, 0)); r = curva(t, (0, 0), (6, 1.15), (9, .92), (12, 1), (84, 1), (100, 0)); p = {n: (-(abs(z['f'][0]) - .7) * K, 0, (-4.5 if n[1] == '0' else 5.5 if n[1] == '2' else 3.5) * K) for n, z in self.zancas.items()}; return self.P(y=4.6 * r, rol=0, pies=p, mas=self.ant((12 * K, -8 * K, 0), (12 * K, -8 * K, 0)))
        return Anim(f, 100)


class PolillaLuna(Mariposa):
    boca_z = -3.4

    def reposo_alas(self, t):
        return self.alas(4 + 4 * onda(t, 80), 0, 3 + 4 * onda(t, 80, -.06))

    def VOLAR(self):    # aletazos amplios y calmados
        def f(t):
            u = 2 * math.pi * t / 40.0; m = self.alas(14 + 46 * math.cos(u), -8 * math.sin(u), 12 + 40 * math.cos(u - .6), -4 * math.sin(u - .6)); m.update(self.ant((-8 + 4 * math.sin(u), 0, 0), (-8 + 4 * math.sin(u), 0, 0))); m['tail'] = (6 + 8 * math.sin(u), 0, 0); return self.P(y=1.6 * math.sin(u), alza=12 + 5 * math.cos(u), pies=self.recogidas(), mas=m)
        return Anim(f, 40, 0)

    def A1(self):       # ensena los cuatro ojos de las alas
        def f(t):
            K = tramo(t, 0, 10, 110, 120); a = curva(t % 40.0, (0, 0), (18, 1), (26, 1), (40, 0)); return self.P(rol=2 * onda(t, 60) * K, mas=self.con(t, self.alas(4 + (54 - 62 * a) * K, 0, 3 + (50 - 56 * a) * K)))
        return Anim(f, 120)

    def A2(self):       # huele la noche con las antenas de pluma
        def f(t):
            K = tramo(t, 0, 12, 88, 100); a, b = onda(t, 12) * K, onda(t, 12, .4) * K; m = self.con(t, self.reposo_alas(t), 1 - K); m.update(self.ant((-12 * K + 12 * a, 14 * b, 0), (-12 * K + 12 * b, 14 * a, 0))); return self.P(alza=8 * K, h=(-6 * K, 12 * onda(t, 50) * K, 0), mas=m)
        return Anim(f, 100)

    def A6(self):       # duerme con las alas juntas en alto
        def f(t):
            K = tramo(t, 0, 24, 150, 170); return self.P(y=.6 * K, mas=self.con(t, self.alas(4 + (66 + 1.5 * onda(t, 70)) * K, 0, 3 + (64 + 1.5 * onda(t, 70)) * K), 1 - .8 * K, tail=(6 * K, 0, 0)))
        return Anim(f, 170)


class RanaDardo(RanaCueva):
    def A7(self):       # presume de colores, a saltitos en el sitio
        def f(t):
            K = tramo(t, 0, 6, 74, 84); u = (t - 8) % 16.0; s = math.sin(math.pi * min(1, u / 9.0)) * tramo(t, 8, 9, 70, 72); return self.P(y=-2.6 * s, alza=(6 + 6 * s) * K, gui=16 * onda(t, 64) * K, h=(-6 * K, 0, 0), mas=self.papo(.5 * K))
        return Anim(f, 84)


class SalamandraFuego(SalamandraChina):
    def A3(self):       # se da un bano de lluvia: panza al suelo y cabeza en alto
        def f(t):
            K = tramo(t, 0, 16, 104, 120); return self.P(alza=8 * K, h=((-22 + 4 * onda(t, 40)) * K, 14 * onda(t, 60) * K, 0), jaw=(8 + 6 * onda(t, 20)) * K, cola=(0, 16 * onda(t, 60) * K), cola2=(0, 18 * onda(t, 60, -.15) * K))
        return Anim(f, 120)

    def V1(self):       # aplastada bajo la hojarasca, esperando que llueva
        def f(t):
            r = onda(t, 80); return self.P(suelo=1, alza=-2 + .8 * r, h=(8 + .8 * r, 16, 0), cola=(2, 24), cola2=(0, 28 + 2 * r))
        return Anim(f, 80, 0)

    def E0(self):       # arquea el lomo y suelta el chorrito (en el 10)
        def f(t):
            c = curva(t, (0, 0), (8, 1), (11, 0)); g = curva(t, (8, 0), (11, 1), (20, .8), (34, 0)); v = onda(t, 4) * g; return self.P(y=.5 * c - 1.0 * g, alza=-6 * c + 4 * g + v, h=(14 * c - 20 * g, 0, 0), jaw=8 * g, cola=(-16 * g, 8 * v), cola2=(-12 * g, 12 * v))
        return Anim(f, 34)


class Tuatara(IguanaMarina):
    E1 = E2 = None

    def A6(self):       # bosteza, se lo piensa y sigue a lo suyo
        return self.estira(110)

    def V1(self):       # al sol, sin prisa ninguna
        def f(t):
            r = onda(t, 80); return self.P(suelo=1, alza=3 + .8 * r, h=(-8 + r, 6 * onda(t, 160), 0), cola=(2, 10), cola2=(0, 14 + 2 * r))
        return Anim(f, 160, 0)


ANIMALES = {'leon': Leon, 'tigre': Tigre, 'leopardo_nieves': LeopardoNieves, 'lobo_iberico': LoboIberico, 'oso_pardo': OsoPardo, 'ciervo': Ciervo,
            'elefante': Elefante, 'jirafa': Jirafa, 'cebra': Cebra, 'panda_rojo': PandaRojo,
            'guepardo': Guepardo, 'jaguar': Jaguar, 'lince': Lince, 'oso_polar': OsoPolar, 'lobo_artico': LoboArtico, 'reno': Reno, 'alce': Alce,
            'rinoceronte': Rinoceronte, 'hipopotamo': Hipopotamo, 'mapache': Mapache, 'jabali': Jabali, 'bisonte': Bisonte, 'hiena': Hiena, 'leopardo': Leopardo, 'puma': Puma, 'oso_negro': OsoNegro,
            'capibara': Capibara, 'castor': Castor, 'nutria': Nutria, 'koala': Koala, 'tejon': Tejon, 'lobo_crin': LoboCrin, 'nu': Nu, 'bufalo': Bufalo, 'gacela': Gacela, 'tapir': Tapir,
            'okapi': Okapi, 'mofeta': Mofeta, 'suricata': Suricata, 'gorila': Gorila,
            'orangutan': Orangutan, 'chimpance': Chimpance, 'gibon': Gibon, 'mandril': Mandril, 'lemur': Lemur, 'cabra_montes': CabraMontes, 'yak': Yak, 'caracal': Caracal, 'serval': Serval, 'fenec': Fenec, 'perro_salvaje': PerroSalvaje, 'coati': Coati, 'huron': Huron, 'tejon_miel': TejonMiel, 'demonio_tasmania': DemonioTasmania, 'wombat': Wombat, 'marmota': Marmota, 'liebre_artica': LiebreArtica, 'ardilla': ArdillaRoja, 'numbat': Numbat, 'perezoso': Perezoso, 'oso_hormiguero': OsoHormiguero, 'pangolin': Pangolin, 'puercoespin': Puercoespin, 'equidna': Equidna, 'ornitorrinco': Ornitorrinco, 'cerdo_hormiguero': CerdoHormiguero, 'rata_monte': RataMonte, 'rata_topo_desnuda': RataTopoDesnuda, 'topo_nariz_estrellada': TopoNariz, 'tortuga_gigante': TortugaGigante, 'komodo': Komodo, 'cocodrilo': Cocodrilo, 'camaleon': Camaleon, 'iguana_marina': IguanaMarina, 'varano_roca': VaranoRoca, 'monstruo_gila': Lagarto, 'chuckwalla': Chuckwalla, 'geco_leopardo': GecoLeopardo, 'geco_tokay': GecoTokay, 'geco_cueva': GecoCueva, 'salamandra_china': SalamandraChina, 'salamandra_cueva': GecoCueva, 'olm': Olm, 'sapo_partero': SapoPartero, 'rana_cueva': RanaCueva, 'musarana_cueva': RataMonte, 'foca': Foca, 'leon_marino': LeonMarino, 'morsa': Morsa, 'flamenco': Flamenco, 'avestruz': Avestruz, 'kiwi': Kiwi, 'casuario': Casuario, 'pavo_real': PavoReal, 'pinguino': Pinguino, 'pinguino_macaroni': PinguinoMacaroni, 'cisne': Cisne, 'ciguena': Ciguena, 'pelicano': Pelicano, 'aguila': Aguila, 'condor': Condor, 'tucan': Tucan, 'buho': Buho, 'frailecillo': Frailecillo, 'colibri': Colibri, 'martin_pescador': MartinPescador, 'salangana': Salangana, 'guacharo': Guacharo, 'murcielago_orejudo': Murcielago, 'murcielago_pescador': Murcielago, 'murcielago_vampiro': Murcielago, 'murcielago_herradura': Murcielago, 'orca': Orca, 'ballena': Ballena, 'narval': Narval, 'manati': Manati, 'serpiente': Serpiente, 'anaconda': Anaconda, 'cobra': Cobra, 'erizo': Erizo, 'cecilia': Cecilia, 'culebra_cuevas': CulebraCuevas, 'ciempies_gigante': CiempiesGigante, 'escorpion': Escorpion, 'cangrejo': Cangrejo, 'grillo_cueva': GrilloCueva, 'arana_ciega': AranaCiega, 'calamar_gigante': CalamarGigante, 'pulpo': Pulpo, 'medusa': Medusa, 'buey_almizclero': BueyAlmizclero, 'facoquero': Facoquero, 'gloton': Gloton, 'manul': Manul, 'gineta': Gineta, 'orix': Orix, 'tarsio': Tarsio, 'lagarto_gorguera': LagartoGorguera, 'dragon_barbudo': DragonBarbudo, 'tortuga_caiman': TortugaCaiman, 'picozapato': Picozapato, 'secretario': Secretario, 'correcaminos': Correcaminos, 'pajaro_carpintero': PajaroCarpintero, 'gaviota': Gaviota, 'cuervo': Cuervo, 'elefante_marino': ElefanteMarino, 'beluga': Beluga, 'tiburon_martillo': TiburonMartillo, 'cangrejo_ermitano': CangrejoErmitano, 'mariposa': Mariposa, 'libelula': Libelula, 'mantis': Mantis, 'escarabajo_hercules': EscarabajoHercules, 'caracol_gigante': CaracolGigante, 'quokka': Quokka, 'chinchilla': Chinchilla, 'jerbo': Jerbo, 'aye_aye': AyeAye, 'fosa': Fosa, 'saiga': Saiga, 'binturong': Binturong, 'babirusa': Babirusa, 'lechuza': Lechuza, 'abubilla': Abubilla, 'grulla_coronada': GrullaCoronada, 'quetzal': Quetzal, 'caballito_mar': CaballitoMar, 'sepia': Sepia, 'bogavante': Bogavante, 'kudu': Kudu, 'dik_dik': DikDik, 'ciervo_almizclero': CiervoAlmizclero, 'mono_narigudo': MonoNarigudo, 'titi_emperador': TitiEmperador, 'tamandua': Tamandua, 'marta': Marta, 'liron': Liron, 'musarana_elefante': MusaranaElefante, 'zorro_volador': ZorroVolador, 'emu': Emu, 'calao': Calao, 'urraca': Urraca, 'ave_paraiso': AveParaiso, 'aguila_arpia': AguilaArpia, 'kakapo': Kakapo, 'garza_real': GarzaReal, 'basilisco': Basilisco, 'gavial': Gavial, 'dragon_volador': DragonVolador, 'cachalote': Cachalote, 'tiburon_ballena': TiburonBallena, 'rape_abisal': RapeAbisal, 'morena': Morena, 'gamba_mantis': GambaMantis, 'nutria_marina': NutriaMarina, 'cangrejo_arana': CangrejoArana, 'cangrejo_herradura': CangrejoHerradura, 'pulpo_dumbo': PulpoDumbo, 'estrella_mar': EstrellaMar, 'tarantula': Tarantula, 'luciernaga': Luciernaga, 'hormiga_cortahojas': HormigaCortahojas, 'escarabajo_pelotero': EscarabajoPelotero, 'insecto_palo': InsectoPalo, 'polilla_luna': PolillaLuna, 'mariquita': Mariquita, 'rana_dardo': RanaDardo, 'salamandra_fuego': SalamandraFuego, 'tuatara': Tuatara}
