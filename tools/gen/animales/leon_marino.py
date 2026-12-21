"""León marino (Zalophus): cuerpo largo y liso de pelo corto, cuello grueso y fuerte, hocico afilado con bigotes, orejillas visibles y aletas largas
sobre las que camina. Variantes: pardo, oscuro de crin clara (macho), dorado claro y albino-crema (raro)."""
from animales.cuad import armar, pintores

SEMILLA = [0]
BASE = dict(PELO='6a4a32', PELO_OS='4a3222', PELO_CL='8a6a4c', VIENTRE='7a5a40', HOCICO='8a6a4c', NARIZ='1a1210', OJO='140e0a', PIERNA='3a2a1e',
            COLA='4a3222', COLA_PUNTA='3a2a1e', OREJA_INT='5a4030')
TIPOS = [dict(),
         dict(PELO='3a2a20', PELO_OS='261a14', PELO_CL='9a7c5a', VIENTRE='4a382a', HOCICO='9a7c5a', PIERNA='241810', COLA='2a1e16', COLA_PUNTA='241810'),
         dict(PELO='b8905c', PELO_OS='987448', PELO_CL='d8b886', VIENTRE='c8a070', HOCICO='d8b886', PIERNA='8a6a40', COLA='a88050', COLA_PUNTA='8a6a40'),
         dict(PELO='e0d0b4', PELO_OS='c8b494', PELO_CL='f2e8d4', VIENTRE='ece0c8', HOCICO='f2e8d4', NARIZ='6a5048', OJO='a83040', PIERNA='c8b494', COLA='d8c8a8', COLA_PUNTA='c8b494')]
MAN = ['5e4230', '34261c', 'a88454', 'd8c8ac']


def modelo():
    from modelo import C, P
    k = SEMILLA[0] // 13
    pal = dict(BASE); pal.update(TIPOS[k])
    pin = pintores(pal, manchas=None, ojo_pupila='r', patas_oscuras=False)
    cresta = [C((-1, -6, -3), (2, 2, 4), pin['mejilla'], clave='cresta')] if k == 1 else []
    cuerpo = P('body', (0, 16, 0), cajas=[
        C((-4.5, -4, -8), (9, 8, 9), pin['lomo'], clave='pecho_alto'),
        C((-3.5, -3, 1), (7, 6, 7), pin['lomo'], clave='grupa'),
        C((-2.5, -2.5, 8), (5, 5, 3), pin['lomo'], clave='cadera'),
        C((-3.5, 3.5, -7), (7, 1, 14), pin['pecho'], clave='vientre'),
    ], hijos=[P('tail', (0, 0, 11), cajas=[C((-1, -1, 0), (2, 2, 2), pin['cola'](0, 1), clave='cola1')])])
    cabeza = P('head', (0, 11.5, -6.5), cajas=[
        C((-3, -2.5, -5), (6, 5, 5), pin['craneo'], clave='craneo'),
        C((-2, -0.5, -9), (4, 3, 4), pin['hocico'], clave='hocico'),
        C((-0.5, -1.0, -9.6), (1, 1, 1), pin['nariz'], clave='trufa'),
        C((-3.5, -1.5, 0), (7, 9, 5), pin['lomo'], clave='cuello'),
    ] + cresta, hijos=[
        P('right_ear', (-3.0, -1.5, -0.5), (0, 0, -40), cajas=[C((-0.5, -1.5, -0.5), (1, 2, 1), pin['oreja'], clave='oreja')]),
        P('left_ear', (3.0, -1.5, -0.5), (0, 0, 40), cajas=[C((-0.5, -1.5, -0.5), (1, 2, 1), pin['oreja'], clave='oreja')]),
        P('jaw', (0, 2.5, -5), cajas=[C((-1.5, 0, -4), (3, 1, 4), pin['mandibula'], clave='mandibula')]),
    ])
    def aleta(n, x, z, largo, ancho, rz):
        return P(n, (x, 19, z), (0, 0, rz), cajas=[
            C((-1, 0, -ancho / 2.0), (2, largo, ancho), pin['pata'], clave='aleta'),
            C((-1.5, largo - 1, -ancho / 2.0 - 1), (3, 1, ancho + 2), pin['pie'], clave='aleta_punta')])
    return P('root', hijos=[cuerpo, cabeza,
                            aleta('right_front_leg', -5.2, -5, 5, 4, 12), aleta('left_front_leg', 5.2, -5, 5, 4, -12),
                            aleta('right_hind_leg', -2.5, 9, 3, 4, 0), aleta('left_hind_leg', 2.5, 9, 3, 4, 0)])
