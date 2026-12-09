"""Comprueba que cada modelo de animal (Python) tiene todas las partes que su clase Java pide con p("...").
Uso: python3 verificar_java.py [id ...]"""
import importlib, os, re, sys
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from generar import ANIMALES
from modelo import repartir

RAIZ = os.path.abspath(os.path.join(os.path.dirname(__file__), '..', '..'))
MODELOS = os.path.join(RAIZ, 'src/client/java/es/animales/client/model')


def rutas_java(clase):
    """Rutas p("a","b") que pide la clase y sus superclases (hasta AnimalModel). Las de op(...) son opcionales."""
    rutas, vistas = [], set()
    while clase and clase not in vistas and clase != 'AnimalModel' and not clase.endswith('4Model'):
        vistas.add(clase)
        f = os.path.join(MODELOS, clase + '.java')
        if not os.path.exists(f):
            break
        s = open(f).read()
        for m in re.finditer(r'(?<![\w.])p\(((?:"[^"]*"\s*,?\s*)+)\)', s):
            rutas.append(tuple(re.findall(r'"([^"]*)"', m.group(1))))
        m = re.search(r'class\s+\w+\s+extends\s+(\w+)', s)
        clase = m.group(1) if m else None
    return rutas


def existe(raiz, ruta):
    p = raiz
    for n in ruta:
        sig = [h for h in p.hijos if h.nombre == n]
        if not sig:
            return False
        p = sig[0]
    return True


def main():
    ids = sys.argv[1:] or list(ANIMALES)
    mal = 0
    for i in ids:
        capa = ANIMALES[i][0]
        clase = capa[:-5] + 'Model'
        mod = importlib.import_module('animales.' + i)
        raiz = mod.modelo()
        faltan = [r for r in rutas_java(clase) if not existe(raiz, r)]
        if faltan:
            mal += 1
            print('FALTA', i, sorted(set('/'.join(r) for r in faltan)))
    print('revisados', len(ids), 'con problemas', mal)


if __name__ == '__main__':
    main()
