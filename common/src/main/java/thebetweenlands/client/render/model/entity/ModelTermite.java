package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;

public final class ModelTermite<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelTermite(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part2 = root.addOrReplaceChild("body_base", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-2.5F, -4.0F, -2.0F, 5F, 4F, 4F),
                PartPose.offsetAndRotation(0.0F, 21.0F, -3.5F, -0.091106186954104F, 0.0F, 0.0F));
        var part3 = part2.addOrReplaceChild("body1", CubeListBuilder.create()
                .texOffs(0, 9).mirror(false).addBox(-3.0F, -4.0F, 0.0F, 6F, 4F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.31869712141416456F, 0.0F, 0.0F));
        var part23 = part3.addOrReplaceChild("body2", CubeListBuilder.create()
                .texOffs(0, 18).mirror(false).addBox(-3.0F, -4.0F, 0.0F, 6F, 4F, 4F),
                PartPose.offsetAndRotation(0.01F, 0.0F, 4.0F, 0.31869712141416456F, 0.0F, 0.0F));
        var part6 = part23.addOrReplaceChild("body3", CubeListBuilder.create()
                .texOffs(0, 27).mirror(false).addBox(-3.0F, -4.0F, 0.0F, 6F, 4F, 4F),
                PartPose.offsetAndRotation(-0.01F, 0.0F, 4.0F, 0.31869712141416456F, 0.0F, 0.0F));
        var part5 = part6.addOrReplaceChild("body4", CubeListBuilder.create()
                .texOffs(0, 36).mirror(false).addBox(-2.0F, -3.0F, 0.0F, 4F, 3F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.7740535232594852F, 0.0F, 0.0F));
        var part10 = part5.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(0, 43).mirror(false).addBox(-1.0F, -2.0F, 0.0F, 2F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.31869712141416456F, 0.0F, 0.0F));
        var part11 = part10.addOrReplaceChild("leaf1", CubeListBuilder.create()
                .texOffs(-3, 48).mirror(false).addBox(-2.5F, 0.0F, 0.0F, 5F, 0F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 1.0927506446736497F, 0.0F, 0.0F));
        part11.addOrReplaceChild("leaf1b", CubeListBuilder.create()
                .texOffs(-4, 52).mirror(false).addBox(-2.5F, 0.0F, 0.0F, 5F, 0F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.18203784098300857F, 0.0F, 0.0F));
        var part8 = root.addOrReplaceChild("legleft_b1", CubeListBuilder.create()
                .texOffs(60, 16).mirror(false).addBox(-0.5F, -0.5F, -0.5F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(2.5F, 20.0F, -2.5F, 0.8196066167365371F, 0.40980330836826856F, -1.8212510744560826F));
        part8.addOrReplaceChild("legleft_b2", CubeListBuilder.create()
                .texOffs(65, 16).mirror(false).addBox(-0.5F, 0.0F, -0.5F, 1F, 7F, 1F),
                PartPose.offsetAndRotation(0.0F, 3.5F, 0.0F, 0.0F, 0.0F, 1.3658946726107624F));
        var part12 = root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(21, 0).mirror(false).addBox(-2.0F, -2.0F, -5.0F, 4F, 3F, 5F),
                PartPose.offsetAndRotation(0.0F, 18.0F, -3.5F, 0.31869712141416456F, 0.0F, 0.0F));
        var part0 = part12.addOrReplaceChild("sensorleft1", CubeListBuilder.create()
                .texOffs(36, 0).mirror(false).addBox(-0.5F, 0.0F, -3.0F, 1F, 0F, 4F),
                PartPose.offsetAndRotation(2.0F, -2.0F, -2.0F, -0.7740535232594852F, -0.5009094953223726F, 0.36425021489121656F));
        part0.addOrReplaceChild("sensorleft1b", CubeListBuilder.create()
                .texOffs(39, 0).mirror(false).addBox(-0.5F, 0.0F, -4.0F, 4F, 0F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, 0.7285004297824331F, 0.0F, 0.0F));
        var part13 = part12.addOrReplaceChild("leafcrane1", CubeListBuilder.create()
                .texOffs(37, 10).mirror(false).addBox(-3.0F, 0.0F, 0.0F, 6F, 0F, 3F),
                PartPose.offsetAndRotation(0.0F, -2.0F, 0.0F, 0.22759093446006054F, 0.0F, 0.0F));
        part13.addOrReplaceChild("leafcrane1b", CubeListBuilder.create()
                .texOffs(37, 14).mirror(false).addBox(-3.0F, 0.0F, 0.0F, 6F, 0F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.31869712141416456F, 0.0F, 0.0F));
        part12.addOrReplaceChild("jawmid", CubeListBuilder.create()
                .texOffs(21, 21).mirror(false).addBox(-0.5F, -1.5F, -3.0F, 1F, 2F, 4F),
                PartPose.offsetAndRotation(0.0F, -2.0F, -4.5F, 0.136659280431156F, 0.0F, 0.0F));
        var part22 = part12.addOrReplaceChild("sensorright1", CubeListBuilder.create()
                .texOffs(36, 5).mirror(false).addBox(-0.5F, 0.0F, -3.0F, 1F, 0F, 4F),
                PartPose.offsetAndRotation(-2.0F, -2.0F, -2.0F, -0.7740535232594852F, 0.5009094953223726F, -0.36425021489121656F));
        part22.addOrReplaceChild("sensorright1b", CubeListBuilder.create()
                .texOffs(39, 5).mirror(false).addBox(-3.5F, 0.0F, -4.0F, 4F, 0F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, 0.7285004297824331F, 0.0F, 0.0F));
        part12.addOrReplaceChild("jawleft", CubeListBuilder.create()
                .texOffs(21, 9).mirror(false).addBox(0.0F, -0.5F, -3.0F, 2F, 1F, 4F),
                PartPose.offsetAndRotation(1.0F, 0.0F, -4.5F, -0.18203784098300857F, 0.22759093446006054F, 0.31869712141416456F));
        part12.addOrReplaceChild("jawright", CubeListBuilder.create()
                .texOffs(21, 15).mirror(false).addBox(-2.0F, -0.5F, -3.0F, 2F, 1F, 4F),
                PartPose.offsetAndRotation(-1.0F, 0.0F, -4.5F, -0.18203784098300857F, -0.22759093446006054F, -0.31869712141416456F));
        var part18 = root.addOrReplaceChild("legleft_m1", CubeListBuilder.create()
                .texOffs(60, 8).mirror(false).addBox(-0.5F, -0.5F, -0.5F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(2.5F, 20.1F, -3.5F, 0.18203784098300857F, 0.136659280431156F, -1.9123572614101867F));
        part18.addOrReplaceChild("legleft_m2", CubeListBuilder.create()
                .texOffs(65, 8).mirror(false).addBox(-0.5F, 0.0F, -0.5F, 1F, 6F, 1F),
                PartPose.offsetAndRotation(0.0F, 3.5F, 0.0F, 0.0F, 0.0F, 1.4114477660878142F));
        var part21 = root.addOrReplaceChild("legright_f1", CubeListBuilder.create()
                .texOffs(70, 0).mirror(false).addBox(-0.5F, -0.5F, -0.5F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(-2.5F, 20.0F, -4.5F, -0.7285004297824331F, 0.31869712141416456F, 1.6845917940249266F));
        part21.addOrReplaceChild("legright_f2", CubeListBuilder.create()
                .texOffs(75, 0).mirror(false).addBox(-0.5F, 0.0F, -0.5F, 1F, 6F, 1F),
                PartPose.offsetAndRotation(0.0F, 3.5F, 0.0F, 0.0F, 0.0F, -1.3658946726107624F));
        var part26 = root.addOrReplaceChild("legright_b1", CubeListBuilder.create()
                .texOffs(70, 16).mirror(false).addBox(-0.5F, -0.5F, -0.5F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(-2.5F, 20.0F, -2.5F, 0.8196066167365371F, -0.40980330836826856F, 1.8212510744560826F));
        part26.addOrReplaceChild("legright_b2", CubeListBuilder.create()
                .texOffs(75, 16).mirror(false).addBox(-0.5F, 0.0F, -0.5F, 1F, 7F, 1F),
                PartPose.offsetAndRotation(0.0F, 3.5F, 0.0F, 0.0F, 0.0F, -1.3658946726107624F));
        var part27 = root.addOrReplaceChild("legleft_f1", CubeListBuilder.create()
                .texOffs(60, 0).mirror(false).addBox(-0.5F, -0.5F, -0.5F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(2.5F, 20.0F, -4.5F, -0.7285004297824331F, -0.31869712141416456F, -1.6845917940249266F));
        part27.addOrReplaceChild("legleft_f2", CubeListBuilder.create()
                .texOffs(65, 0).mirror(false).addBox(-0.5F, 0.0F, -0.5F, 1F, 6F, 1F),
                PartPose.offsetAndRotation(0.0F, 3.5F, 0.0F, 0.0F, 0.0F, 1.3658946726107624F));
        var part29 = root.addOrReplaceChild("legright_m1", CubeListBuilder.create()
                .texOffs(70, 8).mirror(false).addBox(-0.5F, -0.5F, -0.5F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(-2.5F, 20.1F, -3.5F, 0.18203784098300857F, -0.136659280431156F, 1.9123572614101867F));
        part29.addOrReplaceChild("legright_m2", CubeListBuilder.create()
                .texOffs(75, 8).mirror(false).addBox(-0.5F, 0.0F, -0.5F, 1F, 6F, 1F),
                PartPose.offsetAndRotation(0.0F, 3.5F, 0.0F, 0.0F, 0.0F, -1.4114477660878142F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(T entity, float swing, float speed, float age, float yaw, float pitch) {
        var animatedPart0 = root.getChild("legright_f1");
        var animatedPart1 = root.getChild("legright_m1");
        var animatedPart2 = root.getChild("legright_b1");
        var animatedPart3 = root.getChild("legleft_f1");
        var animatedPart4 = root.getChild("legleft_m1");
        var animatedPart5 = root.getChild("legleft_b1");
        float movement = Mth.cos(swing * 1.25F + (float) Math.PI) * 2F * speed *0.5F;
        animatedPart0.zRot = movement + 1.95F;
        animatedPart1.zRot = -movement + 1.95F;
        animatedPart2.zRot = movement + 1.95F;
        animatedPart3.zRot = movement - 1.95F;
        animatedPart4.zRot = -movement - 1.95F;
        animatedPart5.zRot = movement - 1.95F;
        animatedPart0.yRot = movement;
        animatedPart1.yRot = -movement;
        animatedPart2.yRot = movement;
        animatedPart3.yRot = movement;
        animatedPart4.yRot = -movement;
        animatedPart5.yRot = movement;
    }
}
