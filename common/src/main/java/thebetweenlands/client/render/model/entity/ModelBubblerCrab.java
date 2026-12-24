package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;

public final class ModelBubblerCrab<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelBubblerCrab(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part20 = root.addOrReplaceChild("body_base", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-2.0F, -3.0F, 0.0F, 4F, 3F, 2F),
                PartPose.offsetAndRotation(0.0F, 20.0F, 0.0F, -0.40980330836826856F, 0.0F, 0.0F));
        var part3 = part20.addOrReplaceChild("body_main", CubeListBuilder.create()
                .texOffs(0, 6).mirror(false).addBox(-2.0F, 0.0F, -3.0F, 4F, 3F, 3F),
                PartPose.offsetAndRotation(0.0F, -3.0F, 0.0F, 0.31869712141416456F, 0.0F, 0.0F));
        part3.addOrReplaceChild("eyestalk_right", CubeListBuilder.create()
                .texOffs(5, 17).mirror(false).addBox(-1.0F, -2.0F, 0.0F, 1F, 2F, 1F),
                PartPose.offsetAndRotation(-0.5F, 1.0F, -3.0F, 0.31869712141416456F, 0.0F, -0.22759093446006054F));
        var part1 = part3.addOrReplaceChild("leg_right_mid1a", CubeListBuilder.create()
                .texOffs(20, 10).mirror(false).addBox(-0.5F, 0.0F, -0.5F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(-1.5F, 3.0F, -1.0F, 0.0F, 0.0F, 1.4570008595648662F));
        part1.addOrReplaceChild("leg_right_mid1b", CubeListBuilder.create()
                .texOffs(20, 14).mirror(false).addBox(0.0F, 0.0F, -0.5F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(-0.5F, 3.0F, 0.0F, 0.0F, 0.0F, -1.1383037381507017F));
        part3.addOrReplaceChild("eyestalk_left", CubeListBuilder.create()
                .texOffs(0, 17).mirror(false).addBox(0.0F, -2.0F, 0.0F, 1F, 2F, 1F),
                PartPose.offsetAndRotation(0.5F, 1.0F, -3.0F, 0.31869712141416456F, 0.0F, 0.22759093446006054F));
        var part4 = part3.addOrReplaceChild("arm_right1a", CubeListBuilder.create()
                .texOffs(25, 14).mirror(false).addBox(-0.5F, 0.0F, -0.5F, 1F, 1F, 1F),
                PartPose.offsetAndRotation(-1.5F, 3.0F, -2.0F, -0.9105382707654417F, 0.6373942428283291F, 0.0F));
        var part10 = part4.addOrReplaceChild("arm_right1b", CubeListBuilder.create()
                .texOffs(25, 17).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 1F, 1F),
                PartPose.offsetAndRotation(0.0F, 1.0F, -0.5F, 0.22759093446006054F, 0.0F, 0.0F));
        var part5 = part10.addOrReplaceChild("claw_right_top1a", CubeListBuilder.create()
                .texOffs(24, 29).mirror(false).addBox(-1.0F, 0.01F, -0.5F, 3F, 2F, 1F),
                PartPose.offsetAndRotation(0.5F, 0.5F, 0.0F, 0.0F, 0.0F, 0.36425021489121656F));
        var part15 = part5.addOrReplaceChild("claw_right_bottom1a", CubeListBuilder.create()
                .texOffs(25, 20).mirror(false).addBox(0.0F, -0.5F, 0.0F, 1F, 2F, 1F),
                PartPose.offsetAndRotation(-1.0F, 0.5F, 0.5F, 0.0F, 0.36425021489121656F, 0.0F));
        part15.addOrReplaceChild("claw_right_bottom1b", CubeListBuilder.create()
                .texOffs(25, 24).mirror(false).addBox(0.0F, -1.0F, 0.0F, 2F, 2F, 1F),
                PartPose.offsetAndRotation(1.0F, 0.5F, 0.0F, 0.0F, -0.6829473363053812F, 0.0F));
        var part6 = part3.addOrReplaceChild("horn_left1a_1", CubeListBuilder.create()
                .texOffs(7, 21).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 1F, 1F, 2F),
                PartPose.offsetAndRotation(-2.0F, 0.0F, -3.0F, 0.0F, 0.0F, -0.18203784098300857F));
        part6.addOrReplaceChild("horn_left1b_1", CubeListBuilder.create()
                .texOffs(5, 25).mirror(false).addBox(-1.0F, -1.0F, 0.0F, 1F, 1F, 1F),
                PartPose.offsetAndRotation(-1.0F, 1.0F, 0.0F, 0.0F, 0.31869712141416456F, 0.0F));
        var part9 = part3.addOrReplaceChild("leg_left_back1a", CubeListBuilder.create()
                .texOffs(15, 19).mirror(false).addBox(-0.5F, 0.0F, -0.5F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(1.5F, 3.0F, 0.0F, 0.5009094953223726F, 0.5462880558742251F, -1.0016444577195458F));
        part9.addOrReplaceChild("leg_left_back1b", CubeListBuilder.create()
                .texOffs(15, 23).mirror(false).addBox(-1.0F, 0.0F, -0.5F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.5F, 3.0F, 0.0F, 0.0F, 0.0F, 1.1383037381507017F));
        part3.addOrReplaceChild("washy_mouth_right", CubeListBuilder.create()
                .texOffs(7, 13).mirror(false).addBox(0.0F, 0.0F, 0.0F, 2F, 2F, 1F),
                PartPose.offsetAndRotation(-2.0F, 1.0F, -3.0F, 0.0F, 0.36425021489121656F, 0.091106186954104F));
        part3.addOrReplaceChild("washy_mouth_left", CubeListBuilder.create()
                .texOffs(0, 13).mirror(false).addBox(-2.0F, 0.0F, 0.0F, 2F, 2F, 1F),
                PartPose.offsetAndRotation(2.0F, 1.0F, -3.0F, 0.0F, -0.36425021489121656F, -0.091106186954104F));
        var part18 = part3.addOrReplaceChild("leg_left_mid1a", CubeListBuilder.create()
                .texOffs(15, 10).mirror(false).addBox(-0.5F, 0.0F, -0.5F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(1.5F, 3.0F, -1.0F, 0.0F, 0.0F, -1.4570008595648662F));
        part18.addOrReplaceChild("leg_left_mid1b", CubeListBuilder.create()
                .texOffs(15, 14).mirror(false).addBox(-1.0F, 0.0F, -0.5F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.5F, 3.0F, 0.0F, 0.0F, 0.0F, 1.1383037381507017F));
        var part21 = part3.addOrReplaceChild("horn_left1a", CubeListBuilder.create()
                .texOffs(0, 21).mirror(false).addBox(0.0F, 0.0F, 0.0F, 1F, 1F, 2F),
                PartPose.offsetAndRotation(2.0F, 0.0F, -3.0F, 0.0F, 0.0F, 0.18203784098300857F));
        part21.addOrReplaceChild("horn_left1b", CubeListBuilder.create()
                .texOffs(0, 25).mirror(false).addBox(0.0F, -1.0F, 0.0F, 1F, 1F, 1F),
                PartPose.offsetAndRotation(1.0F, 1.0F, 0.0F, 0.0F, -0.31869712141416456F, 0.0F));
        var part25 = part3.addOrReplaceChild("leg_left_front1a", CubeListBuilder.create()
                .texOffs(15, 0).mirror(false).addBox(-0.5F, 0.0F, -0.5F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(1.5F, 3.0F, -1.5F, -0.40980330836826856F, -0.045553093477052F, -1.6845917940249266F));
        part25.addOrReplaceChild("leg_left_front1b", CubeListBuilder.create()
                .texOffs(15, 4).mirror(false).addBox(-1.0F, 0.0F, -0.5F, 1F, 5F, 1F),
                PartPose.offsetAndRotation(0.5F, 3.0F, 0.0F, 0.0F, 0.0F, 1.3203415791337103F));
        var part27 = part3.addOrReplaceChild("leg_right_back1a", CubeListBuilder.create()
                .texOffs(20, 19).mirror(false).addBox(-0.5F, 0.0F, -0.5F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(-1.5F, 3.0F, 0.0F, 0.5009094953223726F, -0.5462880558742251F, 1.0016444577195458F));
        part27.addOrReplaceChild("leg_right_back1b", CubeListBuilder.create()
                .texOffs(20, 23).mirror(false).addBox(0.0F, 0.0F, -0.5F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(-0.5F, 3.0F, 0.0F, 0.0F, 0.0F, -1.1383037381507017F));
        var part29 = part3.addOrReplaceChild("arm_left1a", CubeListBuilder.create()
                .texOffs(25, 0).mirror(false).addBox(-0.5F, 0.0F, -0.5F, 1F, 1F, 1F),
                PartPose.offsetAndRotation(1.5F, 3.0F, -2.0F, -0.9105382707654417F, -0.6373942428283291F, 0.0F));
        var part14 = part29.addOrReplaceChild("arm_left1b", CubeListBuilder.create()
                .texOffs(25, 3).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 1F, 1F),
                PartPose.offsetAndRotation(0.0F, 1.0F, -0.5F, 0.22759093446006054F, 0.0F, 0.0F));
        var part26 = part14.addOrReplaceChild("claw_left_top1a", CubeListBuilder.create()
                .texOffs(15, 29).mirror(false).addBox(-2.0F, 0.01F, -0.5F, 3F, 2F, 1F),
                PartPose.offsetAndRotation(-0.5F, 0.5F, 0.0F, 0.0F, 0.0F, -0.36425021489121656F));
        var part19 = part26.addOrReplaceChild("claw_left_bottom1a", CubeListBuilder.create()
                .texOffs(25, 6).mirror(false).addBox(-1.0F, -0.5F, 0.0F, 1F, 2F, 1F),
                PartPose.offsetAndRotation(1.0F, 0.5F, 0.5F, 0.0F, -0.36425021489121656F, 0.0F));
        part19.addOrReplaceChild("claw_left_bottom1b", CubeListBuilder.create()
                .texOffs(25, 10).mirror(false).addBox(-2.0F, -1.0F, 0.0F, 2F, 2F, 1F),
                PartPose.offsetAndRotation(-1.0F, 0.5F, 0.0F, 0.0F, 0.6829473363053812F, 0.0F));
        var part31 = part3.addOrReplaceChild("leg_right_front1a", CubeListBuilder.create()
                .texOffs(20, 0).mirror(false).addBox(-0.5F, 0.0F, -0.5F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(-1.5F, 3.0F, -1.5F, -0.40980330836826856F, 0.045553093477052F, 1.6845917940249266F));
        part31.addOrReplaceChild("leg_right_front1b", CubeListBuilder.create()
                .texOffs(20, 4).mirror(false).addBox(0.0F, 0.0F, -0.5F, 1F, 5F, 1F),
                PartPose.offsetAndRotation(-0.5F, 3.0F, 0.0F, 0.0F, 0.0F, -1.3203415791337103F));
        return LayerDefinition.create(mesh, 32, 32);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(T entity, float swing, float speed, float age, float yaw, float pitch) {
        var animatedPart0 = root.getChild("body_base").getChild("body_main").getChild("arm_right1a");
        var animatedPart1 = root.getChild("body_base").getChild("body_main").getChild("arm_left1a");
        var animatedPart2 = root.getChild("body_base").getChild("body_main").getChild("leg_right_front1a");
        var animatedPart3 = root.getChild("body_base").getChild("body_main").getChild("leg_right_mid1a");
        var animatedPart4 = root.getChild("body_base").getChild("body_main").getChild("leg_right_back1a");
        var animatedPart5 = root.getChild("body_base").getChild("body_main").getChild("leg_left_front1a");
        var animatedPart6 = root.getChild("body_base").getChild("body_main").getChild("leg_left_mid1a");
        var animatedPart7 = root.getChild("body_base").getChild("body_main").getChild("leg_left_back1a");
        var animatedPart8 = root.getChild("body_base").getChild("body_main").getChild("arm_right1a").getChild("arm_right1b").getChild("claw_right_top1a").getChild("claw_right_bottom1a");
        var animatedPart9 = root.getChild("body_base").getChild("body_main").getChild("arm_left1a").getChild("arm_left1b").getChild("claw_left_top1a").getChild("claw_left_bottom1a");
        var animatedPart10 = root.getChild("body_base").getChild("body_main").getChild("arm_right1a").getChild("arm_right1b").getChild("claw_right_top1a");
        var animatedPart11 = root.getChild("body_base").getChild("body_main").getChild("arm_left1a").getChild("arm_left1b").getChild("claw_left_top1a");
        float movement = Mth.cos(swing * 1.5F + (float) Math.PI) * 1.5F * speed *0.5F;
        animatedPart0.xRot = -movement * 0.2F -0.9105382707654417F;
        animatedPart1.xRot = movement * 0.2F -0.9105382707654417F;
        animatedPart2.zRot = movement + 1.6845917940249266F;
        animatedPart3.zRot = -movement + 1.4570008595648662F;
        animatedPart4.zRot = movement + 1.0016444577195458F;
        animatedPart5.zRot = movement -1.6845917940249266F;
        animatedPart6.zRot = -movement -1.4570008595648662F;
        animatedPart7.zRot = movement -1.0016444577195458F;
        animatedPart8.yRot = 0.36425021489121656F;
        animatedPart9.yRot = - 0.36425021489121656F;
        animatedPart10.yRot = 0.36425021489121656F;
        animatedPart11.yRot = - 0.36425021489121656F;
    }
}
