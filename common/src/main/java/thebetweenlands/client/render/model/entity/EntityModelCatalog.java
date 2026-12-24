package thebetweenlands.client.render.model.entity;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.resources.ResourceLocation;
import thebetweenlands.common.registries.BlockRegistry;

/** Client-only layers and skin selections. Each bake produces independent, mutable parts. */
public final class EntityModelCatalog {
    private static final List<Entry> ENTRIES = new ArrayList<>();

    static {
        anadia(1);
        anadia(2);
        anadia(3);
        add("angler", ModelAngler::createLayer, "angler", "angler_glow");
        add("ash_sprite", ModelAshSprite::createLayer, "ash_sprite");
        add("bl_fish_hook", ModelBLFishHook::createLayer, "fish_hook");
        add("barrishee", ModelBarrishee::createLayer, "barrishee", "barrishee_face");
        add("blood_snail", ModelBloodSnail::createLayer, "blood_snail");
        add("boulder_sprite", ModelBoulderSprite::createLayer, "boulder_sprite");
        add("bubbler_crab", ModelBubblerCrab::createLayer, "bubbler_crab");
        add("cave_fish", ModelCaveFish::createLayer, "cave_fish");
        add("cave_fish_leader", ModelCaveFish::createLayer, "cave_fish", "cave_fish_leader_glow");
        add("chiromaw", ModelChiromaw::createLayer, "chiromaw", "chiromaw_glow", "body");
        add("chiromaw_rider", ModelChiromaw::createLayer, "chiromaw", "chiromaw_glow");
        add("chiromaw_droppings", ModelChiromawDroppings::createLayer, "chiromaw_droppings");
        add("chiromaw_egg", ModelChiromawEgg::createLayer, "chiromaw_egg");
        add("chiromaw_hatchling", ModelChiromawHatchling::createLayer, "chiromaw_hatchling");
        add("chiromaw_hatchling_blink_1", ModelChiromawHatchling::createLayer, "chiromaw_hatchling_blink_1");
        add("chiromaw_hatchling_blink_2", ModelChiromawHatchling::createLayer, "chiromaw_hatchling_blink_2");
        add("chiromaw_hatchling_lightning", ModelChiromawHatchling::createLayer, "chiromaw_hatchling_lightning");
        add("chiromaw_hatchling_lightning_blink_1", ModelChiromawHatchling::createLayer, "chiromaw_hatchling_lightning_blink_1");
        add("chiromaw_hatchling_lightning_blink_2", ModelChiromawHatchling::createLayer, "chiromaw_hatchling_lightning_blink_2");
        add("chiromaw_matriarch", ModelChiromawMatriarch::createLayer, "chiromaw_matriarch", "chiromaw_matriarch_glow");
        add("chiromaw_tame", ModelChiromawTame::createLayer, "chiromaw_tame", "chiromaw_glow");
        add("chiromaw_tame_lightning", ModelChiromawTame::createLayer, "chiromaw_tame_lightning", "chiromaw_tame_lightning_glow");
        add("crypt_crawler", ModelCryptCrawler::createLayer, "crypt_crawler", "", "body_main_1");
        add("crypt_crawler_biped", ModelCryptCrawler::createLayer, "crypt_crawler", "", "body_main_0");
        add("dark_druid", ModelDarkDruid::createLayer, "dark_druid", "dark_druid_glow");
        add("dark_light_skull", ModelDarkLightSkull::createLayer, "sludge");
        add("decay_pit_chain", ModelDecayPitChain::createLayer, "decay_pit_chain");
        add("decay_pit_plug", ModelDecayPitPlug::createLayer, "decay_pit_plug", "decay_pit_plug_glow");
        add("decay_pit_target", ModelDecayPitTarget::createLayer, "decay_pit_target", "decay_pit_target_glow");
        add("decay_pit_target_shield", ModelDecayPitTargetShield::createLayer, "decay_pit_target_shield");
        add("draeton_balloon", ModelDraetonBalloon::createLayer, "draeton_balloon");
        add("draeton_carriage", ModelDraetonCarriage::createLayer, "draeton_carriage");
        add("draeton_upgrade_anchor", ModelDraetonUpgradeAnchor::createLayer, "draeton_upgrade_anchor");
        add("draeton_upgrade_crafting", ModelDraetonUpgradeCrafting::createLayer, "draeton_upgrade_crafting");
        add("draeton_upgrade_furnace", ModelDraetonUpgradeFurnace::createLayer, "draeton_upgrade_furnace");
        add("draeton_upgrade_pulley", ModelDraetonUpgradePulley::createLayer, "draeton_upgrade_pulley");
        add("draeton_upgrade_storage", ModelDraetonUpgradeStorage::createLayer, "draeton_upgrade_storage");
        add("dragon_fly", ModelDragonFly::createLayer, "dragon_fly");
        add("dreadful_mummy", ModelDreadfulMummy::createLayer, "dreadful_mummy");
        add("emberling", ModelEmberling::createLayer, "emberling", "emberling_glow");
        add("emberling_sleeping", ModelEmberling::createLayer, "emberling_sleeping", "emberling_glow");
        add("emberling_shaman", ModelEmberlingShaman::createLayer, "emberling", "emberling_glow");
        add("emberling_wild", ModelEmberlingWild::createLayer, "emberling", "emberling_glow");
        add("firefly", ModelFirefly::createLayer, "firefly", "firefly_glow_overlay");
        add("fishing_spear", ModelFishingSpear::createLayer, "fishing_spear", "", "urchin_tip");
        add("fishing_spear_urchin", ModelFishingSpear::createLayer, "fishing_spear", "", "bone_tip");
        add("fortress_boss", ModelFortressBoss::createLayer, "fortress_boss");
        add("freshwater_urchin", ModelFreshwaterUrchin::createLayer, "freshwater_urchin");
        add("frog_0", ModelFrog::createLayer, "frog_0");
        add("frog_1", ModelFrog::createLayer, "frog_1");
        add("frog_2", ModelFrog::createLayer, "frog_2");
        add("frog_3", ModelFrog::createLayer, "frog_3");
        add("frog_poison", ModelFrog::createLayer, "frog_poison");
        add("gecko", ModelGecko::createLayer, "gecko");
        add("giant_toad", ModelGiantToad::createLayer, "giant_toad");
        add("greebling_0", ModelGreebling::createLayer, "greebling_0", "", "root_1", "cup_1");
        add("greebling_1", ModelGreebling::createLayer, "greebling_1", "", "root_0");
        add("greebling_coracle", ModelGreeblingCoracle::createLayer, "greebling_coracle");
        add("greebling_corpse", ModelGreeblingCorpse::createLayer, "greebling_corpse");
        add("greebling_volarpad_floater", ModelGreeblingVolarpadFloater::createLayer, "chiromaw");
        add("jellyfish_1", ModelJellyfish::createLayer, "jellyfish_1");
        add("jellyfish_2", ModelJellyfish::createLayer, "jellyfish_2");
        add("jellyfish_3", ModelJellyfish::createLayer, "jellyfish_3");
        add("jellyfish_4", ModelJellyfish::createLayer, "jellyfish_4");
        add("jellyfish_5", ModelJellyfish::createLayer, "jellyfish_5");
        add("jellyfish_cave", ModelJellyfishCave::createLayer, "jellyfish_cave");
        add("lantern", ModelLantern::createLayer, "weedwood_rowboat");
        add("large_sludge_worm", ModelLargeSludgeWorm::createLayer, "large_sludge_worm", "", "spine5", "spine6", "spine7", "spine8", "spine9");
        add("leech", ModelLeech::createLayer, "leech_hungry");
        add("lurker", ModelLurker::createLayer, "lurker");
        add("lurker_skin_raft", ModelLurkerSkinRaft::createLayer, "lurker_skin_raft");
        add("lurker_skin_shield", ModelLurkerSkinShield::createLayer, "lurker_skin_raft");
        add("mire_snail", ModelMireSnail::createLayer, "mire_snail");
        add("mire_snail_egg", ModelMireSnailEgg::createLayer, "mire_snail_egg");
        add("moving_wall", ModelMovingWall::createLayer, "moving_wall");
        add("mummy_arm", ModelMummyArm::createLayer, "peat_mummy");
        add("olm", ModelOlm::createLayer, "olm");
        add("peat_mummy", ModelPeatMummy::createLayer, "peat_mummy");
        add("puffin", ModelPuffin::createLayer, "puffin");
        add("pyrad", ModelPyrad::createLayer, "pyrad", "pyrad_glow");
        add("rock_snot", ModelRockSnot::createLayer, "rock_snot");
        add("rock_snot_grabber", ModelRockSnotGrabber::createLayer, "rock_snot_grabber");
        add("root_sprite", ModelRootSprite::createLayer, "root_sprite");
        add("rope_node", ModelRopeNode::createLayer, "block/bulb_capped_mushroom");
        add("shambler", ModelShambler::createLayer, "shambler", "", "tongue_part", "tongue_end");
        add("shambler_tongue", ModelShambler::createLayer, "shambler", "", "body_base", "tongue_end");
        add("shambler_tongue_end", ModelShambler::createLayer, "shambler", "", "body_base", "tongue_part");
        add("silt_crab", ModelSiltCrab::createLayer, "silt_crab");
        add("sludge", ModelSludge::createLayer, "sludge");
        add("sludge_ball", ModelSludgeBall::createLayer, "sludge");
        add("sludge_wall_jet", ModelSludgeWallJet::createLayer, "sludge_wall_jet", "sludge_wall_jet_glow");
        add("smol_sludge_worm_head", ModelSmolSludgeWorm::createLayer, "smol_sludge_worm_head", "", "body1", "butt");
        add("smol_sludge_worm_body", ModelSmolSludgeWorm::createLayer, "smol_sludge_worm_body", "", "head1", "butt");
        add("smol_sludge_worm_tail", ModelSmolSludgeWorm::createLayer, "smol_sludge_worm_body", "", "head1", "body1");
        add("smoll_sludge", ModelSmollSludge::createLayer, "smoll_sludge");
        add("spirit_tree_face_large", ModelSpiritTreeFaceLarge::createLayer, "spirit_tree_face_large", "spirit_tree_face_large_glow");
        add("spirit_tree_face_mask_large", ModelSpiritTreeFaceMaskLarge::createLayer, "spirit_tree_face_large");
        add("spirit_tree_face_mask_small", ModelSpiritTreeFaceMaskSmall::createLayer, "spirit_tree_face_small");
        add("spirit_tree_face_small1", ModelSpiritTreeFaceSmall1::createLayer, "spirit_tree_face_small", "spirit_tree_face_small_glow");
        add("spirit_tree_face_small2", ModelSpiritTreeFaceSmall2::createLayer, "spirit_tree_face_small", "spirit_tree_face_small_glow");
        add("splodeshroom", ModelSplodeshroom::createLayer, "splodeshroom");
        add("sporeling", ModelSporeling::createLayer, "sporeling", "sporeling_glow");
        add("stalker", ModelStalker::createLayer, "stalker");
        add("swamp_hag", ModelSwampHag::createLayer, "swamp_hag", "swamp_hag_eyes");
        add("swarm", ModelSwarm::createLayer, "swarm");
        add("sword_energy", ModelSwordEnergy::createLayer, "minecraft:creeper/creeper_armor");
        add("tar_beast", ModelTarBeast::createLayer, "tar_beast", "tar_beast_eyes");
        add("tarminion", ModelTarminion::createLayer, "tarminion", "tarminion_overlay");
        add("termite", ModelTermite::createLayer, "termite");
        add("tiny_sludge_worm_head", ModelTinySludgeWorm::createLayer, "tiny_sludge_worm", "", "dat_detailed_hot_bod", "cute_lil_butt");
        add("tiny_sludge_worm_body", ModelTinySludgeWorm::createLayer, "tiny_sludge_worm", "", "head", "cute_lil_butt");
        add("tiny_sludge_worm_tail", ModelTinySludgeWorm::createLayer, "tiny_sludge_worm", "", "head", "dat_detailed_hot_bod");
        add("tiny_worm_egg_sac", ModelTinyWormEggSac::createLayer, "worm_egg_sac");
        add("volarkite", ModelVolarkite::createLayer, "volarkite");
        add("wall_hole", ModelWallHole::createLayer, "wall_hole_overlay", "", "window");
        add("wall_lamprey", ModelWallLamprey::createLayer, "wall_lamprey");
        add("weedwood_rowboat", ModelWeedwoodRowboat::createLayer, "weedwood_rowboat");
        add("weedwood_rowboat_tarred", ModelWeedwoodRowboat::createLayer, "weedwood_rowboat", "weedwood_rowboat_tar_overlay");
        add("wight", ModelWight::createLayer, "wight");
        add("wight_frosty", ModelWight::createLayer, "wight_frosty");
        add("worm_arrow", ModelWormArrow::createLayer, "tiny_sludge_worm");
        for (String pose : List.of("player_colored", "player_volarkite", "player_rower")) {
            ENTRIES.add(new Entry(pose, () -> playerLayer(pose),
                    () -> Minecraft.getInstance().player.getSkin().texture(), null, List.of()));
        }
    }

    private EntityModelCatalog() {
    }

    public static List<Entry> entries() {
        return List.copyOf(ENTRIES);
    }

    private static LayerDefinition playerLayer(String pose) {
        boolean slim = Minecraft.getInstance().player.getSkin().model().id().equals("slim");
        if (pose.equals("player_rower")) {
            return ModelPlayerRower.createLayer(slim);
        }
        return LayerDefinition.create(PlayerModel.createMesh(CubeDeformation.NONE, slim), 64, 64);
    }

    private static void anadia(int set) {
        List<String> hidden = new ArrayList<>();
        for (int other = 1; other <= 3; other++) {
            if (other != set) {
                for (String part : List.of("head", "body", "tail")) {
                    hidden.add("set" + other + "_" + part + "_main");
                }
            }
        }
        for (String color : List.of("base", "silver", "purple", "green", "smoked", "rotten")) {
            String skin = "anadia_" + set + "_" + color;
            add(skin, ModelAnadia::createLayer, skin, "", hidden.toArray(String[]::new));
        }
    }

    private static void add(String name, Supplier<LayerDefinition> layer, String skin) {
        add(name, layer, skin, "");
    }

    private static void add(String name, Supplier<LayerDefinition> layer, String skin, String overlay,
                            String... hidden) {
        ENTRIES.add(new Entry(name, layer, () -> texture(skin),
                overlay.isEmpty() ? null : texture(overlay), List.of(hidden)));
    }

    private static ResourceLocation texture(String skin) {
        if (skin.startsWith("minecraft:")) {
            return ResourceLocation.withDefaultNamespace("textures/entity/" + skin.substring(10) + ".png");
        }
        return BlockRegistry.id("textures/" + (skin.startsWith("block/") ? "" : "entity/") + skin + ".png");
    }

    public record Entry(String name, Supplier<LayerDefinition> layer, Supplier<ResourceLocation> skin,
                        ResourceLocation overlay, List<String> hidden) {
        public ModelPart bake() {
            ModelPart root = layer.get().bakeRoot();
            hidden.forEach(part -> root.getChild(part).visible = false);
            switch (name) {
                case "dragon_fly" -> {
                    for (int pair = 1; pair <= 2; pair++) {
                        ModelPart left = root.getChild("wingleft" + pair);
                        ModelPart right = root.getChild("wingright" + pair);
                        left.xRot = right.xRot = pair == 1 ? 0.1745329F : -0.1745329F;
                        left.zRot = 1.570796F;
                        right.zRot = -1.570796F;
                    }
                }
                case "player_volarkite" -> {
                    for (int sign : new int[]{1, -1}) {
                        String side = sign == 1 ? "left" : "right";
                        ModelPart arm = root.getChild(side + "_arm");
                        arm.setPos(sign * 4, 1, 0);
                        arm.setRotation(0, (float) Math.PI, -sign * 2.7F);
                        root.getChild(side + "_sleeve").copyFrom(arm);
                    }
                }
            }
            return root;
        }
    }
}
