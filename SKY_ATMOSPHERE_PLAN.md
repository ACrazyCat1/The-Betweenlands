# Betweenlands sky and atmosphere · Minecraft 1.21.1

This is the atmosphere section of the [port roadmap](PLAN.md). Preserve the 1.12.2 artwork, formulas, random sequences, event timing and graphics settings on Forge, NeoForge and Fabric. Work on one feature per session. Record discrepancies here and seek direction before accepting a visual or behavioral change.

## Current handoff

- **Done** — Ported the three legacy sky fog domes with the original fog texture, motion and opacity. Fancy and Fabulous use the pass, with linear view-depth fog in dry air and exponential fog in swamp water.
- **Verified** — Compiled Fabric, Forge and NeoForge on JDK 21. An isolated Fancy Fabric client checked the shader after real sky draws in dry air and in swamp water with and without Water Breathing.
- **Open** — Matched legacy captures, Forge and NeoForge sky fog draws, and Fast and Fabulous checks remain pending. Ordinary water currently uses the linear sky fog path. The Marsh and cave terrain fog comparisons also remain open.
- **Next** — Compare the sky fog horizon and animated layers with 1.12.2 at matched camera settings.

## Shared implementation

Keep the legacy tree read-only. Put modern drawing code in `The-Betweenlands-modern/common/src/main/java/thebetweenlands/client/render/` and assets in `common/src/main/resources/assets/thebetweenlands/`. Keep world state and packets safe to load on a dedicated server. Limit loader code to registration and render callbacks.

| Integration | Forge and NeoForge | Fabric |
| --- | --- | --- |
| Sky, clouds and precipitation | Register custom dimension effects through `RegisterDimensionSpecialEffectsEvent` | Use `DimensionRenderingRegistry` for effects and level-specific renderers |
| Fog color and distances | Shared `BetweenlandsFogRendererMixin`, `BetweenlandsFogTickMixin` and `SwampWaterFogShaderMixin` | Same shared client mixins |
| World passes | Check `RenderLevelStageEvent` timing | Check `WorldRenderEvents` timing |

Treat world callbacks as candidates. Trace the corresponding 1.21.1 calls in `LevelRenderer` and `GameRenderer` before choosing hooks. If a required boundary has no matching callback, use a narrowly scoped client mixin and verify it runs once per intended pass.

## Implementation order

### 1. Base sky and distance fog

- [x] **Clear sky fallback.** The dimension type selects `thebetweenlands:betweenlands`. All three loaders use `BetweenlandsSkyEffects` and `BetweenlandsSkyRenderer` with reusable Fast plane and Fancy dome buffers, legacy UVs, tint (0.1, 0.8, 0.55) and rain fade. Earlier client checks (`91dd087`) covered Fast and Fancy on each loader, buffer release, Overworld clouds and the debug world.
- [ ] **Sky comparison and stars.** Compare the horizon and zenith with legacy captures and check Fabulous. Restore `BLSkyRenderer.createStarMesh` with seed 10842 and 1,500 attempts. Preserve shader availability and draw conditions separately from the starfield texture in step 3.
- **Distance fog**
  - [x] Port clear-weather terrain fog from [FogHandler](The-Betweenlands/src/main/java/thebetweenlands/client/handler/FogHandler.java), including biome overrides, seeded Marsh variation, cave depth, view distance, tick smoothing and partial-tick interpolation.
  - [x] Apply linear falloff from view-space depth in dry terrain and exponential falloff in swamp water. Fabric, Forge and NeoForge verified the terrain shader modes, Water Breathing density and exclusion of linear fog from the sky pass.
  - [ ] Compare RGB, start, end, density and visible falloff with 1.12.2 across biome boundaries, cave descents and swamp-water entry with and without Water Breathing.
  - [x] Port the separate sky fog geometry from [BLSkyRenderer](The-Betweenlands/src/main/java/thebetweenlands/client/render/sky/BLSkyRenderer.java).

### 2. Events, lighting and weather

- [ ] **Dense Fog.** Start with [BLEnvironmentEventRegistry](The-Betweenlands/src/main/java/thebetweenlands/common/world/event/BLEnvironmentEventRegistry.java), `TimedEnvironmentEvent`, [EventDenseFog](The-Betweenlands/src/main/java/thebetweenlands/common/world/event/EventDenseFog.java) and `MessageSyncEnvironmentEventData`. Preserve off times of 30,000–39,999 ticks, on times of 5,000–9,999 ticks and the client fade step of 0.002. Persist server state and synchronize it to fog and `AmbienceEnvironment.setWeather`, which currently has no caller. Check late join, reconnect, reload during a transition and dimension exit.
- [ ] **Other event inputs.** Port the other eight events individually with their activation rules, mutual exclusions, fades and random choices. Track location ambience, Spirit Trees, Unclouded and Fogged Mind as dependencies of full fog parity.
- [ ] **Rift and light.** Port `EventRift`, `RiftVariant`, `RiftRenderer`, `RiftMaskRenderer` and `OverworldRiftSkyRenderer`. Preserve seed, transforms, mirroring, masks, overlays and optional clouds. Keep the base celestial angle at 0.8 and derive the rift sky from advancing world time. Reproduce rift-dependent brightness and surface-to-cave light tables. Verify the activation counter jumps from 108 to 289, caps at 350 and falls by four toward zero. Compare day and night through the same rift.
- [ ] **Weather.** Heavy Rain and `BLRainRenderer` compile on all three loaders. The timer uses 60,000–109,999 ticks off and 8,000–12,999 on. The 40-tick ramp peaks at 0.5. Test roofs, sky dimming, ripples, sound, puddles and mid-ramp reload with matching builds. Check chunk coverage against legacy forced chunks. Timed-event controls remain open.
- [ ] **Snowfall.** Winter advances the 18,000–35,999 tick wait. Snow runs for 4,800–10,799 ticks unless Winter ends first. The synchronized target ranges from 0.5 to below 8. Strength ramps by 0.01 per tick from zero on join or reload. Verify `BLSnowRenderer` under roofs, snow priority during rain transitions, ambience and fog at different strengths, and light-driven melting.
- [ ] **Winter.** Server state controls Heavy Rain, seasonal loot, surface decorations, Wight skin, ambience and fog. The legacy whole-day conversion includes times strictly after December 23 midnight through December 31 in the server timezone. The start year is fixed at class initialization. Use `-Dthebetweenlands.enableSeasonalEvents=false` to disable automatic Winter pending shared configuration. Verify reload, late join, dimension exit, proximity checks, daylight and block light. Review the legacy biome temperature hook and seasonal model selection before closing parity.
- [ ] **Thunderstorm.** The 5,000–8,999 tick wait pauses outside rain. Storms run for 4,000–7,999 ticks or until rain ends. Verify 50-tick airborne and 400-tick surface warnings, sky flashes, arcs, sounds and fire in game. Restore Attraction priority within 64 blocks when simulacrum effects exist, the airborne strike criterion, loader cancellation hooks and shader lighting.
- [ ] **Auroras.** The server selects one of three palettes, waits 28,000–35,999 ticks and runs for 8,000–12,999 ticks. Conflicts cap the countdown at 500 and pause inactive timers. Winter and Snowfall are compatible. Verify additive brightness, 500-tick fades, movement, distance removal, late join and shader reload on all loaders.
- [ ] **Blood Sky.** A 500,000–899,999 tick wait precedes 20,000–27,999 active ticks. Activation interrupts Auroras, triggers the roar for existing observers and schedules ambience after 140 ticks. Check late join, sound, shader reload and fallback fog. Sporelings receive a Splodeshroom passenger in clear, dry space.
- [ ] **Blood Sky encounters.** With `WorldMobSpawner`, restore [BiomeBetweenlands](The-Betweenlands/src/main/java/thebetweenlands/common/world/biome/BiomeBetweenlands.java) entries 800, 801, 802 and 804 for Firefly, Swamp Hag, Peat Mummy and Crypt Crawler ground spawner. Include the Firefly brightness exception, Hag and Mummy attribute boosts and event-end cleanup of world-spawned ground spawners. Splodeshroom proximity behavior remains open.
- [ ] **Spoopy.** The saved `spook` event uses the server’s October 23 start and inclusive day range 0–8 with Winter’s whole-day rounding and seasonal switch. It interrupts Auroras, drives loot, ambience, status text and Sludge pumpkins, and adds half-strength shafts without a pulse. Blood Sky takes fog priority and supplies the pulse. Fabric verified the overlay on both sky meshes and fade-out. Restore seasonal block model selection alongside Winter. Check Sludge pumpkins, loot, sound, fallback fog, overlapping events and late joins in game. Keep Rift compatible.

### 3. Shader pipeline and depth effects

Evaluate 1.21.1 `PostChain` for fullscreen passes. Use explicit render targets where an effect needs custom depth inputs or separate geometry. Keep source and destination textures distinct during each draw.

- [ ] **Frame timing.** Trace [ShaderHandler](The-Betweenlands/src/main/java/thebetweenlands/client/handler/ShaderHandler.java), `ShaderHelper` and `PreRenderShadersHookTransformer`. Clear light and volume lists at frame start. At world end, capture matrices and scene depth including the held item and excluding the water overlay. Legacy composites immediately before entity outlines. Prove these boundaries with a foreground block, held item, water and outlined entity before adding effects.
- [ ] **Starfield.** Port the faded starfield first. Replace implicit GLSL inputs, `gl_Fog` and fragment outputs with explicit attributes, uniforms and outputs. Preserve time scale, camera offset, pause behavior and texture update order. Use the textured sky until the shader target is ready. Check orientation, seams and resolution after resize and resource reload.
- [ ] **World pass.** Reconstruct positions from depth and inverse camera matrices. Preserve the single sorted pass of up to 32 lights, including negative lights, and the gas and repeller shield color/depth inputs. Verify occlusion while moving and turning. Track missing entity and block-entity producers separately.
- [ ] **Ground fog.** Bring over `textures/shaders/ground_fog_height_map.png` and its `.mcmeta` from the original assets. Match [GroundFog](The-Betweenlands/src/main/java/thebetweenlands/client/render/shader/postprocessing/GroundFog.java) selection up to 16 volumes. Verify overlapping censer and Sludge Worm Dungeon volumes, terrain intersections and removal.
- [ ] **Light shafts and swirl.** Blood Sky reconstructs camera-relative positions from scene depth and tests the original 90-block-high clip plane before the pulsed 60-sample pass. Compare with 1.12.2 in caves and through foliage. The rift mask controls the projected Overworld view separately. Add portal swirl from `PlayerPortalHandler`.

Preserve both draw orders from [BLSkyRenderer](The-Betweenlands/src/main/java/thebetweenlands/client/render/sky/BLSkyRenderer.java) and [WorldShader](The-Betweenlands/src/main/java/thebetweenlands/client/render/shader/postprocessing/WorldShader.java).

- Sky → rift → sky fog → auroras → restore render state.
- World shader → ground fog → Blood Sky/Spoopy shafts → swirl, gated by each effect's inputs.

### 4. Verification and completion

- [ ] **Settings and failure paths.** Match `BetweenlandsConfig` defaults for shaders (on), priority (0, late), dimension-only mode (off), sky texture resolution (1024), rift clouds (on) and dimension brightness (75). Check explicit shader requests outside the dimension. Keep legacy HDR disabled. Verify shader failure falls back to the appropriate sky and that reload, resize, level exit and reconnect release or recreate owned buffers and restore render state.
- [ ] **Parity review.** Compare matched camera position, orientation, FOV, view distance, brightness, event state and ticks against legacy captures or source values. Check Fast and Fancy with shaders on and off, plus Fabulous for modern target handling. Record each loader's results, unresolved producers and timing differences before marking complete. Include a dedicated-server startup check when common state or networking changes.

Use JDK 21 and the wrapper from `The-Betweenlands-modern/`. Start with source and diff review. For loader API questions use `./gradlew :fabric:compileJava :forge:compileJava :neoforge:compileJava`. For visual questions run the relevant loader's `runClient` task and enter `thebetweenlands:betweenlands`. Keep comparison captures and logs under the modern build directory.
