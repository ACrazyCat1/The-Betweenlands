# The Betweenlands 1.21.1 Port Plan

## Current Handoff

- **Done** — Registered 56 of 101 Trees and plants IDs, including plants, moss, vines, fallen leaves, log variants, and the Sap, Rubber, Weedwood, and Nibbletwig Tree saplings and generators. The modern registry covers 321 of 581 legacy IDs.
- **Verified** — The three-loader JDK 21 build passed. Seven Fabric dedicated-server checks covered plant placement and harvesting, log state round trips, moss support, leaf piles, thorn damage, Sap Tree obstruction retry, and the four tree generators. The Fabric client baked models for 366 blockstates and their block items.
- **Open** — [BLOCKS_TODO.md](The-Betweenlands-modern/BLOCKS_TODO.md) lists 45 remaining Trees and plants IDs and the open parity work for registered blocks. Seasonal models, particles, farming, and tool integration remain open.
- **Next** — Port legacy `common/block/terrain/BlockHanger.java` and its seeded item variant, then use Hanger in `common/world/gen/feature/tree/WorldGenHearthgroveTree.java`.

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
