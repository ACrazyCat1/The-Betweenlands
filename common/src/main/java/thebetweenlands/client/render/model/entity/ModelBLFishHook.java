package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelBLFishHook<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelBLFishHook(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part0 = root.addOrReplaceChild("main_floater", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-1.5F, -2.0F, -1.5F, 3F, 4F, 3F),
                PartPose.offsetAndRotation(0.0F, 21.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part1 = part0.addOrReplaceChild("baiter_right1b", CubeListBuilder.create()
                .texOffs(7, 8).mirror(false).addBox(0.0F, -2.0F, -1.5F, 0F, 2F, 3F),
                PartPose.offsetAndRotation(-1.5F, -1.0F, 0.0F, 0.0F, 0.0F, -0.36425021489121656F));
        part1.addOrReplaceChild("baiter_right1c", CubeListBuilder.create()
                .texOffs(7, 11).mirror(false).addBox(0.0F, -2.0F, -1.5F, 0F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, -2.0F, 0.0F, 0.0F, 0.0F, -0.36425021489121656F));
        part0.addOrReplaceChild("baiter_right1a", CubeListBuilder.create()
                .texOffs(7, 5).mirror(false).addBox(0.0F, 0.0F, -1.5F, 0F, 2F, 3F),
                PartPose.offsetAndRotation(-1.5F, 1.0F, 0.0F, 0.0F, 0.0F, 0.18203784098300857F));
        part0.addOrReplaceChild("floater_tip", CubeListBuilder.create()
                .texOffs(0, 17).mirror(false).addBox(-0.5F, -5.0F, -0.5F, 1F, 5F, 1F),
                PartPose.offsetAndRotation(0.0F, -2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part7 = part0.addOrReplaceChild("baiter_left1b", CubeListBuilder.create()
                .texOffs(0, 8).mirror(false).addBox(0.0F, -2.0F, -1.5F, 0F, 2F, 3F),
                PartPose.offsetAndRotation(1.5F, -1.0F, 0.0F, 0.0F, 0.0F, 0.36425021489121656F));
        part7.addOrReplaceChild("baiter_left1c", CubeListBuilder.create()
                .texOffs(0, 11).mirror(false).addBox(0.0F, -2.0F, -1.5F, 0F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, -2.0F, 0.0F, 0.0F, 0.0F, 0.36425021489121656F));
        var part8 = part0.addOrReplaceChild("floater_connection", CubeListBuilder.create()
                .texOffs(5, 17).mirror(false).addBox(-0.5F, 0.0F, -0.5F, 1F, 1F, 1F),
                PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part8.addOrReplaceChild("hook", CubeListBuilder.create()
                .texOffs(5, 16).mirror(false).addBox(0.0F, 0.0F, -2.0F, 0F, 4F, 4F),
                PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part0.addOrReplaceChild("baiter_left1a", CubeListBuilder.create()
                .texOffs(0, 5).mirror(false).addBox(0.0F, 0.0F, -1.5F, 0F, 2F, 3F),
                PartPose.offsetAndRotation(1.5F, 1.0F, 0.0F, 0.0F, 0.0F, -0.18203784098300857F));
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
