"""Arreglos automáticos de los modelos (se aplican al escribir cada Layer):
 1) animales de tierra que flotan: baja todo el modelo hasta que las patas toquen el suelo (y=24);
 2) piezas sueltas por un hueco pequeño: las engorda lo justo para que se toquen;
 3) caras de cajas en el mismo plano que se solapan (parpadean, "z-fighting"): saca un pelín la más pequeña.
Es idempotente: pasarlo dos veces no cambia nada la segunda."""
import math
import re
import numpy as np

PD = re.compile(r'PartDefinition (\w+) = (\w+)\.addOrReplaceChild\("(\w+)", CubeListBuilder\.create\(\)(.*?),\s*PartPose\.offsetAndRotation\(([^)]*)\)\);', re.S)
BX = re.compile(r'\.texOffs\((\d+), (\d+)\)(\.mirror\(\))?\.addBox\(([^()]*?)(?:, new CubeDeformation\(([-\d.]+)F\))?\)')
# modelos donde no se baja el cuerpo (vuelan, nadan, cuelgan o tienen patas muy inclinadas)
NO_BAJAR = {'Cangrejo', 'Camaleon', 'GrilloCueva', 'Lenguado', 'Rodaballo', 'Rape'}


def _rot(r):
    x, y, z = r
    cx, sx, cy, sy, cz, sz = math.cos(x), math.sin(x), math.cos(y), math.sin(y), math.cos(z), math.sin(z)
    return (np.array([[cz, -sz, 0], [sz, cz, 0], [0, 0, 1]]) @ np.array([[cy, 0, sy], [0, 1, 0], [-sy, 0, cy]]) @ np.array([[1, 0, 0], [0, cx, -sx], [0, sx, cx]]))


def _leer(t):
    partes = {'root': dict(M=np.eye(3), tp=np.zeros(3), nombre='root', cajas=[])}
    orden = []
    for m in PD.finditer(t):
        var, padre, nombre, cuerpo, pose = m.groups()
        v = [float(x.replace('F', '')) for x in pose.split(',')]
        M = partes[padre]['M'] @ _rot(v[3:6])
        tp = partes[padre]['M'] @ np.array(v[:3]) + partes[padre]['tp']
        cajas = []
        for b in BX.finditer(cuerpo):
            a = [float(x.replace('F', '')) for x in b.group(4).split(',')]
            cajas.append(dict(o=np.array(a[:3]), t=np.array(a[3:6]), g=float(b.group(5) or 0), span=(m.start(4) + b.start(), m.start(4) + b.end()),
                              pre=t[m.start(4) + b.start():m.start(4) + b.start(4)]))
        p = dict(M=M, tp=tp, nombre=nombre, cajas=cajas, padre=padre, pose=(m.start(5), m.end(5)), v=v)
        partes[var] = p
        orden.append(p)
    return orden


def _caja(p, c):
    o = c['o'] - c['g']
    s = c['t'] + 2 * c['g']
    cs = np.array([[o[0] + a * s[0], o[1] + b * s[1], o[2] + d * s[2]] for a in (0, 1) for b in (0, 1) for d in (0, 1)])
    w = (p['M'] @ cs.T).T + p['tp']
    return w.min(0), w.max(0)


def _alineada(M):
    return bool(np.all(np.minimum(np.abs(M), np.abs(np.abs(M) - 1)) < 0.02))


def _f(x):
    s = ('%.4f' % x).rstrip('0')
    if s.endswith('.'):
        s += '0'
    return s + 'F'


def _texto_caja(c, o, g):
    a = ', '.join(_f(x) for x in list(o) + list(c['t']))
    return c['pre'] + a + (', new CubeDeformation(%s)' % _f(g) if g else '') + ')'


def _aplicar(t, cambios):
    """cambios: lista de (caja, origen_nuevo, g_nuevo) del mismo texto; de atrás adelante."""
    for c, o, g in sorted(cambios, key=lambda x: -x[0]['span'][0]):
        a, b = c['span']
        t = t[:a] + _texto_caja(c, o, round(g, 4)) + t[b:]
    return t


def arreglar(t, clase):
    nombre = clase[:-5] if clase.endswith('Layer') else clase
    ps = _leer(t)
    if not ps:
        return t
    # 2) huecos pequeños
    B = [(p, c) for p in ps for c in p['cajas']]
    ext = [_caja(p, c) for p, c in B]
    cambios = []
    for i, (lo, hi) in enumerate(ext):
        mejor = None
        tocado = False
        for j, (lo2, hi2) in enumerate(ext):
            if i == j:
                continue
            gv = np.maximum(np.maximum(lo - hi2, lo2 - hi), 0)
            if gv.max() <= 0.1:
                tocado = True
                break
            if mejor is None or gv.max() < mejor[0].max():
                mejor = (gv, 1.0 if True else 0, j)
        if not tocado and mejor is not None and mejor[0].max() <= 1.2:
            gv, _, j = mejor
            p, c = B[i]
            lo2, hi2 = ext[j]
            ax = int(np.argmax(gv))
            sgn = 1.0 if lo2[ax] > hi[ax] else -1.0
            if _alineada(p['M']) and (gv > 0.1).sum() == 1:
                dv = np.zeros(3)
                dv[ax] = sgn * gv[ax]
                local = p['M'].T @ dv
                cambios.append((c, np.round(c['o'] + local, 3), c['g']))
            elif gv.max() <= 0.6:
                cambios.append((c, c['o'], c['g'] + gv.max() + 0.03))
    if cambios:
        t = _aplicar(t, cambios)
        ps = _leer(t)
    # 1) patas que flotan
    if nombre not in NO_BAJAR:
        patas = [_caja(p, c)[1][1] for p in ps for c in p['cajas'] if re.search(r'leg|foot|paw|flipper|shin', p['nombre'])]
        if patas:
            d = 24.0 - max(patas)
            if 0.3 <= d <= 3.0:
                def sub(m):
                    return m.group(0)
                hijos_raiz = [p for p in ps if p['padre'] == 'root']
                for p in sorted(hijos_raiz, key=lambda q: -q['pose'][0]):
                    tok = [x.strip() for x in t[p['pose'][0]:p['pose'][1]].split(',')]
                    tok[1] = _f(p['v'][1] + d)
                    nuevo = ', '.join(tok)
                    t = t[:p['pose'][0]] + nuevo + t[p['pose'][1]:]
                ps = _leer(t)
    # 3) caras coplanares
    for _ in range(6):
        B = [(p, c) for p in ps for c in p['cajas']]
        ext = [_caja(p, c) for p, c in B]
        al = [_alineada(p['M']) for p, c in B]
        suben = {}
        for i in range(len(B)):
            if not al[i]:
                continue
            for j in range(i + 1, len(B)):
                if not al[j]:
                    continue
                lo, hi = ext[i]
                lo2, hi2 = ext[j]
                ya = False
                for ax in range(3):
                    o = [k for k in range(3) if k != ax]
                    ov = [min(hi[k], hi2[k]) - max(lo[k], lo2[k]) for k in o]
                    if min(ov) <= 0.15:
                        continue
                    if abs(lo[ax] - lo2[ax]) < 0.015 or abs(hi[ax] - hi2[ax]) < 0.015:
                        ya = True
                        break
                if ya:
                    ai = np.prod(hi - lo)
                    aj = np.prod(hi2 - lo2)
                    k = i if ai < aj else j
                    suben[id(B[k][1])] = B[k][1]
        if not suben:
            break
        t = _aplicar(t, [(c, c['o'], min(0.2, c['g'] + 0.03)) for c in suben.values()])
        ps = _leer(t)
    return t


if __name__ == '__main__':
    import sys
    for f in sys.argv[1:]:
        s = open(f).read()
        n = arreglar(s, f.split('/')[-1][:-5])
        if n != s:
            open(f, 'w').write(n)
            print('arreglado', f.split('/')[-1])
