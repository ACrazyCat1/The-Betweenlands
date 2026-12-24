package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.util.Mth;
import thebetweenlands.common.entity.mobs.EntityGecko;

public final class ModelGecko extends HierarchicalModel<EntityGecko> {
    private final ModelPart root;
    private final ModelPart rightHindLeg;
    private final ModelPart rightFrontLeg;
    private final ModelPart leftFrontLeg;
    private final ModelPart head;
    private final ModelPart leftHindLeg;
    private final ModelPart tongue;
    private final ModelPart leftFrontFoot;
    private final ModelPart rightFrontFoot;
    private final ModelPart leftHindFoot;
    private final ModelPart rightHindFoot;
    private final ModelPart tailBase;
    private final ModelPart tailMiddle;
    private final ModelPart tailTip;

    public ModelGecko(ModelPart root) {
        this.root = root;
        this.rightHindLeg = root.getChild("right_hind_leg");
        this.rightFrontLeg = root.getChild("right_front_leg");
        this.leftFrontLeg = root.getChild("left_front_leg");
        this.head = root.getChild("head");
        var body = root.getChild("body");
        this.leftHindLeg = root.getChild("left_hind_leg");
        this.tongue = head.getChild("tongue");
        this.leftFrontFoot = leftFrontLeg.getChild("left_front_foot");
        this.rightFrontFoot = rightFrontLeg.getChild("right_front_foot");
        this.leftHindFoot = leftHindLeg.getChild("left_hind_foot");
        this.rightHindFoot = rightHindLeg.getChild("right_hind_foot");
        this.tailBase = body.getChild("tail_base");
        this.tailMiddle = tailBase.getChild("tail_middle");
        this.tailTip = tailMiddle.getChild("tail_tip");
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var rightHindLeg = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create().texOffs(34, 13)
                .addBox(-0.5F, -0.5F, -0.5F, 1, 2, 1),
                PartPose.offsetAndRotation(-2.0F, 22.0F, 0.5F, 0.6373942428283291F, 0.31869712141416456F, 0.6829473363053812F));
        var rightFrontLeg = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create().texOffs(34, 4)
                .addBox(-0.5F, -0.5F, -0.5F, 1, 2, 1),
                PartPose.offsetAndRotation(-2.0F, 21.5F, -3.0F, 0.36425021489121656F, -0.18203784098300857F, 0.40980330836826856F));
        var leftFrontLeg = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create().texOffs(34, 0)
                .addBox(-0.5F, -0.5F, -0.5F, 1, 2, 1),
                PartPose.offsetAndRotation(2.0F, 21.5F, -3.0F, 0.36425021489121656F, 0.18203784098300857F, -0.40980330836826856F));
        var head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(19, 0)
                .addBox(-1.5F, -2.0F, -4.0F, 3, 2, 4),
                PartPose.offsetAndRotation(0.0F, 21.5F, -3.0F, 0.22759093446006054F, 0.0F, 0.0F));
        var body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0)
                .addBox(-2.0F, -2.0F, 0.0F, 4, 2, 5),
                PartPose.offsetAndRotation(0.0F, 22.0F, -4.0F, -0.091106186954104F, 0.0F, 0.0F));
        var leftHindLeg = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create().texOffs(34, 8)
                .addBox(-0.5F, -0.5F, -0.5F, 1, 2, 1),
                PartPose.offsetAndRotation(2.0F, 22.0F, 0.5F, 0.6373942428283291F, -0.31869712141416456F, -0.6829473363053812F));
        head.addOrReplaceChild("crest", CubeListBuilder.create().texOffs(19, 7)
                .addBox(-1.5F, 0.0F, 0.0F, 3, 0, 4),
                PartPose.offsetAndRotation(0.0F, -2.0F, 0.0F, -0.136659280431156F, 0.0F, 0.0F));
        head.addOrReplaceChild("tongue", CubeListBuilder.create().texOffs(19, 12)
                .addBox(-0.5F, 0.0F, -1.0F, 1, 0, 2),
                PartPose.offsetAndRotation(0.0F, -1.0F, -4.0F, 0.36425021489121656F, 0.0F, 0.0F));
        leftFrontLeg.addOrReplaceChild("left_front_foot", CubeListBuilder.create().texOffs(39, 0)
                .addBox(-0.5F, -0.2F, -1.5F, 1, 1, 2),
                PartPose.offsetAndRotation(0.0F, 1.5F, -0.5F, 0.8196066167365371F, 0.0F, 0.0F));
        rightFrontLeg.addOrReplaceChild("right_front_foot", CubeListBuilder.create().texOffs(39, 4)
                .addBox(-0.5F, -0.2F, -1.5F, 1, 1, 2),
                PartPose.offsetAndRotation(0.0F, 1.5F, -0.5F, 0.8196066167365371F, 0.0F, 0.0F));
        leftHindLeg.addOrReplaceChild("left_hind_foot", CubeListBuilder.create().texOffs(39, 8)
                .addBox(-0.5F, -0.2F, -0.4F, 1, 3, 1),
                PartPose.offsetAndRotation(0.0F, 1.5F, 0.0F, 0.6373942428283291F, 0.0F, 0.0F));
        rightHindLeg.addOrReplaceChild("right_hind_foot", CubeListBuilder.create().texOffs(39, 13)
                .addBox(-0.5F, -0.2F, -0.4F, 1, 3, 1),
                PartPose.offsetAndRotation(0.0F, 1.5F, 0.0F, 0.6373942428283291F, 0.0F, 0.0F));
        var tailBase = body.addOrReplaceChild("tail_base", CubeListBuilder.create().texOffs(0, 8)
                .addBox(-1.5F, -2.0F, 0.0F, 3, 2, 3),
                PartPose.offsetAndRotation(0.0F, 0.0F, 5.0F, 0.27314402793711257F, 0.0F, 0.0F));
        var tailMiddle = tailBase.addOrReplaceChild("tail_middle", CubeListBuilder.create().texOffs(0, 14)
                .addBox(-1.0F, -2.0F, 0.0F, 2, 2, 3),
                PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.27314402793711257F, 0.0F, 0.0F));
        tailMiddle.addOrReplaceChild("tail_tip", CubeListBuilder.create().texOffs(0, 20)
                .addBox(-0.5F, -2.0F, 0.0F, 1, 3, 3),
                PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.27314402793711257F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 64, 32);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(EntityGecko gecko, float swing, float speed, float age, float yaw, float pitch) {
        root.getAllParts().forEach(ModelPart::resetPose);
        head.yRot += yaw * Mth.DEG_TO_RAD;
        head.xRot += pitch * Mth.DEG_TO_RAD;

        speed = Math.min(speed, 0.4F);
        walk(leftFrontLeg, swing, speed, 0.85F, 1.0F, 0.0F);
        walk(leftFrontFoot, swing, speed, 2.85F, 1.5F, -0.4F);
        walk(rightFrontLeg, swing, speed, 0.85F, -1.0F, 0.0F);
        walk(rightFrontFoot, swing, speed, 2.85F, -1.5F, -0.4F);
        walk(leftHindLeg, swing, speed, 0.0F, 1.0F, -2.5F);
        walk(leftHindFoot, swing, speed, -1.0F, 1.0F, 2.5F);
        walk(rightHindLeg, swing, speed, 0.0F, -1.0F, -2.5F);
        walk(rightHindFoot, swing, speed, -1.0F, -1.0F, 2.5F);

        float tongueFrame = 0.15F * age;
        tongue.visible = (int) ((Mth.sin(tongueFrame - Mth.cos(tongueFrame)) + 1) / 2 + 0.5F) != 0;
        tongue.xRot += Mth.cos(2 * age);

        float tailWave = Mth.cos(0.2F * age) * 0.1F;
        float tailSwing = 0.4F * age;
        tailTip.xRot += tailWave;
        tailMiddle.xRot += tailWave;
        tailBase.xRot += tailWave;
        tailTip.yRot += Mth.cos(tailSwing) * 0.15F;
        tailMiddle.yRot += Mth.cos(tailSwing + Mth.HALF_PI) * 0.15F;
        tailBase.yRot += Mth.cos(tailSwing + Mth.PI) * 0.15F;
    }

    private static void walk(ModelPart part, float swing, float speed, float offset, float degree, float weight) {
        part.xRot += Mth.cos(swing + offset) * degree * speed + weight * speed;
    }
}
