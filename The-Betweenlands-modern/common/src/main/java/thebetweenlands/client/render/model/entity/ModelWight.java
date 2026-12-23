package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelWight<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelWight(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part0 = root.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(50, 0).mirror(false).addBox(-1.5F, -3.0F, -1.5F, 3F, 4F, 3F),
                PartPose.offsetAndRotation(0.0F, -7.8F, -0.2F, 0.8196066167365371F, 0.0F, 0.0F));
        part0.addOrReplaceChild("head3", CubeListBuilder.create()
                .texOffs(85, 8).mirror(false).addBox(-3.5F, -1.2F, -2.2F, 7F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, -1.4F, 0.2F, -0.36425021489121656F, 0.0F, 0.0F));
        var part7 = part0.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(85, 0).mirror(false).addBox(-3.0F, -0.3F, -5.0F, 6F, 1F, 6F),
                PartPose.offsetAndRotation(0.0F, -2.0F, -1.7F, 0.5009094953223726F, 0.0F, 0.0F));
        part7.addOrReplaceChild("jawpieceleft", CubeListBuilder.create()
                .texOffs(110, 0).mirror(false).addBox(2.0F, -1.3F, -5.0F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part7.addOrReplaceChild("jawpieceright", CubeListBuilder.create()
                .texOffs(110, 5).mirror(false).addBox(-3.0F, -1.3F, -5.0F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part7.addOrReplaceChild("jawpiecemid", CubeListBuilder.create()
                .texOffs(110, 10).mirror(false).addBox(-1.0F, -1.3F, -5.0F, 2F, 1F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part0.addOrReplaceChild("head2", CubeListBuilder.create()
                .texOffs(85, 14).mirror(false).addBox(-4.0F, 1.3F, -0.8F, 8F, 1F, 4F),
                PartPose.offsetAndRotation(0.0F, -5.5F, -0.8F, -0.36425021489121656F, 0.0F, 0.0F));
        var part18 = part0.addOrReplaceChild("head1", CubeListBuilder.create()
                .texOffs(50, 8).mirror(false).addBox(-4.0F, -3.7F, -4.8F, 8F, 5F, 8F),
                PartPose.offsetAndRotation(0.0F, -5.5F, -0.8F, -0.36425021489121656F, 0.0F, 0.0F));
        part18.addOrReplaceChild("cap", CubeListBuilder.create()
                .texOffs(50, 27).mirror(false).addBox(-4.5F, -5.0F, 0.0F, 9F, 10F, 9F),
                PartPose.offsetAndRotation(0.0F, 0.75F, -5.3F, 0.0F, 0.0F, 0.0F));
        part18.addOrReplaceChild("headpieceright2", CubeListBuilder.create()
                .texOffs(73, 22).mirror(false).addBox(-3.0F, 1.3F, -3.8F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part18.addOrReplaceChild("headpieceright1", CubeListBuilder.create()
                .texOffs(57, 22).mirror(false).addBox(-3.0F, 1.3F, -4.8F, 2F, 1F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part18.addOrReplaceChild("headpieceleft1", CubeListBuilder.create()
                .texOffs(50, 22).mirror(false).addBox(1.0F, 1.3F, -4.8F, 2F, 1F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part18.addOrReplaceChild("headpieceleft2", CubeListBuilder.create()
                .texOffs(64, 22).mirror(false).addBox(2.0F, 1.3F, -3.8F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part8 = root.addOrReplaceChild("body_base", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-4.0F, -1.3F, -2.1F, 8F, 8F, 5F),
                PartPose.offsetAndRotation(0.0F, -2.5F, 1.7F, 0.045553093477052F, 0.0F, 0.0F));
        part8.addOrReplaceChild("armleft", CubeListBuilder.create()
                .texOffs(9, 28).mirror(false).addBox(0.0F, -1.0F, -1.0F, 2F, 22F, 2F),
                PartPose.offsetAndRotation(4.6F, -4.6F, -1.5F, -0.045553093477052F, -0.136659280431156F, 0.0F));
        part8.addOrReplaceChild("legright", CubeListBuilder.create()
                .texOffs(27, 28).mirror(false).addBox(-1.0F, -0.2F, -1.0F, 2F, 20F, 2F),
                PartPose.offsetAndRotation(-2.3F, 6.7F, 0.0F, -0.045553093477052F, 0.0F, 0.0F));
        part8.addOrReplaceChild("chest_right", CubeListBuilder.create()
                .texOffs(23, 14).mirror(false).addBox(-4.6F, -6.3F, -2.8F, 5F, 6F, 6F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.2832669375986797F, 0.136659280431156F, 0.03665191429188092F));
        part8.addOrReplaceChild("legleft", CubeListBuilder.create()
                .texOffs(18, 28).mirror(false).addBox(-1.0F, -0.2F, -1.0F, 2F, 20F, 2F),
                PartPose.offsetAndRotation(2.3F, 6.7F, 0.0F, -0.045553093477052F, 0.0F, 0.0F));
        part8.addOrReplaceChild("chest_left", CubeListBuilder.create()
                .texOffs(0, 14).mirror(false).addBox(-0.4F, -6.3F, -2.8F, 5F, 6F, 6F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.2832669375986797F, -0.136659280431156F, -0.03665191429188092F));
        part8.addOrReplaceChild("armright", CubeListBuilder.create()
                .texOffs(0, 28).mirror(false).addBox(-2.0F, -1.0F, -1.0F, 2F, 22F, 2F),
                PartPose.offsetAndRotation(-4.6F, -4.6F, -1.5F, -0.045553093477052F, 0.136659280431156F, 0.0F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(T entity, float swing, float speed, float age, float yaw, float pitch) {
    }
}
