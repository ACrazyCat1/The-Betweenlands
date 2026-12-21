# The Betweenlands 1.21.1 Port Plan

## Current Handoff

- **Done** — Ported waterlogging for pebble piles, kelp, corals, water weeds, roots, aquatic flower stalks, barnacles, glowing goop, and Life Crystal stalactites. New pebble and root placements use their shared IDs. Existing submerged IDs remain readable. [BLOCKS_TODO.md](The-Betweenlands-modern/BLOCKS_TODO.md) tracks remaining behaviors.
- **Verified** — Shared Java compiled on Fabric, Forge, and NeoForge. Fabric saved all 50 fresh chunks across Patchy Islands, Coarse Islands, and Deep Waters on seed `-1257240737286475326`. Saved aquatic palettes used waterlogged states. Unsupported pebble piles restored all three source types, and the four-pebble state dropped four pebbles.
- **Open** — Client rendering, player bucket use, and kelp growth were unverified. Pebble and barnacle model rotations use the angles supported by block JSON. Wet root models are static. Barnacle farming, paired-flower placement, goop throwing, stalactite loot, and ambient particles still need parity work.
- **Next** — Trace crab pot and filter waterlogging alongside their catch and bait behavior in legacy `common/block/container/BlockCrabPot.java` and `BlockCrabPotFilter.java`. Keep the maze's collapsing `mud_tiles_water` trap with maze work.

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
