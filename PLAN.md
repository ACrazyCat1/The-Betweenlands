# The Betweenlands 1.21.1 Port Plan

## Current Handoff

- **Done** — The empty Minecraft 1.21.1 mod (`thebetweenlands`, Java 21) has Forge, NeoForge, and Fabric modules, shared Java and resources under `The-Betweenlands-modern/common/src/main/`, and IntelliJ client run configurations under `The-Betweenlands-modern/.run/`. Porting has yet to begin. Work from the local `main` branch. The read-only legacy checkout is at `eafac1c217cdf304d477b025708e0dadf82b6953`.
- **Verified** — Gradle 8.14.3 starts in version mode, and all three entry points compiled against their loader APIs. A local Fabric client run before the shared-source change discovered `thebetweenlands 0.1.0`, initialized rendering, and shut down.
- **Open** — The full build with shared sources, Forge and NeoForge clients, and all three dedicated server launches still need verification. The agent sandbox blocked Gradle's startup socket. A separate local Gradle invocation reached the daemon and ran out of Java heap.
- **Next** — From `The-Betweenlands-modern/`, run the wrapper build with JDK 21 in an environment where Gradle can start. Investigate the daemon heap if the local failure recurs, then verify the three loader JARs and the outstanding client and server launches using [AGENTS.md](AGENTS.md).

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
