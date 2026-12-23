package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;

public final class ModelMireSnail<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelMireSnail(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        root.addOrReplaceChild("torso1", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-1.5F, 0F, -7F, 3F, 2F, 14F),
                PartPose.offsetAndRotation(0F, 22F, 0F, 0F, 0F, 0F));
        root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 17).mirror(false).addBox(-1F, -4.8F, -7F, 2F, 2F, 2F),
                PartPose.offsetAndRotation(0F, 22F, 0F, 0.7807508F, 0F, 0F));
        root.addOrReplaceChild("torso2", CubeListBuilder.create()
                .texOffs(0, 22).mirror(false).addBox(-2F, -1F, -5.5F, 4F, 3F, 6F),
                PartPose.offsetAndRotation(0F, 22F, 0F, 0F, 0F, 0F));
        root.addOrReplaceChild("shell1", CubeListBuilder.create()
                .texOffs(22, 0).mirror(false).addBox(-2.5F, -5F, -3F, 5F, 6F, 6F),
                PartPose.offsetAndRotation(0F, 22F, 0F, -0.3717861F, 0F, 0F));
        root.addOrReplaceChild("shell2", CubeListBuilder.create()
                .texOffs(35, 13).mirror(false).addBox(-3F, -4F, -2F, 6F, 4F, 4F),
                PartPose.offsetAndRotation(0F, 22F, 0F, -0.37179F, 0F, 0F));
        root.addOrReplaceChild("sensor1", CubeListBuilder.create()
                .texOffs(9, 16).mirror(false).addBox(-0.5F, -3F, -0.5F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(1F, 22F, -7F, 0.669215F, -0.5576792F, 0F));
        root.addOrReplaceChild("sensor2", CubeListBuilder.create()
                .texOffs(14, 16).mirror(false).addBox(-0.5F, -3F, -0.5F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(-1F, 22F, -7F, 0.669215F, 0.5576851F, 0F));
        root.addOrReplaceChild("sensor3", CubeListBuilder.create()
                .texOffs(17, 16).mirror(false).addBox(-0.5F, 1.5F, -2.5F, 1F, 0F, 2F),
                PartPose.offsetAndRotation(0F, 22F, -7F, -0.1115358F, -0.8179294F, 0F));
        root.addOrReplaceChild("sensor4", CubeListBuilder.create()
                .texOffs(17, 19).mirror(false).addBox(-0.5F, 1.5F, -2.5F, 1F, 0F, 2F),
                PartPose.offsetAndRotation(0F, 22F, -7F, -0.1115358F, 0.8179311F, 0F));
        root.addOrReplaceChild("sensor5", CubeListBuilder.create()
                .texOffs(22, 16).mirror(false).addBox(-0.5F, -1F, -0.5F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(1.5F, 21F, -5.5F, 0.7063936F, -0.9666439F, 0F));
        root.addOrReplaceChild("sensor6", CubeListBuilder.create()
                .texOffs(27, 16).mirror(false).addBox(-0.5F, -1F, -0.5F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(-1.5F, 21F, -5.5F, 0.7063936F, 0.9666506F, 0F));
        root.addOrReplaceChild("tree1", CubeListBuilder.create()
                .texOffs(21, 22).mirror(false).addBox(-2.5F, -2F, 0F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(0F, 16F, 0F, 0F, -0.3346075F, -0.1858931F));
        root.addOrReplaceChild("tree2", CubeListBuilder.create()
                .texOffs(21, 27).mirror(false).addBox(-2.3F, 1F, 0F, 1F, 2F, 1F),
                PartPose.offsetAndRotation(0F, 16F, 0F, 0F, -0.3346145F, 0.1858911F));
        root.addOrReplaceChild("tree3", CubeListBuilder.create()
                .texOffs(21, 30).mirror(false).addBox(-2F, 0.5F, 0F, 3F, 1F, 1F),
                PartPose.offsetAndRotation(0F, 16F, 0F, 0F, -0.3346145F, 0.3346055F));
        root.addOrReplaceChild("tree4", CubeListBuilder.create()
                .texOffs(29, 29).mirror(false).addBox(0F, 0F, 1F, 1F, 1F, 2F),
                PartPose.offsetAndRotation(0F, 16F, 0F, -0.5948578F, 0.2230717F, 0.1115358F));
        root.addOrReplaceChild("tree5", CubeListBuilder.create()
                .texOffs(35, 29).mirror(false).addBox(-2.5F, 0F, 0.5F, 1F, 1F, 2F),
                PartPose.offsetAndRotation(0F, 16F, 0F, -0.4833219F, -0.1115358F, 0F));
        root.addOrReplaceChild("leaf1", CubeListBuilder.create()
                .texOffs(26, 22).mirror(false).addBox(-4F, -3F, 0F, 3F, 2F, 3F),
                PartPose.offsetAndRotation(0F, 16F, 0F, 0F, -0.4461433F, 0F));
        root.addOrReplaceChild("leaf2", CubeListBuilder.create()
                .texOffs(39, 21).mirror(false).addBox(-2F, -4F, -3F, 4F, 2F, 4F),
                PartPose.offsetAndRotation(0F, 16F, 0F, 0F, 0.4089647F, 0.0743572F));
        root.addOrReplaceChild("leaf3", CubeListBuilder.create()
                .texOffs(45, 0).mirror(false).addBox(-1.5F, 2F, -4F, 4F, 2F, 4F),
                PartPose.offsetAndRotation(0F, 16F, 0F, 0.0743572F, -0.6320364F, 0F));
        return LayerDefinition.create(mesh, 64, 32);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(T entity, float swing, float speed, float age, float yaw, float pitch) {
        var animatedPart0 = root.getChild("sensor1");
        var animatedPart1 = root.getChild("sensor2");
        animatedPart0.xRot = Mth.cos(swing * 1F + (float) Math.PI) * 1.5F * speed + 0.5F;
        animatedPart1.xRot = Mth.cos(swing * 1F) * 1.5F * speed + 0.5F;
        animatedPart0.yRot = Mth.cos(swing * 1F + (float) Math.PI) * 1.5F * speed - 0.2F;
        animatedPart1.yRot = Mth.cos(swing * 1F) * 1.5F * speed + 0.2F;
    }
}
