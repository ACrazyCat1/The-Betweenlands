package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelBoulderSprite<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelBoulderSprite(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part6 = root.addOrReplaceChild("block_main", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-8.0F, -8.5F, -6.5F, 16F, 16F, 13F),
                PartPose.offsetAndRotation(0.0F, 12.6F, 1.8F, -0.045553093477052F, 0.0F, 0.0F));
        var part0 = part6.addOrReplaceChild("mosstache_left1", CubeListBuilder.create()
                .texOffs(0, 61).mirror(false).addBox(0.0F, -3.0F, -3.0F, 4F, 3F, 3F),
                PartPose.offsetAndRotation(0.0F, 6.0F, -6.5F, 0.0F, 0.0F, 0.091106186954104F));
        part0.addOrReplaceChild("mossbush_left1", CubeListBuilder.create()
                .texOffs(36, 61).mirror(false).addBox(-0.5F, -3.5F, -3.5F, 5F, 4F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part0.addOrReplaceChild("mosstache_left2", CubeListBuilder.create()
                .texOffs(15, 61).mirror(false).addBox(0.0F, -3.0F, -2.99F, 5F, 3F, 5F),
                PartPose.offsetAndRotation(4.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.27314402793711257F));
        var part3 = part6.addOrReplaceChild("lebushybeard", CubeListBuilder.create()
                .texOffs(0, 81).mirror(false).addBox(-8.5F, -4.0F, -3.0F, 17F, 4F, 4F),
                PartPose.offsetAndRotation(0.0F, 7.5F, -6.5F, -0.091106186954104F, 0.0F, 0.0F));
        part3.addOrReplaceChild("actualbush", CubeListBuilder.create()
                .texOffs(0, 91).mirror(false).addBox(-7.5F, 0.0F, 0.0F, 15F, 4F, 8F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, 0.136659280431156F, 0.0F, 0.0F));
        part3.addOrReplaceChild("lebushybeard_sideleft", CubeListBuilder.create()
                .texOffs(43, 81).mirror(false).addBox(-3.0F, -4.0F, 0.0F, 3F, 4F, 5F),
                PartPose.offsetAndRotation(8.5F, 0.0F, 1.0F, 0.091106186954104F, 0.0F, 0.0F));
        part3.addOrReplaceChild("extrabush", CubeListBuilder.create()
                .texOffs(47, 91).mirror(false).addBox(-2.5F, -2.5F, -0.4F, 5F, 5F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, 0.136659280431156F, 0.0F, 0.0F));
        part3.addOrReplaceChild("lebushybeard_sideright", CubeListBuilder.create()
                .texOffs(60, 81).mirror(false).addBox(0.0F, -4.0F, 0.0F, 3F, 4F, 5F),
                PartPose.offsetAndRotation(-8.5F, 0.0F, 1.0F, 0.091106186954104F, 0.0F, 0.0F));
        part6.addOrReplaceChild("leg_right", CubeListBuilder.create()
                .texOffs(84, 0).mirror(false).addBox(-3.0F, 0.0F, -6.0F, 6F, 4F, 6F),
                PartPose.offsetAndRotation(-4.0F, 7.5F, 2.5F, 0.045553093477052F, 0.0F, 0.0F));
        var part8 = part6.addOrReplaceChild("mosstache_right1", CubeListBuilder.create()
                .texOffs(0, 71).mirror(false).addBox(-4.0F, -3.0F, -3.0F, 4F, 3F, 3F),
                PartPose.offsetAndRotation(0.0F, 6.0F, -6.5F, 0.0F, 0.0F, -0.091106186954104F));
        part8.addOrReplaceChild("mossbush_right1", CubeListBuilder.create()
                .texOffs(36, 71).mirror(false).addBox(-4.5F, -3.5F, -3.5F, 5F, 4F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part8.addOrReplaceChild("mosstache_right2", CubeListBuilder.create()
                .texOffs(15, 71).mirror(false).addBox(-5.0F, -3.0F, -3.0F, 5F, 3F, 5F),
                PartPose.offsetAndRotation(-4.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.27314402793711257F));
        part6.addOrReplaceChild("leg_left", CubeListBuilder.create()
                .texOffs(59, 0).mirror(false).addBox(-3.0F, 0.0F, -6.0F, 6F, 4F, 6F),
                PartPose.offsetAndRotation(4.0F, 7.5F, 2.5F, 0.045553093477052F, 0.0F, 0.0F));
        var part14 = part6.addOrReplaceChild("nosebridge", CubeListBuilder.create()
                .texOffs(0, 50).mirror(false).addBox(-2.0F, -6.0F, -4.0F, 4F, 6F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.5F, -6.5F, -0.091106186954104F, 0.0F, 0.0F));
        var part7 = part14.addOrReplaceChild("nosetip", CubeListBuilder.create()
                .texOffs(17, 50).mirror(false).addBox(-2.01F, 0.0F, 0.0F, 4F, 3F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -4.0F, 0.18203784098300857F, 0.0F, 0.0F));
        part7.addOrReplaceChild("nosewings", CubeListBuilder.create()
                .texOffs(34, 50).mirror(false).addBox(-4.0F, 0.0F, 0.0F, 8F, 4F, 4F),
                PartPose.offsetAndRotation(0.0F, -1.0F, 1.0F, 0.0F, 0.0F, 0.0F));
        var part19 = part6.addOrReplaceChild("brow1", CubeListBuilder.create()
                .texOffs(0, 31).mirror(false).addBox(-8.0F, 0.0F, -2.0F, 16F, 4F, 2F),
                PartPose.offsetAndRotation(0.0F, -8.5F, -6.5F, 0.0F, 0.0F, 0.0F));
        part19.addOrReplaceChild("brow_right", CubeListBuilder.create()
                .texOffs(31, 38).mirror(false).addBox(-8.0F, 0.0F, -1.0F, 8F, 4F, 7F),
                PartPose.offsetAndRotation(-1.0F, 2.0F, -2.0F, 0.0F, 0.0F, 0.045553093477052F));
        part19.addOrReplaceChild("brow_left", CubeListBuilder.create()
                .texOffs(0, 38).mirror(false).addBox(0.0F, 0.0F, -1.0F, 8F, 4F, 7F),
                PartPose.offsetAndRotation(1.0F, 2.0F, -2.0F, 0.0F, 0.0F, -0.045553093477052F));
        part6.addOrReplaceChild("stalactites", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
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
