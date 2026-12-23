package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelTinyWormEggSac<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelTinyWormEggSac(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part7 = root.addOrReplaceChild("egg5", CubeListBuilder.create()
                .texOffs(0, 42).mirror(false).addBox(-3.0F, -5.0F, -3.0F, 6F, 6F, 6F),
                PartPose.offsetAndRotation(3.0F, 24.0F, -4.0F, 0.045553093477052F, -0.7740535232594852F, 0.091106186954104F));
        part7.addOrReplaceChild("egg5b", CubeListBuilder.create()
                .texOffs(25, 42).mirror(false).addBox(-2.0F, -1.0F, -2.0F, 4F, 1F, 4F),
                PartPose.offsetAndRotation(0.0F, -5.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part7.addOrReplaceChild("webbing5a", CubeListBuilder.create()
                .texOffs(42, 42).mirror(false).addBox(-3.0F, 0.0F, 0.0F, 6F, 4F, 0F),
                PartPose.offsetAndRotation(0.0F, -3.0F, 3.0F, 0.36425021489121656F, 0.0F, 0.0F));
        var part23 = part7.addOrReplaceChild("webbing5b", CubeListBuilder.create()
                .texOffs(55, 42).mirror(false).addBox(0.0F, 0.0F, 0.0F, 3F, 2F, 0F),
                PartPose.offsetAndRotation(0.0F, -4.0F, -3.0F, -0.22759093446006054F, 0.0F, -0.091106186954104F));
        part23.addOrReplaceChild("webbing5b2", CubeListBuilder.create()
                .texOffs(62, 42).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 4F, 2F, 0F),
                PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, -0.27314402793711257F, 0.0F, 0.0F));
        var part9 = root.addOrReplaceChild("egg8", CubeListBuilder.create()
                .texOffs(0, 77).mirror(false).addBox(-1.5F, -3.0F, -1.5F, 3F, 4F, 3F),
                PartPose.offsetAndRotation(6.0F, 24.0F, -0.5F, -0.045553093477052F, 0.0017453292519943296F, 0.136659280431156F));
        part9.addOrReplaceChild("webbing8a", CubeListBuilder.create()
                .texOffs(13, 77).mirror(false).addBox(-1.5F, 0.0F, 0.0F, 3F, 3F, 0F),
                PartPose.offsetAndRotation(0.0F, -2.0F, 1.5F, 0.31869712141416456F, 0.0F, 0.0F));
        var part12 = root.addOrReplaceChild("egg4", CubeListBuilder.create()
                .texOffs(0, 34).mirror(false).addBox(-1.5F, -3.0F, -1.5F, 3F, 4F, 3F),
                PartPose.offsetAndRotation(-5.0F, 24.0F, 1.0F, -0.045553093477052F, -0.40980330836826856F, -0.091106186954104F));
        part12.addOrReplaceChild("webbing4a", CubeListBuilder.create()
                .texOffs(13, 34).mirror(false).addBox(0.0F, 0.0F, -1.5F, 0F, 3F, 3F),
                PartPose.offsetAndRotation(1.5F, -2.0F, 0.0F, 0.0F, 0.0F, -0.31869712141416456F));
        var part16 = root.addOrReplaceChild("egg7", CubeListBuilder.create()
                .texOffs(0, 67).mirror(false).addBox(-2.0F, -4.0F, -2.0F, 4F, 5F, 4F),
                PartPose.offsetAndRotation(-1.5F, 24.0F, 4.5F, -0.18203784098300857F, -0.4553564018453205F, -0.136659280431156F));
        part16.addOrReplaceChild("webbing7a", CubeListBuilder.create()
                .texOffs(17, 67).mirror(false).addBox(-2.0F, 0.0F, 0.0F, 4F, 3F, 0F),
                PartPose.offsetAndRotation(0.0F, -3.0F, 2.0F, 0.27314402793711257F, 0.0F, 0.0F));
        part16.addOrReplaceChild("webbing7b", CubeListBuilder.create()
                .texOffs(26, 67).mirror(false).addBox(0.0F, 0.0F, -2.0F, 0F, 4F, 4F),
                PartPose.offsetAndRotation(-2.0F, -3.0F, 0.0F, 0.0F, 0.0F, 0.22759093446006054F));
        var part20 = root.addOrReplaceChild("egg1", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-2.0F, -4.0F, -2.0F, 4F, 5F, 4F),
                PartPose.offsetAndRotation(-2.0F, 24.0F, -4.0F, 0.136659280431156F, 0.22759093446006054F, 0.0F));
        part20.addOrReplaceChild("webbing1b", CubeListBuilder.create()
                .texOffs(26, 0).mirror(false).addBox(0.0F, 0.0F, -2.0F, 0F, 3F, 4F),
                PartPose.offsetAndRotation(-2.0F, -2.0F, 0.0F, -0.091106186954104F, 0.0F, 0.4553564018453205F));
        part20.addOrReplaceChild("webbing1a", CubeListBuilder.create()
                .texOffs(17, 0).mirror(false).addBox(-2.0F, 0.0F, 0.0F, 4F, 4F, 0F),
                PartPose.offsetAndRotation(0.0F, -2.0F, 2.0F, 0.40980330836826856F, 0.0F, -0.091106186954104F));
        var part21 = root.addOrReplaceChild("egg3", CubeListBuilder.create()
                .texOffs(0, 24).mirror(false).addBox(-2.0F, -4.0F, -2.0F, 4F, 5F, 4F),
                PartPose.offsetAndRotation(2.0F, 24.0F, 2.0F, -0.045553093477052F, -0.36425021489121656F, 0.045553093477052F));
        part21.addOrReplaceChild("webbing3a", CubeListBuilder.create()
                .texOffs(17, 24).mirror(false).addBox(-2.0F, 0.0F, 0.0F, 4F, 4F, 0F),
                PartPose.offsetAndRotation(0.0F, -3.0F, 2.0F, 0.31869712141416456F, 0.0F, 0.0F));
        var part24 = root.addOrReplaceChild("egg6", CubeListBuilder.create()
                .texOffs(0, 55).mirror(false).addBox(-2.5F, -5.0F, -2.5F, 5F, 6F, 5F),
                PartPose.offsetAndRotation(-2.0F, 24.0F, 0.0F, 0.0F, 0.0F, -0.091106186954104F));
        part24.addOrReplaceChild("webbing6a", CubeListBuilder.create()
                .texOffs(21, 55).mirror(false).addBox(0.0F, 0.0F, -2.5F, 0F, 4F, 5F),
                PartPose.offsetAndRotation(-2.5F, -3.0F, 0.0F, 0.0F, 0.0F, 0.36425021489121656F));
        part24.addOrReplaceChild("webbing6b", CubeListBuilder.create()
                .texOffs(32, 55).mirror(false).addBox(-2.5F, 0.0F, 0.0F, 5F, 4F, 0F),
                PartPose.offsetAndRotation(0.0F, -3.0F, 2.5F, 0.36425021489121656F, 0.0F, 0.045553093477052F));
        var part26 = root.addOrReplaceChild("egg2", CubeListBuilder.create()
                .texOffs(0, 10).mirror(false).addBox(-3.0F, -6.0F, -3.0F, 6F, 7F, 6F),
                PartPose.offsetAndRotation(2.0F, 24.0F, 2.0F, -0.045553093477052F, -0.18203784098300857F, 0.0F));
        part26.addOrReplaceChild("egg2b", CubeListBuilder.create()
                .texOffs(25, 10).mirror(false).addBox(-2.0F, -1.0F, -2.0F, 4F, 1F, 4F),
                PartPose.offsetAndRotation(0.0F, -6.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part26.addOrReplaceChild("webbing2b", CubeListBuilder.create()
                .texOffs(80, 10).mirror(false).addBox(-3.0F, 0.0F, 0.0F, 5F, 4F, 0F),
                PartPose.offsetAndRotation(0.0F, -3.0F, -3.0F, -0.40980330836826856F, 0.0F, 0.0F));
        part26.addOrReplaceChild("webbing2c", CubeListBuilder.create()
                .texOffs(56, 10).mirror(false).addBox(0.0F, 0.0F, -3.0F, 0F, 4F, 6F),
                PartPose.offsetAndRotation(-3.0F, -3.0F, 0.0F, 0.091106186954104F, 0.0F, 0.27314402793711257F));
        part26.addOrReplaceChild("webbing2d", CubeListBuilder.create()
                .texOffs(69, 10).mirror(false).addBox(-2.9F, 0.0F, 0.0F, 5F, 4F, 0F),
                PartPose.offsetAndRotation(0.0F, -3.0F, 3.0F, 0.31869712141416456F, 0.0F, 0.18203784098300857F));
        var part18 = part26.addOrReplaceChild("webbing2a", CubeListBuilder.create()
                .texOffs(42, 10).mirror(false).addBox(0.0F, 0.0F, 0.0F, 3F, 2F, 0F),
                PartPose.offsetAndRotation(0.0F, -4.0F, -3.0F, -0.36425021489121656F, 0.0F, -0.091106186954104F));
        part18.addOrReplaceChild("webbing2a2", CubeListBuilder.create()
                .texOffs(49, 10).mirror(false).addBox(0.0F, 0.0F, 0.0F, 3F, 4F, 0F),
                PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, -0.18203784098300857F, 0.0F, 0.0F));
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
