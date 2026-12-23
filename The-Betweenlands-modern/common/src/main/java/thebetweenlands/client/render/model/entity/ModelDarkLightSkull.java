package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelDarkLightSkull<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelDarkLightSkull(ModelPart root) {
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
        var part3 = part0.addOrReplaceChild("head1", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-4.0F, -6.0F, -8.0F, 8F, 6F, 8F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part3.addOrReplaceChild("teeth", CubeListBuilder.create()
                .texOffs(0, 32).mirror(false).addBox(-4.0F, 0.0F, -8.0F, 8F, 1F, 5F),
                PartPose.offsetAndRotation(0.0F, -0.07428254352663011F, 0.9972372354295702F, 0.0F, 0.0F, 0.0F));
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
