package thebetweenlands.common.registries;

import com.google.common.base.Suppliers;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Supplier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import thebetweenlands.common.entity.EntityModelMob;
import thebetweenlands.common.entity.EntityModelObject;
import thebetweenlands.common.entity.EntityTameableBL;
import thebetweenlands.common.entity.mobs.EntityChiromawHatchling;
import thebetweenlands.common.entity.mobs.EntityGecko;
import thebetweenlands.common.entity.mobs.EntitySwampHag;
import thebetweenlands.common.entity.mobs.EntityVolatileSoul;
import thebetweenlands.common.entity.projectiles.EntityBLArrow;
import thebetweenlands.common.entity.projectiles.EntityChiromawDroppings;
import thebetweenlands.common.entity.projectiles.EntityPyradFlame;
import thebetweenlands.common.entity.projectiles.EntityThrownTarminion;

public final class EntityRegistry {
    private static final List<Entry<?>> TYPES = new ArrayList<>();
    private static final List<MobEntry<?>> MOBS = new ArrayList<>();
    private static final List<Entry<?>> SHARED_MODELS = new ArrayList<>();

    private static final Entry<EntityGecko> GECKO = living("gecko", EntityGecko::new, MobCategory.CREATURE,
            0.75F, 0.35F, 4, 1, EntityGecko::createAttributes, new Egg(0xFF8000, 0x22E0B1));
    private static final Entry<EntitySwampHag> SWAMP_HAG = living("swamp_hag", EntitySwampHag::new, MobCategory.MONSTER,
            0.6F, 1.8F, 4, 3, EntitySwampHag::createAttributes, new Egg(0x6E5B36, 0x226124));

    static {
        // Width, height, tracking range in chunks, update interval in ticks, then mob data.
        mob("dark_druid", 0.9F, 1.9F, 4, 3, MobCategory.MONSTER, 50, new Egg(0x000000, 0xFF0000));
        mob("angler", 0.8F, 0.7F, 4, 3, MobCategory.MONSTER, 20, new Egg(0x546332, 0x49FFFF));
        mob("sludge", 1.1F, 1.2F, 4, 3, MobCategory.MONSTER, 20, new Egg(0x726459, 0x726459));
        mob("wight", 0.7F, 2.2F, 4, 3, MobCategory.MONSTER, 76, new Egg(0xECF8E0, 0x243B0B));
        mob("firefly", 0.6F, 0.6F, 4, 3, MobCategory.CREATURE, 4, new Egg(0xDCFF51, 0x402A21));
        mob("sporeling", 0.3F, 0.6F, 4, 1, MobCategory.CREATURE, 5, new Egg(0x696144, 0xFFFB00));
        mob("leech", 0.7F, 0.3F, 4, 3, MobCategory.MONSTER, 20, new Egg(0x804E3D, 0x635940));
        mob("dragonfly", 0.9F, 0.5F, 4, 3, MobCategory.AMBIENT, 10, new Egg(0x356721, 0xC0FFEE));
        mob("blood_snail", 0.7F, 0.5F, 4, 3, MobCategory.MONSTER, 5, new Egg(0x8E9456, 0xB3261E));
        mob("mire_snail", 0.75F, 0.6F, 4, 3, MobCategory.CREATURE, 5, new Egg(0x8E9456, 0xF2FA96));
        mob("mire_snail_egg", 0.45F, 0.35F, 4, 3, MobCategory.CREATURE, 5);
        SHARED_MODELS.add(EntityRegistry.<EntityBLArrow>define("bl_arrow", EntityBLArrow::new, MobCategory.MISC, 0.5F, 0.5F, 4, 20));
        object("snail_poison_jet", 0.25F, 0.25F, 4, 3);
        mob("lurker", 1.6F, 0.9F, 4, 3, MobCategory.CREATURE, 55, new Egg(0x283320, 0x827856));
        mob("termite", 0.9F, 0.6F, 4, 3, MobCategory.MONSTER, 8, new Egg(0xD9D7A7, 0xD99830));
        mob("toad", 1.6F, 1.5F, 4, 3, MobCategory.CREATURE, 60, new Egg(0x405C3B, 0x7ABA45));
        mob("olm", 0.95F, 0.25F, 4, 3, MobCategory.CREATURE, 8, new Egg(0xE8D8B8, 0xE79B7B));
        mob("chiromaw", 0.7F, 0.9F, 4, 3, MobCategory.MONSTER, 10, new Egg(0x142728, 0x7A4E42));
        mob("frog", 0.7F, 0.5F, 4, 20, MobCategory.CREATURE, 3, new Egg(0x1E4921, 0x479219));
        object("sword_energy", 1F, 1F, 4, 3);
        object("shockwave_sword_item", 0.25F, 1.0F, 4, 3);
        object("shockwave_block", 1.0F, 1.0F, 4, 3);
        mob("gas_cloud", 1.75F, 1.75F, 4, 3, MobCategory.MONSTER, 16, new Egg(0x61988D, 0x4C7F76));
        SHARED_MODELS.add(EntityRegistry.<EntityVolatileSoul>define("volatile_soul", EntityVolatileSoul::new, MobCategory.MISC, 0.3F, 0.3F, 4, 3));
        mob("tar_beast", 1.25F, 2F, 4, 3, MobCategory.MONSTER, 100, new Egg(0x000000, 0x202020));
        mob("silt_crab", 0.8F, 0.6F, 4, 3, MobCategory.MONSTER, 8, new Egg(0x468282, 0xBC4114));
        mob("pyrad", 0.7F, 1.2F, 4, 3, MobCategory.MONSTER, 60, new Egg(0x5E4726, 0x2D4231));
        SHARED_MODELS.add(EntityRegistry.<EntityPyradFlame>define("pyrad_flame", EntityPyradFlame::new, MobCategory.MISC, 0.3125F, 0.3125F, 4, 3));
        mob("peat_mummy", 1.0F, 1.2F, 4, 1, MobCategory.MONSTER, 110, new Egg(0x524D3A, 0x69463F));
        mob("tarminion", 0.3F, 0.5F, 4, 1, MobCategory.CREATURE, 60, new Egg(0x000000, 0x2E2E2E));
        SHARED_MODELS.add(EntityRegistry.<EntityThrownTarminion>define("thrown_tarminion", EntityThrownTarminion::new, MobCategory.MISC, 0.25F, 0.25F, 4, 10));
        object("rope_node", 0.1F, 0.1F, 4, 1);
        object("grapping_hook_node", 0.1F, 0.1F, 4, 1);
        object("volarkite", 0.6F, 1.8F, 16, 20);
        mob("mummy_arm", 0.7F, 0.7F, 4, 20, MobCategory.CREATURE, 20);
        object("angry_pebble", 0.25F, 0.25F, 4, 3);
        mob("fortress_boss", 1.9F, 1.9F, 4, 1, MobCategory.MONSTER, 320, new Egg(0x000000, 0x00FFFA));
        mob("fortress_boss_spawner", 0.4F, 0.4F, 4, 20, MobCategory.MONSTER, 30);
        mob("fortress_boss_blockade", 1.0F, 0.2F, 4, 20, MobCategory.MONSTER, 20);
        object("fortress_boss_projectile", 0.65F, 0.65F, 4, 5);
        mob("fortress_boss_turret", 0.4F, 0.4F, 4, 20, MobCategory.MONSTER, 20);
        object("fortress_boss_teleporter", 1F, 1F, 4, 5);
        object("weedwood_rowboat", 2F, 0.9F, 4, 3);
        object("bl_elexir", 0.25F, 0.25F, 4, 20);
        mob("dreadful_mummy", 1.1F, 2.0F, 4, 1, MobCategory.MONSTER, 550, new Egg(0x000000, 0x591E08));
        object("sludge_ball", 0.75F, 0.75F, 4, 20);
        object("spore_jet", 1.6F, 3.0F, 4, 1);
        mob("smoll_sludge", 0.7F, 0.7F, 4, 3, MobCategory.MONSTER, 14, new Egg(0x726459, 0x726459));
        mob("greebling", 1F, 0.75F, 4, 3, MobCategory.CREATURE, 20, new Egg(0x7CB2AA, 0xC3726C));
        mob("boulder_sprite", 0.9F, 1.2F, 4, 3, MobCategory.MONSTER, 50, new Egg(0x799679, 0x879231));
        mob("spirit_tree_face_small", 0.9F, 0.9F, 4, 3, MobCategory.MONSTER, 20);
        mob("spirit_tree_face_large", 1.8F, 1.8F, 4, 3, MobCategory.MONSTER, 600);
        mob("tamed_spirit_tree_face", 0.9F, 0.9F, 4, 3, MobCategory.CREATURE, 50);
        object("sap_spit", 0.25F, 0.25F, 4, 20);
        object("spike_wave", 1F, 1F, 4, 3);
        object("root_grabber", 2F, 2F, 4, 3);
        object("spirit_tree_face_mask", 1F, 1F, 4, 20);
        mob("root_sprite", 0.3F, 0.55F, 4, 3, MobCategory.CREATURE, 5, new Egg(0x5D533D, 0x8F952B));
        object("predator_arrow_guide", 0.1F, 0.1F, 4, 3);
        mob("small_sludge_worm", 0.4375F, 0.3125F, 4, 3, MobCategory.MONSTER, 10, new Egg(0x6D3D39, 0x301411));
        mob("tiny_sludge_worm", 0.3125F, 0.3125F, 4, 3, MobCategory.MONSTER, 4, new Egg(0xDAC2A7, 0x5C4639));
        mob("large_sludge_worm", 0.8F, 0.8F, 4, 3, MobCategory.MONSTER, 60, new Egg(0x726459, 0xE2DED9));
        mob("tiny_worm_egg_sac", 1F, 0.5F, 4, 3, MobCategory.CREATURE, 5);
        mob("tiny_sludge_worm_helper", 0.3125F, 0.3125F, 4, 3, MobCategory.MONSTER, 30, new Egg(0xDAC2A7, 0x5C4639));
        object("lurker_skin_raft", 1.25F, 0.25F, 4, 3);
        mob("shambler", 0.95F, 1.25F, 4, 3, MobCategory.MONSTER, 20, new Egg(0x14331C, 0xCD5472));
        mob("wall_lamprey", 0.9F, 0.9F, 4, 3, MobCategory.MONSTER, 20, new Egg(0x646B3E, 0x4B4335));
        mob("moving_spawner_hole", 0.9F, 0.9F, 4, 3, MobCategory.CREATURE, 20, new Egg(0x6D3D39, 0x301411));
        mob("wall_living_root", 0.9F, 0.9F, 4, 3, MobCategory.MONSTER, 20, new Egg(0x30251C, 0x67614A));
        mob("crypt_crawler", 0.95F, 1F, 4, 3, MobCategory.MONSTER, 20, new Egg(0xD9B88C, 0x8F5F44));
        mob("barrishee", 2.25F, 1.8F, 4, 3, MobCategory.MONSTER, 200, new Egg(0x604C30, 0xFFD92C));
        mob("ash_sprite", 0.4F, 0.8F, 4, 3, MobCategory.MONSTER, 14, new Egg(0x1B1F28, 0x721C16));
        object("decay_pit_target", 5F, 5F, 4, 3);
        object("sludge_jet", 1F, 2.5F, 4, 1);
        mob("triggered_falling_block", 0.5F, 0.5F, 4, 3, MobCategory.CREATURE, 5);
        mob("triggered_sludge_wall_jet", 0.5F, 0.5F, 4, 3, MobCategory.CREATURE, 5, new Egg(0x604C30, 0xFFD92C));
        object("sludge_wall_jet", 0.2F, 0.2F, 4, 1);
        mob("splodeshroom", 0.5F, 1F, 4, 3, MobCategory.CREATURE, 5, new Egg(0xC8527D, 0x792B48));
        mob("cc_ground_spawner", 3F, 0.5F, 4, 3, MobCategory.CREATURE, 5);
        mob("emberling_shaman", 0.9F, 1F, 4, 3, MobCategory.MONSTER, 30, new Egg(0xA43B2E, 0x391211));
        mob("flame_jet", 1F, 2.5F, 4, 1, MobCategory.CREATURE, 20);
        object("moving_wall", 1F, 1F, 4, 1);
        mob("emberling", 0.9F, 0.85F, 4, 3, MobCategory.CREATURE, 90);
        mob("wild_emberling", 0.9F, 0.85F, 4, 3, MobCategory.MONSTER, 30, new Egg(0xA43B2E, 0x391211));
        object("gallery_frame", 1F, 1F, 4, 3);
        mob("sludge_menace", 0.9F, 0.9F, 4, 3, MobCategory.MONSTER, 600, new Egg(0x726459, 0x726459));
        object("sludge_menace_multipart_dummy", 0F, 0F, 4, 20);
        object("shock", 0.5F, 0.5F, 4, 20);
        object("lightning", 1F, 1F, 7, 20);
        object("resurrection", 0.1F, 0.1F, 4, 6);
        object("false_xp", 0.5F, 0.5F, 4, 20);
        object("multipart_dummy", 0F, 0F, 4, 20);
        object("draeton", 1.5F, 1.5F, 5, 3);
        mob("draeton_dragonfly", 0.9F, 0.5F, 5, 3, MobCategory.AMBIENT, 10);
        mob("draeton_firefly", 0.6F, 0.6F, 5, 3, MobCategory.CREATURE, 4);
        mob("draeton_chiromaw_tamed", 0.7F, 0.9F, 5, 3, MobCategory.CREATURE, 50);
        mob("chiromaw_greebling_rider", 0.7F, 0.9F, 4, 3, MobCategory.MONSTER, 10, new Egg(0x142728, 0x7CB2AA));
        object("greebling_volarpad_floater", 1F, 1F, 4, 20);
        object("betweenstone_pebble", 0.5F, 0.5F, 4, 20);
        mob("worm_ground_spawner", 3F, 0.5F, 4, 3, MobCategory.CREATURE, 5);
        mob("chiromaw_matriarch", 1.75F, 2F, 8, 3, MobCategory.MONSTER, 200, new Egg(0x142728, 0x4A2120));
        SHARED_MODELS.add(EntityRegistry.<EntityChiromawDroppings>define("chiromaw_droppings",
                EntityChiromawDroppings::new, MobCategory.MISC, 0.5F, 0.5F, 4, 20));
        SHARED_MODELS.add(EntityRegistry.<EntityChiromawHatchling>living("chiromaw_hatchling", EntityChiromawHatchling::new,
                MobCategory.CREATURE, 0.75F, 1F, 4, 3, () -> EntityModelMob.createAttributes("chiromaw_hatchling", 5), null));
        mob("chiromaw_tame", 0.7F, 0.9F, 8, 3, MobCategory.CREATURE, 50);
        object("greebling_corpse", 0.6F, 0.2F, 5, 20);
        mob("greebling_coracle", 1.0F, 1.0F, 4, 3, MobCategory.CREATURE, 20, new Egg(0x7CB2AA, 0xC3726C));
        mob("stalker", 0.85F, 0.85F, 4, 3, MobCategory.MONSTER, 40, new Egg(0xE4DCC9, 0xD58888));
        mob("swarm", 0.85F, 0.85F, 4, 3, MobCategory.MONSTER, 30, new Egg(0x292B3B, 0xE2D698));
        object("fish_bait_item", 0.25F, 0.25F, 4, 3);
        mob("anadia", 0.8F, 0.8F, 4, 3, MobCategory.CREATURE, 5, new Egg(0x5D633A, 0xB53D2F));
        object("betweenlands_fish_hook", 0.25F, 0.25F, 4, 3);
        object("fishing_spear", 0.25F, 0.25F, 4, 20);
        object("fishing_tackle_box_seat", 0.0F, 0.0F, 4, 3);
        mob("rock_snot", 1F, 0.5F, 4, 3, MobCategory.CREATURE, 10, new Egg(0xC4B7DB, 0x2D0000));
        object("rock_snot_tendril", 0.25F, 0.25F, 4, 20);
        mob("mist_brige", 0.0F, 0.0F, 4, 3, MobCategory.CREATURE, 5);
        mob("jellyfish", 0.8F, 0.8F, 4, 3, MobCategory.CREATURE, 5, new Egg(0xFFEBE5, 0xFF506B));
        mob("jellyfish_cave", 0.8F, 0.8F, 4, 3, MobCategory.CREATURE, 5, new Egg(0xE0FFF6, 0x7CFFFF));
        mob("bubbler_crab", 0.7F, 0.5F, 4, 3, MobCategory.MONSTER, 8, new Egg(0xD8D5CB, 0xC7692C));
        mob("freshwater_urchin", 0.6875F, 0.4375F, 4, 3, MobCategory.CREATURE, 3, new Egg(0x612E2E, 0x13363F));
        object("bubbler_crab_bubble", 0.5F, 0.5F, 4, 1);
        mob("cave_fish", 0.6F, 0.4F, 4, 3, MobCategory.CREATURE, 3, new Egg(0xFF8000, 0xE6E6E6));
        object("glowing_goop", 0.25F, 0.25F, 4, 3);
        object("fish_vortex", 0.1F, 0.1F, 4, 3);
        object("urchin_spike_aoe", 0.0F, 0.0F, 4, 3);
        object("item_frame", 0.75F, 0.75F, 16, 64);
        object("silky_pebble", 0.25F, 0.25F, 4, 3);
    }

    private EntityRegistry() {
    }

    public static EntityType<EntityGecko> gecko() {
        return GECKO.type().get();
    }

    public static EntityType<EntitySwampHag> swampHag() {
        return SWAMP_HAG.type().get();
    }

    public static List<Entry<?>> sharedModels() {
        return List.copyOf(SHARED_MODELS);
    }

    public static void register(WorldgenRegistry.Registrar<EntityType<?>> registrar) {
        TYPES.forEach(entry -> registrar.register(entry.id(), entry.type()));
    }

    public static void registerAttributes(BiConsumer<EntityType<? extends LivingEntity>, AttributeSupplier.Builder> registrar) {
        MOBS.forEach(mob -> registrar.accept(mob.entry().type().get(), mob.attributes().get()));
    }

    public static void registerEggs(BiConsumer<String, Supplier<Item>> registrar) {
        for (MobEntry<?> mob : MOBS) {
            Egg egg = mob.egg();
            if (egg != null) {
                registrar.accept(mob.entry().id() + "_spawn_egg", () -> new SpawnEggItem(
                        mob.entry().type().get(), egg.base(), egg.spots(), new Item.Properties()));
            }
        }
    }

    private static void object(String id, float width, float height, int range, int interval) {
        SHARED_MODELS.add(EntityRegistry.<EntityModelObject>define(id,
                (type, level) -> new EntityModelObject(type, level, id), MobCategory.MISC, width, height, range, interval));
    }

    private static void mob(String id, float width, float height, int range, int interval, MobCategory category,
                            double health) {
        mob(id, width, height, range, interval, category, health, null);
    }

    private static void mob(String id, float width, float height, int range, int interval, MobCategory category,
                            double health, Egg egg) {
        if (id.equals("emberling") || id.equals("chiromaw_tame") || id.equals("toad") || id.equals("tarminion")) {
            SHARED_MODELS.add(EntityRegistry.<EntityTameableBL>living(id, (type, level) -> new EntityTameableBL(type, level, id),
                    category, width, height, range, interval, () -> EntityTameableBL.attributes(id, health), egg));
            return;
        }
        SHARED_MODELS.add(EntityRegistry.<EntityModelMob>living(id, (type, level) -> new EntityModelMob(type, level, id),
                category, width, height, range, interval,
                () -> EntityModelMob.createAttributes(id, health), egg));
    }

    private static <T extends Mob> Entry<T> living(String id, EntityType.EntityFactory<T> factory,
            MobCategory category, float width, float height, int range, int interval,
            Supplier<AttributeSupplier.Builder> attributes, Egg egg) {
        Entry<T> entry = define(id, factory, category, width, height, range, interval);
        MOBS.add(new MobEntry<>(entry, attributes, egg));
        return entry;
    }

    private static <T extends Entity> Entry<T> define(String id, EntityType.EntityFactory<T> factory,
            MobCategory category, float width, float height, int range, int interval) {
        // Item and entity registries can run in either order. Both must receive the same type.
        Entry<T> entry = new Entry<>(id, Suppliers.memoize(() -> EntityType.Builder.of(factory, category)
                .sized(width, height).clientTrackingRange(range).updateInterval(interval)
                .build(BlockRegistry.id(id).toString())));
        TYPES.add(entry);
        return entry;
    }

    public record Entry<T extends Entity>(String id, Supplier<EntityType<T>> type) {
    }

    private record MobEntry<T extends Mob>(Entry<T> entry, Supplier<AttributeSupplier.Builder> attributes, Egg egg) {
    }

    private record Egg(int base, int spots) {
    }
}
