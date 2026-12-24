package thebetweenlands.client.render.model.animation;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class RockSnotMotion extends ModelMotion {
    private final ModelPart shell_left_main1a;
    private final ModelPart shell_right_main1a;
    private final java.util.Random jitter = new java.util.Random();

    RockSnotMotion(ModelPart tree) {
        super(tree);
        shell_left_main1a = tree.getChild("shell_left_main1a");
        shell_right_main1a = tree.getChild("shell_right_main1a");
    }

    @Override
    protected void animate(MotionInput input) {
        float chomp = Mth.sin((input.age()) * 0.5F) * 0.8F;
        float chomp2 = Mth.sin((input.age()) * 0.25F) * 0.6F;
        shell_right_main1a.xRot = 0F;
        shell_left_main1a.xRot = 0F;
        shell_right_main1a.zRot = -0.136659280431156F -convertDegtoRad(input.value("Jaw", 0F));
        shell_left_main1a.zRot = 0.136659280431156F + convertDegtoRad(input.value("Jaw", 0F));
        shell_right_main1a.y = 24.0F;
        shell_left_main1a.y = 24.0F;
        shell_right_main1a.x = -0.5F;
        shell_left_main1a.x = 0.5F;
        shell_right_main1a.z = 0F;
        shell_left_main1a.z = 0F;
        if (input.ridden() && input.value("Jaw", 0F) == 16) {
            shell_right_main1a.xRot = 0F - chomp2 * 0.125F;
            shell_left_main1a.xRot = 0F + chomp2 * 0.125F;
            shell_right_main1a.y = 24.0F + chomp2 * 1.5F;
            shell_left_main1a.y = 24.0F + chomp2 * 1.5F;
            shell_right_main1a.zRot = -0.136659280431156F -convertDegtoRad(input.value("Jaw", 0F)) + chomp * 0.125F;
            shell_left_main1a.zRot = 0.136659280431156F + convertDegtoRad(input.value("Jaw", 0F)) - chomp * 0.125F;
        }
        if (input.value("PearlTicks", 0F) > 30 && (input.entity() == null ? (int) input.age() : input.entity().level().getGameTime()) % 2 == 0) {
            shell_right_main1a.x = -0.5F + (jitter.nextFloat()) * (120 - input.value("PearlTicks", 0F)) * 0.01F;
            shell_left_main1a.x = 0.5F + (jitter.nextFloat()) * (120 - input.value("PearlTicks", 0F)) * 0.01F;
            shell_right_main1a.z = 0F + (jitter.nextFloat()) * (120 - input.value("PearlTicks", 0F)) * 0.01F;
            shell_left_main1a.z = 0F + (jitter.nextFloat()) * (120 - input.value("PearlTicks", 0F)) * 0.01F;
            shell_right_main1a.y = 24F + (jitter.nextFloat()) * (120 - input.value("PearlTicks", 0F)) * 0.015F;
            shell_left_main1a.y = 24F + (jitter.nextFloat()) * (120 - input.value("PearlTicks", 0F)) * 0.015F;
        }
        if (input.value("PearlTicks", 0F) <= 30 && input.value("PearlTicks", 0F) > 10) {
            shell_right_main1a.zRot = -0.136659280431156F - convertDegtoRad(30 -input.value("PearlTicks", 0F));
            shell_left_main1a.zRot = 0.136659280431156F + convertDegtoRad(30 -input.value("PearlTicks", 0F));
            shell_right_main1a.y = 24.0F + (30 - input.value("PearlTicks", 0F))* 0.1F;
            shell_left_main1a.y = 24.0F + (30 - input.value("PearlTicks", 0F)) * 0.1F;
        }
        if (input.value("PearlTicks", 0F) <= 10 && input.value("PearlTicks", 0F) >= 1) {
            shell_right_main1a.zRot = -0.136659280431156F - convertDegtoRad(10F) - convertDegtoRad(input.value("PearlTicks", 0F));
            shell_left_main1a.zRot = 0.136659280431156F + convertDegtoRad(10F) + convertDegtoRad(input.value("PearlTicks", 0F));
            shell_right_main1a.y = 25.0F + input.value("PearlTicks", 0F) * 0.1F;
            shell_left_main1a.y = 25.0F + input.value("PearlTicks", 0F) * 0.1F;
        }
    }
}
