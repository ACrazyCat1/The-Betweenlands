package thebetweenlands.client.render.entity;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.NoopRenderer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import thebetweenlands.common.entity.EntityVisuals;
import thebetweenlands.common.registries.EntityRegistry;

public final class BetweenlandsEntityRenderers {
    private BetweenlandsEntityRenderers() {
    }

    public static void register(Registrar registrar) {
        EntityVisuals.install(EntityParticles::emit);
        registrar.register(EntityRegistry.gecko(), RenderGecko::new);
        registrar.register(EntityRegistry.swampHag(), RenderSwampHag::new);
        for (var entry : EntityRegistry.sharedModels()) {
            registrar.register(entry.type().get(), renderer(entry.id()));
        }
    }

    private static EntityRendererProvider<Entity> renderer(String id) {
        return switch (id) {
            // These are markers, delegated multipart hitboxes or particle emitters with no mesh.
            case "gas_cloud", "fish_vortex", "fishing_tackle_box_seat", "flame_jet", "lightning", "mist_brige",
                    "multipart_dummy", "resurrection", "shock", "sludge_jet", "sludge_menace_multipart_dummy",
                    "sludge_wall_jet", "snail_poison_jet", "spore_jet", "triggered_falling_block",
                    "urchin_spike_aoe" -> NoopRenderer::new;
            case "angry_pebble", "betweenstone_pebble", "glowing_goop", "sap_spit", "silky_pebble" ->
                    sprite(id, "item/" + id, 0.5F);
            case "bl_elexir" -> sprite(id, "item/strictly_herblore/misc/vial_green", 0.5F);
            case "bubbler_crab_bubble" -> sprite(id, "entity/bubbler_crab_bubble", 0.5F);
            case "cc_ground_spawner", "worm_ground_spawner" -> sprite(id, "entity/cc_ground_spawner_hole", 3);
            case "false_xp" -> sprite(id, "minecraft:textures/entity/experience_orb.png", 0.5F);
            case "fish_bait_item" -> sprite(id, "item/fish_bait", 0.5F);
            case "fortress_boss_blockade" -> sprite(id, "minecraft:textures/entity/creeper/creeper_armor.png", 1);
            case "gallery_frame" -> sprite(id, "entity/gallery_frame_empty_background", 1);
            case "item_frame" -> sprite(id, "item/weedwood_item_frame", 1);
            case "predator_arrow_guide" -> sprite(id, "particle/beam", 0.1F);
            case "pyrad_flame" -> sprite(id, "entity/pyrad_flame", 0.5F);
            case "root_grabber" -> sprite(id, "block/root_middle", 2);
            case "shockwave_block" -> sprite(id, "block/betweenstone", 1);
            case "shockwave_sword_item" -> sprite(id, "item/shockwave_sword_corrodible", 1);
            case "spike_wave" -> sprite(id, "block/stalactite_bottom", 1);
            case "volatile_soul" -> sprite(id, "entity/wight_face", 0.5F);
            default -> context -> new RenderEntityModel(context, id);
        };
    }

    private static EntityRendererProvider<Entity> sprite(String id, String path, float size) {
        return context -> new RenderEntitySprite(context, id, path, size);
    }

    @FunctionalInterface
    public interface Registrar {
        <T extends Entity> void register(EntityType<? extends T> type, EntityRendererProvider<T> renderer);
    }
}
