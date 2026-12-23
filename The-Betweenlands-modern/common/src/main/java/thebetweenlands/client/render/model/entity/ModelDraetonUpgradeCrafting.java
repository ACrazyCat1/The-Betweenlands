package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelDraetonUpgradeCrafting<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelDraetonUpgradeCrafting(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part15 = root.addOrReplaceChild("crafting_mainrotation", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 0F, 0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part2 = part15.addOrReplaceChild("craftingbench1", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(0.0F, 0.0F, -5.0F, 10F, 2F, 10F),
                PartPose.offsetAndRotation(0.0F, -2.0F, 0.0F, 0.0F, 0.0F, 0.136659280431156F));
        var part5 = part2.addOrReplaceChild("support1a", CubeListBuilder.create()
                .texOffs(0, 13).mirror(true).addBox(-4.0F, 0.0F, -1.0F, 4F, 2F, 2F),
                PartPose.offsetAndRotation(8.0F, 1.0F, 3.0F, 0.0F, 0.0F, -0.091106186954104F));
        var part0 = part5.addOrReplaceChild("support1b", CubeListBuilder.create()
                .texOffs(0, 18).mirror(false).addBox(-4.0F, 0.0F, -0.99F, 4F, 2F, 2F),
                PartPose.offsetAndRotation(-4.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.40980330836826856F));
        part0.addOrReplaceChild("support1c", CubeListBuilder.create()
                .texOffs(0, 23).mirror(false).addBox(-5.0F, 0.0F, -1.0F, 5F, 2F, 2F),
                PartPose.offsetAndRotation(-4.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.40980330836826856F));
        var part9 = part2.addOrReplaceChild("sawhandle", CubeListBuilder.create()
                .texOffs(41, 0).mirror(false).addBox(-1.5F, 0.0F, 0.0F, 3F, 2F, 1F),
                PartPose.offsetAndRotation(3.0F, 0.5F, 5.0F, 0.0F, 0.045553093477052F, -0.136659280431156F));
        part9.addOrReplaceChild("sawblade", CubeListBuilder.create()
                .texOffs(41, 4).mirror(false).addBox(-1.5F, 0.0F, 0.0F, 3F, 6F, 0F),
                PartPose.offsetAndRotation(0.0F, 2.0F, 0.5F, 0.0F, 0.0F, 0.0F));
        var part10 = part2.addOrReplaceChild("thonghandle1", CubeListBuilder.create()
                .texOffs(41, 16).mirror(false).addBox(-0.5F, -1.5F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(7.5F, 1.0F, -5.0F, 0.0F, 0.0F, -0.27314402793711257F));
        part10.addOrReplaceChild("thonghead1", CubeListBuilder.create()
                .texOffs(41, 22).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 2F, 3F, 0F),
                PartPose.offsetAndRotation(-0.5F, 2.5F, -0.5F, 0.0F, 0.0F, 0.0F));
        var part7 = part10.addOrReplaceChild("thonghandle2", CubeListBuilder.create()
                .texOffs(46, 16).mirror(false).addBox(-1.0F, -4.0F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(-0.5F, 2.5F, 0.0F, 0.0F, 0.0F, -0.091106186954104F));
        part7.addOrReplaceChild("thonghead2", CubeListBuilder.create()
                .texOffs(46, 22).mirror(false).addBox(-1.0F, 0.0F, -0.1F, 2F, 3F, 0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -0.5F, 0.0F, 0.0F, 0.0F));
        var part11 = part2.addOrReplaceChild("support2a", CubeListBuilder.create()
                .texOffs(15, 13).mirror(true).addBox(-4.0F, 0.0F, -1.0F, 4F, 2F, 2F),
                PartPose.offsetAndRotation(8.0F, 1.0F, -3.0F, 0.0F, 0.0F, -0.091106186954104F));
        var part12 = part11.addOrReplaceChild("support2b", CubeListBuilder.create()
                .texOffs(15, 18).mirror(false).addBox(-4.0F, 0.0F, -1.01F, 4F, 2F, 2F),
                PartPose.offsetAndRotation(-4.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.40980330836826856F));
        part12.addOrReplaceChild("support2c", CubeListBuilder.create()
                .texOffs(15, 23).mirror(false).addBox(-5.0F, 0.0F, -1.0F, 5F, 2F, 2F),
                PartPose.offsetAndRotation(-4.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.40980330836826856F));
        var part14 = part2.addOrReplaceChild("hammerhandle", CubeListBuilder.create()
                .texOffs(50, 0).mirror(false).addBox(0.0F, -1.0F, -1.0F, 1F, 6F, 1F),
                PartPose.offsetAndRotation(3.0F, 1.0F, -5.0F, 0.0F, -0.18203784098300857F, -0.136659280431156F));
        part14.addOrReplaceChild("hammerhead", CubeListBuilder.create()
                .texOffs(50, 8).mirror(false).addBox(-1.5F, 0.0F, -1.0F, 3F, 2F, 2F),
                PartPose.offsetAndRotation(0.5F, 5.0F, -0.5F, 0.0F, 0.0F, 0.0F));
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
