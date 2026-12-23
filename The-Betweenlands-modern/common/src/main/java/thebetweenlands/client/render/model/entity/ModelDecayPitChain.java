package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelDecayPitChain<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelDecayPitChain(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        root.addOrReplaceChild("fancy_bottomchain_front_left", CubeListBuilder.create()
                .texOffs(0, 38).mirror(false).addBox(0.0F, -2.0F, 0.0F, 1F, 2F, 1F),
                PartPose.offsetAndRotation(1.5F, 24.0F, -5.0F, 0.0F, -0.091106186954104F, 0.0F));
        root.addOrReplaceChild("fancy_topchain_back_right", CubeListBuilder.create()
                .texOffs(15, 42).mirror(false).addBox(-1.0F, 0.0F, -1.0F, 1F, 2F, 1F),
                PartPose.offsetAndRotation(-1.5F, 8.0F, 5.0F, 0.0F, -0.091106186954104F, 0.0F));
        root.addOrReplaceChild("chain_top_cornerpiece_bottomback", CubeListBuilder.create()
                .texOffs(41, 27).mirror(false).addBox(-1.5F, -3.0F, 2.0F, 3F, 1F, 2F),
                PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        root.addOrReplaceChild("chain_mid_rightpiece", CubeListBuilder.create()
                .texOffs(13, 0).mirror(false).addBox(2.0F, -5.0F, -1.5F, 3F, 10F, 3F),
                PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        root.addOrReplaceChild("chain_top_cornerpiece_bottomfront", CubeListBuilder.create()
                .texOffs(41, 23).mirror(false).addBox(-1.5F, -3.0F, -4.0F, 3F, 1F, 2F),
                PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        root.addOrReplaceChild("fancy_bottomchain_back_left", CubeListBuilder.create()
                .texOffs(10, 38).mirror(false).addBox(0.0F, -2.0F, -1.0F, 1F, 2F, 1F),
                PartPose.offsetAndRotation(1.5F, 24.0F, 5.0F, 0.0F, 0.091106186954104F, 0.0F));
        root.addOrReplaceChild("chain_top_backpiece", CubeListBuilder.create()
                .texOffs(28, 23).mirror(false).addBox(-1.5F, -8.0F, 2.0F, 3F, 5F, 3F),
                PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        root.addOrReplaceChild("chain_mid_cornerpiece_topleft", CubeListBuilder.create()
                .texOffs(41, 0).mirror(false).addBox(2.0F, -6.0F, -1.5F, 2F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        root.addOrReplaceChild("chain_mid_cornerpiece_topright", CubeListBuilder.create()
                .texOffs(52, 0).mirror(false).addBox(-4.0F, -6.0F, -1.5F, 2F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        root.addOrReplaceChild("chain_mid_cornerpiece_bottomleft", CubeListBuilder.create()
                .texOffs(41, 5).mirror(false).addBox(2.0F, 5.0F, -1.5F, 2F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        root.addOrReplaceChild("chain_top_bottompiece", CubeListBuilder.create()
                .texOffs(0, 23).mirror(false).addBox(-1.5F, -4.0F, -2.0F, 3F, 3F, 4F),
                PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        root.addOrReplaceChild("fancy_topchain_front_right", CubeListBuilder.create()
                .texOffs(5, 42).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 1F, 2F, 1F),
                PartPose.offsetAndRotation(-1.5F, 8.0F, -5.0F, 0.0F, 0.091106186954104F, 0.0F));
        root.addOrReplaceChild("chain_bottom_cornerpiece_topfront", CubeListBuilder.create()
                .texOffs(41, 14).mirror(false).addBox(-1.5F, 2.0F, -4.0F, 3F, 1F, 2F),
                PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        root.addOrReplaceChild("fancy_midchain_left_front", CubeListBuilder.create()
                .texOffs(0, 32).mirror(false).addBox(-1.0F, -2.0F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(5.0F, 16.0F, -1.5F, 0.0F, 0.091106186954104F, 0.0F));
        root.addOrReplaceChild("fancy_bottomchain_back_right", CubeListBuilder.create()
                .texOffs(15, 38).mirror(false).addBox(-1.0F, -2.0F, -1.0F, 1F, 2F, 1F),
                PartPose.offsetAndRotation(-1.5F, 24.0F, 5.0F, 0.0F, -0.091106186954104F, 0.0F));
        root.addOrReplaceChild("chain_mid_cornerpiece_bottomright", CubeListBuilder.create()
                .texOffs(52, 5).mirror(false).addBox(-4.0F, 5.0F, -1.5F, 2F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        root.addOrReplaceChild("chain_bottom_cornerpiece_topback", CubeListBuilder.create()
                .texOffs(41, 18).mirror(false).addBox(-1.5F, 2.0F, 2.0F, 3F, 1F, 2F),
                PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        root.addOrReplaceChild("chain_mid_leftpiece", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-5.0F, -5.0F, -1.5F, 3F, 10F, 3F),
                PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        root.addOrReplaceChild("chain_mid_bottompiece", CubeListBuilder.create()
                .texOffs(26, 7).mirror(false).addBox(-2.0F, 4.0F, -1.5F, 4F, 3F, 3F),
                PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        root.addOrReplaceChild("fancy_topchain_front_left", CubeListBuilder.create()
                .texOffs(0, 42).mirror(false).addBox(0.0F, 0.0F, 0.0F, 1F, 2F, 1F),
                PartPose.offsetAndRotation(1.5F, 8.0F, -5.0F, 0.0F, -0.091106186954104F, 0.0F));
        root.addOrReplaceChild("chain_bottom_frontpiece", CubeListBuilder.create()
                .texOffs(15, 14).mirror(false).addBox(-1.5F, 3.0F, 2.0F, 3F, 5F, 3F),
                PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        root.addOrReplaceChild("fancy_bottomchain_front_right", CubeListBuilder.create()
                .texOffs(5, 38).mirror(false).addBox(-1.0F, -2.0F, 0.0F, 1F, 2F, 1F),
                PartPose.offsetAndRotation(-1.5F, 24.0F, -5.0F, 0.0F, 0.091106186954104F, 0.0F));
        root.addOrReplaceChild("chain_bottom_backpiece", CubeListBuilder.create()
                .texOffs(28, 14).mirror(false).addBox(-1.5F, 3.0F, -5.0F, 3F, 5F, 3F),
                PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        root.addOrReplaceChild("chain_bottom_toppiece", CubeListBuilder.create()
                .texOffs(0, 14).mirror(false).addBox(-1.5F, 1.0F, -2.0F, 3F, 3F, 4F),
                PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        root.addOrReplaceChild("fancy_midchain_left_back", CubeListBuilder.create()
                .texOffs(5, 32).mirror(false).addBox(-1.0F, -2.0F, 0.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(5.0F, 16.0F, 1.5F, 0.0F, -0.091106186954104F, 0.0F));
        root.addOrReplaceChild("fancy_midchain_right_back", CubeListBuilder.create()
                .texOffs(15, 32).mirror(false).addBox(0.0F, -2.0F, 0.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(-5.0F, 16.0F, 1.5F, 0.0F, 0.091106186954104F, 0.0F));
        root.addOrReplaceChild("chain_top_frontpiece", CubeListBuilder.create()
                .texOffs(15, 23).mirror(false).addBox(-1.5F, -8.0F, -5.0F, 3F, 5F, 3F),
                PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        root.addOrReplaceChild("fancy_midchain_right_front", CubeListBuilder.create()
                .texOffs(10, 32).mirror(false).addBox(0.0F, -2.0F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(-5.0F, 16.0F, -1.5F, 0.0F, -0.091106186954104F, 0.0F));
        root.addOrReplaceChild("chain_mid_toppiece", CubeListBuilder.create()
                .texOffs(26, 0).mirror(false).addBox(-2.0F, -7.0F, -1.5F, 4F, 3F, 3F),
                PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        root.addOrReplaceChild("fancy_topchain_back_left", CubeListBuilder.create()
                .texOffs(10, 42).mirror(false).addBox(0.0F, 0.0F, -1.0F, 1F, 2F, 1F),
                PartPose.offsetAndRotation(1.5F, 8.0F, 5.0F, 0.0F, 0.091106186954104F, 0.0F));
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
