"""Alas de vuelo: las aves y murciélagos con el ala plegada colgando reciben además un ala extendida en dos tramos
(brazo y mano, con plumas separadas en la punta). El juego la enseña solo en vuelo y la mueve con su punta retrasada."""
from modelo import C, P

VUELAN = ('buho', 'condor', 'colibri', 'guacharo', 'martin_pescador', 'murcielago_herradura', 'murcielago_orejudo',
          'murcielago_pescador', 'murcielago_vampiro', 'salangana', 'tucan')


def _ala(plegada, lado):
    cajas = list(plegada.cajas)
    punta = [c for h in plegada.hijos for c in h.cajas]
    largo = max(c.origen[2] + c.tam[2] for c in cajas) - min(c.origen[2] for c in cajas)
    alto = max(c.origen[1] + c.tam[1] for c in cajas) - min(c.origen[1] for c in cajas)
    brazo = max(4, round(largo * 0.8))
    mano = max(4, round(largo * 0.85))
    cuerda = max(3, min(8, round(alto) + 1))
    pinta = cajas[0].pintar
    pinta_punta = (punta or cajas)[-1].pintar
    der = lado == 'right'
    x = lambda n: -n if der else 0
    dedos = []
    murcielago = bool(punta)
    for i in range(cuerda if not murcielago else 0):   # plumas primarias: cada vez más cortas hacia atrás
        ancho = max(2, mano - 2 - i)
        dedos.append(C((-(2 + ancho) if der else 2, 0.02 * (i % 2), -2 + i), (ancho, 0.5, 1), pinta_punta))
    base = [C((x(2), 0, -2), (2, 0.5, cuerda), pinta_punta)] if not murcielago else \
        [C((x(mano), 0, -2), (mano, 0.5, cuerda - 1), pinta_punta), C((x(mano), -0.3, -2.5), (mano, 1, 1), pinta)]
    return P(lado + '_flight', plegada.pivote, cajas=[
        C((x(brazo), -0.25, -2), (brazo, 1, cuerda), pinta),
        C((x(brazo), -0.5, -2.5), (brazo, 1, 1), pinta),                 # borde de ataque
    ], hijos=[P('tip', (-brazo if der else brazo, 0, 0), cajas=base + dedos)])


def poner(i, raiz):
    if i not in VUELAN:
        return raiz
    cuerpo = raiz.buscar('body')
    for lado in ('right', 'left'):
        ala = raiz.buscar(lado + '_wing')
        if ala is None:
            continue
        a = _ala(ala, lado)
        px, py, pz = ala.pivote
        if cuerpo is not None and ala in cuerpo.hijos:   # el ala de vuelo cuelga de la raíz: su sitio en el mundo
            import math
            r = math.radians(cuerpo.rot[0])
            bx, by, bz = cuerpo.pivote
            a.pivote = (bx + px, by + py * math.cos(r) - pz * math.sin(r), bz + py * math.sin(r) + pz * math.cos(r))
        raiz.hijos = list(raiz.hijos) + [a]
    return raiz
