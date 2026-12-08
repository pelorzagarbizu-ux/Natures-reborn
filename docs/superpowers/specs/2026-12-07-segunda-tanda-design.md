# Segunda tanda: diseño (APROBADO, EJECUCIÓN PENDIENTE)

Estado: el usuario aprobó este diseño el 7 dic 2026 ("lo veo todo muy bien") y pidió guardarlo.
Se ejecutará cuando se restablezca el límite de uso. Hasta que él diga "adelante", no se construye nada.

Contexto: la primera tanda (23 animales) está hecha y publicada (rama `primera-tanda`, release `ultima`).
Mismo flujo que la primera: Python genera modelos, texturas y recursos (`tools/gen`), compilación y tests en GitHub Actions, capturas en el juego.

## Objetivo

Añadir 22 animales nuevos (castor + 19 + pingüino macaroni + panda rojo), un sistema de presas de castor con comando, más domesticables,
y objetos, crafteo, herramientas y armaduras hechas con las pieles y materiales de los animales.
Solo animales actuales y reales, modelos y texturas originales, estilo Alex's Mobs, cada uno con sonidos,
animaciones, comportamiento y drops propios.

## Animales (22)

| Zona | Animal | Carácter | Detalle propio |
|---|---|---|---|
| Ríos | **Castor** | neutral | construye y cuida presas (ver abajo) |
| Sabana | León | agresivo | caza en manada, melena en el macho |
| Sabana | Cebra | pacífica | rayas distintas en cada una, huye en grupo |
| Sabana | Elefante | neutral | enorme, embiste, se echa agua con la trompa |
| Sabana | Rinoceronte | neutral | carga en línea recta |
| Sabana | Guepardo | agresivo | muy rápido, se agota tras la persecución |
| Desierto | Suricata | pacífica, domesticable | centinela |
| Desierto | Escorpión | agresivo | veneno, se entierra en la arena |
| Jungla | Gorila | neutral | se golpea el pecho antes de atacar |
| Jungla | Perezoso | pacífico | cuelga de las ramas, muy lento |
| Jungla | Tucán | pacífico, domesticable | vuela, se posa en el hombro |
| Jungla | Camaleón | pacífico, domesticable | cambia de color según el bloque |
| Ríos y pantanos | Cocodrilo | agresivo | emboscada desde el agua |
| Ríos y pantanos | Capibara | pacífica, domesticable | sociable, animales pequeños se le suben encima |
| Ríos y pantanos | Ornitorrinco | neutral | espolón venenoso, vive junto a los castores |
| Océano | Tiburón blanco | agresivo | solo en aguas profundas |
| Océano | Pulpo | neutral | camuflaje y tinta |
| Frío | Pingüino | pacífico | se desliza sobre el hielo, nada rápido |
| Frío | Morsa | neutral | colmillos, colonias |
| Frío / costas rocosas | **Pingüino macaroni** (añadido 7 dic) | pacífico, domesticable | cresta amarilla, salta entre rocas, especie distinta del pingüino |
| Bosque | Mapache | neutral, domesticable | lava comida en el agua, intenta robar comida |
| Bosque de bambú / montaña | **Panda rojo** (añadido 7 dic) | pacífico, domesticable | trepa, se sube a tus hombros y se enrosca en tu cuello |

Reserva por si alguno no convence: lince, reno, hiena, pavo real, búho.

## Castor y presas (opción C, mixta)

- Las presas se generan ya construidas al crear el mundo, en ríos y estanques: muro de troncos, ramas y barro que embalsa el agua, y una madriguera en cúpula de palos con entrada bajo el agua y cámara seca dentro. Solo bloques vanilla (troncos, barro, ramas), sin bloques nuevos.
- Familia de castores viviendo allí: noche activos, de día duermen en la madriguera; crías nacen dentro.
- Si alguien rompe la presa, la reparan. Talan árboles cercanos y sueltan troncos y ramas. Reparación y tala respetan la regla `mobGriefing`.
- Alarma: coletazo en el agua y todos se sumergen.
- Neutral: muerde si lo atacan.
- Comando (operadores o creativo): `/animales presa` construye una presa con madriguera y familia donde esté el jugador;
  `/animales presa pequeña|media|grande` para el tamaño; `/animales presa deshacer` borra la última.
  Si no hay agua cerca crea su propio estanque.
- Pruebas: tests de servidor y capturas.

## Domesticación

Mismo sistema que el erizo: confianza con comida, sigue, se sienta, utilidad propia.

| Animal | Comida | Utilidad |
|---|---|---|
| Nutria (ya existe) | pescado crudo | te trae peces desde el agua |
| Suricata | Grillo | centinela: marca con brillo a los monstruos cercanos |
| Camaleón | Grillo | los monstruos te detectan desde más cerca |
| Capibara | melón | animales pequeños se le suben encima, lleva mascotas |
| Mapache | huevos | encuentra objetos sueltos y te los trae |
| Pingüino macaroni | salmón crudo | nada contigo y te da velocidad al nadar; avisa con su graznido de peligros en el agua |
| Panda rojo | bambú | se sube a los hombros y se enrosca alrededor del cuello (pedido expreso del usuario); se baja con agacharse |
| Tucán | bayas dulces | se posa en el hombro (lo más complicado: si hace falta ir rápido se deja sin domesticar) |

Comidas y objetos nuevos:
- Grillo: cae al romper hierba (poca probabilidad).
- Gusano: sale al cavar tierra o barro, para capibara y pingüino (no se domestican).
- Carnes crudas y cocinadas de los animales nuevos, y pescado ahumado.
- Opcional: bloque Comedero donde los domesticados comen solos.

Nota técnica: el panda rojo en el cuello y el tucán en el hombro comparten el mismo sistema de "animal encima del jugador" (capa de render sobre el jugador, guardado en sus datos). El panda va en el cuello y el tucán en un hombro, así que pueden llevarse a la vez. El panda rojo es obligatorio; el tucán sigue siendo el que se puede recortar si hace falta.

## Crafteo, herramientas y armaduras

- **Bloque Mesa de curtido:** convierte pieles crudas en piel curtida. Es requisito de las armaduras de piel.
- **Armaduras (4 sets):**
  - Polar: piel de lobo ártico, leopardo de las nieves y morsa. Inmunidad a la congelación de la nieve en polvo.
  - Sabana: piel de león y guepardo. Da velocidad.
  - Escamas: cocodrilo, komodo y serpiente. Mejor bajo el agua, más resistente a flechas.
  - Coloso: piel gruesa de elefante y rinoceronte. Mucha defensa, resiste el empuje, pesada.
- **Herramientas y armas:** Hacha de castor (tala más rápido), Caña de nutria (pesca más rápido), Dagas de diente de tiburón (sangrado), Arpón de morsa (se lanza como un tridente), Flechas de pluma de águila (más rápidas).
- **Otros:** Bolsa de canguro (inventario portátil de 9 huecos), Escudo de caparazón de tortuga gigante (muy duradero), Botas de plumas (sin daño de caída), Tinta de pulpo (estandartes y cartas).

## Decisiones de Claude (el usuario aprobó el conjunto sin cambiar nada)

- Incluir los tres domesticables propuestos (capibara, mapache, tucán) además de nutria, suricata y camaleón.
- Hacer los 4 sets de armadura.
- Orden de trabajo por grupos temáticos (p. ej. sabana con su armadura), para que el usuario pruebe cada pieza completa. Esto estaba sin confirmar explícitamente.

## Pasos al ejecutar

1. Pedir "adelante" si no lo ha dicho explícitamente en el chat nuevo.
2. Escribir el plan (`superpowers:writing-plans`) a partir de este documento y ejecutarlo en la misma rama o una nueva (`segunda-tanda`).
3. Verificar con tests de servidor, `runClientGameTest` y capturas; publicar jar en el release `ultima`.
