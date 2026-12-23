package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelDreadfulMummy<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelDreadfulMummy(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part15 = root.addOrReplaceChild("shoulders", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 0F, 0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.5F, 0.0F, 0.0F, 0.0F));
        var part5 = part15.addOrReplaceChild("aestheticleg1", CubeListBuilder.create()
                .texOffs(91, 0).mirror(false).addBox(-1.0F, 0.0F, -1.0F, 2F, 6F, 2F),
                PartPose.offsetAndRotation(-1.0F, -0.5F, 1.5F, 0.5009094953223726F, 1.2747884856566583F, 3.141592653589793F));
        var part34 = part5.addOrReplaceChild("aestheticleg1a", CubeListBuilder.create()
                .texOffs(91, 9).mirror(false).addBox(-1.01F, 0.0F, 0.0F, 2F, 8F, 2F),
                PartPose.offsetAndRotation(0.0F, 6.0F, -1.0F, 1.0016444577195458F, 0.0F, 0.0F));
        part34.addOrReplaceChild("aestheticleg1b", CubeListBuilder.create()
                .texOffs(91, 20).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 2F, 8F, 2F),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 1.0927506446736497F, 0.0F, 0.0F));
        var part7 = part15.addOrReplaceChild("frontLeftArmJoint", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 0F, 0F),
                PartPose.offsetAndRotation(2.0F, -2.0F, -2.0F, 0.0F, 0.0F, 0.0F));
        var part4 = part7.addOrReplaceChild("spiderleg1", CubeListBuilder.create()
                .texOffs(60, 0).mirror(false).addBox(-1.5F, 0.0F, -1.0F, 3F, 10F, 3F),
                PartPose.offsetAndRotation(-0.5F, 1.0F, 0.5F, -2.41309222380736F, -1.2747884856566583F, 0.0F));
        var part17 = part4.addOrReplaceChild("spiderleg1a", CubeListBuilder.create()
                .texOffs(73, 0).mirror(false).addBox(-1.01F, 0.0F, -1.0F, 2F, 18F, 2F),
                PartPose.offsetAndRotation(0.0F, 10.0F, 0.0F, 1.8212510744560826F, 0.0F, 0.0F));
        part17.addOrReplaceChild("spiderleg1b", CubeListBuilder.create()
                .texOffs(82, 0).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 2F, 18F, 2F),
                PartPose.offsetAndRotation(0.0F, 18.0F, -1.0F, 0.6373942428283291F, 0.0F, 0.0F));
        var part10 = part15.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(100, 0).mirror(false).addBox(-1.5F, -3.5F, -2.0F, 3F, 4F, 3F),
                PartPose.offsetAndRotation(0.37784292855481877F, -1.635799711236193F, -3.8335259815816247F, 1.684591794024927F, 0.0F, 0.091106186954104F));
        var part6 = part10.addOrReplaceChild("head1", CubeListBuilder.create()
                .texOffs(90, 49).mirror(false).addBox(-4.07F, -4.1F, -8.09F, 8F, 5F, 9F),
                PartPose.offsetAndRotation(-0.09F, -2.89F, 0.88F, -1.593485607070823F, -0.18203784098300857F, 0.0F));
        var part19 = part6.addOrReplaceChild("head2", CubeListBuilder.create()
                .texOffs(100, 8).mirror(false).addBox(-3.5F, 0.0F, -2.0F, 7F, 3F, 3F),
                PartPose.offsetAndRotation(-0.07F, 0.9F, -1.09F, -0.091106186954104F, 0.0F, 0.0F));
        var part25 = part19.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(100, 15).mirror(false).addBox(-3.0F, 0.0F, -6.0F, 6F, 2F, 7F),
                PartPose.offsetAndRotation(0.0F, 2.0000000000000004F, -2.0F, 1.138303738150702F, 0.0F, 0.0F));
        part25.addOrReplaceChild("teeth_lower", CubeListBuilder.create()
                .texOffs(100, 25).mirror(false).addBox(-2.5F, -1.0F, -5.0F, 5F, 1F, 5F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -0.7F, 0.0F, 0.0F, 0.0F));
        part6.addOrReplaceChild("teeth_upper", CubeListBuilder.create()
                .texOffs(100, 32).mirror(false).addBox(-3.0F, 0.0F, -5.0F, 6F, 1F, 5F),
                PartPose.offsetAndRotation(-0.06908394214624095F, 0.9027403801674749F, -2.7864102424740955F, 0.0F, 0.0F, 0.0F));
        var part30 = part6.addOrReplaceChild("tongue1", CubeListBuilder.create()
                .texOffs(100, 39).mirror(false).addBox(-1.5F, -1.0F, -2.0F, 3F, 1F, 3F),
                PartPose.offsetAndRotation(-0.06908394214624095F, 3.402740380167474F, -3.086410242474096F, 0.27314402793711257F, 0.091106186954104F, 0.091106186954104F));
        var part29 = part30.addOrReplaceChild("tongue2", CubeListBuilder.create()
                .texOffs(113, 39).mirror(false).addBox(-1.51F, 0.0F, -3.0F, 3F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, -1.0F, -2.0F, 0.5462880558742251F, 0.0F, 0.0F));
        var part9 = part29.addOrReplaceChild("tongue3", CubeListBuilder.create()
                .texOffs(100, 44).mirror(false).addBox(-1.5F, 0.0F, -3.0F, 3F, 1F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, 0.4553564018453205F, 0.0F, 0.0F));
        var part21 = part9.addOrReplaceChild("tongue4", CubeListBuilder.create()
                .texOffs(113, 44).mirror(false).addBox(-1.51F, -1.0F, -2.0F, 3F, 1F, 2F),
                PartPose.offsetAndRotation(0.0F, 1.0F, -3.0F, -0.31869712141416456F, 0.0F, 0.0F));
        part21.addOrReplaceChild("tongue5", CubeListBuilder.create()
                .texOffs(116, 48).mirror(false).addBox(-1.0F, -1.0F, -2.0F, 2F, 1F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, -0.36425021489121656F, 0.0F, 0.0F));
        var part12 = part15.addOrReplaceChild("shoulderright", CubeListBuilder.create()
                .texOffs(0, 17).mirror(false).addBox(-4.8F, -5.0F, -3.0F, 5F, 6F, 7F),
                PartPose.offsetAndRotation(0.0F, 2.5000000000000004F, -0.49999999999999867F, 1.1848398752279146F, 0.026542406431980956F, 0.17827053243801907F));
        part12.addOrReplaceChild("armright1", CubeListBuilder.create()
                .texOffs(45, 43).mirror(false).addBox(-2.0F, -1.0F, -1.5F, 2F, 8F, 2F),
                PartPose.offsetAndRotation(-4.1825438415682195F, -2.157008565237252F, 1.6478898909504247F, -1.1828318858978228F, 0.13591518556824927F, 0.01249444302571553F));
        var part16 = part15.addOrReplaceChild("frontRightArmJoint", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 0F, 0F),
                PartPose.offsetAndRotation(-1.5F, -2.0F, -1.5F, 0.0F, 0.0F, 0.0F));
        var part14 = part16.addOrReplaceChild("spiderleg2", CubeListBuilder.create()
                .texOffs(60, 21).mirror(false).addBox(-1.5F, 0.0F, -1.0F, 3F, 8F, 3F),
                PartPose.offsetAndRotation(0.5F, 1.0F, 0.5F, -2.367539130330308F, 1.0471975511965976F, 0.0F));
        var part27 = part14.addOrReplaceChild("spiderleg2a", CubeListBuilder.create()
                .texOffs(73, 21).mirror(false).addBox(-1.01F, 0.0F, -1.0F, 2F, 16F, 2F),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 1.8212510744560826F, 0.0F, 0.0F));
        part27.addOrReplaceChild("spiderleg2b", CubeListBuilder.create()
                .texOffs(82, 21).mirror(false).addBox(-1.0F, 0.0F, 0.0F, 2F, 18F, 2F),
                PartPose.offsetAndRotation(0.0F, 16.0F, -1.0F, 0.6373942428283291F, 0.0F, 0.0F));
        var part20 = part15.addOrReplaceChild("aestheticleg2", CubeListBuilder.create()
                .texOffs(91, 31).mirror(false).addBox(-1.0F, 0.0F, -1.0F, 2F, 6F, 2F),
                PartPose.offsetAndRotation(1.0F, -1.0F, 0.0F, 0.36425021489121717F, -1.3203415791337105F, 3.141592653589793F));
        part20.addOrReplaceChild("aestheticleg2a", CubeListBuilder.create()
                .texOffs(91, 40).mirror(false).addBox(-1.01F, 0.0F, 0.0F, 2F, 6F, 2F),
                PartPose.offsetAndRotation(0.0F, 6.0F, -1.0F, 0.6373942428283291F, 0.0F, 0.0F));
        var part28 = part15.addOrReplaceChild("body_base", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-3.82F, -0.3765086368562779F, -4.4017040068619995F, 8F, 10F, 6F),
                PartPose.offsetAndRotation(0.002791314540518036F, 0.4909944110609308F, 0.5047597093941052F, 1.2747884856566583F, 0.0F, 0.091106186954104F));
        var part8 = part28.addOrReplaceChild("sexybutt", CubeListBuilder.create()
                .texOffs(0, 31).mirror(false).addBox(-4.32098020390357F, -0.5830789771757708F, -4.077009625879022F, 9F, 5F, 6F),
                PartPose.offsetAndRotation(-0.0035067239080670137F, 8.998236163378392F, -0.005657502465559849F, -0.5462880558742249F, 0.0F, 0.0F));
        part8.addOrReplaceChild("legleft1", CubeListBuilder.create()
                .texOffs(18, 43).mirror(false).addBox(-1.0F, -1.0F, -1.0F, 2F, 6F, 2F),
                PartPose.offsetAndRotation(3.1819604078071397F, 4.8204065100680396F, -1.072154330214967F, -0.6373942428283291F, -0.091106186954104F, -0.045553093477052F));
        var part11 = part8.addOrReplaceChild("legright1", CubeListBuilder.create()
                .texOffs(0, 43).mirror(false).addBox(-1.0F, -1.0F, -1.0F, 2F, 9F, 2F),
                PartPose.offsetAndRotation(-2.8180395921928603F, 4.8204065100680396F, -1.072154330214967F, -1.0016444577195458F, 0.18203784098300857F, 0.0F));
        part11.addOrReplaceChild("legright2", CubeListBuilder.create()
                .texOffs(9, 43).mirror(false).addBox(-0.01F, 0.0F, 0.0F, 2F, 10F, 2F),
                PartPose.offsetAndRotation(-1.0F, 8.0F, -1.0F, 0.36425021489121656F, 0.0F, 0.0F));
        var part31 = part15.addOrReplaceChild("shoulderleft", CubeListBuilder.create()
                .texOffs(25, 17).mirror(false).addBox(-0.2F, -5.0F, -3.0F, 5F, 6F, 7F),
                PartPose.offsetAndRotation(0.0F, 2.5000000000000004F, -0.49999999999999867F, 1.1848398752279146F, -0.026542406431980966F, 0.00394184147018885F));
        var part33 = part31.addOrReplaceChild("armleft1", CubeListBuilder.create()
                .texOffs(27, 43).mirror(false).addBox(0.0F, -1.0F, -1.5F, 2F, 10F, 2F),
                PartPose.offsetAndRotation(4.190142388244066F, -2.1605578702972807F, 1.6460954039271694F, -1.120634374244034F, 0.021097676907686946F, -0.2712049444367715F));
        part33.addOrReplaceChild("armleft2", CubeListBuilder.create()
                .texOffs(36, 43).mirror(false).addBox(0.0F, 0.0F, -1.51F, 2F, 8F, 2F),
                PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, -0.36425021489121656F, 0.0F, 0.0F));
        var part32 = part15.addOrReplaceChild("backLeftLegJoint", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 0F, 0F),
                PartPose.offsetAndRotation(2.0F, 0.0F, 1.5F, 0.0F, 0.0F, 0.0F));
        var part1 = part32.addOrReplaceChild("spiderleg3", CubeListBuilder.create()
                .texOffs(60, 42).mirror(false).addBox(-1.0F, 0.0F, -1.0F, 2F, 8F, 2F),
                PartPose.offsetAndRotation(-0.5F, 0.0F, 0.0F, 0.8651597102135892F, -1.2747884856566583F, 3.141592653589793F));
        var part18 = part1.addOrReplaceChild("spiderleg3a", CubeListBuilder.create()
                .texOffs(69, 42).mirror(false).addBox(-1.01F, 0.0F, -1.0F, 2F, 14F, 2F),
                PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 1.730144887501979F, 0.0F, 0.0F));
        part18.addOrReplaceChild("spiderleg3b", CubeListBuilder.create()
                .texOffs(78, 42).mirror(false).addBox(-0.9F, 0.0F, 0.0F, 2F, 18F, 2F),
                PartPose.offsetAndRotation(0.0F, 14.0F, -1.0F, 0.5462880558742251F, 0.0F, 0.0F));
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
