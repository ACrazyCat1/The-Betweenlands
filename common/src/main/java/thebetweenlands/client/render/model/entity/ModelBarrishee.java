package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelBarrishee<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelBarrishee(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part47 = root.addOrReplaceChild("base_rotation_bit", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 0F, 0F),
                PartPose.offsetAndRotation(0.0F, 11.0F, -3.5F, 0.0F, 0.0F, 0.0F));
        var part39 = part47.addOrReplaceChild("belly_1", CubeListBuilder.create()
                .texOffs(105, 0).mirror(false).addBox(-5.5F, -4.0F, -0.5F, 11F, 8F, 9F),
                PartPose.offsetAndRotation(0.0F, 1.1F, 8.5F, -0.6457718232379019F, 0.0F, -0.08726646259971647F));
        var part15 = part39.addOrReplaceChild("belly_2", CubeListBuilder.create()
                .texOffs(146, 0).mirror(false).addBox(-7.5F, -4.5F, 0.0F, 15F, 10F, 11F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 6.0F, 0.5235987755982988F, 0.0F, -0.08726646259971647F));
        part15.addOrReplaceChild("greeble_back", CubeListBuilder.create()
                .texOffs(146, 22).mirror(false).addBox(-3.0F, 0.0F, -4.0F, 6F, 9F, 4F),
                PartPose.offsetAndRotation(0.0F, -3.0F, 11.0F, 0.36425021489121656F, 0.0F, 0.0F));
        var part60 = part15.addOrReplaceChild("greeble2_1", CubeListBuilder.create()
                .texOffs(186, 22).mirror(false).addBox(-2.0F, -4.0F, 0.0F, 4F, 6F, 4F),
                PartPose.offsetAndRotation(-4.5F, -3.0F, 8.5F, -0.7740535232594852F, 0.0F, -0.4553564018453205F));
        part60.addOrReplaceChild("greeble2_2", CubeListBuilder.create()
                .texOffs(186, 33).mirror(false).addBox(-2.01F, -2.0F, 0.0F, 4F, 2F, 4F),
                PartPose.offsetAndRotation(0.0F, -4.0F, 0.0F, -0.18203784098300857F, 0.0F, 0.0F));
        var part66 = part15.addOrReplaceChild("cogbeam", CubeListBuilder.create()
                .texOffs(146, 36).mirror(false).addBox(0.0F, -1.5F, -1.5F, 8F, 3F, 3F),
                PartPose.offsetAndRotation(7.0F, 2.5F, 6.0F, 0.0F, 0.0F, -0.136659280431156F));
        var part12 = part66.addOrReplaceChild("cog2_1", CubeListBuilder.create()
                .texOffs(146, 44).mirror(false).addBox(-1.5F, 4.5F, -2.0F, 3F, 4F, 4F),
                PartPose.offsetAndRotation(5.0F, 0.0F, 0.0F, 0.18203784098300857F, 0.0F, -0.091106186954104F));
        part12.addOrReplaceChild("cog2_fill", CubeListBuilder.create()
                .texOffs(146, 146).mirror(false).addBox(-1.0F, -4.5F, -4.5F, 2F, 9F, 9F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part82 = part12.addOrReplaceChild("cog2_2", CubeListBuilder.create()
                .texOffs(146, 53).mirror(false).addBox(0.0F, -3.0F, -4.0F, 3F, 3F, 4F),
                PartPose.offsetAndRotation(-1.49F, 7.5F, -2.0F, -0.5235987755982988F, 0.0F, 0.0F));
        var part2 = part82.addOrReplaceChild("cog2_3", CubeListBuilder.create()
                .texOffs(146, 61).mirror(false).addBox(0.0F, -3.0F, -4.0F, 3F, 4F, 4F),
                PartPose.offsetAndRotation(0.01F, 0.0F, -4.0F, -0.5235987755982988F, 0.0F, 0.0F));
        var part57 = part2.addOrReplaceChild("cog2_4", CubeListBuilder.create()
                .texOffs(146, 70).mirror(false).addBox(0.0F, -3.0F, -4.0F, 3F, 3F, 4F),
                PartPose.offsetAndRotation(0.01F, 0.0F, -4.0F, -0.5235987755982988F, 0.0F, 0.0F));
        var part27 = part57.addOrReplaceChild("cog2_5", CubeListBuilder.create()
                .texOffs(146, 78).mirror(false).addBox(0.0F, -3.0F, -4.0F, 3F, 4F, 4F),
                PartPose.offsetAndRotation(0.01F, 0.0F, -4.0F, -0.5235987755982988F, 0.0F, 0.0F));
        var part37 = part27.addOrReplaceChild("cog2_6", CubeListBuilder.create()
                .texOffs(146, 87).mirror(false).addBox(0.0F, -3.0F, -4.0F, 3F, 3F, 4F),
                PartPose.offsetAndRotation(0.01F, 0.0F, -4.0F, -0.5235987755982988F, 0.0F, 0.0F));
        var part35 = part37.addOrReplaceChild("cog2_7", CubeListBuilder.create()
                .texOffs(146, 95).mirror(false).addBox(0.0F, -3.0F, -4.0F, 3F, 4F, 4F),
                PartPose.offsetAndRotation(0.01F, 0.0F, -4.0F, -0.5235987755982988F, 0.0F, 0.0F));
        var part7 = part35.addOrReplaceChild("cog2_8", CubeListBuilder.create()
                .texOffs(146, 104).mirror(false).addBox(0.0F, -3.0F, -4.0F, 3F, 3F, 4F),
                PartPose.offsetAndRotation(-0.01F, 0.0F, -4.0F, -0.5235987755982988F, 0.0F, 0.0F));
        var part0 = part7.addOrReplaceChild("cog2_9", CubeListBuilder.create()
                .texOffs(146, 112).mirror(false).addBox(0.0F, -3.0F, -4.0F, 3F, 4F, 4F),
                PartPose.offsetAndRotation(-0.01F, 0.0F, -4.0F, -0.5235987755982988F, 0.0F, 0.0F));
        var part29 = part0.addOrReplaceChild("cog2_10", CubeListBuilder.create()
                .texOffs(146, 121).mirror(false).addBox(0.0F, -3.0F, -4.0F, 3F, 3F, 4F),
                PartPose.offsetAndRotation(-0.01F, 0.0F, -4.0F, -0.5235987755982988F, 0.0F, 0.0F));
        var part30 = part29.addOrReplaceChild("cog2_11", CubeListBuilder.create()
                .texOffs(146, 129).mirror(false).addBox(0.0F, -3.0F, -4.0F, 3F, 4F, 4F),
                PartPose.offsetAndRotation(-0.01F, 0.0F, -4.0F, -0.5235987755982988F, 0.0F, 0.0F));
        part30.addOrReplaceChild("cog2_12", CubeListBuilder.create()
                .texOffs(146, 138).mirror(false).addBox(0.0F, -3.0F, -4.0F, 3F, 3F, 4F),
                PartPose.offsetAndRotation(-0.01F, 0.0F, -4.0F, -0.5235987755982988F, 0.0F, 0.0F));
        var part79 = part15.addOrReplaceChild("leg_1", CubeListBuilder.create()
                .texOffs(203, 0).mirror(false).addBox(-6.0F, -3.0F, -1.0F, 7F, 9F, 9F),
                PartPose.offsetAndRotation(-6.5F, -0.4F, 2.0F, 0.0F, 0.5235987755982988F, 0.08726646259971647F));
        var part49 = part79.addOrReplaceChild("leg_2", CubeListBuilder.create()
                .texOffs(203, 19).mirror(false).addBox(-6.0F, -3.0F, 0.0F, 6F, 8F, 7F),
                PartPose.offsetAndRotation(-5.0F, 0.5F, 0.0F, -0.045553093477052F, -0.045553093477052F, 0.045553093477052F));
        var part45 = part49.addOrReplaceChild("leg_3", CubeListBuilder.create()
                .texOffs(203, 35).mirror(false).addBox(-6.0F, -3.0F, -2.0F, 8F, 6F, 7F),
                PartPose.offsetAndRotation(-5.5F, 1.0F, 3.5F, 0.0F, 0.8196066167365371F, 0.0F));
        var part16 = part45.addOrReplaceChild("ski_1", CubeListBuilder.create()
                .texOffs(146, 165).mirror(false).addBox(-2.5F, 0.0F, -12.0F, 5F, 3F, 24F),
                PartPose.offsetAndRotation(-1.0F, 1.5F, 0.0F, 0.136659280431156F, -1.3203415791337103F, 0.0F));
        part16.addOrReplaceChild("ski_3", CubeListBuilder.create()
                .texOffs(146, 218).mirror(false).addBox(0.0F, 0.0F, -10.0F, 3F, 2F, 20F),
                PartPose.offsetAndRotation(2.5F, 1.0F, 0.0F, 0.0F, -0.045553093477052F, 0.091106186954104F));
        part16.addOrReplaceChild("ski_2", CubeListBuilder.create()
                .texOffs(146, 193).mirror(false).addBox(-3.0F, 0.0F, -11.0F, 3F, 2F, 22F),
                PartPose.offsetAndRotation(-2.5F, 1.0F, 0.0F, 0.0F, 0.045553093477052F, -0.045553093477052F));
        part45.addOrReplaceChild("rope_1", CubeListBuilder.create()
                .texOffs(146, 241).mirror(false).addBox(-1.5F, -3.5F, -2.5F, 2F, 7F, 8F),
                PartPose.offsetAndRotation(-3.0F, 0.0F, 0.0F, 0.045553093477052F, 0.0F, -0.091106186954104F));
        var part85 = part15.addOrReplaceChild("greeble1_1", CubeListBuilder.create()
                .texOffs(169, 22).mirror(false).addBox(-2.0F, -4.0F, 0.0F, 4F, 5F, 4F),
                PartPose.offsetAndRotation(4.5F, -3.0F, 8.5F, -0.7740535232594852F, 0.0F, 0.22759093446006054F));
        part85.addOrReplaceChild("greeble1_2", CubeListBuilder.create()
                .texOffs(169, 32).mirror(false).addBox(-2.01F, -2.0F, 0.0F, 4F, 2F, 4F),
                PartPose.offsetAndRotation(0.0F, -4.0F, 0.0F, -0.136659280431156F, 0.0F, 0.0F));
        var part33 = part39.addOrReplaceChild("cog1_1", CubeListBuilder.create()
                .texOffs(169, 39).mirror(false).addBox(-2.5F, 6.0F, -2.0F, 5F, 4F, 4F),
                PartPose.offsetAndRotation(0.0F, -0.5F, 3.2F, 0.15707963267948966F, 0.0F, 0.0F));
        var part36 = part33.addOrReplaceChild("cog1_2", CubeListBuilder.create()
                .texOffs(169, 48).mirror(false).addBox(0.0F, -3.0F, -2.0F, 5F, 3F, 4F),
                PartPose.offsetAndRotation(2.5F, 9.0F, 0.01F, 0.0F, 0.0F, -0.5235987755982988F));
        var part25 = part36.addOrReplaceChild("cog1_3", CubeListBuilder.create()
                .texOffs(169, 56).mirror(false).addBox(0.0F, -7.0F, -2.0F, 5F, 8F, 4F),
                PartPose.offsetAndRotation(5.0F, 0.0F, 0.01F, 0.0F, 0.0F, -0.5235987755982988F));
        var part13 = part25.addOrReplaceChild("cog1_4", CubeListBuilder.create()
                .texOffs(169, 69).mirror(false).addBox(0.0F, -3.0F, -2.0F, 5F, 3F, 4F),
                PartPose.offsetAndRotation(5.0F, 0.0F, 0.01F, 0.0F, 0.0F, -0.5235987755982988F));
        var part80 = part13.addOrReplaceChild("cog1_5", CubeListBuilder.create()
                .texOffs(169, 77).mirror(false).addBox(0.0F, -3.0F, -2.0F, 5F, 4F, 4F),
                PartPose.offsetAndRotation(5.0F, 0.0F, 0.01F, 0.0F, 0.0F, -0.5235987755982988F));
        var part86 = part80.addOrReplaceChild("cog1_6", CubeListBuilder.create()
                .texOffs(169, 86).mirror(false).addBox(0.0F, -3.0F, -2.0F, 5F, 3F, 4F),
                PartPose.offsetAndRotation(5.0F, 0.0F, 0.01F, 0.0F, 0.0F, -0.5235987755982988F));
        var part6 = part86.addOrReplaceChild("cog1_7", CubeListBuilder.create()
                .texOffs(169, 94).mirror(false).addBox(0.0F, -7.0F, -2.0F, 5F, 8F, 4F),
                PartPose.offsetAndRotation(5.0F, 0.0F, 0.01F, 0.0F, 0.0F, -0.5235987755982988F));
        var part31 = part6.addOrReplaceChild("cog1_8", CubeListBuilder.create()
                .texOffs(169, 107).mirror(false).addBox(0.0F, -3.0F, -2.0F, 5F, 3F, 4F),
                PartPose.offsetAndRotation(5.0F, 0.0F, -0.01F, 0.0F, 0.0F, -0.5235987755982988F));
        var part55 = part31.addOrReplaceChild("cog1_9", CubeListBuilder.create()
                .texOffs(169, 115).mirror(false).addBox(0.0F, -3.0F, -2.0F, 5F, 4F, 4F),
                PartPose.offsetAndRotation(5.0F, 0.0F, -0.01F, 0.0F, 0.0F, -0.5235987755982988F));
        var part26 = part55.addOrReplaceChild("cog1_10", CubeListBuilder.create()
                .texOffs(169, 124).mirror(false).addBox(0.0F, -3.0F, -2.0F, 5F, 3F, 4F),
                PartPose.offsetAndRotation(5.0F, 0.0F, -0.01F, 0.0F, 0.0F, -0.5235987755982988F));
        var part56 = part26.addOrReplaceChild("cog1_11", CubeListBuilder.create()
                .texOffs(169, 132).mirror(false).addBox(0.0F, -7.0F, -2.0F, 5F, 8F, 4F),
                PartPose.offsetAndRotation(5.0F, 0.0F, -0.01F, 0.0F, 0.0F, -0.5235987755982988F));
        part56.addOrReplaceChild("cog1_12", CubeListBuilder.create()
                .texOffs(169, 145).mirror(false).addBox(0.0F, -3.0F, -2.0F, 5F, 3F, 4F),
                PartPose.offsetAndRotation(5.0F, 0.0F, -0.01F, 0.0F, 0.0F, -0.5235987755982988F));
        var part46 = part47.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(0, 124).mirror(false).addBox(-4.0F, -4.0F, -7.0F, 8F, 7F, 8F),
                PartPose.offsetAndRotation(0.0F, -1.0F, -1.0F, 0.0F, 0.0F, 0.0F));
        var part50 = part46.addOrReplaceChild("head_main", CubeListBuilder.create()
                .texOffs(0, 140).mirror(false).addBox(-7.0F, -8.0F, -14.0F, 14F, 10F, 16F),
                PartPose.offsetAndRotation(0.0F, -4.0F, -7.0F, 0.0F, 0.0F, 0.0F));
        part50.addOrReplaceChild("teeth_top", CubeListBuilder.create()
                .texOffs(0, 211).mirror(false).addBox(-5.5F, 1.9F, -8.5F, 11F, 2F, 8F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -5.0F, 0.0F, 0.0F, 0.0F));
        var part22 = part50.addOrReplaceChild("headress_right1", CubeListBuilder.create()
                .texOffs(96, 140).mirror(false).addBox(-13.0F, -7.0F, -2.0F, 7F, 7F, 4F),
                PartPose.offsetAndRotation(0.0F, 1.0F, -9.0F, 0.0F, 0.18203784098300857F, -0.091106186954104F));
        part22.addOrReplaceChild("headress_right2", CubeListBuilder.create()
                .texOffs(96, 152).mirror(false).addBox(-13.0F, -9.0F, 0.0F, 13F, 9F, 4F),
                PartPose.offsetAndRotation(0.0F, -7.0F, -2.0F, -0.18203784098300857F, 0.0F, 0.0F));
        part22.addOrReplaceChild("headress_right3", CubeListBuilder.create()
                .texOffs(96, 166).mirror(false).addBox(-7.0F, 0.0F, -1.99F, 7F, 5F, 4F),
                PartPose.offsetAndRotation(-6.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.27314402793711257F));
        var part32 = part50.addOrReplaceChild("jaw_back", CubeListBuilder.create()
                .texOffs(0, 167).mirror(false).addBox(-6.0F, 0.0F, -3.0F, 12F, 6F, 6F),
                PartPose.offsetAndRotation(0.0F, 1.0F, -2.0F, 0.0F, 0.0F, 0.0F));
        var part23 = part32.addOrReplaceChild("jaw1", CubeListBuilder.create()
                .texOffs(0, 180).mirror(false).addBox(-5.0F, -1.0F, -11.0F, 10F, 4F, 12F),
                PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.7853981633974483F, 0.0F, 0.0F));
        part23.addOrReplaceChild("teeth_bottom", CubeListBuilder.create()
                .texOffs(0, 197).mirror(false).addBox(-4.5F, -2.0F, -11.0F, 9F, 2F, 11F),
                PartPose.offsetAndRotation(0.0F, -1.0F, 0.5F, 0.0F, 0.0F, 0.0F));
        var part71 = part50.addOrReplaceChild("headress_left1", CubeListBuilder.create()
                .texOffs(61, 140).mirror(false).addBox(6.0F, -7.0F, -2.0F, 7F, 7F, 4F),
                PartPose.offsetAndRotation(0.0F, 1.0F, -9.0F, 0.0F, -0.22759093446006054F, 0.091106186954104F));
        part71.addOrReplaceChild("headress_left3", CubeListBuilder.create()
                .texOffs(61, 166).mirror(false).addBox(0.0F, 0.0F, -1.99F, 7F, 5F, 4F),
                PartPose.offsetAndRotation(6.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.27314402793711257F));
        part71.addOrReplaceChild("headress_left2", CubeListBuilder.create()
                .texOffs(61, 152).mirror(false).addBox(0.0F, -9.0F, 0.0F, 13F, 9F, 4F),
                PartPose.offsetAndRotation(0.0F, -7.0F, -2.0F, -0.18203784098300857F, 0.0F, 0.0F));
        var part53 = part47.addOrReplaceChild("chest_right", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-9.5F, -7.0F, -4.0F, 10F, 12F, 14F),
                PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, -0.3490658503988659F, 0.0F, 0.18203784098300857F));
        var part8 = part53.addOrReplaceChild("shoulder_right", CubeListBuilder.create()
                .texOffs(0, 27).mirror(false).addBox(-6.0F, -4.5F, -4.5F, 7F, 9F, 9F),
                PartPose.offsetAndRotation(-7.0F, -1.5F, 2.0F, 0.0F, -0.091106186954104F, -0.40980330836826856F));
        var part20 = part8.addOrReplaceChild("arm_right_1", CubeListBuilder.create()
                .texOffs(0, 46).mirror(false).addBox(-6.0F, -4.0F, -4.0F, 6F, 8F, 8F),
                PartPose.offsetAndRotation(-6.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part61 = part20.addOrReplaceChild("arm_right_2", CubeListBuilder.create()
                .texOffs(0, 63).mirror(false).addBox(-3.0F, 0.0F, -3.0F, 6F, 12F, 6F),
                PartPose.offsetAndRotation(-4.0F, 0.0F, 0.0F, 0.0F, 0.22759093446006054F, 0.27314402793711257F));
        var part40 = part61.addOrReplaceChild("hand_right_1", CubeListBuilder.create()
                .texOffs(0, 82).mirror(false).addBox(-4.0F, -1.5F, -8.0F, 8F, 3F, 8F),
                PartPose.offsetAndRotation(0.0F, 12.0F, 0.0F, 0.36425021489121656F, 0.0F, 0.0F));
        var part18 = part40.addOrReplaceChild("finger_right_thumb", CubeListBuilder.create()
                .texOffs(0, 116).mirror(false).addBox(-3.0F, -1.5F, -4.0F, 3F, 3F, 4F),
                PartPose.offsetAndRotation(4.0F, 0.0F, -0.5F, -0.18203784098300857F, -1.0471975511965976F, 0.0F));
        var part10 = part18.addOrReplaceChild("finger_right_thumb_1", CubeListBuilder.create()
                .texOffs(15, 116).mirror(false).addBox(-1.51F, 0.0F, -3.0F, 3F, 2F, 3F),
                PartPose.offsetAndRotation(-1.5F, -1.5F, -4.0F, 0.7285004297824331F, 0.0F, 0.0F));
        part10.addOrReplaceChild("finger_right_thumb_2", CubeListBuilder.create()
                .texOffs(28, 116).mirror(false).addBox(-2.0F, 0.0F, -2.0F, 4F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, -0.5009094953223726F, 0.0F, 0.0F));
        var part38 = part40.addOrReplaceChild("finger_right_inner", CubeListBuilder.create()
                .texOffs(0, 109).mirror(false).addBox(0.0F, -1.5F, -4.0F, 3F, 2F, 4F),
                PartPose.offsetAndRotation(-4.0F, 0.0F, -6.0F, -0.18203784098300857F, 0.4553564018453205F, 0.0F));
        var part63 = part38.addOrReplaceChild("finger_right_inner_1", CubeListBuilder.create()
                .texOffs(15, 109).mirror(false).addBox(-1.51F, 0.0F, -3.0F, 3F, 2F, 3F),
                PartPose.offsetAndRotation(1.5F, -1.5F, -4.0F, 0.8196066167365371F, 0.0F, 0.0F));
        part63.addOrReplaceChild("finger_right_inner_2", CubeListBuilder.create()
                .texOffs(28, 109).mirror(false).addBox(-2.0F, 0.0F, -2.0F, 4F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, -0.5009094953223726F, 0.0F, 0.0F));
        var part68 = part40.addOrReplaceChild("finger_right_mid", CubeListBuilder.create()
                .texOffs(0, 94).mirror(false).addBox(-1.5F, -1.5F, -5.0F, 3F, 2F, 5F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -7.0F, -0.18203784098300857F, 0.0F, 0.0F));
        var part44 = part68.addOrReplaceChild("finger_right_mid_1", CubeListBuilder.create()
                .texOffs(17, 94).mirror(false).addBox(-1.51F, 0.0F, -3.0F, 3F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, -1.5F, -5.0F, 0.7285004297824331F, 0.0F, 0.0F));
        part44.addOrReplaceChild("finger_right_mid_2", CubeListBuilder.create()
                .texOffs(30, 94).mirror(false).addBox(-2.0F, 0.0F, -2.0F, 4F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, -0.5009094953223726F, 0.0F, 0.0F));
        var part69 = part40.addOrReplaceChild("finger_right_outer", CubeListBuilder.create()
                .texOffs(0, 102).mirror(false).addBox(-3.0F, -1.5F, -4.0F, 3F, 2F, 4F),
                PartPose.offsetAndRotation(4.0F, 0.0F, -6.0F, -0.18203784098300857F, -0.4553564018453205F, 0.0F));
        var part14 = part69.addOrReplaceChild("finger_right_outer_1", CubeListBuilder.create()
                .texOffs(15, 102).mirror(false).addBox(-1.51F, 0.0F, -3.0F, 3F, 2F, 3F),
                PartPose.offsetAndRotation(-1.5F, -1.5F, -4.0F, 0.7285004297824331F, 0.0F, 0.0F));
        part14.addOrReplaceChild("finger_right_outer_2", CubeListBuilder.create()
                .texOffs(28, 102).mirror(false).addBox(-2.0F, 0.0F, -2.0F, 4F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, -0.5009094953223726F, 0.0F, 0.0F));
        var part83 = part47.addOrReplaceChild("chest_left", CubeListBuilder.create()
                .texOffs(57, 0).mirror(false).addBox(-0.5F, -7.0F, -4.0F, 10F, 12F, 14F),
                PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, -0.3490658503988659F, 0.0F, -0.18203784098300857F));
        var part58 = part83.addOrReplaceChild("shoulder_left", CubeListBuilder.create()
                .texOffs(57, 27).mirror(false).addBox(-1.0F, -4.5F, -4.5F, 7F, 9F, 9F),
                PartPose.offsetAndRotation(7.0F, -1.5F, 2.0F, 0.0F, 0.091106186954104F, 0.40980330836826856F));
        var part75 = part58.addOrReplaceChild("arm_left_1", CubeListBuilder.create()
                .texOffs(57, 46).mirror(false).addBox(0.0F, -4.0F, -4.0F, 6F, 8F, 8F),
                PartPose.offsetAndRotation(6.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part28 = part75.addOrReplaceChild("arm_left_2", CubeListBuilder.create()
                .texOffs(57, 63).mirror(false).addBox(-3.0F, 0.0F, -3.0F, 6F, 12F, 6F),
                PartPose.offsetAndRotation(4.0F, 0.0F, 0.0F, 0.0F, -0.22759093446006054F, -0.27314402793711257F));
        var part84 = part28.addOrReplaceChild("hand_left_1", CubeListBuilder.create()
                .texOffs(57, 82).mirror(false).addBox(-4.0F, -1.5F, -8.0F, 8F, 3F, 8F),
                PartPose.offsetAndRotation(0.0F, 12.0F, 0.0F, 0.36425021489121656F, 0.0F, 0.0F));
        var part4 = part84.addOrReplaceChild("finger_left_thumb", CubeListBuilder.create()
                .texOffs(57, 116).mirror(false).addBox(0.0F, -1.5F, -4.0F, 3F, 3F, 4F),
                PartPose.offsetAndRotation(-4.0F, 0.0F, -0.5F, -0.18203784098300857F, 1.0471975511965976F, 0.0F));
        var part70 = part4.addOrReplaceChild("finger_left_thumb_1", CubeListBuilder.create()
                .texOffs(72, 116).mirror(false).addBox(-1.49F, 0.0F, -3.0F, 3F, 2F, 3F),
                PartPose.offsetAndRotation(1.5F, -1.5F, -4.0F, 0.7285004297824331F, 0.0F, 0.0F));
        part70.addOrReplaceChild("finger_left_thumb_2", CubeListBuilder.create()
                .texOffs(85, 116).mirror(false).addBox(-2.0F, 0.0F, -2.0F, 4F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, -0.5009094953223726F, 0.0F, 0.0F));
        var part34 = part84.addOrReplaceChild("finger_left_outer", CubeListBuilder.create()
                .texOffs(57, 102).mirror(false).addBox(-3.0F, -1.5F, -4.0F, 3F, 2F, 4F),
                PartPose.offsetAndRotation(4.0F, 0.0F, -6.0F, -0.18203784098300857F, -0.4553564018453205F, 0.0F));
        var part59 = part34.addOrReplaceChild("finger_left_outer_1", CubeListBuilder.create()
                .texOffs(72, 102).mirror(false).addBox(-1.49F, 0.0F, -3.0F, 3F, 2F, 3F),
                PartPose.offsetAndRotation(-1.5F, -1.5F, -4.0F, 0.7285004297824331F, 0.0F, 0.0F));
        part59.addOrReplaceChild("finger_left_outer_2", CubeListBuilder.create()
                .texOffs(85, 102).mirror(false).addBox(-2.0F, 0.0F, -2.0F, 4F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, -0.5009094953223726F, 0.0F, 0.0F));
        var part65 = part84.addOrReplaceChild("finger_left_mid", CubeListBuilder.create()
                .texOffs(57, 94).mirror(false).addBox(-1.5F, -1.5F, -5.0F, 3F, 2F, 5F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -7.0F, -0.18203784098300857F, 0.0F, 0.0F));
        var part1 = part65.addOrReplaceChild("finger_left_mid_1", CubeListBuilder.create()
                .texOffs(74, 94).mirror(false).addBox(-1.49F, 0.0F, -3.0F, 3F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, -1.5F, -5.0F, 0.7285004297824331F, 0.0F, 0.0F));
        part1.addOrReplaceChild("finger_left_mid_2", CubeListBuilder.create()
                .texOffs(87, 94).mirror(false).addBox(-2.0F, 0.0F, -2.0F, 4F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, -0.5009094953223726F, 0.0F, 0.0F));
        var part76 = part84.addOrReplaceChild("finger_left_inner", CubeListBuilder.create()
                .texOffs(57, 109).mirror(false).addBox(0.0F, -1.5F, -4.0F, 3F, 2F, 4F),
                PartPose.offsetAndRotation(-4.0F, 0.0F, -6.0F, -0.18203784098300857F, 0.4553564018453205F, 0.0F));
        var part81 = part76.addOrReplaceChild("finger_left_inner_1", CubeListBuilder.create()
                .texOffs(72, 109).mirror(false).addBox(-1.49F, 0.0F, -3.0F, 3F, 2F, 3F),
                PartPose.offsetAndRotation(1.5F, -1.5F, -4.0F, 0.7285004297824331F, 0.0F, 0.0F));
        part81.addOrReplaceChild("finger_left_inner_2", CubeListBuilder.create()
                .texOffs(85, 109).mirror(false).addBox(-2.0F, 0.0F, -2.0F, 4F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, -0.5009094953223726F, 0.0F, 0.0F));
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
