# Mod de animales, primera tanda: plan de implementación

> **For agentic workers:** REQUIRED SUB-SKILL: superpowers:executing-plans. Pasos con casillas.

**Goal:** Un .jar para Minecraft Java 26.3 (Fabric) con erizo domesticable, jabalí neutral y tigre agresivo.

**Architecture:** Mod Fabric único con sistemas de entidades, modelos y animaciones propios de Minecraft, sin librerías de animación. Una clase de entidad, modelo y renderer por animal. Compilación fuera de este espacio de trabajo (no hay acceso a Fabric ni Mojang): GitHub Actions por defecto.

**Tech Stack:** Java 25, Gradle 9.9.2, Loom 1.19.4, Fabric Loader 0.20.1, Fabric API 0.166.2+26.3.

**Spec:** docs/superpowers/specs/2026-12-07-mod-animales-design.md

## Global Constraints
- mod id `animales`; paquete `es.animales`.
- Nombres en `es_es.json` y `en_us.json`.
- Modelos y texturas originales; nada copiado de Alex's Mobs.
- Sonidos de vanilla. Sin dependencias además de Fabric API.
- Los nombres de la API de 26.3 se verifican contra el jar real (en CI), no de memoria ni de tutoriales antiguos.

## Review Focus
- Servidor dedicado: arranca sin cargar clases de cliente (test en tarea 1).
- Erizo domesticado, al salir y volver a entrar, conserva dueño y estado sentado (tarea 3).
- El dueño golpea a su erizo: no recibe pinchazo (tarea 3).
- Dificultad pacífica: el tigre no ataca (tarea 5).
- Animales bebé: modelo y tamaño correctos (revisión visual, tareas 2, 4 y 5).

## Ficheros
- `build.gradle`, `gradle.properties`, `settings.gradle`, `.github/workflows/build.yml`
- `src/main/java/es/animales/{AnimalesMod,ModEntities,ModItems}.java`, `entity/{Erizo,Jabali,Tigre}.java`
- `src/client/java/es/animales/client/{AnimalesClient}.java`, `model/`, `render/`, `anim/`
- `src/main/resources/{assets,data}/animales/...`
- `src/gametest/java/es/animales/test/AnimalesTests.java`
- `tools/texturas.py` (genera los PNG)

### Task 1: Esqueleto que compila
**Produces:** `AnimalesMod.MOD_ID = "animales"`; workflow que publica el .jar como artefacto.
- [ ] Crear proyecto con las versiones de arriba
- [ ] Test `servidorArranca`: el servidor de gametest carga el mod `animales`
- [ ] `./gradlew build runGametest` en CI: PASS y .jar descargable
- [ ] Commit

### Task 2: Erizo visible
**Consumes:** Task 1. **Produces:** `ModEntities.ERIZO`, huevo `erizo_spawn_egg`.
- [ ] Test `erizoAparece`: se genera en el mundo con vida máxima 8
- [ ] `Erizo extends TamableAnimal`; tamaño 0.6 x 0.45; velocidad 0.2; pasea y mira al jugador
- [ ] Modelo: cuerpo, púas en capas, hocico, orejas, 4 patas; textura 64x64; animaciones de andar, olisquear y reposo
- [ ] Aparece en bosques y praderas, grupos de 1 a 3; huevo en creativo; nombres
- [ ] Lámina con vista previa del modelo para que la apruebe el usuario
- [ ] CI PASS; commit

### Task 3: Comportamiento del erizo
**Produces:** `Erizo.estaHechoBola(): boolean`
- [ ] Tests: `bayasDomestican` (bayas dulces, probabilidad 1/3 por baya, consume 1); `golpeadoPincha` (atacante recibe 2 de daño, bola 60 ticks); `duenoNoSePincha`; `sentadoPersiste` (guardar y cargar conserva dueño y sentado); `crianConBayas` (domesticados)
- [ ] Verlos fallar; implementar; seguir al dueño, sentarse con clic derecho, animación de bola
- [ ] CI PASS; commit
- [ ] **Parada:** el usuario instala el .jar y prueba el erizo

### Task 4: Jabalí
**Produces:** `ModEntities.JABALI`
- [ ] Tests: `jabaliNoAtacaSolo`; `jabaliRespondeAlGolpe`; `jabaliSueltaCarne` (1 a 3 de cerdo cruda)
- [ ] `Jabali extends Animal`; vida 16; daño 4; embestida; bosques, grupos 2 a 4; cría con zanahoria
- [ ] Modelo con colmillos, crin y cola; textura 64x64; andar y embestir; huevo y nombres
- [ ] CI PASS; commit

### Task 5: Tigre
**Produces:** `ModEntities.TIGRE`
- [ ] Tests: `tigrePersigueJugador` (radio 16); `tigrePacificoNoAtaca`; `tigreSueltaCuero` (0 a 2)
- [ ] `Tigre extends Animal` hostil; vida 30; daño 7; jungla, solitario, poco frecuente
- [ ] Modelo detallado con rayas; textura 128x64; andar, acechar y zarpazo; huevo y nombres
- [ ] CI PASS; commit
- [ ] Guía de instalación en español; prueba final del usuario
