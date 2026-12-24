package thebetweenlands.common.registries;

import thebetweenlands.common.item.food.DecayFoodItem;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Supplier;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.BlockItemStateProperties;
import thebetweenlands.common.block.terrain.BlockLifeCrystalStalactite;
import thebetweenlands.common.capability.equipment.EnumEquipmentInventory;
import thebetweenlands.common.item.EquipmentItem;
import thebetweenlands.common.item.InventoryItemOpener;
import thebetweenlands.common.item.ItemAmuletSlot;
import thebetweenlands.common.item.ItemChiromawEgg;
import thebetweenlands.common.item.ItemChiromawTame;
import thebetweenlands.common.item.ItemCritter;
import thebetweenlands.common.item.ItemTarminion;
import thebetweenlands.common.item.ItemFumigant;
import thebetweenlands.common.item.ItemMobAnadia;
import thebetweenlands.common.item.ItemNet;
import thebetweenlands.common.item.ItemRingOfRecruitment;
import thebetweenlands.common.item.ItemSkullMask;
import thebetweenlands.common.item.LegacyItem;
import thebetweenlands.common.item.tools.ItemBLFishingRod;

// Resolve items after registration so deferred loaders never construct a second instance.
public enum ItemRegistry implements Supplier<Item> {
    ITEMS_MISC(Tab.ITEMS, variants("items_misc", 64)),
    ITEMS_CRUSHED(Tab.HERBLORE, variants("items_crushed", 64)),
    ITEMS_PLANT_DROP(Tab.HERBLORE, variants("items_plant_drop", 64)),
    SWAMP_TALISMAN(Tab.ITEMS, variants("swamp_talisman", 1)),
    WEEDWOOD_ROWBOAT(Tab.ITEMS, stack(1)),
    DENTROTHYST_SHARD_ORANGE(Tab.ITEMS, ItemRegistry::plain),
    DENTROTHYST_SHARD_GREEN(Tab.ITEMS, ItemRegistry::plain),
    FISH_BAIT(Tab.ITEMS, durable(64)),
    FUMIGANT(Tab.ITEMS, ItemFumigant::new),
    SAP_BALL(Tab.ITEMS),
    ROTTEN_FOOD(Tab.HIDDEN, ItemRegistry::plain),
    MIDDLE_FRUIT_BUSH_SEEDS(Tab.PLANTS),
    SPORES(Tab.PLANTS, ItemRegistry::plain),
    ASPECTRUS_SEEDS(Tab.PLANTS, ItemRegistry::plain),
    MIRE_SNAIL_EGG(Tab.ITEMS, food(2, 0.2F)),
    MIRE_SNAIL_EGG_COOKED(Tab.ITEMS, food(8, 1F)),
    FROG_LEGS_RAW(Tab.ITEMS, food(2, 0.4F)),
    FROG_LEGS_COOKED(Tab.ITEMS, food(4, 0.6F)),
    SNAIL_FLESH_RAW(Tab.ITEMS, food(2, 0.4F)),
    SNAIL_FLESH_COOKED(Tab.ITEMS, food(4, 0.7F)),
    REED_DONUT(Tab.ITEMS, food(6, 0.6F)),
    JAM_DONUT(Tab.ITEMS, food(10, 0.6F)),
    GERTS_DONUT(Tab.ITEMS, food(6, 0.6F)),
    ASPECTRUS_FRUIT(Tab.HERBLORE, ItemRegistry::plain),
    PUFFSHROOM_TENDRIL(Tab.ITEMS, food(6, 0.6F)),
    KRAKEN_TENTACLE(Tab.ITEMS, food(8, 0.9F)),
    KRAKEN_CALAMARI(Tab.ITEMS, food(14, 1F)),
    MIDDLE_FRUIT(Tab.ITEMS),
    MINCE_PIE(Tab.ITEMS, food(8, 1F)),
    CHRISTMAS_PUDDING(Tab.ITEMS, food(6, 0.95F)),
    CANDY_CANE(Tab.ITEMS, food(4, 0.85F)),
    WEEPING_BLUE_PETAL(Tab.ITEMS),
    WIGHT_HEART(Tab.ITEMS, food(0, 0.0F)),
    YELLOW_DOTTED_FUNGUS(Tab.ITEMS, food(6, 0.6F)),
    SILT_CRAB_CLAW(Tab.ITEMS),
    CRAB_STICK(Tab.ITEMS, food(5, 0.9F)),
    SLUDGE_JELLO(Tab.ITEMS, food(4, 0.9F)),
    MIDDLE_FRUIT_JELLO(Tab.ITEMS, food(8, 1.0F)),
    SAP_JELLO(Tab.ITEMS, () -> new DecayFoodItem(4, 0.9F, 4)),
    MARSHMALLOW(Tab.ITEMS, food(4, 0.3F)),
    MARSHMALLOW_PINK(Tab.ITEMS, food(4, 0.3F)),
    FLAT_HEAD_MUSHROOM_ITEM(Tab.ITEMS),
    BLACK_HAT_MUSHROOM_ITEM(Tab.ITEMS, food(3, 0.6F)),
    BULB_CAPPED_MUSHROOM_ITEM(Tab.ITEMS),
    SWAMP_REED_ITEM(Tab.PLANTS),
    SWAMP_KELP_ITEM(Tab.PLANTS),
    FRIED_SWAMP_KELP(Tab.ITEMS, food(4, 0.6F)),
    FORBIDDEN_FIG(Tab.ITEMS, DecayFoodItem::forbiddenFig),
    CANDY_BLUE(Tab.ITEMS, food(4, 1.0F)),
    CANDY_RED(Tab.ITEMS, food(4, 1.0F)),
    CANDY_YELLOW(Tab.ITEMS, food(4, 1.0F)),
    CHIROMAW_WING(Tab.ITEMS, food(0, 0F)),
    TANGLED_ROOT(Tab.ITEMS),
    MIRE_SCRAMBLE(Tab.ITEMS, food(12, 1F)),
    WEEPING_BLUE_PETAL_SALAD(Tab.ITEMS, food(6, 1.2F)),
    NIBBLESTICK(Tab.ITEMS, food(1, 0.1F)),
    SPIRIT_FRUIT(Tab.ITEMS),
    SUSHI(Tab.ITEMS, food(5, 1.0F)),
    ROCK_SNOT_PEARL(Tab.ITEMS, food(0, 0F)),
    PEARLED_PEAR(Tab.ITEMS, food(6, 0.6F)),
    ANADIA_MEAT_RAW(Tab.ITEMS, food(2, 0.2F)),
    ANADIA_MEAT_COOKED(Tab.ITEMS, food(4, 0.4F)),
    ANADIA_MEAT_SMOKED(Tab.ITEMS, food(8, 0.8F)),
    BARNACLE(Tab.ITEMS),
    BARNACLE_COOKED(Tab.ITEMS, food(2, 0.3F)),
    BARNACLE_SMOKED(Tab.ITEMS, food(4, 0.4F)),
    CRAB_STICK_SMOKED(Tab.ITEMS, food(10, 1F)),
    FROG_LEGS_SMOKED(Tab.ITEMS, food(6, 0.8F)),
    PUFFSHROOM_TENDRIL_SMOKED(Tab.ITEMS, food(8, 0.8F)),
    SILT_CRAB_CLAW_SMOKED(Tab.ITEMS, food(4, 0.8F)),
    SNAIL_FLESH_SMOKED(Tab.ITEMS, food(6, 0.9F)),
    OLM_EGG_RAW(Tab.ITEMS, food(1, 0.2F)),
    OLM_EGG_COOKED(Tab.ITEMS, food(2, 0.2F)),
    OLMLETTE(Tab.ITEMS, food(8, 0.6F)),
    SILK_GRUB(Tab.ITEMS, food(1, 0.2F)),
    DRINKABLE_BREW(Tab.ITEMS, variants("drinkable_brew", 64)),
    BONE_HELMET(Tab.GEARS, durable(66)),
    BONE_CHESTPLATE(Tab.GEARS, durable(96)),
    BONE_LEGGINGS(Tab.GEARS, durable(90)),
    BONE_BOOTS(Tab.GEARS, durable(78)),
    LURKER_SKIN_HELMET(Tab.GEARS, durable(132)),
    LURKER_SKIN_CHESTPLATE(Tab.GEARS, durable(192)),
    LURKER_SKIN_LEGGINGS(Tab.GEARS, durable(180)),
    LURKER_SKIN_BOOTS(Tab.GEARS, durable(156)),
    SYRMORITE_HELMET(Tab.GEARS, durable(176)),
    SYRMORITE_CHESTPLATE(Tab.GEARS, durable(256)),
    SYRMORITE_LEGGINGS(Tab.GEARS, durable(240)),
    SYRMORITE_BOOTS(Tab.GEARS, durable(208)),
    VALONITE_HELMET(Tab.GEARS, durable(385)),
    VALONITE_CHESTPLATE(Tab.GEARS, durable(560)),
    VALONITE_LEGGINGS(Tab.GEARS, durable(525)),
    VALONITE_BOOTS(Tab.GEARS, durable(455)),
    ANCIENT_HELMET(Tab.GEARS, durable(385)),
    ANCIENT_CHESTPLATE(Tab.GEARS, durable(560)),
    ANCIENT_LEGGINGS(Tab.GEARS, durable(525)),
    ANCIENT_BOOTS(Tab.GEARS, durable(455)),
    AMPHIBIOUS_HELMET(Tab.GEARS, () -> new InventoryItemOpener(132, true)),
    AMPHIBIOUS_CHESTPLATE(Tab.GEARS, () -> new InventoryItemOpener(192, true)),
    AMPHIBIOUS_LEGGINGS(Tab.GEARS, () -> new InventoryItemOpener(180, true)),
    AMPHIBIOUS_BOOTS(Tab.GEARS, () -> new InventoryItemOpener(156, true)),
    RUBBER_BOOTS(Tab.GEARS, durable(130)),
    MARSH_RUNNER_BOOTS(Tab.GEARS, durable(130)),
    SKULL_MASK(Tab.SPECIALS, ItemSkullMask::new),
    EXPLORERS_HAT(Tab.SPECIALS, durable(132)),
    SPIRIT_TREE_FACE_LARGE_MASK(Tab.SPECIALS, durable(66)),
    SPIRIT_TREE_FACE_SMALL_MASK(Tab.SPECIALS, durable(66)),
    SPIRIT_TREE_FACE_SMALL_MASK_ANIMATED(Tab.SPECIALS, ItemRegistry::plain),
    GALLERY_FRAME_SMALL(Tab.SPECIALS, ItemRegistry::plain),
    GALLERY_FRAME_LARGE(Tab.SPECIALS, ItemRegistry::plain),
    GALLERY_FRAME_VERY_LARGE(Tab.SPECIALS, ItemRegistry::plain),
    SILK_MASK(Tab.SPECIALS, durable(66)),
    WEEDWOOD_SWORD(Tab.GEARS, durable(80)),
    WEEDWOOD_SHOVEL(Tab.GEARS, durable(80)),
    WEEDWOOD_AXE(Tab.GEARS, durable(80)),
    WEEDWOOD_PICKAXE(Tab.GEARS, durable(80)),
    BONE_SWORD(Tab.GEARS, durable(320)),
    BONE_SHOVEL(Tab.GEARS, durable(320)),
    BONE_AXE(Tab.GEARS, durable(320)),
    BONE_PICKAXE(Tab.GEARS, durable(320)),
    OCTINE_SWORD(Tab.GEARS, durable(900)),
    OCTINE_SHOVEL(Tab.GEARS, durable(900)),
    OCTINE_AXE(Tab.GEARS, durable(900)),
    OCTINE_PICKAXE(Tab.GEARS, durable(900)),
    VALONITE_SWORD(Tab.GEARS, durable(2500)),
    VALONITE_SHOVEL(Tab.GEARS, durable(2500)),
    VALONITE_AXE(Tab.GEARS, durable(2500)),
    VALONITE_GREATAXE(Tab.GEARS, durable(5000)),
    VALONITE_PICKAXE(Tab.GEARS, durable(2500)),
    OCTINE_SHIELD(Tab.GEARS, durable(1800)),
    VALONITE_SHIELD(Tab.GEARS, durable(5000)),
    WEEDWOOD_SHIELD(Tab.GEARS, durable(160)),
    LIVING_WEEDWOOD_SHIELD(Tab.GEARS, durable(160)),
    SYRMORITE_SHIELD(Tab.GEARS, durable(1800)),
    BONE_SHIELD(Tab.GEARS, durable(640)),
    DENTROTHYST_SHIELD_GREEN(Tab.GEARS, durable(1200)),
    DENTROTHYST_SHIELD_GREEN_POLISHED(Tab.GEARS, durable(1200)),
    DENTROTHYST_SHIELD_ORANGE(Tab.GEARS, durable(1200)),
    DENTROTHYST_SHIELD_ORANGE_POLISHED(Tab.GEARS, durable(1200)),
    LURKER_SKIN_SHIELD(Tab.GEARS, durable(1200)),
    MANUAL_HL(Tab.ITEMS, stack(1)),
    SYRMORITE_SHEARS(Tab.GEARS),
    SICKLE(Tab.GEARS),
    SHOCKWAVE_SWORD(Tab.GEARS, durable(2500)),
    ANGLER_TOOTH_ARROW(Tab.GEARS, ItemRegistry::plain),
    POISONED_ANGLER_TOOTH_ARROW(Tab.GEARS, ItemRegistry::plain),
    OCTINE_ARROW(Tab.GEARS, ItemRegistry::plain),
    BASILISK_ARROW(Tab.GEARS, ItemRegistry::plain),
    SLUDGE_WORM_ARROW(Tab.GEARS, thebetweenlands.common.item.tools.bow.ItemBLArrow::new),
    SHOCK_ARROW(Tab.GEARS, ItemRegistry::plain),
    CHIROMAW_BARB(Tab.GEARS, ItemRegistry::plain),
    WEEDWOOD_BOW(Tab.GEARS, durable(600)),
    PREDATOR_BOW(Tab.GEARS, durable(600)),
    WIGHTS_BANE(Tab.SPECIALS, durable(32)),
    SLUDGE_SLICER(Tab.SPECIALS, durable(32)),
    CRITTER_CRUNCHER(Tab.SPECIALS, durable(32)),
    HAG_HACKER(Tab.SPECIALS, durable(32)),
    VOODOO_DOLL(Tab.SPECIALS, durable(24)),
    SWIFT_PICK(Tab.SPECIALS, durable(2500)),
    ANCIENT_GREATSWORD(Tab.GEARS, durable(2500)),
    ANCIENT_BATTLE_AXE(Tab.GEARS, durable(2500)),
    PESTLE(Tab.GEARS, durable(128)),
    NET(Tab.GEARS, ItemNet::new),
    LURKER_SKIN_POUCH(Tab.GEARS, () -> new EquipmentItem(EnumEquipmentInventory.MISC, 3)),
    CAVING_ROPE(Tab.GEARS, ItemRegistry::plain),
    GRAPPLING_HOOK(Tab.GEARS, durable(16)),
    VOLARKITE(Tab.GEARS, durable(300)),
    SIMPLE_SLINGSHOT(Tab.GEARS, durable(64)),
    CHIROBARB_ERUPTER(Tab.SPECIALS, durable(64)),
    CHIROBARB_SHOCK_ERUPTER(Tab.SPECIALS, durable(64)),
    WEEDWOOD_FISHING_ROD(Tab.GEARS, ItemBLFishingRod::new),
    FISHING_SPEAR(Tab.GEARS, durable(64)),
    FISHING_SPEAR_AMPHIBIOUS(Tab.GEARS, durable(64)),
    FISHING_SPEAR_AMPHIBIOUS_ROBUST(Tab.GEARS, durable(128)),
    MIST_STAFF(Tab.SPECIALS, durable(64)),
    SHADOW_STAFF(Tab.SPECIALS, durable(64)),
    BL_BUCKET(Tab.GEARS, variants("bl_bucket", 16)),
    BL_BUCKET_RUBBER(Tab.GEARS, variants("bl_bucket_rubber", 1)),
    BL_BUCKET_INFUSION(Tab.GEARS, variants("bl_bucket_infusion", 1)),
    BL_BUCKET_PLANT_TONIC(Tab.GEARS, variants("bl_bucket_plant_tonic", 1)),
    SYRMORITE_BUCKET_SOLID_RUBBER(Tab.GEARS, stack(1)),
    BL_BUCKET_FISH_OIL(Tab.GEARS, variants("bl_bucket_fish_oil", 1)),
    ASTATOS(Tab.SPECIALS, stack(1)),
    BETWEEN_YOU_AND_ME(Tab.SPECIALS, stack(1)),
    CHRISTMAS_ON_THE_MARSH(Tab.SPECIALS, stack(1)),
    THE_EXPLORER(Tab.SPECIALS, stack(1)),
    HAG_DANCE(Tab.SPECIALS, stack(1)),
    LONELY_FIRE(Tab.SPECIALS, stack(1)),
    MYSTERIOUS_RECORD(Tab.SPECIALS, stack(1)),
    ANCIENT(Tab.SPECIALS, stack(1)),
    BENEATH_A_GREEN_SKY(Tab.SPECIALS, stack(1)),
    DJ_WIGHTS_MIXTAPE(Tab.SPECIALS, stack(1)),
    ONWARDS(Tab.SPECIALS, stack(1)),
    STUCK_IN_THE_MUD(Tab.SPECIALS, stack(1)),
    WANDERING_WISPS(Tab.SPECIALS, stack(1)),
    WATERLOGGED(Tab.SPECIALS, stack(1)),
    DEEP_WATER_THEME(Tab.HIDDEN, stack(1)),
    WEEDWOOD_DOOR_ITEM(Tab.BLOCKS),
    SYRMORITE_DOOR_ITEM(Tab.BLOCKS),
    RUBBER_TREE_PLANK_DOOR_ITEM(Tab.BLOCKS),
    GIANT_ROOT_PLANK_DOOR_ITEM(Tab.BLOCKS),
    HEARTHGROVE_PLANK_DOOR_ITEM(Tab.BLOCKS),
    NIBBLETWIG_PLANK_DOOR_ITEM(Tab.BLOCKS),
    SCABYST_DOOR_ITEM(Tab.BLOCKS),
    ROTTEN_PLANK_DOOR_ITEM(Tab.BLOCKS),
    WEEDWOOD_DOOR_TREATED_ITEM(Tab.BLOCKS),
    RUBBER_TREE_PLANK_DOOR_TREATED_ITEM(Tab.BLOCKS),
    GIANT_ROOT_PLANK_DOOR_TREATED_ITEM(Tab.BLOCKS),
    HEARTHGROVE_PLANK_DOOR_TREATED_ITEM(Tab.BLOCKS),
    NIBBLETWIG_PLANK_DOOR_TREATED_ITEM(Tab.BLOCKS),
    ROTTEN_PLANK_DOOR_TREATED_ITEM(Tab.BLOCKS),
    WEEDWOOD_SIGN_ITEM(Tab.BLOCKS, stack(16)),
    CRIMSON_MIDDLE_GEM(Tab.ITEMS, ItemRegistry::plain),
    AQUA_MIDDLE_GEM(Tab.ITEMS, ItemRegistry::plain),
    GREEN_MIDDLE_GEM(Tab.ITEMS, ItemRegistry::plain),
    LIFE_CRYSTAL(Tab.ITEMS, durable(128)),
    LIFE_CRYSTAL_FRAGMENT(Tab.ITEMS, durable(64)),
    TEST_ITEM(Tab.HIDDEN, stack(1)),
    TEST_ITEM_CHIMP(Tab.HIDDEN, stack(1)),
    TEST_ITEM_CHIMP_RULER(Tab.HIDDEN, stack(1)),
    LOCATION_DEBUG(Tab.HIDDEN, stack(1)),
    PYRAD_FLAME(Tab.ITEMS, ItemRegistry::plain),
    CRITTER(Tab.ITEMS, ItemCritter::new),
    SLUDGE_WORM_EGG_SAC(Tab.ITEMS, stack(16)),
    TINY_SLUDGE_WORM(Tab.ITEMS, () -> new thebetweenlands.common.item.misc.ItemMob("tiny_sludge_worm")),
    TINY_SLUDGE_WORM_HELPER(Tab.ITEMS, () -> new thebetweenlands.common.item.misc.ItemMob("tiny_sludge_worm_helper")),
    ANADIA(Tab.ITEMS, ItemMobAnadia::new),
    JELLYFISH(Tab.ITEMS, stack(1)),
    SILT_CRAB(Tab.ITEMS, stack(1)),
    BUBBLER_CRAB(Tab.ITEMS, stack(1)),
    FRESHWATER_URCHIN(Tab.ITEMS, stack(1)),
    CHIROMAW_EGG(Tab.ITEMS, () -> new ItemChiromawEgg(false)),
    CHIROMAW_EGG_LIGHTNING(Tab.ITEMS, () -> new ItemChiromawEgg(true)),
    CHIROMAW_TAME(Tab.ITEMS, () -> new ItemChiromawTame(false)),
    CHIROMAW_TAME_LIGHTNING(Tab.ITEMS, () -> new ItemChiromawTame(true)),
    SHIMMER_STONE(Tab.ITEMS, stack(1)),
    TARMINION(Tab.ITEMS, ItemTarminion::new),
    MOSS_BED_ITEM(Tab.BLOCKS, ItemRegistry::plain),
    SLUDGE_BALL(Tab.ITEMS, ItemRegistry::plain),
    ELIXIR(Tab.HERBLORE, variants("elixir", 1)),
    DENTROTHYST_VIAL(Tab.HERBLORE, variants("dentrothyst_vial", 64)),
    DENTROTHYST_FLUID_VIAL(Tab.HERBLORE, variants("dentrothyst_fluid_vial", 16)),
    ASPECT_VIAL(Tab.HERBLORE, variants("aspect_vial", 1)),
    GLUE(Tab.HIDDEN, ItemRegistry::plain),
    AMULET(Tab.SPECIALS, () -> new EquipmentItem(EnumEquipmentInventory.AMULET, 0)),
    AMULET_SLOT(Tab.SPECIALS, ItemAmuletSlot::new),
    ROPE_ITEM(Tab.ITEMS, ItemRegistry::plain),
    RING_OF_POWER(Tab.SPECIALS, () -> new EquipmentItem(EnumEquipmentInventory.RING, 1800)),
    RING_OF_FLIGHT(Tab.SPECIALS, () -> new EquipmentItem(EnumEquipmentInventory.RING, 1800)),
    RING_OF_RECRUITMENT(Tab.SPECIALS, ItemRingOfRecruitment::new),
    RING_OF_SUMMONING(Tab.SPECIALS, () -> new EquipmentItem(EnumEquipmentInventory.RING, 256)),
    RING_OF_DISPERSION(Tab.SPECIALS, () -> new EquipmentItem(EnumEquipmentInventory.RING, 300)),
    RING_OF_GATHERING(Tab.SPECIALS, () -> new EquipmentItem(EnumEquipmentInventory.RING, 0)),
    ANGRY_PEBBLE(Tab.ITEMS, ItemRegistry::plain),
    LORE_SCRAP(Tab.SPECIALS, variants("lore_scrap", 1)),
    TAINTED_POTION(Tab.HIDDEN, stack(1)),
    OCTINE_INGOT(Tab.ITEMS, ItemRegistry::plain),
    MUMMY_BAIT(Tab.SPECIALS, ItemRegistry::plain),
    SAP_SPIT(Tab.ITEMS, ItemRegistry::plain),
    BARK_AMULET(Tab.SPECIALS, () -> new EquipmentItem(EnumEquipmentInventory.MISC, 14400)),
    EMPTY_AMATE_MAP(Tab.SPECIALS, ItemRegistry::plain),
    AMATE_MAP(Tab.SPECIALS, ItemRegistry::plain),
    BONE_WAYFINDER(Tab.SPECIALS, durable(10)),
    MAGIC_ITEM_MAGNET(Tab.SPECIALS, () -> new EquipmentItem(EnumEquipmentInventory.MISC, 2048)),
    GEM_SINGER(Tab.SPECIALS, durable(28)),
    SHAMBLER_TONGUE(Tab.ITEMS, ItemRegistry::plain),
    RUNE_DOOR_KEY(Tab.ITEMS, stack(1)),
    LURKER_SKIN_PATCH(Tab.ITEMS, stack(16)),
    DRAETON_BALLOON(Tab.ITEMS, ItemRegistry::plain),
    DRAETON_BURNER(Tab.ITEMS, ItemRegistry::plain),
    DRAETON(Tab.ITEMS, thebetweenlands.common.item.ItemDraeton::new),
    DRAETON_UPGRADE_FURNACE(Tab.ITEMS, stack(1)),
    DRAETON_UPGRADE_ANCHOR(Tab.ITEMS, stack(1)),
    DRAETON_UPGRADE_CRAFTING(Tab.ITEMS, stack(1)),
    WEEDWOOD_ROWBOAT_UPGRADE_LANTERN(Tab.ITEMS, stack(1)),
    SNOT_POD(Tab.ITEMS, stack(1)),
    BL_NAME_TAG(Tab.ITEMS, ItemRegistry::plain),
    AA_UPGRADE_ELECTRIC(Tab.GEARS, ItemRegistry::plain),
    AA_UPGRADE_GLIDE(Tab.GEARS, ItemRegistry::plain),
    AA_UPGRADE_LEAP(Tab.GEARS, ItemRegistry::plain),
    AA_UPGRADE_URCHIN(Tab.GEARS, ItemRegistry::plain),
    AA_UPGRADE_VORTEX(Tab.GEARS, ItemRegistry::plain),
    AA_UPGRADE_TRIGGER(Tab.GEARS, durable(600)),
    AA_UPGRADE_TOGGLE(Tab.GEARS, durable(600)),
    DYE(Tab.ITEMS, variants("dye", 64)),
    ITEM_FRAME(Tab.ITEMS, variants("item_frame", 64)),
    PHEROMONE_THORAX(Tab.ITEMS, ItemRegistry::plain),
    SILK_BUNDLE(Tab.GEARS, () -> new InventoryItemOpener(1, false)),
    SILK_FILTER(Tab.ITEMS, durable(2000)),
    MOSS_FILTER(Tab.ITEMS, durable(400)),
    SILKY_PEBBLE(Tab.ITEMS, ItemRegistry::plain);

    public enum Tab { BLOCKS, ITEMS, GEARS, SPECIALS, PLANTS, HERBLORE, HIDDEN }

    public static final List<ItemRegistry> ITEMS = List.of(values());
    private static final Map<String, Tab> TABS = new HashMap<>();

    static {
        for (ItemRegistry entry : ITEMS) {
            TABS.put(entry.path, entry.tab);
        }
    }

    private final String path;
    private final Tab tab;
    private final Supplier<Item> factory;

    // PlantItems or the corresponding block already supplies these entries.
    ItemRegistry(Tab tab) {
        this(tab, null);
    }

    ItemRegistry(Tab tab, Supplier<Item> factory) {
        this.path = name().toLowerCase(Locale.ROOT);
        this.tab = tab;
        this.factory = factory;
    }

    public static Tab tab(String path) {
        return TABS.get(path);
    }

    @Override
    public Item get() {
        return BuiltInRegistries.ITEM.getOptional(BlockRegistry.id(path)).orElseThrow();
    }

    public static void register(BiConsumer<String, Supplier<Item>> registrar) {
        PlantItems.register(registrar);
        EntityRegistry.registerEggs(registrar);
        registrar.accept("slimy_bone", ItemRegistry::plain);
        for (ItemRegistry entry : ITEMS) {
            if (entry.factory != null) registrar.accept(entry.path, entry.factory);
        }
    }

    private static Item plain() {
        return new Item(new Item.Properties());
    }

    private static Supplier<Item> variants(String path, int size) {
        return () -> ItemVariants.create(path, new Item.Properties().stacksTo(size));
    }

    private static Supplier<Item> stack(int size) {
        return () -> new Item(new Item.Properties().stacksTo(size));
    }

    private static Supplier<Item> durable(int uses) {
        return () -> new Item(new Item.Properties().durability(uses));
    }

    private static Supplier<Item> food(int nutrition, float saturation) {
        return () -> new Item(new Item.Properties().food(new FoodProperties.Builder()
                .nutrition(nutrition).saturationModifier(saturation).build()));
    }

    // Item tags cannot distinguish components on different stacks of the same item.
    public static boolean matchesOreDictionary(String name, ItemStack stack) {
        if (stack.isEmpty()) return false;
        return switch (name) {
            case "nuggetSyrmorite" -> miscVariant(stack) == 41;
            case "nuggetOctine" -> miscVariant(stack) == 42;
            case "nuggetValonite" -> miscVariant(stack) == 43;
            case "ingotSyrmorite" -> miscVariant(stack) == 11;
            case "gemValonite" -> miscVariant(stack) == 19;
            case "gemScabyst" -> miscVariant(stack) == 39;
            case "stickWood" -> miscVariant(stack) == 20;
            case "bone" -> stack.is(BuiltInRegistries.ITEM.get(BlockRegistry.id("slimy_bone"))) || miscVariant(stack) == 14;
            case "oreLifeCrystal" -> stack.is(WorldgenRegistry.block("life_crystal_stalactite").asItem())
                    && Boolean.TRUE.equals(stack.getOrDefault(DataComponents.BLOCK_STATE, BlockItemStateProperties.EMPTY)
                            .get(BlockLifeCrystalStalactite.ORE));
            default -> {
                if (!name.matches("[a-z][a-zA-Z0-9]*")) yield false;
                String tag = name.replaceAll("([A-Z])", "_$1").toLowerCase(Locale.ROOT);
                yield stack.is(TagKey.create(Registries.ITEM, BlockRegistry.id("ore_dictionary/" + tag)));
            }
        };
    }

    public static boolean isIngotFromOre(ItemStack input, ItemStack output) {
        return isOre(input) && isIngot(output);
    }

    public static boolean isOre(ItemStack stack) {
        if (stack.isEmpty()) return false;
        var id = BuiltInRegistries.ITEM.getKey(stack.getItem());
        return id.getNamespace().equals(BlockRegistry.MOD_ID) && switch (id.getPath()) {
            case "octine_ore", "syrmorite_ore", "sulfur_ore", "valonite_ore" -> true;
            default -> false;
        };
    }

    public static boolean isIngot(ItemStack stack) {
        if (stack.isEmpty()) return false;
        return stack.is(OCTINE_INGOT.get()) || switch (miscVariant(stack)) {
            case 11, 18, 19 -> true; // Syrmorite ingot, sulfur and valonite shard
            default -> false;
        };
    }

    public static boolean isNugget(ItemStack stack) {
        return !stack.isEmpty() && switch (miscVariant(stack)) {
            case 41, 42, 43 -> true; // Syrmorite, octine and valonite splinter
            default -> false;
        };
    }

    private static int miscVariant(ItemStack stack) {
        return stack.is(ITEMS_MISC.get()) ? LegacyItem.metadata(stack) : -1;
    }
}
