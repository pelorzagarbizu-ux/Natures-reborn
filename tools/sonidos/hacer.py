"""Recorta, limpia e iguala las grabaciones de los animales y escribe los .ogg, sounds.json, la lista de Java y los creditos.
Las grabaciones originales no se guardan en el repositorio: van en la carpeta que se pase (o SONIDOS_ORIGEN), con los nombres de fuentes.json.
  python3 tools/sonidos/hacer.py /carpeta/originales [animales...]
Tipos: voz (de vez en cuando), grito (rugido, aullido, bramido), dano (le pegan), muerte y bajo (ronroneo o grunido suave)."""
import json
import os
import subprocess
import sys

import numpy as np

AQUI = os.path.dirname(os.path.abspath(__file__)); REPO = os.path.join(AQUI, '..', '..')
SAL = os.path.join(REPO, 'src/main/resources/assets/animales/sounds'); R = 44100
sys.path.insert(0, AQUI)
from recortes import RECORTES  # noqa: E402  {animal: {tipo: [(fuente, inicio, fin, {opciones})]}}


def lee(f, a, b, tono):
    """Trozo de la grabacion en mono; el tono cambia tambien la duracion, como una cinta."""
    r = subprocess.run(['ffmpeg', '-v', 'quiet', '-i', f, '-af', 'atrim=%g:%g,aresample=%d,asetrate=%d,aresample=%d' % (a, b, R, int(R * tono), R), '-ac', '1', '-ar', str(R), '-f', 'f32le', '-'], capture_output=True).stdout
    return np.frombuffer(r, np.float32).astype(np.float64)


def paso_banda(x, bajo, alto):
    F = np.fft.rfft(x); f = np.fft.rfftfreq(len(x), 1.0 / R)
    g = 1 / (1 + (bajo / np.maximum(f, 1e-3)) ** 8) * (1 / (1 + (f / alto) ** 10))
    return np.fft.irfft(F * np.sqrt(g), len(x))


def limpia(x, fuerza):
    """Quita el ruido constante (grillos, viento): resta en cada frecuencia su nivel mas bajo."""
    N, H = 2048, 512; w = np.hanning(N); x = np.concatenate([np.zeros(N), x, np.zeros(N)])
    S = np.array([np.fft.rfft(w * x[i:i + N]) for i in range(0, len(x) - N, H)]); A = np.abs(S)
    if len(A) < 12:
        return x[N:-N]
    P = A[A.sum(1) > 1e-6]
    ruido = np.percentile(P, 20, axis=0)
    g = np.clip((A - fuerza * ruido) / np.maximum(A, 1e-9), .04, 1)
    k = np.ones(3) / 3; g = np.apply_along_axis(lambda v: np.convolve(v, k, 'same'), 1, g); g = np.apply_along_axis(lambda v: np.convolve(v, k, 'same'), 0, g)
    y = np.zeros(len(x)); n = np.zeros(len(x))
    for j, i in enumerate(range(0, len(x) - N, H)):
        y[i:i + N] += w * np.fft.irfft(S[j] * g[j], N); n[i:i + N] += w * w
    return (y / np.maximum(n, 1e-3))[N:-N]


def ajusta(x, margen=22):
    """Quita el silencio de los extremos y anade una entrada y una salida suaves."""
    m = int(.02 * R); e = np.sqrt(np.convolve(x * x, np.ones(m) / m, 'same')); u = e.max() * 10 ** (-margen / 20.0)
    i = np.nonzero(e > u)[0]; a, b = max(0, i[0] - int(.03 * R)), min(len(x), i[-1] + int(.10 * R)); x = x[a:b].copy()
    n1, n2 = min(len(x) // 4, int(.012 * R)), min(len(x) // 3, int(.14 * R))
    x[:n1] *= np.linspace(0, 1, n1); x[-n2:] *= np.cos(np.linspace(0, np.pi / 2, n2)) ** 2
    return x


def nivela(x, db=-17.0):
    m = int(.05 * R); e = np.convolve(x * x, np.ones(m) / m, 'same'); fuerte = np.sqrt(np.mean(np.sort(e)[-len(e) // 3:]))
    x = x * 10 ** (db / 20.0) / max(fuerte, 1e-9)
    return np.tanh(x * 1.05) * .92        # techo suave: nunca satura


def hace(fuente, a, b, o):
    x = lee(fuente, a, b, o.get('tono', 1)); x = paso_banda(x, o.get('bajo', 60), o.get('alto', 12000))
    if o.get('limpia', 1):
        x = limpia(x, o.get('limpia', 1.4))
    return nivela(ajusta(x, o.get('margen', 22)), o.get('db', -17))


def main():
    origen = sys.argv[1]; solo = sys.argv[2:]
    F = json.load(open(os.path.join(AQUI, 'fuentes.json'), encoding='utf8')); J = {}; usadas = {}
    for i, tipos in RECORTES.items():
        for tipo, L in tipos.items():
            fs = []
            for n, (f, a, b, *o) in enumerate(L):
                o = o[0] if o else {}; nom = '%s/%s%d' % (i, tipo, n + 1); p = os.path.join(SAL, nom + '.ogg'); fs.append('animales:' + nom); usadas.setdefault(f, set()).add(i)
                if solo and i not in solo and os.path.exists(p):
                    continue
                os.makedirs(os.path.dirname(p), exist_ok=True); y = hace(os.path.join(origen, F[f]['archivo']), a, b, o)
                subprocess.run(['ffmpeg', '-y', '-v', 'error', '-f', 'f32le', '-ar', str(R), '-ac', '1', '-i', '-', '-map_metadata', '-1', '-fflags', '+bitexact', '-flags:a', '+bitexact', '-c:a', 'libvorbis', '-q:a', '3', p], input=y.astype(np.float32).tobytes(), check=True)
            J['entity.%s.%s' % (i, tipo)] = dict(subtitle='subtitles.animales.' + tipo, sounds=fs)
    json.dump(J, open(os.path.join(REPO, 'src/main/resources/assets/animales/sounds.json'), 'w', encoding='utf8'), indent=2, ensure_ascii=False)
    with open(os.path.join(REPO, 'src/main/java/es/animales/ListaSonidos.java'), 'w', encoding='utf8') as s:
        s.write('package es.animales;\n\nimport java.util.Map;\n\n/** Sonidos propios de cada animal. Lo escribe tools/sonidos/hacer.py. */\nfinal class ListaSonidos {\n\tstatic final Map<String, String> TODOS = Map.ofEntries(\n')
        s.write(',\n'.join('\t\tMap.entry("%s", "%s")' % (i, ' '.join(t)) for i, t in RECORTES.items()) + ');\n\n\tprivate ListaSonidos() {}\n}\n')
    with open(os.path.join(REPO, 'CREDITOS_SONIDOS.md'), 'w', encoding='utf8') as s:
        s.write('# Créditos de los sonidos / Sound credits\n\nLas grabaciones se han recortado, limpiado de ruido, igualado de volumen y, en algunos casos, cambiado de tono. Cada una conserva su licencia, '
                'distinta de la licencia MIT del código.\n\nRecordings were trimmed, denoised, levelled and sometimes pitch-shifted. Each one keeps its own licence, separate from the MIT licence of the code.\n\n'
                '| Animal | Grabación / Recording | Autor / Author | Licencia / Licence |\n|---|---|---|---|\n')
        for f, an in sorted(usadas.items(), key=lambda v: sorted(v[1])):
            d = F[f]; s.write('| %s | [%s](%s) | %s | %s |\n' % (', '.join(sorted(an)), d['titulo'], d['fuente'], d['autor'], d['lic']))
    import shutil; shutil.copy(os.path.join(REPO, 'CREDITOS_SONIDOS.md'), os.path.join(REPO, 'src/main/resources/CREDITOS_SONIDOS.md'))     # tambien dentro del jar
    t = sum(os.path.getsize(os.path.join(d, x)) for d, _, ff in os.walk(SAL) for x in ff)
    print(len(J), 'sonidos,', t // 1024, 'kB')


if __name__ == '__main__':
    main()
