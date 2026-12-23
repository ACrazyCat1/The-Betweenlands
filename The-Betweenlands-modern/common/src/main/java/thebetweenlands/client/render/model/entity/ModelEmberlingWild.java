package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelEmberlingWild<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelEmberlingWild(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part2 = root.addOrReplaceChild("body3", CubeListBuilder.create()
                .texOffs(0, 25).mirror(false).addBox(-3.51F, -3.5F, 0.0F, 7F, 7F, 3F),
                PartPose.offsetAndRotation(0.0F, 15.5F, 3.0F, -0.22759093446006054F, 0.0F, 0.0F));
        var part14 = part2.addOrReplaceChild("hindleg_right1", CubeListBuilder.create()
                .texOffs(42, 46).mirror(false).addBox(-1.0F, 0.0F, -1.0F, 2F, 4F, 2F),
                PartPose.offsetAndRotation(-3.0F, 1.5F, 2.0F, -0.2617993877991494F, 0.3490658503988659F, 0.17453292519943295F));
        part14.addOrReplaceChild("hindleg_right2", CubeListBuilder.create()
                .texOffs(51, 46).mirror(false).addBox(-0.99F, 0.0F, 0.0F, 2F, 4F, 2F),
                PartPose.offsetAndRotation(0.0F, 4.0F, -1.0F, 0.7740535232594852F, 0.0F, 0.0F));
        var part16 = part2.addOrReplaceChild("body4", CubeListBuilder.create()
                .texOffs(0, 36).mirror(false).addBox(-3.0F, 0.0F, 0.0F, 6F, 6F, 3F),
                PartPose.offsetAndRotation(0.0F, -3.5F, 3.0F, -0.18203784098300857F, 0.0F, 0.0F));
        var part3 = part16.addOrReplaceChild("body5", CubeListBuilder.create()
                .texOffs(0, 46).mirror(false).addBox(-3.01F, 0.0F, 0.0F, 6F, 5F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, -0.22759093446006054F, 0.0F, 0.0F));
        var part13 = part3.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(29, 0).mirror(false).addBox(-2.0F, -4.0F, 0.0F, 4F, 4F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 3.0F, 0.136659280431156F, 0.0F, 0.0F));
        var part17 = part13.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(29, 8).mirror(false).addBox(-2.01F, -4.0F, 0.0F, 4F, 4F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.136659280431156F, 0.0F, 0.0F));
        var part10 = part17.addOrReplaceChild("tail3", CubeListBuilder.create()
                .texOffs(29, 16).mirror(false).addBox(-1.5F, -4.0F, 0.0F, 3F, 4F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.136659280431156F, 0.0F, 0.0F));
        var part29 = part10.addOrReplaceChild("tail4", CubeListBuilder.create()
                .texOffs(29, 24).mirror(false).addBox(-1.51F, -3.0F, 0.0F, 3F, 3F, 3F),
                PartPose.offsetAndRotation(0.0F, -1.0F, 3.0F, 0.40980330836826856F, 0.0F, 0.0F));
        var part31 = part29.addOrReplaceChild("tail5", CubeListBuilder.create()
                .texOffs(29, 31).mirror(false).addBox(-1.0F, -3.0F, 0.0F, 2F, 3F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.0F, 0.0F, 0.0F));
        var part30 = part31.addOrReplaceChild("tail6", CubeListBuilder.create()
                .texOffs(29, 39).mirror(false).addBox(-1.01F, -3.0F, 0.0F, 2F, 3F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.0F, 0.0F, 0.0F));
        var part6 = part30.addOrReplaceChild("tail7", CubeListBuilder.create()
                .texOffs(29, 47).mirror(false).addBox(-1.02F, -3.0F, 0.0F, 2F, 3F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.40980330836826856F, 0.0F, 0.0F));
        part6.addOrReplaceChild("tailfin", CubeListBuilder.create()
                .texOffs(25, 45).mirror(false).addBox(0.0F, -5.0F, -1.0F, 0F, 5F, 8F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part28 = part2.addOrReplaceChild("body2", CubeListBuilder.create()
                .texOffs(0, 14).mirror(false).addBox(-3.5F, 0.0F, -3.0F, 7F, 7F, 3F),
                PartPose.offsetAndRotation(0.0F, -3.5F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part22 = part28.addOrReplaceChild("body_base", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-4.0F, 0.0F, -1.0F, 8F, 7F, 6F),
                PartPose.offsetAndRotation(0.0F, 1.1F, -7.9F, 0.22759093446006054F, 0.0F, 0.0F));
        var part0 = part22.addOrReplaceChild("neckpiece", CubeListBuilder.create()
                .texOffs(44, 0).mirror(false).addBox(-3.0F, 0.0F, -2.0F, 6F, 6F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -1.0F, 0.18203784098300857F, 0.0F, 0.0F));
        var part8 = part0.addOrReplaceChild("head_main", CubeListBuilder.create()
                .texOffs(0, 54).mirror(false).addBox(-3.0F, 0.0F, -6.0F, 6F, 4F, 6F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, 0.045553093477052F, 0.0F, 0.0F));
        var part4 = part8.addOrReplaceChild("jaw_connection", CubeListBuilder.create()
                .texOffs(44, 9).mirror(false).addBox(-3.0F, 0.0F, -2.0F, 6F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part4.addOrReplaceChild("jaw_lower", CubeListBuilder.create()
                .texOffs(44, 14).mirror(false).addBox(-3.01F, 0.0F, -4.0F, 6F, 2F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, 0.40980330836826856F, 0.0F, 0.0F));
        var part9 = part8.addOrReplaceChild("gillthingy_right_lower1", CubeListBuilder.create()
                .texOffs(44, 33).mirror(false).addBox(0.0F, -3.0F, 0.0F, 0F, 3F, 2F),
                PartPose.offsetAndRotation(-3.0F, 5.0F, -1.0F, -0.22759093446006054F, -0.8651597102135892F, 0.18203784098300857F));
        part9.addOrReplaceChild("gillthingy_right_lower2", CubeListBuilder.create()
                .texOffs(49, 32).mirror(false).addBox(0.0F, -3.0F, 0.0F, 0F, 3F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.0F, -0.31869712141416456F, 0.0F));
        var part12 = part8.addOrReplaceChild("gillthingy_left_lower1", CubeListBuilder.create()
                .texOffs(44, 29).mirror(false).addBox(0.0F, -3.0F, 0.0F, 0F, 3F, 2F),
                PartPose.offsetAndRotation(3.0F, 5.0F, -1.0F, -0.22759093446006054F, 0.8651597102135892F, -0.18203784098300857F));
        part12.addOrReplaceChild("gillthingy_left_lower2", CubeListBuilder.create()
                .texOffs(49, 28).mirror(false).addBox(0.0F, -3.0F, 0.0F, 0F, 3F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.0F, 0.31869712141416456F, 0.0F));
        var part19 = part8.addOrReplaceChild("gillthingy_right_upper1", CubeListBuilder.create()
                .texOffs(44, 23).mirror(false).addBox(0.0F, -4.0F, 0.0F, 0F, 4F, 3F),
                PartPose.offsetAndRotation(-3.0F, 2.0F, -1.0F, 0.27314402793711257F, -0.5918411493512771F, -0.091106186954104F));
        part19.addOrReplaceChild("gillthingy_right_upper2", CubeListBuilder.create()
                .texOffs(51, 23).mirror(false).addBox(0.0F, -4.0F, 0.0F, 0F, 4F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.0F, -0.22759093446006054F, 0.0F));
        var part32 = part8.addOrReplaceChild("gillthingy_left_upper1", CubeListBuilder.create()
                .texOffs(44, 18).mirror(false).addBox(0.0F, -4.0F, 0.0F, 0F, 4F, 3F),
                PartPose.offsetAndRotation(3.0F, 2.0F, -1.0F, 0.27314402793711257F, 0.5918411493512771F, 0.091106186954104F));
        part32.addOrReplaceChild("gillthingy_left_upper2", CubeListBuilder.create()
                .texOffs(51, 18).mirror(false).addBox(0.0F, -4.0F, 0.0F, 0F, 4F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.0F, 0.22759093446006054F, 0.0F));
        var part1 = part22.addOrReplaceChild("arm_left1", CubeListBuilder.create()
                .texOffs(20, 14).mirror(false).addBox(-1.0F, 0.0F, -1.0F, 2F, 4F, 2F),
                PartPose.offsetAndRotation(4.0F, 5.0F, 2.0F, 0.22759093446006054F, -0.091106186954104F, -0.18203784098300857F));
        part1.addOrReplaceChild("arm_left2", CubeListBuilder.create()
                .texOffs(20, 21).mirror(false).addBox(-1.01F, 0.0F, -2.0F, 2F, 4F, 2F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 1.0F, -0.31869712141416456F, 0.0F, 0.0F));
        var part5 = part22.addOrReplaceChild("arm_right1", CubeListBuilder.create()
                .texOffs(20, 28).mirror(false).addBox(-1.0F, 0.0F, -1.0F, 2F, 4F, 2F),
                PartPose.offsetAndRotation(-4.0F, 5.0F, 2.0F, 0.22759093446006054F, 0.091106186954104F, 0.18203784098300857F));
        part5.addOrReplaceChild("arm_right2", CubeListBuilder.create()
                .texOffs(20, 35).mirror(false).addBox(-0.99F, 0.0F, -2.0F, 2F, 4F, 2F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 1.0F, -0.31869712141416456F, 0.0F, 0.0F));
        part22.addOrReplaceChild("sidefin_right", CubeListBuilder.create()
                .texOffs(49, 50).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 4F, 3F),
                PartPose.offsetAndRotation(-4.0F, 1.0F, 5.0F, 0.0F, -0.18203784098300857F, 0.0F));
        part22.addOrReplaceChild("sidefin_left", CubeListBuilder.create()
                .texOffs(42, 50).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 4F, 3F),
                PartPose.offsetAndRotation(4.0F, 1.0F, 5.0F, 0.0F, 0.18203784098300857F, 0.0F));
        var part33 = part2.addOrReplaceChild("hindleg_left1", CubeListBuilder.create()
                .texOffs(42, 39).mirror(false).addBox(-1.0F, 0.0F, -1.0F, 2F, 4F, 2F),
                PartPose.offsetAndRotation(3.0F, 1.5F, 2.0F, -0.2617993877991494F, -0.3490658503988659F, -0.17453292519943295F));
        part33.addOrReplaceChild("hindleg_left2", CubeListBuilder.create()
                .texOffs(51, 39).mirror(false).addBox(-1.01F, 0.0F, 0.0F, 2F, 4F, 2F),
                PartPose.offsetAndRotation(0.0F, 4.0F, -1.0F, 0.7740535232594852F, 0.0F, 0.0F));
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
