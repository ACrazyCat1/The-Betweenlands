package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelDraetonCarriage<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelDraetonCarriage(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part6 = root.addOrReplaceChild("hull_mid_left_upper", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(0.0F, -6.0F, -14.0F, 2F, 6F, 28F),
                PartPose.offsetAndRotation(8.0F, 16.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part17 = part6.addOrReplaceChild("ropeconnection_left2a", CubeListBuilder.create()
                .texOffs(66, 0).mirror(false).addBox(0.0F, -1.0F, -2.0F, 2F, 1F, 4F),
                PartPose.offsetAndRotation(0.0F, -6.0F, 10.0F, 0.0F, 0.0F, 0.0F));
        var part64 = part17.addOrReplaceChild("ropeconnection_left2b", CubeListBuilder.create()
                .texOffs(104, 0).mirror(false).addBox(0.0F, -2.0F, -2.0F, 2F, 2F, 4F),
                PartPose.offsetAndRotation(0.0F, -1.0F, 0.0F, 0.0F, 0.0F, 0.18203784098300857F));
        part64.addOrReplaceChild("balloon_rope_left2", CubeListBuilder.create()
                .texOffs(116, 0).mirror(false).addBox(-1.5F, -1.5F, -1.0F, 3F, 3F, 2F),
                PartPose.offsetAndRotation(1.0F, -1.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part23 = part6.addOrReplaceChild("ropeconnection_left1a", CubeListBuilder.create()
                .texOffs(54, 0).mirror(false).addBox(0.0F, -1.0F, -2.0F, 2F, 1F, 4F),
                PartPose.offsetAndRotation(0.0F, -6.0F, -10.0F, 0.0F, 0.0F, 0.0F));
        var part40 = part23.addOrReplaceChild("ropeconnection_left1b", CubeListBuilder.create()
                .texOffs(92, 0).mirror(false).addBox(0.0F, -2.0F, -2.0F, 2F, 2F, 4F),
                PartPose.offsetAndRotation(0.0F, -1.0F, 0.0F, 0.0F, 0.0F, 0.18203784098300857F));
        part40.addOrReplaceChild("balloon_rope_left1", CubeListBuilder.create()
                .texOffs(78, 0).mirror(false).addBox(-1.5F, -1.5F, -1.0F, 3F, 3F, 2F),
                PartPose.offsetAndRotation(1.0F, -1.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part11 = root.addOrReplaceChild("stern_bottom", CubeListBuilder.create()
                .texOffs(32, 0).mirror(false).addBox(-4.0F, -2.0F, -4.0F, 8F, 2F, 6F),
                PartPose.offsetAndRotation(0.0F, 22.0F, -14.0F, -0.045553093477052F, 0.0F, 0.0F));
        part11.addOrReplaceChild("stern_lower", CubeListBuilder.create()
                .texOffs(134, 41).mirror(false).addBox(-6.0F, -8.0F, -2.0F, 12F, 8F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -4.0F, 0.0F, 0.0F, 0.0F));
        part11.addOrReplaceChild("hull_stern_right_lower", CubeListBuilder.create()
                .texOffs(92, 38).mirror(false).addBox(-2.0F, -8.0F, -2.0F, 2F, 10F, 6F),
                PartPose.offsetAndRotation(-4.0F, -2.0F, -2.0F, 0.0F, 0.0F, 0.0F));
        part11.addOrReplaceChild("hull_stern_left_lower", CubeListBuilder.create()
                .texOffs(224, 37).mirror(false).addBox(0.0F, -8.0F, -2.0F, 2F, 10F, 6F),
                PartPose.offsetAndRotation(4.0F, -2.0F, -2.0F, 0.0F, 0.0F, 0.0F));
        part11.addOrReplaceChild("stern_upper", CubeListBuilder.create()
                .texOffs(42, 45).mirror(false).addBox(-8.0F, -6.0F, -2.0F, 16F, 6F, 2F),
                PartPose.offsetAndRotation(0.0F, -8.0F, -4.0F, 0.0F, 0.0F, 0.0F));
        part11.addOrReplaceChild("hull_stern_right_upper", CubeListBuilder.create()
                .texOffs(162, 35).mirror(false).addBox(-2.0F, -6.0F, -2.0F, 2F, 6F, 6F),
                PartPose.offsetAndRotation(-6.0F, -8.0F, -2.0F, 0.0F, 0.0F, 0.0F));
        part11.addOrReplaceChild("hull_stern_left_upper", CubeListBuilder.create()
                .texOffs(108, 39).mirror(false).addBox(0.0F, -6.0F, -2.0F, 2F, 6F, 6F),
                PartPose.offsetAndRotation(6.0F, -8.0F, -2.0F, 0.0F, 0.0F, 0.0F));
        root.addOrReplaceChild("hull_mid_right_lower", CubeListBuilder.create()
                .texOffs(60, 0).mirror(false).addBox(-2.0F, -8.0F, -14.0F, 2F, 10F, 28F),
                PartPose.offsetAndRotation(-6.0F, 22.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part16 = root.addOrReplaceChild("keel_mid", CubeListBuilder.create()
                .texOffs(180, 0).mirror(false).addBox(-2.0F, -4.0F, -14.0F, 4F, 2F, 28F),
                PartPose.offsetAndRotation(0.0F, 28.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part8 = part16.addOrReplaceChild("keel_mid_front", CubeListBuilder.create()
                .texOffs(152, 6).mirror(false).addBox(-2.01F, -4.0F, -6.0F, 4F, 4F, 6F),
                PartPose.offsetAndRotation(0.0F, -2.0F, -14.0F, -0.40980330836826856F, 0.0F, 0.0F));
        var part29 = part8.addOrReplaceChild("keel_stern_main", CubeListBuilder.create()
                .texOffs(241, 27).mirror(false).addBox(-2.0F, -16.0F, -2.0F, 4F, 16F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -6.0F, 0.36425021489121656F, 0.0F, 0.0F));
        part29.addOrReplaceChild("keel_stern_detail1", CubeListBuilder.create()
                .texOffs(11, 13).mirror(false).addBox(-1.5F, 0.0F, -5.0F, 3F, 3F, 5F),
                PartPose.offsetAndRotation(0.0F, -14.0F, -2.0F, 0.0F, 0.0F, 0.0F));
        var part33 = part29.addOrReplaceChild("keel_stern_connection_r", CubeListBuilder.create()
                .texOffs(92, 14).mirror(false).addBox(-4.0F, -3.0F, 0.0F, 4F, 5F, 2F),
                PartPose.offsetAndRotation(-2.0F, -14.0F, -2.0F, 0.0F, 0.136659280431156F, 0.0F));
        var part50 = part33.addOrReplaceChild("mountpole_right_base1", CubeListBuilder.create()
                .texOffs(218, 30).mirror(false).addBox(-4.0F, -3.0F, 0.0F, 4F, 11F, 2F),
                PartPose.offsetAndRotation(-4.0F, 0.0F, 0.0F, 0.0F, 0.18203784098300857F, 0.0F));
        part50.addOrReplaceChild("mountpole_right_c2", CubeListBuilder.create()
                .texOffs(70, 17).mirror(false).addBox(-1.5F, 0.0F, -3.0F, 3F, 3F, 3F),
                PartPose.offsetAndRotation(-2.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part52 = part50.addOrReplaceChild("mountpole_right_base2", CubeListBuilder.create()
                .texOffs(152, 16).mirror(false).addBox(-4.01F, 0.0F, 0.0F, 4F, 3F, 3F),
                PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, -0.18203784098300857F, 0.0F, 0.0F));
        part52.addOrReplaceChild("mountpole_right_base3", CubeListBuilder.create()
                .texOffs(186, 20).mirror(false).addBox(-3.0F, 0.0F, 0.0F, 3F, 3F, 3F),
                PartPose.offsetAndRotation(-1.0F, 0.0F, 3.0F, -0.18203784098300857F, 0.0F, 0.0F));
        part50.addOrReplaceChild("mountpole_right_base4", CubeListBuilder.create()
                .texOffs(0, 16).mirror(false).addBox(0.0F, 0.0F, 0.0F, 2F, 3F, 3F),
                PartPose.offsetAndRotation(-4.0F, -1.0F, 2.0F, 0.0F, 0.091106186954104F, 0.0F));
        var part62 = part50.addOrReplaceChild("mountpole_right_c1", CubeListBuilder.create()
                .texOffs(224, 16).mirror(false).addBox(-1.5F, -3.0F, -2.0F, 3F, 3F, 2F),
                PartPose.offsetAndRotation(-2.0F, 0.0F, 0.0F, -0.091106186954104F, 0.0F, 0.0F));
        var part56 = part62.addOrReplaceChild("mountpole_main_right1", CubeListBuilder.create()
                .texOffs(0, 34).mirror(false).addBox(-2.0F, -5.0F, -3.0F, 4F, 8F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, 0.0F, 0.0F, 0.0F));
        part56.addOrReplaceChild("mountpole_right_rope", CubeListBuilder.create()
                .texOffs(232, 20).mirror(false).addBox(-2.5F, 0.0F, -2.0F, 5F, 2F, 4F),
                PartPose.offsetAndRotation(0.0F, 2.0F, -1.5F, 0.045553093477052F, 0.0F, -0.091106186954104F));
        part56.addOrReplaceChild("mountpole_main_right2", CubeListBuilder.create()
                .texOffs(14, 34).mirror(false).addBox(-2.0F, 0.0F, 0.0F, 4F, 8F, 3F),
                PartPose.offsetAndRotation(0.0F, 3.0F, -3.0F, 0.091106186954104F, 0.0F, 0.0F));
        var part49 = part29.addOrReplaceChild("keel_stern_detail2", CubeListBuilder.create()
                .texOffs(186, 12).mirror(false).addBox(-2.0F, -4.0F, -3.0F, 4F, 4F, 4F),
                PartPose.offsetAndRotation(0.0F, -16.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part37 = part49.addOrReplaceChild("keel_stern_detail3", CubeListBuilder.create()
                .texOffs(116, 14).mirror(false).addBox(-2.01F, -4.0F, -3.0F, 4F, 4F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, -0.091106186954104F, 0.0F, 0.0F));
        var part9 = part37.addOrReplaceChild("mountpole_mid1", CubeListBuilder.create()
                .texOffs(32, 15).mirror(false).addBox(-2.0F, -6.0F, -3.0F, 4F, 9F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, 0.0F, 0.0F, 0.0F));
        part9.addOrReplaceChild("mountpole_mid_rope", CubeListBuilder.create()
                .texOffs(130, 15).mirror(false).addBox(-2.5F, 0.0F, -2.0F, 5F, 2F, 4F),
                PartPose.offsetAndRotation(0.0F, 2.0F, -1.5F, 0.045553093477052F, 0.0F, 0.045553093477052F));
        part9.addOrReplaceChild("mountpole_mid2", CubeListBuilder.create()
                .texOffs(204, 30).mirror(false).addBox(-2.0F, 0.0F, 0.0F, 4F, 12F, 3F),
                PartPose.offsetAndRotation(0.0F, 3.0F, -3.0F, 0.091106186954104F, 0.0F, 0.0F));
        var part66 = part29.addOrReplaceChild("keel_stern_connection_l", CubeListBuilder.create()
                .texOffs(104, 14).mirror(false).addBox(0.0F, -3.0F, 0.0F, 4F, 5F, 2F),
                PartPose.offsetAndRotation(2.0F, -14.0F, -2.0F, 0.0F, -0.136659280431156F, 0.0F));
        var part20 = part66.addOrReplaceChild("mountpole_left_base1", CubeListBuilder.create()
                .texOffs(32, 34).mirror(false).addBox(0.0F, -3.0F, 0.0F, 4F, 11F, 2F),
                PartPose.offsetAndRotation(4.0F, 0.0F, 0.0F, 0.0F, -0.18203784098300857F, 0.0F));
        var part3 = part20.addOrReplaceChild("mountpole_left_base2", CubeListBuilder.create()
                .texOffs(7, 21).mirror(false).addBox(0.01F, 0.0F, 0.0F, 4F, 3F, 3F),
                PartPose.offsetAndRotation(0.0F, 5.0F, 2.0F, -0.18203784098300857F, 0.0F, 0.0F));
        part3.addOrReplaceChild("mountpole_left_base3", CubeListBuilder.create()
                .texOffs(104, 21).mirror(false).addBox(0.0F, 0.0F, 0.0F, 3F, 3F, 3F),
                PartPose.offsetAndRotation(1.0F, 0.0F, 3.0F, -0.18203784098300857F, 0.0F, 0.0F));
        part20.addOrReplaceChild("mountpole_left_base4", CubeListBuilder.create()
                .texOffs(46, 18).mirror(false).addBox(-2.0F, 0.0F, 0.0F, 2F, 3F, 3F),
                PartPose.offsetAndRotation(4.0F, -1.0F, 2.0F, 0.0F, -0.091106186954104F, 0.0F));
        var part42 = part20.addOrReplaceChild("mountpole_left_c1", CubeListBuilder.create()
                .texOffs(56, 21).mirror(false).addBox(-1.5F, -3.0F, -2.0F, 3F, 3F, 2F),
                PartPose.offsetAndRotation(2.0F, 0.0F, 0.0F, -0.091106186954104F, 0.0F, 0.0F));
        var part22 = part42.addOrReplaceChild("mountpole_main_left1", CubeListBuilder.create()
                .texOffs(44, 34).mirror(false).addBox(-2.0F, -5.0F, -3.0F, 4F, 8F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, 0.0F, 0.0F, 0.0F));
        part22.addOrReplaceChild("mountpole_left_rope", CubeListBuilder.create()
                .texOffs(116, 21).mirror(false).addBox(-2.5F, 0.0F, -2.0F, 5F, 2F, 4F),
                PartPose.offsetAndRotation(0.0F, 2.0F, -1.5F, 0.045553093477052F, 0.0F, 0.045553093477052F));
        part22.addOrReplaceChild("mountpole_main_left2", CubeListBuilder.create()
                .texOffs(120, 34).mirror(false).addBox(-2.0F, 0.0F, 0.0F, 4F, 8F, 3F),
                PartPose.offsetAndRotation(0.0F, 3.0F, -3.0F, 0.091106186954104F, 0.0F, 0.0F));
        part20.addOrReplaceChild("mountpole_left_c2", CubeListBuilder.create()
                .texOffs(92, 21).mirror(false).addBox(-1.5F, 0.0F, -3.0F, 3F, 3F, 3F),
                PartPose.offsetAndRotation(2.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part21 = part16.addOrReplaceChild("keel_mid_back", CubeListBuilder.create()
                .texOffs(128, 5).mirror(false).addBox(-2.01F, -4.0F, 0.0F, 4F, 4F, 6F),
                PartPose.offsetAndRotation(0.0F, -2.0F, 14.0F, 0.40980330836826856F, 0.0F, 0.0F));
        var part25 = part21.addOrReplaceChild("keel_bow_main", CubeListBuilder.create()
                .texOffs(172, 6).mirror(false).addBox(-2.0F, -16.0F, -1.0F, 4F, 16F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 6.0F, -0.36425021489121656F, 0.0F, 0.0F));
        var part2 = part25.addOrReplaceChild("keel_bow_detail2", CubeListBuilder.create()
                .texOffs(0, 8).mirror(false).addBox(-2.0F, -4.0F, -1.0F, 4F, 4F, 4F),
                PartPose.offsetAndRotation(0.0F, -16.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part70 = part2.addOrReplaceChild("keel_bow_detail3", CubeListBuilder.create()
                .texOffs(16, 8).mirror(false).addBox(-2.01F, -4.0F, 0.0F, 4F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.136659280431156F, 0.0F, 0.0F));
        var part41 = part70.addOrReplaceChild("keel_bow_detail4r", CubeListBuilder.create()
                .texOffs(80, 5).mirror(false).addBox(-2.0F, -4.0F, 0.0F, 2F, 4F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 1.0F, 0.0F, -0.136659280431156F, 0.0F));
        part41.addOrReplaceChild("keel_bow_detail5r", CubeListBuilder.create()
                .texOffs(40, 8).mirror(false).addBox(-2.01F, -4.0F, 0.0F, 2F, 4F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.136659280431156F, 0.0F, 0.0F));
        var part68 = part70.addOrReplaceChild("keel_bow_detail4l", CubeListBuilder.create()
                .texOffs(32, 8).mirror(false).addBox(0.0F, -4.0F, 0.0F, 2F, 4F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 1.0F, 0.0F, 0.136659280431156F, 0.0F));
        part68.addOrReplaceChild("keel_bow_detail5l", CubeListBuilder.create()
                .texOffs(216, 10).mirror(false).addBox(0.01F, -4.0F, 0.0F, 2F, 4F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.136659280431156F, 0.0F, 0.0F));
        var part44 = part25.addOrReplaceChild("keel_bow_detail1", CubeListBuilder.create()
                .texOffs(64, 5).mirror(false).addBox(-2.0F, 0.0F, 0.0F, 4F, 4F, 2F),
                PartPose.offsetAndRotation(0.0F, -14.0F, 2.0F, 0.0F, 0.0F, 0.0F));
        part44.addOrReplaceChild("keel_bow_detail1b", CubeListBuilder.create()
                .texOffs(226, 10).mirror(false).addBox(-2.01F, 0.0F, 0.0F, 4F, 4F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, -0.136659280431156F, 0.0F, 0.0F));
        var part27 = root.addOrReplaceChild("boat_base", CubeListBuilder.create()
                .texOffs(152, 30).mirror(false).addBox(-6.0F, -2.0F, -14.0F, 12F, 2F, 28F),
                PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part27.addOrReplaceChild("bench_front", CubeListBuilder.create()
                .texOffs(134, 34).mirror(false).addBox(-6.0F, 0.0F, -2.5F, 12F, 2F, 5F),
                PartPose.offsetAndRotation(0.0F, -10.0F, -4.0F, 0.0F, 0.0F, 0.0F));
        part27.addOrReplaceChild("bench_back", CubeListBuilder.create()
                .texOffs(58, 38).mirror(false).addBox(-6.0F, 0.0F, -2.5F, 12F, 2F, 5F),
                PartPose.offsetAndRotation(0.0F, -10.0F, 8.0F, 0.0F, 0.0F, 0.0F));
        var part31 = root.addOrReplaceChild("hull_mid_right_upper", CubeListBuilder.create()
                .texOffs(120, 0).mirror(false).addBox(-2.0F, -6.0F, -14.0F, 2F, 6F, 28F),
                PartPose.offsetAndRotation(-8.0F, 16.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part45 = part31.addOrReplaceChild("ropeconnection_right1a", CubeListBuilder.create()
                .texOffs(126, 0).mirror(false).addBox(-2.0F, -1.0F, -2.0F, 2F, 1F, 4F),
                PartPose.offsetAndRotation(0.0F, -6.0F, -10.0F, 0.0F, 0.0F, 0.0F));
        var part35 = part45.addOrReplaceChild("ropeconnection_right1b", CubeListBuilder.create()
                .texOffs(164, 0).mirror(false).addBox(-2.0F, -2.0F, -2.0F, 2F, 2F, 4F),
                PartPose.offsetAndRotation(0.0F, -1.0F, 0.0F, 0.0F, 0.0F, -0.18203784098300857F));
        part35.addOrReplaceChild("balloon_rope_right1", CubeListBuilder.create()
                .texOffs(138, 0).mirror(false).addBox(-1.5F, -1.5F, -1.0F, 3F, 3F, 2F),
                PartPose.offsetAndRotation(-1.0F, -1.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part57 = part31.addOrReplaceChild("ropeconnection_right2a", CubeListBuilder.create()
                .texOffs(152, 0).mirror(false).addBox(-2.0F, -1.0F, -2.0F, 2F, 1F, 4F),
                PartPose.offsetAndRotation(0.0F, -6.0F, 10.0F, 0.0F, 0.0F, 0.0F));
        var part1 = part57.addOrReplaceChild("ropeconnection_right2b", CubeListBuilder.create()
                .texOffs(176, 0).mirror(false).addBox(-2.0F, -2.0F, -2.0F, 2F, 2F, 4F),
                PartPose.offsetAndRotation(0.0F, -1.0F, 0.0F, 0.0F, 0.0F, -0.18203784098300857F));
        part1.addOrReplaceChild("balloon_rope_right2", CubeListBuilder.create()
                .texOffs(188, 0).mirror(false).addBox(-1.5F, -1.5F, -1.0F, 3F, 3F, 2F),
                PartPose.offsetAndRotation(-1.0F, -1.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        root.addOrReplaceChild("hull_mid_left_lower", CubeListBuilder.create()
                .texOffs(0, 34).mirror(false).addBox(0.0F, -8.0F, -14.0F, 2F, 10F, 28F),
                PartPose.offsetAndRotation(6.0F, 22.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part63 = root.addOrReplaceChild("bow_bottom", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-4.0F, -2.0F, -2.0F, 8F, 2F, 6F),
                PartPose.offsetAndRotation(0.0F, 22.0F, 14.0F, 0.045553093477052F, 0.0F, 0.0F));
        part63.addOrReplaceChild("bow_upper", CubeListBuilder.create()
                .texOffs(92, 6).mirror(false).addBox(-8.0F, -6.0F, 0.0F, 16F, 6F, 2F),
                PartPose.offsetAndRotation(0.0F, -8.0F, 4.0F, 0.0F, 0.0F, 0.0F));
        part63.addOrReplaceChild("hull_bow_left_lower", CubeListBuilder.create()
                .texOffs(54, 5).mirror(false).addBox(0.0F, -8.0F, -2.0F, 2F, 10F, 6F),
                PartPose.offsetAndRotation(4.0F, -2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part63.addOrReplaceChild("hull_bow_right_lower", CubeListBuilder.create()
                .texOffs(238, 4).mirror(false).addBox(-2.0F, -8.0F, -2.0F, 2F, 10F, 6F),
                PartPose.offsetAndRotation(-4.0F, -2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part63.addOrReplaceChild("hull_bow_right_upper", CubeListBuilder.create()
                .texOffs(192, 0).mirror(false).addBox(-2.0F, -6.0F, -2.0F, 2F, 6F, 6F),
                PartPose.offsetAndRotation(-6.0F, -8.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part63.addOrReplaceChild("hull_bow_left_upper", CubeListBuilder.create()
                .texOffs(70, 5).mirror(false).addBox(0.0F, -6.0F, -2.0F, 2F, 6F, 6F),
                PartPose.offsetAndRotation(6.0F, -8.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part63.addOrReplaceChild("bow_lower", CubeListBuilder.create()
                .texOffs(216, 0).mirror(false).addBox(-6.0F, -8.0F, 0.0F, 12F, 8F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.0F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 256, 128);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(T entity, float swing, float speed, float age, float yaw, float pitch) {
    }
}
