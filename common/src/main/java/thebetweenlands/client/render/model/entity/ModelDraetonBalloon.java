package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelDraetonBalloon<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelDraetonBalloon(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part46 = root.addOrReplaceChild("balloon_mainrotation", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 0F, 0F),
                PartPose.offsetAndRotation(0.0F, -22.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part6 = part46.addOrReplaceChild("base_main", CubeListBuilder.create()
                .texOffs(0, 190).mirror(false).addBox(-4.0F, 0.0F, -5.0F, 8F, 2F, 10F),
                PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part6.addOrReplaceChild("rope_front_left1", CubeListBuilder.create()
                .texOffs(48, 203).mirror(false).addBox(0.0F, -16.0F, -1.0F, 1F, 16F, 1F),
                PartPose.offsetAndRotation(3.0F, 0.0F, -4.0F, 1.2292353921796064F, -1.0471975511965976F, 0.0F));
        part6.addOrReplaceChild("rope_back_right1", CubeListBuilder.create()
                .texOffs(43, 203).mirror(false).addBox(-1.0F, -16.0F, 0.0F, 1F, 16F, 1F),
                PartPose.offsetAndRotation(-3.0F, 0.0F, 4.0F, -1.2292353921796064F, -1.0471975511965976F, 0.0F));
        var part23 = part6.addOrReplaceChild("base_edge1a", CubeListBuilder.create()
                .texOffs(37, 190).mirror(false).addBox(-4.01F, -2.0F, 0.0F, 8F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 2.0F, 5.0F, 0.27314402793711257F, 0.0F, 0.0F));
        part23.addOrReplaceChild("base_edge1b", CubeListBuilder.create()
                .texOffs(37, 195).mirror(false).addBox(-3.0F, -2.0F, 0.0F, 6F, 2F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.0F));
        part6.addOrReplaceChild("rope_front_right1", CubeListBuilder.create()
                .texOffs(53, 203).mirror(false).addBox(-1.0F, -16.0F, -1.0F, 1F, 16F, 1F),
                PartPose.offsetAndRotation(-3.0F, 0.0F, -4.0F, 1.2292353921796064F, 1.0471975511965976F, 0.0F));
        var part30 = part6.addOrReplaceChild("burner_main", CubeListBuilder.create()
                .texOffs(17, 203).mirror(false).addBox(-2.0F, -5.0F, -3.0F, 4F, 5F, 6F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part30.addOrReplaceChild("burner_top", CubeListBuilder.create()
                .texOffs(17, 225).mirror(false).addBox(-2.0F, -2.0F, -2.0F, 4F, 2F, 4F),
                PartPose.offsetAndRotation(0.0F, -5.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part45 = part30.addOrReplaceChild("burner_vialconnection1", CubeListBuilder.create()
                .texOffs(17, 215).mirror(false).addBox(0.0F, 0.0F, -1.0F, 3F, 2F, 2F),
                PartPose.offsetAndRotation(2.0F, -3.0F, -2.0F, 0.0F, 0.0F, 0.0F));
        part45.addOrReplaceChild("burner_vialconnection2", CubeListBuilder.create()
                .texOffs(17, 220).mirror(false).addBox(0.0F, 0.01F, 0.0F, 3F, 2F, 2F),
                PartPose.offsetAndRotation(3.0F, 0.0F, -1.0F, 0.0F, -0.27314402793711257F, 0.0F));
        var part44 = part6.addOrReplaceChild("vialholder_main", CubeListBuilder.create()
                .texOffs(79, 190).mirror(false).addBox(0.0F, 0.0F, -2.0F, 1F, 1F, 4F),
                PartPose.offsetAndRotation(4.0F, 0.0F, -1.5F, 0.0F, 0.0F, 0.0F));
        part44.addOrReplaceChild("vialholder1", CubeListBuilder.create()
                .texOffs(79, 196).mirror(false).addBox(0.0F, 0.0F, 0.0F, 3F, 1F, 1F),
                PartPose.offsetAndRotation(1.0F, 0.0F, 1.0F, 0.0F, 0.0F, 0.0F));
        var part39 = part44.addOrReplaceChild("vial_base", CubeListBuilder.create()
                .texOffs(0, 203).mirror(false).addBox(-1.0F, -1.0F, -1.0F, 2F, 1F, 2F),
                PartPose.offsetAndRotation(2.5F, 1.0F, 0.0F, 0.0F, 0.136659280431156F, 0.0F));
        part39.addOrReplaceChild("vial_bottom", CubeListBuilder.create()
                .texOffs(0, 207).mirror(false).addBox(-2.0F, 0.0F, -2.0F, 4F, 4F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part39.addOrReplaceChild("vial_top", CubeListBuilder.create()
                .texOffs(0, 216).mirror(false).addBox(-1.5F, -1.0F, -1.5F, 3F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, -1.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part44.addOrReplaceChild("vialholder2", CubeListBuilder.create()
                .texOffs(79, 199).mirror(false).addBox(0.0F, 0.0F, -1.0F, 3F, 1F, 1F),
                PartPose.offsetAndRotation(1.0F, 0.0F, -1.0F, 0.0F, 0.0F, 0.0F));
        var part51 = part6.addOrReplaceChild("base_edge2a", CubeListBuilder.create()
                .texOffs(58, 190).mirror(false).addBox(-4.01F, -2.0F, -2.0F, 8F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 2.0F, -5.0F, -0.31869712141416456F, 0.0F, 0.0F));
        part51.addOrReplaceChild("base_edge2b", CubeListBuilder.create()
                .texOffs(58, 195).mirror(false).addBox(-3.0F, -2.0F, -1.0F, 6F, 2F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, 0.0F, 0.0F, 0.0F));
        part6.addOrReplaceChild("rope_back_left1", CubeListBuilder.create()
                .texOffs(38, 203).mirror(false).addBox(0.0F, -16.0F, 0.0F, 1F, 16F, 1F),
                PartPose.offsetAndRotation(3.0F, 0.0F, 4.0F, -1.2292353921796064F, 1.0471975511965976F, 0.0F));
        part46.addOrReplaceChild("bonemidr", CubeListBuilder.create()
                .texOffs(34, 128).mirror(false).addBox(-2.0F, -1.0F, -2.0F, 2F, 1F, 4F),
                PartPose.offsetAndRotation(-4.0F, -16.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part24 = part46.addOrReplaceChild("balloon_main1", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-9.0F, 0.0F, 0.0F, 18F, 16F, 20F),
                PartPose.offsetAndRotation(0.0F, -16.0F, 0.0F, -0.045553093477052F, 0.0F, 0.0F));
        part24.addOrReplaceChild("bone1", CubeListBuilder.create()
                .texOffs(0, 122).mirror(false).addBox(-3.0F, -1.0F, 0.0F, 6F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 14.0F, -0.045553093477052F, 0.0F, 0.0F));
        var part25 = part24.addOrReplaceChild("supportbeam_back1m", CubeListBuilder.create()
                .texOffs(200, 0).mirror(false).addBox(-12.0F, 0.0F, -1.0F, 24F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 17.0F, 12.0F, 0.0F, 0.0F, 0.0F));
        var part68 = part25.addOrReplaceChild("supportbeam_back1r", CubeListBuilder.create()
                .texOffs(0, 4).mirror(false).addBox(-7.0F, 0.0F, -1.0F, 7F, 2F, 2F),
                PartPose.offsetAndRotation(-12.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.22759093446006054F));
        part68.addOrReplaceChild("ropeconnection_b1r", CubeListBuilder.create()
                .texOffs(86, 3).mirror(false).addBox(-1.0F, -1.5F, -1.5F, 2F, 3F, 3F),
                PartPose.offsetAndRotation(-5.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part70 = part25.addOrReplaceChild("supportbeam_back1l", CubeListBuilder.create()
                .texOffs(132, 4).mirror(false).addBox(0.0F, 0.0F, -1.0F, 7F, 2F, 2F),
                PartPose.offsetAndRotation(12.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.22759093446006054F));
        part70.addOrReplaceChild("ropeconnection_b1l", CubeListBuilder.create()
                .texOffs(147, 6).mirror(false).addBox(-1.0F, -1.5F, -1.5F, 2F, 3F, 3F),
                PartPose.offsetAndRotation(5.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part37 = part24.addOrReplaceChild("balloon_main3", CubeListBuilder.create()
                .texOffs(152, 0).mirror(false).addBox(-9.0F, 0.0F, 0.0F, 18F, 16F, 12F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 20.0F, -0.091106186954104F, 0.0F, 0.0F));
        var part4 = part37.addOrReplaceChild("balloon_side3l", CubeListBuilder.create()
                .texOffs(44, 36).mirror(false).addBox(0.0F, 0.0F, 0.0F, 10F, 16F, 12F),
                PartPose.offsetAndRotation(9.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.136659280431156F));
        part4.addOrReplaceChild("skin3l", CubeListBuilder.create()
                .texOffs(82, 149).mirror(false).addBox(0.01F, 0.0F, 0.0F, 0F, 20F, 12F),
                PartPose.offsetAndRotation(10.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.091106186954104F));
        var part19 = part37.addOrReplaceChild("supportbeam_back2m", CubeListBuilder.create()
                .texOffs(200, 4).mirror(false).addBox(-12.0F, 0.0F, -1.0F, 24F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 17.0F, 7.0F, 0.0F, 0.0F, 0.0F));
        var part10 = part19.addOrReplaceChild("supportbeam_back2r", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-7.0F, 0.0F, -1.0F, 7F, 2F, 2F),
                PartPose.offsetAndRotation(-12.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.22759093446006054F));
        part10.addOrReplaceChild("ropeconnection_b2r", CubeListBuilder.create()
                .texOffs(79, 0).mirror(false).addBox(-1.0F, -1.5F, -1.5F, 2F, 3F, 3F),
                PartPose.offsetAndRotation(-5.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part21 = part19.addOrReplaceChild("supportbeam_back2l", CubeListBuilder.create()
                .texOffs(132, 0).mirror(false).addBox(0.0F, 0.0F, -1.0F, 7F, 2F, 2F),
                PartPose.offsetAndRotation(12.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.22759093446006054F));
        part21.addOrReplaceChild("ropeconnection_b2l", CubeListBuilder.create()
                .texOffs(150, 0).mirror(false).addBox(-1.0F, -1.5F, -1.5F, 2F, 3F, 3F),
                PartPose.offsetAndRotation(5.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part41 = part37.addOrReplaceChild("balloon_side3r", CubeListBuilder.create()
                .texOffs(0, 36).mirror(false).addBox(-10.0F, 0.0F, 0.0F, 10F, 16F, 12F),
                PartPose.offsetAndRotation(-9.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.136659280431156F));
        part41.addOrReplaceChild("skin3r", CubeListBuilder.create()
                .texOffs(82, 128).mirror(false).addBox(-0.01F, 0.0F, 0.0F, 0F, 20F, 12F),
                PartPose.offsetAndRotation(-10.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.091106186954104F));
        var part49 = part37.addOrReplaceChild("balloon_back", CubeListBuilder.create()
                .texOffs(192, 44).mirror(false).addBox(-9.0F, 0.0F, 0.02F, 18F, 16F, 8F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 12.0F, -0.18203784098300857F, 0.0F, 0.0F));
        part49.addOrReplaceChild("balloon_back_r", CubeListBuilder.create()
                .texOffs(88, 36).mirror(false).addBox(-4.0F, 0.0F, 0.0F, 4F, 16F, 8F),
                PartPose.offsetAndRotation(-9.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.136659280431156F));
        part49.addOrReplaceChild("balloon_back_l", CubeListBuilder.create()
                .texOffs(104, 52).mirror(false).addBox(0.0F, 0.0F, 0.0F, 4F, 16F, 8F),
                PartPose.offsetAndRotation(9.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.136659280431156F));
        part37.addOrReplaceChild("bone3", CubeListBuilder.create()
                .texOffs(19, 122).mirror(false).addBox(-2.0F, -1.0F, 0.0F, 4F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 6.0F, -0.045553093477052F, 0.0F, 0.0F));
        var part52 = part24.addOrReplaceChild("balloon_side1l", CubeListBuilder.create()
                .texOffs(132, 28).mirror(false).addBox(0.0F, 0.0F, 0.0F, 10F, 16F, 20F),
                PartPose.offsetAndRotation(9.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.136659280431156F));
        part52.addOrReplaceChild("skin1l", CubeListBuilder.create()
                .texOffs(0, 149).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 20F, 20F),
                PartPose.offsetAndRotation(10.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.091106186954104F));
        var part73 = part24.addOrReplaceChild("balloon_side1r", CubeListBuilder.create()
                .texOffs(192, 8).mirror(false).addBox(-10.0F, 0.0F, 0.0F, 10F, 16F, 20F),
                PartPose.offsetAndRotation(-9.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.136659280431156F));
        part73.addOrReplaceChild("skin1r", CubeListBuilder.create()
                .texOffs(0, 128).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 20F, 20F),
                PartPose.offsetAndRotation(-10.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.091106186954104F));
        var part38 = part46.addOrReplaceChild("heatvent1", CubeListBuilder.create()
                .texOffs(56, 0).mirror(false).addBox(-4.0F, -2.0F, 0.0F, 8F, 2F, 7F),
                PartPose.offsetAndRotation(0.0F, -15.5F, -4.0F, 0.0F, 0.0F, 0.0F));
        part38.addOrReplaceChild("heatvent2", CubeListBuilder.create()
                .texOffs(232, 12).mirror(false).addBox(-3.0F, 0.0F, 0.0F, 6F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, -2.0F, 7.0F, -0.091106186954104F, 0.0F, 0.0F));
        part46.addOrReplaceChild("bonemidl", CubeListBuilder.create()
                .texOffs(34, 122).mirror(false).addBox(0.0F, -1.0F, -2.0F, 2F, 1F, 4F),
                PartPose.offsetAndRotation(4.0F, -16.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part69 = part46.addOrReplaceChild("balloon_main2", CubeListBuilder.create()
                .texOffs(76, 0).mirror(false).addBox(-9.0F, 0.0F, -20.0F, 18F, 16F, 20F),
                PartPose.offsetAndRotation(0.0F, -16.0F, 0.0F, 0.045553093477052F, 0.0F, 0.0F));
        var part9 = part69.addOrReplaceChild("balloon_main4", CubeListBuilder.create()
                .texOffs(0, 64).mirror(false).addBox(-9.0F, 0.0F, -12.0F, 18F, 16F, 12F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -20.0F, 0.091106186954104F, 0.0F, 0.0F));
        var part20 = part9.addOrReplaceChild("baloon_front", CubeListBuilder.create()
                .texOffs(0, 92).mirror(false).addBox(-9.0F, 0.0F, -8.015F, 18F, 16F, 8F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -12.0F, 0.18203784098300857F, 0.0F, 0.0F));
        part20.addOrReplaceChild("balloon_front_r", CubeListBuilder.create()
                .texOffs(212, 96).mirror(false).addBox(-4.0F, 0.0F, -8.0F, 4F, 16F, 8F),
                PartPose.offsetAndRotation(-9.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.136659280431156F));
        part20.addOrReplaceChild("balloon_front_l", CubeListBuilder.create()
                .texOffs(52, 100).mirror(false).addBox(0.0F, 0.0F, -8.0F, 4F, 16F, 8F),
                PartPose.offsetAndRotation(9.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.136659280431156F));
        part9.addOrReplaceChild("bone4", CubeListBuilder.create()
                .texOffs(19, 127).mirror(false).addBox(-2.0F, -1.0F, -3.0F, 4F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -6.0F, 0.045553093477052F, 0.0F, 0.0F));
        var part32 = part9.addOrReplaceChild("supportbeam_front2m", CubeListBuilder.create()
                .texOffs(160, 72).mirror(false).addBox(-12.0F, 0.0F, -1.0F, 24F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 17.0F, -7.0F, 0.0F, 0.0F, 0.0F));
        var part0 = part32.addOrReplaceChild("supportbeam_front2r", CubeListBuilder.create()
                .texOffs(0, 8).mirror(false).addBox(-7.0F, 0.0F, -1.0F, 7F, 2F, 2F),
                PartPose.offsetAndRotation(-12.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.22759093446006054F));
        part0.addOrReplaceChild("ropeconnection_f2r", CubeListBuilder.create()
                .texOffs(132, 8).mirror(false).addBox(-1.0F, -1.5F, -1.5F, 2F, 3F, 3F),
                PartPose.offsetAndRotation(-5.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part7 = part32.addOrReplaceChild("supportbeam_front2l", CubeListBuilder.create()
                .texOffs(232, 8).mirror(false).addBox(0.0F, 0.0F, -1.0F, 7F, 2F, 2F),
                PartPose.offsetAndRotation(12.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.22759093446006054F));
        part7.addOrReplaceChild("ropeconnection_f2l", CubeListBuilder.create()
                .texOffs(56, 9).mirror(false).addBox(-1.0F, -1.5F, -1.5F, 2F, 3F, 3F),
                PartPose.offsetAndRotation(5.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part48 = part9.addOrReplaceChild("balloon_side4l", CubeListBuilder.create()
                .texOffs(168, 88).mirror(false).addBox(0.0F, 0.0F, -12.0F, 10F, 16F, 12F),
                PartPose.offsetAndRotation(9.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.136659280431156F));
        part48.addOrReplaceChild("skin4l", CubeListBuilder.create()
                .texOffs(107, 149).mirror(false).addBox(0.0F, 0.0F, -12.0F, 0F, 20F, 12F),
                PartPose.offsetAndRotation(10.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.091106186954104F));
        var part65 = part9.addOrReplaceChild("balloon_side4r", CubeListBuilder.create()
                .texOffs(200, 68).mirror(false).addBox(-10.0F, 0.0F, -12.0F, 10F, 16F, 12F),
                PartPose.offsetAndRotation(-9.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.136659280431156F));
        part65.addOrReplaceChild("skin4r", CubeListBuilder.create()
                .texOffs(107, 128).mirror(false).addBox(0.0F, 0.0F, -12.0F, 0F, 20F, 12F),
                PartPose.offsetAndRotation(-10.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.091106186954104F));
        var part15 = part69.addOrReplaceChild("supportbeam_front1m", CubeListBuilder.create()
                .texOffs(160, 68).mirror(false).addBox(-12.0F, 0.0F, -1.0F, 24F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 17.0F, -12.0F, 0.0F, 0.0F, 0.0F));
        var part56 = part15.addOrReplaceChild("supportbeam_front1r", CubeListBuilder.create()
                .texOffs(66, 9).mirror(false).addBox(-7.0F, 0.0F, -1.0F, 7F, 2F, 2F),
                PartPose.offsetAndRotation(-12.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.22759093446006054F));
        part56.addOrReplaceChild("ropeconnection_f1r", CubeListBuilder.create()
                .texOffs(84, 9).mirror(false).addBox(-1.0F, -1.5F, -1.5F, 2F, 3F, 3F),
                PartPose.offsetAndRotation(-5.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part59 = part15.addOrReplaceChild("supportbeam_front1l", CubeListBuilder.create()
                .texOffs(0, 12).mirror(false).addBox(0.0F, 0.0F, -1.0F, 7F, 2F, 2F),
                PartPose.offsetAndRotation(12.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.22759093446006054F));
        part59.addOrReplaceChild("ropeconnection_f1l", CubeListBuilder.create()
                .texOffs(139, 11).mirror(false).addBox(-1.0F, -1.5F, -1.5F, 2F, 3F, 3F),
                PartPose.offsetAndRotation(5.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part47 = part69.addOrReplaceChild("balloon_side2l", CubeListBuilder.create()
                .texOffs(120, 64).mirror(false).addBox(0.0F, 0.0F, -20.0F, 10F, 16F, 20F),
                PartPose.offsetAndRotation(9.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.136659280431156F));
        part47.addOrReplaceChild("skin2l", CubeListBuilder.create()
                .texOffs(41, 149).mirror(false).addBox(0.01F, 0.0F, -20.0F, 0F, 20F, 20F),
                PartPose.offsetAndRotation(10.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.091106186954104F));
        var part60 = part69.addOrReplaceChild("balloon_side2r", CubeListBuilder.create()
                .texOffs(60, 64).mirror(false).addBox(-10.0F, 0.0F, -20.0F, 10F, 16F, 20F),
                PartPose.offsetAndRotation(-9.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.136659280431156F));
        part60.addOrReplaceChild("skin2r", CubeListBuilder.create()
                .texOffs(41, 128).mirror(false).addBox(-0.01F, 0.0F, -20.0F, 0F, 20F, 20F),
                PartPose.offsetAndRotation(-10.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.091106186954104F));
        part69.addOrReplaceChild("bone2", CubeListBuilder.create()
                .texOffs(0, 128).mirror(false).addBox(-3.0F, -1.0F, -3.0F, 6F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -14.0F, 0.045553093477052F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 256, 265);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(T entity, float swing, float speed, float age, float yaw, float pitch) {
    }
}
