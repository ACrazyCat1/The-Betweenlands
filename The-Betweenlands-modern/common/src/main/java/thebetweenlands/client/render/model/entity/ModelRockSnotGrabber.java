package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelRockSnotGrabber<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelRockSnotGrabber(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part0 = root.addOrReplaceChild("grabbybit_base", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-1.0F, -2.0F, -1.0F, 2F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part2 = part0.addOrReplaceChild("grabber3a", CubeListBuilder.create()
                .texOffs(0, 17).mirror(false).addBox(0.0F, -2.0F, -1.0F, 0F, 2F, 2F),
                PartPose.offsetAndRotation(-1.0F, -1.0F, 0.0F, 0.0F, 0.0F, -0.5462880558742251F));
        part2.addOrReplaceChild("grabber3b", CubeListBuilder.create()
                .texOffs(0, 18).mirror(false).addBox(0.0F, -3.0F, -2.0F, 0F, 3F, 4F),
                PartPose.offsetAndRotation(0.0F, -2.0F, 0.0F, 0.0F, 0.0F, 0.8196066167365371F));
        var part3 = part0.addOrReplaceChild("grabber2a", CubeListBuilder.create()
                .texOffs(0, 10).mirror(false).addBox(0.0F, -2.0F, -1.0F, 0F, 2F, 2F),
                PartPose.offsetAndRotation(1.0F, -1.0F, 0.0F, 0.0F, 0.0F, 0.5462880558742251F));
        part3.addOrReplaceChild("grabber2b", CubeListBuilder.create()
                .texOffs(0, 11).mirror(false).addBox(0.0F, -3.0F, -2.0F, 0F, 3F, 4F),
                PartPose.offsetAndRotation(0.0F, -2.0F, 0.0F, 0.0F, 0.0F, -0.8196066167365371F));
        var part6 = part0.addOrReplaceChild("grabber1a", CubeListBuilder.create()
                .texOffs(0, 5).mirror(false).addBox(-1.0F, -2.0F, 0.0F, 2F, 2F, 0F),
                PartPose.offsetAndRotation(0.0F, -1.0F, -1.0F, 0.5462880558742251F, 0.0F, 0.0F));
        part6.addOrReplaceChild("grabber1b", CubeListBuilder.create()
                .texOffs(0, 8).mirror(false).addBox(-2.0F, -3.0F, 0.0F, 4F, 3F, 0F),
                PartPose.offsetAndRotation(0.0F, -2.0F, 0.0F, -0.8196066167365371F, 0.0F, 0.0F));
        var part8 = part0.addOrReplaceChild("grabber4a", CubeListBuilder.create()
                .texOffs(0, 26).mirror(false).addBox(-1.0F, -2.0F, 0.0F, 2F, 2F, 0F),
                PartPose.offsetAndRotation(0.0F, -1.0F, 1.0F, -0.5462880558742251F, 0.0F, 0.0F));
        part8.addOrReplaceChild("grabber4b", CubeListBuilder.create()
                .texOffs(0, 29).mirror(false).addBox(-2.0F, -3.0F, 0.0F, 4F, 3F, 0F),
                PartPose.offsetAndRotation(0.0F, -2.0F, 0.0F, 0.8196066167365371F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 32, 32);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(T entity, float swing, float speed, float age, float yaw, float pitch) {
    }
}
