package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelBloodSnail<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelBloodSnail(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part12 = root.addOrReplaceChild("body_base", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-2.0F, -3.0F, 0.0F, 4F, 3F, 6F),
                PartPose.offsetAndRotation(0.0F, 24.0F, -3.0F, -0.091106186954104F, 0.0F, 0.0F));
        var part1 = part12.addOrReplaceChild("shell1", CubeListBuilder.create()
                .texOffs(21, 0).mirror(false).addBox(-2.5F, -3.0F, 0.0F, 5F, 5F, 1F),
                PartPose.offsetAndRotation(0.0F, -2.0F, 1.0F, 0.5462880558742251F, -0.045553093477052F, 0.18203784098300857F));
        var part11 = part1.addOrReplaceChild("shell2", CubeListBuilder.create()
                .texOffs(21, 7).mirror(false).addBox(-3.0F, -0.5F, 0.0F, 6F, 6F, 3F),
                PartPose.offsetAndRotation(0.0F, -3.0F, 1.0F, -0.091106186954104F, 0.0F, 0.0F));
        var part0 = part11.addOrReplaceChild("shell3", CubeListBuilder.create()
                .texOffs(21, 17).mirror(false).addBox(-2.5F, 0.0F, 0.0F, 5F, 5F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, -0.091106186954104F, 0.0F, 0.0F));
        var part2 = part0.addOrReplaceChild("shell4", CubeListBuilder.create()
                .texOffs(21, 25).mirror(false).addBox(-2.0F, 0.0F, 0.0F, 4F, 4F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.5F, 2.0F, -0.091106186954104F, 0.0F, 0.0F));
        part2.addOrReplaceChild("shell5", CubeListBuilder.create()
                .texOffs(34, 0).mirror(false).addBox(-1.5F, 0.0F, 0.0F, 3F, 3F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, 2.0F, -0.091106186954104F, 0.0F, 0.0F));
        var part9 = part12.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 16).mirror(false).addBox(-1.5F, 0.0F, -2.0F, 3F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, -2.0F, 0.0F, 0.091106186954104F, 0.0F, 0.0F));
        part9.addOrReplaceChild("sensorright1", CubeListBuilder.create()
                .texOffs(0, 25).mirror(false).addBox(-0.5F, -2.0F, -0.5F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(-1.5F, 0.0F, -1.5F, 0.8651597102135892F, 0.6829473363053812F, 0.0F));
        var part5 = part9.addOrReplaceChild("snout_i_guess", CubeListBuilder.create()
                .texOffs(0, 21).mirror(false).addBox(-1.0F, 0.0F, -1.0F, 2F, 2F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.5F, -2.0F, 0.4553564018453205F, 0.0F, 0.0F));
        part5.addOrReplaceChild("sensorleft2", CubeListBuilder.create()
                .texOffs(7, 21).mirror(false).addBox(-0.5F, 0.0F, -2.0F, 1F, 0F, 2F),
                PartPose.offsetAndRotation(0.5F, 1.5F, 0.0F, -0.40980330836826856F, -0.5918411493512771F, -0.18203784098300857F));
        part5.addOrReplaceChild("sensorright2", CubeListBuilder.create()
                .texOffs(5, 21).mirror(false).addBox(-0.5F, 0.0F, -2.0F, 1F, 0F, 2F),
                PartPose.offsetAndRotation(-0.5F, 1.5F, 0.0F, -0.40980330836826856F, 0.5918411493512771F, 0.18203784098300857F));
        part9.addOrReplaceChild("sensorleft1", CubeListBuilder.create()
                .texOffs(5, 25).mirror(false).addBox(-0.5F, -2.0F, -0.5F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(1.5F, 0.0F, -1.5F, 0.8651597102135892F, -0.6829473363053812F, 0.0F));
        part12.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(0, 10).mirror(false).addBox(-1.5F, -2.0F, 0.0F, 3F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, -0.2F, 6.0F, 0.091106186954104F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 64, 32);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(T entity, float swing, float speed, float age, float yaw, float pitch) {
    }
}
