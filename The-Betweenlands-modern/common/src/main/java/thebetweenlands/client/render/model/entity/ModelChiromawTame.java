package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelChiromawTame<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelChiromawTame(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part7 = root.addOrReplaceChild("body_base", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-3.0F, 0.0F, -2.0F, 6F, 6F, 4F),
                PartPose.offsetAndRotation(0.0F, 12.0F, 0.0F, 0.5462880558742251F, 0.0F, 0.0F));
        var part2 = part7.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(21, 0).mirror(false).addBox(-1.5F, 0.0F, -3.0F, 3F, 3F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, -0.7285004297824331F, 0.0F, 0.0F));
        var part4 = part2.addOrReplaceChild("head_base", CubeListBuilder.create()
                .texOffs(21, 7).mirror(false).addBox(-3.0F, -2.0F, -6.0F, 6F, 4F, 6F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, 0.091106186954104F, 0.0F, 0.0F));
        part4.addOrReplaceChild("head_connection", CubeListBuilder.create()
                .texOffs(21, 18).mirror(false).addBox(-3.0F, 0.0F, -2.0F, 6F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part4.addOrReplaceChild("teeth_upperjaw_left", CubeListBuilder.create()
                .texOffs(21, 39).mirror(false).addBox(0.0F, 0.0F, -2.0F, 0F, 1F, 3F),
                PartPose.offsetAndRotation(3.0F, 2.0F, -3.0F, 0.0F, 0.0F, -0.091106186954104F));
        var part10 = part4.addOrReplaceChild("head_jaw1", CubeListBuilder.create()
                .texOffs(21, 23).mirror(false).addBox(-2.5F, -1.0F, -5.0F, 5F, 2F, 5F),
                PartPose.offsetAndRotation(0.0F, 3.0F, -1.0F, 0.9560913642424937F, 0.0F, 0.0F));
        part10.addOrReplaceChild("teeth_lowerjaw_right", CubeListBuilder.create()
                .texOffs(32, 26).mirror(false).addBox(0.0F, -2.0F, -2.0F, 0F, 2F, 5F),
                PartPose.offsetAndRotation(-2.5F, -1.0F, -3.0F, 0.0F, 0.0F, -0.22759093446006054F));
        part10.addOrReplaceChild("teeth_lowerjaw_left", CubeListBuilder.create()
                .texOffs(21, 26).mirror(false).addBox(0.0F, -2.0F, -2.0F, 0F, 2F, 5F),
                PartPose.offsetAndRotation(2.5F, -1.0F, -3.0F, 0.0F, 0.0F, 0.22759093446006054F));
        part10.addOrReplaceChild("teeth_lowerjaw_front", CubeListBuilder.create()
                .texOffs(21, 34).mirror(false).addBox(-2.5F, -2.0F, 0.0F, 5F, 2F, 0F),
                PartPose.offsetAndRotation(0.0F, -1.0F, -5.0F, 0.136659280431156F, 0.0F, 0.0F));
        part4.addOrReplaceChild("fang_left", CubeListBuilder.create()
                .texOffs(21, 37).mirror(false).addBox(-1.0F, -1.0F, 0.0F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(3.0F, 2.0F, -6.0F, -0.091106186954104F, 0.0F, -0.091106186954104F));
        part4.addOrReplaceChild("fang_right", CubeListBuilder.create()
                .texOffs(26, 37).mirror(false).addBox(0.0F, -1.0F, 0.0F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(-3.0F, 2.0F, -6.0F, -0.091106186954104F, 0.0F, 0.091106186954104F));
        part4.addOrReplaceChild("teeth_upperjaw_right", CubeListBuilder.create()
                .texOffs(27, 39).mirror(false).addBox(0.0F, 0.0F, -2.0F, 0F, 1F, 3F),
                PartPose.offsetAndRotation(-3.0F, 2.0F, -3.0F, 0.0F, 0.0F, 0.091106186954104F));
        part4.addOrReplaceChild("teeth_upperjaw_front", CubeListBuilder.create()
                .texOffs(21, 44).mirror(false).addBox(-2.0F, 0.0F, 0.0F, 4F, 1F, 0F),
                PartPose.offsetAndRotation(0.0F, 2.0F, -6.0F, -0.091106186954104F, 0.0F, 0.0F));
        var part24 = part7.addOrReplaceChild("body_buttpart", CubeListBuilder.create()
                .texOffs(0, 11).mirror(false).addBox(-2.0F, 0.0F, -3.0F, 4F, 3F, 3F),
                PartPose.offsetAndRotation(0.0F, 6.0F, 2.0F, -0.22759093446006054F, 0.0F, 0.0F));
        var part0 = part24.addOrReplaceChild("leg_left1", CubeListBuilder.create()
                .texOffs(46, 0).mirror(false).addBox(0.0F, -1.0F, -1.5F, 2F, 5F, 3F),
                PartPose.offsetAndRotation(1.5F, 2.0F, -1.0F, -2.276432943376204F, -0.5009094953223726F, 0.27314402793711257F));
        part0.addOrReplaceChild("leg_left2", CubeListBuilder.create()
                .texOffs(46, 9).mirror(false).addBox(-0.99F, 0.0F, -1.5F, 2F, 7F, 2F),
                PartPose.offsetAndRotation(1.0F, 4.0F, 0.0F, 2.1855012893472994F, 0.0F, 0.0F));
        var part11 = part24.addOrReplaceChild("lil_tail1", CubeListBuilder.create()
                .texOffs(0, 18).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 2F, 3F, 2F),
                PartPose.offsetAndRotation(0.0F, 3.0F, -2.0F, 0.27314402793711257F, 0.0F, 0.0F));
        var part5 = part11.addOrReplaceChild("lil_tail2", CubeListBuilder.create()
                .texOffs(0, 24).mirror(false).addBox(-1.01F, 0.0F, 0.0F, 2F, 3F, 2F),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.36425021489121656F, 0.0F, 0.0F));
        part5.addOrReplaceChild("lil_tail3", CubeListBuilder.create()
                .texOffs(0, 30).mirror(false).addBox(-1.01F, 0.0F, 0.0F, 2F, 3F, 2F),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.40980330836826856F, 0.0F, 0.0F));
        var part17 = part24.addOrReplaceChild("leg_right1", CubeListBuilder.create()
                .texOffs(57, 0).mirror(false).addBox(-2.0F, -1.0F, -1.5F, 2F, 5F, 3F),
                PartPose.offsetAndRotation(-1.5F, 2.0F, -1.0F, -2.276432943376204F, 0.5009094953223726F, -0.27314402793711257F));
        part17.addOrReplaceChild("leg_right2", CubeListBuilder.create()
                .texOffs(57, 9).mirror(false).addBox(-1.01F, 0.0F, -1.5F, 2F, 7F, 2F),
                PartPose.offsetAndRotation(-1.0F, 4.0F, 0.0F, 2.1855012893472994F, 0.0F, 0.0F));
        var part25 = part7.addOrReplaceChild("arm_right1", CubeListBuilder.create()
                .texOffs(46, 29).mirror(false).addBox(-1.0F, 0.0F, -1.0F, 2F, 7F, 2F),
                PartPose.offsetAndRotation(-3.0F, 0.0F, 1.0F, -0.8196066167365371F, -0.091106186954104F, 0.5462880558742251F));
        part25.addOrReplaceChild("wing_right1", CubeListBuilder.create()
                .texOffs(46, 44).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 7F, 5F),
                PartPose.offsetAndRotation(-1.0F, 0.0F, 1.0F, 0.0F, 0.27314402793711257F, 0.0F));
        var part26 = part25.addOrReplaceChild("arm_right2", CubeListBuilder.create()
                .texOffs(55, 29).mirror(false).addBox(-1.01F, 0.0F, -1.0F, 2F, 7F, 2F),
                PartPose.offsetAndRotation(0.0F, 7.0F, 0.0F, -0.31869712141416456F, 0.0F, 0.0F));
        part26.addOrReplaceChild("wing_right2", CubeListBuilder.create()
                .texOffs(57, 44).mirror(false).addBox(0.0F, -1.0F, 0.0F, 0F, 8F, 5F),
                PartPose.offsetAndRotation(-1.0F, 0.0F, 1.0F, 0.0F, 0.27314402793711257F, 0.0F));
        var part27 = part7.addOrReplaceChild("arm_left1", CubeListBuilder.create()
                .texOffs(46, 19).mirror(false).addBox(-1.0F, 0.0F, -1.0F, 2F, 7F, 2F),
                PartPose.offsetAndRotation(3.0F, 0.0F, 1.0F, -0.8196066167365371F, 0.091106186954104F, -0.5462880558742251F));
        part27.addOrReplaceChild("wing_left1", CubeListBuilder.create()
                .texOffs(46, 34).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 7F, 5F),
                PartPose.offsetAndRotation(1.0F, 0.0F, 1.0F, 0.0F, -0.27314402793711257F, 0.0F));
        var part28 = part27.addOrReplaceChild("arm_left2", CubeListBuilder.create()
                .texOffs(55, 19).mirror(false).addBox(-0.99F, 0.0F, -1.0F, 2F, 7F, 2F),
                PartPose.offsetAndRotation(0.0F, 7.0F, 0.0F, -0.31869712141416456F, 0.0F, 0.0F));
        part28.addOrReplaceChild("wing_left2", CubeListBuilder.create()
                .texOffs(57, 34).mirror(false).addBox(0.0F, -1.0F, 0.0F, 0F, 8F, 5F),
                PartPose.offsetAndRotation(1.0F, 0.0F, 1.0F, 0.0F, -0.27314402793711257F, 0.0F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(T entity, float swing, float speed, float age, float yaw, float pitch) {
    }
}
