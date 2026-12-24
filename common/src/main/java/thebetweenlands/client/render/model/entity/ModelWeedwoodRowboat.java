package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelWeedwoodRowboat<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelWeedwoodRowboat(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part2 = root.addOrReplaceChild("hullGunwaleRight", CubeListBuilder.create()
                .texOffs(49, 59).mirror(false).addBox(0.0F, -6.0F, -11.0F, 2F, 6F, 22F),
                PartPose.offsetAndRotation(8.0F, -8.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part32 = part2.addOrReplaceChild("oarlockLeft", CubeListBuilder.create()
                .texOffs(200, 0).mirror(false).addBox(0.0F, -3.0F, 0.0F, 2F, 3F, 4F),
                PartPose.offsetAndRotation(0.0F, -6.0F, -5.0F, 0.0F, 0.0F, 0.0F));
        var part26 = part32.addOrReplaceChild("oarLoomLeft", CubeListBuilder.create()
                .texOffs(200, 8).mirror(false).addBox(-1.0F, -8.0F, -1.0F, 2F, 35F, 2F),
                PartPose.offsetAndRotation(1.0F, -1.0F, 2.0F, 0.31869712141416456F, 0.0F, -1.0016444577195458F));
        part26.addOrReplaceChild("oarBladeLeft", CubeListBuilder.create()
                .texOffs(200, 46).mirror(false).addBox(-3.0F, 0.0F, -0.5F, 6F, 12F, 1F),
                PartPose.offsetAndRotation(0.0F, 25.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part6 = root.addOrReplaceChild("hullGunwaleLeft", CubeListBuilder.create()
                .texOffs(49, 25).mirror(false).addBox(-2.0F, -6.0F, -11.0F, 2F, 6F, 22F),
                PartPose.offsetAndRotation(-8.0F, -8.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part35 = part6.addOrReplaceChild("oarlockRight", CubeListBuilder.create()
                .texOffs(180, 0).mirror(false).addBox(-2.0F, -3.0F, 0.0F, 2F, 3F, 4F),
                PartPose.offsetAndRotation(0.0F, -6.0F, -5.0F, 0.0F, 0.0F, 0.0F));
        var part33 = part35.addOrReplaceChild("oarLoomRight", CubeListBuilder.create()
                .texOffs(180, 8).mirror(false).addBox(-1.0F, -8.0F, -1.0F, 2F, 35F, 2F),
                PartPose.offsetAndRotation(-1.0F, -1.0F, 2.0F, 0.31869712141416456F, 0.0F, 1.0016444577195458F));
        part33.addOrReplaceChild("oarBladeRight", CubeListBuilder.create()
                .texOffs(180, 46).mirror(false).addBox(-3.0F, 0.0F, -0.5F, 6F, 12F, 1F),
                PartPose.offsetAndRotation(0.0F, 25.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part12 = root.addOrReplaceChild("hullStern", CubeListBuilder.create()
                .texOffs(140, 0).mirror(false).addBox(-4.0F, -2.0F, -4.0F, 8F, 2F, 6F),
                PartPose.offsetAndRotation(0.0F, -2.0F, -11.0F, -0.045553093477052F, 0.0F, 0.0F));
        part12.addOrReplaceChild("piece3rb", CubeListBuilder.create()
                .texOffs(157, 27).mirror(false).addBox(-2.0F, -6.0F, -2.0F, 2F, 6F, 6F),
                PartPose.offsetAndRotation(-6.0F, -8.0F, -2.0F, 0.0F, 0.0F, 0.0F));
        part12.addOrReplaceChild("piece3l", CubeListBuilder.create()
                .texOffs(140, 9).mirror(false).addBox(0.0F, -8.0F, -2.0F, 2F, 10F, 6F),
                PartPose.offsetAndRotation(4.0F, -2.0F, -2.0F, 0.0F, 0.0F, 0.0F));
        part12.addOrReplaceChild("piece3r", CubeListBuilder.create()
                .texOffs(157, 9).mirror(false).addBox(-2.0F, -8.0F, -2.0F, 2F, 10F, 6F),
                PartPose.offsetAndRotation(-4.0F, -2.0F, -2.0F, 0.0F, 0.0F, 0.0F));
        part12.addOrReplaceChild("piece3front", CubeListBuilder.create()
                .texOffs(140, 40).mirror(false).addBox(-6.0F, -8.0F, -2.0F, 12F, 8F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -4.0F, 0.0F, 0.0F, 0.0F));
        part12.addOrReplaceChild("piece3frontb", CubeListBuilder.create()
                .texOffs(140, 51).mirror(false).addBox(-8.0F, -6.0F, -2.0F, 16F, 6F, 2F),
                PartPose.offsetAndRotation(0.0F, -8.0F, -4.0F, 0.0F, 0.0F, 0.0F));
        part12.addOrReplaceChild("piece3lb", CubeListBuilder.create()
                .texOffs(140, 27).mirror(false).addBox(0.0F, -6.0F, -2.0F, 2F, 6F, 6F),
                PartPose.offsetAndRotation(6.0F, -8.0F, -2.0F, 0.0F, 0.0F, 0.0F));
        root.addOrReplaceChild("hullBottomLeft", CubeListBuilder.create()
                .texOffs(0, 25).mirror(false).addBox(-2.0F, -8.0F, -11.0F, 2F, 10F, 22F),
                PartPose.offsetAndRotation(-6.0F, -2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part15 = root.addOrReplaceChild("hullBottom", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-6.0F, -2.0F, -11.0F, 12F, 2F, 22F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part15.addOrReplaceChild("seat", CubeListBuilder.create()
                .texOffs(100, 60).mirror(false).addBox(-6F, 0F, 0F, 12F, 2F, 5F),
                PartPose.offsetAndRotation(0F, -10F, 2F, 0.0F, 0.0F, 0.0F));
        var part16 = root.addOrReplaceChild("keel", CubeListBuilder.create()
                .texOffs(0, 92).mirror(false).addBox(-2.0F, -4.0F, -11.0F, 4F, 2F, 22F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part3 = part16.addOrReplaceChild("fillupback1", CubeListBuilder.create()
                .texOffs(0, 92).mirror(false).addBox(-2.0F, -4.0F, 0.0F, 4F, 4F, 6F, new CubeDeformation(-0.1F)),
                PartPose.offsetAndRotation(0.0F, -2.0F, 11.0F, 0.40980330836826856F, 0.0F, 0.0F));
        var part11 = part3.addOrReplaceChild("backrim1", CubeListBuilder.create()
                .texOffs(55, 92).mirror(false).addBox(-2.0F, -16.0F, -1.0F, 4F, 16F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 6.0F, -0.36425021489121656F, 0.0F, 0.0F));
        var part31 = part11.addOrReplaceChild("backrim2", CubeListBuilder.create()
                .texOffs(70, 92).mirror(false).addBox(-2.0F, -4.0F, -1.0F, 4F, 4F, 11F),
                PartPose.offsetAndRotation(0.0F, -16.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part9 = part31.addOrReplaceChild("backrimdetail", CubeListBuilder.create()
                .texOffs(55, 113).mirror(false).addBox(-2.0F, 0.0F, 0.0F, 4F, 4F, 3F),
                PartPose.offsetAndRotation(0.0F, 10.0F, 2.0F, 0.0F, 0.0F, 0.0F));
        part9.addOrReplaceChild("backrimdetail2", CubeListBuilder.create()
                .texOffs(70, 110).mirror(false).addBox(-2.0F, -10.0F, 0.0F, 4F, 12F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.0F, 0.0F, 0.0F));
        part9.addOrReplaceChild("backrimdetail3", CubeListBuilder.create()
                .texOffs(55, 121).mirror(false).addBox(-2.0F, -4.0F, 0.0F, 4F, 4F, 3F),
                PartPose.offsetAndRotation(0.0F, -3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part31.addOrReplaceChild("lanternMount", CubeListBuilder.create()
                .texOffs(218, 0).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 2F, 4F, 2F),
                PartPose.offsetAndRotation(0.0F, -3.0F, 10.0F, 0.0F, 0.0F, 0.0F));
        var part18 = part16.addOrReplaceChild("fillupfront1", CubeListBuilder.create()
                .texOffs(0, 103).mirror(false).addBox(-2.0F, -4.0F, -6.0F, 4F, 4F, 6F, new CubeDeformation(-0.1F)),
                PartPose.offsetAndRotation(0.0F, -2.0F, -11.0F, -0.40980330836826856F, 0.0F, 0.0F));
        var part21 = part18.addOrReplaceChild("frontrim1", CubeListBuilder.create()
                .texOffs(105, 92).mirror(false).addBox(-2.0F, -16.0F, -2.0F, 4F, 16F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -6.0F, 0.36425021489121656F, 0.0F, 0.0F));
        var part22 = part21.addOrReplaceChild("frontrim2", CubeListBuilder.create()
                .texOffs(120, 92).mirror(false).addBox(-2.0F, -4.0F, -7.0F, 4F, 4F, 8F),
                PartPose.offsetAndRotation(0.0F, -16.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part22.addOrReplaceChild("frontrimdetail1", CubeListBuilder.create()
                .texOffs(105, 113).mirror(false).addBox(-2.0F, 0.0F, -2.0F, 4F, 4F, 2F),
                PartPose.offsetAndRotation(0.0F, 2.0F, -2.0F, 0.0F, 0.0F, 0.0F));
        root.addOrReplaceChild("hullBottomRight", CubeListBuilder.create()
                .texOffs(0, 59).mirror(false).addBox(0.0F, -8.0F, -11.0F, 2F, 10F, 22F),
                PartPose.offsetAndRotation(6.0F, -2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part34 = root.addOrReplaceChild("hullBow", CubeListBuilder.create()
                .texOffs(100, 0).mirror(false).addBox(-4.0F, -2.0F, -2.0F, 8F, 2F, 6F),
                PartPose.offsetAndRotation(0.0F, -2.0F, 11.0F, 0.045553093477052F, 0.0F, 0.0F));
        part34.addOrReplaceChild("piece2rb", CubeListBuilder.create()
                .texOffs(100, 27).mirror(false).addBox(-2.0F, -6.0F, -2.0F, 2F, 6F, 6F),
                PartPose.offsetAndRotation(-6.0F, -8.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part34.addOrReplaceChild("piece2back", CubeListBuilder.create()
                .texOffs(100, 40).mirror(false).addBox(-6.0F, -8.0F, 0.0F, 12F, 8F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.0F, 0.0F, 0.0F));
        part34.addOrReplaceChild("piece2r", CubeListBuilder.create()
                .texOffs(100, 9).mirror(false).addBox(-2.0F, -8.0F, -2.0F, 2F, 10F, 6F),
                PartPose.offsetAndRotation(-4.0F, -2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part34.addOrReplaceChild("piece2l", CubeListBuilder.create()
                .texOffs(117, 9).mirror(false).addBox(0.0F, -8.0F, -2.0F, 2F, 10F, 6F),
                PartPose.offsetAndRotation(4.0F, -2.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part34.addOrReplaceChild("piece2lb", CubeListBuilder.create()
                .texOffs(117, 27).mirror(false).addBox(0.0F, -6.0F, -2.0F, 2F, 6F, 6F),
                PartPose.offsetAndRotation(6.0F, -8.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part34.addOrReplaceChild("piece2backb", CubeListBuilder.create()
                .texOffs(100, 51).mirror(false).addBox(-8.0F, -6.0F, 0.0F, 16F, 6F, 2F),
                PartPose.offsetAndRotation(0.0F, -8.0F, 4.0F, 0.0F, 0.0F, 0.0F));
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
