package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelCryptCrawler<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelCryptCrawler(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part4 = root.addOrReplaceChild("body_main_0", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-4.0F, 0.0F, -8.0F, 8F, 6F, 8F),
                PartPose.offsetAndRotation(0.0F, 12.0F, 0.0F, 0.091106186954104F, 0.0F, 0.0F));
        var part0 = part4.addOrReplaceChild("leg_front_right1_0", CubeListBuilder.create()
                .texOffs(48, 27).mirror(false).addBox(-1.0F, -1.0F, -1.0F, 2F, 6F, 3F),
                PartPose.offsetAndRotation(-4.0F, 2.0F, -6.0F, 0.27314402793711257F, 0.0F, 0.136659280431156F));
        var part22 = part0.addOrReplaceChild("leg_front_right2_0", CubeListBuilder.create()
                .texOffs(48, 37).mirror(false).addBox(-0.99F, 0.0F, -2.0F, 2F, 6F, 2F),
                PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, -0.5918411493512771F, 0.0F, 0.0F));
        part22.addOrReplaceChild("leg_front_right3_0", CubeListBuilder.create()
                .texOffs(48, 46).mirror(false).addBox(-0.98F, -2.0F, -3.0F, 2F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.5918411493512771F, 0.0F, 0.0F));
        var part11 = part4.addOrReplaceChild("body_lower_0", CubeListBuilder.create()
                .texOffs(0, 15).mirror(false).addBox(-4.01F, 0.0F, 0.0F, 8F, 6F, 8F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.22759093446006054F, 0.0F, 0.0F));
        part11.addOrReplaceChild("tinyurn1_0", CubeListBuilder.create()
                .texOffs(80, 0).mirror(false).addBox(-1.0F, 0.0F, -2.0F, 2F, 3F, 2F),
                PartPose.offsetAndRotation(2.0F, 6.0F, 3.0F, 0.136659280431156F, 0.0F, 0.0F));
        var part3 = part11.addOrReplaceChild("leg_back_right1_0", CubeListBuilder.create()
                .texOffs(48, 0).mirror(false).addBox(-1.0F, 0.0F, -3.0F, 3F, 7F, 4F),
                PartPose.offsetAndRotation(-4.0F, 0.0F, 7.0F, 0.27314402793711257F, 0.18203784098300857F, 0.0F));
        var part10 = part3.addOrReplaceChild("leg_back_right2_0", CubeListBuilder.create()
                .texOffs(48, 12).mirror(false).addBox(-0.99F, 0.0F, -2.0F, 2F, 6F, 2F),
                PartPose.offsetAndRotation(0.0F, 7.0F, 1.0F, -0.7740535232594852F, 0.0F, 0.0F));
        part10.addOrReplaceChild("leg_back_right3_0", CubeListBuilder.create()
                .texOffs(48, 21).mirror(false).addBox(-0.98F, -2.0F, -3.0F, 2F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.8651597102135892F, 0.0F, 0.0F));
        part11.addOrReplaceChild("tinyurn2_0", CubeListBuilder.create()
                .texOffs(80, 6).mirror(false).addBox(-1.0F, 0.0F, -2.0F, 2F, 4F, 2F),
                PartPose.offsetAndRotation(-1.0F, 6.0F, 3.0F, 0.136659280431156F, 0.0F, 0.0F));
        part11.addOrReplaceChild("tinyurn3_0", CubeListBuilder.create()
                .texOffs(80, 13).mirror(false).addBox(-1.3F, 0.0F, -2.0F, 2F, 3F, 2F),
                PartPose.offsetAndRotation(-4.0F, 4.0F, 3.0F, 0.136659280431156F, 0.0F, 0.045553093477052F));
        var part18 = part11.addOrReplaceChild("tail1_0", CubeListBuilder.create()
                .texOffs(64, 0).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 2F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 8.0F, -0.40980330836826856F, 0.0F, 0.0F));
        var part25 = part18.addOrReplaceChild("tail2_0", CubeListBuilder.create()
                .texOffs(64, 6).mirror(false).addBox(-1.01F, 0.0F, 0.0F, 2F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, -0.22759093446006054F, 0.0F, 0.0F));
        var part16 = part25.addOrReplaceChild("tail3_0", CubeListBuilder.create()
                .texOffs(64, 12).mirror(false).addBox(-1.01F, 0.0F, 0.0F, 2F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, -0.22759093446006054F, 0.0F, 0.0F));
        part16.addOrReplaceChild("tail4_0", CubeListBuilder.create()
                .texOffs(64, 18).mirror(false).addBox(-1.01F, -2.0F, 0.0F, 2F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 2.0F, 3.0F, 0.22759093446006054F, 0.0F, 0.0F));
        var part27 = part11.addOrReplaceChild("leg_back_left1_0", CubeListBuilder.create()
                .texOffs(33, 0).mirror(false).addBox(-2.0F, 0.0F, -3.0F, 3F, 7F, 4F),
                PartPose.offsetAndRotation(4.0F, 0.0F, 7.0F, 0.27314402793711257F, -0.18203784098300857F, 0.0F));
        var part26 = part27.addOrReplaceChild("leg_back_left2_0", CubeListBuilder.create()
                .texOffs(33, 12).mirror(false).addBox(-1.01F, 0.0F, -2.0F, 2F, 6F, 2F),
                PartPose.offsetAndRotation(0.0F, 7.0F, 1.0F, -0.7740535232594852F, 0.0F, 0.0F));
        part26.addOrReplaceChild("leg_back_left3_0", CubeListBuilder.create()
                .texOffs(33, 21).mirror(false).addBox(-1.02F, -2.0F, -3.0F, 2F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.8651597102135892F, 0.0F, 0.0F));
        var part23 = part4.addOrReplaceChild("neck_0", CubeListBuilder.create()
                .texOffs(0, 30).mirror(false).addBox(-3.01F, 0.0F, -3.0F, 6F, 5F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -8.0F, 0.27314402793711257F, 0.0F, 0.0F));
        var part15 = part23.addOrReplaceChild("head1_0", CubeListBuilder.create()
                .texOffs(0, 39).mirror(false).addBox(-3.0F, 0.0F, -4.0F, 6F, 5F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, 0.22759093446006054F, 0.0F, 0.0F));
        var part5 = part15.addOrReplaceChild("lowerjaw_0", CubeListBuilder.create()
                .texOffs(22, 55).mirror(false).addBox(-2.0F, 0.0F, -3.0F, 4F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.0F, -3.8F, -0.091106186954104F, 0.0F, 0.0F));
        part5.addOrReplaceChild("teethlower_0", CubeListBuilder.create()
                .texOffs(22, 60).mirror(false).addBox(-1.0F, -2.0F, 0.0F, 2F, 2F, 0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, -0.36425021489121656F, 0.0F, 0.0F));
        part15.addOrReplaceChild("ear_right_0", CubeListBuilder.create()
                .texOffs(26, 43).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 2F, 2F, 0F),
                PartPose.offsetAndRotation(-3.0F, 0.0F, 0.0F, -0.091106186954104F, 0.5462880558742251F, 0.136659280431156F));
        var part21 = part15.addOrReplaceChild("snout_0", CubeListBuilder.create()
                .texOffs(0, 49).mirror(false).addBox(-2.0F, 0.0F, -3.0F, 4F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -4.0F, 0.045553093477052F, 0.0F, 0.0F));
        part21.addOrReplaceChild("teeth_upper1_0", CubeListBuilder.create()
                .texOffs(27, 60).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 1F, 4F, 0F),
                PartPose.offsetAndRotation(0.0F, 1.0F, -3.0F, -0.136659280431156F, 0.045553093477052F, 0.0F));
        part21.addOrReplaceChild("cheeckybreeky_right_0", CubeListBuilder.create()
                .texOffs(11, 55).mirror(false).addBox(0.0F, 0.0F, 0.01F, 2F, 4F, 3F),
                PartPose.offsetAndRotation(-2.0F, 0.0F, -3.0F, 0.0F, 0.0F, 0.091106186954104F));
        part21.addOrReplaceChild("cheekybreeky_left_0", CubeListBuilder.create()
                .texOffs(0, 55).mirror(false).addBox(-2.0F, 0.0F, 0.01F, 2F, 4F, 3F),
                PartPose.offsetAndRotation(2.0F, 0.0F, -3.0F, 0.0F, 0.0F, -0.091106186954104F));
        part21.addOrReplaceChild("teeth_upper2_0", CubeListBuilder.create()
                .texOffs(30, 60).mirror(false).addBox(0.0F, 0.0F, 0.0F, 1F, 4F, 0F),
                PartPose.offsetAndRotation(0.0F, 1.0F, -3.0F, -0.136659280431156F, -0.045553093477052F, 0.0F));
        part15.addOrReplaceChild("ear_left_0", CubeListBuilder.create()
                .texOffs(21, 43).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 2F, 2F, 0F),
                PartPose.offsetAndRotation(3.0F, 0.0F, 0.0F, -0.091106186954104F, -0.5462880558742251F, -0.136659280431156F));
        var part24 = part4.addOrReplaceChild("leg_front_left1_0", CubeListBuilder.create()
                .texOffs(33, 27).mirror(false).addBox(-1.0F, -1.0F, -1.0F, 2F, 6F, 3F),
                PartPose.offsetAndRotation(4.0F, 2.0F, -6.0F, 0.27314402793711257F, 0.0F, -0.136659280431156F));
        var part2 = part24.addOrReplaceChild("leg_front_left2_0", CubeListBuilder.create()
                .texOffs(33, 37).mirror(false).addBox(-1.01F, 0.0F, -2.0F, 2F, 6F, 2F),
                PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, -0.5918411493512771F, 0.0F, 0.0F));
        part2.addOrReplaceChild("leg_front_left3_0", CubeListBuilder.create()
                .texOffs(33, 46).mirror(false).addBox(-1.02F, -2.0F, -3.0F, 2F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.5918411493512771F, 0.0F, 0.0F));
        var part35 = root.addOrReplaceChild("body_main_1", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-4.0F, 0.0F, -8.0F, 8F, 6F, 8F),
                PartPose.offsetAndRotation(0.0F, 8.0F, 4.0F, -0.7740535232594852F, 0.0F, 0.0F));
        var part36 = part35.addOrReplaceChild("leg_front_right1_1", CubeListBuilder.create()
                .texOffs(48, 27).mirror(false).addBox(-1.0F, -1.0F, -1.0F, 2F, 6F, 3F),
                PartPose.offsetAndRotation(-4.0F, 2.0F, -6.0F, 0.9105382707654417F, -0.31869712141416456F, -0.091106186954104F));
        var part34 = part36.addOrReplaceChild("leg_front_right2_1", CubeListBuilder.create()
                .texOffs(48, 37).mirror(false).addBox(-0.99F, 0.0F, -2.0F, 2F, 6F, 2F),
                PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, -0.27314402793711257F, 0.0F, 0.0F));
        part34.addOrReplaceChild("leg_front_right3_1", CubeListBuilder.create()
                .texOffs(48, 46).mirror(false).addBox(-0.98F, -2.0F, -3.0F, 2F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 1.1838568316277536F, 0.0F, 0.0F));
        var part37 = part35.addOrReplaceChild("neck_1", CubeListBuilder.create()
                .texOffs(0, 30).mirror(false).addBox(-3.01F, 0.0F, -3.0F, 6F, 5F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -8.0F, 0.36425021489121656F, 0.0F, 0.0F));
        var part40 = part37.addOrReplaceChild("head1_1", CubeListBuilder.create()
                .texOffs(0, 39).mirror(false).addBox(-3.0F, 0.0F, -4.0F, 6F, 5F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, 0.5462880558742251F, 0.0F, 0.0F));
        var part43 = part40.addOrReplaceChild("snout_1", CubeListBuilder.create()
                .texOffs(0, 49).mirror(false).addBox(-2.0F, 0.0F, -3.0F, 4F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -4.0F, 0.045553093477052F, 0.0F, 0.0F));
        part43.addOrReplaceChild("cheeckybreeky_right_1", CubeListBuilder.create()
                .texOffs(11, 55).mirror(false).addBox(0.0F, 0.0F, 0.01F, 2F, 4F, 3F),
                PartPose.offsetAndRotation(-2.0F, 0.0F, -3.0F, 0.0F, 0.0F, 0.091106186954104F));
        part43.addOrReplaceChild("teeth_upper2_1", CubeListBuilder.create()
                .texOffs(30, 60).mirror(false).addBox(0.0F, 0.0F, 0.0F, 1F, 4F, 0F),
                PartPose.offsetAndRotation(0.0F, 1.0F, -3.0F, -0.136659280431156F, -0.045553093477052F, 0.0F));
        part43.addOrReplaceChild("teeth_upper1_1", CubeListBuilder.create()
                .texOffs(27, 60).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 1F, 4F, 0F),
                PartPose.offsetAndRotation(0.0F, 1.0F, -3.0F, -0.136659280431156F, 0.045553093477052F, 0.0F));
        part43.addOrReplaceChild("cheekybreeky_left_1", CubeListBuilder.create()
                .texOffs(0, 55).mirror(false).addBox(-2.0F, 0.0F, 0.01F, 2F, 4F, 3F),
                PartPose.offsetAndRotation(2.0F, 0.0F, -3.0F, 0.0F, 0.0F, -0.091106186954104F));
        var part50 = part40.addOrReplaceChild("lowerjaw_1", CubeListBuilder.create()
                .texOffs(22, 55).mirror(false).addBox(-2.0F, 0.0F, -3.0F, 4F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.0F, -3.8F, 0.6373942428283291F, 0.0F, 0.0F));
        part50.addOrReplaceChild("teethlower_1", CubeListBuilder.create()
                .texOffs(22, 60).mirror(false).addBox(-1.0F, -2.0F, 0.0F, 2F, 2F, 0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, -0.36425021489121656F, 0.0F, 0.0F));
        part40.addOrReplaceChild("ear_right_1", CubeListBuilder.create()
                .texOffs(26, 43).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 2F, 2F, 0F),
                PartPose.offsetAndRotation(-3.0F, 0.0F, 0.0F, -0.091106186954104F, 0.5462880558742251F, 0.136659280431156F));
        part40.addOrReplaceChild("ear_left_1", CubeListBuilder.create()
                .texOffs(21, 43).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 2F, 2F, 0F),
                PartPose.offsetAndRotation(3.0F, 0.0F, 0.0F, -0.091106186954104F, -0.5462880558742251F, -0.136659280431156F));
        var part39 = part35.addOrReplaceChild("body_lower_1", CubeListBuilder.create()
                .texOffs(0, 15).mirror(false).addBox(-4.01F, 0.0F, 0.0F, 8F, 6F, 8F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.40980330836826856F, 0.0F, 0.0F));
        var part32 = part39.addOrReplaceChild("leg_back_right1_1", CubeListBuilder.create()
                .texOffs(48, 0).mirror(false).addBox(-1.0F, -1.0F, -3.0F, 3F, 7F, 4F),
                PartPose.offsetAndRotation(-4.0F, 4.0F, 6.0F, 1.6390387005478748F, -0.045553093477052F, 0.0F));
        var part54 = part32.addOrReplaceChild("leg_back_right2_1", CubeListBuilder.create()
                .texOffs(48, 12).mirror(false).addBox(-0.99F, 0.0F, -2.0F, 2F, 6F, 2F),
                PartPose.offsetAndRotation(0.0F, 6.0F, 1.0F, -1.0927506446736497F, 0.0F, 0.0F));
        part54.addOrReplaceChild("leg_back_right3_1", CubeListBuilder.create()
                .texOffs(48, 21).mirror(false).addBox(-0.98F, -2.0F, -3.0F, 2F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.7740535232594852F, 0.0F, 0.0F));
        part39.addOrReplaceChild("tinyurn2_1", CubeListBuilder.create()
                .texOffs(80, 6).mirror(false).addBox(-1.0F, 0.0F, -2.0F, 2F, 4F, 2F),
                PartPose.offsetAndRotation(-1.0F, 6.0F, 3.0F, 1.1383037381507017F, 0.0F, 0.0F));
        var part41 = part39.addOrReplaceChild("tail1_1", CubeListBuilder.create()
                .texOffs(64, 0).mirror(false).addBox(-1.0F, -2.0F, 0.0F, 2F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 2.0F, 8.0F, 0.36425021489121656F, 0.0F, 0.0F));
        var part57 = part41.addOrReplaceChild("tail2_1", CubeListBuilder.create()
                .texOffs(64, 6).mirror(false).addBox(-1.01F, -2.0F, 0.0F, 2F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.22759093446006054F, 0.0F, 0.0F));
        var part52 = part57.addOrReplaceChild("tail3_1", CubeListBuilder.create()
                .texOffs(64, 12).mirror(false).addBox(-1.01F, -2.0F, 0.0F, 2F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.22759093446006054F, 0.0F, 0.0F));
        part52.addOrReplaceChild("tail4_1", CubeListBuilder.create()
                .texOffs(64, 18).mirror(false).addBox(-1.01F, -2.0F, 0.0F, 2F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.22759093446006054F, 0.0F, 0.0F));
        part39.addOrReplaceChild("tinyurn3_1", CubeListBuilder.create()
                .texOffs(80, 13).mirror(false).addBox(-1.3F, 0.0F, -1.0F, 2F, 3F, 2F),
                PartPose.offsetAndRotation(-4.0F, 4.0F, 3.0F, 1.1838568316277536F, -0.22759093446006054F, 0.045553093477052F));
        part39.addOrReplaceChild("tinyurn1_1", CubeListBuilder.create()
                .texOffs(80, 0).mirror(false).addBox(-1.0F, 0.0F, -2.0F, 2F, 3F, 2F),
                PartPose.offsetAndRotation(2.0F, 6.0F, 3.0F, 1.1383037381507017F, 0.0F, 0.0F));
        var part58 = part39.addOrReplaceChild("leg_back_left1_1", CubeListBuilder.create()
                .texOffs(33, 0).mirror(false).addBox(-2.0F, -1.0F, -3.0F, 3F, 7F, 4F),
                PartPose.offsetAndRotation(4.0F, 4.0F, 6.0F, 1.6390387005478748F, 0.045553093477052F, 0.0F));
        var part49 = part58.addOrReplaceChild("leg_back_left2_1", CubeListBuilder.create()
                .texOffs(33, 12).mirror(false).addBox(-1.01F, 0.0F, -2.0F, 2F, 6F, 2F),
                PartPose.offsetAndRotation(0.0F, 6.0F, 1.0F, -1.0927506446736497F, 0.0F, 0.0F));
        part49.addOrReplaceChild("leg_back_left3_1", CubeListBuilder.create()
                .texOffs(33, 21).mirror(false).addBox(-1.02F, -2.0F, -3.0F, 2F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.7740535232594852F, 0.0F, 0.0F));
        var part46 = part35.addOrReplaceChild("leg_front_left1_1", CubeListBuilder.create()
                .texOffs(33, 27).mirror(false).addBox(-1.0F, -1.0F, -1.0F, 2F, 6F, 3F),
                PartPose.offsetAndRotation(4.0F, 2.0F, -6.0F, 0.9105382707654417F, 0.31869712141416456F, 0.091106186954104F));
        var part42 = part46.addOrReplaceChild("leg_front_left2_1", CubeListBuilder.create()
                .texOffs(33, 37).mirror(false).addBox(-1.01F, 0.0F, -2.0F, 2F, 6F, 2F),
                PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, -0.27314402793711257F, 0.0F, 0.0F));
        part42.addOrReplaceChild("leg_front_left3_1", CubeListBuilder.create()
                .texOffs(33, 46).mirror(false).addBox(-1.02F, -2.0F, -3.0F, 2F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 1.1838568316277536F, 0.0F, 0.0F));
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
