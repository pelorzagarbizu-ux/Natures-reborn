"""Guarda los movimientos de movimientos.py en assets/animales/animaciones/<id>.bin, que lee Movimientos.java.
Uso: python3 tools/gen/exportar_animaciones.py [id ...]"""
import importlib
import os
import struct
import sys

import numpy as np

AQUI = os.path.dirname(os.path.abspath(__file__))
sys.path[:0] = [AQUI, os.path.join(AQUI, 'animales')]
import movimientos  # noqa: E402

SALIDA = os.path.join(AQUI, '../../src/main/resources/assets/animales/animaciones')


def texto(s):
    b = s.encode(); return struct.pack('>H', len(b)) + b


def exportar(i):
    M = movimientos.ANIMALES[i](importlib.import_module('animales.' + i).modelo())
    todo = M.todo(); out = struct.pack('>H', len(todo))
    for nombre, a in sorted(todo.items()):
        paso = 4 if a.dura >= 150 else 2 if a.dura > 24 else 1
        n = int(np.ceil(a.dura / float(paso))) + 1
        ms = [a.f(min(a.dura, k * paso)) for k in range(n)]
        canales = []
        for clave in sorted(set().union(*ms)):
            v = np.array([np.asarray(m.get(clave, np.zeros(6)), float) for m in ms])
            v[:, 3:] = np.unwrap(v[:, 3:], axis=0)
            for e in range(6):
                if np.abs(v[:, e]).max() > (.01 if e < 3 else .002):
                    q = np.clip(np.round(v[:, e] * (512 if e < 3 else 4096)), -32767, 32767).astype('>i2')
                    canales.append(texto(clave) + struct.pack('>B', e) + q.tobytes())
        out += texto(nombre) + struct.pack('>hhhBHH', a.dura, -1 if a.bucle is None else a.bucle, a.total or 0, paso, n, len(canales)) + b''.join(canales)
    os.makedirs(SALIDA, exist_ok=True)
    with open(os.path.join(SALIDA, i + '.bin'), 'wb') as fh:
        fh.write(out)
    return len(todo), len(out)


if __name__ == '__main__':
    for i in sys.argv[1:] or list(movimientos.ANIMALES):
        print('animaciones', i, *exportar(i))
