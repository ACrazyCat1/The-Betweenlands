# The Betweenlands 1.21.1 Port Plan

## Current Handoff

- **Done** — Ported the Gecko entity, its player avoidance and rain goals, hiding and bush rustle, Sap Spit interaction, and empty loot table. The shared entity registry remains available for user entries.
- **Verified** — Compared the entity and goals against legacy sources and compiled Fabric, Forge, and NeoForge on JDK 21.
- **Open** — Gecko registration, default attribute binding, rendering, and in-game checks are pending. Sap Spit needs its item registration. Bush collision and rustle changes are in the existing untracked plant files.
- **Next** — Register `gecko` with dimensions 0.75 × 0.35, tracking range 4 chunks, update interval 1, and bind `EntityGecko.createAttributes()`.

### Outstanding creative inventory checks

- **Done** — Registered all six legacy creative tabs on Fabric, Forge, and NeoForge and categorized the currently ported items. Blocks and Plants use the original Swamp Grass and Mire Coral icons.
- **Verified** — Compared tab definitions and item assignments with legacy sources. Fabric, Forge, and NeoForge compiled with JDK 21.
- **Open** — Verify the creative inventory in-game. Specials is visible and empty until its items are ported. Items, Gear, Specials, and Herblore use temporary icons pending the original item ports. Legacy metadata variants still need their corresponding item behavior. Grass and reed visuals and the sound bootstrap still need their previous launch checks.
- **Next** — Open the creative inventory on each loader and check tab pagination, icons, and representative entries.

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
