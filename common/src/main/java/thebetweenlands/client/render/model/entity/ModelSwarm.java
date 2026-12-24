package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelSwarm<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelSwarm(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part31 = root.addOrReplaceChild("base", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 2F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 18.0F, 0.0F, -0.6829473363053812F, 0.0F, 0.0F));
        var part0 = part31.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 10).mirror(false).addBox(-1.0F, 0.0F, -2.0F, 2F, 2F, 2F),
                PartPose.offsetAndRotation(0.01F, 0.0F, 0.0F, 0.6373942428283291F, 0.0F, 0.0F));
        var part22 = part0.addOrReplaceChild("mandible_right1a", CubeListBuilder.create()
                .texOffs(9, 15).mirror(false).addBox(-1.0F, 0.0F, -2.0F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(-0.25F, 1.0F, -1.0F, 0.31869712141416456F, 0.36425021489121656F, -0.091106186954104F));
        var part28 = part22.addOrReplaceChild("mandible_right1b", CubeListBuilder.create()
                .texOffs(9, 20).mirror(false).addBox(0.0F, 0.0F, -2.0F, 1F, 1F, 2F),
                PartPose.offsetAndRotation(-1.0F, 0.0F, -2.0F, 0.0F, -0.36425021489121656F, 0.0F));
        part28.addOrReplaceChild("mandible_right1c", CubeListBuilder.create()
                .texOffs(9, 24).mirror(false).addBox(0.0F, -1.0F, -1.0F, 1F, 1F, 1F),
                PartPose.offsetAndRotation(0.0F, 1.0F, -2.0F, -0.4553564018453205F, 0.0F, 0.0F));
        var part23 = part0.addOrReplaceChild("antenna_left1a", CubeListBuilder.create()
                .texOffs(-2, 27).mirror(false).addBox(0.0F, 0.0F, -2.0F, 1F, 0F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.01F, -2.0F, 0.0F, -0.9105382707654417F, 0.0F));
        var part7 = part23.addOrReplaceChild("antenna_left1b", CubeListBuilder.create()
                .texOffs(1, 27).mirror(false).addBox(0.0F, 0.0F, -2.0F, 2F, 0F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, 0.9105382707654417F, 0.0F, 0.0F));
        part7.addOrReplaceChild("antenna_left1c", CubeListBuilder.create()
                .texOffs(6, 27).mirror(false).addBox(0.0F, 0.0F, -2.0F, 2F, 0F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, 0.9105382707654417F, 0.0F, 0.0F));
        var part32 = part0.addOrReplaceChild("mandible_left1a", CubeListBuilder.create()
                .texOffs(0, 15).mirror(false).addBox(0.0F, 0.0F, -2.0F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.25F, 1.0F, -1.0F, 0.31869712141416456F, -0.36425021489121656F, 0.091106186954104F));
        var part1 = part32.addOrReplaceChild("mandible_left1b", CubeListBuilder.create()
                .texOffs(0, 20).mirror(false).addBox(-1.0F, 0.0F, -2.0F, 1F, 1F, 2F),
                PartPose.offsetAndRotation(1.0F, 0.0F, -2.0F, 0.0F, 0.36425021489121656F, 0.0F));
        part1.addOrReplaceChild("mandible_left1c", CubeListBuilder.create()
                .texOffs(0, 24).mirror(false).addBox(-1.0F, -1.0F, -1.0F, 1F, 1F, 1F),
                PartPose.offsetAndRotation(0.0F, 1.0F, -2.0F, -0.4553564018453205F, 0.0F, 0.0F));
        var part33 = part0.addOrReplaceChild("antenna_right1a", CubeListBuilder.create()
                .texOffs(-2, 30).mirror(false).addBox(-1.0F, 0.0F, -2.0F, 1F, 0F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.01F, -2.0F, 0.0F, 0.9105382707654417F, 0.0F));
        var part19 = part33.addOrReplaceChild("antenna_right1b", CubeListBuilder.create()
                .texOffs(1, 30).mirror(false).addBox(-2.0F, 0.0F, -2.0F, 2F, 0F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, 0.9105382707654417F, 0.0F, 0.0F));
        part19.addOrReplaceChild("antenna_right1c", CubeListBuilder.create()
                .texOffs(6, 30).mirror(false).addBox(-2.0F, 0.0F, -2.0F, 2F, 0F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, 0.9105382707654417F, 0.0F, 0.0F));
        part31.addOrReplaceChild("elytra_right", CubeListBuilder.create()
                .texOffs(33, 0).mirror(false).addBox(-2.0F, 0.0F, 0.0F, 2F, 2F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.40980330836826856F, 0.9105382707654417F));
        part31.addOrReplaceChild("elytra_left", CubeListBuilder.create()
                .texOffs(20, 0).mirror(false).addBox(0.0F, 0.0F, 0.0F, 2F, 2F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.40980330836826856F, -0.9105382707654417F));
        var part9 = part31.addOrReplaceChild("leg_right_m1a", CubeListBuilder.create()
                .texOffs(23, 16).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 2F, 0F),
                PartPose.offsetAndRotation(-0.5F, 2.0F, 1.0F, 1.1838568316277536F, -1.0471975511965976F, -0.091106186954104F));
        part9.addOrReplaceChild("leg_right_m1b", CubeListBuilder.create()
                .texOffs(23, 19).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 1F, 0F),
                PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.22759093446006054F, 0.0F, 0.0F));
        part31.addOrReplaceChild("wing_right", CubeListBuilder.create()
                .texOffs(32, 7).mirror(false).addBox(-7.0F, 0.0F, 0.0F, 7F, 0F, 3F),
                PartPose.offsetAndRotation(-0.5F, 0.0F, 0.0F, 0.136659280431156F, -0.18203784098300857F, -0.091106186954104F));
        var part11 = part31.addOrReplaceChild("leg_left_f1a", CubeListBuilder.create()
                .texOffs(20, 11).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 2F, 0F),
                PartPose.offsetAndRotation(0.5F, 2.0F, 0.5F, 0.22759093446006054F, -0.7285004297824331F, -1.2292353921796064F));
        part11.addOrReplaceChild("leg_left_f1b", CubeListBuilder.create()
                .texOffs(20, 14).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 1F, 0F),
                PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, -0.22759093446006054F, 0.0F, 0.0F));
        part31.addOrReplaceChild("wing_left", CubeListBuilder.create()
                .texOffs(17, 7).mirror(false).addBox(0.0F, 0.0F, 0.0F, 7F, 0F, 3F),
                PartPose.offsetAndRotation(0.5F, 0.0F, 0.0F, 0.136659280431156F, 0.18203784098300857F, 0.091106186954104F));
        var part15 = part31.addOrReplaceChild("butt", CubeListBuilder.create()
                .texOffs(0, 5).mirror(false).addBox(-1.01F, 0.0F, 0.0F, 2F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, -0.5009094953223726F, 0.0F, 0.0F));
        var part3 = part15.addOrReplaceChild("stingy_mcsting", CubeListBuilder.create()
                .texOffs(10, 0).mirror(false).addBox(-0.5F, -1.0F, 0.0F, 1F, 1F, 1F),
                PartPose.offsetAndRotation(0.0F, 2.0F, 2.0F, 0.27314402793711257F, 0.0F, 0.0F));
        part3.addOrReplaceChild("stingerstonger_left", CubeListBuilder.create()
                .texOffs(10, 0).mirror(false).addBox(0.0F, -1.0F, 0.0F, 0F, 1F, 3F),
                PartPose.offsetAndRotation(0.3F, 0.0F, 1.0F, 0.31869712141416456F, 0.31869712141416456F, -0.18203784098300857F));
        part3.addOrReplaceChild("stingerstonger_right", CubeListBuilder.create()
                .texOffs(10, 2).mirror(false).addBox(0.0F, -1.0F, 0.0F, 0F, 1F, 3F),
                PartPose.offsetAndRotation(-0.3F, 0.0F, 1.0F, 0.31869712141416456F, -0.31869712141416456F, 0.18203784098300857F));
        var part18 = part31.addOrReplaceChild("leg_left_m1a", CubeListBuilder.create()
                .texOffs(20, 16).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 2F, 0F),
                PartPose.offsetAndRotation(0.5F, 2.0F, 1.0F, 1.1838568316277536F, 1.0471975511965976F, 0.091106186954104F));
        part18.addOrReplaceChild("leg_left_m1b", CubeListBuilder.create()
                .texOffs(20, 19).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 1F, 0F),
                PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.22759093446006054F, 0.0F, 0.0F));
        var part20 = part31.addOrReplaceChild("leg_right_b1a", CubeListBuilder.create()
                .texOffs(23, 21).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 2F, 0F),
                PartPose.offsetAndRotation(-0.5F, 2.0F, 1.5F, 0.8651597102135892F, -0.22759093446006054F, 0.0F));
        part20.addOrReplaceChild("leg_right_b1b", CubeListBuilder.create()
                .texOffs(23, 24).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 2F, 0F),
                PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.5918411493512771F, 0.0F, 0.0F));
        var part21 = part31.addOrReplaceChild("leg_right_f1a", CubeListBuilder.create()
                .texOffs(23, 11).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 2F, 0F),
                PartPose.offsetAndRotation(-0.5F, 2.0F, 0.5F, 0.22759093446006054F, 0.7285004297824331F, 1.2292353921796064F));
        part21.addOrReplaceChild("leg_right_f1b", CubeListBuilder.create()
                .texOffs(23, 14).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 1F, 0F),
                PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, -0.22759093446006054F, 0.0F, 0.0F));
        var part25 = part31.addOrReplaceChild("leg_left_b1a", CubeListBuilder.create()
                .texOffs(20, 21).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 2F, 0F),
                PartPose.offsetAndRotation(0.5F, 2.0F, 1.5F, 0.8651597102135892F, 0.22759093446006054F, 0.0F));
        part25.addOrReplaceChild("leg_left_b1b", CubeListBuilder.create()
                .texOffs(20, 24).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 2F, 0F),
                PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.5918411493512771F, 0.0F, 0.0F));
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
