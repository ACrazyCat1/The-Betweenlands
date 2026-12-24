package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelAnadia<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelAnadia(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part0 = root.addOrReplaceChild("set1_body_main", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 0F, 0F),
                PartPose.offsetAndRotation(0.0F, 15.0F, -3.0F, 0.0F, 0.0F, 0.0F));
        var part6 = part0.addOrReplaceChild("set1_body_bass", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-2.0F, 0.0F, 0.0F, 4F, 6F, 6F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part2 = part6.addOrReplaceChild("set1_pectoralfin_right1a", CubeListBuilder.create()
                .texOffs(7, 33).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 2F, 3F),
                PartPose.offsetAndRotation(-2.0F, 4.0F, 1.0F, -0.5009094953223726F, -0.6373942428283291F, 0.0F));
        part2.addOrReplaceChild("set1_pectoralfin_right1b", CubeListBuilder.create()
                .texOffs(7, 37).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.0F, -0.4553564018453205F, 0.0F));
        part6.addOrReplaceChild("set1_connectionfix", CubeListBuilder.create()
                .texOffs(0, 13).mirror(false).addBox(-2.0F, 0.0F, -2.0F, 4F, 1F, 2F),
                PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part9 = part6.addOrReplaceChild("set1_body_back", CubeListBuilder.create()
                .texOffs(0, 17).mirror(false).addBox(-2.0F, 0.0F, 0.0F, 4F, 5F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 6.0F, 0.0F, 0.0F, 0.0F));
        part9.addOrReplaceChild("set1_pelvicfin_right1", CubeListBuilder.create()
                .texOffs(5, 27).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 2F, 2F),
                PartPose.offsetAndRotation(-2.0F, 5.0F, 1.0F, 0.31869712141416456F, 0.0F, 0.27314402793711257F));
        part9.addOrReplaceChild("set1_pelvicfin_left1", CubeListBuilder.create()
                .texOffs(0, 27).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 2F, 2F),
                PartPose.offsetAndRotation(2.0F, 5.0F, 1.0F, 0.31869712141416456F, 0.0F, -0.27314402793711257F));
        part6.addOrReplaceChild("set1_dorsalfin1", CubeListBuilder.create()
                .texOffs(0, 24).mirror(false).addBox(0.0F, -3.0F, 0.0F, 0F, 3F, 8F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, -0.136659280431156F, 0.0F, 0.0F));
        var part20 = part6.addOrReplaceChild("set1_pectoralfin_left1a", CubeListBuilder.create()
                .texOffs(0, 33).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 2F, 3F),
                PartPose.offsetAndRotation(2.0F, 4.0F, 1.0F, -0.5009094953223726F, 0.6373942428283291F, 0.0F));
        part20.addOrReplaceChild("set1_pectoralfin_left1b", CubeListBuilder.create()
                .texOffs(0, 37).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.0F, 0.4553564018453205F, 0.0F));
        var part1 = root.addOrReplaceChild("set1_tail_main", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 0F, 0F),
                PartPose.offsetAndRotation(0.0F, 15.0F, 7.0F, 0.0F, 0.0F, 0.0F));
        var part15 = part1.addOrReplaceChild("set1_tail_bass", CubeListBuilder.create()
                .texOffs(42, 0).mirror(false).addBox(-1.5F, 0.0F, 0.0F, 3F, 4F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.136659280431156F, 0.0F, 0.0F));
        part15.addOrReplaceChild("set1_analfin1", CubeListBuilder.create()
                .texOffs(53, 13).mirror(false).addBox(0.0F, -1.0F, 0.0F, 0F, 3F, 4F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 2.0F, -0.22759093446006054F, 0.0F, 0.0F));
        var part24 = part15.addOrReplaceChild("set1_tail_back", CubeListBuilder.create()
                .texOffs(42, 9).mirror(false).addBox(-1.0F, 0.0F, -1.0F, 2F, 3F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.091106186954104F, 0.0F, 0.0F));
        part24.addOrReplaceChild("set1_caudalfin1", CubeListBuilder.create()
                .texOffs(42, 12).mirror(false).addBox(0.0F, -1.0F, 0.0F, 0F, 5F, 5F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.0F, 0.0F, 0.0F));
        var part25 = root.addOrReplaceChild("set1_head_main", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 0F, 0F),
                PartPose.offsetAndRotation(0.0F, 15.0F, -3.0F, 0.0F, 0.0F, 0.0F));
        var part21 = part25.addOrReplaceChild("set1_head_bass", CubeListBuilder.create()
                .texOffs(22, 0).mirror(false).addBox(-2.5F, 0.0F, -4.0F, 5F, 5F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.36425021489121656F, 0.0F, 0.0F));
        var part13 = part21.addOrReplaceChild("set1_head_2", CubeListBuilder.create()
                .texOffs(22, 10).mirror(false).addBox(-2.51F, 0.0F, -2.0F, 5F, 4F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -4.0F, 0.5009094953223726F, 0.0F, 0.0F));
        var part4 = part13.addOrReplaceChild("set1_sensorything_right1a", CubeListBuilder.create()
                .texOffs(27, 21).mirror(false).addBox(0.0F, 0.0F, -2.0F, 0F, 2F, 2F),
                PartPose.offsetAndRotation(-2.5F, 0.0F, -2.0F, 0.0F, 0.22759093446006054F, 0.0F));
        part4.addOrReplaceChild("set1_sensorything_right1b", CubeListBuilder.create()
                .texOffs(27, 24).mirror(false).addBox(0.0F, 0.0F, -2.0F, 0F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, 0.0F, 0.22759093446006054F, 0.0F));
        var part7 = part13.addOrReplaceChild("set1_sensorything_left1a", CubeListBuilder.create()
                .texOffs(22, 21).mirror(false).addBox(0.0F, 0.0F, -2.0F, 0F, 2F, 2F),
                PartPose.offsetAndRotation(2.5F, 0.0F, -2.0F, 0.0F, -0.22759093446006054F, 0.0F));
        part7.addOrReplaceChild("set1_sensorything_left1b", CubeListBuilder.create()
                .texOffs(22, 24).mirror(false).addBox(0.0F, 0.0F, -2.0F, 0F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, 0.0F, -0.22759093446006054F, 0.0F));
        part13.addOrReplaceChild("set1_sensorything_left2", CubeListBuilder.create()
                .texOffs(22, 27).mirror(false).addBox(0.0F, 0.0F, -2.0F, 0F, 2F, 2F),
                PartPose.offsetAndRotation(2.5F, 2.0F, -2.0F, 0.0F, -0.40980330836826856F, 0.0F));
        part13.addOrReplaceChild("set1_sensorything_right2", CubeListBuilder.create()
                .texOffs(27, 27).mirror(false).addBox(0.0F, 0.0F, -2.0F, 0F, 2F, 2F),
                PartPose.offsetAndRotation(-2.5F, 2.0F, -2.0F, 0.0F, 0.40980330836826856F, 0.0F));
        part21.addOrReplaceChild("set1_jaw", CubeListBuilder.create()
                .texOffs(22, 17).mirror(false).addBox(-2.0F, -1.0F, -4.0F, 4F, 1F, 4F),
                PartPose.offsetAndRotation(0.0F, 5.0F, -4.0F, -0.6373942428283291F, 0.0F, 0.0F));
        var part35 = root.addOrReplaceChild("set2_tail_main", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 0F, 0F),
                PartPose.offsetAndRotation(0.0F, 15.0F, 7.0F, 0.0F, 0.0F, 0.0F));
        var part41 = part35.addOrReplaceChild("set2_tail_bass", CubeListBuilder.create()
                .texOffs(48, 0).mirror(false).addBox(-1.5F, 0.0F, 0.0F, 3F, 4F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.136659280431156F, 0.0F, 0.0F));
        var part26 = part41.addOrReplaceChild("set2_tail_back", CubeListBuilder.create()
                .texOffs(48, 8).mirror(false).addBox(-1.0F, 0.0F, -1.0F, 2F, 3F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.136659280431156F, 0.0F, 0.0F));
        part26.addOrReplaceChild("set2_caudalfin1", CubeListBuilder.create()
                .texOffs(48, 9).mirror(false).addBox(0.0F, -1.0F, 0.0F, 0F, 6F, 6F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, -0.091106186954104F, 0.0F, 0.0F));
        part41.addOrReplaceChild("set2_analfin1", CubeListBuilder.create()
                .texOffs(48, 19).mirror(false).addBox(0.0F, -1.0F, 0.0F, 0F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 1.0F, -0.27314402793711257F, 0.0F, 0.0F));
        var part43 = root.addOrReplaceChild("set2_body_main", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 0F, 0F),
                PartPose.offsetAndRotation(0.0F, 15.0F, -3.0F, 0.0F, 0.0F, 0.0F));
        var part40 = part43.addOrReplaceChild("set2_body_bass", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-2.0F, 0.0F, 0.0F, 4F, 6F, 8F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part31 = part40.addOrReplaceChild("set2_body_back", CubeListBuilder.create()
                .texOffs(0, 15).mirror(false).addBox(-2.0F, 0.0F, 0.0F, 4F, 5F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 8.0F, 0.0F, 0.0F, 0.0F));
        part31.addOrReplaceChild("set2_pelvicfin_left1", CubeListBuilder.create()
                .texOffs(0, 21).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 2F, 2F),
                PartPose.offsetAndRotation(2.0F, 5.0F, 0.0F, 0.36425021489121656F, 0.0F, -0.40980330836826856F));
        part31.addOrReplaceChild("set2_pelvicfin_right1", CubeListBuilder.create()
                .texOffs(5, 21).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 2F, 2F),
                PartPose.offsetAndRotation(-2.0F, 5.0F, 0.0F, 0.36425021489121656F, 0.0F, 0.40980330836826856F));
        var part38 = part40.addOrReplaceChild("set2_pectoralfin_right1a", CubeListBuilder.create()
                .texOffs(7, 27).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 2F, 2F),
                PartPose.offsetAndRotation(-2.0F, 5.0F, 1.0F, 0.22759093446006054F, 0.136659280431156F, 0.9105382707654417F));
        part38.addOrReplaceChild("set2_pectoralfin_right1b", CubeListBuilder.create()
                .texOffs(7, 29).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.40980330836826856F));
        part40.addOrReplaceChild("set2_connectionfix", CubeListBuilder.create()
                .texOffs(13, 15).mirror(false).addBox(-2.0F, 0.0F, -2.0F, 4F, 1F, 2F),
                PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part46 = part40.addOrReplaceChild("set2_pectoralfin_left1a", CubeListBuilder.create()
                .texOffs(0, 27).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 2F, 2F),
                PartPose.offsetAndRotation(2.0F, 5.0F, 1.0F, 0.22759093446006054F, -0.136659280431156F, -0.9105382707654417F));
        part46.addOrReplaceChild("set2_pectoralfin_left1b", CubeListBuilder.create()
                .texOffs(0, 29).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 0.0F, -0.40980330836826856F));
        part40.addOrReplaceChild("set2_dorsalfin1", CubeListBuilder.create()
                .texOffs(0, 21).mirror(false).addBox(0.0F, -2.0F, 0.0F, 0F, 2F, 5F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 5.0F, -0.136659280431156F, 0.0F, 0.0F));
        var part49 = root.addOrReplaceChild("set2_head_main", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 0F, 0F),
                PartPose.offsetAndRotation(0.0F, 15.0F, -3.0F, 0.0F, 0.0F, 0.0F));
        var part36 = part49.addOrReplaceChild("set2_head_bass", CubeListBuilder.create()
                .texOffs(26, 0).mirror(false).addBox(-2.5F, 0.0F, -5.0F, 5F, 5F, 5F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.36425021489121656F, 0.0F, 0.0F));
        part36.addOrReplaceChild("set2_head_crestright", CubeListBuilder.create()
                .texOffs(33, 33).mirror(false).addBox(-1.0F, 0.0F, -2.0F, 1F, 1F, 2F),
                PartPose.offsetAndRotation(-2.5F, 0.0F, -1.0F, 0.0F, 0.0F, -0.18203784098300857F));
        var part37 = part36.addOrReplaceChild("set2_head_jaw", CubeListBuilder.create()
                .texOffs(26, 21).mirror(false).addBox(-2.0F, -4.0F, 0.0F, 4F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 5.0F, -5.0F, 0.8196066167365371F, 0.0F, 0.0F));
        var part45 = part37.addOrReplaceChild("set2_sensorything_left1a", CubeListBuilder.create()
                .texOffs(25, 27).mirror(false).addBox(0.0F, 0.0F, -2.0F, 2F, 0F, 2F),
                PartPose.offsetAndRotation(0.0F, -4.0F, 0.0F, 0.6373942428283291F, 0.0F, 0.0F));
        part45.addOrReplaceChild("set_sensorything_left1b", CubeListBuilder.create()
                .texOffs(30, 27).mirror(false).addBox(0.0F, 0.0F, -2.0F, 3F, 0F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, -0.31869712141416456F, 0.0F, 0.0F));
        var part50 = part37.addOrReplaceChild("set2_sensorything_right1a", CubeListBuilder.create()
                .texOffs(25, 30).mirror(false).addBox(-2.0F, 0.0F, -2.0F, 2F, 0F, 2F),
                PartPose.offsetAndRotation(0.0F, -4.0F, 0.0F, 0.5462880558742251F, 0.0F, 0.0F));
        part50.addOrReplaceChild("set2_sensorything_right1b", CubeListBuilder.create()
                .texOffs(30, 30).mirror(false).addBox(-3.0F, 0.0F, -2.0F, 3F, 0F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, -0.22759093446006054F, 0.0F, 0.0F));
        var part44 = part36.addOrReplaceChild("set2_head_2", CubeListBuilder.create()
                .texOffs(26, 11).mirror(false).addBox(-2.51F, 0.0F, -2.0F, 5F, 4F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -5.0F, 0.5009094953223726F, 0.0F, 0.0F));
        part44.addOrReplaceChild("set2_sensorything_right2a", CubeListBuilder.create()
                .texOffs(31, 16).mirror(false).addBox(0.0F, 0.0F, -2.0F, 0F, 2F, 2F),
                PartPose.offsetAndRotation(-2.5F, 0.0F, -2.0F, 0.0F, 0.18203784098300857F, 0.0F));
        part44.addOrReplaceChild("set2_sensorything_left2a", CubeListBuilder.create()
                .texOffs(26, 16).mirror(false).addBox(0.0F, 0.0F, -2.0F, 0F, 2F, 2F),
                PartPose.offsetAndRotation(2.5F, 0.0F, -2.0F, 0.0F, -0.18203784098300857F, 0.0F));
        part36.addOrReplaceChild("set2_head_crestleft", CubeListBuilder.create()
                .texOffs(26, 33).mirror(false).addBox(0.0F, 0.0F, -2.0F, 1F, 1F, 2F),
                PartPose.offsetAndRotation(2.5F, 0.0F, -1.0F, 0.0F, 0.0F, 0.18203784098300857F));
        var part65 = root.addOrReplaceChild("set3_tail_main", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 0F, 0F),
                PartPose.offsetAndRotation(0.0F, 15.0F, 7.0F, 0.0F, 0.0F, 0.0F));
        var part78 = part65.addOrReplaceChild("set3_tail_bass", CubeListBuilder.create()
                .texOffs(42, 0).mirror(false).addBox(-1.5F, 0.0F, 0.0F, 3F, 4F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.136659280431156F, 0.0F, 0.0F));
        part78.addOrReplaceChild("set3_analfin1", CubeListBuilder.create()
                .texOffs(0, 30).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 3F, 5F),
                PartPose.offsetAndRotation(0.0F, 3.0F, 1.0F, -0.136659280431156F, 0.0F, 0.0F));
        var part68 = part78.addOrReplaceChild("set3_tail_mid", CubeListBuilder.create()
                .texOffs(42, 9).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 2F, 3F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, -0.136659280431156F, 0.0F, 0.0F));
        var part73 = part68.addOrReplaceChild("set3_tail_back", CubeListBuilder.create()
                .texOffs(42, 17).mirror(false).addBox(-0.5F, -3.0F, 0.0F, 1F, 3F, 3F),
                PartPose.offsetAndRotation(0.0F, 3.0F, 4.0F, 0.136659280431156F, 0.0F, 0.0F));
        part73.addOrReplaceChild("set3_caudalfin1", CubeListBuilder.create()
                .texOffs(42, 17).mirror(false).addBox(0.0F, -4.0F, 0.0F, 0F, 5F, 7F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.136659280431156F, 0.0F, 0.0F));
        var part69 = root.addOrReplaceChild("set3_head_main", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 0F, 0F),
                PartPose.offsetAndRotation(0.0F, 15.0F, -3.0F, 0.0F, 0.0F, 0.0F));
        var part74 = part69.addOrReplaceChild("set3_head_bass", CubeListBuilder.create()
                .texOffs(22, 0).mirror(false).addBox(-2.5F, 0.0F, -4.0F, 5F, 5F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.36425021489121656F, 0.0F, 0.0F));
        part74.addOrReplaceChild("set3_head_side_right", CubeListBuilder.create()
                .texOffs(29, 38).mirror(false).addBox(0.0F, 0.0F, 0.0F, 1F, 1F, 2F),
                PartPose.offsetAndRotation(-2.5F, 5.0F, -4.0F, 0.0F, 0.0F, -0.18203784098300857F));
        var part72 = part74.addOrReplaceChild("set3_head_2", CubeListBuilder.create()
                .texOffs(22, 10).mirror(false).addBox(-2.0F, -5.0F, -3.0F, 4F, 5F, 4F),
                PartPose.offsetAndRotation(0.0F, 5.0F, -4.0F, -0.18203784098300857F, 0.0F, 0.0F));
        var part54 = part72.addOrReplaceChild("set3_head_3", CubeListBuilder.create()
                .texOffs(22, 20).mirror(false).addBox(-2.01F, 0.0F, -2.0F, 4F, 4F, 2F),
                PartPose.offsetAndRotation(0.0F, -5.0F, -3.0F, 0.5009094953223726F, 0.0F, 0.0F));
        var part57 = part54.addOrReplaceChild("set3_sensorything_left1a", CubeListBuilder.create()
                .texOffs(22, 26).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 1F, 1F),
                PartPose.offsetAndRotation(2.0F, 0.0F, -2.0F, 0.0F, 0.0F, -0.8651597102135892F));
        part57.addOrReplaceChild("set3_sensorything_left1b", CubeListBuilder.create()
                .texOffs(22, 27).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.5462880558742251F));
        var part66 = part54.addOrReplaceChild("set3_sensorything_right1a", CubeListBuilder.create()
                .texOffs(27, 26).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 1F, 1F),
                PartPose.offsetAndRotation(-2.0F, 0.0F, -2.0F, 0.0F, 0.0F, 0.8651597102135892F));
        part66.addOrReplaceChild("set3_sensorything_right1b", CubeListBuilder.create()
                .texOffs(27, 27).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, -0.5462880558742251F));
        part72.addOrReplaceChild("set3_head_jaw", CubeListBuilder.create()
                .texOffs(22, 32).mirror(false).addBox(-2.0F, -1.0F, -4.0F, 4F, 1F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, -0.6829473363053812F, 0.0F, 0.0F));
        part74.addOrReplaceChild("set3_head_side_left", CubeListBuilder.create()
                .texOffs(22, 38).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 1F, 1F, 2F),
                PartPose.offsetAndRotation(2.5F, 5.0F, -4.0F, 0.0F, 0.0F, 0.18203784098300857F));
        var part80 = root.addOrReplaceChild("set3_body_main", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 0F, 0F),
                PartPose.offsetAndRotation(0.0F, 15.0F, -3.0F, 0.0F, 0.0F, 0.0F));
        var part79 = part80.addOrReplaceChild("set3_body_bass", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-2.0F, 0.0F, 0.0F, 4F, 6F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part58 = part79.addOrReplaceChild("set3_body_mid", CubeListBuilder.create()
                .texOffs(0, 9).mirror(false).addBox(-2.0F, 0.0F, 0.0F, 4F, 5F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.0F));
        var part56 = part58.addOrReplaceChild("set3_body_back", CubeListBuilder.create()
                .texOffs(0, 19).mirror(false).addBox(-2.0F, 0.0F, 0.0F, 4F, 4F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.0F, 0.0F, 0.0F));
        part56.addOrReplaceChild("set3_pelvicfin_right1", CubeListBuilder.create()
                .texOffs(5, 30).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 2F, 2F),
                PartPose.offsetAndRotation(-2.0F, 4.0F, 0.0F, 0.5009094953223726F, 0.0F, 0.36425021489121656F));
        part56.addOrReplaceChild("set3_pelvicfin_left1", CubeListBuilder.create()
                .texOffs(0, 30).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 2F, 2F),
                PartPose.offsetAndRotation(2.0F, 4.0F, 0.0F, 0.5009094953223726F, 0.0F, -0.36425021489121656F));
        var part59 = part79.addOrReplaceChild("set3_pectoralfin_left1a", CubeListBuilder.create()
                .texOffs(0, 40).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 2F, 2F),
                PartPose.offsetAndRotation(2.0F, 5.0F, 1.0F, 0.4553564018453205F, 0.0F, -0.40980330836826856F));
        part59.addOrReplaceChild("set3_pectoralfin_left1b", CubeListBuilder.create()
                .texOffs(5, 40).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 3F, 2F),
                PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 0.0F, -0.36425021489121656F));
        part79.addOrReplaceChild("set3_connectionfix", CubeListBuilder.create()
                .texOffs(0, 28).mirror(false).addBox(-2.0F, 0.0F, -2.0F, 4F, 1F, 2F),
                PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part79.addOrReplaceChild("set3_dorsalfin1", CubeListBuilder.create()
                .texOffs(0, 29).mirror(false).addBox(0.0F, -2.0F, -10.0F, 0F, 2F, 10F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 10.0F, 0.091106186954104F, 0.0F, 0.0F));
        var part77 = part79.addOrReplaceChild("set3_pectoralfin_right1a", CubeListBuilder.create()
                .texOffs(0, 44).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 2F, 2F),
                PartPose.offsetAndRotation(-2.0F, 5.0F, 1.0F, 0.4553564018453205F, 0.0F, 0.40980330836826856F));
        part77.addOrReplaceChild("set3_pectoralfin_right1b", CubeListBuilder.create()
                .texOffs(5, 44).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 3F, 2F),
                PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.36425021489121656F));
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
