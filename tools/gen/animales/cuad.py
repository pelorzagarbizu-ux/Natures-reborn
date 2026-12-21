"""Molde común de cuadrúpedos peludos (hurón, coatí, serval, lobo de crin...). Se arma con medidas enteras para que todo se pinte limpio."""
from modelo import C, P


def armar(pin, alto_pata=(3, 3, 1), grosor=2, cuerpo=(4, 5, 8), grupa=None, cabeza=(5, 4, 4), hocico=(2, 2, 3), oreja=(3, 3, 14, 1.6, 0),
          cola=((3, 4, 3),), cola_rot=40, sep_patas=1.3, z_patas=(-3, 3.5), cuello_y=0.0, hueco=0.5, cabeza_dy=-0.5, hocico_dy=0.5, tronco_z=None, extra_cuerpo=(), extra_cabeza=(), hocico_rot=0):
    L1, L2, L3 = alto_pata
    total = L1 + L2 + L3
    y_pata = 24 - total
    bw, bh, bl = cuerpo
    y_cuerpo = y_pata + 1 - bh / 2.0
    hw, hh, hl = cabeza
    sw, sh, sl = hocico
    kids = []
    boxes = [C((-bw / 2.0, -bh / 2.0, -bl / 2.0), (bw, bh, bl), pin['lomo'], clave='tronco'),
             C((-(bw - 1) / 2.0, bh / 2.0 - 1.5, -bl / 2.0 + 1), (bw - 1, 2, bl - 2), pin['pecho'], clave='vientre')]
    if grupa:
        gw, gh, gl = grupa
        boxes.append(C((-gw / 2.0, -bh / 2.0 + 0.5, bl / 2.0 - 1), (gw, gh, gl), pin['lomo'], clave='grupa'))
    boxes += list(extra_cuerpo)
    # cola en cadena
    prev = None
    segs = []
    for k, (w, h, d) in enumerate(cola):
        segs.append((k, w, h, d))
    hijo = None
    for k, w, h, d in reversed(segs):
        nombre = 'tail' if k == 0 else ('tail_mid' if k < len(segs) - 1 else 'tail_tip')
        piv = (0, -bh / 2.0 + 1.5, bl / 2.0) if k == 0 else (0, segs[k - 1][2] - 0.5, 0)
        rot = (cola_rot, 0, 0) if k == 0 else (-6, 0, 0)
        hijo = P(nombre, piv, rot, cajas=[C((-w / 2.0, 0, -d / 2.0), (w, h, d), pin['cola'](k, len(segs)), clave='cola%d' % (k + 1))], hijos=[hijo] if hijo else [])
    kids.append(hijo)
    cuerpo_p = P('body', (0, y_cuerpo, 0), cajas=boxes, hijos=kids)
    # cabeza
    zc = -bl / 2.0 + hueco
    yc = y_cuerpo + cabeza_dy
    cab = [C((-hw / 2.0, -hh / 2.0, -hl), (hw, hh, hl), pin['craneo'], clave='craneo'),
           C((-(hw + 2) / 2.0, -hh / 2.0 + 1, -hl + 0.5), (1, hh - 1, hl - 1), pin['mejilla'], clave='mejilla'),
           C(((hw) / 2.0, -hh / 2.0 + 1, -hl + 0.5), (1, hh - 1, hl - 1), pin['mejilla'], clave='mejilla'),
           C((-sw / 2.0, -sh / 2.0 + hocico_dy, -hl - sl + 1), (sw, sh, sl), pin['hocico'], clave='hocico'),
           C((-0.5, -sh / 2.0 + hocico_dy - 0.3, -hl - sl + 0.6), (1, 1, 1), pin['nariz'], clave='trufa'),
           C((-hw / 2.0 + 1, -hh / 2.0 + 1, 0), (hw - 2, hh - 1, 2), pin['mejilla'], clave='nuca')] + list(extra_cabeza)
    ow, oh, ot, orot, ody = oreja
    orejas = []
    if ow:
        orejas = [P('right_ear', (-(hw / 2.0 - 0.8), -hh / 2.0 + ody, -1), (0, 0, -orot), cajas=[C((-ow / 2.0, -oh, -ot / 2.0), (ow, oh, ot), pin['oreja'], clave='oreja')]),
                  P('left_ear', ((hw / 2.0 - 0.8), -hh / 2.0 + ody, -1), (0, 0, orot), cajas=[C((-ow / 2.0, -oh, -ot / 2.0), (ow, oh, ot), pin['oreja'], clave='oreja')])]
    mand = P('jaw', (0, hh / 2.0 - 1.0, -hl + 1), cajas=[C((-sw / 2.0 + (0.0 if sw > 1 else 0), 0, -sl - 0.0), (sw, 1, sl + 1), pin['mandibula'], clave='mandibula')])
    cabeza_p = P('head', (0, yc, zc), cajas=cab, hijos=orejas + [mand])
    pt = lambda n, x, z: P(n, (x, y_pata, z), cajas=[
        C((-grosor / 2.0, 0, -grosor / 2.0), (grosor, L1, grosor), pin['muslo'], clave='muslo'),
        C((-grosor / 2.0, L1, -grosor / 2.0), (grosor, L2, grosor), pin['pata'], clave='pata'),
        C((-grosor / 2.0, L1 + L2, -grosor / 2.0 - 0.5), (grosor, L3, grosor + 1), pin['pie'], clave='pie'),
    ])
    sx = bw / 2.0 - grosor / 2.0 + 0.3
    return P('root', hijos=[cuerpo_p, cabeza_p, pt('right_front_leg', -sx, z_patas[0]), pt('left_front_leg', sx, z_patas[0]),
                            pt('right_hind_leg', -sx, z_patas[1]), pt('left_hind_leg', sx, z_patas[1])])


# ---------------------------------------------------------------- pintura genérica
from comun import hx, color, liso
from pintura import pelaje, mezcla, oscurecer, aclarar


def pintores(pal, rayas=None, manchas=None, mascara=None, anillos=None, punta=None, ojo_pupila='v', patas_oscuras=True, cejas=False, orejas_oscuras=True, cola_fina=False, pecho_claro=True, raya_lomo=None, bigotes=False):
    """pal: dict con PELO, PELO_OS, PELO_CL, VIENTRE, HOCICO, NARIZ, OJO, PIERNA, COLA, COLA_PUNTA, OREJA_INT (hex)."""
    P_ = {k: hx(v) for k, v in pal.items()}
    g = P_.get

    def lomo(p, cara, r):
        u, v, w, h = r
        if cara == 'arriba':
            pelaje(p, r, cara, g('PELO_OS'), g('PELO'), mechon=0.1, densidad=0.3)
            if raya_lomo and w >= 3:
                for y in range(v, v + h):
                    p.put(u + w // 2, y, hx(raya_lomo))
        elif cara == 'abajo':
            pelaje(p, r, cara, g('VIENTRE'), g('PELO_CL'), mechon=0.05)
        else:
            pelaje(p, r, cara, g('PELO'), mezcla(g('PELO'), g('PELO_CL'), 0.5), mechon=0.1, densidad=0.3)
            for x in range(u, u + w):
                p.put(x, v + h - 1, mezcla(g('PELO_CL'), g('VIENTRE'), 0.5))
        if rayas and cara in ('arriba', 'lado_a', 'lado_b'):
            c = hx(rayas)
            if cara == 'arriba':
                for x in range(u + 1, u + w, 3):
                    for y in range(v, v + h):
                        p.put(x, y, c)
            else:
                for x in range(u + 1, u + w, 3):
                    for y in range(v, v + h - 2):
                        p.put(x, y, c)
        if manchas and cara in ('arriba', 'lado_a', 'lado_b'):
            c = hx(manchas)
            for _ in range(max(2, w * h // 7)):
                x, y = u + p.rng.randrange(w), v + p.rng.randrange(max(1, h - 1))
                p.put(x, y, c)
                if p.rng.random() > 0.5 and x + 1 < u + w:
                    p.put(x + 1, y, c)

    def pecho(p, cara, r):
        pelaje(p, r, cara, g('VIENTRE'), mezcla(g('VIENTRE'), g('PELO_CL'), 0.3), mechon=0.06)

    def craneo(p, cara, r):
        u, v, w, h = r
        pelaje(p, r, cara, g('PELO') if cara != 'arriba' else g('PELO_OS'), g('PELO_CL'), mechon=0.06)
        if cara == 'frente':
            if mascara:
                m = hx(mascara)
                for x in range(u, u + w):
                    for y in (v + 1, v + 2):
                        p.put(x, y, m)
            for x in (u + 1, u + w - 2):
                p.put(x, v + 1, g('OJO'))
                p.put(x, v + 2, hx('0c0806') if ojo_pupila == 'v' else g('OJO'))
                if ojo_pupila == 'r':
                    p.put(x, v + 1, hx('0c0806'))
            if cejas:
                for x in (u + 1, u + w - 2):
                    p.put(x, v, mezcla(g('PELO_OS'), hx('000000'), 0.4))
            for x in range(u, u + w):
                p.put(x, v + h - 1, mezcla(g('PELO_CL'), g('VIENTRE'), 0.6))
        elif cara in ('lado_a', 'lado_b'):
            for x in range(u, u + w):
                p.put(x, v + h - 1, g('VIENTRE'))
            if mascara:
                for x in range(u, u + w):
                    p.put(x, v + 1, hx(mascara))

    def hocico(p, cara, r):
        u, v, w, h = r
        pelaje(p, r, cara, g('HOCICO'), mezcla(g('HOCICO'), g('VIENTRE'), 0.5), mechon=0.03)
        if cara == 'frente':
            for x in range(u, u + w):
                p.put(x, v, g('NARIZ'))
            if bigotes:
                for x in (u, u + w - 1):
                    p.put(x, v + 1, oscurecer(g('HOCICO'), 0.4))

    def mejilla(p, cara, r):
        pelaje(p, r, cara, mezcla(g('PELO_CL'), g('VIENTRE'), 0.5), g('VIENTRE'), mechon=0.1)

    def oreja(p, cara, r):
        u, v, w, h = r
        if cara == 'frente':
            for x in range(u, u + w):
                for y in range(v, v + h):
                    borde = x in (u, u + w - 1) or y == v
                    p.put(x, y, mezcla(g('PELO_CL'), g('PELO'), 0.4) if borde else g('OREJA_INT'))
        else:
            pelaje(p, r, cara, g('PIERNA') if orejas_oscuras else g('PELO'), g('PELO_OS'), mechon=0.06)
            if cara in ('lado_a', 'lado_b', 'arriba') and orejas_oscuras:
                for x in range(u, u + w):
                    p.put(x, v, oscurecer(g('PIERNA'), 0.2))

    def muslo(p, cara, r):
        pelaje(p, r, cara, g('PELO'), mezcla(g('PELO'), g('PELO_CL'), 0.5), mechon=0.1, densidad=0.3)

    def pata(p, cara, r):
        c1 = g('PIERNA') if patas_oscuras else mezcla(g('PELO'), g('PELO_CL'), 0.5)
        pelaje(p, r, cara, c1, mezcla(c1, hx('000000'), 0.25), mechon=0.05)

    def pie(p, cara, r):
        c1 = g('PIERNA') if patas_oscuras else g('PELO_CL')
        pelaje(p, r, cara, mezcla(c1, hx('000000'), 0.25), c1, mechon=0.06)

    def cola(k, n):
        def f(p, cara, r):
            u, v, w, h = r
            ultimo = k == n - 1
            base = g('COLA') if not ultimo else g('COLA_PUNTA')
            pelaje(p, r, cara, base, mezcla(base, g('PELO_OS'), 0.4), mechon=0.1, densidad=0.4)
            if cara == 'abajo' and not ultimo:
                pelaje(p, r, cara, g('PELO_CL'), g('VIENTRE'), mechon=0.06)
            if anillos and cara != 'abajo' and not ultimo and k % 1 == 0:
                c = hx(anillos)
                for y in range(v + 1, v + h, 3):
                    for x in range(u, u + w):
                        p.put(x, y, c)
        return f

    return dict(lomo=lomo, pecho=pecho, craneo=craneo, hocico=hocico, mejilla=mejilla, oreja=oreja, muslo=muslo, pata=pata, pie=pie, cola=cola,
                nariz=color(g('NARIZ')), mandibula=liso(g('VIENTRE')))


def tipos(base, variantes):
    """Devuelve (SEMILLA, tipo()) para elegir variante por semilla como el resto de animales."""
    pass
