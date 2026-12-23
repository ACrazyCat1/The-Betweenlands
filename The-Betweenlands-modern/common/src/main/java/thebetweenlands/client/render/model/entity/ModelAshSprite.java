package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelAshSprite<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelAshSprite(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part15 = root.addOrReplaceChild("head_base", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-2.0F, -3.0F, -4.0F, 4F, 3F, 5F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 1.0F, 0.27314402793711257F, 0.0F, 0.0F));
        var part4 = part15.addOrReplaceChild("cloth_left_front1", CubeListBuilder.create()
                .texOffs(33, 43).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 3F, 2F),
                PartPose.offsetAndRotation(2.5F, -2.0F, -2.0F, 0.0F, 0.0F, -0.27314402793711257F));
        part4.addOrReplaceChild("cloth_left_front2", CubeListBuilder.create()
                .texOffs(33, 49).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 3F, 2F),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.27314402793711257F));
        var part6 = part15.addOrReplaceChild("cloth_right_front1", CubeListBuilder.create()
                .texOffs(20, 43).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 3F, 2F),
                PartPose.offsetAndRotation(-2.5F, -2.0F, -2.0F, 0.0F, 0.0F, 0.27314402793711257F));
        part6.addOrReplaceChild("cloth_right_front2", CubeListBuilder.create()
                .texOffs(20, 49).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 3F, 2F),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, -0.27314402793711257F));
        var part10 = part15.addOrReplaceChild("maskplate_mid1", CubeListBuilder.create()
                .texOffs(20, 0).mirror(false).addBox(-3.0F, -1.0F, -0.5F, 6F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, -2.5F, -4.0F, 0.136659280431156F, 0.0F, 0.0F));
        var part9 = part10.addOrReplaceChild("maskplate_right1", CubeListBuilder.create()
                .texOffs(20, 10).mirror(false).addBox(-3.0F, -1.0F, 0.0F, 3F, 2F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 2.5F, 0.0F, -0.091106186954104F, 0.0F));
        var part23 = part9.addOrReplaceChild("maskplate_right2", CubeListBuilder.create()
                .texOffs(20, 14).mirror(false).addBox(-1.5F, -2.0F, 0.0F, 3F, 2F, 3F),
                PartPose.offsetAndRotation(-1.5F, 1.0F, 1.0F, 0.31869712141416456F, 0.0F, 0.0F));
        part23.addOrReplaceChild("maskplate_right3", CubeListBuilder.create()
                .texOffs(20, 20).mirror(false).addBox(-3.0F, -2.0F, 0.0F, 3F, 2F, 2F),
                PartPose.offsetAndRotation(1.5F, 0.0F, 3.0F, 0.0F, -0.136659280431156F, 0.0F));
        var part14 = part23.addOrReplaceChild("cloth_right_back1", CubeListBuilder.create()
                .texOffs(20, 25).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 3F, 2F),
                PartPose.offsetAndRotation(-1.5F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part25 = part14.addOrReplaceChild("cloth_right_back2", CubeListBuilder.create()
                .texOffs(20, 31).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 3F, 2F),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.22759093446006054F));
        part25.addOrReplaceChild("cloth_right_back3", CubeListBuilder.create()
                .texOffs(20, 37).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 3F, 2F),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.22759093446006054F));
        part10.addOrReplaceChild("maskplate_mid2", CubeListBuilder.create()
                .texOffs(20, 6).mirror(false).addBox(-2.0F, -1.0F, -1.0F, 4F, 2F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -0.5F, 0.0F, 0.0F, 0.0F));
        var part18 = part10.addOrReplaceChild("maskplate_left1", CubeListBuilder.create()
                .texOffs(33, 10).mirror(false).addBox(0.0F, -1.0F, 0.0F, 3F, 2F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 2.5F, 0.0F, 0.091106186954104F, 0.0F));
        var part27 = part18.addOrReplaceChild("maskplate_left2", CubeListBuilder.create()
                .texOffs(33, 14).mirror(false).addBox(-1.5F, -2.0F, 0.0F, 3F, 2F, 3F),
                PartPose.offsetAndRotation(1.5F, 1.0F, 1.0F, 0.31869712141416456F, 0.0F, 0.0F));
        part27.addOrReplaceChild("maskplate_left3", CubeListBuilder.create()
                .texOffs(33, 20).mirror(false).addBox(0.0F, -2.0F, 0.0F, 3F, 2F, 2F),
                PartPose.offsetAndRotation(-1.5F, 0.0F, 3.0F, 0.0F, 0.136659280431156F, 0.0F));
        var part21 = part27.addOrReplaceChild("cloth_left_back1", CubeListBuilder.create()
                .texOffs(33, 25).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 3F, 2F),
                PartPose.offsetAndRotation(1.5F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part19 = part21.addOrReplaceChild("cloth_left_back2", CubeListBuilder.create()
                .texOffs(33, 31).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 3F, 2F),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, -0.22759093446006054F));
        part19.addOrReplaceChild("cloth_left_back3", CubeListBuilder.create()
                .texOffs(33, 37).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 3F, 2F),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, -0.22759093446006054F));
        var part11 = part15.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(0, 25).mirror(false).addBox(-1.0F, 0.0F, -2.0F, 2F, 3F, 2F),
                PartPose.offsetAndRotation(0.0F, -2.0F, 1.0F, 0.4553564018453205F, 0.0F, 0.0F));
        var part24 = part11.addOrReplaceChild("torso1", CubeListBuilder.create()
                .texOffs(0, 31).mirror(false).addBox(-2.5F, 0.0F, -3.0F, 5F, 3F, 3F),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, -0.22759093446006054F, 0.0F, 0.0F));
        var part22 = part24.addOrReplaceChild("torso2", CubeListBuilder.create()
                .texOffs(0, 38).mirror(false).addBox(-2.0F, 0.0F, -2.0F, 4F, 3F, 2F),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, -0.6829473363053812F, 0.0F, 0.0F));
        part22.addOrReplaceChild("torso3", CubeListBuilder.create()
                .texOffs(0, 44).mirror(false).addBox(-2.0F, 0.0F, 0.0F, 4F, 4F, 2F),
                PartPose.offsetAndRotation(0.0F, 3.0F, -2.0F, 0.18203784098300857F, 0.0F, 0.0F));
        var part17 = part15.addOrReplaceChild("head_connection", CubeListBuilder.create()
                .texOffs(0, 9).mirror(false).addBox(-2.0F, 0.0F, -1.0F, 4F, 1F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part13 = part17.addOrReplaceChild("jaw_lower", CubeListBuilder.create()
                .texOffs(0, 13).mirror(false).addBox(-1.5F, 0.0F, -3.0F, 3F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -1.0F, 0.091106186954104F, 0.0F, 0.0F));
        var part7 = part13.addOrReplaceChild("tooth_left1", CubeListBuilder.create()
                .texOffs(5, 18).mirror(false).addBox(-1.0F, -1.0F, 0.0F, 1F, 1F, 1F),
                PartPose.offsetAndRotation(1.5F, 1.0F, -2.5F, -0.18203784098300857F, -0.091106186954104F, 1.1838568316277536F));
        part7.addOrReplaceChild("tooth_left2", CubeListBuilder.create()
                .texOffs(5, 21).mirror(false).addBox(-1.0F, -2.0F, 0.0F, 1F, 2F, 1F),
                PartPose.offsetAndRotation(0.0F, -1.0F, 0.0F, 0.0F, 0.0F, -0.31869712141416456F));
        var part8 = part13.addOrReplaceChild("tooth_right1", CubeListBuilder.create()
                .texOffs(0, 18).mirror(false).addBox(0.0F, -1.0F, 0.0F, 1F, 1F, 1F),
                PartPose.offsetAndRotation(-1.5F, 1.0F, -2.5F, -0.18203784098300857F, 0.091106186954104F, -1.1838568316277536F));
        part8.addOrReplaceChild("tooth_right2", CubeListBuilder.create()
                .texOffs(0, 21).mirror(false).addBox(0.0F, -2.0F, 0.0F, 1F, 2F, 1F),
                PartPose.offsetAndRotation(0.0F, -1.0F, 0.0F, 0.0F, 0.0F, 0.31869712141416456F));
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
