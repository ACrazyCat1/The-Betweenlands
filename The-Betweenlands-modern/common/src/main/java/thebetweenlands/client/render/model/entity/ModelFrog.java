package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelFrog<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelFrog(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 10).mirror(false).addBox(-1.5F, -1.0F, -3.0F, 3F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 19.0F, 0.0F, -0.07435719668865202F, 0.0F, 0.0F));
        root.addOrReplaceChild("legfrontleft2", CubeListBuilder.create()
                .texOffs(25, 6).mirror(false).addBox(1.0F, 0.5F, -0.5F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(2.0F, 20.0F, 0.0F, -0.40896469354629517F, 0.0F, 0.5948578119277954F));
        root.addOrReplaceChild("torso", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-2.5F, -1.0F, 0.0F, 5F, 3F, 6F),
                PartPose.offsetAndRotation(0.0F, 19.0F, 0.0F, -0.5948578119277954F, 0.0F, 0.0F));
        var part3 = root.addOrReplaceChild("legbackleft1", CubeListBuilder.create()
                .texOffs(25, 11).mirror(false).addBox(-0.5F, -1.5F, -0.5F, 2F, 2F, 3F),
                PartPose.offsetAndRotation(2.0F, 22.0F, 3.0F, -0.296705972839036F, -0.15707963267948966F, -0.19198621771937624F));
        part3.addOrReplaceChild("legbackleft2", CubeListBuilder.create()
                .texOffs(25, 17).mirror(false).addBox(-0.5F, 0.1F, -3.9F, 1F, 1F, 4F),
                PartPose.offsetAndRotation(1.0F, 0.3F, 2.0F, 0.45378560551852565F, 0.0F, 0.19198621771937624F));
        var part6 = root.addOrReplaceChild("legbackright1", CubeListBuilder.create()
                .texOffs(36, 11).mirror(false).addBox(-1.5F, -1.5F, -0.5F, 2F, 2F, 3F),
                PartPose.offsetAndRotation(-2.0F, 22.0F, 3.0F, -0.296705972839036F, 0.15707963267948966F, 0.19198621771937624F));
        part6.addOrReplaceChild("legbackright2", CubeListBuilder.create()
                .texOffs(36, 17).mirror(false).addBox(-0.5F, 0.1F, -3.9F, 1F, 1F, 4F),
                PartPose.offsetAndRotation(-1.0F, 0.3F, 2.0F, 0.45378560551852565F, 0.0F, -0.19198621771937624F));
        root.addOrReplaceChild("legfrontright2", CubeListBuilder.create()
                .texOffs(30, 6).mirror(false).addBox(-2.0F, 0.5F, -0.5F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(-2.0F, 20.0F, 0.0F, -0.40896469354629517F, 0.0F, -0.5948606133460999F));
        root.addOrReplaceChild("legfrontright1", CubeListBuilder.create()
                .texOffs(32, 0).mirror(false).addBox(-1.0F, -1.0F, -0.5F, 1F, 3F, 2F),
                PartPose.offsetAndRotation(-2.0F, 20.0F, 0.0F, -0.0743509978055954F, -0.18589499592781067F, 0.37178999185562134F));
        root.addOrReplaceChild("legfrontleft1", CubeListBuilder.create()
                .texOffs(25, 0).mirror(false).addBox(0.0F, -1.0F, -0.5F, 1F, 3F, 2F),
                PartPose.offsetAndRotation(2.0F, 20.0F, 0.0F, -0.07435719668865202F, 0.18589310348033902F, -0.3717860877513886F));
        return LayerDefinition.create(mesh, 64, 32);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(T entity, float swing, float speed, float age, float yaw, float pitch) {
        var animatedPart0 = root.getChild("head");
        animatedPart0.yRot = yaw / (180F / (float) Math.PI);
        animatedPart0.xRot = pitch / (180F / (float) Math.PI) - 0.07435719668865202F + (float) Math.sin(age / 8.0F) / 15.0F;
    }
}
