"""Estilo limpio (mezcla de los grandes mods de animales): colores planos con sombreado a mechones, formas rotundas y
ojos grandes solo en la cara. Lo usan los animales ya rehechos."""
from pintura import mezcla, oscurecer, aclarar


def mechones(p, r, base, dens=0.13, largo=2, sombra=0.10, luz=0.09):
    """Base lisa con mechones cortos en dos tonos: se lee limpio de lejos y con textura de cerca."""
    u, v, w, h = r
    for x in range(u, u + w):
        for y in range(v, v + h):
            p.put(x, y, base)
    for _ in range(int(w * h * dens) + 1):
        x, y = u + p.rng.randrange(w), v + p.rng.randrange(h)
        c = oscurecer(base, sombra) if p.rng.random() < 0.6 else aclarar(base, luz)
        for k in range(largo):
            if y + k < v + h:
                p.put(x, y + k, c)


def ojo(p, x, y, iris, parpado, negro, blanco, espejo=False):
    """Ojo de 2x2 con brillo: iris y pupila con un punto de luz; espejo para el otro lado de la cara."""
    a, b = (x + 1, x) if espejo else (x, x + 1)
    p.put(a, y, blanco); p.put(b, y, negro)
    p.put(a, y + 1, iris); p.put(b, y + 1, negro)
    p.put(a, y - 1, parpado); p.put(b, y - 1, parpado)
