package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelLurkerSkinShield<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelLurkerSkinShield(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part7 = root.addOrReplaceChild("handle", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-1.0F, -3.0F, -2.0F, 2F, 6F, 7F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part8 = part7.addOrReplaceChild("shield_main", CubeListBuilder.create()
                .texOffs(0, 14).mirror(false).addBox(-6.0F, 0.0F, -2.0F, 12F, 10F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, 0.045553093477052F, 0.0F, 0.0F));
        var part1 = part8.addOrReplaceChild("beam_mid1", CubeListBuilder.create()
                .texOffs(29, 0).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 2F, 11F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.09F, -4.0F, 0.091106186954104F, 0.0F, 0.0F));
        var part13 = part1.addOrReplaceChild("beam_mid2", CubeListBuilder.create()
                .texOffs(29, 14).mirror(false).addBox(-1.01F, -11.0F, 0.0F, 2F, 11F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.27314402793711257F, 0.0F, 0.0F));
        part13.addOrReplaceChild("beam_mid3", CubeListBuilder.create()
                .texOffs(29, 28).mirror(false).addBox(-1.0F, -5.0F, 0.0F, 2F, 5F, 2F),
                PartPose.offsetAndRotation(0.0F, -11.0F, 0.0F, -0.5009094953223726F, 0.0F, 0.0F));
        part1.addOrReplaceChild("beam_mid4", CubeListBuilder.create()
                .texOffs(29, 36).mirror(false).addBox(-1.01F, 0.0F, 0.0F, 2F, 4F, 2F),
                PartPose.offsetAndRotation(0.0F, 11.0F, 0.0F, 0.5009094953223726F, 0.0F, 0.0F));
        part8.addOrReplaceChild("plate3", CubeListBuilder.create()
                .texOffs(0, 46).mirror(false).addBox(-6.0F, 0.0F, 0.0F, 12F, 3F, 2F),
                PartPose.offsetAndRotation(0.0F, 10.0F, -2.0F, 0.5009094953223726F, 0.0F, 0.0F));
        var part6 = part8.addOrReplaceChild("beam_right1", CubeListBuilder.create()
                .texOffs(47, 0).mirror(false).addBox(-0.99F, 0.0F, 0.0F, 2F, 10F, 2F),
                PartPose.offsetAndRotation(-6.0F, 0.0F, -3.5F, 0.091106186954104F, 0.0F, 0.0F));
        var part4 = part6.addOrReplaceChild("beam_right5", CubeListBuilder.create()
                .texOffs(47, 39).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 2F, 4F, 2F),
                PartPose.offsetAndRotation(0.0F, 10.0F, 0.0F, 0.5009094953223726F, 0.0F, 0.0F));
        part4.addOrReplaceChild("beam_right6", CubeListBuilder.create()
                .texOffs(47, 46).mirror(false).addBox(0.0F, 0.0F, -1.0F, 2F, 3F, 2F),
                PartPose.offsetAndRotation(-1.0F, 4.0F, 1.0F, 0.0F, 0.0F, -0.5462880558742251F));
        var part20 = part6.addOrReplaceChild("beam_right2", CubeListBuilder.create()
                .texOffs(47, 13).mirror(false).addBox(-1.0F, -10.0F, 0.0F, 2F, 10F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.27314402793711257F, 0.0F, 0.0F));
        var part2 = part20.addOrReplaceChild("beam_right3", CubeListBuilder.create()
                .texOffs(47, 26).mirror(false).addBox(-0.99F, -4.0F, 0.0F, 2F, 4F, 2F),
                PartPose.offsetAndRotation(0.0F, -10.0F, 0.0F, -0.5009094953223726F, 0.0F, 0.0F));
        part2.addOrReplaceChild("beam_right4", CubeListBuilder.create()
                .texOffs(47, 33).mirror(false).addBox(0.0F, -3.0F, -1.0F, 2F, 3F, 2F),
                PartPose.offsetAndRotation(-1.0F, -4.0F, 1.0F, 0.0F, 0.0F, 0.5462880558742251F));
        var part10 = part8.addOrReplaceChild("plate1", CubeListBuilder.create()
                .texOffs(0, 27).mirror(false).addBox(-6.0F, -10.0F, 0.0F, 12F, 10F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, -0.091106186954104F, 0.0F, 0.0F));
        part10.addOrReplaceChild("plate2", CubeListBuilder.create()
                .texOffs(0, 40).mirror(false).addBox(-6.0F, -3.0F, 0.0F, 12F, 3F, 2F),
                PartPose.offsetAndRotation(0.0F, -10.0F, 0.0F, -0.5009094953223726F, 0.0F, 0.0F));
        var part11 = part8.addOrReplaceChild("beam_left1", CubeListBuilder.create()
                .texOffs(38, 0).mirror(false).addBox(-1.01F, 0.0F, 0.0F, 2F, 10F, 2F),
                PartPose.offsetAndRotation(6.0F, 0.0F, -3.5F, 0.091106186954104F, 0.0F, 0.0F));
        var part0 = part11.addOrReplaceChild("beam_left5", CubeListBuilder.create()
                .texOffs(38, 39).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 2F, 4F, 2F),
                PartPose.offsetAndRotation(0.0F, 10.0F, 0.0F, 0.5009094953223726F, 0.0F, 0.0F));
        part0.addOrReplaceChild("beam_left6", CubeListBuilder.create()
                .texOffs(38, 46).mirror(false).addBox(-2.0F, 0.0F, -1.0F, 2F, 3F, 2F),
                PartPose.offsetAndRotation(1.0F, 4.0F, 1.0F, 0.0F, 0.0F, 0.5462880558742251F));
        var part17 = part11.addOrReplaceChild("beam_left2", CubeListBuilder.create()
                .texOffs(38, 13).mirror(false).addBox(-1.0F, -10.0F, 0.0F, 2F, 10F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.27314402793711257F, 0.0F, 0.0F));
        var part16 = part17.addOrReplaceChild("beam_left3", CubeListBuilder.create()
                .texOffs(38, 26).mirror(false).addBox(-1.01F, -4.0F, 0.0F, 2F, 4F, 2F),
                PartPose.offsetAndRotation(0.0F, -10.0F, 0.0F, -0.5009094953223726F, 0.0F, 0.0F));
        part16.addOrReplaceChild("beam_left4", CubeListBuilder.create()
                .texOffs(38, 33).mirror(false).addBox(-2.0F, -3.0F, -1.0F, 2F, 3F, 2F),
                PartPose.offsetAndRotation(1.0F, -4.0F, 1.0F, 0.0F, 0.0F, -0.5462880558742251F));
        var part22 = part8.addOrReplaceChild("skin1", CubeListBuilder.create()
                .texOffs(56, 0).mirror(false).addBox(-5.0F, 0.0F, 0.0F, 10F, 10F, 0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.5F, 0.091106186954104F, 0.0F, 0.0F));
        part22.addOrReplaceChild("skin2", CubeListBuilder.create()
                .texOffs(56, 11).mirror(false).addBox(-5.0F, -10.0F, 0.0F, 10F, 10F, 0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.27314402793711257F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(T entity, float swing, float speed, float age, float yaw, float pitch) {
    }
}
