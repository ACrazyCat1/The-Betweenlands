package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelGiantToad<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelGiantToad(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part34 = root.addOrReplaceChild("body_base", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-9.0F, -2.0F, -2.0F, 18F, 12F, 18F),
                PartPose.offsetAndRotation(0.0F, 6.3F, -2.0F, -0.31869712141416456F, 0.0F, 0.0F));
        var part6 = part34.addOrReplaceChild("leg_back_right1", CubeListBuilder.create()
                .texOffs(198, 0).mirror(false).addBox(-5.0F, -3.0F, -4.0F, 5F, 12F, 9F),
                PartPose.offsetAndRotation(-8.0F, 4.0F, 16.0F, -1.5481070465189704F, 0.31869712141416456F, 0.31869712141416456F));
        var part0 = part6.addOrReplaceChild("leg_back_right2", CubeListBuilder.create()
                .texOffs(198, 22).mirror(false).addBox(-2.0F, 0.0F, 0.0F, 4F, 8F, 4F),
                PartPose.offsetAndRotation(-2.0F, 9.0F, 5.0F, 2.6406831582674206F, 0.0F, 0.0F));
        var part28 = part0.addOrReplaceChild("foot_back_right1", CubeListBuilder.create()
                .texOffs(198, 35).mirror(false).addBox(0.0F, 0.0F, -1.99F, 4F, 3F, 4F),
                PartPose.offsetAndRotation(-2.0F, 8.0F, 2.0F, 0.0F, 0.0F, -0.22759093446006054F));
        var part11 = part28.addOrReplaceChild("foot_back_right2", CubeListBuilder.create()
                .texOffs(198, 43).mirror(false).addBox(-2.01F, 0.0F, -10.0F, 4F, 3F, 10F),
                PartPose.offsetAndRotation(2.0F, 3.0F, 2.0F, -0.6829473363053812F, 0.0F, 0.0F));
        part11.addOrReplaceChild("toe_back_right4", CubeListBuilder.create()
                .texOffs(198, 81).mirror(false).addBox(-1.0F, 0.0F, -4.0F, 1F, 2F, 4F),
                PartPose.offsetAndRotation(2.0F, 0.0F, -6.0F, 0.27314402793711257F, -0.6373942428283291F, 0.0F));
        part11.addOrReplaceChild("toe_back_right1", CubeListBuilder.create()
                .texOffs(198, 57).mirror(false).addBox(0.0F, 0.0F, -6.0F, 1F, 2F, 6F),
                PartPose.offsetAndRotation(1.0F, 0.0F, -10.0F, 0.22759093446006054F, -0.5516985765554075F, -0.10314895879286487F));
        part11.addOrReplaceChild("toe_back_right2", CubeListBuilder.create()
                .texOffs(198, 66).mirror(false).addBox(0.0F, 0.0F, -5.0F, 1F, 2F, 5F),
                PartPose.offsetAndRotation(-0.5F, 0.0F, -10.0F, 0.27314402793711257F, -0.27314402793711257F, -0.056025068989017976F));
        part11.addOrReplaceChild("toe_back_right3", CubeListBuilder.create()
                .texOffs(198, 74).mirror(false).addBox(0.01F, 0.0F, -4.0F, 1F, 2F, 4F),
                PartPose.offsetAndRotation(-2.0F, 0.0F, -10.0F, 0.27314402793711257F, 0.0F, 0.0F));
        part34.addOrReplaceChild("sexy_toad_butt", CubeListBuilder.create()
                .texOffs(0, 48).mirror(false).addBox(-7.0F, 0.0F, 0.0F, 14F, 10F, 6F),
                PartPose.offsetAndRotation(0.0F, -2.0F, 16.0F, -0.5009094953223726F, 0.0F, 0.0F));
        var part19 = part34.addOrReplaceChild("leg_back_left1", CubeListBuilder.create()
                .texOffs(169, 0).mirror(false).addBox(0.0F, -3.0F, -4.0F, 5F, 12F, 9F),
                PartPose.offsetAndRotation(8.0F, 4.0F, 16.0F, -1.5481070465189704F, -0.31869712141416456F, -0.31869712141416456F));
        var part27 = part19.addOrReplaceChild("leg_back_left2", CubeListBuilder.create()
                .texOffs(169, 22).mirror(false).addBox(-2.0F, 0.0F, 0.0F, 4F, 8F, 4F),
                PartPose.offsetAndRotation(2.0F, 9.0F, 5.0F, 2.6406831582674206F, 0.0F, 0.0F));
        var part14 = part27.addOrReplaceChild("foot_back_left1", CubeListBuilder.create()
                .texOffs(169, 35).mirror(false).addBox(-4.0F, 0.0F, -1.99F, 4F, 3F, 4F),
                PartPose.offsetAndRotation(2.0F, 8.0F, 2.0F, 0.0F, 0.0F, 0.22759093446006054F));
        var part16 = part14.addOrReplaceChild("foot_back_left2", CubeListBuilder.create()
                .texOffs(169, 43).mirror(false).addBox(-1.99F, 0.0F, -10.0F, 4F, 3F, 10F),
                PartPose.offsetAndRotation(-2.0F, 3.0F, 2.0F, -0.6829473363053812F, 0.0F, 0.0F));
        part16.addOrReplaceChild("toe_back_left1", CubeListBuilder.create()
                .texOffs(169, 57).mirror(false).addBox(-1.0F, 0.0F, -6.0F, 1F, 2F, 6F),
                PartPose.offsetAndRotation(-1.0F, 0.0F, -10.0F, 0.22759093446006054F, 0.5462880558742251F, 0.10314895879286487F));
        part16.addOrReplaceChild("toe_back_left4", CubeListBuilder.create()
                .texOffs(169, 81).mirror(false).addBox(0.0F, 0.0F, -4.0F, 1F, 2F, 4F),
                PartPose.offsetAndRotation(-2.0F, 0.0F, -6.0F, 0.27314402793711257F, 0.6373942428283291F, 0.0F));
        part16.addOrReplaceChild("toe_back_left3", CubeListBuilder.create()
                .texOffs(169, 74).mirror(false).addBox(-1.01F, 0.0F, -4.0F, 1F, 2F, 4F),
                PartPose.offsetAndRotation(2.0F, 0.0F, -10.0F, 0.27314402793711257F, 0.0F, 0.0F));
        part16.addOrReplaceChild("toe_back_left2", CubeListBuilder.create()
                .texOffs(169, 66).mirror(false).addBox(-1.0F, 0.0F, -5.0F, 1F, 2F, 5F),
                PartPose.offsetAndRotation(0.5F, 0.0F, -10.0F, 0.27314402793711257F, 0.27314402793711257F, 0.056025068989017976F));
        var part26 = part34.addOrReplaceChild("tubbyneck", CubeListBuilder.create()
                .texOffs(0, 31).mirror(false).addBox(-8.0F, 0.0F, -6.0F, 16F, 10F, 6F),
                PartPose.offsetAndRotation(0.0F, -2.0F, -2.0F, 0.22759093446006054F, 0.0F, 0.0F));
        var part20 = part26.addOrReplaceChild("head_base", CubeListBuilder.create()
                .texOffs(73, 0).mirror(false).addBox(-6.0F, 0.0F, -6.0F, 12F, 10F, 6F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -6.0F, 0.22759093446006054F, 0.0F, 0.0F));
        var part18 = part20.addOrReplaceChild("beardthing_left1", CubeListBuilder.create()
                .texOffs(110, 16).mirror(false).addBox(0.0F, 0.0F, -1.99F, 2F, 3F, 4F),
                PartPose.offsetAndRotation(4.0F, 10.0F, -4.0F, 0.0F, 0.0F, -0.136659280431156F));
        part18.addOrReplaceChild("beardthing_left2", CubeListBuilder.create()
                .texOffs(110, 24).mirror(false).addBox(0.0F, 0.0F, -1.98F, 2F, 3F, 4F),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, -0.40980330836826856F));
        var part21 = part20.addOrReplaceChild("snout1", CubeListBuilder.create()
                .texOffs(73, 17).mirror(false).addBox(-5.0F, 0.0F, -6.0F, 10F, 5F, 6F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -6.0F, 0.31869712141416456F, 0.0F, 0.0F));
        part21.addOrReplaceChild("snout2", CubeListBuilder.create()
                .texOffs(73, 29).mirror(false).addBox(-5.0F, 0.0F, -5.0F, 10F, 5F, 5F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -6.0F, 0.5918411493512771F, 0.0F, 0.0F));
        var part29 = part20.addOrReplaceChild("lower_jaw", CubeListBuilder.create()
                .texOffs(73, 40).mirror(false).addBox(-5.0F, -5.0F, -6.0F, 10F, 5F, 6F),
                PartPose.offsetAndRotation(0.0F, 10.0F, -6.0F, -0.091106186954104F, 0.0F, 0.0F));
        part29.addOrReplaceChild("beardthing_right3", CubeListBuilder.create()
                .texOffs(110, 8).mirror(false).addBox(-2.0F, 0.0F, -1.99F, 2F, 3F, 4F),
                PartPose.offsetAndRotation(-3.0F, 0.0F, -4.0F, 0.0F, 0.0F, 0.136659280431156F));
        part29.addOrReplaceChild("beardthing_left3", CubeListBuilder.create()
                .texOffs(110, 0).mirror(false).addBox(0.0F, 0.0F, -1.99F, 2F, 3F, 4F),
                PartPose.offsetAndRotation(3.0F, 0.0F, -4.0F, 0.0F, 0.0F, -0.136659280431156F));
        part20.addOrReplaceChild("eyeleft1", CubeListBuilder.create()
                .texOffs(60, 0).mirror(false).addBox(-1.0F, -1.0F, -2.0F, 3F, 3F, 3F),
                PartPose.offsetAndRotation(5.0F, 1.5F, -3.0F, 0.0F, 0.136659280431156F, -0.091106186954104F));
        var part35 = part20.addOrReplaceChild("eyebrow_left1", CubeListBuilder.create()
                .texOffs(52, 31).mirror(false).addBox(0.0F, -1.0F, -3.0F, 3F, 2F, 7F),
                PartPose.offsetAndRotation(4.0F, 1.0F, -3.0F, -0.136659280431156F, 0.136659280431156F, -0.7285004297824331F));
        part35.addOrReplaceChild("eyebrow_left2", CubeListBuilder.create()
                .texOffs(52, 41).mirror(false).addBox(0.0F, -0.99F, 0.0F, 3F, 2F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.0F, 0.27314402793711257F, 0.0F));
        var part15 = part35.addOrReplaceChild("eyebrow_left3", CubeListBuilder.create()
                .texOffs(52, 48).mirror(false).addBox(-3.0F, -1.01F, -4.0F, 3F, 2F, 4F),
                PartPose.offsetAndRotation(3.0F, 0.0F, -3.0F, 0.0F, 0.40980330836826856F, 0.0F));
        part15.addOrReplaceChild("eyebrow_left4", CubeListBuilder.create()
                .texOffs(52, 55).mirror(false).addBox(-3.0F, -1.02F, -4.0F, 3F, 2F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -4.0F, 0.0F, 0.7740535232594852F, 0.0F));
        part20.addOrReplaceChild("eyeright1", CubeListBuilder.create()
                .texOffs(60, 7).mirror(false).addBox(-2.0F, -1.0F, -2.0F, 3F, 3F, 3F),
                PartPose.offsetAndRotation(-5.0F, 1.5F, -3.0F, 0.0F, -0.136659280431156F, 0.091106186954104F));
        var part45 = part20.addOrReplaceChild("beardthing_right1", CubeListBuilder.create()
                .texOffs(110, 32).mirror(false).addBox(-2.0F, 0.0F, -1.99F, 2F, 3F, 4F),
                PartPose.offsetAndRotation(-4.0F, 10.0F, -4.0F, 0.0F, 0.0F, 0.136659280431156F));
        part45.addOrReplaceChild("beardthing_right2", CubeListBuilder.create()
                .texOffs(110, 40).mirror(false).addBox(-2.0F, 0.0F, -1.98F, 2F, 3F, 4F),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.40980330836826856F));
        var part46 = part20.addOrReplaceChild("eyebrow_right1", CubeListBuilder.create()
                .texOffs(52, 62).mirror(false).addBox(-3.0F, -1.0F, -3.0F, 3F, 2F, 7F),
                PartPose.offsetAndRotation(-4.0F, 1.0F, -3.0F, -0.136659280431156F, -0.136659280431156F, 0.7285004297824331F));
        var part40 = part46.addOrReplaceChild("eyebrow_right3", CubeListBuilder.create()
                .texOffs(52, 79).mirror(false).addBox(0.0F, -1.01F, -4.0F, 3F, 2F, 4F),
                PartPose.offsetAndRotation(-3.0F, 0.0F, -3.0F, 0.0F, -0.40980330836826856F, 0.0F));
        part40.addOrReplaceChild("eyebrow_right4", CubeListBuilder.create()
                .texOffs(52, 86).mirror(false).addBox(0.0F, -1.02F, -4.0F, 3F, 2F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -4.0F, 0.0F, -0.7740535232594852F, 0.0F));
        part46.addOrReplaceChild("eyebrow_right2", CubeListBuilder.create()
                .texOffs(52, 72).mirror(false).addBox(-3.0F, -0.99F, 0.0F, 3F, 2F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.0F, -0.27314402793711257F, 0.0F));
        var part36 = part34.addOrReplaceChild("leg_front_left1", CubeListBuilder.create()
                .texOffs(123, 0).mirror(false).addBox(0.0F, -3.0F, -3.0F, 4F, 10F, 7F),
                PartPose.offsetAndRotation(7.5F, 6.0F, -1.0F, 0.31869712141416456F, 0.5918411493512771F, -0.136659280431156F));
        var part24 = part36.addOrReplaceChild("leg_front_left2", CubeListBuilder.create()
                .texOffs(123, 18).mirror(false).addBox(-2.01F, 0.0F, -4.0F, 4F, 6F, 4F),
                PartPose.offsetAndRotation(2.0F, 7.0F, 1.0F, -0.5462880558742251F, 0.0F, 0.0F));
        var part12 = part24.addOrReplaceChild("foot_front_left1", CubeListBuilder.create()
                .texOffs(123, 29).mirror(false).addBox(-4.0F, 0.0F, -1.99F, 4F, 2F, 4F),
                PartPose.offsetAndRotation(2.0F, 6.0F, -2.0F, 0.0F, 0.0F, 0.36425021489121656F));
        var part9 = part12.addOrReplaceChild("foot_front_left2", CubeListBuilder.create()
                .texOffs(123, 36).mirror(false).addBox(-2.01F, -2.0F, -5.0F, 4F, 2F, 5F),
                PartPose.offsetAndRotation(-2.0F, 2.0F, 2.0F, 0.40980330836826856F, 0.0F, 0.0F));
        part9.addOrReplaceChild("toe_front_left2", CubeListBuilder.create()
                .texOffs(123, 51).mirror(false).addBox(-1.0F, 0.0F, -4.0F, 1F, 2F, 4F),
                PartPose.offsetAndRotation(0.5F, -2.0F, -5.0F, 0.27314402793711257F, 0.27314402793711257F, 0.056025068989017976F));
        part9.addOrReplaceChild("toe_front_left4", CubeListBuilder.create()
                .texOffs(123, 64).mirror(false).addBox(0.0F, 0.0F, -3.0F, 1F, 2F, 3F),
                PartPose.offsetAndRotation(-2.0F, -2.0F, -2.5F, 0.18203784098300857F, 0.9560913642424937F, 0.0F));
        part9.addOrReplaceChild("toe_front_left3", CubeListBuilder.create()
                .texOffs(123, 58).mirror(false).addBox(-1.01F, 0.0F, -3.0F, 1F, 2F, 3F),
                PartPose.offsetAndRotation(2.0F, -2.0F, -5.0F, 0.27314402793711257F, 0.0F, 0.0F));
        part9.addOrReplaceChild("toe_front_left1", CubeListBuilder.create()
                .texOffs(123, 44).mirror(false).addBox(-1.0F, 0.0F, -4.0F, 1F, 2F, 4F),
                PartPose.offsetAndRotation(-1.0F, -2.0F, -5.0F, 0.22759093446006054F, 0.5462880558742251F, 0.10314895879286487F));
        var part51 = part34.addOrReplaceChild("leg_front_right1", CubeListBuilder.create()
                .texOffs(146, 0).mirror(false).addBox(-4.0F, -3.0F, -3.0F, 4F, 10F, 7F),
                PartPose.offsetAndRotation(-7.5F, 6.0F, -1.0F, 0.31869712141416456F, -0.5918411493512771F, 0.136659280431156F));
        var part25 = part51.addOrReplaceChild("leg_front_right2", CubeListBuilder.create()
                .texOffs(146, 18).mirror(false).addBox(-1.99F, 0.0F, -4.0F, 4F, 6F, 4F),
                PartPose.offsetAndRotation(-2.0F, 7.0F, 1.0F, -0.5462880558742251F, 0.0F, 0.0F));
        var part38 = part25.addOrReplaceChild("foot_front_right1", CubeListBuilder.create()
                .texOffs(146, 29).mirror(false).addBox(0.0F, 0.0F, -1.99F, 4F, 2F, 4F),
                PartPose.offsetAndRotation(-2.0F, 6.0F, -2.0F, 0.0F, 0.0F, -0.36425021489121656F));
        var part3 = part38.addOrReplaceChild("foot_front_right2", CubeListBuilder.create()
                .texOffs(146, 36).mirror(false).addBox(-1.99F, -2.0F, -5.0F, 4F, 2F, 5F),
                PartPose.offsetAndRotation(2.0F, 2.0F, 2.0F, 0.40980330836826856F, 0.0F, 0.0F));
        part3.addOrReplaceChild("toe_front_right2", CubeListBuilder.create()
                .texOffs(146, 51).mirror(false).addBox(0.0F, 0.0F, -4.0F, 1F, 2F, 4F),
                PartPose.offsetAndRotation(-0.5F, -2.0F, -5.0F, 0.27314402793711257F, -0.27314402793711257F, -0.056025068989017976F));
        part3.addOrReplaceChild("toe_front_right1", CubeListBuilder.create()
                .texOffs(146, 44).mirror(false).addBox(0.0F, 0.0F, -4.0F, 1F, 2F, 4F),
                PartPose.offsetAndRotation(1.0F, -2.0F, -5.0F, 0.22759093446006054F, -0.5462880558742251F, -0.10314895879286487F));
        part3.addOrReplaceChild("toe_front_right4", CubeListBuilder.create()
                .texOffs(146, 64).mirror(false).addBox(0.0F, 0.0F, -3.0F, 1F, 2F, 3F),
                PartPose.offsetAndRotation(2.0F, -2.0F, -2.5F, 0.18203784098300857F, -0.9560913642424937F, 0.0F));
        part3.addOrReplaceChild("toe_front_right3", CubeListBuilder.create()
                .texOffs(146, 58).mirror(false).addBox(0.01F, 0.0F, -3.0F, 1F, 2F, 3F),
                PartPose.offsetAndRotation(-2.0F, -2.0F, -5.0F, 0.27314402793711257F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 256, 128);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(T entity, float swing, float speed, float age, float yaw, float pitch) {
    }
}
