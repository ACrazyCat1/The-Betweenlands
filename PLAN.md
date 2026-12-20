# The Betweenlands 1.21.1 Port Plan

## Current Handoff

- **Done** — Commit `de9a6b8` added `The-Betweenlands-modern/tools/convert_models.py`. Run the preview command in `AGENTS.md` to regenerate the converted models. The existing item model, texture, and sound imports are staged separately.
- **Verified** — The Minecraft 1.21.1 model parser accepted 2,119 preview models. All 623 block outputs match the existing modern models. Vanilla references resolve, and geometry, display transforms, and override predicates match the legacy input. The dry run, repeat conversion, and JDK 21 build passed with `./gradlew build --offline -Dorg.gradle.jvmargs=-Xmx3g`.
- **Open** — The converter skips 50 JSON files using the legacy custom loader, 17 supporting `.mlmeta` files, and `item/item_frame_wood.json` because its bare `item_frame` texture is ambiguous. Another 35 converted models use `builtin/entity` and need item renderers. Item rendering also needs the missing `block/carved_cragrock` and `block/edge_moss` parents, textures, generated corrosion sprites, and predicate registration. In-game rendering, Forge and NeoForge client launches, and dedicated server launches are unverified.
- **Next** — Port the seven referenced PNGs and their metadata from legacy `assets/thebetweenlands/textures/fluids/` and `textures/tiles/`, add them to the blocks atlas, and verify block texture resolution.

## Milestones

Each checkbox covers multiple possible sessions. Pick one feature at a time and bring its assets, data, and tests along with it. Split large milestones by registry family, biome, structure, or encounter. Check a box only when its full scope is verified.

- [ ] **Foundation** — Establish the build, client and server entry points, registration patterns, and a repeatable test setup.
- [ ] **Content** — Start with one terrain block from registration through rendering, placement, drops, and reload. Expand to blocks, items, fluids, block entities, and their associated recipes and loot.
- [ ] **Dimension** — Port portal travel, return routing, world and location storage, biomes, terrain, caves, vegetation, ores, lighting, fog, ambience, and environmental events.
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
