package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelTarBeast<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelTarBeast(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part15 = root.addOrReplaceChild("waistJoint", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 0F, 0F),
                PartPose.offsetAndRotation(0.0F, 8.5F, 2.0F, 0.0F, 0.0F, 0.0F));
        var part0 = part15.addOrReplaceChild("waist", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-3.68F, -0.6577650255681116F, -1.948538362944113F, 8F, 5F, 8F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.5009094953223726F, 0.0F, -0.091106186954104F));
        var part3 = part0.addOrReplaceChild("body_base", CubeListBuilder.create()
                .texOffs(0, 15).mirror(false).addBox(-5.0F, -10.0F, -8.0F, 10F, 10F, 8F),
                PartPose.offsetAndRotation(0.31843071366249476F, -0.6561618304569734F, 6.0595423534164485F, 0.36425021489121656F, 0.0F, 0.0F));
        var part2 = part3.addOrReplaceChild("chestpiece_invisible", CubeListBuilder.create()
                .texOffs(150, 0).mirror(false).addBox(-6.0F, -6.0F, -4.0F, 12F, 7F, 5F),
                PartPose.offsetAndRotation(0.0F, -8.0F, -0.5F, 0.0F, 0.0F, 0.0F));
        var part4 = part2.addOrReplaceChild("chestpiece_right", CubeListBuilder.create()
                .texOffs(40, 34).mirror(false).addBox(-6.0F, -7.01F, 0.0F, 6F, 8F, 9F),
                PartPose.offsetAndRotation(0.07999999999999996F, -2.0999999999999996F, -8.110000000000001F, -0.36425021489121645F, 0.045553093477051984F, 0.0F));
        var part7 = part4.addOrReplaceChild("shoulder_right", CubeListBuilder.create()
                .texOffs(40, 52).mirror(false).addBox(-3.0F, -1.0F, -3.5F, 5F, 8F, 7F),
                PartPose.offsetAndRotation(-6.0F, -5.0F, 5.0F, -0.27314402793711257F, 0.045553093477052F, 0.22759093446006054F));
        var part11 = part7.addOrReplaceChild("armright_1", CubeListBuilder.create()
                .texOffs(40, 68).mirror(false).addBox(-1.5F, 0.0F, -2.5F, 4F, 8F, 5F),
                PartPose.offsetAndRotation(-1.0F, 6.0F, 0.0F, -0.091106186954104F, -0.045553093477052F, 0.0F));
        part11.addOrReplaceChild("armright_2", CubeListBuilder.create()
                .texOffs(40, 82).mirror(false).addBox(-2.0F, 0.0F, -3.5F, 5F, 13F, 7F),
                PartPose.offsetAndRotation(0.0F, 7.0F, 0.0F, -0.136659280431156F, 0.0F, -0.136659280431156F));
        var part9 = part2.addOrReplaceChild("chestpiece_left", CubeListBuilder.create()
                .texOffs(0, 34).mirror(false).addBox(0.0F, -7.0F, 0.0F, 7F, 8F, 9F),
                PartPose.offsetAndRotation(0.07999999999999996F, -2.0999999999999996F, -8.110000000000001F, -0.3651228795172137F, -0.08220500776893293F, 0.04869468613064177F));
        var part23 = part9.addOrReplaceChild("shoulder_left", CubeListBuilder.create()
                .texOffs(0, 52).mirror(true).addBox(-2.0F, -1.0F, -3.0F, 5F, 6F, 6F),
                PartPose.offsetAndRotation(7.0F, -5.0F, 5.5F, -0.31869712141416456F, -0.091106186954104F, -0.091106186954104F));
        var part6 = part23.addOrReplaceChild("armleft_1", CubeListBuilder.create()
                .texOffs(0, 65).mirror(false).addBox(-1.5F, 0.0F, -2.5F, 4F, 7F, 5F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, -0.045553093477052F, 0.0F, 0.045553093477052F));
        part6.addOrReplaceChild("armleft_2", CubeListBuilder.create()
                .texOffs(0, 78).mirror(false).addBox(-2.0F, -1.0F, -3.0F, 5F, 10F, 6F),
                PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, -0.5009094953223726F, 0.0F, 0.0F));
        var part24 = part2.addOrReplaceChild("neckJoint", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 0F, 0F),
                PartPose.offsetAndRotation(0.08F, -6.1F, -0.11F, -0.863065315111196F, 0.06928957130417489F, 0.059166661642607775F));
        var part19 = part24.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(120, 0).mirror(false).addBox(-3.0F, -5.0F, -4.0F, 6F, 6F, 5F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.1362093431334666F, 0.0F, 0.0F));
        var part16 = part19.addOrReplaceChild("headJoint", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(0.0F, 0.0F, 0.0F, 1F, 1F, 1F),
                PartPose.offsetAndRotation(0.0F, -5.0F, -1.0F, -1.1362093430483085F, 0.0F, 0.0F));
        var part14 = part16.addOrReplaceChild("headbase", CubeListBuilder.create()
                .texOffs(120, 12).mirror(false).addBox(-4.0F, -2.9F, -7.0F, 8F, 6F, 8F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part1 = part14.addOrReplaceChild("headconnection", CubeListBuilder.create()
                .texOffs(120, 27).mirror(false).addBox(-4.0F, 0.0F, -2.0F, 8F, 3F, 3F),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part17 = part1.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(120, 34).mirror(false).addBox(-3.5F, 0.0F, -5.0F, 7F, 3F, 5F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, 0.7740535232594852F, 0.0F, 0.0F));
        part17.addOrReplaceChild("drippingtar1_keepstraight", CubeListBuilder.create()
                .texOffs(120, 43).mirror(false).addBox(-3.0F, -2.7F, 0.01F, 6F, 7F, 7F),
                PartPose.offsetAndRotation(0.0F, 3.0F, -5.0F, -0.7740535232594852F, 0.0F, 0.0F));
        var part5 = part14.addOrReplaceChild("nose1", CubeListBuilder.create()
                .texOffs(120, 58).mirror(false).addBox(-1.0F, -6.0F, -1.0F, 2F, 6F, 4F),
                PartPose.offsetAndRotation(0.0F, 2.5F, -7.0F, 0.091106186954104F, 0.0F, 0.0F));
        part5.addOrReplaceChild("nosecrane", CubeListBuilder.create()
                .texOffs(133, 58).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 2F, 4F, 7F),
                PartPose.offsetAndRotation(0.0F, -6.0F, 3.0F, -0.136659280431156F, 0.0F, 0.0F));
        part14.addOrReplaceChild("teeth_keepstraight", CubeListBuilder.create()
                .texOffs(120, 70).mirror(false).addBox(-4.01F, 0.0F, 0.0F, 8F, 2F, 5F),
                PartPose.offsetAndRotation(0.0F, 3.0F, -7.0F, 0.0F, 0.0F, 0.0F));
        part0.addOrReplaceChild("drippingtar2_keepstraight", CubeListBuilder.create()
                .texOffs(33, 0).mirror(false).addBox(-3.5F, 0.0F, -5.0F, 7F, 7F, 5F),
                PartPose.offsetAndRotation(0.31843071366249476F, 3.843838169543026F, 5.5595423534164485F, -0.4991641660703782F, 0.04363323129985824F, 0.07993607974134029F));
        var part8 = part15.addOrReplaceChild("legleft1", CubeListBuilder.create()
                .texOffs(70, 0).mirror(false).addBox(-2.9F, -1.5F, -2.0F, 4F, 7F, 4F),
                PartPose.offsetAndRotation(4.521076710712751F, 2.0212720258526318F, 2.535163171244812F, -0.08917911277878962F, -0.07988788478262537F, -0.1349508555944485F));
        part8.addOrReplaceChild("legleft2", CubeListBuilder.create()
                .texOffs(70, 12).mirror(false).addBox(-3.5F, -0.5F, -2.5F, 5F, 9F, 5F),
                PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.091106186954104F, -0.045553093477052F, 0.136659280431156F));
        var part12 = part15.addOrReplaceChild("legright1", CubeListBuilder.create()
                .texOffs(95, 0).mirror(false).addBox(-1.0F, -1.5F, -2.0F, 4F, 7F, 4F),
                PartPose.offsetAndRotation(-3.4856463673423184F, 2.312359468842203F, 2.2950514225232173F, -0.3732619332147009F, -0.006773398892451963F, 0.11212011236447327F));
        part12.addOrReplaceChild("legright2", CubeListBuilder.create()
                .texOffs(95, 12).mirror(false).addBox(-1.5F, -0.5F, -2.5F, 5F, 9F, 5F),
                PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.36425021489121656F, 0.045553093477052F, -0.091106186954104F));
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
