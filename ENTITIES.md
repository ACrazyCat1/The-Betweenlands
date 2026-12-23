# Entity models and textures

Use `/blmodels` in a world on Fabric, Forge or NeoForge. Left and right cycle through 142 previews. Type a letter to jump by name, drag to rotate and press Esc to close. This client command creates no entities or save data.

## Status

The [catalog](The-Betweenlands-modern/common/src/main/java/thebetweenlands/client/render/model/entity/EntityModelCatalog.java) pairs layers with original skins, overlays and visible parts. [Renderer registration](The-Betweenlands-modern/common/src/main/java/thebetweenlands/client/render/entity/BetweenlandsEntityRenderers.java) still covers only Gecko and Swamp Hag. Status covers rendering work, excluding AI, spawning, loot and other gameplay.

- **Complete (1)** — Textured model bound to a live entity with no known model gap.
- **Unfinished (91)** — Textured geometry available. Finish live binding, animation and renderer-specific passes. Selected gaps are listed below.
- **Todo (37)** — No dedicated cuboid model to convert. Restore or verify the original item, block, effect, delegated or invisible renderer when the type lands.

## Coverage and checks

- The 129 active [legacy registrations](The-Betweenlands/src/main/java/thebetweenlands/common/registries/EntityRegistry.java) include the nested `EntitySludgeMenace.DummyPart`. The table keeps legacy spellings. Model names omit the `Model` prefix.
- From `The-Betweenlands-modern/`, run `python3 tools/port_entity_models.py` to regenerate 92 layers from 2,498 cuboids. It leaves the hand-written Gecko, Swamp Hag and rower alone. Preserve hand edits in the generator for generated files.
- Additional previews include Puffin and Dark Light Skull from inactive registrations, Decay Pit Chain, the alternate Lurker Skin Raft mesh and three player poses. Colored and Volarkite reuse the modern player mesh. The colored preview uses a neutral tint. The rower uses separate forearms. Live player, armor and animation hooks remain unfinished.
- All three loaders compiled. A headless Fabric check baked 139 fixed-skin entries, emitted vertices and compared each mod texture with the legacy bytes. It also exercised all three player poses with wide and slim meshes. No in-game preview or side-by-side visual comparison yet. Static previews use full lighting and do not simulate gameplay state or timing.

## Legacy IDs

| Legacy ID | Status | Model or rendering work |
| --- | --- | --- |
| `anadia` | Unfinished | Anadia — Mixed head, body and tail skins |
| `angler` | Unfinished | Angler |
| `angry_pebble` | Todo | RenderAngryPebble |
| `ash_sprite` | Unfinished | AshSprite |
| `barrishee` | Unfinished | Barrishee |
| `betweenlands_fish_hook` | Unfinished | BLFishHook |
| `betweenstone_pebble` | Todo | RenderBetweenstonePebbleProjectile |
| `bl_arrow` | Unfinished | WormArrow — Worm variant only. Other arrows use textured quads |
| `bl_elexir` | Todo | RenderElixir |
| `blood_snail` | Unfinished | BloodSnail |
| `boulder_sprite` | Unfinished | BoulderSprite — Procedural stalactites |
| `bubbler_crab` | Unfinished | BubblerCrab |
| `bubbler_crab_bubble` | Todo | RenderBubblerCrabBubble |
| `cave_fish` | Unfinished | CaveFish |
| `cc_ground_spawner` | Todo | RenderCCGroundSpawner |
| `chiromaw` | Unfinished | Chiromaw |
| `chiromaw_droppings` | Unfinished | ChiromawDroppings |
| `chiromaw_greebling_rider` | Unfinished | Chiromaw |
| `chiromaw_hatchling` | Unfinished | ChiromawEgg, ChiromawHatchling — Hatching sequence and food item |
| `chiromaw_matriarch` | Unfinished | ChiromawMatriarch |
| `chiromaw_tame` | Unfinished | ChiromawTame |
| `crypt_crawler` | Unfinished | CryptCrawler — Held equipment and pose switching |
| `dark_druid` | Unfinished | DarkDruid |
| `decay_pit_target` | Unfinished | DecayPitPlug, DecayPitTarget, DecayPitTargetShield — Beams and moving parts |
| `draeton` | Unfinished | DraetonBalloon, DraetonCarriage, DraetonUpgradeAnchor, DraetonUpgradeCrafting, DraetonUpgradeFurnace, DraetonUpgradePulley, DraetonUpgradeStorage — Rigging, attachments and leakage |
| `draeton_chiromaw_tamed` | Unfinished | ChiromawTame |
| `draeton_dragonfly` | Unfinished | DragonFly — Wing edge extrusion |
| `draeton_firefly` | Unfinished | Firefly |
| `dragonfly` | Unfinished | DragonFly — Wing edge extrusion |
| `dreadful_mummy` | Unfinished | DreadfulMummy |
| `emberling` | Unfinished | Emberling |
| `emberling_shaman` | Unfinished | EmberlingShaman |
| `false_xp` | Todo | RenderXPOrb |
| `firefly` | Unfinished | Firefly — Glow billboard |
| `fish_bait_item` | Todo | Vanilla dropped item |
| `fish_vortex` | Todo | RenderNothing |
| `fishing_spear` | Unfinished | FishingSpear |
| `fishing_tackle_box_seat` | Todo | RenderNothing |
| `flame_jet` | Todo | RenderFlameJet |
| `fortress_boss` | Unfinished | FortressBoss, SwordEnergy |
| `fortress_boss_blockade` | Todo | RenderFortressBossBlockade |
| `fortress_boss_projectile` | Unfinished | SwordEnergy |
| `fortress_boss_spawner` | Unfinished | Wight |
| `fortress_boss_teleporter` | Unfinished | FortressBoss |
| `fortress_boss_turret` | Unfinished | Wight |
| `freshwater_urchin` | Unfinished | FreshwaterUrchin |
| `frog` | Unfinished | Frog |
| `gallery_frame` | Todo | RenderGalleryFrame |
| `gas_cloud` | Todo | RenderGasCloud |
| `gecko` | Complete | Gecko |
| `glowing_goop` | Todo | RenderGlowingGoop |
| `grapping_hook_node` | Unfinished | Shambler — Tongue tip only. Rope and hook passes remain |
| `greebling` | Unfinished | Greebling |
| `greebling_coracle` | Unfinished | GreeblingCoracle |
| `greebling_corpse` | Unfinished | GreeblingCorpse |
| `greebling_volarpad_floater` | Unfinished | GreeblingVolarpadFloater — Attach Volarpad block |
| `item_frame` | Todo | RenderBLItemFrame |
| `jellyfish` | Unfinished | Jellyfish |
| `jellyfish_cave` | Unfinished | JellyfishCave |
| `large_sludge_worm` | Unfinished | LargeSludgeWorm, TinyWormEggSac — Segment placement and procedural hull |
| `leech` | Unfinished | Leech |
| `lightning` | Todo | RenderNothing |
| `lurker` | Unfinished | Lurker |
| `lurker_skin_raft` | Unfinished | LurkerSkinShield |
| `mire_snail` | Unfinished | MireSnail |
| `mire_snail_egg` | Unfinished | MireSnailEgg |
| `mist_brige` | Todo | RenderNothing |
| `moving_spawner_hole` | Unfinished | WallHole — Block UVs and stencil |
| `moving_wall` | Unfinished | MovingWall |
| `multipart_dummy` | Todo | RenderMultipartDummy |
| `mummy_arm` | Unfinished | MummyArm |
| `olm` | Unfinished | Olm |
| `peat_mummy` | Unfinished | PeatMummy |
| `predator_arrow_guide` | Todo | RenderPredatorArrowGuide |
| `pyrad` | Unfinished | Pyrad |
| `pyrad_flame` | Todo | RenderPyradFlame |
| `resurrection` | Todo | RenderNothing |
| `rock_snot` | Unfinished | RockSnot |
| `rock_snot_tendril` | Unfinished | RockSnotGrabber |
| `root_grabber` | Todo | RenderRootGrabber |
| `root_sprite` | Unfinished | RootSprite |
| `rope_node` | Unfinished | RopeNode |
| `sap_spit` | Todo | RenderSapSpit |
| `shambler` | Unfinished | Shambler |
| `shock` | Todo | RenderNothing |
| `shockwave_block` | Todo | RenderShockwaveBlock |
| `shockwave_sword_item` | Todo | RenderShockwaveSwordItem |
| `silky_pebble` | Todo | RenderSilkyPebble |
| `silt_crab` | Unfinished | SiltCrab |
| `sludge` | Unfinished | Sludge |
| `sludge_ball` | Unfinished | SludgeBall |
| `sludge_jet` | Todo | RenderSludgeJet |
| `sludge_menace` | Unfinished | WallHole — Block UVs, hull and multipart effects |
| `sludge_menace_multipart_dummy` | Todo | RenderMultipartDummy |
| `sludge_wall_jet` | Todo | RenderSludgeWallJet |
| `small_sludge_worm` | Unfinished | SmolSludgeWorm — Segment placement |
| `smoll_sludge` | Unfinished | SmollSludge |
| `snail_poison_jet` | Todo | RenderSnailPoisonJet |
| `spike_wave` | Todo | RenderSpikeWave |
| `spirit_tree_face_large` | Unfinished | SpiritTreeFaceLarge |
| `spirit_tree_face_mask` | Unfinished | SpiritTreeFaceMaskLarge, SpiritTreeFaceMaskSmall |
| `spirit_tree_face_small` | Unfinished | SpiritTreeFaceSmall1, SpiritTreeFaceSmall2 |
| `splodeshroom` | Unfinished | Splodeshroom |
| `spore_jet` | Todo | RenderSporeJet |
| `sporeling` | Unfinished | Sporeling |
| `stalker` | Unfinished | Stalker |
| `swamp_hag` | Unfinished | SwampHag — Check duplicate attachment and eye pass |
| `swarm` | Unfinished | Swarm — Instance placement |
| `sword_energy` | Unfinished | SwordEnergy |
| `tamed_spirit_tree_face` | Unfinished | SpiritTreeFaceSmall1, SpiritTreeFaceSmall2 |
| `tar_beast` | Unfinished | TarBeast |
| `tarminion` | Unfinished | Tarminion — Animated overlay |
| `termite` | Unfinished | Termite |
| `thrown_tarminion` | Unfinished | Tarminion |
| `tiny_sludge_worm` | Unfinished | TinySludgeWorm — Segment placement |
| `tiny_sludge_worm_helper` | Unfinished | TinySludgeWorm |
| `tiny_worm_egg_sac` | Unfinished | TinyWormEggSac |
| `toad` | Unfinished | GiantToad |
| `triggered_falling_block` | Todo | RenderTriggeredFallingBlock |
| `triggered_sludge_wall_jet` | Unfinished | SludgeWallJet |
| `urchin_spike_aoe` | Todo | Check inherited rendering |
| `volarkite` | Unfinished | Volarkite — Bind player and armor poses |
| `volatile_soul` | Todo | RenderVolatileSoul |
| `wall_lamprey` | Unfinished | WallHole, WallLamprey — Block UVs and stencil |
| `wall_living_root` | Unfinished | WallHole — Block UVs and procedural roots |
| `weedwood_rowboat` | Unfinished | WeedwoodRowboat, Lantern, PlayerRower — Oar transforms, lantern swing and arm deformation |
| `wight` | Unfinished | Wight |
| `wild_emberling` | Unfinished | EmberlingWild |
| `worm_ground_spawner` | Todo | RenderCCGroundSpawner |
