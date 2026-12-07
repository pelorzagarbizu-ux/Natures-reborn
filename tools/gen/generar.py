"""Genera modelo, textura y vista previa de los animales: python3 tools/gen/generar.py [id ...]"""
import importlib
import os
import sys

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from modelo import generar  # noqa: E402

ANIMALES = {
    'jabali': ('JabaliLayer', {'extra': 'cria'}),
    'tigre': ('TigreLayer', {}),
    'nutria': ('NutriaLayer', {}),
    'flamenco': ('FlamencoLayer', {}),
    'koala': ('KoalaLayer', {}),
    'canguro': ('CanguroLayer', {}),
    'jirafa': ('JirafaLayer', {}),
    'ardilla': ('ArdillaLayer', {}),
    'foca': ('FocaLayer', {}),
    'tortuga_gigante': ('TortugaGiganteLayer', {}),
    'bisonte': ('BisonteLayer', {}),
    'hipopotamo': ('HipopotamoLayer', {}),
    'tejon': ('TejonLayer', {}),
    'alce': ('AlceLayer', {}),
    'aguila': ('AguilaLayer', {}),
    'mofeta': ('MofetaLayer', {}),
    'oso_pardo': ('OsoPardoLayer', {}),
    'leopardo_nieves': ('LeopardoNievesLayer', {}),
    'serpiente': ('SerpienteLayer', {}),
    'lobo_artico': ('LoboArticoLayer', {}),
    'calamar_gigante': ('CalamarGiganteLayer', {}),
    'komodo': ('KomodoLayer', {}),
}


def main():
    ids = sys.argv[1:] or list(ANIMALES)
    for i in ids:
        clase, op = ANIMALES[i]
        mod = importlib.import_module('animales.' + i)
        extra = {'%s_cria' % i: getattr(mod, op['extra'])} if 'extra' in op else None
        tam = generar(i, clase, mod.modelo(), semilla=hash(i) % 1000, extra=extra,
                      ocultar_preview=getattr(mod, 'OCULTAR', ()))
        print(i, tam)


if __name__ == '__main__':
    main()
