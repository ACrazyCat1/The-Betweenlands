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
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import thebetweenlands.common.entity.EntityModelMob;
import thebetweenlands.common.entity.EntityModelObject;
import thebetweenlands.common.entity.EntityBLLightningBolt;
import thebetweenlands.common.entity.EntityShock;
import thebetweenlands.common.entity.EntityFishBait;
import thebetweenlands.common.entity.EntityShockwaveBlock;
import thebetweenlands.common.entity.EntityTinyWormEggSac;
import thebetweenlands.common.entity.EntityTriggeredFallingBlock;
import thebetweenlands.common.entity.draeton.EntityPullerChiromaw;
import thebetweenlands.common.entity.draeton.EntityPullerDragonfly;
import thebetweenlands.common.entity.draeton.EntityDraeton;
import thebetweenlands.common.entity.draeton.EntityPullerFirefly;
import thebetweenlands.common.entity.mobs.EntityAnadia;
import thebetweenlands.common.entity.mobs.EntityAngler;
import thebetweenlands.common.entity.mobs.EntityAshSprite;
import thebetweenlands.common.entity.mobs.EntityBarrishee;
import thebetweenlands.common.entity.mobs.EntityBloodSnail;
import thebetweenlands.common.entity.mobs.EntityBoulderSprite;
import thebetweenlands.common.entity.mobs.EntityBubblerCrab;
import thebetweenlands.common.entity.mobs.EntityCaveFish;
import thebetweenlands.common.entity.mobs.EntityChiromaw;
import thebetweenlands.common.entity.mobs.EntityChiromawGreeblingRider;
import thebetweenlands.common.entity.mobs.EntityChiromawHatchling;
import thebetweenlands.common.entity.mobs.EntityChiromawMatriarch;
import thebetweenlands.common.entity.mobs.EntityChiromawTame;
import thebetweenlands.common.entity.mobs.EntityCryptCrawler;
import thebetweenlands.common.entity.mobs.EntityDarkDruid;
import thebetweenlands.common.entity.mobs.EntityDragonFly;
import thebetweenlands.common.entity.mobs.EntityDreadfulMummy;
import thebetweenlands.common.entity.mobs.EntityEmberling;
import thebetweenlands.common.entity.mobs.EntityEmberlingShaman;
import thebetweenlands.common.entity.mobs.EntityEmberlingWild;
import thebetweenlands.common.entity.mobs.EntityFirefly;
import thebetweenlands.common.entity.mobs.EntityFlameJet;
import thebetweenlands.common.entity.mobs.EntityFortressBoss;
import thebetweenlands.common.entity.mobs.EntityFortressBossBlockade;
import thebetweenlands.common.entity.mobs.EntityFortressBossProjectile;
import thebetweenlands.common.entity.mobs.EntityFortressBossSpawner;
import thebetweenlands.common.entity.mobs.EntityFortressBossTeleporter;
import thebetweenlands.common.entity.mobs.EntityFortressBossTurret;
import thebetweenlands.common.entity.mobs.EntityFreshwaterUrchin;
import thebetweenlands.common.entity.mobs.EntityFrog;
import thebetweenlands.common.entity.mobs.EntityGasCloud;
import thebetweenlands.common.entity.mobs.EntityGecko;
import thebetweenlands.common.entity.mobs.EntityGiantToad;
import thebetweenlands.common.entity.mobs.EntityGreebling;
import thebetweenlands.common.entity.mobs.EntityGreeblingCoracle;
import thebetweenlands.common.entity.mobs.EntityGreeblingVolarpadFloater;
import thebetweenlands.common.entity.mobs.EntityJellyfish;
import thebetweenlands.common.entity.mobs.EntityJellyfishCave;
import thebetweenlands.common.entity.mobs.EntityLargeSludgeWorm;
import thebetweenlands.common.entity.mobs.EntityLeech;
import thebetweenlands.common.entity.mobs.EntityLurker;
import thebetweenlands.common.entity.mobs.EntityMireSnail;
import thebetweenlands.common.entity.mobs.EntityMireSnailEgg;
import thebetweenlands.common.entity.mobs.EntityMovingSpawnerHole;
import thebetweenlands.common.entity.mobs.EntityMultipartDummy;
import thebetweenlands.common.entity.mobs.EntityMummyArm;
import thebetweenlands.common.entity.mobs.EntityOlm;
import thebetweenlands.common.entity.mobs.EntityPeatMummy;
import thebetweenlands.common.entity.mobs.EntityPyrad;
import thebetweenlands.common.entity.mobs.EntityRockSnot;
import thebetweenlands.common.entity.mobs.EntityRockSnotTendril;
import thebetweenlands.common.entity.mobs.EntityRootSprite;
import thebetweenlands.common.entity.mobs.EntityShambler;
import thebetweenlands.common.entity.mobs.EntitySiltCrab;
import thebetweenlands.common.entity.mobs.EntitySludge;
import thebetweenlands.common.entity.mobs.EntitySludgeJet;
import thebetweenlands.common.entity.mobs.EntitySludgeMenace;
import thebetweenlands.common.entity.mobs.EntitySludgeWorm;
import thebetweenlands.common.entity.mobs.EntitySmollSludge;
import thebetweenlands.common.entity.mobs.EntitySpiritTreeFaceLarge;
import thebetweenlands.common.entity.mobs.EntitySpiritTreeFaceSmall;
import thebetweenlands.common.entity.mobs.EntitySporeJet;
import thebetweenlands.common.entity.mobs.EntitySporeling;
import thebetweenlands.common.entity.mobs.EntityStalker;
import thebetweenlands.common.entity.mobs.EntitySwampHag;
import thebetweenlands.common.entity.mobs.EntitySwarm;
import thebetweenlands.common.entity.mobs.EntityTamedSpiritTreeFace;
import thebetweenlands.common.entity.mobs.EntityTarBeast;
import thebetweenlands.common.entity.mobs.EntityTarminion;
import thebetweenlands.common.entity.mobs.EntityTermite;
import thebetweenlands.common.entity.mobs.EntityTinySludgeWorm;
import thebetweenlands.common.entity.mobs.EntityTinySludgeWormHelper;
import thebetweenlands.common.entity.mobs.EntityVolatileSoul;
import thebetweenlands.common.entity.mobs.EntityWallLamprey;
import thebetweenlands.common.entity.mobs.EntityWallLivingRoot;
import thebetweenlands.common.entity.mobs.EntityWight;
import thebetweenlands.common.entity.projectiles.EntityBLArrow;
import thebetweenlands.common.entity.projectiles.EntityBLFishHook;
import thebetweenlands.common.entity.projectiles.EntityChiromawDroppings;
import thebetweenlands.common.entity.projectiles.EntityPyradFlame;
import thebetweenlands.common.entity.projectiles.EntitySapSpit;
import thebetweenlands.common.entity.projectiles.EntitySludgeBall;
import thebetweenlands.common.entity.projectiles.EntitySnailPoisonJet;
import thebetweenlands.common.entity.projectiles.EntityThrownTarminion;

public final class EntityRegistry {
    private static final List<Entry<?>> TYPES = new ArrayList<>();
    private static final List<MobEntry<?>> MOBS = new ArrayList<>();
    private static final List<Entry<?>> SHARED_MODELS = new ArrayList<>();

    private static final Entry<EntityGecko> GECKO = living("gecko", EntityGecko::new, MobCategory.CREATURE,
            0.75F, 0.35F, 4, 1, EntityGecko::createAttributes, new Egg(0xFF8000, 0x22E0B1));
    private static final Entry<EntitySwampHag> SWAMP_HAG = living("swamp_hag", EntitySwampHag::new, MobCategory.MONSTER,
            0.6F, 1.8F, 4, 3, EntitySwampHag::createAttributes, new Egg(0x6E5B36, 0x226124));

    public static final Entry<EntityBLLightningBolt> LIGHTNING;

    static {
        // Width, height, tracking range in chunks, update interval in ticks, then mob data.
        SHARED_MODELS.add(EntityRegistry.<EntityDarkDruid>living("dark_druid", EntityDarkDruid::new,
                MobCategory.MONSTER, 0.9F, 1.9F, 4, 3, () -> EntityDarkDruid.createAttributes(50), new Egg(0x000000, 0xFF0000)));
        SHARED_MODELS.add(EntityRegistry.<EntityAngler>living("angler", EntityAngler::new,
                MobCategory.MONSTER, 0.8F, 0.7F, 4, 3, () -> EntityAngler.createAttributes(20), new Egg(0x546332, 0x49FFFF)));
        SHARED_MODELS.add(EntityRegistry.<EntitySludge>living("sludge", EntitySludge::new,
                MobCategory.MONSTER, 1.1F, 1.2F, 4, 3, () -> EntitySludge.createAttributes(20), new Egg(0x726459, 0x726459)));
        SHARED_MODELS.add(EntityRegistry.<EntityWight>living("wight", EntityWight::new,
                MobCategory.MONSTER, 0.7F, 2.2F, 4, 3, () -> EntityWight.createAttributes(76), new Egg(0xECF8E0, 0x243B0B)));
        SHARED_MODELS.add(EntityRegistry.<EntityFirefly>living("firefly", EntityFirefly::new,
                MobCategory.CREATURE, 0.6F, 0.6F, 4, 3, () -> EntityFirefly.createAttributes(4), new Egg(0xDCFF51, 0x402A21)));
        SHARED_MODELS.add(EntityRegistry.<EntitySporeling>living("sporeling", EntitySporeling::new,
                MobCategory.CREATURE, 0.3F, 0.6F, 4, 1, () -> EntitySporeling.createAttributes(5), new Egg(0x696144, 0xFFFB00)));
        SHARED_MODELS.add(EntityRegistry.<EntityLeech>living("leech", EntityLeech::new,
                MobCategory.MONSTER, 0.7F, 0.3F, 4, 3, () -> EntityLeech.createAttributes(20), new Egg(0x804E3D, 0x635940)));
        SHARED_MODELS.add(EntityRegistry.<EntityDragonFly>living("dragonfly", EntityDragonFly::new,
                MobCategory.AMBIENT, 0.9F, 0.5F, 4, 3, () -> EntityDragonFly.createAttributes(10), new Egg(0x356721, 0xC0FFEE)));
        SHARED_MODELS.add(EntityRegistry.<EntityBloodSnail>living("blood_snail", EntityBloodSnail::new,
                MobCategory.MONSTER, 0.7F, 0.5F, 4, 3, () -> EntityBloodSnail.createAttributes(5), new Egg(0x8E9456, 0xB3261E)));
        SHARED_MODELS.add(EntityRegistry.<EntityMireSnail>living("mire_snail", EntityMireSnail::new,
                MobCategory.CREATURE, 0.75F, 0.6F, 4, 3, () -> EntityMireSnail.createAttributes(5), new Egg(0x8E9456, 0xF2FA96)));
        SHARED_MODELS.add(EntityRegistry.<EntityMireSnailEgg>living("mire_snail_egg", EntityMireSnailEgg::new,
                MobCategory.CREATURE, 0.45F, 0.35F, 4, 3, () -> EntityMireSnailEgg.createAttributes(5), null));
        SHARED_MODELS.add(EntityRegistry.<EntityBLArrow>define("bl_arrow", EntityBLArrow::new, MobCategory.MISC, 0.5F, 0.5F, 4, 20));
        SHARED_MODELS.add(EntityRegistry.<EntitySnailPoisonJet>define("snail_poison_jet", EntitySnailPoisonJet::new,
                MobCategory.MISC, 0.25F, 0.25F, 4, 3));
        SHARED_MODELS.add(EntityRegistry.<EntityLurker>living("lurker", EntityLurker::new,
                MobCategory.CREATURE, 1.6F, 0.9F, 4, 3, () -> EntityLurker.createAttributes(55), new Egg(0x283320, 0x827856)));
        SHARED_MODELS.add(EntityRegistry.<EntityTermite>living("termite", EntityTermite::new,
                MobCategory.MONSTER, 0.9F, 0.6F, 4, 3, () -> EntityTermite.createAttributes(8), new Egg(0xD9D7A7, 0xD99830)));
        SHARED_MODELS.add(EntityRegistry.<EntityGiantToad>living("toad", EntityGiantToad::new,
                MobCategory.CREATURE, 1.6F, 1.5F, 4, 3, () -> EntityGiantToad.createAttributes(60), new Egg(0x405C3B, 0x7ABA45)));
        SHARED_MODELS.add(EntityRegistry.<EntityOlm>living("olm", EntityOlm::new,
                MobCategory.CREATURE, 0.95F, 0.25F, 4, 3, () -> EntityOlm.createAttributes(8), new Egg(0xE8D8B8, 0xE79B7B)));
        SHARED_MODELS.add(EntityRegistry.<EntityChiromaw>living("chiromaw", EntityChiromaw::new,
                MobCategory.MONSTER, 0.7F, 0.9F, 4, 3, () -> EntityChiromaw.createAttributes(10), new Egg(0x142728, 0x7A4E42)));
        SHARED_MODELS.add(EntityRegistry.<EntityFrog>living("frog", EntityFrog::new,
                MobCategory.CREATURE, 0.7F, 0.5F, 4, 20, () -> EntityFrog.createAttributes(3), new Egg(0x1E4921, 0x479219)));
        object("sword_energy", 1F, 1F, 4, 3);
        object("shockwave_sword_item", 0.25F, 1.0F, 4, 3);
        SHARED_MODELS.add(EntityRegistry.<EntityShockwaveBlock>define("shockwave_block", EntityShockwaveBlock::new,
                MobCategory.MISC, 1.0F, 1.0F, 4, 3));
        SHARED_MODELS.add(EntityRegistry.<EntityGasCloud>living("gas_cloud", EntityGasCloud::new,
                MobCategory.MONSTER, 1.75F, 1.75F, 4, 3, () -> EntityGasCloud.createAttributes(16), new Egg(0x61988D, 0x4C7F76)));
        SHARED_MODELS.add(EntityRegistry.<EntityVolatileSoul>define("volatile_soul", EntityVolatileSoul::new, MobCategory.MISC, 0.3F, 0.3F, 4, 3));
        SHARED_MODELS.add(EntityRegistry.<EntityTarBeast>living("tar_beast", EntityTarBeast::new,
                MobCategory.MONSTER, 1.25F, 2F, 4, 3, () -> EntityTarBeast.createAttributes(100), new Egg(0x000000, 0x202020)));
        SHARED_MODELS.add(EntityRegistry.<EntitySiltCrab>living("silt_crab", EntitySiltCrab::new,
                MobCategory.MONSTER, 0.8F, 0.6F, 4, 3, () -> EntitySiltCrab.createAttributes(8), new Egg(0x468282, 0xBC4114)));
        SHARED_MODELS.add(EntityRegistry.<EntityPyrad>living("pyrad", EntityPyrad::new,
                MobCategory.MONSTER, 0.7F, 1.2F, 4, 3, () -> EntityPyrad.createAttributes(60), new Egg(0x5E4726, 0x2D4231)));
        SHARED_MODELS.add(EntityRegistry.<EntityPyradFlame>define("pyrad_flame", EntityPyradFlame::new, MobCategory.MISC, 0.3125F, 0.3125F, 4, 3));
        SHARED_MODELS.add(EntityRegistry.<EntityPeatMummy>living("peat_mummy", EntityPeatMummy::new,
                MobCategory.MONSTER, 1.0F, 1.2F, 4, 1, () -> EntityPeatMummy.createAttributes(110), new Egg(0x524D3A, 0x69463F)));
        SHARED_MODELS.add(EntityRegistry.<EntityTarminion>living("tarminion", EntityTarminion::new,
                MobCategory.CREATURE, 0.3F, 0.5F, 4, 1, () -> EntityTarminion.createAttributes(60), new Egg(0x000000, 0x2E2E2E)));
        SHARED_MODELS.add(EntityRegistry.<EntityThrownTarminion>define("thrown_tarminion", EntityThrownTarminion::new, MobCategory.MISC, 0.25F, 0.25F, 4, 10));
        object("rope_node", 0.1F, 0.1F, 4, 1);
        object("grapping_hook_node", 0.1F, 0.1F, 4, 1);
        object("volarkite", 0.6F, 1.8F, 16, 20);
        SHARED_MODELS.add(EntityRegistry.<EntityMummyArm>living("mummy_arm", EntityMummyArm::new,
                MobCategory.CREATURE, 0.7F, 0.7F, 4, 20, () -> EntityMummyArm.createAttributes(20), null));
        object("angry_pebble", 0.25F, 0.25F, 4, 3);
        SHARED_MODELS.add(EntityRegistry.<EntityFortressBoss>living("fortress_boss", EntityFortressBoss::new,
                MobCategory.MONSTER, 1.9F, 1.9F, 4, 1, () -> EntityFortressBoss.createAttributes(320), new Egg(0x000000, 0x00FFFA)));
        SHARED_MODELS.add(EntityRegistry.<EntityFortressBossSpawner>living("fortress_boss_spawner", EntityFortressBossSpawner::new,
                MobCategory.MONSTER, 0.4F, 0.4F, 4, 20, () -> EntityFortressBossSpawner.createAttributes(30), null));
        SHARED_MODELS.add(EntityRegistry.<EntityFortressBossBlockade>living("fortress_boss_blockade", EntityFortressBossBlockade::new,
                MobCategory.MONSTER, 1.0F, 0.2F, 4, 20, () -> EntityFortressBossBlockade.createAttributes(20), null));
        SHARED_MODELS.add(EntityRegistry.<EntityFortressBossProjectile>define("fortress_boss_projectile", EntityFortressBossProjectile::new,
                MobCategory.MISC, 0.65F, 0.65F, 4, 5));
        SHARED_MODELS.add(EntityRegistry.<EntityFortressBossTurret>living("fortress_boss_turret", EntityFortressBossTurret::new,
                MobCategory.MONSTER, 0.4F, 0.4F, 4, 20, () -> EntityFortressBossTurret.createAttributes(20), null));
        SHARED_MODELS.add(EntityRegistry.<EntityFortressBossTeleporter>define("fortress_boss_teleporter", EntityFortressBossTeleporter::new,
                MobCategory.MISC, 1F, 1F, 4, 5));
        object("weedwood_rowboat", 2F, 0.9F, 4, 3);
        object("bl_elexir", 0.25F, 0.25F, 4, 20);
        SHARED_MODELS.add(EntityRegistry.<EntityDreadfulMummy>living("dreadful_mummy", EntityDreadfulMummy::new,
                MobCategory.MONSTER, 1.1F, 2.0F, 4, 1, () -> EntityDreadfulMummy.createAttributes(550), new Egg(0x000000, 0x591E08)));
        SHARED_MODELS.add(EntityRegistry.<EntitySludgeBall>define("sludge_ball", EntitySludgeBall::new,
                MobCategory.MISC, 0.75F, 0.75F, 4, 20));
        SHARED_MODELS.add(EntityRegistry.<EntitySporeJet>define("spore_jet", EntitySporeJet::new,
                MobCategory.MISC, 1.6F, 3.0F, 4, 1));
        SHARED_MODELS.add(EntityRegistry.<EntitySmollSludge>living("smoll_sludge", EntitySmollSludge::new,
                MobCategory.MONSTER, 0.7F, 0.7F, 4, 3, () -> EntitySmollSludge.createAttributes(14), new Egg(0x726459, 0x726459)));
        SHARED_MODELS.add(EntityRegistry.<EntityGreebling>living("greebling", EntityGreebling::new,
                MobCategory.CREATURE, 1F, 0.75F, 4, 3, () -> EntityGreebling.createAttributes(20), new Egg(0x7CB2AA, 0xC3726C)));
        SHARED_MODELS.add(EntityRegistry.<EntityBoulderSprite>living("boulder_sprite", EntityBoulderSprite::new,
                MobCategory.MONSTER, 0.9F, 1.2F, 4, 3, () -> EntityBoulderSprite.createAttributes(50), new Egg(0x799679, 0x879231)));
        SHARED_MODELS.add(EntityRegistry.<EntitySpiritTreeFaceSmall>living("spirit_tree_face_small", EntitySpiritTreeFaceSmall::new,
                MobCategory.MONSTER, 0.9F, 0.9F, 4, 3, () -> EntitySpiritTreeFaceSmall.createAttributes(20), null));
        SHARED_MODELS.add(EntityRegistry.<EntitySpiritTreeFaceLarge>living("spirit_tree_face_large", EntitySpiritTreeFaceLarge::new,
                MobCategory.MONSTER, 1.8F, 1.8F, 4, 3, () -> EntitySpiritTreeFaceLarge.createAttributes(600), null));
        SHARED_MODELS.add(EntityRegistry.<EntityTamedSpiritTreeFace>living("tamed_spirit_tree_face", EntityTamedSpiritTreeFace::new,
                MobCategory.CREATURE, 0.9F, 0.9F, 4, 3, () -> EntityTamedSpiritTreeFace.createAttributes(50), null));
        SHARED_MODELS.add(EntityRegistry.<EntitySapSpit>define("sap_spit", EntitySapSpit::new,
                MobCategory.MISC, 0.25F, 0.25F, 4, 20));
        object("spike_wave", 1F, 1F, 4, 3);
        object("root_grabber", 2F, 2F, 4, 3);
        object("spirit_tree_face_mask", 1F, 1F, 4, 20);
        SHARED_MODELS.add(EntityRegistry.<EntityRootSprite>living("root_sprite", EntityRootSprite::new,
                MobCategory.CREATURE, 0.3F, 0.55F, 4, 3, () -> EntityRootSprite.createAttributes(5), new Egg(0x5D533D, 0x8F952B)));
        object("predator_arrow_guide", 0.1F, 0.1F, 4, 3);
        SHARED_MODELS.add(EntityRegistry.<EntitySludgeWorm>living("small_sludge_worm", EntitySludgeWorm::new,
                MobCategory.MONSTER, 0.4375F, 0.3125F, 4, 3, () -> EntitySludgeWorm.createAttributes(10), new Egg(0x6D3D39, 0x301411)));
        SHARED_MODELS.add(EntityRegistry.<EntityTinySludgeWorm>living("tiny_sludge_worm", EntityTinySludgeWorm::new,
                MobCategory.MONSTER, 0.3125F, 0.3125F, 4, 3, () -> EntityTinySludgeWorm.createAttributes(4), new Egg(0xDAC2A7, 0x5C4639)));
        SHARED_MODELS.add(EntityRegistry.<EntityLargeSludgeWorm>living("large_sludge_worm", EntityLargeSludgeWorm::new,
                MobCategory.MONSTER, 0.8F, 0.8F, 4, 3, () -> EntityLargeSludgeWorm.createAttributes(60), new Egg(0x726459, 0xE2DED9)));
        SHARED_MODELS.add(EntityRegistry.<EntityTinyWormEggSac>living("tiny_worm_egg_sac", EntityTinyWormEggSac::new,
                MobCategory.CREATURE, 1F, 0.5F, 4, 3, () -> EntityTinyWormEggSac.createAttributes(5), null));
        SHARED_MODELS.add(EntityRegistry.<EntityTinySludgeWormHelper>living("tiny_sludge_worm_helper", EntityTinySludgeWormHelper::new,
                MobCategory.MONSTER, 0.3125F, 0.3125F, 4, 3, () -> EntityTinySludgeWormHelper.createAttributes(30), new Egg(0xDAC2A7, 0x5C4639)));
        object("lurker_skin_raft", 1.25F, 0.25F, 4, 3);
        SHARED_MODELS.add(EntityRegistry.<EntityShambler>living("shambler", EntityShambler::new,
                MobCategory.MONSTER, 0.95F, 1.25F, 4, 3, () -> EntityShambler.createAttributes(20), new Egg(0x14331C, 0xCD5472)));
        SHARED_MODELS.add(EntityRegistry.<EntityWallLamprey>living("wall_lamprey", EntityWallLamprey::new,
                MobCategory.MONSTER, 0.9F, 0.9F, 4, 3, () -> EntityWallLamprey.createAttributes(20), new Egg(0x646B3E, 0x4B4335)));
        SHARED_MODELS.add(EntityRegistry.<EntityMovingSpawnerHole>living("moving_spawner_hole", EntityMovingSpawnerHole::new,
                MobCategory.CREATURE, 0.9F, 0.9F, 4, 3, () -> EntityMovingSpawnerHole.createAttributes(20), new Egg(0x6D3D39, 0x301411)));
        SHARED_MODELS.add(EntityRegistry.<EntityWallLivingRoot>living("wall_living_root", EntityWallLivingRoot::new,
                MobCategory.MONSTER, 0.9F, 0.9F, 4, 3, () -> EntityWallLivingRoot.createAttributes(20), new Egg(0x30251C, 0x67614A)));
        SHARED_MODELS.add(EntityRegistry.<EntityCryptCrawler>living("crypt_crawler", EntityCryptCrawler::new,
                MobCategory.MONSTER, 0.95F, 1F, 4, 3, () -> EntityCryptCrawler.createAttributes(20), new Egg(0xD9B88C, 0x8F5F44)));
        SHARED_MODELS.add(EntityRegistry.<EntityBarrishee>living("barrishee", EntityBarrishee::new,
                MobCategory.MONSTER, 2.25F, 1.8F, 4, 3, () -> EntityBarrishee.createAttributes(200), new Egg(0x604C30, 0xFFD92C)));
        SHARED_MODELS.add(EntityRegistry.<EntityAshSprite>living("ash_sprite", EntityAshSprite::new,
                MobCategory.MONSTER, 0.4F, 0.8F, 4, 3, () -> EntityAshSprite.createAttributes(14), new Egg(0x1B1F28, 0x721C16)));
        object("decay_pit_target", 5F, 5F, 4, 3);
        SHARED_MODELS.add(EntityRegistry.<EntitySludgeJet>define("sludge_jet", EntitySludgeJet::new,
                MobCategory.MISC, 1F, 2.5F, 4, 1));
        SHARED_MODELS.add(EntityRegistry.<EntityTriggeredFallingBlock>living("triggered_falling_block", EntityTriggeredFallingBlock::new,
                MobCategory.CREATURE, 0.5F, 0.5F, 4, 3, () -> EntityTriggeredFallingBlock.createAttributes(5), null));
        mob("triggered_sludge_wall_jet", 0.5F, 0.5F, 4, 3, MobCategory.CREATURE, 5, new Egg(0x604C30, 0xFFD92C));
        object("sludge_wall_jet", 0.2F, 0.2F, 4, 1);
        mob("splodeshroom", 0.5F, 1F, 4, 3, MobCategory.CREATURE, 5, new Egg(0xC8527D, 0x792B48));
        mob("cc_ground_spawner", 3F, 0.5F, 4, 3, MobCategory.CREATURE, 5);
        SHARED_MODELS.add(EntityRegistry.<EntityEmberlingShaman>living("emberling_shaman", EntityEmberlingShaman::new,
                MobCategory.MONSTER, 0.9F, 1F, 4, 3, () -> EntityEmberlingShaman.createAttributes(30), new Egg(0xA43B2E, 0x391211)));
        SHARED_MODELS.add(EntityRegistry.<EntityFlameJet>living("flame_jet", EntityFlameJet::new,
                MobCategory.CREATURE, 1F, 2.5F, 4, 1, () -> EntityFlameJet.createAttributes(20), null));
        object("moving_wall", 1F, 1F, 4, 1);
        SHARED_MODELS.add(EntityRegistry.<EntityEmberling>living("emberling", EntityEmberling::new,
                MobCategory.CREATURE, 0.9F, 0.85F, 4, 3, () -> EntityEmberling.createAttributes(90), null));
        SHARED_MODELS.add(EntityRegistry.<EntityEmberlingWild>living("wild_emberling", EntityEmberlingWild::new,
                MobCategory.MONSTER, 0.9F, 0.85F, 4, 3, () -> EntityEmberlingWild.createAttributes(30), new Egg(0xA43B2E, 0x391211)));
        object("gallery_frame", 1F, 1F, 4, 3);
        SHARED_MODELS.add(EntityRegistry.<EntitySludgeMenace>living("sludge_menace", EntitySludgeMenace::new,
                MobCategory.MONSTER, 0.9F, 0.9F, 4, 3, () -> EntitySludgeMenace.createAttributes(600), new Egg(0x726459, 0x726459)));
        object("sludge_menace_multipart_dummy", 0F, 0F, 4, 20);
        SHARED_MODELS.add(EntityRegistry.<EntityShock>define("shock", EntityShock::new, MobCategory.MISC, 0.5F, 0.5F, 4, 20));
        LIGHTNING = new Entry<>("lightning", Suppliers.memoize(() -> EntityType.Builder
                .<EntityBLLightningBolt>of(EntityBLLightningBolt::new, MobCategory.MISC)
                .sized(1, 1).clientTrackingRange(7).updateInterval(20).fireImmune().noSave()
                .build(BlockRegistry.id("lightning").toString())));
        TYPES.add(LIGHTNING);
        SHARED_MODELS.add(LIGHTNING);
        object("resurrection", 0.1F, 0.1F, 4, 6);
        object("false_xp", 0.5F, 0.5F, 4, 20);
        SHARED_MODELS.add(EntityRegistry.<EntityMultipartDummy>define("multipart_dummy", EntityMultipartDummy::new,
                MobCategory.MISC, 0F, 0F, 4, 20));
        SHARED_MODELS.add(EntityRegistry.<EntityModelObject>define("draeton", EntityDraeton::new, MobCategory.MISC, 1.5F, 1.5F, 5, 3));
        SHARED_MODELS.add(EntityRegistry.<EntityPullerDragonfly>living("draeton_dragonfly", EntityPullerDragonfly::new,
                MobCategory.AMBIENT, 0.9F, 0.5F, 5, 3, () -> EntityPullerDragonfly.createAttributes(10), null));
        SHARED_MODELS.add(EntityRegistry.<EntityPullerFirefly>living("draeton_firefly", EntityPullerFirefly::new,
                MobCategory.CREATURE, 0.6F, 0.6F, 5, 3, () -> EntityPullerFirefly.createAttributes(4), null));
        SHARED_MODELS.add(EntityRegistry.<EntityPullerChiromaw>living("draeton_chiromaw_tamed", EntityPullerChiromaw::new,
                MobCategory.CREATURE, 0.7F, 0.9F, 5, 3, () -> EntityPullerChiromaw.createAttributes(50), null));
        SHARED_MODELS.add(EntityRegistry.<EntityChiromawGreeblingRider>living("chiromaw_greebling_rider", EntityChiromawGreeblingRider::new,
                MobCategory.MONSTER, 0.7F, 0.9F, 4, 3, () -> EntityChiromawGreeblingRider.createAttributes(10), new Egg(0x142728, 0x7CB2AA)));
        SHARED_MODELS.add(EntityRegistry.<EntityGreeblingVolarpadFloater>define("greebling_volarpad_floater", EntityGreeblingVolarpadFloater::new,
                MobCategory.MISC, 1F, 1F, 4, 20));
        object("betweenstone_pebble", 0.5F, 0.5F, 4, 20);
        mob("worm_ground_spawner", 3F, 0.5F, 4, 3, MobCategory.CREATURE, 5);
        SHARED_MODELS.add(EntityRegistry.<EntityChiromawMatriarch>living("chiromaw_matriarch", EntityChiromawMatriarch::new,
                MobCategory.MONSTER, 1.75F, 2F, 8, 3, () -> EntityChiromawMatriarch.createAttributes(200), new Egg(0x142728, 0x4A2120)));
        SHARED_MODELS.add(EntityRegistry.<EntityChiromawDroppings>define("chiromaw_droppings",
                EntityChiromawDroppings::new, MobCategory.MISC, 0.5F, 0.5F, 4, 20));
        SHARED_MODELS.add(EntityRegistry.<EntityChiromawHatchling>living("chiromaw_hatchling", EntityChiromawHatchling::new,
                MobCategory.CREATURE, 0.75F, 1F, 4, 3, () -> Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 5), null));
        SHARED_MODELS.add(EntityRegistry.<EntityChiromawTame>living("chiromaw_tame", EntityChiromawTame::new,
                MobCategory.CREATURE, 0.7F, 0.9F, 8, 3, () -> EntityChiromawTame.createAttributes(50), null));
        object("greebling_corpse", 0.6F, 0.2F, 5, 20);
        SHARED_MODELS.add(EntityRegistry.<EntityGreeblingCoracle>living("greebling_coracle", EntityGreeblingCoracle::new,
                MobCategory.CREATURE, 1.0F, 1.0F, 4, 3, () -> EntityGreeblingCoracle.createAttributes(20), new Egg(0x7CB2AA, 0xC3726C)));
        SHARED_MODELS.add(EntityRegistry.<EntityStalker>living("stalker", EntityStalker::new,
                MobCategory.MONSTER, 0.85F, 0.85F, 4, 3, () -> EntityStalker.createAttributes(40), new Egg(0xE4DCC9, 0xD58888)));
        SHARED_MODELS.add(EntityRegistry.<EntitySwarm>living("swarm", EntitySwarm::new,
                MobCategory.MONSTER, 0.85F, 0.85F, 4, 3, () -> EntitySwarm.createAttributes(30), new Egg(0x292B3B, 0xE2D698)));
        SHARED_MODELS.add(EntityRegistry.<EntityFishBait>define("fish_bait_item", EntityFishBait::new,
                MobCategory.MISC, 0.25F, 0.25F, 4, 3));
        SHARED_MODELS.add(EntityRegistry.<EntityAnadia>living("anadia", EntityAnadia::new,
                MobCategory.CREATURE, 0.8F, 0.8F, 4, 3, () -> EntityAnadia.createAttributes(5), new Egg(0x5D633A, 0xB53D2F)));
        SHARED_MODELS.add(EntityRegistry.<EntityBLFishHook>define("betweenlands_fish_hook", EntityBLFishHook::new,
                MobCategory.MISC, 0.25F, 0.25F, 4, 3));
        object("fishing_spear", 0.25F, 0.25F, 4, 20);
        object("fishing_tackle_box_seat", 0.0F, 0.0F, 4, 3);
        SHARED_MODELS.add(EntityRegistry.<EntityRockSnot>living("rock_snot", EntityRockSnot::new,
                MobCategory.CREATURE, 1F, 0.5F, 4, 3, () -> EntityRockSnot.createAttributes(10), new Egg(0xC4B7DB, 0x2D0000)));
        SHARED_MODELS.add(EntityRegistry.<EntityRockSnotTendril>define("rock_snot_tendril", EntityRockSnotTendril::new,
                MobCategory.MISC, 0.25F, 0.25F, 4, 20));
        mob("mist_brige", 0.0F, 0.0F, 4, 3, MobCategory.CREATURE, 5);
        SHARED_MODELS.add(EntityRegistry.<EntityJellyfish>living("jellyfish", EntityJellyfish::new,
                MobCategory.CREATURE, 0.8F, 0.8F, 4, 3, () -> EntityJellyfish.createAttributes(5), new Egg(0xFFEBE5, 0xFF506B)));
        SHARED_MODELS.add(EntityRegistry.<EntityJellyfishCave>living("jellyfish_cave", EntityJellyfishCave::new,
                MobCategory.CREATURE, 0.8F, 0.8F, 4, 3, () -> EntityJellyfishCave.createAttributes(5), new Egg(0xE0FFF6, 0x7CFFFF)));
        SHARED_MODELS.add(EntityRegistry.<EntityBubblerCrab>living("bubbler_crab", EntityBubblerCrab::new,
                MobCategory.MONSTER, 0.7F, 0.5F, 4, 3, () -> EntityBubblerCrab.createAttributes(8), new Egg(0xD8D5CB, 0xC7692C)));
        SHARED_MODELS.add(EntityRegistry.<EntityFreshwaterUrchin>living("freshwater_urchin", EntityFreshwaterUrchin::new,
                MobCategory.CREATURE, 0.6875F, 0.4375F, 4, 3, () -> EntityFreshwaterUrchin.createAttributes(3), new Egg(0x612E2E, 0x13363F)));
        object("bubbler_crab_bubble", 0.5F, 0.5F, 4, 1);
        SHARED_MODELS.add(EntityRegistry.<EntityCaveFish>living("cave_fish", EntityCaveFish::new,
                MobCategory.CREATURE, 0.6F, 0.4F, 4, 3, () -> EntityCaveFish.createAttributes(3), new Egg(0xFF8000, 0xE6E6E6)));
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
        SHARED_MODELS.add(EntityRegistry.<EntityModelMob>living(id, EntityModelMob::new,
                category, width, height, range, interval,
                () -> Mob.createMobAttributes().add(Attributes.MAX_HEALTH, health), egg));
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
