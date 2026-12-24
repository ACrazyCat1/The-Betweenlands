package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelRockSnot<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelRockSnot(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part9 = root.addOrReplaceChild("connectingbit_back1a", CubeListBuilder.create()
                .texOffs(0, 59).mirror(false).addBox(-1.5F, -2.0F, 0.0F, 3F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 24.0F, 4.5F, -0.22759093446006054F, 0.0F, 0.0F));
        part9.addOrReplaceChild("connectingbit_back1b", CubeListBuilder.create()
                .texOffs(11, 59).mirror(false).addBox(-1.5F, 0.0F, 0.0F, 3F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, -2.0F, 2.0F, -0.31869712141416456F, 0.0F, 0.0F));
        var part20 = root.addOrReplaceChild("connectingbit_front1a", CubeListBuilder.create()
                .texOffs(0, 54).mirror(false).addBox(-1.5F, -2.0F, -2.0F, 3F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 24.0F, -4.5F, 0.22759093446006054F, 0.0F, 0.0F));
        part20.addOrReplaceChild("connectingbit_front1b", CubeListBuilder.create()
                .texOffs(11, 54).mirror(false).addBox(-1.5F, 0.0F, -2.0F, 3F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, -2.0F, -2.0F, 0.31869712141416456F, 0.0F, 0.0F));
        var part27 = root.addOrReplaceChild("shell_left_main1a", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(0.0F, -2.0F, -3.0F, 2F, 2F, 6F),
                PartPose.offsetAndRotation(0.5F, 24.0F, 0.0F, 0.0F, 0.0F, 0.136659280431156F));
        part27.addOrReplaceChild("shell_left_side_f1a", CubeListBuilder.create()
                .texOffs(17, 0).mirror(false).addBox(-2.0F, -2.0F, -3.0F, 2F, 2F, 3F),
                PartPose.offsetAndRotation(2.0F, 0.0F, -3.0F, 0.0F, 0.27314402793711257F, 0.0F));
        var part16 = part27.addOrReplaceChild("shell_left_main1b", CubeListBuilder.create()
                .texOffs(0, 9).mirror(false).addBox(-2.0F, -4.0F, -3.0F, 2F, 4F, 6F),
                PartPose.offsetAndRotation(2.0F, -2.0F, 0.0F, 0.0F, 0.0F, -0.27314402793711257F));
        var part1 = part16.addOrReplaceChild("shell_left_side_b1b", CubeListBuilder.create()
                .texOffs(28, 6).mirror(false).addBox(-2.0F, -4.0F, 0.0F, 2F, 4F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.0F, -0.27314402793711257F, 0.0F));
        var part15 = part1.addOrReplaceChild("mantle_left_sideb1a", CubeListBuilder.create()
                .texOffs(19, 40).mirror(false).addBox(0.0F, 0.0F, 0.0F, 1F, 0F, 3F),
                PartPose.offsetAndRotation(-2.0F, -4.0F, 0.0F, 0.0F, 0.0F, -0.31869712141416456F));
        var part43 = part15.addOrReplaceChild("mantle_left_sideb1b", CubeListBuilder.create()
                .texOffs(22, 40).mirror(false).addBox(0.0F, 0.0F, 0.0F, 1F, 0F, 3F),
                PartPose.offsetAndRotation(1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.40980330836826856F));
        part43.addOrReplaceChild("mantle_left_sideb1c", CubeListBuilder.create()
                .texOffs(25, 40).mirror(false).addBox(0.0F, 0.0F, 0.0F, 2F, 0F, 3F),
                PartPose.offsetAndRotation(1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0471975511965976F));
        var part23 = part1.addOrReplaceChild("thorn_left2a", CubeListBuilder.create()
                .texOffs(48, 0).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, -1.0F, 0.0F, 0.0F, 0.0F, -0.36425021489121656F));
        part23.addOrReplaceChild("thorn_left2b", CubeListBuilder.create()
                .texOffs(48, 5).mirror(false).addBox(0.0F, 0.0F, 0.0F, 1F, 1F, 2F),
                PartPose.offsetAndRotation(-1.0F, 1.0F, 1.0F, 0.091106186954104F, 0.0F, 0.0F));
        var part6 = part16.addOrReplaceChild("mantle_left_main1a", CubeListBuilder.create()
                .texOffs(-6, 40).mirror(false).addBox(0.0F, 0.0F, -3.0F, 1F, 0F, 6F),
                PartPose.offsetAndRotation(-2.0F, -4.0F, 0.0F, 0.0F, 0.0F, -0.31869712141416456F));
        var part24 = part6.addOrReplaceChild("mantle_left_main1b", CubeListBuilder.create()
                .texOffs(-3, 40).mirror(false).addBox(0.0F, 0.0F, -3.0F, 1F, 0F, 6F),
                PartPose.offsetAndRotation(1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.40980330836826856F));
        part24.addOrReplaceChild("mantle_left_main1c", CubeListBuilder.create()
                .texOffs(0, 40).mirror(false).addBox(0.0F, 0.0F, -3.0F, 2F, 0F, 6F),
                PartPose.offsetAndRotation(1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0471975511965976F));
        var part13 = part16.addOrReplaceChild("thorn_left3a", CubeListBuilder.create()
                .texOffs(33, 9).mirror(false).addBox(-1.0F, 0.0F, -3.0F, 1F, 1F, 6F),
                PartPose.offsetAndRotation(0.0F, -3.0F, 0.0F, 0.0F, 0.0F, -0.36425021489121656F));
        part13.addOrReplaceChild("thorn_left3c", CubeListBuilder.create()
                .texOffs(49, 9).mirror(false).addBox(0.0F, 0.0F, 0.0F, 1F, 1F, 2F),
                PartPose.offsetAndRotation(-1.0F, 1.0F, 1.0F, 0.091106186954104F, 0.0F, 0.0F));
        part13.addOrReplaceChild("thorn_left3b", CubeListBuilder.create()
                .texOffs(42, 9).mirror(false).addBox(0.0F, 0.0F, -2.0F, 1F, 1F, 2F),
                PartPose.offsetAndRotation(-1.0F, 1.0F, -1.0F, -0.091106186954104F, 0.0F, 0.0F));
        var part32 = part16.addOrReplaceChild("shell_left_side_f1b", CubeListBuilder.create()
                .texOffs(17, 6).mirror(false).addBox(-2.0F, -4.0F, -3.0F, 2F, 4F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, 0.0F, 0.27314402793711257F, 0.0F));
        var part31 = part32.addOrReplaceChild("mantle_left_sidef1a", CubeListBuilder.create()
                .texOffs(8, 40).mirror(false).addBox(0.0F, 0.0F, -3.0F, 1F, 0F, 3F),
                PartPose.offsetAndRotation(-2.0F, -4.0F, 0.0F, 0.0F, 0.0F, -0.31869712141416456F));
        var part22 = part31.addOrReplaceChild("mantle_left_sidef1b", CubeListBuilder.create()
                .texOffs(11, 40).mirror(false).addBox(0.0F, 0.0F, -3.0F, 1F, 0F, 3F),
                PartPose.offsetAndRotation(1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.40980330836826856F));
        part22.addOrReplaceChild("mantle_left_sidef1c", CubeListBuilder.create()
                .texOffs(14, 40).mirror(false).addBox(0.0F, 0.0F, -3.0F, 2F, 0F, 3F),
                PartPose.offsetAndRotation(1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0471975511965976F));
        var part34 = part32.addOrReplaceChild("thorn_left1a", CubeListBuilder.create()
                .texOffs(39, 0).mirror(false).addBox(-1.0F, 0.0F, -3.0F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, -1.0F, 0.0F, 0.0F, 0.0F, -0.36425021489121656F));
        part34.addOrReplaceChild("thorn_left1b", CubeListBuilder.create()
                .texOffs(39, 5).mirror(false).addBox(0.0F, 0.0F, -2.0F, 1F, 1F, 2F),
                PartPose.offsetAndRotation(-1.0F, 1.0F, -1.0F, -0.091106186954104F, 0.0F, 0.0F));
        part27.addOrReplaceChild("shell_left_side_b1a", CubeListBuilder.create()
                .texOffs(28, 0).mirror(false).addBox(-2.0F, -2.0F, 0.0F, 2F, 2F, 3F),
                PartPose.offsetAndRotation(2.0F, 0.0F, 3.0F, 0.0F, -0.27314402793711257F, 0.0F));
        var part45 = root.addOrReplaceChild("shell_right_main1a", CubeListBuilder.create()
                .texOffs(0, 20).mirror(false).addBox(-2.0F, -2.0F, -3.0F, 2F, 2F, 6F),
                PartPose.offsetAndRotation(-0.5F, 24.0F, 0.0F, 0.0F, 0.0F, -0.136659280431156F));
        var part18 = part45.addOrReplaceChild("shell_right_main1b", CubeListBuilder.create()
                .texOffs(0, 29).mirror(false).addBox(0.0F, -4.0F, -3.0F, 2F, 4F, 6F),
                PartPose.offsetAndRotation(-2.0F, -2.0F, 0.0F, 0.0F, 0.0F, 0.27314402793711257F));
        var part3 = part18.addOrReplaceChild("shell_right_side_f1b", CubeListBuilder.create()
                .texOffs(17, 26).mirror(false).addBox(0.0F, -4.0F, -3.0F, 2F, 4F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, 0.0F, -0.27314402793711257F, 0.0F));
        var part14 = part3.addOrReplaceChild("thorn_right1a", CubeListBuilder.create()
                .texOffs(39, 20).mirror(false).addBox(0.0F, 0.0F, -3.0F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, -1.0F, 0.0F, 0.0F, 0.0F, 0.36425021489121656F));
        part14.addOrReplaceChild("thorn_right1b", CubeListBuilder.create()
                .texOffs(39, 25).mirror(false).addBox(-1.0F, 0.0F, -2.0F, 1F, 1F, 2F),
                PartPose.offsetAndRotation(1.0F, 1.0F, -1.0F, -0.091106186954104F, 0.0F, 0.0F));
        var part19 = part3.addOrReplaceChild("mantle_right_sidef1a", CubeListBuilder.create()
                .texOffs(8, 47).mirror(false).addBox(-1.0F, 0.0F, -3.0F, 1F, 0F, 3F),
                PartPose.offsetAndRotation(2.0F, -4.0F, 0.0F, 0.0F, 0.0F, 0.31869712141416456F));
        var part12 = part19.addOrReplaceChild("mantle_left_sidef1b_1", CubeListBuilder.create()
                .texOffs(11, 47).mirror(false).addBox(-1.0F, 0.0F, -3.0F, 1F, 0F, 3F),
                PartPose.offsetAndRotation(-1.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.40980330836826856F));
        part12.addOrReplaceChild("mantle_right_sidef1c", CubeListBuilder.create()
                .texOffs(14, 47).mirror(false).addBox(-2.0F, 0.0F, -3.0F, 2F, 0F, 3F),
                PartPose.offsetAndRotation(-1.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.0471975511965976F));
        var part11 = part18.addOrReplaceChild("thorn_right3a", CubeListBuilder.create()
                .texOffs(33, 29).mirror(false).addBox(0.0F, 0.0F, -3.0F, 1F, 1F, 6F),
                PartPose.offsetAndRotation(0.0F, -3.0F, 0.0F, 0.0F, 0.0F, 0.36425021489121656F));
        part11.addOrReplaceChild("thorn_right3b", CubeListBuilder.create()
                .texOffs(42, 29).mirror(false).addBox(-1.0F, 0.0F, -2.0F, 1F, 1F, 2F),
                PartPose.offsetAndRotation(1.0F, 1.0F, -1.0F, -0.091106186954104F, 0.0F, 0.0F));
        part11.addOrReplaceChild("thorn_right3c", CubeListBuilder.create()
                .texOffs(49, 29).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 1F, 1F, 2F),
                PartPose.offsetAndRotation(1.0F, 1.0F, 1.0F, 0.091106186954104F, 0.0F, 0.0F));
        var part39 = part18.addOrReplaceChild("shell_right_side_b1b", CubeListBuilder.create()
                .texOffs(28, 26).mirror(false).addBox(0.0F, -4.0F, 0.0F, 2F, 4F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.0F, 0.27314402793711257F, 0.0F));
        var part35 = part39.addOrReplaceChild("thorn_right2a", CubeListBuilder.create()
                .texOffs(48, 20).mirror(false).addBox(0.0F, 0.0F, 0.0F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, -1.0F, 0.0F, 0.0F, 0.0F, 0.36425021489121656F));
        part35.addOrReplaceChild("thorn_right2b", CubeListBuilder.create()
                .texOffs(48, 25).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 1F, 1F, 2F),
                PartPose.offsetAndRotation(1.0F, 1.0F, 1.0F, 0.091106186954104F, 0.0F, 0.0F));
        var part42 = part39.addOrReplaceChild("mantle_right_sideb1a", CubeListBuilder.create()
                .texOffs(19, 47).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 1F, 0F, 3F),
                PartPose.offsetAndRotation(2.0F, -4.0F, 0.0F, 0.0F, 0.0F, 0.31869712141416456F));
        var part5 = part42.addOrReplaceChild("mantle_right_sideb1b", CubeListBuilder.create()
                .texOffs(22, 47).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 1F, 0F, 3F),
                PartPose.offsetAndRotation(-1.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.40980330836826856F));
        part5.addOrReplaceChild("mantle_right_sideb1c", CubeListBuilder.create()
                .texOffs(25, 47).mirror(false).addBox(-2.0F, 0.0F, 0.0F, 2F, 0F, 3F),
                PartPose.offsetAndRotation(-1.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.0471975511965976F));
        var part40 = part18.addOrReplaceChild("mantle_right_main1a", CubeListBuilder.create()
                .texOffs(-6, 47).mirror(false).addBox(-1.0F, 0.0F, -3.0F, 1F, 0F, 6F),
                PartPose.offsetAndRotation(2.0F, -4.0F, 0.0F, 0.0F, 0.0F, 0.31869712141416456F));
        var part47 = part40.addOrReplaceChild("mantle_right_main1b", CubeListBuilder.create()
                .texOffs(-3, 47).mirror(false).addBox(-1.0F, 0.0F, -3.0F, 1F, 0F, 6F),
                PartPose.offsetAndRotation(-1.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.40980330836826856F));
        part47.addOrReplaceChild("mantle_right_main1c", CubeListBuilder.create()
                .texOffs(0, 47).mirror(false).addBox(-2.0F, 0.0F, -3.0F, 2F, 0F, 6F),
                PartPose.offsetAndRotation(-1.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.0471975511965976F));
        part45.addOrReplaceChild("shell_right_side_b1a", CubeListBuilder.create()
                .texOffs(28, 20).mirror(false).addBox(0.0F, -2.0F, 0.0F, 2F, 2F, 3F),
                PartPose.offsetAndRotation(-2.0F, 0.0F, 3.0F, 0.0F, 0.27314402793711257F, 0.0F));
        part45.addOrReplaceChild("shell_right_side_f1a", CubeListBuilder.create()
                .texOffs(17, 20).mirror(false).addBox(0.0F, -2.0F, -3.0F, 2F, 2F, 3F),
                PartPose.offsetAndRotation(-2.0F, 0.0F, -3.0F, 0.0F, -0.27314402793711257F, 0.0F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(T entity, float swing, float speed, float age, float yaw, float pitch) {
    }
}
