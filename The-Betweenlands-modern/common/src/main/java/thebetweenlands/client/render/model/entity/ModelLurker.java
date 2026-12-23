package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelLurker<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelLurker(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part0 = root.addOrReplaceChild("trunk", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-5F, 0F, 0F, 10F, 10F, 22F)
                .texOffs(0, 33).mirror(false).addBox(-5.5F, -0.5F, 3F, 11F, 8F, 16F)
                .texOffs(0, 58).mirror(false).addBox(-3.5F, 1.5F, -1.5F, 7F, 7F, 2F),
                PartPose.offsetAndRotation(0F, 11F, -11F, 0.0F, 0.0F, 0.0F));
        part0.addOrReplaceChild("bumpFirst", CubeListBuilder.create()
                .texOffs(66, 0).mirror(false).addBox(-1.5F, -2F, 4F, 3F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.0940825F, 0F, 0F));
        part0.addOrReplaceChild("bumpSecond", CubeListBuilder.create()
                .texOffs(66, 7).mirror(false).addBox(-1F, -2F, 10F, 2F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.0766374F, 0F, 0F));
        part0.addOrReplaceChild("bumpThird", CubeListBuilder.create()
                .texOffs(66, 13).mirror(false).addBox(-1F, -2F, 15F, 2F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.0591841F, 0F, 0F));
        var part4 = part0.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(95, 0).mirror(false).addBox(-4F, -2F, -6F, 8F, 7F, 6F),
                PartPose.offsetAndRotation(0F, 3F, -1F, 0.0743572F, 0F, 0F));
        part4.addOrReplaceChild("maxilla", CubeListBuilder.create()
                .texOffs(95, 36).mirror(false).addBox(-3.5F, 0F, 0F, 7F, 3F, 12F)
                .texOffs(129, 53).mirror(false).addBox(-1F, -0.5F, 3F, 2F, 1F, 2F)
                .texOffs(129, 57).mirror(false).addBox(-0.5F, -0.5F, 8F, 1F, 1F, 1F),
                PartPose.offsetAndRotation(0F, -0.2F, -16.5F, 0.1115297F, 0F, 0F));
        var part6 = part4.addOrReplaceChild("mandable", CubeListBuilder.create()
                .texOffs(95, 15).mirror(false).addBox(-4.5F, -2F, -15F, 9F, 4F, 16F),
                PartPose.offsetAndRotation(0F, 3F, -2F, 0.0F, 0.0F, 0.0F));
        part6.addOrReplaceChild("tooth1", CubeListBuilder.create()
                .texOffs(95, 53).mirror(false).addBox(3.5F, -7F, -15F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(0F, -4F, 2F, 0.4F, 0F, 0.1487144F));
        part6.addOrReplaceChild("tooth2", CubeListBuilder.create()
                .texOffs(101, 53).mirror(false).addBox(-4.5F, -7F, -15F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(0F, -4F, 2F, 0.4F, 0F, -0.1487195F));
        part6.addOrReplaceChild("tooth3", CubeListBuilder.create()
                .texOffs(107, 53).mirror(false).addBox(2.5F, -2F, -14F, 1F, 1F, 1F),
                PartPose.offsetAndRotation(0F, -4F, 2F, 0.2230717F, -0.0743572F, 0.1487144F));
        part6.addOrReplaceChild("tooth4", CubeListBuilder.create()
                .texOffs(112, 53).mirror(false).addBox(-3.5F, -2F, -14F, 1F, 1F, 1F),
                PartPose.offsetAndRotation(0F, -4F, 2F, 0.2230717F, 0.074351F, -0.1487195F));
        part6.addOrReplaceChild("tooth5", CubeListBuilder.create()
                .texOffs(118, 53).mirror(false).addBox(3.5F, -2F, -11F, 1F, 1F, 1F),
                PartPose.offsetAndRotation(0F, -4F, 2F, 0.2602503F, 0F, 0.1487144F));
        part6.addOrReplaceChild("tooth6", CubeListBuilder.create()
                .texOffs(123, 53).mirror(false).addBox(-4.5F, -2F, -11F, 1F, 1F, 1F),
                PartPose.offsetAndRotation(0F, -4F, 2F, 0.2602503F, 0F, -0.1487195F));
        var part13 = part0.addOrReplaceChild("lumbarVertebrae", CubeListBuilder.create()
                .texOffs(20, 58).mirror(false).addBox(-4F, -4F, 0F, 8F, 8F, 6F),
                PartPose.offsetAndRotation(0F, 4F, 21.75F, -0.0371786F, 0F, 0F));
        var part14 = part13.addOrReplaceChild("tailFirst", CubeListBuilder.create()
                .texOffs(0, 74).mirror(false).addBox(-3F, -3.5F, 0F, 6F, 7F, 7F),
                PartPose.offsetAndRotation(0F, -0.5F, 5.75F, -0.0371786F, 0F, 0F));
        var part15 = part14.addOrReplaceChild("tailSecond", CubeListBuilder.create()
                .texOffs(0, 90).mirror(false).addBox(-2F, -2.5F, 0F, 4F, 5F, 8F),
                PartPose.offsetAndRotation(0F, -0.25F, 6.75F, -0.0743572F, 0F, 0F));
        var part16 = part15.addOrReplaceChild("tailThird", CubeListBuilder.create()
                .texOffs(0, 105).mirror(false).addBox(-1.5F, -2F, 0F, 3F, 4F, 9F),
                PartPose.offsetAndRotation(0F, -0.1F, 7.75F, 0F, 0F, 0F));
        part16.addOrReplaceChild("tailFin1", CubeListBuilder.create()
                .texOffs(28, 74).mirror(false).addBox(-0.5F, -9F, -4F, 1F, 9F, 4F),
                PartPose.offsetAndRotation(0F, 1F, 9.5F, -0.7807509F, 0F, 0F));
        part16.addOrReplaceChild("tailFin2", CubeListBuilder.create()
                .texOffs(40, 74).mirror(false).addBox(-0.5F, 0F, 0F, 1F, 7F, 3F),
                PartPose.offsetAndRotation(0F, 2F, 6F, 0.6320364F, 0F, 0F));
        part16.addOrReplaceChild("tailFin3", CubeListBuilder.create()
                .texOffs(49, 74).mirror(false).addBox(-0.5F, 0F, 0F, 1F, 4F, 2F),
                PartPose.offsetAndRotation(0F, 2F, 1F, 0.4461433F, 0F, 0F));
        var part20 = part0.addOrReplaceChild("forefinLeftProximal", CubeListBuilder.create()
                .texOffs(155, 0).mirror(false).addBox(0F, 0F, -1F, 5F, 2F, 3F),
                PartPose.offsetAndRotation(4F, 7F, 3F, -0.2602503F, 0.2230717F, 0.4461433F));
        part20.addOrReplaceChild("forefinLeftDistal", CubeListBuilder.create()
                .texOffs(155, 7).mirror(false).addBox(-1F, 0.5F, -1F, 5F, 1F, 8F)
                .texOffs(155, 30).mirror(false).addBox(2.5F, 0.3F, 6F, 1F, 1F, 2F)
                .texOffs(170, 30).mirror(false).addBox(0.5F, 0.3F, 6.5F, 1F, 1F, 1F),
                PartPose.offsetAndRotation(3F, 0F, 0F, 0F, 0.2F, 0F));
        var part21 = part0.addOrReplaceChild("forefinRightProximal", CubeListBuilder.create()
                .texOffs(172, 0).mirror(false).addBox(0F, 0F, -2F, 5F, 2F, 3F),
                PartPose.offsetAndRotation(-4F, 7F, 3F, 0.260246F, 2.918522F, -0.4461411F));
        part21.addOrReplaceChild("forefinRightDistal", CubeListBuilder.create()
                .texOffs(182, 7).mirror(false).addBox(-4F, 0.5F, -1F, 5F, 1F, 8F)
                .texOffs(162, 30).mirror(false).addBox(-3.5F, 0.3F, 6F, 1F, 1F, 2F)
                .texOffs(176, 30).mirror(false).addBox(-1.5F, 0.3F, 6.5F, 1F, 1F, 1F),
                PartPose.offsetAndRotation(3F, 0F, 0F, 0F, 2.9415927F, 0F));
        part0.addOrReplaceChild("hindfinLeft", CubeListBuilder.create()
                .texOffs(155, 18).mirror(false).addBox(0F, -1F, -0.5F, 4F, 1F, 8F),
                PartPose.offsetAndRotation(4F, 9F, 16F, -0.260246F, 0.4461411F, 0.4461411F));
        part0.addOrReplaceChild("hindfinRight", CubeListBuilder.create()
                .texOffs(181, 18).mirror(false).addBox(-4F, -1F, -0.5F, 4F, 1F, 8F),
                PartPose.offsetAndRotation(-4F, 9F, 16F, -0.260246F, -0.4461411F, -0.4461411F));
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
