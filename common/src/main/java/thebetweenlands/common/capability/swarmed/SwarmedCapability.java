package thebetweenlands.common.capability.swarmed;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;

public final class SwarmedCapability {
    public interface Holder {
        SwarmedCapability betweenlands$swarm();
    }

    public static SwarmedCapability of(Player player) {
        return ((Holder) player).betweenlands$swarm();
    }

    private float strength;
    private int hurtTimer;
    private float yaw, pitch, yawDelta, pitchDelta;

    public float strength() {
        return strength;
    }

    public int hurtTimer() {
        return hurtTimer;
    }

    public void update(float strength, int hurtTimer) {
        this.strength = Mth.clamp(strength, 0, 1);
        this.hurtTimer = hurtTimer;
    }

    public void expose(float amount) {
        update(strength + amount, hurtTimer);
    }

    public void tick(Player player) {
        if (hurtTimer > 0) hurtTimer--;
        if (strength <= 0) return;
        if (player.isEyeInFluid(FluidTags.WATER) || player.isOnFire()) {
            strength = 0;
        } else if (player.swinging || player.getY() - player.yo > 0.1F || player.isShiftKeyDown()) {
            expose(-0.01F);
            hurtTimer = 5;
        }

        float dy = Mth.wrapDegrees(player.getYRot() - yaw);
        float dp = Mth.wrapDegrees(player.getXRot() - pitch);
        float ddy = Mth.wrapDegrees(dy - yawDelta);
        float ddp = Mth.wrapDegrees(dp - pitchDelta);
        float rotation = Mth.sqrt(ddy * ddy + ddp * ddp);
        if (rotation > 30) expose(-(rotation - 30) * 0.001F);
        yaw = player.getYRot();
        pitch = player.getXRot();
        yawDelta = dy;
        pitchDelta = dp;
        if (strength < 0.1F) expose(-0.0005F);
    }

    public void save(CompoundTag tag) {
        var swarm = new CompoundTag();
        swarm.putFloat("strength", strength);
        swarm.putInt("hurtTimer", hurtTimer);
        tag.put("thebetweenlands:swarmed", swarm);
    }

    public void load(CompoundTag tag) {
        var swarm = tag.getCompound("thebetweenlands:swarmed");
        update(swarm.getFloat("strength"), swarm.getInt("hurtTimer"));
    }
}
