# Betweenlands Block Registry TODO

Each ID uses the `thebetweenlands` namespace. Class names refer to the legacy implementation. See the [port roadmap](PLAN.md) for priorities.

**Source inventory** — 580 of 581 active legacy IDs have matching registrations and blockstate JSON. `glowing_goop_underwater` maps to waterlogged `glowing_goop`. The [122 newest registrations](#newly-registered-blocks) still need gameplay and visual checks.

To refresh the count, compare lowercased active block fields in the original `BlockRegistry` with `BetweenlandsBlocks`, `PlantBlocks`, `TreeBlocks`, `WorldgenBlocks` (including `data/thebetweenlands/legacy/worldgen_blocks.json`), `LegacyVariantBlocks` and the four liquid blocks. Check blockstates and drops separately. The 357 block loot tables leave 223 IDs to classify against Java drops and intentional no-drop behavior.

## Registered blocks with parity work remaining

- **Building blocks.** Slabs, stairs, fences, walls, ladders, and trapdoors expose waterlogged states through the modern block classes. Review fluid replacement, slab merging and silk touch, wall geometry and connections, trapdoor and ladder interactions, and redstone activation and sounds before calling the families complete.
- **Substrates.** Swamp Dirt, Coarse Swamp Dirt, Purified Swamp Dirt, Mud Bricks, Mud Brick Shingles, and the Mud Brick Shingle Slab still need the legacy plains and beach plant support rules.
- **Ores and bedrock.** Legacy `BiomeGenerator` uses `betweenlands_bedrock`. The modern floor rule in `worldgen/noise_settings/betweenlands.json` still places `minecraft:bedrock`. Restore the registered block and check carving and tree replacement in fresh chunks. Check mining tiers, disabled break statistics and Octine Ore's ambient flame particle.
- **Drops and creative inventory.** Verify explosion drops across causes and gamerules. Verify the Swamp Grass icon and the all-bark and tarred log entries in the Blocks tab in-game. Check other legacy block inventory variants as their behavior is ported.
- **Client visuals.** Verify converted models in-game, including connected walls and fences, mirage blocks, and inventory models.
- **Fluids.** Swamp Water, Stagnant Water, Tar, and Rubber have liquid blocks. Stagnant Water still needs decay and rot smell. Tar Beast immunity, Marsh Runner Boots, rubber taps, and Betweenlands bucket variants depend on their corresponding systems.
- **Trees and plants.** Check seasonal and ambient-particle models, creative inventory variants, compost and fogged-soil farming, legacy plant support and log fire behavior, and nettle, Poison Ivy, and Thorns immunity once the corresponding entity and elixir systems are in place. Verify vine spread timing and support checks against 1.12.2. Verify the sickle’s corrosion, the claw’s entity shearing, and Sap Balls’ decay healing with those systems. Cave Moss uses the legacy underground substrate set. Cryptweed and String Roots await the active dungeon fog source.

### Recently restored plant models

- **Pitcher Plant and Volarpad.** Restored the 3D models, inventory displays, placement offsets and rotations, and break particles for `pitcher_plant` and `volarpad`. The lower half draws the full plant, and the upper half supplies break particles. Volarpad uses all three legacy textures. Inspect both plants in-world and verify substrate support, paired placement and removal, and sickle and shears drops.
- **Swamp Plant.** Restored the 3D model, inventory display, placement offsets and rotations, and break particles for `swamp_plant`. Check the model in-world and verify legacy substrate support, replaceability, and sickle drops.
- **Black Hat Mushroom.** Restored all three shapes, their placement rotations, the inventory model, and break particles for `black_hat_mushroom`. Check the model in-world. Port the food item and verify its drops, substrate rules, and shearing behavior.
- **Bladderwort.** Restored the crossed cutout model for `bladderwort_stalk` and corrected the inventory textures for it and `bladderwort_flower`. Check both in-world, including the waterlogged stalk and the placement and harvest of the paired blocks.
- **Winter appearance.** Restore frosted textures and particles for Swamp Plant, Volarpad, and Black Hat Mushroom when the winter event is available.

### Fluids and aquatic blocks

- **Swamp reeds and kelp.** Verify dry and submerged reed placement, buckets, growth, saved-state conversion, and kelp growth. Port the reed's seasonal visuals and mosquito effect with their systems.
- **Bog Bean, Golden Club, and Marsh Marigold.** Verify paired placement, harvest, rendering, and ambient particles for `bog_bean_flower`, `bog_bean_stalk`, `golden_club_flower`, `golden_club_stalk`, `marsh_marigold_flower`, and `marsh_marigold_stalk`.
- **Corals and Water Weeds.** Verify in-world rendering, bucket interactions, and harvest.
- **Barnacles.** Verify mature drops, attachment, growth, and the rotated models in-game.
- **Glowing Goop.** Legacy `glowing_goop_underwater` maps to `glowing_goop` with `waterlogged=true`. Keep the single block. Verify facing, light (12 dry, 15 submerged), drops, fluid restoration and reload. Port the thrown projectile separately.
- **Roots.** The shared `root` supports waterlogging, and `root_underwater` remains registered for existing worlds. Restore procedural wet geometry.
- **Betweenstone pebble piles.** Verify the rotated model and bucket interactions for `betweenstone_pebble_pile` and the saved `betweenstone_pebble_pile_water` variant.

### Terrain, ores, and natural hazards

Review state variants, tick and collision behavior, tool and equipment checks, and item, particle, and XP drops for these registered blocks.

- **BlockCircleGem** — `aqua_middle_gem_ore`, `crimson_middle_gem_ore`, `green_middle_gem_ore`
- **BlockCompactedMud** — `compacted_mud`
- **BlockCragrock** — `cragrock`
- **BlockDeadGrass** — `dead_grass`
- **BlockDugDirt** — `dug_swamp_dirt`
- **BlockDugGrass** — `dug_purified_swamp_grass`
- **BlockGenericOre** — `valonite_ore`, `sulfur_ore`, `slimy_bone_ore`, `scabyst_ore`
- **BlockLyestone** — `lyestone`
- **BlockMud** — `mud`
- **BlockOctine** — `octine_block`
- **BlockPeat** — `peat`
- **BlockSilt** — `silt`
- **BlockSludgyDirt** — `sludgy_dirt`
- **BlockSpreadingSludgyDirt** — `spreading_sludgy_dirt`
- **Stalactites.** `stalactite` and `life_crystal_stalactite` use pointed dripstone. Check client rendering, natural cave and ore positioning, old columns on reload, and the Life Crystal ore creative entry. Gem Singer integration remains open.
- **BlockSwampGrass** — `swamp_grass`
- **BlockWisp** — `wisp` has four colors, distance fade, 40-tick Spirit Tree and Cragrock Tower checks and visible player drops. Add aurora and active Wisp simulacrum checks when those systems exist. Verify shader lighting and naturally generated bounds. Existing towers lack saved bounds.

### Trees and plants

Review growth, substrate support, models, color providers, and sickle and shears drops for these registered plants.

- **BlockBulbCappedMushroom** — `bulb_capped_mushroom`
- **BlockBulbCappedMushroomCap** — `bulb_capped_mushroom_cap`
- **BlockBulbCappedMushroomStalk** — `bulb_capped_mushroom_stalk`
- **BlockEdgePlant** — `edge_shroom`, `edge_moss`, `edge_leaf`
- **BlockFlatheadMushroom** — `flat_head_mushroom`. Restore the legacy geometry and inventory model.
- **BlockHanger** — `hanger`. Cutout is set for both states. Verify rendering in Forge and NeoForge development worlds.
- **BlockLeavesSpiritTree** — `leaves_spirit_tree_top`, `leaves_spirit_tree_middle`, `leaves_spirit_tree_bottom`. Legacy placement and support checks are ported. Verify placement and strand breakage in-game.
- **BlockNesting** — `nesting_block_sticks`, `nesting_block_bones`
- **BlockRottenLog** — `log_rotten_bark`
- **BlockSaplingBetweenlands** — `sapling_hearthgrove`. Registered in `TreeBlocks` with `WorldGenHearthgroveTree`. Check soil, growth, failed placement and sapling recovery.
- **BlockSundew** — `sundew`
- **BlockTintedLeaves** — `leaves_hearthgrove_tree`
- **BlockVenusFlyTrap** — `venus_fly_trap`
- **BlockWeedwoodBush** — `weedwood_bush`
- **BlockWeepingBlue** — `weeping_blue`

### Building variants and decorative shapes

Review variant states, subtype items, model geometry, and connections for these registered blocks.

- **BlockCarvedMudBrick** — `mud_bricks_carved`
- **BlockMudTiles** — `mud_tiles`
- **BlockRottenBarkCarved** — `log_rotten_bark_carved_1`, `log_rotten_bark_carved_2`, `log_rotten_bark_carved_3`, `log_rotten_bark_carved_4`, `log_rotten_bark_carved_5`, `log_rotten_bark_carved_6`, `log_rotten_bark_carved_7`, `log_rotten_bark_carved_8`, `log_rotten_bark_carved_9`, `log_rotten_bark_carved_10`, `log_rotten_bark_carved_11`, `log_rotten_bark_carved_12`, `log_rotten_bark_carved_13`, `log_rotten_bark_carved_14`, `log_rotten_bark_carved_15`, `log_rotten_bark_carved_16`
- **BlockTemplePillar** — `betweenstone_pillar`, `pitstone_pillar`, `cragrock_pillar`. All three have axis-specific bounds, 3D items and waterlogging for fresh, swamp and stagnant water. Verify in game.
- **BlockWoodenSupportBeam** — `wooden_support_beam_rotten_1`, `wooden_support_beam_rotten_2`, `wooden_support_beam_rotten_3`. Rebuilt all three original beam models without a loader-specific composite. Check wall alignment and top/bottom placement.

### Dungeon blocks and portals

Review block entities, spawners, traps, multiblock checks, and encounter hooks for these registered blocks.

- **BlockBeamLensSupport** — `mud_tower_beam_lens_supports`
- **BlockBeamOrigin** — `mud_tower_beam_origin`
- **BlockBeamRelay** — `mud_tower_beam_relay`
- **BlockBeamTube** — `mud_tower_beam_tube`
- **BlockBrazier** — `mud_tower_brazier`
- **BlockDiagonalEnergyBarrier** — `diagonal_energy_barrier`
- **BlockDruidStone** — `druid_stone_1`, `druid_stone_2`, `druid_stone_3`, `druid_stone_4`, `druid_stone_5`, `druid_stone_6`
- **BlockDungeonDoorRunes** — `dungeon_door_runes`
- **BlockEnergyBarrier** — `energy_barrier`
- **BlockEnergyBarrierMud** — `energy_barrier_mud`
- **BlockGenericCollapsing** — `weak_betweenstone_tiles`, `weak_polished_limestone`, `weak_mossy_betweenstone_tiles`
- **BlockItemCage** — `item_cage`
- **BlockLootPot** — `loot_pot`
- **BlockLootUrn** — `loot_urn`
- **BlockMobSpawnerBetweenlands** — `mob_spawner`. Structures place the block. Port `TileEntityMobSpawnerBetweenlands`, its spawn logic and per-structure settings.
- **BlockMudLootPot** — `mud_loot_pot`
- **BlockPossessedBlock** — `possessed_block`
- **BlockSpikeTrap** — `spike_trap`. All three traps use the original six facing selectors and inactive cubes. Restore tile entity triggers, animation, active overlays and damage.
- **BlockTarBeastSpawner** — `tar_beast_spawner`
- **BlockTarLootPot** — `tar_loot_pot`
- **BlockWaystone** — `waystone`. Player-facing placement and random worldgen facing are implemented. Inactive models omit transparent ropes. Verify the stone side and orientation after placement, generation and reload.
- **BlockWormDungeonPillar** — `worm_dungeon_pillar`

### Workstations, storage, and interactive blocks

Review menus, processing rules, item interactions, and renderers for these registered blocks.

- **BlockChestBetweenlands** — `weedwood_chest`
- **BlockDruidAltar** — `druid_altar`. Port the altar block entity, inventory, ritual timing, spawner interaction and Swamp Talisman recipe.
- **BlockGeckoCage** — `gecko_cage` stores a net-caught gecko, accepts sap spit and releases it on player harvest. Add Herblore discovery, 600-tick recovery, aspect variants and advancements. Restore recipes when syrmorite ingots and swamp reed rope exist. The net and critter currently handle geckos only.
- **BlockGroundItem** — `ground_item`
- **BlockMudFlowerPot** — `mud_flower_pot`
- **BlockMudFlowerPotCandle** — `mud_flower_pot_candle`
- **BlockOfferingTable** — `offering_table`
- **BlockSimulacrum** — `simulacrum_deepman`, `simulacrum_lake_cavern`, `simulacrum_rootman`
- **BlockWallWeedwoodSign** — `wall_weedwood_sign`

### Lighting and traversal

Review attachment, orientation, and traversal behavior.

- **BlockRope** — `rope`

## Newly registered blocks

All IDs below have block items, models and blockstates. Fabric exposed 9,076 state combinations for these IDs, all covered by selectors. Check gameplay against each original class before treating it as complete. Static poses replace several legacy renderers for now. Verify connected textures, tints, orientation, multipart assembly and collision shapes, especially rune doors, signs and equipment. Restore animated and inventory-dependent rendering with the block entities.

46 IDs use `waterlogged` and `water_type`, including panes, lattice, slopes, stairs, mats, panels, lanterns, pots and filters. Test source retention, pickup, fluid ticks, breaking and reload with fresh, swamp and stagnant water. Puddles and algae remain surface blocks. Mud Tiles Water retains its separate trap ID.

### Fluids and aquatic blocks

Check whether a waterlogged state can express each underwater variant. Preserve any distinct mechanics, including traps and fluid changes.

- **BlockAlgae** — `algae`
- **BlockMudTilesWater** — `mud_tiles_water` is a maze trap that collapses into stagnant water.
- **BlockPuddle** — `puddle` now seeds in Heavy Rain, spreads, loses support and dries on random ticks. Verify in game and restore eligible farmable plant replacement.
- **BlockSludge** — `sludge`

### Terrain, ores, and natural hazards

Port state variants, tick and collision behavior, tool and equipment checks, and the legacy item, particle, and XP drops.

- **BlockBlackIce** — `black_ice` freezes at supported swamp shores. Verify thaw above block light 8, Silk Touch and swamp water restoration.
- **BlockBouncyBetweenlands** — `rubber_block`
- **BlockDugDirt** — `dug_purified_swamp_dirt`
- **BlockDugGrass** — `dug_swamp_grass`
- **BlockMistBridge** — `mist_bridge`
- **BlockPeatSmouldering** — `peat_smouldering`
- **BlockShadowWalker** — `shadow_walker`
- **BlockSilt** — `filtered_silt`
- **BlockSlimyGrass** — `slimy_grass`
- **BlockSnowBetweenlands** — `snow` loses one layer per random tick outside Winter or above block light 11. Snowfall deepens it to five layers only when all four neighbors are loaded and each eligible neighbor is at least as deep. Isolated layer checks passed. Verify placement and melting in game.

### Trees and plants

Port growth, substrate checks, state variants, color providers, and sickle and shears drops. Saplings need the corresponding tree or root generator.

- **BlockAspectrusCrop** — `aspectrus_crop`
- **BlockFungusCrop** — `fungus_crop`
- **BlockMiddleFruitBush** — `middle_fruit_bush`
- **BlockSaplingBetweenlands** — `root_pod`
- **BlockSaplingSpiritTree** — `sapling_spirit_tree`
- **BlockSpreadingRottenLog** — `log_spreading_rotten_bark`
- **BlockWeedwoodBushInfested** — `weedwood_bush_infested_0`, `weedwood_bush_infested_1`, `weedwood_bush_infested_2`, `weedwood_bush_infested_3`, `weedwood_bush_infested_4`

### Building variants and decorative shapes

Check creative dye and crystal variants, rotated panel placement, slope corners and render layers. The four decayed stairs use their decay textures over the shared carved mud brick base. Check the base again when carved brick variants are restored.

- **BlockAmatePaperPane** — `amate_paper_pane_1`, `amate_paper_pane_2`, `amate_paper_pane_3`
- **BlockBLColored** — `samite`
- **BlockChipPath** — `wood_chip_path`
- **BlockCompactedMudSlope** — `compacted_mud_slope`
- **BlockDentrothyst** — `dentrothyst`
- **BlockDentrothystPane** — `polished_dentrothyst_pane`
- **BlockFilteredSiltGlass** — `filtered_silt_glass`
- **BlockFilteredSiltGlassPane** — `filtered_silt_glass_pane`
- **BlockFilteredSiltGlassStained** — `filtered_silt_glass_stained`
- **BlockGlassBetweenlands** — `silt_glass`
- **BlockLattice** — `lattice`, `lattice_fine`
- **BlockMudBrickRoof** — `mud_brick_roof`
- **BlockMudBrickShingleStained** — `mud_brick_shingle_stained`
- **BlockMudBricksClimbable** — `mud_bricks_climbable`
- **BlockPaneBetweenlands** — `silt_glass_pane`
- **BlockPolishedDentrothyst** — `polished_dentrothyst`
- **BlockReedMat** — `reed_mat`
- **BlockReedMatColored** — `reed_mat_colored`
- **BlockSamiteCanvasPanel** — `samite_canvas_panel`
- **BlockSamiteCanvasPanelRotated** — `samite_canvas_panel_rotated`
- **BlockStairsBetweenlands** — `cragrock_stairs`, `mud_brick_stairs_decay_1`, `mud_brick_stairs_decay_2`, `mud_brick_stairs_decay_3`, `mud_brick_stairs_decay_4`
- **BlockTemplePillar** — `temple_pillar`, `limestone_pillar`
- **BlockThatchRoof** — `thatch_roof`
- **BlockWalkway** — `walkway`. Restored the 128×128 texture mapping, Weedwood particles, item transforms, self-drop and one-tick Speed II effect. Fabric verified placement, support changes, drops and fresh, swamp and stagnant water retention and restoration. Check the placed models against 1.12.2.

### Dungeon blocks and portals

Port block entities, spawners, traps, multiblock checks, encounter hooks, and portal travel rules.

- **BlockDecayPitControl** — `decay_pit_control`
- **BlockDecayPitGroundChain** — `decay_pit_ground_chain`
- **BlockDecayPitHangingChain** — `decay_pit_hanging_chain`
- **BlockDecayPitInvisibleFloorBlock** — `decay_pit_invisible_floor_block`
- **BlockDecayPitInvisibleFloorBlockDiagonal** — `decay_pit_invisible_floor_block_diagonal`
- **BlockDecayPitInvisibleFloorBlockL1** — `decay_pit_invisible_floor_block_l_1`
- **BlockDecayPitInvisibleFloorBlockL2** — `decay_pit_invisible_floor_block_l_2`
- **BlockDecayPitInvisibleFloorBlockR1** — `decay_pit_invisible_floor_block_r_1`
- **BlockDecayPitInvisibleFloorBlockR2** — `decay_pit_invisible_floor_block_r_2`
- **BlockDungeonDoorCombination** — `dungeon_door_combination`
- **BlockDungeonDoorRunes** — `dungeon_door_runes_mimic`, `dungeon_door_runes_crawler`
- **BlockDungeonWallCandle** — `dungeon_wall_candle`
- **BlockGenericCollapsing** — `weak_smooth_cragrock`
- **BlockMudBrickAlcove** — `mud_brick_alcove`
- **BlockMudBrickSpikeTrap** — `mud_brick_spike_trap`
- **BlockMudTilesSpikeTrap** — `mud_tiles_spike_trap`
- **BlockPortalFrame** — `portal_frame`
- **BlockPuffshroom** — `puffshroom`
- **BlockTreePortal** — `tree_portal`

### Workstations, storage, and interactive blocks

The [station menu pass](PLAN.md#inventory-menu-checks) connects 16 block IDs to persistent inventories or tanks. Finish processing, active furnace visuals, automation, placement rules, special drops and renderers. Check the remaining non-menu blocks separately.

- **BlockAlembic** — `alembic`
- **BlockAnimator** — `animator`
- **BlockAspectVial** — `aspect_vial_block`
- **BlockBLDualFurnace** — `sulfur_furnace_dual`, `sulfur_furnace_dual_active`
- **BlockBLFurnace** — `sulfur_furnace`, `sulfur_furnace_active`
- **BlockBarrel** — `weedwood_barrel`, `syrmorite_barrel`
- **BlockCenser** — `censer`
- **BlockCompostBin** — `compost_bin`
- **BlockCrabPot** — `crab_pot`. Verify waterlogging and restore bait and catch behavior.
- **BlockCrabPotFilter** — `crab_pot_filter`. Verify waterlogging and restore filtering behavior.
- **BlockFilteredSiltGlassJar** — `filtered_silt_glass_jar`
- **BlockFishTrimmingTable** — `fish_trimming_table`
- **BlockFishingTackleBox** — `fishing_tackle_box`
- **BlockGrubHub** — `grub_hub`
- **BlockHopperBetweenlands** — `syrmorite_hopper`
- **BlockInfuser** — `infuser`
- **BlockItemShelf** — `item_shelf`
- **BlockMortar** — `mortar`
- **BlockMossBed** — `moss_bed`. Both halves, support checks, item, foot loot and Betweenlands spawn action are ported. Verify spawn after reload and sleeping in other dimensions.
- **BlockMothHouse** — `moth_house`
- **BlockPresent** — `present` uses a seeded three-slot loot inventory. Check reload, break drops and all 16 colors.
- **BlockPurifier** — `purifier`
- **BlockRepeller** — `repeller`
- **BlockRubberTap** — `weedwood_rubber_tap`, `syrmorite_rubber_tap`. Both types mount on natural rubber logs and render 16 levels. Check the 540/260-tick intervals after reload and restore the original bucket variants and harvesting.
- **BlockSiltGlassJar** — `silt_glass_jar`
- **BlockSmokingRack** — `smoking_rack`
- **BlockStandingWeedwoodSign** — `standing_weedwood_sign`
- **BlockSteepingPot** — `steeping_pot`
- **BlockWaterFilter** — `water_filter`
- **BlockWeedwoodJukebox** — `weedwood_jukebox`
- **BlockWeedwoodWorkbench** — `weedwood_workbench`
- **BlockWindChime** — `wind_chime`

### Lighting and traversal

Port attachment and orientation, light and extinction rules, particle effects, and traversal interactions.

- **BlockBauble** — `bauble` now hangs under leaves during Winter and clears on random ticks afterward. Forge verified the shared rope cutout on baubles and paper lanterns. Verify tints and hanging alignment in a placed scene.
- **BlockCavingRopeLight** — `caving_rope_light`
- **BlockDampTorch** — `damp_torch`
- **BlockLantern** — `lantern_paper_1`, `lantern_paper_2`, `lantern_paper_3`
- **BlockLanternSiltGlass** — `lantern_silt_glass`
- **BlockSulfurTorch** — `sulfur_torch`
- **BlockSulfurTorchExtinguished** — `sulfur_torch_extinguished`
