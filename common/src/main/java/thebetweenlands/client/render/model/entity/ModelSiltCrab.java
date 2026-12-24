package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;

public final class ModelSiltCrab<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelSiltCrab(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part0 = root.addOrReplaceChild("legleft_b1", CubeListBuilder.create()
                .texOffs(45, 0).mirror(false).addBox(-0.5F, -0.5F, -0.5F, 3F, 1F, 1F),
                PartPose.offsetAndRotation(2.0F, 21.0F, 2.0F, 0.36425021489121656F, -0.40980330836826856F, -0.136659280431156F));
        part0.addOrReplaceChild("legleft_b2", CubeListBuilder.create()
                .texOffs(45, 3).mirror(false).addBox(-0.5F, 0.0F, -0.5F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(2.5F, 0.0F, 0.0F, 0.0F, 0.0F, -0.31869712141416456F));
        var part7 = root.addOrReplaceChild("legright_m1", CubeListBuilder.create()
                .texOffs(34, 11).mirror(false).addBox(-3.5F, -0.5F, -0.5F, 4F, 1F, 1F),
                PartPose.offsetAndRotation(-2.0F, 21.0F, 1.0F, 0.0F, 0.136659280431156F, 0.18203784098300857F));
        part7.addOrReplaceChild("legright_m2", CubeListBuilder.create()
                .texOffs(34, 14).mirror(false).addBox(-0.5F, 0.0F, -0.5F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(-3.5F, 0.0F, 0.0F, 0.0F, 0.0F, 0.31869712141416456F));
        var part9 = root.addOrReplaceChild("legright_b1", CubeListBuilder.create()
                .texOffs(45, 11).mirror(false).addBox(-2.5F, -0.5F, -0.5F, 3F, 1F, 1F),
                PartPose.offsetAndRotation(-2.0F, 21.0F, 2.0F, 0.36425021489121656F, 0.40980330836826856F, 0.136659280431156F));
        part9.addOrReplaceChild("legright_b2", CubeListBuilder.create()
                .texOffs(45, 14).mirror(false).addBox(-0.5F, 0.0F, -0.5F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(-2.5F, 0.0F, 0.0F, 0.0F, 0.0F, 0.31869712141416456F));
        var part16 = root.addOrReplaceChild("armleft1", CubeListBuilder.create()
                .texOffs(15, 22).mirror(false).addBox(-0.5F, -0.2F, -0.5F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(2.0F, 20.7F, -0.5F, -1.5025539530419183F, -0.4553564018453205F, -0.4553564018453205F));
        var part21 = part16.addOrReplaceChild("clawbase1", CubeListBuilder.create()
                .texOffs(20, 22).mirror(false).addBox(-1.0F, -0.5F, -1.0F, 2F, 1F, 2F),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, -0.31869712141416456F, 0.0F, 0.40980330836826856F));
        part21.addOrReplaceChild("snapper1", CubeListBuilder.create()
                .texOffs(29, 26).mirror(false).addBox(0.0F, 0.0F, -1.0F, 1F, 3F, 2F),
                PartPose.offsetAndRotation(-1.0F, 0.5F, 0.0F, 0.0F, 0.0F, -0.136659280431156F));
        var part11 = part21.addOrReplaceChild("clawtop1", CubeListBuilder.create()
                .texOffs(20, 26).mirror(false).addBox(-1.0F, 0.0F, -1.5F, 1F, 3F, 3F),
                PartPose.offsetAndRotation(1.0F, 0.5F, 0.0F, 0.0F, 0.0F, 0.045553093477052F));
        part11.addOrReplaceChild("clawpoint1", CubeListBuilder.create()
                .texOffs(29, 22).mirror(false).addBox(-1.0F, 0.0F, -1.0F, 1F, 1F, 2F),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.27314402793711257F));
        var part17 = root.addOrReplaceChild("legleft_f1", CubeListBuilder.create()
                .texOffs(23, 0).mirror(false).addBox(-0.5F, -0.5F, -0.5F, 4F, 1F, 1F),
                PartPose.offsetAndRotation(2.0F, 21.0F, 0.0F, -0.36425021489121656F, 0.18203784098300857F, -0.31869712141416456F));
        part17.addOrReplaceChild("legleft_f2", CubeListBuilder.create()
                .texOffs(23, 3).mirror(false).addBox(-1.0F, -0.5F, -1.0F, 2F, 5F, 2F),
                PartPose.offsetAndRotation(3.5F, 0.0F, 0.0F, 0.0F, 0.0F, -0.091106186954104F));
        var part18 = root.addOrReplaceChild("armright1", CubeListBuilder.create()
                .texOffs(36, 22).mirror(false).addBox(-0.5F, -0.2F, -0.5F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(-2.0F, 20.7F, -0.5F, -1.5025539530419183F, 0.4553564018453205F, 0.4553564018453205F));
        var part2 = part18.addOrReplaceChild("clawbase2", CubeListBuilder.create()
                .texOffs(41, 22).mirror(false).addBox(-1.0F, -0.5F, -1.0F, 2F, 1F, 2F),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, -0.31869712141416456F, 0.0F, -0.40980330836826856F));
        var part15 = part2.addOrReplaceChild("clawtop2", CubeListBuilder.create()
                .texOffs(41, 26).mirror(false).addBox(0.0F, 0.0F, -1.5F, 1F, 3F, 3F),
                PartPose.offsetAndRotation(-1.0F, 0.5F, 0.0F, 0.0F, 0.0F, -0.045553093477052F));
        part15.addOrReplaceChild("clawpoint2", CubeListBuilder.create()
                .texOffs(50, 22).mirror(false).addBox(0.0F, 0.0F, -1.0F, 1F, 1F, 2F),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, -0.27314402793711257F));
        part2.addOrReplaceChild("snapper2", CubeListBuilder.create()
                .texOffs(50, 26).mirror(false).addBox(-1.0F, 0.0F, -1.0F, 1F, 3F, 2F),
                PartPose.offsetAndRotation(1.0F, 0.5F, 0.0F, 0.0F, 0.0F, 0.136659280431156F));
        var part23 = root.addOrReplaceChild("legleft_m1", CubeListBuilder.create()
                .texOffs(34, 0).mirror(false).addBox(-0.5F, -0.5F, -0.5F, 4F, 1F, 1F),
                PartPose.offsetAndRotation(2.0F, 21.0F, 1.0F, 0.0F, -0.136659280431156F, -0.18203784098300857F));
        part23.addOrReplaceChild("legleft_m2", CubeListBuilder.create()
                .texOffs(34, 3).mirror(false).addBox(-0.5F, 0.0F, -0.5F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(3.5F, 0.0F, 0.0F, 0.0F, 0.0F, -0.31869712141416456F));
        var part25 = root.addOrReplaceChild("legright_f1", CubeListBuilder.create()
                .texOffs(23, 11).mirror(false).addBox(-3.5F, -0.5F, -0.5F, 4F, 1F, 1F),
                PartPose.offsetAndRotation(-2.0F, 21.0F, 0.0F, -0.36425021489121656F, -0.18203784098300857F, 0.31869712141416456F));
        part25.addOrReplaceChild("legright_f2", CubeListBuilder.create()
                .texOffs(23, 14).mirror(false).addBox(-1.0F, -0.5F, -1.0F, 2F, 5F, 2F),
                PartPose.offsetAndRotation(-3.5F, 0.0F, 0.0F, 0.0F, 0.0F, 0.091106186954104F));
        var part26 = root.addOrReplaceChild("body_base", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-3.0F, 0.0F, 0.0F, 6F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 18.5F, -1.0F, -0.22759093446006054F, 0.0F, 0.0F));
        part26.addOrReplaceChild("bodyback", CubeListBuilder.create()
                .texOffs(0, 23).mirror(false).addBox(-2.5F, -2.0F, 0.0F, 5F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 2.0F, 3.0F, 0.0F, 0.0F, 0.0F));
        var part19 = part26.addOrReplaceChild("panser1", CubeListBuilder.create()
                .texOffs(0, 6).mirror(false).addBox(-3.5F, -2.0F, 0.0F, 7F, 2F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.5F, 1.0F, -0.136659280431156F, 0.0F, 0.0F));
        part19.addOrReplaceChild("panser2", CubeListBuilder.create()
                .texOffs(0, 13).mirror(false).addBox(-3.5F, -2.0F, -2.0F, 7F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.18203784098300857F, 0.0F, 0.0F));
        part19.addOrReplaceChild("panser3", CubeListBuilder.create()
                .texOffs(0, 18).mirror(false).addBox(-2.5F, 0.0F, 0.0F, 5F, 3F, 1F),
                PartPose.offsetAndRotation(0.0F, -2.0F, 4.0F, -0.27314402793711257F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 64, 32);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(T entity, float swing, float speed, float age, float yaw, float pitch) {
        var animatedPart0 = root.getChild("armright1");
        var animatedPart1 = root.getChild("armleft1");
        var animatedPart2 = root.getChild("legright_f1");
        var animatedPart3 = root.getChild("legright_m1");
        var animatedPart4 = root.getChild("legright_b1");
        var animatedPart5 = root.getChild("legleft_f1");
        var animatedPart6 = root.getChild("legleft_m1");
        var animatedPart7 = root.getChild("legleft_b1");
        var animatedPart8 = root.getChild("armleft1").getChild("clawbase1").getChild("clawtop1");
        var animatedPart9 = root.getChild("armright1").getChild("clawbase2").getChild("clawtop2");
        var animatedPart10 = root.getChild("armleft1").getChild("clawbase1");
        var animatedPart11 = root.getChild("armright1").getChild("clawbase2");
        float movement = Mth.cos(swing * 1.5F + (float) Math.PI) * 1.5F * speed *0.5F;
        animatedPart0.xRot = -movement * 0.2F -1.5025539530419183F;
        animatedPart1.xRot = movement * 0.2F -1.5025539530419183F;
        animatedPart2.zRot = movement;
        animatedPart3.zRot = -movement;
        animatedPart4.zRot = movement;
        animatedPart5.zRot = movement;
        animatedPart6.zRot = -movement;
        animatedPart7.zRot = movement;
        animatedPart8.zRot = -0.045553093477052F;
        animatedPart9.zRot = 0.045553093477052F;
        animatedPart10.zRot = 0.40980330836826856F;
        animatedPart11.zRot = -0.40980330836826856F;
    }
}
