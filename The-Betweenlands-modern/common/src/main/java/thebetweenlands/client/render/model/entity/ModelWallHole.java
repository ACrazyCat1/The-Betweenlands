package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelWallHole<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelWallHole(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part9 = root.addOrReplaceChild("frontPiece1", CubeListBuilder.create()
                .texOffs(24, 22).mirror(false).addBox(1.0F, 1.0F, 0.0F, 14F, 1F, 9F),
                PartPose.offsetAndRotation(-8.0F, 0.0F, -8.0F, 0.0F, 0.0F, 0.0F));
        part9.addOrReplaceChild("right", CubeListBuilder.create()
                .texOffs(32, 38).mirror(true).addBox(0.0F, 0.0F, 0.0F, 1F, 16F, 10F),
                PartPose.offsetAndRotation(15.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part9.addOrReplaceChild("frontPiece9", CubeListBuilder.create()
                .texOffs(15, 1).mirror(true).addBox(0.0F, 0.0F, 0.0F, 1F, 1F, 9F),
                PartPose.offsetAndRotation(13.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part9.addOrReplaceChild("back", CubeListBuilder.create()
                .texOffs(34, 0).mirror(false).addBox(0.0F, 0.0F, 0.0F, 14F, 14F, 1F),
                PartPose.offsetAndRotation(1.0F, 1.0F, 9.0F, 0.0F, 0.0F, 0.0F));
        part9.addOrReplaceChild("frontPiece8", CubeListBuilder.create()
                .texOffs(11, 12).mirror(true).addBox(0.0F, 0.0F, 0.0F, 4F, 1F, 9F),
                PartPose.offsetAndRotation(5.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part9.addOrReplaceChild("frontPiece5", CubeListBuilder.create()
                .texOffs(-8, 7).mirror(false).addBox(0.0F, 0.0F, 0.0F, 1F, 1F, 9F),
                PartPose.offsetAndRotation(1.0F, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part9.addOrReplaceChild("frontPiece7", CubeListBuilder.create()
                .texOffs(12, 34).mirror(false).addBox(0.0F, 0.0F, 0.0F, 8F, 1F, 9F),
                PartPose.offsetAndRotation(4.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part9.addOrReplaceChild("frontPiece17", CubeListBuilder.create()
                .texOffs(-8, 7).mirror(false).addBox(0.0F, 0.0F, 0.0F, 1F, 1F, 9F),
                PartPose.offsetAndRotation(3.0F, 14.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part9.addOrReplaceChild("frontPiece4", CubeListBuilder.create()
                .texOffs(-8, 7).mirror(false).addBox(0.0F, 0.0F, 0.0F, 1F, 4F, 9F),
                PartPose.offsetAndRotation(1.0F, 6.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part9.addOrReplaceChild("frontPiece12", CubeListBuilder.create()
                .texOffs(15, 1).mirror(true).addBox(0.0F, 0.0F, 0.0F, 1F, 2F, 9F),
                PartPose.offsetAndRotation(14.0F, 9.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part9.addOrReplaceChild("frontPiece15", CubeListBuilder.create()
                .texOffs(-8, 7).mirror(true).addBox(0.0F, 0.0F, 0.0F, 1F, 1F, 9F),
                PartPose.offsetAndRotation(9.0F, 14.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part9.addOrReplaceChild("left", CubeListBuilder.create()
                .texOffs(0, 38).mirror(false).addBox(0.0F, 0.0F, 0.0F, 1F, 16F, 10F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part9.addOrReplaceChild("top", CubeListBuilder.create()
                .texOffs(28, 36).mirror(false).addBox(0.0F, 0.0F, 0.0F, 14F, 1F, 10F),
                PartPose.offsetAndRotation(1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part9.addOrReplaceChild("frontPiece6", CubeListBuilder.create()
                .texOffs(-9, 7).mirror(false).addBox(0.0F, 0.0F, 0.0F, 2F, 2F, 9F),
                PartPose.offsetAndRotation(1.0F, 13.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part9.addOrReplaceChild("frontPiece14", CubeListBuilder.create()
                .texOffs(11, 1).mirror(true).addBox(0.0F, 0.0F, 0.0F, 5F, 2F, 9F),
                PartPose.offsetAndRotation(10.0F, 13.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part9.addOrReplaceChild("frontPiece2", CubeListBuilder.create()
                .texOffs(-8, 7).mirror(false).addBox(0.0F, 0.0F, 0.0F, 1F, 1F, 9F),
                PartPose.offsetAndRotation(1.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part9.addOrReplaceChild("frontPiece13", CubeListBuilder.create()
                .texOffs(12, 34).mirror(false).addBox(0.0F, 0.0F, 0.0F, 3F, 1F, 9F),
                PartPose.offsetAndRotation(12.0F, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part9.addOrReplaceChild("frontPiece10", CubeListBuilder.create()
                .texOffs(14, 1).mirror(true).addBox(0.0F, 0.0F, 0.0F, 1F, 2F, 9F),
                PartPose.offsetAndRotation(14.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part9.addOrReplaceChild("bottom", CubeListBuilder.create()
                .texOffs(10, 21).mirror(false).addBox(0.0F, 0.0F, 0.0F, 14F, 1F, 10F),
                PartPose.offsetAndRotation(1.0F, 15.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        root.addOrReplaceChild("window", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(0.0F, 0.0F, 0.0F, 16F, 16F, 0F),
                PartPose.offsetAndRotation(-8.0F, 0.0F, -8.0F, 0.0F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(T entity, float swing, float speed, float age, float yaw, float pitch) {
    }
}
