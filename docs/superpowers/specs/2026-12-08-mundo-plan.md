# Plan de trabajo: mundo (biomas, bloques, generación, funciones, herramientas)

Estado: **plan aprobado, NO ejecutar todavía** (el usuario: "planealo, pero todavía no lo generes").
Diseño: `2026-12-08-mundo-design.md`.

## Idea clave: primero genérico, luego a mano
Igual que con los animales: un generador en Python crea cada familia de cosas a partir de una tabla
(rápido y sin olvidos: modelos, texturas, recetas, etiquetas, textos es_es/en_us, botín). Después se
repasa cada cosa por separado (texturas a mano, formas propias, comportamiento propio).

| Familia | Plantilla genérica (lo que sale solo de una fila de tabla) | Repaso individual |
|---|---|---|
| Maderas (8) | tronco, tronco pelado, madera, tablones, escaleras, losa, valla, puerta de valla, puerta, trampilla, botón, placa, cartel, cartel colgante, barca; recetas, etiquetas (quema, hacha, logs), textos | veta y corteza propias (corcho rugoso del alcornoque, fibra roja de la secuoya, anillos del baobab) |
| Suelos y piedras (8) | bloque con textura por pincel (ruido, grietas, cristales), herramienta correcta, sonidos | costra de sal cuarteada, columnas de basalto, liquen en manchas |
| Plantas (≈10) | planta en cruz o doble, macetas, color por bioma, dónde puede crecer | nenúfar gigante (bloque plano grande), musgo colgante que crece hacia abajo, juncos en agua |
| Hojas y árboles (8) | hojas + árbol con forma por parámetros (tronco recto/inclinado/ramificado, copa plana/esfera/cono) | baobab gordo, acacia plana, ciprés con raíces aéreas, secuoya gigante 2x2 |
| Corales y mar (≈6) | coral, abanico, bloque, muerto/vivo | anémona con pez payaso, kelp gigante |
| Biomas (22) | JSON de bioma desde tabla: clima, colores de hierba/hojas/agua/cielo/niebla, lista de vegetación, rocas, animales que aparecen, sonidos y música | mezclas especiales (charcas de la sabana, témpanos, géiseres) |
| Elementos sueltos | troncos caídos, rocas, charcas, esqueletos, termiteros, nidos: "feature" con parámetros | huellas, géiseres |
| Estructuras (6) | casetas generadas en Python a archivo de estructura con la madera del bioma | interiores, cofres con botín propio |
| Objetos y herramientas | icono v3 + registro + receta + texto desde tabla | comportamiento propio en Java |
| Funciones | — (todas a mano) | pecera, nasa, cuaderno, cetrería, huellas, migraciones, aldeano naturalista, logros |

## Compatibilidad vanilla + Tectonic
- Los biomas se definen por **clima** (temperatura, humedad, continentalidad, erosión, rareza), igual que los
  vanilla, así que encajan tanto en el terreno normal como en el de Tectonic (que cambia la forma del terreno
  pero reparte biomas por clima).
- Fase 0: comprobar qué biblioteca de inserción de biomas existe para 26.3 y cuál acepta Tectonic
  (candidatas: Biolith o TerraBlender). Si ninguna, inserción propia por clima.
- Pruebas automáticas en GitHub: mundo vanilla y mundo con Tectonic, `/locate biome` de los 22 y capturas de cada uno.

## Fases
0. Investigación (API de 26.3: biomas, features, árboles, estructuras; biblioteca compatible con Tectonic).
1. Generador de bloques (maderas, suelos, plantas, corales) → compila, se ven en el inventario creativo.
2. Árboles y elementos sueltos.
3. Biomas (los 22) + aparición natural de los animales por bioma (incluye los de la 1.ª y 2.ª tanda).
4. Estructuras.
5. Objetos, herramientas y comida (ahumadero, salador, aceite…).
6. Funciones (pecera, nasa, cuaderno, prismáticos, silla de avestruz, comedero, cetrería, cadena alimentaria,
   huellas, migraciones, sonidos de bioma, aldeano naturalista, logros).
7. Repaso individual de todo (texturas y formas a mano).
8. Pruebas vanilla + Tectonic, capturas y README.

Cada fase: Python → Java → GitHub → pruebas → capturas → enseñar imágenes.
