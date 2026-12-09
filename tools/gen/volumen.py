"""Da volumen a los cuadrúpedos antiguos: lomo redondeado, pecho, barriga, frente, mejillas, hombros y muslos.
Cada pieza nueva se pinta con el mismo pintor que la caja principal, así el pelaje queda continuo."""
from modelo import C

PATAS_D = ('right_front_leg', 'left_front_leg')
PATAS_T = ('right_hind_leg', 'left_hind_leg')


def _buscar(raiz, nombre):
    for p in raiz.todas():
        if p.nombre == nombre:
            return p
    return None


def redondear(raiz, cuerpo=True, cabeza=True, patas=True, fuerza=1.0):
    nombres = {p.nombre for p in raiz.todas()}
    if not {'body', 'head', 'right_front_leg', 'right_hind_leg'} <= nombres:
        return raiz
    body = _buscar(raiz, 'body')
    if cuerpo and body.cajas:
        b = body.cajas[0]
        (ox, oy, oz), (W, H, L) = b.origen, b.tam
        if W >= 5 and L >= 8 and H >= 4 and not any(c.clave == 'lomo_b' for c in body.cajas):
            body.cajas += [
                C((ox + 1, oy - 0.6 * fuerza, oz + 1.5), (W - 2, 1, L - 3), b.pintar, clave='lomo_b'),
                C((ox + 0.5, oy + 1, oz - 0.6 * fuerza), (W - 1, max(2, H - 3), 1), b.pintar, clave='pecho_b'),
                C((ox + 1, oy + H - 0.4, oz + 2), (W - 2, 1, L - 4), b.pintar, clave='barriga_b')]
    head = _buscar(raiz, 'head')
    if cabeza and head.cajas:
        b = head.cajas[0]
        (ox, oy, oz), (hw, hh, hl) = b.origen, b.tam
        if hw >= 4 and hl >= 4 and hh >= 4 and not any(c.clave == 'frente_b' for c in head.cajas):
            head.cajas += [
                C((ox + 0.5, oy - 0.5, oz + 0.5), (hw - 1, 1, hl - 1), b.pintar, clave='frente_b'),
                C((ox - 0.4, oy + hh / 2 - 0.5, oz + 1), (1, max(1, hh // 2), max(1, hl - 2)), b.pintar, clave='mejilla_b'),
                C((ox + hw - 0.6, oy + hh / 2 - 0.5, oz + 1), (1, max(1, hh // 2), max(1, hl - 2)), b.pintar, clave='mejilla_b')]
    if patas:
        for n in PATAS_D + PATAS_T:
            pt = _buscar(raiz, n)
            if not pt.cajas:
                continue
            b = pt.cajas[0]
            (ox, oy, oz), (g, lp, g2) = b.origen, b.tam
            if lp >= 6 and g >= 2 and not any(c.clave in ('hombro', 'muslo') for c in pt.cajas):
                if n in PATAS_D:
                    pt.cajas.append(C((ox, oy - 0.5, oz), (g, max(2, lp // 3), g2), b.pintar, inflar=0.35, clave='hombro'))
                else:
                    pt.cajas.append(C((ox - 0.5, oy - 0.8, oz - 0.5), (g + 1, max(2, lp // 2), g2 + 1), b.pintar, clave='muslo'))
    return raiz
