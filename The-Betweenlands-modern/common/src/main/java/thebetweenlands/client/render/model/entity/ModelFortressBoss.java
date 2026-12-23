package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelFortressBoss<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelFortressBoss(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        root.addOrReplaceChild("eye", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-4.0F, -8.0F, -4.0F, 8F, 8F, 8F),
                PartPose.offsetAndRotation(0.0F, -7.0F, -4.0F, 0.045553093477052F, 0.0F, 0.0F));
        var part4 = root.addOrReplaceChild("cap1", CubeListBuilder.create()
                .texOffs(214, 0).mirror(false).addBox(-5.5F, 0.0F, -5.5F, 11F, 27F, 11F),
                PartPose.offsetAndRotation(0.0F, -18.12F, -4.09F, 0.045553093477052F, 0.0F, 0.0F));
        part4.addOrReplaceChild("cap2", CubeListBuilder.create()
                .texOffs(214, 39).mirror(false).addBox(-4.5F, 0.0F, -3.0F, 9F, 9F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 5.5F, 0.22759093446006054F, 0.0F, 0.0F));
        var part5 = root.addOrReplaceChild("cape1", CubeListBuilder.create()
                .texOffs(160, 0).mirror(false).addBox(-10.0F, 0.0F, 0.0F, 20F, 8F, 0F),
                PartPose.offsetAndRotation(0.0F, -0.8F, -5.7F, 0.091106186954104F, 0.0F, 0.0F));
        var part8 = part5.addOrReplaceChild("cape2", CubeListBuilder.create()
                .texOffs(160, 9).mirror(false).addBox(-11.0F, -6.0F, 0.0F, 22F, 6F, 0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.3203415791337103F, 0.0F, 0.0F));
        var part7 = part8.addOrReplaceChild("cape3", CubeListBuilder.create()
                .texOffs(160, 16).mirror(false).addBox(-12.0F, -4.0F, 0.0F, 24F, 4F, 0F),
                PartPose.offsetAndRotation(0.0F, -6.0F, 0.0F, -0.27314402793711257F, 0.0F, 0.0F));
        var part9 = part7.addOrReplaceChild("cape4", CubeListBuilder.create()
                .texOffs(160, 21).mirror(false).addBox(-12.0F, -4.0F, 0.0F, 24F, 4F, 0F),
                PartPose.offsetAndRotation(0.0F, -4.0F, 0.0F, -0.8196066167365371F, 0.0F, 0.0F));
        var part2 = part9.addOrReplaceChild("cape5", CubeListBuilder.create()
                .texOffs(160, 26).mirror(false).addBox(-12.0F, -8.0F, 0.0F, 24F, 8F, 0F),
                PartPose.offsetAndRotation(0.0F, -4.0F, 0.0F, -0.6829473363053812F, 0.0F, 0.0F));
        part2.addOrReplaceChild("cape6", CubeListBuilder.create()
                .texOffs(160, 35).mirror(false).addBox(-13.0F, -16.0F, 0.0F, 26F, 16F, 0F),
                PartPose.offsetAndRotation(0.0F, -8.0F, 0.0F, -0.18203784098300857F, 0.0F, 0.0F));
        part5.addOrReplaceChild("chainpiece2", CubeListBuilder.create()
                .texOffs(184, 104).mirror(false).addBox(-5.0F, -1.5F, 0.0F, 6F, 4F, 0F),
                PartPose.offsetAndRotation(6.0F, 8.0F, 0.0F, -0.045553093477052F, -0.045553093477052F, -0.5009094953223726F));
        var part11 = part5.addOrReplaceChild("chainpiece1", CubeListBuilder.create()
                .texOffs(160, 104).mirror(false).addBox(-1.0F, -1.5F, 0.0F, 6F, 4F, 0F),
                PartPose.offsetAndRotation(-6.0F, 8.0F, 0.0F, -0.045553093477052F, 0.045553093477052F, 0.5009094953223726F));
        part11.addOrReplaceChild("chainpiece3", CubeListBuilder.create()
                .texOffs(172, 104).mirror(false).addBox(-2.0F, -2.0F, 0.0F, 7F, 4F, 0F),
                PartPose.offsetAndRotation(5.0F, 0.0F, 0.0F, -0.27314402793711257F, 0.0F, -0.5009094953223726F));
        return LayerDefinition.create(mesh, 512, 256);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(T entity, float swing, float speed, float age, float yaw, float pitch) {
    }
}
