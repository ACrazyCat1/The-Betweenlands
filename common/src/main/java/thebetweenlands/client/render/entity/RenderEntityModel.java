package thebetweenlands.client.render.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.level.block.Blocks;
import thebetweenlands.client.audio.ambience.AmbienceEnvironment;
import thebetweenlands.client.render.model.animation.EntityMotions;
import thebetweenlands.client.render.model.animation.ModelMotion;
import thebetweenlands.client.render.model.animation.MotionInput;
import thebetweenlands.client.render.model.entity.EntityModelCatalog;
import thebetweenlands.common.entity.EntityModelMob;
import thebetweenlands.common.entity.EntityModelObject;
import thebetweenlands.common.entity.EntityTameableBL;
import thebetweenlands.common.entity.mobs.EntityChiromawHatchling;
import thebetweenlands.common.entity.mobs.EntityFirefly;
import thebetweenlands.common.entity.mobs.EntityFortressBoss;
import thebetweenlands.common.entity.mobs.EntitySludge;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.common.world.event.EventSpoopy;

/** Shared renderer for types that have a ported mesh but no species-specific renderer yet. */
final class RenderEntityModel extends EntityRenderer<Entity> {
    private static final ResourceLocation HALO = BlockRegistry.id("textures/entity/firefly_glow.png");
    private final RandomSource random = RandomSource.create();
    private final String id;
    private final List<List<Layer>> variants;

    RenderEntityModel(EntityRendererProvider.Context context, String id) {
        super(context);
        this.id = id;
        variants = buildVariants(id);
    }

    private static List<List<Layer>> buildVariants(String id) {
        return switch (id) {
            case "anadia" -> {
                List<List<Layer>> fish = new ArrayList<>();
                for (int set = 1; set <= 3; set++) {
                    for (String color : List.of("base", "silver", "purple", "green", "smoked", "rotten")) {
                        fish.add(List.of(layer("anadia_" + set + "_" + color)));
                    }
                }
                yield fish;
            }
            case "betweenlands_fish_hook" -> skins("bl_fish_hook");
            case "bl_arrow" -> skins("worm_arrow");
            case "cave_fish" -> skins("cave_fish", "cave_fish_leader");
            case "chiromaw_greebling_rider" -> skins("chiromaw_rider");
            case "chiromaw_hatchling" -> skins("chiromaw_hatchling", "chiromaw_egg", "chiromaw_hatchling_lightning",
                    "chiromaw_hatchling_blink_1", "chiromaw_hatchling_blink_2",
                    "chiromaw_hatchling_lightning_blink_1", "chiromaw_hatchling_lightning_blink_2");
            case "chiromaw_tame", "draeton_chiromaw_tamed" -> skins("chiromaw_tame", "chiromaw_tame_lightning");
            case "crypt_crawler" -> skins("crypt_crawler", "crypt_crawler_biped");
            case "decay_pit_target" -> List.of(List.of(layer("decay_pit_plug"),
                    layer("decay_pit_target", 4.5F, 0)), List.of(layer("decay_pit_target_shield")));
            case "draeton" -> List.of(List.of(layer("draeton_carriage"), layer("draeton_balloon", 1.375F, 0)));
            case "draeton_firefly" -> skins("firefly");
            case "draeton_dragonfly", "dragonfly" -> skins("dragon_fly");
            case "emberling" -> skins("emberling", "emberling_sleeping");
            case "fishing_spear" -> skins("fishing_spear", "fishing_spear_urchin");
            case "fortress_boss_projectile" -> skins("sword_energy");
            case "fortress_boss_spawner", "fortress_boss_turret" -> skins("wight");
            case "fortress_boss_teleporter" -> skins("fortress_boss");
            case "frog" -> skins("frog_0", "frog_1", "frog_2", "frog_3", "frog_poison");
            case "grapping_hook_node" -> skins("shambler_tongue_end");
            case "greebling" -> skins("greebling_0", "greebling_1");
            case "jellyfish" -> skins("jellyfish_1", "jellyfish_2", "jellyfish_3", "jellyfish_4", "jellyfish_5");
            case "lurker_skin_raft" -> skins("lurker_skin_shield", "lurker_skin_raft");
            case "moving_spawner_hole", "wall_living_root", "sludge_menace" -> skins("wall_hole");
            case "rock_snot_tendril" -> skins("rock_snot_grabber");
            case "small_sludge_worm" -> worm("smol_sludge_worm", 9, 0.3125F);
            case "tiny_sludge_worm", "tiny_sludge_worm_helper" -> worm("tiny_sludge_worm", 6, 0.1875F);
            case "spirit_tree_face_mask" -> skins("spirit_tree_face_mask_large", "spirit_tree_face_mask_small");
            case "spirit_tree_face_small", "tamed_spirit_tree_face" -> skins("spirit_tree_face_small1", "spirit_tree_face_small2");
            case "thrown_tarminion" -> skins("tarminion");
            case "toad" -> skins("giant_toad");
            case "triggered_sludge_wall_jet" -> skins("sludge_wall_jet");
            case "weedwood_rowboat" -> List.of(List.of(layer("weedwood_rowboat"), layer("lantern", 0, 0)),
                    List.of(layer("weedwood_rowboat_tarred"), layer("lantern", 0, 0)));
            case "wight" -> skins("wight", "wight_frosty");
            case "wild_emberling" -> skins("emberling_wild");
            default -> skins(id);
        };
    }

    private static List<List<Layer>> skins(String... names) {
        List<List<Layer>> result = new ArrayList<>();
        for (String name : names) {
            result.add(List.of(layer(name)));
        }
        return result;
    }

    private static List<List<Layer>> worm(String name, int count, float spacing) {
        List<Layer> segments = new ArrayList<>();
        segments.add(layer(name + "_head"));
        for (int index = 1; index < count; index++) {
            segments.add(layer(name + (index == count - 1 ? "_tail" : "_body"), 1.5F, index * spacing, index));
        }
        return List.of(segments);
    }

    private static Layer layer(String name) {
        // Some legacy meshes use a local origin instead of the standard 24-pixel foot plane.
        float origin = switch (name) {
            case "bl_fish_hook" -> 1.75F;
            case "chiromaw_droppings" -> 0.25F;
            case "greebling_coracle" -> 2.5F;
            case "jellyfish_1", "jellyfish_2", "jellyfish_3", "jellyfish_4", "jellyfish_5" -> 2.5F;
            case "jellyfish_cave" -> 2.29F;
            case "lurker_skin_shield" -> 0.375F;
            case "mummy_arm", "wall_hole" -> 1F;
            case "rock_snot_grabber" -> 0.125F;
            case "rope_node" -> 0.0625F;
            case "shambler_tongue_end" -> 1.1F;
            case "spirit_tree_face_small1" -> 0.5F;
            case "volarkite" -> 1.35F;
            case "weedwood_rowboat", "weedwood_rowboat_tarred" -> 0F;
            default -> 1.5F;
        };
        return layer(name, origin, 0);
    }

    private static Layer layer(String name, float origin, float z) {
        return layer(name, origin, z, 0);
    }

    private static Layer layer(String name, float origin, float z, int segment) {
        var entry = EntityModelCatalog.entries().stream().filter(e -> e.name().equals(name)).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Missing entity model " + name));
        ModelPart root = entry.bake();
        return new Layer(name, root, entry.skin().get(), entry.overlay(), EntityMotions.bind(name, root, segment), origin, z);
    }

    private List<Layer> layers(Entity entity) {
        int variant = entity instanceof EntityModelMob mob ? mob.variant()
                : entity instanceof EntityTameableBL pet ? pet.variant()
                : entity instanceof EntityModelObject object ? object.variant() : 0;
        if (id.equals("wight") && AmbienceEnvironment.isActive(entity.level(), AmbienceEnvironment.WINTER)) variant = 1;
        if (id.equals("chiromaw_hatchling")) {
            variant = ((EntityChiromawHatchling) entity).hatchlingSkin();
        }
        return variants.get(variant >= 0 && variant < variants.size() ? variant : 0);
    }

    @Override
    public ResourceLocation getTextureLocation(Entity entity) {
        return layers(entity).getFirst().skin();
    }

    @Override
    public void render(Entity entity, float yaw, float partialTick, PoseStack poses, MultiBufferSource buffers, int light) {
        if (!entity.isInvisible()) {
            poses.pushPose();
            float scale = switch (id) {
                case "cave_fish", "sludge_ball", "termite" -> 0.5F;
                case "dragonfly", "draeton_dragonfly", "fortress_boss_projectile" -> 0.6F;
                case "olm" -> 0.75F;
                case "fortress_boss_teleporter", "betweenlands_fish_hook" -> 0.8F;
                case "fortress_boss_spawner", "wight" -> 0.9F;
                case "chiromaw_matriarch" -> 1.5F;
                case "swarm" -> 0.4F;
                default -> 1F;
            };
            if (id.equals("dreadful_mummy")) {
                MotionInput frame = MotionInput.of(id, entity, partialTick);
                poses.translate(0, (frame.value("Spawn", 1) - 1) * 3 - Math.max(0, frame.deathTicks() - 60) * 0.05, 0);
            }
            poses.scale(-scale, -scale, scale);
            float age = entity.tickCount + partialTick;
            if (!id.equals("swarm") && !id.equals("decay_pit_target")) {
                poses.mulPose(Axis.YP.rotationDegrees(180 + yaw));
            }
            for (Layer layer : layers(entity)) {
                MotionInput frame = MotionInput.of(layer.name(), entity, partialTick);
                if (layer.name().equals("lantern") && !frame.flag("Lantern")) continue;
                if (id.equals("swarm")) {
                    renderSwarm(layer, frame, poses, buffers, light, yaw);
                } else {
                    poses.pushPose();
                    EntityModelEffects.body(id, frame, poses);
                    if (id.equals("sludge") || id.equals("smoll_sludge")) {
                        boolean small = id.equals("smoll_sludge");
                        boolean spoopy = AmbienceEnvironment.isActive(entity.level(), EventSpoopy.ID);
                        layer.root().getChild(small ? "skullbase" : "head2").visible = !spoopy;
                        if (spoopy) {
                            float width = 1 / (1 + ((EntitySludge) entity).squish(partialTick) / 1.5F);
                            float size = small ? 0.35F : 0.65F;
                            float offset = small ? 0.185F : 0.37F;
                            poses.pushPose();
                            poses.mulPose(Axis.YP.rotationDegrees(90));
                            poses.translate(offset, small ? -0.065F : -0.13F, offset);
                            poses.scale(-width * size, -size / width, width * size);
                            Minecraft.getInstance().getBlockRenderer().renderSingleBlock(Blocks.JACK_O_LANTERN.defaultBlockState(),
                                    poses, buffers, LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY);
                            poses.popPose();
                        }
                    }
                    poses.translate(0, -layer.origin(), layer.z());
                    EntityModelEffects.model(frame, poses);
                    if (id.equals("lurker_skin_raft") && layer.origin() == 0.375F) {
                        poses.mulPose(Axis.XP.rotationDegrees(90));
                    }
                    layer.draw(frame, poses, buffers, light);
                    poses.popPose();
                }
            }
            poses.popPose();
            if (entity instanceof EntityFortressBoss boss) {
                renderShield(boss, poses, buffers, partialTick);
            } else if (id.equals("decay_pit_target") && layers(entity).size() == 2) {
                decayPit(MotionInput.of(id, entity, partialTick), poses, buffers, light);
            } else if (id.equals("firefly") || id.equals("draeton_firefly")) {
                halo(poses, buffers, ((EntityFirefly) entity).glow(partialTick), age);
            } else if (id.equals("chiromaw_hatchling")) {
                food(MotionInput.of(id, entity, partialTick), poses, buffers, light);
            }
        }
        super.render(entity, yaw, partialTick, poses, buffers, light);
    }

    private void renderShield(EntityFortressBoss boss, PoseStack poses, MultiBufferSource buffers, float partial) {
        MotionInput frame = MotionInput.of(id, boss, partial);
        int shields = (int) frame.value("Shields", 0xFFFFF);
        float rotation = frame.value("ShieldRotation", boss.tickCount) + partial;
        drawShield(poses, buffers, shields, rotation, frame.deathTicks(), frame.age(), 0.2, 0x808099FF, false);
    }

    static void drawShield(PoseStack poses, MultiBufferSource buffers, int shields, float rotation, int death,
            float age, double spacing, int color, boolean inside) {
        int removed = 20 - Integer.bitCount(shields);
        poses.pushPose();
        poses.translate(0, 1, 0);
        if (death > 0) {
            poses.mulPose(Axis.YP.rotationDegrees(rotation * 2));
        } else {
            poses.mulPose(Axis.XP.rotationDegrees(rotation * (1.4F + 8F / 20 * removed)));
            poses.mulPose(Axis.YP.rotationDegrees(rotation * (1 + 6F / 20 * removed)));
            poses.mulPose(Axis.ZP.rotationDegrees(rotation * (1.6F + 10F / 20 * removed)));
        }
        // All regular icosahedron faces have the same distance from the origin.
        double inradius = Math.sqrt((5 + 2 * Math.sqrt(5)) / 15);
        double explosion = spacing + (death % 16) / 16.0 * death / 60.0;
        float scale = (float) ((inradius + explosion) / Math.cos(inradius * inradius));
        poses.scale(scale, scale, scale);
        float scroll = age * 0.01F % 1;
        var vertices = buffers.getBuffer(RenderType.energySwirl(
                ResourceLocation.withDefaultNamespace("textures/entity/creeper/creeper_armor.png"), scroll, scroll));
        for (int i = 0; i < EntityFortressBoss.ICOSAHEDRON_INDICES.length; i++) {
            if ((shields & (1 << i)) == 0) continue;
            int[] face = EntityFortressBoss.ICOSAHEDRON_INDICES[i];
            // Duplicate the last corner to submit a triangle to the quad buffer.
            for (int j = 0; j < 4; j++) {
                int corner = Math.min(j, 2);
                double[] point = EntityFortressBoss.ICOSAHEDRON_VERTICES[face[inside ? corner : 2 - corner]];
                float x = (float) point[0], y = (float) point[1], z = (float) point[2];
                vertices.addVertex(poses.last(), x, y, z).setColor(color)
                        .setUv(corner == 0 ? 0 : corner == 1 ? 1 : 0.5F, corner == 2 ? 1 : 0)
                        .setOverlay(OverlayTexture.NO_OVERLAY).setLight(LightTexture.FULL_BRIGHT)
                        .setNormal(poses.last(), x, y, z);
            }
        }
        poses.popPose();
    }

    private void decayPit(MotionInput frame, PoseStack poses, MultiBufferSource buffers, int light) {
        EntityBeam.chains(frame, entityRenderDispatcher.camera, poses, buffers);
        Layer shield = variants.get(1).getFirst();
        float ticks = frame.value("AnimationTicks", frame.age() % 360);
        for (int i = 0; i < 16; i++) {
            // Shield eight has a half-degree offset in EntityDecayPitTarget.
            float offset = i == 7 ? 157 : i * 22.5F;
            int direction = (i & 1) == 0 ? 1 : -1;
            float angle = direction * ticks + offset;
            float radians = angle * Mth.DEG_TO_RAD;
            float wobble = Math.max(0, direction * Mth.sin(angle * 0.14F) * 1.2F);
            poses.pushPose();
            poses.translate(-Mth.sin(radians) * 2.825, 4.5 + wobble, Mth.cos(radians) * 2.825);
            poses.scale(-1, -1, 1);
            poses.mulPose(Axis.YP.rotationDegrees(angle + 180));
            shield.draw(frame, poses, buffers, light);
            poses.popPose();
        }
    }

    private void food(MotionInput frame, PoseStack poses, MultiBufferSource buffers, int light) {
        float rise = frame.value("Rise", 40);
        if (!frame.flag("Hungry") || rise <= 0) return;
        var food = ResourceLocation.tryParse(frame.channels().getString("Food"));
        if (food == null) return;
        var stack = frame.entity() instanceof EntityChiromawHatchling baby && !baby.craving().isEmpty()
                ? baby.craving() : BuiltInRegistries.ITEM.get(food).getDefaultInstance();
        if (stack.isEmpty()) return;
        float size = (0.25F + Mth.sin(frame.age() * 0.125F) * 0.0625F) * rise / 40;
        poses.pushPose();
        poses.translate(0, 0.5F + rise * 0.025F, 0);
        poses.mulPose(Axis.YP.rotationDegrees(-entityRenderDispatcher.camera.getYRot()));
        poses.scale(size, size, size);
        Minecraft.getInstance().getItemRenderer().renderStatic(stack, ItemDisplayContext.FIXED, light,
                OverlayTexture.NO_OVERLAY, poses, buffers, frame.entity().level(), frame.entity().getId());
        poses.popPose();
    }

    private void halo(PoseStack poses, MultiBufferSource buffers, float strength, float age) {
        if (strength <= 0) return;
        poses.pushPose();
        poses.translate(0, 0.25F + Mth.sin(age / 10) * 0.15F, 0);
        poses.mulPose(entityRenderDispatcher.cameraOrientation());
        var vertices = buffers.getBuffer(RenderType.eyes(HALO));
        for (int i = 0; i < 10; i++) {
            float red = 0.4F + (random.nextInt(10) <= 2 ? 0.3F * random.nextFloat() : 0);
            int color = 0xFF000F00 | ((int) (red * 0.3F * 255) << 16);
            EffectQuad.draw(poses, vertices, strength * (1 - i * 0.15F), 1, 0, 1, LightTexture.FULL_BRIGHT, color);
            EffectQuad.draw(poses, vertices, strength / 4, 1, 0, 1, LightTexture.FULL_BRIGHT, 0xFF2E2E2E);
        }
        poses.popPose();
    }

    private static void renderSwarm(Layer layer, MotionInput frame, PoseStack poses, MultiBufferSource buffers,
                                    int light, float yaw) {
        float age = frame.age();
        int count = Math.round(Mth.clamp(frame.value("SwarmSize", 1), 0, 1) * 4);
        float radius = count == 1 ? 0 : count / 4F * 0.45F + 0.2F;
        float offset = Math.abs(Mth.sin(age * 0.01F) * 0.05F) + 0.15F;
        for (int i = 0; i < count; i++) {
            float f = (float) i / count;
            float x = Mth.cos(f * Mth.TWO_PI) * radius + Mth.sin(age * 0.1F * (1 + f * 0.3F) + i * 0.34F) * offset;
            float y = f * 0.5F + 1.5F + Mth.sin(age * 0.2F * (1 + f * 0.2F) + i * 1.5F) * offset;
            float z = Mth.sin(f * Mth.TWO_PI) * radius + Mth.sin(age * 0.05F * (1 + f * 0.5F) - i * 2.4F) * offset;
            poses.pushPose();
            poses.translate(x, y - 3.75F, z);
            poses.mulPose(Axis.YP.rotationDegrees(180 + yaw));
            poses.translate(0, 0, Math.min(frame.speed() / 0.3F, 1) * 0.5F);
            layer.draw(frame, poses, buffers, light);
            poses.popPose();
        }
    }

    private record Layer(String name, ModelPart root, ResourceLocation skin, ResourceLocation overlay,
                         ModelMotion animation, float origin, float z) {
        void draw(MotionInput frame, PoseStack poses, MultiBufferSource buffers, int light) {
            LivingEntity living = frame.entity() instanceof LivingEntity mob ? mob : null;
            if (animation != null) {
                animation.apply(frame);
            }
            int damage = living == null ? OverlayTexture.NO_OVERLAY : LivingEntityRenderer.getOverlayCoords(living, 0);
            if (name.startsWith("chiromaw_hatchling")) {
                var vertices = buffers.getBuffer(RenderType.entityTranslucent(skin));
                int alpha = (int) (Mth.clamp(1 - frame.value("TransformTicks", 0) * 0.02F, 0, 1) * 255);
                if (alpha > 0) {
                    root.getChild("egg_base").render(poses, vertices, light, damage, (alpha << 24) | 0xFFFFFF);
                }
                EntityModelEffects.hatchling(frame, poses);
                root.getChild("chiromaw_base").render(poses, vertices, light, damage);
                return;
            }
            boolean energy = name.equals("sword_energy");
            float scroll = frame.age() * 0.01F % 1;
            RenderType base = energy ? RenderType.energySwirl(skin, scroll, scroll) : RenderType.entityTranslucent(skin);
            root.render(poses, buffers.getBuffer(base), energy ? LightTexture.FULL_BRIGHT : light, damage);
            if (living != null) RecruitmentRenderer.overlay(living, frame.partial(), poses, buffers, root::render);
            if (overlay != null) {
                boolean glow = !overlay.getPath().endsWith("tarminion_overlay.png")
                        && !overlay.getPath().endsWith("rowboat_tar_overlay.png");
                RenderType pass = glow ? RenderType.entityTranslucentEmissive(overlay) : RenderType.entityTranslucent(overlay);
                if (name.equals("tarminion")) {
                    pass = RenderType.energySwirl(overlay, 0, -frame.age() * 0.002F % 1);
                }
                int alpha = (int) (Mth.clamp(EntityModelEffects.overlayAlpha(frame), 0, 1) * 255);
                if (alpha > 0) {
                    root.render(poses, buffers.getBuffer(pass), glow ? LightTexture.FULL_BRIGHT : light,
                            OverlayTexture.NO_OVERLAY, (alpha << 24) | (name.equals("tarminion") ? 0x808080 : 0xFFFFFF));
                }
            }
        }
    }
}
