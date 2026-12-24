package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelChiromawMatriarch<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelChiromawMatriarch(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part10 = root.addOrReplaceChild("body_base", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-4.0F, 0.0F, 0.0F, 8F, 6F, 6F),
                PartPose.offsetAndRotation(0.0F, 11.0F, 7.0F, -0.9560913642424937F, 0.0F, 0.0F));
        var part27 = part10.addOrReplaceChild("body1", CubeListBuilder.create()
                .texOffs(0, 13).mirror(false).addBox(-5.0F, 0.0F, -7.0F, 10F, 7F, 7F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.36425021489121656F, 0.0F, 0.0F));
        part27.addOrReplaceChild("vertebrate3", CubeListBuilder.create()
                .texOffs(0, 115).mirror(false).addBox(-1.0F, -1.0F, 0.0F, 2F, 1F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -6.0F, -0.136659280431156F, 0.0F, 0.0F));
        var part20 = part27.addOrReplaceChild("body2", CubeListBuilder.create()
                .texOffs(0, 28).mirror(false).addBox(-5.0F, 0.0F, -7.0F, 10F, 7F, 7F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -7.0F, 0.36425021489121656F, 0.0F, 0.0F));
        var part4 = part20.addOrReplaceChild("arm_right1a", CubeListBuilder.create()
                .texOffs(88, 0).mirror(false).addBox(-2.0F, -1.0F, -1.0F, 3F, 4F, 3F),
                PartPose.offsetAndRotation(-4.5F, 2.0F, -6.5F, 0.4553564018453205F, 0.0F, 1.0016444577195458F));
        var part0 = part4.addOrReplaceChild("arm_right1b", CubeListBuilder.create()
                .texOffs(88, 8).mirror(false).addBox(-2.0F, 0.0F, -2.0F, 2F, 12F, 2F),
                PartPose.offsetAndRotation(0.01F, 3.0F, 2.0F, -0.091106186954104F, 0.0F, 0.0F));
        var part19 = part0.addOrReplaceChild("arm_right1c", CubeListBuilder.create()
                .texOffs(88, 23).mirror(false).addBox(-2.0F, 0.0F, -2.0F, 2F, 18F, 2F),
                PartPose.offsetAndRotation(0.01F, 12.0F, 0.0F, -0.5918411493512771F, 0.0F, 0.0F));
        var part23 = part19.addOrReplaceChild("claw_right1a", CubeListBuilder.create()
                .texOffs(88, 44).mirror(false).addBox(-2.0F, 0.0F, -2.0F, 2F, 3F, 2F),
                PartPose.offsetAndRotation(0.01F, 18.0F, 0.0F, -0.8196066167365371F, 0.0F, 0.0F));
        part23.addOrReplaceChild("claw_right1b", CubeListBuilder.create()
                .texOffs(88, 50).mirror(false).addBox(-2.0F, 0.0F, 0.0F, 2F, 2F, 1F),
                PartPose.offsetAndRotation(0.01F, 3.0F, -2.0F, 0.6373942428283291F, 0.0F, 0.0F));
        part19.addOrReplaceChild("wingflap_right2", CubeListBuilder.create()
                .texOffs(108, 15).mirror(false).addBox(0.0F, -4.0F, 0.0F, 0F, 24F, 10F),
                PartPose.offsetAndRotation(-2.0F, 0.0F, 0.0F, 0.0F, 0.22759093446006054F, 0.0F));
        part0.addOrReplaceChild("wingflap_right1", CubeListBuilder.create()
                .texOffs(112, 42).mirror(false).addBox(0.0F, -2.0F, 0.0F, 0F, 14F, 8F),
                PartPose.offsetAndRotation(-2.0F, 0.0F, 0.0F, 0.0F, 0.22759093446006054F, 0.0F));
        var part14 = part20.addOrReplaceChild("neck1", CubeListBuilder.create()
                .texOffs(0, 43).mirror(false).addBox(-2.5F, 0.0F, -3.0F, 5F, 5F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -7.0F, 0.40980330836826856F, 0.0F, 0.0F));
        var part36 = part14.addOrReplaceChild("neck2", CubeListBuilder.create()
                .texOffs(0, 52).mirror(false).addBox(-2.5F, -5.0F, -4.0F, 5F, 5F, 4F),
                PartPose.offsetAndRotation(0.0F, 5.0F, -3.0F, -0.22759093446006054F, 0.0F, 0.0F));
        var part35 = part36.addOrReplaceChild("head1", CubeListBuilder.create()
                .texOffs(35, 0).mirror(false).addBox(-4.0F, -5.0F, -9.0F, 8F, 5F, 9F),
                PartPose.offsetAndRotation(0.0F, -2.0F, -3.0F, 0.136659280431156F, 0.0F, 0.0F));
        part35.addOrReplaceChild("teeth_upper_right", CubeListBuilder.create()
                .texOffs(46, 37).mirror(false).addBox(0.0F, 0.0F, -2.0F, 0F, 1F, 5F),
                PartPose.offsetAndRotation(-4.0F, 0.0F, -6.0F, 0.0F, 0.0F, 0.091106186954104F));
        var part9 = part35.addOrReplaceChild("crest_mid1a", CubeListBuilder.create()
                .texOffs(55, 24).mirror(false).addBox(-1.5F, 0.0F, 0.0F, 3F, 0F, 3F),
                PartPose.offsetAndRotation(0.0F, -5.0F, -3.0F, 0.36425021489121656F, 0.0F, 0.0F));
        part9.addOrReplaceChild("crest_mid1b", CubeListBuilder.create()
                .texOffs(62, 24).mirror(false).addBox(-1.5F, 0.0F, 0.0F, 3F, 0F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.18203784098300857F, 0.0F, 0.0F));
        var part28 = part35.addOrReplaceChild("crest_left1a", CubeListBuilder.create()
                .texOffs(54, 15).mirror(false).addBox(-1.5F, 0.0F, 0.0F, 3F, 0F, 4F),
                PartPose.offsetAndRotation(2.5F, -4.0F, -3.5F, 0.4553564018453205F, 0.091106186954104F, 0.6373942428283291F));
        part28.addOrReplaceChild("crest_left1b", CubeListBuilder.create()
                .texOffs(55, 20).mirror(false).addBox(-1.5F, 0.0F, 0.0F, 3F, 0F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.18203784098300857F, 0.0F, 0.0F));
        part35.addOrReplaceChild("crest_left2", CubeListBuilder.create()
                .texOffs(60, 27).mirror(false).addBox(0.0F, -4.0F, 0.0F, 0F, 6F, 3F),
                PartPose.offsetAndRotation(4.0F, 0.0F, -2.0F, 0.0F, 0.27314402793711257F, 0.0F));
        part35.addOrReplaceChild("crest_right2", CubeListBuilder.create()
                .texOffs(60, 34).mirror(false).addBox(0.0F, -4.0F, 0.0F, 0F, 6F, 3F),
                PartPose.offsetAndRotation(-4.0F, 0.0F, -2.0F, 0.0F, -0.27314402793711257F, 0.0F));
        var part41 = part35.addOrReplaceChild("canine_upper_left1a", CubeListBuilder.create()
                .texOffs(35, 44).mirror(false).addBox(-1.0F, -1.0F, 0.0F, 1F, 2F, 1F),
                PartPose.offsetAndRotation(4.0F, 0.0F, -9.0F, -0.4553564018453205F, 0.0F, -0.18203784098300857F));
        part41.addOrReplaceChild("canine_upper_left1b", CubeListBuilder.create()
                .texOffs(40, 44).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 1F, 1F, 1F),
                PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.27314402793711257F, 0.0F, 0.0F));
        var part44 = part35.addOrReplaceChild("crest_right1a", CubeListBuilder.create()
                .texOffs(61, 15).mirror(false).addBox(-1.5F, 0.0F, 0.0F, 3F, 0F, 4F),
                PartPose.offsetAndRotation(-2.5F, -4.0F, -3.5F, 0.4553564018453205F, -0.091106186954104F, -0.6373942428283291F));
        part44.addOrReplaceChild("crest_right1b", CubeListBuilder.create()
                .texOffs(62, 20).mirror(false).addBox(-1.5F, 0.0F, 0.0F, 3F, 0F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.18203784098300857F, 0.0F, 0.0F));
        part35.addOrReplaceChild("teeth_upper_mid", CubeListBuilder.create()
                .texOffs(35, 48).mirror(false).addBox(-3.0F, 0.0F, 0.0F, 6F, 1F, 0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -9.0F, -0.091106186954104F, 0.0F, 0.0F));
        part35.addOrReplaceChild("teeth_upper_left", CubeListBuilder.create()
                .texOffs(35, 37).mirror(false).addBox(0.0F, 0.0F, -2.0F, 0F, 1F, 5F),
                PartPose.offsetAndRotation(4.0F, 0.0F, -6.0F, 0.0F, 0.0F, -0.091106186954104F));
        var part49 = part35.addOrReplaceChild("head2", CubeListBuilder.create()
                .texOffs(35, 15).mirror(false).addBox(-4.0F, 0.0F, -3.0F, 8F, 3F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part16 = part49.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(35, 22).mirror(false).addBox(-3.0F, 0.0F, -6.0F, 6F, 2F, 6F),
                PartPose.offsetAndRotation(0.0F, 1.0F, -3.0F, 0.8651597102135892F, 0.0F, 0.0F));
        part16.addOrReplaceChild("teeth_lower_mid", CubeListBuilder.create()
                .texOffs(35, 39).mirror(false).addBox(-2.0F, -2.0F, 0.0F, 4F, 2F, 0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -6.0F, 0.136659280431156F, 0.0F, 0.0F));
        part16.addOrReplaceChild("teeth_lower_right", CubeListBuilder.create()
                .texOffs(46, 26).mirror(false).addBox(0.0F, -2.0F, -2.0F, 0F, 2F, 5F),
                PartPose.offsetAndRotation(-3.0F, 0.0F, -3.0F, 0.0F, 0.0F, -0.136659280431156F));
        var part42 = part16.addOrReplaceChild("canine_lower_right1a", CubeListBuilder.create()
                .texOffs(45, 34).mirror(false).addBox(0.0F, -2.0F, 0.0F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(-3.0F, 0.0F, -6.0F, 0.22759093446006054F, 0.0F, -0.18203784098300857F));
        part42.addOrReplaceChild("canine_lower_right1b", CubeListBuilder.create()
                .texOffs(50, 34).mirror(false).addBox(0.0F, -1.0F, 0.0F, 1F, 1F, 1F),
                PartPose.offsetAndRotation(0.0F, -2.0F, 0.0F, -0.27314402793711257F, 0.0F, 0.0F));
        var part53 = part16.addOrReplaceChild("canine_lower_left1a", CubeListBuilder.create()
                .texOffs(35, 34).mirror(false).addBox(-1.0F, -2.0F, 0.0F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(3.0F, 0.0F, -6.0F, 0.22759093446006054F, 0.0F, 0.18203784098300857F));
        part53.addOrReplaceChild("canine_lower_left1b", CubeListBuilder.create()
                .texOffs(40, 34).mirror(false).addBox(-1.0F, -1.0F, 0.0F, 1F, 1F, 1F),
                PartPose.offsetAndRotation(0.0F, -2.0F, 0.0F, -0.27314402793711257F, 0.0F, 0.0F));
        part16.addOrReplaceChild("teeth_lower_left", CubeListBuilder.create()
                .texOffs(35, 26).mirror(false).addBox(0.0F, -2.0F, -2.0F, 0F, 2F, 5F),
                PartPose.offsetAndRotation(3.0F, 0.0F, -3.0F, 0.0F, 0.0F, 0.136659280431156F));
        var part59 = part35.addOrReplaceChild("canine_upper_right1a", CubeListBuilder.create()
                .texOffs(45, 44).mirror(false).addBox(0.0F, -1.0F, 0.0F, 1F, 2F, 1F),
                PartPose.offsetAndRotation(-4.0F, 0.0F, -9.0F, -0.4553564018453205F, 0.0F, 0.18203784098300857F));
        part59.addOrReplaceChild("canine_upper_right1b", CubeListBuilder.create()
                .texOffs(50, 44).mirror(false).addBox(0.0F, 0.0F, 0.0F, 1F, 1F, 1F),
                PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.27314402793711257F, 0.0F, 0.0F));
        part20.addOrReplaceChild("vertebrate1", CubeListBuilder.create()
                .texOffs(0, 107).mirror(false).addBox(-1.0F, -1.0F, 0.0F, 2F, 1F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -7.0F, -0.136659280431156F, 0.0F, 0.0F));
        part20.addOrReplaceChild("vertebrate2", CubeListBuilder.create()
                .texOffs(0, 111).mirror(false).addBox(-1.0F, -1.0F, 0.0F, 2F, 1F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, -0.136659280431156F, 0.0F, 0.0F));
        var part34 = part20.addOrReplaceChild("arm_left1a", CubeListBuilder.create()
                .texOffs(75, 0).mirror(false).addBox(-1.0F, -1.0F, -1.0F, 3F, 4F, 3F),
                PartPose.offsetAndRotation(4.5F, 2.0F, -6.5F, 0.4553564018453205F, 0.0F, -1.0016444577195458F));
        var part37 = part34.addOrReplaceChild("arm_left1b", CubeListBuilder.create()
                .texOffs(75, 8).mirror(false).addBox(0.0F, 0.0F, -2.0F, 2F, 12F, 2F),
                PartPose.offsetAndRotation(-0.01F, 3.0F, 2.0F, -0.091106186954104F, 0.0F, 0.0F));
        var part43 = part37.addOrReplaceChild("arm_left1c", CubeListBuilder.create()
                .texOffs(75, 23).mirror(false).addBox(0.0F, 0.0F, -2.0F, 2F, 18F, 2F),
                PartPose.offsetAndRotation(-0.01F, 12.0F, 0.0F, -0.5918411493512771F, 0.0F, 0.0F));
        var part25 = part43.addOrReplaceChild("claw_left1a", CubeListBuilder.create()
                .texOffs(75, 44).mirror(false).addBox(0.0F, 0.0F, -2.0F, 2F, 3F, 2F),
                PartPose.offsetAndRotation(-0.01F, 18.0F, 0.0F, -0.8196066167365371F, 0.0F, 0.0F));
        part25.addOrReplaceChild("claw_left1b", CubeListBuilder.create()
                .texOffs(75, 50).mirror(false).addBox(0.0F, 0.0F, 0.0F, 2F, 2F, 1F),
                PartPose.offsetAndRotation(-0.01F, 3.0F, -2.0F, 0.6373942428283291F, 0.0F, 0.0F));
        part43.addOrReplaceChild("wingflap_left2", CubeListBuilder.create()
                .texOffs(108, -10).mirror(false).addBox(0.0F, -4.0F, 0.0F, 0F, 24F, 10F),
                PartPose.offsetAndRotation(2.0F, 0.0F, 0.0F, 0.0F, -0.22759093446006054F, 0.0F));
        part37.addOrReplaceChild("wingflap_left1", CubeListBuilder.create()
                .texOffs(112, 57).mirror(false).addBox(0.0F, -2.0F, 0.0F, 0F, 14F, 8F),
                PartPose.offsetAndRotation(2.0F, 0.0F, 0.0F, 0.0F, -0.22759093446006054F, 0.0F));
        var part40 = part10.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(0, 62).mirror(false).addBox(-2.0F, -4.0F, 0.0F, 4F, 4F, 4F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 6.0F, 0.18203784098300857F, 0.0F, 0.0F));
        var part8 = part40.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(0, 71).mirror(false).addBox(-2.0F, -4.0F, 0.0F, 4F, 4F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.18203784098300857F, 0.0F, 0.0F));
        var part46 = part8.addOrReplaceChild("tail3", CubeListBuilder.create()
                .texOffs(0, 80).mirror(false).addBox(-1.5F, -3.0F, 0.0F, 3F, 3F, 5F),
                PartPose.offsetAndRotation(0.0F, -1.0F, 4.0F, 0.22759093446006054F, 0.0F, 0.0F));
        var part33 = part46.addOrReplaceChild("tail4", CubeListBuilder.create()
                .texOffs(0, 89).mirror(false).addBox(-1.5F, -3.0F, 0.0F, 3F, 3F, 5F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 5.0F, 0.22759093446006054F, 0.0F, 0.0F));
        part33.addOrReplaceChild("tail5", CubeListBuilder.create()
                .texOffs(0, 98).mirror(false).addBox(-1.5F, -3.0F, 0.0F, 3F, 3F, 5F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 5.0F, 0.136659280431156F, 0.0F, 0.0F));
        var part52 = part10.addOrReplaceChild("leg_left1a", CubeListBuilder.create()
                .texOffs(25, 50).mirror(false).addBox(0.0F, -1.0F, -2.0F, 3F, 6F, 4F),
                PartPose.offsetAndRotation(3.0F, 1.5F, 4.5F, -0.7285004297824331F, -0.136659280431156F, -0.27314402793711257F));
        var part31 = part52.addOrReplaceChild("leg_left1b", CubeListBuilder.create()
                .texOffs(25, 61).mirror(false).addBox(0.0F, 0.0F, 0.0F, 3F, 5F, 3F),
                PartPose.offsetAndRotation(-0.01F, 5.0F, 2.0F, 2.367539130330308F, 0.0F, 0.0F));
        var part54 = part31.addOrReplaceChild("leg_left1c", CubeListBuilder.create()
                .texOffs(25, 70).mirror(false).addBox(-1.0F, 0.0F, -2.0F, 2F, 6F, 2F),
                PartPose.offsetAndRotation(1.5F, 5.0F, 3.0F, -0.9560913642424937F, 0.0F, 0.0F));
        part54.addOrReplaceChild("foot_claw_left1", CubeListBuilder.create()
                .texOffs(25, 79).mirror(false).addBox(-1.0F, 0.0F, -2.0F, 2F, 1F, 2F),
                PartPose.offsetAndRotation(0.0F, 5.0F, -2.0F, 0.5009094953223726F, 0.0F, 0.0F));
        var part55 = part10.addOrReplaceChild("leg_right1a", CubeListBuilder.create()
                .texOffs(40, 50).mirror(false).addBox(-3.0F, -1.0F, -2.0F, 3F, 6F, 4F),
                PartPose.offsetAndRotation(-3.0F, 1.5F, 4.5F, -0.7285004297824331F, 0.136659280431156F, 0.27314402793711257F));
        var part39 = part55.addOrReplaceChild("leg_right1b", CubeListBuilder.create()
                .texOffs(40, 61).mirror(false).addBox(-3.0F, 0.0F, 0.0F, 3F, 5F, 3F),
                PartPose.offsetAndRotation(0.01F, 5.0F, 2.0F, 2.367539130330308F, 0.0F, 0.0F));
        var part24 = part39.addOrReplaceChild("leg_right1c", CubeListBuilder.create()
                .texOffs(40, 70).mirror(false).addBox(-1.0F, 0.0F, -2.0F, 2F, 6F, 2F),
                PartPose.offsetAndRotation(-1.5F, 5.0F, 3.0F, -0.9560913642424937F, 0.0F, 0.0F));
        part24.addOrReplaceChild("foot_claw_right1", CubeListBuilder.create()
                .texOffs(40, 79).mirror(false).addBox(-1.0F, 0.0F, -2.0F, 2F, 1F, 2F),
                PartPose.offsetAndRotation(0.0F, 5.0F, -2.0F, 0.5009094953223726F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 128, 128);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(T entity, float swing, float speed, float age, float yaw, float pitch) {
    }
}
