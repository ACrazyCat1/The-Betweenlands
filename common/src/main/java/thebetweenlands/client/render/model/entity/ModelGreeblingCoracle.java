package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelGreeblingCoracle<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelGreeblingCoracle(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part28 = root.addOrReplaceChild("coracle_base", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-6.0F, 0.0F, -6.0F, 12F, 1F, 12F),
                PartPose.offsetAndRotation(0.0F, 23.5F, 0.0F, 0.0F, 0.7853981633974483F, 0.0F));
        var part1 = part28.addOrReplaceChild("side_front", CubeListBuilder.create()
                .texOffs(54, 14).mirror(false).addBox(-6.0F, -3.0F, -1.0F, 12F, 3F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -5.0F, 0.18203784098300857F, 0.0F, 0.0F));
        part1.addOrReplaceChild("top_front", CubeListBuilder.create()
                .texOffs(54, 19).mirror(false).addBox(-7.0F, -2.0F, -1.0F, 14F, 2F, 1F),
                PartPose.offsetAndRotation(0.0F, -3.0F, 0.0F, 0.27314402793711257F, 0.0F, 0.0F));
        var part2 = part28.addOrReplaceChild("corner_back_right1a", CubeListBuilder.create()
                .texOffs(27, 52).mirror(false).addBox(-0.5F, -3.0F, -1.5F, 2F, 4F, 2F),
                PartPose.offsetAndRotation(-6.0F, 0.0F, 6.0F, -0.18203784098300857F, -0.01815142422074103F, -0.18203784098300857F));
        part2.addOrReplaceChild("corner_back_right1b", CubeListBuilder.create()
                .texOffs(27, 59).mirror(false).addBox(-2.0F, -3.0F, 0.0F, 2F, 3F, 2F),
                PartPose.offsetAndRotation(1.5F, -3.0F, -1.5F, -0.27314402793711257F, -0.027401669256310976F, -0.27314402793711257F));
        part2.addOrReplaceChild("rope_br1_1", CubeListBuilder.create()
                .texOffs(39, 65).mirror(false).addBox(-1.0F, -1.0F, -2.0F, 3F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, -2.5F, 0.0F, -0.136659280431156F, -0.01361356816555577F, -0.136659280431156F));
        var part12 = part28.addOrReplaceChild("side_back", CubeListBuilder.create()
                .texOffs(54, 23).mirror(false).addBox(-6.0F, -3.0F, 0.0F, 12F, 3F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 5.0F, -0.18203784098300857F, 0.0F, 0.0F));
        var part39 = part12.addOrReplaceChild("top_back", CubeListBuilder.create()
                .texOffs(54, 28).mirror(false).addBox(-7.0F, -2.0F, 0.0F, 14F, 2F, 1F),
                PartPose.offsetAndRotation(0.0F, -3.0F, 0.0F, -0.27314402793711257F, 0.0F, 0.0F));
        part39.addOrReplaceChild("side_rope2", CubeListBuilder.create()
                .texOffs(54, 32).mirror(false).addBox(-5.0F, 0.0F, 0.0F, 10F, 4F, 0F),
                PartPose.offsetAndRotation(0.0F, -1.5F, 1.0F, 0.4553564018453205F, 0.0F, 0.0F));
        var part13 = part28.addOrReplaceChild("side_left", CubeListBuilder.create()
                .texOffs(0, 14).mirror(false).addBox(0.0F, -3.0F, -6.0F, 1F, 3F, 12F),
                PartPose.offsetAndRotation(5.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.18203784098300857F));
        var part42 = part13.addOrReplaceChild("top_left", CubeListBuilder.create()
                .texOffs(0, 30).mirror(false).addBox(0.0F, -2.0F, -7.0F, 1F, 2F, 14F),
                PartPose.offsetAndRotation(0.0F, -3.0F, 0.0F, 0.0F, 0.0F, 0.27314402793711257F));
        part42.addOrReplaceChild("side_rope1", CubeListBuilder.create()
                .texOffs(0, 37).mirror(false).addBox(0.0F, 0.0F, -5.0F, 0F, 4F, 10F),
                PartPose.offsetAndRotation(1.0F, -1.5F, 0.0F, 0.0F, 0.0F, -0.4553564018453205F));
        var part16 = part28.addOrReplaceChild("corner_front_left1a", CubeListBuilder.create()
                .texOffs(0, 52).mirror(false).addBox(-1.5F, -3.0F, -0.5F, 2F, 4F, 2F),
                PartPose.offsetAndRotation(6.0F, 0.0F, -6.0F, 0.18203784098300857F, -0.01815142422074103F, 0.18203784098300857F));
        part16.addOrReplaceChild("corner_front_left1b", CubeListBuilder.create()
                .texOffs(0, 59).mirror(false).addBox(0.0F, -3.0F, -2.0F, 2F, 3F, 2F),
                PartPose.offsetAndRotation(-1.5F, -3.0F, 1.5F, 0.27314402793711257F, -0.027401669256310976F, 0.27314402793711257F));
        var part38 = part16.addOrReplaceChild("rope_fl1", CubeListBuilder.create()
                .texOffs(0, 65).mirror(false).addBox(-2.0F, -1.0F, -1.0F, 3F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, -2.5F, 0.0F, 0.136659280431156F, -0.01361356816555577F, 0.136659280431156F));
        part38.addOrReplaceChild("hook_front", CubeListBuilder.create()
                .texOffs(0, 68).mirror(false).addBox(0.0F, 0.0F, -2.0F, 0F, 3F, 3F),
                PartPose.offsetAndRotation(0.5F, 0.0F, -1.0F, -0.27314402793711257F, 0.9560913642424937F, -0.6373942428283291F));
        var part19 = part28.addOrReplaceChild("body_base", CubeListBuilder.create()
                .texOffs(90, 0).mirror(false).addBox(-2.0F, -3.5F, -2.0F, 4F, 4F, 3F),
                PartPose.offsetAndRotation(-3.3F, -3.8F, -0.8F, -0.18203784098300857F, -0.78539816F, -0.091106186954104F));
        var part3 = part19.addOrReplaceChild("leg_left1a", CubeListBuilder.create()
                .texOffs(90, 51).mirror(false).addBox(-0.5F, -0.5F, 0.0F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(1.3F, 0.0F, -1.0F, -1.1383037381507017F, -0.36425021489121656F, 0.045553093477052F));
        part3.addOrReplaceChild("leg_left1b", CubeListBuilder.create()
                .texOffs(90, 56).mirror(false).addBox(-0.49F, 0.0F, 0.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 2.5F, 0.0F, 1.1838568316277536F, 0.0F, 0.0F));
        var part24 = part19.addOrReplaceChild("leg_right1a", CubeListBuilder.create()
                .texOffs(95, 51).mirror(false).addBox(-0.5F, -0.5F, 0.0F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(-1.3F, 0.0F, -1.0F, -1.2747884856566583F, 0.5462880558742251F, 0.0F));
        part24.addOrReplaceChild("leg_right1b", CubeListBuilder.create()
                .texOffs(95, 56).mirror(false).addBox(-0.51F, 0.0F, 0.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 2.5F, 0.0F, 1.4114477660878142F, 0.0F, 0.0F));
        var part31 = part19.addOrReplaceChild("chest", CubeListBuilder.create()
                .texOffs(90, 8).mirror(false).addBox(-2.5F, -3.0F, -2.5F, 5F, 4F, 4F),
                PartPose.offsetAndRotation(0.0F, -4.0F, 0.0F, 0.136659280431156F, 0.0F, 0.091106186954104F));
        var part5 = part31.addOrReplaceChild("arm_left1a", CubeListBuilder.create()
                .texOffs(90, 39).mirror(false).addBox(-0.5F, -0.5F, -0.5F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(2.5F, -2.0F, -1.0F, -1.4114477660878142F, 0.0F, -0.40980330836826856F));
        var part36 = part5.addOrReplaceChild("arm_left1b", CubeListBuilder.create()
                .texOffs(90, 45).mirror(false).addBox(-0.49F, 0.0F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 3.5F, 0.5F, -1.0471975511965976F, 0.0F, 0.0F));
        var part35 = part36.addOrReplaceChild("paddle_main", CubeListBuilder.create()
                .texOffs(118, 3).mirror(false).addBox(-0.5F, 0.0F, -0.5F, 1F, 14F, 1F),
                PartPose.offsetAndRotation(-0.5F, 4.0F, 0.0F, 1.8212510744560826F, -1.2292353921796064F, 0.18203784098300857F));
        var part7 = part35.addOrReplaceChild("paddle_blade1a", CubeListBuilder.create()
                .texOffs(118, 19).mirror(false).addBox(-1.5F, 0.0F, 0.0F, 3F, 3F, 1F),
                PartPose.offsetAndRotation(0.0F, 14.0F, -0.5F, 0.091106186954104F, 0.0F, 0.0F));
        part7.addOrReplaceChild("paddle_blade1b", CubeListBuilder.create()
                .texOffs(118, 24).mirror(false).addBox(-1.5F, 0.0F, 0.0F, 3F, 3F, 1F),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.27314402793711257F, 0.0F, 0.0F));
        part35.addOrReplaceChild("paddle_knob", CubeListBuilder.create()
                .texOffs(118, 0).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 1F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.5F, -0.36425021489121656F, 0.0F, 0.0F));
        var part17 = part31.addOrReplaceChild("head_connect", CubeListBuilder.create()
                .texOffs(90, 17).mirror(false).addBox(-2.0F, -1.0F, -1.5F, 4F, 1F, 2F),
                PartPose.offsetAndRotation(0.0F, -3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part21 = part17.addOrReplaceChild("head_main", CubeListBuilder.create()
                .texOffs(90, 21).mirror(false).addBox(-2.0F, -3.0F, -3.5F, 4F, 3F, 4F),
                PartPose.offsetAndRotation(0.0F, -1.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part21.addOrReplaceChild("nose", CubeListBuilder.create()
                .texOffs(90, 29).mirror(false).addBox(-0.5F, -2.0F, -1.0F, 1F, 2F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.5F, -0.22759093446006054F, 0.0F, 0.0F));
        part21.addOrReplaceChild("ear_right", CubeListBuilder.create()
                .texOffs(106, 29).mirror(false).addBox(-4.0F, -0.5F, 0.0F, 5F, 3F, 0F),
                PartPose.offsetAndRotation(-1.0F, -2.5F, -1.5F, -0.091106186954104F, 0.5918411493512771F, 0.5009094953223726F));
        part21.addOrReplaceChild("ear_left", CubeListBuilder.create()
                .texOffs(95, 29).mirror(false).addBox(-1.0F, -0.5F, 0.0F, 5F, 3F, 0F),
                PartPose.offsetAndRotation(1.0F, -2.5F, -1.5F, -0.091106186954104F, -0.5918411493512771F, -0.5009094953223726F));
        var part58 = part21.addOrReplaceChild("cloth1a", CubeListBuilder.create()
                .texOffs(90, 33).mirror(false).addBox(-2.0F, 0.0F, 0.0F, 4F, 2F, 0F),
                PartPose.offsetAndRotation(0.0F, -1.0F, 0.5F, 0.5462880558742251F, 0.0F, 0.0F));
        part58.addOrReplaceChild("cloth1b", CubeListBuilder.create()
                .texOffs(90, 36).mirror(false).addBox(-2.0F, 0.0F, 0.0F, 4F, 2F, 0F),
                PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, -0.36425021489121656F, 0.0F, 0.0F));
        part17.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(107, 21).mirror(false).addBox(-1.5F, 0.0F, -2.0F, 3F, 1F, 2F),
                PartPose.offsetAndRotation(0.0F, -1.0F, -1.5F, 0.22759093446006054F, 0.0F, 0.0F));
        var part41 = part31.addOrReplaceChild("arm_right1a", CubeListBuilder.create()
                .texOffs(95, 39).mirror(false).addBox(-0.5F, -0.5F, -0.5F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(-2.5F, -2.0F, -1.0F, -0.6829473363053812F, -0.18203784098300857F, 0.40980330836826856F));
        part41.addOrReplaceChild("arm_right1b", CubeListBuilder.create()
                .texOffs(95, 45).mirror(false).addBox(-0.51F, 0.0F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 3.5F, 0.5F, -0.6829473363053812F, 0.0F, 0.0F));
        var part27 = part28.addOrReplaceChild("gourdbag_base", CubeListBuilder.create()
                .texOffs(0, 80).mirror(false).addBox(0.0F, -3.0F, 0.0F, 3F, 3F, 3F),
                PartPose.offsetAndRotation(3.0F, 0.0F, -0.5F, -0.18203784098300857F, -0.5462880558742251F, 0.18203784098300857F));
        var part56 = part27.addOrReplaceChild("gourdbag_mid", CubeListBuilder.create()
                .texOffs(0, 87).mirror(false).addBox(-0.01F, -3.0F, 0.0F, 3F, 3F, 3F),
                PartPose.offsetAndRotation(0.0F, -3.0F, 0.0F, -0.22759093446006054F, 0.0F, 0.0F));
        part56.addOrReplaceChild("gourdbag_top", CubeListBuilder.create()
                .texOffs(0, 94).mirror(false).addBox(0.0F, -1.0F, 0.0F, 2F, 1F, 2F),
                PartPose.offsetAndRotation(0.5F, -3.0F, 0.5F, -0.091106186954104F, 0.0F, 0.0F));
        var part32 = part28.addOrReplaceChild("corner_back_left1a", CubeListBuilder.create()
                .texOffs(18, 52).mirror(false).addBox(-1.5F, -3.0F, -1.5F, 2F, 4F, 2F),
                PartPose.offsetAndRotation(6.0F, 0.0F, 6.0F, -0.18203784098300857F, 0.01815142422074103F, 0.18203784098300857F));
        part32.addOrReplaceChild("corner_back_left1b", CubeListBuilder.create()
                .texOffs(18, 59).mirror(false).addBox(0.0F, -3.0F, 0.0F, 2F, 3F, 2F),
                PartPose.offsetAndRotation(-1.5F, -3.0F, -1.5F, -0.27314402793711257F, 0.027401669256310976F, 0.27314402793711257F));
        var part53 = part32.addOrReplaceChild("rope_br1", CubeListBuilder.create()
                .texOffs(26, 65).mirror(false).addBox(-2.0F, -1.0F, -2.0F, 3F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, -2.5F, 0.0F, -0.136659280431156F, 0.01361356816555577F, 0.136659280431156F));
        part53.addOrReplaceChild("hook_left", CubeListBuilder.create()
                .texOffs(7, 68).mirror(false).addBox(0.0F, 0.0F, -2.0F, 0F, 3F, 3F),
                PartPose.offsetAndRotation(1.0F, 0.0F, 0.5F, 0.31869712141416456F, -0.31869712141416456F, -0.31869712141416456F));
        var part33 = part28.addOrReplaceChild("corner_front_right1a", CubeListBuilder.create()
                .texOffs(9, 52).mirror(false).addBox(-0.5F, -3.0F, -0.5F, 2F, 4F, 2F),
                PartPose.offsetAndRotation(-6.0F, 0.0F, -6.0F, 0.18203784098300857F, 0.01815142422074103F, -0.18203784098300857F));
        part33.addOrReplaceChild("corner_front_right1b", CubeListBuilder.create()
                .texOffs(9, 59).mirror(false).addBox(-2.0F, -3.0F, -2.0F, 2F, 3F, 2F),
                PartPose.offsetAndRotation(1.5F, -3.0F, 1.5F, 0.27314402793711257F, 0.027401669256310976F, -0.27314402793711257F));
        part33.addOrReplaceChild("rope_fr1", CubeListBuilder.create()
                .texOffs(13, 65).mirror(false).addBox(-1.0F, -1.0F, -1.0F, 3F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, -2.5F, 0.0F, 0.136659280431156F, 0.01361356816555577F, -0.136659280431156F));
        var part40 = part28.addOrReplaceChild("bench", CubeListBuilder.create()
                .texOffs(0, 75).mirror(false).addBox(-5.5F, -1.0F, 0.0F, 11F, 1F, 3F),
                PartPose.offsetAndRotation(-0.5F, -2.5F, 0.5F, 0.0F, -0.7853981633974483F, 0.0F));
        part40.addOrReplaceChild("bench_conn_right", CubeListBuilder.create()
                .texOffs(29, 78).mirror(false).addBox(-2.0F, -1.0F, 0.0F, 2F, 1F, 1F),
                PartPose.offsetAndRotation(-5.5F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part40.addOrReplaceChild("bench_conn_left", CubeListBuilder.create()
                .texOffs(29, 75).mirror(false).addBox(0.0F, -1.0F, 0.0F, 2F, 1F, 1F),
                PartPose.offsetAndRotation(5.4F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part50 = part28.addOrReplaceChild("side_right", CubeListBuilder.create()
                .texOffs(27, 14).mirror(false).addBox(-1.0F, -3.0F, -6.0F, 1F, 3F, 12F),
                PartPose.offsetAndRotation(-5.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.18203784098300857F));
        part50.addOrReplaceChild("top_right", CubeListBuilder.create()
                .texOffs(31, 30).mirror(false).addBox(-1.0F, -2.0F, -7.0F, 1F, 2F, 14F),
                PartPose.offsetAndRotation(0.0F, -3.0F, 0.0F, 0.0F, 0.0F, -0.27314402793711257F));
        var part54 = part28.addOrReplaceChild("netrope1a", CubeListBuilder.create()
                .texOffs(0, 98).mirror(false).addBox(-0.5F, -1.0F, 0.0F, 1F, 6F, 0F),
                PartPose.offsetAndRotation(-6.5F, -2.0F, 6.5F, 0.5918411493512771F, -0.7740535232594852F, 0.0F));
        var part22 = part54.addOrReplaceChild("netrope1b", CubeListBuilder.create()
                .texOffs(3, 98).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 4F, 0F),
                PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.31869712141416456F, 0.0F, 0.0F));
        var part4 = part22.addOrReplaceChild("net_ring1", CubeListBuilder.create()
                .texOffs(6, 98).mirror(false).addBox(-2.5F, -0.5F, -5.0F, 5F, 1F, 5F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.8651597102135892F, 0.0F, 0.0F));
        var part10 = part4.addOrReplaceChild("net_netting1", CubeListBuilder.create()
                .texOffs(27, 98).mirror(false).addBox(-2.0F, 0.0F, -4.0F, 4F, 5F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.5F, -0.5F, -0.18203784098300857F, 0.0F, 0.0F));
        var part47 = part10.addOrReplaceChild("net_netting2", CubeListBuilder.create()
                .texOffs(44, 98).mirror(false).addBox(-1.5F, -0.5F, -3.0F, 3F, 5F, 3F),
                PartPose.offsetAndRotation(0.0F, 5.0F, -0.5F, -0.045553093477052F, 0.091106186954104F, 0.0F));
        part47.addOrReplaceChild("net_netting3", CubeListBuilder.create()
                .texOffs(57, 98).mirror(false).addBox(-1.0F, -0.5F, -2.0F, 2F, 5F, 2F),
                PartPose.offsetAndRotation(0.0F, 5.0F, -0.5F, 0.045553093477052F, 0.136659280431156F, 0.0F));
        var part44 = part4.addOrReplaceChild("net_weightline", CubeListBuilder.create()
                .texOffs(60, 98).mirror(false).addBox(-0.5F, 0.0F, -6.0F, 1F, 0F, 6F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -5.0F, -0.091106186954104F, 0.0F, 0.0F));
        part44.addOrReplaceChild("net_weight", CubeListBuilder.create()
                .texOffs(69, 98).mirror(false).addBox(-0.5F, -1.0F, -1.0F, 1F, 2F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -6.0F, -0.091106186954104F, 0.0F, 0.0F));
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
