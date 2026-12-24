package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelFreshwaterUrchin<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelFreshwaterUrchin(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part5 = root.addOrReplaceChild("base", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-3.0F, -4.0F, -3.0F, 6F, 4F, 6F),
                PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part5.addOrReplaceChild("spike_r2", CubeListBuilder.create()
                .texOffs(30, 27).mirror(false).addBox(0.0F, -2.0F, -3.0F, 0F, 2F, 6F),
                PartPose.offsetAndRotation(-3.0F, -4.0F, 0.0F, 0.0F, 0.0F, -0.7853981633974483F));
        part5.addOrReplaceChild("spike_f2", CubeListBuilder.create()
                .texOffs(0, 33).mirror(false).addBox(-3.0F, -2.0F, 0.0F, 6F, 2F, 0F),
                PartPose.offsetAndRotation(0.0F, -4.0F, 3.0F, -0.7853981633974483F, 0.0F, 0.0F));
        part5.addOrReplaceChild("spike_f4", CubeListBuilder.create()
                .texOffs(0, 43).mirror(false).addBox(-3.0F, -2.0F, 0.0F, 6F, 2F, 0F),
                PartPose.offsetAndRotation(0.0F, -2.0F, -3.0F, 1.4570008595648662F, 0.0F, 0.0F));
        part5.addOrReplaceChild("spike_r4", CubeListBuilder.create()
                .texOffs(30, 37).mirror(false).addBox(0.0F, -2.0F, -3.0F, 0F, 2F, 6F),
                PartPose.offsetAndRotation(-3.0F, -2.0F, 0.0F, 0.0F, 0.0F, -1.4570008595648662F));
        part5.addOrReplaceChild("spike_l2", CubeListBuilder.create()
                .texOffs(15, 27).mirror(false).addBox(0.0F, -2.0F, -3.0F, 0F, 2F, 6F),
                PartPose.offsetAndRotation(3.0F, -4.0F, 0.0F, 0.0F, 0.0F, 0.7853981633974483F));
        var part17 = part5.addOrReplaceChild("spike_rotationpoint", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 0F, 0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.7853981633974483F, 0.0F));
        part17.addOrReplaceChild("spike_b1", CubeListBuilder.create()
                .texOffs(45, 29).mirror(false).addBox(-3.0F, -3.0F, 0.0F, 6F, 3F, 0F),
                PartPose.offsetAndRotation(0.0F, -4.0F, 1.0F, -0.40980330836826856F, 0.0F, 0.0F));
        part17.addOrReplaceChild("spike_r3", CubeListBuilder.create()
                .texOffs(30, 29).mirror(false).addBox(0.0F, -6.0F, -3.5F, 0F, 6F, 7F),
                PartPose.offsetAndRotation(-1.0F, -2.5F, 0.0F, 0.0F, 0.0F, -1.2747884856566583F));
        part17.addOrReplaceChild("spike_r1", CubeListBuilder.create()
                .texOffs(30, 23).mirror(false).addBox(0.0F, -3.0F, -3.0F, 0F, 3F, 6F),
                PartPose.offsetAndRotation(-1.0F, -4.0F, 0.0F, 0.0F, 0.0F, -0.40980330836826856F));
        part17.addOrReplaceChild("spike_f1", CubeListBuilder.create()
                .texOffs(0, 29).mirror(false).addBox(-3.0F, -3.0F, 0.0F, 6F, 3F, 0F),
                PartPose.offsetAndRotation(0.0F, -4.0F, -1.0F, 0.40980330836826856F, 0.0F, 0.0F));
        part17.addOrReplaceChild("spike_l1", CubeListBuilder.create()
                .texOffs(15, 23).mirror(false).addBox(0.0F, -3.0F, -3.0F, 0F, 3F, 6F),
                PartPose.offsetAndRotation(1.0F, -4.0F, 0.0F, 0.0F, 0.0F, 0.40980330836826856F));
        part17.addOrReplaceChild("spike_b3", CubeListBuilder.create()
                .texOffs(45, 36).mirror(false).addBox(-3.5F, -6.0F, 0.0F, 7F, 6F, 0F),
                PartPose.offsetAndRotation(0.0F, -2.5F, 1.0F, -1.2747884856566583F, 0.0F, 0.0F));
        part17.addOrReplaceChild("spike_l5", CubeListBuilder.create()
                .texOffs(15, 39).mirror(false).addBox(0.0F, -6.0F, -3.5F, 0F, 6F, 7F),
                PartPose.offsetAndRotation(1.0F, -1.5F, 0.0F, 0.0F, 0.0F, 1.6845917940249266F));
        part17.addOrReplaceChild("spike_r5", CubeListBuilder.create()
                .texOffs(30, 39).mirror(false).addBox(0.0F, -6.0F, -3.5F, 0F, 6F, 7F),
                PartPose.offsetAndRotation(0.0F, -1.5F, 0.0F, 0.0F, 0.0F, -1.6845917940249266F));
        part17.addOrReplaceChild("spike_b5", CubeListBuilder.create()
                .texOffs(45, 46).mirror(false).addBox(-3.5F, -6.0F, 0.0F, 7F, 6F, 0F),
                PartPose.offsetAndRotation(0.0F, -1.5F, 1.0F, -1.6845917940249266F, 0.0F, 0.0F));
        part17.addOrReplaceChild("spike_f5", CubeListBuilder.create()
                .texOffs(0, 46).mirror(false).addBox(-3.5F, -6.0F, 0.0F, 7F, 6F, 0F),
                PartPose.offsetAndRotation(0.0F, -1.5F, -1.0F, 1.6845917940249266F, 0.0F, 0.0F));
        part17.addOrReplaceChild("spike_f3", CubeListBuilder.create()
                .texOffs(0, 36).mirror(false).addBox(-3.5F, -6.0F, 0.0F, 7F, 6F, 0F),
                PartPose.offsetAndRotation(0.0F, -2.5F, -1.0F, 1.2747884856566583F, 0.0F, 0.0F));
        part17.addOrReplaceChild("spike_l3", CubeListBuilder.create()
                .texOffs(15, 29).mirror(false).addBox(0.0F, -6.0F, -3.5F, 0F, 6F, 7F),
                PartPose.offsetAndRotation(1.0F, -2.5F, 0.0F, 0.0F, 0.0F, 1.2747884856566583F));
        part5.addOrReplaceChild("anal_sac", CubeListBuilder.create()
                .texOffs(0, 11).mirror(false).addBox(-1.5F, -1.0F, -1.5F, 3F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, -4.0F, 0.0F, 0.0F, 0.18203784098300857F, 0.0F));
        part5.addOrReplaceChild("spike_b4", CubeListBuilder.create()
                .texOffs(45, 43).mirror(false).addBox(-3.0F, -2.0F, 0.0F, 6F, 2F, 0F),
                PartPose.offsetAndRotation(0.0F, -2.0F, 3.0F, -1.4570008595648662F, 0.0F, 0.0F));
        part5.addOrReplaceChild("spike_b2", CubeListBuilder.create()
                .texOffs(45, 33).mirror(false).addBox(-3.0F, -2.0F, 0.0F, 6F, 2F, 0F),
                PartPose.offsetAndRotation(0.0F, -4.0F, -3.0F, 0.7853981633974483F, 0.0F, 0.0F));
        part5.addOrReplaceChild("spike_l4", CubeListBuilder.create()
                .texOffs(15, 37).mirror(false).addBox(0.0F, -2.0F, -3.0F, 0F, 2F, 6F),
                PartPose.offsetAndRotation(3.0F, -2.0F, 0.0F, 0.0F, 0.0F, 1.4570008595648662F));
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
