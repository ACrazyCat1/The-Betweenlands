package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelDarkDruid<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelDarkDruid(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        root.addOrReplaceChild("beard", CubeListBuilder.create()
                .texOffs(22, 104).mirror(false).addBox(-1.5F, -1F, -4.5F, 3F, 2F, 1F),
                PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        root.addOrReplaceChild("rightArm", CubeListBuilder.create()
                .texOffs(0, 92).mirror(false).addBox(-5F, -2F, -2F, 5F, 12F, 5F),
                PartPose.offsetAndRotation(-3F, 2F, 0F, 0F, 0F, 0F));
        root.addOrReplaceChild("rightCuff", CubeListBuilder.create()
                .texOffs(0, 84).mirror(false).addBox(-5.5F, 10F, -2.5F, 6F, 2F, 6F),
                PartPose.offsetAndRotation(-3F, 2F, 0F, 0F, 0F, 0F));
        root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(32, 107).mirror(false).addBox(-4F, 0F, -3F, 8F, 13F, 8F),
                PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        root.addOrReplaceChild("leftArm", CubeListBuilder.create()
                .texOffs(0, 92).mirror(false).addBox(0F, -2F, -2F, 5F, 12F, 5F),
                PartPose.offsetAndRotation(3F, 2F, 0F, 0F, 0F, 0F));
        root.addOrReplaceChild("leftCuff", CubeListBuilder.create()
                .texOffs(0, 84).mirror(false).addBox(-0.5F, 10F, -2.5F, 6F, 2F, 6F),
                PartPose.offsetAndRotation(3F, 2F, 0F, 0F, 0F, 0F));
        root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(30, 90).mirror(false).addBox(-4F, -8F, -4F, 8F, 8F, 9F),
                PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        root.addOrReplaceChild("hoodLeftTop", CubeListBuilder.create()
                .texOffs(0, 54).mirror(false).addBox(-4.5F, -15F, -4.5F, 4F, 1F, 9F),
                PartPose.offsetAndRotation(0F, 6F, 0F, 0F, 0F, 0.296706F));
        root.addOrReplaceChild("hoodLeft", CubeListBuilder.create()
                .texOffs(0, 64).mirror(false).addBox(4F, -8F, -4.5F, 1F, 11F, 9F),
                PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, -0.122173F));
        root.addOrReplaceChild("hoodRightTop", CubeListBuilder.create()
                .texOffs(0, 54).mirror(false).addBox(0.5F, -15F, -4.5F, 4F, 1F, 9F),
                PartPose.offsetAndRotation(0F, 6F, 0F, 0F, 0F, -0.296706F));
        root.addOrReplaceChild("hoodRight", CubeListBuilder.create()
                .texOffs(0, 64).mirror(false).addBox(-5F, -8F, -4.5F, 1F, 11F, 9F),
                PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.122173F));
        root.addOrReplaceChild("liripipe1", CubeListBuilder.create()
                .texOffs(58, 76).mirror(false).addBox(-1F, -0.5F, -0.5F, 2F, 6F, 1F),
                PartPose.offsetAndRotation(0F, 12F, 6F, 0F, 0F, 0F));
        root.addOrReplaceChild("liripipe2", CubeListBuilder.create()
                .texOffs(54, 63).mirror(false).addBox(-2F, -0.5F, -0.5F, 4F, 12F, 1F),
                PartPose.offsetAndRotation(0F, 0F, 6F, 0F, 0F, 0F));
        root.addOrReplaceChild("liripipe3", CubeListBuilder.create()
                .texOffs(50, 54).mirror(false).addBox(-3F, -0.5F, -0.5F, 6F, 8F, 1F),
                PartPose.offsetAndRotation(0F, -8F, 4.5F, 0.1745329F, 0F, 0F));
        root.addOrReplaceChild("robe1", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-4F, 0F, -3F, 8F, 5F, 8F),
                PartPose.offsetAndRotation(0F, 13F, 0F, 0F, 0F, 0F));
        root.addOrReplaceChild("robe2", CubeListBuilder.create()
                .texOffs(0, 13).mirror(false).addBox(-4.5F, 0F, -3.5F, 9F, 2F, 10F),
                PartPose.offsetAndRotation(0F, 18F, 0F, 0F, 0F, 0F));
        root.addOrReplaceChild("robe3", CubeListBuilder.create()
                .texOffs(0, 35).mirror(false).addBox(-5F, 0F, -4F, 10F, 1F, 15F),
                PartPose.offsetAndRotation(0F, 20F, 0F, 0F, 0F, 0F));
        root.addOrReplaceChild("robe4", CubeListBuilder.create()
                .texOffs(0, 132).mirror(false).addBox(-5.5F, 0F, -4.5F, 11F, 1F, 18F),
                PartPose.offsetAndRotation(0F, 21F, 0F, 0F, 0F, 0F));
        root.addOrReplaceChild("robe5", CubeListBuilder.create()
                .texOffs(0, 13).mirror(false).addBox(-3F, 1F, 6.5F, 6F, 1F, 2F),
                PartPose.offsetAndRotation(0F, 18F, 0F, 0F, 0F, 0F));
        root.addOrReplaceChild("robe6", CubeListBuilder.create()
                .texOffs(0, 25).mirror(false).addBox(-3F, 1F, 11F, 6F, 1F, 1F),
                PartPose.offsetAndRotation(0F, 19F, 0F, 0F, 0F, 0F));
        root.addOrReplaceChild("robe7", CubeListBuilder.create()
                .texOffs(0, 28).mirror(false).addBox(-4F, 0F, 13.5F, 8F, 1F, 2F),
                PartPose.offsetAndRotation(0F, 21F, 0F, 0F, 0F, 0F));
        return LayerDefinition.create(mesh, 64, 256);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(T entity, float swing, float speed, float age, float yaw, float pitch) {
    }
}
