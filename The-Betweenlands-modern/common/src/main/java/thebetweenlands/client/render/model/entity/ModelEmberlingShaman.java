package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelEmberlingShaman<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelEmberlingShaman(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part16 = root.addOrReplaceChild("base_rotation", CubeListBuilder.create()
                .texOffs(2, 1).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 0F, 0F),
                PartPose.offsetAndRotation(0.0F, 16.3F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part14 = part16.addOrReplaceChild("body_base", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-4.0F, 0.0F, -1.0F, 8F, 7F, 6F),
                PartPose.offsetAndRotation(0.0F, -7.0F, -6.0F, -0.18203784098300857F, 0.0F, 0.0F));
        var part0 = part14.addOrReplaceChild("arm_left1", CubeListBuilder.create()
                .texOffs(20, 14).mirror(false).addBox(-1.0F, 0.0F, -1.0F, 2F, 4F, 2F),
                PartPose.offsetAndRotation(4.0F, 5.0F, 2.0F, 0.36425021489121656F, -0.27314402793711257F, -0.22759093446006054F));
        part0.addOrReplaceChild("arm_left2", CubeListBuilder.create()
                .texOffs(20, 21).mirror(false).addBox(-1.01F, 0.0F, -2.0F, 2F, 4F, 2F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 1.0F, -1.1383037381507017F, 0.0F, 0.0F));
        part14.addOrReplaceChild("sidefin_right", CubeListBuilder.create()
                .texOffs(49, 50).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 4F, 3F),
                PartPose.offsetAndRotation(-4.0F, 1.0F, 5.0F, 0.0F, -0.18203784098300857F, 0.0F));
        var part7 = part14.addOrReplaceChild("neckpiece", CubeListBuilder.create()
                .texOffs(44, 0).mirror(false).addBox(-3.0F, 0.0F, -2.0F, 6F, 6F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -1.0F, 0.22759093446006054F, 0.0F, 0.0F));
        var part36 = part7.addOrReplaceChild("head_main", CubeListBuilder.create()
                .texOffs(0, 54).mirror(false).addBox(-3.0F, 0.0F, -6.0F, 6F, 4F, 6F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, 0.18203784098300857F, 0.0F, 0.0F));
        var part5 = part36.addOrReplaceChild("gillthingy_left_lower1", CubeListBuilder.create()
                .texOffs(44, 29).mirror(false).addBox(0.0F, -3.0F, 0.0F, 0F, 3F, 2F),
                PartPose.offsetAndRotation(3.0F, 5.0F, -1.0F, -0.22759093446006054F, 0.8651597102135892F, -0.18203784098300857F));
        part5.addOrReplaceChild("gillthingy_left_lower2", CubeListBuilder.create()
                .texOffs(49, 28).mirror(false).addBox(0.0F, -3.0F, 0.0F, 0F, 3F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.0F, 0.31869712141416456F, 0.0F));
        var part6 = part36.addOrReplaceChild("jaw_connection", CubeListBuilder.create()
                .texOffs(44, 9).mirror(false).addBox(-3.0F, 0.0F, -2.0F, 6F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part6.addOrReplaceChild("jaw_lower", CubeListBuilder.create()
                .texOffs(44, 14).mirror(false).addBox(-3.01F, 0.0F, -4.0F, 6F, 2F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, 0.40980330836826856F, 0.0F, 0.0F));
        var part8 = part36.addOrReplaceChild("gillthingy_right_lower1", CubeListBuilder.create()
                .texOffs(44, 33).mirror(false).addBox(0.0F, -3.0F, 0.0F, 0F, 3F, 2F),
                PartPose.offsetAndRotation(-3.0F, 5.0F, -1.0F, -0.22759093446006054F, -0.8651597102135892F, 0.18203784098300857F));
        part8.addOrReplaceChild("gillthingy_right_lower2", CubeListBuilder.create()
                .texOffs(49, 32).mirror(false).addBox(0.0F, -3.0F, 0.0F, 0F, 3F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.0F, -0.31869712141416456F, 0.0F));
        var part10 = part36.addOrReplaceChild("gillthingy_left_upper1", CubeListBuilder.create()
                .texOffs(44, 18).mirror(false).addBox(0.0F, -4.0F, 0.0F, 0F, 4F, 3F),
                PartPose.offsetAndRotation(3.0F, 2.0F, -1.0F, 0.27314402793711257F, 0.5918411493512771F, 0.091106186954104F));
        part10.addOrReplaceChild("gillthingy_left_upper2", CubeListBuilder.create()
                .texOffs(51, 18).mirror(false).addBox(0.0F, -4.0F, 0.0F, 0F, 4F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.0F, 0.22759093446006054F, 0.0F));
        var part34 = part36.addOrReplaceChild("gillthingy_right_upper1", CubeListBuilder.create()
                .texOffs(44, 23).mirror(false).addBox(0.0F, -4.0F, 0.0F, 0F, 4F, 3F),
                PartPose.offsetAndRotation(-3.0F, 2.0F, -1.0F, 0.27314402793711257F, -0.5918411493512771F, -0.091106186954104F));
        part34.addOrReplaceChild("gillthingy_right_upper2", CubeListBuilder.create()
                .texOffs(51, 23).mirror(false).addBox(0.0F, -4.0F, 0.0F, 0F, 4F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.0F, -0.22759093446006054F, 0.0F));
        var part21 = part14.addOrReplaceChild("body2", CubeListBuilder.create()
                .texOffs(0, 14).mirror(false).addBox(-3.5F, 0.0F, 0.0F, 7F, 7F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 5.0F, -0.22759093446006054F, 0.0F, 0.0F));
        var part35 = part21.addOrReplaceChild("body3", CubeListBuilder.create()
                .texOffs(0, 25).mirror(false).addBox(-3.51F, 0.0F, 0.0F, 7F, 7F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, -0.22759093446006054F, 0.0F, 0.0F));
        var part12 = part35.addOrReplaceChild("body4", CubeListBuilder.create()
                .texOffs(0, 36).mirror(false).addBox(-3.0F, 0.0F, 0.0F, 6F, 6F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, -0.22759093446006054F, 0.0F, 0.0F));
        var part19 = part12.addOrReplaceChild("body5", CubeListBuilder.create()
                .texOffs(0, 46).mirror(false).addBox(-3.01F, 0.0F, 0.0F, 6F, 5F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, -0.22759093446006054F, 0.0F, 0.0F));
        var part13 = part19.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(29, 0).mirror(false).addBox(-2.0F, -4.0F, 0.0F, 4F, 4F, 3F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 3.0F, 0.22759093446006054F, 0.0F, 0.0F));
        var part31 = part13.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(29, 8).mirror(false).addBox(-2.01F, -4.0F, 0.0F, 4F, 4F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.22759093446006054F, 0.0F, 0.0F));
        var part4 = part31.addOrReplaceChild("tail3", CubeListBuilder.create()
                .texOffs(29, 16).mirror(false).addBox(-1.5F, -4.0F, 0.0F, 3F, 4F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.22759093446006054F, 0.0F, 0.0F));
        var part32 = part4.addOrReplaceChild("tail4", CubeListBuilder.create()
                .texOffs(29, 24).mirror(false).addBox(-1.51F, -3.0F, 0.0F, 3F, 3F, 3F),
                PartPose.offsetAndRotation(0.0F, -1.0F, 3.0F, 0.40980330836826856F, 0.0F, 0.0F));
        var part29 = part32.addOrReplaceChild("tail5", CubeListBuilder.create()
                .texOffs(29, 31).mirror(false).addBox(-1.0F, -3.0F, 0.0F, 2F, 3F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.0F, 0.0F, 0.0F));
        var part27 = part29.addOrReplaceChild("tail6", CubeListBuilder.create()
                .texOffs(29, 39).mirror(false).addBox(-1.01F, -3.0F, 0.0F, 2F, 3F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.0F, 0.0F, 0.0F));
        var part26 = part27.addOrReplaceChild("tail7", CubeListBuilder.create()
                .texOffs(29, 47).mirror(false).addBox(-1.02F, -3.0F, 0.0F, 2F, 3F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.40980330836826856F, 0.0F, 0.0F));
        part26.addOrReplaceChild("tailfin", CubeListBuilder.create()
                .texOffs(25, 45).mirror(false).addBox(0.0F, -5.0F, -1.0F, 0F, 5F, 8F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part23 = part35.addOrReplaceChild("hindleg_left1", CubeListBuilder.create()
                .texOffs(42, 39).mirror(false).addBox(-1.0F, 0.0F, -1.0F, 2F, 4F, 2F),
                PartPose.offsetAndRotation(3.0F, 5.0F, 2.0F, 0.5009094953223726F, -0.18203784098300857F, -0.18203784098300857F));
        part23.addOrReplaceChild("hindleg_left2", CubeListBuilder.create()
                .texOffs(51, 39).mirror(false).addBox(-1.01F, 0.0F, 0.0F, 2F, 4F, 2F),
                PartPose.offsetAndRotation(0.0F, 4.0F, -1.0F, 0.31869712141416456F, 0.0F, 0.0F));
        var part33 = part35.addOrReplaceChild("hindleg_right1", CubeListBuilder.create()
                .texOffs(42, 46).mirror(false).addBox(-1.0F, 0.0F, -1.0F, 2F, 4F, 2F),
                PartPose.offsetAndRotation(-3.0F, 5.0F, 2.0F, 0.5009094953223726F, 0.18203784098300857F, 0.18203784098300857F));
        part33.addOrReplaceChild("hindleg_right2", CubeListBuilder.create()
                .texOffs(51, 46).mirror(false).addBox(-0.99F, 0.0F, 0.0F, 2F, 4F, 2F),
                PartPose.offsetAndRotation(0.0F, 4.0F, -1.0F, 0.31869712141416456F, 0.0F, 0.0F));
        part14.addOrReplaceChild("sidefin_left", CubeListBuilder.create()
                .texOffs(42, 50).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 4F, 3F),
                PartPose.offsetAndRotation(4.0F, 1.0F, 5.0F, 0.0F, 0.18203784098300857F, 0.0F));
        var part37 = part14.addOrReplaceChild("arm_right1", CubeListBuilder.create()
                .texOffs(20, 28).mirror(false).addBox(-1.0F, 0.0F, -1.0F, 2F, 4F, 2F),
                PartPose.offsetAndRotation(-4.0F, 5.0F, 2.0F, -0.4553564018453205F, -0.136659280431156F, 1.3658946726107624F));
        var part11 = part37.addOrReplaceChild("arm_right2", CubeListBuilder.create()
                .texOffs(20, 35).mirror(false).addBox(-0.99F, 0.0F, -2.0F, 2F, 4F, 2F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 1.0F, -0.5918411493512771F, 0.0F, 0.0F));
        var part18 = part11.addOrReplaceChild("charstick1", CubeListBuilder.create()
                .texOffs(25, 62).mirror(false).addBox(-3.0F, 0.0F, -1.0F, 18F, 1F, 1F),
                PartPose.offsetAndRotation(6.0F, 3.5F, -1.5F, -1.5707963267948966F, 3.141592653589793F, 0.0F));
        var part3 = part18.addOrReplaceChild("charstick2", CubeListBuilder.create()
                .texOffs(25, 59).mirror(false).addBox(0.0F, -1.0F, -1.0F, 2F, 1F, 1F),
                PartPose.offsetAndRotation(15.0F, 1.0F, 0.0F, 0.0F, 0.0F, -0.27314402793711257F));
        part3.addOrReplaceChild("charstick3", CubeListBuilder.create()
                .texOffs(32, 59).mirror(false).addBox(0.0F, -1.0F, -1.0F, 2F, 1F, 1F),
                PartPose.offsetAndRotation(2.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.27314402793711257F));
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
