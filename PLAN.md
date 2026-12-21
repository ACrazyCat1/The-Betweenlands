# The Betweenlands 1.21.1 Port Plan

## Current Handoff

- **Done** — Registered source and flowing Swamp Water, Stagnant Water, Tar, and Rubber on Fabric, Forge, and NeoForge. Tar and Stagnant Water now fill their existing pools and structure placements under the legacy block IDs. Rubber has no natural placement in the legacy generators. Reused the original still, flowing, and bucket sprites.
- **Verified** — Compiled all three loaders with JDK 21. On each loader, fresh Betweenlands chunks at seed `721118` saved level-zero Swamp Water, Stagnant Water, and Tar. Server checks confirmed Rubber falls and water contact creates Solid Tar.
- **Open** — Client visuals, bucket interactions, exact 1.12.2 flow and movement parity, and individual structure placements still need in-game verification. Stagnant Water's decay and rot smell, Tar Beast immunity, Marsh Runner Boots, rubber taps, and the legacy bucket and container-only fluids depend on their corresponding systems.
- **Next** — Compare giant tree placement and layout against legacy `common/world/gen/feature/tree/WorldGenGiantTree.java`. [BLOCKS_TODO.md](The-Betweenlands-modern/BLOCKS_TODO.md) tracks remaining block work.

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
