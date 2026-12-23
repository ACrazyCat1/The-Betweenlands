package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;

public final class ModelRootSprite<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelRootSprite(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part5 = root.addOrReplaceChild("wobbly_body_base", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-1.5F, -2.0F, -1.0F, 3F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 23.2F, 0.0F, -0.091106186954104F, 0.0F, 0.0F));
        part5.addOrReplaceChild("footright", CubeListBuilder.create()
                .texOffs(14, 5).mirror(false).addBox(-1.5F, 0.0F, -2.0F, 2F, 1F, 3F),
                PartPose.offsetAndRotation(-0.5F, -0.2F, 0.0F, 0.091106186954104F, 0.091106186954104F, 0.0F));
        part5.addOrReplaceChild("footleft", CubeListBuilder.create()
                .texOffs(14, 0).mirror(false).addBox(-0.5F, 0.0F, -2.0F, 2F, 1F, 3F),
                PartPose.offsetAndRotation(0.5F, -0.2F, 0.0F, 0.091106186954104F, -0.091106186954104F, 0.0F));
        var part4 = part5.addOrReplaceChild("wobbly_body_top", CubeListBuilder.create()
                .texOffs(0, 5).mirror(false).addBox(-1.5F, -2.0F, -2.0F, 3F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, -2.0F, 1.0F, 0.136659280431156F, 0.0F, 0.0F));
        var part2 = part4.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 10).mirror(false).addBox(-2.0F, -3.0F, -2.0F, 4F, 3F, 4F),
                PartPose.offsetAndRotation(0.0F, -1.7F, -1.0F, -0.18203784098300857F, 0.0F, 0.091106186954104F));
        part2.addOrReplaceChild("headroots", CubeListBuilder.create()
                .texOffs(0, 18).mirror(false).addBox(-2.0F, -2.0F, 1.0F, 4F, 2F, 4F),
                PartPose.offsetAndRotation(0.0F, -3.0F, -3.0F, -0.136659280431156F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 32, 32);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(T entity, float swing, float speed, float age, float yaw, float pitch) {
        var animatedPart0 = root.getChild("wobbly_body_base").getChild("wobbly_body_top").getChild("head");
        var animatedPart1 = root.getChild("wobbly_body_base").getChild("footleft");
        var animatedPart2 = root.getChild("wobbly_body_base").getChild("footright");
        var animatedPart3 = root.getChild("wobbly_body_base");
        animatedPart0.yRot = (float)Math.toRadians(yaw);
        float wobbleX = Mth.cos(age / 11.0F) * 0.08F;
        float wobbleZ = Mth.cos(age / 12.0F) * 0.08F;
        animatedPart1.xRot = Mth.cos(swing * 2F) * 1.4F * speed * 0.5F + 0.1F - wobbleX;
        animatedPart2.xRot = Mth.cos(swing * 2F + (float)Math.PI) * 1.4F * speed * 0.5F + 0.1F - wobbleX;
        animatedPart1.zRot = -wobbleZ;
        animatedPart2.zRot = -wobbleZ;
        animatedPart0.xRot = -0.18203784098300857F + wobbleX*2;
        animatedPart0.zRot = 0.091106186954104F + wobbleZ*2;
        animatedPart3.xRot = -0.091106186954104F + wobbleX;
        animatedPart3.zRot = wobbleZ;
    }
}
