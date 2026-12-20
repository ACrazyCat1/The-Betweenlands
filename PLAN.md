# The Betweenlands 1.21.1 Port Plan

## Current Handoff

- **Done** — Added `thebetweenlands:debug` on Forge, NeoForge, and Fabric. Select **Betweenlands Debug** from the regular World Type list. The spectator preset lays out every currently registered Betweenlands blockstate at Y=70 in registry ID order above a barrier floor at Y=60.
- **Verified** — The JDK 21 three-loader build passed. Server-side smoke checks on all three loaders confirmed the block grid, barrier floor, and protection against edits. Fabric's regular World Type button reaches the preset without Alt. Fabric and NeoForge reopened pre-fix saves and rendered only Betweenstone, using the stored chunk states.
- **Open** — Inspect blocks with multiple states as they land. Betweenstone's creative tab still needs the Swamp Grass icon, and its explosion loot still needs a parity decision. The converter in commit `6f62f27` has 395 more preview blockstates, 224 manual ports, and 78 inventory variants to review.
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
