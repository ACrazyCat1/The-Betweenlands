package thebetweenlands.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.TextureSheetParticle;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import thebetweenlands.common.capability.recruitment.RecruitmentData;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.mixin.client.ParticleEngineAccess;
import thebetweenlands.util.RotationMatrix;

public final class RecruitmentParticle extends TextureSheetParticle {
    private RecruitmentParticle(ClientLevel level, Vec3 start, Vec3 velocity) {
        super(level, start.x, start.y, start.z);
        var atlas = ((ParticleEngineAccess) Minecraft.getInstance().particleEngine).thebetweenlands$getTextureAtlas();
        setSprite(atlas.getSprite(BlockRegistry.id("particle/spawner")));
        setColor(0.2F, 0.8F, 0.4F);
        setParticleSpeed(velocity.x, velocity.y, velocity.z);
        lifetime = 40;
        quadSize = 0.1F;
    }

    public static void activate(Player player, ClientLevel level) {
        int id = RecruitmentData.of(player).betweenlands$recruitment().getInt("target") - 1;
        if (id < 0 || !(level.getEntity(id) instanceof LivingEntity target)) return;
        var matrix = new RotationMatrix();
        matrix.setRotations((float) Math.toRadians(player.getXRot()), (float) Math.toRadians(-player.getYRot()), 0);
        Vec3 start = player.getEyePosition().add(matrix.transformVec(new Vec3(-0.2F, -0.06F, 0.5F), Vec3.ZERO));
        Vec3 direction = target.position().add(0, target.getEyeHeight() * 0.8F, 0).subtract(start).normalize();
        Vec3 velocity = direction.add((level.random.nextFloat() - 0.5F) / 3, (level.random.nextFloat() - 0.5F) / 3,
                (level.random.nextFloat() - 0.5F) / 3).normalize().scale(player.distanceTo(target) / 15F);
        Minecraft.getInstance().particleEngine.add(new RecruitmentParticle(level, start, velocity));
        player.swingingArm = InteractionHand.MAIN_HAND;
        player.swinging = true;
        player.oAttackAnim = player.attackAnim = 0.03F;
        player.swingTime = 1;
        player.setDeltaMovement(player.getDeltaMovement().multiply(0.05, 1, 0.05));
    }

    @Override
    public void tick() {
        super.tick();
        setAlpha(1 - age / 40F);
    }

    @Override
    public ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT;
    }
}
