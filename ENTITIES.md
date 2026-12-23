# Entity models and textures

Use `/summon thebetweenlands:dark_druid ~ ~ ~` or substitute any ID below. In Creative, find the 58 original spawn eggs in the Betweenlands items tab. For example, `/give @s thebetweenlands:dark_druid_spawn_egg`.

Use `/blmodels` in a world on Fabric, Forge or NeoForge. Left and right cycle through 142 previews. Type a letter to jump by name, drag to rotate and press Esc to close. This client command creates no entities or save data.

## Spawn and rendering status

[EntityRegistry](The-Betweenlands-modern/common/src/main/java/thebetweenlands/common/registries/EntityRegistry.java) registers 78 mobs and 51 nonliving types on all loaders. [Renderer registration](The-Betweenlands-modern/common/src/main/java/thebetweenlands/client/render/entity/BetweenlandsEntityRenderers.java) binds 92 model renderers, 22 textured sprites and 15 invisible helpers or effect sources. The [catalog](The-Betweenlands-modern/common/src/main/java/thebetweenlands/client/render/model/entity/EntityModelCatalog.java) supplies skins, overlays and part visibility.

Gecko and Swamp Hag keep their existing gameplay. The other types use persistent mobs without species-specific goals or stationary objects. They can be summoned for inspection. Natural spawning, attacks, loot, projectiles, transport and encounter logic remain separate work. Use `/kill @e[type=thebetweenlands:dark_druid,sort=nearest,limit=1]` with the relevant ID to remove a test entity, including an invisible one.

Rendering status is independent of registration and gameplay.

- **Complete (7)** — Gecko or a deliberately empty legacy renderer.
- **Unfinished (113)** — A mesh or sprite is bound. Animation, placement, custom passes or visual comparisons remain.
- **Todo (9)** — A particle effect, delegate or owner is needed. These types currently draw nothing.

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

- The 129 active [legacy registrations](The-Betweenlands/src/main/java/thebetweenlands/common/registries/EntityRegistry.java) include the nested `EntitySludgeMenace.DummyPart`. The table keeps legacy spellings. Model names omit the `Model` prefix.
- From `The-Betweenlands-modern/`, run `python3 tools/port_entity_models.py` to regenerate 92 layers from 2,498 cuboids. It leaves the hand-written Gecko, Swamp Hag and rower alone. Preserve hand edits in the generator for generated files.
- Additional previews include Puffin and Dark Light Skull from inactive registrations, Decay Pit Chain, the alternate Lurker Skin Raft mesh and three player poses. Colored and Volarkite reuse the modern player mesh. The colored preview uses a neutral tint. The rower uses separate forearms. Live player, armor and animation hooks remain unfinished.
- All three loaders compiled. A headless Fabric check baked 139 fixed-skin entries, emitted vertices and compared each mod texture with the legacy bytes. It also exercised all three player poses with wide and slim meshes. No side-by-side visual comparison yet. Static previews use full lighting and do not simulate gameplay state or timing.
- An isolated Fabric client and integrated server tested all 129 summons, entity NBT save and load, client synchronization, base texture lookup and vertex emission for the 114 visible types. All 58 egg items resolved to the expected type, spawned a mob through the egg spawn path and had a baked item model. The command test used no gravity, no AI and invulnerability to keep test entities in place.
- Forge and NeoForge client startup checks each resolved 129 renderers, 78 attribute sets and 58 correctly mapped eggs with baked models. Actual world spawning on these two loaders and dedicated server joins remain unverified.
- Tracking distances round up to whole chunks. Original update intervals are retained. Velocity behavior, dynamic hitboxes, variant-specific stats and migration of older saves remain open. Fabric logs missing data fixers for the mod entity IDs.

## Legacy IDs

| Legacy ID | Type | Egg | Binding | Status | Model or rendering work |
| --- | --- | --- | --- | --- | --- |
| `anadia` | Mob | Yes | Model | Unfinished | Anadia — Mixed head, body and tail skins |
| `angler` | Mob | Yes | Model | Unfinished | Angler |
| `angry_pebble` | Object | — | Sprite | Unfinished | RenderAngryPebble — static texture only |
| `ash_sprite` | Mob | Yes | Model | Unfinished | AshSprite |
| `barrishee` | Mob | Yes | Model | Unfinished | Barrishee |
| `betweenlands_fish_hook` | Object | — | Model | Unfinished | BLFishHook |
| `betweenstone_pebble` | Object | — | Sprite | Unfinished | RenderBetweenstonePebbleProjectile — static texture only |
| `bl_arrow` | Object | — | Model | Unfinished | WormArrow — Worm variant only. Other arrows use textured quads |
| `bl_elexir` | Object | — | Sprite | Unfinished | RenderElixir — static texture only |
| `blood_snail` | Mob | Yes | Model | Unfinished | BloodSnail |
| `boulder_sprite` | Mob | Yes | Model | Unfinished | BoulderSprite — Procedural stalactites |
| `bubbler_crab` | Mob | Yes | Model | Unfinished | BubblerCrab |
| `bubbler_crab_bubble` | Object | — | Sprite | Unfinished | RenderBubblerCrabBubble — static texture only |
| `cave_fish` | Mob | Yes | Model | Unfinished | CaveFish |
| `cc_ground_spawner` | Mob | — | Sprite | Unfinished | RenderCCGroundSpawner — static texture only |
| `chiromaw` | Mob | Yes | Model | Unfinished | Chiromaw |
| `chiromaw_droppings` | Object | — | Model | Unfinished | ChiromawDroppings |
| `chiromaw_greebling_rider` | Mob | Yes | Model | Unfinished | Chiromaw |
| `chiromaw_hatchling` | Mob | — | Model | Unfinished | ChiromawEgg, ChiromawHatchling — Hatching sequence and food item |
| `chiromaw_matriarch` | Mob | Yes | Model | Unfinished | ChiromawMatriarch |
| `chiromaw_tame` | Mob | — | Model | Unfinished | ChiromawTame |
| `crypt_crawler` | Mob | Yes | Model | Unfinished | CryptCrawler — Held equipment and pose switching |
| `dark_druid` | Mob | Yes | Model | Unfinished | DarkDruid |
| `decay_pit_target` | Object | — | Model | Unfinished | Plug and target, separate shield variant — beams and moving parts pending |
| `draeton` | Object | — | Model | Unfinished | Carriage and balloon — rigging, attachments, upgrades and leakage pending |
| `draeton_chiromaw_tamed` | Mob | — | Model | Unfinished | ChiromawTame |
| `draeton_dragonfly` | Mob | — | Model | Unfinished | DragonFly — Wing edge extrusion |
| `draeton_firefly` | Mob | — | Model | Unfinished | Firefly |
| `dragonfly` | Mob | Yes | Model | Unfinished | DragonFly — Wing edge extrusion |
| `dreadful_mummy` | Mob | Yes | Model | Unfinished | DreadfulMummy |
| `emberling` | Mob | — | Model | Unfinished | Emberling |
| `emberling_shaman` | Mob | Yes | Model | Unfinished | EmberlingShaman |
| `false_xp` | Object | — | Sprite | Unfinished | RenderXPOrb — static texture only |
| `firefly` | Mob | Yes | Model | Unfinished | Firefly — Glow billboard |
| `fish_bait_item` | Object | — | Sprite | Unfinished | Vanilla dropped item — static texture only |
| `fish_vortex` | Object | — | Invisible | Complete | No geometry in the original |
| `fishing_spear` | Object | — | Model | Unfinished | FishingSpear |
| `fishing_tackle_box_seat` | Object | — | Invisible | Complete | No geometry in the original |
| `flame_jet` | Mob | — | Invisible | Todo | RenderFlameJet — effect or owner rendering pending |
| `fortress_boss` | Mob | Yes | Model | Unfinished | FortressBoss, SwordEnergy |
| `fortress_boss_blockade` | Mob | — | Sprite | Unfinished | RenderFortressBossBlockade — static texture only |
| `fortress_boss_projectile` | Object | — | Model | Unfinished | SwordEnergy |
| `fortress_boss_spawner` | Mob | — | Model | Unfinished | Wight |
| `fortress_boss_teleporter` | Object | — | Model | Unfinished | FortressBoss |
| `fortress_boss_turret` | Mob | — | Model | Unfinished | Wight |
| `freshwater_urchin` | Mob | Yes | Model | Unfinished | FreshwaterUrchin |
| `frog` | Mob | Yes | Model | Unfinished | Frog |
| `gallery_frame` | Object | — | Sprite | Unfinished | RenderGalleryFrame — static texture only |
| `gas_cloud` | Mob | Yes | Sprite | Unfinished | RenderGasCloud — static texture only |
| `gecko` | Mob | Yes | Model | Complete | Gecko |
| `glowing_goop` | Object | — | Sprite | Unfinished | RenderGlowingGoop — static texture only |
| `grapping_hook_node` | Object | — | Model | Unfinished | Shambler — Tongue tip only. Rope and hook passes remain |
| `greebling` | Mob | Yes | Model | Unfinished | Greebling |
| `greebling_coracle` | Mob | Yes | Model | Unfinished | GreeblingCoracle |
| `greebling_corpse` | Object | — | Model | Unfinished | GreeblingCorpse |
| `greebling_volarpad_floater` | Object | — | Model | Unfinished | GreeblingVolarpadFloater — Attach Volarpad block |
| `item_frame` | Object | — | Sprite | Unfinished | RenderBLItemFrame — static texture only |
| `jellyfish` | Mob | Yes | Model | Unfinished | Jellyfish |
| `jellyfish_cave` | Mob | Yes | Model | Unfinished | JellyfishCave |
| `large_sludge_worm` | Mob | Yes | Model | Unfinished | LargeSludgeWorm, TinyWormEggSac — Segment placement and procedural hull |
| `leech` | Mob | Yes | Model | Unfinished | Leech |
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
| `predator_arrow_guide` | Object | — | Sprite | Unfinished | RenderPredatorArrowGuide — static texture only |
| `pyrad` | Mob | Yes | Model | Unfinished | Pyrad |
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
| `silky_pebble` | Object | — | Sprite | Unfinished | RenderSilkyPebble — static texture only |
| `silt_crab` | Mob | Yes | Model | Unfinished | SiltCrab |
| `sludge` | Mob | Yes | Model | Unfinished | Sludge |
| `sludge_ball` | Object | — | Model | Unfinished | SludgeBall |
| `sludge_jet` | Object | — | Invisible | Todo | RenderSludgeJet — effect or owner rendering pending |
| `sludge_menace` | Mob | Yes | Model | Unfinished | WallHole — procedural hull, multipart effects and block UVs pending |
| `sludge_menace_multipart_dummy` | Object | — | Invisible | Todo | RenderMultipartDummy — effect or owner rendering pending |
| `sludge_wall_jet` | Object | — | Invisible | Todo | RenderSludgeWallJet — effect or owner rendering pending |
| `small_sludge_worm` | Mob | Yes | Model | Unfinished | SmolSludgeWorm — Segment placement |
| `smoll_sludge` | Mob | Yes | Model | Unfinished | SmollSludge |
| `snail_poison_jet` | Object | — | Invisible | Todo | RenderSnailPoisonJet — effect or owner rendering pending |
| `spike_wave` | Object | — | Sprite | Unfinished | RenderSpikeWave — static texture only |
| `spirit_tree_face_large` | Mob | — | Model | Unfinished | SpiritTreeFaceLarge |
| `spirit_tree_face_mask` | Object | — | Model | Unfinished | SpiritTreeFaceMaskLarge, SpiritTreeFaceMaskSmall |
| `spirit_tree_face_small` | Mob | — | Model | Unfinished | SpiritTreeFaceSmall1, SpiritTreeFaceSmall2 |
| `splodeshroom` | Mob | Yes | Model | Unfinished | Splodeshroom |
| `spore_jet` | Object | — | Invisible | Todo | RenderSporeJet — effect or owner rendering pending |
| `sporeling` | Mob | Yes | Model | Unfinished | Sporeling |
| `stalker` | Mob | Yes | Model | Unfinished | Stalker |
| `swamp_hag` | Mob | Yes | Model | Unfinished | SwampHag — Check duplicate attachment and eye pass |
| `swarm` | Mob | Yes | Model | Unfinished | Swarm — default four insects, dynamic size pending |
| `sword_energy` | Object | — | Model | Unfinished | SwordEnergy |
| `tamed_spirit_tree_face` | Mob | — | Model | Unfinished | SpiritTreeFaceSmall1, SpiritTreeFaceSmall2 |
| `tar_beast` | Mob | Yes | Model | Unfinished | TarBeast |
| `tarminion` | Mob | Yes | Model | Unfinished | Tarminion — Animated overlay |
| `termite` | Mob | Yes | Model | Unfinished | Termite |
| `thrown_tarminion` | Object | — | Model | Unfinished | Tarminion |
| `tiny_sludge_worm` | Mob | Yes | Model | Unfinished | TinySludgeWorm — Segment placement |
| `tiny_sludge_worm_helper` | Mob | Yes | Model | Unfinished | TinySludgeWorm |
| `tiny_worm_egg_sac` | Mob | — | Model | Unfinished | TinyWormEggSac |
| `toad` | Mob | Yes | Model | Unfinished | GiantToad |
| `triggered_falling_block` | Mob | — | Invisible | Todo | RenderTriggeredFallingBlock — effect or owner rendering pending |
| `triggered_sludge_wall_jet` | Mob | Yes | Model | Unfinished | SludgeWallJet |
| `urchin_spike_aoe` | Object | — | Invisible | Todo | Check inherited rendering — effect or owner rendering pending |
| `volarkite` | Object | — | Model | Unfinished | Volarkite — Bind player and armor poses |
| `volatile_soul` | Object | — | Sprite | Unfinished | RenderVolatileSoul — static texture only |
| `wall_lamprey` | Mob | Yes | Model | Unfinished | WallLamprey — surrounding wall and stencil pending |
| `wall_living_root` | Mob | Yes | Model | Unfinished | WallHole — Block UVs and procedural roots |
| `weedwood_rowboat` | Object | — | Model | Unfinished | WeedwoodRowboat — oar motion, lantern and rider pending |
| `wight` | Mob | Yes | Model | Unfinished | Wight |
| `wild_emberling` | Mob | Yes | Model | Unfinished | EmberlingWild |
| `worm_ground_spawner` | Mob | — | Sprite | Unfinished | RenderCCGroundSpawner — static texture only |
