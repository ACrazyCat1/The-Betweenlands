package thebetweenlands.client.render.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.util.Mth;
import thebetweenlands.client.render.model.animation.MotionInput;
import thebetweenlands.common.entity.mobs.EntityFirefly;
import thebetweenlands.common.entity.mobs.EntityMireSnailEgg;
import thebetweenlands.common.entity.mobs.EntitySludge;

/** Transforms around the feet, followed by transforms around the model origin. */
final class EntityModelEffects {
    private EntityModelEffects() {}

    static void body(String id, MotionInput frame, PoseStack poses) {
        float age = frame.age();
        switch (id) {
            case "chiromaw", "chiromaw_greebling_rider", "chiromaw_tame", "draeton_chiromaw_tamed" -> {
                if (!frame.flag("Hanging") && !frame.flag("Sitting") && !frame.riding()) {
                    poses.translate(0, -Mth.sin(age * 0.5F) * 0.3F, 0);
                }
            }
            case "chiromaw_matriarch" -> {
                float flying = Math.max(0, 1 - frame.value("Landing", 0) - frame.value("Nesting", 0)
                        - frame.value("Spinning", 0));
                poses.translate(0, -Mth.sin(age * 0.5F) * 0.3F * flying, 0);
                poses.mulPose(Axis.XP.rotationDegrees(20 * flying));
                poses.mulPose(Axis.YP.rotationDegrees(frame.value("SpinAngle", 0)));
            }
            case "dragonfly", "draeton_dragonfly", "cave_fish" -> poses.mulPose(Axis.XP.rotationDegrees(frame.pitch()));
            case "jellyfish", "jellyfish_cave" -> {
                float size = frame.value("Size", 0.5F);
                float pulse = Mth.sin(frame.swing()) * Math.min(frame.speed(), 0.2F);
                float width = size * (1 + 2 * pulse);
                poses.scale(width, size * frame.value("Length", 1) * (1 - pulse), width);
            }
            case "weedwood_rowboat" -> {
                poses.translate(0, -frame.value("WaveHeight", 0), 0);
                poses.mulPose(Axis.ZP.rotationDegrees(frame.value("Roll", 0)));
                if (frame.skin().equals("lantern")) {
                    poses.translate(0, -0.9922452370881644, 1.6755452654813303);
                    poses.mulPose(Axis.XP.rotation(frame.value("LanternAngle", 0)));
                }
            }
            case "leech" -> {
                float move = Mth.cos(frame.swing() * 0.6662F) * 1.4F * frame.speed();
                if (frame.riding()) {
                    float width = move * move / 2 + 0.5F;
                    poses.scale(width, width, 1);
                    poses.translate(0, 0, 0.5F);
                } else {
                    float width = 1 + frame.value("BloodConsumed", 0) * 0.1F;
                    poses.scale(width, width, (move + 3) / 3);
                }
            }
            case "mire_snail_egg" -> {
                float size = 2.5F + ((EntityMireSnailEgg) frame.entity()).eggPulse();
                poses.scale(size, size, size);
            }
            case "sludge", "smoll_sludge" -> {
                float squish = ((EntitySludge) frame.entity()).squish(frame.partial());
                float width = 1 / (1 + squish / 1.5F);
                float emerge = Mth.sin(Mth.HALF_PI * Mth.clamp(frame.value("EmergeTicks", 5) / 5, 0, 1));
                poses.translate(0, (1 - emerge) * 2.5F, 0);
                float growth = emerge * emerge;
                poses.scale(width * growth, growth / width, width * growth);
            }
            case "wight", "tar_beast" -> poses.scale(1, frame.value("GrowthTicks", 40) / 40, 1);
            case "barrishee" -> {
                float y = frame.flag("Ambush") || frame.flag("Slamming") ? -0.5F + 0.5F * frame.value("Standing", 0) : 0;
                if (frame.flag("Screaming")) {
                    float ticks = frame.value("ScreamTicks", 0);
                    y -= 0.0625F + 0.00625F * Mth.clamp(Math.min(ticks - 20, 50 - ticks), 0, 10);
                }
                poses.translate(0, y, 0);
            }
            case "pyrad" -> {
                float active = frame.value("ActiveTicks", 60) / 60;
                poses.translate(0, (Mth.sin(age / 10) / 4 - 0.25F) * active - 0.9F * (1 - active), 0);
            }
            case "sword_energy", "fortress_boss_projectile" -> {
                // Integrate the initial damped swing, then continue at its terminal speed.
                float phase = 0;
                float speed = 1;
                int ticks = Math.min(6, (int) age);
                for (int i = 0; i < ticks; i++) {
                    phase += speed * 0.4F;
                    speed *= 0.8F;
                }
                phase += (age - ticks) * Math.max(speed, 0.3F) * 0.4F;
                float scale = 1 + (Mth.sin(phase) + 0.5F) * 0.225F;
                poses.scale(scale, scale, scale);
            }
        }
    }

    static void model(MotionInput frame, PoseStack poses) {
        float age = frame.age();
        switch (frame.skin()) {
            case "dark_druid" -> poses.translate(0, 0.15F, 0);
            case "bubbler_crab", "silt_crab" -> poses.mulPose(Axis.YP.rotationDegrees(-90));
            case "mummy_arm" -> poses.scale(0.7F, 0.7F, 0.7F);
            case "shambler" -> poses.translate(0, -Mth.sin(age * 0.3F) * 0.05F, 0);
            case "greebling_0", "greebling_1" -> {
                float d = (float) Math.pow(Mth.clamp(frame.value("DisappearTicks", 0) / 8, 0, 1), 4);
                poses.scale(1 - d, 1 + 0.1F * d, 1 - d);
            }
            case "firefly" -> poses.translate(0, Mth.sin(age / 10) * 0.15F, 0);
            case "draeton_balloon" -> poses.translate(0, -13F / 16, 0);
            case "volarkite" -> {
                poses.translate(0, 0.5F, 0.14F);
                poses.mulPose(Axis.ZP.rotationDegrees(frame.value("Roll", 0)));
                poses.mulPose(Axis.XP.rotationDegrees(frame.pitch()));
                poses.translate(0, -0.5F, 0);
            }
            case "chiromaw", "chiromaw_rider", "chiromaw_tame", "chiromaw_tame_lightning" -> {
                if (frame.flag("Hanging") || frame.flag("Sitting")) {
                    poses.translate(0, 2.125F, 0);
                    poses.mulPose(Axis.XP.rotationDegrees(180));
                } else if (!frame.riding()) {
                    poses.mulPose(Axis.XP.rotationDegrees(40));
                    poses.translate(0, 0, -0.8F);
                }
            }
            case "chiromaw_egg" -> {
                float ticks = Mth.clamp(frame.value("HatchTick", 0), 0, 60);
                float flap = Mth.sin(age * 0.125F) * 0.03125F * ticks / 60;
                poses.scale(1 + flap, 1 - flap, 1 + flap);
                poses.translate(0, flap * 2, 0);
            }
        }
    }

    static void hatchling(MotionInput frame, PoseStack poses) {
        float rise = frame.value("Rise", 40);
        float flap = frame.flag("Transforming") ? Mth.sin(frame.age() * 0.5F) * 0.15F : 0;
        poses.translate(0, 0.5F - rise * 0.0125F - frame.value("TransformTicks", 0) * 0.01F
                - flap * 0.5F, 0.25F - rise * 0.00625F);
    }

    static float overlayAlpha(MotionInput frame) {
        return switch (frame.skin()) {
            case "firefly" -> ((EntityFirefly) frame.entity()).glow(frame.partial());
            case "pyrad" -> {
                float active = frame.value("ActiveTicks", 60) / 60;
                yield active == 0 ? frame.value("HitTicks", 0) / 20 * 0.45F : active;
            }
            default -> 1;
        };
    }
}
