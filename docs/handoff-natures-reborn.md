# active-memory handoff: Nature's Reborn — mod de animales para Minecraft (Fabric 26.3)

**Handoff #4** · 2026-12-17 · Lineage: #1 (2026-12-07): de la idea a 23 animales completos, compilados, probados y publicados; #2 (2026-12-07): segunda tanda, domesticación, mesa de curtido, armaduras, herramientas y propuesta de la tercera; #3 (2026-12-09): tercera y cuarta tandas (135 animales/peces), naturalista, iconos del usuario, todo en `main`, investigación de Modrinth y primera ronda de mejora de diseño; #4 (2026-12-10→17): repaso visual de las 4 tandas, plan de expansión de cuevas (32 animales, sin construir), nombre nuevo "Nature's Reborn", material para Modrinth, auditoría completa, fuera el canguro, animaciones nuevas para todos, vuelo de aves, ataque de osos, tamaños, pestaña propia en el creativo, iconos nuevos 16x16, armaduras con piezas 3D

## 0. Instructions for Claude (read first)

You are continuing work from a previous chat. That chat is gone; this file is the complete context and the source of truth.

1. Read this whole file before replying.
2. Follow sections 3 (Style), 4 (Hard rules) and 5 (Corrections) in every reply, for the rest of this chat. They override your defaults.
3. Use the values in section 8 exactly. Never round, re-estimate, or "correct" them.
4. Do not suggest anything listed in section 7 (Changed / rejected) again unless the user brings it up.
5. Code word: Start every reply with exactly "Yes Boss!"
6. Your first reply: at most 5 lines covering the goal, the current state, and the next step (section 11). Mention any files from section 13 that were not attached. Ask the questions in section 12 if there are any. End with "Ready to continue with <next step>?" Then wait for the user's go.

## 1. Mission
- **Goal:** mod "Nature's Reborn" (id interno `animales`) para Minecraft Java 26.3 con Fabric: muchos animales reales, muy detallados al estilo Alex's Mobs pero con estilo Minecraft, con objetos, armaduras y herramientas hechos con lo que sueltan.
- **Done looks like:** "mi objetivo con el mod, es que se vea un mod que esta hecho con cariño, y que este gecho hasta el más minimo detalle." El usuario lo instala (Modrinth App), los animales se ven y se comportan bien y le gusta cómo se ven.
- **Petición activa:** variedad y animaciones propias para cada animal, investigando cada especie, **uno a uno**.
- **Contexto:** proyecto del usuario para las navidades de 2026.

## 2. About the user (as relevant to this work)
- Se llama Paul. Dice no saber "absolutamente nada" de programar ni de diseño gráfico: Claude hace todo; el usuario decide y prueba.
- Juega con la **Modrinth App** en su PC Windows "pcpaul". Zona horaria Europa/Madrid.
- GitHub: `pelorzagarbizu-ux` (conectado).
- Escribe informal, rápido y con erratas; a menudo pide cosas nuevas mientras Claude trabaja.
- **Ya ha probado el `.jar`** (antes del 2026-12-17): dijo que el vuelo de las aves parecía falso, armaduras e iconos no le gustaban, el bisonte era muy pequeño. Sus comentarios son la fuente principal para retocar.

## 3. Style & communication
- **Language:** español en respuestas, código (nombres, comentarios) y textos del juego (es_es; también en_us, ya completo).
- **Tone:** cercano, claro, sin tecnicismos.
- **Reply length:** corta; qué se hizo, qué falta, y las decisiones propias de Claude al final ("Decisiones mías").
- **Formatting:** listas y negritas moderadas; lee en el móvil.
- **Working style:** con "adelante", "hazlo", "continua", "sigue" o "ready", trabajar del tirón sin pedir confirmación; con "espera / todavía no", solo planear. Enseñar resultados con imágenes de la vista previa local (no capturas del juego). Antes de trabajos caros y ambiguos, preguntar con opciones (AskUserQuestion).
- **Avoid:** jerga técnica; diseños pobres o genéricos; parar en cada paso; enseñar capturas in game; animaciones genéricas iguales para todos.

## 4. Hard rules (word for word)
1. "animales actuales porfa" (nada extinto ni inventado).
2. "el erizo que se pueda dometicar" (y "si o si un herizo").
3. "que esten muy guays y detallados, pero manteniendo el estilo minecraft,, hazlos estilo alex's mobs" (modelos y texturas originales, sin copiar).
4. "no descuides los deralles, esta bien que generes, animales genericos, pero luego les das sus detalles a cada uno, que es lo que van a soltar, para que servira(esto en un futuro, demomento centrate en los animales), sonidos animaciones propias de cada animal etc..."
5. "Nada olvídalo sigue como antes pls en la nube" (trabajar en la nube y compilar en GitHub, no en su PC).
6. "acelera un poco".
7. "los diseños en general mucho más currados, de ambas cosas, animales y objetos porfa".
8. "las armaduras, y los iconos del inventario, mucho más refinado porfa, con mejor calidad y tal pls".
9. Peces: "multiple variedad de peces de la vida real, pero como normalitos y simples, los peces". Sobre su forma: "creo q los peces estan bastante bien".
10. Biomas: "elimina lo de los biomas y tal" (fuera del alcance).
11. "y de ahora en adelante las capturas in game no son necesarias".
12. "el diseño general de todo mejoralo" → "Todo, por tandas".
13. Ojos: "en el bisonte los 2 osos y el koala prefiero los ojos alante porfa"; "pero más bonitos, y de los de arriba, hay varios animales, a los que no se les ven los ojos".
14. "y la anaconda que sea muy larga". Lémur: cola "curvada".
15. "cambiale el nombre a natures reborn o algo asi".
16. "el canguro eliminalo" (y su piel y bolsa también: respuesta "Quitarlas también").
17. "las animaciones de las aves al volar y tal, eso fallaba cuando lo probe, parecia muy falso".
18. "crear un propio menu con los objetos".
19. Iconos: "un rediseño de los icono, porq los otros no me gustan nada" → rehacer **todos** (también los dibujados por él, huevos, cubos, armaduras y herramientas), estilo "Como Minecraft" 16x16.
20. "el tamaño del bisonte es super pequeño".
21. "las animaciones de caminar y tal de los animales hay que mejorarlas tmb y añadirles muchas más a todos, que se les mueva la cabeza por ejemlo, etc, ademas de animaciones de ataques, por ejemplo en los osos, que el oso se ponga depie".
22. "las armaduras mucho mas detallados, sobretodo los cascos, que no parezca una capucha, que tenga variedad de formas".
23. "mi objetivo con el mod, es que se vea un mod que esta hecho con cariño, y que este gecho hasta el más minimo detalle."
24. "variedad, y osea, quiero que busques info sobre cada animal, y quiero que añadas las animaciones y variedad, etc".
25. "las animaciones y tal hazlas uno a uno".

## 5. Corrections log
| # | Claude did | The user wanted |
|---|---|---|
| 1 | Propuso animales extintos o inventados (velociraptor) | Solo animales actuales |
| 2 | Erizo pacífico sin domesticar | Erizo domesticable |
| 3 | Iba despacio con el erizo | "acelera un poco" |
| 4 | Animales genéricos rápidos | Cada uno con botín, sonidos, animaciones y comportamiento propios |
| 5 | Ofreció trabajar en el PC del usuario | Seguir en la nube |
| 6 | Diseños de la segunda tanda simples | Mucho más currados |
| 7 | Camaleón pálido | Más retocado y verde (hecho) |
| 8 | Panda rojo en el cuello "como mal hecho" | Pose de bufanda (hecho) |
| 9 | Leona = león sin melena | Versión femenina propia (hecho) |
| 10 | Murciélago de la fruta en la propuesta | Jaguar (hecho) |
| 11 | Iconos generados por Claude (tanda 2) | Usar los dibujados por el usuario (hecho en #3); **después (#4) pidió rehacer todos al estilo Minecraft** (hecho) |
| 12 | Capturas in game tras cada cambio | Ya no se enseñan; revisar con vista previa local |
| 13 | Ojos laterales en koala, osos y bisonte | Ojos al frente, grandes y bonitos (hecho) |
| 14 | Animales con ojos casi invisibles | Ojos visibles (hecho en 12 + 11 animales más en #4) |
| 15 | Anaconda fina y corta | Gruesa y "muy larga" (hecho: 16 tramos) |
| 16 | Cola del lémur recta hacia arriba | Curvada (hecho) |
| 17 | Vuelo de aves mecánico | Natural (hecho en #4, sin confirmar por él) |
| 18 | Armaduras de patrón plano | Detalladas, cascos con formas variadas (hecho: piezas 3D) |
| 19 | Bisonte de 1,6 bloques | Más grande (hecho: ×1,4) |
| 20 | Gestos/animaciones comunes para todos | Animaciones propias, investigadas, **uno a uno** (pendiente) |

## 6. Decisions
| Decision | Why |
|---|---|
| Fabric 26.3, animaciones propias sin GeckoLib | menos dependencias |
| Compilar, probar y publicar en GitHub Actions (`ultima`) | la nube no llega a Fabric/Mojang |
| Generador Python (`tools/gen`) para modelos, texturas, iconos, recetas, idiomas | rapidez con detalle |
| Nombre visible "Nature's Reborn"; id interno `animales` sin cambiar | no romper mundos guardados |
| Canguro eliminado con su piel, bolsa, receta, huevo y ficha | usuario |
| Orden elegido: animaciones primero, luego tamaños, armaduras, menú, iconos | usuario ("Animaciones primero") |
| Iconos: todos rehechos 16x16 estilo Minecraft con `iconos16.py`; los dibujos del usuario se guardan pero no se usan | usuario |
| Armaduras con dibujante propio (Fabric `ArmorRenderer`) y piezas 3D | "que no parezca una capucha" |
| Pestaña propia en el creativo; huevos también en la pestaña de huevos de Minecraft | usuario + decisión de Claude |
| Modrinth: subir como **no listado** con aviso "Contains AI-generated content" (sin imágenes de IA en la página) | normas de Modrinth; el usuario quiso preparar la subida |
| Expansión de cuevas: 32 animales planeados (sección 8), sin construir | usuario ("juntame todos los de las cuevas") |

## 7. Changed / rejected
- Biomas → eliminados del alcance.
- Grabar animales en movimiento → cancelado.
- Capturas in game para enseñar → descartadas (sí se pueden usar capturas de CI solo para revisión interna, como se hizo con las armaduras).
- Iconos del usuario (64x64) con prioridad → todos rehechos al estilo Minecraft 16x16.
- Nombre "Animales" → "Nature's Reborn". Repo `mod-animales` → renombrado por el usuario a `Natures-reborn`.
- Canguro → eliminado (no volver a proponerlo).
- Armaduras de textura plana → modelo con piezas 3D.
- Prompt para generar el icono de Modrinth con IA → rechazado por Claude (Modrinth prohíbe imágenes de IA); alternativa: dibujo propio o captura real.
- ❌ Rehacer a mano cada animal de la primera tanda con los moldes nuevos (se perdían marcas propias).
- ❌ Cambiar la forma de los peces (el usuario los ve bien).

## 8. Data & facts (exact)
| Dato | Valor |
|---|---|
| Minecraft / Fabric | Java 26.3; Fabric Loader 0.20.1; Fabric API 0.169.0+26.3 (fabric-rendering-v1 27.3.4+12f409e25d); Loom 1.19-SNAPSHOT; Gradle 9.8.2; Java 25 |
| Mod | id `animales`, paquete `es.animales`, nombre visible "Nature's Reborn", jar `animales-1.0.0.jar` |
| Repo | `pelorzagarbizu-ux/Natures-reborn` (público); clon en `/home/claude/mod-animales` con `origin` = `https://github.com/pelorzagarbizu-ux/Natures-reborn` |
| Ramas | `main` y `tercera-tanda` en `60112b8`; también `primera-tanda`, `segunda-tanda`; temporales `sondeo` y `revision-armaduras` (no se pudieron borrar: HTTP 403; el usuario puede borrarlas) |
| Release | `ultima` → `animales-1.0.0.jar` (2026-12-17) |
| Cantidad | 134 = 94 animales + 40 peces; 171 objetos; 305 iconos |
| Pruebas | 37 pruebas de servidor + prueba de cliente (carga modelos); lote `armaduras` en `CapturasTest` con `CAPTURAS_LOTE=armaduras` |
| Commits | terminan con `Co-Authored-By: Claude Opus 5.5 <noreply@anthropic.com>` y `Claude-Session: https://claude.ai/code/session_01KY6YmC7bV1Wm5tKgx6PFtC`; autor `-c user.name="Claude" -c user.email="noreply@anthropic.com"` |
| Subir | trabajar en `tercera-tanda`: `git -c push.negotiate=true push -q origin tercera-tanda`; esperar CI en verde; luego `git push origin tercera-tanda:main` |
| Esperar CI | `gh run list` falla por el renombrado: usar `gh api "repos/pelorzagarbizu-ux/Natures-reborn/actions/runs?head_sha=SHA&per_page=1"` y `.../actions/runs/ID` (script `/home/claude/esperar_ci.sh SHA`, puede haberse perdido) |
| Generar | `PYTHONHASHSEED=0 python3 tools/gen/generar.py [ids]` (modelos + `build/preview/<id>_grande.png`); `PYTHONHASHSEED=0 python3 tools/gen/recursos.py` (idiomas, botín, iconos, armaduras); `python3 tools/gen/cuaderno.py` |
| Comprobar | `python3 tools/gen/verificar_java.py` → "con problemas 0"; auditoría `/home/claude/auditar.py .` (puede haberse perdido; 17-18 avisos son falsos positivos conocidos) |
| Licencia | MIT (decidido por el usuario el 2026-12-21); `LICENSE` en la raíz y `fabric.mod.json` actualizado |
| Modrinth (normas desde 2026-08-13) | aviso de IA obligatorio; imágenes de IA prohibidas en la página; proyectos casi enteramente por IA solo "no listados"; licencia igual que en GitHub; slug propuesto `natures-reborn`; dependencia obligatoria: Fabric API; entorno cliente y servidor |
| Tamaños aplicados (factor de escala) | bisonte 1.4, bufalo 1.25, cocodrilo 1.25, elefante 1.35, hipopotamo 1.4, jirafa 1.35, oso_pardo 1.25, oso_polar 1.25, rinoceronte 1.35, yak 1.3, morsa 1.3, orca 1.2, tiburon 1.3, alce 1.15, leon 1.1, gorila 1.1, lince 0.8, caracal 0.85 |

**Expansión de cuevas planeada (32, sin construir; hacer en 3 partes: mamíferos y lagartos → anfibios y agua → murciélagos, aves y bichos):**
- Murciélagos (4): herradura grande, vampiro común, pescador, orejudo.
- Aves (2): guácharo, salangana.
- Anfibios (6): olm, salamandra de cueva, salamandra gigante china, cecilia, rana de cueva, sapo partero.
- Agua (2): pez ciego de cueva, gamba ciega.
- Bichos (3): araña de cueva, grillo de cueva, ciempiés gigante.
- Lagartos y reptiles (7): geco leopardo, geco tokay, geco de cueva, chuckwalla, monstruo de Gila, varano de roca, culebra de cuevas.
- Mamíferos (8): topo de nariz estrellada, rata topo desnuda, armadillo, oso negro, leopardo, cerdo hormiguero, rata de monte, musaraña de cueva.
- Domesticables (7): murciélago de herradura, armadillo, rata topo desnuda, geco leopardo, cerdo hormiguero, olm, sapo partero.
- Extras: aldeano Espeleólogo (linterna como puesto); guano, nidos de salangana, seda de cueva, quitina de ciempiés, cuero escamoso, colmillos de gila; armadura de quitina, armadura ligera de lagarto, linterna de seda, flechas de gila. Aparición por oscuridad y bajo tierra, sin biomas nuevos.

## 9. People, terms & names
- **People:** Paul (el usuario: decide y prueba).
- **Terms:** tanda = lote de animales; "capturas in game" = imágenes del juego tomadas por CI; Naturalista = aldeano nuevo; `ultima` = versión en GitHub Releases; "uno a uno" = cada animal investigado y animado por separado.
- **Herramientas del generador (tools/gen):**
  - `volumen.py`, `ojos_bonitos.py` (`OJOS = dict(modo='lado'|'frente', iris, desde, fila, brillo=True)`), `comun.py`, `molde4.py` (ojos grandes con brillo en pelajes oscuros), `peces_base.py`, `tercera.py` (`PECES_EN`, `LARGO_REAL`), `cuaderno.py` + `cuaderno_en.py` (fichas traducibles `animales.cuaderno.<id>.<campo>`).
  - `iconos16.py`: plantillas 16x16 a mano (HUEVO con `MOTAS`, CUBO, PEZ por forma, FILETE, PIEL, PLUMA, armaduras, herramientas…); `recursos.py` lo usa para todos los iconos y huevos.
  - `armaduras2.py` (texturas base 64x32) + `armaduras3d.py` (piezas 3D, textura exterior 128x64, escribe `src/client/.../render/ArmadurasModelos.java`); `ArmaduraRenderer.java` hecho a mano.
- **Java clave:** `client/model/AnimalModel.java` (vida común: respiración, golpe, gestos en reposo, `andar()` con cabeceo y galope, `volar()`, `ataqueComun` 1 mordisco / 2 coz / 3 cabezazo); `render/AnimalRenderState` (`semilla`, `velY`, `velH`, `enSuelo`, `golpe`); `ModItems.PESTANA` (pestaña creativa); `AnimalesClient` registra renderers con `animal(tipo, id, capa, modelo, sombra, escala, conCria)`.
- **API de render 26.3 (de un sondeo con javap):** `ArmorRenderer.render(PoseStack, SubmitNodeCollector, ItemStack, HumanoidRenderState, EquipmentSlot, int, HumanoidModel<HumanoidRenderState>)`; `ArmorRenderer.submitTransformCopyingModel(...)`; `RenderTypes.armorCutoutNoCull(Identifier)`; `RenderLayer.submit(PoseStack, SubmitNodeCollector, int, S, float, float)`. Para dudas de API, lanzar un sondeo con `javap` en una rama temporal de CI.

## 10. Work state
| Item | Status | Version / location | Notes |
|---|---|---|---|
| 134 animales/peces | jugables | `main` @ `60112b8` | repasados visualmente; formas de peces sin tocar a propósito |
| Textos es/en | completos | `assets/animales/lang` | peces en inglés, cuaderno traducible, huevos "Huevo generador de…" |
| Animaciones comunes + vuelo + osos de pie + ataques comunes | hechas, sin confirmar por el usuario | `AnimalModel.java` y modelos | ahora toca hacerlas **propias, uno a uno** |
| Tamaños | ajustados (sección 8) | `AnimalesClient`, `ModEntities` | revisar con el usuario |
| Pestaña creativa | hecha | `ModItems.init()` | |
| Iconos 16x16 | hechos (305) | `iconos16.py` | |
| Armaduras 3D | hechas y comprobadas en el juego (CI) | `armaduras3d.py`, `ArmaduraRenderer` | pantalones sin piezas extra a propósito |
| Material Modrinth | borrador | `/home/claude/Modrinth descripcion y pasos.md` (fuera del repo; puede haberse perdido) | falta licencia; icono y galería con capturas reales o dibujo suyo |
| Expansión de cuevas | solo plan | sección 8 | |
| Variedad por animal (variantes de pelaje, macho/hembra) | no empezado | — | siguiente gran trabajo |

## 11. Next steps
1. **Next action:** erizo, el primero "uno a uno": buscar información real (WebSearch) y añadir variantes (erizo europeo pardo, pigmeo africano blanquecino, uno más oscuro) que se guarden y sincronicen por animal, más animaciones propias (olfatear moviendo el hocico, escarbar buscando gusanos, untarse saliva en las púas, resoplar con las púas erizadas si lo molestan, dormir hecho bola). Comprobar con `verificar_java.py`, vista previa y CI antes de subir.
2. Seguir animal por animal con el mismo método (investigar → variantes reales → 2-4 animaciones propias → ataque propio si ataca), por tandas: mamíferos grandes, felinos y cánidos, aves, reptiles y anfibios, agua, pequeños.
3. Pendientes cuando el usuario quiera: licencia (MIT propuesta) y subida a Modrinth; expansión de cuevas.

## 12. Open questions ⚠️
- Licencia: resuelta, MIT.
- ¿Cómo ve en el juego las animaciones nuevas, el vuelo, los tamaños y las armaduras 3D?

## 13. Re-attach checklist
Nothing to attach. Todo está en el repositorio `pelorzagarbizu-ux/Natures-reborn` (rama `main`), incluido este archivo en `docs/handoff-natures-reborn.md`. Si el clon `/home/claude/mod-animales` no existe, clonarlo con la herramienta de repositorios.

---
<sub>Audit: 13/13 sections · 25 rules · 20 corrections · 30 data points · secrets removed: none found · generated by active-memory</sub>

## Aspecto de los animales (22-12-2026)
Paul descartó el "estilo limpio" automático y una versión con pelo muy detallado. Estilo pedido: sobre todo como Naturalist (sencillo y limpio),
con algo más de detalle tipo Alex's Mobs, sin copiar modelos. Se rehacen en grupos de 10, a mano, y no se publica un grupo sin su visto bueno.
Taller: tools/gen/escultor.py (motor) y animales/sencillo.py (piezas comunes); los animales nuevos llevan HD = True y no pasan por detalle_hd ni volumen.
Grupo 1: león, tigre, leopardo de las nieves, lobo ibérico, oso pardo, ciervo, elefante, jirafa, cebra y panda rojo.
Se conservan: reno al 20% más grande y colmillos pequeños del hipopótamo.
Grupo 1: Paul dio la forma por perfecta y pidió texturas un poco más detalladas (hecho en sencillo.capa: mechones, cuero, dientes).

### Pendiente
- [ ] Rehacer TODAS las animaciones de cada animal junto con su modelo (pedido por Paul el 22-12-2026). Hecho el grupo 1 completo:
  acciones propias, especiales, ataque, gestos, reposo, nado, acecho y sentado, por fotogramas clave con los pies clavados.
  - tools/gen/movimientos.py: una clase por animal (Ak acción k, Ek especial k, Gk gesto k...). animador.py es el motor de posturas.
  - exportar_animaciones.py (lo llama generar.py) escribe assets/animales/animaciones/<id>.bin; en el juego lo leen Movimientos.java y AnimadoModel.java.
  - Andar y correr: Paso.java / pasos.py. Patas: muslo, shin (caña) y foot (pie), las crea sencillo.articular.
  - Animal nuevo: clase en movimientos.ANIMALES, línea en Paso.TODOS y pasos.PASO, y su XModel extiende AnimadoModel.
- [ ] Seguir rehaciendo los animales en grupos de 10 con este mismo estilo.

## Sonidos propios (23-12-2026)
- Paul quiere sonidos de animales de verdad en todos los grupos: buscar, descargar, recortar y anadir al hacer cada grupo.
- `tools/sonidos/recortes.py` (que trozo usa cada animal), `fuentes.json` (origen, autor, licencia) y `hacer.py /carpeta/originales [ids]`, que escribe los .ogg, `sounds.json`, `ListaSonidos.java` y `CREDITOS_SONIDOS.md` (tambien dentro del jar).
- Java: `ModSonidos` y los ganchos en `AnimalBase` (voz, grito, dano, muerte, bajo). Las voces prestadas de Minecraft que usan las acciones se cambian solas por las propias.
- Solo licencias libres (dominio publico, CC0, CC BY; CC BY-SA con aviso). Fuentes que permiten programas: iNaturalist, Wikimedia Commons (despacio, limita las descargas), SoundBible (pausa de 2 s), PLOS ONE, parques nacionales de EE. UU. No usar Freesound, OpenGameArt ni Openverse: sus normas lo prohiben.
- Sin grabacion propia y con la de un pariente cambiada de tono: tigre (rugido), leopardo de las nieves, panda rojo, jaguar, oso polar, reno, rinoceronte.

## Grupo 2 (publicado)
guepardo, jaguar, lince, oso_polar, lobo_artico, reno, alce, rinoceronte, hipopotamo, mapache. `Vk` en movimientos.py = estado propio k (valor[k]).

## Grupos 3 y 4 (publicados en `main` el 23-12-2026)
- Grupo 3: jabali (crias rayadas), bisonte, hiena, leopardo, puma, oso_negro, capibara, castor, nutria, koala.
- Grupo 4: tejon, lobo_crin, nu, bufalo, gacela, tapir, okapi, mofeta, suricata, gorila (sus brazos son `right/left_front_leg`; el codo dobla con angulo negativo).
- Con sonido de un pariente cambiado de tono: leopardo, oso_negro, parte del castor; bufalo (bisonte y nu), gacela (nu y alce), tapir (nutria), okapi (ciervo, nu y alce),
  mofeta (mapache y tejon), suricata (nutria, mapache y chimpance), gorila (chimpance y oso), parte del tejon (mapache).
- Paul (23-12-2026): los modelos son SOLO el animal: sin pez en la nutria ni garcilla en el bufalo (quitados). Ojos de la capibara: tipo 'sereno' (parpado caido).

## Grupos 5 y 6 (publicados en `main` el 23-12-2026)
- Grupo 5: orangutan (sin hoja: se tapa con las manos cuando llueve), chimpance, gibon, mandril, lemur, cabra_montes, yak (alforjas solo con cofre), caracal, serval, fenec.
- Grupo 6: perro_salvaje, coati, huron, tejon_miel, demonio_tasmania, wombat, marmota, liebre_artica, ardilla, numbat.
- `Simio` en movimientos.py: posturas del gorila ajustadas a otros monos. `ovillo()`: dormir enroscado.
- Con voz de un pariente (sin grabacion propia libre): orangutan, mandril (papion), lemur, yak, caracal, serval, fenec (zorro), perro_salvaje, huron (turon americano), tejon_miel, demonio_tasmania, wombat, liebre_artica, numbat.

## Grupos 7, 8 y 9 (publicados en `main` el 23-12-2026)
- Grupo 7: perezoso (V1 colgado boca abajo), oso_hormiguero, pangolin (V1 bola), puercoespin, equidna (el huevo que llevaba se ha quitado), ornitorrinco, cerdo_hormiguero, rata_monte, rata_topo_desnuda, topo_nariz_estrellada (la estrella se mueve en su modelo Java).
- Grupo 8: tortuga_gigante, komodo, cocodrilo, camaleon, iguana_marina, varano_roca, monstruo_gila, chuckwalla, geco_leopardo, geco_tokay.
- Grupo 9: geco_cueva, salamandra_china, salamandra_cueva, olm, sapo_partero (sin huevos en las patas), rana_cueva, musarana_cueva, foca, leon_marino, morsa.
- `tools/gen/animales/reptil.py`: escamas, manchas, ojos salientes y patas abiertas. `Reptil`, `Lagarto`, `Rana` y `Foca` en movimientos.py. `ReptilModel.java`: el cuerpo se dobla en S al andar y saca la lengua.
- Grabacion propia: oso_hormiguero (olfateo), puercoespin (americano), cocodrilo (aligator), geco_tokay, sapo_partero, rana_cueva (otra rana), foca, leon_marino. El resto, de parientes o parecidos:
  bufido de aligator en lagartos, pangolin y equidna; cobaya en ratas, topo, musarana, perezoso y ornitorrinco; elefante marino en la morsa; sapo de vientre de fuego en las salamandras y el olm (no hay salamandras libres; OJO: buscar 'Caudata' en iNaturalist devuelve un pajaro, comprobar siempre el `titulo`); otra tortuga en la gigante.
- OJO: hasta el 23-12-2026 cualquier rama subida (tambien `aves`) republicaba la descarga `ultima`; ahora solo publica `main`.

## Grupo 10 (publicado en `main` el 23-12-2026)
- flamenco, avestruz, kiwi, casuario, pavo_real (variante 1 = hembra, sin cola larga), pinguino, pinguino_macaroni, cisne, ciguena, pelicano.
- `tools/gen/animales/ave.py`: alas de dos tramos y patas de ave. En movimientos.py: `Ave`, `Zancuda`, `Corredora`, `Pinguino`, `PavoReal`. `Paso.moverAve`: andar a dos patas (se usa si el modelo no tiene patas delanteras).
- `AnimalBase.llamar("voz", volumen)`: suena con la voz grabada sin pisar la anterior (como mucho una cada 30 ticks).
- Voz propia: flamenco, kiwi, casuario, pavo_real, pinguino (emperador y rey), cisne (cantor y trompetero), ciguena (crotoreo) y pelicano (con algun trozo de pinguino de Magallanes). De parientes: avestruz (emu), pinguino_macaroni (papua y Adelia).
- Prueba en el juego: 51300636761. Sin ver en el juego: andar, nadar, el abanico del pavo real, el panzazo del pinguino y el avestruz con jinete.

## Grupos 11 y 12 (publicados en `main` el 23-12-2026)
- Grupo 11: aguila, tucan, buho (parpados que se cierran al dormir), condor, frailecillo, colibri, martin_pescador, salangana, guacharo, murcielago_orejudo.
- Grupo 12: murcielago_pescador, murcielago_vampiro, murcielago_herradura, orca, ballena, narval, manati, serpiente, anaconda, cobra.
- Vuelo: `VOLAR` (un aletazo de 40 ticks que el juego reproduce al ritmo `aletazo` de cada modelo), `PLANEAR` y `PICADO`; se mezclan en `AnimadoModel.volar`. `girar()` inclina el animal entero.
- Murcielagos: molde `murcielago.py`, `MurcielagoBase` + `ColgarseGoal` (se cuelgan del techo) y `MurcielagoModel` (los pone boca abajo).
- Cetaceos: `marino.py`, clase `Cetaceo`, `CetaceoModel`. Serpientes: `ofidio.py`, clase `Ofidio`, `OfidioModel` (la onda avanza a la vez que el animal).
- ARREGLO IMPORTANTE: los estados de `objetivoValor` se calculaban en el cliente con datos que solo tiene el servidor (a quien persigue, etc.) y muchos no se veian nunca (cascabel, capucha...). Ahora los calcula el servidor (`DATA_ESTADO`).
- Voz propia: aguila (real y pigargo), tucan, buho (con chillidos de lechuza), frailecillo, colibri, martin_pescador, salangana, guacharo (con lechuza), orca, ballena, serpiente (cascabel real). De parientes: condor (buitres), murcielagos (ribereno y zorro volador), narval (delfin y orca) y manati (delfin), anaconda y cobra (bufidos de otra serpiente y de aligator).
- `RevisionTest` captura ahora tambien los estados (v1a, v1b, v1c, v2). Pruebas: 51308950111 y 51312498351. Sin ver en el juego: andar/reptar/nadar en marcha y el picado.

## Quedan por rehacer (los peces no se tocan)
- Grupo 13: erizo, cecilia, culebra_cuevas, calamar_gigante, pulpo, medusa, cangrejo, escorpion, ciempies_gigante, grillo_cueva, arana_ciega, gamba_ciega.
  HECHO y publicado en `main` (23-12-2026). Con este quedan rehechos TODOS los animales.

### Grupo 13 (23-12-2026)
- Formas: modulo nuevo `artropodo.py` (patas de tres piezas leg_/fem_/tib_); `ofidio.py` admite `lados` (patas del ciempies). Ojos nuevos tipo 'cuenta' (erizo).
- Movimientos: clases Erizo, Cecilia, CulebraCuevas, CiempiesGigante, Artropodo (los pies se quedan clavados) y sus hijas, CalamarGigante, Pulpo, Medusa.
- Java: `ArtropodoModel` (patas en ola), `CangrejoModel` (anda de lado), `CiempiesGiganteModel`, `PulpoModel`, `MedusaModel` (latido por escala, al compas de NADAR), `OfidioModel` sin lengua obligatoria. `Erizo` sigue siendo TamableAnimal, pero su modelo es un `AnimadoModel` con `AnimalRenderState`: valor[1] bola, valor[2] dormido. Borrados `Cuadrupedo4Model`, `ErizoRenderState`, `ErizoAnimaciones` y el `ErizoLayer` viejo.
- La gamba ciega sigue en el sistema de peces; `PezModel.gamba` le mueve patas y antenas (solo si existe la pieza `pleo0r`).
- Sonidos: erizo y grillo, de verdad (iNaturalist). Cangrejo, escorpion, arana y ciempies: chasquidos de gamba pistola y siseos/cascabel de serpiente adaptados. Cecilia y culebra: siseos. Calamar, pulpo y medusa son mudos: siguen con los del calamar de Minecraft.
- Sin ver en el juego: andar, reptar y nadar en marcha.

## Objetos rehechos (23-12-2026): iconos, armaduras 3D y objetos con volumen (publicado en `main` el 23-12-2026)
- Pidio: "iconos estilo minecraft", "algo mas detalladas igual un 32x32" y via libre con las armaduras 3D "pero que esten chulas". Sustituye a los iconos de 16x16.
- `pixel.py`: motor de pixel art 32x32 (se dibuja en coordenadas 0..16; el motor pone volumen y contorno). `iconos_mc.py` objetos, `peces_mc.py` pescados y cubos, `huevos_mc.py` huevos con la cara de cada animal.
- `armaduras_hd.py`: modelo humanoide entero por juego (capa de fuera y piernas), mismas herramientas que los animales. Clases `Armadura<Juego>[Piernas]Layer`; `ArmaduraRenderer`. Vista previa: `armaduras_hd.py hoja.png polar ...`.
- `objetos3d.py`: en el inventario se ve el icono; fuera, relieve redondeado (`models/item/relieve`) o modelo propio (`models/item/obj`: jaula, prismaticos, escudo, cuaderno, silbato, caca de wombat y los cubos con el pez de verdad dentro). La cana lanzada y el escudo alzado tienen su modelo.
- Regenerar solo esto: `python3 tools/gen/armaduras_hd.py && python3 tools/gen/objetos3d.py`. Borrados `iconos16.py`, `armaduras2.py`, `armaduras3d.py` y `ArmadurasModelos.java`.
- ARREGLO: las armaduras se dibujaban con un borde blanco brillante (se pasaba -1 como color de borde).
- Prueba: rama `objetos` (lote "armaduras" de CapturasTest: armaduras, inventario entero, marcos, suelo y mano). Ultima: 51328548182.
- Sin tocar: los bloques (mesa de curtido, farol, pecera, nasa, comedero).

## Tanda nueva de 20 animales (23-12-2026)
- **Grupo 1, tierra (publicado en `main` el 23-12-2026)**: buey almizclero (corro `CirculoGoal`), facóquero (come de rodillas, V1 cola tiesa), glotón (contra grandes pega 9 y recibe la mitad), manul (`EsconderseGoal`), gineta (domesticable con conejo, `TroncoGoal`), órix (pincha a quien le pega), tarsio (`TroncoGoal` con saltos de noche), lagarto de gorguera (`SustoGoal`; la gorguera se encoge en `LagartoGorgueraModel`), dragón barbudo (saluda, domesticable con grillos, al hombro) y tortuga caimán (`PescaGoal`).
- `entity/ai/TroncoGoal.java`: subir, quedarse, saltar y bajar de troncos (server, `AnimalBase.trepar`). `AnimalBase.forzarValor(i)` es solo para las capturas.
- Movimientos: "grupo 14" de `movimientos.py`. Datos, cuaderno: `quinta.py`; huevos: `huevos_mc.py`. No había grabaciones libres de estas especies (salvo gato montés, usada en manul y gineta): el resto son adaptadas.
- **Grupo 2, aves y mar (publicado en `main` el 23-12-2026)**: picozapato (`EstatuaGoal`, reverencia si te agachas), secretario (serpientes a patadas, inmune al veneno), correcaminos (`CarreraGoal`, escorpiones), pájaro carpintero (`TroncoGoal` + `enTronco`), gaviota (`RoboGoal`), cuervo (domesticable, `regalo()` cada 4-8 min), elefante marino (`DueloGoal`), beluga (`soplarAnillo`), tiburón martillo (cola lateral con `CetaceoModel`) y cangrejo ermitaño (se esconde, `mudarse`).
- Arreglo general: los animales acuáticos no hacían nunca sus acciones propias (pedían pies en el suelo); ahora sí, con `AnimalBase.enSuSitio()`. `leTeme()` quita el miedo a una presa.
- Ojo: `isImmobile()` a true para la IA entera (y `customServerAiStep`); los contadores van en `tick()`.
- Sonidos del grupo 2: reales en correcaminos, carpintero, gaviota, cuervo, elefante marino y ermitaño; adaptados en picozapato, secretario y beluga; el martillo es mudo salvo al recibir daño.

## Tanda nueva (diciembre 2026), grupo 1: bichos y pequeños — hecho, en `cuevas`, publicado en `main` el 24-12-2026
- `mariposa`, `libelula`, `mantis`, `escarabajo_hercules`, `caracol_gigante`, `quokka`, `chinchilla`, `jerbo`, `aye_aye`, `fosa`. El mod queda en 205.
- Piezas nuevas: `tools/gen/animales/alado.py` (alas recortadas), clases `Insecto`… `Fosa` en `movimientos.py` ("grupo 17"), `ai/PosarseGoal` (posarse en flores o en quien está quieto), `AnimalBase.posado()/bajando()`.
- Sonidos: libélula (abejorro) y escarabajo (un Dynastes de verdad) son grabaciones de insectos; quokka, chinchilla, jerbo, aye-aye y fosa usan parientes o parecidos retocados porque no había grabación libre. Mariposa, mantis y caracol no tienen voz.
- Probado en la nube: posarse en flor, color de la mantis, duelo, concha, pared, baño de polvo, tronco (aye-aye y fosa, también bajando), caza de la fosa. Sin probar: foto del quokka con un jugador real, posarse en la cabeza, ráfagas de la libélula a la vista, botes del jerbo andando, sonidos al oído.
- Grupo 2 (propuesto, falta su visto bueno del 1): saiga, binturong, babirusa, lechuza, abubilla, grulla coronada, quetzal, caballito de mar, sepia, bogavante.

## Tanda nueva, grupo 2: raros de tierra, aves y mar — hecho, en `cuevas`, publicado en `main` el 24-12-2026
- El grupo 1 (bichos y pequeños) se publicó en `main` el 24-12-2026 con su visto bueno.
- `saiga` (estampida, estornudo), `binturong` (`ai/RamaGoal`: colgado de la cola; olor a palomitas), `babirusa` (boxeo), `lechuza` (nocturna, bufa), `abubilla` (cresta V2 al posarse), `grulla_coronada` (baile en pareja o con el jugador que salta), `quetzal` (siembra), `caballito_mar` (se amarra a algas y coral), `sepia` (color, destellos, tinta), `bogavante` (anda por el fondo, coletazo). El mod queda en 215.
- Movimientos: "grupo 18" de `movimientos.py`. Sonidos reales: lechuza, abubilla, quetzal y grulla (es la grulla común); adaptados: saiga, binturong y babirusa. Caballito, sepia y bogavante sin grabación propia.
- Arreglado de paso: al calamar gigante le faltaba el ojo derecho en la textura.
- `Corral` en las pruebas: devuelve a su sitio a los animales sueltos que se escapan (fallaba a ratos la del carpintero).
- Sin probar: baile con un jugador real, caza nocturna de la lechuza, estampida a la vista, bogavante cazando, sonidos al oído.

## Dos tandas más (40 animales aprobados el 24-12-2026, 4 grupos de 10). Grupo 1: tierra y árboles — publicado en `main` el 24-12-2026
- `kudu` (salta setos), `dik_dik` (pareja fija, avisa y huyen los dos), `ciervo_almizclero` (colmillos, escarba nieve), `mono_narigudo` (se zambulle desde el tronco), `titi_emperador` (hombro; marca con brillo a quien ataca al dueño), `tamandua` (abre nidos de termitas en troncos y tierra seca, no rompe bloques), `marta` (repite el camino de la ardilla por el tronco), `liron` (duerme de día con párpados y ronca; hombro), `musarana_elefante` (carreras, barre hojarasca), `zorro_volador` (se cuelga también de hojas, come fruta del suelo, a veces siembra). El mod queda en 225.
- `ardilla`: ahora trepa, salta entre árboles y se escapa de las martas. `TroncoGoal` admite `ganas` (IntSupplier) y saltos de día; `MurcielagoBase.enHojas()`; `Corral` recoge también a quien se cae de la plataforma.
- Movimientos: "grupo 19" de `movimientos.py`. Sonidos del propio animal o su género: mono narigudo, tití, tamandúa, marta, zorro volador, kudú (Tragelaphus); de parientes: dik-dik (saltarrocas), ciervo almizclero (muntíaco), lirón (lirón gris y careto), musaraña elefante (lirón careto y cobaya).
- Sin probar: persecución larga por un bosque de verdad, tití en el hombro avisando, pareja de dik-dik con jugador, sonidos al oído.
- Quedan: grupo 3 (cachalote, tiburón ballena, rape, morena, gamba mantis, nutria marina, cangrejo araña, cangrejo herradura, pulpo dumbo, estrella de mar), grupo 4 (tarántula, luciérnaga, hormiga cortahojas, escarabajo pelotero, insecto palo, polilla luna, mariquita, rana dardo, salamandra de fuego, tuátara).

## Grupo 2 de esas tandas: aves y reptiles — hecho, en `cuevas`, publicado en `main` el 24-12-2026
- `emu` (te sigue por curiosidad), `calao` (lanza la fruta; pieza `fruit` visible solo en esa acción), `urraca` (roba lo que brilla y lo guarda en un escondite fijo que se guarda con la partida; pieza `loot`), `ave_paraiso` (baile con las plumas abiertas), `aguila_arpia` (caza monos y perezosos), `kakapo` (duerme de día, bum de noche, cae en paracaídas, domesticable), `garza_real` (vuela a la orilla, estatua, arponazo), `basilisco` (corre sobre el agua: `canStandOnFluid` durante el esprint), `gavial` (solo peces), `dragon_volador` (`TroncoGoal.planeando(bloques)`). El mod queda en 235.
- Movimientos: "grupo 20" de `movimientos.py`. Sonidos propios: emú, cálao, urraca, garza. De parientes: águila arpía (águila azor), kakapo (kea/kaká; el bum es el tambor del emú más grave). Parecidos: ave del paraíso (kea), basilisco, gavial y dragón volador (aligátor).
- Sin probar: seguimiento del emú y truco del cálao con un jugador, caza de la arpía entera, sonidos al oído.

## Grupo 3 de esas tandas: el mar — hecho, publicado en `main` el 24-12-2026
- `cachalote` (V2 duerme en vertical y contagia el sueño al grupo; caza `CalamarGigante` y calamares), `tiburon_ballena` (V2 filtra con la boca abierta; `sequito` de peces; Gracia del delfín al jugador que nada al lado), `rape_abisal` (`FarolGoal`: atrae `AbstractFish` y E0 bocado; el farol brilla con `LuzLayer` y la textura `rape_abisal_luz.png`, que sale de `PIEZAS_LUZ` en el generador), `morena` (`CasaGoal`: hueco con agua delante y dos bloques macizos detrás, V1 asomada), `gamba_mantis` (rompe la armadura de cangrejos y bogavantes), `nutria_marina` (anfibia, domesticable con pescado; V1 boca arriba, A4 almeja contra la piedra, piezas `stone`/`clam` visibles solo en esa acción), `cangrejo_arana` (`BarrerGoal`: come lo que cae), `cangrejo_herradura` (V1 volcado, E0 se endereza; el jugador puede ayudarle), `pulpo_dumbo` (nada con las orejas, `CuriosoGoal`), `estrella_mar` (`DATA_BRAZO`: pierde un brazo al recibir un golpe, tarda 2400 ticks en crecer; 1 de cada 4 veces el brazo se hace estrella).
- `FondoBase`: base nueva para los que caminan por el fondo (gamba, araña, herradura y estrella). Movimientos: "grupo 21" de `movimientos.py`.
- Sonidos propios: cachalote y nutria marina. Prestados: gamba mantis y cangrejo araña (gamba pistola), herradura (ermitaño). El resto, mudos salvo al recibir daño.
- Sin probar con un jugador de verdad: la estela del tiburón ballena, el mordisco de la morena desde su agujero, la curiosidad del pulpo dumbo y darle la vuelta al herradura.
- Fallo cazado el 24-12-2026: en `Urraca.RobarGoal` (y el mismo patrón en `ZorroVolador`) el objetivo ponía a null su presa y el juego volvía a llamar a `tick()` antes de cerrarlo: cierre del servidor. Regla: si un `tick()` anula su campo, que empiece comprobando que no es null.

## Grupo 4 de esas tandas: bichos y pequeños — hecho, publicado en `main` el 24-12-2026 (744c4b2f, 544 tests)
- `tarantula` (E0 lanza pelos al que le pega: ceguera y debilidad; E1 muda cada 24000-48000 ticks: suelta hilo, se cura y crece un 8 %, hasta 3 veces), `luciernaga` (V2 encendida de noche o a oscuras; la pieza `glow` se ve según `AnimalRenderState.hora`, la hora del mundo, por eso van a la vez; `LuzLayer` con una textura `_luz_N` por color), `hormiga_cortahojas` (`CosechaGoal`: nido y planta compartidos, V2 con hoja, cada 12 viajes una seta), `escarabajo_pelotero` (`BolaGoal`: amasa E0, empuja del revés V2, V3 = tamaño de la bola, la entierra y crece hierba; se la pueden robar), `insecto_palo` (V1 camuflado: `canBeSeenAsEnemy` falso; E0 tieso), `polilla_luna` (`LuzGoal`: vueltas a bloques con luz >= 10), `mariquita` (posada en un cultivo lo hace crecer una fase; E0 se hace la muerta), `rana_dardo` (veneno al tocarla; flecha en la mano = flecha envenenada cada 1200 ticks), `salamandra_fuego` (V1 escondida si no llueve; E0 chorrito), `tuatara` (V1 al sol; caza bichos).
- `QuietoGoal`: objetivo nuevo para quedarse quieto mientras se cumpla una condición. Movimientos: "grupo 22".
- Ojo: en 26.3 `BlockTags.DIRT` no incluye `GRASS_BLOCK`; hay que mirar los dos.
- Sonidos: rana dardo (propios), escarabajo pelotero (de un escarabeido) y tarántula (el mismo, más grave). El resto, mudos salvo al recibir daño.
- Sin probar con un jugador de verdad: la fila larga de hormigas, el parpadeo de noche, la salamandra con lluvia, la flecha de la rana.
- Con esto se acaban los 40 animales de las dos tandas.
- Arreglado de paso: tejón, jabalí, kiwi, colibrí, facoquero, abubilla, castor, gaviota y babirusa no hozaban ni escarbaban sobre hierba (`Util.tierra`).
- Tests que a veces fallan por azar: `jabaliNoAtacaSolo` (otro jabalí de una prueba vecina le avisa) y `CaracolGiganteTests.subePorLaPared`. Repetir la prueba basta; pendiente de estabilizarlos.
