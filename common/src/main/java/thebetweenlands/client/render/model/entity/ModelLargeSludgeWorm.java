package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelLargeSludgeWorm<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelLargeSludgeWorm(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        root.addOrReplaceChild("spine5", CubeListBuilder.create()
                .texOffs(83, 97).mirror(false).addBox(-1.0F, -1.0F, 0.0F, 2F, 2F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, -0.091106186954104F, -0.091106186954104F, -0.045553093477052F));
        root.addOrReplaceChild("spine7", CubeListBuilder.create()
                .texOffs(97, 97).mirror(false).addBox(-1.0F, -1.0F, 0.0F, 2F, 2F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.0F, -0.136659280431156F, -0.091106186954104F));
        var part8 = root.addOrReplaceChild("endpiece_spine10", CubeListBuilder.create()
                .texOffs(118, 97).mirror(false).addBox(-1.0F, -1.0F, 0.0F, 2F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 16.0F, 30.0F, 0.0F, 0.0F, 0.045553093477052F));
        part8.addOrReplaceChild("tailbone1", CubeListBuilder.create()
                .texOffs(129, 97).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 2F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, -1.0F, 3.0F, -0.5918411493512771F, 0.0F, 0.0F));
        var part9 = root.addOrReplaceChild("sludge_front1", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-9.0F, -7.0F, -11.0F, 18F, 14F, 20F),
                PartPose.offsetAndRotation(0.0F, 15.0F, -1.0F, 0.0F, 0.0F, 0.0F));
        part9.addOrReplaceChild("sludge_front2", CubeListBuilder.create()
                .texOffs(77, 0).mirror(false).addBox(-7.0F, -9.0F, -9.0F, 14F, 2F, 18F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part9.addOrReplaceChild("sludge_front3", CubeListBuilder.create()
                .texOffs(142, 0).mirror(false).addBox(-7.0F, 7.0F, -9.0F, 14F, 2F, 18F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        root.addOrReplaceChild("spine6", CubeListBuilder.create()
                .texOffs(90, 97).mirror(false).addBox(-1.0F, -1.0F, 0.0F, 2F, 2F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.0F, 0.27314402793711257F, -0.31869712141416456F));
        root.addOrReplaceChild("spine9", CubeListBuilder.create()
                .texOffs(111, 97).mirror(false).addBox(-1.0F, -1.0F, 0.0F, 2F, 2F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.045553093477052F, 0.0F, 0.045553093477052F));
        var part23 = root.addOrReplaceChild("body_base", CubeListBuilder.create()
                .texOffs(0, 97).mirror(false).addBox(-4.0F, 0.0F, 0.0F, 8F, 6F, 6F),
                PartPose.offsetAndRotation(0.0F, 14.0F, -3.5F, -0.18203784098300857F, 0.0F, 0.0F));
        var part22 = part23.addOrReplaceChild("spine1", CubeListBuilder.create()
                .texOffs(29, 97).mirror(false).addBox(-1.0F, -1.0F, 0.0F, 2F, 2F, 6F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part3 = part22.addOrReplaceChild("spine3", CubeListBuilder.create()
                .texOffs(63, 97).mirror(false).addBox(-1.0F, 0.0F, -3.0F, 2F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, -1.0F, 0.0F, 0.091106186954104F, 0.0F, 0.0F));
        var part14 = part3.addOrReplaceChild("head1", CubeListBuilder.create()
                .texOffs(99, 110).mirror(false).addBox(-4.0F, -5.0F, -8.0F, 8F, 5F, 8F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, -0.045553093477052F, 0.0F, 0.0F));
        part14.addOrReplaceChild("upperjaw", CubeListBuilder.create()
                .texOffs(217, 110).mirror(false).addBox(-4.0F, 0.0F, -6.0F, 8F, 1F, 6F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, 0.0F, 0.0F, 0.0F));
        var part31 = part14.addOrReplaceChild("head2", CubeListBuilder.create()
                .texOffs(132, 110).mirror(false).addBox(-3.0F, 0.0F, -2.0F, 6F, 3F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part31.addOrReplaceChild("lowerjaw_left", CubeListBuilder.create()
                .texOffs(151, 110).mirror(false).addBox(-1.0F, -1.5F, -11.0F, 4F, 3F, 12F),
                PartPose.offsetAndRotation(1.0F, 1.5F, -1.0F, 0.5918411493512771F, -0.18203784098300857F, 0.091106186954104F));
        part31.addOrReplaceChild("lowerjaw_right", CubeListBuilder.create()
                .texOffs(184, 110).mirror(false).addBox(-3.0F, -1.5F, -11.0F, 4F, 3F, 12F),
                PartPose.offsetAndRotation(-1.0F, 1.5F, -1.0F, 0.5918411493512771F, 0.18203784098300857F, -0.091106186954104F));
        part22.addOrReplaceChild("spine2", CubeListBuilder.create()
                .texOffs(46, 97).mirror(false).addBox(-1.0F, -2.0F, 0.0F, 2F, 2F, 6F),
                PartPose.offsetAndRotation(0.0F, 1.0F, 6.0F, 0.091106186954104F, 0.0F, 0.0F));
        var part27 = part22.addOrReplaceChild("artery1", CubeListBuilder.create()
                .texOffs(23, 110).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 1F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, -1.0016444577195458F, 0.0F, 0.0F));
        var part20 = part27.addOrReplaceChild("artery2", CubeListBuilder.create()
                .texOffs(30, 110).mirror(false).addBox(-0.5F, -1.0F, 0.0F, 1F, 1F, 2F),
                PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.18203784098300857F, 0.0F, 0.0F));
        var part4 = part20.addOrReplaceChild("artery3", CubeListBuilder.create()
                .texOffs(37, 110).mirror(false).addBox(-0.5F, -1.0F, 0.0F, 1F, 1F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.36425021489121656F, 0.0F, 0.0F));
        var part1 = part4.addOrReplaceChild("artery5", CubeListBuilder.create()
                .texOffs(69, 110).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 1F, 2F),
                PartPose.offsetAndRotation(-0.5F, -1.0F, 2.0F, 1.2747884856566583F, 0.0F, 0.136659280431156F));
        var part11 = part1.addOrReplaceChild("artery6", CubeListBuilder.create()
                .texOffs(76, 110).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 1F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, -0.4553564018453205F, 0.0F, 0.0F));
        var part16 = part11.addOrReplaceChild("artery7", CubeListBuilder.create()
                .texOffs(83, 110).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 1F, 1F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, -0.18203784098300857F, 0.0F, 0.0F));
        part16.addOrReplaceChild("artery8", CubeListBuilder.create()
                .texOffs(90, 110).mirror(false).addBox(-0.5F, -1.0F, 0.0F, 1F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.40980330836826856F, 0.0F, 0.0F));
        var part15 = part4.addOrReplaceChild("heart1", CubeListBuilder.create()
                .texOffs(44, 110).mirror(false).addBox(-1.0F, -1.0F, 0.0F, 2F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, -1.0F, 1.6F, -0.7285004297824331F, 0.0F, 0.36425021489121656F));
        part15.addOrReplaceChild("heart2", CubeListBuilder.create()
                .texOffs(55, 110).mirror(false).addBox(-1.0F, -1.0F, 0.0F, 1F, 2F, 2F),
                PartPose.offsetAndRotation(-1.0F, 0.0F, 0.0F, 0.0F, 0.136659280431156F, 0.0F));
        part15.addOrReplaceChild("artery4", CubeListBuilder.create()
                .texOffs(62, 110).mirror(false).addBox(-0.5F, 0.0F, 0.0F, 2F, 1F, 1F),
                PartPose.offsetAndRotation(1.0F, 0.0F, 0.5F, 0.0F, 0.31869712141416456F, 0.40980330836826856F));
        part23.addOrReplaceChild("ribs1", CubeListBuilder.create()
                .texOffs(0, 110).mirror(false).addBox(-3.0F, 0.0F, 0.0F, 6F, 5F, 5F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 6.0F, 0.091106186954104F, 0.0F, 0.0F));
        var part25 = root.addOrReplaceChild("sludge_back1", CubeListBuilder.create()
                .texOffs(0, 66).mirror(false).addBox(-9.0F, -7.0F, 0.0F, 18F, 14F, 16F),
                PartPose.offsetAndRotation(0.0F, 15.0F, 24.0F, 0.0F, 0.0F, 0.0F));
        part25.addOrReplaceChild("sludge_back3", CubeListBuilder.create()
                .texOffs(126, 66).mirror(false).addBox(-7.0F, 7.0F, 0.0F, 14F, 2F, 14F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part25.addOrReplaceChild("sludge_back2", CubeListBuilder.create()
                .texOffs(69, 66).mirror(false).addBox(-7.0F, -9.0F, 0.0F, 14F, 2F, 14F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        root.addOrReplaceChild("spine8", CubeListBuilder.create()
                .texOffs(104, 97).mirror(false).addBox(-1.0F, -1.0F, 0.0F, 2F, 2F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 2.1F, 0.091106186954104F, -0.136659280431156F, 0.18203784098300857F));
        root.addOrReplaceChild("midpiece_spine4", CubeListBuilder.create()
                .texOffs(74, 97).mirror(false).addBox(-1.0F, -1.0F, -1.0F, 2F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 16.0F, 11.0F, 0.0F, 0.0F, 0.27314402793711257F));
        var part33 = root.addOrReplaceChild("sludge_mid1", CubeListBuilder.create()
                .texOffs(0, 35).mirror(false).addBox(-9.0F, -7.0F, 0.0F, 18F, 14F, 16F),
                PartPose.offsetAndRotation(0.0F, 15.0F, 8.0F, 0.0F, 0.0F, 0.0F));
        part33.addOrReplaceChild("sludgemid_2", CubeListBuilder.create()
                .texOffs(69, 35).mirror(false).addBox(-7.0F, -9.0F, 0.0F, 14F, 2F, 16F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part33.addOrReplaceChild("sludge_mid3", CubeListBuilder.create()
                .texOffs(130, 35).mirror(false).addBox(-7.0F, 7.0F, 0.0F, 14F, 2F, 16F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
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
