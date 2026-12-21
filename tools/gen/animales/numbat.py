"""Numbat (Myrmecobius fasciatus): marsupial pequeño de hocico fino, lengua larga, lomo pardo rojizo con franjas blancas en la grupa,
cola tupida y patas finas. Variantes: pardo rojizo, grisáceo, canela claro y oscuro (raro)."""
from animales.cuad import armar, pintores

SEMILLA = [0]
BASE = dict(PELO='9a5c34', PELO_OS='6a3a1e', PELO_CL='c08858', VIENTRE='e0d0b0', HOCICO='d8c4a0', NARIZ='1a1210', OJO='2a1608', PIERNA='b88458',
            COLA='b0703c', COLA_PUNTA='e8d8b8', OREJA_INT='d8b090')
TIPOS = [dict(),
         dict(PELO='7a6c60', PELO_OS='4e443c', PELO_CL='a49888', VIENTRE='d4ccbc', HOCICO='d0c8b8', PIERNA='988a78', COLA='8a7c6c', COLA_PUNTA='d8d0c0'),
         dict(PELO='c89860', PELO_OS='986c38', PELO_CL='e0bc88', VIENTRE='f0e4c8', PIERNA='d8b078', COLA='c88c50', COLA_PUNTA='f0e4c8'),
         dict(PELO='5a3420', PELO_OS='3a2014', PELO_CL='7a4c30', VIENTRE='a8987c', HOCICO='9a8a70', PIERNA='6a4428', COLA='54301c', COLA_PUNTA='a8987c')]


def modelo():
    k = SEMILLA[0] // 13
    pal = dict(BASE); pal.update(TIPOS[k])
    pin = pintores(pal, rayas='f2ead8', ojo_pupila='r', patas_oscuras=False, cejas=False, orejas_oscuras=False)
    return armar(pin, alto_pata=(2, 2, 1), grosor=1, cuerpo=(3, 4, 7), grupa=None, cabeza=(3, 3, 3), hocico=(1, 1, 3), oreja=(2, 2, 1, 5, 0),
                 cola=((3, 4, 3), (3, 4, 3), (3, 3, 3)), cola_rot=75, z_patas=(-2.5, 3), cabeza_dy=0.0, hocico_dy=0.5)
