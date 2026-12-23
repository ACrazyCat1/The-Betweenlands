package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelDraetonUpgradeAnchor<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelDraetonUpgradeAnchor(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part4 = root.addOrReplaceChild("anchor_main", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-1.0F, 0.0F, -1.0F, 2F, 8F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part6 = part4.addOrReplaceChild("anchor_hook2a", CubeListBuilder.create()
                .texOffs(0, 19).mirror(false).addBox(-1.01F, 0.0F, 0.0F, 2F, 3F, 2F),
                PartPose.offsetAndRotation(-1.0F, 8.0F, 0.0F, 0.7285004297824331F, 1.5707963267948966F, 0.0F));
        var part20 = part6.addOrReplaceChild("anchor_hook2b", CubeListBuilder.create()
                .texOffs(9, 19).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 2F, 3F, 2F),
                PartPose.offsetAndRotation(-0.02F, 3.0F, 0.0F, 0.8651597102135892F, 0.0F, 0.0F));
        var part9 = part20.addOrReplaceChild("anchor_hook2c", CubeListBuilder.create()
                .texOffs(18, 19).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 2F, 3F, 2F),
                PartPose.offsetAndRotation(-0.01F, 3.0F, 0.0F, 0.9105382707654417F, 0.0F, 0.0F));
        var part7 = part9.addOrReplaceChild("anchor_hook2d", CubeListBuilder.create()
                .texOffs(27, 19).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 2F, 3F, 2F),
                PartPose.offsetAndRotation(0.01F, 3.0F, 0.0F, 1.1383037381507017F, 0.0F, 0.0F));
        part7.addOrReplaceChild("anchor_hook2e", CubeListBuilder.create()
                .texOffs(36, 19).mirror(false).addBox(-1.01F, 0.0F, -3.0F, 2F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 3.0F, 2.0F, -0.27314402793711257F, 0.0F, 0.0F));
        var part10 = part4.addOrReplaceChild("anchor_hook3a", CubeListBuilder.create()
                .texOffs(0, 25).mirror(false).addBox(-1.01F, 0.0F, 0.0F, 2F, 3F, 2F),
                PartPose.offsetAndRotation(0.0F, 8.0F, 1.0F, 0.7285004297824331F, 3.141592653589793F, 0.0F));
        var part15 = part10.addOrReplaceChild("anchor_hook3b", CubeListBuilder.create()
                .texOffs(9, 25).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 2F, 3F, 2F),
                PartPose.offsetAndRotation(-0.02F, 3.0F, 0.0F, 0.8651597102135892F, 0.0F, 0.0F));
        var part11 = part15.addOrReplaceChild("anchor_hook3c", CubeListBuilder.create()
                .texOffs(18, 25).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 2F, 3F, 2F),
                PartPose.offsetAndRotation(-0.01F, 3.0F, 0.0F, 0.9105382707654417F, 0.0F, 0.0F));
        var part16 = part11.addOrReplaceChild("anchor_hook3d", CubeListBuilder.create()
                .texOffs(27, 25).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 2F, 3F, 2F),
                PartPose.offsetAndRotation(0.01F, 3.0F, 0.0F, 1.1383037381507017F, 0.0F, 0.0F));
        part16.addOrReplaceChild("anchor_hook3e", CubeListBuilder.create()
                .texOffs(36, 25).mirror(false).addBox(-1.01F, 0.0F, -3.0F, 2F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 3.0F, 2.0F, -0.27314402793711257F, 0.0F, 0.0F));
        part4.addOrReplaceChild("anchor_rope", CubeListBuilder.create()
                .texOffs(26, 0).mirror(false).addBox(-1.5F, -1.0F, -1.5F, 3F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, -0.091106186954104F, 0.136659280431156F, 0.0F));
        var part14 = part4.addOrReplaceChild("anchor_hook4a", CubeListBuilder.create()
                .texOffs(9, 7).mirror(false).addBox(-1.01F, 0.0F, 0.0F, 2F, 3F, 2F),
                PartPose.offsetAndRotation(1.0F, 8.0F, 0.0F, 0.7285004297824331F, -1.5707963267948966F, 0.0F));
        var part12 = part14.addOrReplaceChild("anchor_hook4b", CubeListBuilder.create()
                .texOffs(18, 7).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 2F, 3F, 2F),
                PartPose.offsetAndRotation(-0.02F, 3.0F, 0.0F, 0.8651597102135892F, 0.0F, 0.0F));
        var part22 = part12.addOrReplaceChild("anchor_hook4c", CubeListBuilder.create()
                .texOffs(27, 7).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 2F, 3F, 2F),
                PartPose.offsetAndRotation(-0.01F, 3.0F, 0.0F, 0.9105382707654417F, 0.0F, 0.0F));
        var part3 = part22.addOrReplaceChild("anchor_hook4d", CubeListBuilder.create()
                .texOffs(36, 7).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 2F, 3F, 2F),
                PartPose.offsetAndRotation(0.01F, 3.0F, 0.0F, 1.1383037381507017F, 0.0F, 0.0F));
        part3.addOrReplaceChild("anchor_hook4e", CubeListBuilder.create()
                .texOffs(45, 7).mirror(false).addBox(-1.01F, 0.0F, -3.0F, 2F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 3.0F, 2.0F, -0.27314402793711257F, 0.0F, 0.0F));
        var part17 = part4.addOrReplaceChild("anchor_hook1a", CubeListBuilder.create()
                .texOffs(0, 13).mirror(false).addBox(-1.01F, 0.0F, 0.0F, 2F, 3F, 2F),
                PartPose.offsetAndRotation(0.0F, 8.0F, -1.0F, 0.7285004297824331F, 0.0F, 0.0F));
        var part0 = part17.addOrReplaceChild("anchor_hook1b", CubeListBuilder.create()
                .texOffs(9, 13).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 2F, 3F, 2F),
                PartPose.offsetAndRotation(-0.02F, 3.0F, 0.0F, 0.8651597102135892F, 0.0F, 0.0F));
        var part18 = part0.addOrReplaceChild("anchor_hook1c", CubeListBuilder.create()
                .texOffs(18, 13).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 2F, 3F, 2F),
                PartPose.offsetAndRotation(-0.01F, 3.0F, 0.0F, 0.9105382707654417F, 0.0F, 0.0F));
        var part8 = part18.addOrReplaceChild("anchor_hook1d", CubeListBuilder.create()
                .texOffs(27, 13).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 2F, 3F, 2F),
                PartPose.offsetAndRotation(0.01F, 3.0F, 0.0F, 1.1383037381507017F, 0.0F, 0.0F));
        part8.addOrReplaceChild("anchor_hook1e", CubeListBuilder.create()
                .texOffs(36, 13).mirror(false).addBox(-1.01F, 0.0F, -3.0F, 2F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 3.0F, 2.0F, -0.27314402793711257F, 0.0F, 0.0F));
        part4.addOrReplaceChild("anchor_topsplit1", CubeListBuilder.create()
                .texOffs(9, 0).mirror(false).addBox(-2.0F, -2.0F, -2.0F, 4F, 2F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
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
