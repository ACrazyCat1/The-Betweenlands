# The Betweenlands 1.21.1 Port Plan

## Current Handoff

- **Done** — Ported the Betweenlands dimension soundtrack with the original 100-tick initial delay, weighted selection without immediate repeats, and 3,000–6,000-tick track spacing. Ambience can interrupt playback.
- **Verified** — Compiled Fabric, Forge, and NeoForge. The existing dimension and menu sound definitions and all 19 OGG files match the legacy originals.
- **Open** — In-game playback is unverified. Menu music awaits the custom Betweenlands title screen by request. Entity music awaits its corresponding entity ports.
- **Next** — Check dimension entry, ambience interruption and resumption, and dimension exit in a development client.

### Previous block handoff

- **Done** — Set unseeded and seeded hanger block models to use the legacy cutout render layer on Forge and NeoForge.
- **Verified** — Checked that every model referenced by the hanger blockstate uses cutout, including both seeded overlays. Fabric already assigns cutout to hanging plants.
- **Open** — Hanger rendering still needs an in-game check on Forge and NeoForge. Waystone placement, generation, and saved-world rendering also remain pending.
- **Next** — Check both hanger states in Forge and NeoForge development worlds.

### Client ambience

- **Done** — Ported the legacy client ambience package and track registrations. Fabric, Forge, and NeoForge clients use the shared mixer and receive ambience locations from the server. Existing Wight Fortress and Spirit Tree saves retain their location origins.
- **Verified** — Compiled all three loaders on JDK 21. All 16 referenced sound definitions and OGG assets match 1.12.2. An isolated Fabric client verified Deep Waters, the surface/cave mix, underwater ducking, synced fortress and boss room bounds, Spirit Tree ducking, and track cleanup after dimension exit.
- **Open** — Dense Fog, Blood Sky, Spook, Winter, and Snowfall need synchronized environmental events. Present, mount, Floating Island, Sludge Worm Dungeon, and Pit of Decay tracks need their original block entity, entities, or location producers. Dedicated-server joins and Forge and NeoForge playback need runtime checks.
- **Next** — Wire Dense Fog to the shared ambience event input when its server event and client synchronization are ported.

### Sky fog domes

- **Done** — Ported the three legacy sky fog domes with the original fog texture, motion and opacity. Fancy and Fabulous use the pass, with linear view-depth fog in dry air and exponential fog in swamp water.
- **Verified** — Compiled Fabric, Forge and NeoForge on JDK 21. An isolated Fancy Fabric client checked the shader after real sky draws in dry air and in swamp water with and without Water Breathing.
- **Open** — Matched legacy captures, Forge and NeoForge sky fog draws, and Fast and Fabulous checks remain pending. Ordinary water currently uses the linear sky fog path. The Marsh and cave terrain fog comparisons also remain open.
- **Next** — Compare the sky fog horizon and animated layers with 1.12.2 at matched camera settings.

### Stalactites

- **Done** — Ported Stalactite and Life Crystal Stalactite to pointed dripstone with their existing block IDs, legacy textures, and cave and ore placement rules. Restored the Stalactite inventory icon and set the Life Crystal Stalactite to use stone sounds.
- **Verified** — Compiled Fabric, Forge, and NeoForge on JDK 21. An isolated Fabric server confirmed taper updates, falling after support removal, Life Crystal loot, and swamp-water restoration.
- **Open** — Inspect both models in-game and verify natural generation and old columns on reload. Verify the ore variant in the Blocks tab. Gem Singer and Life Crystal recharge and durability visuals remain open.
- **Next** — Check generated cave formations from `CaveBiomeDecorator.java` and submerged crystal columns from `OreGens.java` in a fresh Betweenlands world.

### Rendering conversion preview

- **Done** — Scanned 401 legacy renderer and model files. The isolated preview under `The-Betweenlands-modern/build/entity-rendering-final` contains 116 port candidates and 105 geometry or renderer drafts. Its `report.json` lists 178 manual ports and the two existing Gecko classes.
- **Verified** — Independent runs generated identical outputs. The Fabric 1.21.1 classpath compiled all 221 preview sources on JDK 21 without adding them to a mod source set.
- **Open** — Candidates need visual checks and entity bindings. Drafts retain only matched geometry or base renderer setup. Custom animation, render layers, vertex submission, and legacy baked-model APIs still require manual work.
- **Next** — Review the animated Root Sprite pair against legacy and integrate it when its entity is available.

From `The-Betweenlands-modern`, generate into a fresh preview directory and compile it with:

```sh
python3 tools/convert_entity_rendering.py ../The-Betweenlands/src/main/java/thebetweenlands/client/render build/entity-rendering-port
./gradlew --offline -I tools/check_entity_rendering.gradle :fabric:compileRenderingAttempt
```

### Gecko renderer verification

- **Done** — Ported the Gecko model and animations and registered its client renderer on Fabric, Forge, and NeoForge. The renderer uses the original texture and shadow radius.
- **Verified** — Compiled all three loaders on JDK 21. Fabric loaded a copy of the affected save and summoned a Gecko near the player without reproducing the missing-renderer crash.
- **Open** — Forge and NeoForge client launch checks and animation parity checks are pending. Natural spawning and Sap Spit registration remain open. Bush collision and rustle changes are in the existing untracked plant files.
- **Next** — Verify a summoned Gecko in the Forge and NeoForge clients.

### Creative inventory

- **Done** — Reorganized the six shared tabs into the legacy `thebetweenlands.client.tab` class layout, with loader registration in `common.registries.CreativeTabRegistry`. Moved logs to Blocks and restored the all-bark and tarred entries supported by the modern log states.
- **Verified** — Compared the log constructors and inventory variants with 1.12.2. Fabric, Forge, and NeoForge compiled with JDK 21.
- **Open** — Check the creative inventory in-game. Items, Gear, Specials, and Herblore use temporary icons pending the original item ports. Specials is empty until its items are ported. Grass and reed visuals and the sound bootstrap still need their previous launch checks.
- **Next** — Open the creative inventory on each loader and check tab pagination, icons, and representative entries.

## Milestones

Each checkbox covers multiple possible sessions. Pick one feature at a time and bring its assets, data, and tests along with it. Split large milestones by registry family, biome, structure, or encounter. Check a box only when its full scope is verified.

- [ ] **Foundation** — Establish the build, client and server entry points, registration patterns, and a repeatable test setup.
- [ ] **Content** — Start with one terrain block from registration through rendering, placement, drops, and reload. Expand to blocks, items, fluids, block entities, and their associated recipes and loot.
- [ ] **Dimension** — Port portal travel, return routing, world and location storage, biomes, terrain, caves, vegetation, ores, lighting, fog, ambience, and environmental events. See the [sky and atmosphere plan](SKY_ATMOSPHERE_PLAN.md).
- [ ] **Player systems** — Port persistent state, networking, inventories, menus, equipment, decay, food sickness, corrosion, herblore, and related progression.
- [ ] **Entities** — Port spawning, movement, AI, combat, projectiles, mounts, and vehicles. Verify each entity's model, animation, sounds, drops, and saved state.
- [ ] **Structures and bosses** — Trace each placement decision from biome decoration to generation and location storage. Port layouts, traps, puzzles, encounter triggers, boss phases, rewards, and completion state together across sessions.
- [ ] **Parity audit** — Compare registries and assets, then check remaining handlers, commands, configuration, integrations, API hooks, advancements, and client effects. Play through progression in singleplayer and multiplayer.

## Verification

Use the legacy `src/main/java/thebetweenlands/common/registries/` and `src/main/resources/assets/thebetweenlands/` as indexes. Check behavior beyond registration.

- For mobs and bosses, compare identical starting conditions, tick timings, target changes, damage, and phase boundaries. Check save/reload and synchronization.
- For structures, compare eligibility, chance, spacing, terrain checks, orientation, and block placement under equivalent inputs. Test chunk boundaries and repeat visits.
- For terrain, compare representative views and measurements of water levels, landforms, biome transitions, cave density, and sightlines. Record intentional terrain differences.
- For assets, compare source files where formats match and inspect rendered or audible results after conversion.

Keep the handoff short. Name the last verified feature, the check and result, any open gaps, and the next task with its source path.
