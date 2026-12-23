package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelWormArrow<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelWormArrow(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part3 = root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-1.5F, -1.5F, -6.5F, 3F, 3F, 3F),
                PartPose.offsetAndRotation(0.0F, 22.5F, 0.0F, 0.0F, 0.0F, 0.0F));
        part3.addOrReplaceChild("dat_detailed_hot_bod_2", CubeListBuilder.create()
                .texOffs(13, 0).mirror(false).addBox(-1.5F, -1.5F, -0.5F, 3F, 3F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part1 = part3.addOrReplaceChild("cute_lil_butt", CubeListBuilder.create()
                .texOffs(13, 7).mirror(false).addBox(-1.0F, -1.0F, 5.5F, 2F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part1.addOrReplaceChild("spoopy_stinger", CubeListBuilder.create()
                .texOffs(13, 11).mirror(false).addBox(-0.5F, -0.8F, 6.5F, 1F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, -1.5F, 1.0F, -0.18203784098300857F, 0.0F, 0.0F));
        part3.addOrReplaceChild("beak_left", CubeListBuilder.create()
                .texOffs(0, 14).mirror(false).addBox(-3.5F, -2.0F, -6.7F, 2F, 3F, 3F),
                PartPose.offsetAndRotation(1.5F, 0.5F, -1.5F, 0.0F, -0.31869712141416456F, 0.0F));
        part3.addOrReplaceChild("dat_detailed_hot_bod_3", CubeListBuilder.create()
                .texOffs(13, 0).mirror(false).addBox(-1.5F, -1.5F, 2.5F, 3F, 3F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part3.addOrReplaceChild("dat_detailed_hot_bod", CubeListBuilder.create()
                .texOffs(13, 0).mirror(false).addBox(-1.5F, -1.5F, -3.5F, 3F, 3F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part3.addOrReplaceChild("beak_right", CubeListBuilder.create()
                .texOffs(0, 7).mirror(false).addBox(1.5F, -1.5F, -6.7F, 2F, 3F, 3F),
                PartPose.offsetAndRotation(-1.5F, 0.0F, -1.5F, 0.0F, 0.31869712141416456F, 0.0F));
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
