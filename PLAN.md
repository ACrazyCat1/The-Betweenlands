# The Betweenlands port roadmap

## Current handoff

- **Result** — The 23 inventory menus and 11 slot classes now connect to handheld, workstation and Draeton screens. Added persistent station storage, shared Weedwood crafting, bucket transfers and sulfur furnace processing.
- **Evidence** — [Inventory menu checks](#inventory-menu-checks) cover three loader compiles and 21 Fabric screen openings.
- **Gaps** — Non-furnace recipes and timers, active furnace visuals, automation, armor effects and advancements remain incomplete. Draeton uses approximate interaction zones pending multipart physics, burner consumption and puller deployment.
- **Next** — Test simultaneous viewers on a dedicated server. Start with Weedwood crafting, alternative fish outputs and removing an occupied Draeton pouch. Check contents after chunk reload.

## Next steps

The proposed first survival milestone is a round trip from a Druid Circle into the Betweenlands, with a working return portal after reload. These steps are in suggested order. Take one feature per session and split larger steps at the listed dependencies.

1. **Align loader registration.** Start with [shared initialization](#registry-repair-order). Restore each registry's original responsibilities as its content is ported.
2. **Make language conversion repeatable.** Fix `tools/convert_lang.py` against the modern translation keys. Resolve variant collisions against 1.12.2, retain debug and port-specific entries, then compare two preview runs across all eight languages. Require unique keys and review every lost translation before writing shared assets.
3. **Restore the dimension floor.** Match [BiomeGenerator](The-Betweenlands/src/main/java/thebetweenlands/common/world/gen/biome/generator/BiomeGenerator.java) in [the noise settings](The-Betweenlands-modern/common/src/main/resources/data/thebetweenlands/worldgen/noise_settings/betweenlands.json). Check fresh bottom layers for `betweenlands_bedrock`, carver protection and tree replacement. Keep existing chunks intact.
4. **Trace structure placement.** Follow [ChunkGeneratorBetweenlands.populate](The-Betweenlands/src/main/java/thebetweenlands/common/world/gen/ChunkGeneratorBetweenlands.java) through biome decoration. Record the sequence of random draws for a giant tree in `BiomeDecoratorSwamplands`. Compare attempts, coordinates, rejected sites and orientation with [LegacyStructureSites](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/world/gen/feature/structure/LegacyStructureSites.java) and `GiantTreeStructure` under equivalent inputs. Restore the original sequence, including preceding draws. Trace `RuinFeatures` and its Overworld Druid Circle path separately before building its encounter.
5. **Restore the Druid Circle encounter.** Compare both `WorldGenDruidCircle` implementations. Port `MobSpawnerLogicBetweenlands` and `TileEntityMobSpawnerBetweenlands`, then `ItemSwampTalisman` variants and Dark Druid AI, renderer, sounds and [fragment drops](The-Betweenlands/src/main/resources/assets/thebetweenlands/loot_tables/entities/dark_druid.json). Verify range, delays, caps and reload.
6. **Complete the talisman ritual.** Port `TileEntityDruidAltar` inventory and synchronization, then `DruidAltarRecipe` and the four-fragment recipe in `RecipeRegistry`. Compare timing, interruption, spawner control, ingredient consumption and output with two players present.
7. **Connect both portal ends.** Restore `LocationPortal` storage and player portal state, frame and tree portal blocks, `WorldGenWeedwoodPortalTree` and `WorldGenSmallPortal`. Follow `PlayerPortalHandler`, `TeleporterHandler` and `TeleporterBetweenlands` for allowed dimensions, linking, cooldown, destination and return. Check a blocked site, two players, reconnect and server restart.
8. **Populate the destination.** Port `WorldMobSpawner` and the original biome spawn entries. Start with Gecko in `BiomeSwamplands` (weight 40, groups 1–3, radius 32, interval 600 ticks). Verify caps, timing and bush hiding, then add other biomes and Swamp Hag surface and cave entries. Account for missing competing entries when judging spawn rates.
9. **Verify Dense Fog and Heavy Rain.** Both events persist and synchronize. Check simultaneous activation, fade, terrain fog, ambience, rain strength and puddles on entry, late join and reload. See the [atmosphere plan](SKY_ATMOSPHERE_PLAN.md) for remaining dependencies.

## Registry parity

The [original package](The-Betweenlands/src/main/java/thebetweenlands/common/registries/) and [shared package](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/registries/) have six class names in common. The original [TheBetweenlands](The-Betweenlands/src/main/java/thebetweenlands/common/TheBetweenlands.java) also registered event handlers, messages and gamerules outside `Registries`. Follow those call sites and the client proxy when comparing coverage.

| Original responsibility | Current implementation and difference |
| --- | --- |
| `Registries` | The original delegates to domain registries. The port also constructs block items. Fabric registers immediately, Forge and NeoForge defer. Keep these timing differences in loader code. |
| `BlockRegistry` | Original named block fields and `BLOCKS` / `ITEM_BLOCKS` collections became factory calls in `BetweenlandsBlocks`, `PlantBlocks`, `TreeBlocks` and `WorldgenBlocks`. A catalog supplies 128 definitions. Callers have lost named references such as `BlockRegistry.WEEDWOOD_BUSH`. |
| `ItemRegistry` | 290 deferred lookups reuse block and plant factories where applicable. Fluid buckets and spawn eggs also register separately. Item tags and component checks preserve the 117 local ore dictionary mappings. Cross-mod tag compatibility remains open. |
| `FluidRegistry` | The four `BetweenlandsLiquid` entries each create a source, flowing fluid, block and bucket. The original handled bucket eligibility separately, excluded Fog and Shallowbreath and linked Swamp Water to its original block. Check each remaining fluid individually. |
| `EntityRegistry` | Shared declarations drive all 129 types, attributes for 78 mobs and 58 spawn eggs. The client binds 92 models, 22 sprites and 15 empty renderers. |
| `SoundRegistry` | All 355 field names, IDs and their order match. Iterating `SOUNDS` replaces field reflection. Keep this pattern. |
| `TileEntityRegistry` | `WorldgenRegistry.registerBlockEntities` owns three types. Legacy `betweenlands_chest` and `offering_bowl` became `weedwood_chest` and `offering_table`. Several pot and urn types became `loot_vessel`. These are block entity IDs, separate from the block IDs. |
| `BiomeRegistry` | Ten biome definitions live in data. `WorldgenRegistry` registers modern generation types. Legacy biome spawn entries remain open. |
| `AmbienceRegistry`, `ModelRegistry`, `KeyBindRegistry` | The 19 ambience registrations retain their type order under `client.audio.ambience`. Resources, client mixins and renderer callbacks cover part of model registration. Key bindings remain open. Keep client code isolated. |
| `MessageRegistry`, `StorageRegistry`, `CapabilityRegistry`, `GameruleRegistry` | The shared ambience snapshot and saved locations cover one use case. General packet definitions, location types, player state and gamerules remain open. |
| `RecipeRegistry`, `CustomRecipeRegistry`, `AspectRegistry`, `AdvancementCriterionRegistry`, `LootTableRegistry` | Shared loot and [crafting and smelting](RECIPES.md) codecs register through `Registries.init`. Machine recipes, configurable recipes, aspects and advancement triggers still need their owning systems. |

### Registry repair order

1. **Share the declaration sequence.** Use [Forge's call](The-Betweenlands-modern/forge/src/main/java/thebetweenlands/forge/BetweenlandsForge.java) as the reference for NeoForge. Replace the duplicate static registration loop with [shared preInit](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/registries/Registries.java). Preserve platform fluid types, bucket factories and event bus binding. Compare namespaced keys per registry before and after across all loaders, including the debug generator. Check bucket fill and empty behavior.
2. **Restore ownership without changing IDs.** Move the generic registrar interfaces out of `WorldgenRegistry` into `Registries` or a shared registration helper. Move block lookup to `BlockRegistry` and block entity registration to `TileEntityRegistry`. Keep worldgen codecs and features in `WorldgenRegistry`. Verify existing chest, offering table and loot vessel saves before considering any ID migration.
3. **Restore named references one family at a time.** Start with `WEEDWOOD_BUSH` in `EntityGecko` and `EntityAIGeckoHide`. Expose a typed, deferred reference on `BlockRegistry` backed by the existing registration. Resolve it only when needed. Check that both callers use the registered instance and that hiding still works. Apply the same pattern to items and fluids without duplicating declarations.
4. **Restore block item choices.** Reproduce [the original item decision](The-Betweenlands/src/main/java/thebetweenlands/common/registries/BlockRegistry.java) with default, custom and absent item factories. Let `ItemRegistry` register the results. Start with `barnacle_1_2` (custom `ItemBlockBarnacle` using `item.thebetweenlands.barnacle_larvae`) and `barnacle_3_4` (none). Preserve existing stacks and reed and kelp aliases. Compare placement, pick block, drops, creative visibility and reload. Track `items_misc` metadata 14 (Slimy Bone) and 50 (Betweenstone Pebble) against the separate modern IDs.
5. **Verify entity tracking.** Shared declarations now carry the original update intervals and ranges rounded up to chunks. Compare effective tracking distance and velocity updates with 1.12.2, especially for stationary and multipart types. Keep renderer registration on the client.
6. **Add remaining registries with real features.** Start with the spawner in `TileEntityRegistry`, the altar recipe in `RecipeRegistry` and portal state in `StorageRegistry`. Preserve source names and method boundaries where practical. Avoid empty registry shells and copies of obsolete Forge event code.

## Source inventory

Count active declarations and registration calls in the [legacy registries](The-Betweenlands/src/main/java/thebetweenlands/common/registries/) and [shared registries](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/registries/). Exclude commented examples, build previews and generated output. A registered ID can still use a generic block or have incomplete behavior. File counts measure coverage of data only.

| Area | 1.12.2 reference | 1.21.1 source and remaining work |
| --- | --- | --- |
| Blocks | 581 active IDs | 580 match by ID and have blockstates. `glowing_goop_underwater` maps to waterlogged `glowing_goop`. [122 newly registered blocks need gameplay checks](BLOCKS_TODO.md#newly-registered-blocks). Check the 128 [catalog entries](The-Betweenlands-modern/common/src/main/resources/data/thebetweenlands/legacy/worldgen_blocks.json) in `WorldgenBlocks.create` for missing behavior. |
| Items and tabs | 290 item fields before block items and metadata variants | All 290 IDs resolve. 316 metadata mappings cover 17 item families. Slimy Bone uses the existing standalone ID for misc 14. Restore specialized behavior and compare the six tabs in game. |
| Fluids | 10 named fluids | Swamp Water, Stagnant Water, Tar and Rubber have source, flowing, block and bucket registrations. Fog, Shallowbreath, Dye Fluid, Drinkable Brew, Clean Water and Fish Oil remain. Check swimming audio, effects and equipment interactions. |
| Block entities | 66 registrations | `loot_vessel` covers four blocks. `offering_table` and `weedwood_chest` are the other two types. Verify inventory, interaction, rendering, persistence and sync separately. |
| Recipes and advancements | 516 recipe files plus `_factories.json`, Java recipes and 121 advancement files | No recipe or advancement data yet. Include custom factories, criteria, rewards and unlock conditions. |
| Loot | 64 entity, 31 general and 2 animator tables | All 97 converted alongside 357 block tables. Check missing block drops against Java and intentional no-drop rules. Tower and fortress pools are linked. The full dungeon, animator callers and some entity properties still need producers. |
| World generation | 10 biomes, original layers, generators and decorators | All 10 biome IDs, density functions, caves, ravines, ores and surface and underground passes exist. Audit Floating Islands, giant roots and missing decoration passes. |
| Structures | Biome and Overworld placement, layouts, location state and encounters | 15 `RuinFeatures` entries with configured and placed data, plus a separate giant tree structure. Check per-site placement and interiors. The Sludge Worm light tower covers only part of the dungeon. |
| Entities | [129 entity registrations](ENTITIES.md) | All registered. See [species goals and ownership](ENTITIES.md#shared-ai) for gameplay coverage. All 10 biome spawner maps are empty. |
| World and player state | World and local storage, 9 environmental events, capabilities and 48 message registrations | `AmbienceLocations` saves Spirit Tree and Wight Fortress areas. `AmbienceSnapshot` synchronizes nearby areas. Shared loot uses per-structure SavedData. General location protection, events, player state and their packets remain. |
| Sound and rendering | 355 sound definitions, 615 OGG files and 2,143 texture PNGs | `sounds.json` and every OGG match byte for byte. All 355 names occur in the shared sound registry. Comparing PNG contents across renamed paths found one missing original, `textures/shaders/ground_fog_height_map.png`. Check actual model bindings and playback. |
| Languages | 8 language files | All 8 language files have duplicate keys. English has 338 repeated keys, 5 with conflicting values, including Barnacles and Underwater Root. The converter preview omits 1,403 current English keys. Use the [preview command](AGENTS.md#shared-sources). |

## Milestones

Keep a milestone open until its behavior has been verified. Follow [block work](BLOCKS_TODO.md) and [sky and atmosphere work](SKY_ATMOSPHERE_PLAN.md) at feature level.

- [ ] **Shared foundation and survival entry** — Complete steps 1–7. Verify the same journey on Fabric, Forge and NeoForge in singleplayer and with a dedicated server. Include save, reload and return travel.
- [ ] **Living dimension** — Complete steps 8–9, then the remaining biome decorators, location producers, weather and lighting. Check terrain scale, water levels, cave profiles and sightlines. Only terrain may adapt to modern generation. The current per-feature seed salt in `LegacyStructureSites.random` differs from the original shared population stream and remains unresolved.
- [ ] **Content and progression** — Finish block families, drops, items, fluids and block entities with the recipes that consume them. Restore tools, fuel, workstations, farming, storage, menus and container synchronization. Follow legacy crafting, smelting, animator and other custom recipe paths.
- [ ] **Player systems** — Default decay checked in Fabric survival. Multiplayer and integrations remain open. Trace `CapabilityRegistry`, handlers, gamerules and messages for equipment, decay, rot smell, food sickness, corrosion, gems, aspects and herblore. Preserve death, respawn, dimension transfer, HUD and multiplayer behavior.
- [ ] **Creatures and transport** — All 85 original mob files have modern counterparts. Resolve the [gameplay gaps](ENTITIES.md#original-mob-class-checklist) and finish the custom renderers. Connect Gecko’s Sap Spit item to the projectile. Verify Hag worm throws, helper arrows and Peat Mummy riding. Verify Wight possession and Hag mounting in combat. Continue by biome and encounter, including projectiles, spawn eggs, mounts, rowboats and Draeton physics.
- [ ] **Structures and bosses** — Compare each generator from eligibility through saved completion. Finish dungeon shared loot and restore guards, traps, runes, spawners and bosses for Cragrock Tower, Wight Fortress, Spirit Tree, Chiromaw Nest and the full Sludge Worm Dungeon and Pit of Decay. Check neighboring chunks, repeat visits and multiple players.
- [ ] **Client and integration** — Finish effects, shaders, particles, models, [GUI interaction checks and gallery connections](The-Betweenlands-modern/common/src/main/java/thebetweenlands/client/gui/), input, missing ambience triggers, entity music with each entity and menu music with the custom title screen. Audit commands, configuration, API, data fixes, compatibility hooks and original integrations (JEI, Hwyla and TMG). Record unavailable dependencies before choosing replacements.
- [ ] **Full parity review** — Reconcile IDs and their modern state mappings, assets, recipes, loot, advancements and handlers. Play the full progression on all three loaders, including dedicated joins, reconnects and saved-world upgrades. Check [reported bugs](BUGS.md) and follow the [parity rules](AGENTS.md#parity-rules) for unresolved differences.

## Keeping the original code across loaders and versions

1. **Start with the legacy class and its callers.** Preserve the `thebetweenlands` package tree, names, method boundaries, control flow and data where practical. Keep tick units, random draw order, AI priorities, damage, drops, layouts and original assets. Document where a vanilla mechanic replaces a workaround and how saved IDs and states map. For example, [WaterloggableBlock](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/block/WaterloggableBlock.java) uses vanilla `waterlogged` plus `water_type` to distinguish fresh, swamp and stagnant water.
2. **Keep one gameplay implementation.** Put shared logic and resources in [common](The-Betweenlands-modern/common/src/main/). Keep client classes isolated from server loading. The [root build](The-Betweenlands-modern/build.gradle) compiles these sources into each loader. Limit loader code to bootstrap, registrations, lifecycle and rendering callbacks, packet transport and platform types. Share decisions such as spawn rules and event timers.
3. **Keep version changes local.** Target 1.21.1 on JDK 21 for current work. When a second Minecraft version is selected, isolate only incompatible calls, mappings, mixin targets, codecs, rendering hooks, pack formats and metadata. Use version-specific sources or resources only where the shared implementation cannot compile or load unchanged. Keep loader and Minecraft version choices independent.
4. **Prove the next target before expanding it.** Reuse the same feature checks on each supported version and loader. Start with registration, one block and its saved state, a synced payload, a rendered entity and dimension travel. Compare IDs, state round trips and identical gameplay inputs with the original. Document incompatible save changes and migrations before claiming compatibility.

## Verification record

### Inventory menu checks

Compared 23 menu and 11 slot filenames, layouts, transfer routes, upgrade damage handling and steeping ingredients with 1.12.2. Corrected the single furnace transfer bounds to cover all 36 player slots. JDK 21 offline compilation passed for Fabric, Forge and NeoForge with station and vehicle integration.

A temporary Fabric singleplayer check invoked block use for 16 IDs, opened burner and upgrades through a Draeton storage adapter, and opened silk bundle, offhand helmet and chestplate through the handheld registry. All 21 screens matched server slot counts. Both sulfur furnace chambers smelted raw iron in 200 ticks and the second output survived block entity serialization. A Weedwood barrel accepted 1,000 mB of swamp water. Physical vehicle targeting, survival transfers, multiplayer, Forge and NeoForge runtime remain unchecked.

Earlier checks apply to the features and revisions named here. Refresh them when the relevant code changes. Use [the wrapper and launch instructions](AGENTS.md#modern-build) from `The-Betweenlands-modern/` for the smallest check that resolves an open question.

| Feature | Earlier evidence | Still open |
| --- | --- | --- |
| Shared loot | Use an isolated Fabric server under `build/shared-check/fabric-run`. From the modern project run `./gradlew --offline --project-cache-dir build/shared-check/gradle-cache -I tools/check_shared_loot.gradle :fabric:runSharedCheck` twice. Look for `SHARED CHECK first open` and then `SHARED CHECK restart passed`. | Check naturally placed inventories and other loaders. |
| Utilities | All 48 legacy utility source paths ported including physics. Three loaders compiled at `fa0d8f5`. | Check rendering, projection, teleport and floating resets in game. |
| Build and world | All three loader JARs built and fresh dedicated servers saved dimension chunks (`ccb1ccf`). Fabric seed `721118` covered 121 forced chunks and located a giant tree. | Current package and join checks after registry changes. Compare layouts under equivalent conditions. |
| Blocks | Fabric server checked stalactite taper, falling, Life Crystal loot and swamp-water restoration. Hanger cutout, Waystone facing and Spirit Tree support changes have source checks. | Check natural columns and old saves, Swamp Grass and reeds, both Hanger states on Forge and NeoForge, Waystone placement and reload. Verify tab icons, pagination and log variants. |
| Entities | Fabric exercised all 129 summons and 58 egg targets. The motion check sampled 98 model selections. Gecko and Swamp Hag have earlier gameplay checks. | Compare dedicated and integrated server tracking, visuals and save reloads. Check the Hag attachment and emissive eyes against 1.12.2. |
| Atmosphere | Fast and Fancy fallback sky and terrain fog checks covered all loaders. Fancy Fabric exercised sky fog domes in air and swamp water. | Matched 1.12.2 captures, ordinary water, Fabulous and remaining sky fog checks. |
| Audio | Fabric checked Deep Waters, surface and cave mixing, underwater and Spirit Tree ducking, fortress bounds and exit cleanup. Dimension music compiled across loaders. | Verify dedicated joins and Forge and NeoForge playback. Check the 100-tick delay, weighted selection without immediate repeats, 3,000–6,000-tick spacing, ambience interruption, resumption and exit. Present, mount, Floating Island and dungeon tracks need producers. |

### Rendering preview

Use [the entity tracker](ENTITIES.md) for the shared layers and remaining render work. The older `convert_entity_rendering.py` preview is separate from the integrated models. Its renderer drafts still require review before use.

From `The-Betweenlands-modern/`, use a fresh preview directory.

```sh
python3 tools/convert_entity_rendering.py ../The-Betweenlands/src/main/java/thebetweenlands/client/render build/entity-rendering-port
./gradlew --offline -I tools/check_entity_rendering.gradle :fabric:compileRenderingAttempt
```

Replace only the current handoff after each feature. Update the relevant milestone, counts and verification gaps when they change.
