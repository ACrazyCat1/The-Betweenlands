package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelStalker<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelStalker(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part0 = root.addOrReplaceChild("root", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part1 = part0.addOrReplaceChild("body_base", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-4.5F, -2.5686F, -3.4697F, 9F, 5F, 6F),
                PartPose.offsetAndRotation(0.0F, -9.0F, 6.0F, 1.3659F, 0.0F, 0.0F));
        var part2 = part1.addOrReplaceChild("body_main", CubeListBuilder.create()
                .texOffs(0, 12).mirror(false).addBox(-4.0F, -7.818F, -4.0083F, 8F, 8F, 6F),
                PartPose.offsetAndRotation(0.0F, -2.5686F, 0.5303F, 0.0911F, 0.0F, 0.0F));
        var part3 = part2.addOrReplaceChild("body_chest1", CubeListBuilder.create()
                .texOffs(0, 27).mirror(false).addBox(-4.5F, -3.4551F, -3.9627F, 9F, 4F, 6F),
                PartPose.offsetAndRotation(0.0F, -7.818F, -0.0083F, -0.1367F, 0.0F, 0.0F));
        var part4 = part3.addOrReplaceChild("body_chest2_main", CubeListBuilder.create()
                .texOffs(0, 38).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 0F, 0F),
                PartPose.offsetAndRotation(0.0F, -3.4551F, -4.9627F, -0.3187F, 0.0F, 0.0F));
        var part5 = part4.addOrReplaceChild("body_chest_right", CubeListBuilder.create()
                .texOffs(0, 38).mirror(false).addBox(-2.7988F, -2.0F, -5.6716F, 6F, 6F, 7F),
                PartPose.offsetAndRotation(2.0F, -3.0F, 6.0F, 0.0F, -0.1367F, 0.0F));
        var part6 = part5.addOrReplaceChild("arm_leftaJoint", CubeListBuilder.create(),
                PartPose.offsetAndRotation(3.2012F, -1.0F, -0.6716F, 0.0F, 0.0F, 0.0F));
        var part7 = part6.addOrReplaceChild("arm_lefta", CubeListBuilder.create()
                .texOffs(40, 0).mirror(false).addBox(-1.0F, 0.0F, -1.0F, 2F, 10F, 2F),
                PartPose.offsetAndRotation(0F, 0F, 0F, -0.5463F, 0.0F, -0.6374F));
        var part8 = part7.addOrReplaceChild("arm_leftb", CubeListBuilder.create()
                .texOffs(40, 13).mirror(false).addBox(-1.01F, 0.0F, -2.0F, 2F, 10F, 2F),
                PartPose.offsetAndRotation(0.0F, 10.0F, 1.0F, -1.2748F, 0.0F, 0.0F));
        var part9 = part8.addOrReplaceChild("sexy_elbowhair_left1a", CubeListBuilder.create()
                .texOffs(105, 0).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 2F, 0F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.8652F, 0.0F, 0.0F));
        part9.addOrReplaceChild("sexy_elbowhair_left1b", CubeListBuilder.create()
                .texOffs(105, 2).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 2F, 0F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 1.0F, 0.3187F, 0.0F, 0.0F));
        var part11 = part7.addOrReplaceChild("sexy_shoulderhair_left1a", CubeListBuilder.create()
                .texOffs(95, 0).mirror(false).addBox(0.0F, 0.0F, -1.0F, 0F, 2F, 2F),
                PartPose.offsetAndRotation(1.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.3187F));
        part11.addOrReplaceChild("sexy_shoulderhair_left1b", CubeListBuilder.create()
                .texOffs(95, 3).mirror(false).addBox(0.0F, 0.0F, -1.0F, 0F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 0.0F, -0.3187F));
        var part13 = part5.addOrReplaceChild("sexy_chesthair_right1a", CubeListBuilder.create()
                .texOffs(0, 52).mirror(false).addBox(0.0F, 0.0F, 0.0F, 6F, 2F, 0F),
                PartPose.offsetAndRotation(-2.7988F, -1.0F, -5.6716F, -0.3643F, 0.0F, 0.0F));
        part13.addOrReplaceChild("sexy_chesthair_right1b", CubeListBuilder.create()
                .texOffs(0, 55).mirror(false).addBox(0.0F, 0.0F, 0.0F, 6F, 3F, 0F),
                PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, -0.3643F, 0.0F, 0.0F));
        var part15 = part4.addOrReplaceChild("body_chest_left", CubeListBuilder.create()
                .texOffs(27, 38).mirror(false).addBox(-3.2012F, -1.99F, -5.6716F, 6F, 6F, 7F),
                PartPose.offsetAndRotation(-2.0F, -3.0F, 6.0F, 0.0F, 0.1367F, 0.0F));
        var part16 = part15.addOrReplaceChild("arm_rightaJoint", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-3.2012F, -1.0F, -0.6716F, 0.0F, 0.0F, 0.0F));
        var part17 = part16.addOrReplaceChild("arm_righta", CubeListBuilder.create()
                .texOffs(49, 0).mirror(false).addBox(-1.0F, 0.0F, -1.0F, 2F, 10F, 2F),
                PartPose.offsetAndRotation(0F, 0F, 0F, -0.5463F, 0.0F, 0.6374F));
        var part18 = part17.addOrReplaceChild("arm_rightb", CubeListBuilder.create()
                .texOffs(49, 13).mirror(false).addBox(-0.99F, 0.0F, -2.0F, 2F, 10F, 2F),
                PartPose.offsetAndRotation(0.0F, 10.0F, 1.0F, -1.2748F, 0.0F, 0.0F));
        var part19 = part18.addOrReplaceChild("sexy_elbowhair_right1a", CubeListBuilder.create()
                .texOffs(110, 0).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 2F, 0F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.8652F, 0.0F, 0.0F));
        part19.addOrReplaceChild("sexy_elbowhair_right1b", CubeListBuilder.create()
                .texOffs(110, 2).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 2F, 0F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 1.0F, 0.3187F, 0.0F, 0.0F));
        var part21 = part17.addOrReplaceChild("sexy_shoulderhair_right1a", CubeListBuilder.create()
                .texOffs(100, 0).mirror(false).addBox(0.0F, 0.0F, -1.0F, 0F, 2F, 2F),
                PartPose.offsetAndRotation(-1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3187F));
        part21.addOrReplaceChild("sexy_shoulderhair_right1b", CubeListBuilder.create()
                .texOffs(100, 3).mirror(false).addBox(0.0F, 0.0F, -1.0F, 0F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.3187F));
        var part23 = part15.addOrReplaceChild("sexy_chesthair_left1a", CubeListBuilder.create()
                .texOffs(27, 52).mirror(false).addBox(-6.0F, 0.0F, 0.0F, 6F, 2F, 0F),
                PartPose.offsetAndRotation(2.7988F, -1.0F, -5.6716F, -0.3643F, 0.0F, 0.0F));
        part23.addOrReplaceChild("sexy_chesthair_left1b", CubeListBuilder.create()
                .texOffs(27, 55).mirror(false).addBox(-6.0F, 0.0F, 0.0F, 6F, 3F, 0F),
                PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, -0.3643F, 0.0F, 0.0F));
        var part25 = part4.addOrReplaceChild("neckJoint", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, -4.0F, 6.0F, 0.6829F, 0.0F, 0.0F));
        var part26 = part25.addOrReplaceChild("neck1a", CubeListBuilder.create()
                .texOffs(0, 59).mirror(false).addBox(-2.0F, -3.1446F, -2.5932F, 4F, 3F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part27 = part26.addOrReplaceChild("neck1b", CubeListBuilder.create()
                .texOffs(17, 59).mirror(false).addBox(-2.0F, -2.6379F, -1.967F, 4F, 3F, 4F),
                PartPose.offsetAndRotation(0.0F, -3.1446F, -0.5932F, -0.182F, 0.0F, 0.0F));
        var part28 = part27.addOrReplaceChild("head_main", CubeListBuilder.create()
                .texOffs(0, 67).mirror(false).addBox(-4.0F, -4.9977F, -6.9318F, 8F, 6F, 8F),
                PartPose.offsetAndRotation(0.0F, -2.6379F, 0.533F, -1.5026F, 0.0F, 0.0F));
        var part29 = part28.addOrReplaceChild("head_connection", CubeListBuilder.create()
                .texOffs(0, 82).mirror(false).addBox(-4.0F, 0.0F, -2.0F, 8F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 1.0023F, 1.0682F, 0.0F, 0.0F, 0.0F));
        var part30 = part29.addOrReplaceChild("jaw_lower_left1a", CubeListBuilder.create()
                .texOffs(0, 87).mirror(true).addBox(-3.0F, 0.0F, -5.0F, 3F, 2F, 5F),
                PartPose.offsetAndRotation(-1.5F, 0.0F, -2.0F, 0.3643F, 0.2276F, -0.0911F));
        var part31 = part30.addOrReplaceChild("jaw_lower_left1b", CubeListBuilder.create()
                .texOffs(17, 87).mirror(true).addBox(-3.0F, -2.0F, -3.0F, 3F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 2.0F, -5.0F, -0.3187F, 0.0F, 0.0F));
        part31.addOrReplaceChild("teeth_lower_left", CubeListBuilder.create()
                .texOffs(30, 87).mirror(false).addBox(-3.0F, -1.0F, 0.0F, 3F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, -2.0F, -3.0F, 0.0F, 0.0F, 0.0F));
        part30.addOrReplaceChild("sexy_muttonchops_left1a", CubeListBuilder.create()
                .texOffs(44, 72).mirror(false).addBox(0.0F, 0.0F, -5.0F, 0F, 2F, 5F),
                PartPose.offsetAndRotation(-3.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.2276F));
        var part34 = part29.addOrReplaceChild("jaw_lower_right1a", CubeListBuilder.create()
                .texOffs(0, 95).mirror(true).addBox(0.0F, 0.0F, -5.0F, 3F, 2F, 5F),
                PartPose.offsetAndRotation(1.5F, 0.0F, -2.0F, 0.3643F, -0.2276F, 0.0911F));
        var part35 = part34.addOrReplaceChild("jaw_lower_right1b", CubeListBuilder.create()
                .texOffs(17, 95).mirror(true).addBox(0.0F, -2.0F, -3.0F, 3F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 2.0F, -5.0F, -0.3187F, 0.0F, 0.0F));
        part35.addOrReplaceChild("teeth_lower_right", CubeListBuilder.create()
                .texOffs(30, 95).mirror(false).addBox(0.0F, -1.0F, 0.0F, 3F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, -2.0F, -3.0F, 0.0F, 0.0F, 0.0F));
        part34.addOrReplaceChild("sexy_muttonchops_right1a", CubeListBuilder.create()
                .texOffs(33, 72).mirror(false).addBox(0.0F, 0.0F, -5.0F, 0F, 2F, 5F),
                PartPose.offsetAndRotation(3.0F, 2.0F, 0.0F, 0.0F, 0.0F, -0.2276F));
        var part38 = part29.addOrReplaceChild("jaw_lower_main", CubeListBuilder.create()
                .texOffs(0, 103).mirror(false).addBox(-2.0F, 0.0F, -6.0F, 4F, 2F, 6F),
                PartPose.offsetAndRotation(0.0F, 0.5F, -2.0F, 0.5463F, 0.0F, 0.0F));
        part38.addOrReplaceChild("teeth_lower_mid", CubeListBuilder.create()
                .texOffs(21, 103).mirror(false).addBox(-2.0F, -1.0F, 0.0F, 4F, 1F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -6.0F, 0.0F, 0.0F, 0.0F));
        var part40 = part28.addOrReplaceChild("ear_left1a", CubeListBuilder.create()
                .texOffs(33, 64).mirror(false).addBox(0.0F, -1.0F, 0.0F, 0F, 4F, 3F),
                PartPose.offsetAndRotation(-4.0F, -3.9977F, -0.9318F, 0.0F, -0.4098F, 0.0F));
        part40.addOrReplaceChild("ear_left1b", CubeListBuilder.create()
                .texOffs(40, 63).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 4F, 4F),
                PartPose.offsetAndRotation(0.0F, -1.0F, 3.0F, 0.0F, 0.2276F, 0.0F));
        var part42 = part28.addOrReplaceChild("ear_right1a", CubeListBuilder.create()
                .texOffs(33, 69).mirror(false).addBox(0.0F, -1.0F, 0.0F, 0F, 4F, 3F),
                PartPose.offsetAndRotation(4.0F, -3.9977F, -0.9318F, 0.0F, 0.4098F, 0.0F));
        part42.addOrReplaceChild("ear_right1b", CubeListBuilder.create()
                .texOffs(40, 68).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 4F, 4F),
                PartPose.offsetAndRotation(0.0F, -1.0F, 3.0F, 0.0F, -0.2276F, 0.0F));
        part28.addOrReplaceChild("teeth_upper", CubeListBuilder.create()
                .texOffs(0, 112).mirror(false).addBox(-4.0F, 0.0F, 0.0F, 8F, 1F, 5F),
                PartPose.offsetAndRotation(0.0F, 1.0023F, -6.9318F, 0.0F, 0.0F, 0.0F));
        part28.addOrReplaceChild("sexy_facialhair_left1a", CubeListBuilder.create()
                .texOffs(49, 65).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 3F, 2F),
                PartPose.offsetAndRotation(-4.0F, -2.4977F, -1.9318F, -0.4098F, -0.4098F, 0.0F));
        part28.addOrReplaceChild("sexy_facialhair_right1a", CubeListBuilder.create()
                .texOffs(49, 70).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 3F, 2F),
                PartPose.offsetAndRotation(4.0F, -2.4977F, -1.9318F, -0.4098F, 0.4098F, 0.0F));
        var part47 = part28.addOrReplaceChild("bigeye", CubeListBuilder.create()
                .texOffs(54, 67).mirror(false).addBox(-2.0F, -2.1737F, -2.1903F, 4F, 4F, 4F),
                PartPose.offsetAndRotation(0.0F, -2.9977F, -5.9318F, -0.0911F, 0.0F, 0.0F));
        part47.addOrReplaceChild("bigEyelidTop", CubeListBuilder.create()
                .texOffs(34, 58).mirror(false).addBox(-2.0F, -2.1737F, -2.1902F, 4F, 2F, 5F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part47.addOrReplaceChild("bigEyelidBottom", CubeListBuilder.create()
                .texOffs(58, 58).mirror(false).addBox(-2.0F, -0.1737F, -2.1902F, 4F, 2F, 5F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part28.addOrReplaceChild("medEyelidTopRight", CubeListBuilder.create()
                .texOffs(0, 4).mirror(false).addBox(-4.0F, -3.9977F, -6.9318F, 1F, 1F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part28.addOrReplaceChild("medEyelidTopLeft", CubeListBuilder.create()
                .texOffs(0, 4).mirror(true).addBox(3.0F, -3.9977F, -6.9318F, 1F, 1F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part28.addOrReplaceChild("medEyelidBottomRight", CubeListBuilder.create()
                .texOffs(0, 2).mirror(false).addBox(-3.0F, -3.9977F, -5.9318F, 1F, 1F, 1F),
                PartPose.offsetAndRotation(-1.0F, 1.0F, -1.0F, 0.0F, 0.0F, 0.0F));
        part28.addOrReplaceChild("medEyelidBottomLeft", CubeListBuilder.create()
                .texOffs(0, 2).mirror(true).addBox(3.0F, -3.9977F, -6.9318F, 1F, 1F, 1F),
                PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part28.addOrReplaceChild("smallEyelidRight", CubeListBuilder.create()
                .texOffs(0, 11).mirror(false).addBox(-4.0F, -3.9977F, -6.9318F, 1F, 1F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.0F));
        part28.addOrReplaceChild("smallEyelidLeft", CubeListBuilder.create()
                .texOffs(0, 11).mirror(true).addBox(3.0F, -3.9977F, -6.9318F, 1F, 1F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.0F));
        var part56 = part3.addOrReplaceChild("midarm_rightaJoint", CubeListBuilder.create(),
                PartPose.offsetAndRotation(4.5F, -1.4551F, -1.9627F, 0.0F, 0.0F, 0.0F));
        var part57 = part56.addOrReplaceChild("midarm_righta", CubeListBuilder.create()
                .texOffs(58, 0).mirror(false).addBox(-1.0F, 0.0F, -1.0F, 2F, 8F, 2F),
                PartPose.offsetAndRotation(0F, 0F, 0F, -0.0456F, -0.2731F, -0.4098F));
        var part58 = part57.addOrReplaceChild("midarm_rightb", CubeListBuilder.create()
                .texOffs(58, 11).mirror(false).addBox(-0.99F, 0.0F, -2.0F, 2F, 9F, 2F),
                PartPose.offsetAndRotation(0.0F, 8.0F, 1.0F, -1.0472F, 0.0F, 0.0F));
        var part59 = part58.addOrReplaceChild("sexy_elbowhair_righta", CubeListBuilder.create()
                .texOffs(105, 5).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 2F, 0F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.1383F, 0.0F, 0.0F));
        part59.addOrReplaceChild("sexy_elbowhair_rightb", CubeListBuilder.create()
                .texOffs(105, 7).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 2F, 0F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 1.0F, 0.3187F, 0.0F, 0.0F));
        var part61 = part3.addOrReplaceChild("midarm_leftaJoint", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-4.5F, -1.4551F, -1.9627F, 0.0F, 0.0F, 0.0F));
        var part62 = part61.addOrReplaceChild("midarm_lefta", CubeListBuilder.create()
                .texOffs(67, 0).mirror(false).addBox(-1.0F, 0.0F, -1.0F, 2F, 8F, 2F),
                PartPose.offsetAndRotation(0F, 0F, 0F, -0.0456F, 0.2731F, 0.4098F));
        var part63 = part62.addOrReplaceChild("midarm_leftb", CubeListBuilder.create()
                .texOffs(67, 11).mirror(false).addBox(-1.01F, 0.0F, -2.0F, 2F, 9F, 2F),
                PartPose.offsetAndRotation(0.0F, 8.0F, 1.0F, -1.0472F, 0.0F, 0.0F));
        var part64 = part63.addOrReplaceChild("sexy_elbowhair_lefta", CubeListBuilder.create()
                .texOffs(110, 5).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 2F, 0F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.1383F, 0.0F, 0.0F));
        part64.addOrReplaceChild("sexy_elbowhair_leftb", CubeListBuilder.create()
                .texOffs(110, 7).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 2F, 0F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 1.0F, 0.3187F, 0.0F, 0.0F));
        var part66 = part1.addOrReplaceChild("leg_right1aJoint", CubeListBuilder.create(),
                PartPose.offsetAndRotation(3.5F, 1.9314F, 0.5303F, 0.0F, 0.0F, 0.0F));
        var part67 = part66.addOrReplaceChild("leg_right1a", CubeListBuilder.create()
                .texOffs(76, 0).mirror(false).addBox(-1.0F, -1.0F, -1.0F, 2F, 9F, 2F),
                PartPose.offsetAndRotation(0F, 0F, 0F, -0.6829F, 0.2731F, -1.0472F));
        part67.addOrReplaceChild("leg_right1b", CubeListBuilder.create()
                .texOffs(76, 12).mirror(false).addBox(-2.0F, 0.0F, -0.99F, 2F, 9F, 2F),
                PartPose.offsetAndRotation(1.0F, 8.0F, 0.0F, 0.0F, 0.0F, 0.8652F));
        var part69 = part1.addOrReplaceChild("leg_left1aJoint", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-3.5F, 1.9314F, 0.5303F, 0.0F, 0.0F, 0.0F));
        var part70 = part69.addOrReplaceChild("leg_left1a", CubeListBuilder.create()
                .texOffs(85, 0).mirror(true).addBox(-1.0F, -1.0F, -1.0F, 2F, 9F, 2F),
                PartPose.offsetAndRotation(0F, 0F, 0F, -0.6829F, -0.2731F, 1.0472F));
        part70.addOrReplaceChild("leg_left1b", CubeListBuilder.create()
                .texOffs(85, 12).mirror(true).addBox(0.0F, 0.0F, -1.0F, 2F, 9F, 2F),
                PartPose.offsetAndRotation(-1.0F, 8.0F, 0.0F, 0.0F, 0.0F, -0.8652F));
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
