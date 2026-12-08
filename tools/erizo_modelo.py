"""Modelo, textura y vista previa del erizo, desde una sola definición.

Genera:
  - src/client/java/es/animales/client/model/ErizoLayer.java  (geometría para Minecraft)
  - src/main/resources/assets/animales/textures/entity/erizo/erizo.png  (textura 64x64)
  - build/preview/erizo_*.png  (vistas previas, con --preview)

Coordenadas de Minecraft: y crece hacia abajo, el suelo está en y=24, la cabeza mira a -z.
"""
import math
import os
import random
import sys

import numpy as np
from PIL import Image

RAIZ = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
TEX = 64

# ---------------------------------------------------------------- paleta
def hexrgb(h):
    h = h.lstrip('#')
    return tuple(int(h[i:i + 2], 16) for i in (0, 2, 4)) + (255,)

P = {k: hexrgb(v) for k, v in dict(
    pua_oscura='2a1c13', pua='4b3424', pua_media='7a5a3f', pua_clara='a98361',
    punta='eadbbd', punta2='d8c39e',
    vientre='c9a47a', vientre_claro='dcbf95', vientre_oscuro='a9845d',
    cara='d6b58b', cara_clara='e7cfa8', mascara='7c5a3e', mascara_osc='5a3f2b',
    ojo='0f0b09', brillo='f2efe8', nariz='1b1311', nariz_brillo='6b5a55',
    oreja='b98a6f', oreja_int='8e6050', pata='5b4434', pata_osc='3a2b21', una='cdbb9c',
).items()}
TRANSP = (0, 0, 0, 0)


class Caja:
    def __init__(self, nombre, origen, tam, uv, material, inflar=0.0):
        self.nombre, self.origen, self.tam, self.uv = nombre, origen, tam, uv
        self.material, self.inflar = material, inflar

    def caras(self):
        """Rectángulos de textura (u, v, ancho, alto) de cada cara, en el orden de Minecraft."""
        u, v = self.uv
        w, h, d = self.tam
        return {
            'arriba': (u + d, v, w, d), 'abajo': (u + d + w, v, w, d),
            'lado_a': (u, v + d, d, h), 'frente': (u + d, v + d, w, h),
            'lado_b': (u + d + w, v + d, d, h), 'detras': (u + 2 * d + w, v + d, w, h),
        }


class Parte:
    def __init__(self, nombre, pivote=(0, 0, 0), rot=(0, 0, 0), cajas=(), hijos=()):
        self.nombre, self.pivote, self.rot = nombre, pivote, rot
        self.cajas, self.hijos = list(cajas), list(hijos)


# ---------------------------------------------------------------- geometría
def modelo():
    puas = Parte('spines', cajas=[
        Caja('caparazon', (-4.5, -4.5, -4), (9, 5, 10), (0, 14), 'puas'),
        Caja('cresta', (-3.5, -5.5, -3), (7, 1, 8), (0, 29), 'puas'),
        Caja('trasera', (-3.5, -3.5, 6), (7, 4, 1), (38, 14), 'puas'),
    ], hijos=[
        Parte('fringe_left', (4.5, 0.5, 1), (0, 0, 0.32), [Caja('flequillo_i', (0, -6, -5.5), (0, 6, 11), (0, 38), 'flequillo')]),
        Parte('fringe_right', (-4.5, 0.5, 1), (0, 0, -0.32), [Caja('flequillo_d', (0, -6, -5.5), (0, 6, 11), (0, 38), 'flequillo')]),
        Parte('fringe_back', (0, 0.5, 6.5), (-0.38, 0, 0), [Caja('flequillo_t', (-5, -6.5, 0), (10, 7, 0), (0, 55), 'flequillo')]),
    ])
    cabeza = Parte('head', (0, 0.5, -4), cajas=[
        Caja('craneo', (-2.5, -2.5, -4), (5, 4, 4), (32, 0), 'cara'),
        Caja('hocico', (-1.5, -0.5, -6), (3, 2, 2), (50, 0), 'hocico'),
        Caja('nariz', (-0.5, -0.5, -7), (1, 1, 1), (50, 5), 'nariz'),
        Caja('oreja_i', (-2.5, -3.5, -2.5), (1, 1, 1), (54, 5), 'oreja'),
        Caja('oreja_d', (1.5, -3.5, -2.5), (1, 1, 1), (54, 5), 'oreja'),
        Caja('corona', (-3.5, -3.5, -1), (7, 2, 3), (38, 19), 'puas'),
    ])
    cuerpo = Parte('body', (0, 19.5, 0), cajas=[
        Caja('vientre', (-3.5, -2.5, -4.5), (7, 5, 9), (0, 0), 'vientre'),
    ], hijos=[puas, cabeza])
    pata = lambda n, x, z: Parte(n, (x, 22, z), cajas=[Caja('pata', (-1, 0, -1), (2, 2, 2), (50, 8), 'pata')])
    bola = Parte('ball', (0, 24, 0), cajas=[
        Caja('bola', (-4, -8, -4), (8, 8, 8), (30, 29), 'bola'),
        Caja('bola_puas', (-4, -8, -4), (8, 8, 8), (22, 45), 'bola_puas', inflar=0.75),
    ])
    return Parte('root', hijos=[
        cuerpo,
        pata('right_front_leg', -2, -2.5), pata('left_front_leg', 2, -2.5),
        pata('right_hind_leg', -2, 3), pata('left_hind_leg', 2, 3),
        bola,
    ])


# ---------------------------------------------------------------- textura
def ruido(rng, *colores):
    return colores[rng.randrange(len(colores))]


def pintar_puas(img, rect, rng, arriba=False):
    """Púas al estilo Minecraft: trazos de 3 px con la punta clara, escalonados por columnas."""
    u, v, w, h = rect
    trazo = (P['punta'], P['pua_clara'], P['pua_media'], P['pua_oscura'])
    for x in range(u, u + w):
        desfase = ((x - u) * 2 + (1 if (x - u) % 3 == 0 else 0)) % 4
        for y in range(v, v + h):
            c = trazo[(y - v + desfase) % 4]
            if c == P['pua_media'] and rng.random() < 0.25:
                c = P['pua']
            img.putpixel((x, y), c)


def pintar_liso(img, rect, rng, base, claro, oscuro, borde_abajo=None):
    u, v, w, h = rect
    for x in range(u, u + w):
        for y in range(v, v + h):
            r = rng.random()
            c = claro if r < 0.12 else (oscuro if r > 0.94 else base)
            if borde_abajo and y == v + h - 1:
                c = borde_abajo
            img.putpixel((x, y), c)


def pintar_flequillo(img, rect, rng):
    """Plano de púas con la silueta recortada (transparente entre púas)."""
    u, v, w, h = rect
    for x in range(u, u + w):
        alto = rng.randrange(h // 2, h + 1) if x % 2 == 0 else rng.randrange(1, h // 2 + 1)
        for y in range(v, v + h):
            desde_abajo = v + h - 1 - y
            if desde_abajo < alto:
                c = P['punta'] if desde_abajo == alto - 1 else ruido(rng, P['pua'], P['pua_media'], P['pua_oscura'])
                img.putpixel((x, y), c)
            else:
                img.putpixel((x, y), TRANSP)


def pintar_flequillo_plano(img, caja, rng):
    """En un plano de grosor cero solo se ven dos caras; se pintan las dos."""
    u, v = caja.uv
    w, h, d = caja.tam
    if w == 0:   # plano lateral (YZ): caras de d x h en (u, v+d) y (u+d, v+d)
        for rect in ((u, v + d, d, h), (u + d, v + d, d, h)):
            pintar_flequillo(img, rect, rng)
    else:        # plano trasero (XY): caras de w x h en (u, v) y (u+w, v)
        for rect in ((u, v, w, h), (u + w, v, w, h)):
            pintar_flequillo(img, rect, rng)


def pintar_bola_puas(img, rect, rng):
    u, v, w, h = rect
    for x in range(u, u + w):
        for y in range(v, v + h):
            img.putpixel((x, y), TRANSP)
    for x in range(u, u + w):
        for y in range(v, v + h):
            if (x * 7 + y * 3 + rng.randrange(3)) % 5 == 0:
                img.putpixel((x, y), P['punta'] if rng.random() < 0.6 else P['pua_clara'])


def pintar_cara_frente(img, rect, rng):
    u, v, w, h = rect   # 5 x 4
    pintar_liso(img, rect, rng, P['cara'], P['cara_clara'], P['mascara'])
    for x in range(u, u + w):          # frente con la mascarilla oscura alrededor de los ojos
        img.putpixel((x, v), P['cara_clara'])
    for (dx, dy) in ((0, 1), (1, 1), (w - 1, 1), (w - 2, 1), (0, 2), (w - 1, 2)):
        img.putpixel((u + dx, v + dy), P['mascara'])
    img.putpixel((u + 1, v + 1), P['ojo'])
    img.putpixel((u + w - 2, v + 1), P['ojo'])
    img.putpixel((u + w // 2, v + h - 1), P['vientre_claro'])


def pintar_cara_lado(img, rect, rng):
    u, v, w, h = rect   # 4 x 4 (d x h)
    pintar_liso(img, rect, rng, P['cara'], P['cara_clara'], P['vientre_oscuro'])
    for x in range(u, u + w):
        img.putpixel((x, v), P['mascara_osc'] if rng.random() < 0.6 else P['mascara'])
    # ojo de perfil, hacia delante, con brillo
    img.putpixel((u, v + 1), P['ojo'])
    img.putpixel((u + w - 1, v + 1), P['ojo'])


def textura(raiz):
    rng = random.Random(7)
    img = Image.new('RGBA', (TEX, TEX), TRANSP)

    def recorrer(p):
        for c in p.cajas:
            caras = c.caras()
            m = c.material
            if m == 'puas' or m == 'bola':
                for n, r in caras.items():
                    pintar_puas(img, r, rng, arriba=(n == 'arriba'))
            elif m == 'flequillo':
                pintar_flequillo_plano(img, c, rng)
            elif m == 'bola_puas':
                for r in caras.values():
                    pintar_bola_puas(img, r, rng)
            elif m == 'vientre':
                for n, r in caras.items():
                    pintar_liso(img, r, rng, P['vientre'], P['vientre_claro'], P['vientre_oscuro'])
            elif m == 'cara':
                for n, r in caras.items():
                    if n == 'frente':
                        pintar_cara_frente(img, r, rng)
                    elif n in ('lado_a', 'lado_b'):
                        pintar_cara_lado(img, r, rng)
                    else:
                        pintar_liso(img, r, rng, P['cara'], P['cara_clara'], P['mascara'])
            elif m == 'hocico':
                for n, r in caras.items():
                    pintar_liso(img, r, rng, P['cara_clara'], P['cara_clara'], P['cara'])
            elif m == 'nariz':
                for n, r in caras.items():
                    pintar_liso(img, r, rng, P['nariz'], P['nariz'], P['nariz'])
                u, v, w, h = caras['arriba']
                img.putpixel((u, v), P['nariz_brillo'])
            elif m == 'oreja':
                for n, r in caras.items():
                    pintar_liso(img, r, rng, P['oreja'], P['oreja'], P['oreja_int'])
                u, v, w, h = caras['frente']
                img.putpixel((u, v), P['oreja_int'])
            elif m == 'pata':
                for n, r in caras.items():
                    if n == 'abajo':
                        pintar_liso(img, r, rng, P['pata_osc'], P['pata_osc'], P['pata_osc'])
                    else:
                        pintar_liso(img, r, rng, P['pata'], P['pata'], P['pata_osc'], borde_abajo=P['pata_osc'])
                u, v, w, h = caras['frente']
                img.putpixel((u, v + h - 1), P['una'])
                img.putpixel((u + w - 1, v + h - 1), P['una'])
        for h in p.hijos:
            recorrer(h)

    recorrer(raiz)
    return img


# ---------------------------------------------------------------- Java
def f(x):
    s = ('%.4f' % x).rstrip('0').rstrip('.')
    if '.' not in s:
        s += '.0'
    return s + 'F'


def java(raiz):
    lineas = []

    def parte(p, padre):
        cl = 'CubeListBuilder.create()'
        for c in p.cajas:
            x, y, z = c.origen
            w, h, d = c.tam
            deform = ', new CubeDeformation(%s)' % f(c.inflar) if c.inflar else ''
            cl += '\n\t\t\t.texOffs(%d, %d).addBox(%s, %s, %s, %s, %s, %s%s)' % (
                c.uv[0], c.uv[1], f(x), f(y), f(z), f(w), f(h), f(d), deform)
        px, py, pz = p.pivote
        rx, ry, rz = p.rot
        pose = 'PartPose.offsetAndRotation(%s, %s, %s, %s, %s, %s)' % tuple(map(f, (px, py, pz, rx, ry, rz)))
        var = 'p_' + p.nombre
        lineas.append('\t\tPartDefinition %s = %s.addOrReplaceChild("%s", %s,\n\t\t\t%s);' % (var, padre, p.nombre, cl, pose))
        for h in p.hijos:
            parte(h, var)

    for h in raiz.hijos:
        parte(h, 'root')
    cuerpo = '\n'.join(lineas)
    return '''package es.animales.client.model;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** GENERADO por tools/erizo_modelo.py: no editar a mano. */
public final class ErizoLayer {
	private ErizoLayer() {}

	@SuppressWarnings("unused")
	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
%s
		return LayerDefinition.create(mesh, %d, %d);
	}
}
''' % (cuerpo, TEX, TEX)


# ---------------------------------------------------------------- vista previa
def rot_matrix(rx, ry, rz):
    cx, sx = math.cos(rx), math.sin(rx)
    cy, sy = math.cos(ry), math.sin(ry)
    cz, sz = math.cos(rz), math.sin(rz)
    Rx = np.array([[1, 0, 0], [0, cx, -sx], [0, sx, cx]])
    Ry = np.array([[cy, 0, sy], [0, 1, 0], [-sy, 0, cy]])
    Rz = np.array([[cz, -sz, 0], [sz, cz, 0], [0, 0, 1]])
    return Rz @ Ry @ Rx   # Minecraft aplica Z, luego Y, luego X


def quads(raiz, ocultar=(), extra_rot=None):
    """Lista de (4 vértices en el mundo, rect de textura, sentido u/v)."""
    out = []
    extra_rot = extra_rot or {}

    def rec(p, M, t):
        if p.nombre in ocultar:
            return
        rot = np.array(p.rot) + np.array(extra_rot.get(p.nombre, (0, 0, 0)))
        R = M @ rot_matrix(*rot)
        T = t + M @ np.array(p.pivote, dtype=float)
        for c in p.cajas:
            g = c.inflar
            x0, y0, z0 = (np.array(c.origen) - g)
            w, h, d = np.array(c.tam) + 2 * g
            x1, y1, z1 = x0 + w, y0 + h, z0 + d
            caras = c.caras()
            V = lambda x, y, z: T + R @ np.array([x, y, z])
            # cada cara: esquinas en orden (arriba-izq, arriba-der, abajo-der, abajo-izq) de la textura
            defs = {
                'frente': [(x1, y0, z0), (x0, y0, z0), (x0, y1, z0), (x1, y1, z0)],
                'detras': [(x0, y0, z1), (x1, y0, z1), (x1, y1, z1), (x0, y1, z1)],
                'lado_a': [(x1, y0, z1), (x1, y0, z0), (x1, y1, z0), (x1, y1, z1)],
                'lado_b': [(x0, y0, z0), (x0, y0, z1), (x0, y1, z1), (x0, y1, z0)],
                'arriba': [(x1, y0, z1), (x0, y0, z1), (x0, y0, z0), (x1, y0, z0)],
                'abajo': [(x1, y1, z0), (x0, y1, z0), (x0, y1, z1), (x1, y1, z1)],
            }
            if c.tam[0] == 0:      # plano lateral
                u, v = c.uv
                d_, h_ = c.tam[2], c.tam[1]
                caras = {'lado_a': (u, v + d_, d_, h_), 'lado_b': (u + d_, v + d_, d_, h_)}
            elif c.tam[2] == 0:    # plano trasero
                u, v = c.uv
                w_, h_ = c.tam[0], c.tam[1]
                caras = {'frente': (u, v, w_, h_), 'detras': (u + w_, v, w_, h_)}
            for n, rect in caras.items():
                if rect[2] == 0 or rect[3] == 0:
                    continue
                out.append(([V(*q) for q in defs[n]], rect))
        for hijo in p.hijos:
            rec(hijo, R, T)

    rec(raiz, np.eye(3), np.zeros(3))
    return out


def render(raiz, tex, yaw, pitch, tam=(560, 420), escala=26.0, ocultar=(), fondo=(150, 196, 120), extra_rot=None):
    W, H = tam
    texarr = np.array(tex).astype(np.float32)
    img = np.zeros((H, W, 3), np.float32)
    img[:] = fondo
    # cielo degradado arriba
    for yy in range(H // 2):
        img[yy] = np.array((150, 190, 235)) * (1 - yy / H) + np.array(fondo) * (yy / H)
    zbuf = np.full((H, W), np.inf)
    cy, sy, cp, sp = math.cos(yaw), math.sin(yaw), math.cos(pitch), math.sin(pitch)
    luz = np.array([0.4, -0.85, -0.35])
    luz /= np.linalg.norm(luz)

    def cam(p):
        x, y, z = p[0], p[1] - 20.0, p[2]
        x, z = x * cy - z * sy, x * sy + z * cy
        y, z = y * cp - z * sp, y * sp + z * cp
        return np.array([W / 2 + x * escala, H / 2 + 40 + y * escala, z])

    for verts, (u, v, tw, th) in quads(raiz, ocultar, extra_rot):
        cv = [cam(p) for p in verts]
        n = np.cross(verts[1] - verts[0], verts[3] - verts[0])
        nn = np.linalg.norm(n)
        if nn < 1e-9:
            continue
        n /= nn
        brillo = 0.78 + 0.22 * abs(float(n @ luz))
        uvs = [(u + tw, v), (u, v), (u, v + th), (u + tw, v + th)]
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
            iu = np.clip(tu.astype(int), 0, TEX - 1)
            iv = np.clip(tv.astype(int), 0, TEX - 1)
            texel = texarr[iv, iu]
            sub = zbuf[ymin:ymax + 1, xmin:xmax + 1]
            ok = dentro & (texel[..., 3] > 127) & (z < sub)
            sub[ok] = z[ok]
            img[ymin:ymax + 1, xmin:xmax + 1][ok] = texel[..., :3][ok] * brillo
    return Image.fromarray(np.clip(img, 0, 255).astype(np.uint8))


def main():
    raiz = modelo()
    tex = textura(raiz)
    tex_path = os.path.join(RAIZ, 'src/main/resources/assets/animales/textures/entity/erizo/erizo.png')
    os.makedirs(os.path.dirname(tex_path), exist_ok=True)
    tex.save(tex_path)
    java_path = os.path.join(RAIZ, 'src/client/java/es/animales/client/model/ErizoLayer.java')
    os.makedirs(os.path.dirname(java_path), exist_ok=True)
    with open(java_path, 'w') as fh:
        fh.write(java(raiz))
    print('textura ->', tex_path)
    print('modelo  ->', java_path)
    if '--preview' in sys.argv:
        out = os.path.join(RAIZ, 'build/preview')
        os.makedirs(out, exist_ok=True)
        vistas = [
            ('tres_cuartos', render(raiz, tex, math.radians(-35), math.radians(-22), ocultar=('ball',))),
            ('perfil', render(raiz, tex, math.radians(-90), math.radians(-8), ocultar=('ball',))),
            ('frente', render(raiz, tex, math.radians(0), math.radians(-12), ocultar=('ball',))),
            ('bola', render(raiz, tex, math.radians(-35), math.radians(-22),
                            ocultar=('body', 'right_front_leg', 'left_front_leg', 'right_hind_leg', 'left_hind_leg'))),
        ]
        hoja = Image.new('RGB', (1120, 840))
        for i, (n, im) in enumerate(vistas):
            im.save(os.path.join(out, 'erizo_%s.png' % n))
            hoja.paste(im, ((i % 2) * 560, (i // 2) * 420))
        hoja.save(os.path.join(out, 'erizo_hoja.png'))
        tex.resize((256, 256), Image.NEAREST).save(os.path.join(out, 'erizo_textura_x4.png'))
        print('vistas  ->', out)


if __name__ == '__main__':
    main()
