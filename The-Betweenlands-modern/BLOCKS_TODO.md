# Betweenlands Block Registry TODO

The legacy registry contains 581 block IDs. The modern registry contains 264 of those IDs. The 317 IDs below are still unregistered. Each ID uses the `thebetweenlands` namespace. Class names refer to the legacy implementation.

## Registered blocks with parity work remaining

- **Building blocks.** Slabs, stairs, fences, walls, ladders, and trapdoors expose waterlogged states through the modern block classes. Review fluid replacement, slab merging and silk touch, wall geometry and connections, trapdoor and ladder interactions, and redstone activation and sounds before calling the families complete.
- **Substrates.** Swamp Dirt, Coarse Swamp Dirt, Purified Swamp Dirt, Mud Bricks, Mud Brick Shingles, and the Mud Brick Shingle Slab still need the legacy plains and beach plant support rules.
- **Ores and bedrock.** Octine Ore still needs its ambient flame particle. Check mining tiers and break statistics, including the disabled legacy break statistics for Betweenlands Bedrock.
- **Drops and creative inventory.** Verify explosion drops across causes and gamerules. Port the legacy creative tabs, including the Swamp Grass icon.
- **Client visuals.** Verify converted models in-game, including connected walls and fences, mirage blocks, and inventory models.

## Unregistered block IDs

### Fluids and aquatic blocks

Port fluid levels and flow, underwater placement, and fluid-sensitive interactions.

- **BlockAlgae** — `algae`
- **BlockBarnacle_1_2** — `barnacle_1_2`
- **BlockBarnacle_3_4** — `barnacle_3_4`
- **BlockBetweenstonePebblePileWater** — `betweenstone_pebble_pile_water`
- **BlockGlowingGoopUnderwater** — `glowing_goop_underwater`
- **BlockLifeCrystalStalactite** — `life_crystal_stalactite`
- **BlockMudTilesWater** — `mud_tiles_water`
- **BlockPlantUnderwater** — `mire_coral`, `deep_water_coral`
- **BlockPuddle** — `puddle`
- **BlockRootUnderwater** — `root_underwater`
- **BlockRubber** — `rubber`
- **BlockSludge** — `sludge`
- **BlockStagnantWater** — `stagnant_water`
- **BlockSwampKelp** — `swamp_kelp`
- **BlockSwampReedUnderwater** — `swamp_reed_underwater`
- **BlockSwampWater** — `swamp_water`
- **BlockTar** — `tar`
- **BlockWaterWeeds** — `water_weeds`

### Terrain, ores, and natural hazards

Port state variants, tick and collision behavior, tool and equipment checks, and the legacy item, particle, and XP drops.

- **BlockBlackIce** — `black_ice`
- **BlockBouncyBetweenlands** — `rubber_block`
- **BlockCircleGem** — `aqua_middle_gem_ore`, `crimson_middle_gem_ore`, `green_middle_gem_ore`
- **BlockCompactedMud** — `compacted_mud`
- **BlockCragrock** — `cragrock`
- **BlockDeadGrass** — `dead_grass`
- **BlockDugDirt** — `dug_swamp_dirt`, `dug_purified_swamp_dirt`
- **BlockDugGrass** — `dug_swamp_grass`, `dug_purified_swamp_grass`
- **BlockGenericOre** — `valonite_ore`, `sulfur_ore`, `slimy_bone_ore`, `scabyst_ore`
- **BlockGenericStone** — `generic_stone`
- **BlockLyestone** — `lyestone`
- **BlockMistBridge** — `mist_bridge`
- **BlockMud** — `mud`
- **BlockOctine** — `octine_block`
- **BlockPeat** — `peat`
- **BlockPeatSmouldering** — `peat_smouldering`
- **BlockShadowWalker** — `shadow_walker`
- **BlockSilt** — `silt`, `filtered_silt`
- **BlockSlimyGrass** — `slimy_grass`
- **BlockSludgyDirt** — `sludgy_dirt`
- **BlockSnowBetweenlands** — `snow`
- **BlockSpreadingSludgyDirt** — `spreading_sludgy_dirt`
- **BlockStalactite** — `stalactite`
- **BlockSwampGrass** — `swamp_grass`
- **BlockWisp** — `wisp`

### Trees and plants

Port growth, substrate checks, state variants, color providers, and sickle and shears drops. Saplings need the corresponding tree or root generator.

- **BlockAspectrusCrop** — `aspectrus_crop`
- **BlockBlackHatMushroom** — `black_hat_mushroom`
- **BlockBladderwortFlower** — `bladderwort_flower`
- **BlockBladderwortStalk** — `bladderwort_stalk`
- **BlockBogBeanFlower** — `bog_bean_flower`
- **BlockBogBeanStalk** — `bog_bean_stalk`
- **BlockBulbCappedMushroom** — `bulb_capped_mushroom`
- **BlockBulbCappedMushroomCap** — `bulb_capped_mushroom_cap`
- **BlockBulbCappedMushroomStalk** — `bulb_capped_mushroom_stalk`
- **BlockCaveGrass** — `cave_grass`
- **BlockCaveMoss** — `cave_moss`
- **BlockDoublePlantBL** — `pitcher_plant`, `volarpad`, `broomsedge`, `cardinal_flower`, `swamp_double_tallgrass`, `tall_cattail`
- **BlockEdgePlant** — `edge_shroom`, `edge_moss`, `edge_leaf`
- **BlockFallenLeaves** — `fallen_leaves`
- **BlockFlatheadMushroom** — `flat_head_mushroom`
- **BlockFungusCrop** — `fungus_crop`
- **BlockGiantRoot** — `giant_root`
- **BlockGoldenClubFlower** — `golden_club_flower`
- **BlockGoldenClubStalk** — `golden_club_stalk`
- **BlockHanger** — `hanger`
- **BlockHearthgroveLog** — `log_hearthgrove`
- **BlockHollowLog** — `hollow_log`
- **BlockLeavesSpiritTree** — `leaves_spirit_tree_top`, `leaves_spirit_tree_middle`, `leaves_spirit_tree_bottom`
- **BlockLichen** — `lichen`, `dead_lichen`
- **BlockLogBetweenlands** — `log_weedwood`, `log_nibbletwig`, `log_spirit_tree`, `log_portal`
- **BlockLogSap** — `log_sap`
- **BlockMarshMarigoldFlower** — `marsh_marigold_flower`
- **BlockMarshMarigoldStalk** — `marsh_marigold_stalk`
- **BlockMiddleFruitBush** — `middle_fruit_bush`
- **BlockMoss** — `moss`, `dead_moss`
- **BlockNesting** — `nesting_block_sticks`, `nesting_block_bones`
- **BlockNettle** — `nettle`
- **BlockNettleFlowered** — `nettle_flowered`
- **BlockPhragmites** — `phragmites`
- **BlockPlant** — `swamp_plant`, `arrow_arum`, `blue_eyed_grass`, `blue_iris`, `boneset`, `bottle_brush_grass`, `button_bush`, `cattail`, `copper_iris`, `marsh_hibiscus`, `marsh_mallow`, `milkweed`, `pickerel_weed`, `shoots`, `sludgecreep`, `soft_rush`, `swamp_tallgrass`, `dead_weedwood_bush`
- **BlockPoisonIvy** — `poison_ivy`
- **BlockRoot** — `root`
- **BlockRottenLog** — `log_rotten_bark`
- **BlockRubberLog** — `log_rubber`
- **BlockSaplingBetweenlands** — `sapling_weedwood`, `sapling_sap`, `sapling_rubber`, `sapling_hearthgrove`, `sapling_nibbletwig`, `root_pod`
- **BlockSaplingSpiritTree** — `sapling_spirit_tree`
- **BlockShelfFungus** — `shelf_fungus`
- **BlockSludgeDungeonHangingPlant** — `cryptweed`, `string_roots`
- **BlockSludgeDungeonPlant** — `tall_sludgecreep`, `pale_grass`, `rotbulb`
- **BlockSpreadingRottenLog** — `log_spreading_rotten_bark`
- **BlockSundew** — `sundew`
- **BlockSwampReed** — `swamp_reed`
- **BlockThorns** — `thorns`
- **BlockTintedLeaves** — `leaves_weedwood_tree`, `leaves_sap_tree`, `leaves_rubber_tree`, `leaves_hearthgrove_tree`, `leaves_nibbletwig_tree`
- **BlockVenusFlyTrap** — `venus_fly_trap`
- **BlockWeedwoodBush** — `weedwood_bush`
- **BlockWeedwoodBushInfested** — `weedwood_bush_infested_0`, `weedwood_bush_infested_1`, `weedwood_bush_infested_2`, `weedwood_bush_infested_3`, `weedwood_bush_infested_4`
- **BlockWeepingBlue** — `weeping_blue`

### Building variants and decorative shapes

Port variant states and subtype items, model geometry and connections, and client render layers. The remaining stairs require the Cragrock or Carved Mud Brick state.

- **BlockAmatePaperPane** — `amate_paper_pane_1`, `amate_paper_pane_2`, `amate_paper_pane_3`
- **BlockBLColored** — `samite`
- **BlockBetweenstonePebblePile** — `betweenstone_pebble_pile`
- **BlockCarvedMudBrick** — `mud_bricks_carved`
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
- **BlockMudTiles** — `mud_tiles`
- **BlockPaneBetweenlands** — `silt_glass_pane`
- **BlockPolishedDentrothyst** — `polished_dentrothyst`
- **BlockReedMat** — `reed_mat`
- **BlockReedMatColored** — `reed_mat_colored`
- **BlockRottenBarkCarved** — `log_rotten_bark_carved_1`, `log_rotten_bark_carved_2`, `log_rotten_bark_carved_3`, `log_rotten_bark_carved_4`, `log_rotten_bark_carved_5`, `log_rotten_bark_carved_6`, `log_rotten_bark_carved_7`, `log_rotten_bark_carved_8`, `log_rotten_bark_carved_9`, `log_rotten_bark_carved_10`, `log_rotten_bark_carved_11`, `log_rotten_bark_carved_12`, `log_rotten_bark_carved_13`, `log_rotten_bark_carved_14`, `log_rotten_bark_carved_15`, `log_rotten_bark_carved_16`
- **BlockSamiteCanvasPanel** — `samite_canvas_panel`
- **BlockSamiteCanvasPanelRotated** — `samite_canvas_panel_rotated`
- **BlockStairsBetweenlands** — `cragrock_stairs`, `mud_brick_stairs_decay_1`, `mud_brick_stairs_decay_2`, `mud_brick_stairs_decay_3`, `mud_brick_stairs_decay_4`
- **BlockTemplePillar** — `temple_pillar`, `betweenstone_pillar`, `pitstone_pillar`, `limestone_pillar`, `cragrock_pillar`
- **BlockThatchRoof** — `thatch_roof`
- **BlockWalkway** — `walkway`
- **BlockWoodenSupportBeam** — `wooden_support_beam_rotten_1`, `wooden_support_beam_rotten_2`, `wooden_support_beam_rotten_3`

### Dungeon blocks and portals

Port block entities, spawners, traps, multiblock checks, encounter hooks, and portal travel rules.

- **BlockBeamLensSupport** — `mud_tower_beam_lens_supports`
- **BlockBeamOrigin** — `mud_tower_beam_origin`
- **BlockBeamRelay** — `mud_tower_beam_relay`
- **BlockBeamTube** — `mud_tower_beam_tube`
- **BlockBrazier** — `mud_tower_brazier`
- **BlockDecayPitControl** — `decay_pit_control`
- **BlockDecayPitGroundChain** — `decay_pit_ground_chain`
- **BlockDecayPitHangingChain** — `decay_pit_hanging_chain`
- **BlockDecayPitInvisibleFloorBlock** — `decay_pit_invisible_floor_block`
- **BlockDecayPitInvisibleFloorBlockDiagonal** — `decay_pit_invisible_floor_block_diagonal`
- **BlockDecayPitInvisibleFloorBlockL1** — `decay_pit_invisible_floor_block_l_1`
- **BlockDecayPitInvisibleFloorBlockL2** — `decay_pit_invisible_floor_block_l_2`
- **BlockDecayPitInvisibleFloorBlockR1** — `decay_pit_invisible_floor_block_r_1`
- **BlockDecayPitInvisibleFloorBlockR2** — `decay_pit_invisible_floor_block_r_2`
- **BlockDiagonalEnergyBarrier** — `diagonal_energy_barrier`
- **BlockDruidStone** — `druid_stone_1`, `druid_stone_2`, `druid_stone_3`, `druid_stone_4`, `druid_stone_5`, `druid_stone_6`
- **BlockDungeonDoorCombination** — `dungeon_door_combination`
- **BlockDungeonDoorRunes** — `dungeon_door_runes`, `dungeon_door_runes_mimic`, `dungeon_door_runes_crawler`
- **BlockDungeonWallCandle** — `dungeon_wall_candle`
- **BlockEnergyBarrier** — `energy_barrier`
- **BlockEnergyBarrierMud** — `energy_barrier_mud`
- **BlockGenericCollapsing** — `weak_betweenstone_tiles`, `weak_polished_limestone`, `weak_mossy_betweenstone_tiles`, `weak_smooth_cragrock`
- **BlockItemCage** — `item_cage`
- **BlockLootPot** — `loot_pot`
- **BlockLootUrn** — `loot_urn`
- **BlockMobSpawnerBetweenlands** — `mob_spawner`
- **BlockMudBrickAlcove** — `mud_brick_alcove`
- **BlockMudBrickSpikeTrap** — `mud_brick_spike_trap`
- **BlockMudLootPot** — `mud_loot_pot`
- **BlockMudTilesSpikeTrap** — `mud_tiles_spike_trap`
- **BlockPortalFrame** — `portal_frame`
- **BlockPossessedBlock** — `possessed_block`
- **BlockPuffshroom** — `puffshroom`
- **BlockSpikeTrap** — `spike_trap`
- **BlockTarBeastSpawner** — `tar_beast_spawner`
- **BlockTarLootPot** — `tar_loot_pot`
- **BlockTreePortal** — `tree_portal`
- **BlockWaystone** — `waystone`
- **BlockWormDungeonPillar** — `worm_dungeon_pillar`

### Workstations, storage, and interactive blocks

Port inventory and block-entity data, menus and processing rules, placement and item interactions, and associated renderers.

- **BlockAlembic** — `alembic`
- **BlockAnimator** — `animator`
- **BlockAspectVial** — `aspect_vial_block`
- **BlockBLDualFurnace** — `sulfur_furnace_dual`, `sulfur_furnace_dual_active`
- **BlockBLFurnace** — `sulfur_furnace`, `sulfur_furnace_active`
- **BlockBarrel** — `weedwood_barrel`, `syrmorite_barrel`
- **BlockCenser** — `censer`
- **BlockChestBetweenlands** — `weedwood_chest`
- **BlockCompostBin** — `compost_bin`
- **BlockCrabPot** — `crab_pot`
- **BlockCrabPotFilter** — `crab_pot_filter`
- **BlockDruidAltar** — `druid_altar`
- **BlockFilteredSiltGlassJar** — `filtered_silt_glass_jar`
- **BlockFishTrimmingTable** — `fish_trimming_table`
- **BlockFishingTackleBox** — `fishing_tackle_box`
- **BlockGeckoCage** — `gecko_cage`
- **BlockGroundItem** — `ground_item`
- **BlockGrubHub** — `grub_hub`
- **BlockHopperBetweenlands** — `syrmorite_hopper`
- **BlockInfuser** — `infuser`
- **BlockItemShelf** — `item_shelf`
- **BlockMortar** — `mortar`
- **BlockMossBed** — `moss_bed`
- **BlockMothHouse** — `moth_house`
- **BlockMudFlowerPot** — `mud_flower_pot`
- **BlockMudFlowerPotCandle** — `mud_flower_pot_candle`
- **BlockOfferingTable** — `offering_table`
- **BlockPresent** — `present`
- **BlockPurifier** — `purifier`
- **BlockRepeller** — `repeller`
- **BlockRubberTap** — `weedwood_rubber_tap`, `syrmorite_rubber_tap`
- **BlockSiltGlassJar** — `silt_glass_jar`
- **BlockSimulacrum** — `simulacrum_deepman`, `simulacrum_lake_cavern`, `simulacrum_rootman`
- **BlockSmokingRack** — `smoking_rack`
- **BlockStandingWeedwoodSign** — `standing_weedwood_sign`
- **BlockSteepingPot** — `steeping_pot`
- **BlockWallWeedwoodSign** — `wall_weedwood_sign`
- **BlockWaterFilter** — `water_filter`
- **BlockWeedwoodJukebox** — `weedwood_jukebox`
- **BlockWeedwoodWorkbench** — `weedwood_workbench`
- **BlockWindChime** — `wind_chime`

### Lighting and traversal

Port attachment and orientation, light and extinction rules, particle effects, and traversal interactions.

- **BlockBauble** — `bauble`
- **BlockCavingRopeLight** — `caving_rope_light`
- **BlockDampTorch** — `damp_torch`
- **BlockGlowingGoop** — `glowing_goop`
- **BlockLantern** — `lantern_paper_1`, `lantern_paper_2`, `lantern_paper_3`
- **BlockLanternSiltGlass** — `lantern_silt_glass`
- **BlockRope** — `rope`
- **BlockSulfurTorch** — `sulfur_torch`
- **BlockSulfurTorchExtinguished** — `sulfur_torch_extinguished`
