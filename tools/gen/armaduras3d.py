"""Armaduras con piezas 3D propias: cada casco tiene su forma (oso, león, cocodrilo, rinoceronte) y el peto, las botas
y las hombreras llevan relieves. Genera a la vez:
  - la textura exterior de 128x64 (arriba a la izquierda la armadura base de armaduras2; el resto, las piezas extra), y
  - src/client/.../ArmadurasModelos.java con los modelos (malla humanoide de Minecraft + piezas extra).
Las piezas se cuelgan de head, body, right_arm/left_arm y right_leg/left_leg, así siguen al jugador al moverse."""
import os
from PIL import Image
from pintura import hx, oscurecer, aclarar, mezcla
import armaduras2 as a2

RAIZ = os.path.dirname(os.path.dirname(os.path.dirname(os.path.abspath(__file__))))
T = (0, 0, 0, 0)

# pieza: (parte, origen (x,y,z), tamaño (w,h,d), material)
# medidas del modelo de Minecraft: cabeza de -4..4 (con la armadura, -5..5), cara hacia -z; y crece hacia abajo.
PIEZAS = {
    'polar': [   # casco de cráneo de oso: hocico con colmillos sobre la frente y orejas redondas
        ('head', (-4.5, -11.5, -1.0), (3, 3, 2), 'oreja_polar'),
        ('head', (1.5, -11.5, -1.0), (3, 3, 2), 'oreja_polar'),
        ('head', (-3.0, -10.0, -9.0), (6, 3, 4), 'hocico_polar'),
        ('head', (-1.5, -10.5, -9.5), (3, 1, 1), 'nariz'),
        ('head', (-3.0, -7.0, -9.0), (6, 1, 4), 'dientes'),
        ('head', (-5.5, -9.5, -5.5), (11, 2, 11), 'pelo_polar'),        # ribete de piel alrededor
        ('body', (-5.5, -1.0, -3.5), (11, 2, 7), 'pelo_polar'),         # cuello de piel
        ('right_arm', (-4.5, -3.5, -3.0), (6, 2, 6), 'pelo_polar'),     # hombreras de piel
        ('left_arm', (-1.5, -3.5, -3.0), (6, 2, 6), 'pelo_polar'),
        ('right_leg', (-3.5, 6.0, -3.5), (7, 2, 7), 'pelo_polar'),      # caña de las botas
        ('left_leg', (-3.5, 6.0, -3.5), (7, 2, 7), 'pelo_polar'),
    ],
    'sabana': [  # casco de león: gran melena alrededor, orejas y colmillos
        ('head', (-8.0, -13.0, 3.0), (16, 16, 2), 'melena'),
        ('head', (-8.0, -11.0, -5.0), (3, 13, 8), 'melena'),
        ('head', (5.0, -11.0, -5.0), (3, 13, 8), 'melena'),
        ('head', (-6.0, -13.0, -5.5), (12, 3, 9), 'melena'),
        ('head', (-5.0, 0.5, -5.5), (10, 2, 8), 'melena'),
        ('head', (-4.5, -12.5, -2.5), (2, 2, 1), 'oreja_leon'),
        ('head', (2.5, -12.5, -2.5), (2, 2, 1), 'oreja_leon'),
        ('head', (-5.0, -9.5, -5.6), (10, 2, 1), 'cuero_sabana'),       # visera de cuero
        ('body', (-4.0, 0.5, -3.6), (8, 3, 0), 'collar_colmillos'),
        ('right_arm', (-4.5, -3.5, -3.0), (5, 3, 6), 'moteado'),
        ('left_arm', (-0.5, -3.5, -3.0), (5, 3, 6), 'moteado'),
        ('right_leg', (-3.5, 9.0, -3.5), (7, 1, 7), 'cuero_sabana'),
        ('left_leg', (-3.5, 9.0, -3.5), (7, 1, 7), 'cuero_sabana'),
    ],
    'escamas': [  # casco de cocodrilo: mandíbula larga con dientes, ojos y cresta de osteodermos
        ('head', (-3.0, -10.0, -12.0), (6, 2, 7), 'mandibula'),
        ('head', (-3.0, -8.0, -12.0), (6, 1, 7), 'dientes'),
        ('head', (-1.5, -10.8, -12.0), (3, 1, 2), 'escama'),             # nariz
        ('head', (-3.5, -11.0, -4.5), (2, 2, 2), 'ojo_croc'),
        ('head', (1.5, -11.0, -4.5), (2, 2, 2), 'ojo_croc'),
        ('head', (-0.5, -11.0, -2.0), (1, 2, 1), 'hueso'),
        ('head', (-0.5, -11.0, 0.5), (1, 2, 1), 'hueso'),
        ('head', (-0.5, -10.5, 3.0), (1, 2, 1), 'hueso'),
        ('body', (-0.5, 1.0, 3.0), (1, 2, 2), 'hueso'),                  # cresta de la espalda
        ('body', (-0.5, 4.5, 3.0), (1, 2, 2), 'hueso'),
        ('body', (-0.5, 8.0, 3.0), (1, 2, 2), 'hueso'),
        ('right_arm', (-4.5, -3.5, -3.0), (6, 2, 6), 'escama'),
        ('left_arm', (-1.5, -3.5, -3.0), (6, 2, 6), 'escama'),
        ('right_leg', (-2.5, 11.0, -5.0), (5, 1, 2), 'garras'),
        ('left_leg', (-2.5, 11.0, -5.0), (5, 1, 2), 'garras'),
    ],
    'coloso': [  # yelmo de rinoceronte: cuerno grande y otro pequeño, carrilleras y cresta
        ('head', (-1.5, -11.0, -7.0), (3, 3, 2), 'marfil'),
        ('head', (-1.0, -14.0, -7.0), (2, 3, 2), 'marfil'),
        ('head', (-0.5, -16.0, -6.5), (1, 2, 1), 'marfil'),
        ('head', (-1.0, -12.0, -4.0), (2, 2, 2), 'marfil'),
        ('head', (-6.0, -7.0, -5.5), (1, 7, 6), 'placa'),                # carrilleras
        ('head', (5.0, -7.0, -5.5), (1, 7, 6), 'placa'),
        ('head', (-1.0, -10.5, -3.0), (2, 2, 8), 'placa'),               # cresta
        ('body', (-3.5, 1.0, -3.6), (7, 6, 1), 'placa'),                 # placa del pecho
        ('right_arm', (-5.5, -4.5, -3.5), (7, 4, 7), 'hombrera'),
        ('left_arm', (-1.5, -4.5, -3.5), (7, 4, 7), 'hombrera'),
        ('right_arm', (-3.5, -6.5, -0.5), (1, 2, 1), 'marfil'),
        ('left_arm', (2.5, -6.5, -0.5), (1, 2, 1), 'marfil'),
        ('right_leg', (-3.0, 9.0, -4.5), (6, 3, 2), 'marfil'),          # punteras
        ('left_leg', (-3.0, 9.0, -4.5), (6, 3, 2), 'marfil'),
    ],
    'plumas': [  # botas de plumas: penachos en los tobillos
        ('right_leg', (-3.5, 4.0, -3.5), (7, 4, 0), 'penacho'),
        ('left_leg', (-3.5, 4.0, -3.5), (7, 4, 0), 'penacho'),
        ('right_leg', (-3.6, 4.0, -3.0), (0, 4, 6), 'penacho'),
        ('left_leg', (3.6, 4.0, -3.0), (0, 4, 6), 'penacho'),
    ],
}

# cascos de las armaduras que no se ven como capucha: el casco base se dibuja más rígido
PALETAS = {
    'pelo_polar': ('f2f4f1', 'dfe6e9', 'bcc7cd'), 'oreja_polar': ('f2f4f1', 'c9a0a0', 'bcc7cd'),
    'hocico_polar': ('e8ece8', 'd0d8dc', 'aab4ba'), 'nariz': ('201818', '201818', '100c0c'),
    'dientes': ('f4efe0', 'd8cfb8', '8a7a6a'), 'melena': ('7a4a1c', 'b07a32', '3e2410'),
    'oreja_leon': ('c89a55', 'e0c080', '8a5a24'), 'cuero_sabana': ('7a4e28', 'a06a3a', '4a2e16'),
    'collar_colmillos': ('efe6cf', 'c8bb98', '5a3618'), 'moteado': ('dcae5e', '3a2412', 'b88a40'),
    'mandibula': ('5e7a3c', '8aa05a', '3e5226'), 'escama': ('5e7a3c', '8aa05a', '26331a'),
    'ojo_croc': ('5e7a3c', 'd8b040', '141010'), 'hueso': ('efe6cf', 'c8bb98', 'a89a78'),
    'garras': ('2a2420', '4a4038', '141010'), 'marfil': ('efe6cf', 'c8bb98', 'a89a78'),
    'placa': ('8a8578', 'a8a394', '4a463e'), 'hombrera': ('8a8578', 'efe6cf', '4a463e'),
    'penacho': ('f4efe0', 'd8cfb8', '4a3a2a'),
}


def _pinta_cara(px, rect, cara, mat, w, h, d):
    u, v, fw, fh = rect
    base, cl, os_ = (hx(c) for c in PALETAS[mat])
    for y in range(fh):
        for x in range(fw):
            c = base
            if mat in ('pelo_polar', 'melena', 'penacho'):
                r = a2.ruido(x, y, len(mat) + u, 5)
                c = base if r < 3 else cl if r == 3 else os_
                if mat == 'penacho':
                    c = (base if (x + y) % 3 else cl) if y < fh - 1 else os_
                    if fw > 0 and x % 2 == 0 and y == 0:
                        c = T
                if mat == 'melena' and cara in ('frente', 'detras', 'der', 'izq') and y >= fh - 2 and (x + y) % 2:
                    c = os_
            elif mat == 'dientes':
                c = T
                if cara in ('frente', 'der', 'izq', 'abajo'):
                    c = base if (x % 2 == 0) else T
                    if cara == 'abajo':
                        c = base if (x in (0, fw - 1) or y in (0, fh - 1)) and (x + y) % 2 == 0 else T
                if cara == 'arriba':
                    c = T
            elif mat == 'collar_colmillos':
                c = base if (x % 2 == 0 and y >= 1) else (os_ if y == 0 else T)
            elif mat == 'moteado':
                c = cl if a2.ruido(x // 2, y // 2, u + 3, 4) == 0 else base
                if y == fh - 1:
                    c = hx('5a3618')
            elif mat in ('escama', 'mandibula'):
                fila = y // 2
                xx = (x + (fila % 2) * 2) % 3
                c = os_ if xx == 2 else (cl if y % 2 == 0 else base)
                if mat == 'mandibula' and cara == 'arriba' and x in (1, fw - 2) and y == 1:
                    c = hx('201818')        # orificios de la nariz
            elif mat == 'ojo_croc':
                c = base
                if cara in ('frente', 'der', 'izq') and y == 0:
                    c = cl if x != fw // 2 else os_
            elif mat in ('marfil', 'hueso'):
                c = base if (x + y) % 4 else cl
                if y == fh - 1 and cara not in ('arriba', 'abajo'):
                    c = os_
            elif mat == 'garras':
                c = base if x % 2 == 0 else T
            elif mat == 'placa':
                c = os_ if (x % 4 == 3 or y % 4 == 3) else (cl if (x % 4 == 0 or y % 4 == 0) else base)
                if x % 4 == 1 and y % 4 == 1:
                    c = hx('efe6cf')
            elif mat == 'hombrera':
                c = cl if y < 2 or cara == 'arriba' else base
                if cara != 'arriba' and y == fh - 1:
                    c = os_
                if cara == 'arriba' and (x + y) % 3 == 0:
                    c = hx('c8bb98')
            elif mat in ('oreja_polar', 'oreja_leon'):
                c = cl if cara == 'frente' and 0 < x < fw - 1 and y > 0 else base
            elif mat == 'nariz':
                c = base
            elif mat in ('cuero_sabana', 'hocico_polar'):
                c = base if a2.ruido(x, y, u, 5) else cl
                if mat == 'hocico_polar' and cara == 'frente' and y == fh - 1:
                    c = os_
            if c != T:
                c = a2.luz(c, cara)
                if cara not in ('arriba', 'abajo') and y == fh - 1 and fh > 1 and mat not in ('dientes', 'garras'):
                    c = oscurecer(c, 0.15)
            px[u + x, v + y] = c


def _empaquetar(piezas):
    """Coloca la huella de cada pieza en la textura de 128x64, fuera del hueco de 64x32 de la armadura base.
    Las piezas iguales (mismo tamaño y material) comparten dibujo."""
    hechas, uvs = {}, []
    filas = [(64, 0, 128), (0, 32, 128)]   # zonas libres: (x inicial, y, x final)
    x, zona, y, alto_fila = 64, 0, 0, 0
    for _, _, (w, h, d), mat in piezas:
        clave = (w, h, d, mat)
        if clave in hechas:
            uvs.append(hechas[clave])
            continue
        hw, hh = max(1, 2 * (w + d)), max(1, d + h)
        x0, _, x1 = filas[zona]
        if x + hw > x1:
            x, y, alto_fila = x0, y + alto_fila, 0
        if zona == 0 and y + hh > 32:
            zona, x, y, alto_fila = 1, 0, 32, 0
        assert y + hh <= 64, 'no caben las piezas'
        hechas[clave] = (x, y)
        uvs.append((x, y))
        x += hw
        alto_fila = max(alto_fila, hh)
    return uvs


def _f(v):
    return ('%.1fF' % v)


def generar(A):
    """Escribe las texturas exteriores de 64x64 y el Java de los modelos."""
    clases = []
    for nombre, piezas in PIEZAS.items():
        base = Image.open(os.path.join(A, 'textures/entity/equipment/humanoid/%s.png' % nombre)).convert('RGBA')
        img = Image.new('RGBA', (128, 64), T)
        img.paste(base.crop((0, 0, 64, 32)), (0, 0))
        px = img.load()
        uvs = _empaquetar(piezas)
        for (parte, o, (w, h, d), mat), (u, v) in zip(piezas, uvs):
            for cara, rect in a2.caras(u, v, w, h, d).items():
                if rect[2] > 0 and rect[3] > 0:
                    _pinta_cara(px, rect, cara, mat, w, h, d)
        img.save(os.path.join(A, 'textures/entity/equipment/humanoid/%s.png' % nombre))
        # Java: piezas agrupadas por parte
        por_parte = {}
        for (parte, o, t, mat), (u, v) in zip(piezas, uvs):
            por_parte.setdefault(parte, []).append(
                '.texOffs(%d, %d).addBox(%s, %s, %s, %s, %s, %s)' % (u, v, *map(_f, o), *map(_f, t)))
        cuerpo = []
        for parte, cajas in por_parte.items():
            cuerpo.append('\t\troot.getChild("%s").addOrReplaceChild("extra", CubeListBuilder.create()\n\t\t\t\t%s,\n\t\t\tPartPose.ZERO);'
                          % (parte, '\n\t\t\t\t'.join(cajas)))
        clases.append('''	public static LayerDefinition %s() {
		MeshDefinition mesh = HumanoidModel.createMesh(new CubeDeformation(1.0F), 0.0F);
		PartDefinition root = mesh.getRoot();
%s
		return LayerDefinition.create(mesh, 128, 64);
	}
''' % (nombre, '\n'.join(cuerpo)))
    java = '''package es.animales.client.render;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** Modelos de las armaduras con piezas 3D propias (GENERADO por tools/gen/armaduras3d.py: no editar a mano). */
public final class ArmadurasModelos {
	private ArmadurasModelos() {}

	/** Pantalón: la malla interior de Minecraft, sin piezas extra. */
	public static LayerDefinition interior() {
		return LayerDefinition.create(HumanoidModel.createMesh(new CubeDeformation(0.5F), 0.0F), 64, 32);
	}

%s}
''' % '\n'.join(clases)
    ruta = os.path.join(RAIZ, 'src/client/java/es/animales/client/render/ArmadurasModelos.java')
    open(ruta, 'w').write(java)
