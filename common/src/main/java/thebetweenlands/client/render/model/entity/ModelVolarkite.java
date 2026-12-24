package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelVolarkite<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelVolarkite(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        root.addOrReplaceChild("midbar", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-10.0F, -1.0F, -1.0F, 20F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, -8.0F, -2.0F, 0.0F, 0.0F, 0.0F));
        var part24 = root.addOrReplaceChild("pad1", CubeListBuilder.create()
                .texOffs(0, 18).mirror(false).addBox(-15.0F, -1.0F, -15.0F, 30F, 1F, 15F),
                PartPose.offsetAndRotation(0.0F, -16.0F, 0.0F, 1.7453292519943296E-4F, 0.0F, 0.0F));
        var part5 = part24.addOrReplaceChild("pad1ar", CubeListBuilder.create()
                .texOffs(77, 50).mirror(false).addBox(0.0F, -1.0F, -13.0F, 2F, 1F, 13F),
                PartPose.offsetAndRotation(14.9F, 0.0F, 0.0F, 0.0F, 0.0F, 0.045553093477052F));
        part5.addOrReplaceChild("pad1ar2", CubeListBuilder.create()
                .texOffs(23, 65).mirror(false).addBox(0.0F, -1.0F, -9.0F, 2F, 1F, 9F),
                PartPose.offsetAndRotation(2.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part6 = part24.addOrReplaceChild("pad1al", CubeListBuilder.create()
                .texOffs(46, 50).mirror(false).addBox(-2.0F, -1.0F, -13.0F, 2F, 1F, 13F),
                PartPose.offsetAndRotation(-14.9F, 0.0F, 0.0F, 0.0F, 0.0F, -0.045553093477052F));
        part6.addOrReplaceChild("pad1al2", CubeListBuilder.create()
                .texOffs(0, 65).mirror(false).addBox(-2.0F, -1.0F, -9.0F, 2F, 1F, 9F),
                PartPose.offsetAndRotation(-2.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part7 = part24.addOrReplaceChild("pad1b", CubeListBuilder.create()
                .texOffs(0, 35).mirror(false).addBox(-15.0F, -1.0F, 0.0F, 30F, 1F, 9F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -0.1F, -0.045553093477052F, 0.0F, 0.0F));
        var part9 = part7.addOrReplaceChild("pad1bl", CubeListBuilder.create()
                .texOffs(0, 54).mirror(false).addBox(-2.0F, -1.0F, 0.0F, 2F, 1F, 9F),
                PartPose.offsetAndRotation(-14.9F, 0.0F, 0.0F, 0.0F, 0.0F, -0.045553093477052F));
        part9.addOrReplaceChild("pad1bl2", CubeListBuilder.create()
                .texOffs(46, 65).mirror(false).addBox(-2.0F, -1.0F, 0.0F, 2F, 1F, 9F),
                PartPose.offsetAndRotation(-2.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part12 = part7.addOrReplaceChild("pad1br", CubeListBuilder.create()
                .texOffs(23, 54).mirror(false).addBox(0.0F, -1.0F, 0.0F, 2F, 1F, 9F),
                PartPose.offsetAndRotation(14.9F, 0.0F, 0.0F, 0.0F, 0.0F, 0.045553093477052F));
        part12.addOrReplaceChild("pad1br2", CubeListBuilder.create()
                .texOffs(69, 65).mirror(false).addBox(0.0F, -1.0F, 0.0F, 2F, 1F, 9F),
                PartPose.offsetAndRotation(2.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part23 = part7.addOrReplaceChild("pad1dl", CubeListBuilder.create()
                .texOffs(37, 83).mirror(false).addBox(-14.0F, -1.0F, 0.0F, 14F, 1F, 4F),
                PartPose.offsetAndRotation(-1.0F, 0.0F, 8.9F, -0.045553093477052F, 0.0F, 0.0F));
        var part0 = part23.addOrReplaceChild("pad1el", CubeListBuilder.create()
                .texOffs(0, 90).mirror(false).addBox(-12.0F, -1.0F, 0.0F, 12F, 1F, 4F),
                PartPose.offsetAndRotation(-2.0F, 0.0F, 4.0F, 0.0F, 0.0F, 0.0F));
        var part20 = part0.addOrReplaceChild("pad1fl", CubeListBuilder.create()
                .texOffs(0, 96).mirror(false).addBox(-10.0F, -1.0F, 0.0F, 10F, 1F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 3.9F, -0.045553093477052F, 0.0F, 0.0F));
        var part10 = part20.addOrReplaceChild("pad1gl", CubeListBuilder.create()
                .texOffs(0, 100).mirror(false).addBox(-8.0F, -1.0F, 0.0F, 8F, 1F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.0F));
        part10.addOrReplaceChild("pad1hl", CubeListBuilder.create()
                .texOffs(0, 104).mirror(false).addBox(-4.0F, -1.0F, 0.0F, 4F, 1F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 1.9F, -0.045553093477052F, 0.0F, 0.0F));
        part23.addOrReplaceChild("pad1dl2", CubeListBuilder.create()
                .texOffs(0, 77).mirror(false).addBox(-2.0F, -1.0F, 0.0F, 2F, 1F, 4F),
                PartPose.offsetAndRotation(-13.9F, 0.0F, 0.0F, 0.0F, 0.0F, -0.045553093477052F));
        var part29 = part7.addOrReplaceChild("pad1dr", CubeListBuilder.create()
                .texOffs(0, 83).mirror(false).addBox(0.0F, -1.0F, 0.0F, 14F, 1F, 4F),
                PartPose.offsetAndRotation(1.0F, 0.0F, 8.9F, -0.045553093477052F, 0.0F, 0.0F));
        part29.addOrReplaceChild("pad1dr2", CubeListBuilder.create()
                .texOffs(13, 77).mirror(false).addBox(0.0F, -1.0F, 0.0F, 2F, 1F, 4F),
                PartPose.offsetAndRotation(13.9F, 0.0F, 0.0F, 0.0F, 0.0F, 0.045553093477052F));
        var part27 = part29.addOrReplaceChild("pad1er", CubeListBuilder.create()
                .texOffs(33, 90).mirror(false).addBox(0.0F, -1.0F, 0.0F, 12F, 1F, 4F),
                PartPose.offsetAndRotation(2.0F, 0.0F, 4.0F, 0.0F, 0.0F, 0.0F));
        var part15 = part27.addOrReplaceChild("pad1fr", CubeListBuilder.create()
                .texOffs(25, 96).mirror(false).addBox(0.0F, -1.0F, 0.0F, 10F, 1F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 3.9F, -0.045553093477052F, 0.0F, 0.0F));
        var part11 = part15.addOrReplaceChild("pad1gr", CubeListBuilder.create()
                .texOffs(21, 100).mirror(false).addBox(0.0F, -1.0F, 0.0F, 8F, 1F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.0F));
        part11.addOrReplaceChild("pad1hr", CubeListBuilder.create()
                .texOffs(13, 104).mirror(false).addBox(0.0F, -1.0F, 0.0F, 4F, 1F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 1.9F, -0.045553093477052F, 0.0F, 0.0F));
        var part22 = part24.addOrReplaceChild("beamleft1", CubeListBuilder.create()
                .texOffs(116, 0).mirror(false).addBox(-2.0F, 0.0F, 0.0F, 3F, 2F, 16F),
                PartPose.offsetAndRotation(12.0F, -0.0026179938646997414F, -14.999999771536935F, -1.773523393148154E-4F, -0.1785471797303198F, 0.0F));
        part22.addOrReplaceChild("beamleft2", CubeListBuilder.create()
                .texOffs(154, 22).mirror(false).addBox(0.0F, 0.0F, 0.0F, 3F, 2F, 19F),
                PartPose.offsetAndRotation(-2.0F, 0.0F, 16.0F, -0.045553093477052F, 0.1785471824790199F, 0.0F));
        part22.addOrReplaceChild("beamleft3", CubeListBuilder.create()
                .texOffs(154, 22).mirror(false).addBox(0.0F, 0.0F, -1.5F, 3F, 8F, 3F),
                PartPose.offsetAndRotation(-2.0F, 2.0F, 13.0F, 0.0F, 0.0F, -0.23055799418845094F));
        var part26 = part24.addOrReplaceChild("pad1a", CubeListBuilder.create()
                .texOffs(0, 46).mirror(false).addBox(-13.0F, -1.0F, -2.0F, 26F, 1F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -14.9F, 0.091106186954104F, 0.0F, 0.0F));
        part26.addOrReplaceChild("pad1c", CubeListBuilder.create()
                .texOffs(0, 50).mirror(false).addBox(-9.0F, -1.0F, -2.0F, 18F, 1F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, 0.0F, 0.0F, 0.0F));
        var part31 = part24.addOrReplaceChild("beamright1", CubeListBuilder.create()
                .texOffs(78, 0).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 3F, 2F, 16F),
                PartPose.offsetAndRotation(-12.0F, -0.0026179938646997414F, -14.999999771536935F, -1.773523393148154E-4F, 0.1785471797303198F, 0.0F));
        part31.addOrReplaceChild("midbeamfront", CubeListBuilder.create()
                .texOffs(0, 6).mirror(false).addBox(0.0F, 0.0F, 0.0F, 20F, 2F, 3F),
                PartPose.offsetAndRotation(2.02F, -0.01F, 0.0F, 0.0F, -0.1785471824790199F, 0.0F));
        part31.addOrReplaceChild("beamright2", CubeListBuilder.create()
                .texOffs(154, 0).mirror(false).addBox(-3.0F, 0.0F, 0.0F, 3F, 2F, 19F),
                PartPose.offsetAndRotation(2.0F, 0.0F, 16.0F, -0.045553093477052F, -0.1785471824790199F, 0.0F));
        part31.addOrReplaceChild("beamright3", CubeListBuilder.create()
                .texOffs(154, 0).mirror(false).addBox(-3.0F, 0.0F, -1.5F, 3F, 8F, 3F),
                PartPose.offsetAndRotation(2.0F, 2.0F, 13.0F, 0.0F, 0.0F, 0.23055799418845094F));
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
