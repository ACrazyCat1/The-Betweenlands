package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.util.Mth;
import thebetweenlands.common.entity.mobs.EntitySwampHag;

public final class ModelSwampHag extends HierarchicalModel<EntitySwampHag> {
    private final ModelPart root;
    private final ModelPart core;
    private final ModelPart body;
    private final ModelPart chest;
    private final ModelPart neck;
    private final ModelPart head;
    private final ModelPart lowerHead;
    private final ModelPart jaw;
    private final ModelPart rightArm;
    private final ModelPart leftLeg;
    private final ModelPart leftShin;
    private final ModelPart rightLeg;
    private final ModelPart rightShin;
    private final ModelPart worm;
    private final ModelPart wormLeftBeak;
    private final ModelPart wormRightBeak;
    private final ModelPart[] wormSegments;

    public ModelSwampHag(ModelPart root) {
        this.root = root;
        core = root.getChild("core");
        body = core.getChild("body_base");
        chest = body.getChild("body_inner").getChild("body_top");
        neck = chest.getChild("neck");
        head = neck.getChild("head");
        lowerHead = head.getChild("lower_head");
        jaw = head.getChild("jaw");
        rightArm = chest.getChild("right_arm");
        leftLeg = body.getChild("left_leg");
        leftShin = leftLeg.getChild("left_shin");
        rightLeg = body.getChild("right_leg");
        rightShin = rightLeg.getChild("right_shin");
        worm = rightArm.getChild("worm_body");
        ModelPart wormHead = worm.getChild("worm_head");
        wormLeftBeak = wormHead.getChild("worm_left_beak");
        wormRightBeak = wormHead.getChild("worm_right_beak");
        ModelPart second = worm.getChild("worm_second_segment");
        ModelPart third = second.getChild("worm_third_segment");
        ModelPart tail = third.getChild("worm_tail");
        wormSegments = new ModelPart[] {wormHead, worm, third, second, tail, tail.getChild("worm_stinger")};
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var core = root.addOrReplaceChild("core", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(0F, 0F, 0F, 0F, 0F, 0F),
                PartPose.offsetAndRotation(0F, 15F, 0F, 0F, 0F, 0F));
        var bodyBase = core.addOrReplaceChild("body_base", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-5.0F, -1.5F, -1.0F, 10F, 10F, 6F),
                PartPose.offsetAndRotation(0.0F, -15F, 0.0F, 0.0F, 0.0F, 0.0F));
        bodyBase.addOrReplaceChild("vines2", CubeListBuilder.create()
                .texOffs(69, 42).mirror(false).addBox(-2.5F, 0.0F, -3.9F, 5F, 14F, 7F),
                PartPose.offsetAndRotation(3.0F, -2.0F, 2.0F, 0.0F, 0.0F, 0.0F));
        var bodyInner = bodyBase.addOrReplaceChild("body_inner", CubeListBuilder.create()
                .texOffs(42, 44).mirror(false).addBox(-4.0F, -1.5F, -0.5F, 8F, 9F, 5F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var bodyTop = bodyInner.addOrReplaceChild("body_top", CubeListBuilder.create()
                .texOffs(0, 17).mirror(false).addBox(-6.0F, -8.0F, -2.0F, 12F, 8F, 8F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.18203784098300857F, 0.136659280431156F, -0.091106186954104F));
        var toadstool1 = bodyTop.addOrReplaceChild("toadstool1", CubeListBuilder.create()
                .texOffs(0, 34).mirror(false).addBox(-4.3F, -1.0F, -3.5F, 8F, 2F, 4F),
                PartPose.offsetAndRotation(4.5F, -4.0F, 0.0F, 0.0F, -1.0471975511965976F, 0.0F));
        toadstool1.addOrReplaceChild("toadstool3", CubeListBuilder.create()
                .texOffs(0, 46).mirror(false).addBox(0.0F, 0.0F, -3.0F, 4F, 1F, 4F),
                PartPose.offsetAndRotation(-3.0F, 2.0F, 0.0F, 0.0F, 0.22759093446006054F, 0.0F));
        toadstool1.addOrReplaceChild("vines1", CubeListBuilder.create()
                .texOffs(0, 47).mirror(false).addBox(0.0F, 0.0F, -2.5F, 0F, 10F, 5F),
                PartPose.offsetAndRotation(1.5F, 1.0F, -1.5F, 0.0F, 1.1383037381507017F, 0.0F));
        var toadstool2 = toadstool1.addOrReplaceChild("toadstool2", CubeListBuilder.create()
                .texOffs(0, 41).mirror(false).addBox(-2.5F, 0.0F, -3.0F, 6F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, -3.0F, 0.0F, 0.0F, -0.22759093446006054F, 0.0F));
        toadstool2.addOrReplaceChild("toadstool2b", CubeListBuilder.create()
                .texOffs(19, 41).mirror(false).addBox(-1.5F, 0.0F, -4.0F, 4F, 1F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        toadstool1.addOrReplaceChild("toadstool1b", CubeListBuilder.create()
                .texOffs(25, 34).mirror(false).addBox(-3.3F, -1.0F, -4.5F, 6F, 2F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var neck = bodyTop.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(70, 0).mirror(false).addBox(-2.0F, -4.0F, -2.0F, 4F, 5F, 4F),
                PartPose.offsetAndRotation(-0.7F, -7.4F, 0.0F, 0.8196066167365371F, 0.045553093477052F, -0.045553093477052F));
        var head = neck.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(70, 10).mirror(false).addBox(-4.0F, -6.0F, -8.5F, 8F, 6F, 8F),
                PartPose.offsetAndRotation(0.0F, -2.0F, 0.5F, -0.9560913642424937F, 0.045553093477052F, 0.045553093477052F));
        head.addOrReplaceChild("toadstool4", CubeListBuilder.create()
                .texOffs(20, 45).mirror(false).addBox(-2.7F, 0.0F, -0.9F, 4F, 1F, 3F),
                PartPose.offsetAndRotation(4.0F, -4.0F, -0.4F, 0.0F, -2.231054382824351F, 0.0F));
        head.addOrReplaceChild("lower_head", CubeListBuilder.create()
                .texOffs(70, 25).mirror(false).addBox(-3.5F, 0.0F, -3.5F, 7F, 3F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        head.addOrReplaceChild("brain", CubeListBuilder.create()
                .texOffs(90, 35).mirror(false).addBox(-3.5F, -5.5F, -8.0F, 7F, 5F, 7F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(87, 0).mirror(false).addBox(-3.0F, -1.0F, -7.0F, 6F, 2F, 7F),
                PartPose.offsetAndRotation(0.0F, 0.8F, -1.5F, 1.0016444577195458F, 0.0F, 0.0F));
        var rightArm = bodyTop.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(42, 0).mirror(false).addBox(-0.5F, -1.0F, -1.5F, 2F, 16F, 3F),
                PartPose.offsetAndRotation(-7.0F, -6.0F, 2.0F, 0.0F, 0.0F, 0.0F));
        var wormBody = rightArm.addOrReplaceChild("worm_body", CubeListBuilder.create()
                .texOffs(116, 10).mirror(false).addBox(-1.5F, -1.5F, 0.0F, 3F, 3F, 3F),
                PartPose.offsetAndRotation(2.0F, 12.5F, -1.5F, 0.0F, 0.0F, 0.0F));
        var wormSecondSegment = wormBody.addOrReplaceChild("worm_second_segment", CubeListBuilder.create()
                .texOffs(116, 10).mirror(false).addBox(-1.5F, -1.5F, 0.0F, 3F, 3F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.0F, 0.0F, 0.0F));
        var wormThirdSegment = wormSecondSegment.addOrReplaceChild("worm_third_segment", CubeListBuilder.create()
                .texOffs(116, 10).mirror(false).addBox(-1.5F, -1.5F, 0.0F, 3F, 3F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.0F, 0.0F, 0.0F));
        var wormTail = wormThirdSegment.addOrReplaceChild("worm_tail", CubeListBuilder.create()
                .texOffs(116, 17).mirror(false).addBox(-1.0F, -1.0F, 0.0F, 2F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.0F, 0.0F, 0.0F));
        wormTail.addOrReplaceChild("worm_stinger", CubeListBuilder.create()
                .texOffs(116, 21).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, -1.3F, 2.0F, -0.18203784098300857F, 0.0F, 0.0F));
        var wormHead = wormBody.addOrReplaceChild("worm_head", CubeListBuilder.create()
                .texOffs(103, 10).mirror(false).addBox(-1.5F, -1.5F, -1.5F, 3F, 3F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -1.5F, 0.0F, 0.0F, 0.0F));
        wormHead.addOrReplaceChild("worm_left_beak", CubeListBuilder.create()
                .texOffs(103, 24).mirror(false).addBox(-2.0F, -2.0F, -2.0F, 2F, 3F, 3F),
                PartPose.offsetAndRotation(1.5F, 0.5F, -1.5F, 0.0F, -0.31869712141416456F, 0.0F));
        wormHead.addOrReplaceChild("worm_right_beak", CubeListBuilder.create()
                .texOffs(103, 17).mirror(false).addBox(0.0F, -1.5F, -2.0F, 2F, 3F, 3F),
                PartPose.offsetAndRotation(-1.5F, 0.0F, -1.5F, 0.0F, 0.31869712141416456F, 0.0F));
        var mushroomStem = bodyTop.addOrReplaceChild("mushroomstem", CubeListBuilder.create()
                .texOffs(11, 52).mirror(false).addBox(-0.5F, -2.0F, -0.5F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(5.4F, -9.0F, 3.3F, -0.045553093477052F, 0.136659280431156F, 0.31869712141416456F));
        mushroomStem.addOrReplaceChild("mushroomhat2", CubeListBuilder.create()
                .texOffs(16, 52).mirror(false).addBox(-1.0F, -2.0F, -1.0F, 2F, 2F, 2F),
                PartPose.offsetAndRotation(-0.8F, 1.2F, -2.5F, 0.045553093477052F, 0.136659280431156F, -0.31869712141416456F));
        mushroomStem.addOrReplaceChild("mushroomhat", CubeListBuilder.create()
                .texOffs(11, 57).mirror(false).addBox(-1.5F, -2.0F, -1.5F, 3F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, -1.5F, 0.0F, 0.045553093477052F, -0.136659280431156F, -0.31869712141416456F));
        var leftLeg = bodyBase.addOrReplaceChild("left_leg", CubeListBuilder.create()
                .texOffs(42, 32).mirror(false).addBox(-1.5F, 0.0F, -1.5F, 3F, 8F, 3F),
                PartPose.offsetAndRotation(3.0F, 8.0F, 2.0F, -0.18203784098300857F, -0.18203784098300857F, 0.0F));
        leftLeg.addOrReplaceChild("left_shin", CubeListBuilder.create()
                .texOffs(55, 32).mirror(false).addBox(-1.5F, 0.0F, -1.5F, 3F, 8F, 3F),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.18203784098300857F, 0.0F, 0.0F));
        var rightLeg = bodyBase.addOrReplaceChild("right_leg", CubeListBuilder.create()
                .texOffs(42, 20).mirror(false).addBox(-1.5F, 0.0F, -1.5F, 3F, 8F, 3F),
                PartPose.offsetAndRotation(-3.0F, 8.0F, 2.0F, -0.18203784098300857F, 0.18203784098300857F, 0.0F));
        rightLeg.addOrReplaceChild("right_shin", CubeListBuilder.create()
                .texOffs(55, 20).mirror(false).addBox(-1.5F, 0.0F, -1.5F, 3F, 8F, 3F),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.18203784098300857F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(EntitySwampHag hag, float swing, float speed, float age, float yaw, float pitch) {
        root.getAllParts().forEach(ModelPart::resetPose);
        animateIdle(age);
        worm.visible = false;
        speed = Math.min(speed, 0.25F);

        jaw.xRot = hag.getJawAngle();
        lowerHead.xRot = -0.8196066167365371F;
        head.yRot = yaw * Mth.DEG_TO_RAD - 0.045553093477052F;
        head.xRot = pitch * Mth.DEG_TO_RAD - 0.8196066167365371F;
        head.zRot = pitch * Mth.DEG_TO_RAD + 0.045553093477052F;
        animateWalk(swing, speed);

        if (riding) {
            animateRiding(hag);
        }
    }

    private void animateIdle(float age) {
        float breath = (float) (1 + 0.08 * Math.sin(age * 0.07));
        chest.xScale = chest.yScale = chest.zScale = breath;
        neck.xScale = neck.yScale = neck.zScale = 1.0F / breath;
        rightArm.xScale = rightArm.yScale = rightArm.zScale = 1.0F / breath;
        chest.xRot += wave(age, 1.0F, 0.07F, 1, 0.05F, 0);
        neck.xRot += wave(age, 1.0F, 0.07F, 0.5F, 0.05F, 0);
        head.xRot += wave(age, 1.0F, 0.07F, 0, 0.05F, 0);
        rightArm.xRot += wave(age, 1.0F, 0.07F, 0.5F, 0.1F, -0.1F);
        rightArm.zRot += wave(age, 1.0F, 0.07F, 0.5F, -0.1F, 0.15F);
        float offset = Mth.PI / wormSegments.length;
        for (int i = 0; i < wormSegments.length; i++) {
            wormSegments[i].xRot += Mth.cos(age * 0.3F + offset * i) * 0.2F;
            wormSegments[i].yRot += Mth.cos(age * 0.2F + offset * i) * 0.2F;
        }
        wormRightBeak.yRot += Mth.cos(age * 0.5F + 1) * 0.3F;
        wormLeftBeak.yRot -= Mth.cos(age * 0.5F + 1) * 0.3F;
    }

    private void animateWalk(float swing, float speed) {
        float frequency = 1.7F;
        float degree = 1.8F;
        float inverseFrequency = 4 / frequency;
        float limp = (float) ((-(inverseFrequency * Math.sin((2 * swing - 1) / inverseFrequency)
                - 4 * swing + Math.PI) / 4) - 0.5 * Math.PI);
        body.xRot += wave(limp, speed, frequency, 0, -0.1F * degree, 0.05F * degree);
        leftLeg.xRot += wave(limp, speed, frequency, 0, 0.1F * degree, 0);
        rightLeg.xRot += wave(limp, speed, frequency, 0, 0.1F * degree, 0);
        chest.xRot += wave(limp, speed, frequency, -1, -0.1F * degree, 0.05F * degree);
        neck.xRot += wave(limp, speed, frequency, -2, -0.1F * degree, 0.05F * degree);
        head.xRot += wave(limp, speed, frequency, -3, -0.1F * degree, -0.15F * degree);

        float halfFrequency = 0.5F * frequency;
        leftLeg.xRot += wave(limp, speed, halfFrequency, 0, 0.7F * degree, 0);
        leftShin.xRot += wave(limp, speed, halfFrequency, -2, 0.8F * degree, 0.6F * degree);
        rightLeg.xRot += wave(limp, speed, halfFrequency, 0, -0.7F * degree, 0);
        rightShin.xRot += wave(limp, speed, halfFrequency, -2, -0.8F * degree, 0.6F * degree);

        rightArm.xRot += wave(limp, speed, frequency, -1, -0.2F * degree, -0.3F * degree);
        core.zRot += wave(limp, speed, halfFrequency, 3, 0.2F * degree, 0.4F);
        chest.zRot += wave(limp, speed, halfFrequency, 1, 0.1F * degree, 0.1F);
        rightArm.zRot += wave(limp, speed, halfFrequency, 0.5F, -0.2F * degree, 0.3F);
        neck.zRot += wave(limp, speed, halfFrequency, 0.5F, 0.1F * degree, 0.1F);
        head.zRot += wave(limp, speed, halfFrequency, 0, 0.1F * degree, 0.1F);
        body.x -= (float) (Math.cos((limp - 3) * 0.5 * frequency) * speed);
    }

    private void animateRiding(EntitySwampHag hag) {
        if (!hag.isRidingMummy() || hag.isMummyMountReady()) {
            rightLeg.xRot = leftLeg.xRot = -1.4137167F;
            rightLeg.yRot = Mth.PI / 10.0F;
            leftLeg.yRot = -rightLeg.yRot;
            rightLeg.zRot = 0.07853982F;
            leftLeg.zRot = -rightLeg.zRot;
        }

        rightArm.xRot -= Mth.PI / 5.0F;
        if (!hag.isMummyMountReady()) {
            rightArm.yRot = 0.0F;
            return;
        }

        int timer = hag.getThrowTimer();
        worm.visible = timer >= 10 && timer <= 99;
        if (timer < 90) {
            rightArm.xRot -= timer * Mth.DEG_TO_RAD * 0.35F;
            rightArm.yRot = timer * Mth.DEG_TO_RAD;
        } else {
            rightArm.yRot = (90.0F - (timer - 90.0F) * 9.0F) * Mth.DEG_TO_RAD;
        }
    }

    private static float wave(float frame, float amount, float frequency, float phase, float degree, float weight) {
        return Mth.cos(frame * frequency + phase) * degree * amount + weight * amount;
    }
}
