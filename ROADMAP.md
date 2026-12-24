# The Betweenlands feature parity

Track the Minecraft 1.21.1 port against the supplied 1.12.2 Forge implementation. [PLAN.md](PLAN.md) holds the current handoff and implementation order. This file tracks what players can do, what remains and how to verify each feature.

**First survival milestone** — Find a Druid Circle in a fresh Overworld, earn four fragments, assemble the talisman, enter the Betweenlands and return through the linked portal after restarting the server. Keep this milestone open until the journey works without commands on Fabric, Forge and NeoForge.

## Reading and updating the tracker

- **Open** means the end-to-end path still needs investigation or implementation.
- **Partial** means some implementation exists. Counts describe coverage in the linked inventories, not gameplay completion.
- **Scoped check** means a specific scenario passed. The row names the limits of that evidence.
- **Verified** means the listed checks passed against the original on all applicable loaders and play modes. Link the evidence and record any intentional mappings under the [parity rules](AGENTS.md#parity-rules).

After each feature, update its row with the remaining gap and evidence. Split rows when parts reach different states. Record the revision, loader, singleplayer or dedicated server, scenario and result in the [verification record](PLAN.md#verification-record). Reopen affected checks when behavior changes.

## 1. Survival entry

| Feature | State and evidence | Remaining work and acceptance check |
| --- | --- | --- |
| Loader initialization | Partial · [Registry comparison](PLAN.md#registry-parity) | Align NeoForge with shared registration while retaining loader timing. Compare registry keys, debug world access and bucket behavior across loaders. |
| Dimension floor | Partial · [Bedrock report](BUGS.md) | Generate Betweenlands bedrock in fresh chunks. Check carvers and tree replacement leave the floor intact and existing chunks unchanged. |
| Structure placement | Partial · Per-feature seeds differ from legacy population | Trace a Swamplands giant tree from preceding random draws through rejected sites, coordinates and orientation. Compare the Overworld Druid Circle path separately. Match attempts and layouts under equivalent inputs. |
| Druid Circle encounter | Open | Connect the spawner, Dark Druid AI, attacks, visuals and fragment loot. Check activation range, spawn delays, caps and persistence after reload. |
| Talisman ritual | Open | Connect altar inventory, four-fragment recipe, spawner control and synchronized progress. Interrupt and restart the ritual with two players. Compare timing, ingredient consumption and output. |
| Portal travel | Open | Restore frame activation, portal tree and small portal generation, saved links, player cooldown and destination selection. Test blocked exits, dimension restrictions, two travelers, reconnect and return after restart. |

## 2. Living dimension

| Feature | State and evidence | Remaining work and acceptance check |
| --- | --- | --- |
| Terrain and biomes | Partial · Ten biome definitions | Compare water levels, scale, cave profiles, vegetation and sightlines in fresh chunks. Finish decorators and saved locations. Terrain may adapt to modern generation. Structure rules and layouts must match. |
| Natural spawning | Open | Restore biome entries and population caps. Start with Swamplands Gecko at weight 40, groups of 1–3, radius 32 and interval 600 ticks. Check bush hiding, then surface and cave Swamp Hags. Recheck rates with competing entries. |
| Weather and atmosphere | Partial · Dense Fog and Heavy Rain persist and sync | Test overlapping events, fades, fog, puddles, lighting and ambience on entry, late join and reload. Finish remaining events and effects in the [atmosphere plan](SKY_ATMOSPHERE_PLAN.md). |

## 3. Blocks, items and crafting

| Feature | State and evidence | Remaining work and acceptance check |
| --- | --- | --- |
| Blocks and drops | Partial · [Block inventory](BLOCKS_TODO.md) lists 580 matching IDs and one state mapping | Check the 122 newest registrations in the debug world and survival. Classify 223 IDs without loot tables against Java drops and intentional no-drop cases. Verify underwater goop retains fluid as waterlogged glowing goop. |
| Items and fluids | Partial · [Registry repair order](PLAN.md#registry-repair-order) | Restore custom and absent block items starting with barnacles. Check placement, pick block, creative visibility and old stacks. Compare bucket eligibility including Fog and Shallowbreath, fluid retention and tag compatibility. |
| Crafting and smelting | Partial · [Recipe inventory](RECIPES.md) lists 516 fixed, 23 special and 52 furnace recipes | Compare inputs, variants, remainders, output counts and fuel behavior. Trace the 279 workstation registration sites separately, including generated and configurable recipes. |
| Workstations and storage | Partial · [Station inventories, Weedwood grid, tank transfers and sulfur smelting](PLAN.md#inventory-menu-checks) | Check changed chest, offering and loot vessel IDs before migration. Finish machine recipes, timers, active states and automation. Test chunk reload and simultaneous access. |
| Menus | Partial · [23 menus and 11 slot classes](PLAN.md#inventory-menu-checks) with handheld, workstation and Draeton screen connections | Check armor damage, shift-click, shared crafting, fish outputs and persistence across loaders and multiplayer. |

## 4. Players, creatures and encounters

| Feature | State and evidence | Remaining work and acceptance check |
| --- | --- | --- |
| Decay | Scoped check · Default Fabric survival | Compare decay rates, recovery, HUD and gamerules across loaders. Check two players, death, respawn, dimension transfer and reconnect. |
| Equipment and survival effects | Open | Trace player storage and messages for equipment, rot smell, food sickness, corrosion, gems, aspects and herblore. Verify tools, farming and remedies through survival progression. Check swarm damage and bush exposure against HUD feedback. |
| Creature behavior | Partial · [Entity checklist](ENTITIES.md) covers 85 mob counterparts | Compare AI priorities, targeting, timing, damage, drops and rendering. Exercise Gecko Sap Spit, Hag worm throws, helper arrows, Peat Mummy riding, Wight possession and Hag mounting in combat. |
| Transport | Partial · [Draeton storage and menus](PLAN.md#inventory-menu-checks) with approximate interaction zones | Compare rowing, mount control and Draeton physics, fuel, upgrades and cargo. Check passenger synchronization, dismount and reload on a dedicated server. |
| Dungeons and bosses | Partial · Structure generation exists | Track Cragrock Tower, Wight Fortress, Spirit Tree, Chiromaw Nest, Sludge Worm Dungeon and Pit of Decay individually. Compare guards, traps, runes, spawners, boss phases, shared loot and saved completion across chunk boundaries and repeat visits with two players. |

## 5. Client, compatibility and final review

| Feature | State and evidence | Remaining work and acceptance check |
| --- | --- | --- |
| Interface | Scoped check · [Fabric preview details](PLAN.md#current-handoff) | Exercise title controls, terrain transitions, lore, naming and HUD in live play. Connect gallery catalog, frame interaction and selection sync. Verify input bindings and both other clients. |
| Visuals and audio | Partial · 355 sound IDs match. Some entities use empty renderers | Audit renderer choices, models, tints, particles, shaders, ambience triggers and entity and menu music. Recheck Waystone and swamp grass against [reported issues](BUGS.md). |
| Languages | Partial · Converter key mapping is incomplete | Preserve modern keys, resolve variant collisions and compare two preview conversions for all eight languages. Review duplicate keys and lost translations before applying. |
| Integrations and saves | Open | Audit commands, configuration, API, gamerules, packets, data fixes, advancements, loot and JEI, Hwyla and TMG hooks. Document unavailable dependencies and verify saved ID mappings on copies of existing worlds. |

### Release checks

Check each box only after linking a result for the full progression run. Include entry, survival crafting, encounters, loot, return travel and reload. Dedicated runs also cover late joins, concurrent interactions and reconnects.

| Loader | Singleplayer | Dedicated server | Saved-world upgrade | Evidence |
| --- | --- | --- | --- | --- |
| Fabric | ☐ | ☐ | ☐ | Pending |
| Forge | ☐ | ☐ | ☐ | Pending |
| NeoForge | ☐ | ☐ | ☐ | Pending |

Before closing parity, reconcile the original registries, handlers, resources and progression paths with the modern implementation. Record unresolved differences in [PLAN.md](PLAN.md) and review [BUGS.md](BUGS.md) alongside the playthrough results.
