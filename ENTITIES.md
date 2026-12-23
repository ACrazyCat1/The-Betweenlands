# Entity models, animations and effects

Use `/summon thebetweenlands:dark_druid ~ ~ ~` or substitute any ID below. In Creative, find the 58 original spawn eggs in the Betweenlands items tab. For example, `/give @s thebetweenlands:dark_druid_spawn_egg`.

Use `/blmodels` in a world on Fabric, Forge or NeoForge. Left and right cycle through 142 previews. Type a letter to jump by name, press Space to toggle a walking sample, drag to rotate and press Esc to close. This client command creates no entities or save data.

## Spawn and rendering status

For gameplay progress, see the [original mob class checklist](#original-mob-class-checklist). The legacy ID table below tracks rendering separately.

[EntityRegistry](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/registries/EntityRegistry.java) registers 78 mobs and 51 nonliving types on all loaders. [Renderer registration](The-Betweenlands-modern/common/src/main/java/thebetweenlands/client/render/entity/BetweenlandsEntityRenderers.java) binds 92 model renderers, 20 sprites, one procedural blockade and 16 helpers or particle sources without meshes. The [catalog](The-Betweenlands-modern/common/src/main/java/thebetweenlands/client/render/model/entity/EntityModelCatalog.java) supplies skins, overlays and part visibility.

Shared mobs and objects support model previews and summon tests. Some now have dedicated AI, ownership or projectile behavior. Natural spawning, most attacks, transport and encounter logic remain open. Use `/kill @e[type=thebetweenlands:dark_druid,sort=nearest,limit=1]` with the relevant ID to remove a test entity, including an invisible one.

Rendering status is independent of registration and gameplay.

- **Complete (7)** — Gecko or a deliberately empty legacy renderer.
- **Unfinished (120)** — A model, procedural effect, sprite or particle emitter is bound. Animation, placement, custom passes or visual comparisons remain.
- **Todo (2)** — Multipart hitboxes need their parent entity and delegated rendering. Summoned alone they draw nothing.

## Shared AI

The [AI package](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/ai) matches all 31 original Java paths. Mob classes register their own goals. [FlightMoveHelper](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/movement/FlightMoveHelper.java) provides flight movement, with overrides in Gas Cloud and Wight. The [registry](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/registries/EntityRegistry.java) creates 52 of 78 living types under their original names. The other 26 use a shared preview body.

- Dark Druids cast and teleport. Teleport moves the existing mob and keeps its UUID. The original replaced it. Teleport particles and a visual timing comparison remain open.
- Peat Mummies approach Shimmer Stones, prepare charges and save their state. Check emergence, melee reach and carried-stone drops.
- Wights can mount Hags or possess players. A Skull Mask ends player possession. Compare soul deflection, possession timing and particles in combat. Leeches attach and flee, Cave Fish form schools, Pyrads activate and shoot, and Matriarch droppings apply rot smell. Pyrads still use daylight for rift visibility and the droppings lack decay.
- Toads, Emberlings, Chiromaws and Tarminions use shared ownership and species goals. Chiromaw eggs incubate on Octine, request food from the loot table and transfer ownership on transformation. Compare riding, barb petrification and chain shock, nest integration and visual effects.
- Equip the Ring of Recruitment in the offhand and hold use on a mob with an empty main hand. Interact to cycle modes, sneak to dismiss, select a block to move or attack an enemy to direct combat. The original equipment inventory, blockade shortcut and HUD are outstanding.
- Timed player data drives rot smell, fumigant immunity and pheromone protection. Stagnant water and rotten Anadia expose players. Check the remaining sources including censers.
- A temporary Fabric GameTest checked the class and NBT round trip for all 78 living types. Selected gameplay checks covered targeting, timed scent, recruitment and refunds, saved ownership, taming, accelerated incubation and feeding, Leech avoidance, Cave Fish leader persistence, Pyrad activation, droppings impact and Wight mounting and mask release. Full multiplayer and client input checks remain open.

Keep each mob’s AI registration and state in its original class as it is ported. Use the checklist to distinguish a matching source file from gameplay coverage.

## Animation and effects

- **Joint motion** — [EntityMotions](The-Betweenlands-modern/common/src/main/java/thebetweenlands/client/render/model/animation/EntityMotions.java) binds the original pose calculations in-world and in the model browser. A headless check sampled 98 animated skin and part selections with movement, action inputs and a repeated initial frame. All changed pose and returned to their initial sample with finite coordinates.
- **Action inputs** — The shared entities accept an optional `Animation` compound of pose inputs. For example, `/summon thebetweenlands:dark_druid ~ ~ ~ {Animation:{Attack:1f}}` raises the casting arms. An input sets the pose and does not trigger gameplay. Use `/data remove entity @e[type=thebetweenlands:dark_druid,sort=nearest,limit=1] Animation` to restore the normal inputs.
- **World rendering** — Flight, swimming, riding, growth and squish transforms, firefly halos, Pyrad glow, energy and tar texture scroll, animated projectile textures, the rotating fortress blockade, Decay Pit shields and beams, and the volatile soul trail are wired.
- **Particles** — Jets, urchin spikes, falling-block dust and the gas cloud emit from client ticks. The urchin uses sprites pending its procedural spike mesh. The gas cloud still needs heat distortion. The Fabric vertex check skips particle-only renderers.
- **Unfinished** — AI, projectile impacts, riding controls and boss phases still need to supply their original inputs. Remaining work includes dynamic lights, stencil holes, procedural roots and worm hulls, multipart owners, equipment and rider rendering. Scrolling overlays use modern render types and need visual checks for blending and depth.

### Inspect action poses

Pass these fields inside the `Animation` compound. A fixed timer holds the corresponding pose. Timers supplied by the mob itself, such as idle blinking and firefly glow, advance normally. The model browser samples joint movement. Use summons for world transforms and effects.

| Entity | Example fields | What to inspect |
| --- | --- | --- |
| `chiromaw` | `Hanging:1b` | Inverted resting pose |
| `chiromaw_hatchling` | `Hungry:1b,Rise:40f,Food:"minecraft:apple"` | Raised head and floating food. Use `Transforming:1b,TransformTicks:25f` for a half-faded shell. |
| `chiromaw_hatchling` with `Variant:1` outside the compound | `HatchTick:55f` | Egg wobble |
| `chiromaw_matriarch` | `Landing:0.5f` | Blend between flight and landing |
| `barrishee` | `Screaming:1b,ScreamTicks:35f` | Mid-scream pose |
| `bubbler_crab_bubble` | `Impacted:1b` | Growth over the first 120 ticks |
| `splodeshroom` | `SwellCount:15f` | Swollen, shaking cap |
| `swarm` | `SwarmSize:0.5f` | Two insects instead of four |
| `weedwood_rowboat` | `RowForce:1f,Lantern:1b,LanternAngle:0.2f` | Moving oars and mounted lantern. Set `PortProgress` and `StarboardProgress` for fixed strokes. |
| `fortress_boss_blockade` | `TriangleSize:2f` | Eight scrolling shield layers and outline |
| `decay_pit_target` | `Progress:128f,EastBeam:0f` | Raise chain endpoints by one block and disable the east beam. |

## Variants

Use `/summon thebetweenlands:frog ~ ~ ~ {Variant:4}` for the poison skin. The shared bodies synchronize and save the integer `Variant`. Unknown indices display the first model. Frog, Greebling, Jellyfish and small Spirit Tree faces choose a random variant when unspecified.

| IDs | Variant order from zero |
| --- | --- |
| `frog`, `jellyfish` | Five skins each |
| `anadia` | Three sets of six skins in base, silver, purple, green, smoked, rotten order |
| `greebling`, `spirit_tree_face_small`, `tamed_spirit_tree_face` | First and second models |
| `chiromaw_hatchling` | Baby, egg, lightning, two blink frames, two lightning blink frames |
| `chiromaw_tame`, `draeton_chiromaw_tamed` | Normal, lightning |
| `cave_fish`, `crypt_crawler`, `emberling`, `wight` | Default then leader, biped, sleeping or frosty respectively |
| `fishing_spear`, `weedwood_rowboat`, `lurker_skin_raft` | Default then urchin tip, tarred or alternate raft respectively |
| `spirit_tree_face_mask`, `decay_pit_target` | Large then small mask, or target assembly then shield |

## Coverage and checks

- From `The-Betweenlands-modern/`, run `./gradlew --offline -I tools/check_entity_rendering.gradle :fabric:checkEntityMotion` with JDK 21 to check poses, finite transforms and reset behavior without launching the game.

- The 129 active [legacy registrations](The-Betweenlands/src/main/java/thebetweenlands/common/registries/EntityRegistry.java) include the nested `EntitySludgeMenace.DummyPart`. The table keeps legacy spellings. Model names omit the `Model` prefix.
- From `The-Betweenlands-modern/`, run `python3 tools/port_entity_models.py` to regenerate 92 layers from 2,498 cuboids. It leaves the hand-written Gecko, Swamp Hag and rower alone. Preserve hand edits in the generator for generated files.
- Additional previews include Puffin and Dark Light Skull from inactive registrations, Decay Pit Chain, the alternate Lurker Skin Raft mesh and three player poses. Colored and Volarkite reuse the modern player mesh. The colored preview uses a neutral tint. The rower uses separate forearms. Live player, armor and animation hooks remain unfinished.
- All three loader JARs built. A headless Fabric check baked 139 fixed-skin entries, emitted vertices and compared each mod texture with the legacy bytes. It also exercised all three player poses with wide and slim meshes. No side-by-side visual comparison yet. The browser uses full lighting and sample movement. It does not simulate gameplay.
- An isolated Fabric client and integrated server tested all 129 summons, entity NBT save and load, client synchronization, base texture lookup and vertex emission for 113 directly rendered types. All 58 egg items resolved to the expected type, spawned a mob through the egg spawn path and had a baked item model. The command test used no gravity, no AI and invulnerability to keep test entities in place.
- Forge and NeoForge client startup checks each resolved 129 renderers, 78 attribute sets and 58 correctly mapped eggs with baked models. Actual world spawning on these two loaders and dedicated server joins remain unverified.
- Tracking distances round up to whole chunks. Original update intervals are retained. Velocity behavior, dynamic hitboxes, variant-specific stats and migration of older saves remain open. Fabric logs missing data fixers for the mod entity IDs.

## Legacy IDs

| Legacy ID | Type | Egg | Binding | Status | Model or rendering work |
| --- | --- | --- | --- | --- | --- |
| `anadia` | Mob | Yes | Model | Unfinished | Anadia — Mixed head, body and tail skins |
| `angler` | Mob | Yes | Model | Unfinished | Angler |
| `angry_pebble` | Object | — | Sprite | Unfinished | 45-tick texture sequence, interpolation pending |
| `ash_sprite` | Mob | Yes | Model | Unfinished | AshSprite |
| `barrishee` | Mob | Yes | Model | Unfinished | Barrishee |
| `betweenlands_fish_hook` | Object | — | Model | Unfinished | BLFishHook |
| `betweenstone_pebble` | Object | — | Sprite | Unfinished | RenderBetweenstonePebbleProjectile — static texture only |
| `bl_arrow` | Object | — | Model | Unfinished | WormArrow — Worm variant only. Other arrows use textured quads |
| `bl_elexir` | Object | — | Sprite | Unfinished | RenderElixir — static texture only |
| `blood_snail` | Mob | Yes | Model | Unfinished | BloodSnail |
| `boulder_sprite` | Mob | Yes | Model | Unfinished | BoulderSprite — Procedural stalactites |
| `bubbler_crab` | Mob | Yes | Model | Unfinished | BubblerCrab |
| `bubbler_crab_bubble` | Object | — | Sprite | Unfinished | Impact swell, burst particles pending |
| `cave_fish` | Mob | Yes | Model | Unfinished | CaveFish |
| `cc_ground_spawner` | Mob | — | Sprite | Unfinished | RenderCCGroundSpawner — static texture only |
| `chiromaw` | Mob | Yes | Model | Unfinished | Chiromaw |
| `chiromaw_droppings` | Object | — | Model | Unfinished | ChiromawDroppings |
| `chiromaw_greebling_rider` | Mob | Yes | Model | Unfinished | Chiromaw |
| `chiromaw_hatchling` | Mob | — | Model | Unfinished | Egg wobble and fade, baby rise, blinking, wing flaps and food. Feeding and hatching triggers pending |
| `chiromaw_matriarch` | Mob | Yes | Model | Unfinished | ChiromawMatriarch |
| `chiromaw_tame` | Mob | — | Model | Unfinished | ChiromawTame |
| `crypt_crawler` | Mob | Yes | Model | Unfinished | CryptCrawler — Held equipment and pose switching |
| `dark_druid` | Mob | Yes | Model | Unfinished | Walk and casting arms driven by the spell timer, visual comparison pending |
| `decay_pit_target` | Object | — | Model | Unfinished | Plug, target, 16 orbiting shields and four scrolling chains. Encounter triggers and depth pass pending |
| `draeton` | Object | — | Model | Unfinished | Carriage and balloon — rigging, attachments, upgrades and leakage pending |
| `draeton_chiromaw_tamed` | Mob | — | Model | Unfinished | ChiromawTame |
| `draeton_dragonfly` | Mob | — | Model | Unfinished | DragonFly — Wing edge extrusion |
| `draeton_firefly` | Mob | — | Model | Unfinished | Firefly |
| `dragonfly` | Mob | Yes | Model | Unfinished | DragonFly — Wing edge extrusion |
| `dreadful_mummy` | Mob | Yes | Model | Unfinished | DreadfulMummy |
| `emberling` | Mob | — | Model | Unfinished | Emberling |
| `emberling_shaman` | Mob | Yes | Model | Unfinished | EmberlingShaman |
| `false_xp` | Object | — | Sprite | Unfinished | Orb color pulse, value-based sizing pending |
| `firefly` | Mob | Yes | Model | Unfinished | Glow timer, overlay and billboard. World light pending |
| `fish_bait_item` | Object | — | Sprite | Unfinished | Vanilla dropped item — static texture only |
| `fish_vortex` | Object | — | Invisible | Complete | No geometry in the original |
| `fishing_spear` | Object | — | Model | Unfinished | FishingSpear |
| `fishing_tackle_box_seat` | Object | — | Invisible | Complete | No geometry in the original |
| `flame_jet` | Mob | — | Particles | Unfinished | First-tick flame column |
| `fortress_boss` | Mob | Yes | Model | Unfinished | FortressBoss, SwordEnergy |
| `fortress_boss_blockade` | Mob | — | Procedural | Unfinished | Rotating triangle, scrolling layers and outline. Owner and hit reaction pending |
| `fortress_boss_projectile` | Object | — | Model | Unfinished | Pulsing scale and scrolling energy |
| `fortress_boss_spawner` | Mob | — | Model | Unfinished | Wight |
| `fortress_boss_teleporter` | Object | — | Model | Unfinished | FortressBoss |
| `fortress_boss_turret` | Mob | — | Model | Unfinished | Wight |
| `freshwater_urchin` | Mob | Yes | Model | Unfinished | FreshwaterUrchin |
| `frog` | Mob | Yes | Model | Unfinished | Jump timer and limb poses |
| `gallery_frame` | Object | — | Sprite | Unfinished | RenderGalleryFrame — static texture only |
| `gas_cloud` | Mob | Yes | Particles | Unfinished | Rolling cloud particles, heat haze pending |
| `gecko` | Mob | Yes | Model | Complete | Gecko |
| `glowing_goop` | Object | — | Sprite | Unfinished | Animated texture, dynamic light pending |
| `grapping_hook_node` | Object | — | Model | Unfinished | Shambler — Tongue tip only. Rope and hook passes remain |
| `greebling` | Mob | Yes | Model | Unfinished | Greebling |
| `greebling_coracle` | Mob | Yes | Model | Unfinished | GreeblingCoracle |
| `greebling_corpse` | Object | — | Model | Unfinished | GreeblingCorpse |
| `greebling_volarpad_floater` | Object | — | Model | Unfinished | GreeblingVolarpadFloater — Attach Volarpad block |
| `item_frame` | Object | — | Sprite | Unfinished | RenderBLItemFrame — static texture only |
| `jellyfish` | Mob | Yes | Model | Unfinished | Jellyfish |
| `jellyfish_cave` | Mob | Yes | Model | Unfinished | JellyfishCave |
| `large_sludge_worm` | Mob | Yes | Model | Unfinished | LargeSludgeWorm, TinyWormEggSac — Segment placement and procedural hull |
| `leech` | Mob | Yes | Model | Unfinished | Stretch and width from movement, riding and BloodConsumed |
| `lightning` | Object | — | Invisible | Complete | No geometry in the original |
| `lurker` | Mob | Yes | Model | Unfinished | Lurker |
| `lurker_skin_raft` | Object | — | Model | Unfinished | LurkerSkinShield |
| `mire_snail` | Mob | Yes | Model | Unfinished | MireSnail |
| `mire_snail_egg` | Mob | — | Model | Unfinished | MireSnailEgg |
| `mist_brige` | Mob | — | Invisible | Complete | No geometry in the original |
| `moving_spawner_hole` | Mob | Yes | Model | Unfinished | WallHole — Block UVs and stencil |
| `moving_wall` | Object | — | Model | Unfinished | MovingWall |
| `multipart_dummy` | Object | — | Invisible | Todo | RenderMultipartDummy — effect or owner rendering pending |
| `mummy_arm` | Mob | — | Model | Unfinished | MummyArm |
| `olm` | Mob | Yes | Model | Unfinished | Olm |
| `peat_mummy` | Mob | Yes | Model | Unfinished | PeatMummy |
| `predator_arrow_guide` | Object | — | Sprite | Unfinished | Target beam when Animation.TargetId resolves to a live entity ID. Automatic targeting pending |
| `pyrad` | Mob | Yes | Model | Unfinished | Hover, leaf visibility and glow from ActiveTicks and HitTicks |
| `pyrad_flame` | Object | — | Sprite | Unfinished | RenderPyradFlame — static texture only |
| `resurrection` | Object | — | Invisible | Complete | No geometry in the original |
| `rock_snot` | Mob | Yes | Model | Unfinished | RockSnot |
| `rock_snot_tendril` | Object | — | Model | Unfinished | RockSnotGrabber |
| `root_grabber` | Object | — | Sprite | Unfinished | RenderRootGrabber — static texture only |
| `root_sprite` | Mob | Yes | Model | Unfinished | RootSprite |
| `rope_node` | Object | — | Model | Unfinished | RopeNode |
| `sap_spit` | Object | — | Sprite | Unfinished | RenderSapSpit — static texture only |
| `shambler` | Mob | Yes | Model | Unfinished | Shambler |
| `shock` | Object | — | Invisible | Complete | No geometry in the original |
| `shockwave_block` | Object | — | Sprite | Unfinished | RenderShockwaveBlock — static texture only |
| `shockwave_sword_item` | Object | — | Sprite | Unfinished | RenderShockwaveSwordItem — static texture only |
| `silky_pebble` | Object | — | Sprite | Unfinished | 45-tick texture sequence, interpolation pending |
| `silt_crab` | Mob | Yes | Model | Unfinished | SiltCrab |
| `sludge` | Mob | Yes | Model | Unfinished | Sludge |
| `sludge_ball` | Object | — | Model | Unfinished | SludgeBall |
| `sludge_jet` | Object | — | Particles | Unfinished | Three staggered drip columns |
| `sludge_menace` | Mob | Yes | Model | Unfinished | WallHole — procedural hull, multipart effects and block UVs pending |
| `sludge_menace_multipart_dummy` | Object | — | Invisible | Todo | RenderMultipartDummy — effect or owner rendering pending |
| `sludge_wall_jet` | Object | — | Particles | Unfinished | Mud brick debris trail, hit event pending |
| `small_sludge_worm` | Mob | Yes | Model | Unfinished | SmolSludgeWorm — Segment placement |
| `smoll_sludge` | Mob | Yes | Model | Unfinished | SmollSludge |
| `snail_poison_jet` | Object | — | Particles | Unfinished | Red spell trail |
| `spike_wave` | Object | — | Sprite | Unfinished | RenderSpikeWave — static texture only |
| `spirit_tree_face_large` | Mob | — | Model | Unfinished | SpiritTreeFaceLarge |
| `spirit_tree_face_mask` | Object | — | Model | Unfinished | SpiritTreeFaceMaskLarge, SpiritTreeFaceMaskSmall |
| `spirit_tree_face_small` | Mob | — | Model | Unfinished | SpiritTreeFaceSmall1, SpiritTreeFaceSmall2 |
| `splodeshroom` | Mob | Yes | Model | Unfinished | Cap swelling and shake, proximity trigger pending |
| `spore_jet` | Object | — | Particles | Unfinished | Spinning, fading spore burst |
| `sporeling` | Mob | Yes | Model | Unfinished | Sporeling |
| `stalker` | Mob | Yes | Model | Unfinished | Stalker |
| `swamp_hag` | Mob | Yes | Model | Unfinished | SwampHag — Check duplicate attachment and eye pass |
| `swarm` | Mob | Yes | Model | Unfinished | Variable insect count, spread and forward drift |
| `sword_energy` | Object | — | Model | Unfinished | Pulsing scale and scrolling energy |
| `tamed_spirit_tree_face` | Mob | — | Model | Unfinished | SpiritTreeFaceSmall1, SpiritTreeFaceSmall2 |
| `tar_beast` | Mob | Yes | Model | Unfinished | TarBeast |
| `tarminion` | Mob | Yes | Model | Unfinished | Scrolling overlay, compare blending |
| `termite` | Mob | Yes | Model | Unfinished | Termite |
| `thrown_tarminion` | Object | — | Model | Unfinished | Tarminion |
| `tiny_sludge_worm` | Mob | Yes | Model | Unfinished | TinySludgeWorm — Segment placement |
| `tiny_sludge_worm_helper` | Mob | Yes | Model | Unfinished | TinySludgeWorm |
| `tiny_worm_egg_sac` | Mob | — | Model | Unfinished | TinyWormEggSac |
| `toad` | Mob | Yes | Model | Unfinished | GiantToad |
| `triggered_falling_block` | Mob | — | Particles | Unfinished | Dust from the occupied block above a gap, walkway mode via Walkway |
| `triggered_sludge_wall_jet` | Mob | Yes | Model | Unfinished | SludgeWallJet |
| `urchin_spike_aoe` | Object | — | Particles | Unfinished | Radial burst, 3D spike mesh pending |
| `volarkite` | Object | — | Model | Unfinished | Volarkite — Bind player and armor poses |
| `volatile_soul` | Object | — | Sprite | Unfinished | Four-position additive trail, needs projectile movement |
| `wall_lamprey` | Mob | Yes | Model | Unfinished | WallLamprey — surrounding wall and stencil pending |
| `wall_living_root` | Mob | Yes | Model | Unfinished | WallHole — Block UVs and procedural roots |
| `weedwood_rowboat` | Object | — | Model | Unfinished | Oar strokes, wave offsets and lantern. Rider, physics and lantern light pending |
| `wight` | Mob | Yes | Model | Unfinished | Wight |
| `wild_emberling` | Mob | Yes | Model | Unfinished | EmberlingWild |
| `worm_ground_spawner` | Mob | — | Sprite | Unfinished | RenderCCGroundSpawner — static texture only |

## Original mob class checklist

**49 of 85 original Java files have a matching modern file in `common.entity.mobs`.** This count includes nonliving types such as Volatile Soul and excludes living types in other packages. The left column links to the original sources.

- **Gameplay** (34) means the original class contains goals, interactions or combat behavior. These ports still need individual parity checks.
- **Setup only** (15) means the class currently provides attributes, gravity, variants, animation or effects. Gameplay remains open.
- **Shared mob** and **Shared object** indicate a missing original class. [EntityModelMob](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/EntityModelMob.java) stores model channels and loot state. [EntityModelObject](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/EntityModelObject.java) supports object previews.
- **Base missing** tracks unregistered base classes. **Inactive** tracks registrations commented out in the original.

| Original class | Active ID | Port status | Modern implementation |
|---|---|---|---|
| [EntityAnadia](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityAnadia.java) | `anadia` | Shared mob | EntityModelMob |
| [EntityAngler](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityAngler.java) | `angler` | Shared mob | EntityModelMob |
| [EntityAshSprite](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityAshSprite.java) | `ash_sprite` | Setup only | [EntityAshSprite](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/mobs/EntityAshSprite.java) |
| [EntityBarrishee](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityBarrishee.java) | `barrishee` | Shared mob | EntityModelMob |
| [EntityBloodSnail](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityBloodSnail.java) | `blood_snail` | Shared mob | EntityModelMob |
| [EntityBoulderSprite](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityBoulderSprite.java) | `boulder_sprite` | Shared mob | EntityModelMob |
| [EntityBubblerCrab](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityBubblerCrab.java) | `bubbler_crab` | Gameplay | [EntityBubblerCrab](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/mobs/EntityBubblerCrab.java) inherits [EntitySiltCrab](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/mobs/EntitySiltCrab.java) |
| [EntityCaveFish](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityCaveFish.java) | `cave_fish` | Gameplay | [EntityCaveFish](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/mobs/EntityCaveFish.java) |
| [EntityChiromaw](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityChiromaw.java) | `chiromaw` | Gameplay | [EntityChiromaw](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/mobs/EntityChiromaw.java) |
| [EntityChiromawGreeblingRider](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityChiromawGreeblingRider.java) | `chiromaw_greebling_rider` | Gameplay | [EntityChiromawGreeblingRider](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/mobs/EntityChiromawGreeblingRider.java) |
| [EntityChiromawHatchling](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityChiromawHatchling.java) | `chiromaw_hatchling` | Gameplay | [EntityChiromawHatchling](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/mobs/EntityChiromawHatchling.java) |
| [EntityChiromawMatriarch](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityChiromawMatriarch.java) | `chiromaw_matriarch` | Gameplay | [EntityChiromawMatriarch](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/mobs/EntityChiromawMatriarch.java) |
| [EntityChiromawTame](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityChiromawTame.java) | `chiromaw_tame` | Gameplay | [EntityChiromawTame](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/mobs/EntityChiromawTame.java) |
| [EntityClimberBase](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityClimberBase.java) | — | Base missing | — |
| [EntityCryptCrawler](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityCryptCrawler.java) | `crypt_crawler` | Shared mob | EntityModelMob |
| [EntityDarkDruid](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityDarkDruid.java) | `dark_druid` | Gameplay | [EntityDarkDruid](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/mobs/EntityDarkDruid.java) |
| [EntityDarkLight](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityDarkLight.java) | — | Inactive | Registration commented out in 1.12.2 |
| [EntityDragonFly](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityDragonFly.java) | `dragonfly` | Setup only | [EntityDragonFly](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/mobs/EntityDragonFly.java) |
| [EntityDreadfulMummy](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityDreadfulMummy.java) | `dreadful_mummy` | Shared mob | EntityModelMob |
| [EntityEmberling](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityEmberling.java) | `emberling` | Gameplay | [EntityEmberling](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/mobs/EntityEmberling.java) |
| [EntityEmberlingShaman](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityEmberlingShaman.java) | `emberling_shaman` | Shared mob | EntityModelMob |
| [EntityEmberlingWild](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityEmberlingWild.java) | `wild_emberling` | Shared mob | EntityModelMob, [ItemMisc](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/item/misc/ItemMisc.java) handles conversion |
| [EntityFirefly](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityFirefly.java) | `firefly` | Gameplay | [EntityFirefly](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/mobs/EntityFirefly.java) |
| [EntityFlameJet](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityFlameJet.java) | `flame_jet` | Setup only | [EntityFlameJet](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/mobs/EntityFlameJet.java) |
| [EntityFlyingCreature](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityFlyingCreature.java) | — | Base missing | — |
| [EntityFlyingMob](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityFlyingMob.java) | — | Base missing | — |
| [EntityFortressBoss](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityFortressBoss.java) | `fortress_boss` | Setup only | [EntityFortressBoss](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/mobs/EntityFortressBoss.java) |
| [EntityFortressBossBlockade](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityFortressBossBlockade.java) | `fortress_boss_blockade` | Setup only | [EntityFortressBossBlockade](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/mobs/EntityFortressBossBlockade.java) |
| [EntityFortressBossProjectile](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityFortressBossProjectile.java) | `fortress_boss_projectile` | Shared object | EntityModelObject |
| [EntityFortressBossSpawner](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityFortressBossSpawner.java) | `fortress_boss_spawner` | Setup only | [EntityFortressBossSpawner](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/mobs/EntityFortressBossSpawner.java) |
| [EntityFortressBossTeleporter](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityFortressBossTeleporter.java) | `fortress_boss_teleporter` | Shared object | EntityModelObject |
| [EntityFortressBossTurret](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityFortressBossTurret.java) | `fortress_boss_turret` | Setup only | [EntityFortressBossTurret](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/mobs/EntityFortressBossTurret.java) |
| [EntityFreshwaterUrchin](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityFreshwaterUrchin.java) | `freshwater_urchin` | Shared mob | EntityModelMob |
| [EntityFrog](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityFrog.java) | `frog` | Setup only | [EntityFrog](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/mobs/EntityFrog.java) |
| [EntityGasCloud](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityGasCloud.java) | `gas_cloud` | Gameplay | [EntityGasCloud](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/mobs/EntityGasCloud.java) |
| [EntityGecko](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityGecko.java) | `gecko` | Gameplay | [EntityGecko](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/mobs/EntityGecko.java) |
| [EntityGiantToad](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityGiantToad.java) | `toad` | Gameplay | [EntityGiantToad](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/mobs/EntityGiantToad.java) |
| [EntityGreebling](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityGreebling.java) | `greebling` | Setup only | [EntityGreebling](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/mobs/EntityGreebling.java) |
| [EntityGreeblingCoracle](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityGreeblingCoracle.java) | `greebling_coracle` | Gameplay | [EntityGreeblingCoracle](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/mobs/EntityGreeblingCoracle.java) |
| [EntityGreeblingVolarpadFloater](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityGreeblingVolarpadFloater.java) | `greebling_volarpad_floater` | Shared object | EntityModelObject |
| [EntityJellyfish](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityJellyfish.java) | `jellyfish` | Setup only | [EntityJellyfish](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/mobs/EntityJellyfish.java) |
| [EntityJellyfishCave](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityJellyfishCave.java) | `jellyfish_cave` | Shared mob | EntityModelMob |
| [EntityLargeSludgeWorm](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityLargeSludgeWorm.java) | `large_sludge_worm` | Shared mob | EntityModelMob |
| [EntityLeech](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityLeech.java) | `leech` | Gameplay | [EntityLeech](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/mobs/EntityLeech.java) |
| [EntityLurker](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityLurker.java) | `lurker` | Gameplay | [EntityLurker](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/mobs/EntityLurker.java) |
| [EntityMireSnail](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityMireSnail.java) | `mire_snail` | Shared mob | EntityModelMob |
| [EntityMireSnailEgg](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityMireSnailEgg.java) | `mire_snail_egg` | Setup only | [EntityMireSnailEgg](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/mobs/EntityMireSnailEgg.java) |
| [EntityMovingSpawnerHole](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityMovingSpawnerHole.java) | `moving_spawner_hole` | Setup only | [EntityMovingSpawnerHole](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/mobs/EntityMovingSpawnerHole.java) |
| [EntityMovingWallFace](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityMovingWallFace.java) | — | Base missing | — |
| [EntityMultipartDummy](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityMultipartDummy.java) | `multipart_dummy` | Shared object | EntityModelObject |
| [EntityMummyArm](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityMummyArm.java) | `mummy_arm` | Shared mob | EntityModelMob |
| [EntityOlm](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityOlm.java) | `olm` | Shared mob | EntityModelMob |
| [EntityPeatMummy](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityPeatMummy.java) | `peat_mummy` | Gameplay | [EntityPeatMummy](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/mobs/EntityPeatMummy.java) |
| [EntityPuffin](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityPuffin.java) | — | Inactive | Registration commented out in 1.12.2 |
| [EntityPyrad](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityPyrad.java) | `pyrad` | Gameplay | [EntityPyrad](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/mobs/EntityPyrad.java) |
| [EntityRockSnot](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityRockSnot.java) | `rock_snot` | Gameplay | [EntityRockSnot](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/mobs/EntityRockSnot.java) |
| [EntityRockSnotTendril](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityRockSnotTendril.java) | `rock_snot_tendril` | Shared object | EntityModelObject |
| [EntityRootSprite](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityRootSprite.java) | `root_sprite` | Gameplay | [EntityRootSprite](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/mobs/EntityRootSprite.java) |
| [EntityShambler](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityShambler.java) | `shambler` | Gameplay | [EntityShambler](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/mobs/EntityShambler.java) |
| [EntitySiltCrab](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntitySiltCrab.java) | `silt_crab` | Gameplay | [EntitySiltCrab](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/mobs/EntitySiltCrab.java) |
| [EntitySludge](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntitySludge.java) | `sludge` | Setup only | [EntitySludge](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/mobs/EntitySludge.java) |
| [EntitySludgeJet](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntitySludgeJet.java) | `sludge_jet` | Shared object | EntityModelObject |
| [EntitySludgeMenace](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntitySludgeMenace.java) | `sludge_menace` | Gameplay | [EntitySludgeMenace](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/mobs/EntitySludgeMenace.java) |
| [EntitySludgeWorm](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntitySludgeWorm.java) | `small_sludge_worm` | Shared mob | EntityModelMob |
| [EntitySmollSludge](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntitySmollSludge.java) | `smoll_sludge` | Setup only | [EntitySmollSludge](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/mobs/EntitySmollSludge.java) |
| [EntitySpiritTreeFace](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntitySpiritTreeFace.java) | — | Base missing | — |
| [EntitySpiritTreeFaceLarge](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntitySpiritTreeFaceLarge.java) | `spirit_tree_face_large` | Gameplay | [EntitySpiritTreeFaceLarge](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/mobs/EntitySpiritTreeFaceLarge.java) |
| [EntitySpiritTreeFaceSmall](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntitySpiritTreeFaceSmall.java) | `spirit_tree_face_small` | Gameplay | [EntitySpiritTreeFaceSmall](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/mobs/EntitySpiritTreeFaceSmall.java) |
| [EntitySpiritTreeFaceSmallBase](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntitySpiritTreeFaceSmallBase.java) | — | Base missing | — |
| [EntitySporeJet](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntitySporeJet.java) | `spore_jet` | Shared object | EntityModelObject |
| [EntitySporeling](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntitySporeling.java) | `sporeling` | Gameplay | [EntitySporeling](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/mobs/EntitySporeling.java) |
| [EntityStalker](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityStalker.java) | `stalker` | Shared mob | EntityModelMob |
| [EntitySwampHag](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntitySwampHag.java) | `swamp_hag` | Gameplay | [EntitySwampHag](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/mobs/EntitySwampHag.java) |
| [EntitySwarm](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntitySwarm.java) | `swarm` | Gameplay | [EntitySwarm](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/mobs/EntitySwarm.java) |
| [EntityTamedSpiritTreeFace](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityTamedSpiritTreeFace.java) | `tamed_spirit_tree_face` | Setup only | [EntityTamedSpiritTreeFace](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/mobs/EntityTamedSpiritTreeFace.java) |
| [EntityTarBeast](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityTarBeast.java) | `tar_beast` | Gameplay | [EntityTarBeast](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/mobs/EntityTarBeast.java) |
| [EntityTarminion](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityTarminion.java) | `tarminion` | Gameplay | [EntityTarminion](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/mobs/EntityTarminion.java) |
| [EntityTermite](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityTermite.java) | `termite` | Shared mob | EntityModelMob |
| [EntityTinySludgeWorm](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityTinySludgeWorm.java) | `tiny_sludge_worm` | Shared mob | EntityModelMob |
| [EntityTinySludgeWormHelper](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityTinySludgeWormHelper.java) | `tiny_sludge_worm_helper` | Shared mob | EntityModelMob |
| [EntityVolatileSoul](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityVolatileSoul.java) | `volatile_soul` | Gameplay | [EntityVolatileSoul](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/mobs/EntityVolatileSoul.java) |
| [EntityWallFace](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityWallFace.java) | — | Base missing | — |
| [EntityWallLamprey](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityWallLamprey.java) | `wall_lamprey` | Gameplay | [EntityWallLamprey](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/mobs/EntityWallLamprey.java) |
| [EntityWallLivingRoot](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityWallLivingRoot.java) | `wall_living_root` | Gameplay | [EntityWallLivingRoot](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/mobs/EntityWallLivingRoot.java) |
| [EntityWight](The-Betweenlands/src/main/java/thebetweenlands/common/entity/mobs/EntityWight.java) | `wight` | Gameplay | [EntityWight](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/entity/mobs/EntityWight.java) |
