"""Modelos de bloques para Minecraft: geometría, reparto automático de la textura, pintura,
exportación a Java y vista previa.

Coordenadas de Minecraft: y crece hacia abajo, el suelo está en y=24 y la cabeza mira a -z.
"""
import math
import os
import random

import numpy as np
from PIL import Image

from pintura import Pincel, TRANSP

RAIZ = os.path.dirname(os.path.dirname(os.path.dirname(os.path.abspath(__file__))))


class Caja:
    def __init__(self, origen, tam, pintar, inflar=0.0, clave=None, detalle=None):
        self.origen = tuple(float(x) for x in origen)
        self.tam = tuple(int(x) for x in tam)
        self.pintar = pintar          # funcion(pincel, cara, rect)
        self.detalle = detalle        # funcion(pincel, caras) tras pintar
        self.inflar = inflar
        self.clave = clave            # cajas con la misma clave comparten textura
        self.uv = None

    def huella(self):
        w, h, d = self.tam
        return max(1, 2 * (w + d)), max(1, d + h)

    def caras(self):
        u, v = self.uv
        w, h, d = self.tam
        return {
            'arriba': (u + d, v, w, d), 'abajo': (u + d + w, v, w, d),
            'lado_a': (u, v + d, d, h), 'frente': (u + d, v + d, w, h),
            'lado_b': (u + d + w, v + d, d, h), 'detras': (u + 2 * d + w, v + d, w, h),
        }


class Parte:
    def __init__(self, nombre, pivote=(0, 0, 0), rot=(0, 0, 0), cajas=(), hijos=()):
        self.nombre, self.pivote, self.rot = nombre, tuple(pivote), tuple(rot)
        self.cajas, self.hijos = list(cajas), list(hijos)

    def todas(self):
        yield self
        for h in self.hijos:
            yield from h.todas()

    def buscar(self, nombre):
        for p in self.todas():
            if p.nombre == nombre:
                return p
        raise KeyError(nombre)


def C(origen, tam, pintar, **kw):
    return Caja(origen, tam, pintar, **kw)


def P(nombre, pivote=(0, 0, 0), rot=(0, 0, 0), cajas=(), hijos=()):
    return Parte(nombre, pivote, tuple(math.radians(r) for r in rot), cajas, hijos)


# ------------------------------------------------------------------ reparto de textura
def repartir(raiz):
    """Coloca cada caja en la textura por estanterías. Devuelve (ancho, alto)."""
    unicas, vistas = [], {}
    for p in raiz.todas():
        for c in p.cajas:
            if c.clave and c.clave in vistas:
                continue
            unicas.append(c)
            if c.clave:
                vistas[c.clave] = c
    area = sum(c.huella()[0] * c.huella()[1] for c in unicas)
    ancho = 64 if area < 64 * 64 * 0.6 else (128 if area < 128 * 128 * 0.6 else 256)
    ancho = max(ancho, max(c.huella()[0] for c in unicas))
    while True:
        orden = sorted(unicas, key=lambda c: (-c.huella()[1], -c.huella()[0]))
        x = y = alto_fila = 0
        ok = True
        for c in orden:
            fw, fh = c.huella()
            if x + fw > ancho:
                x, y, alto_fila = 0, y + alto_fila, 0
            if fw > ancho:
                ok = False
                break
            c.uv = (x, y)
            x += fw
            alto_fila = max(alto_fila, fh)
        usado = y + alto_fila
        alto = 32
        while alto < usado:
            alto *= 2
        if ok and alto <= ancho * 2:
            break
        ancho *= 2
    for p in raiz.todas():
        for c in p.cajas:
            if c.clave and c.uv is None:
                c.uv = vistas[c.clave].uv
    return ancho, alto


VOLUMEN = [True]


def _ajusta(px, f):
    r, g, b, a = px
    if a == 0:
        return px
    if f >= 0:
        return (int(r + (255 - r) * f), int(g + (255 - g) * f), int(b + (255 - b) * f), a)
    return (int(r * (1 + f)), int(g * (1 + f)), int(b * (1 + f)), a)


def volumen(img, caras):
    """Luz desde arriba: caras laterales con degradado (claro arriba, oscuro abajo), bordes laterales algo más
    oscuros para dar redondez, la cara de arriba más clara y la de abajo en sombra."""
    for nombre, (u, v, w, h) in caras.items():
        if w <= 0 or h <= 0:
            continue
        for y in range(h):
            for x in range(w):
                if nombre == 'arriba':
                    f = 0.07
                elif nombre == 'abajo':
                    f = -0.2
                else:
                    t = y / max(1, h - 1)
                    f = 0.08 - 0.22 * t if h >= 3 else 0.0
                    if w >= 4 and (x == 0 or x == w - 1):
                        f -= 0.06
                img.putpixel((u + x, v + y), _ajusta(img.getpixel((u + x, v + y)), f))


def textura(raiz, tam, semilla=1):
    rng = random.Random(semilla)
    img = Image.new('RGBA', tam, TRANSP)
    pin = Pincel(img, rng)
    hechas = set()
    auto = getattr(raiz, 'auto', None)
    sitio = None
    if auto:
        import estilo_auto
        sitio = estilo_auto.sitio_ojos(raiz)
    for p in raiz.todas():
        for c in p.cajas:
            if c.uv in hechas and c.clave:
                continue
            hechas.add(c.uv)
            caras = c.caras()
            for nombre, r in caras.items():
                if r[2] > 0 and r[3] > 0:
                    c.pintar(pin, nombre, r)
            if auto:
                estilo_auto.limpiar(img, caras, rng)
                if sitio and p is sitio[0]:
                    estilo_auto.quitar_ojos_de_lado(img, caras)
                    if c is sitio[1]:
                        estilo_auto.quitar_ojos_de_delante(img, caras, sitio)
            if VOLUMEN[0] and min(c.tam) > 0:
                volumen(img, caras)
            if c.detalle:
                c.detalle(pin, caras)
    ojos = getattr(raiz, 'ojos', None)
    if sitio:
        estilo_auto.ojos_delante(img, sitio, auto)
    elif ojos:
        import ojos_bonitos
        ojos_bonitos.poner(raiz, img, **ojos)
    for p in raiz.todas():   # al final, se borran las cajas que esta variante no tiene
        for c in p.cajas:
            if getattr(c.pintar, 'invisible', None) and c.pintar.invisible():
                for u, v, w, h in c.caras().values():
                    if w > 0 and h > 0:
                        img.paste(TRANSP, (int(u), int(v), int(u + w), int(v + h)))
    return img


# ------------------------------------------------------------------ Java
def _f(x):
    s = ('%.4f' % x).rstrip('0').rstrip('.')
    if s in ('-0', ''):
        s = '0'
    if '.' not in s:
        s += '.0'
    return s + 'F'


def java_layer(clase, raiz, tam):
    lineas = []
    n = [0]

    def parte(p, padre):
        cl = 'CubeListBuilder.create()'
        for c in p.cajas:
            x, y, z = c.origen
            w, h, d = c.tam
            deform = ', new CubeDeformation(%s)' % _f(c.inflar) if c.inflar else ''
            cl += '\n\t\t\t\t.texOffs(%d, %d).addBox(%s, %s, %s, %s, %s, %s%s)' % (
                c.uv[0], c.uv[1], _f(x), _f(y), _f(z), _f(w), _f(h), _f(d), deform)
        pose = 'PartPose.offsetAndRotation(%s, %s, %s, %s, %s, %s)' % tuple(map(_f, p.pivote + p.rot))
        n[0] += 1
        var = 'p%d' % n[0]
        lineas.append('\t\tPartDefinition %s = %s.addOrReplaceChild("%s", %s,\n\t\t\t%s);' % (var, padre, p.nombre, cl, pose))
        for h in p.hijos:
            parte(h, var)

    for h in raiz.hijos:
        parte(h, 'root')
    return '''package es.animales.client.model.capas;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/gen: no editar a mano. */
@SuppressWarnings("unused")
public final class %s {
	private %s() {}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
%s
		return LayerDefinition.create(mesh, %d, %d);
	}
}
''' % (clase, clase, '\n'.join(lineas), tam[0], tam[1])


# ------------------------------------------------------------------ vista previa
def _rot(rx, ry, rz):
    cx, sx, cy, sy, cz, sz = math.cos(rx), math.sin(rx), math.cos(ry), math.sin(ry), math.cos(rz), math.sin(rz)
    Rx = np.array([[1, 0, 0], [0, cx, -sx], [0, sx, cx]])
    Ry = np.array([[cy, 0, sy], [0, 1, 0], [-sy, 0, cy]])
    Rz = np.array([[cz, -sz, 0], [sz, cz, 0], [0, 0, 1]])
    return Rz @ Ry @ Rx


def _quads(raiz, ocultar=()):
    out = []

    def rec(p, M, t):
        if p.nombre in ocultar:
            return
        R = M @ _rot(*p.rot)
        T = t + M @ np.array(p.pivote, dtype=float)
        for c in p.cajas:
            g = c.inflar
            x0, y0, z0 = np.array(c.origen) - g
            w, h, d = np.array(c.tam) + 2 * g
            x1, y1, z1 = x0 + w, y0 + h, z0 + d
            V = lambda x, y, z: T + R @ np.array([x, y * getattr(p, 'largo', 1.0), z])   # largo = yScale del juego
            defs = {
                'frente': [(x1, y0, z0), (x0, y0, z0), (x0, y1, z0), (x1, y1, z0)],
                'detras': [(x0, y0, z1), (x1, y0, z1), (x1, y1, z1), (x0, y1, z1)],
                'lado_a': [(x1, y0, z1), (x1, y0, z0), (x1, y1, z0), (x1, y1, z1)],
                'lado_b': [(x0, y0, z0), (x0, y0, z1), (x0, y1, z1), (x0, y1, z0)],
                'arriba': [(x1, y0, z1), (x0, y0, z1), (x0, y0, z0), (x1, y0, z0)],
                'abajo': [(x1, y1, z0), (x0, y1, z0), (x0, y1, z1), (x1, y1, z1)],
            }
            for n, rect in c.caras().items():
                if rect[2] == 0 or rect[3] == 0:
                    continue
                out.append(([V(*q) for q in defs[n]], rect))
        for hijo in p.hijos:
            rec(hijo, R, T)

    rec(raiz, np.eye(3), np.zeros(3))
    return out


def render(raiz, tex, yaw, pitch, tam=(480, 360), ocultar=()):
    W, H = tam
    quads = _quads(raiz, ocultar)
    pts = np.array([p for q, _ in quads for p in q])
    centro = (pts.max(0) + pts.min(0)) / 2
    radio = max(np.linalg.norm(pts - centro, axis=1).max(), 1)
    escala = min(W, H) * 0.42 / radio
    texarr = np.array(tex).astype(np.float32)
    TW, TH = tex.size
    img = np.zeros((H, W, 3), np.float32)
    for yy in range(H):
        t = yy / H
        img[yy] = np.array((150, 190, 235)) * (1 - t) + np.array((120, 165, 95)) * t
    zbuf = np.full((H, W), np.inf)
    cy, sy, cp, sp = math.cos(yaw), math.sin(yaw), math.cos(pitch), math.sin(pitch)
    luz = np.array([0.4, -0.85, -0.35])
    luz /= np.linalg.norm(luz)

    def cam(p):
        x, y, z = p - centro
        x, z = x * cy - z * sy, x * sy + z * cy
        y, z = y * cp - z * sp, y * sp + z * cp
        return np.array([W / 2 + x * escala, H / 2 + y * escala, z])

    for verts, (u, v, tw, th) in quads:
        cv = [cam(p) for p in verts]
        n = np.cross(verts[1] - verts[0], verts[3] - verts[0])
        nn = np.linalg.norm(n)
        if nn < 1e-9:
            continue
        brillo = 0.75 + 0.25 * abs(float(n / nn @ luz))
        uvs = [(u, v), (u + tw, v), (u + tw, v + th), (u, v + th)]
        for tri in ((0, 1, 2), (0, 2, 3)):
            a, b, c = (cv[i] for i in tri)
            ta, tb, tc = (np.array(uvs[i], float) for i in tri)
            xmin, xmax = int(max(0, min(a[0], b[0], c[0]))), int(min(W - 1, max(a[0], b[0], c[0]) + 1))
            ymin, ymax = int(max(0, min(a[1], b[1], c[1]))), int(min(H - 1, max(a[1], b[1], c[1]) + 1))
            if xmin > xmax or ymin > ymax:
                continue
            den = (b[1] - c[1]) * (a[0] - c[0]) + (c[0] - b[0]) * (a[1] - c[1])
            if abs(den) < 1e-9:
                continue
            xs, ys = np.meshgrid(np.arange(xmin, xmax + 1) + 0.5, np.arange(ymin, ymax + 1) + 0.5)
            l1 = ((b[1] - c[1]) * (xs - c[0]) + (c[0] - b[0]) * (ys - c[1])) / den
            l2 = ((c[1] - a[1]) * (xs - c[0]) + (a[0] - c[0]) * (ys - c[1])) / den
            l3 = 1 - l1 - l2
            dentro = (l1 >= -1e-6) & (l2 >= -1e-6) & (l3 >= -1e-6)
            if not dentro.any():
                continue
            z = l1 * a[2] + l2 * b[2] + l3 * c[2]
            tu = l1 * ta[0] + l2 * tb[0] + l3 * tc[0]
            tv = l1 * ta[1] + l2 * tb[1] + l3 * tc[1]
            iu = np.clip(tu.astype(int), 0, TW - 1)
            iv = np.clip(tv.astype(int), 0, TH - 1)
            texel = texarr[iv, iu]
            sub = zbuf[ymin:ymax + 1, xmin:xmax + 1]
            ok = dentro & (texel[..., 3] > 127) & (z < sub)
            sub[ok] = z[ok]
            img[ymin:ymax + 1, xmin:xmax + 1][ok] = texel[..., :3][ok] * brillo
    return Image.fromarray(np.clip(img, 0, 255).astype(np.uint8))


def generar(id_animal, clase, raiz, semilla=1, preview=True, ocultar_preview=(), extra=None):
    tam = repartir(raiz)
    tex = textura(raiz, tam, semilla)
    for nombre, fn in (extra or {}).items():
        ruta = os.path.join(RAIZ, 'src/main/resources/assets/animales/textures/entity/%s/%s.png' % (id_animal, nombre))
        os.makedirs(os.path.dirname(ruta), exist_ok=True)
        fn(tex.copy(), raiz).save(ruta)
    ruta_tex = os.path.join(RAIZ, 'src/main/resources/assets/animales/textures/entity/%s/%s.png' % (id_animal, id_animal))
    os.makedirs(os.path.dirname(ruta_tex), exist_ok=True)
    tex.save(ruta_tex)
    ruta_java = os.path.join(RAIZ, 'src/client/java/es/animales/client/model/capas/%s.java' % clase)
    os.makedirs(os.path.dirname(ruta_java), exist_ok=True)
    with open(ruta_java, 'w') as fh:
        from arreglos import arreglar
        fh.write(arreglar(java_layer(clase, raiz, tam), clase))
    if preview:
        out = os.path.join(RAIZ, 'build/preview')
        os.makedirs(out, exist_ok=True)
        a = render(raiz, tex, math.radians(-35), math.radians(-20), ocultar=ocultar_preview)
        b = render(raiz, tex, math.radians(-90), math.radians(-5), ocultar=ocultar_preview)
        c = render(raiz, tex, math.radians(160), math.radians(-20), ocultar=ocultar_preview)
        hoja = Image.new('RGB', (1440, 360))
        for i, im in enumerate((a, b, c)):
            hoja.paste(im, (i * 480, 0))
        hoja.save(os.path.join(out, '%s.png' % id_animal))
        render(raiz, tex, math.radians(-38), math.radians(20), tam=(900, 640), ocultar=ocultar_preview).save(os.path.join(out, '%s_grande.png' % id_animal))
    return tam
