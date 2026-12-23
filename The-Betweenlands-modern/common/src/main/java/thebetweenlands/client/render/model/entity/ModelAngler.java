package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelAngler<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelAngler(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        root.addOrReplaceChild("pectoralFinL", CubeListBuilder.create()
                .texOffs(35, 0).mirror(false).addBox(0.0F, 0.0F, -1.5F, 4F, 0F, 3F),
                PartPose.offsetAndRotation(2.0F, 11.0F, 2.0F, -0.5585053563117981F, -0.6217309832572937F, -0.2617993950843811F));
        var part1 = root.addOrReplaceChild("midSection", CubeListBuilder.create()
                .texOffs(42, 21).mirror(false).addBox(-1.0F, -7.0F, 8.0F, 2F, 6F, 5F),
                PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, 0.0F, -0.024346200749278072F, 0.0F));
        part1.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(56, 26).mirror(false).addBox(-0.5F, -17.5F, 0.0F, 1F, 3F, 3F),
                PartPose.offsetAndRotation(0.0F, 12.0F, 13.0F, 0.0F, 0.07557275661135447F, 0.0F));
        part1.addOrReplaceChild("tailFin", CubeListBuilder.create()
                .texOffs(58, -3).mirror(false).addBox(0.0F, -18.0F, 3.0F, 0F, 4F, 3F),
                PartPose.offsetAndRotation(0.0F, 12.0F, 13.0F, 0.0F, 0.07557275661135447F, 0.0F));
        root.addOrReplaceChild("lure1", CubeListBuilder.create()
                .texOffs(2, 0).mirror(false).addBox(-0.5F, -3.0F, -0.5F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, 0.8203047513961792F, -0.0F, 0.0F));
        root.addOrReplaceChild("lure3", CubeListBuilder.create()
                .texOffs(0, 9).mirror(false).addBox(-1.5F, -5.0F, -4.5F, 3F, 3F, 3F),
                PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, 0.8203047513961792F, -0.0F, 0.0F));
        root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 19).mirror(false).addBox(-2.0F, -5.0F, 0.0F, 4F, 6F, 7F),
                PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, 0.8203047513961792F, -0.0F, 0.0F));
        root.addOrReplaceChild("topTeeth", CubeListBuilder.create()
                .texOffs(16, 0).mirror(false).addBox(-2.0F, -4.5F, -2.0F, 4F, 5F, 2F),
                PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, 0.8203047513961792F, -0.0F, 0.0F));
        root.addOrReplaceChild("lure2", CubeListBuilder.create()
                .texOffs(0, 4).mirror(false).addBox(-0.5F, -4.0F, -3.5F, 1F, 1F, 4F),
                PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, 0.8203047513961792F, -0.0F, 0.0F));
        root.addOrReplaceChild("dorsalFin", CubeListBuilder.create()
                .texOffs(46, -6).mirror(false).addBox(0.0F, -11.0F, 5.0F, 0F, 3F, 6F),
                PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, -0.13962633907794952F, -0.024346200749278072F, 0.0F));
        root.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(14, 13).mirror(false).addBox(-1.5F, -4.0F, -1.0F, 3F, 5F, 1F),
                PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, 1.3782689571380613F, -0.0F, 0.0F));
        root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(22, 17).mirror(false).addBox(-1.5F, -8.0F, 1.0F, 3F, 8F, 7F),
                PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        root.addOrReplaceChild("pectoralFinR", CubeListBuilder.create()
                .texOffs(35, 0).mirror(false).addBox(-4.0F, 0.0F, -1.5F, 4F, 0F, 3F),
                PartPose.offsetAndRotation(-2.0F, 11.0F, 2.0F, -0.5585053563117981F, 0.6217309832572937F, 0.2617993950843811F));
        root.addOrReplaceChild("bottomTeeth", CubeListBuilder.create()
                .texOffs(8, 0).mirror(false).addBox(-1.5F, -3.5F, 0.0F, 3F, 5F, 1F),
                PartPose.offsetAndRotation(0.0F, 16.0F, 0.0F, 1.3782689571380613F, -0.0F, 0.0F));
        return LayerDefinition.create(mesh, 64, 32);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(T entity, float swing, float speed, float age, float yaw, float pitch) {
    }
}
