package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelSludge<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelSludge(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part0 = root.addOrReplaceChild("head2", CubeListBuilder.create()
                .texOffs(0, 16).mirror(false).addBox(-3.0F, 0.0F, -3.0F, 6F, 2F, 3F, new CubeDeformation(-0.01F)),
                PartPose.offsetAndRotation(0.0F, 15.0F, 3.0F, -0.07435102760791776F, 0.0F, -0.11154399067163465F));
        part0.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(0, 22).mirror(false).addBox(-4.0F, -1.0F, -8.0F, 8F, 2F, 7F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.5940400797409059F, -0.01100643542294784F, 0.1483095853034341F));
        var part4 = part0.addOrReplaceChild("spine", CubeListBuilder.create()
                .texOffs(0, 39).mirror(false).addBox(-1.0F, 0.0F, -2.0F, 2F, 3F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.33414092254743283F, -0.008268694238004389F, 0.11123836025835071F));
        part4.addOrReplaceChild("spinepiece", CubeListBuilder.create()
                .texOffs(0, 45).mirror(false).addBox(-1.0F, 0.0F, -1.0F, 2F, 1F, 2F),
                PartPose.offsetAndRotation(0.0F, 3.865302432904631F, -1.0292896104505997F, -0.25407912408104716F, 0.056957253174300816F, 0.21579472540118327F));
        var part8 = part0.addOrReplaceChild("head1", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-4.0F, -6.0F, -8.0F, 8F, 6F, 8F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part8.addOrReplaceChild("teeth", CubeListBuilder.create()
                .texOffs(0, 32).mirror(false).addBox(-4.0F, 0.0F, -8.0F, 8F, 1F, 5F),
                PartPose.offsetAndRotation(0.0F, -0.07428254352663011F, 0.9972372354295702F, 0.0F, 0.0F, 0.0F));
        root.addOrReplaceChild("slime2", CubeListBuilder.create()
                .texOffs(40, 32).mirror(false).addBox(-7.0F, -9.0F, -7.0F, 14F, 2F, 14F),
                PartPose.offsetAndRotation(0.0F, 15.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        root.addOrReplaceChild("slime3", CubeListBuilder.create()
                .texOffs(40, 48).mirror(false).addBox(-7.0F, 7.0F, -7.0F, 14F, 2F, 14F),
                PartPose.offsetAndRotation(0.0F, 15.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        root.addOrReplaceChild("slime1", CubeListBuilder.create()
                .texOffs(40, 0).mirror(false).addBox(-9.0F, -7.0F, -9.0F, 18F, 14F, 18F),
                PartPose.offsetAndRotation(0.0F, 15.0F, 0.0F, 0.0F, 0.0F, 0.0F));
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
