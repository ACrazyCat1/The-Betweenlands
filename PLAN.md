# The Betweenlands 1.21.1 Port Plan

## Current Handoff

- **Done** — Ported 50 of the 101 blocks in Trees and plants, including soil and support checks, single- and double-height harvesting, moss and lichen, fallen-leaf piles, log variants, and the Sap and Rubber Tree saplings and generators. Legacy block coverage is 315 of 581 IDs.
- **Verified** — The JDK 21 build passed on all three loaders. Five Fabric dedicated-server checks covered placement, tool drops, log item round trips, moss support, leaf piles, Sap Tree obstruction retry, and Rubber Tree growth and connections. The Fabric client baked models for 290 blockstates and their block items.
- **Open** — [BLOCKS_TODO.md](The-Betweenlands-modern/BLOCKS_TODO.md) tracks remaining IDs and parity gaps. Seasonal models, client visuals, farming and fog sources, tool integration, still need verification or implementation.
- **Next** — Port Poison Ivy and Thorns from legacy `common/block/plant/BlockVineBL.java`, then wire Poison Ivy into the Nibbletwig and Weedwood Tree generators.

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
