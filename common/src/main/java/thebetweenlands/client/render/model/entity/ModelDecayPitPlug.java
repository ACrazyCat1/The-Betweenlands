package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelDecayPitPlug<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelDecayPitPlug(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        root.addOrReplaceChild("base_mid", CubeListBuilder.create()
                .texOffs(0, 51).mirror(false).addBox(-20.0F, 0.0F, -20.0F, 40F, 6F, 40F),
                PartPose.offsetAndRotation(0.0F, 13.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part17 = root.addOrReplaceChild("topconnection_left1", CubeListBuilder.create()
                .texOffs(238, 0).mirror(false).addBox(-5.0F, 0.01F, 0.0F, 5F, 2F, 3F),
                PartPose.offsetAndRotation(14.5F, -24.0F, 2.0F, 0.0F, 0.2617993877991494F, 0.0F));
        var part157 = part17.addOrReplaceChild("topconnection_left2", CubeListBuilder.create()
                .texOffs(243, 86).mirror(false).addBox(-2.0F, 0.0F, 0.0F, 2F, 2F, 3F),
                PartPose.offsetAndRotation(-5.0F, 0.0F, 0.0F, 0.0F, 0.5235987755982988F, 0.0F));
        part157.addOrReplaceChild("topconnection_left3", CubeListBuilder.create()
                .texOffs(228, 88).mirror(false).addBox(-5.0F, 0.01F, 0.0F, 5F, 2F, 3F),
                PartPose.offsetAndRotation(-9.0F, 0.0F, 0.0F, 0.0F, 0.5235987755982988F, 0.0F));
        var part45 = part157.addOrReplaceChild("topconnection_left6", CubeListBuilder.create()
                .texOffs(199, 88).mirror(false).addBox(0.0F, 0.0F, 0.0F, 2F, 2F, 3F),
                PartPose.offsetAndRotation(-9.0F, 0.0F, 0.0F, 0.0F, 0.22759093446006054F, 0.0F));
        part45.addOrReplaceChild("topconnection_back7", CubeListBuilder.create()
                .texOffs(241, 91).mirror(false).addBox(0.0F, 0.0F, -3.0F, 3F, 1F, 3F),
                PartPose.offsetAndRotation(2.0F, 1.0F, 3.0F, 0.0F, 0.0F, 0.27314402793711257F));
        var part99 = part157.addOrReplaceChild("topconnection_left4", CubeListBuilder.create()
                .texOffs(160, 86).mirror(false).addBox(-1.0F, -1.0F, 0.0F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(-2.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.18203784098300857F));
        part99.addOrReplaceChild("topconnection_left5", CubeListBuilder.create()
                .texOffs(22, 87).mirror(false).addBox(-2.0F, -0.99F, 0.0F, 2F, 1F, 3F),
                PartPose.offsetAndRotation(-1.0F, 0.0F, 0.0F, 0.0F, 0.27314402793711257F, 0.0F));
        var part60 = root.addOrReplaceChild("topconnection_front1", CubeListBuilder.create()
                .texOffs(21, 0).mirror(false).addBox(0.0F, 0.01F, 0.0F, 3F, 2F, 5F),
                PartPose.offsetAndRotation(2.0F, -24.0F, -14.5F, 0.0F, 0.2617993877991494F, 0.0F));
        var part227 = part60.addOrReplaceChild("topconnection_front2", CubeListBuilder.create()
                .texOffs(160, 86).mirror(false).addBox(0.0F, 0.0F, 0.0F, 3F, 2F, 9F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 5.0F, 0.0F, 0.5235987755982988F, 0.0F));
        part227.addOrReplaceChild("topconnection_front3", CubeListBuilder.create()
                .texOffs(175, 86).mirror(false).addBox(0.0F, 0.0F, 0.0F, 3F, 2F, 5F),
                PartPose.offsetAndRotation(0.0F, 0.01F, 9.0F, 0.0F, 0.5235987755982988F, 0.0F));
        var part64 = root.addOrReplaceChild("topconnection_back1", CubeListBuilder.create()
                .texOffs(227, 0).mirror(false).addBox(-3.0F, 0.01F, -5.0F, 3F, 2F, 5F),
                PartPose.offsetAndRotation(-2.0F, -24.0F, 14.5F, 0.0F, 0.2617993877991494F, 0.0F));
        var part58 = part64.addOrReplaceChild("topconnection_back2", CubeListBuilder.create()
                .texOffs(184, 86).mirror(false).addBox(-3.0F, 0.0F, -9.0F, 3F, 2F, 9F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -5.0F, 0.0F, 0.5235987755982988F, 0.0F));
        part58.addOrReplaceChild("topconnection_back3", CubeListBuilder.create()
                .texOffs(212, 86).mirror(false).addBox(-3.0F, 0.01F, -5.0F, 3F, 2F, 5F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -9.0F, 0.0F, 0.5235987755982988F, 0.0F));
        var part68 = root.addOrReplaceChild("chainconnection_upper_right", CubeListBuilder.create()
                .texOffs(138, 0).mirror(false).addBox(-5.0F, 0.0F, -1.5F, 10F, 2F, 3F),
                PartPose.offsetAndRotation(-16.0F, -24.0F, 0.0F, 0.0F, 1.5707963267948966F, 0.0F));
        var part11 = part68.addOrReplaceChild("chainconnection_upper_right_piece1a", CubeListBuilder.create()
                .texOffs(220, 35).mirror(false).addBox(0.0F, 0.0F, -1.5F, 3F, 2F, 3F),
                PartPose.offsetAndRotation(2.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part18 = part11.addOrReplaceChild("chainconnection_upper_right_piece1b", CubeListBuilder.create()
                .texOffs(241, 37).mirror(false).addBox(0.0F, 0.0F, -1.5F, 3F, 3F, 3F),
                PartPose.offsetAndRotation(0.0F, 2.0F, 0.01F, 0.0F, 0.0F, -0.5918411493512771F));
        var part115 = part18.addOrReplaceChild("chain_right_left1a", CubeListBuilder.create()
                .texOffs(180, 17).mirror(false).addBox(0.0F, 0.0F, -0.5F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, -0.5918411493512771F));
        var part20 = part115.addOrReplaceChild("chain_right_left2a", CubeListBuilder.create()
                .texOffs(138, 37).mirror(false).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(1.5F, 2.0F, 0.0F, -0.091106186954104F, 0.31869712141416456F, 0.5918411493512771F));
        part20.addOrReplaceChild("chain_right_left2b", CubeListBuilder.create()
                .texOffs(177, 38).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, -1.5F, 0.0F, 0.0F, 0.0F));
        part20.addOrReplaceChild("chain_right_left2c", CubeListBuilder.create()
                .texOffs(37, 39).mirror(false).addBox(-0.5F, 0.0F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, 1.5F, 0.0F, 0.0F, 0.0F));
        part20.addOrReplaceChild("chain_right_left2d", CubeListBuilder.create()
                .texOffs(146, 37).mirror(false).addBox(-0.5F, 0.0F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part100 = part20.addOrReplaceChild("chain_right_left3a", CubeListBuilder.create()
                .texOffs(162, 37).mirror(false).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 1.3203415791337103F, 0.0F));
        part100.addOrReplaceChild("chain_right_left3d", CubeListBuilder.create()
                .texOffs(188, 39).mirror(false).addBox(-0.5F, 0.0F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
        part100.addOrReplaceChild("chain_right_left3b", CubeListBuilder.create()
                .texOffs(0, 40).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, -1.5F, 0.0F, 0.0F, 0.0F));
        var part148 = part100.addOrReplaceChild("chain_right_left4a", CubeListBuilder.create()
                .texOffs(8, 40).mirror(false).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 1.1838568316277536F, 0.0F));
        part148.addOrReplaceChild("chain_right_left4b", CubeListBuilder.create()
                .texOffs(16, 40).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, -1.5F, 0.0F, 0.0F, 0.0F));
        var part168 = part148.addOrReplaceChild("chain_right_left5a", CubeListBuilder.create()
                .texOffs(220, 40).mirror(false).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 1.0927506446736497F, 0.0F));
        part168.addOrReplaceChild("chain_right_left5b", CubeListBuilder.create()
                .texOffs(41, 40).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, -1.5F, 0.0F, 0.0F, 0.0F));
        part168.addOrReplaceChild("chain_right_left5d", CubeListBuilder.create()
                .texOffs(232, 40).mirror(false).addBox(-0.5F, 0.0F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part123 = part168.addOrReplaceChild("chain_right_left6a", CubeListBuilder.create()
                .texOffs(138, 42).mirror(false).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.9560913642424937F, 0.0F));
        part123.addOrReplaceChild("chain_right_left6c", CubeListBuilder.create()
                .texOffs(243, 43).mirror(false).addBox(-0.5F, 0.0F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, 1.5F, 0.0F, 0.0F, 0.0F));
        part123.addOrReplaceChild("chain_right_left6d", CubeListBuilder.create()
                .texOffs(247, 43).mirror(false).addBox(-0.5F, 0.0F, -1.5F, 1F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
        part123.addOrReplaceChild("chain_right_left6b", CubeListBuilder.create()
                .texOffs(239, 43).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, -1.5F, 0.0F, 0.0F, 0.0F));
        part168.addOrReplaceChild("chain_right_left5c", CubeListBuilder.create()
                .texOffs(228, 40).mirror(false).addBox(-0.5F, 0.0F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, 1.5F, 0.0F, 0.0F, 0.0F));
        part148.addOrReplaceChild("chain_right_left4c", CubeListBuilder.create()
                .texOffs(251, 20).mirror(false).addBox(-0.5F, -3.0F, 0.0F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(0.01F, 4.5F, 0.5F, -0.22759093446006054F, 0.0F, 0.0F));
        part148.addOrReplaceChild("chain_right_left4d", CubeListBuilder.create()
                .texOffs(20, 40).mirror(false).addBox(-0.5F, 0.0F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
        part100.addOrReplaceChild("chain_right_left3c", CubeListBuilder.create()
                .texOffs(4, 40).mirror(false).addBox(-0.5F, 0.0F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, 1.5F, 0.0F, 0.0F, 0.0F));
        var part215 = part115.addOrReplaceChild("chain_right_left1b", CubeListBuilder.create()
                .texOffs(187, 0).mirror(false).addBox(0.0F, 0.0F, -0.5F, 1F, 1F, 1F),
                PartPose.offsetAndRotation(1.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part215.addOrReplaceChild("chain_right_left1c", CubeListBuilder.create()
                .texOffs(29, 39).mirror(false).addBox(0.0F, -2.0F, -1.5F, 1F, 3F, 3F),
                PartPose.offsetAndRotation(1.0F, 0.0F, 0.01F, 0.0F, 0.0F, 0.0F));
        var part33 = part68.addOrReplaceChild("chainconnection_upper_right_piece2a", CubeListBuilder.create()
                .texOffs(232, 35).mirror(false).addBox(-3.0F, 0.0F, -1.5F, 3F, 2F, 3F),
                PartPose.offsetAndRotation(-2.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part28 = part33.addOrReplaceChild("chainconnection_upper_right_piece2b", CubeListBuilder.create()
                .texOffs(217, 44).mirror(false).addBox(-3.0F, 0.0F, -1.5F, 3F, 3F, 3F),
                PartPose.offsetAndRotation(0.0F, 2.0F, 0.01F, 0.0F, 0.0F, 0.5918411493512771F));
        var part12 = part28.addOrReplaceChild("chain_right_right1a", CubeListBuilder.create()
                .texOffs(170, 37).mirror(false).addBox(-1.0F, 0.0F, -0.5F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.5918411493512771F));
        var part132 = part12.addOrReplaceChild("chain_right_right1b", CubeListBuilder.create()
                .texOffs(213, 0).mirror(false).addBox(-1.0F, 0.0F, -0.5F, 1F, 1F, 1F),
                PartPose.offsetAndRotation(-1.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part132.addOrReplaceChild("chain_right_right1c", CubeListBuilder.create()
                .texOffs(234, 45).mirror(false).addBox(-1.0F, -2.0F, -1.5F, 1F, 3F, 3F),
                PartPose.offsetAndRotation(-1.0F, 0.0F, 0.01F, 0.0F, 0.0F, 0.0F));
        var part187 = part12.addOrReplaceChild("chain_right_right2a", CubeListBuilder.create()
                .texOffs(229, 44).mirror(false).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(-1.5F, 2.0F, 0.0F, -0.091106186954104F, -0.27314402793711257F, -0.5918411493512771F));
        var part160 = part187.addOrReplaceChild("chain_right_right3a", CubeListBuilder.create()
                .texOffs(196, 47).mirror(false).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 1.8212510744560826F, 0.0F));
        part160.addOrReplaceChild("chain_right_right3c", CubeListBuilder.create()
                .texOffs(250, 48).mirror(false).addBox(-0.5F, 0.0F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, 1.5F, 0.0F, 0.0F, 0.0F));
        part160.addOrReplaceChild("chain_right_right3b", CubeListBuilder.create()
                .texOffs(246, 48).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, -1.5F, 0.0F, 0.0F, 0.0F));
        part160.addOrReplaceChild("chain_right_right3d", CubeListBuilder.create()
                .texOffs(204, 47).mirror(false).addBox(-0.5F, 0.0F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part203 = part160.addOrReplaceChild("chain_right_right4a", CubeListBuilder.create()
                .texOffs(212, 47).mirror(false).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 1.1383037381507017F, 0.0F));
        var part79 = part203.addOrReplaceChild("chain_right_right5a", CubeListBuilder.create()
                .texOffs(12, 51).mirror(false).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 1.0016444577195458F, 0.0F));
        part79.addOrReplaceChild("chain_right_right5c", CubeListBuilder.create()
                .texOffs(24, 51).mirror(false).addBox(-0.5F, 0.0F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, 1.5F, 0.0F, 0.0F, 0.0F));
        part79.addOrReplaceChild("chain_right_right5d", CubeListBuilder.create()
                .texOffs(28, 51).mirror(false).addBox(-0.5F, 0.0F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part85 = part79.addOrReplaceChild("chain_right_right6a", CubeListBuilder.create()
                .texOffs(120, 51).mirror(false).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 1.0016444577195458F, 0.0F));
        part85.addOrReplaceChild("chain_right_right6b", CubeListBuilder.create()
                .texOffs(36, 51).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, -1.5F, 0.0F, 0.0F, 0.0F));
        part85.addOrReplaceChild("chain_right_right6c", CubeListBuilder.create()
                .texOffs(128, 51).mirror(false).addBox(-0.5F, 0.0F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, 1.5F, 0.0F, 0.0F, 0.0F));
        part85.addOrReplaceChild("chain_right_right6d", CubeListBuilder.create()
                .texOffs(132, 51).mirror(false).addBox(-0.5F, 0.0F, -1.5F, 1F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
        part79.addOrReplaceChild("chain_right_right5b", CubeListBuilder.create()
                .texOffs(20, 51).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, -1.5F, 0.0F, 0.0F, 0.0F));
        part203.addOrReplaceChild("chain_right_right4b", CubeListBuilder.create()
                .texOffs(225, 50).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, -1.5F, 0.0F, 0.0F, 0.0F));
        part203.addOrReplaceChild("chain_right_right4c", CubeListBuilder.create()
                .texOffs(0, 51).mirror(false).addBox(-0.5F, 0.0F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, 1.5F, 0.0F, 0.0F, 0.0F));
        part203.addOrReplaceChild("chain_right_right4d", CubeListBuilder.create()
                .texOffs(4, 51).mirror(false).addBox(-0.5F, 0.0F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
        part187.addOrReplaceChild("chain_right_right2c", CubeListBuilder.create()
                .texOffs(242, 48).mirror(false).addBox(-0.5F, 0.0F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, 1.5F, 0.0F, 0.0F, 0.0F));
        part187.addOrReplaceChild("chain_right_right2b", CubeListBuilder.create()
                .texOffs(229, 48).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, -1.5F, 0.0F, 0.0F, 0.0F));
        part187.addOrReplaceChild("chain_right_right2d", CubeListBuilder.create()
                .texOffs(188, 47).mirror(false).addBox(-0.5F, 0.0F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part88 = root.addOrReplaceChild("lid_base_back", CubeListBuilder.create()
                .texOffs(0, 191).mirror(false).addBox(-26.5F, 0.0F, 2.0F, 55F, 4F, 17F),
                PartPose.offsetAndRotation(0.0F, 4.5F, 9.5F, -0.045553093477052F, 0.022863813201125717F, 0.0F));
        var part49 = part88.addOrReplaceChild("chainconnection_lower_back_right", CubeListBuilder.create()
                .texOffs(0, 28).mirror(false).addBox(-4.0F, -4.0F, -4.0F, 8F, 4F, 8F),
                PartPose.offsetAndRotation(-18.0F, 0.0F, 10.0F, 0.0F, 0.0F, 0.0F));
        part49.addOrReplaceChild("chainconnection_lower_back_righttop", CubeListBuilder.create()
                .texOffs(162, 26).mirror(false).addBox(-2.5F, -2.0F, -2.5F, 5F, 2F, 5F),
                PartPose.offsetAndRotation(0.0F, -4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part88.addOrReplaceChild("lid_back_edge2", CubeListBuilder.create()
                .texOffs(0, 24).mirror(false).addBox(-18.0F, 0.0F, 0.0F, 18F, 2F, 2F),
                PartPose.offsetAndRotation(-5.5F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part88.addOrReplaceChild("lid_back_edge1", CubeListBuilder.create()
                .texOffs(120, 80).mirror(false).addBox(0.0F, 0.0F, 0.0F, 34F, 4F, 2F),
                PartPose.offsetAndRotation(-5.51F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part88.addOrReplaceChild("lid_back_edge3", CubeListBuilder.create()
                .texOffs(143, 26).mirror(false).addBox(-2.0F, 0.0F, 0.0F, 2F, 4F, 15F),
                PartPose.offsetAndRotation(-26.5F, 0.0F, 2.0F, 0.0F, 0.0F, 0.0F));
        var part217 = part88.addOrReplaceChild("chainconnection_lower_back_left", CubeListBuilder.create()
                .texOffs(188, 35).mirror(false).addBox(-4.0F, -4.0F, -4.0F, 8F, 4F, 8F),
                PartPose.offsetAndRotation(18.0F, 0.0F, 10.0F, 0.0F, 0.0F, 0.0F));
        part217.addOrReplaceChild("chainconnection_lower_back_lefttop", CubeListBuilder.create()
                .texOffs(24, 28).mirror(false).addBox(-2.5F, -2.0F, -2.5F, 5F, 2F, 5F),
                PartPose.offsetAndRotation(0.0F, -4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part89 = root.addOrReplaceChild("base_top", CubeListBuilder.create()
                .texOffs(0, 97).mirror(false).addBox(-24.0F, 0.0F, -22.0F, 48F, 5F, 46F),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part113 = part89.addOrReplaceChild("base_top_edge1", CubeListBuilder.create()
                .texOffs(188, 16).mirror(false).addBox(-16.0F, 0.0F, -2.0F, 28F, 5F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -22.0F, 0.0F, 0.0F, 0.0F));
        part113.addOrReplaceChild("base_top_edge2", CubeListBuilder.create()
                .texOffs(16, 7).mirror(false).addBox(0.0F, 0.0F, -2.0F, 8F, 3F, 2F),
                PartPose.offsetAndRotation(12.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part113.addOrReplaceChild("base_top_edge3", CubeListBuilder.create()
                .texOffs(241, 5).mirror(false).addBox(-5.0F, 0.0F, -2.0F, 5F, 4F, 2F),
                PartPose.offsetAndRotation(-16.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part101 = root.addOrReplaceChild("chainconnection_upper_back", CubeListBuilder.create()
                .texOffs(164, 0).mirror(false).addBox(-5.0F, 0.0F, -1.5F, 10F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, -24.0F, 16.0F, 0.0F, 3.141592653589793F, 0.0F));
        var part90 = part101.addOrReplaceChild("chainconnection_upper_back_piece2a", CubeListBuilder.create()
                .texOffs(239, 53).mirror(false).addBox(-3.0F, 0.0F, -1.5F, 3F, 2F, 3F),
                PartPose.offsetAndRotation(-2.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part4 = part90.addOrReplaceChild("chainconnection_upper_back_piece2b", CubeListBuilder.create()
                .texOffs(235, 62).mirror(false).addBox(-3.0F, 0.0F, -1.5F, 3F, 3F, 3F),
                PartPose.offsetAndRotation(0.0F, 2.0F, 0.01F, 0.0F, 0.0F, 0.5918411493512771F));
        var part32 = part4.addOrReplaceChild("chain_back_right1a", CubeListBuilder.create()
                .texOffs(26, 61).mirror(false).addBox(-1.0F, 0.0F, -0.5F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.5918411493512771F));
        var part116 = part32.addOrReplaceChild("chain_back_right2a", CubeListBuilder.create()
                .texOffs(27, 62).mirror(false).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(-1.5F, 2.0F, 0.0F, -0.18203784098300857F, 0.0F, -0.6829473363053812F));
        part116.addOrReplaceChild("chain_back_right2d", CubeListBuilder.create()
                .texOffs(120, 63).mirror(false).addBox(-0.5F, 0.0F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
        part116.addOrReplaceChild("chain_back_right2b", CubeListBuilder.create()
                .texOffs(133, 61).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, -1.5F, 0.0F, 0.0F, 0.0F));
        var part104 = part116.addOrReplaceChild("chain_back_right3a", CubeListBuilder.create()
                .texOffs(125, 64).mirror(false).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 1.593485607070823F, 0.0F));
        part104.addOrReplaceChild("chain_back_right3d", CubeListBuilder.create()
                .texOffs(0, 65).mirror(false).addBox(-0.5F, 0.0F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
        part104.addOrReplaceChild("chain_back_right3c", CubeListBuilder.create()
                .texOffs(35, 64).mirror(false).addBox(-0.5F, 0.0F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, 1.5F, 0.0F, 0.0F, 0.0F));
        var part114 = part104.addOrReplaceChild("chain_back_right4a", CubeListBuilder.create()
                .texOffs(18, 66).mirror(false).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 1.2747884856566583F, 0.0F));
        part114.addOrReplaceChild("chain_back_right4d", CubeListBuilder.create()
                .texOffs(5, 67).mirror(false).addBox(-0.5F, 0.0F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
        part114.addOrReplaceChild("chain_back_right4b", CubeListBuilder.create()
                .texOffs(26, 66).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, -1.5F, 0.0F, 0.0F, 0.0F));
        part114.addOrReplaceChild("chain_back_right4c", CubeListBuilder.create()
                .texOffs(30, 66).mirror(false).addBox(-0.5F, 0.0F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, 1.5F, 0.0F, 0.0F, 0.0F));
        var part150 = part114.addOrReplaceChild("chain_back_right5a", CubeListBuilder.create()
                .texOffs(120, 67).mirror(false).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 1.1838568316277536F, 0.0F));
        part150.addOrReplaceChild("chain_back_right5b", CubeListBuilder.create()
                .texOffs(133, 66).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, -1.5F, 0.0F, 0.0F, 0.0F));
        part150.addOrReplaceChild("chain_back_right5d", CubeListBuilder.create()
                .texOffs(125, 68).mirror(false).addBox(-0.5F, 0.0F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part185 = part150.addOrReplaceChild("chain_back_right6a", CubeListBuilder.create()
                .texOffs(235, 68).mirror(false).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.9560913642424937F, 0.0F));
        part185.addOrReplaceChild("chain_back_right6b", CubeListBuilder.create()
                .texOffs(250, 68).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, -1.5F, 0.0F, 0.0F, 0.0F));
        part185.addOrReplaceChild("chain_back_right6c", CubeListBuilder.create()
                .texOffs(0, 69).mirror(false).addBox(-0.5F, 0.0F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, 1.5F, 0.0F, 0.0F, 0.0F));
        part185.addOrReplaceChild("chain_back_right6d", CubeListBuilder.create()
                .texOffs(10, 69).mirror(false).addBox(-0.5F, 0.0F, -1.5F, 1F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
        part150.addOrReplaceChild("chain_back_right5c", CubeListBuilder.create()
                .texOffs(246, 67).mirror(false).addBox(-0.5F, 0.0F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, 1.5F, 0.0F, 0.0F, 0.0F));
        part104.addOrReplaceChild("chain_back_right3b", CubeListBuilder.create()
                .texOffs(251, 63).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, -1.5F, 0.0F, 0.0F, 0.0F));
        part116.addOrReplaceChild("chain_back_right2c", CubeListBuilder.create()
                .texOffs(247, 62).mirror(false).addBox(-0.5F, 0.0F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, 1.5F, 0.0F, 0.0F, 0.0F));
        var part161 = part32.addOrReplaceChild("chain_back_right1b", CubeListBuilder.create()
                .texOffs(15, 5).mirror(false).addBox(-1.0F, 0.0F, -0.5F, 1F, 1F, 1F),
                PartPose.offsetAndRotation(-1.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part161.addOrReplaceChild("chain_back_right1c", CubeListBuilder.create()
                .texOffs(13, 63).mirror(false).addBox(-1.0F, -2.0F, -1.5F, 1F, 3F, 3F),
                PartPose.offsetAndRotation(-1.0F, 0.0F, 0.01F, 0.0F, 0.0F, 0.0F));
        var part197 = part101.addOrReplaceChild("chainconnection_upper_back_piece1a", CubeListBuilder.create()
                .texOffs(230, 51).mirror(false).addBox(0.0F, 0.0F, -1.5F, 3F, 2F, 3F),
                PartPose.offsetAndRotation(2.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part74 = part197.addOrReplaceChild("chainconnection_upper_back_piece1b", CubeListBuilder.create()
                .texOffs(1, 55).mirror(false).addBox(0.0F, 0.0F, -1.5F, 3F, 3F, 3F),
                PartPose.offsetAndRotation(0.0F, 2.0F, 0.01F, 0.0F, 0.0F, -0.5918411493512771F));
        var part154 = part74.addOrReplaceChild("chain_back_left1a", CubeListBuilder.create()
                .texOffs(180, 42).mirror(false).addBox(0.0F, 0.0F, -0.5F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, -0.5918411493512771F));
        var part63 = part154.addOrReplaceChild("chain_back_left1b", CubeListBuilder.create()
                .texOffs(251, 0).mirror(false).addBox(0.0F, 0.0F, -0.5F, 1F, 1F, 1F),
                PartPose.offsetAndRotation(1.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part63.addOrReplaceChild("chain_back_left1c", CubeListBuilder.create()
                .texOffs(25, 55).mirror(false).addBox(0.0F, -2.0F, -1.5F, 1F, 3F, 3F),
                PartPose.offsetAndRotation(1.0F, 0.0F, 0.01F, 0.0F, 0.0F, 0.0F));
        var part105 = part154.addOrReplaceChild("chain_back_left2a", CubeListBuilder.create()
                .texOffs(13, 55).mirror(false).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(1.5F, 2.0F, 0.0F, -0.18203784098300857F, 0.0F, 0.6829473363053812F));
        part105.addOrReplaceChild("chain_back_left2d", CubeListBuilder.create()
                .texOffs(120, 55).mirror(false).addBox(-0.5F, 0.0F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
        part105.addOrReplaceChild("chain_back_left2b", CubeListBuilder.create()
                .texOffs(140, 51).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, -1.5F, 0.0F, 0.0F, 0.0F));
        part105.addOrReplaceChild("chain_back_left2c", CubeListBuilder.create()
                .texOffs(251, 53).mirror(false).addBox(-0.5F, 0.0F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, 1.5F, 0.0F, 0.0F, 0.0F));
        var part219 = part105.addOrReplaceChild("chain_back_left3a", CubeListBuilder.create()
                .texOffs(125, 56).mirror(false).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 1.593485607070823F, 0.0F));
        part219.addOrReplaceChild("chain_back_left3c", CubeListBuilder.create()
                .texOffs(21, 56).mirror(false).addBox(-0.5F, 0.0F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, 1.5F, 0.0F, 0.0F, 0.0F));
        var part192 = part219.addOrReplaceChild("chain_back_left4a", CubeListBuilder.create()
                .texOffs(243, 58).mirror(false).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 1.2747884856566583F, 0.0F));
        part192.addOrReplaceChild("chain_back_left4d", CubeListBuilder.create()
                .texOffs(10, 59).mirror(false).addBox(-0.5F, 0.0F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part106 = part192.addOrReplaceChild("chain_back_left5a", CubeListBuilder.create()
                .texOffs(120, 59).mirror(false).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 1.0927506446736497F, 0.0F));
        part106.addOrReplaceChild("chain_back_left5d", CubeListBuilder.create()
                .texOffs(125, 60).mirror(false).addBox(-0.5F, 0.0F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part120 = part106.addOrReplaceChild("chain_back_left6a", CubeListBuilder.create()
                .texOffs(0, 61).mirror(false).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.9560913642424937F, 0.0F));
        part120.addOrReplaceChild("chain_back_left6d", CubeListBuilder.create()
                .texOffs(5, 62).mirror(false).addBox(-0.5F, 0.0F, -1.5F, 1F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
        part120.addOrReplaceChild("chain_back_left6c", CubeListBuilder.create()
                .texOffs(22, 61).mirror(false).addBox(-0.5F, 0.0F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, 1.5F, 0.0F, 0.0F, 0.0F));
        part120.addOrReplaceChild("chain_back_left6b", CubeListBuilder.create()
                .texOffs(32, 60).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, -1.5F, 0.0F, 0.0F, 0.0F));
        part106.addOrReplaceChild("chain_back_left5c", CubeListBuilder.create()
                .texOffs(18, 60).mirror(false).addBox(-0.5F, 0.0F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, 1.5F, 0.0F, 0.0F, 0.0F));
        part106.addOrReplaceChild("chain_back_left5b", CubeListBuilder.create()
                .texOffs(36, 59).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, -1.5F, 0.0F, 0.0F, 0.0F));
        part192.addOrReplaceChild("chain_back_left4c", CubeListBuilder.create()
                .texOffs(251, 58).mirror(false).addBox(-0.5F, 0.0F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, 1.5F, 0.0F, 0.0F, 0.0F));
        part192.addOrReplaceChild("chain_back_left4b", CubeListBuilder.create()
                .texOffs(133, 56).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, -1.5F, 0.0F, 0.0F, 0.0F));
        part219.addOrReplaceChild("chain_back_left3b", CubeListBuilder.create()
                .texOffs(33, 55).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, -1.5F, 0.0F, 0.0F, 0.0F));
        part219.addOrReplaceChild("chain_back_left3d", CubeListBuilder.create()
                .texOffs(235, 58).mirror(false).addBox(-0.5F, 0.0F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part166 = root.addOrReplaceChild("lid_base_mid", CubeListBuilder.create()
                .texOffs(0, 148).mirror(false).addBox(-28.5F, 1.0F, -9.5F, 57F, 3F, 19F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part166.addOrReplaceChild("lid_mid_edge1", CubeListBuilder.create()
                .texOffs(120, 56).mirror(false).addBox(-20.5F, 0.0F, -9.5F, 49F, 1F, 17F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part166.addOrReplaceChild("lid_mid_edge3", CubeListBuilder.create()
                .texOffs(28, 12).mirror(false).addBox(-5.0F, 0.0F, 0.0F, 5F, 1F, 4F),
                PartPose.offsetAndRotation(-20.5F, 0.0F, 1.5F, 0.0F, 0.0F, 0.0F));
        part166.addOrReplaceChild("lid_mid_edge4", CubeListBuilder.create()
                .texOffs(138, 12).mirror(false).addBox(0.0F, 0.0F, 0.0F, 12F, 1F, 2F),
                PartPose.offsetAndRotation(16.5F, 0.0F, 7.5F, 0.0F, 0.0F, 0.0F));
        part166.addOrReplaceChild("lid_mid_edge2", CubeListBuilder.create()
                .texOffs(5, 12).mirror(false).addBox(-6.0F, 0.0F, -9.5F, 6F, 1F, 11F),
                PartPose.offsetAndRotation(-20.5F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part191 = root.addOrReplaceChild("lid_base_front", CubeListBuilder.create()
                .texOffs(0, 170).mirror(false).addBox(-28.5F, 0.0F, -17.0F, 55F, 4F, 17F),
                PartPose.offsetAndRotation(0.0F, 4.5F, -9.5F, 0.045553093477052F, 0.0F, 0.0F));
        var part121 = part191.addOrReplaceChild("chainconnection_lower_front_left", CubeListBuilder.create()
                .texOffs(188, 23).mirror(false).addBox(-4.0F, -4.0F, -4.0F, 8F, 4F, 8F),
                PartPose.offsetAndRotation(18.0F, 0.0F, -10.0F, 0.0F, 0.0F, 0.0F));
        part121.addOrReplaceChild("chainconnection_lower_front_lefttop", CubeListBuilder.create()
                .texOffs(138, 15).mirror(false).addBox(-2.5F, -2.0F, -2.5F, 5F, 2F, 5F),
                PartPose.offsetAndRotation(0.0F, -4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part191.addOrReplaceChild("lid_front_edge1", CubeListBuilder.create()
                .texOffs(120, 74).mirror(false).addBox(-28.5F, 0.0F, -2.0F, 50F, 4F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -17.0F, 0.0F, 0.0F, 0.0F));
        part191.addOrReplaceChild("lid_front_edge3", CubeListBuilder.create()
                .texOffs(34, 3).mirror(false).addBox(0.0F, 0.0F, -4.0F, 2F, 2F, 4F),
                PartPose.offsetAndRotation(26.5F, 0.0F, -10.0F, 0.0F, 0.0F, 0.0F));
        var part189 = part191.addOrReplaceChild("chainconnection_lower_front_right", CubeListBuilder.create()
                .texOffs(220, 23).mirror(false).addBox(-4.0F, -4.0F, -4.0F, 8F, 4F, 8F),
                PartPose.offsetAndRotation(-18.0F, 0.0F, -10.0F, 0.0F, 0.0F, 0.0F));
        part189.addOrReplaceChild("chainconnection_lower_front_righttop", CubeListBuilder.create()
                .texOffs(138, 22).mirror(false).addBox(-2.5F, -2.0F, -2.5F, 5F, 2F, 5F),
                PartPose.offsetAndRotation(0.0F, -4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part191.addOrReplaceChild("lid_front_edge2", CubeListBuilder.create()
                .texOffs(156, 12).mirror(false).addBox(0.0F, 0.0F, -10.0F, 2F, 4F, 10F),
                PartPose.offsetAndRotation(26.5F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part194 = root.addOrReplaceChild("chainconnection_upper_left", CubeListBuilder.create()
                .texOffs(190, 0).mirror(false).addBox(-5.0F, 0.0F, -1.5F, 10F, 2F, 3F),
                PartPose.offsetAndRotation(16.0F, -24.0F, 0.0F, 0.0F, -1.5707963267948966F, 0.0F));
        var part87 = part194.addOrReplaceChild("chainconnection_upper_left_piece1a", CubeListBuilder.create()
                .texOffs(1, 71).mirror(false).addBox(0.0F, 0.0F, -1.5F, 3F, 2F, 3F),
                PartPose.offsetAndRotation(2.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part209 = part87.addOrReplaceChild("chainconnection_upper_left_piece1b", CubeListBuilder.create()
                .texOffs(27, 71).mirror(false).addBox(0.0F, 0.0F, -1.5F, 3F, 3F, 3F),
                PartPose.offsetAndRotation(0.0F, 2.0F, 0.01F, 0.0F, 0.0F, -0.5918411493512771F));
        var part112 = part209.addOrReplaceChild("chain_left_left1a", CubeListBuilder.create()
                .texOffs(36, 69).mirror(false).addBox(0.0F, 0.0F, -0.5F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, -0.5918411493512771F));
        var part9 = part112.addOrReplaceChild("chain_left_left1b", CubeListBuilder.create()
                .texOffs(42, 5).mirror(false).addBox(0.0F, 0.0F, -0.5F, 1F, 1F, 1F),
                PartPose.offsetAndRotation(1.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part9.addOrReplaceChild("chain_left_left1c", CubeListBuilder.create()
                .texOffs(10, 74).mirror(false).addBox(0.0F, -2.0F, -1.5F, 1F, 3F, 3F),
                PartPose.offsetAndRotation(1.0F, 0.0F, 0.01F, 0.0F, 0.0F, 0.0F));
        var part223 = part112.addOrReplaceChild("chain_left_left2a", CubeListBuilder.create()
                .texOffs(240, 69).mirror(false).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(1.5F, 2.0F, 0.0F, -0.091106186954104F, 0.136659280431156F, 0.5918411493512771F));
        part223.addOrReplaceChild("chain_left_left2c", CubeListBuilder.create()
                .texOffs(224, 74).mirror(false).addBox(-0.5F, 0.0F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, 1.5F, 0.0F, 0.0F, 0.0F));
        part223.addOrReplaceChild("chain_left_left2d", CubeListBuilder.create()
                .texOffs(228, 74).mirror(false).addBox(-0.5F, 0.0F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
        part223.addOrReplaceChild("chain_left_left2b", CubeListBuilder.create()
                .texOffs(251, 73).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, -1.5F, 0.0F, 0.0F, 0.0F));
        var part109 = part223.addOrReplaceChild("chain_left_left3a", CubeListBuilder.create()
                .texOffs(236, 74).mirror(false).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.8651597102135892F, 0.0F));
        var part1 = part109.addOrReplaceChild("chain_left_left4a", CubeListBuilder.create()
                .texOffs(245, 76).mirror(false).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 1.3658946726107624F, 0.0F));
        var part25 = part1.addOrReplaceChild("chain_left_left5a", CubeListBuilder.create()
                .texOffs(5, 78).mirror(false).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 1.3658946726107624F, 0.0F));
        part25.addOrReplaceChild("chain_left_left5d", CubeListBuilder.create()
                .texOffs(235, 78).mirror(false).addBox(-0.5F, 0.0F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
        part25.addOrReplaceChild("chain_left_left5b", CubeListBuilder.create()
                .texOffs(227, 78).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, -1.5F, 0.0F, 0.0F, 0.0F));
        var part133 = part25.addOrReplaceChild("chain_left_left6a", CubeListBuilder.create()
                .texOffs(240, 79).mirror(false).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 1.0927506446736497F, 0.0F));
        part133.addOrReplaceChild("chain_left_left6d", CubeListBuilder.create()
                .texOffs(17, 80).mirror(false).addBox(-0.5F, 0.0F, -1.5F, 1F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
        part133.addOrReplaceChild("chain_left_left6c", CubeListBuilder.create()
                .texOffs(13, 80).mirror(false).addBox(-0.5F, 0.0F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, 1.5F, 0.0F, 0.0F, 0.0F));
        part133.addOrReplaceChild("chain_left_left6b", CubeListBuilder.create()
                .texOffs(223, 79).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, -1.5F, 0.0F, 0.0F, 0.0F));
        part25.addOrReplaceChild("chain_left_left5c", CubeListBuilder.create()
                .texOffs(231, 78).mirror(false).addBox(-0.5F, 0.0F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, 1.5F, 0.0F, 0.0F, 0.0F));
        part1.addOrReplaceChild("chain_left_left4d", CubeListBuilder.create()
                .texOffs(30, 77).mirror(false).addBox(-0.5F, 0.0F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
        part1.addOrReplaceChild("chain_left_left4c", CubeListBuilder.create()
                .texOffs(26, 77).mirror(false).addBox(-0.5F, 0.0F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, 1.5F, 0.0F, 0.0F, 0.0F));
        part1.addOrReplaceChild("chain_left_left4b", CubeListBuilder.create()
                .texOffs(4, 76).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, -1.5F, 0.0F, 0.0F, 0.0F));
        part109.addOrReplaceChild("chain_left_left3b", CubeListBuilder.create()
                .texOffs(244, 74).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, -1.5F, 0.0F, 0.0F, 0.0F));
        part109.addOrReplaceChild("chain_left_left3d", CubeListBuilder.create()
                .texOffs(18, 76).mirror(false).addBox(-0.5F, 0.0F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
        part109.addOrReplaceChild("chain_left_left3c", CubeListBuilder.create()
                .texOffs(0, 76).mirror(false).addBox(-0.5F, 0.0F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, 1.5F, 0.0F, 0.0F, 0.0F));
        var part238 = part194.addOrReplaceChild("chainconnection_upper_left_piece2a", CubeListBuilder.create()
                .texOffs(15, 71).mirror(false).addBox(-3.0F, 0.0F, -1.5F, 3F, 2F, 3F),
                PartPose.offsetAndRotation(-2.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part5 = part238.addOrReplaceChild("chainconnection_upper_left_piece2b", CubeListBuilder.create()
                .texOffs(192, 80).mirror(false).addBox(-3.0F, 0.0F, -1.5F, 3F, 3F, 3F),
                PartPose.offsetAndRotation(0.0F, 2.0F, 0.01F, 0.0F, 0.0F, 0.5918411493512771F));
        var part61 = part5.addOrReplaceChild("chain_left_right1a", CubeListBuilder.create()
                .texOffs(204, 80).mirror(false).addBox(-1.0F, 0.0F, -0.5F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.5918411493512771F));
        var part67 = part61.addOrReplaceChild("chain_left_right2a", CubeListBuilder.create()
                .texOffs(208, 80).mirror(false).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(-1.5F, 2.0F, 0.0F, -0.091106186954104F, 0.0F, -0.5918411493512771F));
        var part2 = part67.addOrReplaceChild("chain_left_right3a", CubeListBuilder.create()
                .texOffs(4, 82).mirror(false).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 1.593485607070823F, 0.0F));
        part2.addOrReplaceChild("chain_left_right3d", CubeListBuilder.create()
                .texOffs(22, 82).mirror(false).addBox(-0.5F, 0.0F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
        part2.addOrReplaceChild("chain_left_right3c", CubeListBuilder.create()
                .texOffs(234, 82).mirror(false).addBox(-0.5F, 0.0F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, 1.5F, 0.0F, 0.0F, 0.0F));
        var part145 = part2.addOrReplaceChild("chain_left_right4a", CubeListBuilder.create()
                .texOffs(217, 82).mirror(false).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 1.0927506446736497F, 0.0F));
        part145.addOrReplaceChild("chain_left_right4d", CubeListBuilder.create()
                .texOffs(238, 83).mirror(false).addBox(-0.5F, 0.0F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part102 = part145.addOrReplaceChild("chain_left_right5a", CubeListBuilder.create()
                .texOffs(201, 84).mirror(false).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 1.0927506446736497F, 0.0F));
        part102.addOrReplaceChild("chain_left_right5d", CubeListBuilder.create()
                .texOffs(9, 85).mirror(false).addBox(-0.5F, 0.0F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
        part102.addOrReplaceChild("chain_left_right5b", CubeListBuilder.create()
                .texOffs(209, 84).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, -1.5F, 0.0F, 0.0F, 0.0F));
        var part183 = part102.addOrReplaceChild("chain_left_right6a", CubeListBuilder.create()
                .texOffs(17, 85).mirror(false).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.8196066167365371F, 0.0F));
        part183.addOrReplaceChild("chain_left_right6d", CubeListBuilder.create()
                .texOffs(4, 86).mirror(false).addBox(-0.5F, 0.0F, -1.5F, 1F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
        part183.addOrReplaceChild("chain_left_right6c", CubeListBuilder.create()
                .texOffs(0, 86).mirror(false).addBox(-0.5F, 0.0F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, 1.5F, 0.0F, 0.0F, 0.0F));
        part183.addOrReplaceChild("chain_left_right6b", CubeListBuilder.create()
                .texOffs(29, 85).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, -1.5F, 0.0F, 0.0F, 0.0F));
        part102.addOrReplaceChild("chain_left_right5c", CubeListBuilder.create()
                .texOffs(213, 84).mirror(false).addBox(-0.5F, 0.0F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, 1.5F, 0.0F, 0.0F, 0.0F));
        part145.addOrReplaceChild("chain_left_right4c", CubeListBuilder.create()
                .texOffs(230, 83).mirror(false).addBox(-0.5F, 0.0F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, 1.5F, 0.0F, 0.0F, 0.0F));
        part145.addOrReplaceChild("chain_left_right4b", CubeListBuilder.create()
                .texOffs(226, 83).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, -1.5F, 0.0F, 0.0F, 0.0F));
        part2.addOrReplaceChild("chain_left_right3b", CubeListBuilder.create()
                .texOffs(35, 81).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, -1.5F, 0.0F, 0.0F, 0.0F));
        part67.addOrReplaceChild("chain_left_right2d", CubeListBuilder.create()
                .texOffs(27, 81).mirror(false).addBox(-0.5F, 0.0F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
        part67.addOrReplaceChild("chain_left_right2c", CubeListBuilder.create()
                .texOffs(0, 81).mirror(false).addBox(-0.5F, 0.0F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, 1.5F, 0.0F, 0.0F, 0.0F));
        part67.addOrReplaceChild("chain_left_right2b", CubeListBuilder.create()
                .texOffs(216, 80).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, -1.5F, 0.0F, 0.0F, 0.0F));
        var part174 = part61.addOrReplaceChild("chain_left_right1b", CubeListBuilder.create()
                .texOffs(138, 5).mirror(false).addBox(-1.0F, 0.0F, -0.5F, 1F, 1F, 1F),
                PartPose.offsetAndRotation(-1.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part174.addOrReplaceChild("chain_left_right1c", CubeListBuilder.create()
                .texOffs(245, 80).mirror(false).addBox(-1.0F, -2.0F, -1.5F, 1F, 3F, 3F),
                PartPose.offsetAndRotation(-1.0F, 0.0F, 0.01F, 0.0F, 0.0F, 0.0F));
        var part210 = root.addOrReplaceChild("topconnection_right1", CubeListBuilder.create()
                .texOffs(216, 0).mirror(false).addBox(0.0F, 0.01F, -3.0F, 5F, 2F, 3F),
                PartPose.offsetAndRotation(-14.5F, -24.0F, -2.0F, 0.0F, 0.2617993877991494F, 0.0F));
        var part162 = part210.addOrReplaceChild("topconnection_right2", CubeListBuilder.create()
                .texOffs(120, 86).mirror(false).addBox(0.0F, 0.0F, -3.0F, 9F, 2F, 3F),
                PartPose.offsetAndRotation(5.0F, 0.0F, 0.0F, 0.0F, 0.5235987755982988F, 0.0F));
        part162.addOrReplaceChild("topconnection_right3", CubeListBuilder.create()
                .texOffs(144, 86).mirror(false).addBox(0.0F, 0.01F, -3.0F, 5F, 2F, 3F),
                PartPose.offsetAndRotation(9.0F, 0.0F, 0.0F, 0.0F, 0.5235987755982988F, 0.0F));
        var part221 = root.addOrReplaceChild("chainconnection_upper_front", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-5.0F, 0.0F, -1.5F, 10F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, -24.0F, -16.0F, 0.0F, 0.0F, 0.0F));
        var part13 = part221.addOrReplaceChild("chainconnection_upper_front_piece1a", CubeListBuilder.create()
                .texOffs(170, 12).mirror(false).addBox(0.0F, 0.0F, -1.5F, 3F, 2F, 3F),
                PartPose.offsetAndRotation(2.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part158 = part13.addOrReplaceChild("chainconnection_upper_front_piece1b", CubeListBuilder.create()
                .texOffs(28, 17).mirror(false).addBox(0.0F, 0.0F, -1.5F, 3F, 3F, 3F),
                PartPose.offsetAndRotation(0.0F, 2.0F, 0.01F, 0.0F, 0.0F, -0.5918411493512771F));
        var part94 = part158.addOrReplaceChild("chain_front_left1a", CubeListBuilder.create()
                .texOffs(32, 0).mirror(false).addBox(0.0F, 0.0F, -0.5F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, -0.5918411493512771F));
        var part108 = part94.addOrReplaceChild("chain_front_left2a", CubeListBuilder.create()
                .texOffs(10, 5).mirror(false).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(1.5F, 2.0F, 0.0F, -0.18203784098300857F, 0.0F, 0.6829473363053812F));
        part108.addOrReplaceChild("chain_front_left2b", CubeListBuilder.create()
                .texOffs(42, 0).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, -1.5F, 0.0F, 0.0F, 0.0F));
        part108.addOrReplaceChild("chain_front_left2c", CubeListBuilder.create()
                .texOffs(0, 5).mirror(false).addBox(-0.5F, 0.0F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, 1.5F, 0.0F, 0.0F, 0.0F));
        var part200 = part108.addOrReplaceChild("chain_front_left3a", CubeListBuilder.create()
                .texOffs(235, 8).mirror(false).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 1.3203415791337103F, 0.0F));
        part200.addOrReplaceChild("chain_front_left3b", CubeListBuilder.create()
                .texOffs(42, 9).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, -1.5F, 0.0F, 0.0F, 0.0F));
        part200.addOrReplaceChild("chain_front_left3d", CubeListBuilder.create()
                .texOffs(170, 17).mirror(false).addBox(-0.5F, 0.0F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
        part200.addOrReplaceChild("chain_front_left3c", CubeListBuilder.create()
                .texOffs(12, 14).mirror(false).addBox(-0.5F, 0.0F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, 1.5F, 0.0F, 0.0F, 0.0F));
        var part131 = part200.addOrReplaceChild("chain_front_left4a", CubeListBuilder.create()
                .texOffs(175, 18).mirror(false).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 1.1838568316277536F, 0.0F));
        part131.addOrReplaceChild("chain_front_left4b", CubeListBuilder.create()
                .texOffs(138, 15).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, -1.5F, 0.0F, 0.0F, 0.0F));
        var part117 = part131.addOrReplaceChild("chain_front_left5a", CubeListBuilder.create()
                .texOffs(8, 19).mirror(false).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 1.3658946726107624F, 0.0F));
        part117.addOrReplaceChild("chain_front_left5c", CubeListBuilder.create()
                .texOffs(40, 17).mirror(false).addBox(-0.5F, 0.0F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, 1.5F, 0.0F, 0.0F, 0.0F));
        part117.addOrReplaceChild("chain_front_left5b", CubeListBuilder.create()
                .texOffs(248, 16).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, -1.5F, 0.0F, 0.0F, 0.0F));
        var part172 = part117.addOrReplaceChild("chain_front_left6a", CubeListBuilder.create()
                .texOffs(38, 22).mirror(false).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.9560913642424937F, 0.0F));
        part172.addOrReplaceChild("chain_front_left6b", CubeListBuilder.create()
                .texOffs(138, 22).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, -1.5F, 0.0F, 0.0F, 0.0F));
        part172.addOrReplaceChild("chain_front_left6d", CubeListBuilder.create()
                .texOffs(188, 23).mirror(false).addBox(-0.5F, 0.0F, -1.5F, 1F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
        part172.addOrReplaceChild("chain_front_left6c", CubeListBuilder.create()
                .texOffs(180, 22).mirror(false).addBox(-0.5F, 0.0F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, 1.5F, 0.0F, 0.0F, 0.0F));
        part117.addOrReplaceChild("chain_front_left5d", CubeListBuilder.create()
                .texOffs(245, 21).mirror(false).addBox(-0.5F, 0.0F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
        part131.addOrReplaceChild("chain_front_left4d", CubeListBuilder.create()
                .texOffs(0, 19).mirror(false).addBox(-0.5F, 0.0F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
        part131.addOrReplaceChild("chain_front_left4c", CubeListBuilder.create()
                .texOffs(153, 15).mirror(false).addBox(-0.5F, 0.0F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, 1.5F, 0.0F, 0.0F, 0.0F));
        part108.addOrReplaceChild("chain_front_left2d", CubeListBuilder.create()
                .texOffs(230, 7).mirror(false).addBox(-0.5F, 0.0F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part110 = part94.addOrReplaceChild("chain_front_left1b", CubeListBuilder.create()
                .texOffs(36, 0).mirror(false).addBox(0.0F, 0.0F, -0.5F, 1F, 1F, 1F),
                PartPose.offsetAndRotation(1.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part110.addOrReplaceChild("chain_front_left1c", CubeListBuilder.create()
                .texOffs(158, 15).mirror(false).addBox(0.0F, -2.0F, -1.5F, 1F, 3F, 3F),
                PartPose.offsetAndRotation(1.0F, 0.0F, 0.01F, 0.0F, 0.0F, 0.0F));
        var part140 = part221.addOrReplaceChild("chainconnection_upper_front_piece2a", CubeListBuilder.create()
                .texOffs(0, 14).mirror(false).addBox(-3.0F, 0.0F, -1.5F, 3F, 2F, 3F),
                PartPose.offsetAndRotation(-2.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part69 = part140.addOrReplaceChild("chainconnection_upper_front_piece2b", CubeListBuilder.create()
                .texOffs(212, 23).mirror(false).addBox(-3.0F, 0.0F, -1.5F, 3F, 3F, 3F),
                PartPose.offsetAndRotation(0.0F, 2.0F, 0.01F, 0.0F, 0.0F, 0.5918411493512771F));
        var part129 = part69.addOrReplaceChild("chain_front_right1a", CubeListBuilder.create()
                .texOffs(28, 12).mirror(false).addBox(-1.0F, 0.0F, -0.5F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.5918411493512771F));
        var part103 = part129.addOrReplaceChild("chain_front_right2a", CubeListBuilder.create()
                .texOffs(244, 25).mirror(false).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(-1.5F, 2.0F, 0.0F, -0.18203784098300857F, 0.0F, -0.6829473363053812F));
        part103.addOrReplaceChild("chain_front_right2c", CubeListBuilder.create()
                .texOffs(40, 26).mirror(false).addBox(-0.5F, 0.0F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, 1.5F, 0.0F, 0.0F, 0.0F));
        var part201 = part103.addOrReplaceChild("chain_front_right3a", CubeListBuilder.create()
                .texOffs(146, 29).mirror(false).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 1.593485607070823F, 0.0F));
        part201.addOrReplaceChild("chain_front_right3c", CubeListBuilder.create()
                .texOffs(177, 26).mirror(false).addBox(-0.5F, 0.0F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, 1.5F, 0.0F, 0.0F, 0.0F));
        var part39 = part201.addOrReplaceChild("chain_front_right4a", CubeListBuilder.create()
                .texOffs(146, 33).mirror(false).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 1.3203415791337103F, 0.0F));
        part39.addOrReplaceChild("chain_front_right4c", CubeListBuilder.create()
                .texOffs(154, 29).mirror(false).addBox(-0.5F, 0.0F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, 1.5F, 0.0F, 0.0F, 0.0F));
        part39.addOrReplaceChild("chain_front_right4d", CubeListBuilder.create()
                .texOffs(162, 33).mirror(false).addBox(-0.5F, 0.0F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part138 = part39.addOrReplaceChild("chain_front_right5a", CubeListBuilder.create()
                .texOffs(170, 33).mirror(false).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 1.0927506446736497F, 0.0F));
        part138.addOrReplaceChild("chain_front_right5c", CubeListBuilder.create()
                .texOffs(154, 34).mirror(false).addBox(-0.5F, 0.0F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, 1.5F, 0.0F, 0.0F, 0.0F));
        part138.addOrReplaceChild("chain_front_right5d", CubeListBuilder.create()
                .texOffs(32, 35).mirror(false).addBox(-0.5F, 0.0F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part149 = part138.addOrReplaceChild("chain_front_right6a", CubeListBuilder.create()
                .texOffs(188, 35).mirror(false).addBox(-0.5F, -0.5F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.9560913642424937F, 0.0F));
        part149.addOrReplaceChild("chain_front_right6b", CubeListBuilder.create()
                .texOffs(251, 34).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, -1.5F, 0.0F, 0.0F, 0.0F));
        part149.addOrReplaceChild("chain_front_right6c", CubeListBuilder.create()
                .texOffs(40, 35).mirror(false).addBox(-0.5F, 0.0F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, 1.5F, 0.0F, 0.0F, 0.0F));
        part149.addOrReplaceChild("chain_front_right6d", CubeListBuilder.create()
                .texOffs(212, 35).mirror(false).addBox(-0.5F, 0.0F, -1.5F, 1F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
        part138.addOrReplaceChild("chain_front_right5b", CubeListBuilder.create()
                .texOffs(178, 33).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, -1.5F, 0.0F, 0.0F, 0.0F));
        part39.addOrReplaceChild("chain_front_right4b", CubeListBuilder.create()
                .texOffs(24, 28).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, -1.5F, 0.0F, 0.0F, 0.0F));
        part201.addOrReplaceChild("chain_front_right3b", CubeListBuilder.create()
                .texOffs(162, 26).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, -1.5F, 0.0F, 0.0F, 0.0F));
        part201.addOrReplaceChild("chain_front_right3d", CubeListBuilder.create()
                .texOffs(138, 33).mirror(false).addBox(-0.5F, 0.0F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
        part103.addOrReplaceChild("chain_front_right2d", CubeListBuilder.create()
                .texOffs(138, 29).mirror(false).addBox(-0.5F, 0.0F, -1.5F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.5F, 0.0F, 0.0F, 0.0F, 0.0F));
        part103.addOrReplaceChild("chain_front_right2b", CubeListBuilder.create()
                .texOffs(224, 23).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, -1.5F, 0.0F, 0.0F, 0.0F));
        var part181 = part129.addOrReplaceChild("chain_front_right1b", CubeListBuilder.create()
                .texOffs(161, 0).mirror(false).addBox(-1.0F, 0.0F, -0.5F, 1F, 1F, 1F),
                PartPose.offsetAndRotation(-1.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part181.addOrReplaceChild("chain_front_right1c", CubeListBuilder.create()
                .texOffs(0, 28).mirror(false).addBox(-1.0F, -2.0F, -1.5F, 1F, 3F, 3F),
                PartPose.offsetAndRotation(-1.0F, 0.0F, 0.01F, 0.0F, 0.0F, 0.0F));
        var part241 = root.addOrReplaceChild("base_bottom", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-24.0F, 0.0F, -24.0F, 46F, 5F, 46F),
                PartPose.offsetAndRotation(0.0F, 19.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part27 = part241.addOrReplaceChild("base_bottom_edge1", CubeListBuilder.create()
                .texOffs(147, 14).mirror(false).addBox(0.0F, 0.0F, -24.0F, 2F, 5F, 37F),
                PartPose.offsetAndRotation(22.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part27.addOrReplaceChild("base_bottom_edge2", CubeListBuilder.create()
                .texOffs(0, 5).mirror(false).addBox(0.0F, 0.0F, 0.0F, 2F, 3F, 6F),
                PartPose.offsetAndRotation(0.0F, 2.0F, 13.0F, 0.0F, 0.0F, 0.0F));
        var part235 = part241.addOrReplaceChild("base_bottom_edge3", CubeListBuilder.create()
                .texOffs(138, 7).mirror(false).addBox(-24.0F, 0.0F, 0.0F, 44F, 3F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 22.0F, 0.0F, 0.0F, 0.0F));
        part235.addOrReplaceChild("base_bottom_edge4", CubeListBuilder.create()
                .texOffs(188, 12).mirror(false).addBox(-24.0F, 0.0F, 0.0F, 31F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(T entity, float swing, float speed, float age, float yaw, float pitch) {
    }
}
