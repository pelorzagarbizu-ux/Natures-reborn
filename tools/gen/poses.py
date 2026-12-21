"""Vista previa de las posturas de los osos (copia las cuentas de sus modelos): python3 tools/gen/poses.py"""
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


def polar(accion, t):
    raiz = leer(LAYER.replace('OsoPardo', 'OsoPolar'))
    n = ('body', 'head', 'jaw', 'right_front_leg', 'left_front_leg', 'right_hind_leg', 'left_hind_leg')
    partes = [raiz.buscar(x) for x in n]
    for p in partes:
        p.pivote, p.rot = list(p.pivote), list(p.rot)
    ini = [(list(p.pivote), list(p.rot)) for p in partes]
    body, head, jaw, rf, lf, rh, lh = partes

    def seguir(p):
        i = partes.index(p)
        ang = body.rot[0] - ini[0][1][0]
        dy, dz = ini[i][0][1] - ini[0][0][1], ini[i][0][2] - ini[0][0][2]
        p.pivote[1] = body.pivote[1] + dy * math.cos(ang) - dz * math.sin(ang)
        p.pivote[2] = body.pivote[2] + dy * math.sin(ang) + dz * math.cos(ang)

    def rodar(p, ang):
        dx, dy = p.pivote[0] - body.pivote[0], p.pivote[1] - body.pivote[1]
        p.pivote[0] = body.pivote[0] + dx * math.cos(ang) - dy * math.sin(ang)
        p.pivote[1] = body.pivote[1] + dx * math.sin(ang) + dy * math.cos(ang)
        p.rot[2] += ang

    if accion == 'acechar':
        body.pivote[1] += 8
        seguir(head)
        head.pivote[1] += 3
        head.rot[0] += 0.12
        for p in (rf, lf):
            p.pivote[1] += 7.5
            p.rot[0] -= 1.5
        for p in (rh, lh):
            p.pivote[1] += 7.5
            p.rot[0] += 1.5
    elif accion == 'romper hielo':
        body.rot[0] -= 0.75
        body.pivote[1] -= 1
        body.pivote[2] += 2
        for p in (head, rf, lf):
            seguir(p)
        head.rot[0] += 0.25
        rf.rot[0] -= 0.6
        lf.rot[0] -= 0.6
    elif accion == 'revolcarse':
        ang = math.pi + math.sin(t * 0.25) * 0.45
        for p in (body, head, rf, lf, rh, lh):
            p.pivote[1] += 8
        for p in (head, rf, lf, rh, lh):
            rodar(p, ang)
        body.rot[2] += ang
        for p, a, f, fase in ((rf, -0.5, 0.4, 0), (lf, -0.5, 0.4, 2), (rh, 0.4, 0.35, 1), (lh, 0.4, 0.35, 3)):
            p.rot[0] += a + math.sin(t * f + fase) * (0.6 if a < 0 else 0.5)
    elif accion == 'olfatear':
        body.rot[0] -= 1.0
        body.pivote[1] -= 2
        body.pivote[2] += 3
        for p in (head, rf, lf):
            seguir(p)
        head.rot[0] -= 0.4
        rf.rot[0] -= 0.35
        lf.rot[0] -= 0.35
    return raiz


def elefante(accion, t):
    raiz = leer(LAYER.replace('OsoPardo', 'Elefante'))
    n = ('head', 'trunk', 'trunk2', 'trunk3', 'right_ear', 'left_ear', 'right_hind_leg')
    partes = [raiz.buscar(x) for x in n]
    for p in partes:
        p.pivote, p.rot = list(p.pivote), list(p.rot)
    head, t1, t2, t3, re_, le, rh = partes
    if accion in ('cargar', 'lanzar'):
        a = accion == 'lanzar'
        t1.rot[0] += -2.3 if a else -0.45
        t2.rot[0] += -0.9 if a else -0.2
        t3.rot[0] += -0.7 if a else 0.3
        head.rot[0] += -0.3 if a else 0.3
        head.pivote[1] += 0 if a else 2
        if a:
            re_.rot[1] -= 0.5
            le.rot[1] += 0.5
    elif accion == 'comer':
        t1.rot[0] -= 0.75
        t2.rot[0] += 1.5
        t3.rot[0] += 1.5
    elif accion == 'abanicar':
        re_.rot[1] -= 1.1
        le.rot[1] += 1.1
        t1.rot[2] += 0.3
        t2.rot[2] += 0.3
        t3.rot[0] -= 0.5
        rh.rot[0] -= 0.22
        rh.pivote[1] -= 1
    return raiz


def rinoceronte(accion, t):
    raiz = leer(LAYER.replace('OsoPardo', 'Rinoceronte'))
    n = ('body', 'head', 'right_front_leg', 'left_front_leg', 'right_hind_leg', 'left_hind_leg')
    partes = [raiz.buscar(x) for x in n]
    for p in partes:
        p.pivote, p.rot = list(p.pivote), list(p.rot)
    body, head, rf, lf, rh, lh = partes
    if accion == 'pastar':
        head.pivote[1] += 3
        head.rot[0] += 0.45
    elif accion == 'barro':
        ang = 1.4
        for p in partes:
            p.pivote[1] += 7
        for p in partes[1:]:
            dx, dy = p.pivote[0] - body.pivote[0], p.pivote[1] - body.pivote[1]
            p.pivote[0] = body.pivote[0] + dx * math.cos(ang) - dy * math.sin(ang)
            p.pivote[1] = body.pivote[1] + dx * math.sin(ang) + dy * math.cos(ang)
            p.rot[2] += ang
        body.rot[2] += ang
    elif accion == 'frotar':
        head.pivote[1] += 2.5
        head.rot[0] += 0.4
        head.rot[1] += 0.4
        head.rot[2] += 0.25
    elif accion == 'siesta':
        body.pivote[1] += 7
        head.pivote[1] += 7
        head.rot[0] -= 0.12
        for p, s in ((rf, -1), (lf, -1), (rh, 1), (lh, 1)):
            p.pivote[1] += 6
            p.rot[0] += 1.57 * s
    return raiz


def hipopotamo(accion, t):
    raiz = leer(LAYER.replace('OsoPardo', 'Hipopotamo'))
    n = ('body', 'head', 'jaw', 'tail', 'right_front_leg', 'left_front_leg', 'right_hind_leg', 'left_hind_leg')
    partes = [raiz.buscar(x) for x in n]
    for p in partes:
        p.pivote, p.rot = list(p.pivote), list(p.rot)
    body, head, jaw, tail, rf, lf, rh, lh = partes
    if accion == 'pastar':
        head.pivote[1] += 5
        head.rot[0] += 0.35
        jaw.rot[0] += 0.2
    elif accion == 'cola':
        tail.rot[0] += 0.5
        tail.rot[2] += 1.2
    elif accion == 'siesta':
        body.pivote[1] += 5
        head.pivote[1] += 8
        for p, s in ((rf, -1), (lf, -1), (rh, 1), (lh, 1)):
            p.pivote[1] += 4.5
            p.rot[0] += 1.57 * s
    elif accion == 'chapoteo':
        head.rot[2] += 0.3
        jaw.rot[0] += 0.45
    return raiz


def gorila(accion, t):
    raiz = leer(LAYER.replace('OsoPardo', 'Gorila'))
    n = ('body', 'head', 'right_arm', 'left_arm', 'right_leg', 'left_leg')
    partes = [raiz.buscar(x) for x in n]
    for p in partes:
        p.pivote, p.rot = list(p.pivote), list(p.rot)
    ini = [(list(p.pivote), list(p.rot)) for p in partes]
    body, head, ra, la, rl, ll = partes

    def seguir():
        ang = body.rot[0] - ini[0][1][0]
        for i in (1, 2, 3):
            dy, dz = ini[i][0][1] - ini[0][0][1], ini[i][0][2] - ini[0][0][2]
            partes[i].pivote[1] = body.pivote[1] + dy * math.cos(ang) - dz * math.sin(ang)
            partes[i].pivote[2] = body.pivote[2] + dy * math.sin(ang) + dz * math.cos(ang)

    def erguir():
        body.rot[0] -= 0.8
        seguir()

    def sentar():
        body.rot[0] -= 0.55
        body.pivote[1] += 5
        seguir()
        for p, s in ((rl, 1), (ll, -1)):
            p.pivote[1] += 7
            p.rot[0] -= 1.5
            p.rot[1] += 0.3 * s
            p.pivote[2] -= 5

    if accion == 'aseo':
        sentar()
        la.rot[0] -= 0.85
        la.rot[2] += 0.55
        ra.rot[0] -= 1.1
        ra.rot[2] -= 0.65
        ra.largo = la.largo = 0.7
        head.rot[0] += 0.25
        head.rot[1] += 0.45
    elif accion == 'nido':
        sentar()
        ra.rot[0] -= 1.1
        ra.rot[2] += 0.5
        la.rot[0] -= 0.6
        ra.largo = la.largo = 0.85
        head.rot[0] += 0.3
    elif accion == 'siesta':
        body.rot[0] += 0.31
        body.pivote[1] += 6
        head.pivote[1] += 14
        head.pivote[2] -= 1.5
        for p, s in ((ra, -1), (la, 1)):
            p.pivote[1] += 17
            p.pivote[2] -= 1
            p.rot[0] -= 1.5
            p.rot[1] += 0.4 * s
            p.largo = 0.65
        for p in (rl, ll):
            p.pivote[1] += 7
            p.rot[0] += 1.5
    elif accion in ('otear', 'pecho'):
        erguir()
        ra.largo = la.largo = 0.85
        if accion == 'pecho':
            ra.rot[0] -= 1.0
            la.rot[0] -= 0.4
            ra.rot[2] -= 0.4
            la.rot[2] += 0.4
        else:
            ra.rot[2] += 0.15
            la.rot[2] -= 0.15
    return raiz


def jirafa(accion, t):
    raiz = leer(LAYER.replace('OsoPardo', 'Jirafa'))
    n = ('body', 'neck', 'neck_upper', 'head', 'jaw', 'tongue', 'right_front_leg', 'left_front_leg', 'right_hind_leg', 'left_hind_leg')
    partes = [raiz.buscar(x) for x in n]
    for p in partes:
        p.pivote, p.rot = list(p.pivote), list(p.rot)
    body, neck, up, head, jaw, tongue, rf, lf, rh, lh = partes
    if accion != 'lengua':
        tongue.cajas = []
    if accion == 'beber':
        for p, s in ((rf, 1), (lf, -1)):
            p.rot[2] += 0.38 * s
            p.pivote[1] += 1
        body.rot[0] += 0.2
        neck.rot[0] += 1.9
        up.rot[0] += 0.45
        head.rot[0] -= 1.2
    elif accion == 'dormir':
        body.pivote[1] += 14.5
        for p, s, y, k in ((rf, -1.57, 15, 0.55), (lf, -1.57, 15, 0.55), (rh, 1.5, 14, 0.6), (lh, 1.5, 14, 0.6)):
            p.pivote[1] += y
            p.rot[0] += s
            p.largo = k
        neck.rot[0] -= 0.7
        neck.rot[2] += 0.15
        up.rot[0] -= 1.65
        head.rot[0] -= 1.35
        raiz.buscar('tail').rot = (raiz.buscar('tail').rot[0] + 1.1, 0, 0)
    elif accion == 'cuello':
        neck.rot[2] += 0.55
        up.rot[2] += 0.3
        neck.rot[0] += 0.15
        head.rot[2] += 0.2
    elif accion == 'lengua':
        tongue.pivote[2] -= 3.5
        tongue.rot[0] -= 0.7
        jaw.rot[0] += 0.3
        head.rot[0] -= 0.3
    return raiz


def bisonte(accion, t):
    raiz = leer(LAYER.replace('OsoPardo', 'Bisonte'))
    n = ('body', 'head', 'jaw', 'tail', 'right_front_leg', 'left_front_leg', 'right_hind_leg', 'left_hind_leg')
    partes = [raiz.buscar(x) for x in n]
    for p in partes:
        p.pivote, p.rot = list(p.pivote), list(p.rot)
    body, head, jaw, tail, rf, lf, rh, lh = partes
    if accion == 'revolcarse':
        ang = 2.0
        for p in (body, head, rf, lf, rh, lh):
            p.pivote[1] += 6.5
        for p in (head, rf, lf, rh, lh):
            dx, dy = p.pivote[0] - body.pivote[0], p.pivote[1] - body.pivote[1]
            p.pivote[0] = body.pivote[0] + dx * math.cos(ang) - dy * math.sin(ang)
            p.pivote[1] = body.pivote[1] + dx * math.sin(ang) + dy * math.cos(ang)
            p.rot[2] += ang
        body.rot[2] += ang
        for p, a in ((rf, -0.9), (lf, -0.3), (rh, 0.9), (lh, 0.3)):
            p.rot[0] += a
    elif accion == 'nieve':
        head.pivote[1] += 4.5
        head.pivote[0] += 2.0
        head.rot[0] += 0.75
        head.rot[1] += 0.8
    elif accion == 'bramar':
        head.rot[0] -= 0.3
        head.pivote[1] += 1.5
        jaw.rot[0] += 0.6
        tail.rot[0] -= 0.9
    elif accion == 'topetazo':
        head.pivote[1] += 2.5
        head.rot[0] += 0.6
        rf.rot[0] -= 0.8
        tail.rot[0] -= 1.4
    return raiz


def alce(accion, t):
    raiz = leer(LAYER.replace('OsoPardo', 'Alce'))
    n = ('body', 'head', 'right_front_leg', 'left_front_leg', 'right_hind_leg', 'left_hind_leg')
    partes = [raiz.buscar(x) for x in n]
    for p in partes:
        p.pivote, p.rot = list(p.pivote), list(p.rot)
    body, head, rf, lf, rh, lh = partes
    if accion == 'chapuzon':
        head.pivote[1] += 7
        head.rot[0] += 0.85
        body.rot[0] += 0.1
    elif accion == 'frotar':
        head.pivote[1] += 1.5
        head.rot[0] += 0.35
        head.rot[1] += 0.45
        head.rot[2] += 0.4
    elif accion == 'tumbarse':
        for p in partes:
            p.pivote[1] += 14
        for p, a in ((rf, -1.57), (lf, -1.57), (rh, 1.57), (lh, 1.57)):
            p.rot[0] += a
            p.largo = 0.55
        head.rot[0] -= 0.15
    elif accion == 'sacudirse':
        head.rot[2] += 0.55
        body.rot[2] -= 0.14
    return raiz


def cebra(accion, t):
    raiz = leer(LAYER.replace('OsoPardo', 'Cebra'))
    n = ('body', 'neck', 'head', 'right_front_leg', 'left_front_leg', 'right_hind_leg', 'left_hind_leg')
    partes = [raiz.buscar(x) for x in n]
    for p in partes:
        p.pivote, p.rot = list(p.pivote), list(p.rot)
    body, neck, head, rf, lf, rh, lh = partes
    if accion == 'revolcarse':
        ang = 2.3
        for p in (body, neck, rf, lf, rh, lh):
            p.pivote[1] += 7
        for p in (neck, rf, lf, rh, lh):
            dx, dy = p.pivote[0] - body.pivote[0], p.pivote[1] - body.pivote[1]
            p.pivote[0] = body.pivote[0] + dx * math.cos(ang) - dy * math.sin(ang)
            p.pivote[1] = body.pivote[1] + dx * math.sin(ang) + dy * math.cos(ang)
            p.rot[2] += ang
        body.rot[2] += ang
        neck.rot[0] += 0.5
        for p, a in ((rf, -1.0), (lf, -0.3), (rh, 1.0), (lh, 0.3)):
            p.rot[0] += a
    elif accion == 'acicalar':
        neck.rot[0] += 0.5
        neck.rot[2] += 0.18
    elif accion == 'siesta':
        neck.rot[0] += 0.55
        head.rot[0] += 0.55
        lh.rot[0] -= 0.3
    elif accion == 'encabritarse':
        ang = -0.85
        base = list(body.pivote)
        body.pivote[1] -= 4
        body.rot[0] += ang
        for p in (neck, rf, lf):
            dy, dz = p.pivote[1] - base[1], p.pivote[2] - base[2]
            p.pivote[1] = body.pivote[1] + dy * math.cos(ang) - dz * math.sin(ang)
            p.pivote[2] = body.pivote[2] + dy * math.sin(ang) + dz * math.cos(ang)
        neck.rot[0] -= 0.5
        head.rot[0] += 0.4
        rf.rot[0] -= 1.5
        lf.rot[0] -= 0.7
        rh.rot[0] += 0.15
        lh.rot[0] += 0.15
    return raiz


def bufalo(accion, t):
    raiz = leer(LAYER.replace('OsoPardo', 'Bufalo'))
    n = ('body', 'head', 'right_front_leg', 'left_front_leg', 'right_hind_leg', 'left_hind_leg')
    partes = [raiz.buscar(x) for x in n] + [raiz.buscar('tail'), raiz.buscar('bird')]
    for p in partes:
        p.pivote, p.rot = list(p.pivote), list(p.rot)
    body, head, rf, lf, rh, lh, tail, bird = partes
    if accion != 'picabueyes':
        bird.cajas = []
    if accion in ('barro', 'rumiar'):
        body.pivote[1] += 5.5
        head.pivote[1] += 4.5
        for p, dx in ((rf, -0.6), (lf, 0.6), (rh, -1.2), (lh, 1.2)):
            p.pivote[0] += dx
            p.pivote[1] += 6
            p.rot[0] -= 1.5
    if accion == 'barro':
        ang = 0.8
        for p in (rf, lf, rh, lh):
            dx, dy = p.pivote[0] - body.pivote[0], p.pivote[1] - body.pivote[1]
            p.pivote[0] = body.pivote[0] + dx * math.cos(ang) - dy * math.sin(ang)
            p.pivote[1] = body.pivote[1] + dx * math.sin(ang) + dy * math.cos(ang)
            p.rot[2] += ang
        body.rot[2] += ang
        head.rot[2] += ang * 0.4
        head.rot[0] += 0.1
    elif accion == 'picabueyes':
        head.rot[1] += 0.75
        head.rot[0] -= 0.15
        bird.rot[0] += 0.3
    elif accion == 'amenazar':
        head.rot[0] += 0.45
        head.pivote[1] += 1.5
        head.rot[2] += 0.15
        rf.rot[0] -= 0.8
        tail.rot[0] -= 0.9
    return raiz


def hoja_de(nombre_archivo, funcion, posturas, carpeta):
    base = os.path.join(RAIZ, 'src/main/resources/assets/animales/textures/entity/%s/%s' % (carpeta, carpeta))
    tex = Image.open(base + '.png').convert('RGBA')
    hoja = Image.new('RGB', (1600, 800))
    for i, (nombre, t) in enumerate(posturas):
        for j, yaw in enumerate((-90, -35)):
            im = render(funcion(nombre, t), tex, math.radians(yaw), math.radians(12 if j else 0), tam=(400, 400))
            ImageDraw.Draw(im).text((10, 10), nombre, fill=(0, 0, 0))
            hoja.paste(im, (i * 400, j * 400))
    hoja.save(os.path.join(RAIZ, 'build/preview/%s.png' % nombre_archivo))
    sufijos = [s for s in ('', '_1', '_2', '_3') if os.path.exists(base + s + '.png')]
    tres = Image.new('RGB', (500 * len(sufijos), 400))
    capa = LAYER.replace('OsoPardo', ''.join(x.title() for x in carpeta.split('_')))
    for i, suf in enumerate(sufijos):
        tres.paste(render(leer(capa), Image.open(base + suf + '.png').convert('RGBA'), math.radians(-35), math.radians(18), tam=(500, 400), ocultar=('tongue',)), (i * 500, 0))
    tres.save(os.path.join(RAIZ, 'build/preview/%s_variantes.png' % carpeta))


def de_datos(i):
    import acciones
    d = acciones.animales()[i]
    capa = LAYER.replace('OsoPardo', d['clase'])
    return lambda accion, t: acciones.pose_vista(leer(capa), d, accion, None)


def main():
    os.makedirs(os.path.join(RAIZ, 'build/preview'), exist_ok=True)
    hoja_de('oso_posturas', postura, (('rascarse', 3), ('escarbar', 2), ('pescar', 32), ('sentarse', 0)), 'oso_pardo')
    hoja_de('oso_polar_posturas', polar, (('acechar', 0), ('romper hielo', 15), ('revolcarse', 0), ('olfatear', 0)), 'oso_polar')

    hoja_de('elefante_posturas', elefante, (('cargar', 0), ('lanzar', 0), ('comer', 0), ('abanicar', 0)), 'elefante')
    hoja_de('rinoceronte_posturas', rinoceronte, (('pastar', 0), ('barro', 0), ('frotar', 0), ('siesta', 0)), 'rinoceronte')
    hoja_de('hipopotamo_posturas', hipopotamo, (('pastar', 0), ('cola', 0), ('siesta', 0), ('chapoteo', 0)), 'hipopotamo')
    hoja_de('gorila_posturas', gorila, (('aseo', 0), ('nido', 0), ('siesta', 0), ('otear', 0)), 'gorila')
    hoja_de('jirafa_posturas', jirafa, (('beber', 0), ('dormir', 0), ('cuello', 0), ('lengua', 0)), 'jirafa')
    hoja_de('bisonte_posturas', bisonte, (('revolcarse', 0), ('nieve', 0), ('bramar', 0), ('topetazo', 0)), 'bisonte')
    hoja_de('alce_posturas', alce, (('chapuzon', 0), ('frotar', 0), ('tumbarse', 0), ('sacudirse', 0)), 'alce')
    hoja_de('bufalo_posturas', bufalo, (('barro', 0), ('rumiar', 0), ('picabueyes', 0), ('amenazar', 0)), 'bufalo')
    hoja_de('nu_posturas', de_datos('nu'), (('BRINCAR', 0), ('BEBER', 0), ('ARRODILLARSE', 0), ('REVOLCARSE', 0)), 'nu')
    hoja_de('yak_posturas', de_datos('yak'), (('RUMIAR', 0), ('REVOLCARSE', 0), ('GRUNIR', 0), ('HOZAR', 0)), 'yak')
    hoja_de('okapi_posturas', de_datos('okapi'), (('RAMONEAR', 0), ('ESCUCHAR', 0), ('DORMIR', 0), ('ACICALAR', 0)), 'okapi')
    hoja_de('ciervo_posturas', de_datos('ciervo'), (('BERREAR', 0), ('FROTAR', 0), ('TUMBARSE', 0), ('SACUDIRSE', 0)), 'ciervo')
    hoja_de('reno_posturas', de_datos('reno'), (('TUMBARSE', 0), ('SACUDIRSE', 0), ('RETOZAR', 0), ('RASCARSE', 0)), 'reno')
    hoja_de('gacela_posturas', de_datos('gacela'), (('SALTAR', 0), ('ALERTA', 0), ('TUMBARSE', 0), ('RASCARSE', 0)), 'gacela')
    hoja_de('cabra_montes_posturas', de_datos('cabra_montes'), (('RAMONEAR', 0), ('OTEAR', 0), ('TUMBARSE', 0), ('RASCARSE', 0)), 'cabra_montes')
    hoja_de('jabali_posturas', de_datos('jabali'), (('REVOLCARSE', 0), ('TUMBARSE', 0), ('ROZARSE', 0), ('OLFATEAR', 0)), 'jabali')
    hoja_de('tapir_posturas', de_datos('tapir'), (('REVOLCARSE', 0), ('TUMBARSE', 0), ('RAMONEAR', 0), ('OLFATEAR_AIRE', 0)), 'tapir')
    hoja_de('oso_hormiguero_posturas', de_datos('oso_hormiguero'), (('ESCARBAR', 0), ('DORMIR', 0), ('OTEAR', 0), ('RASCARSE', 0)), 'oso_hormiguero')
    hoja_de('leon_posturas', de_datos('leon'), (('BOSTEZAR', 0), ('LAMERSE', 0), ('ESTIRARSE', 0), ('REVOLCARSE', 0)), 'leon')
    hoja_de('tigre_posturas', de_datos('tigre'), (('BEBER', 0), ('AFILARSE', 0), ('LAMERSE', 0), ('TUMBARSE', 0)), 'tigre')
    hoja_de('leopardo_nieves_posturas', de_datos('leopardo_nieves'), (('SALTAR', 0), ('DORMIR', 0), ('VIGILAR', 0), ('REVOLCARSE', 0)), 'leopardo_nieves')
    hoja_de('jaguar_posturas', de_datos('jaguar'), (('PESCAR', 0), ('OLFATEAR', 0), ('ESTIRARSE', 0), ('TUMBARSE', 0)), 'jaguar')
    hoja_de('guepardo_posturas', de_datos('guepardo'), (('SENTARSE', 0), ('CHIRRIAR', 0), ('TUMBARSE', 0), ('REVOLCARSE', 0)), 'guepardo')
    hoja_de('lince_posturas', de_datos('lince'), (('ABALANZARSE', 0), ('ESCUCHAR', 0), ('TUMBARSE', 0), ('OLFATEAR_NIEVE', 0)), 'lince')
    hoja_de('lobo_artico_posturas', de_datos('lobo_artico'), (('OLFATEAR_NIEVE', 0), ('CAVAR', 0), ('TUMBARSE', 0), ('REVOLCARSE', 0)), 'lobo_artico')
    hoja_de('hiena_posturas', de_datos('hiena'), (('OLFATEAR', 0), ('VIGILAR', 0), ('TUMBARSE', 0), ('REVOLCARSE', 0)), 'hiena')
    hoja_de('aguila_posturas', de_datos('aguila'), (('ASEARSE', 0), ('ESTIRAR_ALAS', 0), ('OTEAR', 0), ('DORMIR', 0)), 'aguila')
    hoja_de('buho_posturas', de_datos('buho'), (('GIRAR_CABEZA', 0), ('ASEARSE', 0), ('ESTIRAR_ALAS', 0), ('SACUDIRSE', 0), ('EGAGROPILA', 0)), 'buho')
    hoja_de('pavo_real_posturas', de_datos('pavo_real'), (('PICOTEAR', 0), ('ACICALARSE', 0), ('ESTIRAR_ALA', 0), ('SACUDIRSE', 0), ('GRITAR', 0)), 'pavo_real')
    hoja_de('tucan_posturas', de_datos('tucan'), (('PICOTEAR', 0), ('ACICALARSE', 0), ('LANZAR_FRUTA', 0), ('ESTIRAR_ALA', 0), ('DORMITAR', 0)), 'tucan')
    hoja_de('flamenco_posturas', de_datos('flamenco'), (('ASEARSE', 0), ('ESTIRAR', 0), ('SACUDIRSE', 0), ('CABECEAR', 0), ('GRAZNAR', 0)), 'flamenco')
    hoja_de('pinguino_posturas', de_datos('pinguino'), (('ASEARSE', 0), ('ESTIRAR', 0), ('TROMPETEAR', 0), ('SACUDIRSE', 0), ('REVERENCIA', 0)), 'pinguino')
    hoja_de('avestruz_posturas', de_datos('avestruz'), (('PICOTEAR', 0), ('ALETEAR', 0), ('CORTEJO', 0), ('ESTIRAR', 0), ('SACUDIRSE', 0)), 'avestruz')
    hoja_de('camaleon_posturas', de_datos('camaleon'), (('ENROLLAR_COLA', 0), ('MECERSE', 0), ('ACECHAR', 0), ('INFLARSE', 0), ('ESCANEAR', 0)), 'camaleon')
    hoja_de('cocodrilo_posturas', de_datos('cocodrilo'), (('ABRIR_BOCA', 0), ('CHASQUEAR', 0), ('OLFATEAR', 0), ('BARRER_COLA', 0), ('ALERTA', 0)), 'cocodrilo')
    hoja_de('komodo_posturas', de_datos('komodo'), (('OLFATEAR', 0), ('ASOLEARSE', 0), ('BOSTEZAR', 0), ('ERGUIRSE', 0), ('ZARANDEAR', 0), ('BARRER_COLA', 0)), 'komodo')
    hoja_de('serpiente_posturas', de_datos('serpiente'), (('ERGUIRSE', 0), ('CASCABELEAR', 0), ('OTEAR', 0), ('BOSTEZAR', 0), ('ONDULAR', 0)), 'serpiente')
    hoja_de('anaconda_posturas', de_datos('anaconda'), (('ERGUIRSE', 0), ('OTEAR', 0), ('BOSTEZAR', 0), ('ONDULAR', 0), ('ENROSCARSE', 0)), 'anaconda')
    hoja_de('tortuga_gigante_posturas', de_datos('tortuga_gigante'), (('ESTIRAR_CUELLO', 0), ('COMER', 0), ('ASOLEARSE', 0), ('BOSTEZAR', 0), ('RASCARSE', 0)), 'tortuga_gigante')
    hoja_de('tiburon_posturas', de_datos('tiburon'), (('ABRIR_BOCA', 0), ('BARRIDO', 0), ('PLANEAR', 0), ('SACUDIR', 0), ('CABECEO', 0)), 'tiburon')
    hoja_de('cobra_posturas', de_datos('cobra'), (('ALZARSE', 0), ('BAILE', 0), ('OTEAR', 0), ('BOSTEZAR', 0), ('ONDULAR', 0)), 'cobra')
    hoja_de('iguana_marina_posturas', de_datos('iguana_marina'), (('CABECEO', 0), ('ESCANEAR', 0), ('BOSTEZAR', 0), ('RASCARSE', 0), ('ESTIRAR_COLA', 0)), 'iguana_marina')
    hoja_de('pulpo_posturas', de_datos('pulpo'), (('ONDEAR', 0), ('ENROLLAR_PUNTAS', 0), ('PROPULSAR', 0), ('PALPAR', 0), ('MIRAR', 0)), 'pulpo')
    hoja_de('calamar_gigante_posturas', de_datos('calamar_gigante'), (('ONDULAR_ALETAS', 0), ('ABRIR_BRAZOS', 0), ('CHORRO', 0), ('BARRER_TENTACULOS', 0)), 'calamar_gigante')
    hoja_de('manta_raya_posturas', de_datos('manta_raya'), (('PLANEAR', 0), ('ALETEO_RAPIDO', 0), ('VOLTERETA', 0), ('ALIMENTARSE', 0), ('ONDULAR_COLA', 0)), 'manta_raya')
    hoja_de('foca_posturas', de_datos('foca'), (('LADRAR', 0), ('RASCARSE', 0), ('REVOLCARSE', 0), ('ESTIRARSE', 0), ('MENEAR_COLA', 0)), 'foca')
    hoja_de('morsa_posturas', de_datos('morsa'), (('BRAMAR', 0), ('RASCARSE', 0), ('SACUDIR_CABEZA', 0), ('LIMPIARSE', 0), ('ABANICAR', 0)), 'morsa')
    hoja_de('ornitorrinco_posturas', de_datos('ornitorrinco'), (('HURGAR', 0), ('LIMPIARSE', 0), ('GOLPEAR_COLA', 0), ('ESTIRARSE', 0), ('SACUDIRSE', 0)), 'ornitorrinco')
    hoja_de('nutria_posturas', de_datos('nutria'), (('ERGUIRSE', 0), ('LIMPIARSE', 0), ('RASCARSE', 0), ('REVOLCARSE', 0), ('SALTITOS', 0)), 'nutria')
    hoja_de('ardilla_posturas', de_datos('ardilla'), (('ERGUIRSE', 0), ('LIMPIARSE', 0), ('SACUDIR_COLA', 0), ('ENROLLAR_COLA', 0), ('RASCARSE', 0)), 'ardilla')
    hoja_de('calamar_gigante_posturas', de_datos('calamar_gigante'), (('ONDULAR_ALETAS', 0), ('ABRIR_BRAZOS', 0), ('CHORRO', 0), ('BARRER_TENTACULOS', 0), ('MIRAR', 0)), 'calamar_gigante')
    hoja_de('manta_raya_posturas', de_datos('manta_raya'), (('PLANEAR', 0), ('ALETEO_RAPIDO', 0), ('VOLTERETA', 0), ('ALIMENTARSE', 0), ('ONDULAR_COLA', 0), ('CURIOSEAR', 0)), 'manta_raya')
    hoja_de('foca_posturas', de_datos('foca'), (('LADRAR', 0), ('RASCARSE', 0), ('OLFATEAR', 0), ('REVOLCARSE', 0), ('MENEAR_COLA', 0), ('ESTIRARSE', 0)), 'foca')
    hoja_de('morsa_posturas', de_datos('morsa'), (('BRAMAR', 0), ('RASCARSE', 0), ('SACUDIR_CABEZA', 0), ('LIMPIARSE', 0), ('BOSTEZAR', 0), ('ABANICAR', 0)), 'morsa')
    hoja_de('ornitorrinco_posturas', de_datos('ornitorrinco'), (('HURGAR', 0), ('LIMPIARSE', 0), ('GOLPEAR_COLA', 0), ('ESTIRARSE', 0), ('OLFATEAR', 0), ('SACUDIRSE', 0)), 'ornitorrinco')
    hoja_de('nutria_posturas', de_datos('nutria'), (('ERGUIRSE', 0), ('LIMPIARSE', 0), ('RASCARSE', 0), ('REVOLCARSE', 0), ('OLFATEAR', 0), ('SALTITOS', 0)), 'nutria')
    hoja_de('ardilla_posturas', de_datos('ardilla'), (('ERGUIRSE', 0), ('LIMPIARSE', 0), ('SACUDIR_COLA', 0), ('OLFATEAR', 0), ('RASCARSE', 0), ('ENROLLAR_COLA', 0)), 'ardilla')
    hoja_de('mapache_posturas', de_datos('mapache'), (('ERGUIRSE', 0), ('MIRAR_MANOS', 0), ('OLFATEAR', 0), ('RASCARSE', 0), ('SACUDIR_COLA', 0), ('ESTIRARSE', 0)), 'mapache')
    hoja_de('panda_rojo_posturas', de_datos('panda_rojo'), (('ERGUIRSE', 0), ('LIMPIARSE', 0), ('OLFATEAR', 0), ('RASCARSE', 0), ('SACUDIR_COLA', 0), ('ESTIRARSE', 0)), 'panda_rojo')
    hoja_de('suricata_posturas', de_datos('suricata'), (('ERGUIRSE', 0), ('CAVAR', 0), ('LIMPIARSE', 0), ('OLFATEAR', 0), ('RASCARSE', 0), ('ASOLEARSE', 0)), 'suricata')
    hoja_de('tejon_posturas', de_datos('tejon'), (('ERGUIRSE', 0), ('OLFATEAR', 0), ('RASCARSE', 0), ('ESTIRARSE', 0), ('SACUDIRSE', 0), ('MIRAR', 0)), 'tejon')
    hoja_de('mofeta_posturas', de_datos('mofeta'), (('ERGUIRSE', 0), ('OLFATEAR', 0), ('CAVAR', 0), ('RASCARSE', 0), ('ABANICAR_COLA', 0), ('ESTIRARSE', 0)), 'mofeta')
    hoja_de('castor_posturas', de_datos('castor'), (('ERGUIRSE', 0), ('LIMPIARSE', 0), ('MASTICAR', 0), ('OLFATEAR', 0), ('RASCARSE', 0), ('SACUDIRSE', 0)), 'castor')
    hoja_de('capibara_posturas', de_datos('capibara'), (('OLFATEAR', 0), ('PASTAR', 0), ('MOVER_OREJAS', 0), ('RASCARSE', 0), ('SACUDIRSE', 0), ('ESTIRARSE', 0)), 'capibara')
    hoja_de('perezoso_posturas', de_datos('perezoso'), (('MIRAR_ARRIBA', 0), ('ESTIRAR_BRAZO', 0), ('RASCARSE', 0), ('BOSTEZAR', 0), ('OLFATEAR', 0), ('SACUDIR_CABEZA', 0)), 'perezoso')
    hoja_de('koala_posturas', de_datos('koala'), (('MASTICAR', 0), ('OLFATEAR', 0), ('RASCARSE', 0), ('MOVER_OREJAS', 0), ('BOSTEZAR', 0), ('ESTIRARSE', 0)), 'koala')
    hoja_de('pinguino_macaroni_posturas', de_datos('pinguino_macaroni'), (('ALISARSE', 0), ('SACUDIR_ALETAS', 0), ('MIRAR_AL_LADO', 0), ('RASCARSE', 0), ('ESTIRAR_ALETAS', 0), ('AGITAR_PENACHOS', 0)), 'pinguino_macaroni')
    hoja_de('escorpion_posturas', de_datos('escorpion'), (('PALPAR', 0), ('LIMPIAR_PINZAS', 0), ('AGITAR_COLA', 0), ('ALZAR_COLA', 0), ('ESCUCHAR', 0), ('ENCORVARSE', 0)), 'escorpion')
    hoja_de('orangutan_posturas', de_datos('orangutan'), (('OLFATEAR_MANO', 0), ('PEINARSE', 0), ('RASCAR_BARRIGA', 0), ('MIRAR_ARRIBA', 0), ('BOSTEZAR', 0), ('ESTIRAR_BRAZOS', 0)), 'orangutan')
    hoja_de('chimpance_posturas', de_datos('chimpance'), (('DESPIOJARSE', 0), ('TAMBORILEAR_PECHO', 0), ('MOVER_OREJAS', 0), ('MASTICAR', 0), ('BOSTEZAR', 0), ('BALANCEARSE', 0)), 'chimpance')
    hoja_de('lemur_posturas', de_datos('lemur'), (('LIMPIARSE_CARA', 0), ('SACUDIR_COLA', 0), ('OLFATEAR', 0), ('MOVER_OREJAS', 0), ('ESTIRARSE', 0), ('ALERTA', 0)), 'lemur')
    hoja_de('lobo_iberico_posturas', de_datos('lobo_iberico'), (('OLFATEAR', 0), ('VIGILAR', 0), ('RASCARSE', 0), ('TUMBARSE', 0), ('ESTIRARSE', 0), ('REVOLCARSE', 0)), 'lobo_iberico')
    hoja_de('puma_posturas', de_datos('puma'), (('ESCUCHAR', 0), ('OLFATEAR', 0), ('AFILAR_GARRAS', 0), ('ESTIRARSE', 0), ('BOSTEZAR', 0), ('TUMBARSE', 0)), 'puma')
    hoja_de('caracal_posturas', de_datos('caracal'), (('ESCUCHAR', 0), ('OLFATEAR', 0), ('LAMERSE_PATA', 0), ('ESTIRARSE', 0), ('BOSTEZAR', 0), ('TUMBARSE', 0)), 'caracal')
    hoja_de('fenec_posturas', de_datos('fenec'), (('ESCUCHAR', 0), ('OLFATEAR', 0), ('RASCARSE', 0), ('SACUDIRSE', 0), ('ESTIRARSE', 0), ('TUMBARSE', 0)), 'fenec')
    hoja_de('pangolin_posturas', de_datos('pangolin'), (('OLFATEAR', 0), ('CAVAR', 0), ('ERGUIRSE', 0), ('SACUDIRSE', 0), ('RASCARSE', 0), ('ALERTA', 0)), 'pangolin')
    hoja_de('puercoespin_posturas', de_datos('puercoespin'), (('OLFATEAR', 0), ('ROER', 0), ('SACUDIR_PUAS', 0), ('RASCARSE', 0), ('ALERTA', 0), ('TUMBARSE', 0)), 'puercoespin')
    hoja_de('demonio_tasmania_posturas', de_datos('demonio_tasmania'), (('OLFATEAR', 0), ('GRUNIR', 0), ('ESCUCHAR', 0), ('RASCARSE', 0), ('ESTIRARSE', 0), ('TUMBARSE', 0)), 'demonio_tasmania')
    hoja_de('wombat_posturas', de_datos('wombat'), (('OLFATEAR', 0), ('RASCAR_SUELO', 0), ('ROER', 0), ('RASCARSE', 0), ('ESCUCHAR', 0), ('TUMBARSE', 0)), 'wombat')
    hoja_de('equidna_posturas', de_datos('equidna'), (('OLFATEAR', 0), ('BUSCAR_HORMIGAS', 0), ('RASCARSE', 0), ('ALERTA', 0), ('TUMBARSE', 0)), 'equidna')
    hoja_de('tejon_miel_posturas', de_datos('tejon_miel'), (('OLFATEAR', 0), ('CAVAR', 0), ('GRUNIR', 0), ('RASCARSE', 0), ('ALERTA', 0), ('TUMBARSE', 0)), 'tejon_miel')
    hoja_de('marmota_posturas', de_datos('marmota'), (('OLFATEAR', 0), ('ROER', 0), ('LIMPIARSE_CARA', 0), ('RASCARSE', 0), ('SACUDIR_COLA', 0), ('TUMBARSE', 0)), 'marmota')
    hoja_de('liebre_artica_posturas', de_datos('liebre_artica'), (('OLFATEAR', 0), ('ESCUCHAR', 0), ('LIMPIARSE_CARA', 0), ('ROER', 0), ('RASCARSE', 0), ('ESTIRARSE', 0)), 'liebre_artica')
    hoja_de('kiwi_posturas', de_datos('kiwi'), (('SONDEAR', 0), ('OLFATEAR', 0), ('ACICALARSE', 0), ('RASCARSE', 0), ('ALERTA', 0), ('SACUDIR_PLUMAS', 0)), 'kiwi')
    hoja_de('casuario_posturas', de_datos('casuario'), (('BUSCAR_FRUTA', 0), ('ALERTA', 0), ('SACUDIR_PLUMAS', 0), ('RASCARSE', 0), ('ALISARSE', 0), ('MIRAR_AL_LADO', 0)), 'casuario')
    hoja_de('pelicano_posturas', de_datos('pelicano'), (('ALISARSE', 0), ('ESTIRAR_ALAS', 0), ('SACUDIR_PLUMAS', 0), ('DESCANSAR_PICO', 0), ('MIRAR_AL_LADO', 0), ('RASCARSE', 0)), 'pelicano')
    hoja_de('ciguena_posturas', de_datos('ciguena'), (('ALISARSE', 0), ('ESTIRAR_ALAS', 0), ('SACUDIR_PLUMAS', 0), ('UNA_PATA', 0), ('MIRAR_AL_LADO', 0), ('RASCARSE', 0)), 'ciguena')
    hoja_de('condor_posturas', de_datos('condor'), (('ESTIRAR_ALAS', 0), ('ALISARSE', 0), ('SACUDIR_PLUMAS', 0), ('MIRAR_AL_LADO', 0), ('OLISQUEAR_SUELO', 0), ('RASCARSE', 0)), 'condor')
    hoja_de('frailecillo_posturas', de_datos('frailecillo'), (('ALETEAR_DE_PIE', 0), ('SACUDIR_CABEZA', 0), ('ALISARSE', 0), ('MIRAR_AL_LADO', 0), ('RASCARSE', 0), ('ERGUIRSE', 0)), 'frailecillo')
    hoja_de('colibri_posturas', de_datos('colibri'), (('MIRAR_RAPIDO', 0), ('ALISARSE', 0), ('SACUDIR_PLUMAS', 0), ('ESTIRAR_ALA', 0), ('LIMPIAR_PICO', 0), ('RASCARSE', 0)), 'colibri')
    hoja_de('martin_pescador_posturas', de_datos('martin_pescador'), (('CABECEAR', 0), ('MIRAR_AL_AGUA', 0), ('ALISARSE', 0), ('SACUDIR_PLUMAS', 0), ('ESTIRAR_ALA', 0), ('RASCARSE', 0)), 'martin_pescador')
    hoja_de('cisne_posturas', de_datos('cisne'), (('ZAMBULLIR_CABEZA', 0), ('ALISARSE', 0), ('SACUDIR_PLUMAS', 0), ('ALETEAR_DE_PIE', 0), ('ARQUEAR_CUELLO', 0), ('MIRAR_AL_LADO', 0)), 'cisne')
    hoja_de('orca_posturas', de_datos('orca'), (('PLANEAR', 0), ('BARRIDO', 0), ('ECOLOCALIZAR', 0), ('GOLPEAR_AGUA', 0), ('BALANCEO', 0), ('ESTIRARSE', 0)), 'orca')
    hoja_de('ballena_posturas', de_datos('ballena'), (('PLANEAR', 0), ('ALETA_AL_AGUA', 0), ('GIRAR_LENTO', 0), ('ESTIRARSE', 0), ('CABECEO', 0), ('ABRIR_BOCA', 0)), 'ballena')
    hoja_de('narval_posturas', de_datos('narval'), (('PLANEAR', 0), ('ESGRIMA', 0), ('ECOLOCALIZAR', 0), ('ESTIRARSE', 0), ('BALANCEO', 0), ('CABECEO', 0)), 'narval')
    hoja_de('medusa_posturas', de_datos('medusa'), (('PULSAR_FUERTE', 0), ('ONDULAR_TENTACULOS', 0), ('ABRIR_BRAZOS', 0), ('GIRAR', 0), ('ENCOGERSE', 0), ('INCLINARSE', 0)), 'medusa')
    hoja_de('cangrejo_posturas', de_datos('cangrejo'), (('ALZAR_PINZAS', 0), ('MIRAR_OJOS', 0), ('LIMPIAR_PINZA', 0), ('PATALEAR', 0), ('ENCOGERSE', 0), ('SALUDAR', 0)), 'cangrejo')
    hoja_de('topo_nariz_estrellada_posturas', de_datos('topo_nariz_estrellada'), (('CAVAR', 0), ('OLER', 0), ('TOCAR_SUELO', 0), ('LIMPIAR_MANOS', 0), ('ESTIRARSE', 0), ('ESCUCHAR', 0)), 'topo_nariz_estrellada')
    hoja_de('rata_topo_desnuda_posturas', de_datos('rata_topo_desnuda'), (('ROER', 0), ('CAVAR', 0), ('LIMPIAR_CARA', 0), ('ESTIRARSE', 0), ('HUSMEAR', 0), ('AMONTONARSE', 0)), 'rata_topo_desnuda')
    hoja_de('geco_leopardo_posturas', de_datos('geco_leopardo'), (('AGITAR_COLA', 0), ('CABECEAR', 0), ('OTEAR', 0), ('LIMPIARSE_OJO', 0), ('ESTIRARSE', 0), ('DESCANSAR', 0)), 'geco_leopardo')
    hoja_de('geco_tokay_posturas', de_datos('geco_tokay'), (('TOKEAR', 0), ('CABECEAR', 0), ('OTEAR', 0), ('LIMPIARSE_OJO', 0), ('ESTIRARSE', 0), ('AGAZAPARSE', 0)), 'geco_tokay')
    hoja_de('geco_cueva_posturas', de_datos('geco_cueva'), (('AGITAR_COLA', 0), ('CABECEAR', 0), ('OTEAR', 0), ('LIMPIARSE_OJO', 0), ('ESTIRARSE', 0), ('DESCANSAR', 0)), 'geco_cueva')
    hoja_de('chuckwalla_posturas', de_datos('chuckwalla'), (('AGITAR_COLA', 0), ('CABECEAR', 0), ('OTEAR', 0), ('HINCHARSE', 0), ('ESTIRARSE', 0), ('ASOLEARSE', 0)), 'chuckwalla')
    hoja_de('monstruo_gila_posturas', de_datos('monstruo_gila'), (('AGITAR_COLA', 0), ('CABECEAR', 0), ('OTEAR', 0), ('OLFATEAR', 0), ('ESTIRARSE', 0), ('DESCANSAR', 0)), 'monstruo_gila')
    hoja_de('varano_roca_posturas', de_datos('varano_roca'), (('AGITAR_COLA', 0), ('CABECEAR', 0), ('OTEAR', 0), ('OLFATEAR', 0), ('ESTIRARSE', 0), ('DESCANSAR', 0)), 'varano_roca')
    hoja_de('oso_negro_posturas', de_datos('oso_negro'), (('OLFATEAR', 0), ('RASCARSE', 0), ('SACUDIRSE', 0), ('ESTIRARSE', 0), ('OTEAR', 0), ('DESCANSAR', 0)), 'oso_negro')
    hoja_de('leopardo_posturas', de_datos('leopardo'), (('OLFATEAR', 0), ('RASCARSE', 0), ('SACUDIRSE', 0), ('ESTIRARSE', 0), ('OTEAR', 0), ('DESCANSAR', 0)), 'leopardo')
    hoja_de('cerdo_hormiguero_posturas', de_datos('cerdo_hormiguero'), (('OLFATEAR', 0), ('CAVAR', 0), ('SACUDIRSE', 0), ('ESTIRARSE', 0), ('OTEAR', 0), ('DESCANSAR', 0)), 'cerdo_hormiguero')
    hoja_de('rata_monte_posturas', de_datos('rata_monte'), (('OLFATEAR', 0), ('RASCARSE', 0), ('SACUDIRSE', 0), ('ESTIRARSE', 0), ('OTEAR', 0), ('DESCANSAR', 0)), 'rata_monte')
    hoja_de('musarana_cueva_posturas', de_datos('musarana_cueva'), (('OLFATEAR', 0), ('RASCARSE', 0), ('SACUDIRSE', 0), ('ESTIRARSE', 0), ('OTEAR', 0), ('DESCANSAR', 0)), 'musarana_cueva')
    hoja_de('culebra_cuevas_posturas', de_datos('culebra_cuevas'), (('AGITAR_COLA', 0), ('CABECEAR', 0), ('OTEAR', 0), ('LIMPIARSE_OJO', 0), ('ESTIRARSE', 0), ('DESCANSAR', 0)), 'culebra_cuevas')
    hoja_de('olm_posturas', de_datos('olm'), (('AGITAR_COLA', 0), ('CABECEAR', 0), ('OTEAR', 0), ('LIMPIARSE_OJO', 0), ('ESTIRARSE', 0), ('DESCANSAR', 0)), 'olm')
    hoja_de('salamandra_cueva_posturas', de_datos('salamandra_cueva'), (('AGITAR_COLA', 0), ('CABECEAR', 0), ('OTEAR', 0), ('LIMPIARSE_OJO', 0), ('ESTIRARSE', 0), ('DESCANSAR', 0)), 'salamandra_cueva')
    hoja_de('salamandra_china_posturas', de_datos('salamandra_china'), (('AGITAR_COLA', 0), ('CABECEAR', 0), ('OTEAR', 0), ('LIMPIARSE_OJO', 0), ('ESTIRARSE', 0), ('DESCANSAR', 0)), 'salamandra_china')
    hoja_de('cecilia_posturas', de_datos('cecilia'), (('AGITAR_COLA', 0), ('CABECEAR', 0), ('OTEAR', 0), ('LIMPIARSE_OJO', 0), ('ESTIRARSE', 0), ('DESCANSAR', 0)), 'cecilia')
    hoja_de('murcielago_herradura_posturas', de_datos('murcielago_herradura'), (('ORIENTAR_OREJAS', 0), ('HUSMEAR', 0), ('ENVOLVERSE', 0), ('ESTIRAR_ALA', 0), ('ASEARSE', 0), ('CHILLAR', 0)), 'murcielago_herradura')
    hoja_de('murcielago_vampiro_posturas', de_datos('murcielago_vampiro'), (('ORIENTAR_OREJAS', 0), ('HUSMEAR', 0), ('ENVOLVERSE', 0), ('ESTIRAR_ALA', 0), ('ASEARSE', 0), ('CHILLAR', 0)), 'murcielago_vampiro')
    hoja_de('murcielago_pescador_posturas', de_datos('murcielago_pescador'), (('ORIENTAR_OREJAS', 0), ('HUSMEAR', 0), ('ENVOLVERSE', 0), ('ESTIRAR_ALA', 0), ('ASEARSE', 0), ('CHILLAR', 0)), 'murcielago_pescador')
    hoja_de('murcielago_orejudo_posturas', de_datos('murcielago_orejudo'), (('ORIENTAR_OREJAS', 0), ('HUSMEAR', 0), ('ENVOLVERSE', 0), ('ESTIRAR_ALA', 0), ('ASEARSE', 0), ('CHILLAR', 0)), 'murcielago_orejudo')
    hoja_de('guacharo_posturas', de_datos('guacharo'), (('CHILLAR', 0), ('ECOLOCALIZAR', 0), ('ESTIRAR_ALAS', 0), ('ASEARSE', 0), ('SACUDIRSE', 0), ('ENCOGERSE', 0)), 'guacharo')
    hoja_de('salangana_posturas', de_datos('salangana'), (('CHASQUEAR', 0), ('TRINAR', 0), ('ESTIRAR_ALAS', 0), ('ASEARSE', 0), ('SACUDIRSE', 0), ('ENCOGERSE', 0)), 'salangana')
    hoja_de('rana_cueva_posturas', de_datos('rana_cueva'), (('CROAR', 0), ('OTEAR', 0), ('LIMPIARSE_OJO', 0), ('ESTIRAR_PATAS', 0), ('HINCHARSE', 0), ('DESCANSAR', 0)), 'rana_cueva')
    hoja_de('sapo_partero_posturas', de_datos('sapo_partero'), (('PITAR', 0), ('HINCHARSE', 0), ('OTEAR', 0), ('REVISAR_HUEVOS', 0), ('ESTIRAR_PATAS', 0), ('DESCANSAR', 0)), 'sapo_partero')
    hoja_de('arana_ciega_posturas', de_datos('arana_ciega'), (('PALPAR', 0), ('LIMPIAR_PATAS', 0), ('BALANCEARSE', 0), ('ASEARSE', 0), ('ENCOGERSE', 0), ('DESCANSAR', 0)), 'arana_ciega')
    hoja_de('grillo_cueva_posturas', de_datos('grillo_cueva'), (('MOVER_ANTENAS', 0), ('LIMPIAR_ANTENA', 0), ('SALTITO', 0), ('ESTIRARSE', 0), ('ASEARSE', 0), ('DESCANSAR', 0)), 'grillo_cueva')
    hoja_de('ciempies_gigante_posturas', de_datos('ciempies_gigante'), (('MOVER_ANTENAS', 0), ('ONDULAR', 0), ('ENROSCARSE', 0), ('LIMPIAR_PATAS', 0), ('OTEAR', 0), ('DESCANSAR', 0)), 'ciempies_gigante')
    hoja_de('huron_posturas', de_datos('huron'), (('OLFATEAR', 0), ('BAILE_DE_GUERRA', 0), ('RASCARSE', 0), ('SACUDIRSE', 0), ('ESTIRARSE', 0), ('ERGUIRSE', 0), ('ENROSCARSE', 0)), 'huron')
    hoja_de('coati_posturas', de_datos('coati'), (('HURGAR', 0), ('RASCARSE', 0), ('SACUDIRSE', 0), ('ESTIRARSE', 0), ('OTEAR', 0), ('ERGUIRSE', 0), ('ASEARSE', 0)), 'coati')
    hoja_de('serval_posturas', de_datos('serval'), (('SALTO_CAZA', 0), ('OTEAR', 0), ('RASCARSE', 0), ('SACUDIRSE', 0), ('ESTIRARSE', 0), ('LAMERSE', 0), ('DESCANSAR', 0)), 'serval')
    hoja_de('lobo_crin_posturas', de_datos('lobo_crin'), (('OTEAR', 0), ('OLFATEAR', 0), ('RASCARSE', 0), ('SACUDIRSE', 0), ('ESTIRARSE', 0), ('AULLAR', 0), ('DESCANSAR', 0)), 'lobo_crin')
    hoja_de('perro_salvaje_posturas', de_datos('perro_salvaje'), (('OLFATEAR', 0), ('OTEAR', 0), ('RASCARSE', 0), ('SACUDIRSE', 0), ('ESTIRARSE', 0), ('AULLAR', 0), ('DESCANSAR', 0)), 'perro_salvaje')
    hoja_de('numbat_posturas', de_datos('numbat'), (('BUSCAR_TERMITAS', 0), ('OLFATEAR', 0), ('RASCARSE', 0), ('SACUDIRSE', 0), ('ESTIRARSE', 0), ('OTEAR', 0), ('SENTARSE', 0)), 'numbat')
    hoja_de('mandril_posturas', de_datos('mandril'), (('DESPIOJARSE', 0), ('MOVER_OREJAS', 0), ('MASTICAR', 0), ('ENSENAR_COLMILLOS', 0), ('RASCARSE', 0), ('ESTIRARSE', 0)), 'mandril')
    hoja_de('gibon_posturas', de_datos('gibon'), (('CANTAR', 0), ('DESPIOJARSE', 0), ('MOVER_OREJAS', 0), ('MASTICAR', 0), ('RASCARSE', 0), ('ESTIRARSE', 0), ('COLGARSE', 0)), 'gibon')
    hoja_de('manati_posturas', de_datos('manati'), (('PASTAR', 0), ('RESPIRAR', 0), ('ESTIRARSE', 0), ('RODAR', 0), ('DESCANSAR', 0), ('RASCARSE_ALETA', 0)), 'manati')
    hoja_de('leon_marino_posturas', de_datos('leon_marino'), (('LADRAR', 0), ('ERGUIRSE', 0), ('RASCARSE', 0), ('SACUDIRSE', 0), ('ESTIRARSE', 0), ('DESCANSAR', 0)), 'leon_marino')
    hoja_de('cebra_posturas', cebra, (('revolcarse', 0), ('acicalar', 0), ('siesta', 0), ('encabritarse', 0)), 'cebra')


if __name__ == '__main__':
    main()
