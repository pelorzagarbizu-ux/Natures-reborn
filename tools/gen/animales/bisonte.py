"""Bisonte: joroba enorme, cabeza gigante y baja con barba, pelaje largo y oscuro en la parte delantera, cuernos cortos,
cuartos traseros más claros y estrechos."""
from molde4 import *
C_ = {'flanco': '4a3020', 'lomo': '3a2418', 'claro': '5a3c28', 'vientre': '3e281a', 'cara': '3a2418', 'hocico': '2a1c14', 'nariz': '120c0a',
      'ojo': 'a07838', 'pata': '5a4a3a', 'pezuna': '1a1410'}
SEMILLA = [0]
# cambios de color de cada especie, y pelo largo (joroba, capa del pecho y barba)
TIPOS = [
    ({}, ('3a2416', '2a1a10'), '2e1c12'),                                                                   # de las llanuras
    ({'flanco': '2e1e14', 'lomo': '21150e', 'claro': '3a281a', 'vientre': '251810', 'cara': '1e130c',
      'pata': '32261c'}, ('1e120a', '120b06'), '1a0f08'),                                                    # de bosque: más oscuro
    ({'flanco': '7a4e2e', 'lomo': '63402a', 'claro': '8c5c38', 'vientre': '6a442a', 'cara': '4e3220',
      'pata': '4a3424'}, ('5a3820', '452a18'), '4a2e1a'),                                                    # europeo: castaño rojizo
    ({'flanco': 'e8dfcb', 'lomo': 'dcd0b8', 'claro': 'f2ecdc', 'vientre': 'd8ccb4', 'cara': 'd4c6aa', 'hocico': '9a8468',
      'pata': 'c8bba0', 'ojo': '4a3018'}, ('e0d6c0', 'c8bb9e'), 'cfc2a6'),                                   # blanco (muy raro)
]


def solo(especies, pintar):
    """Caja que solo existe en algunas especies (todas comparten la forma)."""
    def f(p, c, r):
        if SEMILLA[0] // 13 in especies:
            pintar(p, c, r)
    f.invisible = lambda: SEMILLA[0] // 13 not in especies
    return f


def modelo():
    cambios, (pelo, pelo_os), barba = TIPOS[SEMILLA[0] // 13]
    col = dict(C_, **cambios)
    raiz = cuadrupedo(col, cuerpo=(11, 12, 17), pata=(4, 10), cabeza=(8, 8, 6), hocico=(5, 4, 3), oreja=(2, 2, 1), orejas_rot=40,
                      cola=('plumero', 2, 7), inclinacion=-4, ojos='frente',
                      extras_cuerpo=[C((-5, -7.4, -9), (10, 5, 9), flecos(pelo, pelo_os), clave='joroba', inflar=0.2),
                                     C((-4, -9.6, -9), (8, 3, 6), solo((1,), flecos(pelo, pelo_os)), clave='joroba_alta'),
                                     C((-5.6, 0, -9.4), (11, 5, 5), solo((0, 1, 3), flecos(pelo, pelo_os)), clave='pechera', inflar=0.1)])
    cab = raiz.buscar('head')
    asta = cuerno('1e1812', '0c0a08')
    for s, n in ((-1, 'right_horn'), (1, 'left_horn')):
        cab.hijos.append(P(n, (s * 4, -3, -3), (0, 0, s * 20), cajas=[C((-0.5, -3, -0.5), (1, 3, 1), asta, clave='cuerno')],
                           hijos=[P(n + '_t', (0, -3, 0), (0, 0, -s * 40), cajas=[C((-0.5, -3, -0.5), (1, 3, 1), asta, clave='cuernop')])]))
    cab.hijos.append(P('jaw', (0, 4, -5), cajas=[C((-2, -1, -1.5), (4, 4, 3), flecos(barba, pelo_os), clave='barba'),
                                                 C((-2, -0.6, -3.5), (4, 1, 3), liso(col['hocico']), clave='labio')]))
    return raiz
