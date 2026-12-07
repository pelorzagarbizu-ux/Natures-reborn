# active-memory handoff: Mod de animales para Minecraft (Fabric 26.3)

**Handoff #2** · 2026-12-07 · Lineage: #1 (2026-12-07): de la idea a 23 animales completos, compilados, probados y publicados en GitHub Releases; #2 (2026-12-07): segunda tanda (22 animales, presas de castor, domesticación, mesa de curtido, armaduras, herramientas), rediseños pedidos (camaleón, leona, panda en el cuello, iconos y armaduras), y propuesta aceptada de la tercera tanda

## 0. Instructions for Claude (read first)

You are continuing work from a previous chat. That chat is gone; this file is the complete context and the source of truth.

1. Read this whole file before replying.
2. Follow sections 3 (Style), 4 (Hard rules) and 5 (Corrections) in every reply, for the rest of this chat. They override your defaults.
3. Use the values in section 8 exactly. Never round, re-estimate, or "correct" them.
4. Do not suggest anything listed in section 7 (Changed / rejected) again unless the user brings it up.
5. Code word: Start every reply with exactly "Yes Boss!"
6. Your first reply: at most 5 lines covering the goal, the current state, and the next step (section 11). Mention any files from section 13 that were not attached. Ask the questions in section 12 if there are any. End with "Ready to continue with <next step>?" Then wait for the user's go.

## 1. Mission
- **Goal:** mod para Minecraft Java 26.3 con Fabric ("Animales") que añade muchos animales actuales como mobs, muy detallados al estilo Alex's Mobs pero con estilo Minecraft, con objetos, armaduras y herramientas hechos con lo que sueltan.
- **Done looks like:** el usuario instala el `.jar` en Modrinth, los animales aparecen y se comportan bien, y le gusta cómo se ven.
- **Why it matters / context:** proyecto del usuario para las navidades de 2026.

## 2. About the user (as relevant to this work)
- Dice no saber "absolutamente nada" de programar ni de diseño gráfico: Claude hace todo (código, modelos, texturas, iconos); el usuario decide y prueba.
- Juega con la **Modrinth App** en su PC Windows "pcpaul".
- GitHub: `pelorzagarbizu-ux` (conectado a Claude). Le llegan correos de GitHub Actions al móvil cuando falla una compilación.
- Escribe informal, rápido y con erratas; a menudo pide cosas nuevas mientras Claude trabaja.

## 3. Style & communication
- **Language:** español en respuestas, código (nombres, comentarios) y textos del juego (es_es; también en_us).
- **Tone:** cercano, claro, sin tecnicismos.
- **Reply length:** corta; qué se hizo, qué falta, qué decidió Claude por su cuenta.
- **Formatting:** listas, tablas para propuestas de animales, negritas moderadas.
- **Working style:** cuando dice "adelante" o "hazlo", trabajar del tirón sin pedir confirmación; enseñar resultados con imágenes (vistas previas del generador y capturas dentro del juego); avisar de decisiones propias al final. Si dice "todavía no procedas / espera", solo planear y guardar el plan.
- **Avoid:** jerga técnica; diseños pobres o genéricos; parar en cada paso.

## 4. Hard rules (word for word)
1. "animales actuales porfa" (nada extinto ni inventado).
2. "el erizo que se pueda dometicar" (y "si o si un herizo").
3. "que esten muy guays y detallados, pero manteniendo el estilo minecraft,, hazlos estilo alex's mobs" (modelos y texturas originales, sin copiar).
4. "no descuides los deralles, esta bien que generes, animales genericos, pero luego les das sus detalles a cada uno, que es lo que van a soltar, para que servira(esto en un futuro, demomento centrate en los animales), sonidos animaciones propias de cada animal etc..."
5. "Nada olvídalo sigue como antes pls en la nube" (trabajar en la nube y compilar en GitHub, no en su PC).
6. "acelera un poco".
7. "los diseños en general mucho más currados, de ambas cosas, animales y objetos porfa".
8. "las armaduras, y los iconos del inventario, mucho más refinado porfa, con mejor calidad y tal pls".
9. Tercera tanda: "haz la tercera tanda ya, a detalle todo, que esten muy guays".
10. Peces: "multiple variedad de peces de la vida real, pero como normalitos y simples, los peces".

## 5. Corrections log
| # | Claude did | The user wanted |
|---|---|---|
| 1 | Propuso animales extintos o inventados (velociraptor) | Solo animales actuales |
| 2 | Erizo pacífico sin domesticar | Erizo domesticable |
| 3 | Iba despacio con el erizo | "acelera un poco" |
| 4 | Animales genéricos rápidos | Cada uno con botín, sonidos, animaciones y comportamiento propios |
| 5 | Ofreció trabajar en el PC del usuario | Seguir en la nube |
| 6 | Diseños de la segunda tanda correctos pero simples | Mucho más currados, animales y objetos |
| 7 | Camaleón pálido que se teñía del suelo | Más retocado y "que sea como verde" |
| 8 | Panda rojo en el cuello "como mal hecho" | Mejor pose: ahora como bufanda (hecho) |
| 9 | Leona = león sin melena, poco distinta | Versión femenina propia, sin melenas (hecho: textura, silueta y nombre "Leona") |
| 10 | Murciélago de la fruta en la propuesta de la tercera tanda | Sustituirlo → jaguar ("el jaguar bien") |
| 11 | Iconos y armaduras v2 | Mucho más refinados y de mejor calidad (hecho v3; queda pendiente si le gustan) |

## 6. Decisions
| Decision | Why |
|---|---|
| Fabric 26.3, animaciones propias sin GeckoLib | menos dependencias |
| Compilar, probar y capturar en GitHub Actions | la nube no llega a Fabric/Mojang |
| Generador Python (`tools/gen`) para modelos, texturas, iconos, recetas, idiomas | rapidez con detalle |
| Castor opción C: presas ya generadas que los castores cuidan, + comando | elegido por el usuario |
| Domesticables: nutria (pescado crudo), suricata y camaleón (grillo), capibara (sandía), mapache (huevo), tucán (bayas dulces/brillantes), pingüino macaroni (salmón), panda rojo (bambú) | usuario + propuestas aceptadas |
| Panda rojo en el cuello y tucán en el hombro: agacharse + clic con mano vacía; agacharse otra vez para bajar | petición del usuario |
| 4 armaduras (polar, sabana, escamas, coloso) + botas de plumas | aceptado |
| Comedero (opcional) no se hizo | decisión de Claude |

## 7. Changed / rejected
- Velociraptor y similares → solo animales actuales
- Compilar en el PC → en la nube
- ❌ GeckoLib; ❌ MCreator
- Montar animales encima del jugador (startRiding) → seguimiento propio por cuello/hombro (Minecraft no deja montar nada sobre un jugador)
- `FollowOwnerGoal` vanilla → `SeguirDuenoGoal` propio (el vanilla falla con anfibios: "Unsupported mob type")
- Presas en el generador de mundo (feature) → al generarse un chunk de río (`CHUNK_GENERATE`, 1/14) porque 26.3 cambió los features
- Botín programático de grillo/gusano → evento al romper hierba/tierra (el sistema de botín cambió)
- Murciélago de la fruta (tercera tanda) → jaguar
- Comando "pequeña" → "pequena" (los comandos no admiten ñ)

## 8. Data & facts (exact)
- Versiones: Minecraft 26.3, Fabric Loader 0.20.1, Fabric API 0.169.0+26.3, Loom 1.19-SNAPSHOT, Gradle 9.8.2, Java 25.
- mod id `animales`; paquete `es.animales`; versión 1.0.0; jar `animales-1.0.0.jar`.
- Descarga: https://github.com/pelorzagarbizu-ux/mod-animales/releases/tag/ultima (se actualiza con cada subida que compila).
- Pruebas: 19 de servidor en verde (`ErizoTests` 8, `AnimalesTests` 5, `SegundaTandaTests` 6).
- Primera tanda (23): erizo, jabali, tigre, nutria, flamenco, koala, canguro, jirafa, ardilla, foca, tortuga_gigante, bisonte, hipopotamo, tejon, alce, aguila, mofeta, oso_pardo, leopardo_nieves, serpiente, lobo_artico, calamar_gigante, komodo.
- Segunda tanda (22):

| id | Carácter | Lo propio |
|---|---|---|
| castor | neutral, anfibio | madriguera + presa, repara y roe de noche, duerme de día, coletazo de alarma |
| leon | agresivo, manada | ruge; macho 1/3 con melena; leona textura `leon_1`, más esbelta, nombre "Leona" |
| cebra | pacífica | 3 texturas (`cebra`, `cebra_1`, `cebra_2`), huye en manada, coz |
| elefante | neutral | ducha con la trompa, barrito, lanza por los aires |
| rinoceronte | neutral | escarba y carga en línea recta |
| guepardo | agresivo de día | esprint 120 ticks y agotado 200 |
| suricata | pacífica, domesticable | centinela; domesticada: brillo a monstruos a 16 bloques |
| escorpion | agresivo | se entierra en arena, veneno |
| gorila | neutral | se golpea el pecho, come sentado |
| perezoso | pacífico | trepa y cuelga boca abajo de las hojas |
| tucan | pacífico, vuela, domesticable | hombro |
| camaleon | pacífico, domesticable | verde; matiza color al suelo (mezcla 40 %); da Camuflaje (visibilidad ×0.4) |
| cocodrilo | agresivo, anfibio | embosca desde el agua, giro mortal |
| capibara | pacífica, anfibia, domesticable | animales pequeños se le suben |
| ornitorrinco | neutral, anfibio | espolón venenoso |
| tiburon | agresivo, acuático | huele heridos |
| pulpo | neutral, acuático | camuflaje y tinta que ciega |
| pinguino | pacífico | se desliza sobre la tripa en hielo/nieve |
| morsa | neutral | colonias, siesta |
| mapache | neutral, domesticable | lava comida; domesticado trae objetos |
| pinguino_macaroni | pacífico, domesticable | Gracia del delfín, avisa de peligros |
| panda_rojo | pacífico, domesticable | cuello (pose bufanda) |

- Objetos: mesa_curtido (piel cruda → curtida; agachado curte el montón), pieles curtidas polar/sabana/escamas/gruesa, armaduras `casco_/peto_/pantalon_/botas_` + `polar|sabana|escamas|coloso`, `botas_plumas`, `hacha_castor`, `cana_nutria`, `daga_tiburon` (Sangrado), `arpon_morsa` (tridente), `flecha_aguila`, `bolsa_canguro` (9 huecos), `escudo_caparazon`, `tinta_pulpo`, `grillo` (1/16 al romper hierba), `gusano` (1/12 con pala, 1/30 sin), carnes asadas, `pescado_ahumado`.
- Comando: `/animales presa [pequena|media|grande]`, `/animales presa deshacer` (operadores).

## 9. People, terms & names
- **People:** usuario (GitHub `pelorzagarbizu-ux`, PC "pcpaul").
- **Terms:** "la nube" = sesión de Claude + GitHub Actions; "tanda" = grupo de animales; "estilo alex's mobs" = mucho detalle y vida.
- **Names in use:**
  - Repo `pelorzagarbizu-ux/mod-animales`; rama de trabajo `segunda-tanda` (sale de `primera-tanda`; nada fusionado en la principal).
  - `.github/workflows/build.yml` (compila, pruebas, publica, capturas; `concurrency` cancela la anterior), `investigar.yml` (consulta la API real: `lista`, `firmas`, `campos`, `fuente` en `tools/investigar.txt`).
  - Generador: `tools/gen/generar.py`, `modelo.py` (incluye sombreado `volumen`), `pintura.py`, `pinceles2.py`, `comun.py`, `datos.py`, `recursos.py`, `extras.py` (armaduras puestas, mesa, flecha, efectos, recetas, etiquetas, textos), `iconos.py` (iconos v3), `plantillas2.py`, `animales/<id>.py`.
  - Java: `AnimalBase` (TamableAnimal; domesticación, variantes, tinte, subir al dueño), `ai/SeguirDuenoGoal`, `ai/AccionQuietaGoal`, `Util`, `ModEntities`, `ModItems`, `ModBlocks`, `ModEffects`, `ModEventos`, `presa/PresaCastor`, `presa/PresaComando`, `block/MesaCurtido`, `item/*`, `mixin/LivingEntityMixin`; cliente `AnimalesClient`, `render/AnimalRenderer`, `model/*Model`, `model/capas/*Layer` (generados).
  - Pruebas: `src/gametest/java/es/animales/test/{ErizoTests,AnimalesTests,SegundaTandaTests,CapturasTest}.java`; registrar clases nuevas en `src/gametest/resources/fabric.mod.json`.
  - Script `/home/claude/sacar_capturas.sh <run_id>` (espera la compilación y decodifica las capturas del registro a `/home/claude/capturas`).

## 10. Work state
| Item | Status | Version / location | Notes |
|---|---|---|---|
| Primera tanda (23) | terminada | rama `segunda-tanda` | — |
| Segunda tanda (22 + sistemas) | terminada | rama `segunda-tanda`, commit d81009a o posterior | compila, 19 pruebas, capturas revisadas |
| Iconos v3 y armaduras con relieve | hecho | `tools/gen/iconos.py`, `extras.py` | enviado; falta saber si le gusta |
| Camaleón verde, leona, panda bufanda | hecho | — | enviado |
| README | actualizado | `README.md` | incluye segunda tanda |
| Propuesta tercera tanda | aprobada, sin empezar | `docs/superpowers/specs/2026-12-07-tercera-tanda-design.md` | el usuario ya dijo "haz la tercera tanda ya" |
| Fusionar en la rama principal | no hecho | — | nunca respondido |

Avisos técnicos:
- `gh` sin GraphQL ni artefactos; capturas en base64 entre `CAPTURA_INICIO`/`CAPTURA_FIN`.
- No usar `gh workflow run` si el push ya lanza compilación (chocaban al publicar).
- En comandos de capturas, el servidor ejecuta en el spawn: usar `execute positioned X Y Z run ...`.
- El jugador de prueba no recalcula atributos: comprobar componentes del objeto.
- Pendientes menores: estados del koala/nutria/tortuga no se guardan; aparición natural por biomas sin comprobar jugando; el usuario aún no ha jugado con el jar.

## 11. Next steps
1. **Next action:** hacer la tercera tanda completa y a detalle: lince ibérico, reno, hiena, pavo real (domesticable), búho real, armadillo gigante (u oso hormiguero), oso polar, jaguar, avestruz (montable), manta raya; y peces sencillos: atún, sardina, caballa, pez espada, pez luna, pez león, pez payaso, mero, trucha, carpa, lucio, perca, siluro, piraña (bancos, pescables, en cubo, algunos comestibles). Mismo flujo: Python → Java → GitHub → capturas → enseñar imágenes.
2. Preguntar si le gustan los iconos y armaduras v3.
3. Si lo pide, fusionar en la rama principal.

## 12. Open questions ⚠️
- ¿Armadillo gigante o oso hormiguero? (Minecraft ya tiene un armadillo pequeño)
- ¿Le convencen los iconos y armaduras v3?

## 13. Re-attach checklist
- [ ] `handoff-mod-animales.md`: este archivo.
- [ ] Opcional: `segunda_tanda_modelos.jpg`, `armaduras_en_el_juego.jpg`, `iconos_inventario.png` (como referencia visual). El código está en GitHub.

---
<sub>Audit: 13/13 sections · 10 rules · 11 corrections · 60 data points · secrets removed: none found · generated by active-memory</sub>
