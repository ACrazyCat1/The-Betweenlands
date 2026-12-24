package thebetweenlands.client.render.tile;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;

final class ModelGeckoCage {
    static ModelPart create() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        root.addOrReplaceChild("corner4", CubeListBuilder.create().texOffs(87, 15)
                .addBox(0F, -16F, -2F, 2F, 16F, 2F), PartPose.offset(6F, 24F, -6F));
        var base = root.addOrReplaceChild("base", CubeListBuilder.create().texOffs(0, 0)
                .addBox(-6F, -2F, -6F, 12F, 2F, 12F), PartPose.offset(0F, 21.8F, 0F));
        var edge4 = base.addOrReplaceChild("edge4", CubeListBuilder.create().texOffs(29, 20)
                .addBox(0F, 0F, -6F, 2F, 2F, 12F), PartPose.offsetAndRotation(6F, -2F, 0F, 0F, 0F, 0.27314403F));
        var raster4 = edge4.addOrReplaceChild("raster4", CubeListBuilder.create().texOffs(27, 42)
                .addBox(-1F, -5F, -6.01F, 1F, 5F, 12F), PartPose.offsetAndRotation(1F, 0F, 0F, 0F, 0F, -0.13665928F));
        raster4.addOrReplaceChild("raster4b", CubeListBuilder.create().texOffs(81, 42)
                .addBox(-1F, -5F, -5.99F, 1F, 5F, 12F), PartPose.offsetAndRotation(0F, -5F, 0F, 0F, 0F, -0.27314403F));
        var edge1 = base.addOrReplaceChild("edge1", CubeListBuilder.create().texOffs(0, 15)
                .addBox(-6F, 0F, -2F, 12F, 2F, 2F), PartPose.offsetAndRotation(0F, -2F, -6F, 0.27314403F, 0F, 0F));
        var raster1 = edge1.addOrReplaceChild("raster1", CubeListBuilder.create().texOffs(0, 35)
                .addBox(-6.01F, -5F, 0F, 12F, 5F, 1F), PartPose.offsetAndRotation(0F, 0F, -1F, -0.13665928F, 0F, 0F));
        raster1.addOrReplaceChild("raster1b", CubeListBuilder.create().texOffs(54, 35)
                .addBox(-5.99F, -5F, 0F, 12F, 5F, 1F), PartPose.offsetAndRotation(0F, -5F, 0F, -0.27314403F, 0F, 0F));
        var edge2 = base.addOrReplaceChild("edge2", CubeListBuilder.create().texOffs(0, 20)
                .addBox(-2F, 0F, -6F, 2F, 2F, 12F), PartPose.offsetAndRotation(-6F, -2F, 0F, 0F, 0F, -0.27314403F));
        var raster2 = edge2.addOrReplaceChild("raster2", CubeListBuilder.create().texOffs(0, 42)
                .addBox(0F, -5F, -6.01F, 1F, 5F, 12F), PartPose.offsetAndRotation(-1F, 0F, 0F, 0F, 0F, 0.13665928F));
        raster2.addOrReplaceChild("raster2b", CubeListBuilder.create().texOffs(54, 42)
                .addBox(0F, -5F, -5.99F, 1F, 5F, 12F), PartPose.offsetAndRotation(0F, -5F, 0F, 0F, 0F, 0.27314403F));
        var edge3 = base.addOrReplaceChild("edge3", CubeListBuilder.create().texOffs(29, 15)
                .addBox(-6F, 0F, 0F, 12F, 2F, 2F), PartPose.offsetAndRotation(0F, -2F, 6F, -0.27314403F, 0F, 0F));
        var raster3 = edge3.addOrReplaceChild("raster3", CubeListBuilder.create().texOffs(27, 35)
                .addBox(-6.01F, -5F, -1F, 12F, 5F, 1F), PartPose.offsetAndRotation(0F, 0F, 1F, 0.13665928F, 0F, 0F));
        raster3.addOrReplaceChild("raster3b", CubeListBuilder.create().texOffs(81, 35)
                .addBox(-5.99F, -5F, -1F, 12F, 5F, 1F), PartPose.offsetAndRotation(0F, -5F, 0F, 0.27314403F, 0F, 0F));
        var topbase = base.addOrReplaceChild("topbase", CubeListBuilder.create().texOffs(49, 0)
                .addBox(-6F, -2F, -6F, 12F, 2F, 12F), PartPose.offset(0F, -11.35F, 0F));
        topbase.addOrReplaceChild("edge3b", CubeListBuilder.create().texOffs(29, 15)
                .addBox(-6F, -2F, 0F, 12F, 2F, 2F), PartPose.offsetAndRotation(0F, 0F, 6F, 0.27314403F, 0F, 0F));
        topbase.addOrReplaceChild("edge4b", CubeListBuilder.create().texOffs(29, 20)
                .addBox(0F, -2F, -6F, 2F, 2F, 12F), PartPose.offsetAndRotation(6F, 0F, 0F, 0F, 0F, -0.27314403F));
        topbase.addOrReplaceChild("edge2b", CubeListBuilder.create().texOffs(0, 20)
                .addBox(-2F, -2F, -6F, 2F, 2F, 12F), PartPose.offsetAndRotation(-6F, 0F, 0F, 0F, 0F, 0.27314403F));
        topbase.addOrReplaceChild("edge1b", CubeListBuilder.create().texOffs(0, 15)
                .addBox(-6F, -2F, -2F, 12F, 2F, 2F), PartPose.offsetAndRotation(0F, 0F, -6F, -0.27314403F, 0F, 0F));
        root.addOrReplaceChild("corner2", CubeListBuilder.create().texOffs(69, 15)
                .addBox(-2F, -16F, 0F, 2F, 16F, 2F), PartPose.offset(-6F, 24F, 6F));
        root.addOrReplaceChild("corner1", CubeListBuilder.create().texOffs(60, 15)
                .addBox(-2F, -16F, -2F, 2F, 16F, 2F), PartPose.offset(-6F, 24F, -6F));
        root.addOrReplaceChild("corner3", CubeListBuilder.create().texOffs(78, 15)
                .addBox(0F, -16F, 0F, 2F, 16F, 2F), PartPose.offset(6F, 24F, 6F));
        return LayerDefinition.create(mesh, 128, 64).bakeRoot();
    }
}
