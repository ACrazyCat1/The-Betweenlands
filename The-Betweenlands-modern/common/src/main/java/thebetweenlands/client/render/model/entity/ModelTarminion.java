package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;

public final class ModelTarminion<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelTarminion(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        root.addOrReplaceChild("torso", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-1.5F, 0F, -1.5F, 3F, 3F, 3F),
                PartPose.offsetAndRotation(0F, 18F, 0F, 0.1115358F, 0F, 0F));
        root.addOrReplaceChild("legleft1", CubeListBuilder.create()
                .texOffs(0, 7).mirror(false).addBox(0.04F, 2.2F, -1F, 1F, 2F, 2F),
                PartPose.offsetAndRotation(0F, 18F, 0F, -0.0371705F, 0F, -0.1487144F));
        root.addOrReplaceChild("legright1", CubeListBuilder.create()
                .texOffs(7, 7).mirror(false).addBox(-1F, 2.2F, -1F, 1F, 2F, 2F),
                PartPose.offsetAndRotation(0F, 18F, 0F, -0.0371705F, 0F, 0.1487195F));
        root.addOrReplaceChild("legleft2", CubeListBuilder.create()
                .texOffs(0, 12).mirror(false).addBox(-0.35F, -0.5F, -1F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(1F, 22F, 0F, 0.2602503F, 0F, 0F));
        root.addOrReplaceChild("legright2", CubeListBuilder.create()
                .texOffs(5, 12).mirror(false).addBox(-0.65F, -0.5F, -1F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(-1F, 22F, 0F, 0.2602503F, 0F, 0F));
        root.addOrReplaceChild("roots", CubeListBuilder.create()
                .texOffs(0, 17).mirror(false).addBox(-1.5F, 3F, -0.5F, 3F, 2F, 2F),
                PartPose.offsetAndRotation(0F, 18F, 0F, 0.0743654F, 0F, 0F));
        root.addOrReplaceChild("armleft", CubeListBuilder.create()
                .texOffs(0, 22).mirror(false).addBox(0F, -0.5F, -0.5F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(1F, 20F, 0F, -0.1487144F, -0.0743572F, -0.5948578F));
        root.addOrReplaceChild("armright", CubeListBuilder.create()
                .texOffs(5, 22).mirror(false).addBox(-1F, -0.5F, -0.5F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(-1F, 20F, 0F, -0.1487144F, 0.074351F, 0.5948606F));
        return LayerDefinition.create(mesh, 64, 32);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(T entity, float swing, float speed, float age, float yaw, float pitch) {
        var animatedPart0 = root.getChild("armleft");
        var animatedPart1 = root.getChild("armright");
        var animatedPart2 = root.getChild("legleft2");
        var animatedPart3 = root.getChild("legright2");
        animatedPart0.xRot = Mth.cos(swing * 1.5F + (float) Math.PI) * 2.0F * speed * 0.5F;
        animatedPart1.xRot = Mth.cos(swing * 1.5F) * 2.0F * speed * 0.5F;
        animatedPart2.xRot = Mth.cos(swing * 1.5F) * 1.4F * speed;
        animatedPart3.xRot = Mth.cos(swing * 1.5F + (float) Math.PI) * 1.4F * speed;
    }
}
