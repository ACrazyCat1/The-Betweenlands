# The Betweenlands 1.21.1 Port Plan

## Current Handoff

- **Done** — Integrated the previous 1.21.1 terrain, biome layers, carvers, decorators, and structure generators behind the imported worldgen JSON. Registered their codec types, terrain blocks, and Swamp Water on Fabric, Forge, and NeoForge. Reused this port's log, leaf, and plant states where the generators place existing blocks.
- **Verified** — Packaged all three loader JARs with the JDK 21 wrapper. Fresh dedicated servers generated and saved Betweenlands chunks on Fabric, Forge, and NeoForge. The Fabric test at seed `721118` covered 121 forced chunks and located a giant tree. Saved chunk palettes contained both terrain stones, Swamp Water, underground air, and Weedwood leaves.
- **Open** — Client visuals, structure-by-structure placement and layout parity, structure loot, mob spawning, and ambience playback remain unverified or pending. The import uses vanilla Overworld dimension effects. Use a fresh world to inspect terrain because chunks saved with the earlier void generator persist.
- **Next** — Compare the imported structure generators with legacy placement and layout rules, starting with `common/world/gen/feature/tree/WorldGenGiantTree.java`. [BLOCKS_TODO.md](The-Betweenlands-modern/BLOCKS_TODO.md) tracks remaining block work.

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
