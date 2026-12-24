package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelDecayPitTarget<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelDecayPitTarget(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part74 = root.addOrReplaceChild("target_base", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-9.0F, -4.0F, -9.0F, 18F, 8F, 18F),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part9 = part74.addOrReplaceChild("cog2_1", CubeListBuilder.create()
                .texOffs(89, 98).mirror(false).addBox(-1.49F, 4.5F, -2.0F, 3F, 4F, 4F),
                PartPose.offsetAndRotation(0.0F, 13.5F, 0.0F, 0.0F, 0.0F, 1.5707963267948966F));
        part9.addOrReplaceChild("cog2_fill", CubeListBuilder.create()
                .texOffs(49, 0).mirror(false).addBox(-1.0F, -4.5F, -4.5F, 2F, 9F, 9F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part94 = part9.addOrReplaceChild("cog2_2", CubeListBuilder.create()
                .texOffs(89, 107).mirror(false).addBox(0.0F, -3.0F, -4.0F, 3F, 3F, 4F),
                PartPose.offsetAndRotation(-1.5F, 7.5F, -2.0F, -0.5235987755982988F, 0.0F, 0.0F));
        var part92 = part94.addOrReplaceChild("cog2_3", CubeListBuilder.create()
                .texOffs(89, 115).mirror(false).addBox(0.01F, -3.0F, -4.0F, 3F, 4F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -4.0F, -0.5235987755982988F, 0.0F, 0.0F));
        var part96 = part92.addOrReplaceChild("cog2_4", CubeListBuilder.create()
                .texOffs(74, 107).mirror(false).addBox(0.0F, -3.0F, -4.0F, 3F, 3F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -4.0F, -0.5235987755982988F, 0.0F, 0.0F));
        var part19 = part96.addOrReplaceChild("cog2_5", CubeListBuilder.create()
                .texOffs(74, 115).mirror(false).addBox(0.01F, -3.0F, -4.0F, 3F, 4F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -4.0F, -0.5235987755982988F, 0.0F, 0.0F));
        var part81 = part19.addOrReplaceChild("cog2_6", CubeListBuilder.create()
                .texOffs(104, 98).mirror(false).addBox(0.0F, -3.0F, -4.0F, 3F, 3F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -4.0F, -0.5235987755982988F, 0.0F, 0.0F));
        var part23 = part81.addOrReplaceChild("cog2_7", CubeListBuilder.create()
                .texOffs(104, 107).mirror(false).addBox(0.01F, -3.0F, -4.0F, 3F, 4F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -4.0F, -0.5235987755982988F, 0.0F, 0.0F));
        var part36 = part23.addOrReplaceChild("cog2_8", CubeListBuilder.create()
                .texOffs(104, 116).mirror(false).addBox(0.0F, -3.0F, -4.0F, 3F, 3F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -4.0F, -0.5235987755982988F, 0.0F, 0.0F));
        var part70 = part36.addOrReplaceChild("cog2_9", CubeListBuilder.create()
                .texOffs(0, 27).mirror(false).addBox(0.01F, -3.0F, -4.0F, 3F, 4F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -4.0F, -0.5235987755982988F, 0.0F, 0.0F));
        var part6 = part70.addOrReplaceChild("cog2_10", CubeListBuilder.create()
                .texOffs(0, 36).mirror(false).addBox(0.0F, -3.0F, -4.0F, 3F, 3F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -4.0F, -0.5235987755982988F, 0.0F, 0.0F));
        var part0 = part6.addOrReplaceChild("cog2_11", CubeListBuilder.create()
                .texOffs(0, 58).mirror(false).addBox(0.01F, -3.0F, -4.0F, 3F, 4F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -4.0F, -0.5235987755982988F, 0.0F, 0.0F));
        part0.addOrReplaceChild("cog2_12", CubeListBuilder.create()
                .texOffs(0, 67).mirror(false).addBox(0.0F, -3.0F, -4.0F, 3F, 3F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -4.0F, -0.5235987755982988F, 0.0F, 0.0F));
        var part10 = part74.addOrReplaceChild("target_front_base", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 0F, 0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -11.0F, 0.0F, 0.0F, 0.0F));
        part10.addOrReplaceChild("front_beam_top_right", CubeListBuilder.create()
                .texOffs(47, 104).mirror(false).addBox(-4.0F, -4.0F, -10.0F, 4F, 4F, 10F),
                PartPose.offsetAndRotation(-3.0F, -6.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part10.addOrReplaceChild("front_lense_edge_corner2", CubeListBuilder.create()
                .texOffs(73, 63).mirror(false).addBox(-2.0F, -2.0F, -2.0F, 2F, 2F, 2F),
                PartPose.offsetAndRotation(8.0F, 8.0F, -13.0F, 0.0F, 0.0F, 0.0F));
        part10.addOrReplaceChild("front_beam_bottom_left", CubeListBuilder.create()
                .texOffs(89, 30).mirror(false).addBox(0.0F, 0.0F, -10.0F, 4F, 4F, 10F),
                PartPose.offsetAndRotation(3.0F, 6.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part17 = part10.addOrReplaceChild("front_plate_uppermid", CubeListBuilder.create()
                .texOffs(0, 89).mirror(false).addBox(-10.0F, -10.0F, -3.0F, 20F, 12F, 3F),
                PartPose.offsetAndRotation(0.0F, -6.0F, -10.0F, 0.0F, 0.0F, 0.0F));
        part17.addOrReplaceChild("front_plate_upperright1", CubeListBuilder.create()
                .texOffs(104, 0).mirror(false).addBox(-4.0F, -8.0F, 0.0F, 4F, 24F, 3F),
                PartPose.offsetAndRotation(-10.0F, 2.0F, -3.0F, 0.0F, 0.18203784098300857F, 0.0F));
        part17.addOrReplaceChild("front_plate_upperleft1", CubeListBuilder.create()
                .texOffs(89, 0).mirror(false).addBox(0.0F, -8.0F, 0.0F, 4F, 24F, 3F),
                PartPose.offsetAndRotation(10.0F, 2.0F, -3.0F, 0.0F, -0.18203784098300857F, 0.0F));
        part10.addOrReplaceChild("front_lense_edge_left", CubeListBuilder.create()
                .texOffs(73, 0).mirror(false).addBox(0.0F, -8.0F, -2.0F, 2F, 16F, 4F),
                PartPose.offsetAndRotation(8.0F, 0.0F, -13.0F, 0.0F, 0.0F, 0.0F));
        part10.addOrReplaceChild("front_lense_edge_right", CubeListBuilder.create()
                .texOffs(73, 21).mirror(false).addBox(-2.0F, -8.0F, -2.0F, 2F, 16F, 4F),
                PartPose.offsetAndRotation(-8.0F, 0.0F, -13.0F, 0.0F, 0.0F, 0.0F));
        part10.addOrReplaceChild("front_beam_bottom_right", CubeListBuilder.create()
                .texOffs(89, 45).mirror(false).addBox(-4.0F, 0.0F, -10.0F, 4F, 4F, 10F),
                PartPose.offsetAndRotation(-3.0F, 6.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part10.addOrReplaceChild("front_lense_edge_lower", CubeListBuilder.create()
                .texOffs(89, 65).mirror(false).addBox(-8.0F, 0.0F, 0.0F, 16F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 8.0F, -15.0F, 0.091106186954104F, 0.0F, 0.0F));
        part10.addOrReplaceChild("front_lense_main", CubeListBuilder.create()
                .texOffs(89, 70).mirror(false).addBox(-8.0F, -6.0F, -3.0F, 16F, 12F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -13.0F, 0.0F, 0.0F, 0.0F));
        part10.addOrReplaceChild("front_beam_top_left", CubeListBuilder.create()
                .texOffs(47, 89).mirror(false).addBox(0.0F, -4.0F, -10.0F, 4F, 4F, 10F),
                PartPose.offsetAndRotation(3.0F, -6.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part10.addOrReplaceChild("front_lense_edge_corner1", CubeListBuilder.create()
                .texOffs(73, 58).mirror(false).addBox(-2.0F, 0.0F, -2.0F, 2F, 2F, 2F),
                PartPose.offsetAndRotation(8.0F, -8.0F, -13.0F, 0.0F, 0.0F, 0.0F));
        part10.addOrReplaceChild("front_lense_edge_upper", CubeListBuilder.create()
                .texOffs(89, 60).mirror(false).addBox(-8.0F, -2.0F, 0.0F, 16F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, -8.0F, -15.0F, -0.091106186954104F, 0.0F, 0.0F));
        part10.addOrReplaceChild("front_plate_lower1", CubeListBuilder.create()
                .texOffs(0, 104).mirror(false).addBox(-10.0F, -2.0F, -3.0F, 20F, 12F, 3F),
                PartPose.offsetAndRotation(0.0F, 6.0F, -10.0F, 0.0F, 0.0F, 0.0F));
        part10.addOrReplaceChild("front_lense_upper", CubeListBuilder.create()
                .texOffs(89, 86).mirror(false).addBox(-6.0F, -6.0F, -3.0F, 12F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, -2.0F, -13.0F, 0.0F, 0.0F, 0.0F));
        part10.addOrReplaceChild("front_lense_edge_corner4", CubeListBuilder.create()
                .texOffs(73, 73).mirror(false).addBox(0.0F, 0.0F, -2.0F, 2F, 2F, 2F),
                PartPose.offsetAndRotation(-8.0F, -8.0F, -13.0F, 0.0F, 0.0F, 0.0F));
        var part86 = part10.addOrReplaceChild("arrow_pane1", CubeListBuilder.create()
                .texOffs(11, -16).mirror(false).addBox(0.0F, -2.5F, -16.0F, 0F, 5F, 16F),
                PartPose.offsetAndRotation(-4.0F, -5.0F, -15.0F, 0.136659280431156F, 0.4553564018453205F, 0.4553564018453205F));
        part86.addOrReplaceChild("arrow_pane3", CubeListBuilder.create()
                .texOffs(11, 7).mirror(false).addBox(-2.5F, -2.5F, -16.0F, 5F, 5F, 0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part86.addOrReplaceChild("arrow_pane2", CubeListBuilder.create()
                .texOffs(-16, 0).mirror(false).addBox(-2.5F, 0.0F, -16.0F, 5F, 0F, 16F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part10.addOrReplaceChild("front_lense_lower", CubeListBuilder.create()
                .texOffs(89, 92).mirror(false).addBox(-6.0F, 0.0F, -3.0F, 12F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 6.0F, -13.0F, 0.0F, 0.0F, 0.0F));
        part10.addOrReplaceChild("front_lense_edge_corner3", CubeListBuilder.create()
                .texOffs(73, 68).mirror(false).addBox(0.0F, -2.0F, -2.0F, 2F, 2F, 2F),
                PartPose.offsetAndRotation(-8.0F, 8.0F, -13.0F, 0.0F, 0.0F, 0.0F));
        part74.addOrReplaceChild("target_base_lower", CubeListBuilder.create()
                .texOffs(0, 27).mirror(false).addBox(-11.0F, 0.0F, -11.0F, 22F, 8F, 22F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part54 = part74.addOrReplaceChild("target_right_base", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 0F, 0F),
                PartPose.offsetAndRotation(-11.0F, 0.0F, 0.0F, 0.0F, 1.5707963267948966F, 0.0F));
        part54.addOrReplaceChild("right_lense_edge_corner2", CubeListBuilder.create()
                .texOffs(73, 63).mirror(false).addBox(-2.0F, -2.0F, -2.0F, 2F, 2F, 2F),
                PartPose.offsetAndRotation(8.0F, 8.0F, -13.0F, 0.0F, 0.0F, 0.0F));
        part54.addOrReplaceChild("right_lense_lower", CubeListBuilder.create()
                .texOffs(89, 92).mirror(false).addBox(-6.0F, 0.0F, -3.0F, 12F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 6.0F, -13.0F, 0.0F, 0.0F, 0.0F));
        part54.addOrReplaceChild("right_lense_edge_upper", CubeListBuilder.create()
                .texOffs(89, 60).mirror(false).addBox(-8.0F, -2.0F, 0.0F, 16F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, -8.0F, -15.0F, -0.091106186954104F, 0.0F, 0.0F));
        part54.addOrReplaceChild("right_lense_edge_right", CubeListBuilder.create()
                .texOffs(73, 21).mirror(false).addBox(-2.0F, -8.0F, -2.0F, 2F, 16F, 4F),
                PartPose.offsetAndRotation(-8.0F, 0.0F, -13.0F, 0.0F, 0.0F, 0.0F));
        part54.addOrReplaceChild("right_lense_edge_corner4", CubeListBuilder.create()
                .texOffs(73, 73).mirror(false).addBox(0.0F, 0.0F, -2.0F, 2F, 2F, 2F),
                PartPose.offsetAndRotation(-8.0F, -8.0F, -13.0F, 0.0F, 0.0F, 0.0F));
        part54.addOrReplaceChild("right_beam_top_right", CubeListBuilder.create()
                .texOffs(47, 104).mirror(false).addBox(-4.0F, -4.0F, -10.0F, 4F, 4F, 10F),
                PartPose.offsetAndRotation(-3.0F, -6.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part54.addOrReplaceChild("right_lense_main", CubeListBuilder.create()
                .texOffs(89, 70).mirror(false).addBox(-8.0F, -6.0F, -3.0F, 16F, 12F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -13.0F, 0.0F, 0.0F, 0.0F));
        part54.addOrReplaceChild("right_beam_top_left", CubeListBuilder.create()
                .texOffs(47, 89).mirror(false).addBox(0.0F, -4.0F, -10.0F, 4F, 4F, 10F),
                PartPose.offsetAndRotation(3.0F, -6.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part53 = part54.addOrReplaceChild("right_plate_uppermid", CubeListBuilder.create()
                .texOffs(0, 89).mirror(false).addBox(-10.0F, -10.0F, -3.0F, 20F, 12F, 3F),
                PartPose.offsetAndRotation(0.0F, -6.0F, -10.0F, 0.0F, 0.0F, 0.0F));
        part53.addOrReplaceChild("right_plate_upperright1", CubeListBuilder.create()
                .texOffs(104, 0).mirror(false).addBox(-4.0F, -8.0F, 0.0F, 4F, 24F, 3F),
                PartPose.offsetAndRotation(-10.0F, 2.0F, -3.0F, 0.0F, 0.18203784098300857F, 0.0F));
        part53.addOrReplaceChild("right_plate_upperleft1", CubeListBuilder.create()
                .texOffs(89, 0).mirror(false).addBox(0.0F, -8.0F, 0.0F, 4F, 24F, 3F),
                PartPose.offsetAndRotation(10.0F, 2.0F, -3.0F, 0.0F, -0.18203784098300857F, 0.0F));
        part54.addOrReplaceChild("right_beam_bottom_left", CubeListBuilder.create()
                .texOffs(89, 30).mirror(false).addBox(0.0F, 0.0F, -10.0F, 4F, 4F, 10F),
                PartPose.offsetAndRotation(3.0F, 6.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part54.addOrReplaceChild("right_lense_upper", CubeListBuilder.create()
                .texOffs(89, 86).mirror(false).addBox(-6.0F, -6.0F, -3.0F, 12F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, -2.0F, -13.0F, 0.0F, 0.0F, 0.0F));
        part54.addOrReplaceChild("right_lense_edge_left", CubeListBuilder.create()
                .texOffs(73, 0).mirror(false).addBox(0.0F, -8.0F, -2.0F, 2F, 16F, 4F),
                PartPose.offsetAndRotation(8.0F, 0.0F, -13.0F, 0.0F, 0.0F, 0.0F));
        part54.addOrReplaceChild("right_lense_edge_corner3", CubeListBuilder.create()
                .texOffs(73, 68).mirror(false).addBox(0.0F, -2.0F, -2.0F, 2F, 2F, 2F),
                PartPose.offsetAndRotation(-8.0F, 8.0F, -13.0F, 0.0F, 0.0F, 0.0F));
        part54.addOrReplaceChild("right_lense_edge_corner1", CubeListBuilder.create()
                .texOffs(73, 58).mirror(false).addBox(-2.0F, 0.0F, -2.0F, 2F, 2F, 2F),
                PartPose.offsetAndRotation(8.0F, -8.0F, -13.0F, 0.0F, 0.0F, 0.0F));
        part54.addOrReplaceChild("right_lense_edge_lower", CubeListBuilder.create()
                .texOffs(89, 65).mirror(false).addBox(-8.0F, 0.0F, 0.0F, 16F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 8.0F, -15.0F, 0.091106186954104F, 0.0F, 0.0F));
        part54.addOrReplaceChild("right_beam_bottom_right", CubeListBuilder.create()
                .texOffs(89, 45).mirror(false).addBox(-4.0F, 0.0F, -10.0F, 4F, 4F, 10F),
                PartPose.offsetAndRotation(-3.0F, 6.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part54.addOrReplaceChild("right_plate_lower1", CubeListBuilder.create()
                .texOffs(0, 104).mirror(false).addBox(-10.0F, -2.0F, -3.0F, 20F, 12F, 3F),
                PartPose.offsetAndRotation(0.0F, 6.0F, -10.0F, 0.0F, 0.0F, 0.0F));
        var part57 = part74.addOrReplaceChild("target_left_base", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 0F, 0F),
                PartPose.offsetAndRotation(11.0F, 0.0F, 0.0F, 0.0F, -1.5707963267948966F, 0.0F));
        part57.addOrReplaceChild("left_lense_edge_upper", CubeListBuilder.create()
                .texOffs(89, 60).mirror(false).addBox(-8.0F, -2.0F, 0.0F, 16F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, -8.0F, -15.0F, -0.091106186954104F, 0.0F, 0.0F));
        part57.addOrReplaceChild("left_lense_edge_right", CubeListBuilder.create()
                .texOffs(73, 21).mirror(false).addBox(-2.0F, -8.0F, -2.0F, 2F, 16F, 4F),
                PartPose.offsetAndRotation(-8.0F, 0.0F, -13.0F, 0.0F, 0.0F, 0.0F));
        part57.addOrReplaceChild("left_lense_edge_left", CubeListBuilder.create()
                .texOffs(73, 0).mirror(false).addBox(0.0F, -8.0F, -2.0F, 2F, 16F, 4F),
                PartPose.offsetAndRotation(8.0F, 0.0F, -13.0F, 0.0F, 0.0F, 0.0F));
        part57.addOrReplaceChild("left_lense_edge_corner3", CubeListBuilder.create()
                .texOffs(73, 68).mirror(false).addBox(0.0F, -2.0F, -2.0F, 2F, 2F, 2F),
                PartPose.offsetAndRotation(-8.0F, 8.0F, -13.0F, 0.0F, 0.0F, 0.0F));
        part57.addOrReplaceChild("left_beam_bottom_right", CubeListBuilder.create()
                .texOffs(89, 45).mirror(false).addBox(-4.0F, 0.0F, -10.0F, 4F, 4F, 10F),
                PartPose.offsetAndRotation(-3.0F, 6.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part57.addOrReplaceChild("left_lense_edge_lower", CubeListBuilder.create()
                .texOffs(89, 65).mirror(false).addBox(-8.0F, 0.0F, 0.0F, 16F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 8.0F, -15.0F, 0.091106186954104F, 0.0F, 0.0F));
        part57.addOrReplaceChild("left_beam_bottom_left", CubeListBuilder.create()
                .texOffs(89, 30).mirror(false).addBox(0.0F, 0.0F, -10.0F, 4F, 4F, 10F),
                PartPose.offsetAndRotation(3.0F, 6.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part57.addOrReplaceChild("left_lense_edge_corner4", CubeListBuilder.create()
                .texOffs(73, 73).mirror(false).addBox(0.0F, 0.0F, -2.0F, 2F, 2F, 2F),
                PartPose.offsetAndRotation(-8.0F, -8.0F, -13.0F, 0.0F, 0.0F, 0.0F));
        part57.addOrReplaceChild("left_lense_edge_corner1", CubeListBuilder.create()
                .texOffs(73, 58).mirror(false).addBox(-2.0F, 0.0F, -2.0F, 2F, 2F, 2F),
                PartPose.offsetAndRotation(8.0F, -8.0F, -13.0F, 0.0F, 0.0F, 0.0F));
        part57.addOrReplaceChild("left_lense_edge_corner2", CubeListBuilder.create()
                .texOffs(73, 63).mirror(false).addBox(-2.0F, -2.0F, -2.0F, 2F, 2F, 2F),
                PartPose.offsetAndRotation(8.0F, 8.0F, -13.0F, 0.0F, 0.0F, 0.0F));
        part57.addOrReplaceChild("left_plate_lower1", CubeListBuilder.create()
                .texOffs(0, 104).mirror(false).addBox(-10.0F, -2.0F, -3.0F, 20F, 12F, 3F),
                PartPose.offsetAndRotation(0.0F, 6.0F, -10.0F, 0.0F, 0.0F, 0.0F));
        part57.addOrReplaceChild("left_lense_main", CubeListBuilder.create()
                .texOffs(89, 70).mirror(false).addBox(-8.0F, -6.0F, -3.0F, 16F, 12F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -13.0F, 0.0F, 0.0F, 0.0F));
        part57.addOrReplaceChild("left_beam_top_left", CubeListBuilder.create()
                .texOffs(47, 89).mirror(false).addBox(0.0F, -4.0F, -10.0F, 4F, 4F, 10F),
                PartPose.offsetAndRotation(3.0F, -6.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part57.addOrReplaceChild("left_beam_top_right", CubeListBuilder.create()
                .texOffs(47, 104).mirror(false).addBox(-4.0F, -4.0F, -10.0F, 4F, 4F, 10F),
                PartPose.offsetAndRotation(-3.0F, -6.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part57.addOrReplaceChild("left_lense_lower", CubeListBuilder.create()
                .texOffs(89, 92).mirror(false).addBox(-6.0F, 0.0F, -3.0F, 12F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 6.0F, -13.0F, 0.0F, 0.0F, 0.0F));
        part57.addOrReplaceChild("left_lense_upper", CubeListBuilder.create()
                .texOffs(89, 86).mirror(false).addBox(-6.0F, -6.0F, -3.0F, 12F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, -2.0F, -13.0F, 0.0F, 0.0F, 0.0F));
        var part91 = part57.addOrReplaceChild("left_plate_uppermid", CubeListBuilder.create()
                .texOffs(0, 89).mirror(false).addBox(-10.0F, -10.0F, -3.0F, 20F, 12F, 3F),
                PartPose.offsetAndRotation(0.0F, -6.0F, -10.0F, 0.0F, 0.0F, 0.0F));
        part91.addOrReplaceChild("left_plate_upperleft1", CubeListBuilder.create()
                .texOffs(89, 0).mirror(false).addBox(0.0F, -8.0F, 0.0F, 4F, 24F, 3F),
                PartPose.offsetAndRotation(10.0F, 2.0F, -3.0F, 0.0F, -0.18203784098300857F, 0.0F));
        part91.addOrReplaceChild("left_plate_upperright1", CubeListBuilder.create()
                .texOffs(104, 0).mirror(false).addBox(-4.0F, -8.0F, 0.0F, 4F, 24F, 3F),
                PartPose.offsetAndRotation(-10.0F, 2.0F, -3.0F, 0.0F, 0.18203784098300857F, 0.0F));
        part74.addOrReplaceChild("target_base_upper", CubeListBuilder.create()
                .texOffs(0, 58).mirror(false).addBox(-11.0F, -8.0F, -11.0F, 22F, 8F, 22F),
                PartPose.offsetAndRotation(0.0F, -4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part97 = part74.addOrReplaceChild("target_back_base", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 0F, 0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 11.0F, 0.0F, 3.141592653589793F, 0.0F));
        part97.addOrReplaceChild("back_lense_edge_corner4", CubeListBuilder.create()
                .texOffs(73, 73).mirror(false).addBox(0.0F, 0.0F, -2.0F, 2F, 2F, 2F),
                PartPose.offsetAndRotation(-8.0F, -8.0F, -13.0F, 0.0F, 0.0F, 0.0F));
        part97.addOrReplaceChild("back_beam_top_right", CubeListBuilder.create()
                .texOffs(47, 104).mirror(false).addBox(-4.0F, -4.0F, -10.0F, 4F, 4F, 10F),
                PartPose.offsetAndRotation(-3.0F, -6.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part97.addOrReplaceChild("back_beam_top_left", CubeListBuilder.create()
                .texOffs(47, 89).mirror(false).addBox(0.0F, -4.0F, -10.0F, 4F, 4F, 10F),
                PartPose.offsetAndRotation(3.0F, -6.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part97.addOrReplaceChild("back_beam_bottom_right", CubeListBuilder.create()
                .texOffs(89, 45).mirror(false).addBox(-4.0F, 0.0F, -10.0F, 4F, 4F, 10F),
                PartPose.offsetAndRotation(-3.0F, 6.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part97.addOrReplaceChild("back_beam_bottom_left", CubeListBuilder.create()
                .texOffs(89, 30).mirror(false).addBox(0.0F, 0.0F, -10.0F, 4F, 4F, 10F),
                PartPose.offsetAndRotation(3.0F, 6.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part97.addOrReplaceChild("back_lense_lower", CubeListBuilder.create()
                .texOffs(89, 92).mirror(false).addBox(-6.0F, 0.0F, -3.0F, 12F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 6.0F, -13.0F, 0.0F, 0.0F, 0.0F));
        part97.addOrReplaceChild("back_plate_lower1", CubeListBuilder.create()
                .texOffs(0, 104).mirror(false).addBox(-10.0F, -2.0F, -3.0F, 20F, 12F, 3F),
                PartPose.offsetAndRotation(0.0F, 6.0F, -10.0F, 0.0F, 0.0F, 0.0F));
        part97.addOrReplaceChild("back_lense_edge_right", CubeListBuilder.create()
                .texOffs(73, 21).mirror(false).addBox(-2.0F, -8.0F, -2.0F, 2F, 16F, 4F),
                PartPose.offsetAndRotation(-8.0F, 0.0F, -13.0F, 0.0F, 0.0F, 0.0F));
        part97.addOrReplaceChild("back_lense_edge_lower", CubeListBuilder.create()
                .texOffs(89, 65).mirror(false).addBox(-8.0F, 0.0F, 0.0F, 16F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 8.0F, -15.0F, 0.091106186954104F, 0.0F, 0.0F));
        part97.addOrReplaceChild("back_lense_main", CubeListBuilder.create()
                .texOffs(89, 70).mirror(false).addBox(-8.0F, -6.0F, -3.0F, 16F, 12F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -13.0F, 0.0F, 0.0F, 0.0F));
        part97.addOrReplaceChild("back_lense_edge_corner2", CubeListBuilder.create()
                .texOffs(73, 63).mirror(false).addBox(-2.0F, -2.0F, -2.0F, 2F, 2F, 2F),
                PartPose.offsetAndRotation(8.0F, 8.0F, -13.0F, 0.0F, 0.0F, 0.0F));
        part97.addOrReplaceChild("back_lense_upper", CubeListBuilder.create()
                .texOffs(89, 86).mirror(false).addBox(-6.0F, -6.0F, -3.0F, 12F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, -2.0F, -13.0F, 0.0F, 0.0F, 0.0F));
        part97.addOrReplaceChild("back_lense_edge_upper", CubeListBuilder.create()
                .texOffs(89, 60).mirror(false).addBox(-8.0F, -2.0F, 0.0F, 16F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, -8.0F, -15.0F, -0.091106186954104F, 0.0F, 0.0F));
        part97.addOrReplaceChild("back_lense_edge_corner1", CubeListBuilder.create()
                .texOffs(73, 58).mirror(false).addBox(-2.0F, 0.0F, -2.0F, 2F, 2F, 2F),
                PartPose.offsetAndRotation(8.0F, -8.0F, -13.0F, 0.0F, 0.0F, 0.0F));
        part97.addOrReplaceChild("back_lense_edge_corner3", CubeListBuilder.create()
                .texOffs(73, 68).mirror(false).addBox(0.0F, -2.0F, -2.0F, 2F, 2F, 2F),
                PartPose.offsetAndRotation(-8.0F, 8.0F, -13.0F, 0.0F, 0.0F, 0.0F));
        var part84 = part97.addOrReplaceChild("back_plate_uppermid", CubeListBuilder.create()
                .texOffs(0, 89).mirror(false).addBox(-10.0F, -10.0F, -3.0F, 20F, 12F, 3F),
                PartPose.offsetAndRotation(0.0F, -6.0F, -10.0F, 0.0F, 0.0F, 0.0F));
        part84.addOrReplaceChild("back_plate_upperright1", CubeListBuilder.create()
                .texOffs(104, 0).mirror(false).addBox(-4.0F, -8.0F, 0.0F, 4F, 24F, 3F),
                PartPose.offsetAndRotation(-10.0F, 2.0F, -3.0F, 0.0F, 0.18203784098300857F, 0.0F));
        part84.addOrReplaceChild("back_plate_upperleft1", CubeListBuilder.create()
                .texOffs(89, 0).mirror(false).addBox(0.0F, -8.0F, 0.0F, 4F, 24F, 3F),
                PartPose.offsetAndRotation(10.0F, 2.0F, -3.0F, 0.0F, -0.18203784098300857F, 0.0F));
        part97.addOrReplaceChild("back_lense_edge_left", CubeListBuilder.create()
                .texOffs(73, 0).mirror(false).addBox(0.0F, -8.0F, -2.0F, 2F, 16F, 4F),
                PartPose.offsetAndRotation(8.0F, 0.0F, -13.0F, 0.0F, 0.0F, 0.0F));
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
