package thebetweenlands.client.render.model.entity;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.world.entity.Entity;

public final class ModelGreebling<T extends Entity> extends HierarchicalModel<T> {
    private final ModelPart root;

    public ModelGreebling(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createLayer() {
        var mesh = new MeshDefinition();
        var root = mesh.getRoot();
        var part16 = root.addOrReplaceChild("root_0", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(0.0F, -24.0F, 5.5F, 0F, 0F, 0F),
                PartPose.offsetAndRotation(0.0F, 24.0F, -5.5F, 0.0F, 0.0F, 0.0F));
        var part17 = part16.addOrReplaceChild("body_base_0", CubeListBuilder.create()
                .texOffs(0, 9).mirror(false).addBox(-2.0F, -3.182596199392689F, -2.0625201609095485F, 4F, 4F, 3F),
                PartPose.offsetAndRotation(0.0F, -1.1384599901460248F, 0.5872213733837306F, -0.22776546738526F, 0.0F, 0.0F));
        var part3 = part17.addOrReplaceChild("legright1_0", CubeListBuilder.create()
                .texOffs(45, 5).mirror(false).addBox(-0.5F, -0.5F, -0.5F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(-1.3F, 0.867466694522502F, -0.9149770530750317F, -1.3087095159565685F, 0.3101876267227021F, 0.07436440490714699F));
        part3.addOrReplaceChild("legright2_0", CubeListBuilder.create()
                .texOffs(50, 5).mirror(false).addBox(-0.5F, -0.5F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 2.5F, 0.0F, 1.4994643202709739F, 0.0F, 0.0F));
        var part9 = part17.addOrReplaceChild("legleft1_0", CubeListBuilder.create()
                .texOffs(45, 0).mirror(true).addBox(-0.5F, -0.5F, -0.5F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(1.3F, 0.867466694522502F, -0.9149770530750317F, -1.3087095159565685F, -0.3101876267227021F, -0.07436440490714699F));
        part9.addOrReplaceChild("legleft2_0", CubeListBuilder.create()
                .texOffs(50, 0).mirror(false).addBox(-0.5F, -0.5F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 2.5F, 0.0F, 1.5707963267948966F, 0.0F, 0.0F));
        var part15 = part17.addOrReplaceChild("chest_0", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-2.5F, -3.3237656918367984F, -2.4506766441575647F, 5F, 4F, 4F),
                PartPose.offsetAndRotation(0.0F, -2.965801266869104F, -0.27582661303015055F, 0.091106186954104F, 0.0F, 0.0F));
        var part5 = part15.addOrReplaceChild("armleft1_0", CubeListBuilder.create()
                .texOffs(25, 0).mirror(false).addBox(-0.5F, -0.5F, -0.5F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(2.5F, -2.122938627842288F, -0.784733536128615F, -0.3881606553461388F, -0.04707782911457041F, -1.413927420973236F));
        var part6 = part5.addOrReplaceChild("armleft2_0", CubeListBuilder.create()
                .texOffs(30, 0).mirror(false).addBox(-0.5F, 0.0F, -0.5F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 3.5F, 0.0F, -1.5025539530419183F, 0.0F, 0.0F));
        var part13 = part6.addOrReplaceChild("lutebase_0", CubeListBuilder.create()
                .texOffs(30, 8).mirror(false).addBox(-1.9902175722236533F, 0.2917097165214597F, -0.8443796388811212F, 4F, 5F, 3F),
                PartPose.offsetAndRotation(-0.7622866342321437F, 3.1200327646462362F, -1.21631341944674F, -0.9139542082504476F, -1.3997957633427642F, 2.535364913532174F));
        var part11 = part13.addOrReplaceChild("luteneck_0", CubeListBuilder.create()
                .texOffs(30, 17).mirror(false).addBox(-1.0F, -7.0F, 0.0F, 2F, 7F, 1F),
                PartPose.offsetAndRotation(0.017376167048784863F, 0.29556824894909506F, -0.330517345185515F, -0.091106186954104F, 0.0F, 0.0F));
        part11.addOrReplaceChild("endpiece1_0", CubeListBuilder.create()
                .texOffs(37, 17).mirror(false).addBox(-1.0F, -1.0F, -1.0F, 2F, 1F, 2F),
                PartPose.offsetAndRotation(0.0F, -7.0F, 0.0F, -0.27314402793711257F, 0.0F, 0.0F));
        var part10 = part15.addOrReplaceChild("head1_0", CubeListBuilder.create()
                .texOffs(0, 17).mirror(false).addBox(-2.0F, -3.0F, -3.0F, 4F, 3F, 4F),
                PartPose.offsetAndRotation(0.0F, -3.8311339463882743F, -0.9674967227287707F, 0.045553093477052F, 0.0F, 0.0F));
        part10.addOrReplaceChild("jaw_0", CubeListBuilder.create()
                .texOffs(0, 25).mirror(false).addBox(-1.5F, -0.02276867034659224F, -1.5005186813797255F, 3F, 1F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.04549010195178495F, -1.4979263506025928F, 0.045553093477052F, 0.0F, 0.0F));
        part10.addOrReplaceChild("earleft_0", CubeListBuilder.create()
                .texOffs(16, 25).mirror(false).addBox(-0.6220433050811432F, -0.6372468752590972F, -0.023630725825473986F, 5F, 3F, 0F),
                PartPose.offsetAndRotation(1.0F, -2.5F, -0.59F, -0.091106186954104F, -0.5918411493512771F, -0.5009094953223726F));
        part10.addOrReplaceChild("earright_0", CubeListBuilder.create()
                .texOffs(16, 29).mirror(false).addBox(-4.377956694918857F, -0.6372468752590972F, -0.023630725825473986F, 5F, 3F, 0F),
                PartPose.offsetAndRotation(-1.0F, -2.5F, -0.59F, -0.091106186954104F, 0.5918411493512771F, 0.5009094953223726F));
        part10.addOrReplaceChild("head2_0", CubeListBuilder.create()
                .texOffs(17, 21).mirror(false).addBox(-2.0F, 0.0F, -1.0F, 4F, 1F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        part10.addOrReplaceChild("nose_0", CubeListBuilder.create()
                .texOffs(11, 25).mirror(false).addBox(-0.5F, -2.0F, -1.0F, 1F, 2F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, -0.22759093446006054F, 0.0F, 0.0F));
        var part12 = part15.addOrReplaceChild("armright1_0", CubeListBuilder.create()
                .texOffs(35, 0).mirror(false).addBox(-0.5F, -0.5F, -0.5F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(-2.5F, -2.122938627842288F, -0.784733536128615F, -0.7451176564534014F, -0.06546967612617839F, 0.4969738117393972F));
        var part18 = part12.addOrReplaceChild("armright2_0", CubeListBuilder.create()
                .texOffs(40, 0).mirror(false).addBox(-0.5F, 0.0F, -0.5F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 3.5F, 0.0F, -0.6829473363053812F, 0.0F, -0.7285004297824331F));
        part18.addOrReplaceChild("strokestick_0", CubeListBuilder.create()
                .texOffs(37, 20).mirror(false).addBox(0.0F, -1.5F, -1.0F, 0F, 7F, 1F),
                PartPose.offsetAndRotation(0.0F, 4.0F, 0.0F, 0.091106186954104F, 0.0F, -1.0471975511965976F));
        var part25 = root.addOrReplaceChild("cup_1", CubeListBuilder.create()
                .texOffs(25, 15).mirror(false).addBox(-1.0F, -3.0F, -1.0F, 2F, 3F, 2F),
                PartPose.offsetAndRotation(5.5F, 24.0F, -2.0F, 0.0F, -0.5009094953223726F, 0.0F));
        part25.addOrReplaceChild("handle_1", CubeListBuilder.create()
                .texOffs(34, 15).mirror(false).addBox(0.0F, -3.0F, 0.0F, 0F, 3F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 0.0F));
        var part39 = root.addOrReplaceChild("root_1", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(0.0F, -24.0F, 0.0F, 0F, 0F, 0F),
                PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part43 = part39.addOrReplaceChild("body_base_1", CubeListBuilder.create()
                .texOffs(0, 9).mirror(false).addBox(-2.0F, -3.5F, -0.76F, 4F, 4F, 3F),
                PartPose.offsetAndRotation(0.0F, -1.1F, -1.5F, -0.27314402793711257F, 0.0F, 0.0F));
        var part24 = part43.addOrReplaceChild("legleft1_1", CubeListBuilder.create()
                .texOffs(45, 0).mirror(true).addBox(-0.5F, -0.5F, -0.5F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(1.3F, 0.5777565139606047F, 0.16185614160758632F, -1.4175939675619955F, -0.8297069961766927F, 0.24760389207524505F));
        part24.addOrReplaceChild("legleft2_1", CubeListBuilder.create()
                .texOffs(50, 0).mirror(false).addBox(-0.5F, -0.5F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 2.5F, 0.0F, 1.5707963267948966F, -1.593485607070823F, 0.7740535232594852F));
        var part28 = part43.addOrReplaceChild("legright1_1", CubeListBuilder.create()
                .texOffs(45, 5).mirror(false).addBox(-0.5F, -0.5F, -0.5F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(-1.3F, 0.5777565139606047F, 0.16185614160758632F, -1.2343262671693576F, 0.6958921313115842F, 0.2361931785788314F));
        part28.addOrReplaceChild("legright2_1", CubeListBuilder.create()
                .texOffs(50, 5).mirror(false).addBox(-0.5F, -0.5F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 2.5F, 0.0F, 2.41309222380736F, 1.593485607070823F, 0.0F));
        var part38 = part43.addOrReplaceChild("chest_1", CubeListBuilder.create()
                .texOffs(0, 0).mirror(false).addBox(-2.5F, -3.0F, -2.0F, 5F, 4F, 4F),
                PartPose.offsetAndRotation(0.0F, -3.7748866854558005F, 0.5002304588572539F, 0.27314402793711257F, 0.0F, 0.0F));
        var part35 = part38.addOrReplaceChild("armleft1_1", CubeListBuilder.create()
                .texOffs(25, 0).mirror(false).addBox(-0.5F, -0.5F, -0.5F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(2.5F, -1.6999999999999957F, -0.5000000000000008F, -0.5918411493512772F, 0.09110618695410401F, -0.36425021489121645F));
        part35.addOrReplaceChild("armleft2_1", CubeListBuilder.create()
                .texOffs(30, 0).mirror(false).addBox(-0.5F, 0.0F, -0.5F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 3.5F, 0.0F, -1.9123572614101867F, 0.0F, 0.0F));
        var part40 = part38.addOrReplaceChild("head1_1", CubeListBuilder.create()
                .texOffs(0, 17).mirror(false).addBox(-2.0F, -3.0F, -3.0F, 4F, 3F, 4F),
                PartPose.offsetAndRotation(0.0F, -3.8F, -1.0F, 0.18203784098300857F, 0.0F, 0.0F));
        part40.addOrReplaceChild("earright_1", CubeListBuilder.create()
                .texOffs(16, 29).mirror(false).addBox(-4.237956694918856F, -0.6272468752590973F, -0.2536307258254739F, 5F, 3F, 0F),
                PartPose.offsetAndRotation(-1.0F, -2.48F, -0.32F, -0.091106186954104F, 0.5918411493512771F, 0.5009094953223726F));
        part40.addOrReplaceChild("nose_1", CubeListBuilder.create()
                .texOffs(11, 25).mirror(false).addBox(-0.5F, -2.0F, -1.0F, 1F, 2F, 1F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, -0.22759093446006054F, 0.0F, 0.0F));
        part40.addOrReplaceChild("earleft_1", CubeListBuilder.create()
                .texOffs(16, 25).mirror(false).addBox(-0.7620433050811432F, -0.6272468752590973F, -0.2536307258254739F, 5F, 3F, 0F),
                PartPose.offsetAndRotation(1.0F, -2.48F, -0.32F, -0.091106186954104F, -0.5918411493512771F, -0.5009094953223726F));
        var part33 = part40.addOrReplaceChild("jaw_1", CubeListBuilder.create()
                .texOffs(0, 25).mirror(false).addBox(-1.5F, 0.0F, -2.0F, 3F, 1F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -1.0F, 0.22759093446006054F, 0.0F, 0.0F));
        part33.addOrReplaceChild("beard_1", CubeListBuilder.create()
                .texOffs(0, 29).mirror(false).addBox(-1.5F, 0.0F, 0.0F, 3F, 3F, 0F),
                PartPose.offsetAndRotation(0.0F, 1.0F, -2.0F, -0.36425021489121656F, 0.0F, 0.0F));
        part40.addOrReplaceChild("head2_1", CubeListBuilder.create()
                .texOffs(17, 21).mirror(false).addBox(-2.0F, 0.0F, -1.0F, 4F, 1F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        var part44 = part38.addOrReplaceChild("armright1_1", CubeListBuilder.create()
                .texOffs(35, 0).mirror(false).addBox(-0.5F, -0.5F, -0.5F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(-2.5F, -1.6999999999999957F, -0.5000000000000008F, -0.5918411493512772F, -0.09110618695410401F, 0.36425021489121645F));
        var part27 = part44.addOrReplaceChild("armright2_1", CubeListBuilder.create()
                .texOffs(40, 0).mirror(false).addBox(-0.5F, 0.0F, -0.5F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(0.0F, 3.5F, 0.0F, -1.9123572614101867F, 0.0F, 0.0F));
        var part31 = part27.addOrReplaceChild("panflute1_1", CubeListBuilder.create()
                .texOffs(25, 10).mirror(false).addBox(-0.5F, 0.0F, -0.5F, 1F, 2F, 1F),
                PartPose.offsetAndRotation(0.3091571662794066F, 4.451192104343287F, -0.5676794810700461F, 2.3818404332756264F, 0.07033489531877639F, 0.40103946021775155F));
        var part37 = part31.addOrReplaceChild("panflute2_1", CubeListBuilder.create()
                .texOffs(30, 10).mirror(false).addBox(0.0F, 0.0F, -1.0F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(0.5F, 0.0F, 0.5F, 0.0F, -0.045553093477052F, 0.0F));
        var part29 = part37.addOrReplaceChild("panflute3_1", CubeListBuilder.create()
                .texOffs(35, 10).mirror(false).addBox(0.0F, 0.0F, -1.0F, 1F, 4F, 1F),
                PartPose.offsetAndRotation(1.0F, 0.0F, 0.0F, 0.0F, -0.045553093477052F, 0.0F));
        part29.addOrReplaceChild("panflute4_1", CubeListBuilder.create()
                .texOffs(40, 10).mirror(false).addBox(0.0F, 0.0F, -1.0F, 1F, 5F, 1F),
                PartPose.offsetAndRotation(1.0F, 0.0F, 0.0F, 0.0F, -0.045553093477052F, 0.0F));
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
