package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelShambler<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelShambler(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part25 = root.addOrReplaceChild("body_base", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-5.0F, 0.0F, 0.0F, 10F, 8F, 7F),
                PartPose.offsetAndRotation(0.0F, 8.2F, -3.0F, 0.0F, 0.0F, 0.0F));
        var part31 = part25.addOrReplaceChild("head1", CubeListBuilder.create()
                .texOffs(85, 0).mirror(false).addBox(-4.0F, -3.5F, -6.0F, 8F, 8F, 7F),
                PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.0F, 0.0F, 0.0F));
        part31.addOrReplaceChild("mouth", CubeListBuilder.create()
                .texOffs(85, 16).mirror(false).addBox(-3.0F, 0.0F, -2.0F, 6F, 6F, 2F),
                PartPose.offsetAndRotation(0.0F, -2.5F, -6.0F, 0.0F, 0.0F, 0.0F));
        var part4 = part31.addOrReplaceChild("mouth_arm3a", CubeListBuilder.create()
                .texOffs(85, 46).mirror(false).addBox(0.0F, -3.0F, -4.0F, 3F, 3F, 5F),
                PartPose.offsetAndRotation(-3.9F, 4.3F, -5.0F, -0.08726646259971647F, 0.0F, 0.0F));
        var part32 = part4.addOrReplaceChild("mouth_arm3b", CubeListBuilder.create()
                .texOffs(85, 55).mirror(false).addBox(0.0F, -2.0F, -3.0F, 2F, 2F, 3F),
                PartPose.offsetAndRotation(0.5F, -0.5F, -4.0F, -0.36425021489121656F, -0.36425021489121656F, 0.045553093477052F));
        part32.addOrReplaceChild("mouth_arm3c", CubeListBuilder.create()
                .texOffs(85, 61).mirror(false).addBox(0.0F, -2.0F, -3.0F, 2F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, -0.01F, -3.0F, 0.0F, -0.5462880558742251F, 0.0F));
        var part10 = part31.addOrReplaceChild("mouth_arm2a", CubeListBuilder.create()
                .texOffs(102, 25).mirror(false).addBox(-3.0F, 0.0F, -4.0F, 3F, 3F, 5F),
                PartPose.offsetAndRotation(3.9F, -3.3F, -5.0F, 0.08726646259971647F, 0.0F, 0.0F));
        var part5 = part10.addOrReplaceChild("mouth_arm2b", CubeListBuilder.create()
                .texOffs(102, 34).mirror(false).addBox(-2.0F, 0.0F, -3.0F, 2F, 2F, 3F),
                PartPose.offsetAndRotation(-0.5F, 0.5F, -4.0F, 0.36425021489121656F, 0.36425021489121656F, 0.045553093477052F));
        part5.addOrReplaceChild("mouth_arm2c", CubeListBuilder.create()
                .texOffs(102, 40).mirror(false).addBox(-2.0F, 0.0F, -3.0F, 2F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.01F, -3.0F, 0.0F, 0.5462880558742251F, 0.0F));
        var part11 = part31.addOrReplaceChild("cranialthing1", CubeListBuilder.create()
                .texOffs(85, 74).mirror(false).addBox(-4.0F, -2.0F, 0.0F, 8F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, -1.5F, 1.0F, 0.18203784098300857F, 0.0F, 0.0F));
        part11.addOrReplaceChild("cranialthing2", CubeListBuilder.create()
                .texOffs(85, 80).mirror(false).addBox(-3.0F, -2.0F, 0.0F, 6F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.18203784098300857F, 0.0F, 0.0F));
        var part33 = part31.addOrReplaceChild("mouth_arm1a", CubeListBuilder.create()
                .texOffs(85, 25).mirror(false).addBox(0.0F, 0.0F, -4.0F, 3F, 3F, 5F),
                PartPose.offsetAndRotation(-3.9F, -3.3F, -5.0F, 0.08726646259971647F, 0.0F, 0.0F));
        var part29 = part33.addOrReplaceChild("mouth_arm1b", CubeListBuilder.create()
                .texOffs(85, 34).mirror(false).addBox(0.0F, 0.0F, -3.0F, 2F, 2F, 3F),
                PartPose.offsetAndRotation(0.5F, 0.5F, -4.0F, 0.36425021489121656F, -0.36425021489121656F, -0.045553093477052F));
        part29.addOrReplaceChild("mouth_arm1c", CubeListBuilder.create()
                .texOffs(85, 40).mirror(false).addBox(0.0F, 0.0F, -3.0F, 2F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.01F, -3.0F, 0.0F, -0.5462880558742251F, 0.0F));
        var part39 = part31.addOrReplaceChild("mouth_arm4a", CubeListBuilder.create()
                .texOffs(102, 46).mirror(false).addBox(-3.0F, -3.0F, -4.0F, 3F, 3F, 5F),
                PartPose.offsetAndRotation(3.9F, 4.3F, -5.0F, -0.0890117918517108F, 0.0F, 0.0F));
        var part8 = part39.addOrReplaceChild("mouth_arm4b", CubeListBuilder.create()
                .texOffs(102, 55).mirror(false).addBox(-2.0F, -2.0F, -3.0F, 2F, 2F, 3F),
                PartPose.offsetAndRotation(-0.5F, -0.5F, -4.0F, -0.36425021489121656F, 0.36425021489121656F, -0.045553093477052F));
        part8.addOrReplaceChild("mouth_arm4c", CubeListBuilder.create()
                .texOffs(102, 61).mirror(false).addBox(-2.0F, -2.0F, -3.0F, 2F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, -0.01F, -3.0F, 0.0F, 0.5462880558742251F, 0.0F));
        var part37 = part25.addOrReplaceChild("body2", CubeListBuilder.create()
                .texOffs(0, 16).mirror(false).addBox(-4.0F, 0.0F, 0.0F, 8F, 8F, 5F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 7.0F, -0.36425021489121656F, 0.0F, 0.0F));
        var part16 = part37.addOrReplaceChild("hindleg_right1", CubeListBuilder.create()
                .texOffs(40, 0).mirror(false).addBox(-2.0F, -3.0F, -5.0F, 3F, 6F, 7F),
                PartPose.offsetAndRotation(-4.0F, 5.0F, 3.0F, 0.5235987755982988F, 0.0F, 0.0F));
        var part38 = part16.addOrReplaceChild("hindleg_right2", CubeListBuilder.create()
                .texOffs(40, 14).mirror(false).addBox(0.0F, 0.0F, 0.0F, 3F, 6F, 4F),
                PartPose.offsetAndRotation(-1.99F, 3.0F, -5.0F, 0.4363323129985824F, 0.0F, 0.0F));
        var part15 = part38.addOrReplaceChild("hindleg_right3", CubeListBuilder.create()
                .texOffs(40, 25).mirror(false).addBox(0.02F, 0.0F, -4.0F, 3F, 4F, 4F),
                PartPose.offsetAndRotation(0.0F, 6.0F, 4.0F, -1.0471975511965976F, 0.0F, 0.0F));
        var part26 = part15.addOrReplaceChild("foot_right1", CubeListBuilder.create()
                .texOffs(40, 34).mirror(false).addBox(-1.5F, 0.0F, 0.0F, 3F, 2F, 4F),
                PartPose.offsetAndRotation(1.5F, 4.0F, -4.0F, 0.4886921905584123F, 0.0F, 0.0F));
        part26.addOrReplaceChild("toe_right2", CubeListBuilder.create()
                .texOffs(40, 49).mirror(false).addBox(-1.0F, 0.0F, -2.5F, 2F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, -0.2F, 0.0F, -0.045553093477052F, 0.0F, 0.0F));
        part26.addOrReplaceChild("toe_right1", CubeListBuilder.create()
                .texOffs(40, 41).mirror(false).addBox(-2.0F, 0.0F, -4.0F, 2F, 2F, 5F),
                PartPose.offsetAndRotation(-0.5F, 0.0F, 2.0F, -0.045553093477052F, 0.18203784098300857F, -0.091106186954104F));
        part26.addOrReplaceChild("toe_right3", CubeListBuilder.create()
                .texOffs(40, 55).mirror(false).addBox(0.0F, 0.0F, -5.0F, 2F, 2F, 6F),
                PartPose.offsetAndRotation(0.5F, 0.0F, 2.0F, -0.045553093477052F, -0.18203784098300857F, 0.091106186954104F));
        var part18 = part37.addOrReplaceChild("hindleg_left1", CubeListBuilder.create()
                .texOffs(61, 0).mirror(false).addBox(-1.0F, -3.0F, -5.0F, 3F, 6F, 7F),
                PartPose.offsetAndRotation(4.0F, 5.0F, 3.0F, 0.5235987755982988F, 0.0F, 0.0F));
        var part19 = part18.addOrReplaceChild("hindleg_left2", CubeListBuilder.create()
                .texOffs(61, 14).mirror(false).addBox(0.0F, 0.0F, 0.0F, 3F, 6F, 4F),
                PartPose.offsetAndRotation(-1.02F, 3.0F, -5.0F, 0.4363323129985824F, 0.0F, 0.0F));
        var part13 = part19.addOrReplaceChild("hindleg_left3", CubeListBuilder.create()
                .texOffs(61, 25).mirror(false).addBox(-3.02F, 0.0F, -4.0F, 3F, 4F, 4F),
                PartPose.offsetAndRotation(3.0F, 6.0F, 4.0F, -1.0471975511965976F, 0.0F, 0.0F));
        var part36 = part13.addOrReplaceChild("foot_left1", CubeListBuilder.create()
                .texOffs(61, 34).mirror(false).addBox(-1.5F, 0.0F, 0.0F, 3F, 2F, 4F),
                PartPose.offsetAndRotation(-1.5F, 4.0F, -4.0F, 0.4886921905584123F, 0.0F, 0.0F));
        part36.addOrReplaceChild("toe_left3", CubeListBuilder.create()
                .texOffs(61, 55).mirror(false).addBox(-2.0F, 0.0F, -5.0F, 2F, 2F, 6F),
                PartPose.offsetAndRotation(-0.5F, 0.0F, 2.0F, -0.045553093477052F, 0.18203784098300857F, -0.091106186954104F));
        part36.addOrReplaceChild("toe_left1", CubeListBuilder.create()
                .texOffs(61, 41).mirror(false).addBox(0.0F, 0.0F, -4.0F, 2F, 2F, 5F),
                PartPose.offsetAndRotation(0.5F, 0.0F, 2.0F, -0.045553093477052F, -0.18203784098300857F, 0.091106186954104F));
        part36.addOrReplaceChild("toe_left2", CubeListBuilder.create()
                .texOffs(61, 49).mirror(false).addBox(-1.0F, 0.0F, -2.5F, 2F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, -0.2F, 0.0F, -0.045553093477052F, 0.0F, 0.0F));
        var part27 = part37.addOrReplaceChild("body3", CubeListBuilder.create()
                .texOffs(0, 30).mirror(false).addBox(-4.01F, 0.0F, 0.0F, 8F, 8F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 5.0F, -0.27314402793711257F, 0.0F, 0.0F));
        var part1 = part27.addOrReplaceChild("weird_butt", CubeListBuilder.create()
                .texOffs(0, 42).mirror(false).addBox(-3.0F, 0.0F, 0.0F, 6F, 6F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, -0.5009094953223726F, 0.0F, 0.0F));
        var part20 = part1.addOrReplaceChild("surprise_tail", CubeListBuilder.create()
                .texOffs(0, 53).mirror(false).addBox(-2.0F, -4.0F, 0.0F, 4F, 4F, 3F),
                PartPose.offsetAndRotation(0.0F, 6.0F, 4.0F, 0.6829473363053812F, 0.0F, 0.0F));
        var part2 = part20.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(0, 61).mirror(false).addBox(-2.0F, -4.0F, 0.0F, 4F, 4F, 5F),
                PartPose.offsetAndRotation(0.015F, 0.0F, 3.0F, 0.5009094953223726F, 0.0F, 0.0F));
        var part24 = part2.addOrReplaceChild("tail3", CubeListBuilder.create()
                .texOffs(0, 71).mirror(false).addBox(-1.5F, -3.0F, 0.0F, 3F, 3F, 5F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 5.0F, 0.7740535232594852F, 0.0F, 0.0F));
        var part35 = part24.addOrReplaceChild("tail4", CubeListBuilder.create()
                .texOffs(0, 80).mirror(false).addBox(-1.5F, -3.0F, 0.0F, 3F, 3F, 4F),
                PartPose.offsetAndRotation(0.015F, 0.0F, 5.0F, 0.8651597102135892F, 0.0F, 0.0F));
        var part6 = part35.addOrReplaceChild("tail5", CubeListBuilder.create()
                .texOffs(0, 88).mirror(false).addBox(-1.5F, -3.0F, 0.0F, 3F, 3F, 4F),
                PartPose.offsetAndRotation(0.015F, 0.0F, 4.0F, 0.8651597102135892F, 0.0F, 0.0F));
        part6.addOrReplaceChild("tail6", CubeListBuilder.create()
                .texOffs(0, 96).mirror(false).addBox(-1.5F, -3.0F, 0.0F, 3F, 3F, 3F),
                PartPose.offsetAndRotation(0.015F, 0.0F, 4.0F, 0.8196066167365371F, 0.0F, 0.0F));
        root.addOrReplaceChild("tongue_part", CubeListBuilder.create()
                .texOffs(85, 86).mirror(false).addBox(-1.0F, -1.0F, -2.0F, 2F, 2F, 4F),
                PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part41 = root.addOrReplaceChild("tongue_end", CubeListBuilder.create()
                .texOffs(85, 86).mirror(false).addBox(-1.0F, -1.0F, -2.0F, 2F, 2F, 4F),
                PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part42 = part41.addOrReplaceChild("tongue1", CubeListBuilder.create()
                .texOffs(85, 93).mirror(false).addBox(-1.5F, 0.0F, -2.0F, 3F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -1.0F, 0.5009094953223726F, 0.0F, 0.0F));
        part42.addOrReplaceChild("teeth1", CubeListBuilder.create()
                .texOffs(85, 98).mirror(false).addBox(-1.5F, -2.0F, -2.0F, 3F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 2.0F, -2.0F, 0.0F, 0.0F, 0.0F));
        var part44 = part41.addOrReplaceChild("tongue2", CubeListBuilder.create()
                .texOffs(96, 93).mirror(false).addBox(-1.5F, -2.0F, -2.0F, 3F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -1.0F, -0.5009094953223726F, 0.0F, 0.0F));
        part44.addOrReplaceChild("teeth2", CubeListBuilder.create()
                .texOffs(96, 98).mirror(false).addBox(-1.5F, 0.0F, -2.0F, 3F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, -2.0F, -2.0F, 0.0F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 128, 128);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(T entity, float swing, float speed, float age, float yaw, float pitch) {
    }
}
