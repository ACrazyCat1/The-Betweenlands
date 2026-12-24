package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelPeatMummy<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelPeatMummy(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part0 = root.addOrReplaceChild("modelBase", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part13 = part0.addOrReplaceChild("body_base", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-4.0F, -9.68799815159352F, -4.678445443159999F, 8F, 10F, 6F),
                PartPose.offsetAndRotation(0.0F, 10.0F, 6.0F, 1.3203415791337103F, 0.0F, 0.0F));
        var part14 = part13.addOrReplaceChild("shoulderJoint", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(0.0F, -7.5F, 2.5F, 0F, 0F, 0F),
                PartPose.offsetAndRotation(0.0F, -9.026879981515934F, 0.2252155455684F, -1.3203415791337103F, 0.0F, 0.0F));
        var part10 = part14.addOrReplaceChild("shoulderBase", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(0.0F, -7.5F, 2.5000000000000004F, 0F, 0F, 0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -4.440892098500626E-16F, 0.0F, 0.0F, 0.0F));
        var part6 = part10.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(55, 0).mirror(false).addBox(-1.5F, -3.8F, -1.5F, 3F, 4F, 3F),
                PartPose.offsetAndRotation(0.0F, -1.5F, -5.02F, 0.9105382707654417F, 0.0F, 0.0F));
        var part11 = part6.addOrReplaceChild("head1", CubeListBuilder.create()
                .texOffs(55, 9).mirror(false).addBox(-4.0F, -5.0F, -8.0F, 8F, 5F, 8F),
                PartPose.offsetAndRotation(0.0F, -2.6F, 0.0F, -0.9105382707654417F, 0.0F, 0.0F));
        part11.addOrReplaceChild("head2", CubeListBuilder.create()
                .texOffs(55, 23).mirror(false).addBox(-3.5F, 0.0F, -3.0F, 7F, 3F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part8 = part11.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(55, 30).mirror(false).addBox(-3.0F, -1.0F, -8.0F, 6F, 2F, 7F),
                PartPose.offsetAndRotation(0.0F, 1.1F, 0.0F, 0.5918411493512771F, 0.0F, 0.18203784098300857F));
        part8.addOrReplaceChild("teeth1", CubeListBuilder.create()
                .texOffs(82, 30).mirror(false).addBox(-2.5F, -2.0F, -7.7F, 5F, 1F, 6F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part8.addOrReplaceChild("cheecktissueright", CubeListBuilder.create()
                .texOffs(82, 34).mirror(false).addBox(-2.4F, -4.3F, -7.0F, 0F, 5F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.27314402793711257F, 0.0F, -0.27314402793711257F));
        part8.addOrReplaceChild("cheecktissue2", CubeListBuilder.create()
                .texOffs(92, 34).mirror(false).addBox(2.8F, -4.9F, -6.0F, 0F, 5F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.18203784098300857F, 0.0F, 0.091106186954104F));
        part11.addOrReplaceChild("teeth2", CubeListBuilder.create()
                .texOffs(82, 44).mirror(false).addBox(-3.0F, 0.0F, -7.8F, 6F, 1F, 5F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part11.addOrReplaceChild("hair", CubeListBuilder.create()
                .texOffs(40, 42).mirror(false).addBox(-4.5F, -5.1F, -8.5F, 9F, 12F, 9F),
                PartPose.offsetAndRotation(0.0F, -0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part15 = part10.addOrReplaceChild("armleftJoint", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 0F, 0F),
                PartPose.offsetAndRotation(4.0F, -0.13F, -2.89F, 0.0F, 0.0F, 0.0F));
        var part5 = part15.addOrReplaceChild("armleft", CubeListBuilder.create()
                .texOffs(19, 32).mirror(false).addBox(0.0F, -1.0F, -1.5F, 2F, 10F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.13735741213195374F, 0.7311184236604247F, -0.4316199240181977F));
        part5.addOrReplaceChild("armleft2", CubeListBuilder.create()
                .texOffs(28, 32).mirror(false).addBox(0.0F, 0.0F, -1.5F, 2F, 10F, 2F),
                PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, -0.5918411493512771F, 0.0F, 0.0F));
        part10.addOrReplaceChild("shoulderleft", CubeListBuilder.create()
                .texOffs(25, 17).mirror(false).addBox(-0.2F, -5.0F, -3.0F, 5F, 6F, 7F),
                PartPose.offsetAndRotation(0.0F, 2.5F, -1.5000000000000004F, 1.230231460770601F, -0.02255085846982904F, -0.08827863759542955F));
        part10.addOrReplaceChild("shoulderright", CubeListBuilder.create()
                .texOffs(0, 17).mirror(false).addBox(-4.8F, -5.0F, -3.0F, 5F, 6F, 7F),
                PartPose.offsetAndRotation(0.0F, 2.5F, -1.5000000000000004F, 1.230231460770601F, 0.02255085846982904F, 0.08827863759542955F));
        var part28 = part10.addOrReplaceChild("armrightJoint", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 0F, 0F),
                PartPose.offsetAndRotation(-4.0F, -0.13F, -2.89F, 0.0F, 0.0F, 0.0F));
        var part26 = part28.addOrReplaceChild("armright", CubeListBuilder.create()
                .texOffs(0, 32).mirror(false).addBox(-2.0F, -1.0F, -1.5F, 2F, 10F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.13735741213195374F, -0.7311184236604247F, 0.4316199240181977F));
        part26.addOrReplaceChild("armright2", CubeListBuilder.create()
                .texOffs(9, 32).mirror(false).addBox(-2.0F, 0.0F, -1.5F, 2F, 10F, 2F),
                PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, -0.5918411493512771F, 0.0F, 0.0F));
        var part18 = part13.addOrReplaceChild("buttJoint", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 0F, 0F),
                PartPose.offsetAndRotation(0.0F, 0.5420018484064801F, 1.5215545568400013F, -1.3203415791337103F, 0.0F, 0.0F));
        var part24 = part18.addOrReplaceChild("sexybutt", CubeListBuilder.create()
                .texOffs(90, 0).mirror(false).addBox(-4.5F, -1.4F, -2.0F, 9F, 5F, 6F),
                PartPose.offsetAndRotation(0.0F, 3.9F, -2.0F, 0.7740535232594852F, 0.0F, 0.0F));
        var part12 = part24.addOrReplaceChild("legrightJoint", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 0F, 0F),
                PartPose.offsetAndRotation(-4.0F, 3.5F, 1.5F, 0.0F, 0.0F, 0.0F));
        var part2 = part12.addOrReplaceChild("legright", CubeListBuilder.create()
                .texOffs(90, 12).mirror(false).addBox(-2.0F, -1.0F, -1.0F, 2F, 9F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.1838568316277536F, 1.1383037381507017F, -0.091106186954104F));
        part2.addOrReplaceChild("legright2", CubeListBuilder.create()
                .texOffs(99, 12).mirror(false).addBox(-2.0F, 0.0F, -1.0F, 2F, 10F, 2F),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 1.2292353921796064F, 0.0F, 0.0F));
        var part25 = part24.addOrReplaceChild("legleftJoint", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 0F, 0F),
                PartPose.offsetAndRotation(4.0F, 3.5F, 1.5F, 0.0F, 0.0F, 0.0F));
        var part7 = part25.addOrReplaceChild("legleft", CubeListBuilder.create()
                .texOffs(108, 12).mirror(false).addBox(0.0F, -1.0F, -1.0F, 2F, 9F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.1838568316277536F, -1.1383037381507017F, 0.091106186954104F));
        part7.addOrReplaceChild("legleft2", CubeListBuilder.create()
                .texOffs(117, 12).mirror(false).addBox(0.0F, 0.0F, -1.0F, 2F, 10F, 2F),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 1.2292353921796064F, 0.0F, 0.0F));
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
