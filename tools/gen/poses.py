"""Vista previa de las posturas del oso pardo (copia las cuentas de OsoPardoModel): python3 tools/gen/poses.py"""
import math
import os
import sys

from PIL import Image, ImageDraw

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from modelo import RAIZ, render  # noqa: E402
from erizo_variantes import modelo as leer  # noqa: E402

LAYER = 'src/client/java/es/animales/client/model/capas/OsoPardoLayer.java'
TEX = os.path.join(RAIZ, 'src/main/resources/assets/animales/textures/entity/oso_pardo/oso_pardo%s.png')


def postura(accion, t):
    raiz = leer(LAYER)
    P = {n: raiz.buscar(n) for n in ('body', 'head', 'jaw', 'right_front_leg', 'left_front_leg', 'right_hind_leg', 'left_hind_leg')}
    ini = {n: (list(p.pivote), list(p.rot)) for n, p in P.items()}
    for p in P.values():
        p.pivote, p.rot = list(p.pivote), list(p.rot)
    body, head, jaw, rf, lf, rh, lh = P.values()
    X, Y, Z = 0, 1, 2

    def seguir(p, nombre):
        ang = body.rot[X] - ini['body'][1][X]
        dy = ini[nombre][0][1] - ini['body'][0][1]
        dz = ini[nombre][0][2] - ini['body'][0][2]
        p.pivote[Y] = body.pivote[Y] + dy * math.cos(ang) - dz * math.sin(ang)
        p.pivote[Z] = body.pivote[Z] + dy * math.sin(ang) + dz * math.cos(ang)

    def todos():
        seguir(head, 'head'), seguir(rf, 'right_front_leg'), seguir(lf, 'left_front_leg')

    sin = math.sin
    if accion == 'rascarse':
        r = sin(t * 0.55)
        body.rot[X] -= 1.45; body.pivote[Y] += -1.5 + r * 1.3; body.pivote[Z] += 6; body.rot[Z] += math.cos(t * 0.55) * 0.1
        todos()
        head.rot[X] += -0.25 + r * 0.12; head.rot[Z] += sin(t * 0.27) * 0.22; jaw.rot[X] += 0.25
        rf.rot[X] -= 0.5; lf.rot[X] -= 0.5; rf.rot[Z] += 0.35; lf.rot[Z] -= 0.35
    elif accion == 'escarbar':
        g = sin(t * 0.7)
        body.rot[X] += 0.22; body.pivote[Y] += 1.5
        seguir(head, 'head')
        head.pivote[Y] += 2.5; head.rot[X] += 0.75
        rf.rot[X] -= 0.3 + max(0, g) * 0.9; lf.rot[X] -= 0.3 + max(0, -g) * 0.9
        rf.pivote[Y] -= max(0, g) * 1.5; lf.pivote[Y] -= max(0, -g) * 1.5
    elif accion == 'pescar':
        f = (t % 40) / 40
        z = sin((f - 0.6) / 0.4 * math.pi) if f > 0.6 else 0
        body.rot[X] += 0.14; body.pivote[Y] += 1; body.rot[Z] -= 0.12 * z
        seguir(head, 'head')
        head.pivote[Y] += 2; head.rot[X] += 0.65; head.rot[Y] += 0.45 * z; jaw.rot[X] += 0.5 * z
        rf.rot[X] -= 1.5 * z; rf.rot[Z] += 0.8 * z; rf.pivote[Y] -= 2 * z
    elif accion == 'sentarse':
        body.rot[X] -= 0.95; body.pivote[Y] += 4.5; body.pivote[Z] += 2
        todos()
        head.rot[X] += 0.1
        rf.rot[X] -= 0.25; lf.rot[X] -= 0.25
        for p, s in ((rh, 1), (lh, -1)):
            p.pivote[Y] += 7; p.pivote[Z] -= 3; p.rot[X] -= 1.5; p.rot[Y] += 0.25 * s
    return raiz


def main():
    out = os.path.join(RAIZ, 'build/preview')
    os.makedirs(out, exist_ok=True)
    tex = Image.open(TEX % '').convert('RGBA')
    hoja = Image.new('RGB', (1600, 800))
    for i, (nombre, t) in enumerate((('rascarse', 3), ('escarbar', 2), ('pescar', 32), ('sentarse', 0))):
        for j, yaw in enumerate((-90, -35)):
            im = render(postura(nombre, t), tex, math.radians(yaw), math.radians(12 if j else 0), tam=(400, 400))
            ImageDraw.Draw(im).text((10, 10), nombre, fill=(0, 0, 0))
            hoja.paste(im, (i * 400, j * 400))
    hoja.save(os.path.join(out, 'oso_posturas.png'))
    tres = Image.new('RGB', (1500, 400))
    for i, suf in enumerate(('', '_1', '_2')):
        tres.paste(render(leer(LAYER), Image.open(TEX % suf).convert('RGBA'), math.radians(-35), math.radians(18), tam=(500, 400)), (i * 500, 0))
    tres.save(os.path.join(out, 'oso_variantes.png'))


if __name__ == '__main__':
    main()
