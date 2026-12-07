# Mod Animales

Mod para **Minecraft Java 26.3** con **Fabric** que añade 23 animales, cada uno con su modelo, animaciones, comportamiento, sonidos y botín.

## Descargar e instalar

1. Descarga `animales-1.0.0.jar` desde la página [Releases → ultima](https://github.com/pelorzagarbizu-ux/mod-animales/releases/tag/ultima).
2. Usa una instancia de **Fabric para Minecraft 26.3** que tenga también **Fabric API**.
3. Pon el `.jar` en la carpeta `mods` de esa instancia.

## Animales

| Pacíficos | Neutrales | Agresivos |
|---|---|---|
| Erizo (domesticable con bayas dulces; se hace bola y pincha) | Jabalí (hoza; embiste con su piara) | Tigre (acecha, ruge y salta) |
| Nutria (pesca, flota boca arriba) | Bisonte (pasta; carga en manada) | Oso pardo (se alza y ruge) |
| Flamenco (descansa sobre una pata, filtra en el agua) | Hipopótamo (bosteza, territorial en el agua) | Leopardo de las nieves (acecha, salta, sin daño por caída) |
| Koala (trepa a los troncos, duerme de día) | Tejón (escarba, bufa y muerde) | Serpiente de cascabel (avisa con el cascabel, veneno) |
| Canguro (se mueve a saltos) | Alce (brama, carga con las astas) | Lobo ártico (manada, caza de noche, aúlla) |
| Jirafa (come hojas de las copas) | Águila real (vuela, caza conejos y gallinas) | Calamar gigante (océano profundo, tentáculos, tinta) |
| Ardilla roja (roe bellotas) | | Dragón de Komodo (mordisco venenoso) |
| Foca (aplaude si le enseñas un pez) | | |
| Tortuga gigante (se esconde en el caparazón) | | |
| Mofeta (avisa y suelta una nube apestosa) | | |

Todos tienen huevo en la pestaña de huevos del modo creativo.

## Para desarrollar

- `tools/gen/generar.py`: genera modelo, textura y vista previa de cada animal.
- `tools/gen/recursos.py`: genera iconos, huevos, nombres (es/en) y tablas de botín desde `tools/gen/datos.py`.
- Cada subida a GitHub compila, pasa las pruebas, hace fotos dentro del juego y publica el `.jar` en Releases.
