package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelPyrad<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelPyrad(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part0 = root.addOrReplaceChild("bodybase", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-5.0F, 0.0F, 0.0F, 10F, 6F, 7F),
                PartPose.offsetAndRotation(0.0F, 4.0F, -3.0F, 0.091106186954104F, 0.0F, 0.0F));
        var part1 = part0.addOrReplaceChild("chestpiece_right", CubeListBuilder.create()
                .texOffs(0, 14).mirror(false).addBox(-6.0F, 0.0F, 0.0F, 6F, 6F, 8F),
                PartPose.offsetAndRotation(0.0F, -6.0F, 0.0F, -0.09145525280450287F, 0.09075712110370514F, -0.008377580409572781F));
        var part10 = part1.addOrReplaceChild("plate_right1", CubeListBuilder.create()
                .texOffs(0, 41).mirror(false).addBox(-2.0F, -2.0F, -4.0F, 2F, 8F, 8F),
                PartPose.offsetAndRotation(-7.0F, 0.0F, 3.0F, 0.0F, 0.0F, 0.36425021489121656F));
        part10.addOrReplaceChild("plate_right2", CubeListBuilder.create()
                .texOffs(21, 49).mirror(false).addBox(-2.0F, 0.0F, -3.0F, 2F, 2F, 6F),
                PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part10.addOrReplaceChild("plate_rightedge", CubeListBuilder.create()
                .texOffs(38, 47).mirror(false).addBox(-2.0F, -2.0F, -4.01F, 2F, 2F, 8F),
                PartPose.offsetAndRotation(-2.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.22759093446006054F));
        var part8 = part0.addOrReplaceChild("chestpiece_left", CubeListBuilder.create()
                .texOffs(29, 14).mirror(false).addBox(0.0F, 0.01F, 0.0F, 6F, 6F, 8F),
                PartPose.offsetAndRotation(0.0F, -6.0F, 0.0F, -0.09145525280450287F, -0.09058258817850572F, 0.008377580409572781F));
        var part3 = part8.addOrReplaceChild("plate_left1", CubeListBuilder.create()
                .texOffs(59, 42).mirror(false).addBox(0.0F, -2.0F, -4.0F, 2F, 8F, 8F),
                PartPose.offsetAndRotation(7.0F, 0.0F, 3.0F, 0.0F, 0.0F, -0.36425021489121656F));
        part3.addOrReplaceChild("plate_leftedge", CubeListBuilder.create()
                .texOffs(97, 48).mirror(false).addBox(0.0F, -2.0F, -4.01F, 2F, 2F, 8F),
                PartPose.offsetAndRotation(2.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.22759093446006054F));
        part3.addOrReplaceChild("plate_left2", CubeListBuilder.create()
                .texOffs(80, 50).mirror(false).addBox(0.0F, 0.0F, -3.0F, 2F, 2F, 6F),
                PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part0.addOrReplaceChild("bodypiece1", CubeListBuilder.create()
                .texOffs(0, 29).mirror(false).addBox(-4.0F, 0.0F, 0.0F, 8F, 4F, 7F),
                PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.136659280431156F, 0.0F, 0.0F));
        var part18 = part0.addOrReplaceChild("headbase", CubeListBuilder.create()
                .texOffs(60, 0).mirror(false).addBox(-4.0F, -6.0F, -4.0F, 8F, 6F, 6F),
                PartPose.offsetAndRotation(0.0F, -9.0F, 6.0F, -0.091106186954104F, 0.0F, 0.0F));
        var part14 = part18.addOrReplaceChild("leaf_headleft1", CubeListBuilder.create()
                .texOffs(35, 2).mirror(false).addBox(0.0F, -2.0F, 0.0F, 0F, 4F, 3F),
                PartPose.offsetAndRotation(4.0F, -3.0F, -2.0F, 0.22759093446006054F, 0.4553564018453205F, 0.091106186954104F));
        part14.addOrReplaceChild("leaf_headleft2", CubeListBuilder.create()
                .texOffs(42, 2).mirror(false).addBox(0.0F, -2.0F, 0.0F, 0F, 4F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.0F, 0.5462880558742251F, 0.0F));
        part18.addOrReplaceChild("snoutpiece", CubeListBuilder.create()
                .texOffs(60, 30).mirror(false).addBox(-3.0F, 0.0F, -6.0F, 6F, 5F, 6F),
                PartPose.offsetAndRotation(0.0F, -6.0F, -4.0F, 0.40980330836826856F, 0.0F, 0.0F));
        var part23 = part18.addOrReplaceChild("leaf_headright1", CubeListBuilder.create()
                .texOffs(35, -3).mirror(false).addBox(0.0F, -2.0F, 0.0F, 0F, 4F, 3F),
                PartPose.offsetAndRotation(-4.0F, -3.0F, -2.0F, 0.22759093446006054F, -0.4553564018453205F, -0.091106186954104F));
        part23.addOrReplaceChild("leaf_headright2", CubeListBuilder.create()
                .texOffs(42, -3).mirror(false).addBox(0.0F, -2.0F, 0.0F, 0F, 4F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.0F, -0.5009094953223726F, 0.0F));
        var part27 = part18.addOrReplaceChild("headconnectionpiece", CubeListBuilder.create()
                .texOffs(60, 13).mirror(false).addBox(-4.01F, 0.0F, -3.0F, 8F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.0F));
        part27.addOrReplaceChild("lowerjaw_iguess", CubeListBuilder.create()
                .texOffs(60, 19).mirror(false).addBox(-3.015F, -3.0F, -7.0F, 6F, 3F, 7F),
                PartPose.offsetAndRotation(0.0F, 2.0F, -3.0F, 0.0F, 0.0F, 0.0F));
        var part22 = part0.addOrReplaceChild("plate_back1", CubeListBuilder.create()
                .texOffs(108, 7).mirror(false).addBox(-4.0F, -2.0F, 0.0F, 8F, 8F, 2F),
                PartPose.offsetAndRotation(0.0F, -5.0F, 10.0F, 0.22759093446006054F, 0.0F, 0.0F));
        part22.addOrReplaceChild("plate_back2", CubeListBuilder.create()
                .texOffs(108, 18).mirror(false).addBox(-3.0F, 0.0F, 0.0F, 6F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part22.addOrReplaceChild("plate_backedge", CubeListBuilder.create()
                .texOffs(108, 23).mirror(false).addBox(-4.01F, -2.0F, 0.0F, 8F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.22759093446006054F, 0.0F, 0.0F));
        var part24 = part0.addOrReplaceChild("staff1", CubeListBuilder.create()
                .texOffs(90, 0).mirror(false).addBox(-1.0F, -12.0F, 0.0F, 2F, 24F, 2F),
                PartPose.offsetAndRotation(0.0F, -2.0F, 8.0F, -0.045553093477052F, 0.0F, -0.27314402793711257F));
        part24.addOrReplaceChild("staff6", CubeListBuilder.create()
                .texOffs(108, 0).mirror(false).addBox(-2.0F, 0.0F, -0.99F, 2F, 4F, 2F),
                PartPose.offsetAndRotation(1.0F, 12.0F, 1.0F, 0.0F, 0.0F, 0.4553564018453205F));
        var part13 = part24.addOrReplaceChild("staff2", CubeListBuilder.create()
                .texOffs(99, 0).mirror(false).addBox(-2.0F, -6.0F, -1.01F, 2F, 6F, 2F),
                PartPose.offsetAndRotation(1.0F, -12.0F, 1.0F, 0.0F, 0.0F, -0.8651597102135892F));
        var part4 = part13.addOrReplaceChild("staff3", CubeListBuilder.create()
                .texOffs(99, 9).mirror(false).addBox(0.0F, -4.0F, -1.02F, 2F, 4F, 2F),
                PartPose.offsetAndRotation(-2.0F, -6.0F, 0.0F, 0.0F, 0.0F, 0.8651597102135892F));
        var part5 = part4.addOrReplaceChild("staff4", CubeListBuilder.create()
                .texOffs(99, 16).mirror(false).addBox(0.0F, -4.0F, -1.03F, 2F, 4F, 2F),
                PartPose.offsetAndRotation(0.0F, -4.0F, 0.0F, 0.0F, 0.0F, 0.8651597102135892F));
        var part15 = part5.addOrReplaceChild("staffleaf1", CubeListBuilder.create()
                .texOffs(99, 30).mirror(false).addBox(-3.0F, -2.0F, 0.0F, 3F, 4F, 0F),
                PartPose.offsetAndRotation(0.0F, -3.0F, 1.0F, 0.0F, 0.4553564018453205F, 0.0F));
        part15.addOrReplaceChild("staffleaf2", CubeListBuilder.create()
                .texOffs(99, 35).mirror(false).addBox(-3.0F, -2.0F, 0.0F, 3F, 4F, 0F),
                PartPose.offsetAndRotation(-3.0F, 0.0F, 0.0F, 0.0F, 0.9560913642424937F, 0.0F));
        part5.addOrReplaceChild("staff5", CubeListBuilder.create()
                .texOffs(99, 23).mirror(false).addBox(0.0F, -4.0F, -1.04F, 2F, 4F, 2F),
                PartPose.offsetAndRotation(0.0F, -4.0F, 0.0F, 0.0F, 0.0F, 0.8651597102135892F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(T entity, float swing, float speed, float age, float yaw, float pitch) {
        var animatedPart0 = root.getChild("bodybase").getChild("headbase");
        animatedPart0.yRot = yaw / (180F / (float) Math.PI);
    }
}
