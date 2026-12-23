package thebetweenlands.client.render.model.animation;

import net.minecraft.client.model.geom.ModelPart;

public final class EntityMotions {
    private EntityMotions() {
    }

    public static ModelMotion bind(String name, ModelPart root) {
        return bind(name, root, 0);
    }

    public static ModelMotion bind(String name, ModelPart root, int segment) {
        if (name.startsWith("tiny_sludge_worm_") || name.startsWith("smol_sludge_worm_")
                || name.equals("large_sludge_worm")) {
            return new WormMotion(root, name, segment);
        }
        if (name.startsWith("anadia_")) {
            return new AnadiaMotion(root);
        }
        return switch (name) {
            case "angler" -> new AnglerMotion(root);
            case "ash_sprite" -> new AshSpriteMotion(root);
            case "barrishee" -> new BarrisheeMotion(root);
            case "blood_snail" -> new BloodSnailMotion(root);
            case "boulder_sprite" -> new BoulderSpriteMotion(root);
            case "bubbler_crab" -> new BubblerCrabMotion(root);
            case "cave_fish", "cave_fish_leader" -> new CaveFishMotion(root);
            case "chiromaw", "chiromaw_rider" -> new ChiromawMotion(root);
            case "chiromaw_hatchling", "chiromaw_hatchling_blink_1", "chiromaw_hatchling_blink_2", "chiromaw_hatchling_lightning", "chiromaw_hatchling_lightning_blink_1", "chiromaw_hatchling_lightning_blink_2" -> new ChiromawHatchlingMotion(root);
            case "chiromaw_matriarch" -> new ChiromawMatriarchMotion(root);
            case "chiromaw_tame", "chiromaw_tame_lightning" -> new ChiromawTameMotion(root);
            case "crypt_crawler", "crypt_crawler_biped" -> new CryptCrawlerMotion(root);
            case "dark_druid" -> new DarkDruidMotion(root);
            case "dark_light_skull" -> new DarkLightSkullMotion(root);
            case "dragon_fly" -> new DragonFlyMotion(root);
            case "dreadful_mummy" -> new DreadfulMummyMotion(root);
            case "emberling", "emberling_sleeping" -> new EmberlingMotion(root);
            case "emberling_shaman" -> new EmberlingShamanMotion(root);
            case "emberling_wild" -> new EmberlingWildMotion(root);
            case "firefly" -> new FireflyMotion(root);
            case "freshwater_urchin" -> new FreshwaterUrchinMotion(root);
            case "frog_0", "frog_1", "frog_2", "frog_3", "frog_poison" -> new FrogMotion(root);
            case "giant_toad" -> new GiantToadMotion(root);
            case "greebling_0", "greebling_1" -> new GreeblingMotion(root);
            case "greebling_coracle" -> new GreeblingCoracleMotion(root);
            case "jellyfish_1", "jellyfish_2", "jellyfish_3", "jellyfish_4", "jellyfish_5" -> new JellyfishMotion(root);
            case "lurker" -> new LurkerMotion(root);
            case "mire_snail" -> new MireSnailMotion(root);
            case "mummy_arm" -> new MummyArmMotion(root);
            case "olm" -> new OlmMotion(root);
            case "peat_mummy" -> new PeatMummyMotion(root);
            case "puffin" -> new PuffinMotion(root);
            case "pyrad" -> new PyradMotion(root);
            case "rock_snot" -> new RockSnotMotion(root);
            case "rock_snot_grabber" -> new RockSnotGrabberMotion(root);
            case "root_sprite" -> new RootSpriteMotion(root);
            case "shambler", "shambler_tongue", "shambler_tongue_end" -> new ShamblerMotion(root);
            case "silt_crab" -> new SiltCrabMotion(root);
            case "sludge" -> new SludgeMotion(root);
            case "smoll_sludge" -> new SmollSludgeMotion(root);
            case "splodeshroom" -> new SplodeshroomMotion(root);
            case "sporeling" -> new SporelingMotion(root);
            case "stalker" -> new StalkerMotion(root);
            case "swarm" -> new SwarmMotion(root);
            case "tar_beast" -> new TarBeastMotion(root);
            case "tarminion" -> new TarminionMotion(root);
            case "termite" -> new TermiteMotion(root);
            case "wall_lamprey" -> new WallLampreyMotion(root);
            case "weedwood_rowboat", "weedwood_rowboat_tarred" -> new RowboatMotion(root);
            case "wight", "wight_frosty" -> new WightMotion(root);
            default -> null;
        };
    }
}
