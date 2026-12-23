package thebetweenlands.client.render.model.entity;

import java.util.Set;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.Entity;

public final class ModelDragonFly<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelDragonFly(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        root.addOrReplaceChild("jawleft", CubeListBuilder.create()
                .texOffs(30, 19).mirror(false).addBox(0.0F, 0.0F, -4.5F, 1F, 2F, 1F),
                PartPose.offsetAndRotation(0.0F, 18.0F, -9.0F, 0.22307169437408447F, 0.0F, -0.22307169437408447F));
        root.addOrReplaceChild("eyeleft", CubeListBuilder.create()
                .texOffs(30, 14).mirror(false).addBox(2.5F, -0.5F, -2.5F, 1F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 18.0F, -9.0F, 0.07436110079288481F, 0.3892394006252289F, -0.18589310348033902F));
        root.addOrReplaceChild("back", CubeListBuilder.create()
                .texOffs(0, 11).mirror(false).addBox(-1.5F, -1.5F, 0.0F, 3F, 3F, 2F),
                PartPose.offsetAndRotation(0.0F, 18.200000762939453F, -3.0F, -0.03717859834432601F, 0.0F, 0.0F));
        root.addOrReplaceChild("head2", CubeListBuilder.create()
                .texOffs(30, 8).mirror(false).addBox(-1.5F, -2.9000000953674316F, -4.0F, 3F, 3F, 2F),
                PartPose.offsetAndRotation(0.0F, 18.0F, -9.0F, 0.7435721755027772F, 0.0F, 0.0F));
        root.addOrReplaceChild("head1", CubeListBuilder.create()
                .texOffs(30, 0).mirror(false).addBox(-2.0F, -2.0F, -3.0F, 4F, 4F, 3F),
                PartPose.offsetAndRotation(0.0F, 18.0F, -9.0F, 0.3717860877513886F, 0.0F, 0.0F));
        root.addOrReplaceChild("antennaleft", CubeListBuilder.create()
                .texOffs(30, 23).mirror(false).addBox(0.0F, -4.0F, -2.0F, 1F, 2F, 0F),
                PartPose.offsetAndRotation(0.0F, 18.0F, -9.0F, 0.40896469354629517F, 0.0F, 0.5205006003379822F));
        root.addOrReplaceChild("antennaright", CubeListBuilder.create()
                .texOffs(33, 23).mirror(false).addBox(-1.0F, -4.0F, -2.0F, 1F, 2F, 0F),
                PartPose.offsetAndRotation(0.0F, 18.0F, -9.0F, 0.40896469354629517F, 0.0F, -0.5204920768737793F));
        root.addOrReplaceChild("torso", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-2.0F, -2.0F, 0.0F, 4F, 4F, 6F),
                PartPose.offsetAndRotation(0.0F, 18.0F, -9.0F, -0.07435719668865202F, 0.0F, 0.0F));
        root.addOrReplaceChild("eyeright", CubeListBuilder.create()
                .texOffs(37, 14).mirror(false).addBox(2.5F, -0.5F, 0.5F, 1F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 18.0F, -9.0F, -0.07435102613495843F, 2.7698375229150005F, 0.18587756533739608F));
        root.addOrReplaceChild("jawright", CubeListBuilder.create()
                .texOffs(35, 19).mirror(false).addBox(-1.0F, 0.0F, -4.5F, 1F, 2F, 1F),
                PartPose.offsetAndRotation(0.0F, 18.0F, -9.0F, 0.22307050228118896F, 0.0F, 0.22307050228118896F));
        root.addOrReplaceChild("wingleft1", CubeListBuilder.create()
                .texOffs(63, 4).mirror(false).addBox(0F, 0F, 0.5F, 4F, 16F, 0F, Set.of(Direction.NORTH)),
                PartPose.offsetAndRotation(-0.5F, 16F, -8F, 0F, -1.5707964F, 0F));
        root.addOrReplaceChild("wingleft2", CubeListBuilder.create()
                .texOffs(63, 25).mirror(false).addBox(0F, 0F, 0.5F, 4F, 12F, 0F, Set.of(Direction.NORTH)),
                PartPose.offsetAndRotation(-0.5F, 16.5F, -4F, 0F, -1.5707964F, 0F));
        root.addOrReplaceChild("wingright1", CubeListBuilder.create()
                .texOffs(50, 4).mirror(false).addBox(0F, 0F, 0.5F, 4F, 16F, 0F, Set.of(Direction.NORTH)),
                PartPose.offsetAndRotation(0.5F, 16F, -4F, 0F, 1.5707964F, 0F));
        root.addOrReplaceChild("wingright2", CubeListBuilder.create()
                .texOffs(50, 25).mirror(false).addBox(0F, 0F, 0.5F, 4F, 12F, 0F, Set.of(Direction.NORTH)),
                PartPose.offsetAndRotation(0.5F, 16.5F, 0F, 0F, 1.5707964F, 0F));
        root.addOrReplaceChild("rightback1", CubeListBuilder.create()
                .texOffs(65, 44).mirror(false).addBox(0.0F, -0.5F, -0.5F, 6F, 1F, 1F),
                PartPose.offsetAndRotation(-1.0F, 20.0F, -5.0F, 0.17453292519943295F, -2.249380339970292F, -0.17453292519943295F));
        root.addOrReplaceChild("rightback2", CubeListBuilder.create()
                .texOffs(55, 59).mirror(false).addBox(4.8F, 1.8F, 0.2F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(-1.0F, 20.0F, -5.0F, -0.38083084278516266F, -2.1769491760125272F, 0.48939032225921F));
        root.addOrReplaceChild("leftback1", CubeListBuilder.create()
                .texOffs(50, 44).mirror(false).addBox(0.0F, -0.5F, -0.5F, 6F, 1F, 1F),
                PartPose.offsetAndRotation(1.0F, 20.0F, -5.0F, -0.17453292519943295F, -0.8922123136195012F, 0.17453292519943295F));
        root.addOrReplaceChild("leftback2", CubeListBuilder.create()
                .texOffs(50, 59).mirror(false).addBox(4.8F, 1.8F, -1.1F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(1.0F, 20.0F, -5.0F, 0.38083084278516266F, -0.964643477577266F, -0.48939032225921F));
        root.addOrReplaceChild("rightmid1", CubeListBuilder.create()
                .texOffs(63, 41).mirror(false).addBox(0.0F, -0.5F, -0.5F, 5F, 1F, 1F),
                PartPose.offsetAndRotation(-1.0F, 20.0F, -6.0F, 0.08726646259971647F, -2.9169687788581227F, -0.08726646259971647F));
        root.addOrReplaceChild("rightmid2", CubeListBuilder.create()
                .texOffs(55, 53).mirror(false).addBox(3.9F, 1.6F, -0.6F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(-1.0F, 20.0F, -6.0F, 0.0F, -2.918539575184918F, 0.33457961760731303F));
        root.addOrReplaceChild("leftmid1", CubeListBuilder.create()
                .texOffs(50, 41).mirror(false).addBox(0.0F, -0.5F, -0.5F, 5F, 1F, 1F),
                PartPose.offsetAndRotation(1.0F, 20.0F, -6.0F, -0.08726646259971647F, -0.2230530784048753F, 0.08726646259971647F));
        root.addOrReplaceChild("leftmid2", CubeListBuilder.create()
                .texOffs(50, 53).mirror(false).addBox(3.9F, 1.6F, -0.4F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(1.0F, 20.0F, -6.0F, 0.0F, -0.2230530784048753F, -0.33457961760731303F));
        root.addOrReplaceChild("rightfront1", CubeListBuilder.create()
                .texOffs(63, 38).mirror(false).addBox(0.0F, -0.5F, -0.5F, 5F, 1F, 1F),
                PartPose.offsetAndRotation(-1.0F, 20.0F, -7.0F, 0.0F, 2.6954864967800423F, -0.14870205226991687F));
        root.addOrReplaceChild("rightfront2", CubeListBuilder.create()
                .texOffs(55, 47).mirror(false).addBox(4.0F, 1.2F, -0.5F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(-1.0F, 20.0F, -7.0F, 0.0F, 2.6954864967800423F, 0.18587756533739608F));
        root.addOrReplaceChild("leftfront1", CubeListBuilder.create()
                .texOffs(50, 38).mirror(false).addBox(0.0F, -0.5F, -0.5F, 5F, 1F, 1F),
                PartPose.offsetAndRotation(1.0F, 20.0F, -7.0F, 0.0F, 0.44614329934120184F, 0.14871439337730405F));
        root.addOrReplaceChild("leftfront2", CubeListBuilder.create()
                .texOffs(50, 47).mirror(false).addBox(4.0F, 1.2F, -0.5F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(1.0F, 20.0F, -7.0F, 0.0F, 0.4461061568097506F, -0.18587756533739608F));
        var part26 = root.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(0, 17).mirror(false).addBox(-1.0F, -1.0F, 0.0F, 2F, 2F, 5F),
                PartPose.offsetAndRotation(0.0F, 18.0F, -1.0F, 0.0F, 0.0F, 0.0F));
        var part27 = part26.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(0, 25).mirror(false).addBox(-1.0F, -1.0F, 0.0F, 2F, 2F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 5.0F, 0.0F, 0.0F, 0.0F));
        var part28 = part27.addOrReplaceChild("tail3", CubeListBuilder.create()
                .texOffs(0, 32).mirror(false).addBox(-1.0F, -1.0F, 0.0F, 2F, 2F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.0F, 0.0F, 0.0F));
        var part29 = part28.addOrReplaceChild("tail4", CubeListBuilder.create()
                .texOffs(0, 39).mirror(false).addBox(-1.0F, -1.0F, 0.0F, 2F, 2F, 4F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 0.0F, 0.0F, 0.0F));
        part29.addOrReplaceChild("stinger", CubeListBuilder.create()
                .texOffs(0, 46).mirror(false).addBox(0.0F, 0.0F, 0.0F, 0F, 2F, 3F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, -0.4363322854042054F, 0.0F, 0.0F));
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
